
function checkforValidId()
{
	var empId=document.lpc_issued_details.txtEmployeeid.value;
	var rel_year =  document.lpc_issued_details.rel_year.value;
	var month= document.lpc_issued_details.month.value;
	var txtOffId=document.lpc_issued_details.txtOffId.value;
    var Acc_unit_code=document.lpc_issued_details.Acc_unit_code.value;
    if(document.lpc_issued_details.txtOffId.value=="")
    { 
         alert("Please Enter the Employee Id");
         document.lpc_issued_details.txtOffId.focus();
         return false;
    }
    else  if(month.length==0)
    {
    	alert("Select Salary Processed Month");
    	return false;
    }
	//alert(empId);
	url="../../../../Pay_LPC_issued_details?command=checkProcessId&empId="+empId+"&rel_year="+rel_year+"&month="+month;
	url=url+"&txtOffId="+txtOffId+"&Acc_unit_code="+Acc_unit_code;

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
    	            
    	            if(command=="checkProcessId")
    	            {
    	            	
    	                if(flag=='success')
    	                {
    	                	var processID=response.getElementsByTagName("processID")[0].firstChild.nodeValue;
    	                	document.lpc_issued_details.processId.value=processID;
    	                	//met();
    	                }
    	                else
    	                {
    	                	alert("No salary record available for this Employee under this office");
    	                	clearAll();
    	                }
    	            }
    	       }
    	    }
    	
    }   ;
    req.send(null);	
    
}


function checkforempId()
{
	var empId=document.lpc_issued_details.txtEmployeeid.value;
	
	var txtOffId=document.lpc_issued_details.txtOffId.value;
    var Acc_unit_code=document.lpc_issued_details.Acc_unit_code.value;
    if(document.lpc_issued_details.txtOffId.value=="")
    { 
         alert("Please Enter the Employee Id");
         document.lpc_issued_details.txtOffId.focus();
         return false;
    }
   
	//alert(empId);
	url="../../../../Pay_LPC_issued_details?command=checkemployee&empId="+empId;
	url=url+"&txtOffId="+txtOffId+"&Acc_unit_code="+Acc_unit_code;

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
    	            flag=response.getElementsByTagName("status")[0].firstChild.nodeValue;
    	            
    	            if(command=="checkemployee")
    	            {
    	            	
    	                if(flag=='success')
    	                {
    	                	var issue_office=response.getElementsByTagName("issue_office")[0].firstChild.nodeValue;
    	                	if(issue_office==0)
    	                	{
    	                		alert("Employee Joining details not found");
    	                		clearAll();
    	                	}
    	                	else
    	                	{
    	                	document.getElementById("lpcOfiice").value=issue_office;
    	                	}
    	                	
    	                	//met();
    	                }
    	                else
    	                {
    	                	alert(" Employee does not relieval under this office");
    	                	 document.getElementById("txtEmployeeid").value='';
    	                	     document.getElementById("emp_name").value='';
    	                	    document.getElementById("desg_name").value='';
    	                }
    	            }
    	       }
    	    }
    	
    }   ;
    req.send(null);	
    
}

function doParentEmp(emp)
{
	
document.getElementById("txtEmployeeid").value=emp;
closeWin();
//call('get','s');
//alert("1");
getgpf();
}
function servicepopup1(path)
{
//alert("fdhd");	
	 if (winemp && winemp.open && !winemp.closed) 
	    {
	       winemp.resizeTo(500,600);
	       winemp.moveTo(200,200); 
	       winemp.focus();
	       return ;
	    }
	    else
	    {
	        winemp=null;
	    }
	   // alert(path);    
	    winemp= window.open(path+"/org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup.jsp","mywindow_ESP1","status=1,height=400,width=500,resizable=YES, scrollbars=yes"); 
	    winemp.moveTo(250,250);  
	    winemp.focus();
  
}
function getgpf(){
	xmlhttp=getTransport();
	   var gpf_no=document.getElementById("txtEmployeeid").value;
	   
	   if(gpf_no==""){
		 alert('Enter Employee Id');  
	   }else{
	   
       url="../../../../GPF_Subscription.view?command=get&gpf_no="+gpf_no;
       url=url+"&sid="+Math.random();
       xmlhttp.open("GET",url,true);
      xmlhttp.onreadystatechange=stateChanged;
       xmlhttp.send(null); 
	   }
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
 
 function clearAll()
 {
   document.lpc_issued_details.txtEmployeeid.value="";
   document.lpc_issued_details.rel_date.value="";
   document.lpc_issued_details.emp_name.value="";
   document.lpc_issued_details.desg_name.value="";
   document.lpc_issued_details.processId.value="";
   document.lpc_issued_details.rel_year.value="";
 
   document.lpc_issued_details.salaryUpto.value="";
   document.lpc_issued_details.issue_name.value="";
   document.lpc_issued_details.issue_desig.value="";
  
     document.lpc_issued_details.remarks.value="";
     document.lpc_issued_details.txtEmployeeid.disabled=false;
    
   document.lpc_issued_details.CmdAdd.disabled=false;
  
   
  
 }
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
           if(document.lpc_issued_details.txtOffId.value=="")
           { 
                alert("Please Enter the Employee Id");
                document.lpc_issued_details.txtOffId.focus();
                return false;
           }
          else if(document.lpc_issued_details.rel_date.value.length==0 )
           { 
                alert("Please Enter Relieval Date ");
                document.lpc_issued_details.rel_date.focus();
                return false;
           }
           else if(document.lpc_issued_details.processId.value.length==0 && document.lpc_issued_details.processId.value==0)
          { 
               alert("Please enter Last Salary Process Id");
               document.lpc_issued_details.processId.focus();
               return false;
          }
           else if(document.lpc_issued_details.salaryUpto.value.length==0 )
           { 
                alert("Please Enter salaryUpto Date ");
                document.lpc_issued_details.salaryUpto.focus();
                return false;
           }
           else if(document.lpc_issued_details.issue_name.value=="")
           { 
                alert("Please Enter Issuing Authority Name");
                document.lpc_issued_details.issue_name.focus();
                return false;
           }
           else if(document.lpc_issued_details.issue_desig.value=="")
           { 
                alert("Please Enter Issuing Authority Designation");
                document.lpc_issued_details.issue_desig.focus();
                return false;
           }
           else if(document.lpc_issued_details.month.value.length==0)
           {
           	alert("Select Salary Processed Month");
           	return false;
           }
                     
           return true;
     } 
 var winemp=null;
// function servicepopupSR()
// {
//	
//     if (winemp && winemp.open && !winemp.closed) 
//     {
//        winemp.resizeTo(500,600);
//        winemp.moveTo(200,200); 
//        winemp.focus();
//        return ;
//     }
//       // alert('test11111');     
//     winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOfficeAll.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
//     winemp.moveTo(250,250);  
//     winemp.focus();
//     
// }
 function callServer(command,param)
 {
	// alert(command);
	var empId=document.lpc_issued_details.txtEmployeeid.value;
	var rel_date=  document.lpc_issued_details.rel_date.value;
	var processId=document.lpc_issued_details.processId.value;
	var rel_year =  document.lpc_issued_details.rel_year.value;
	var month= document.lpc_issued_details.month.value;
	 var salaryUpto=  document.lpc_issued_details.salaryUpto.value;
	 var issue_name= document.lpc_issued_details.issue_name.value;
	var issue_desig= document.lpc_issued_details.issue_desig.value;
	var txtOffId=document.lpc_issued_details.txtOffId.value;
     var Remarks=document.lpc_issued_details.remarks.value;
       var Acc_unit_code=document.lpc_issued_details.Acc_unit_code.value;
       var lpcOfiice=document.lpc_issued_details.lpcOfiice.value;
       
       var eldays=document.getElementById("eldays").value;
       var mldays=document.getElementById("mldays").value;
       var amteligible=document.getElementById("amteligible").value;
       var amtavailed=document.getElementById("amtavailed").value;
       var under_proc=document.getElementById("under_proc").value;
        var url="";
        
       
       if(command=="Add")
    	          {
    	   
    	  
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    url="../../../../Pay_LPC_issued_details?command=Add" ;
                    		url=url+"&empId=" + empId+"&rel_date=" + rel_date+"&processId="+processId;
                    		url=url+"&rel_year=" + rel_year+"&month=" + month+"&salaryUpto="+salaryUpto;
                    		url=url+"&issue_name=" + issue_name+"&issue_desig=" + issue_desig;
                    		url=url+"&txtOffId=" + txtOffId;
                    		url=url+"&Remarks=" + Remarks+"&Acc_unit_code=" + Acc_unit_code+"&lpcOfiice="+lpcOfiice;
                    		url=url+"&eldays=" + eldays+"&mldays=" + mldays+"&amteligible="+amteligible;
                    		url=url+"&amtavailed=" + amtavailed+"&under_proc=" + under_proc;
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
                    	  url="../../../../Pay_LPC_issued_details?command=update" ;
                  		url=url+"&empId=" + empId+"&loanAmount=" + loanAmount+"&preceedingNo="+preceedingNo;
                  		url=url+"&dateofreq=" + dateofreq+"&recType=" + recType+"&amount1="+amount1;
                  		url=url+"&amount2=" + amount2+"&amount3=" + amount3+"&period1="+period1;
                  		url=url+"&period2=" + period2+"&period3=" + period3;
                  		url=url+"&txtOffId=" + txtOffId+"&recYear=" + recYear+"&recMonth="+recMonth;
                		url=url+"&Remarks=" + Remarks+"&Acc_unit_code=" + Acc_unit_code;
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
        	url="../../../../Pay_LPC_issued_details?command=Delete" ;
      		url=url+"&empId=" + empId+"&recType=" + recType;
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
        	
        	url="../../../../Pay_LPC_issued_details?command=Validate" ;
      		url=url+"&empId=" + empId+"&recType=" + recType;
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
 			
 			javascript:location.reload(true);
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Added")
 		{
 			
 			alert("Records Already Added ");
 			document.lpc_issued_details.txtEmployeeid.value="";
 			 document.getElementById("recType").value="";
 			//clearAll();
 			//callServer('Get','null');
 		}
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update")
 		{
 			//alert("del");
 			alert("Records Updated Successfully");
 			clearAll();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate")
 		{
 			//alert("del");
 			alert("Validated Successfully");
 			clearAll();
 			//callServer('Get','null');
 		}
 		
 		else{
 		
 		alert("Records Deleted Successfully");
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
	
	 var empId=document.lpc_issued_details.txtEmployeeid.value;
	 if(empId=="")
	 {
		 alert("Enter the Employee ID");
		 return false;
	 }
	 var recType=  document.getElementById("recType").value;
	 url="../../../../Pay_LPC_issued_details?command=Get&empId="+empId+"&recType="+recType ;
	  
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
	 var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{
	 		try {
				
			
	 		var LOAN_TYPE_ID=response.getElementsByTagName("LOAN_TYPE_ID")[0].firstChild.nodeValue;
	 		var SANC_PROC_NO=response.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
	 		var SANC_PROC_DATE=response.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
	 		var LOAN_AMOUNT=response.getElementsByTagName("LOAN_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT1_AMOUNT=response.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT1_PERIOD=response.getElementsByTagName("INSTALMENT1_PERIOD")[0].firstChild.nodeValue;
	 		var INSTALMENT2_AMOUNT=response.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT2_PERIOD=response.getElementsByTagName("INSTALMENT2_PERIOD")[0].firstChild.nodeValue;
	 		var INSTALMENT3_AMOUNT=response.getElementsByTagName("INSTALMENT3_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT3_PERIOD=response.getElementsByTagName("INSTALMENT3_PERIOD")[0].firstChild.nodeValue;
	 		var RECOVERY_START_YEAR=response.getElementsByTagName("RECOVERY_START_YEAR")[0].firstChild.nodeValue;
	 		var RECOVERY_START_MONTH=response.getElementsByTagName("RECOVERY_START_MONTH")[0].firstChild.nodeValue;
	 		var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	 		var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
	 		
	 		
	 		
	 		document.lpc_issued_details.txtEmployeeid.value=EMPLOYEE_ID;
	 	 document.lpc_issued_details.loanAmount.value=LOAN_AMOUNT;
	 		document.lpc_issued_details.preceedingNo.value=SANC_PROC_NO;
	 		 document.lpc_issued_details.dateofreq.value=SANC_PROC_DATE;
	 		   document.getElementById("recType").value=LOAN_TYPE_ID;
	 		document.lpc_issued_details.amount1.value=INSTALMENT1_AMOUNT;
	 		   document.lpc_issued_details.amount2.value=INSTALMENT2_AMOUNT;
	 		 document.lpc_issued_details.amount3.value=INSTALMENT3_AMOUNT;
	 		document.lpc_issued_details.period1.value=INSTALMENT1_PERIOD;
	 		 document.lpc_issued_details.period2.value=INSTALMENT2_PERIOD;
	 		 document.lpc_issued_details.period3.value=INSTALMENT3_PERIOD;
	 	   
	 	   document.lpc_issued_details.recYear.value=RECOVERY_START_YEAR;
	 	     document.lpc_issued_details.recMonth.value=RECOVERY_START_MONTH;
	 	     if(REMARKS=='null')
	 	     {
	 	    	REMARKS='';
	 	     }
	 	      document.lpc_issued_details.remarks.value=REMARKS;
	 	  if(PROCESS_FLOW_ID=='FR')
	 	  {
	 		  alert("Data already Validated");
	 		 document.lpc_issued_details.CmdAdd.disabled=true;
		 	   document.lpc_issued_details.CmdUpdate.disabled=true;
		 	   document.lpc_issued_details.CmdDelete.disabled=true;
		 	  document.lpc_issued_details.validate.disabled=true;
		 	  
	 	  }
	 	  else
	 	  {
	 		document.lpc_issued_details.txtEmployeeid.disabled=true;
	 		document.lpc_issued_details.recType.disabled=true;
	 		document.lpc_issued_details.CmdAdd.disabled=true;
	 	   document.lpc_issued_details.CmdUpdate.disabled=false;
	 	   document.lpc_issued_details.CmdDelete.disabled=false;
	 	  document.lpc_issued_details.validate.disabled=false;
	 	  }
	 		} catch (e) {
	 			//alert("catch");
	 			
	 		   document.lpc_issued_details.loanAmount.value="";
	 		   document.lpc_issued_details.preceedingNo.value="";
	 		   document.lpc_issued_details.dateofreq.value="";
	 		   //document.getElementById("recType").value="";
	 		   document.lpc_issued_details.amount1.value="";
	 		   document.lpc_issued_details.amount2.value="";
	 		   document.lpc_issued_details.amount3.value="";
	 		   document.lpc_issued_details.period1.value="";
	 		   document.lpc_issued_details.period2.value="";
	 		   document.lpc_issued_details.period3.value="";
	 		  document.lpc_issued_details.recYear.value="";
	 		   document.lpc_issued_details.recMonth.value="";
	 		     document.lpc_issued_details.remarks.value="";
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
     getEmployee();
    // checkforValidId();
     //doFunction('loadempedit','null');
 }
 var empn=0;
 function met()
 {}
 function getEmployee()
 {
	 var emp_id=document.getElementById("txtEmployeeid").value;
	 var url="../../../../Pay_LPC_issued_details?command=getEmployee&emp_id="+emp_id;
     var req=getTransport();
     req.open("GET",url,true);
     req.onreadystatechange=function()
     { 
         CheckDetach(req);
     }
     req.send(null);
 }
 function DetachList()
 {
	 //alert("Welcome");
	 var emp_id=document.getElementById("txtEmployeeid").value;
	 var url="../../../../Pay_LPC_issued_details?command=Detach&emp_id="+emp_id;
     var req=getTransport();
     req.open("GET",url,true);
     req.onreadystatechange=function()
     { 
         CheckDetach(req);
     }
     req.send(null);
	 
 }
 
 function CheckDetach(req)
 {
     if(req.readyState==4)
     {
       if(req.status==200)
        { 
    	   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
           var tagCommand=baseResponse.getElementsByTagName("command")[0];
           var command=tagCommand.firstChild.nodeValue;
           if(command=="Detach")
           {
        	   var status=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
        	   
        	   
        	   if(status==1)
        	   {
        	   }
        	   else
        	   {
        		   alert("The Employee Id Doesnot Relival the office ");
        		   document.getElementById("txtEmployeeid").value="";
        		   document.getElementById("emp_name").value="";
        		   document.getElementById("desg_name").value="";
        		   
        		  
        	   }
        	   
               
           }
           if(command=="getEmployee")
           {
        	   var status=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
        	   
        	   
        	   if(status=="success")
        	   {
        	  	   var EMPNAME=baseResponse.getElementsByTagName("EMPNAME")[0].firstChild.nodeValue;
        	  	   var DESIGNATION=baseResponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
        	  	   var DATE_OF_RELIEVAL=baseResponse.getElementsByTagName("DATE_OF_RELIEVAL")[0].firstChild.nodeValue;
        	  	   var SALARY_PROCESS_ID=baseResponse.getElementsByTagName("SALARY_PROCESS_ID")[0].firstChild.nodeValue;
        	  	   var SAL_YEAR=baseResponse.getElementsByTagName("SAL_YEAR")[0].firstChild.nodeValue;
        	  	   var SAL_MONTH=baseResponse.getElementsByTagName("SAL_MONTH")[0].firstChild.nodeValue;
        	  	   var TO_DATE=baseResponse.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
        	  	   
        	  	   document.getElementById("emp_name").value=EMPNAME;
        		   document.getElementById("desg_name").value=DESIGNATION;
        		   document.getElementById("rel_date").value=DATE_OF_RELIEVAL;
        		   document.getElementById("processId").value=SALARY_PROCESS_ID;
        		   document.getElementById("rel_year").value=SAL_YEAR;
        		   document.getElementById("month").value=SAL_MONTH;
        		   document.getElementById("salaryUpto").value=TO_DATE;
        	
        		   
        	   }
        	   else
        	   {
        		   alert("The Employee Id Doesnot Relival the office ");
        		   document.getElementById("txtEmployeeid").value="";
        		   document.getElementById("emp_name").value="";
        		   document.getElementById("desg_name").value="";
        		   
        		  
        	   }
        	   
               
           }
    	   
    	   
        }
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
	  
	  
	  