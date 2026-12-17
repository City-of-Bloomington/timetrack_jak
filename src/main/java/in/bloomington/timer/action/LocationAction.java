package in.bloomington.timer.action;
/**
 * @copyright Copyright (C) 2014-2019 City of Bloomington, Indiana. All rights reserved.
 * @license http://www.gnu.org/copyleft/gpl.html GNU/GPL, see LICENSE.txt
 * @author W. Sibo <sibow@bloomington.in.gov>
 */
import java.io.*;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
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

public class LocationAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(LocationAction.class);
    //
    String locationsTitle = "Current IP addresses locations";
    Location location = null;
    List<Location> locations = null;

    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("location.action");
	if(!back.isEmpty()){
	    return back;
	}
	getLocation();
	if(action.equals("Save")){
	    back = location.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		refreshIps();
		addMessage("Saved Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    back = location.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		refreshIps();		
		addMessage("Saved Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = location.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id="";
		location = new Location();
		addMessage("Deleted Successfully");
		refreshIps();
	    }
	}
	else if(action.startsWith("Refresh")){
	    back = refreshIps();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Refreshed Successfully");
	    }
	}	
	else{		
	    if(!id.isEmpty()){
		back = location.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    private String refreshIps(){
	LocationList ial = new LocationList();
	ial.hasIpAddress();
	String back = ial.find();
	if(back.isEmpty()){
	    List<Location> ones = ial.getLocations();
	    if(ones != null && ones.size() > 0){
		ipSet = new HashSet<>();
		locationHash = new Hashtable<>();
		for(Location one:ones){
		    String str = one.getIp_address();
		    if(str != null){
			ipSet.add(str);
			locationHash.put(str, one.getId());
		    }
		}
	    }
	    if(!id.isEmpty()){
		back = location.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }		
	}
	return back;
    }
    @StrutsParameter(depth=2)    
    public Location getLocation(){
	if(location == null){
	    location = new Location(id);
	}
	return location;
						
    }
    @StrutsParameter(depth=2)
    public void setLocation(Location val){
	if(val != null){
	    location = val;
	}
    }
    public String getIp_address(){
	return location.getIp_address();
    }
    
    public String getName(){
	return location.getName();
    }
    public String getStreet_address(){
	return location.getStreet_address();
    }
    public double getLatitude(){
	return location.getLatitude();
    }
    public double getLongitude(){
	return location.getLongitude();
    }    
    public double getRadius(){
	return location.getRadius();
    }
    
    public String getLocationsTitle(){
				
	return locationsTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=2)
    public List<Location> getLocations(){
	if(locations == null){
	    LocationList tl = new LocationList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Location> ones = tl.getLocations();
		if(ones != null && ones.size() > 0){
		    locations = ones;
		}
	    }
	}
	return locations;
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





































