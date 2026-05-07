var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;

function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("subid").length;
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

	var len = response.getElementsByTagName("subid").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{

		var subid = response.getElementsByTagName("subid")[i].firstChild.nodeValue;
		var sub_des = response.getElementsByTagName("sub_des")[i].firstChild.nodeValue;
		var element_type = response.getElementsByTagName("element_type")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		var LIST_ORDER_SEQ = response.getElementsByTagName("LIST_ORDER_SEQ")[i].firstChild.nodeValue;
		//var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
            td.appendChild(vali);
            td.style.color ='green';
			td.align='center';
            tr.appendChild(td);
			
		} 
		else 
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
	        sch_id.value="subid="+subid;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(subid);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(sub_des);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(element_type);
		td3.appendChild(grad);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var grad1 = document.createTextNode(LIST_ORDER_SEQ);
		td4.appendChild(grad1);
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
	   document.Sub_types.CmdAdd.disabled=false;
	   document.Sub_types.CmdUpdate.disabled=true;
	   document.Sub_types.CmdDelete.disabled=true;
	   document.Sub_types.CmdValidate.disabled=true;

}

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
 {
   document.Sub_types.subid.value="";
   document.Sub_types.sub_des.value="";
   document.getElementById("element_type").value="0";
   document.getElementById("List_order").value="";
   document.Sub_types.subid.disabled=false;

   document.Sub_types.CmdAdd.disabled=false;
   document.Sub_types.CmdUpdate.disabled=true;
   document.Sub_types.CmdDelete.disabled=true;
   document.Sub_types.CmdValidate.disabled=true;
   document.Sub_types.CmdClear.disabled=false;
    
 }
 
 function Exit()
 {
    self.close();
 }
 
 
 function nullCheck()
 {
	
           if((document.Sub_types.subid.value==""))
           { 
                alert("Please Enter the Sub Type Id");
                document.Sub_types.subid.focus();
                return false;
           }
          else if(document.Sub_types.sub_des.value=="" )
           { 
                alert("Please Enter the Sub Type Description");
                document.Sub_types.subid.focus();
                return false;
           }
           else if(document.Sub_types.element_type.value=="0" )
          { 
               alert("Please Enter the Associated Pay Element Type");
               document.Sub_types.element_type.focus();
               return false;
          }
           if((document.Sub_types.subid.value.length>3))
           { 
                alert("Pay Element Sub Type Id Max 3 Characters are allowed");
                document.Sub_types.subid.focus();
                return false;
           }
          
          
                  
           return true;
     } 
 function callServer(command,param)
 {

	 
        var subid=document.Sub_types.subid.value;
        var sub_des=document.Sub_types.sub_des.value;
        var element_type=document.Sub_types.element_type.value;
        var List_order=document.Sub_types.List_order.value;
        var url="";
       if(command=="Add")
    	          {

    	            var flag=nullCheck();
    	            callServer('Check','null');
                  
    	            if(flag==true)
                    {
                    	
                     
                    	url="../../../../Hrm_pay_ele_sub_types_mst?command=Add&subid="+subid+"&sub_des="+sub_des+"&element_type="+element_type+"&List_order="+List_order;
                        var req=getTransport();
                        req.open("GET",url,true);   
                     
                        req.onreadystatechange=function()
                        {
                        	
                           processResponse(req);
                        };  
                        req.send(null);
                    
                    	
                    	
                    }

                	
                    
                    
                   
                    
        }
        else if(command=="Update")
        {
                    var flag=nullCheck();
                  
                    if(flag==true)
                    {
                    url="../../../../Hrm_pay_ele_sub_types_mst?command=update&subid=" +subid+"&sub_des="+sub_des+"&element_type="+element_type+"&List_order="+List_order;
                	//alert(url);
                    var req=getTransport();
                    req.open("GET",url,true); 
                   
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };  
                    req.send(null);
                    }

        }
        
        else if(command=="Delete")
        {  
        	      url="../../../../Hrm_pay_ele_sub_types_mst?command=delete&subid=" +subid;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                   url="../../../../Hrm_pay_ele_sub_types_mst?command=validate&subid=" +subid+"&sub_des="+sub_des+"&element_type="+element_type+"&List_order="+List_order;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
        else if(command=="Get")
        {            
        	
        	//alert("get inside");
            url="../../../../Hrm_pay_ele_sub_types_mst?command=Get";
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
            	 if(req.readyState==4)
                 { 
                 	
                     if(req.status==200)
                     {  
                    	
                    	 response=req.responseXML.getElementsByTagName("response")[0];
                       		changepagesize();
            				changepage();
                         
                         statusflag=true;
                       
                     }
                 }
            };   
                    req.send(null);
        }
        else if(command=="Check")
        { 
                    var flag=document.Sub_types.subid.value;
                    if(flag.length>0)
                    {
                    	url="../../../../Hrm_pay_ele_sub_types_mst?command=check&subid="+subid;
                 
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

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
 			
 			alert("Record Added Successfully");			
 			clearAll();
 			
 			
 		}
 	
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Sub Type Id Already Exist");
 			document.Sub_types.subid.value="";
 			return;
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 	 		
 	 		alert("Record Deleted Successfully");
 	 		clearAll();
 	 		
 	     }
	}
 	 	
 else
 	 	{
 	 		
 	 		alert("Process failure");
 	 	}

 	callServer('Get','null');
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
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../Hrm_pay_ele_sub_types_mst?command=edit&"+jid;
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
	 		var subid=response.getElementsByTagName("subid")[0].firstChild.nodeValue;
	 		var sub_des=response.getElementsByTagName("sub_des")[0].firstChild.nodeValue;
	 		var element_type=response.getElementsByTagName("element_type")[0].firstChild.nodeValue;
	 		var LIST_ORDER_SEQ=response.getElementsByTagName("LIST_ORDER_SEQ")[0].firstChild.nodeValue;
	 		
	 		var ProcessFlow=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		try{
	 		document.Sub_types.subid.value=subid;
	 		document.Sub_types.sub_des.value=sub_des;
	 		document.Sub_types.element_type.value=element_type;
	 		document.Sub_types.List_order.value=LIST_ORDER_SEQ;

	 		document.Sub_types.subid.disabled=true;
	 		//document.CadreForm.fin_year.disabled=true;
	 		document.Sub_types.CmdAdd.disabled=true;
	 	   document.Sub_types.CmdUpdate.disabled=false;
	 	   document.Sub_types.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR'){
	 		  document.Sub_types.CmdValidate.disabled=true;
	 		  document.Sub_types.CmdUpdate.disabled=true;
		 	   document.Sub_types.CmdDelete.disabled=true;
	 	   }
	 	   else{
	 		  document.Sub_types.CmdValidate.disabled=false;
	 		 document.Sub_types.CmdUpdate.disabled=false;   
	 		 document.Sub_types.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	   
	 		}
	 		catch(dd)
	 		{
	 			//alert(dd);
	 		}
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }