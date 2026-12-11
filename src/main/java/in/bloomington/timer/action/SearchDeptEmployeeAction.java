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

public class SearchDeptEmployeeAction extends TopAction{

    static final long serialVersionUID = 1800L;	
    static Logger logger = LogManager.getLogger(SearchDeptEmployeeAction.class);
    //
    DepartmentEmployeeList deptEmpLst = null;
    String deptEmployeesTitle = "Department Employees";
    List<DepartmentEmployee> departmentEmployees = null;
    List<Type> departments = null;
    String department_id = "";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("departmentEmployee.action");
	if(!back.isEmpty()){
	    return back;
	}
	getDeptEmpLst();
	if(!action.isEmpty()){
	    back = deptEmpLst.find();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		List<DepartmentEmployee> ones = deptEmpLst.getDepartmentEmployees();
								
		if(ones != null){
		    if(ones.size() > 1){
			departmentEmployees = ones;
			addMessage("Found "+departmentEmployees.size()+" department employees");
		    }
		    else if(ones.size() == 1){
			String id = ones.get(0).getId();
			try{
			    HttpServletResponse res = ServletActionContext.getResponse();
			    String str = "departmentEmployee.action?id="+id;
			    res.sendRedirect(str);
			}catch(Exception ex){
			    System.err.println(ex);
														
			}	
		    }
		}
		else{
		    addMessage("No match found");
		}
	    }
	}
	return ret;
    }
    public String getEmp_id(){
	return deptEmpLst.getEmployee_id();
    }
    public String getName(){
	return deptEmpLst.getName();
    }
    @StrutsParameter(depth=3)
    public DepartmentEmployeeList getDeptEmpLst(){ 
	if(deptEmpLst == null){
	    deptEmpLst = new DepartmentEmployeeList();
	}		
	return deptEmpLst;
    }
    @StrutsParameter(depth=3)
    public void setDepartmentEmployeeList(DepartmentEmployeeList val){
	if(val != null){
	    deptEmpLst = val;
	}
    }
    // needed for auto  complete and limit the user
    // to his/her department
		
    public String getDepartment_id(){
	return deptEmpLst.getDepartment_id();
    }
    public String getEmployee_number(){
	return deptEmpLst.getEmployee_number();
    }
    public String getId_code(){
	return deptEmpLst.getId_code();
    }
    public String getActiveStatus(){
	return deptEmpLst.getActiveStatus();
    }
    @StrutsParameter(depth=1)
    public void setDepartment_id(String val){
	if(val != null)
	    department_id = val;
    }
    public String getDeptEmployeeTitle(){
	return deptEmployeesTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    public boolean hasDepartmentEmployees(){
	return departmentEmployees != null && departmentEmployees.size() > 0;
    }
    @StrutsParameter(depth=3)
    public List<DepartmentEmployee> getDepartmentEmployees(){
	return departmentEmployees;
    }
    @StrutsParameter(depth=2)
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





































