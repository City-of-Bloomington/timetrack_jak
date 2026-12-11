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

public class SalaryGroupAction extends TopAction{

    static final long serialVersionUID = 1810L;	
    static Logger logger = LogManager.getLogger(SalaryGroupAction.class);
    List<SalaryGroup> salaryGroups = null;
    //
    SalaryGroup salaryGroup = null;
    List<HourCode> hourCodes = null;
    final static String[] excess_types = {"Weekly","Daily","Pay Period","Other"};
    String salaryGroupsTitle = "Workflow Actions";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("salaryGroup.action");
	if(!back.isEmpty()){
	    return back;
	}
	getSalaryGroup();
	if(action.equals("Save")){
	    back = salaryGroup.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
		id = salaryGroup.getId();
	    }
	}				
	else if(action.startsWith("Save")){
	    back = salaryGroup.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = salaryGroup.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id = "";
		salaryGroup = new SalaryGroup();
	    }
	}	
	else{		
	    if(!id.isEmpty()){
		back = salaryGroup.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getName(){
	return salaryGroup.getName();
    }
    public String getDescription(){
	return salaryGroup.getDescription();
    }
    public String getDefault_regular_id(){
	return salaryGroup.getDefault_regular_id();
    }
    public String getExcess_culculation(){
	return salaryGroup.getExcess_culculation();
    }
    public boolean getInactive(){
	return salaryGroup.getInactive();
    }    
    @StrutsParameter(depth=2)
    public SalaryGroup getSalaryGroup(){ 
	if(salaryGroup == null){
	    salaryGroup = new SalaryGroup(id);
	}		
	return salaryGroup;
    }
    @StrutsParameter(depth=2)
    public void setSalaryGroup(SalaryGroup val){
	if(val != null){
	    salaryGroup = val;
	}
    }

    public String getSalaryGroupsTitle(){
	return salaryGroupsTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }

    public boolean hasSalaryGroups(){
	getSalaryGroups();
	return salaryGroups != null && salaryGroups.size() > 0;
    }
    @StrutsParameter(depth=2)
    public List<SalaryGroup> getSalaryGroups(){
	//
	SalaryGroupList gml = new SalaryGroupList();
	String back = gml.find();
	if(back.isEmpty()){
	    List<SalaryGroup> ones = gml.getSalaryGroups();
	    if(ones != null && ones.size() > 0){
		salaryGroups = ones;
	    }
	}
	return salaryGroups;
    }
    @StrutsParameter(depth=2)
    public List<HourCode> getHourCodes(){
	//
	HourCodeList gml = new HourCodeList();
	gml.setDefaultRegularOnly();
	String back = gml.find();
	if(back.isEmpty()){
	    List<HourCode> ones = gml.getHourCodes();
	    if(ones != null && ones.size() > 0){
		hourCodes = ones;
	    }
	}
	return hourCodes;
    }
    @StrutsParameter(depth=2)
    public String[] getExcessTypes(){
	return excess_types;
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





































