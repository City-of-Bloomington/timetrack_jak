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

public class DeptAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(DeptAction.class);
    //
    // default department
    String deptsTitle = "Departments";
    Department department = null;
    List<Department> departments = null;
    List<Group> groups = null;
    List<Employee> employees = null;
    List<DepartmentEmployee> departmentEmployees = null;		
    public String execute(){
	String ret = SUCCESS;
	
	String back = canProceed("dept.action");
	if(!back.isEmpty()){
	    return back;
	}
	getDepartment();
	if(action.equals("Save")){
	    back = department.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
		id = department.getId();
	    }
	}				
	else if(action.startsWith("Save")){
	    back = department.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id = department.getId();
		addMessage("Saved Successfully");
	    }
	}
	else if(action.equals("Edit")){
	    if(!id.isEmpty()){
		back = department.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	else{		
	    if(!id.isEmpty()){
		back = department.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
		ret = "view";
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=2)
    public Department getDepartment(){
	if(department == null){
	    department = new Department();
	    department.setId(id);
	}
	return department;
						
    }
    @StrutsParameter(depth=2)
    public void setDepartment(Department val){
	if(val != null){
	    department = val;
	}
    }
    
    public String getDeptsTitle(){
				
	return deptsTitle;
    }
    public String getName(){
	return department.getName();
    }
    public String getDescription(){
	return department.getDescription();
    }    
    public String getLdap_name(){
	return department.getLdap_name();
    }
    public String getRef_id(){
	return department.getRef_id();
    }
    public boolean getInactive(){
	return department.getInactive();
	    
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=2)
    public List<Department> getDepartments(){
	if(departments == null){
	    DepartmentList tl = new DepartmentList();
	    tl.setActiveOnly();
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
    @StrutsParameter(depth=2)
    public List<Group> getGroups(){
	if(department != null && !department.getId().isEmpty()){
	    GroupList gl = new GroupList();
	    gl.setDepartment_id(department.getId());
	    String back = gl.find();
	    if(back.isEmpty()){
		List<Group> ones = gl.getGroups();
		if(ones != null && ones.size() > 0){
		    groups = ones;
		}
	    }
	}
	return groups;
    }
    @StrutsParameter(depth=2)
    public List<Employee> getEmployees(){
	if(employees == null && !id.isEmpty()){
	    EmployeeList tl = new EmployeeList();
	    tl.setDepartment_id(id);
	    // tl.setActiveOnly();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Employee> ones = tl.getEmployees();
		if(ones != null && ones.size() > 0){
		    employees = ones;
		}
	    }
	}
	return employees;
    }
    @StrutsParameter(depth=2)
    public List<DepartmentEmployee> getDepartmentEmployees(){
	if(departmentEmployees == null && !id.isEmpty()){
	    DepartmentEmployeeList tl = new DepartmentEmployeeList();
	    tl.setDepartment_id(id);
	    String back = tl.find();
	    if(back.isEmpty()){
		List<DepartmentEmployee> ones = tl.getDepartmentEmployees();
		if(ones != null && ones.size() > 0){
		    departmentEmployees = ones;
		}
	    }
	}
	return departmentEmployees;
    }
    public boolean hasDepartmentEmployees(){
	getDepartmentEmployees();
	return departmentEmployees != null && departmentEmployees.size() > 0;
    }
    public boolean hasEmployees(){
	getEmployees();
	return employees != null && employees.size() > 0;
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





































