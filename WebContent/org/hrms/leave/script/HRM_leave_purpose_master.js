var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
function getTransport()
{
 var req = false;
 try 
 {
       req= new ActiveXObject("Msxml2.XMLHTTP");
 }
 catch (e) 
 {
       try 
       {
            req = new ActiveXObject("Microsoft.XMLHTTP");
       }
       catch (e2) 
       {
            req = false;
       }
 }
 if (!req && typeof XMLHttpRequest != 'undefined') 
 {
       req = new XMLHttpRequest();
 }   
 return req;
} 
var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";} 
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("PURPOSE_CODE").length;
	var cmbpage = document.getElementById("cmbpage");	 

	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject) {
			cmbpage.add(option, null);
		}
	}
	changepage();

}
function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("PURPOSE_CODE").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {
		var purpose_code = response.getElementsByTagName("PURPOSE_CODE")[i].firstChild.nodeValue;
		var purpose_desc = response.getElementsByTagName("PURPOSE_DESC")[i].firstChild.nodeValue;				
		var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");
		if (view == "FR") {
			var tid = document.createTextNode("Validated");
			td.appendChild(tid);
			tr.appendChild(td);
		}else{
			var url = "javascript:viewDetails('" + seq + "','"+purpose_code+"')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="&leavePurposeCode="+purpose_code+"&leavePurposeName="+purpose_desc;	        
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(purpose_code);
		td1.appendChild(tid);
		tr.appendChild(td1);
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(purpose_desc);
		td4.appendChild(tides);
		tr.appendChild(td4);
		if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td);
			vartab.appendChild(td1);
			vartab.appendChild(td4);	

		}else{
			tlist.appendChild(tr);
		}
		
		seq++;
	}
	}catch(err){
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}				
		document.leavepurpose.CmdAdd.disabled=false;
		document.leavepurpose.CmdUpdate.disabled=true;
		document.leavepurpose.CmdDelete.disabled=true;
		document.leavepurpose.CmdValidate.disabled=true;

}
 function clearAll(){
	 document.leavepurpose.leavePurposeCode.value="";
	 document.leavepurpose.leavePurposeDesc.value="";	 
	 document.leavepurpose.CmdAdd.disabled=false;
	 document.leavepurpose.CmdUpdate.disabled=true;
	 document.leavepurpose.CmdDelete.disabled=true;
	 document.leavepurpose.CmdValidate.disabled=true;
 }
 function Exit(){
    self.close();
 }
 function nullCheck(){
	  if(document.leavepurpose.leavePurposeDesc.value==""){ 
          alert("Please Enter the leave Purpose Description");          
          return false;
     }
    return true;
 }
 function callServer(command,param) {
	 var leave_purpose_id="";
       var purpose_desc=document.leavepurpose.leavePurposeDesc.value;      
       var url="";
       if(command=="Add"){
    	   	var flag=nullCheck();    	   	
            if(flag==true){
            	url="../../../../Purpose_Leave?command=Add&leavePurposeDesc="+purpose_desc;
                var req=getTransport();
                req.open("GET",url,true);   
                req.onreadystatechange=function(){
                       processResponse(req);
                 };   
                 req.send(null);
                }
        }else if(command=="Update"){
        			leave_purpose_id=document.leavepurpose.leavePurposeCode.value;
                    var flag=nullCheck();
                    if(flag==true){
        				//alert("previous "+document.getElementById('previous_lid').value+" lrid "+document.getElementById('previous_lrid').value);
                    	 url="../../../../Purpose_Leave?command=update&leavePurpose="+leave_purpose_id+"&leavePurposeDesc="+purpose_desc;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                   }
        }else if(command=="Delete"){
        	leave_purpose_id=document.leavepurpose.leavePurposeCode.value;
        	 url="../../../../Purpose_Leave?command=delete&leavePurpose="+leave_purpose_id+"&leavePurposeDesc="+purpose_desc;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }else if(command=="Validate"){
        			leave_purpose_id=document.leavepurpose.leavePurposeCode.value;
                    var flag=nullCheck();
                    if(flag==true){
                    	 url="../../../../Purpose_Leave?command=validate&leavePurpose="+leave_purpose_id+"&leavePurposeDesc="+purpose_desc;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    }
        }else if(command=="Get"){        	
            url="../../../../Purpose_Leave?command=Get";
            var req=getTransport();
            req.open("GET",url,true); 
            seq = 0;
            req.onreadystatechange=function(){
            	viewResponse(req);
            };
            req.send(null);
        }        
}  
 function processResponse(req)
 {
	 if(req.readyState==4)
     { 
         if(req.status==200)
         {  
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   updateResponse(baseResponse);
         }
     }
 }
var checkflag=false;
 function updateResponse(response)
 {
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			alert("Records Added Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			alert("Data already added for the particular Leave code & Leave name");
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Records Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Records Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		} 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Records Deleted Successfully");
 		clearAll();
 		callServer('Get','null');
 		}
 	}
 	else
 	{
 		alert("Process failure");
 	}
 }
 function viewResponse(req)
 {
	 if(req.readyState==4){ 
         if(req.status==200){
        	response=req.responseXML.getElementsByTagName("response")[0];        	
           	changepagesize();
			changepage();
            statusflag=true;
         }
     }
 }
 function viewDetails(id,lid)
 {
	 var jid=document.getElementById("id"+id).value;
	 //alert("jid "+jid);
	 //document.getElementById('previous_lid').value=lid;	 
	 url="../../../../Purpose_Leave?command=edit&"+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      };  
      req.send(null);
 }
 function editview(req)
 {
	 if(req.readyState==4)
     { 
         if(req.status==200)
         {  
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   editResponse(baseResponse);
         }
     } 
 }
 function editResponse(response)
 {
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{		 		
	 		var purposeCode=response.getElementsByTagName("PURPOSE_CODE")[0].firstChild.nodeValue;
	 		var purposeName=response.getElementsByTagName("PURPOSE_DESC")[0].firstChild.nodeValue;	 			 		
	 		var ProcessFlow=response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[0].firstChild.nodeValue;	 		
	 		
 			document.leavepurpose.leavePurposeCode.value=purposeCode;
 			document.leavepurpose.leavePurposeDesc.value=purposeName; 			
 			document.leavepurpose.CmdAdd.disabled=true;
 			document.leavepurpose.CmdUpdate.disabled=false;
 			document.leavepurpose.CmdDelete.disabled=false;
 			if(ProcessFlow=='FR'){
 				document.leavepurpose.CmdValidate.disabled=true;
 				document.leavepurpose.CmdUpdate.disabled=true;
 				document.leavepurpose.CmdDelete.disabled=true;
 			}else{
 				document.leavepurpose.CmdValidate.disabled=false; 
 				document.leavepurpose.CmdUpdate.disabled=false;
 				document.leavepurpose.CmdDelete.disabled=false;
	 	   }
	 	}else{
	 		alert("Process Failure");
	 	}
	 		
 }

 function calins(e,t)
 {
     var unicode=e.charCode? e.charCode : e.keyCode;
         //alert(unicode);
         //if(unicode !=8)
          
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
         {
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false; 
         }
 }
 function noEnter(e)
 {
   
    isIE=document.all? 1:0
       
    keyEntry = !isIE? e.which:event.keyCode;
                  
    if(keyEntry=='38')
    {
      return false;
    }
 }

	  