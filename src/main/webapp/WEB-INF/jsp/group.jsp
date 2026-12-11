<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="group" id="form_id" method="post" >
    	<s:if test="hasMessages()">
	    <s:set var="messages" value="%{messages}" />			
	    <%@ include file="messages.jsp" %>
	</s:if>
	<s:elseif test="hasErrors()">
	    <s:set var="errors" value="%{errors}" />			
	    <%@ include file="errors.jsp" %>
	</s:elseif>
	<s:hidden name="action2" id="action2" value="" />
	<s:if test="id == ''">
	    <h1>New group</h1>
	</s:if>
	<s:else>
	    <h1>Edit Group: <s:property value="name" /></h1>
	    <s:hidden name="group.id" value="%{id}" id="group_id"/>
	    <s:hidden name="id" value="%{id}" id="id"/>	    
	</s:else>
	<ul>
	    <li>Excess Hours Earn Type is the compensatory type either 'Earn Time' such as 'CE1.0 Comp Time' or Monetary such as 'OT1.0 Overtime' for certain groups such as union, if hours worked exceeds weekly, daily or pay period hours. The Donation is for groups that do not earn either. </li>
	</ul>
	<div class="width-one-half">
	    <s:if test="id != ''">
		<div class="form-group">
		    <label>ID</label>
		    <s:property value="id" />
		</div>
	    </s:if>
	    
	    <div class="form-group">
		<label>Name </label>
		<s:textfield name="group.name" value="%{name}" size="30" maxlength="70" required="true" />
	    </div>
	    
	    <div class="form-group">
		<label>Department</label>
		<s:select name="group.department_id" value="%{department_id}" list="departments" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Dept" required="true" />
	    </div>
	    
	    <div class="form-group">
		<label>Description</label>
		<s:textarea name="group.description" value="%{description}" rows="5" cols="50" />
	    </div>
	    <div class="form-group">
		<label>Excess Hours Earn Type</label>			
		<s:radio name="group.excessHoursEarnType" value="%{excessHoursEarnType}" list="excessHoursEarnTypes" />
	    </div>
	    <div class="form-group">
		<label>Clock Time Required?</label>
		<s:checkbox name="group.clock_time_required" value="%{clock_time_required}" fieldValue="true" id="clock_required_id" />Yes (Employees who are required to use punch clock)
	    </div>
	    
	    <div class="form-group">
		<label>Allow Pending Accrual?</label>
		<s:checkbox name="group.allowPendingAccrual" value="%{allowPendingAccrual}" fieldValue="true" />Yes
	    </div>
	    <div class="form-group">
		<label>Include in Auto Submit Batch?</label>
		<s:checkbox name="group.includeInAutoBatch" value="%{includeInAutoBatch}" fieldValue="true" id="include_in_auto_batch" />Yes (The system will auto submit timesheet for approval for the whole group)
	    </div>			
	    
	    <div class="form-group">
		<label>Inactive?</label>
		<s:checkbox name="group.inactive" value="%{inactive}" fieldValue="true" />Yes
	    </div>
	    <div class="button-group">		    
		<s:if test="id == ''">
		    <s:submit name="action" type="button" value="Save" class="button"/>
		</s:if>
		<s:else>
		    <s:submit name="action" type="button" value="Save Changes" class="button"/>
		    
		    <a href="<s:property value='#application.url'/>group.action" class="button">New Group</a>
		    <s:submit name="action" type="button" value="Delete" class="button"/>
		    <a href="<s:property value='#application.url' />groupManagerAdd.action?group_id=<s:property value='id' />" class="button">Assign managers to group </a>
		    <a href="<s:property value='#application.url' />groupJobTerminate.action?group_id=<s:property value='id' />" class="button">Terminate group jobs</a>	  
		    <s:if test="hasNoShift()">
			<a href="<s:property value='#application.url'/>groupShift.action?group_id=<s:property value='id' />" class="button">Add Time Rounding</a>		
		    </s:if>
		    
		</s:else>
	    </div>	
	</div>
    </s:form>
    
    <s:if test="id != ''">
	<s:if test="hasEmployees()">
	    <s:set var="employees" value="%{employees}" />
	    <s:set var="employeesTitle" value="'Group Members'" />
	    <%@ include file="employees.jsp" %>
	</s:if>
	<s:if test="hasJobs()">
	    <s:set var="jobTasks" value="%{jobs}" />
	    <s:set var="jobTasksTitle" value="'Group Jobs'" />
	    <s:set var="skipGroupName" value="'true'" />	    
	    <%@ include file="jobTasks.jsp" %>
	</s:if>	
	<s:if test="hasGroupShifts()">
	    <s:set var="groupShifts" value="%{groupShifts}" />
	    <s:set var="groupShiftsTitle" value="'Group Shifts'" />
	    <%@ include file="groupShifts.jsp" %>
	</s:if>
	<s:if test="hasLocation()">
	    <s:set var="location" value="%{location}" />
	    <s:set var="LocationTitle" value="'Group Location'" />
	    <%@ include file="location_row.jsp" %>
	</s:if>	
	<s:if test="hasGroupManagers()">
	    <s:set var="groupManagers" value="%{groupManagers}" />
	    <s:set var="groupManagersTitle" value="'Group Managers'" />
	    <s:set var="skipGroupName" value="'true'" />		    
	    <%@ include file="groupManagers.jsp" %>
	</s:if>
    </s:if>
    <s:else>
	<s:if test="groups != null">
	    <s:set var="groups" value="groups" />
	    <s:set var="groupsTitle" value="groupsTitle" />
	    <%@ include file="groups.jsp" %>
	</s:if>
    </s:else>
</div>
<%@ include file="footer.jsp" %>
