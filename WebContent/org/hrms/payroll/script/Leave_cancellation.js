
function getAppId()
{
	var empId=document.Leave_cancellation.txtEmployeeid.value;
	//alert(empId);
	url="../../../../leave_cancellation_details?command=getApp_Id&empId="+empId;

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
    	      					option1.text = "--Select--";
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
    	            		alert("hdfh");
    	            		 var type=document.getElementById("leaveReq_id");  
    	            		 try {
    	    	      				type.innerHTML = "";
    	    	      			} catch (e) {
    	    	      				type.innerText = "";
    	    	      			}
    	            		var option = document.createElement("OPTION");
    	      				
    	      					option.text = "--Select--";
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
	var empId=document.Leave_cancellation.txtEmployeeid.value;
	//alert(empId);
	url="../../../../leave_cancellation_details?command=getupdateApp_Id&empId="+empId;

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
    	      			
    	      			var append="<option value=''>--Select--</option>";
    	      			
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
    	      					option1.text = "--Select--";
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
    	      				
    	      					option.text = "--Select--";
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
function clear1()
{
	document.Leave_cancellation.txtEmployeeid.value='';
}
 function clearAll()
 {
	 document.Leave_cancellation.reset();
	 var type=document.getElementById("leaveReq_id"); 
	 try {
			type.innerHTML = "";
		} catch (e) {
			type.innerText = "";
		}
		var option = document.createElement("OPTION");
		
			option.text = "--Select--";
			option.value = "";
			try {
				type.add(option);
			} catch (errorObject) {
				type.add(option, null);
			}
		//alert("fdd");
	 document.Leave_cancellation.txtEmployeeid.disabled=false;
	 if(document.Leave_cancellation.formstat.value=="Add")
     {
   document.Leave_cancellation.CmdAdd.disabled=false;
     }
   var iframe=document.getElementById("show");
   iframe.innerHTML='';
  // iframe.style.visibility='hidden';
   
  
 }
 
 function validateclearAll()
 {
	
	 var iframe=document.getElementById("show");
	 iframe.innerHTML='';
	 var type=document.getElementById("leaveReq_id");  
	 try {
			type.innerHTML = "";
		} catch (e) {
			type.innerText = "";
		}
		var option = document.createElement("OPTION");
		
			option.text = "--Select--";
			option.value = "";
			try {
				type.add(option);
			} catch (errorObject) {
				type.add(option, null);
			}
	 document.Leave_cancellation.txtEmployeeid.disabled=false;
	 document.Leave_cancellation.reset();
  
 }
 function updateclearAll()
 {
	 document.Leave_cancellation.reset();
	 var iframe=document.getElementById("show");
	 iframe.innerHTML='';
	 var type=document.getElementById("leaveReq_id");
	 try {
			type.innerHTML = "";
		} catch (e) {
			type.innerText = "";
		}
		var option = document.createElement("OPTION");
		
			option.text = "--Select--";
			option.value = "";
			try {
				type.add(option);
			} catch (errorObject) {
				type.add(option, null);
			}
//	       var type=document.getElementById("leaveReq_id");   
// 			var append="<option value=''>--Select--</option>";
// 			 type.innerHTML=append;
  
	 document.Leave_cancellation.txtEmployeeid.disabled=false;
   document.Leave_cancellation.CmdUpdate.disabled=true;
   document.Leave_cancellation.CmdDelete.disabled=true;
 
   
  
 }
 
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
	 if(document.Leave_cancellation.txtEmployeeid.value.length==0 )
     { 
          alert("Please enter Employee Id");
          document.Leave_cancellation.leaveReq_id.focus();
          return false;
     }
	 else if(document.Leave_cancellation.leaveReq_id.value.length==0 )
     { 
          alert("Please select Leave Request Id");
          document.Leave_cancellation.leaveReq_id.focus();
          return false;
     }
	 else  if(document.Leave_cancellation.reqDate.value=="")
           { 
                alert("Please Enter Request Date");
                document.Leave_cancellation.reqDate.focus();
                return false;
           }
          else if(document.Leave_cancellation.fromDate.value=="" )
           { 
                alert("Please Enter From Date");
                document.Leave_cancellation.fromDate.focus();
                return false;
           }
           else if(document.Leave_cancellation.noOfDays.value.length==0 )
          { 
               alert("Please enter No of Days cancelled");
               document.Leave_cancellation.noOfDays.focus();
               return false;
          }
           else if(document.Leave_cancellation.toDate.value.length==0 )
           { 
                alert("Please enter Cancel Upto date");
                document.Leave_cancellation.toDate.focus();
                return false;
           }
//           else if(document.Leave_cancellation.days_suffix.value.length==0 )
//           { 
//                alert("Please enter No of days/Suffix");
//                document.Leave_cancellation.days_suffix.focus();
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
	var empId=document.Leave_cancellation.txtEmployeeid.value;
	var leaveReq_id=document.Leave_cancellation.leaveReq_id.value;
	
	var reqDate=  document.Leave_cancellation.reqDate.value;
	var type="";
	if(document.Leave_cancellation.type.length>0)
	{
		for(i=0;i<document.Leave_cancellation.type.length;i++)
		{
			if(document.Leave_cancellation.type [i].checked==true)
			{
				 type=document.Leave_cancellation.type[i].value;
			}
		}
	}
	
	var fromDate =  document.Leave_cancellation.fromDate.value;
	//alert(fromDate);
	
       var noOfDays=document.Leave_cancellation.noOfDays.value;
       var toDate=document.Leave_cancellation.toDate.value;
       var days_suffix=document.Leave_cancellation.days_suffix.value;
       var remarks=document.Leave_cancellation.remarks.value;
      
       
        var url="";
        
       
       if(command=="Add")
    	          {
    	   
    	  
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    	if(check_fromdate(fromDate))
                    	{
                    	
                    url="../../../../leave_cancellation_details?command=Add" ;
                    		url=url+"&empId=" + empId+"&reqDate=" + reqDate+"&type="+type;
                    		url=url+"&fromDate=" + fromDate+"&leaveReq_id=" + leaveReq_id;
                    		
                    		url=url+"&noOfDays=" + noOfDays;
                    		url=url+"&toDate=" + toDate+"&days_suffix=" + days_suffix;
                    		url=url+"&Remarks=" + remarks;
                    		
                    		//alert(url);
                    var req=getTransport();
                    req.open("GET",url,true);   
                   // alert(req);
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    }   
                    req.send(null);
                    	}
                    }
                   
                    
        }
        else if(command=="Update")
        {
        	//alert("sd");
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	//alert("cal before");
                    	if(check_fromdate(fromDate))
                    	{
                    	
                    	  url="../../../../leave_cancellation_details?command=update" ;
                    	  url=url+"&empId=" + empId+"&reqDate=" + reqDate+"&type="+type;
                  		url=url+"&fromDate=" + fromDate+"&leaveReq_id=" + leaveReq_id;
                  		
                  		url=url+"&noOfDays=" + noOfDays;
                  		url=url+"&toDate=" + toDate+"&days_suffix=" + days_suffix;
                  		url=url+"&Remarks=" + remarks;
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

        }
        
        else if(command=="Delete")
        {  
        	url="../../../../leave_cancellation_details?command=Delete" ;
      		url=url+"&leaveReq_id=" + leaveReq_id;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="validate")
        {  
        	
        	url="../../../../leave_cancellation_details?command=Validate" ;
      		url=url+"&leaveReq_id=" + leaveReq_id;
                   var req=getTransport();
                    req.open("GET",url,true); 
                    //alert("valate");
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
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
 			updateclearAll();
 			document.Leave_cancellation.txtEmployeeid.disabled=false;
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate")
 		{
 			//alert("del");
 			alert("Validated Successfully");
 			validateclearAll();
 			document.Leave_cancellation.txtEmployeeid.disabled=false;
 			//callServer('Get','null');
 		}
 		
 		else{
 		
 		alert("Records Deleted Successfully");
 		clearAll();
 		document.Leave_cancellation.txtEmployeeid.disabled=false;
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
	 var empId=document.Leave_cancellation.txtEmployeeid.value;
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
	 url="../../../../leave_cancellation_details?command=Get&empId="+empId+"&leaveReq_id="+leaveReq_id ;
	  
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
      }   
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
	 	     
	 	    var PARTIAL_FULL_CANCEL=respons.getElementsByTagName("PARTIAL_FULL_CANCEL")[0].firstChild.nodeValue;
	 		var CANCEL_FROM=respons.getElementsByTagName("CANCEL_FROM")[0].firstChild.nodeValue;
	 		var CANCEL_TO=respons.getElementsByTagName("CANCEL_TO")[0].firstChild.nodeValue;
	 		var NO_OF_DAYS_CANCEL=respons.getElementsByTagName("NO_OF_DAYS_CANCEL")[0].firstChild.nodeValue;
	 		var CANCEL_REQ_DATE=respons.getElementsByTagName("CANCEL_REQ_DATE")[0].firstChild.nodeValue;
	 		var REASON_FOR_CANCEL=respons.getElementsByTagName("REASON_FOR_CANCEL")[0].firstChild.nodeValue;
	 		var NO_OF_DAYS_SUFFIX=respons.getElementsByTagName("NO_OF_DAYS_SUFFIX")[0].firstChild.nodeValue;
	 	//alert(REASON_FOR_CANCEL);
	 		
	 	    document.Leave_cancellation.reqDate.value=CANCEL_REQ_DATE;
	 		 document.Leave_cancellation.days_suffix.value=NO_OF_DAYS_SUFFIX;
	 		// document.Leave_cancellation.remarks.value=REASON_FOR_CANCEL;
	 		for(i=0;i<document.Leave_cancellation.type.length;i++)
	 	     {
	 	   	  if(document.Leave_cancellation.type[i].value==PARTIAL_FULL_CANCEL)
	 	   	  {
	 	   		  accType=document.Leave_cancellation.type[i].checked;
	 	   	  }
	 	     }
	 	     // document.Leave_cancellation.type.value=PARTIAL_FULL_CANCEL;
	 	    document.Leave_cancellation.fromDate.value=CANCEL_FROM;
	 	      document.Leave_cancellation.noOfDays.value=NO_OF_DAYS_CANCEL;
	 	     document.Leave_cancellation.toDate.value=CANCEL_TO;
	 	     
	 	     if(REASON_FOR_CANCEL=='null')
	 	     {
	 	    	REASON_FOR_CANCEL='';
	 	     }
	 	      document.Leave_cancellation.remarks.value=REASON_FOR_CANCEL;
	 	 
	 	 
	 		document.Leave_cancellation.txtEmployeeid.disabled=true;
	 		
	 		 if(document.Leave_cancellation.formstat.value=="update")
             {
	 		
	 	   document.Leave_cancellation.CmdUpdate.disabled=false;
	 	   document.Leave_cancellation.CmdDelete.disabled=false;
	 	 
             }
	 		 else
	 		 {
	 			
	 	 	  
	 	 	  document.Leave_cancellation.validate.disabled=false;
	 		 }
	 	  
	 		} catch (e) {
	 			//alert("catch"+e);
	 			//alert('Loan Details not Found');
	 			 document.Leave_cancellation.reqDate.value="";
		 		 document.Leave_cancellation.days_suffix.value="";
		 		 document.Leave_cancellation.remarks.value="";
		 	      document.Leave_cancellation.type.value="";
		 	    document.Leave_cancellation.fromDate.value="";
		 	      document.Leave_cancellation.noOfDays.value="";
		 	     document.Leave_cancellation.toDate.value="";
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
 function servicepopupSR()
 {
   
     if (winemp && winemp.open && !winemp.closed)
     {
        winemp.resizeTo(500,600);
        winemp.moveTo(200,200);
        winemp.focus();
        return ;
     }
      //   alert('test');    
     winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
     winemp.moveTo(250,250); 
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
 var empn=0;
 function met()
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
                  //  alert( document.Leave_cancellation.formstat.value);
                     if(document.Leave_cancellation.formstat.value=="Add")
                     {
                    	 getAppId();
                     }
                     else
                     {
                    	 getupdateAppId();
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
    
 }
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
	 	 var empId=document.Leave_cancellation.txtEmployeeid.value;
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
	 	 url="../../../../leave_cancellation_details?command=Get1&empId="+empId+"&leaveReq_id="+leaveReq_id ;
	 	  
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
	       }   
	       req.send(null);
	  }
	  function editview1(req)
	  {
		  var iframe=document.getElementById("show");
          iframe.focus();
          // alert(navigator.appName);
          // alert(navigator.appName.indexOf('Microsoft'));
          
          
          if(navigator.appName.indexOf('Microsoft')!=-1)
              iframe.innerHTML=req.responseText;
          else
              iframe.innerText=req.responseText;
          iframe.innerHTML=req.responseText;
	         	 
		  if(document.Leave_cancellation.formstat.value=="update")
          {
			  viewDetails();
          }
		  else if(document.Leave_cancellation.formstat.value=="validate")
		  {
			  viewDetails();
		  }  
	  }
	 function setDate1()
	 {
		 var s;
		 try
		 {
		 s=(document.Leave_cancellation.fromDate.value).split("/");
		 }
		 catch(e){
			// alert(e);
			 return false;
		 }
		
		if(document.Leave_cancellation.fromDate.value.length==10)
		{
		
			var one_day=1000*60*60*24*parseInt(document.Leave_cancellation.noOfDays.value); 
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
		 document.Leave_cancellation.toDate.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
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
		 var formdate=document.Leave_cancellation.fromDate.value.split("/");
		
		 if(parseInt(document.Leave_cancellation.count.value)==1)
		 {
			
			 var s=document.Leave_cancellation.from1.value;
				//	alert(s);
					var i1=s.split("/");
					fromdate1=new Date(i1[2],i1[1],i1[0]);
					s=document.Leave_cancellation.to1.value;
						//	alert(s);
							 i1=s.split("/");
							 todate=new Date(i1[2],i1[1],i1[0]);
			
			// alert(fromdate+"fromdate1"+fromdate1);
		 }
		 else
		 {
		for(i=1;i<(parseInt(document.Leave_cancellation.count.value));i++)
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
		for(i=1;i<(parseInt(document.Leave_cancellation.count.value));i++)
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
			document.Leave_cancellation.fromDate.value="";
			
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
		 var formdate=document.Leave_cancellation.toDate.value.split("/");
		
		 if(parseInt(document.Leave_cancellation.count.value)==1)
		 {
			 var s=document.Leave_cancellation.from1.value;
				//	alert(s);
					var i1=s.split("/");
					fromdate1=new Date(i1[2],i1[1],i1[0]);
					s=document.Leave_cancellation.to1.value;
						//	alert(s);
							 i1=s.split("/");
							 todate=new Date(i1[2],i1[1],i1[0]);
			
			 //alert(fromdate);
		 }
		 else
		 {
		for(i=1;i<(parseInt(document.Leave_cancellation.count.value));i++)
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
		for(i=1;i<(parseInt(document.Leave_cancellation.count.value));i++)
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
		// alert(fromdate1+"to"+todate+document.Leave_cancellation.fromDate.value);
		
			var checkdate=new Date(formdate[2],formdate[1],formdate[0]);
		 //alert(fromdate>document.Leave_cancellation.fromDate.value);
		if((fromdate>checkdate) || (todate<checkdate))
					
		{
			alert("Cancellation To Date is not valid");
			document.Leave_cancellation.toDate.value="";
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
	  
	 
	 