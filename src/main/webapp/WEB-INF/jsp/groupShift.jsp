<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="groupShift" id="form_id" method="post" >
	<s:if test="hasMessages()">
	    <s:set var="messages" value="%{messages}" />			
	    <%@ include file="messages.jsp" %>
	</s:if>
	<s:elseif test="hasErrors()">
	    <s:set var="errors" value="%{errors}" />			
	    <%@ include file="errors.jsp" %>
	</s:elseif>
	<s:hidden name="action2" id="action2" value="" />
	<s:if test="group_id != ''">
	    <s:hidden name="groupShift.group_id" value="%{group_id}" />			
	</s:if>
	<s:if test="id == ''">
	    <h1>Add shift to group </h1>
	</s:if>
	<s:else>
	    <s:hidden name="groupShift.id" value="%{id}" />				    <s:hidden name="id" value="%{id}" />
	    <h1>Edit Group Shift: <s:property value="%{id}" /></h1>
	</s:else>
	Note:Each group can have only one active shift <br />
	<div class="width-one-half">
	    <s:if test="group_id != ''">			
		<div class="form-group">
		    <label>Group </label>
		    <s:property value="group" />
		</div>
	    </s:if>
	    <s:else>
		<div class="form-group">
		    <label>Department</label>
		    <s:select name="department_id" value="%{department_id}" list="departments" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Dept" required="true" id="department_id_change" />
		</div>
		<div class="form-group">
		    <label>Group</label>
		    <select name="groupShift.group_id" value="" id="group_id_set"  disabled="disabled" >
			<option value="-1">Pick a Group</option>
		    </select><br />
		    (To pick a group you need to pick a department first)
		</div>
	    </s:else>
	    <div class="form-group">			
		<label>Shifts </label>
		<s:select name="groupShift.shift_id" value="%{shift_id}" list="shifts" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Shift" required="true" />
	    </div>
	    <div class="form-group">
		<label>Start Date </label>
		<s:textfield name="groupShift.startDate" value="%{startDate}" size="10" maxlength="10" class="date" />
	    </div>
	    <div class="form-group">
		<label>Expire Date </label>
		<s:textfield name="groupShift.expireDate" value="%{expireDate}" size="10" maxlength="10" class="date" />
	    </div>
	    <div class="form-group">
		<label>Inactive?</label>
		<s:checkbox name="groupShift.inactive" value="%{inactive}" fieldValue="true" />Yes
	    </div>
	    <div class="button-group">	    
		<s:if test="id == ''">
		    <s:submit name="action" type="button" value="Save" class="button"/>
		</s:if>
		<s:else>
		    <a href="<s:property value='#application.url' />groupShift.action" class="button">Assign another shift to a group </a>					
		    <s:submit name="action" type="button" value="Save Changes" class="button"/>
		    <s:submit name="action" type="button" value="Remove This Shift from Group" class="button"/>					
		</s:else>
	    </div>		
	</div>
    </s:form>
    <s:if test="groupShifts != null">
	<s:set var="groupShifts" value="groupShifts" />
	<s:set var="groupShiftsTitle" value="groupShiftsTitle" />
	<%@ include file="groupShifts.jsp" %>
    </s:if>
    
</div>
<%@ include file="footer.jsp" %>
