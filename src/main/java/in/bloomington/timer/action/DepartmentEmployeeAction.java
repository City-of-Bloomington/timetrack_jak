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

public class DepartmentEmployeeAction extends TopAction{

    static final long serialVersionUID = 2100L;	
    static Logger logger = LogManager.getLogger(DepartmentEmployeeAction.class);
    //
    String department_id="", department2_id="",emp_id="";
    Employee emp = null;
    List<Type> departments = null;
    DepartmentEmployee departmentEmployee = null;
    List<Employee> otherEmployees = null;
    List<PayPeriod> payPeriods = null;		
    String departmentEmployeesTitle = "Employees in this department";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("departmentEmployee.action");
	if(!back.isEmpty()){
	    return back;
	}
	getDepartmentEmployee();
	if(action.equals("Save")){
	    back = departmentEmployee.doSave();
	    if(!back.isEmpty()){
		addActionError(back);
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}				
	else if(action.startsWith("Save")){ 
	    back = departmentEmployee.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Updated Successfully");								
	    }
	}
	else{		
	    if(!id.isEmpty()){
		back = departmentEmployee.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		    addActionError(back);
		}
		emp_id = departmentEmployee.getEmployee_id();
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=2)
    public DepartmentEmployee getDepartmentEmployee(){ 
	if(departmentEmployee == null){
	    departmentEmployee = new DepartmentEmployee(id);
	    if(!emp_id.isEmpty())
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
    public String getEffective_date(){
	return departmentEmployee.getEffective_date();
	    
    }
    public String getExpire_date(){
	return departmentEmployee.getExpire_date();
	    
    }
    public boolean hasExpireDate(){
	return departmentEmployee.hasExpireDate();
    }
    public String getDepartmentEmployeesTitle(){
	return departmentEmployeesTitle;
    }
    public String getEmp_id(){
	return departmentEmployee.getEmployee_id();
    }
    public String getDepartment_id(){
	department_id = departmentEmployee.getDepartment_id();
	if(department_id.isEmpty())
	    return "-1";
	return department_id;
    }
    public String getDepartment2_id(){
	department2_id = departmentEmployee.getDepartment2_id();
	if(department2_id.isEmpty())
	    return "-1";
	return department2_id;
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





































