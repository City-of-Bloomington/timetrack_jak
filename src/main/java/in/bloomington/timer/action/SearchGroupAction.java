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

public class SearchGroupAction extends TopAction{

    static final long serialVersionUID = 1800L;	
    static Logger logger = LogManager.getLogger(SearchGroupAction.class);
    //
    GroupList grplst = null;
    String groupsTitle = "Current Groups";
    List<Group> groups = null;
    List<Type> departments = null;
    public String execute(){
	String ret = SUCCESS;
	String back = doPrepare();
	if(!back.isEmpty()){
	    return back;
	}
	getGrplst();
	if(!action.isEmpty()){
	    back = grplst.find();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		List<Group> ones = grplst.getGroups();
		if(ones != null && ones.size() > 0){
		    groups = ones;
		    groupsTitle = " Found "+groups.size()+" groups";
		    addMessage("Found "+groups.size()+" groups");
		}
		else{
		    addMessage("No match found");
		    groupsTitle = "No match found";
		}
	    }
	}
	getGrplst();
	return ret;
    }
    public String getName(){
	return grplst.getName();
    }
    public String getDepartment_id(){
	return grplst.getDepartment_id();
    }
    public String getActive_status(){
	return grplst.getActive_status();
    }
    public String getPending_accrual_status(){
	return grplst.getPending_accrual_status();
    }
    public String getClock_status(){
	return grplst.getClock_status();
    }
    public boolean getIncludeInAutoBatch(){
	return grplst.getIncludeInAutoBatch();
    }    
    @StrutsParameter(depth=2)       
    public GroupList getGrplst(){ 
	if(grplst == null){
	    grplst = new GroupList();
	}		
	return grplst;
    }
    @StrutsParameter(depth=3)   
    public void setGrplst(GroupList val){
	if(val != null){
	    grplst = val;
	}
    }

    public String getGroupsTitle(){
	return groupsTitle;
    }
    @StrutsParameter(depth=1)   
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    public boolean hasGroups(){
	return groups != null && groups.size() > 0;
    }
    @StrutsParameter(depth=3)
    public List<Group> getGroups(){
	return groups;
    }
    @StrutsParameter(depth=3)    
    public List<Type> getDepartments(){
	if(departments == null){
	    TypeList tl = new TypeList();
	    tl.setTable_name("departments");
	    tl.setActiveOnly();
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
    @Override  
    public void withSession(Map<String, Object> map) {  
	sessionMap=map;  
    }
    @Override  	
    public void withServletContext(ServletContext ctx) {  
        this.ctx = ctx;  
    }    		
}





































