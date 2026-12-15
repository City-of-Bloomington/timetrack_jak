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
import in.bloomington.timer.util.*;
import in.bloomington.timer.report.*;
import in.bloomington.timer.timewarp.WarpEntry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ReportPlanAction extends TopAction{

    static final long serialVersionUID = 1800L;	
    static Logger logger = LogManager.getLogger(ReportPlanAction.class);
    static final int startYear = CommonInc.reportStartYear; 
    //
    List<TimeBlock> timeBlocks = null;
    List<WarpEntry> entries = null;
    List<WarpEntry> dailyEntries = null;		
    PlanReport report = null;
    List<Integer> years = null;
    String reportTitle = "Planning MPO Report ";
    public String execute(){
	String ret = SUCCESS;
	String back = doPrepare();
	if(!back.isEmpty()){
	    return back;
	}
	getReport();
	if(!action.isEmpty()){
	    back = report.findHoursByNameCode();
	    back += report.findHoursByDateAndCode();	
	    if(!back.isEmpty()){
		addError(back);
	    }
	    else{
		if(true){
		    List<WarpEntry> ones = report.getEntries();
		    if(ones != null && ones.size() > 0){
			entries = ones;
			addMessage("Found "+ones.size()+" entries");
		    }
		    else{
			addMessage("No records found");
		    }
		}
		if(true){
		    List<WarpEntry> ones = report.getDailyEntries();
		    if(ones != null && ones.size() > 0){
			dailyEntries = ones;
			addMessage("Found "+ones.size()+" daily entries");
		    }
		    else{
			addMessage("No records found");
		    }
		}								
	    }
	    if(report.getType().equals("csv")){
		return "csv";
	    }
	}
	return ret;
    }
    @StrutsParameter(depth=3)
    public PlanReport getReport(){ 
	if(report == null){
	    report = new PlanReport();
	}		
	return report;
    }
    @StrutsParameter(depth=2)
    public void setReport(PlanReport val){
	if(val != null){
	    report = val;
	}
    }

    public String getReportTitle(){
	if(report != null){
	    reportTitle = " Planning MPO Report "+report.getStart_date()+" - "+report.getEnd_date();
	}
	return reportTitle;
    }
    public String getType(){
	return report.getType();
    }
    public int getQuarter(){
	return report.getQuarter();
    }
    public int getYear(){
	return report.getYear();
    }    
    public String getDate_from(){
	return report.getDate_from();
    }
    public String getDate_to(){
	return report.getDate_to();
    }
    public boolean hasEntries(){
	return report.hasEntries();
    }
    public boolean hasDaily(){
	return report.hasDaily();
    }
    @StrutsParameter(depth=3)    
    public Map<String, List<WarpEntry>> getMapEntries(){
	return report.getMapEntries();
    }
    @StrutsParameter(depth=3)   
    public Hashtable<String, String> getHoursSums(){
	return report.getHoursSums();
    }
    @StrutsParameter(depth=3)   
    public Hashtable<String, String> getAmountsSums(){
	return report.getAmountsSums();
    }
    @StrutsParameter(depth=3)   
    public List<WarpEntry> getDailyEntries(){
	return report.getDailyEntries();
    }
    public String getTotalHours(){
	return report.getTotalHours();
    }
    public String getTotalAmount(){
	return report.getTotalAmount();
    }    
    @StrutsParameter(depth=1)
    public void setAction2(String val){
	if(val != null && !val.isEmpty())		
	    action = val;
    }
    // todo
    @StrutsParameter(depth=3)
    public List<TimeBlock> getTimeBlocks(){
	return timeBlocks;
    }
    @StrutsParameter(depth=2)
    public List<Integer> getYears(){
	if(years == null){
	    int currentYear = Helper.getCurrentYear();
	    years = new ArrayList<>();
	    for(int yy=currentYear;yy >= startYear;yy--){
		years.add(yy);
	    }
	}
	return years;
    }
    
    // needed only for csv output
    public String getFileName(){
	String filename="planning_mpo_report_"+report.getEnd_date().replace("/","_")+".csv";
	return filename;
    }
    public String getDateRange(){
	String str = report.getStart_date()+" - "+report.getEnd_date();
	return str;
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





































