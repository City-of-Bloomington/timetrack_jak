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

public class HourCodeAction extends TopAction{

    static final long serialVersionUID = 750L;	
    static Logger logger = LogManager.getLogger(HourCodeAction.class);
    //
    HourCode hourcode = null;
    List<HourCode> hourcodes = null;
    String hourcodesTitle = "Current Earn Codes";
    List<Type> accruals = null;
    String[] types = new String[]{"Regular","Used","Earned","Overtime","Unpaid","Monetary","Call Out","Other"}; 
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("hourCode.action");
	if(!back.isEmpty()){
	    return back;
	}
	getHourcode();
	if(action.equals("Save")){
	    back = hourcode.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id = hourcode.getId();
		addMessage("Added Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    back = hourcode.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}
	else{		
	    if(!id.isEmpty()){
		back = hourcode.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getName(){
	return hourcode.getName();
    }
    public String getDescription(){
	return hourcode.getDescription();
    }
    public String getRecord_method(){
	return hourcode.getRecord_method();
    }
    public String getAccrual_id(){
	return hourcode.getAccrual_id();
    }
    public boolean getReg_default(){
	return hourcode.getReg_default();
    }
    public boolean isHolidayRelated(){
	return hourcode.isHolidayRelated();
    }
    public String getType(){
	return hourcode.getType();
    }
    public double getDefaultMonetaryAmount(){
	return hourcode.getDefaultMonetaryAmount();
    }    
    public double getEarnFactor(){
	return hourcode.getEarnFactor();
    }
    public boolean getInactive(){
	return hourcode.isInactive();
    }
    
    @StrutsParameter(depth=2)    
    public HourCode getHourcode(){
	if(hourcode == null){
	    hourcode = new HourCode(id);
	}
	return hourcode;
						
    }
    @StrutsParameter(depth=2)    
    public void setHourcode(HourCode val){
	if(val != null){
	    hourcode = val;
	}
    }
    public String getHourcodesTitle(){
	return hourcodesTitle;
    }
    @StrutsParameter(depth=1)    
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    public boolean hasHourcodes(){
	getHourcodes();
	return hourcodes != null;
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
    public List<Type> getAccruals(){
	if(accruals == null){
	    TypeList tl = new TypeList("accruals");
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Type> ones = tl.getTypes();
		if(ones != null && ones.size() > 0){
		    accruals = ones;
		}
	    }
	}
	return accruals;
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





































