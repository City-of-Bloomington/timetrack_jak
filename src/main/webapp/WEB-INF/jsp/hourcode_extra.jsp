<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="hourcode_extra" id="form_id" method="post">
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
	    <h1>New Hour Code Additional Restriction</h1>
	</s:if>
	<s:else>
	    <h1>Edit Hour Code Additional Restriction id: <s:property value="id" /></h1>
	    <s:hidden name="extra.id" value="%{id}" />
	    <s:hidden name="id" value="%{id}" />
	</s:else>

	<div class="form-group">
	    <label># Times Per Day Allowed </label>
	    <s:textfield name="extra.timesPerDay" value="%{timesPerDay}" size="2" maxlength="2" />
	</div>
	<div class="form-group">
	    <label>Max Total ($) per Year </label>
	    <s:textfield name="extra.maxTotalPerYear" value="%{maxTotalPerYear}" size="4" maxlength="4" />
	</div>
	<div class="form-group">
	    <label>Earn Code Association Type:</label>
	    <s:radio name="extra.hourCodeAssociateType" value="%{hourCodeAssociateType}" list="types" />
	</div>
	<div class="form-group">
	    <label>Is Default Monetary Value Fixed? </label>
	    <s:checkbox name="extra.defaultValueFixed" value="%{defaultValueFixed}" /> Yes 
	</div>
	<s:if test="id != ''">
	    <div class="form-group">
		<label>Add Hour Code </label>
		<s:select name="extra.hour_code_id" value="%{hour_code_id}" list="hourCodes" listKey="id" listValue="codeInfo" headerKey="-1" headerValue="Select one to add" />
	    </div>
	    <div class="form-group">
		<label>Inactive ?</label>
		<s:checkbox name="extra.inactive" value="%{inactive}" /> Yes (check to dissable)
	    </div>
	    <s:if test="hasHourCodes()">
		<label>Included Hour Codes (select to delete)</label>
		<ul>
		<s:iterator var="one" value="hourCodes">		
		    <li><input type="checkbox" name="extra.delete_code_id" value="<s:property value='id' />"><s:property value="codeInfo" /></input></li>
		</s:iterator>
		</ul>
	    </s:if>
	</s:if>
	<div class="button-group">
	    <s:if test="id == ''">
		<s:submit name="action" type="button" value="Save" />
	    </s:if>
	    <s:else>
		<s:submit name="action" type="button" value="Save Changes" />
	    </s:else>
	</div>		
    </s:form>
    <s:if test="hasExtras()">
	<s:set var="hourcode_extras" value="%{extras}" />
	<s:set var="hourcode_extras_title" value="extrasTitle" />
	<%@ include file="hourcode_extras.jsp" %>
    </s:if>
</div>
<%@ include file="footer.jsp" %>
