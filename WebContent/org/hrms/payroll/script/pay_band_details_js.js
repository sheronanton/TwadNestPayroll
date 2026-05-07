var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
function stateChanged()
{
    var flag,command,response;
    var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
  
    if(xmlhttp.readyState==4)
    {
    	
       if(xmlhttp.status==200)
       {
    	   
            response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            
            if(command=="get")
            {
            	
                if(flag=='success')
                {
                  
                    var empname=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
                     // var d_id=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
                      // var dob=response.getElementsByTagName("date_of_birth")[0].firstChild.nodeValue;
                     //   var gpfno=response.getElementsByTagName("gpf_no")[0].firstChild.nodeValue;
                      //  var emp_id=response.getElementsByTagName("emp_id")[0].firstChild.nodeValue;
                    document.getElementById("emp_name").value=empname;
                  //  document.getElementById("txtDOB").value=dob;
                    //document.getElementById("txtGpfNo").value=gpfno;
                  //  document.getElementById("designation").value=d_id;
                   // document.getElementById("txtEmpId").value=emp_id;
 
                     
                }
                else
                    {
                	alert('GPF No Does not Exist.');
                	
                	document.getElementById("gpfname").value="";
                	document.getElementById("emp_name").value="";
                	document.getElementById("designame").value="";
                	document.getElementById("off_name").value="";
                	
                    }
            } if(command=="checkgpf")
            {
            	
                if(flag=='success')
                {
                  
                   alert('This GPF NO Missing Credit/Debit is already submitted');
                   
                    document.getElementById("txtGpfNo").value="";
                    document.getElementById("emp_name").value="";
                    
                }
                
            }
       }
    }
}

function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("PAY_BAND_CODE").length;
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

	var len = response.getElementsByTagName("PAY_BAND_CODE").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{

		var PAY_BAND_CODE = response.getElementsByTagName("PAY_BAND_CODE")[i].firstChild.nodeValue;
		var START_PAY = response.getElementsByTagName("START_PAY")[i].firstChild.nodeValue;
		var END_PAY = response.getElementsByTagName("END_PAY")[i].firstChild.nodeValue;
		var LIST_ORDER_NO = response.getElementsByTagName("LIST_ORDER_NO")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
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
	        sch_id.value="paybandcode="+PAY_BAND_CODE;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(PAY_BAND_CODE);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(START_PAY);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(END_PAY);
		td3.appendChild(grad);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var listord = document.createTextNode(LIST_ORDER_NO);
		td4.appendChild(listord);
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
         iframe.innerHTML="<tr><td align=center colspan=5>There is No Date to Display</td></tr>";
	}
	   document.PaybandForm.CmdAdd.disabled=false;
	   document.PaybandForm.CmdUpdate.disabled=true;
	   document.PaybandForm.CmdDelete.disabled=true;
	   document.PaybandForm.CmdValidate.disabled=true;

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
   document.PaybandForm.paybandcode.value="";
   document.PaybandForm.startpay.value="";
   document.PaybandForm.endpay.value="";  
   document.PaybandForm.paybandcode.disabled=false;
   document.PaybandForm.listorderno.value=""; 

   document.PaybandForm.CmdAdd.disabled=false;
   document.PaybandForm.CmdUpdate.disabled=true;
   document.PaybandForm.CmdDelete.disabled=true;
   document.PaybandForm.CmdValidate.disabled=true;
   document.PaybandForm.CmdClear.disabled=false;
    
 }
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
           if((document.PaybandForm.paybandcode.value==""))
           { 
                alert("Please Enter the Pay Band Code");
                document.PaybandForm.PaybandForm.focus();
                return false;
           }
          else if(document.PaybandForm.startpay.value=="" )
           { 
                alert("Please Enter the Sart Basic");
                document.PaybandForm.startpay.focus();
                return false;
           }
           else if(document.PaybandForm.endpay.value=="" )
          { 
               alert("Please Enter the End Basic");
               document.PaybandForm.endpay.focus();
               return false;
          }
            var end=parseInt(document.PaybandForm.endpay.value);
          	var start=parseInt(document.PaybandForm.startpay.value);
          	if(start>end)
               { 
                    alert("End Basic Pay should be greater than Start Basic pay");
                    document.PaybandForm.endpay.focus();
                    return false;
               }
          	
          	 else if(document.PaybandForm.listorderno.value=="" )
             { 
                  alert("Please Enter the List order No");
                  document.PaybandForm.listorderno.focus();
                  return false;
             }
            
              return true;
  } 
 function nullChecknew()
 {
	
           if((document.PaybandForm.paybandcode.value==""))
           { 
                alert("Please Enter the Pay Band Code");
                document.PaybandForm.PaybandForm.focus();
                return false;
           }
          else if(document.PaybandForm.startpay.value=="" )
           { 
                alert("Please Enter the Sart Basic");
                document.PaybandForm.startpay.focus();
                return false;
           }
           else if(document.PaybandForm.endpay.value=="" )
          { 
               alert("Please Enter the End Basic");
               document.PaybandForm.endpay.focus();
               return false;
          }
            var end=parseInt(document.PaybandForm.endpay.value);
         	var start=parseInt(document.PaybandForm.startpay.value);
         	if(start>end)
              { 
                   alert("End Basic Pay should be greater than Start Basic pay");
                   document.PaybandForm.endpay.focus();
                   return false;
              }
         	
         	 else if(document.PaybandForm.listorderno.value=="" )
             { 
                  alert("Please Enter the List order No");
                  document.PaybandForm.listorderno.focus();
                  return false;
             }
           else
           {
            	   callServer('Check','null');
           }
                   
            return true;      
      
     } 
 function amountcheck()
 {
	 var startpay=document.PaybandForm.startpay.value;
     var endpay=document.PaybandForm.endpay.value;
     if(parseInt(startpay)> parseInt(endpay))	
     {
   	  alert("End Basic Pay should be greater than Start Basic Pay");
   	  document.PaybandForm.endpay.focus();
   	  return false;
     }
    
 }
 
 function callServer(command,param)
 {
	 
        var paybandcode=document.PaybandForm.paybandcode.value;
        var startpay=document.PaybandForm.startpay.value;
        var endpay=document.PaybandForm.endpay.value;
        var listorderno=document.PaybandForm.listorderno.value;
      
        var url="";
       if(command=="Add")
    	          {
    	            var flag=nullChecknew();
    	            
                    if(flag==true)
                    {
                    url="../../../../pay_band_details_serv?command=Add&paybandcode=" + paybandcode+"&startpay=" + startpay+"&endpay="+endpay+"&listorderno="+listorderno;
                                                                                        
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
                    	
                     url="../../../../pay_band_details_serv?command=update&paybandcode=" + paybandcode+"&startpay=" + startpay+"&endpay="+endpay+"&listorderno="+listorderno;	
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
        	      url="../../../../pay_band_details_serv?command=delete&paybandcode=" + paybandcode;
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
                    	
                     url="../../../../pay_band_details_serv?command=validate&paybandcode=" + paybandcode+"&startpay=" + startpay+"&endpay="+endpay+"&listorderno="+listorderno;	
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
            url="../../../../pay_band_details_serv?command=Get";
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
                    req.send(null);
        }
        else if(command=="Check")
        {
                    var flag=document.PaybandForm.paybandcode.value;
                    if(flag.length>0)
                    {
                    	 url="../../../../pay_band_details_serv?command=check&paybandcode=" + paybandcode;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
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
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the particular Pay Band Code");
 			
 			clearAll();
 			
 		}
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Pay Band code Already Exist");
 			document.PaybandForm.paybandcode.value="";
 			document.PaybandForm.paybandcode.focus();		
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="checkvalidGPF")
 		{
 			
 			
 			document.CadreForm.designame.value=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
 			document.CadreForm.off_name.value=response.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
 			checkflag=true;
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="checkvalidGPFFailure")
 		{
 			
 			alert("Not a Valid User");
 			document.CadreForm.gpfname.value="";
 			document.CadreForm.emp_name.value="";
 			document.CadreForm.designame.value="";
 			document.CadreForm.off_name.value="";
 			checkflag=false;
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 	 		
 	 		alert("Record Deleted Successfully");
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
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../pay_band_details_serv?command=edit&"+jid;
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
	 		var paybandcode=response.getElementsByTagName("paybandcode")[0].firstChild.nodeValue;
	 		var startpay=response.getElementsByTagName("startpay")[0].firstChild.nodeValue;
	 		var endpay=response.getElementsByTagName("endpay")[0].firstChild.nodeValue;
	 		var listorderno=response.getElementsByTagName("listorderno")[0].firstChild.nodeValue;
	 	
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	 		
	 		document.PaybandForm.paybandcode.value=paybandcode;
	 		document.PaybandForm.startpay.value=startpay;
	 		document.PaybandForm.endpay.value=endpay;
	 		document.PaybandForm.listorderno.value=listorderno;
	 		
	 	
	 		document.PaybandForm.paybandcode.disabled=true;
	 		//document.CadreForm.fin_year.disabled=true;
	 		document.PaybandForm.CmdAdd.disabled=true;
	 	   document.PaybandForm.CmdUpdate.disabled=false;
	 	   document.PaybandForm.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR'){
	 		  document.PaybandForm.CmdValidate.disabled=true;
	 		  document.PaybandForm.CmdUpdate.disabled=true;
		 	   document.PaybandForm.CmdDelete.disabled=true;
	 	   }
	 	   else{
	 		  document.PaybandForm.CmdValidate.disabled=false;
	 		 document.PaybandForm.CmdUpdate.disabled=false;   
	 		 document.PaybandForm.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }

 
	  
	  
	  