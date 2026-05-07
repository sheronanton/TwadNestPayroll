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
 
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("LEAVE_TYPE_CODE").length;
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
	var len = response.getElementsByTagName("LEAVE_TYPE_CODE").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {
		var leave_code = response.getElementsByTagName("LEAVE_TYPE_CODE")[i].firstChild.nodeValue;
		var leave_name = response.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;				
		var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
		var listseqno = response.getElementsByTagName("LIST_ORDER_SEQ")[i].firstChild.nodeValue;
		
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");
		if (view == "FR") {
			var tid = document.createTextNode("Validated");
			
			td.appendChild(tid);
			 td.style.color ='green';
			tr.appendChild(td);
		}else{
			var url = "javascript:viewDetails('" + seq + "','"+leave_code+"')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="&leaveCode="+leave_code+"&leaveName="+leave_name;	        
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(leave_code);
		td1.appendChild(tid);
		tr.appendChild(td1);
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(leave_name);
		td4.appendChild(tides);
		tr.appendChild(td4);		
		var td5 = document.createElement("TD");
		var tides = document.createTextNode(listseqno);
		td5.appendChild(tides);
		tr.appendChild(td5);		
		
		
		
		
		tlist.appendChild(tr);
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
		document.leaveMaster.CmdAdd.disabled=false;
		document.leaveMaster.CmdUpdate.disabled=true;
		document.leaveMaster.CmdDelete.disabled=true;
		document.leaveMaster.CmdValidate.disabled=true;

}
 function clearAll(){
	 document.leaveMaster.leaveCode.value="";
	 document.leaveMaster.leaveName.value="";
	 document.leaveMaster.listseqno.value="";
	 document.leaveMaster.leaveCode.disabled=false;
	 document.leaveMaster.CmdAdd.disabled=false;
	 document.leaveMaster.CmdUpdate.disabled=true;
	 document.leaveMaster.CmdDelete.disabled=true;
	 document.leaveMaster.CmdValidate.disabled=true;
 }
 function Exit(){
    self.close();
 }
 function nullCheck(){	 
	 if(document.leaveMaster.leaveCode.value==""){ 
          alert("Please Enter leave type code");          
          return false;
     }
	 if(document.leaveMaster.leaveName.value==""){ 
          alert("Please Enter leave type name");          
          return false;
     }
	 if(document.leaveMaster.listseqno.value=="")
	 {
		 alert("Please Enter List Order Seq. No");
		 return false;
	 }
    return true;
 }
 function callServer(command,param)
 {     var leave_code_id=document.leaveMaster.leaveCode.value;
       var leave_name=document.leaveMaster.leaveName.value;   
       var order_seq=document.leaveMaster.listseqno.value;
       var url="";
       if(command=="Add"){
    	   	var flag=nullCheck();    	   	
            if(flag==true){
            	url="../../../../Leave_type_Mst?command=Add&leaveCode="+leave_code_id+"&leaveName="+leave_name+"&listseqno="+order_seq;
                var req=getTransport();
                req.open("GET",url,true);   
                req.onreadystatechange=function(){
                       processResponse(req);
                 };   
                 req.send(null);
                }
        }else if(command=="Update"){
                    var flag=nullCheck();
                    if(flag==true){
        				//alert("previous "+document.getElementById('previous_lid').value+" lrid "+document.getElementById('previous_lrid').value);
                    	 url="../../../../Leave_type_Mst?command=update&leaveCode="+leave_code_id+"&leaveName="+leave_name+"&listseqno="+order_seq;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                   }
        }else if(command=="Delete"){  
        	 url="../../../../Leave_type_Mst?command=delete&leaveCode="+leave_code_id+"&leaveName="+leave_name+"&listseqno="+order_seq;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }else if(command=="Validate"){
                    var flag=nullCheck();
                    if(flag==true){
                    	 url="../../../../Leave_type_Mst?command=validate&leaveCode="+leave_code_id+"&leaveName="+leave_name+"&listseqno="+order_seq;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    }
        }else if(command=="Get"){        	
            url="../../../../Leave_type_Mst?command=Get";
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
 function updateResponse(response){
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success"){
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added"){
 			alert("Records Added Successfully");
 			clearAll();
 			callServer('Get','null');
 		}else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded"){
 			alert("Data already added for the particular Leave code & Leave name");
 			clearAll();
 		}else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update"){
 			alert("Records Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate"){
 			alert("Records Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete"){
 		alert("Records Deleted Successfully");
 		clearAll();
 		callServer('Get','null');
 		}
 	}else{
 		alert("Process failure");
 	}
 }
 function viewResponse(req){
	 if(req.readyState==4){ 
         if(req.status==200){
        	response=req.responseXML.getElementsByTagName("response")[0];        	
           	changepagesize();
			changepage();
            statusflag=true;
         }
     }
 }
 function viewDetails(id,lid){
	 var jid=document.getElementById("id"+id).value;
	 //alert("jid "+jid);
	 //document.getElementById('previous_lid').value=lid;	 
	 url="../../../../Leave_type_Mst?command=edit&"+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      };  
      req.send(null);
 }
 function editview(req){
	 if(req.readyState==4){ 
         if(req.status==200){        	 
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   	 editResponse(baseResponse);
         }
     } 
 }
 function editResponse(response){
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success"){		 		
	 		var leaveCode=response.getElementsByTagName("LEAVE_TYPE_CODE")[0].firstChild.nodeValue;
	 		var leaveName=response.getElementsByTagName("LEAVE_TYPE_NAME")[0].firstChild.nodeValue;	 			 		
	 		var ProcessFlow=response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[0].firstChild.nodeValue;	
	 		var listseqno=response.getElementsByTagName("LIST_ORDER_SEQ")[0].firstChild.nodeValue;	
	 		
	 		
	 		
 			document.leaveMaster.leaveCode.value=leaveCode;
 			document.leaveMaster.leaveName.value=leaveName;
 			document.leaveMaster.listseqno.value=listseqno;
 			document.leaveMaster.leaveCode.disabled=true;
 			document.leaveMaster.CmdAdd.disabled=true;
 			document.leaveMaster.CmdUpdate.disabled=false;
 			document.leaveMaster.CmdDelete.disabled=false;
 			if(ProcessFlow=='FR'){
 				document.leaveMaster.CmdValidate.disabled=true;
 				document.leaveMaster.CmdUpdate.disabled=true;
 				document.leaveMaster.CmdDelete.disabled=true;
 			}else{
 				document.leaveMaster.CmdValidate.disabled=false; 
 				document.leaveMaster.CmdUpdate.disabled=false;
 				document.leaveMaster.CmdDelete.disabled=false;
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

 function numbersonly1(e, t) {

		var unicode = e.charCode ? e.charCode : e.keyCode;
		if (unicode == 13) {
			try {
				t.blur();
			} catch (e) {
			}
			return true;

		}
		if (unicode != 8 && unicode != 9) {
			if (unicode < 48 || unicode > 57)
				return false;
		}
	}