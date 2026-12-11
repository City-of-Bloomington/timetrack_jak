<%@ include file="header.jsp" %>
<div class="internal-page">
    <s:form action="node" id="form_id" method="post" >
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
	    <h1>New Workflow Action</h1>
	</s:if>
	<s:else>
	    <h1>Edit Workflow Action: <s:property value="%{name}" /></h1>
	    <s:hidden id="node.id" name="node.id" value="%{id}" />
	    <s:hidden id="node.id" name="id" value="%{id}" />	    
	</s:else>
	<p>Please do not make changes to this list of workflow actions unless you are required by your managers to do so, as this may affect the workflow of the system.</p>
	<div class="width-one-half">
	    <s:if test="id != ''">
		<div class="form-group">
		    <label>ID</label>
		    <s:property value="id" /> </dd>
		</div>
	    </s:if>
	    <div class="form-group">
		<label>Name</label>
		<s:textfield name="node.name" value="%{name}" size="30" maxlength="70" required="true" />
	    </div>
	    <div class="form-group">
		<label>Description</label>
		<s:textarea name="node.description" value="%{description}" rows="5" cols="50" />
	    </div>
	    <div class="form-group">
		<label>Managers only?</label>
		<s:checkbox name="node.managers_only" value="%{managers_only}" fieldValue="true" />Yes
	    </div>
	    
	    <div class="form-group">
		<label>Annotation</label>
		<s:textfield name="node.annotation" value="%{annotation}" size="30" maxlength="50" />
	    </div>
	    <div class="form-group">
		<label>Inactive?</label>
		<s:checkbox name="node.inactive" value="%{inactive}" fieldValue="true" />Yes
	    </div>
	    <div class="button-group">	    
		<s:if test="id == ''">
		    <s:submit name="action" type="button" value="Save" class="button"/></dd>
		</s:if>
	    
		<s:else>
		    <s:submit name="action" type="button" value="Save Changes" class="button"/>
		    <s:submit name="action" type="button" value="Delete" class="button"/>		    
		    <a href="<s:property value='#application.url' />node.action" class="button">New Workflow Action</a>

		</s:else>
	    </div>
	</div>
    </s:form>
    
    <s:if test="id == ''">
	<s:if test="hasNodes()">
	    <s:set var="nodes" value="nodes" />
	    <s:set var="nodesTitle" value="nodesTitle" />
	    <%@ include file="nodes.jsp" %>
	</s:if>
    </s:if>
</div>
<%@ include file="footer.jsp" %>
