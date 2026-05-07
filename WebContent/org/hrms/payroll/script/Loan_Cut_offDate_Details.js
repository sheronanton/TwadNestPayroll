var winemp=null;
var win=null;


function Validate_date_1(){
	var dt=document.getElementById("cod");
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
    return true;
 }

function Validate_date_2(){
	var dt=document.getElementById("refdate");
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
    return true;
 }

function Validate_date_3(){
	var dt=document.getElementById("cod_1");
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
    return true;
 }

function Validate_date_4(){
	var dt=document.getElementById("refdate_1");
	if (isDate(dt.value)==false){
		//dt.focus();
		dt.value="";
		return false;
	}
    return true;
 }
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

var val1=0, val2=0,val3=0;
function caltotl1()
{
	 val1=0,val2=0,val3=0;
	 val1=document.Loan_cutoffdate_details_Frm.txtInsamount1.value;
    val2= document.Loan_cutoffdate_details_Frm.txtMonthsperiod1.value;
    if(val1!="" && val2!="")
    	{
    val3=parseInt(val1)*parseInt(val2);
   document.Loan_cutoffdate_details_Frm.subtotal1.value=val3;
   totalmake();
    	}
    
}

function caltotl3()
{
	val1=0,val2=0,val3=0;
	 val1=document.Loan_cutoffdate_details_Frm.txtInsamount3.value;
    val2= document.Loan_cutoffdate_details_Frm.txtMonthsperiod3.value;
    if(val1!="" && val2!="")
	{
    val3=parseInt(val1)*parseInt(val2);
   document.Loan_cutoffdate_details_Frm.subtotal3.value=val3;
   totalmake();
	}
}

function caltotl2()
{
	val1=0,val2=0,val3=0;
	 val1=document.Loan_cutoffdate_details_Frm.txtInsamount2.value;
    val2= document.Loan_cutoffdate_details_Frm.txtMonthsperiod2.value;
    if(val1!="" && val2!="")
	{
    val3=parseInt(val1)*parseInt(val2);
   document.Loan_cutoffdate_details_Frm.subtotal2.value=val3;
   totalmake();
	}
   
}
var val4=0;
function totalmake()
{
	val1=0,val2=0,val3=0,val4=0;
	 val1=document.Loan_cutoffdate_details_Frm.subtotal1.value;
   val2= document.Loan_cutoffdate_details_Frm.subtotal2.value;
   val3= document.Loan_cutoffdate_details_Frm.subtotal3.value;
  
  // val4=parseInt(val1)+parseInt(val2)+parseInt(val3);
   
   if(val1!="")
	   {
	   val4+=parseInt(val1);
	   }
   if(val2!="")
	   {
	   val4+=parseInt(val2);
	   }
   if(val3!="")
	   {
	   val4+=parseInt(val3);
	   }
   
   
   document.Loan_cutoffdate_details_Frm.totally.value=val4;
		  
	 
   
}


function caltotl1_1()
{
	 val1=0,val2=0,val3=0;
	 val1=document.Loan_cutoffdate_details_Frm.txtInsamount1_1.value;
    val2= document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.value;
    if(val1!="" && val2!="")
    	{
    val3=parseInt(val1)*parseInt(val2);
   document.Loan_cutoffdate_details_Frm.subtotal1_1.value=val3;
   totalmake_1();
    	}
    
}

function caltotl3_1()
{
	val1=0,val2=0,val3=0;
	 val1=document.Loan_cutoffdate_details_Frm.txtInsamount3_1.value;
    val2= document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.value;
    if(val1!="" && val2!="")
	{
    val3=parseInt(val1)*parseInt(val2);
   document.Loan_cutoffdate_details_Frm.subtotal3_1.value=val3;
   totalmake_1();
	}
}

function caltotl2_1()
{
	val1=0,val2=0,val3=0;
	 val1=document.Loan_cutoffdate_details_Frm.txtInsamount2_1.value;
    val2= document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.value;
    if(val1!="" && val2!="")
	{
    val3=parseInt(val1)*parseInt(val2);
   document.Loan_cutoffdate_details_Frm.subtotal2_1.value=val3;
   totalmake_1();
	}
   
}
var val4=0;
function totalmake_1()
{
	val1=0,val2=0,val3=0,val4=0;
	 val1=document.Loan_cutoffdate_details_Frm.subtotal1_1.value;
   val2= document.Loan_cutoffdate_details_Frm.subtotal2_1.value;
   val3= document.Loan_cutoffdate_details_Frm.subtotal3_1.value;
   if((val1!="") && (val2!="") && (val3!=""))
	   {
   val4=parseInt(val1)+parseInt(val2)+parseInt(val3);
   document.Loan_cutoffdate_details_Frm.totally_1.value=val4;
	   }
   
}
function exist_Loan_view()
{
	
	
	
	if (win && win.open && !win.closed)
    {
		win.resizeTo(500,600);
		win.moveTo(200,200);
		win.focus();
       return ;
    }
     //   alert('test');    
	try{
		win= window.open("../../../../org/hrms/payroll/jsp/exist_loan.jsp","Existing Loan Details","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
		win.moveTo(250,250); 
		win.focus();
	}catch(H)
	{
		//alert(H);
	}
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


function existingloan()
{
	 xhttp = getTransport();
	    if (xhttp == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
	   
	  var  empn=document.Loan_cutoffdate_details_Frm.txtEmployeeid.value;
	  //alert(empn);
	   var codddd= document.getElementById("cmbedesc").value;
	   if (empn == "") {
		   alert("Enter Employee ID.");
		   return false;
	   } else if (codddd == "") {
		   alert("Choose Loan Type.");
		   return false;
	   } else {
	    var ulhh="../../../../Loan_Cut_offDate_Details_serv?command=existingloan&txtEmployeeid="+empn+"&codddd="+codddd;
	   //  alert("add url is"+ulhh);
	    
	    var existloan=document.getElementById("existloan");
	    existloan.innerHTML='';
	    xhttp.open("GET", ulhh, true);
	    xhttp.onreadystatechange = function()
	    {
	        if(xhttp.readyState==4)
	        {
	          if(xhttp.status==200)
	          {
	               //stopwaiting(document.HRM_EmpSearch);
	        	  var option="";
	               option=document.createElement("OPTION");
	               option.text="--Select Loan Description--";
	               option.value="0";
	               try
	               {
	            	   existloan.add(option);
	               }
	               catch(errorObject)
	               {
	            	   existloan.add(option,null);
	               }
	               var ressee=xhttp.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=ressee.getElementsByTagName("flag")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                    clear1();
	                    alert("Sorry! Employee ID Not Found");
	                   
	                }
	                else if(flag=="success")
	                {
	                    //alert("success");
	                	 var value=ressee.getElementsByTagName("loan_code").length;
	                	// alert("value iss"+value);
	                      for(var i=0;i<value;i++)
	                       {
	                         // alert("looping");
	                           var id=ressee.getElementsByTagName("loan_code")[i].firstChild.nodeValue;
	                           var name=ressee.getElementsByTagName("LOAN_DESC")[i].firstChild.nodeValue;
	                            option=document.createElement("OPTION");
	                             option.text=name;
	                             option.value=id;
	                          
	                             try
	                             {
	                            	 existloan.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 existloan.add(option,null);
	                             }
	                       }
	                     
	                }
	          }
	        }
	       
	    };
	    xhttp.send(null);
	    }
	
}

function loadvalues()
{



var  empn=document.Loan_cutoffdate_details_Frm.txtEmployeeid.value;

 var covalue= document.getElementById("existloan").value;
 if (empn == "") {
	   alert("Enter Employee ID.");
	   return false;
 } else if (covalue == "") {
	   alert("Choose Loan Type.");
	   return false;
 } else {
	 try
	 {
	 	document.getElementById("colect").style.display='block';
	 }
	 catch(E)
	 {
	 	//alert(E);
	 	}
	
	var xmlobj = getTransport();
	    if (xmlobj == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
	    var newurl="../../../../Loan_Cut_offDate_Details_serv?command=Get&empId="+empn+"&loan_type_id="+covalue;
	   
	     xmlobj.open("GET", newurl, true);
	     xmlobj.onreadystatechange = function()
	    {
	        if(xmlobj.readyState==4)
	        {
	          if(xmlobj.status==200)
	          {
	               //stopwaiting(document.HRM_EmpSearch);
	               var revalue=xmlobj.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=revalue.getElementsByTagName("flag")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                    clear1();
	                    alert("Sorry! Employee ID Not Found");
	                   
	                }
	                else if(flag=="success")
	                {
	                    //alert("success");
	                	
	                    
	                   
	                   
	                    
	                   try
	                   {
	                    document.Loan_cutoffdate_details_Frm.cod_1.value=revalue.getElementsByTagName("cut_off")[0].firstChild.nodeValue;
	                   
	                    var  nm=revalue.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
	                    
	                    if(nm=="null")
	                    {
	                    	document.getElementById('divnew').style.display='none';
	                    }else
	                    {
	                    	document.getElementById('divnew').style.display='block';
	                    }
	                 
	                    document.Loan_cutoffdate_details_Frm.refno_1.value=revalue.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
	                  
	                    document.Loan_cutoffdate_details_Frm.refdate_1.value=revalue.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
	                 // alert(revalue.getElementsByTagName("LOAN_AMOUNT")[0].firstChild.nodeValue);
	                  try
	                  {
	                	  
	                
	                    document.Loan_cutoffdate_details_Frm.loan_amount_1.value=revalue.getElementsByTagName("LOAN_AMOUNT")[0].firstChild.nodeValue;
	                    
	                  }catch(dd)
	                  {
	                	  //dd error
	                  }
	                   // document.getElementById("cmbLoantypecode").value="";
	                  //  document.getElementById("cmbLoantypedesc").value="";
	                   
	                    document.Loan_cutoffdate_details_Frm.txtInsamount1_1.value=revalue.getElementsByTagName("RECOVD_INST1_AMOUNT")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.value=revalue.getElementsByTagName("RECOVD_INST1_PERIOD_MTHS")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtInsamount2_1.value=revalue.getElementsByTagName("RECOVD_INST2_AMOUNT")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.value=revalue.getElementsByTagName("RECOVD_INST2_PERIOD_MTHS")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtInsamount3_1.value=revalue.getElementsByTagName("RECOVD_INST3_AMOUNT")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.value=revalue.getElementsByTagName("RECOVD_INST3_PERIOD_MTHS")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.value=revalue.getElementsByTagName("RECOVERY_STARTING_YEAR")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.recovery_start_month_1.value=revalue.getElementsByTagName("RECOVERY_STARTING_MONTH")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.value=revalue.getElementsByTagName("LAST_RECOVERED_INST_NO")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.value=revalue.getElementsByTagName("LAST_RECOVERED_YEAR")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.recovery_last_month_1.value=revalue.getElementsByTagName("LAST_RECOVERED_MONTH")[0].firstChild.nodeValue;
	                    
	                    document.Loan_cutoffdate_details_Frm.tot_no_instal_1.value=revalue.getElementsByTagName("TOTAL_INSTALMENTS")[0].firstChild.nodeValue;
	                    document.Loan_cutoffdate_details_Frm.bal_recov_1.value=revalue.getElementsByTagName("BAL_AMT_TOBE_RECOVERED")[0].firstChild.nodeValue;
	                   var tem= revalue.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	                   if(tem=="null")
	                	   {
	                	   document.Loan_cutoffdate_details_Frm.remark_1.value="";
	                	   }
	                   else
	                	   {
	                	   document.Loan_cutoffdate_details_Frm.remark_1.value=tem;
	                	   }
	                   
	                    var process=revalue.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	                   
	                    caltotl1_1();
	                    caltotl2_1();
	                    caltotl3_1();
	                    if(process=="FR")
	                    	{
	                    	
	                    	document.Loan_cutoffdate_details_Frm.txtInsamount1_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.cod_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.refno_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.refdate_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.loan_amount_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtInsamount2_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtInsamount3_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.recovery_start_month_1.disabled=true;
	                    	document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.recovery_last_month_1.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.tot_no_instal_1.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.bal_recov_1.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.remark_1.disabled=true; 
	                    	 document.Loan_cutoffdate_details_Frm.validate.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.dete.disabled=true;
	                    	 document.Loan_cutoffdate_details_Frm.update.disabled=true;
	                    	}else
	                    		{
	                    		document.Loan_cutoffdate_details_Frm.txtInsamount1_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.cod_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.refno_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.refdate_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.loan_amount_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtInsamount2_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtInsamount3_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.recovery_start_month_1.disabled=false;
		                    	document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.recovery_last_month_1.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.tot_no_instal_1.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.bal_recov_1.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.remark_1.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.validate.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.dete.disabled=false;
		                    	 document.Loan_cutoffdate_details_Frm.update.disabled=false;
	                    		}
	                 
	                  //  BAL_AMT_TOBE_RECOVERED
	                  //  PROCESS_FLOW_ID
	                   // REMARKS
	                   }
	                   catch(Er)
	                   {
	                	   //alert(Er);
	                   }
	                }
	          }
	        }
	       
	    };
	    xmlobj.send(null);
 
 }
//callServer('loadrcp',null)

}
var empn=0;
function met()
{
	
	//existingloan();
    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    	alert("Enter Employee ID!");
    	return false;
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
                    //alert("success");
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
function checkforValidId()
{
	var empId=document.Loan_cutoffdate_details_Frm.txtEmployeeid.value;
	//alert(empId);
	url="../../../../Loan_Cut_offDate_Details_serv?command=checkOffice&empId="+empId;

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
    	                	document.Loan_cutoffdate_details_Frm.txtEmployeeid.value="";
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
	 try{
    document.Loan_cutoffdate_details_Frm.txtEmployeeid.value="";
    document.Loan_cutoffdate_details_Frm.emp_name.value="";
    document.Loan_cutoffdate_details_Frm.desg_name.value="";
    document.Loan_cutoffdate_details_Frm.cod.value="";
    document.Loan_cutoffdate_details_Frm.refno.value="";
    document.Loan_cutoffdate_details_Frm.refdate.value="";
    document.Loan_cutoffdate_details_Frm.loan_amount.value="";
    document.getElementById("cmbLoantypecode").value="";
    document.getElementById("cmbLoantypedesc").value="";

    document.Loan_cutoffdate_details_Frm.txtInsamount1.value="";
    document.Loan_cutoffdate_details_Frm.txtMonthsperiod1.value="";
    document.Loan_cutoffdate_details_Frm.txtInsamount2.value="";
    document.Loan_cutoffdate_details_Frm.txtMonthsperiod2.value="";
    document.Loan_cutoffdate_details_Frm.txtInsamount3.value="";
    document.Loan_cutoffdate_details_Frm.txtMonthsperiod3.value="";
    document.Loan_cutoffdate_details_Frm.txtRecovery_year.value="";
    document.Loan_cutoffdate_details_Frm.recovery_start_month.value=0;
    document.Loan_cutoffdate_details_Frm.txtInstalmentno.value="";
    document.Loan_cutoffdate_details_Frm.txtInstalmentyear.value="";
    document.Loan_cutoffdate_details_Frm.recovery_last_month.value=0;
    document.Loan_cutoffdate_details_Frm.subtotal1.value="";
    document.Loan_cutoffdate_details_Frm.subtotal2.value="";
    document.Loan_cutoffdate_details_Frm.subtotal3.value="";
    document.Loan_cutoffdate_details_Frm.totally.value="";
    
    document.Loan_cutoffdate_details_Frm.tot_no_instal.value="";
    document.Loan_cutoffdate_details_Frm.bal_recov.value="";
    document.Loan_cutoffdate_details_Frm.cmbLoantypecode.value="";

    document.Loan_cutoffdate_details_Frm.txtEmployeeid.disabled=false;
    document.getElementById("cmbLoantypecode").disabled=false;

    document.Loan_cutoffdate_details_Frm.cmbedesc.value="";
    document.Loan_cutoffdate_details_Frm.existloan.value="";
    
	document.Loan_cutoffdate_details_Frm.CmdAdd.disabled=false;
    
    
    document.Loan_cutoffdate_details_Frm.txtInsamount1_1.value="";
	document.Loan_cutoffdate_details_Frm.cod_1.value="";
	document.Loan_cutoffdate_details_Frm.refno_1.value="";
	document.Loan_cutoffdate_details_Frm.refdate_1.value="";
	document.Loan_cutoffdate_details_Frm.loan_amount_1.value="";
	document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.value="";
	document.Loan_cutoffdate_details_Frm.txtInsamount2_1.value="";
	document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.value="";
	document.Loan_cutoffdate_details_Frm.txtInsamount3_1.value="";
	document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.value="";
	document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.value="";
	document.Loan_cutoffdate_details_Frm.recovery_start_month_1.value="";
	document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.value="";
	 document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.value="";
	 document.Loan_cutoffdate_details_Frm.recovery_last_month_1.value="";
	 document.Loan_cutoffdate_details_Frm.tot_no_instal_1.value="";
	 document.Loan_cutoffdate_details_Frm.bal_recov_1.value="";
	 document.Loan_cutoffdate_details_Frm.remark_1.value="";
	 
	 
    document.Loan_cutoffdate_details_Frm.txtInsamount1_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.cod_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.refno_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.refdate_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.loan_amount_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtInsamount2_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtInsamount3_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.recovery_start_month_1.disabled=false;
	document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.disabled=false;
	 document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.disabled=false;
	 document.Loan_cutoffdate_details_Frm.recovery_last_month_1.disabled=false;
	 document.Loan_cutoffdate_details_Frm.tot_no_instal_1.disabled=false;
	 document.Loan_cutoffdate_details_Frm.bal_recov_1.disabled=false;
	 document.Loan_cutoffdate_details_Frm.remark_1.disabled=false;
	 document.Loan_cutoffdate_details_Frm.validate.disabled=false;
	 document.Loan_cutoffdate_details_Frm.dete.disabled=false;
	 document.Loan_cutoffdate_details_Frm.update.disabled=false;

	document.Loan_cutoffdate_details_Frm.recovery_start_month_1.value=0;
	document.Loan_cutoffdate_details_Frm.recovery_last_month_1.value=0;
   //document.Loan_cutoffdate_details_Frm.update.disabled=true;
  // document.Loan_cutoffdate_details_Frm.dete.disabled=true;
  // document.Loan_cutoffdate_details_Frm.validate.disabled=true;
   
   //document.getElementById('comboselect').style.display='block';
  
   document.Loan_cutoffdate_details_Frm.subtotal1_1.value="";
   document.Loan_cutoffdate_details_Frm.subtotal2_1.value="";
   document.Loan_cutoffdate_details_Frm.subtotal3_1.value="";
   document.Loan_cutoffdate_details_Frm.totally_1.value="";
   
 }catch(Err)
 {
	 //alert(Err);
 }
 }
 
 
 function checkamt()
 {
	 try
	 {
	 if(visibility==true)
		 {
		
		 var input1=parseInt(document.Loan_cutoffdate_details_Frm.loan_amount.value);
		
	 var tot=parseInt(document.Loan_cutoffdate_details_Frm.totally.value);
	
	 var baltobe=parseInt(document.Loan_cutoffdate_details_Frm.bal_recov.value);
	 
	 var to=parseInt(tot)+parseInt(baltobe);
	 
	 if(parseInt(to)!=parseInt(input1))
		 {
		 alert("Balance Amount To Be Recoverd is Not Matched With Loan Sanctioned!  ");
		 document.Loan_cutoffdate_details_Frm.bal_recov.value="";
		 }
		 }
	 }
	 catch(err)
	 {
		 alert(err);
	 }
 }
 function Exit()
 {
    self.close();
 }
 function checkNull()
{
//alert("inside");
     if( document.Loan_cutoffdate_details_Frm.cod.value=="")
    {
        alert("Enter the Cut off Date");      
        return false;
    }
     if(document.Loan_cutoffdate_details_Frm.tot_no_instal.value=="")
     {
         alert("Enter the Total No of Instalments");
         return false;
     } 
     if(document.Loan_cutoffdate_details_Frm.cmbLoantypecode.selectedIndex==0)
     {
         alert("Select the Loan Type Code");
         return false;
     }    
     
     if(visibility==true)
    	 {
     if( document.Loan_cutoffdate_details_Frm.refno.value=="")
     {
         alert("Enter the Sanction Proceeding No  ");
         return false;
     }
     if( document.Loan_cutoffdate_details_Frm.refdate.value=="")
     {
         alert("Enter the Sanction Proceeding Date");      
         return false;
     }
     if(document.Loan_cutoffdate_details_Frm.loan_amount.value=="")
     {
         alert("Enter the Loan Sanctioned Amount");
         return false;
     }
    	 }
     
     
     if(document.Loan_cutoffdate_details_Frm.txtInsamount1.value=="")
     {
         alert("Enter the First Instalment Amount");
         return false;
     }  
     if(document.Loan_cutoffdate_details_Frm.txtMonthsperiod1.value=="")
     {
         alert("Enter the Period in Months1");
         return false;
     }  
     
     
     
     if(document.Loan_cutoffdate_details_Frm.txtRecovery_year.value=="")
     {
         alert("Enter the Recovery starting year");
         return false;
     } 
     if(document.Loan_cutoffdate_details_Frm.recovery_start_month.selectedIndex==0)
     {
         alert("Select the Recovery Starting Month");
         return false;
     }
     if(document.Loan_cutoffdate_details_Frm.bal_recov.value=="")
     {
         alert("Enter Balance Amount To Be Recovered");
         return false;
     }
     if(document.Loan_cutoffdate_details_Frm.txtInstalmentno.value=="")
     {
         alert("Enter the Last Instalment No");
         return false;
     } 
     if(document.Loan_cutoffdate_details_Frm.txtInstalmentyear.value=="")
     {
         alert("Enter the Last Instalment Year");
         return false;
     } 
     if(document.Loan_cutoffdate_details_Frm.recovery_last_month.selectedIndex==0)
     {
         alert("Select the Last Recovered Month");
         return false;
     }
    
   
     return true;

}

 
 function checkNull_1()
 {
 //alert("inside");
      if( document.Loan_cutoffdate_details_Frm.cod_1.value=="")
     {
         alert("Enter the Cut off Date");      
         return false;
     }
     // if(document.Loan_cutoffdate_details_Frm.cmbLoantypecode.selectedIndex==0)
      //{
         // alert("Select the Loan Type Code");
        //  return false;
    //  }    
      /*if( document.Loan_cutoffdate_details_Frm.refno.value=="")
      {
          alert("Enter the Reference Document No ");
          return false;
      }
      if( document.Loan_cutoffdate_details_Frm.refdate.value=="")
      {
          alert("Enter the Reference Document date");      
          return false;
      }
      if(document.Loan_cutoffdate_details_Frm.loan_amount.value=="")
      {
          alert("Enter the Loan Amount");
          return false;
      }*/
      if(document.Loan_cutoffdate_details_Frm.txtInsamount1_1.value=="")
      {
          alert("Enter the First Instalment Amount");
          return false;
      }  
      if(document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.value=="")
      {
          alert("Enter the Period in Months1");
          return false;
      }  
     
      
      if(document.Loan_cutoffdate_details_Frm.tot_no_instal_1.value=="")
      {
          alert("Enter the Total No of Instalments");
          return false;
      } 
      
      if(document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.value=="")
      {
          alert("Enter the Recovery starting year");
          return false;
      } 
      if(document.Loan_cutoffdate_details_Frm.recovery_start_month_1.selectedIndex==0)
      {
          alert("Select the Recovery Starting Month");
          return false;
      }
      if(document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.value=="")
      {
          alert("Enter the Last Instalment No");
          return false;
      } 
      if(document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.value=="")
      {
          alert("Enter the Last Instalment Year");
          return false;
      } 
      if(document.Loan_cutoffdate_details_Frm.recovery_start_month_1.selectedIndex==0)
      {
          alert("Select the Last Recovered Month");
          return false;
      }
      
      return true;

 }
 
 function existing()
 {
	 var loantype=document.getElementById("existloan").value;
	 
 }
 function callServer(command,param)
 {
	// alert(command);
	 try
	 {
	   var empId=document.Loan_cutoffdate_details_Frm.txtEmployeeid.value;
	   var txtOffId=document.Loan_cutoffdate_details_Frm.txtOffId.value;
	   var cod=document.Loan_cutoffdate_details_Frm.cod.value;
       var cmbLoantypecode=document.Loan_cutoffdate_details_Frm.cmbLoantypecode.value;
      
       var cmbLoantypedesc=document.Loan_cutoffdate_details_Frm.cmbLoantypedesc.value;
     
       var refno=document.Loan_cutoffdate_details_Frm.refno.value;  
      
       var refdate=document.Loan_cutoffdate_details_Frm.refdate.value;
      if(visibility==true)
    	  {
    	  var loan_amount=document.Loan_cutoffdate_details_Frm.loan_amount.value;
    	  }else
    		  {
    		  var loan_amount=0;
    		  }
      
      
      
       var txtInsamount1=document.Loan_cutoffdate_details_Frm.txtInsamount1.value;
       var txtMonthsperiod1=document.Loan_cutoffdate_details_Frm.txtMonthsperiod1.value;
       var txtInsamount2=document.Loan_cutoffdate_details_Frm.txtInsamount2.value;
       var txtMonthsperiod2=document.Loan_cutoffdate_details_Frm.txtMonthsperiod2.value;
       var txtInsamount3=document.Loan_cutoffdate_details_Frm.txtInsamount3.value;
       var txtMonthsperiod3=document.Loan_cutoffdate_details_Frm.txtMonthsperiod3.value;
       var txtRecovery_year=document.Loan_cutoffdate_details_Frm.txtRecovery_year.value;
       var recovery_start_month=document.Loan_cutoffdate_details_Frm.recovery_start_month.value;
       
       var txtInstalmentno=document.Loan_cutoffdate_details_Frm.txtInstalmentno.value;
       var txtInstalmentyear=document.Loan_cutoffdate_details_Frm.txtInstalmentyear.value;
       var recovery_last_month=document.Loan_cutoffdate_details_Frm.recovery_last_month.value;
       var bal_recov=document.Loan_cutoffdate_details_Frm.bal_recov.value;
       var remark=document.Loan_cutoffdate_details_Frm.remark.value;
       if(remark=="")
    	   remark="";
       var tot_no_instal=document.Loan_cutoffdate_details_Frm.tot_no_instal.value;
       
       
       var cod_1=document.Loan_cutoffdate_details_Frm.cod_1.value;
      // var cmbLoantypecode=document.Loan_cutoffdate_details_Frm.cmbLoantypecode.value;
       
       var cmbLoantypedesc=document.Loan_cutoffdate_details_Frm.existloan.value;
       
       var refno_1=document.Loan_cutoffdate_details_Frm.refno_1.value;  
       var refdate_1=document.Loan_cutoffdate_details_Frm.refdate_1.value;
       var loan_amount_1=document.Loan_cutoffdate_details_Frm.loan_amount_1.value;
       
       var txtInsamount1_1=document.Loan_cutoffdate_details_Frm.txtInsamount1_1.value;
       var txtMonthsperiod1_1=document.Loan_cutoffdate_details_Frm.txtMonthsperiod1_1.value;
       var txtInsamount2_1=document.Loan_cutoffdate_details_Frm.txtInsamount2_1.value;
       var txtMonthsperiod2_1=document.Loan_cutoffdate_details_Frm.txtMonthsperiod2_1.value;
       var txtInsamount3_1=document.Loan_cutoffdate_details_Frm.txtInsamount3_1.value;
       var txtMonthsperiod3_1=document.Loan_cutoffdate_details_Frm.txtMonthsperiod3_1.value;
       var txtRecovery_year_1=document.Loan_cutoffdate_details_Frm.txtRecovery_year_1.value;
       var recovery_start_month_1=document.Loan_cutoffdate_details_Frm.recovery_start_month_1.value;
       
       var txtInstalmentno_1=document.Loan_cutoffdate_details_Frm.txtInstalmentno_1.value;
       var txtInstalmentyear_1=document.Loan_cutoffdate_details_Frm.txtInstalmentyear_1.value;
       var recovery_last_month_1=document.Loan_cutoffdate_details_Frm.recovery_last_month_1.value;
       var bal_recov_1=document.Loan_cutoffdate_details_Frm.bal_recov_1.value;
       var remark_1=document.Loan_cutoffdate_details_Frm.remark_1.value;
       var tot_no_instal_1=document.Loan_cutoffdate_details_Frm.tot_no_instal_1.value;
	 }
	 catch(ecc)
	 {
		 //alert(ecc);
	 }
       
        var url="";
        
       
         if(command=="Add")
     {
    	   var flag=checkNull();
                    if(flag==true)           	
                    {
                    	
           url="../../../../Loan_Cut_offDate_Details_serv?command=Add&txtOffId="+txtOffId +"&empId=" + empId+"&cod=" + cod+"&cmbLoantypecode=" + cmbLoantypecode+"&refno="+refno
                    +"&refdate="+refdate+"&loan_amount="+loan_amount+"&txtInsamount1="+txtInsamount1+"&txtMonthsperiod1="+txtMonthsperiod1+"&txtInsamount2="+txtInsamount2+"&txtMonthsperiod2="+txtMonthsperiod2
                    +"&txtInsamount3="+txtInsamount3+"&txtMonthsperiod3="+txtMonthsperiod3+"&txtRecovery_year="+txtRecovery_year+"&recovery_start_month="+recovery_start_month
                    +"&txtInstalmentno="+txtInstalmentno+"&txtInstalmentyear="+txtInstalmentyear+"&recovery_last_month="+recovery_last_month+"&cmbLoantypedesc="+cmbLoantypedesc+"&remark="+remark+"&bal_recov="+bal_recov+"&tot_no_instal="+tot_no_instal;
                    var req=getTransport();
                   //alert(url);
                    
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
                    var flag=checkNull_1();
                    if(flag==true)                   	
                    {
                    	
            url="../../../../Loan_Cut_offDate_Details_serv?command=Update&txtOffId="+txtOffId +"&empId=" + empId+"&cod=" + cod_1+"&refno="+refno_1
                        +"&refdate="+refdate_1+"&loan_amount="+loan_amount_1+"&txtInsamount1="+txtInsamount1_1+"&txtMonthsperiod1="+txtMonthsperiod1_1+"&txtInsamount2="+txtInsamount2_1+"&txtMonthsperiod2="+txtMonthsperiod2_1
                        +"&txtInsamount3="+txtInsamount3_1+"&txtMonthsperiod3="+txtMonthsperiod3_1+"&txtRecovery_year="+txtRecovery_year_1+"&recovery_start_month="+recovery_start_month_1
                        +"&txtInstalmentno="+txtInstalmentno_1+"&txtInstalmentyear="+txtInstalmentyear_1+"&recovery_last_month="+recovery_last_month_1+"&cmbLoantypedesc="+cmbLoantypedesc+"&remark="+remark_1+"&bal_recov="+bal_recov_1+"&tot_no_instal="+tot_no_instal_1;
                    	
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
        	
        	var type=document.Loan_cutoffdate_details_Frm.existloan.value;
        	
        	url="../../../../Loan_Cut_offDate_Details_serv?command=Delete" ;
      		url=url+"&empId=" + empId+"&cmbLoantypecode=" +type;
      		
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
        	var type=document.Loan_cutoffdate_details_Frm.existloan.value;
        	url="../../../../Loan_Cut_offDate_Details_serv?command=Validate" ;
      		url=url+"&empId=" + empId+"&cmbLoantypecode=" + type;
                   var req=getTransport();
                    req.open("GET",url,true); 
                    //alert("valate");
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }
        else if (command == "loadrcp") 
        {
     	  
     	  rcptype=document.Loan_cutoffdate_details_Frm.cmbLoantypecode.value;
     	  
     	  req=getTransport();
     	   url="../../../../Loan_Cut_offDate_Details_serv?command=loadrcp&rcptype="+rcptype+"&empno="+empId;
     	
     	  req.open("GET",url,true); 
          //alert("valate");
          req.onreadystatechange=function()
          {
             processResponse(req);
          }   
          req.send(null);
     	       
        } 
         
        else if (command == "loantype") 
        {
        	var empid=document.Loan_cutoffdate_details_Frm.txtEmployeeid.value;
        	if(empid=="")
        		{
        		alert("Enter Employee ID.");
        		document.Loan_cutoffdate_details_Frm.cmbLoantypedesc.value="";
        		return false;
        		}
     	      etype=document.Loan_cutoffdate_details_Frm.cmbLoantypedesc.value;
     	      httpp=getTransport();
     //  alert("loantype is "+etype);
     	   url="";
     	   url="../../../../Loan_Cut_offDate_Details_serv?command=loantype&etype="+etype;
     	
     	  // alert("url is"+url);
     	   httpp.open("GET", url, true);
     	   httpp.onreadystatechange =function()
             {
     		   stateChanged5();
             };   
     		   
     	   httpp.send(null);
     	       
        } 
         
        
}  
 
 function stateChanged5()
 {
	    //alert("stateChanged5");

	    if (httpp.readyState == 4) 
	    {
	        if (httpp.status == 200)
	        {
	           
	             //var i=0;
	           try
	           {
	            var Loantypecode=document.getElementById("cmbLoantypecode");
	            Loantypecode.innerHTML='';
	            var responsee="";
	           // alert(httpp.responseText);
	           var  res = httpp.responseXML.getElementsByTagName("response")[0];
	           
	           //alert("response "+res);
	          
               var option="";
               option=document.createElement("OPTION");
               option.text="--Select Loan Type--";
               option.value="0";
               try
               {
            	   Loantypecode.add(option);
               }
               catch(errorObject)
               {
            	   Loantypecode.add(option,null);
               }
	            var fla1 = res.getElementsByTagName("status")[0].firstChild.nodeValue;
	            var bank_id = res.getElementsByTagName("PAY_ELEMENT_ID").length;
	         if (fla1 == 'success') 
	                {	                	
	                  //  alert("success under");
	                    var value=res.getElementsByTagName("count").length;
	                      for(var i=0;i<value;i++)
	                       {
	                        //  alert("looping");
	                           var id=res.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
	                           var name=res.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
	                            option=document.createElement("OPTION");
	                             option.text=name;
	                             option.value=id;
	                          
	                             try
	                             {
	                            	 Loantypecode.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 Loantypecode.add(option,null);
	                             }
	                       }
	                //  alert("df"+cmb2);
	                      //document.FrmAcheadcode.element_sub_type.value =cmb2;
	                      //callServer('loadtype1');
	                     // cmb3=myCars[0];
	              		//document.FrmAcheadcode.element_sub_type.value = myCars[0];

	                } 
	                else
	                {
	                	//alert("flag failure");
	                }

	        }catch(E)
	        {
	        	//alert(E);
	        }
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
var visibility=false;
 function updateResponse(response)
 {
	 
 	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 	
 	if(res=="success")
 	{
  //alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
 		{
 				
 			alert("Record Added Successfully");	
 			clearAll();
 			//callServer('Get','null');
 		}
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update")
 		{
 			//alert("del");
 			alert("Record Updated Successfully");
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
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Delete")
 		{
 			//alert("del");
 			alert("Record Deleted Successfully");
 			clearAll();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="loadrcp")
 		{
 			if(response.getElementsByTagName("status")[0].firstChild.nodeValue=='show')
 			{
 				visibility=true;
 				 document.getElementById('comboselect').style.display='block';
 			}
 			else
 			{
 				visibility=false;
 				 document.getElementById('comboselect').style.display='none';
 			}
 			
 			//my change 
 			//viewDetails();
 		}
 		else
 		{
 		
 		//alert("Record Deleted Successfully");
 		clearAll();
 		//callServer('Get','null');
 		}
 	}
 	else if(res=="alreadyavail")
 		{
 		alert("Already Loan Sanction Details Inserted");
 		clearAll();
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
	
	 var empId=document.Loan_cutoffdate_details_Frm.txtEmployeeid.value;
	 if(empId=="")
	 {
		 alert("Enter the Employee ID");
		 return false;
	 }
	 var cmbLoantypecode=document.getElementById("cmbLoantypecode").value;
	 url="../../../../Loan_Cut_offDate_Details_serv?command=Get&empId="+empId+"&cmbLoantypecode="+cmbLoantypecode ;
  //alert("url="+url);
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
	 		try 
			{
          
			//var OFFICE_ID = response.getElementsByTagName("OFFICE_ID")[0].firstChild.nodeValue;
			var CUTOFF_DATE = response.getElementsByTagName("CUTOFF_DATE")[0].firstChild.nodeValue;
			var DEDUCTION_CODE = response.getElementsByTagName("DEDUCTION_CODE")[0].firstChild.nodeValue;
	var SANC_PROC_NO = response.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
    var SANC_PROC_DATE = response.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
	var LOAN_AMOUNT = response.getElementsByTagName("LOAN_AMOUNT")[0].firstChild.nodeValue;
	var LOAN_CODE = response.getElementsByTagName("LOAN_CODE")[0].firstChild.nodeValue;
	
	 		var INSTALMENT1_AMOUNT=response.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT1_PERIOD_IN_MTHS=response.getElementsByTagName("INSTALMENT1_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
	 		var INSTALMENT2_AMOUNT=response.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT2_PEROD_IN_MTHS=response.getElementsByTagName("INSTALMENT2_PEROD_IN_MTHS")[0].firstChild.nodeValue;
	 		var INSTALMENT3_AMOUNT=response.getElementsByTagName("INSTALMENT3_AMOUNT")[0].firstChild.nodeValue;
	 		var INSTALMENT3_PERIOD_IN_MTHS=response.getElementsByTagName("INSTALMENT3_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
	 		var RECOVERY_STARTING_YEAR=response.getElementsByTagName("RECOVERY_STARTING_YEAR")[0].firstChild.nodeValue;
	 		var RECOVERY_STARTING_MONTH=response.getElementsByTagName("RECOVERY_STARTING_MONTH")[0].firstChild.nodeValue;
	 		var LAST_RECOVERED_INST_NO=response.getElementsByTagName("LAST_RECOVERED_INST_NO")[0].firstChild.nodeValue;
	 		var LAST_RECOVERED_YEAR=response.getElementsByTagName("LAST_RECOVERED_YEAR")[0].firstChild.nodeValue;
	 		var LAST_RECOVERED_MONTH=response.getElementsByTagName("LAST_RECOVERED_MONTH")[0].firstChild.nodeValue;
	 		
	 	   var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 	   var EMPLOYEE_ID = response.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;

         
	 	  
	 	   document.Loan_cutoffdate_details_Frm.cod.value=CUTOFF_DATE;
	 	   document.Loan_cutoffdate_details_Frm.cmbLoantypecode.value=DEDUCTION_CODE;
	 	   document.Loan_cutoffdate_details_Frm.refno.value=SANC_PROC_NO;
	 	   document.Loan_cutoffdate_details_Frm.refdate.value=SANC_PROC_DATE;
	 	   document.Loan_cutoffdate_details_Frm.loan_amount.value=LOAN_AMOUNT;
	 	   document.Loan_cutoffdate_details_Frm.loan_amount.value=LOAN_CODE;
	 	   
	 	   document.Loan_cutoffdate_details_Frm.txtInsamount1.value=INSTALMENT1_AMOUNT;
	 	   document.Loan_cutoffdate_details_Frm.txtMonthsperiod1.value=INSTALMENT1_PERIOD_IN_MTHS;
	 	   document.Loan_cutoffdate_details_Frm.txtInsamount2.value=INSTALMENT2_AMOUNT;  
	 	   document.Loan_cutoffdate_details_Frm.txtMonthsperiod2.value=INSTALMENT2_PEROD_IN_MTHS;
	 	   document.Loan_cutoffdate_details_Frm.txtInsamount3.value=INSTALMENT3_AMOUNT;
	 	   document.Loan_cutoffdate_details_Frm.txtMonthsperiod3.value=INSTALMENT3_PERIOD_IN_MTHS;
	 	   document.Loan_cutoffdate_details_Frm.txtRecovery_year.value=RECOVERY_STARTING_YEAR;
	 	   document.Loan_cutoffdate_details_Frm.recovery_start_month.value=RECOVERY_STARTING_MONTH;
	 	   
	 	   document.Loan_cutoffdate_details_Frm.txtInstalmentno.value=LAST_RECOVERED_INST_NO; 	   
	 	   document.Loan_cutoffdate_details_Frm.txtInstalmentyear.value=LAST_RECOVERED_YEAR;
	 	   document.Loan_cutoffdate_details_Frm.recovery_last_month.value=LAST_RECOVERED_MONTH;
	 	   
	 	   document.Loan_cutoffdate_details_Frm.txtEmployeeid.value=EMPLOYEE_ID;
	 		
	 	  if(PROCESS_FLOW_ID=='FR')
	 	  {
	 		  alert("This Record has already Validated");
	 		   document.Loan_cutoffdate_details_Frm.CmdAdd.disabled=true;
		 	   document.Loan_cutoffdate_details_Frm.CmdUpdate.disabled=true;
		 	   document.Loan_cutoffdate_details_Frm.CmdDelete.disabled=true;
		 	   document.Loan_cutoffdate_details_Frm.validate.disabled=true;
		 	  
	 	  }
	 	  else
	 	  {
	 		document.Loan_cutoffdate_details_Frm.txtEmployeeid.disabled=true;
	 		document.Loan_cutoffdate_details_Frm.cmbLoantypecode.disabled=true;
	 		document.Loan_cutoffdate_details_Frm.CmdAdd.disabled=true;
	 	   document.Loan_cutoffdate_details_Frm.CmdUpdate.disabled=false;
	 	   document.Loan_cutoffdate_details_Frm.CmdDelete.disabled=false;
	 	  document.Loan_cutoffdate_details_Frm.validate.disabled=false;
	 	  }
	 		} catch (e) {
	 			//alert("catch");
	
		document.Loan_cutoffdate_details_Frm.cod.value="";
		document.Loan_cutoffdate_details_Frm.refno.value="";
		document.Loan_cutoffdate_details_Frm.refdate.value="";
		document.Loan_cutoffdate_details_Frm.loan_amount.value="";
	   //document.getElementById("cmbLoantypecode").value="";

		document.Loan_cutoffdate_details_Frm.txtInsamount1.value="";
		document.Loan_cutoffdate_details_Frm.txtMonthsperiod1.value="";
		document.Loan_cutoffdate_details_Frm.txtInsamount2.value="";
		document.Loan_cutoffdate_details_Frm.txtMonthsperiod2.value="";
		document.Loan_cutoffdate_details_Frm.txtInsamount3.value="";
		document.Loan_cutoffdate_details_Frm.txtMonthsperiod3.value="";
		document.Loan_cutoffdate_details_Frm.txtRecovery_year.value="";
		document.Loan_cutoffdate_details_Frm.recovery_start_month.value=0;
		document.Loan_cutoffdate_details_Frm.txtInstalmentno.value="";
		document.Loan_cutoffdate_details_Frm.txtInstalmentyear.value="";
		document.Loan_cutoffdate_details_Frm.recovery_last_month.value=0;

 		 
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
                 return false; 
         }
        

 }
 
 function getCurrentYear()
 {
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
	  
	  
	  