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
//
// Node is a workflow step
public class NodeAction extends TopAction{

    static final long serialVersionUID = 1810L;	
    static Logger logger = LogManager.getLogger(NodeAction.class);
    List<Node> nodes = null;
    //
    Node node = null;
    String node_id="";
    String nodesTitle = "Workflow Actions";
    public String execute(){
	String ret = SUCCESS;
	String back = canProceed("node.action");
	if(!back.isEmpty()){
	    return back;
	}
	getNode();
	if(action.equals("Save")){
	    back = node.doSave();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
		id = node.getId();
	    }
	}				
	else if(action.startsWith("Save")){
	    back = node.doUpdate();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Saved Successfully");
	    }
	}
	else if(action.startsWith("Delete")){
	    back = node.doDelete();
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		addMessage("Deleted Successfully");
		id = "";
		node =new Node();
	    }
	}	
	else{		
	    if(!id.isEmpty()){
		back = node.doSelect();
		if(!back.isEmpty()){
		    addError(back);
		}
	    }
	}
	return ret;
    }
    public String getName(){
	return node.getName();
    }
    public String getDescription(){
	return node.getDescription();
    }
    public String getAnnotation(){
	return node.getAnnotation();
    }
    public boolean getManagers_only(){
	return node.getManagers_only();
    }
    public boolean getInactive(){
	return node.getInactive();
    }    
    @StrutsParameter(depth=2)
    public Node getNode(){ 
	if(node == null){
	    node = new Node(id);
	}		
	return node;
    }
    @StrutsParameter(depth=2)
    public void setNode(Node val){
	if(val != null){
	    node = val;
	}
    }

    public String getNodesTitle(){
	return nodesTitle;
    }
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    @StrutsParameter(depth=1)
    public void setNode_id(String val){
	if(val != null && !val.isEmpty())		
	    node_id = val;
    }
    public String getNode_id(){
	if(node_id.isEmpty()){
	    if(node != null){
		node_id = node.getId();
	    }
	}
	return node_id;
    }
    public boolean hasNodes(){
	getNodes();
	return nodes != null;
    }
    @StrutsParameter(depth=2)
    public List<Node> getNodes(){
	//
	NodeList gml = new NodeList();
	String back = gml.find();
	if(back.isEmpty()){
	    List<Node> ones = gml.getNodes();
	    if(ones != null && ones.size() > 0){
		nodes = ones;
	    }
	}
	return nodes;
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





































