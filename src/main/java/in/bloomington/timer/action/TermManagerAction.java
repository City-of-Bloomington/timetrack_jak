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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TermManagerAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(TermManagerAction.class);
    //
    String termManagersTitle = "Termination Managers";
    List<Department> departments = null;
    TermManager manager = null;
    List<TermManager> managers = null;
    String department_id = "", type="activeOnly";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("termManager.action");
	if(!back.isEmpty()){
	    return back;
	}
	getManager();
	if(action.equals("Save")){
	    back = manager.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
		id = manager.getId();
	    }
	}				
	else if(action.startsWith("Save")){
	    back = manager.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Updated Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = manager.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id = "";
		manager = new TermManager();
	    }
	}	
	else{		
	    if(!id.isEmpty()){
		back = manager.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getDepartment_id(){
	if(department_id.isEmpty()){
	    department_id = manager.getDepartment_id();
	}
	return department_id;
    }
    public String getEmpName(){
	return manager.getEmpName();
    }
    public String getEmployee_id(){
	return manager.getEmployee_id();
    }
    public boolean getInactive(){
	return manager.getInactive();
    }
    @StrutsParameter(depth=2)
    public TermManager getManager(){
	if(manager == null){
	    manager = new TermManager();
	    manager.setId(id);
	}
	return manager;
						
    }
    @StrutsParameter(depth=2)
    public void setManager(TermManager val){
	if(val != null){
	    manager = val;
	}
    }
    @StrutsParameter(depth=2)
    public List<Department> getDepartments(){
	if(departments == null){
	    DepartmentList tl = new DepartmentList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Department> ones = tl.getDepartments();
		if(ones != null && ones.size() > 0){
		    departments = ones;
		}
	    }
	}
	return departments;
    }
    public String getTermManagersTitle(){
	return termManagersTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    public boolean hasManagers(){
	getManagers();
	return managers != null && managers.size() > 0;
    }
    @StrutsParameter(depth=3)
    public List<TermManager> getManagers(){
	if(managers == null){
	    TermManagerList tl = new TermManagerList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<TermManager> ones = tl.getManagers();
		if(ones != null && ones.size() > 0){
		    managers = ones;
		}
	    }
	}
	return managers;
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





































