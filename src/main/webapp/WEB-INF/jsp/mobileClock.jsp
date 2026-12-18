<%@ include file="headerMin.jsp" %>
<style>  
 li  
 {  
     color:white;
     word-wrap: break-word;
     font-size: 3.0em;
 }
 button
 {
     background-color:#4CAF50;
     color: white;
     border: none;
     font-size: 3.0em;
     padding: 15px 32px;
     text-align: center;
 }
 a:link {
     color: yellow;
 }

 /* visited link */
 a:visited {
     color: #4CAF50;
 }

 /* mouse over link */
 a:hover {
     color: red;
 }
 .cards {
     display: grid;
     grid-template-columns: 1fr;
     gap: 1rem;
 }

 @media (min-width: 768px) {
     .cards {
	 grid-template-columns: repeat(3, 1fr);
     }
 }
</style>  
<br /><br />
<h1 style="font-size:3em">TimeTrack Mobile Login </h1>
<br />
<h1 style="font-size:2em" id="meta">&nbsp;</h1>		
<div class="time-clock">
    <s:if test="hasMessages()">
	<s:set var="messages" value="%{messages}" />		
	<%@ include file="messages.jsp" %>
    </s:if>
    <s:if test="hasErrors()">
	<h2 class="alert-full"> You may contact ITS for help.(812) 349-3454</h2>
    </s:if>
    <ul>
	<li>TimeTrack Mobile requires you to be at your work location to clock in and out so you must allow location sharing. </li>
	<li>On iPhone you will need to enable Location Services for the browsers you use for TimeTrack. </li>
	<ul>
	    <li>Go to Settings > Privacy > Location Services to turn Location Services on.</li>
	    <li>Enable Location Services for the browser then scroll down and tap the browser name (Chrome, Edge, Firefox, Safari, etc.) and set the browser to either 'Ask Next Time Or When I Share' or 'While Using the App'.</li>
	</ul>
	<li>On Android (may be different depending on the device and Android version) </li>
	<ul>
	    <li>Go to Settings > apps > web browser (Samsung Internet, Chrome, FireFox, etc) > Permissions > Location </li>
	    <li>Scroll down and pick 'Allow only when using the app' or 'Ask every time'</li>
	</ul>
	<li>Click on 'Next' to continue</li>
	<li>
	    If you encounter any problems, contact your manager and report the problem to ITS support at (812) 349-3454 or 
	    <a href="https://help.bloomington.in.gov"> online HelpDesk</a></li>
    </ul>
    <s:form name="locationForm" id="locationForm" type="post" action="./mobile.action" onsubmit="verifyLocation();return false;">
	<s:hidden name="mobile.user_lat" value="" id="user_lat" />
	<s:hidden name="mobile.user_long" value="" id="user_long" />
	<s:hidden name="action" value="" id="action_id" />
	<p id="lat_id">&nbsp;</p>
	<p id="lng_id">&nbsp;</p>
	<button id = "mylocation">Next</button>
	<br />
    </s:form>
</div>

<%@ include file="footer.jsp" %>
</div>
<script type="text/javascript" src="<s:property value='#application.url' />js/mobile-clock.js"></script>

<script type="text/javascript">
 <s:if test="hasErrors()">
 window.onload = function(){
     <s:iterator var="one" value="errors">
     alert("<s:property />");
     </s:iterator>
 }
 </s:if>
 function verifyLocation(){
     
 }
 function geoFindLocation() {
     var lat_id = document.getElementById("lat_id");
     var lng_id = document.getElementById("lng_id");
     var user_lat = document.getElementById('user_lat');
     var user_long = document.getElementById('user_long');
     var form_id = document.getElementById('locationForm');
     var action_id = document.getElementById('action_id');
     if(!navigator.geolocation){
	 alert("Geo Location is not supported or turned off on your device, please turn the location feature on to be able to use this app");
     }
     else{
	 const watchID = navigator.geolocation.getCurrentPosition((position, success, error, options) => {
	     checkLocation(position.coords.latitude, position.coords.longitude);
	     
	 });
     }
     function success(position) {
	 updateLocation(position.coords.latitude, position.coords.longitude);
     };
     
     function error() {
	 alert('Sorry, no location data available.');
     };
     
     const options = {
	 enableHighAccuracy: true,
	 maximumAge: 5,
	 timeout: 10
     };
     function checkLocation(lat, lng) {
	 lat_id.innerHTML = lat;
	 lng_id.innerHTML = lng;
	 document.getElementById('user_lat').value=lat;
	 document.getElementById('user_long').value=lng;	 
	 action_id.value = "checkLocation";	 
	 if(lat > 0){
	     form_id.submit();
	 }
     };
     function updateLocation(lat, lng) {
	 checkLocation(lat, lng);
     };		
 }
 document.querySelector('#mylocation').addEventListener('click', geoFindLocation);
 setTimeout(() => {
     window.top.location = "mobile.action";
 }, 20000);
</script>



