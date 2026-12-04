<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="hourcodeExtraCondition" id="form_id" method="post">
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
	    <h1>New Earn Code Extra Restriction</h1>
	</s:if>
	<s:else>
	    <h1>Edit Earn Code Extra Restriction id: <s:property value="id" /></h1>
	    <s:hidden name="hourcodeCondition.id" value="%{id}" />
	    <s:hidden name="id" value="%{id}" />	    
	</s:else>

	<div class="form-group">
	    <label>Earn Code</label>
	    <s:select name="hourcodeCondition.hourCode_id" value="%{hourCode_id}" required="true" list="hourcodes" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Hour Code" />
	</div>
	<div class="form-group">
	    <label># Times Per Day Allowed </label>
	    <s:textfield name="hourcodeCondition.timesPerDay" value="%{timesPerDay}" size="2" maxlength="2" />
	</div>
	<div class="form-group">
	    <label>Max Total ($) per Year </label>
	    <s:textfield name="hourcodeCondition.maxTotalPerYear" value="%{maxTotalPerYear}" size="4" maxlength="4" />
	</div>
	<div class="form-group">
	    <label>Earn Code Association Type:</label>
	    <s:radio name="hourcodeCondition.hourCodeAssociateType" value="%{hourCodeAssociateType}" list="types" />
	</div>
	<div class="form-group">
	    <label>Is Default Monetary Value Fixed? </label>
	    <s:checkbox name="hourcodeCondition.defaultValueFixed" value="%{defaultValueFixed}" /> Yes 
	</div>
	<s:if test="hourcodeCondition.id != ''">
	    <div class="form-group">
		<label>Inactive ?</label>
		<s:checkbox name="hourcodeCondition.inactive" value="%{inactive}" /> Yes (check to dissable)
	    </div>
	</s:if>
	<div class="button-group">
	    <s:if test="id == ''">
		<s:submit name="action" type="button" value="Save" />
	    </s:if>
	    <s:else>
		<s:submit name="action" type="button" value="Save Changes" />
		<a href="<s:property value='#application.url' />hourcodeExtraCondition.action?action=Delete&id=<s:property value='id' />" class="button">Delete</a>		
		<a href="<s:property value='#application.url' />hourcodeExtraCondition.action?" class="button">New Earn Code Extra Restriction</a>		

	    </s:else>
	</div>		
    </s:form>
    <s:if test="hasConditions()">
	<s:set var="hourcodeConditions" value="%{conditions}" />
	<s:set var="hourcodeConditionsTitle" value="hourcodeConditionsTitle" />
	<%@ include file="hourcodeExtraConditions.jsp" %>
    </s:if>
</div>
<%@ include file="footer.jsp" %>
