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

public class DepartmentEmployeeChangeAction extends TopAction{

    static final long serialVersionUID = 2100L;	
    static Logger logger = LogManager.getLogger(DepartmentEmployeeChangeAction.class);
    String emp_id="", department_id="", department2_id="";
    Employee emp = null;
    List<Type> departments = null;
    DepartmentEmployee departmentEmployee = null;
    List<Employee> otherEmployees = null;
    List<PayPeriod> payPeriods = null;
    String departmentEmployeesTitle = "Employees in this department";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("departmentEmployeeChange.action");
	if(!back.isEmpty()){
	    return back;
	}
	getDepartmentEmployee();
	if(action.startsWith("Change")){ 
	    back = departmentEmployee.doChange();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("changed Successfully");
	    }
	}
	else{		
	    if(!id.isEmpty()){
		back = departmentEmployee.doSelect();
		emp_id = departmentEmployee.getEmployee_id();
		department_id = departmentEmployee.getDepartment_id();
		System.err.println(" do select "+emp_id);
		if(!back.isEmpty()){
		    addError(back);
		}
		getEmp();
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=2)
    public DepartmentEmployee getDepartmentEmployee(){ 
	if(departmentEmployee == null){
	    departmentEmployee = new DepartmentEmployee(id);
	    departmentEmployee.setEmployee_id(emp_id);
	}		
	return departmentEmployee;
    }
    @StrutsParameter(depth=2)
    public void setDepartmentEmployee(DepartmentEmployee val){
	if(val != null){
	    departmentEmployee = val;
	}
    }
    public String getEmp_id(){
	if(emp_id.isEmpty()){
	    emp_id = departmentEmployee.getEmployee_id();
	}
	return emp_id;
    }
    public String getDepartment_id(){
	return departmentEmployee.getDepartment_id();
    }
    public String getDepartment2_id(){
	return departmentEmployee.getDepartment2_id();
    }    
    public String getNew_department_id(){
	return departmentEmployee.getNew_department_id();
    }
    public Department getDepartment(){
	Department dd = new Department(department_id);
	dd.doSelect();
	return dd;
    }
    @StrutsParameter(depth=2)
    public Employee getEmp(){
	if(emp == null){
	    emp = new Employee(emp_id);	    
	    if(!emp_id.isEmpty()){
		emp.doSelect();
	    }
	}
	return emp;
    }
    
    public String getDepartmentEmployeesTitle(){
	return departmentEmployeesTitle;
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
    @StrutsParameter(depth=1)
    public void setEmp_id(String val){
	if(val != null && !val.equals("-1"))		
	    emp_id = val;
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
    @StrutsParameter(depth=2)
    public List<PayPeriod> getPayPeriods(){
	if(payPeriods == null){
	    PayPeriodList tl = new PayPeriodList();
	    tl.setTwoPeriodsAheadOnly();
	    tl.setLimit("5");
	    String back = tl.find();
	    if(back.isEmpty()){
		List<PayPeriod> ones = tl.getPeriods();
		if(ones != null && ones.size() > 0){
		    payPeriods = ones;
		}
	    }
	}
	return payPeriods;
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





































