<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="hourcodeCondition" id="form_id" method="post">
	<s:if test="hasErrors()">
	    <s:set var="errors" value="%{errors}" />		
	    <%@ include file="errors.jsp" %>
	</s:if>		
	<s:elseif test="hasMessages()">
	    <s:set var="messages" value="%{messages}" />					
	    <%@ include file="messages.jsp" %>
	</s:elseif>
	<s:hidden name="action2" id="action2" value="" />
	<s:if test="id == ''">
	    <h1>New Earn Code Restriction</h1>
	    <div class="form-group">
		<label>Earn Code</label>
		<s:select name="hourcodeCondition.hour_code_id" value="%{hour_code_id}" required="true" list="hourcodes" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Hour Code" />
	    </div>
	</s:if>
	<s:else>
	    <h1>Edit Earn Code Restriction for: <s:property value="hourCode" /></h1>
	    <s:hidden name="hourcodeCondition.id" value="%{id}" />
	    <s:hidden name="id" value="%{id}" />
	    <s:hidden name="hourcodeCondition.hour_code_id" value="%{hour_code_id}" />	    
	    <div class="form-group">
		<label>ID</label>
		<s:property value="id" />
	    </div>
	    <div class="form-group">
		<label>Earn Code</label>
		<s:property value="hourCode" />
	    </div>
	</s:else>
	<div class="form-group">
	    <label>Salary Group</label>
	    <s:select name="hourcodeCondition.salary_group_id" value="%{salary_group_id}" list="salaryGroups" listKey="id" listValue="name" headerKey="-1" headerValue="Pick salary group" required="true" />
	</div>
	<div class="form-group">
	    <label>Department</label>
	    <s:select name="hourcodeCondition.department_id" value="%{department_id}" list="departments" listKey="id" listValue="name" headerKey="-1" id="department_id_change" headerValue="All" />
	</div>
	<s:if test="id != ''">
	    <div class="form-group">
		<label>Group</label>
		<s:select name="hourcodeCondition.group_id" value="%{group_id}" list="groups" listKey="id" listValue="name" headerKey="-1" headerValue="All" /> (to pick a group pick a group department first) <br />
	    </div>
	    <div class="form-group">
		<label>Inactive ?</label>
		<s:checkbox name="hourcodeCondition.inactive" value="%{inactive}" /> Yes (check to dissable)
	    </div>
	    <div class="button-group">
		<s:submit name="action" type="button" value="Save Changes" />
		<a href="<s:property value='#application.url' />hourcodeCondition.action?id=<s:property value='id' />&action=Delete" class="button">Delete</a>
		<a href="<s:property value='#application.url' />searchConditions.action?" class="button">Search Earn Code Restrictions</a>
	    </div>
	</s:if>
	<s:else>
	    <div class="form-group">
		<label>Group</label>			
		<select name="hourcodeCondition.group_id" id="group_id_set"  disabled="disabled" >
		    <option value="-1">All</option>
		</select>
	    </div>
	    <div class="button-group">
		<s:submit name="action" type="button" value="Save" />
	    </div>
	</s:else>
    </s:form>
    <s:if test="hasConditions()">
	<s:set var="hourcodeConditions" value="%{conditions}" />
	<s:set var="hourcodeConditionsTitle" value="hourcodeConditionsTitle" />
	<%@ include file="hourcodeConditions.jsp" %>
    </s:if>
</div>

<%@ include file="footer.jsp" %>
