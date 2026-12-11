<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="shift" id="form_id" method="post" >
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
	    <h1>New shift</h1>
	</s:if>
	<s:else>
	    <h1>Edit Shift: <s:property value="name" /></h1>
	    <s:hidden id="shift.id" name="shift.id" value="%{id}" />
	    <s:hidden id="id" name="id" value="%{id}" />	    
	</s:else>
	<ul>
	    <li>The name could be something like 8 To 5 shift </li>
	    <li>Start hour is something like 8, 9, 23 (24 hour format)</li>
	    <li>Start minute will be like 0,5,10,15, 30 etc </li>
	    <li>Duration is total shift time in minutes, for example 8 hour shift is 480 minutes </li>
	    <li>Start shift minutes window is 0 for no window, or 15 for 15 start minutes window </li>
	    <li>End shift minutes window is 0 for no window, or 15 for 15 end minutes window </li>			
	    <li>Time rounding is the multiple of minutes (0 for no rounding), 15 for rounding to 0, 15, 30, 45 etc</li>
	    <li>If you want all day rounding mo matter start or end shift set all fields to 0 except 'Time rounding' to the rounding amount such as 15 </li>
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
		<s:textfield name="shift.name" value="%{name}" size="30" maxlength="70" required="true" />
	    </div>
	    
	    <div class="form-group">
		<label>Start Hour </label>
		<s:textfield name="shift.startHour" value="%{startHour}" size="2" maxlength="2" required="true" />
	    </div>
	    <div class="form-group">
		<label>Start Minute </label>
		<s:textfield name="shift.startMinute" value="%{startMinute}" size="2" maxlength="2" required="true" />
	    </div>
	    <div class="form-group">
		<label>Duration (minutes) </label>
		<s:textfield name="shift.duration" value="%{duration}" size="3" maxlength="3" required="true" />
	    </div>
	    <div class="form-group">
		<label>Start Shift Minutes Window </label>
		<s:textfield name="shift.startMinuteWindow" value="%{startMinuteWindow}" size="2" maxlength="2" />
	    </div>
	    <div class="form-group">
		<label>End Shift Minutes Window </label>
		<s:textfield name="shift.endMinuteWindow" value="%{endMinuteWindow}" size="2" maxlength="2" />
	    </div>			
	    <div class="form-group">
		<label>Time Rounding (minutes) </label>
		<s:textfield name="shift.minuteRounding" value="%{minuteRounding}" size="2" maxlength="2" />
	    </div>
	    <div class="button-group">	    
		<s:if test="id == ''">
			<s:submit name="action" type="button" value="Save" class="button"/>
		</s:if>
		<s:else>
		    <s:submit name="action" type="button" value="Save Chanages" class="button"/>
		    <s:submit name="action" type="button" value="Delete" class="button"/>
		    <a href="<s:property value='#application.url' />groupShift.action?shift_id=<s:property value='id' />" class="button">Add shift to group </a>
		    <a href="<s:property value='#application.url'/>shift.action" class="button">New Shift</a>
		</s:else>		    
	    </div>
	</div>
	</s:form>
	<s:if test="id == ''">
	    <s:if test="shifts != null">
		<s:set var="shifts" value="shifts" />
		<s:set var="shiftsTitle" value="shiftsTitle" />
		<%@ include file="shifts.jsp" %>
	    </s:if>
	</s:if>
	<s:elseif test="hasGroupShifts()">
	    <s:set var="groupShifts" value="groupShifts" />
	    <s:set var="groupShiftsTitle" value="'Groups Linked to This Shift'" />
	    <%@ include file="groupShifts.jsp" %>
	</s:elseif>
</div>
<%@ include file="footer.jsp" %>
