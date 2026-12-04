<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="reasonCategory" id="form_id" method="post">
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
	    <h1>Code Reason Category</h1>
	</s:if>
	<s:else>
	    <h1>Code Reason Category: <s:property value="name" /></h1>
	    <s:hidden name="reasonCategory.id" value="%{id}" />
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
		<s:textfield name="reasonCategory.name" value="%{name}" required="true" size="30" maxlength="50" />
	    </div>
	</div>
	<div class="button-group">
	    <s:if test="id == ''">
		<s:submit name="action" type="button" value="Save" />
	    </s:if><br />
	    <s:else>
		<s:submit name="action" type="button" value="Save Changes" />
		<a href="<s:property value='#application.url' />reasonCategory.action?action=Delete&id=<s:property value='id' />" class="button">Delete</a>
		<a href="<s:property value='#application.url' />reasonCategory.action?" class="button">New Reason Category</a>				
	    </s:else>				
	</div>
    </s:form>
    <s:if test="hasCategories()">
	<s:set var="categories" value="%{categories}" />
	<s:set var="categoriesTitle" value="categoriesTitle" />
	<%@ include file="reasonCategories.jsp" %>
    </s:if>
</div>
<%@ include file="footer.jsp" %>
