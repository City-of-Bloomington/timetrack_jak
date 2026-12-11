<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="salaryGroup" id="form_id" method="post" >
	<s:if test="hasMessages()">
	    <s:set var="messages" value="messages" />			
	    <%@ include file="messages.jsp" %>
	</s:if>
	<s:elseif test="hasErrors()">
	    <s:set var="errors" value="errors" />			
	    <%@ include file="errors.jsp" %>
	</s:elseif>	
	<s:hidden name="action2" id="action2" value="" />
	<s:if test="id == ''">
	    <h1>New Salary Group</h1>
	</s:if>
	<s:else>
	    <h1>Edit Salary Group </h1>
	    <s:hidden name="salaryGroup.id" value="%{id}" />
	    <s:hidden name="id" value="%{id}" />	    
	</s:else>
	<div class="width-one-half">
	    <s:if test="id != ''">
		<div class="form-group">
		    <label>ID</label>
		    <s:property value="id" />
		</div>
	    </s:if>
	    
	    <div class="form-group">
		<label>Name</label>
		<s:textfield name="salaryGroup.name" value="%{name}" size="30" maxlength="70" requiredLabel="true" required="true" id="type_name_id" />
	    </div>
	    
	    <div class="form-group">
		<label>Description</label>
		<s:textarea name="salaryGroup.description" value="%{description}" rows="5" cols="50" />
	    </div>
	    
	    <div class="form-group">
		<label>Default Reg Code</label>
		<s:select name="salaryGroup.default_regular_id" value="%{default_regular_id}" list="hourCodes" listKey="id" listValue="name" headerKey="-1" headerValue="Pick Default Earn Code"/><br />
		(Each salary group need one default regular earn code)
	    </div>
	    <div class="form-group">
		<label>Excess Culculation Type</label>
		<s:radio name="salaryGroup.excess_culculation" value="%{excess_culculation}"  list="excessTypes" />
	    </div>			
	    <div class="form-group">
		<label>Inactive?</label>
		<s:checkbox name="salaryGroup.inactive" value="%{inactive}" fieldValue="true" />Yes
	    </div>
	    <div class="button-group">	    
		<s:if test="id == ''">
		    <s:submit name="action" type="button" value="Save" class="button"/></dd>
		</s:if>
		<s:else>
		    <s:submit name="action" type="button" value="Save Changes" class="button"/>
		    <s:submit name="action" type="button" value="Delete" class="button"/>
		</s:else>
	    </div>
	</div>
    </s:form>
    <s:if test="salaryGroups != null">
	<s:set var="salaryGroups" value="salaryGroups" />
	<s:set var="salaryGroupsTitle" value="'Salary Groups'" />
	<%@ include file="salaryGroups.jsp" %>
    </s:if>
</div>
<%@ include file="footer.jsp" %>
