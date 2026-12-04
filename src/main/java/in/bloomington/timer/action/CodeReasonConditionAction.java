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


public class CodeReasonConditionAction extends TopAction{

    static final long serialVersionUID = 850L;	
    static Logger logger = LogManager.getLogger(CodeReasonConditionAction.class);
    //
    CodeReasonCondition condition = null;
    List<CodeReasonCondition> conditions = null;
    String conditionsTitle = "Current code reason restrictions";
    List<HourCode> hourcodes = null;
    List<Type> departments = null;
    List<Type> salaryGroups = null;
    List<Group> groups = null;
    List<EarnCodeReason> reasons = null;		
    String department_id = "";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("codeReason.action");
	if(!back.isEmpty()){
	    return back;
	}
	getCondition();
	if(action.equals("Save")){
	    back = condition.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Added Successfully");
		id = condition.getId();
	    }
	}				
	else if(action.startsWith("Save")){
	    back = condition.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = condition.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		condition = new CodeReasonCondition();
		id="";
	    }
	}				
	else{		
	    if(!id.isEmpty()){
		back = condition.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}								
	    }
	}
	return ret;
    }
    public String getReason_id(){
	return condition.getReason_id();
    }
    public String getHour_code_id(){
	return condition.getHour_code_id();
    }
    public String getSalary_group_id(){
	return condition.getSalary_group_id();
    }
    public String getGroup_id(){
	return condition.getGroup_id();
    }
    public boolean getInactive(){
	return condition.getInactive();
    }
    @StrutsParameter(depth=2)
    public CodeReasonCondition getCondition(){
	if(condition == null){
	    condition = new CodeReasonCondition(id);
	}
	return condition;
						
    }
    @StrutsParameter(depth=2)
    public void setCondition(CodeReasonCondition val){
	if(val != null){
	    condition = val;
	}
    }
    public String getconditionsTitle(){
	return conditionsTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)
    public void setDepartment_id(String val){
	if(val != null && !val.equals("-1"))		
	    department_id = val;
    }
    public String getDepartment_id(){
	department_id = condition.getDepartment_id();
	if(department_id.isEmpty()){
	    return "-1";
	}
	return department_id;
    }
    @StrutsParameter(depth=2)
    public List<CodeReasonCondition> getConditions(){
	if(conditions == null){
	    CodeReasonConditionList tl = new CodeReasonConditionList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<CodeReasonCondition> ones = tl.getConditions();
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
	    tl.setEarnTypesOnly(); // only earned or overtime
	    tl.setRecord_method("Time");
	    tl.setActiveOnly();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<HourCode> ones = tl.getHourCodes();
		if(ones != null && ones.size() > 0){
		    hourcodes = ones;
		}
	    }
	    tl = new HourCodeList();
	    back = tl.lookForCommutes();
	    if(back.isEmpty()){
		List<HourCode> ones = tl.getHourCodes();
		if(ones != null && ones.size() > 0){
		    if(hourcodes != null)
			hourcodes.addAll(ones);
		    else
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
		getCondition();
		department_id = condition.getDepartment_id();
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
    public boolean hasReasons(){
	getReasons();
	return reasons != null;
    }
    @StrutsParameter(depth=2)
    public List<EarnCodeReason> getReasons(){
	if(reasons == null){
	    EarnCodeReasonList tl = new EarnCodeReasonList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<EarnCodeReason> ones = tl.getReasons();
		if(ones != null && ones.size() > 0){
		    reasons = ones;
		}
	    }
	}
	return reasons;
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





































