var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;

function Report()
{

    var yer=document.getElementById('output').value;
	document.Hrm_Lnadv_payele_link_mst.action="../../../../Hrm_Lnadv_payele_link_mst?output="+yer;
    document.Hrm_Lnadv_payele_link_mst.method="POST";
    document.Hrm_Lnadv_payele_link_mst.submit();

}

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
function changepage() 
{

	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	try
	{
	var len = response.getElementsByTagName("loancode").length;
//	alert(len);
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{
		
		var loanid = response.getElementsByTagName("loancodeid")[i].firstChild.nodeValue;
		var subid = response.getElementsByTagName("loancode")[i].firstChild.nodeValue;
		var sub_des = response.getElementsByTagName("ass_pay_id")[i].firstChild.nodeValue;
		var assid = response.getElementsByTagName("ass_pay_id_id")[i].firstChild.nodeValue;
		var element_type = response.getElementsByTagName("recovery")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		//var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	//alert(loanid);
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
            td.appendChild(vali);
            tr.appendChild(td);
			
		} 
		else 
		{

			var url = "javascript:viewDetails('" + loanid + "','"+assid+"')";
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
		
	
		tlist.appendChild(tr);

		seq++;
	}
	}
	
	/*else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
	}*/
	
	}
	catch(ee)
	{
		//alert(ee);
	} 		
	   document.Hrm_Lnadv_payele_link_mst.CmdAdd.disabled=false;
	   document.Hrm_Lnadv_payele_link_mst.CmdUpdate.disabled=true;
	   document.Hrm_Lnadv_payele_link_mst.CmdDelete.disabled=true;
	   document.Hrm_Lnadv_payele_link_mst.CmdValidate.disabled=true;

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
   document.Hrm_Lnadv_payele_link_mst.loancode.value="0";
   document.Hrm_Lnadv_payele_link_mst.ass_pay_id.value="0";
  // document.getElementById("recovery").value="";
   document.Hrm_Lnadv_payele_link_mst.loancode.disabled=false;
   document.Hrm_Lnadv_payele_link_mst.ass_pay_id.disabled=false;

   document.Hrm_Lnadv_payele_link_mst.CmdAdd.disabled=false;
   document.Hrm_Lnadv_payele_link_mst.CmdUpdate.disabled=true;
   document.Hrm_Lnadv_payele_link_mst.CmdDelete.disabled=true;
   document.Hrm_Lnadv_payele_link_mst.CmdValidate.disabled=true;
   document.Hrm_Lnadv_payele_link_mst.CmdClear.disabled=false;
  
   var rc=document.getElementsByName("recovery");
   // alert(rc.length);
    for(var i=0;i<rc.length;i++)
    {
    	
    	if(rc[i].checked)
    	{
    		//alert(i);
    		rc[i].checked=false;
    		break;
    	}
    }
    	
 }
 
 function Exit()
 {
    self.close();
 }
 
 
 function nullCheck()
 {
	
           if((document.Hrm_Lnadv_payele_link_mst.loancode.value=="0"))
           { 
                alert("Please Select the Loan Code Id");  
                return false;
           }
          else if(document.Hrm_Lnadv_payele_link_mst.ass_pay_id.value=="" )
           { 
                alert("Please Select the  Associated Pay Element Id");
                return false;
           }
           else if(document.Hrm_Lnadv_payele_link_mst.recovery.value=="0" )
          { 
               alert("Please Select Recovery Towards Option");
               return false;
          }
           var flags=false;
           var rc=document.getElementsByName("recovery");
           
           for(var i=0;i<rc.length;i++)
           {
           	
           	if(rc[i].checked)
           	{
           		//alert(i);
           		flags=true;
           		break;
           	}
           }
                if(flags==false)
                {
                  alert("Choose Recovery Towards");
                  return false;
                }
           return true;
     } 
 function callServer(command,param)
 {
	// alert(command);
	 	var recovery;
        var loancode=document.Hrm_Lnadv_payele_link_mst.loancode.value;
        var ass_pay_id=document.Hrm_Lnadv_payele_link_mst.ass_pay_id.value;
       
        var rc=document.getElementsByName("recovery");
       // alert(rc.length);
        for(var i=0;i<rc.length;i++)
        {
        	
        	if(rc[i].checked)
        	{
        		//alert(i);
        		recovery=rc[i].value;
        		break;
        	}
        	
        		
        }
       // alert(recovery);

        var url="";
       if(command=="Add")
    	          {


    	            var flag=nullCheck();
    	            if(flag==false)
    	            {
    	            	return;
    	            }
    	            callServer('Check','null');
                  
    	            if(flag==true)
                    {
                    	
                     
                    	url="../../../../Hrm_Lnadv_payele_link_mst?command=Add&loancode="+loancode+"&ass_pay_id="+ass_pay_id+"&recovery="+recovery;
                        var req=getTransport();
                        //alert(url);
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
                    url="../../../../Hrm_Lnadv_payele_link_mst?command=update&loancode="+loancode+"&ass_pay_id="+ass_pay_id+"&recovery="+recovery;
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
        	      url="../../../../Hrm_Lnadv_payele_link_mst?command=delete&loancode=" +loancode+"&ass_pay_id="+ass_pay_id;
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
                   url="../../../../Hrm_Lnadv_payele_link_mst?command=validate&loancode="+loancode+"&ass_pay_id="+ass_pay_id+"&recovery="+recovery;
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
            url="../../../../Hrm_Lnadv_payele_link_mst?command=Get";
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
            	 if(req.readyState==4)
                 { 
                 	
                     if(req.status==200)
                     {  
                    	 //alert(req.responseXML);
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
                    var flag=document.Hrm_Lnadv_payele_link_mst.loancode.value;
                    if(flag.length>0)
                    {
                    	url="../../../../Hrm_Lnadv_payele_link_mst?command=check&loancode="+loancode+"&ass_pay_id="+ass_pay_id;
                 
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
 			alert("Loan Code Already Exist");
 			document.Hrm_Lnadv_payele_link_mst.loancode.value="";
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
 function viewDetails(id,ascd)
 {
	
	// var jid=document.getElementById("id"+id).value;
	//alert(ascd);
	 url="../../../../Hrm_Lnadv_payele_link_mst?command=edit&loancode="+id+"&ass_pay_id_id="+ascd;
	 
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
 function editResponse(response1)
 {
	 //alert("edit");
	 var res=response1.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{      
	 		var loancode=response1.getElementsByTagName("loancode")[0].firstChild.nodeValue;
	 	//alert(loancode);
	 		var sub_des=response1.getElementsByTagName("ass_pay_id")[0].firstChild.nodeValue;
	 		var element_type=response1.getElementsByTagName("recovery")[0].firstChild.nodeValue;
	 		var ProcessFlow=response1.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		
	 		document.Hrm_Lnadv_payele_link_mst.loancode.value=loancode;
	 		document.Hrm_Lnadv_payele_link_mst.ass_pay_id.value=sub_des;
	 		
	 		
	 	var recv=document.getElementsByName("recovery");
	 		
	 	 for(var tt=0;tt<recv.length;tt++)
	 	 {
	 		 if(recv[tt].value==element_type)
	 		 {
	 			recv[tt].checked=true;
	 		 }
	 	 }
	 		//document.Hrm_Lnadv_payele_link_mst.recovery.value=element_type;
	 	
	 		
	 	 document.Hrm_Lnadv_payele_link_mst.ass_pay_id.disabled=true;
	 		document.Hrm_Lnadv_payele_link_mst.loancode.disabled=true;
	 		//document.CadreForm.fin_year.disabled=true;
	 		document.Hrm_Lnadv_payele_link_mst.CmdAdd.disabled=true;
	 	   document.Hrm_Lnadv_payele_link_mst.CmdUpdate.disabled=false;
	 	   document.Hrm_Lnadv_payele_link_mst.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR'){
	 		  document.Hrm_Lnadv_payele_link_mst.CmdValidate.disabled=true;
	 		  document.Hrm_Lnadv_payele_link_mst.CmdUpdate.disabled=true;
		 	   document.Hrm_Lnadv_payele_link_mst.CmdDelete.disabled=true;
	 	   }
	 	   else{
	 		  document.Hrm_Lnadv_payele_link_mst.CmdValidate.disabled=false;
	 		 document.Hrm_Lnadv_payele_link_mst.CmdUpdate.disabled=false;   
	 		 document.Hrm_Lnadv_payele_link_mst.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }