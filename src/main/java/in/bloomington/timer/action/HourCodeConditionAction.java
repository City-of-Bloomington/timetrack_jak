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
import in.bloomington.timer.bean.*;
import in.bloomington.timer.list.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class HourCodeConditionAction extends TopAction{

    static final long serialVersionUID = 850L;	
    static Logger logger = LogManager.getLogger(HourCodeConditionAction.class);
    //
    HourCodeCondition hourcodeCondition = null;
    List<HourCodeCondition> conditions = null;
    String hourcodeConditionsTitle = "Current Earn Code Restrictions";
    List<HourCode> hourcodes = null;
    List<Type> departments = null;
    List<Type> salaryGroups = null;
    List<Group> groups = null;
    String department_id = "";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("hourCodeCondition.action");
	if(!back.isEmpty()){
	    return back;
	}
	getHourcodeCondition();
	if(action.equals("Save")){
	    back = hourcodeCondition.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Added Successfully");
		id = hourcodeCondition.getId();
	    }
	}				
	else if(action.startsWith("Save")){
	    back = hourcodeCondition.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}
	if(action.equals("Delete")){
	    back = hourcodeCondition.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id = "";
		hourcodeCondition = new HourCodeCondition();
	    }
	}	
	else{		
	    if(!id.isEmpty()){
		back = hourcodeCondition.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}								
	    }
	}
	return ret;
    }
    public String getHour_code_id(){
	return hourcodeCondition.getHour_code_id();
    }
    public String getGroup_id(){
	return hourcodeCondition.getGroup_id();
    }
    public String getSalary_group_id(){
	return hourcodeCondition.getSalary_group_id();
    }
    public boolean getInactive(){
	return hourcodeCondition.getInactive();
    }
    @StrutsParameter(depth=2)            
    public void setInactive(boolean val){
	hourcodeCondition.setInactive(val);
    }
    @StrutsParameter(depth=2)            
    public void setGroup_id(String val){
	hourcodeCondition.setGroup_id(val);
    }
    @StrutsParameter(depth=2)            
    public void setSalary_group_id(String val){
	hourcodeCondition.setSalary_group_id(val);
    }
    @StrutsParameter(depth=2)            
    public void setHour_code_id(String val){
	hourcodeCondition.setHour_code_id(val);
    }    
    @StrutsParameter(depth=2)        
    public HourCode getHourCode(){
	return hourcodeCondition.getHourCode();
    }
    @StrutsParameter(depth=2)    
    public HourCodeCondition getHourcodeCondition(){
	if(hourcodeCondition == null){
	    hourcodeCondition = new HourCodeCondition(id);
	}
	return hourcodeCondition;
						
    }

    @StrutsParameter(depth=2)    
    public void setHourcodeCondition(HourCodeCondition val){
	if(val != null){
	    hourcodeCondition = val;
	}
    }
    public String getHourcodeConditionsTitle(){
	return hourcodeConditionsTitle;
    }
    @StrutsParameter(depth=1)    
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=2)    
    public void setDepartment_id(String val){
	if(val != null && !val.equals("-1"))		
	    department_id = val;
	hourcodeCondition.setDepartment_id(val);
    }
    
    public String getDepartment_id(){
	department_id = hourcodeCondition.getDepartment_id();
	if(department_id.isEmpty()){
	    return "-1";
	}
	return department_id;
    }
    @StrutsParameter(depth=2)    
    public List<HourCodeCondition> getConditions(){
	if(conditions == null){
	    HourCodeConditionList tl = new HourCodeConditionList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<HourCodeCondition> ones = tl.getConditions();
		if(ones != null && ones.size() > 0){
		    conditions = ones;
		}
	    }
	}
	return conditions;
    }
    public boolean hasConditions(){
	getConditions();
	return conditions != null;
    }
    @StrutsParameter(depth=2)    
    public List<HourCode> getHourcodes(){
	if(hourcodes == null){
	    HourCodeList tl = new HourCodeList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<HourCode> ones = tl.getHourCodes();
		if(ones != null && ones.size() > 0){
		    hourcodes = ones;
		}
	    }
	}
	return hourcodes;
    }
    @StrutsParameter(depth=2)    
    public List<Type> getDepartments(){
	if(departments == null){
	    TypeList tl = new TypeList("departments");
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Type> ones = tl.getTypes();
		if(ones != null && ones.size() > 0){
		    departments = ones;
		}
	    }
	}
	return departments;
    }
    @StrutsParameter(depth=2)    
    public List<Type> getSalaryGroups(){
	if(salaryGroups == null){
	    TypeList tl = new TypeList("salary_groups");
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Type> ones = tl.getTypes();
		if(ones != null && ones.size() > 0){
		    salaryGroups = ones;
		}
	    }
	}
	return salaryGroups;
    }
    @StrutsParameter(depth=2)    
    public List<Group> getGroups(){
	if(groups == null){
	    GroupList tl = new GroupList();
	    if(department_id.isEmpty()){
		getHourcodeCondition();
		department_id = hourcodeCondition.getDepartment_id();
	    }
	    if(!(department_id.isEmpty() || department_id.equals("-1"))){
		tl.setDepartment_id(department_id);
	    }
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Group> ones = tl.getGroups();
		if(ones != null && ones.size() > 0){
		    groups = ones;
		}
	    }
	}
	return groups;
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





































