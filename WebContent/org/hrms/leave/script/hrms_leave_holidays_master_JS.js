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
 
function clearAll()
{  for(var i=0;i<2;i++){
	document.leave_holiday.holiday_type[i].checked=false;
		
		}
	 document.leave_holiday.holiday_description.value="";
	 document.leave_holiday.holiday_date.value="";
	 document.leave_holiday.sno.value="";
  document.leave_holiday.CmdAdd.disabled=false;
  document.leave_holiday.CmdUpdate.disabled=true;
  document.leave_holiday.CmdDelete.disabled=true;
  document.leave_holiday.CmdValidate.disabled=true;
  document.leave_holiday.CmdClear.disabled=false;

}

 function Exit()
 {
    self.close();
 }
 function valButton(btn) {
	    var cnt = -1;
	    for (var i=btn.length-1; i > -1; i--) {
	        if (btn[i].checked) {cnt = i; i = -1;}
	    }
	    if (cnt > -1) return btn[cnt].value;
	    else return null;
	}
 function nullCheck()
 {
	 if(document.leave_holiday.holiday_description.value=="" || document.leave_holiday.holiday_description.value==0){
			alert("Enter Description");
			return false;
		}
		else if(document.leave_holiday.holiday_date.value=="" || document.leave_holiday.holiday_date.value==0){
			alert("Enter Holiday Date");
			return false;
		}
		else if(document.leave_holiday.holiday_type[0].checked==false && document.leave_holiday.holiday_type[1].checked==false){
			alert("select Holiday Type");
			return false;
		}
		
		else
			return true;        
         
     } 

 function callServer(command,param)
 {
	 
	 var sno=document.leave_holiday.sno.value;
	 var description=document.leave_holiday.holiday_description.value;
 		for(var i=0;i<2;i++){
			if(document.leave_holiday.holiday_type[i].checked)
				holiday_type=document.leave_holiday.holiday_type[i].value;
 			}
 		var holiday_date=document.leave_holiday.holiday_date.value;
        var url="";
       if(command=="Add")
    	          {
    	            var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                	url="../../../../Leave_Holidays_Master_serv?command=Add&description="+description+"&holiday_date="+holiday_date+"&holiday_type="+holiday_type;
                    var req=getTransport();
                    req.open("GET",url,true);   
                    
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    }   
                    req.send(null);
                    }
                   
                    
        }
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    	url="../../../../Leave_Holidays_Master_serv?command=update&sno="+sno+"&description="+description+"&holiday_date="+holiday_date+"&holiday_type="+holiday_type;
                            var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
        
        else if(command=="Delete")
        {  
        	      url="../../../../Leave_Holidays_Master_serv?command=delete&&sno="+sno;
         //alert(url);
        	      var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	url="../../../../Leave_Holidays_Master_serv?command=validate&sno="+sno+"&description="+description+"&holiday_date="+holiday_date+"&holiday_type="+holiday_type;
                    	 //alert(url);
                          var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
        else if(command=="Get")
        {            
        	
        	//alert("get inside");    	
        	
            url="../../../../Leave_Holidays_Master_serv?command=Get";
           // alert(url);
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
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
 			
 			alert("Data already added for the particular Leave  Code");
 			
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
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Leave Type code Already Exist");
 			document.leave_holiday.leavetypecode.value="";
 			document.leave_holiday.leavetypecode.focus();		
 		}
 		
 		
 		else{
 		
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
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {   response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function changepagesize()
 {
 	
 	pagesize = document.getElementById("cmbpagination").value;
 	var len = response.getElementsByTagName("HOLIDAY_SLNO").length;
 	 var cmbpage = document.getElementById("cmbpage");

 	try {
 		cmbpage.innerHTML = "";
 	} catch (e) {
 		cmbpage.innerText = "";
 	}

 	// alert("page size(cmbpagination)"+pagesize);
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

 	var len = response.getElementsByTagName("HOLIDAY_SLNO").length;
 	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
 		{
 	var pageno = document.getElementById("cmbpage").value;

 	var ul = 0, ll = 0;

 	ul = pageno * pagesize;
 	ll = ul - pagesize;

 	for ( var i = ll; i < ul; i++) {

 		var HOLIDAY_SLNO = response.getElementsByTagName("HOLIDAY_SLNO")[i].firstChild.nodeValue;
 		var HOLIDAY_DATE = response.getElementsByTagName("HOLIDAY_DATE")[i].firstChild.nodeValue;
 		
 		var HOLIDAY_DESC = response.getElementsByTagName("HOLIDAY_DESC")[i].firstChild.nodeValue;
 		var HOLIDAY_TYPE = response.getElementsByTagName("HOLIDAY_TYPE")[i].firstChild.nodeValue;
 		if(HOLIDAY_TYPE=="RH")
 			HOLIDAY_TYPE="Restricted Holiday";
 			else
 				HOLIDAY_TYPE="Closed Holiday";
 		var valid='VALIDATED';
 		
 		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
 		//var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;

 		var tr = document.createElement("TR");
 		tr.id = seq;
 		var td = document.createElement("TD");
 		var anc = document.createElement("A");

 		if (view == "FR") {
 			
 	 		var tid = document.createTextNode(valid);
 	 		
 	 		td.appendChild(tid);
 	 	    td.style.color ='green';
 			tr.appendChild(td);
 		} else 
 		{

 			var url = "javascript:viewDetails('" + seq + "')";
 			anc.href = url;
 			var edit = document.createTextNode("Edit");
 			anc.appendChild(edit);
 			td.appendChild(anc);
 			var sch_id=document.createElement("TEXT");
 	        sch_id.type="hidden";
 	        sch_id.name="name"+seq;
 	        sch_id.id="id"+seq;
 	        sch_id.value=HOLIDAY_SLNO;
 	        td.appendChild(sch_id);
 			tr.appendChild(td);
 		}

// 		var td1 = document.createElement("TD");
// 		var tid = document.createTextNode(HOLIDAY_SLNO);
// 		td1.appendChild(tid);
// 		tr.appendChild(td1);
 		
 		var td2 = document.createElement("TD");
 		var tid = document.createTextNode(HOLIDAY_DESC);
 		td2.appendChild(tid);
 		tr.appendChild(td2);
 		
 		var td3 = document.createElement("TD");
 		var tdesc = document.createTextNode(HOLIDAY_DATE);
 		td3.appendChild(tdesc);
 		tr.appendChild(td3);

 		var td4 = document.createElement("TD");
 		var grad = document.createTextNode(HOLIDAY_TYPE);
 		td4.appendChild(grad);
 		tr.appendChild(td4);		
 		
 	
 		tlist.appendChild(tr);

 		seq++;
 	}
 	}
 	else{
 		 var iframe=document.getElementById("tblList");
          iframe.focus();
 		 if(navigator.appName.indexOf('Microsoft')!=-1)
              iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
          else
              iframe.innerText="There is No Date to Display";
          iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
 	}
 	   document.leave_holiday.CmdAdd.disabled=false;
 	   document.leave_holiday.CmdUpdate.disabled=true;
 	   document.leave_holiday.CmdDelete.disabled=true;
 	   document.leave_holiday.CmdValidate.disabled=true;

 }

 
 
 
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	 //alert(jid);
	
	 url="../../../../Leave_Holidays_Master_serv?command=edit&jid="+jid;
	
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      }   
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
	 		var HOLIDAY_SLNO=response.getElementsByTagName("HOLIDAY_SLNO")[0].firstChild.nodeValue;
	 		//alert(leavetypecode);
	 		
	 		var HOLIDAY_DESC=response.getElementsByTagName("HOLIDAY_DESC")[0].firstChild.nodeValue;
	 		
	 		var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		var HOLIDAY_TYPE=response.getElementsByTagName("HOLIDAY_TYPE")[0].firstChild.nodeValue;
	 		var HOLIDAY_DATE=response.getElementsByTagName("HOLIDAY_DATE")[0].firstChild.nodeValue;
	 		document.leave_holiday.sno.value=HOLIDAY_SLNO;
	 		document.leave_holiday.holiday_description.value=HOLIDAY_DESC;	
	 		document.leave_holiday.holiday_date.value=HOLIDAY_DATE;	 
	 		if(HOLIDAY_TYPE=="CH")
	 			document.leave_holiday.holiday_type[0].checked=true;
	 			
	 		else
	 			document.leave_holiday.holiday_type[1].checked=true;
	 	
	 		//document.CadreForm.fin_year.disabled=true;
	 		document.leave_holiday.CmdAdd.disabled=true;
	 	   document.leave_holiday.CmdUpdate.disabled=false;
	 	   document.leave_holiday.CmdDelete.disabled=false;
	 	   if(PROCESS_FLOW_ID=='FR'){
	 		  document.leave_holiday.CmdValidate.disabled=true;
	 		  document.leave_holiday.CmdUpdate.disabled=true;
		 	   document.leave_holiday.CmdDelete.disabled=true;
	 	   }
	 	   else{
	 		  document.leave_holiday.CmdValidate.disabled=false;
	 		 document.leave_holiday.CmdUpdate.disabled=false;   
	 		 document.leave_holiday.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }

 function print_report(){
	 
	 url="../../../../Leave_Holidays_Master_serv?command=report&rtype=pdf";
	
	 document.leave_holiday.action=url;
	   document.leave_holiday.method="POST";
	   document.leave_holiday.submit();
   
 }
	  
 function report(req)
 {
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {  
        	 
        	
         }
     } 
 }	  
	  