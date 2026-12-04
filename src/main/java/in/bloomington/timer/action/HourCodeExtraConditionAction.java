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


public class HourCodeExtraConditionAction extends TopAction{

    static final long serialVersionUID = 850L;	
    static Logger logger = LogManager.getLogger(HourCodeExtraConditionAction.class);
    //
    HourCodeExtraCondition hourcodeCondition = null;
    List<HourCodeExtraCondition> conditions = null;
    String hourcodeConditionsTitle = "Earn Code Extra Restrictions";
    List<HourCode> hourcodes = null;
    List<SalaryGroup> salaryGroups = null;
    // associate types
    String[] types = new String[]{"Regular","Used","Earned","Overtime","Unpaid","Monetary","Call Out","Other"}; 
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("hourCodeExtraCondition.action");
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
	else if(action.startsWith("Delete")){
	    back = hourcodeCondition.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id = "";
		hourcodeCondition = new HourCodeExtraCondition();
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
    public String getHourCode_id(){
	return hourcodeCondition.getHourCode_id();
    }
    public int getTimesPerDay(){
	return hourcodeCondition.getTimesPerDay();
    }
    public double getMaxTotalPerYear(){
	return hourcodeCondition.getMaxTotalPerYear();
    }
    public String getHourCodeAssociateType(){
	return hourcodeCondition.getHourCodeAssociateType();
    }
    public boolean getDefaultValueFixed(){
	return hourcodeCondition.getDefaultValueFixed();
    }
    public boolean getInactive(){
	return hourcodeCondition.getInactive();
    }
    @StrutsParameter(depth=2)    
    public HourCodeExtraCondition getHourcodeCondition(){
	if(hourcodeCondition == null){
	    hourcodeCondition = new HourCodeExtraCondition(id);
	}
	return hourcodeCondition;
						
    }
    @StrutsParameter(depth=2)    
    public void setHourcodeExtraCondition(HourCodeExtraCondition val){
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
    public List<HourCodeExtraCondition> getConditions(){
	if(conditions == null){
	    HourCodeExtraConditionList tl = new HourCodeExtraConditionList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<HourCodeExtraCondition> ones = tl.getConditions();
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
    public List<SalaryGroup> getSalaryGroups(){
	if(salaryGroups == null){
	    SalaryGroupList tl = new SalaryGroupList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<SalaryGroup> ones = tl.getSalaryGroups();
		if(ones != null && ones.size() > 0){
		    salaryGroups = ones;
		}
	    }
	}
	return salaryGroups;
    }
    @StrutsParameter(depth=2)    
    public String[] getTypes(){
	return types;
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





































