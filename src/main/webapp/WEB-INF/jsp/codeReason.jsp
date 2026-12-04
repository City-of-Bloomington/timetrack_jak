<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:if test="hasErrors()">
	<s:set var="errors" value="%{errors}" />			
	<%@ include file="errors.jsp" %>
    </s:if>		
    <s:elseif test="hasMessages()">
	<s:set var="messages" value="%{messages}" />			
	<%@ include file="messages.jsp" %>
    </s:elseif>
    <s:form action="codeReason" id="form_id" method="post">
	<s:hidden name="action2" id="action2" value="" />
	<s:if test="id == ''">
	    <h1>New Earn Code Reason</h1>
	</s:if>
	<s:else>
	    <h1>Edit Earn Code Reason: <s:property value="name" /></h1>
	    <s:hidden name="reason.id" value="%{id}" />
	    <s:hidden name="id" value="%{id}" />	    
	</s:else>
	<div class="width-one-half">
	    <s:if test="id != ''">
		<div class="form-group">
		    <label>ID:</label>
		    <s:property value="%{id}" />
		</div>
	    </s:if>
	    <div class="form-group">
		<label>Name:</label>
		<s:textfield name="reason.name" value="%{name}" required="true" size="30" maxlength="50" />
	    </div>
	    <div class="form-group">
		<label>Reason Category:</label>
		<s:select name="reason.reason_category_id" value="%{reason_category_id}" required="true" list="categories" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Category" />
	    </div>
	    <div class="form-group">
		<label>Description:</label>
		<s:textfield name="reason.description" value="%{description}" size="30" maxlength="80" />
	    </div>
	    <s:if test="id != ''">
		<div class="form-group">
		    <label>Inactive?:</label>
		    <s:checkbox name="reason.inactive" value="%{inactive}" /> Yes (check to dissable)
		</div>
	    </s:if>
	</div>
	<div class="button-group">
	    <s:if test="id == ''">
		<s:submit name="action" type="button" value="Save" />
	    </s:if><br />
	    <s:else>
		<s:submit name="action" type="button" value="Save Changes" />
		<a href="<s:property value='#application.url' />codeReason.action?action=Delete&id=<s:property value='id'/>" class="button">Delete </a>
		<a href="<s:property value='#application.url' />codeReason.action?" class="button">New Earn Code Reason </a>		
	    </s:else>				
	</div>
    </s:form>
    <s:if test="hasReasons()">
	<s:set var="reasons" value="%{reasons}" />
	<s:set var="reasonsTitle" value="reasonsTitle" />
	<%@ include file="codeReasons.jsp" %>
    </s:if>
</div>
<%@ include file="footer.jsp" %>
