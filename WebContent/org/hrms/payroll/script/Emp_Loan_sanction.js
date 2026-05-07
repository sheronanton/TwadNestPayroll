
function checkforValidId()
{
	var empId=document.loanSactionForm.txtEmployeeid.value;
	//alert(empId);
	url="../../../../Pay_emp_loan_sanction?command=checkOffice&empId="+empId;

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
    	            
    	            if(command=="checkOffice")
    	            {
    	            	
    	                if(flag=='success')
    	                {
    	                	//met();
    	                }
    	                else
    	                {
    	                	alert("Employee does not exsist under this office");
    	                	document.loanSactionForm.txtEmployeeid.value="";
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
 
 function clearAll()
 {
   document.loanSactionForm.txtEmployeeid.value="";
   document.loanSactionForm.loanAmount.value="";
   document.loanSactionForm.emp_name.value="";
   document.loanSactionForm.desg_name.value="";
   document.loanSactionForm.preceedingNo.value="";
   document.loanSactionForm.dateofreq.value="";
   document.getElementById("recType").value="";
   document.loanSactionForm.amount1.value="";
   document.loanSactionForm.amount2.value="";
   document.loanSactionForm.amount3.value="";
   document.loanSactionForm.period1.value="";
   document.loanSactionForm.period2.value="";
   document.loanSactionForm.period3.value="";
  document.loanSactionForm.recYear.value="";
   document.loanSactionForm.recMonth.value="0";
     document.loanSactionForm.remarks.value="";
     document.loanSactionForm.txtEmployeeid.disabled=false;
     document.getElementById("recType").disabled=false;
   document.loanSactionForm.CmdAdd.disabled=false;
   document.loanSactionForm.CmdUpdate.disabled=true;
   document.loanSactionForm.CmdDelete.disabled=true;
   document.loanSactionForm.validate.disabled=true;
   
  
 }
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
           if(document.loanSactionForm.txtOffId.value=="")
           { 
                alert("Please Enter the Employee Id");
                document.loanSactionForm.txtOffId.focus();
                return false;
           }
          else if(document.loanSactionForm.loanAmount.value.length==0 )
           { 
                alert("Please Enter Loan Amount");
                document.loanSactionForm.loanAmount.focus();
                return false;
           }
           else if(document.loanSactionForm.preceedingNo.value.length==0 )
          { 
               alert("Please enter Preceeding No");
               document.loanSactionForm.preceedingNo.focus();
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
	var empId=document.loanSactionForm.txtEmployeeid.value;
	var loanAmount=  document.loanSactionForm.loanAmount.value;
	var preceedingNo=document.loanSactionForm.preceedingNo.value;
	var dateofreq =  document.loanSactionForm.dateofreq.value;
	 var recType=  document.getElementById("recType").value;
	var amount1= document.loanSactionForm.amount1.value;
	 var amount2=  document.loanSactionForm.amount2.value;
	 var amount3= document.loanSactionForm.amount3.value;
	var period1= document.loanSactionForm.period1.value;
	var period2=   document.loanSactionForm.period2.value;
	var period3= document.loanSactionForm.period3.value;
      var txtOffId=document.loanSactionForm.txtOffId.value;
     var recYear=document.loanSactionForm.recYear.value;
     var recMonth=document.loanSactionForm.recMonth.value;
       var Remarks=document.loanSactionForm.remarks.value;
       var Acc_unit_code=document.loanSactionForm.Acc_unit_code.value;
       
        var url="";
        
       
       if(command=="Add")
    	          {
    	   
    	  
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    url="../../../../Pay_emp_loan_sanction?command=Add" ;
                    		url=url+"&empId=" + empId+"&loanAmount=" + loanAmount+"&preceedingNo="+preceedingNo;
                    		url=url+"&dateofreq=" + dateofreq+"&recType=" + recType+"&amount1="+amount1;
                    		url=url+"&amount2=" + amount2+"&amount3=" + amount3+"&period1="+period1;
                    		url=url+"&period2=" + period2+"&period3=" + period3;
                    		url=url+"&txtOffId=" + txtOffId+"&recYear=" + recYear+"&recMonth="+recMonth;
                    		url=url+"&Remarks=" + Remarks+"&Acc_unit_code=" + Acc_unit_code;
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
                    	  url="../../../../Pay_emp_loan_sanction?command=update" ;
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
        	url="../../../../Pay_emp_loan_sanction?command=Delete" ;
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
        	
        	url="../../../../Pay_emp_loan_sanction?command=Validate" ;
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
 			
 			clearAll();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Added")
 		{
 			
 			alert("Records Already Added ");
 			document.loanSactionForm.txtEmployeeid.value="";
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
	
	 var empId=document.loanSactionForm.txtEmployeeid.value;
	 if(empId=="")
	 {
		 alert("Enter the Employee ID");
		 return false;
	 }
	 var recType=  document.getElementById("recType").value;
	 url="../../../../Pay_emp_loan_sanction?command=Get&empId="+empId+"&recType="+recType ;
	  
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
	 		
	 		
	 		
	 		document.loanSactionForm.txtEmployeeid.value=EMPLOYEE_ID;
	 	 document.loanSactionForm.loanAmount.value=LOAN_AMOUNT;
	 		document.loanSactionForm.preceedingNo.value=SANC_PROC_NO;
	 		 document.loanSactionForm.dateofreq.value=SANC_PROC_DATE;
	 		   document.getElementById("recType").value=LOAN_TYPE_ID;
	 		document.loanSactionForm.amount1.value=INSTALMENT1_AMOUNT;
	 		   document.loanSactionForm.amount2.value=INSTALMENT2_AMOUNT;
	 		 document.loanSactionForm.amount3.value=INSTALMENT3_AMOUNT;
	 		document.loanSactionForm.period1.value=INSTALMENT1_PERIOD;
	 		 document.loanSactionForm.period2.value=INSTALMENT2_PERIOD;
	 		 document.loanSactionForm.period3.value=INSTALMENT3_PERIOD;
	 	   
	 	   document.loanSactionForm.recYear.value=RECOVERY_START_YEAR;
	 	     document.loanSactionForm.recMonth.value=RECOVERY_START_MONTH;
	 	     if(REMARKS=='null')
	 	     {
	 	    	REMARKS='';
	 	     }
	 	      document.loanSactionForm.remarks.value=REMARKS;
	 	  if(PROCESS_FLOW_ID=='FR')
	 	  {
	 		  alert("Data already Validated");
	 		 document.loanSactionForm.CmdAdd.disabled=true;
		 	   document.loanSactionForm.CmdUpdate.disabled=true;
		 	   document.loanSactionForm.CmdDelete.disabled=true;
		 	  document.loanSactionForm.validate.disabled=true;
		 	  
	 	  }
	 	  else
	 	  {
	 		document.loanSactionForm.txtEmployeeid.disabled=true;
	 		document.loanSactionForm.recType.disabled=true;
	 		document.loanSactionForm.CmdAdd.disabled=true;
	 	   document.loanSactionForm.CmdUpdate.disabled=false;
	 	   document.loanSactionForm.CmdDelete.disabled=false;
	 	  document.loanSactionForm.validate.disabled=false;
	 	  }
	 		} catch (e) {
	 			//alert("catch");
	 			
	 		   document.loanSactionForm.loanAmount.value="";
	 		   document.loanSactionForm.preceedingNo.value="";
	 		   document.loanSactionForm.dateofreq.value="";
	 		   //document.getElementById("recType").value="";
	 		   document.loanSactionForm.amount1.value="";
	 		   document.loanSactionForm.amount2.value="";
	 		   document.loanSactionForm.amount3.value="";
	 		   document.loanSactionForm.period1.value="";
	 		   document.loanSactionForm.period2.value="";
	 		   document.loanSactionForm.period3.value="";
	 		  document.loanSactionForm.recYear.value="";
	 		   document.loanSactionForm.recMonth.value="";
	 		     document.loanSactionForm.remarks.value="";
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
	  
	  
	  