package in.bloomington.timer.action;

/**
 * @copyright Copyright (C) 2014-2016 City of Bloomington, Indiana. All rights reserved.
 * @license http://www.gnu.org/copyleft/gpl.html GNU/GPL, see LICENSE.txt
 * @author W. Sibo <sibow@bloomington.in.gov>
 */
import java.util.*;
import java.io.*;
import java.text.*;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletContext;
import org.apache.struts2.ServletActionContext;  
import org.apache.struts2.action.SessionAware;
import org.apache.struts2.action.ServletContextAware;
import org.apache.struts2.interceptor.parameter.StrutsParameter;
import in.bloomington.timer.list.*;
import in.bloomington.timer.bean.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ShiftTimeAction extends TopAction{

    static final long serialVersionUID = 1800L;	
    static Logger logger = LogManager.getLogger(ShiftTimeAction.class);
    //
    ShiftTime shift = null;
    List<ShiftTime> shifts = null;
    List<Group> groups = null;
    List<HourCode> hourCodes = null;
    List<PayPeriod> payPeriods = null;
    List<Department> departments = null;
    String department_id = "", group_id="";
    String shiftsTitle = "Current shift times";
    Department department = null;
    public String execute(){
	String ret = SUCCESS;
	String back = doPrepare("shiftTime.action");
	if(!back.isEmpty()){
	    return back;
	}
	getShift();
	if(action.equals("Save")){
	    getUser();
	    shift.setAdded_by_id(user.getId());
	    back = shift.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Added Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    getUser();
	    shift.setAdded_by_id(user.getId());						
	    back = shift.doUpdate();
	    Group group = shift.getGroup();
	    department_id = group.getDepartment_id();
	    if(!back.isEmpty()){
		addError(back);								
	    }
	    else{
		addMessage("Added Successfully");
	    }
	}
	else if(action.startsWith("Process")){
	    shift.doSelect();
	    getUser();
	    shift.setAdded_by_id(user.getId());
	    back = shift.doProcess();
	    Group group = shift.getGroup();
	    department_id = group.getDepartment_id();						
	    if(!back.isEmpty()){
		addError(back);								
	    }
	    else{
		addMessage("Times Added Successfully");
	    }
	}				
	else{		
	    if(!id.isEmpty()){
		back = shift.doSelect();
		Group group = shift.getGroup();
		department_id = group.getDepartment_id();
		if(!back.isEmpty()){
		    addError(back);
		}								
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=2)
    public ShiftTime getShift(){ 
	if(shift == null){
	    shift = new ShiftTime();
	    shift.setId(id);
	}		
	return shift;
    }
    @StrutsParameter(depth=2)
    public void setShift(ShiftTime val){
	if(val != null){
	    shift = val;
	}
    }
    @StrutsParameter(depth=1)
    public void setGroup_id(String val){
	if(val != null && !val.equals("-1")){
	    group_id = val;
	}
    }
    @StrutsParameter(depth=1)
    public void setDepartment_id(String val){
	if(val != null && !val.equals("-1")){
	    department_id = val;
	}
    }
    public String getId_compound(){
	return shift.getId_compound();
    }
    public String getStartTime(){
	return shift.getStartTime();
    }
    public String getEndTime(){
	return shift.getEndTime();
    }
    public String getHours(){
	return shift.getHours();
    }
    public String getAmount(){
	return shift.getAmount();
    }
    public String getDate(){
	return "";
    }
    public String getDates(){
	return shift.getDates();
    }
    public String getAddedTime(){
	return shift.getAddedTime();
    }
    public Employee getAddedBy(){
	return shift.getAddedBy();
    }
    public boolean getProcessed(){
	return shift.getProcessed();
    }
    
    public boolean hasDepartment(){
	return !department_id.isEmpty();
    }
    public String getDepartment_id(){
	if(department_id.isEmpty()){
	    return "-1";
	}
	return department_id;
    }
    @StrutsParameter(depth=1)
    public void setDate(String val){

    }		
    public String getShiftsTitle(){
	return shiftsTitle;
    }

    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=2)
    public List<ShiftTime> getShifts(){
	if(shifts == null){
	    ShiftTimeList tl = new ShiftTimeList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<ShiftTime> ones = tl.getShifts();
		if(ones != null && ones.size() > 0){
		    shifts = ones;
		}
	    }
	}
	return shifts;
    }
    //
    // if department Id is set
    public boolean hasGroups(){
	getGroups();
	return groups != null  && groups.size() > 0;
    }
    @StrutsParameter(depth=2)
    public List<Group> getGroups(){
	if(groups == null){
	    if(!department_id.isEmpty()){
		GroupList gsl = new GroupList();
		gsl.setDepartment_id(department_id);
		String back = gsl.find();
		if(back.isEmpty()){
		    List<Group> ones = gsl.getGroups();
		    if(ones != null && ones.size() > 0){
			groups = ones;
		    }
		}
	    }
	}
	return groups;
    }
    @StrutsParameter(depth=2)
    public Department getDepartment(){
	if(department == null && !department_id.isEmpty()){
	    Department one = new Department(department_id);
	    String back = one.doSelect();
	    if(back.isEmpty()){
		department = one;
	    }
	}
	return department;
    }
    @StrutsParameter(depth=2)
    public List<Department> getDepartments(){
	if(departments == null){
	    DepartmentList gsl = new DepartmentList();
	    gsl.ignoreSpecialDepts();
	    String back = gsl.find();
	    if(back.isEmpty()){
		List<Department> ones = gsl.getDepartments();
		if(ones != null && ones.size() > 0){
		    departments = ones;
		}
	    }
	}
	return departments;
    }
    @StrutsParameter(depth=2)
    public List<HourCode> getHourCodes(){
	if(hourCodes == null){
	    HourCodeList gsl = new HourCodeList();
	    gsl.setDefaultRegularOnly();
	    gsl.setIncludeHolidays();
	    gsl.setIncludeMonetary();
	    String back = gsl.find();
	    if(back.isEmpty()){
		List<HourCode> ones = gsl.getHourCodes();
		if(ones != null && ones.size() > 0){
		    hourCodes = ones;
		}
	    }
	}
	return hourCodes;
    }
    @StrutsParameter(depth=2)
    public List<PayPeriod> getPayPeriods(){
	if(payPeriods == null){
	    PayPeriodList gsl = new PayPeriodList();
	    gsl.setTwoPeriodsAheadOnly();
	    gsl.setLimit("4");
	    String back = gsl.find();
	    if(back.isEmpty()){
		List<PayPeriod> ones = gsl.getPeriods();
		if(ones != null && ones.size() > 0){
		    payPeriods = ones;
		}
	    }
	}
	return payPeriods;
    }		
    public boolean hasShifts(){
	getShifts();
	return shifts != null && shifts.size() > 0;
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





































