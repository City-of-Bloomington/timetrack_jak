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

public class BenefitGroupAction extends TopAction{

    static final long serialVersionUID = 3800L;	
    static Logger logger = LogManager.getLogger(BenefitGroupAction.class);
    //
    String benefitGroupsTitle = "Benefit Groups";
    BenefitGroup benefitGroup = null;
    List<BenefitGroup> benefitGroups = null;

    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("benefitGroup.action");
	if(!back.isEmpty()){
	    return back;
	}
	getBenefitGroup();
	if(action.equals("Save")){
	    back = benefitGroup.doSave();
	    if(!back.isEmpty()){
		addActionError(back);
	    }
	    else{
		addActionMessage("Saved Successfully");
	    }
	}				
	else if(action.startsWith("Save")){
	    back = benefitGroup.doUpdate();
	    if(!back.isEmpty()){
		addActionError(back);
		addError(back);
	    }
	    else{
		addActionMessage("Saved Successfully");
		addMessage("Saved Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = benefitGroup.doDelete();
	    if(!back.isEmpty()){
		addActionError(back);
	    }
	    else{
		addActionMessage("Deleted Successfully");
		addMessage("Deleted Successfully");
		id="";
		benefitGroup = new BenefitGroup(debug);
	    }
	}				
	else{		
	    if(!id.isEmpty()){
		back = benefitGroup.doSelect();
		if(!back.isEmpty()){
		    addActionError(back);
		    addError(back);
		}
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=2)
    public BenefitGroup getBenefitGroup(){
	if(benefitGroup == null){
	    benefitGroup = new BenefitGroup();
	    benefitGroup.setId(id);
	}
	return benefitGroup;
						
    }
    @StrutsParameter(depth=2)
    public void setBenefitGroup(BenefitGroup val){
	if(val != null){
	    benefitGroup = val;
	}
    }
    public String getName(){
	return benefitGroup.getName();
    }
    public boolean getFullTime(){
	return benefitGroup.getFullTime();
    }
    public boolean getExempt(){
	return benefitGroup.getExempt();
    }
    public boolean getUnioned(){
	return benefitGroup.getUnioned();
    }    
	
    public String getBenefitGroupsTitle(){
				
	return benefitGroupsTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=2)
    public List<BenefitGroup> getBenefitGroups(){
	if(benefitGroups == null){
	    BenefitGroupList tl = new BenefitGroupList();
	    String back = tl.find();
	    if(back.isEmpty()){
		List<BenefitGroup> ones = tl.getBenefitGroups();
		if(ones != null && ones.size() > 0){
		    benefitGroups = ones;
		}
	    }
	}
	return benefitGroups;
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





































