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

public class GroupLocationAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(GroupLocationAction.class);
    //
    String groupLocationsTitle = "Group locations";
    String group_id = "";
    GroupLocation groupLocation = null;
    List<GroupLocation> groupLocations = null;
    List<Type> departments = null;
    List<Location> locations = null;
    List<GroupManager> groupManagers = null;
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("groupLocation.action");
	if(!back.isEmpty()){
	    return back;
	}
	getGroupLocation();
	if(action.equals("Save")){
	    back = groupLocation.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id = groupLocation.getId();
		group_id = groupLocation.getGroup_id();
		addMessage("Saved Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    back = groupLocation.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = groupLocation.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id="";
		groupLocation = new GroupLocation();
		addMessage("Deleted Successfully");
	    }
	}				
	else{		
	    groupLocation.setGroup_id(group_id);
	    if(!id.isEmpty()){
		back = groupLocation.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getGroup_id(){
	return groupLocation.getGroup_id();
    }
    public Group getGroup(){
	return groupLocation.getGroup();
    }
    public boolean hasGroupManagers(){
	getGroupManagers();
	return groupManagers != null;
    }
    @StrutsParameter(depth=3)
    public List<GroupManager> getGroupManagers(){
	//
	if(groupManagers == null && !group_id.isEmpty()){
	    GroupManagerList gml = new GroupManagerList();
	    gml.setGroup_id(group_id);
	    gml.setNotExpired();
	    String back = gml.find();
	    if(back.isEmpty()){
		List<GroupManager> ones = gml.getManagers();
		if(ones != null && ones.size() > 0){
		    groupManagers = ones;
		}
	    }
	}
	return groupManagers;
    }    
    public String getLocation_id(){
	return groupLocation.getLocation_id();
    }    
    
    @StrutsParameter(depth=2)
    public GroupLocation getGroupLocation(){
	if(groupLocation == null){
	    groupLocation = new GroupLocation(id);
	}
	return groupLocation;
						
    }
    @StrutsParameter(depth=2)
    public void setGroupLocation(GroupLocation val){
	if(val != null){
	    groupLocation = val;
	}
    }
		
    public String getGroupLocationsTitle(){
				
	return groupLocationsTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)
    public void setGroup_id(String val){
	if(val != null && !val.equals("-1"))		
	    group_id = val;
    }
    @StrutsParameter(depth=1)
    public void setDepartment_id(String val){
	// not needed
    }
    @StrutsParameter(depth=2)
    public List<GroupLocation> getGroupLocations(){
	if(groupLocations == null){
	    GroupLocationList tl = new GroupLocationList();
	    tl.setGroup_id(group_id);
	    String back = tl.find();
	    if(back.isEmpty()){
		List<GroupLocation> ones = tl.getGroupLocations();
		if(ones != null && ones.size() > 0){
		    groupLocations = ones;
		}
	    }
	}
	return groupLocations;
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





































