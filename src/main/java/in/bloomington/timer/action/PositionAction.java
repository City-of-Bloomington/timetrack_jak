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

public class PositionAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(PositionAction.class);
    //
    String positionsTitle = "Positions";
    List<Group> groups = null;
    Position position = null;
    List<Position> positions = null;
		
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("position.action");
	if(!back.isEmpty()){
	    return back;
	}
	getPosition();
	if(action.equals("Save")){
	    back = position.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		id = position.getId();
		addMessage("Saved Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    back = position.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Updated Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = position.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id="";
		position = new Position();
	    }
	}	
	else{		
	    if(!id.isEmpty()){
		back = position.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getName(){
	return position.getName();
    }
    public String getAlias(){
	return position.getAlias();
    }
    public String getDescription(){
	return position.getDescription();
    }
    public boolean getInactive(){
	return position.getInactive();
    }
    @StrutsParameter(depth=2)
    public Position getPosition(){
	if(position == null){
	    position = new Position();
	    position.setId(id);
	}
	return position;
						
    }
    @StrutsParameter(depth=1)
    public void setPosition(Position val){
	if(val != null){
	    position = val;
	}
    }
		
    public String getPositionsTitle(){
	return positionsTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=2)
    public List<Position> getPositions(){
	if(positions == null){
	    PositionList tl = new PositionList();
	    tl.setActiveOnly();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<Position> ones = tl.getPositions();
		if(ones != null && ones.size() > 0){
		    positions = ones;
		}
	    }
	}
	return positions;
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





































