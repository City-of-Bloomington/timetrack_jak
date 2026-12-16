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
import in.bloomington.timer.schedule.*;
import in.bloomington.timer.handler.*;
//import in.bloomington.timer.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EmployeesUpdateScheduleAction extends TopAction{

    static final long serialVersionUID = 3850L;	
    static Logger logger =
	LogManager.getLogger(EmployeesUpdateScheduleAction.class);
    //
    String employeesUpdateSchedulesTitle = "Employees Update Schedules";
    QuartzMisc quartzMisc = null;
    EmployeesUpdateScheduler schedular = null;
    List<EmployeesLog> employeesLogs = null;
    String prev_date="", next_date="", date="";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("employeesUpdate.action");
	if(!back.isEmpty()){
	    return back;
	}
	prepareSchedular();				
	if(action.equals("Schedule")){
	    back = doClean();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    try{
		back = schedular.run();
		if(!back.isEmpty()){
		    addError(back);
		}
		else{
		    if(quartzMisc != null){
			prev_date = quartzMisc.getPrevScheduleDate();
			if(prev_date.startsWith("1969")) // 0 cuases 1969 schedule date
			    prev_date = "No Previous date found";
			next_date = quartzMisc.getNextScheduleDate();
		    }
		    addMessage("Scheduled Successfully");										
		}
	    }catch(Exception ex){
		addActionError(""+ex);
	    }
	}
	else if(action.startsWith("Submit")){
	    HandleEmployeesUpdate handle = new HandleEmployeesUpdate();
	    back = handle.process();
	    if(!back.isEmpty()){
		addActionError(back);
		addError(back);
	    }
	    else{
		addMessage("Submitted Successfully");								
	    }
	}
	else if(action.startsWith("Add")){
	    HandleEmployeesUpdate handle = new HandleEmployeesUpdate();
	    back = handle.process2();
	    if(!back.isEmpty()){
		addActionError(back);
		addError(back);
	    }
	    else{
		addMessage("Submitted Successfully");								
	    }
	}				
	return ret;
    }
    private void prepareSchedular(){
	String msg = "";
	if(date.isEmpty()){
	    // if no date is set we find the current pay period
	    PayPeriodList ppl = new PayPeriodList();
	    ppl.setLastPayPeriod();
	    msg = ppl.find();
	    if(msg.isEmpty()){
		List<PayPeriod> ones = ppl.getPeriods();
		if(ones != null && ones.size() > 0){
		    PayPeriod pp = ones.get(0);
		    String end_date = pp.getEnd_date();
		    date = Helper.getDateAfter(end_date, 5); // 5 days after
		}
	    }
	}
	if(!date.isEmpty()){
	    schedular = new EmployeesUpdateScheduler(envBean, date);
	}
	quartzMisc = new QuartzMisc("empupdates");
	msg = quartzMisc.findScheduledDates();
	if(msg.isEmpty()){
	    prev_date = quartzMisc.getPrevScheduleDate();
	    if(prev_date.startsWith("1969")) // 0 cuases 1969 schedule date
		prev_date = "No Previous date found";
	    next_date = quartzMisc.getNextScheduleDate();
	}				
    }
    private String doClean(){
	String msg = "";
	if(quartzMisc != null){
	    msg = quartzMisc.doClean();
	}
	return msg;
    }
    public String getEmployeesUpdateSchedularsTitle(){
				
	return employeesUpdateSchedulesTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)
    public void setDate(String val){
	if(val != null && !val.isEmpty())		
	    date = val;
    }
    public String getDate(){
	return date;
    }
    public String getPrev_date(){
	return prev_date;
    }
    public String getNext_date(){
	return next_date;
    }
    public boolean hasPrevDates(){
	return !prev_date.isEmpty();
    }
    public boolean hasEmployeesLogs(){
	getEmployeesLogs();
	return employeesLogs != null && employeesLogs.size() > 0;
    }
    @StrutsParameter(depth=2)
    public List<EmployeesLog> getEmployeesLogs(){
	if(employeesLogs == null){
	    EmployeesLogList ell = new EmployeesLogList();
	    String back = ell.find();
	    if(back.isEmpty()){
		List<EmployeesLog> logs = ell.getLogs();
		if(logs != null){
		    employeesLogs = logs;
		}
	    }
	}
	return employeesLogs;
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





































