package in.bloomington.timer.action;
/**
 * @copyright Copyright (C) 2014-2016 City of Bloomington, Indiana. All rights reserved.
 * @license http://www.gnu.org/copyleft/gpl.html GNU/GPL, see LICENSE.txt
 * @author W. Sibo <sibow@bloomington.in.gov>
 */
import java.io.*;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletContext;
import org.apache.struts2.ServletActionContext;  
import org.apache.struts2.action.SessionAware;
import org.apache.struts2.action.ServletContextAware;
import org.apache.struts2.interceptor.parameter.StrutsParameter;
import in.bloomington.timer.list.*;
import in.bloomington.timer.bean.*;
import in.bloomington.timer.util.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TerminateJobAction extends TopAction{

    static final long serialVersionUID = 1150L;	
    static Logger logger = LogManager.getLogger(TerminateJobAction.class);
    //
    String emp_id = "", pay_period_id="",
	full_name="",
	department_id="", 
	expire_date="", source="";
    String last_pay_period_date = "", last_day_of_work = "";
    List<Document> documents = null;
    Employee emp = null;
    EmpTerminate term = null;
    String job_id = "", group_id="";
    String[] selected_job_ids = null;
    CleanUp cleanUp = null;
    JobTask job = null;
    Group group = null;
    List<JobTask> jobs = null;
    List<PayPeriod> payPeriods = null;
    List<JobTerminate> jobTerms = null;
    boolean hasMoreThanOneJob = false;
    boolean hasTempJobs = false;
    String terminateTitle = "Employee Termination Wizard";
    public String execute(){
	String ret = SUCCESS;
	String back = doPrepare("terminate.action");
	if(action.isEmpty()){
	    if(!job_id.isEmpty()){
		hasTempJobs = !hasJobWithBenefits();
	    }
	    ret = "select_jobs";
	}
	else if(action.equals("Update")){
	    if(term != null){
		back = term.findJobTerms();
		back += term.doTerminate(); 
		if(!back.isEmpty()){
		    addError(back);
		}
		term.setSubmitted_by(user);
		term.setProcess_status("Ready");
		back += term.doUpdate();
		if(!back.isEmpty()){
		    addError(back);
		}
		else {
		    addMessage("Terminated Successfully");
		}
	    }	    
	}
	else if(action.equals("Edit")){
	    if(!id.isEmpty()){
		term = new EmpTerminate(id);
		back = term.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	else if(action.startsWith("Next")){ 
	    //
	    if(selected_job_ids != null &&
	       !last_day_of_work.isEmpty()){
		getTerm();
		getEmp();
		findLastPayPeriodDate();
		if(emp_id.isEmpty()){
		    getJob(); // to get emp_id
		}
		term.setEmployee_id(emp_id);
		term.setJob_ids(selected_job_ids);
		term.setEmail(emp.getEmail());
		// term.findAllJobs();
		// term.findSupervisor();
		// term.findSupervisorPhone(envBean);
		term.setSubmitted_by(user);
		term.setSubmitted_date(Helper.getToday());
		term.setLast_pay_period_date(last_pay_period_date);
		back = term.doSave();
		if(!back.isEmpty()){
		    addError(back);
		}
		id = term.getId();
		back = findMatchingJobsInNW();
		if(back.isEmpty() && jobTerms.size() > 0){
		    term.setJobTerms(jobTerms);
		}
		else{ // no jobs found

		}
		back = term.populateOneJob(); 
		if(!back.isEmpty()){
		    addError(back);
		}
		back += term.findEmployeeAddress();
		if(!back.isEmpty()){
		    addError(back);
		}
		if(hasJobWithBenefits()){
		    back += term.findDocumentForInfo();
		    if(!back.isEmpty()){
			addError(back);
		    }
		    term.setAccrualValues();
		}
	    }
	    else{
		if(last_day_of_work.isEmpty())
		    addError("Last day of work not set");
		if(selected_job_ids == null)
		    addError("No job selected ");
		ret = "select_jobs";
		findAllJobs();
		return ret;
	    }
	}	    
	else if(action.equals("Submit")){
	    // need check
	    if(term != null){
		back = term.findJobTerms();
		back += term.doTerminate(); 
		if(!back.isEmpty()){
		    addError(back);
		}
		term.setSubmitted_by(user);
		term.setProcess_status("Ready");
		back += term.doUpdate();
		if(!back.isEmpty()){
		    addError(back);
		}
		else {
		    addMessage("Terminated Successfully");
		}
	    }
	}
	else if(action.startsWith("Send")){
	    getTerm();
	    if(term != null){
		back = term.doSelect();
		TermNotification tn = new TermNotification();
		tn.setTerm(term);
		tn.setTermination_id(term.getId());
		tn.setSender(user);
		if(activeMail){
		    back = tn.doSend(mail_host);
		    if(!back.isEmpty()){
			addError(back);
		    }
		    else {
			back = term.changeInformFlagAndCompletedStatus();
			if(!back.isEmpty()){
			    addError(back);
			}
			else
			    addMessage("Send Successfully");
			ret = "view";
		    }
		}
		else{
		    id = term.getId();
		    addMessage("Inactivve Email");
		    ret = "view";
		}
	    }
	}
	return ret;
    }
    void findLastPayPeriodDate(){
	if(!last_day_of_work.isEmpty()){
	    if(last_day_of_work.indexOf("-") > -1){
		last_day_of_work = Helper.changeDateFormat(last_day_of_work);
	    }
	    PayPeriod pp = new PayPeriod();
	    pp.setDate(last_day_of_work);
	    String back = pp.find();
	    if(back.isEmpty()){
		last_pay_period_date = pp.getEndDate();
	    }
	}
	System.err.println(" last pay period date "+last_pay_period_date);
    }
    String findMatchingJobsInNW(){
	String back = "";
	getEmp();
	if(emp != null){
	    NWEmployeeJobs nej = new NWEmployeeJobs(envBean,
						    emp.getId(),
						    emp.getEmployee_number(),
						    last_day_of_work,
						    selected_job_ids);

	    back = nej.find();
	    if(hasJobWithBenefits()){
		if(nej.hasNwJob()){
		    JobTerminate jj = nej.updateFoundJob();
		    jj.setBadge_code(emp.getId_code());
		    jj.setTerminate_id(id);
		    jj.setLast_day_of_work(last_day_of_work);
		    jj.findSupervisor();
		    jj.findSupervisorInfo(envBean);
		    back += jj.doSave();
		    if(!back.isEmpty()){
			System.err.println(" after jobterm save "+back);
		    }
		    jobTerms = new ArrayList<>();
		    jobTerms.add(jj);
		}
		else{
		    for(String  j_id:selected_job_ids){
			JobTerminate jj = new JobTerminate();
			jj.setJob_id(j_id);
			jj.setLast_day_of_work(last_day_of_work);
			jj.setBadge_code(emp.getId_code());
			jj.setTerminate_id(id);
			jj.findSupervisor();
			jj.findSupervisorInfo(envBean);
			back = jj.doSave();
			if(!back.isEmpty()){
			    System.err.println(" after jobterm save "+back);
			}
			jobTerms = new ArrayList<>();
			jobTerms.add(jj);
		    }
		}
	    }
	    else{
		List<JobTerminate> ones = nej.findMatchingJobs();
		if(ones != null){
		    jobTerms = ones;
		    for(JobTerminate jj:jobTerms){
			jj.setTerminate_id(id);
			jj.findSupervisor();
			jj.findSupervisorInfo(envBean);
			jj.setBadge_code(emp.getId_code());
			jj.setLast_day_of_work(last_day_of_work);
			jj.setBadge_code(emp.getId_code());			
			back += jj.doSave();
		    }
		    if(!back.isEmpty()){
			System.err.println(" after jobterm save "+back);
		    }
		}
		else{
		    back = "No job term found ";
		    System.err.println(" no match found ");
		}
	    }
	}
	return back;
    }
    @StrutsParameter(depth=2)
    public EmpTerminate getTerm(){
	if(term == null){
	    term = new EmpTerminate();
	    if(!id.isEmpty()){
		term.setId(id);
	    }
	}
	return term;
    }
    @StrutsParameter(depth=2)
    public void setTerm(EmpTerminate val){
	if(val != null){
	    term = val;
	}
    }
    public String getSubmitted_by_id(){
	return term.getSubmitted_by_id();
    }
    public String getEmployee_id(){
	return term.getEmployee_id();
    }
    public String getEmail(){
	return term.getEmail();
    }
    public String getFull_name(){
	return term.getFull_name();
    }
    public String getEmployment_type(){
	return term.getEmployment_type();
    }
    public String getDate_of_birth(){
	return term.getDate_of_birth();
    }
    public boolean isStarted(){
	return term.isStarted();
    }
    public boolean isPartialTermination(){
	return term.isPartialTermination();
    }
    public String getEmployee_number(){
	return term.getEmployee().getEmployee_number();
    }
    public Department getDepartment(){
	return term.getDepartment();
    }
    public boolean hasJobTerms(){
	return term.hasJobTerms();
    }
    public List<JobTerminate> getJobTerms(){
	return term.getJobTerms();
    }
    public String getEmp_address(){
	return term.getEmp_address();
    }
    public String getEmp_city(){
	return term.getEmp_city();
    }
    public String getEmp_state(){
	return term.getEmp_state();
    }
    public String getEmp_zip(){
	return term.getEmp_zip();
    }
    public String getEmp_phone(){
	return term.getEmp_phone();
    }
    public String getEmp_alt_phone(){
	return term.getEmp_alt_phone();
    }
    public String getPersonal_email(){
	return term.getPersonal_email();
    }
    public String getTermination_type(){
	return term.getTermination_type();
    }
    public String getEmail_account_action(){
	return term.getEmail_account_action();
    }
    public String getForward_email(){
	return term.getForward_email();
    }
    public String getForward_email2(){
	return term.getForward_email2();
    }
    public String getForward_email3(){
	return term.getForward_email3();
    }
    public String getForward_email4(){
	return term.getForward_email4();
    }
    public String getForward_days_cnt(){
	return term.getForward_days_cnt();
    }
    public String getDrive_action(){
	return term.getDrive_action();
    }
    public String getDrive_to_person_email(){
	return term.getDrive_to_person_email();
    }
    public String getDrive_to_shared_email(){
	return term.getDrive_to_shared_email();
    }
    public String getDrive_to_shared_email2(){
	return term.getDrive_to_shared_email2();
    }
    public String getDrive_to_shared_email3(){
	return term.getDrive_to_shared_email3();
    }
    public String getDrive_to_shared_email4(){
	return term.getDrive_to_shared_email4();
    }
    public String getCalendar_action(){
	return term.getCalendar_action();
    }
    public String getCalendar_to_email(){
	return term.getCalendar_to_email();
    }
    public String getZoom_action(){
	return term.getZoom_action();
    }
    public String getZoom_to_email(){
	return term.getZoom_to_email();
    }
    public double getPay_period_worked_hrs(){
	return term.getPay_period_worked_hrs();
    }
    public double getVac_time(){
	return term.getVac_time();
    }
    public double getComp_time(){
	return term.getComp_time();
    }
    public double getPto(){
	return term.getPto();
    }
    public String getBadge_returned(){
	return term.getBadge_returned();
    }
    public String getRemarks(){
	return term.getRemarks();
    }
    public boolean isReady(){
	return term.isReady();
    }
    
    boolean hasOneJobOnly(){
	findAllJobs();
	return jobs != null && jobs.size() == 1;
    }
    boolean haveMultipleJobsInTheSameGroup(){
	if(!job_id.isEmpty()){
	    JobTask job = new JobTask(job_id);
	    String back = job.doSelect();
	    if(back.isEmpty()){
		String group_id = job.getGroup_id();
		emp_id = job.getEmployee_id();
		JobTaskList jl = new JobTaskList();
		jl.setGroup_id(group_id);
		jl.setEmployee_id(emp_id);
		jl.setNotExpired();
		back = jl.find();
		if(back.isEmpty()){
		    List<JobTask> ones = jl.getJobs();
		    if(ones != null){
			if(ones.size() > 1){
			    jobs = ones;
			    return true;
			}
			else if(ones.size() == 1){
			    job = ones.get(0);
			}
		    }
		}
	    }
	}
	return false;
    }
    String findAllJobs(){
	String back = "";
	if(emp_id.isEmpty() && !job_id.isEmpty()){
	    JobTask job = new JobTask(job_id);
	    back = job.doSelect();
	    if(back.isEmpty()){
		emp_id = job.getEmployee_id();
	    }
	}
	if(!emp_id.isEmpty()){
	    JobTaskList jl = new JobTaskList();
	    jl.setEmployee_id(emp_id);
	    jl.setNotExpired();
	    back = jl.find();
	    if(back.isEmpty()){
		List<JobTask> ones = jl.getJobs();
		if(ones != null){
		    if(ones.size() > 0){
			jobs = ones;
			job = ones.get(0);
		    }
		}
	    }
	}
	return back;
    }    
    public boolean hasJobs(){
	if(jobs == null)
	    findAllJobs();
	return jobs != null && jobs.size() > 0;
    }
    public boolean hasMultiJobs(){
	if(jobs == null)
	    findAllJobs();
	return jobs != null && jobs.size() > 1;	
    }
    @StrutsParameter(depth=2)
    public List<JobTask> getJobs(){
	return jobs;
    }
    @StrutsParameter(depth=2)
    public JobTask getJob(){
	if(job == null && jobs != null){
	    job = jobs.get(0); // we need one
	    group = job.getGroup();
	}
	else if(!job_id.isEmpty()){
	    JobTask one = new JobTask(job_id);
	    String back = one.doSelect();
	    if(back.isEmpty()){
		job = one;
		emp_id = job.getEmployee_id();
	    }
	}
	else if(selected_job_ids != null){
	    job_id = selected_job_ids[0];
	    JobTask one = new JobTask(job_id);
	    String back = one.doSelect();
	    if(back.isEmpty()){
		job = one;
		emp_id = job.getEmployee_id();
	    }	    
	}
	return job;
    }
    public boolean hasJobWithBenefits(){
	getJob();
	if(job != null){
	   SalaryGroup sg = job.getSalaryGroup();
	   if(sg != null){
	       if(sg.isTemporary() ||
		  sg.isSeasonal() ||
		  sg.isPartTime()) return false;
	       else return true;
	   }
	}
	return false;
    }
    public boolean hasGroupInfo(){
	getGroup();
	return group != null;
    }
    public Group getGroup(){
	if(group == null){
	    getJob();
	}
	return group;
    }
    @StrutsParameter(depth=2)
    public void setSelected_job_id(String[] vals){
	if(vals != null){
	    selected_job_ids = vals;
	}
    }
    public String getTermiateTitle(){
	return terminateTitle;
    }
    public String getDepartment_id(){
	return department_id;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)
    public void setJob_id(String val){
	if(val != null && !val.isEmpty())		
	    job_id = val;
    }
    @StrutsParameter(depth=1)
    public void setGroup_id(String val){
	if(val != null && !val.isEmpty())		
	    group_id = val;
    }
    public String getJob_id(){
	return job_id;
    }
    public String getGroup_id(){
	return group_id;
    }
    @StrutsParameter(depth=2)
    public Employee getEmp(){
	if(emp == null){
	    if(emp_id.isEmpty()){
		getJob();
		if(job != null){
		    emp = job.getEmployee();
		}
	    }
	    else if(!emp_id.isEmpty()){
		Employee one = new Employee(emp_id);
		String back = one.doSelect();
		if(back.isEmpty()){
		    emp = one;
		}
	    }
	}
	return emp;
    }
    @StrutsParameter(depth=1)
    public void setEmp_id(String val){
	if(val != null && !val.isEmpty())		
	    emp_id = val;
    }
    public String getEmp_id(){
	return emp_id;
    }
    @StrutsParameter(depth=1)
    public void setLast_pay_period_date(String val){
	if(val != null && !val.isEmpty() && !val.equals("-1")){
	    if(val.indexOf("-") > 0){
		last_pay_period_date = Helper.changeDateFormat(val);
	    }
	    else{
		last_pay_period_date = val;
	    }
	}
    }
    @StrutsParameter(depth=1)
    public void setLast_day_of_work(String val){
	if(val != null && !val.isEmpty())		
	    last_day_of_work = val;
    }
    @StrutsParameter(depth=1)
    public void setSource(String val){
	if(val != null && !val.isEmpty())		
	    source = val;
    }
    public String getLast_day_of_work(){
	return last_day_of_work;
    }
    public String getLast_pay_period_date(){
	return last_pay_period_date;
    }
    @StrutsParameter(depth=2)
    public List<PayPeriod> getPayPeriods(){
	if(payPeriods == null){
	    PayPeriodList tl = new PayPeriodList();
	    tl.setAheadPeriods(4);
	    tl.setLimit("10");
	    String back = tl.find();
	    if(back.isEmpty()){
		List<PayPeriod> ones = tl.getPeriods();
		if(ones != null && ones.size() > 0){
		    payPeriods = ones;
		}
	    }
	}
	return payPeriods;
    }
    @Override  
    public void withSession(Map<String, Object> map) {  
	sessionMap=map;  
    }
    @Override  	
    public void withServletContext(ServletContext ctx) {  
        this.ctx = ctx;  
    }    
}





































