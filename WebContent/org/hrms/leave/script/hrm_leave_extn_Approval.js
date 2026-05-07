
function getApprovalId()
{
	var empId=document.leave_approval_form.txtEmployeeid.value;
	//alert(empId);
	url="../../../../leave_extn_approval_form_details?command=getapproval_Id&empId="+empId;

    var req=getTransport();
    req.open("GET",url,true);  
   
    req.onreadystatechange=function()
    {
    	 if(req.readyState==4)
    	    {
    	    	
    	       if(req.status==200)
    	       {
    	    	   
    	            response=req.responseXML.getElementsByTagName("response")[0];
    	            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
    	            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	            //alert(flag);
    	            if(command=="getApp_Id")
    	            {
    	            	var flag1 = true;
    	            	if(flag=="success")
    	            	{
    	            	 var type=document.getElementById("leaveReq_id");   
    	      		  // var baseResponse=req.responseXML.getElementsByTagName("response")[0];
    	                 //alert(baseResponse);
    	                // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	      			var len=response.getElementsByTagName("record").length;
    	      			
    	      		
    	      			
    	      			
    	      			try {
    	      				type.innerHTML = "";
    	      			} catch (e) {
    	      				type.innerText = "";
    	      			}

    	      			// alert("page size(cmbpagination)"+pagesize);
    	      			
    	      				
    	      			
    	      			
    	      			//alert(len);
    	      			
    	      			
    	      			
    	      			
    	      			
    	      	         //var   
    	      			for(var k=0;k<len;k++)
    	      	        {
    	      				var id = response.getElementsByTagName("appid")[k].firstChild.nodeValue;
    	      				var name = response.getElementsByTagName("appvalue")[k].firstChild.nodeValue;
    	      				
    	      				
    	      				if(flag1)
    	      				{
    	      					//alert(name);
    	      					var option1 = document.createElement("OPTION");
    	      					option1.text = "--Leave Approval Id--";
        	      				option1.value = "";
        	      				//option1.innerHTML="<center></center> ";
        	      				try {
        	      					type.add(option1);
        	      				} catch (errorObject) {
        	      					type.add(option1, null);
        	      					//alert(errorObject);
        	      				}
        	      				flag1=false;
        	      				//alert(name+flag1);
    	      				}
    	      				//alert("ss");
    	      				var option = document.createElement("OPTION");
    	      				option.text = name;
    	      				option.value = id;
    	      				//option.innerHTML="<center></center> ";
    	      				
    	      				try {
    	      					type.add(option);
    	      				} catch (errorObject) {
    	      					type.add(option, null);
    	      					//alert(errorObject);
    	      				}
    	      				//alert('hi before');
    	      				
    	      			//alert(k);
    	      				 
    	      				 
    	      	        }
    	      		  
    	            }
    	            	else if(flag=="nodata")
    	            	{
    	            		//alert("hdfh");
    	            		 var type=document.getElementById("leaveReq_id");  
    	            		 try {
    	    	      				type.innerHTML = "";
    	    	      			} catch (e) {
    	    	      				type.innerText = "";
    	    	      			}
    	            		var option = document.createElement("OPTION");
    	      				
    	      					option.text = "--Leave Approval Id--";
        	      				option.value = "";
        	      				//option.innerHTML="<center></center> ";
        	      				try {
        	      					type.add(option);
        	      				} catch (errorObject) {
        	      					type.add(option, null);
        	      				}
        	      				
    	      				
    	            	}
    	            	}
    	       }
    	    }
    	
    }   ;
    req.send(null);	
    
}
function getAppId()
{
	var empId=document.leave_approval_form.txtEmployeeid.value;
	//alert(empId);
	url="../../../../leave_extn_approval_form_details?command=getApp_Id&empId="+empId;

    var req=getTransport();
    req.open("GET",url,true);  
   
    req.onreadystatechange=function()
    {
    	 if(req.readyState==4)
    	    {
    	    	
    	       if(req.status==200)
    	       {
    	    	   
    	            response=req.responseXML.getElementsByTagName("response")[0];
    	            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
    	            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	            //alert(flag);
    	            if(command=="getApp_Id")
    	            {
    	            	var flag1 = true;
    	            	if(flag=="success")
    	            	{
    	            	 var type=document.getElementById("leaveReq_id");   
    	      		  // var baseResponse=req.responseXML.getElementsByTagName("response")[0];
    	                 //alert(baseResponse);
    	                // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	      			var len=response.getElementsByTagName("record").length;
    	      			
    	      		
    	      			
    	      			
    	      			try {
    	      				type.innerHTML = "";
    	      			} catch (e) {
    	      				type.innerText = "";
    	      			}

    	      			// alert("page size(cmbpagination)"+pagesize);
    	      			
    	      				
    	      			
    	      			
    	      			//alert(len);
    	      			
    	      			
    	      			
    	      			
    	      			
    	      	         //var   
    	      			for(var k=0;k<len;k++)
    	      	        {
    	      				var id = response.getElementsByTagName("appid")[k].firstChild.nodeValue;
    	      				var name = response.getElementsByTagName("appvalue")[k].firstChild.nodeValue;
    	      				
    	      				
    	      				if(flag1)
    	      				{
    	      					//alert(name);
    	      					var option1 = document.createElement("OPTION");
    	      					option1.text = "--Leave Extension Id--";
        	      				option1.value = "";
        	      				//option1.innerHTML="<center></center> ";
        	      				try {
        	      					type.add(option1);
        	      				} catch (errorObject) {
        	      					type.add(option1, null);
        	      					//alert(errorObject);
        	      				}
        	      				flag1=false;
        	      				//alert(name+flag1);
    	      				}
    	      				//alert("ss");
    	      				var option = document.createElement("OPTION");
    	      				option.text = name;
    	      				option.value = id;
    	      				//option.innerHTML="<center></center> ";
    	      				
    	      				try {
    	      					type.add(option);
    	      				} catch (errorObject) {
    	      					type.add(option, null);
    	      					//alert(errorObject);
    	      				}
    	      				//alert('hi before');
    	      				
    	      			//alert(k);
    	      				 
    	      				 
    	      	        }
    	      		  
    	            }
    	            	else if(flag=="nodata")
    	            	{
    	            		//alert("hdfh");
    	            		 var type=document.getElementById("leaveReq_id");  
    	            		 try {
    	    	      				type.innerHTML = "";
    	    	      			} catch (e) {
    	    	      				type.innerText = "";
    	    	      			}
    	            		var option = document.createElement("OPTION");
    	      				
    	      					option.text = "--Leave Application Id--";
        	      				option.value = "";
        	      				//option.innerHTML="<center></center> ";
        	      				try {
        	      					type.add(option);
        	      				} catch (errorObject) {
        	      					type.add(option, null);
        	      				}
        	      				
    	      				
    	            	}else if(flag=="isExist"){
    	            		alert("Record already Exist please use the validate form");
    	            		var type=document.getElementById("leaveReq_id");  
   	            		 try {
   	    	      				type.innerHTML = "";
   	    	      			} catch (e) {
   	    	      				type.innerText = "";
   	    	      			}
   	            		var option = document.createElement("OPTION");
   	      				
   	      					option.text = "--Leave Application Id--";
       	      				option.value = "";
       	      				//option.innerHTML="<center></center> ";
       	      				try {
       	      					type.add(option);
       	      				} catch (errorObject) {
       	      					type.add(option, null);
       	      				}
    	            		
    	            	}
    	            	}
    	       }
    	    }
    	
    }   ;
    req.send(null);	
    
}

function getupdateAppId()
{
	var approv_id=document.leave_approval_form.approv_id.value;
	//alert(empId);
	url="../../../../leave_extn_approval_form_details?command=getupdateApp_Id&approv_id="+approv_id;

    var req=getTransport();
    req.open("GET",url,true);  
   
    req.onreadystatechange=function()
    {
    	 if(req.readyState==4)
    	    {
    	    	
    	       if(req.status==200)
    	       {
    	    	   
    	            response=req.responseXML.getElementsByTagName("response")[0];
    	            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
    	            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	            
    	            if(command=="getupdateApp_Id")
    	            {
    	            	var flag1 = true;
    	            	if(flag=="success")
    	            	{
    	            	 var type=document.getElementById("leaveReq_id");   
    	      		  // var baseResponse=req.responseXML.getElementsByTagName("response")[0];
    	                 //alert(baseResponse);
    	                // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	      			var len=response.getElementsByTagName("record").length;
    	      			
    	      		
    	      			
    	      			try {
    	      				type.innerHTML = "";
    	      			} catch (e) {
    	      				type.innerText = "";
    	      			}

    	      			// alert("page size(cmbpagination)"+pagesize);
    	      			
    	      			
    	      	         //var   
    	      			for(var k=0;k<len;k++)
    	      	        {
    	      				var id = response.getElementsByTagName("appid")[k].firstChild.nodeValue;
    	      				var name = response.getElementsByTagName("appvalue")[k].firstChild.nodeValue;
    	      				var option = document.createElement("OPTION");
    	      				
    	      				if(flag1)
    	      				{
    	      					var option1 = document.createElement("OPTION");
    	      					option1.text = "--Leave Application Id--";
        	      				option1.value = "";
        	      				try {
        	      					type.add(option1);
        	      				} catch (errorObject) {
        	      					type.add(option1, null);
        	      					//alert(errorObject);
        	      				}
        	      				flag1=false;
    	      				}
    	      				
    	      				option.text = name;
    	      				option.value = id;
    	      				try {
    	      					type.add(option);
    	      				} catch (errorObject) {
    	      					type.add(option, null);
    	      				}
    	      				//alert('hi before');
    	      				
    	      			
    	      				 
    	      				 
    	      	        }
    	            }
    	            	else if(flag=="nodata")
    	            	{
    	            		 var type=document.getElementById("leaveReq_id");   
    	            		var option = document.createElement("OPTION");
    	            		try {
        	      				type.innerHTML = "";
        	      			} catch (e) {
        	      				type.innerText = "";
        	      			}
    	      					option.text = "--Leave Application Id--";
        	      				option.value = "";
        	      				try {
        	      					type.add(option);
        	      				} catch (errorObject) {
        	      					type.add(option, null);
        	      				}
        	      				
    	      				
    	            	}
    	            	}
    	       }
    	    }
    	
    }   ;
    req.send(null);	
    
}





function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
};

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
function clear1()
{
	document.leave_approval_form.txtEmployeeid.value='';
}
 function clearAll()
 {
	 location.reload(true);
	/* document.leave_approval_form.reset();
	 var type=document.getElementById("leaveReq_id"); 
	 try {
			type.innerHTML = "";
		} catch (e) {
			type.innerText = "";
		}
		var option = document.createElement("OPTION");
		
			option.text = "--Leave Application Id--";
			option.value = "";
			try {
				type.add(option);
			} catch (errorObject) {
				type.add(option, null);
			}
		//alert("fdd");
			
	 document.leave_approval_form.txtEmployeeid.disabled=false;
	 if(document.leave_approval_form.formstat.value=="Add")
     {
   document.leave_approval_form.CmdAdd.disabled=false;
     }
   var iframe=document.getElementById("show");
   iframe.innerHTML='';*/
  // iframe.style.visibility='hidden';
   
  
 }
 
 function validateclearAll()
 {
	
	 var iframe=document.getElementById("sanctioned");
	 iframe.innerHTML='';
	 var type=document.getElementById("leaveReq_id");  
	 try {
			type.innerHTML = "";
		} catch (e) {
			type.innerText = "";
		}
		var option = document.createElement("OPTION");
		
			option.text = "--Leave Application Id--";
			option.value = "";
			try {
				type.add(option);
			} catch (errorObject) {
				type.add(option, null);
			}
			  type=document.getElementById("approv_id");  
			 try {
					type.innerHTML = "";
				} catch (e) {
					type.innerText = "";
				}
				var option = document.createElement("OPTION");
				
					option.text = "--Leave Approval Id--";
					option.value = "";
					try {
						type.add(option);
					} catch (errorObject) {
						type.add(option, null);
					}
	 document.leave_approval_form.txtEmployeeid.disabled=false;
	 document.leave_approval_form.reset();
  
 }
 function updateclearAll()
 {
	 document.leave_approval_form.reset();
	 var iframe=document.getElementById("sanctioned");
	 iframe.innerHTML='';
	 var type=document.getElementById("leaveReq_id");
	 try {
			type.innerHTML = "";
		} catch (e) {
			type.innerText = "";
		}
		var option = document.createElement("OPTION");
		
			option.text = "--Leave Application Id--";
			option.value = "";
			try {
				type.add(option);
			} catch (errorObject) {
				type.add(option, null);
			}
//	       var type=document.getElementById("leaveReq_id");   
// 			var append="<option value=''>--Select--</option>";
// 			 type.innerHTML=append;
			type=document.getElementById("approv_id");  
			 try {
					type.innerHTML = "";
				} catch (e) {
					type.innerText = "";
				}
				var option = document.createElement("OPTION");
				
					option.text = "--Leave Approval Id--";
					option.value = "";
					try {
						type.add(option);
					} catch (errorObject) {
						type.add(option, null);
					}
	 document.leave_approval_form.txtEmployeeid.disabled=false;
   document.leave_approval_form.CmdUpdate.disabled=true;
   document.leave_approval_form.CmdDelete.disabled=true;
 
   
  
 }
 
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
	 if(document.leave_approval_form.txtEmployeeid.value.length==0 )
     { 
          alert("Please enter Employee Id");
          document.leave_approval_form.leaveReq_id.focus();
          return false;
     }
	 else if(document.leave_approval_form.leaveReq_id.value.length==0 )
     { 
          alert("Please select Leave Request Id");
          document.leave_approval_form.leaveReq_id.focus();
          return false;
     }
//	 else  if(document.leave_approval_form.reqDate.value=="")
//           { 
//                alert("Please Enter Request Date");
//                document.leave_approval_form.reqDate.focus();
//                return false;
//           }
//          else if(document.leave_approval_form.pre_off_name.value=="" )
//           { 
//                alert("Please Enter Presiding Officer Name");
//                document.leave_approval_form.pre_off_name.focus();
//                return false;
//           }
//           else if(document.leave_approval_form.presid_suffix.value.length==0 )
//          { 
//               alert("Please enter Presiding Officer Suffix");
//               document.leave_approval_form.presid_suffix.focus();
//               return false;
//          }
//           else if(document.leave_approval_form.prceed_No.value.length==0 )
//           { 
//                alert("Please enter Cancel Upto date");
//                document.leave_approval_form.prceed_No.focus();
//                return false;
//           }
//           else if(document.leave_approval_form.txtSubject.value.length==0 )
//           { 
//                alert("Please enter Subject");
//                document.leave_approval_form.txtSubject.focus();
//                return false;
//           }
//	 //
//           else if(document.leave_approval_form.txtRef.value.length==0 )
//           { 
//                alert("Please enter Reference");
//                document.leave_approval_form.txtRef.focus();
//                return false;
//           }
//	 
//           else if(document.leave_approval_form.auth_name.value.length==0 )
//           { 
//                alert("Please enter Signing authority Name");
//                document.leave_approval_form.auth_name.focus();
//                return false;
//           }
//           else if(document.leave_approval_form.auth_Desig.value.length==0 )
//           { 
//                alert("Please enter Signing authority Designation");
//                document.leave_approval_form.auth_Desig.focus();
//                return false;
//           }
//           else if(document.leave_approval_form.txtSubject.value.length==0 )
//           { 
//                alert("Please enter Subject");
//                document.leave_approval_form.txtSubject.focus();
//                return false;
//           }
         
                     
           return true;
     } 
 var winemp=null;
 function servicepopupSR()
 {
	
     if (winemp && winemp.open && !winemp.closed) 
     {
        winemp.resizeTo(500,600);
        winemp.moveTo(200,200); 
        winemp.focus();
        return ;
     }
       // alert('test11111');     
     winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
     winemp.moveTo(250,250);  
     winemp.focus();
     
 }
 function callServer(command,param)
 {
	// alert(command);
	var empId=document.leave_approval_form.txtEmployeeid.value;
	var leaveReq_id=document.leave_approval_form.leaveReq_id.value;
	
	var pre_off_name=  document.leave_approval_form.pre_off_name.value;
var type="";
	if(document.leave_approval_form.type.length>0)
	{
		for(i=0;i<document.leave_approval_form.type.length;i++)
		{
			if(document.leave_approval_form.type [i].checked==true)
			{
				 type=document.leave_approval_form.type[i].value;
			}
		}
	}
	//alert(type);
	var presid_suffix =  document.leave_approval_form.presid_suffix.value;
	//alert(fromDate);
	
       var prceed_No=document.leave_approval_form.prceed_No.value;
       var preceed_date=document.leave_approval_form.preceed_date.value;
       var txtSubject=document.leave_approval_form.txtSubject.value;
       var txtRef=document.leave_approval_form.txtRef.value;
       
       var page1=document.leave_approval_form.page1.value;
       var page2=document.leave_approval_form.page2.value;
       var auth_name=document.leave_approval_form.auth_name.value;
       var auth_Desig=document.leave_approval_form.auth_Desig.value;
       var txtOffId=document.leave_approval_form.txtOffId.value;
       var count=document.leave_approval_form.count.value;
       var sanctioned="";
       var sanctioned_org="";
      // alert(count);
       
       
//       var isSanorg=true;
//       for(i=1;i<=parseInt(count);i++)
//       {
//    	 //  alert(i);
//    	   try{
//    		   sanctioned_org=sanctioned_org+document.getElementById("org_no"+i).value+"/";
//    	   }catch(sss)
//    	   {
//    		  // sanctioned=sanctioned+document.getElementById("extn_no"+i).value+"/";
//    	   }
//    	  
//    	   if(document.getElementById("nodaysApplied"+i).value==""){
//    		   alert("Please Check no.of Days Sanctioned");
//    		   isSanorg=false;
//    		   break;
//    	   }    	   
//       }
       var isSan=true;
       for(i=1;i<=parseInt(count);i++)
       {
    	 //  alert(i);
    	   try{
    	   sanctioned=sanctioned+document.getElementById("extn_no"+i).value+"/";
    	   sanctioned=sanctioned+document.getElementById("leavetype"+i).value;
    	   sanctioned=sanctioned+"/"+document.getElementById("nodaysApplied"+i).value;
    	   sanctioned=sanctioned+"-";
    	   }catch(sss)
    	   {
    		   sanctioned_org=sanctioned_org+document.getElementById("org_no"+i).value+"/";
    		   sanctioned_org=sanctioned_org+document.getElementById("leavetype"+i).value;
        	   sanctioned_org=sanctioned_org+"/"+document.getElementById("nodaysApplied"+i).value;
        	   sanctioned_org=sanctioned_org+"-";
    	   }
    	  
    	   if(document.getElementById("nodaysApplied"+i).value==""){
    		   alert("Please Check no.of Days Sanctioned");
    		   isSan=false;
    		   break;
    	   }    	   
       }       
        var url="";
        
       
       if(command=="Add")
    	          {
    	   
    	  
    	   var flag=nullCheck();
                    if(flag==true && isSan==true)
                    {
                    	//if(check_fromdate(fromDate))
                    	{
                    	
                    url="../../../../leave_extn_approval_form_details?command=Add" ;
                    		url=url+"&empId=" + empId+"&pre_off_name=" + pre_off_name+"&presid_suffix="+presid_suffix;
                    		url=url+"&prceed_No=" + prceed_No+"&leaveReq_id=" + leaveReq_id;
                    		
                    		url=url+"&preceed_date=" + preceed_date;
                    		url=url+"&txtSubject=" + txtSubject+"&txtRef=" + txtRef;
                    		url=url+"&page1=" + page1+"&page2=" + page2;
                    		url=url+"&auth_name=" + auth_name+"&auth_Desig=" + auth_Desig;
                    		url=url+"&txtOffId=" + txtOffId+"&sanctioned="+sanctioned+"&type="+type+"&sanctioned_org="+sanctioned_org;
                    		
                    		//alert(url);
                    var req=getTransport();
                    req.open("GET",url,true);   
                   // alert(req);
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    };   
                    req.send(null);
                    	}
                    }
                   
                    
        }
        else if(command=="Update")
        {
        	//alert("sd");
        	 var approv_id="";//document.leave_approval_form.approv_id.value;
                    var flag=nullCheck();
                    if(flag==true && isSan==true)
                    {
                    	//alert("cal before");
                    	//if(check_fromdate(fromDate))
                    	{
                    	
                    	  url="../../../../leave_extn_approval_form_details?command=update" ;
                    	  url=url+"&empId=" + empId+"&pre_off_name=" + pre_off_name+"&presid_suffix="+presid_suffix;
                  		url=url+"&prceed_No=" + prceed_No+"&leaveReq_id=" + leaveReq_id;
                  		
                  		url=url+"&preceed_date=" + preceed_date;
                  		url=url+"&txtSubject=" + txtSubject+"&txtRef=" + txtRef;
                  		url=url+"&page1=" + page1+"&page2=" + page2;
                  		url=url+"&auth_name=" + auth_name+"&auth_Desig=" + auth_Desig;
                  		url=url+"&txtOffId=" + txtOffId+"&sanctioned="+sanctioned+"&approv_id="+approv_id+"&type="+type+"&sanctioned_org="+sanctioned_org;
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

        }
        
        else if(command=="Delete")
        {  
        	 var leaveReq_id=document.leave_approval_form.leaveReq_id.value;
        	url="../../../../leave_extn_approval_form_details?command=Delete&leaveReq_id=" + leaveReq_id;
      		//url=url+"&approv_id=" + approv_id+"&sanctioned="+sanctioned+"&leaveReq_id=" + leaveReq_id;
        	//alert(url);
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }
        else if(command=="validate")
        {  
        	 var leaveReq_id=document.leave_approval_form.leaveReq_id.value;
        	url="../../../../leave_extn_approval_form_details?command=Validate" ;
      		url=url+"&sanctioned="+sanctioned+"&leaveReq_id=" + leaveReq_id+"&sanctioned_org="+sanctioned_org;
      		//alert(url);
                   var req=getTransport();
                    req.open("GET",url,true); 
                    //alert("valate");
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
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
	 
 	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 	
 	if(res=="success")
 	{
 		//alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
 		{
 			
 			alert("Records Added Successfully");
 			
 			clearAll();
 			//callServer('Get','null');
 		}
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update")
 		{
 			//alert("del");
 			alert("Records Updated Successfully");
 			
 			//updateclearAll();
 			document.leave_approval_form.txtEmployeeid.disabled=false;
 			clearAll();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate")
 		{
 			//alert("del");
 			alert("Validated Successfully");
 			//validateclearAll();
 			document.leave_approval_form.txtEmployeeid.disabled=false;
 			clearAll();
 			//callServer('Get','null');
 		}
 		
 		else{
 		
 		alert("Records Deleted Successfully");
 		//clearAll();
 		document.leave_approval_form.txtEmployeeid.disabled=false;
 		clearAll();
 		//callServer('Get','null');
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
         {  
                          
             var iframe=document.getElementById("tblList");
             iframe.focus();
             // alert(navigator.appName);
             // alert(navigator.appName.indexOf('Microsoft'));
             
             
             if(navigator.appName.indexOf('Microsoft')!=-1)
                 iframe.innerHTML=req.responseText;
             else
                 iframe.innerText=req.responseText;
             iframe.innerHTML=req.responseText;
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails()
 {
	//alert('ds');
	 var empId=document.leave_approval_form.txtEmployeeid.value;
	 if(empId=="")
	 {
		 alert("Enter the Employee ID");
		 return false;
	 }
	 var leaveReq_id=  document.getElementById("leaveReq_id").value;
	 if(leaveReq_id=="")
	 {
		 alert("Enter Select Loan application ID");
		 return false;
	 }
	 url="../../../../leave_extn_approval_form_details?command=Get&leaveReq_id="+leaveReq_id ;
	//  alert(url);
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
    	  if(req.readyState==4)
    	     { 
    	     	
    	         if(req.status==200)
    	         {  
    	        	 //html view
    	        	
        // editview(req);
         var baseResponse=req.responseXML.getElementsByTagName("response")[0];
     	//alert(baseResponse);
    	   editResponse(baseResponse);
    	         }
    	     }
      };   
      req.send(null);
 }

 function editResponse(respons)
 {
	//alert(respons);
	 var res=respons.getElementsByTagName("flag")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{
	 		
	 		try
	 		{
	 	     
	 	    var PRE_OFFICER_NAME=respons.getElementsByTagName("PRE_OFFICER_NAME")[0].firstChild.nodeValue;
	 		var PRE_OFFICER_SUFFIX=respons.getElementsByTagName("PRE_OFFICER_SUFFIX")[0].firstChild.nodeValue;
	 		var SANCTION_PROC_NO=respons.getElementsByTagName("SANCTION_PROC_NO")[0].firstChild.nodeValue;
	 		var SANCTION_PROC_DATE=respons.getElementsByTagName("SANCTION_PROC_DATE")[0].firstChild.nodeValue;
	 		var PROCEED_SUBJECT=respons.getElementsByTagName("PROCEED_SUBJECT")[0].firstChild.nodeValue;
	 		var PROCEED_REFERENCE=respons.getElementsByTagName("PROCEED_REFERENCE")[0].firstChild.nodeValue;
	 		var REF_ADDL_PARA_1=respons.getElementsByTagName("REF_ADDL_PARA_1")[0].firstChild.nodeValue;
	 		
	 		var REF_ADDL_PARA_2=respons.getElementsByTagName("REF_ADDL_PARA_2")[0].firstChild.nodeValue;
	 		var SIGN_AUTHORITY_NAME=respons.getElementsByTagName("SIGN_AUTHORITY_NAME")[0].firstChild.nodeValue;
	 		var SIGN_AUTHORITY_DESIG=respons.getElementsByTagName("SIGN_AUTHORITY_DESIG")[0].firstChild.nodeValue;
	 		var SANCTION_TYPE=respons.getElementsByTagName("SANCTION_TYPE")[0].firstChild.nodeValue;
	 		
	 	//alert(REASON_FOR_CANCEL);
	 		if(PRE_OFFICER_NAME=='null' || PRE_OFFICER_NAME==0)
			{
	 			PRE_OFFICER_NAME='';
			}
	 		if(PRE_OFFICER_SUFFIX=='null' || PRE_OFFICER_SUFFIX==0)
			{
	 			PRE_OFFICER_SUFFIX='';
			}
	 		if(SANCTION_PROC_NO=='null' || SANCTION_PROC_NO==0)
			{
	 			SANCTION_PROC_NO='';
			}
	 		if(SANCTION_PROC_DATE=='null' || SANCTION_PROC_DATE==0)
			{
	 			SANCTION_PROC_DATE='';
			}
	 		if(PROCEED_SUBJECT=='null' || PROCEED_SUBJECT==0)
			{
	 			PROCEED_SUBJECT='';
			}
	 		if(PROCEED_REFERENCE=='null' || PROCEED_REFERENCE==0)
			{
	 			PROCEED_REFERENCE='';
			}
	 		
	 		if(REF_ADDL_PARA_1=='null' || REF_ADDL_PARA_1==0)
			{
	 			REF_ADDL_PARA_1='';
			}
	 		if(REF_ADDL_PARA_2=='null' || REF_ADDL_PARA_2==0)
			{
	 			REF_ADDL_PARA_2='';
			}
	 		if(SIGN_AUTHORITY_NAME=='null' || SIGN_AUTHORITY_NAME==0)
			{
	 			SIGN_AUTHORITY_NAME='';
			}
	 		if(SIGN_AUTHORITY_DESIG=='null' || SIGN_AUTHORITY_DESIG==0)
			{
	 			SIGN_AUTHORITY_DESIG='';
			}
	 		if(SANCTION_TYPE=='null' || SANCTION_TYPE==0)
			{
	 			SANCTION_TYPE='';
			}
	 		if(document.leave_approval_form.formstat.value!="update")
	 		{
	 			document.leave_approval_form.pre_off_name.value=PRE_OFFICER_NAME;
	 			document.leave_approval_form.pre_off_name.disabled=true;
	 			document.leave_approval_form.presid_suffix.value=PRE_OFFICER_SUFFIX;
	 			document.leave_approval_form.presid_suffix.disabled=true;
	 			//alert(fromDate);

	 			document.leave_approval_form.prceed_No.value=SANCTION_PROC_NO;
	 			document.leave_approval_form.prceed_No.disabled=true;
	 			document.leave_approval_form.preceed_date.value=SANCTION_PROC_DATE;
	 			document.leave_approval_form.preceed_date.disabled=true;
	 			document.leave_approval_form.txtSubject.value=PROCEED_SUBJECT;
	 			document.leave_approval_form.txtSubject.disabled=true;
	 			document.leave_approval_form.txtRef.value=PROCEED_REFERENCE;
	 			document.leave_approval_form.txtRef.disabled=true;

	 			document.leave_approval_form.page1.value=REF_ADDL_PARA_1;
	 			document.leave_approval_form.page1.disabled=true;
	 			document.leave_approval_form.page2.value=REF_ADDL_PARA_2;
	 			document.leave_approval_form.page2.disabled=true;
	 			document.leave_approval_form.auth_name.value=SIGN_AUTHORITY_NAME;
	 			document.leave_approval_form.auth_name.disabled=true;
	 			document.leave_approval_form.auth_Desig.value=SIGN_AUTHORITY_DESIG;
	 			document.leave_approval_form.auth_Desig.disabled=true;
	 			// document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
	 			for(i=0;i<document.leave_approval_form.type.length;i++)
	 			{
	 				if(document.leave_approval_form.type[i].value==SANCTION_TYPE)
	 				{
	 					document.leave_approval_form.type[i].checked=true;
	 					document.leave_approval_form.type[i].disabled=true;
	 				}
	 			}
	 			// document.leave_approval_form.type.value=PARTIAL_FULL_CANCEL;


//	 			if(REASON_FOR_CANCEL=='null')
//	 			{
//	 			REASON_FOR_CANCEL='';
//	 			}
//	 			document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;

	 			var len=respons.getElementsByTagName("LEAVE_TYPE_ID").length;

	 			//alert(len);
	 			for(var k=0;k<len;k++)
	 			{
	 				var id = respons.getElementsByTagName("LEAVE_TYPE_ID")[k].firstChild.nodeValue;
	 				//alert(id);
	 				var san_no = respons.getElementsByTagName("SANC_NO_OF_DAYS")[k].firstChild.nodeValue;
	 				//alert(san_no);
	 				var count=document.leave_approval_form.count.value;
	 				//document.leave_approval_form.count.disabled=true;
	 				var vc=0;
	 				vc+=parseInt(san_no);
	 				for(var i=1;i<=parseInt(count);i++)
	 				{
	 					
	 					if(document.getElementById("extn_no"+i).value==id)
	 					{
	 						//alert("inside");
	 						document.getElementById("nodaysApplied"+i).value=san_no;
//	 						vc+=parseInt(san_no);
	 						//document.getElementById("nodaysApplied"+i).disabled=true;
	 					}
	 					document.getElementById("nodaysApplied"+i).disabled=true;
	 					document.getElementById("Nodays_santioned").disabled=true;
	 					document.getElementById("Nodays_prf").disabled=true;

	 				}
	 			}
	 			document.getElementById("Nodays_santioned").value=vc;
             }else
            	 {
            	 document.leave_approval_form.pre_off_name.value=PRE_OFFICER_NAME;
     	 	//	document.leave_approval_form.pre_off_name.disabled=true;
     	 		document.leave_approval_form.presid_suffix.value=PRE_OFFICER_SUFFIX;
     	 		//document.leave_approval_form.presid_suffix.disabled=true;
     	 		//alert(fromDate);
     	 		
     	 	     document.leave_approval_form.prceed_No.value=SANCTION_PROC_NO;
     	 	    //document.leave_approval_form.prceed_No.disabled=true;
     	 	       document.leave_approval_form.preceed_date.value=SANCTION_PROC_DATE;
     	 	     // document.leave_approval_form.preceed_date.disabled=true;
     	 	      document.leave_approval_form.txtSubject.value=PROCEED_SUBJECT;
     	 	     //document.leave_approval_form.txtSubject.disabled=true;
     	 	      document.leave_approval_form.txtRef.value=PROCEED_REFERENCE;
     	 	    // document.leave_approval_form.txtRef.disabled=true;
     	 	       
     	 	       document.leave_approval_form.page1.value=REF_ADDL_PARA_1;
     	 	      //document.leave_approval_form.page1.disabled=true;
     	 	       document.leave_approval_form.page2.value=REF_ADDL_PARA_2;
     	 	     // document.leave_approval_form.page2.disabled=true;
     	 	     document.leave_approval_form.auth_name.value=SIGN_AUTHORITY_NAME;
     	 	   // document.leave_approval_form.auth_name.disabled=true;
     	 	      document.leave_approval_form.auth_Desig.value=SIGN_AUTHORITY_DESIG;
     	 	    // document.leave_approval_form.auth_Desig.disabled=true;
     	 		// document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
     	 		for(i=0;i<document.leave_approval_form.type.length;i++)
     	 	     {
     	 	   	  if(document.leave_approval_form.type[i].value==SANCTION_TYPE)
     	 	   	  {
     	 	   		  document.leave_approval_form.type[i].checked=true;
     	 	   		//document.leave_approval_form.type[i].disabled=true;
     	 	   	  }
     	 	     }
     	 	     // document.leave_approval_form.type.value=PARTIAL_FULL_CANCEL;
     	 	    
     	 	     
//     	 	     if(REASON_FOR_CANCEL=='null')
//     	 	     {
//     	 	    	REASON_FOR_CANCEL='';
//     	 	     }
//     	 	      document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
//     	 	 
     	 		var len=respons.getElementsByTagName("LEAVE_TYPE_ID").length;
       			
           		//alert("record   "+len);
     	 		var tot=0;
       			for(var k=0;k<len;k++)
       	        {
       				
       				try{
       					var id = respons.getElementsByTagName("LEAVE_TYPE_ID")[k].firstChild.nodeValue;

       					var san_no = respons.getElementsByTagName("SANC_NO_OF_DAYS")[k].firstChild.nodeValue;
       					//nodaysApplied3
       					//alert("extn slno   "+ id+"   san_no  "+san_no);
       					var count=document.leave_approval_form.count.value;
       					//alert("count   "+count);
       					for(var i=1;i<=parseInt(count);i++)
       					{
       						//alert(document.getElementById("extn_no"+i).value);
       						tot+=parseInt(san_no);
       						if(document.getElementById("extn_no"+i).value==id)
       						{
       							//alert("inside");
       							document.getElementById("nodaysApplied"+i).value=san_no;
//       							tot+=parseInt(san_no);
       							//document.getElementById("nodaysApplied"+i).disabled=true;
       						}


       					}
       				}
       				catch(ddd)
       				{
       					//alert(ddd);
       				}
       	        }
       			tot=0;
       			for(var i=1;i<=parseInt(count);i++)
       			{
       				tot+=parseInt(document.getElementById("nodaysApplied"+i).value);
       			}
       			document.getElementById("Nodays_santioned").disabled=true;
       			document.getElementById("Nodays_santioned").value=tot;
					document.getElementById("Nodays_prf").disabled=true;
            	 }
	 		document.leave_approval_form.txtEmployeeid.disabled=true;
	 		
	 		 if(document.leave_approval_form.formstat.value=="update")
             {
	 		
	 	   document.leave_approval_form.CmdUpdate.disabled=false;
	 	   document.leave_approval_form.CmdDelete.disabled=false;
	 	 
             }
	 		 else
	 		 {
	 			
	 	 	  
	 	 	  document.leave_approval_form.validate.disabled=false;
	 		 }
	 	  
	 		} catch (e) {
	 			//alert("catch"+e);
	 			//alert('Loan Details not Found');
	 		
			}
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }
 function checkdt(t)
 {
   
     if(t.value.length==0)
         return false;
     if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
     {
       
        
         // var c=t.value.replace(/-/g,'/');
          var c=t.value;
         try{
         var f=DateFormat(t,c,event,true,'3');
         }catch(e){
         //exception  start
         
          t.value=c;
             var sc=t.value.split('/');
             var currenDay =sc[0];
             var currentMonth=sc[1];
             var currentYear=sc[2];
             //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
             if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
             {
             
                     alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                     t.value="";
                     t.focus();
                     return false;
            } 
            else if(currentYear == getCurrentYear())
             {
                     if( currentMonth > getCurrentMonth())
                     {
                         alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                         t.value="";
                         t.focus();
                         return false;
                     }
                     else if( currentMonth == getCurrentMonth())
                     {
                         if(currenDay > getCurrentDay() )
                         {
                                 alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
                                 t.value="";
                                 t.focus();
                                 return false;
                         }
                     }
                     
             }
             
             t.value=c;
              if(err!=0)
                 {
                     t.value="";
                     return false;
                 }
             return true;
         
         
         //exception end
         
         }
         if( f==true)
         {
             //alert(f);
             //t.value=c.replace(/\//g,'-');
             t.value=c;
             var sc=t.value.split('/');
             var currenDay =sc[0];
             var currentMonth=sc[1];
             var currentYear=sc[2];
             //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
          
             if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
             {
             
                     alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                     t.value="";
                     t.focus();
                     return false;
            } 
            else if(currentYear == getCurrentYear())
             {
                     if( currentMonth > getCurrentMonth())
                     {
                          alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                         t.value="";
                         t.focus();
                         return false;
                     }
                     else if( currentMonth == getCurrentMonth())
                     {
                         if(currenDay > getCurrentDay() )
                         {
                                 alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                                 t.value="";
                                 t.focus();
                                 return false;
                         }
                     }
                     
             }
             
             t.value=c;
            
             return true;
             
         }
         else
         {
                 if(err!=0)
                 {
                     t.value="";
                     return false;
                 }
         }
             
     }
     else
     {
             alert('Date format  should be (dd-mm-yyyy)');
             t.value="";
             //t.focus();
             return false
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
                 return false ;
         }
        

 }
 var winemp=null; 
 function servicepopupSR() {

	    if (winemp && winemp.open && !winemp.closed) {
	        winemp.resizeTo(500, 600);
	        winemp.moveTo(200, 200);
	        winemp.focus();
	        return;
	    }

	    winemp = window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	    winemp.moveTo(250, 250);
	    winemp.focus();	    

	}

 function doParentEmp(emp,name,designation)
 {
	// alert(name);
     //document.frmCurrentPosting.txtEmployeeid.value=emp;
     document.getElementById("txtEmployeeid").value=emp;
   //  document.getElementById("emp_name").value=name;
   //  document.getElementById("desg_name").value=designation;
     closeWin();
     met();
    // checkforValidId();
     //doFunction('loadempedit','null');
 }
 function met() {

	    xmlhttp = getTransport();
	    if (xmlhttp == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }

	    empn = document.getElementById("txtEmployeeid").value;   
	    var offid = document.getElementById("txtOffId").value;
	    if (empn == "") {
	    } else {
	        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

	        xmlhttp.onreadystatechange = function() {
	            if (xmlhttp.readyState == 4) {
	                if (xmlhttp.status == 200) {
	                    var responsee = xmlhttp.responseXML
	                    .getElementsByTagName("response")[0];
	                    var emp_status1=    responsee
	                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
	                   
	                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
	                    if ((flag == "sameoff") || (flag == ("sr")) ){
	                       
	                        document.getElementById("emp_name").value = responsee
	                        .getElementsByTagName("name")[0].firstChild.nodeValue;
	                        document.getElementById("desg_name").value = responsee
	                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
	                        if(document.leave_approval_form.formstat.value=="Add")
	                        {
	                       	 getAppId();
	                        }
	                        else
	                        {
	                       	 getApprovalId();
	                        }
	                        
	                    }
	                    else if(flag == "not_sr"){
	                       
	                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN")){
	                           
	                            document.getElementById('txtEmployeeid').value = "";
	                            document.getElementById('emp_name').value = "";
	                            document.getElementById('desg_name').value = "";
	                            alert("This Employee Retired!");
	                        }else
	                        {
	                            document.getElementById('txtEmployeeid').value = "";
	                            document.getElementById('emp_name').value = "";
	                            document.getElementById('desg_name').value = "";
	                            alert("Employee ID not belonging SR Control Office!");
	                        }
	                    }
	                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
	                        document.getElementById('txtEmployeeid').value = "";
	                        document.getElementById('emp_name').value = "";
	                        document.getElementById('desg_name').value = "";
	                        alert("Employee ID Doesn't Exist!");
	                    }
	                    else
	                        {
	                        document.getElementById('txtEmployeeid').value = "";
	                        document.getElementById('emp_name').value = "";
	                        document.getElementById('desg_name').value = "";
	                        alert("loading failure");
	                        }
	                   

	                }
	            }

	        };
	        xmlhttp.open("GET", urlhh, true);
	        xmlhttp.send(null);
	    }

	   

	}
 var empn=0;
 /*function met()
 {
   var  xmlhttp =getTransport();
     if (xmlhttp == null) {
         alert("Your borwser doesnot support AJAX");
         return;
     }
     //alert("under method");
     empn=document.getElementById("txtEmployeeid").value;
     var offid=document.getElementById("txtOffId").value;
     if(empn=="")
     {
     }else
     {
     var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
     // alert("add url is"+urlhh);
     xmlhttp.open("GET", urlhh, true);
     xmlhttp.onreadystatechange = function()
     {
         if(xmlhttp.readyState==4)
         {
           if(xmlhttp.status==200)
           {
                //stopwaiting(document.HRM_EmpSearch);
                var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
                
                 var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                 if(flag=="failure")
                 {
                     clear1();
                     alert("Sorry! Employee ID Not Found");
                    
                 }
                 else if(flag=="Success")
                 {
                     
                     if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                     {
                     document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    
                     document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                  //  alert( document.leave_approval_form.formstat.value);
                     if(document.leave_approval_form.formstat.value=="Add")
                     {
                    	 getAppId();
                     }
                     else
                     {
                    	 getApprovalId();
                     }
                     
                    
                     }
                     else
                     {
                         alert("Employee ID not belongs to this Office.");
                         clear1();
                     }
                      
                 }
           }
         }
        
     };
     xmlhttp.send(null);
     }
    
 }*/
 function getCurrentYear() {
	    var year = new Date().getYear();
	    if(year < 1900) year += 1900;
	    return year;
	  }

	  function getCurrentMonth() {
	    return new Date().getMonth() + 1;
	  } 

	  function getCurrentDay() {
	    return new Date().getDate();
	  }
	  
	  
	  
	  function viewDetails1()
	  {
	 	//alert('ds');
	 	 var empId=document.leave_approval_form.txtEmployeeid.value;
	 	 if(empId=="")
	 	 {
	 		 alert("Enter the Employee ID");
	 		 return false;
	 	 }
	 	 var leaveReq_id=  document.getElementById("leaveReq_id").value;
	 	 if(leaveReq_id=="")
	 	 {
	 		 alert("Enter Select Loan application ID");
	 		 return false;
	 	 }
	 	 url="../../../../leave_extn_approval_form_details?command=GetSanctioned&empId="+empId+"&leaveReq_id="+leaveReq_id ;
	 	  
	      var req=getTransport();
	       req.open("GET",url,true);        
	       req.onreadystatechange=function()
	       {
	     	  if(req.readyState==4)
	     	     { 
	     	     	
	     	         if(req.status==200)
	     	         {  
	          editview1(req);
	     	         }
	     	     }
	       };   
	       req.send(null);
	  }
	  function editview1(req)
	  {
		  var iframe=document.getElementById("sanctioned");
          iframe.focus();
          // alert(navigator.appName);
          // alert(navigator.appName.indexOf('Microsoft'));
          
          
          if(navigator.appName.indexOf('Microsoft')!=-1)
              iframe.innerHTML=req.responseText;
          else
              iframe.innerText=req.responseText;
          
          iframe.innerHTML=req.responseText;
          try{
              document.getElementById("Nodays_santioned").disabled=true;
              }
              catch(gg)
              {
            	  
              }
	         	 
		  if(document.leave_approval_form.formstat.value=="update")
          {
			  viewDetails();
          }
		  else if(document.leave_approval_form.formstat.value=="validate")
		  {
			  viewDetails();
		  }  
	  }
	 function setDate1()
	 {
		 var s;
		 try
		 {
		 s=(document.leave_approval_form.fromDate.value).split("/");
		 }
		 catch(e){
			// alert(e);
			 return false;
		 }
		
		if(document.leave_approval_form.fromDate.value.length==10)
		{
		
			var one_day=1000*60*60*24*parseInt(document.leave_approval_form.prceed_No.value); 
			 var date1=new Date(s[2],(s[1]-1),s[0]);
var newmin=one_day+date1.getTime();
var newDate=new Date(newmin);
var newMonth,newday;
if((parseInt(newDate.getMonth())+1)<=9)
{
	newMonth="0"+(parseInt(newDate.getMonth())+1);
}
else
{
	newMonth=parseInt(newDate.getMonth())+1;
}
if((parseInt(newDate.getDate()))<=9)
{
	newday="0"+parseInt(newDate.getDate());
}
else
{
	newday=newDate.getDate();
}
		 document.leave_approval_form.toDate.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
		 }
		 
	 }
	 function check_fromdate(fromDate2)
	 {
		//alert("dfd");
		 //alert(fromDate);
		 try
		 {
		 var fromdate1=new Date;
		 var todate=new Date;
		// alert(fromDate2);
		 var formdate=document.leave_approval_form.fromDate.value.split("/");
		
		 if(parseInt(document.leave_approval_form.count.value)==1)
		 {
			
			 var s=document.leave_approval_form.from1.value;
				//	alert(s);
					var i1=s.split("/");
					fromdate1=new Date(i1[2],i1[1],i1[0]);
					s=document.leave_approval_form.to1.value;
						//	alert(s);
							 i1=s.split("/");
							 todate=new Date(i1[2],i1[1],i1[0]);
			
			// alert(fromdate+"fromdate1"+fromdate1);
		 }
		 else
		 {
		for(i=1;i<(parseInt(document.leave_approval_form.count.value));i++)
		{
			//alert("ddd"+document.getElementById("from"+i).value);
			var temp=new Date;
			var s=document.getElementById("from"+i).value;
		//	alert(s);
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("from"+(i+1)).value;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp=i11;
			}
			if(temp>i22)
			{
				fromdate1=i22;
				temp=i11;
			}
			else
			{
				temp=i22;
				fromdate1=i11;
			}
			
			
		}
		for(i=1;i<(parseInt(document.leave_approval_form.count.value));i++)
		{
			
			var temp1="";
			var temp=new Date;
			var s=document.getElementById("to"+i).value;
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("to"+(i+1)).value;;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp1=i11;
			}
			if(temp1<i22)
			{
				todate=i22;
				temp1=i11;
			}
			else
			{
				temp1=i22;
				todate=i11;
			}
			
			
			
		}
		 }
		
		//alert(formdate[2]+formdate[1]+formdate[0]);
			var checkdate=new Date;
			checkdate=new Date(formdate[2],formdate[1],formdate[0]);
			//alert(fromdate1+"*"+checkdate+"*"+ todate);
			//alert((fromdate1>checkdate));
			//alert((todate<checkdate));
		if((fromdate1>checkdate) || (todate<checkdate))
					
		{
			alert("Cancellation Fromdate is not valid");
			document.leave_approval_form.fromDate.value="";
			
			return false;
		}
		else
		{
			return true;
			check_todate(fromDate);
		}
	 }
		catch(e)
		{
			//alert(e);
			return false;
		}
	 }
	  
	 
	 function check_todate(fromDate)
	 {
		try
		{
		 var fromdate1=new Date;
		 var todate1=new Date;
		 var formdate=document.leave_approval_form.toDate.value.split("/");
		
		 if(parseInt(document.leave_approval_form.count.value)==1)
		 {
			 var s=document.leave_approval_form.from1.value;
				//	alert(s);
					var i1=s.split("/");
					fromdate1=new Date(i1[2],i1[1],i1[0]);
					s=document.leave_approval_form.to1.value;
						//	alert(s);
							 i1=s.split("/");
							 todate=new Date(i1[2],i1[1],i1[0]);
			
			 //alert(fromdate);
		 }
		 else
		 {
		for(i=1;i<(parseInt(document.leave_approval_form.count.value));i++)
		{
			//alert("ddd"+document.getElementById("from"+i).value);
			var temp=new Date;
			var s=document.getElementById("from"+i).value;
		//	alert(s);
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("from"+(i+1)).value;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp=i11;
			}
			if(temp>i22)
			{
				fromdate1=i22;
				temp=i11;
			}
			else
			{
				temp=i22;
				fromdate1=i11;
			}
			
			
		}
		for(i=1;i<(parseInt(document.leave_approval_form.count.value));i++)
		{
			
			var temp1="";
			var temp=new Date;
			var s=document.getElementById("to"+i).value;
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("to"+(i+1)).value;;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp1=i11;
			}
			if(temp1<i22)
			{
				todate=i22;
				temp1=i11;
			}
			else
			{
				temp1=i22;
				todate=i11;
			}
			
			
			
		}
		 }
		// alert(fromdate1+"to"+todate+document.leave_approval_form.fromDate.value);
		
			var checkdate=new Date(formdate[2],formdate[1],formdate[0]);
		 //alert(fromdate>document.leave_approval_form.fromDate.value);
		if((fromdate>checkdate) || (todate<checkdate))
					
		{
			alert("Cancellation To Date is not valid");
			document.leave_approval_form.toDate.value="";
			return false;
		}
		else if(fromDate>checkdate)
		{
			alert("ToDate is greater than FromDate");
			return false;
		}
		else
		{
			return true;
		}
		}
		catch(e)
		{
			return false;
		}
	 }
	  
	 
	 
	 function viewOtherDetails()
	 {
		//alert('ds');
		 var empId=document.leave_approval_form.txtEmployeeid.value;
		 if(empId=="")
		 {
			 alert("Enter the Employee ID");
			 return false;
		 }
		 var leaveReq_id=  document.getElementById("leaveReq_id").value;
		 if(leaveReq_id=="")
		 {
			 alert("Enter Select Loan application ID");
			 return false;
		 }
		 url="../../../../leave_extn_approval_form_details?command=GetOthers_load&empId="+empId+"&leaveReq_id="+leaveReq_id ;
		//  alert(url);
	     var req=getTransport();
	      req.open("GET",url,true);        
	      req.onreadystatechange=function()
	      {
	    	  if(req.readyState==4)
	    	     { 
	    	     	
	    	         if(req.status==200)
	    	         {  
	    	        	 //html view
	    	        	
	        // editview(req);
	         var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	     	//alert(baseResponse);
	         otherResponse(baseResponse);
	    	         }
	    	     }
	      };   
	      req.send(null);
	 }

	 function otherResponse(respons)
	 {
		//alert(respons);
		 var res=respons.getElementsByTagName("flag")[0].firstChild.nodeValue;
		 	if(res=="success")
		 	{
		 		
		 		try
		 		{
		 	     
		 	    var MC_ATTACHED=respons.getElementsByTagName("MC_ATTACHED")[0].firstChild.nodeValue;
		 		var DATE_APPLIED=respons.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
		 		var PREFIX_NO_DAYS=respons.getElementsByTagName("PREFIX_NO_DAYS")[0].firstChild.nodeValue;
		 		var SUFFIX_NO_DAYS=respons.getElementsByTagName("SUFFIX_NO_DAYS")[0].firstChild.nodeValue;
		 		var LEAVE_PURPOSE_ID=respons.getElementsByTagName("LEAVE_PURPOSE_ID")[0].firstChild.nodeValue;
		 		var ADDRESS1_DUR_LEAVE=respons.getElementsByTagName("ADDRESS1_DUR_LEAVE")[0].firstChild.nodeValue;
		 		var ADDRESS2_DUR_LEAVE=respons.getElementsByTagName("ADDRESS2_DUR_LEAVE")[0].firstChild.nodeValue;
		 		var ADDRESS3_DUR_LEAVE=respons.getElementsByTagName("ADDRESS3_DUR_LEAVE")[0].firstChild.nodeValue;
		 		
		 		var CONTACT_PHONE_NO=respons.getElementsByTagName("CONTACT_PHONE_NO")[0].firstChild.nodeValue;
		 		var RECOMMEND_OFFICER_NAME=respons.getElementsByTagName("RECOMMEND_OFFICER_NAME")[0].firstChild.nodeValue;
		 		var RECOMMEND_OFFICER_DESIG=respons.getElementsByTagName("RECOMMEND_OFFICER_DESIG")[0].firstChild.nodeValue;
		 	//alert(REASON_FOR_CANCEL);
		 		
		 		if(MC_ATTACHED=='null' || MC_ATTACHED==0)
				{
		 			MC_ATTACHED='';
				}
		 		if(DATE_APPLIED=='null' || DATE_APPLIED==0)
				{
		 			DATE_APPLIED='';
				}
		 		if(PREFIX_NO_DAYS=='null' || PREFIX_NO_DAYS==0)
				{
		 			PREFIX_NO_DAYS='';
				}
		 		if(SUFFIX_NO_DAYS=='null' || SUFFIX_NO_DAYS==0)
				{
		 			SUFFIX_NO_DAYS='';
				}if(LEAVE_PURPOSE_ID=='null' || LEAVE_PURPOSE_ID==0)
				{
					LEAVE_PURPOSE_ID='';
				}
		 		if(ADDRESS1_DUR_LEAVE=='null' || ADDRESS1_DUR_LEAVE==0)
				{
		 			ADDRESS1_DUR_LEAVE='';
				}if(ADDRESS2_DUR_LEAVE=='null' || ADDRESS2_DUR_LEAVE==0)
				{
					ADDRESS2_DUR_LEAVE='';
				}
		 		if(ADDRESS3_DUR_LEAVE=='null' || ADDRESS3_DUR_LEAVE==0)
				{
		 			ADDRESS3_DUR_LEAVE='';
				}if(CONTACT_PHONE_NO=='null' || CONTACT_PHONE_NO==0)
				{
					CONTACT_PHONE_NO='';
				}
		 		if(RECOMMEND_OFFICER_NAME=='null' || RECOMMEND_OFFICER_NAME==0)
				{
		 			RECOMMEND_OFFICER_NAME='';
				}
		 		if(RECOMMEND_OFFICER_DESIG=='null' || RECOMMEND_OFFICER_DESIG==0)
				{
		 			RECOMMEND_OFFICER_DESIG='';
				}
		 	    document.leave_approval_form.purpose.value=LEAVE_PURPOSE_ID;
		 		// document.leave_approval_form.days_suffix.value=NO_OF_DAYS_SUFFIX;
		 		// document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
		 		for(i=0;i<document.leave_approval_form.mc_acttach.length;i++)
		 	     {
		 	   	  if(document.leave_approval_form.mc_acttach[i].value==MC_ATTACHED)
		 	   	  {
		 	   		  document.leave_approval_form.mc_acttach[i].checked=true;
		 	   	  }
		 	     }
		 	     // document.leave_approval_form.type.value=PARTIAL_FULL_CANCEL;
		 	    document.leave_approval_form.appldate.value=DATE_APPLIED;
		 	      document.leave_approval_form.holi_suffix.value=SUFFIX_NO_DAYS;
		 	     document.leave_approval_form.holi_prefix.value=PREFIX_NO_DAYS;
		 	    document.leave_approval_form.address1.value=ADDRESS1_DUR_LEAVE;
		 	     document.leave_approval_form.address2.value=ADDRESS2_DUR_LEAVE;
		 	    document.leave_approval_form.address3.value=ADDRESS3_DUR_LEAVE;
		 	     document.leave_approval_form.contactPhone.value=CONTACT_PHONE_NO;
		 	    document.leave_approval_form.recoman_off_name.value=RECOMMEND_OFFICER_NAME;
		 	     document.leave_approval_form.recoman_off_desg.value=RECOMMEND_OFFICER_DESIG;
//		 	     if(REASON_FOR_CANCEL=='null')
//		 	     {
//		 	    	REASON_FOR_CANCEL='';
//		 	     }
//		 	      document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
//		 	 
		 	 
		 		document.leave_approval_form.txtEmployeeid.disabled=true;
		 		
		 		 if(document.leave_approval_form.formstat.value=="update")
	             {
		 		
		 	   document.leave_approval_form.CmdUpdate.disabled=false;
		 	   document.leave_approval_form.CmdDelete.disabled=false;
		 	 
	             }
		 		 else
		 		 {
		 			
		 	 	  
		 	 	  document.leave_approval_form.validate.disabled=false;
		 		 }
		 	 // alert("success");
		 		} catch (e) {
		 			//alert("catch"+e);
		 			//alert('Loan Details not Found');
//		 			 document.leave_approval_form.reqDate.value="";
//			 		 document.leave_approval_form.days_suffix.value="";
//			 		 document.leave_approval_form.remarks.value="";
//			 	      document.leave_approval_form.type.value="";
//			 	    document.leave_approval_form.fromDate.value="";
//			 	      document.leave_approval_form.prceed_No.value="";
//			 	     document.leave_approval_form.toDate.value="";
				}
		 	}
		 	else
		 	{
		 		alert("Process Failure");
		 	}
		 	viewDetails1();	
	 }
	 function countdays(k)
	 {
		 if(parseInt(document.getElementById("nodaysApplied"+k).value)>parseInt(document.getElementById("nodays"+k).value))
			{
			 alert("No of days Sanctioned is Invalid ");
			 document.getElementById("nodaysApplied"+k).value="";
			 document.getElementById("nodaysApplied"+k).focus();
			 return false;
			}
		 var count=document.leave_approval_form.count.value;
		 var noOfDays=0;
			for(var i=1;i<=parseInt(count);i++)
 	        {
				
					//alert("inside");
				
				noOfDays=parseInt(noOfDays)+parseInt(document.getElementById("nodaysApplied"+i).value);
				
				
 	        }
			if(isNaN(noOfDays)){
				document.leave_approval_form.Nodays_santioned.value="";
			}else{
				document.leave_approval_form.Nodays_santioned.value=noOfDays;
			}
			
	 }
	 
	 function numbersonly1(e,t)
	 {
	     var unicode=e.charCode? e.charCode : e.keyCode;
	    if(unicode==13)
	     {
	       try{t.blur();}catch(e){}
	       //document.HRE_EmployeeServiceDetails.txtSNo.focus();
	       return true;
	     
	     }
	     if ( unicode!=8 && unicode !=9  )
	     {
	         if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
	             return false ;
	     }
	  }
	 function viewOtherDetails1()
	 {
		//alert('ds');
		 var empId=document.leave_approval_form.txtEmployeeid.value;
		 if(empId=="")
		 {
			 alert("Enter the Employee ID");
			 return false;
		 }
		 var leaveReq_id=  document.getElementById("leaveReq_id").value;
		 if(leaveReq_id=="")
		 {
			 alert("Enter Select Loan application ID");
			 return false;
		 }
		 url="../../../../leave_extn_approval_form_details?command=GetOthers&empId="+empId+"&leaveReq_id="+leaveReq_id ;
		 // alert(url);
	     var req=getTransport();
	      req.open("GET",url,true);        
	      req.onreadystatechange=function()
	      {
	    	  if(req.readyState==4)
	    	     { 
	    	     	
	    	         if(req.status==200)
	    	         {  
	    	        	 //html view
	    	        	
	        // editview(req);
	         var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	     	//alert(baseResponse);
	         otherResponse1(baseResponse);
	    	         }
	    	     }
	      };   
	      req.send(null);
	 }

	 function otherResponse1(respons)
	 {
		//alert(respons);
		 var res=respons.getElementsByTagName("flag")[0].firstChild.nodeValue;
		 	if(res=="success")
		 	{
		 		
		 		try
		 		{
		 	     
		 	    var MC_ATTACHED=respons.getElementsByTagName("MC_ATTACHED")[0].firstChild.nodeValue;
		 		var DATE_APPLIED=respons.getElementsByTagName("DATE_APPLIED")[0].firstChild.nodeValue;
		 		var PREFIX_NO_DAYS=respons.getElementsByTagName("PREFIX_NO_DAYS")[0].firstChild.nodeValue;
		 		var SUFFIX_NO_DAYS=respons.getElementsByTagName("SUFFIX_NO_DAYS")[0].firstChild.nodeValue;
		 		var LEAVE_PURPOSE_ID=respons.getElementsByTagName("LEAVE_PURPOSE_ID")[0].firstChild.nodeValue;
		 		var ADDRESS1_DUR_LEAVE=respons.getElementsByTagName("ADDRESS1_DUR_LEAVE")[0].firstChild.nodeValue;
		 		var ADDRESS2_DUR_LEAVE=respons.getElementsByTagName("ADDRESS2_DUR_LEAVE")[0].firstChild.nodeValue;
		 		var ADDRESS3_DUR_LEAVE=respons.getElementsByTagName("ADDRESS3_DUR_LEAVE")[0].firstChild.nodeValue;
		 		
		 		var CONTACT_PHONE_NO=respons.getElementsByTagName("CONTACT_PHONE_NO")[0].firstChild.nodeValue;
		 		var RECOMMEND_OFFICER_NAME=respons.getElementsByTagName("RECOMMEND_OFFICER_NAME")[0].firstChild.nodeValue;
		 		var RECOMMEND_OFFICER_DESIG=respons.getElementsByTagName("RECOMMEND_OFFICER_DESIG")[0].firstChild.nodeValue;
		 	//alert(REASON_FOR_CANCEL);
		 		
		 		if(MC_ATTACHED=='null' || MC_ATTACHED==0)
				{
		 			MC_ATTACHED='';
				}
		 		if(DATE_APPLIED=='null' || DATE_APPLIED==0)
				{
		 			DATE_APPLIED='';
				}
		 		if(PREFIX_NO_DAYS=='null' || PREFIX_NO_DAYS==0)
				{
		 			PREFIX_NO_DAYS='';
				}
		 		if(SUFFIX_NO_DAYS=='null' || SUFFIX_NO_DAYS==0)
				{
		 			SUFFIX_NO_DAYS='';
				}if(LEAVE_PURPOSE_ID=='null' || LEAVE_PURPOSE_ID==0)
				{
					LEAVE_PURPOSE_ID='';
				}
		 		if(ADDRESS1_DUR_LEAVE=='null' || ADDRESS1_DUR_LEAVE==0)
				{
		 			ADDRESS1_DUR_LEAVE='';
				}if(ADDRESS2_DUR_LEAVE=='null' || ADDRESS2_DUR_LEAVE==0)
				{
					ADDRESS2_DUR_LEAVE='';
				}
		 		if(ADDRESS3_DUR_LEAVE=='null' || ADDRESS3_DUR_LEAVE==0)
				{
		 			ADDRESS3_DUR_LEAVE='';
				}if(CONTACT_PHONE_NO=='null' || CONTACT_PHONE_NO==0)
				{
					CONTACT_PHONE_NO='';
				}
		 		if(RECOMMEND_OFFICER_NAME=='null' || RECOMMEND_OFFICER_NAME==0)
				{
		 			RECOMMEND_OFFICER_NAME='';
				}
		 		if(RECOMMEND_OFFICER_DESIG=='null' || RECOMMEND_OFFICER_DESIG==0)
				{
		 			RECOMMEND_OFFICER_DESIG='';
				}
		 	    document.leave_approval_form.purpose.value=LEAVE_PURPOSE_ID;
		 		// document.leave_approval_form.days_suffix.value=NO_OF_DAYS_SUFFIX;
		 		// document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
		 		for(i=0;i<document.leave_approval_form.mc_acttach.length;i++)
		 	     {
		 	   	  if(document.leave_approval_form.mc_acttach[i].value==MC_ATTACHED)
		 	   	  {
		 	   		  document.leave_approval_form.mc_acttach[i].checked=true;
		 	   	  }
		 	     }
		 	     // document.leave_approval_form.type.value=PARTIAL_FULL_CANCEL;
		 	    document.leave_approval_form.appldate.value=DATE_APPLIED;
		 	      document.leave_approval_form.holi_suffix.value=SUFFIX_NO_DAYS;
		 	     document.leave_approval_form.holi_prefix.value=PREFIX_NO_DAYS;
		 	    document.leave_approval_form.address1.value=ADDRESS1_DUR_LEAVE;
		 	     document.leave_approval_form.address2.value=ADDRESS2_DUR_LEAVE;
		 	    document.leave_approval_form.address3.value=ADDRESS3_DUR_LEAVE;
		 	     document.leave_approval_form.contactPhone.value=CONTACT_PHONE_NO;
		 	    document.leave_approval_form.recoman_off_name.value=RECOMMEND_OFFICER_NAME;
		 	     document.leave_approval_form.recoman_off_desg.value=RECOMMEND_OFFICER_DESIG;
//		 	     if(REASON_FOR_CANCEL=='null')
//		 	     {
//		 	    	REASON_FOR_CANCEL='';
//		 	     }
//		 	      document.leave_approval_form.remarks.value=REASON_FOR_CANCEL;
//		 	 
		 	 
		 		document.leave_approval_form.txtEmployeeid.disabled=true;
		 		
		 		 if(document.leave_approval_form.formstat.value=="update")
	             {
		 		
		 	   document.leave_approval_form.CmdUpdate.disabled=false;
		 	   document.leave_approval_form.CmdDelete.disabled=false;
		 	 
	             }
		 		 else
		 		 {
		 			
		 	 	  
		 	 	  document.leave_approval_form.validate.disabled=false;
		 		 }
		 	 // alert("success");
		 		} catch (e) {
		 			//alert("catch"+e);
		 			//alert('Loan Details not Found');
//		 			 document.leave_approval_form.reqDate.value="";
//			 		 document.leave_approval_form.days_suffix.value="";
//			 		 document.leave_approval_form.remarks.value="";
//			 	      document.leave_approval_form.type.value="";
//			 	    document.leave_approval_form.fromDate.value="";
//			 	      document.leave_approval_form.prceed_No.value="";
//			 	     document.leave_approval_form.toDate.value="";
				}
		 	}
		 	else
		 	{
		 		alert("Process Failure");
		 	}
		 	updatevVewDetails();	
	 }
	 function updatevVewDetails()
	  {
	 	//alert('ds');
	 	 var empId=document.leave_approval_form.txtEmployeeid.value;
	 	 if(empId=="")
	 	 {
	 		 alert("Enter the Employee ID");
	 		 return false;
	 	 }
	 	 var approv_id = document.getElementById("approv_id").value;
	 	 var leaveReq_id=  document.getElementById("leaveReq_id").value;
	 	 if(leaveReq_id=="")
	 	 {
	 		 alert("Enter Select Loan application ID");
	 		 return false;
	 	 }
	 	 url="../../../../leave_extn_approval_form_details?command=GetUpdateSanctioned&empId="+empId+"&leaveReq_id="+leaveReq_id;
	 	 // alert(url);
	      var req=getTransport();
	       req.open("GET",url,true);        
	       req.onreadystatechange=function()
	       {
	     	  if(req.readyState==4)
	     	     { 
	     	     	
	     	         if(req.status==200)
	     	         {  
	          editview1(req);
	     	         }
	     	     }
	       };   
	       req.send(null);
	  }