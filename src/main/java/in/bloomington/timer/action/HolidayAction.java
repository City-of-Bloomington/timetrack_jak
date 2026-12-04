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
import in.bloomington.timer.util.*;
import in.bloomington.timer.list.*;
import in.bloomington.timer.bean.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HolidayAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(HolidayAction.class);
    //
    int year = 0;
    Holiday holiday = null;
    String holidaysTitle = "Holidays";		
    List<Holiday> holidays = null;
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("holiday.action");
	if(!back.isEmpty()){
	    return back;
	}
	getHoliday();
	if(action.equals("Save")){
	    back = holiday.doSave();
	    if(!back.isEmpty()){
		addError(back);
																
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    back = holiday.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
																
	    }
	    else{
		addMessage("Saved Successfully");								
	    }
	}
	else if(action.startsWith("Delete")){
	    back = holiday.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id="";
		holiday = new Holiday(debug);
	    }
	}				
	else{		
	    if(!id.isEmpty()){
		back = holiday.doSelect();
		if(!back.isEmpty()){
		    addActionError(back);
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getName(){
	return holiday.getName();
    }
    public String getDate(){
	return holiday.getDate();
    }
    @StrutsParameter(depth=2)    
    public Holiday getHoliday(){
	if(holiday == null){
	    holiday = new Holiday(debug);
	    holiday.setId(id);
	}
	return holiday;
						
    }
    @StrutsParameter(depth=2)    
    public void setHoliday(Holiday val){
	if(val != null){
	    holiday = val;
	}
    }
    public String getHolidaysTitle(){
				
	return holidaysTitle;
    }
    @StrutsParameter(depth=1)    
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)    
    public void setYear(int val){
	if( val > 0)		
	    year = val;
    }
    public int getYear(){
	if(year == 0)
	    year = Helper.getCurrentYear();
	return year;
    }
    @StrutsParameter(depth=2)    
    public List<Holiday> getHolidays(){
	if(holidays == null){
	    HolidayList tl = new HolidayList(debug);
	    tl.setYear(""+year);
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Holiday> ones = tl.getHolidays();
		if(ones != null && ones.size() > 0){
		    holidays = ones;
		}
	    }
	}
	return holidays;
    }
    @StrutsParameter(depth=2)    
    public List<String> getYears(){
	List<String> years = new ArrayList<>();
	int startYear = Helper.getCurrentYear()+1;
	for(int i=startYear;i>startYear-5;i--){
	    years.add(""+i);
	}
	return years;
    }
    @Override  
    public void withSession(Map<String, Object> map) {  
	sessionMap=map;  
    }
    @Override  	
    public void withServletContext(ServletContext ctx) {  
        this.ctx = ctx;  
    }        
    /*
    //
    // getting holiday days from google calendar
    //
    https://calendar.google.com/calendar/embed?src=bloomington.in.gov_n1l4cf45oaif6qi4upplad81c4@group.calendar.google.com&ctz=America/New_York


    */
}





































