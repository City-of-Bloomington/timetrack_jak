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
import in.bloomington.timer.util.*;
import in.bloomington.timer.handler.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ShiftDifferentialAction extends TopAction{

    static final long serialVersionUID = 3850L;	
    static Logger logger = LogManager.getLogger(ShiftDifferentialAction.class);
    //
    String shiftDifTitle = "Shift Differential";
    ShiftDiffCode code = null;
    List<ShiftDiffCode> codes = null;
    String dept_ref_id="36", effective_date="", id="";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("ShiftDifferntial.action");
	if(!back.isEmpty()){
	    return back;
	}
	getCode();
	if(action.equals("Save")){
	    back = code.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Save Successfully");
		id = code.getId();
	    }	    
	}
	else if(action.equals("Save")){ //update
	    back = code.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id = code.getId();
		addMessage("Update Successfully");
	    }	    
	}
	else if(action.equals("Delete")){ //update
	    back = code.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id = "";
		code = new ShiftDiffCode();
		addMessage("Delete Successfully");
	    }
	    
	}	
	else if(!id.isEmpty()){
	    back = code.doSelect();
	    if(!back.isEmpty()){
		addError(back);
	    }
	}
	// for testing only
	else if(action.startsWith("Test")){ // import now given the date
	    HandleShiftDifferential handle = new HandleShiftDifferential();
	    back = handle.process();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Ran Successfully");
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=1)
    public void setId(String val){
	if(val != null)
	    id = val;
    }
    public String getId(){
	return id;
    }
    public String getName(){
	return code.getName();
    }
    public String getNwName(){
	return code.getNwName();
    }    
    @StrutsParameter(depth=2)
    public ShiftDiffCode getCode(){
	if(code == null)
	    code = new ShiftDiffCode();
	if(!id.isEmpty()){
	    code.setId(id);
	}
	return code;
    }
    @StrutsParameter(depth=2)
    public void setCode(ShiftDiffCode val){
	if(val != null)
	    code = val;
    }
    public boolean hasCodes(){
	if(codes == null)
	    findCodes();
	return codes != null && codes.size() > 0;
    }
    @StrutsParameter(depth=2)
    public List<ShiftDiffCode> getCodes(){
	return codes;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)
    public void setEffectiveDatedate(String val){
	if(val != null && !val.isEmpty())		
	    effective_date = val;
    }
    // 
    public String getEffectiveDate(){
	if(effective_date.isEmpty()){
	    effective_date = Helper.getToday();
	}
	return effective_date;
    }
    private void findCodes(){
	ShiftDiffCodeList sdcl = new ShiftDiffCodeList();
	String back = sdcl.find();
	if(back.isEmpty()){
	    codes = sdcl.getShiftCodes();
	}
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





































