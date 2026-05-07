
function getAppId()
{
	var empId=document.loanPreclosure.txtEmployeeid.value;
	//alert(empId);
	url="../../../../Loan_preclosure_trn?command=getApp_Id&empId="+empId;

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
    	            	if(flag=="success")
    	            	{
    	            	 var type=document.getElementById("loanApp_id");   
    	      		  // var baseResponse=req.responseXML.getElementsByTagName("response")[0];
    	                 //alert(baseResponse);
    	                // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	      			var len=response.getElementsByTagName("record").length;
    	      			
    	      			var append="<option value=''>--Select--</option>";
    	      			
    	      	         //var   
    	      			try {
    	      				type.innerHTML = "";
    	      			} catch (e) {
    	      				type.innerText = "";
    	      			}

    	      			// alert("page size(cmbpagination)"+pagesize);
    	      			var flag1 = true;		
    	      			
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
    	            		 var type=document.getElementById("loanApp_id");   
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

function getupdateAppId()
{
	var empId=document.loanPreclosure.txtEmployeeid.value;
	//alert(empId);
	url="../../../../Loan_preclosure_trn?command=getupdateApp_Id&empId="+empId;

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
    	            	if(flag=="success")
    	            	{
    	            	 var type=document.getElementById("loanApp_id");   
    	      		  // var baseResponse=req.responseXML.getElementsByTagName("response")[0];
    	                 //alert(baseResponse);
    	                // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	      			var len=response.getElementsByTagName("record").length;
    	      			
    	      			var append="<option value=''>--Select--</option>";
    	      			
    	      	         //var   
    	      			try {
    	      				type.innerHTML = "";
    	      			} catch (e) {
    	      				type.innerText = "";
    	      			}
    	      			var flag1 = true;
    	      			// alert("page size(cmbpagination)"+pagesize);
    	      			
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
    	            		 var type=document.getElementById("loanApp_id");   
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
	document.loanPreclosure.txtEmployeeid.value='';
}
 function clearAll()
 {
	document.loanPreclosure.txtEmployeeid.value='';
		document.loanPreclosure.loanApp_id.value='';
		
		 document.loanPreclosure.loanAmount.value='';
		document.loanPreclosure.loanCode.value='';
		document.loanPreclosure.appliedDate.value='';
		
	      document.loanPreclosure.dateofPreclosure.value='';
	     document.loanPreclosure.receiptYear.value='';
	      document.loanPreclosure.receiptNo.value='';
	      document.loanPreclosure.paidAmount.value='';
	      document.getElementById("emp_name").value='';
	       document.getElementById("desg_name").value='';
	       var type=document.getElementById("loanApp_id");   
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
   document.loanPreclosure.amount1.value="";
   document.loanPreclosure.amount2.value="";
   document.loanPreclosure.amount3.value="";
   document.loanPreclosure.period1.value="";
   document.loanPreclosure.period2.value="";
   document.loanPreclosure.period3.value="";
  document.loanPreclosure.recYear.value="";
   document.loanPreclosure.recMonth.value="0";
     document.loanPreclosure.remarks.value="";
     document.loanPreclosure.stopYear.value="";
      document.loanPreclosure.stopMonth.value="";
   document.loanPreclosure.CmdAdd.disabled=false;
   
   
  
 }
 
 function validateclearAll()
 {
	document.loanPreclosure.txtEmployeeid.value='';
		document.loanPreclosure.loanApp_id.value='';
		
		 document.loanPreclosure.loanAmount.value='';
		document.loanPreclosure.loanCode.value='';
		document.loanPreclosure.appliedDate.value='';
		
	      document.loanPreclosure.dateofPreclosure.value='';
	     document.loanPreclosure.receiptYear.value='';
	      document.loanPreclosure.receiptNo.value='';
	      document.loanPreclosure.paidAmount.value='';
	      document.getElementById("emp_name").value='';
	       document.getElementById("desg_name").value='';
	       var type=document.getElementById("loanApp_id");   
	      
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
   document.loanPreclosure.amount1.value="";
   document.loanPreclosure.amount2.value="";
   document.loanPreclosure.amount3.value="";
   document.loanPreclosure.period1.value="";
   document.loanPreclosure.period2.value="";
   document.loanPreclosure.period3.value="";
  document.loanPreclosure.recYear.value="";
   document.loanPreclosure.recMonth.value="0";
     document.loanPreclosure.remarks.value="";
     document.loanPreclosure.stopYear.value="";
      document.loanPreclosure.stopMonth.value="";
   
   
  
 }
 function updateclearAll()
 {
	document.loanPreclosure.txtEmployeeid.value='';
		document.loanPreclosure.loanApp_id.value='';
		
		 document.loanPreclosure.loanAmount.value='';
		document.loanPreclosure.loanCode.value='';
		document.loanPreclosure.appliedDate.value='';
		
	      document.loanPreclosure.dateofPreclosure.value='';
	     document.loanPreclosure.receiptYear.value='';
	      document.loanPreclosure.receiptNo.value='';
	      document.loanPreclosure.paidAmount.value='';
	      document.getElementById("emp_name").value='';
	       document.getElementById("desg_name").value='';
	       var type=document.getElementById("loanApp_id");   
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
   document.loanPreclosure.amount1.value="";
   document.loanPreclosure.amount2.value="";
   document.loanPreclosure.amount3.value="";
   document.loanPreclosure.period1.value="";
   document.loanPreclosure.period2.value="";
   document.loanPreclosure.period3.value="";
  document.loanPreclosure.recYear.value="";
   document.loanPreclosure.recMonth.value="0";
     document.loanPreclosure.remarks.value="";
     document.loanPreclosure.stopYear.value="";
      document.loanPreclosure.stopMonth.value="";
   
   document.loanPreclosure.CmdUpdate.disabled=true;
   document.loanPreclosure.CmdDelete.disabled=true;
 
   
  
 }
 
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
	 if(document.loanPreclosure.txtEmployeeid.value.length==0 )
     { 
          alert("Please enter Employee Id");
          document.loanPreclosure.loanApp_id.focus();
          return false;
     }
	 else if(document.loanPreclosure.loanApp_id.value.length==0 )
     { 
          alert("Please select Loan Application Id");
          document.loanPreclosure.loanApp_id.focus();
          return false;
     }
	 else  if(document.loanPreclosure.dateofPreclosure.value=="")
           { 
                alert("Please Enter Date of Preclosure");
                document.loanPreclosure.dateofPreclosure.focus();
                return false;
           }
          else if(document.loanPreclosure.receiptYear.value.length==0 )
           { 
                alert("Please Enter Receipt year");
                document.loanPreclosure.receiptYear.focus();
                return false;
           }
           else if(document.loanPreclosure.receiptNo.value.length==0 )
          { 
               alert("Please enter Receipt No");
               document.loanPreclosure.receiptNo.focus();
               return false;
          }
           else if(document.loanPreclosure.paidAmount.value.length==0 )
           { 
                alert("Please enter Paid Amount");
                document.loanPreclosure.paidAmount.focus();
                return false;
           }
           else if(document.loanPreclosure.stopYear.value.length==0 )
           { 
                alert("Please enter Recovery to be stop year");
                document.loanPreclosure.stopYear.focus();
                return false;
           }
           else if(document.loanPreclosure.stopMonth.value.length==0 )
           { 
                alert("Please select recovery to be stop month");
                document.loanPreclosure.stopMonth.focus();
                return false;
           }
	 
          
         
                     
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
	var empId=document.loanPreclosure.txtEmployeeid.value;
	var loanApp_id=document.loanPreclosure.loanApp_id.value;
	
	var loanAmount=  document.loanPreclosure.loanAmount.value;
	var loanCode=document.loanPreclosure.loanCode.value;
	var appliedDate =  document.loanPreclosure.appliedDate.value;
	
	var amount1= document.loanPreclosure.amount1.value;
	 var amount2=  document.loanPreclosure.amount2.value;	 
	var period1= document.loanPreclosure.period1.value;
	var period2=   document.loanPreclosure.period2.value;	
      var txtOffId=document.loanPreclosure.txtOffId.value;
     var recYear=document.loanPreclosure.recYear.value;
     var recMonth=document.loanPreclosure.recMonth.value;
       var Remarks=document.loanPreclosure.remarks.value;
       var Acc_unit_code=document.loanPreclosure.Acc_unit_code.value;
       var dateofPreclosure=document.loanPreclosure.dateofPreclosure.value;
       var receiptYear=document.loanPreclosure.receiptYear.value;
       var receiptNo=document.loanPreclosure.receiptNo.value;
       var paidAmount=document.loanPreclosure.paidAmount.value;
       var stopYear=document.loanPreclosure.stopYear.value;
       var stopMonth=document.loanPreclosure.stopMonth.value;
       
        var url="";
        
       
       if(command=="Add")
    	          {
    	   
    	  
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    url="../../../../Loan_preclosure_trn?command=Add" ;
                    		url=url+"&empId=" + empId+"&loanAmount=" + loanAmount+"&loanCode="+loanCode;
                    		url=url+"&appliedDate=" + appliedDate+"&loanApp_id=" + loanApp_id+"&amount1="+amount1;
                    		url=url+"&amount2=" + amount2+"&period1="+period1;
                    		url=url+"&period2=" + period2;
                    		url=url+"&txtOffId=" + txtOffId+"&recYear=" + recYear+"&recMonth="+recMonth;
                    		url=url+"&Remarks=" + Remarks+"&Acc_unit_code=" + Acc_unit_code;
                    		url=url+"&dateofPreclosure=" + dateofPreclosure+"&receiptYear=" + receiptYear;
                    		url=url+"&receiptNo=" + receiptNo+"&paidAmount=" + paidAmount;
                    		url=url+"&stopYear=" + stopYear+"&stopMonth=" + stopMonth;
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
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	  url="../../../../Loan_preclosure_trn?command=update" ;
                    	  url=url+"&empId=" + empId+"&loanAmount=" + loanAmount+"&loanCode="+loanCode;
                  		url=url+"&appliedDate=" + appliedDate+"&loanApp_id=" + loanApp_id+"&amount1="+amount1;
                  		url=url+"&amount2=" + amount2+"&period1="+period1;
                  		url=url+"&period2=" + period2;
                  		url=url+"&txtOffId=" + txtOffId+"&recYear=" + recYear+"&recMonth="+recMonth;
                  		url=url+"&Remarks=" + Remarks+"&Acc_unit_code=" + Acc_unit_code;
                  		url=url+"&dateofPreclosure=" + dateofPreclosure+"&receiptYear=" + receiptYear;
                  		url=url+"&receiptNo=" + receiptNo+"&paidAmount=" + paidAmount;
                  		url=url+"&stopYear=" + stopYear+"&stopMonth=" + stopMonth;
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
        
        else if(command=="Delete")
        {  
        	url="../../../../Loan_preclosure_trn?command=Delete" ;
      		url=url+"&loanApp_id=" + loanApp_id;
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
        	
        	url="../../../../Loan_preclosure_trn?command=Validate" ;
      		url=url+"&loanApp_id=" + loanApp_id;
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
 			document.loanPreclosure.txtEmployeeid.disabled=false;
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate")
 		{
 			//alert("del");
 			alert("Validated Successfully");
 			validateclearAll();
 			document.loanPreclosure.txtEmployeeid.disabled=false;
 			//callServer('Get','null');
 		}
 		
 		else{
 		
 		alert("Records Deleted Successfully");
 		clearAll();
 		document.loanPreclosure.txtEmployeeid.disabled=false;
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
	 var empId=document.loanPreclosure.txtEmployeeid.value;
	 if(empId=="")
	 {
		 alert("Enter the Employee ID");
		 return false;
	 }
	 var loanApp_id=  document.getElementById("loanApp_id").value;
	 if(loanApp_id=="")
	 {
		 alert("Enter Select Loan application ID");
		 return false;
	 }
	 url="../../../../Loan_preclosure_trn?command=Get&empId="+empId+"&loanApp_id="+loanApp_id ;
	  
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
    	  if(req.readyState==4)
    	     { 
    	     	
    	         if(req.status==200)
    	         {  
         editview(req);
    	         }
    	     }
      }   
      req.send(null);
 }
 function editview(req)
 {
	
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   editResponse(baseResponse);
        
 }
 function editResponse(response)
 {
	 var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{
	 		try {
				
	 			//alert("hai"+loan_code);
	 		var LOAN_APPL_ID=response.getElementsByTagName("LOAN_APPL_ID")[0].firstChild.nodeValue;
	 		//alert("gdshd");
	 		var loan_code=response.getElementsByTagName("loan_code")[0].firstChild.nodeValue;
	 	//	alert("haid"+loan_code);
	 		var applied_date=response.getElementsByTagName("applied_date")[0].firstChild.nodeValue;
	 		var sanctioned_loan_amount=response.getElementsByTagName("sanctioned_loan_amount")[0].firstChild.nodeValue;
	 		var INSTALMENT1_AMOUNT=response.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT1_PERIOD=response.getElementsByTagName("INSTALMENT1_PERIOD")[0].firstChild.nodeValue;
	 		var INSTALMENT2_AMOUNT=response.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT2_PERIOD=response.getElementsByTagName("INSTALMENT2_PERIOD")[0].firstChild.nodeValue;	 		
	 		var RECOVERY_START_YEAR=response.getElementsByTagName("RECOVERY_START_YEAR")[0].firstChild.nodeValue;
	 		var RECOVERY_START_MONTH=response.getElementsByTagName("RECOVERY_START_MONTH")[0].firstChild.nodeValue;
	 		
	 		
	 		
	 		
	 		
	 		//document.loanPreclosure.txtEmployeeid.value=EMPLOYEE_ID;
	 	 document.loanPreclosure.loanCode.value=loan_code;
	 		document.loanPreclosure.appliedDate.value=applied_date;
	 		 document.loanPreclosure.loanAmount.value=sanctioned_loan_amount;
	 		   
	 		if(INSTALMENT1_AMOUNT==null||INSTALMENT1_AMOUNT=='null'){
 	 			document.loanPreclosure.amount1.value="";
 	 		 }else{
 	 			document.loanPreclosure.amount1.value=INSTALMENT1_AMOUNT;
 	 		 }
 	 		if(INSTALMENT2_AMOUNT==null||INSTALMENT2_AMOUNT=='null'){
 	 			document.loanPreclosure.amount2.value="";
 	 		}else{
 	 			document.loanPreclosure.amount2.value=INSTALMENT2_AMOUNT;
 	 		}
 	 		if(INSTALMENT1_PERIOD==null||INSTALMENT1_PERIOD=='null'){
 	 			document.loanPreclosure.period1.value="";
 	 		}else{
 	 			document.loanPreclosure.period1.value=INSTALMENT1_PERIOD;
 	 		}
 	 		if(INSTALMENT2_PERIOD==null||INSTALMENT2_PERIOD=='null'){
 	 			document.loanPreclosure.period2.value="";
 	 		}else{
 	 			document.loanPreclosure.period2.value=INSTALMENT2_PERIOD;
 	 		}	 		
	 	   
	 	   document.loanPreclosure.recYear.value=RECOVERY_START_YEAR;
	 	     document.loanPreclosure.recMonth.value=RECOVERY_START_MONTH;
	 		} catch (e) {
	 			//alert("catch"+e);
	 			alert('Loan Details not Found');
	 			 document.loanPreclosure.loanApp_id.value="";
	 		   document.loanPreclosure.loanCode.value="";
	 		   document.loanPreclosure.appliedDate.value="";
	 		   document.loanPreclosure.loanAmount.value="";
	 		   //document.getElementById("recType").value="";
	 		   document.loanPreclosure.amount1.value="";
	 		   document.loanPreclosure.amount2.value="";	 		   
	 		   document.loanPreclosure.period1.value="";
	 		   document.loanPreclosure.period2.value="";	 		   
	 		  document.loanPreclosure.recYear.value="";
	 		   document.loanPreclosure.recMonth.value="";
	 		    // document.loanPreclosure.remarks.value="";
			}
	 		try
	 		{
	 	     
	 	    var DATE_OF_PRECLOSURE=response.getElementsByTagName("DATE_OF_PRECLOSURE")[0].firstChild.nodeValue;
	 		var RECEIPT_YEAR=response.getElementsByTagName("RECEIPT_YEAR")[0].firstChild.nodeValue;
	 		var RECEIPT_NO=response.getElementsByTagName("RECEIPT_NO")[0].firstChild.nodeValue;
	 		var AMOUNT_PAID=response.getElementsByTagName("AMOUNT_PAID")[0].firstChild.nodeValue;
	 		var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	 		var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		var RECOV_TOBE_STOP_YEAR=response.getElementsByTagName("RECOV_TOBE_STOP_YEAR")[0].firstChild.nodeValue;
	 		var RECOV_TOBE_STOP_MONTH=response.getElementsByTagName("RECOV_TOBE_STOP_MONTH")[0].firstChild.nodeValue;
	 		
	 	    document.loanPreclosure.dateofPreclosure.value=DATE_OF_PRECLOSURE;
	 		 document.loanPreclosure.receiptYear.value=RECEIPT_YEAR;
	 		 document.loanPreclosure.receiptNo.value=RECEIPT_NO;
	 	      document.loanPreclosure.paidAmount.value=AMOUNT_PAID;
	 	    document.loanPreclosure.stopYear.value=RECOV_TOBE_STOP_YEAR;
	 	      document.loanPreclosure.stopMonth.value=RECOV_TOBE_STOP_MONTH;
	 	     if(REMARKS=='null')
	 	     {
	 	    	REMARKS='';
	 	     }
	 	      document.loanPreclosure.remarks.value=REMARKS;
	 	  if(PROCESS_FLOW_ID=='FR')
	 	  {
	 		  alert("Data already Validated");
	 		 if(document.loanPreclosure.formstat.value=="update")
             {
	 		 
		 	   document.loanPreclosure.CmdUpdate.disabled=true;
		 	   document.loanPreclosure.CmdDelete.disabled=true;
		 	
             }
	 		 else 
	 		 {
	 		
			 	  document.loanPreclosure.validate.disabled=true;
	 		 }
	 	  }
	 	  else
	 	  {
	 		document.loanPreclosure.txtEmployeeid.disabled=true;
	 		
	 		 if(document.loanPreclosure.formstat.value=="update")
             {
	 		
	 	   document.loanPreclosure.CmdUpdate.disabled=false;
	 	   document.loanPreclosure.CmdDelete.disabled=false;
	 	 
             }
	 		 else
	 		 {
	 			
	 	 	  
	 	 	  document.loanPreclosure.validate.disabled=false;
	 		 }
	 	  }
	 		} catch (e) {
	 			//alert("catch"+e);
	 			//alert('Loan Details not Found');
	 			  document.loanPreclosure.dateofPreclosure.value="";
	 	 		 document.loanPreclosure.receiptYear.value="";
	 	 		 document.loanPreclosure.receiptNo.value="";
	 	 	      document.loanPreclosure.paidAmount.value="";
	 		    document.loanPreclosure.remarks.value="";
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
                 return false 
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
                  //  alert( document.loanPreclosure.formstat.value);
                     if(document.loanPreclosure.formstat.value=="Add")
                     {
                    	 //getAppId();
                    	 loanAppId();
                     }
                     else
                     {
                    	 //getupdateAppId();
                    	 loanAppId();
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
	 	 var empId=document.loanPreclosure.txtEmployeeid.value;
	 	 if(empId=="")
	 	 {
	 		 alert("Enter the Employee ID");
	 		 return false;
	 	 }
	 	 var loanApp_id=  document.getElementById("loanApp_id").value;
	 	 if(loanApp_id=="")
	 	 {
	 		 alert("Enter Select Loan application ID");
	 		 return false;
	 	 }
	 	 url="../../../../Loan_preclosure_trn?command=Get1&empId="+empId+"&loanApp_id="+loanApp_id ;
	 	  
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
	 	
	         	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	       	   editResponse1(baseResponse);
	         
	  }
	  function editResponse1(response)
	  {
	 	 var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	 	 	if(res=="success")
	 	 	{
	 	 		try {
	 				
	 	 			//alert("hai"+loan_code);
	 	 		var LOAN_APPL_ID=response.getElementsByTagName("LOAN_APPL_ID")[0].firstChild.nodeValue;
	 	 		//alert("gdshd");
	 	 		var loan_code=response.getElementsByTagName("loan_code")[0].firstChild.nodeValue;
	 	 	//	alert("haid"+loan_code);
	 	 		var applied_date=response.getElementsByTagName("applied_date")[0].firstChild.nodeValue;
	 	 		var sanctioned_loan_amount=response.getElementsByTagName("sanctioned_loan_amount")[0].firstChild.nodeValue;
	 	 		var INSTALMENT1_AMOUNT=response.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
	 	 		var INSTALMENT1_PERIOD=response.getElementsByTagName("INSTALMENT1_PERIOD")[0].firstChild.nodeValue;
	 	 		var INSTALMENT2_AMOUNT=response.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;
	 	 		var INSTALMENT2_PERIOD=response.getElementsByTagName("INSTALMENT2_PERIOD")[0].firstChild.nodeValue;	 	 		
	 	 		var RECOVERY_START_YEAR=response.getElementsByTagName("RECOVERY_START_YEAR")[0].firstChild.nodeValue;
	 	 		var RECOVERY_START_MONTH=response.getElementsByTagName("RECOVERY_START_MONTH")[0].firstChild.nodeValue;
	 	 		
	 	 		
	 	 		
	 	 		
	 	 		
	 	 		//document.loanPreclosure.txtEmployeeid.value=EMPLOYEE_ID;
	 	 	 document.loanPreclosure.loanCode.value=loan_code;
	 	 		document.loanPreclosure.appliedDate.value=applied_date;
	 	 		 document.loanPreclosure.loanAmount.value=sanctioned_loan_amount;
	 	 		 if(INSTALMENT1_AMOUNT==null||INSTALMENT1_AMOUNT=='null'){
	 	 			document.loanPreclosure.amount1.value="";
	 	 		 }else{
	 	 			document.loanPreclosure.amount1.value=INSTALMENT1_AMOUNT;
	 	 		 }
	 	 		if(INSTALMENT2_AMOUNT==null||INSTALMENT2_AMOUNT=='null'){
	 	 			document.loanPreclosure.amount2.value="";
	 	 		}else{
	 	 			document.loanPreclosure.amount2.value=INSTALMENT2_AMOUNT;
	 	 		}
	 	 		if(INSTALMENT1_PERIOD==null||INSTALMENT1_PERIOD=='null'){
	 	 			document.loanPreclosure.period1.value="";
	 	 		}else{
	 	 			document.loanPreclosure.period1.value=INSTALMENT1_PERIOD;
	 	 		}
	 	 		if(INSTALMENT2_PERIOD==null||INSTALMENT2_PERIOD=='null'){
	 	 			document.loanPreclosure.period2.value="";
	 	 		}else{
	 	 			document.loanPreclosure.period2.value=INSTALMENT2_PERIOD;
	 	 		}
	 	 		 	 	 		 
	 	 	   
	 	 	   document.loanPreclosure.recYear.value=RECOVERY_START_YEAR;
	 	 	     document.loanPreclosure.recMonth.value=RECOVERY_START_MONTH;
	 	 		} catch (e) {
	 	 			//alert("catch"+e);
	 	 			alert('Loan Details not Found');
	 	 			 document.loanPreclosure.loanApp_id.value="";
	 	 		   document.loanPreclosure.loanCode.value="";
	 	 		   document.loanPreclosure.appliedDate.value="";
	 	 		   document.loanPreclosure.loanAmount.value="";
	 	 		   //document.getElementById("recType").value="";
	 	 		   document.loanPreclosure.amount1.value="";
	 	 		   document.loanPreclosure.amount2.value="";	 	 		   
	 	 		   document.loanPreclosure.period1.value="";
	 	 		   document.loanPreclosure.period2.value="";	 	 		   
	 	 		  document.loanPreclosure.recYear.value="";
	 	 		   document.loanPreclosure.recMonth.value="";
	 	 		    // document.loanPreclosure.remarks.value="";
	 			}
	 	 		
	 	 	}
	 	 	else
	 	 	{
	 	 		alert("Process Failure");
	 	 	}
	 	 		
	  }
	  function loanAppId(){
			var req = getTransport();
			if (req == null) {
				alert("Your borwser doesnot support AJAX");
				return;
			}
			var empName = document.getElementById("txtEmployeeid").value;
			//var officeId = document.getElementById("offid").value;
			if (empName == "") {
			}else{
				/*url = "../../../../hrm_lnadv_emp_loan_appl?command=loadloan" + "&empName="
				+ empName + "&officeId=" + officeId ;*/
				url="../../../../Loan_preclosure_trn?command=loadloan&empName="+empName;
				req.open("GET", url, true);
				req.onreadystatechange = function() {
					loadLoanApplId(req);
				};
				req.send(null);
			}
		}
		function loadLoanApplId(req){
			if (req.readyState == 4) {
				if (req.status == 200) {
					//alert("in added");
					response = req.responseXML.getElementsByTagName("response")[0];
					viewLoanApplId();
				}
			}
		}
		function viewLoanApplId(){
			var command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			var flag = response.getElementsByTagName("status")[0].firstChild.nodeValue;
			if(command=="getloanid"){
				if(flag=="success"){
					var len=response.getElementsByTagName("loan_appl_year").length;
					var selectdiv=document.getElementById('loanApp_id');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					for(var i=0; i<len; i++){
						listOpt=document.createElement("option");
						selectdiv.appendChild(listOpt);
						listOpt.text=response.getElementsByTagName("loan_appl_year")[i].firstChild.nodeValue;
						listOpt.value=response.getElementsByTagName("loan_appl_year")[i].firstChild.nodeValue;
					}
				}else{
					alert("There is no loan application Id for this Employee");
				}
			}else{
				alert("Process Failure");
			}
			
		}	  