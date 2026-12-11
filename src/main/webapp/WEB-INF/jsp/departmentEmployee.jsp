<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="departmentEmployee" id="form_id" method="post">
	<s:if test="hasMessages()">
	    <s:set var="messages" value="%{messages}" />
	    <%@ include file="messages.jsp" %>
	</s:if>
	<s:elseif test="hasErrors()">
	    <s:set var="errors" value="%{errors}" />
	    <%@ include file="errors.jsp" %>
	</s:elseif>		
	<s:hidden name="action2" id="action2" value="" />
	<s:hidden name="departmentEmployee.employee_id" value="%{emp_id}" />
	<s:if test="id == ''">
	    <h1>Add Employee to a Department</h1>
	</s:if>
	<s:else>
	    <h1>Edit Employee Department: <s:property value="emp" /></h1>
	    <s:hidden name="departmentEmployee.id" value="%{id}" />
	    <s:hidden name="id" value="%{id}" />		    
	</s:else>
	<div class="width-one-half">
	    <div class="form-group">
		<label>Employee</label>
		<a href="<s:property value='#application.url' />employee.action?emp_id=<s:property value='emp_id' />" /><s:property value="%{emp}" /></a>
	    </div>
	    
	    <div class="form-group">
		<label>Department</label>
		<s:select name="departmentEmployee.department_id" value="%{department_id}" list="departments" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Department" />
	    </div>
	    <div class="form-group">
		<label>Secondary Department</label>
		<s:select name="departmentEmployee.department2_id" value="%{department2_id}" list="departments" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Department" /><br />(needed for department directors only)
	    </div>
	    <div class="form-group">
		<label>Effective Date</label>
		<div class="date-range-picker">
		    <div>
			<s:if test="id == ''">
			    <s:select name="departmentEmployee.effective_date" value="" list="payPeriods" listKey="startDate" listValue="startDate" headerKey="-1" headerValue="Pick Start Date" /> (Start pay period date)	
			</s:if>
			<s:else>
			    <s:textfield name="departmentEmployee.effective_date" value="%{effective_date}" size="10" maxlength="10" cssClass="date" required="true" />
			</s:else>
		    </div>
		</div>
	    </div>
	    <div class="form-group">
		<label>Expire Date</label>
		<div class="date-range-picker">
		    <div>
			<s:if test="hasExpireDate()">
			    <s:textfield name="departmentEmployee.expire_date" value="%{expire_date}" size="10" maxlength="10" cssClass="date" />
			</s:if>
			<s:else>
			    <s:select name="departmentEmployee.expire_date" value="" list="payPeriods" listKey="endDate" listValue="endDate" headerKey="-1" headerValue="Pick Expire Date" /> (End pay period date)	
			</s:else>
		    </div>
		</div>
	    </div>
	    <div class="button-group">	    
		<s:if test="id == ''">
		    <s:submit name="action" type="button" value="Save" class="button"/>
		</s:if>
		
		<s:else>
		    <s:submit name="action" type="button" value="Save Changes" class="button"/>
		    <a href="<s:property value='#application.url' />deptEmpChange.action?id=<s:property value='id' />" class="button">Change Employee Department</a>
		    <a href="<s:property value='#application.url' />groupEmployee.action?emp_id=<s:property value='emp_id' />&department_id=<s:property value='department_id' />" class="button">Add Employee to a Group</a>


		</s:else>
	    </div>		
	</div>
    </s:form>
</div>
<%@ include file="footer.jsp" %>
