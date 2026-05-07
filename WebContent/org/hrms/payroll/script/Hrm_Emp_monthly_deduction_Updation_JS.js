var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var rentState=0;
var check_to_be=0;
var LOAN_ADVANCE_AMOUNT=0,TOTAL_NO_INSTALMENTS=0,AMT_RECOVD_UPTO_PRV_MONTH=0,AMT_TOBE_RECOVD_DUR_MONTH=0,AMT_RECOVD_DUR_MONTH=0;
var BAL_TO_BE_RECOVERED=0,CURRENT_INST_NO=0,ACC_HEAD_CODE=0,HBA_TYPE="nil";
var REG_SUBS_AMT=0,ARR_SUBS_AMT=0,ARR_SUBS_INST_NO=0,ARR_SUBS_TOT_INST=0,REFUND_AMOUNT=0,REFUND_INST_NO=0;	
var REFUND_TOT_INST=0,REL_YEAR=0,REL_MONTH=0,GPF_IMP_1PERC_DA=0,PLI_ACCT_NO="nil",LIC_POLICY_NO="nil",BRANCH="nil",REMARKS="nil";
var PAY_ELEMENT_CAPTION="nil",PAY_ELEMENT_CAPTION_SHORT="nil";
var EFFECTIVE_FROM_YEAR=0,EFFECTIVE_FROM_MONTH=0;
var BAL_INST_NO1=0;
var BAL_INST_REC_AMT1=0;
var BAL_INST_NO2=0;
var BAL_INST_REC_AMT2=0;
var pay_group="";
var pay_sub_value="";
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

/* Monthly Deduction Validation Using This Function */

/*   ****************START*************************** */

function btnsubmit()
{
	var val=CheckValid();
	if(val)
	{
		var OFFICE_ID=document.getElementById("txtOffId").value;
		var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
		var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
		var SALARY_YEAR=document.getElementById("syear").value;
		var SALARY_MONTH=document.getElementById("smonth").value;
		var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
		var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
		var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
		var url="../../../../Hrm_Emp_monthly_deduction_Validation?command=ValidateRecord&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
		   url=url+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID+"&OFFICE_ID="+OFFICE_ID;
		   url=url+"&PAY_BILL_SUBGROUP_ID="+PAY_BILL_SUBGROUP_ID;
		   var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	processResponse(req);
		    };
		    req.send(null); 
		
		
		
	}
}
function ListView()
{
	
	var OFFICE_ID=document.getElementById("txtOffId").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_Emp_monthly_deduction_Validation?command=View&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
	   url=url+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID+"&OFFICE_ID="+OFFICE_ID;
	   url=url+"&PAY_BILL_SUBGROUP_ID="+PAY_BILL_SUBGROUP_ID;
	   var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        LoadingData(req);
	    };
	    req.send(null); 
	
}

function LoadingData(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{	
			 var iframe=document.getElementById("show");
             iframe.style.display='inline';
             iframe.style.visibility='visible';
             iframe.focus();
     
            
            if(navigator.appName.indexOf('Microsoft')!=-1)
            iframe.innerHTML=req.responseText;
            else
            iframe.innerText=req.responseText;
            iframe.innerHTML=req.responseText;
		}
	}
}

function LoadDeductiondata(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{	
			 var iframe=document.getElementById("showdata");
             iframe.style.display='inline';
             iframe.style.visibility='visible';
             iframe.focus();
        
            if(navigator.appName.indexOf('Microsoft')!=-1)
            iframe.innerHTML=req.responseText;
            else
            iframe.innerText=req.responseText;
            iframe.innerHTML=req.responseText;
		}
	}
}


function CheckValid()
{
	if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		return false;
	}
 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Office Code ");
		return false;
	}
 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter Year ");
		return false;
	}
else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("Select Month ");
		return false;
	}
	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("select Paybill group id");
			return false;
		}

	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("Select Pay bill Group Id");
			return false;
		}
	 else if(document.getElementById("pay_process_id").value=="" || 	document.getElementById("pay_process_id").length==0){
			alert("Select Salary Process  Id");
			return false;
		}
	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
			alert("Select Sub Group Id");
			return false;
		}
	 else 
		 return true;
}

function ClearRecent()
{
	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pay_process_id").selectedIndex=0;
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	try
	{
	document.getElementById("show").innerHTML="";
	}
	catch(err)
	{
		document.getElementById("show").innerText="";
	}
}



function LoadDeduction()
{
	 var emp_id=document.getElementById("txtEmployeeid").value;
	 var salary_year=document.getElementById("salary_year").value;
	 var salary_month=document.getElementById("salary_month").value;
	 empnameshow();
	 var url="../../../../Hrm_Emp_monthly_deduction_Validation?command=Loadingdata&emp_id="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        LoadDeductiondata(req);
	    };
	    req.send(null);
	
}


function LoadData(emp_id,salary_year,salary_month)
{
	
	
	   
	     window.open("../../../../org/hrms/payroll/jsp/Hrm_Emp_deductionpopup.jsp?empId="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month); 
	  
}

/* ********************END********************** */


function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>=month-7;i--)
    {
    	if(i>=0)
    	{
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
    	}
       
    }
    
   
   
}



function empnameshow()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
   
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
                    
                  
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);
                 
                    
                   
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
   
function  ExistDetails()
{
	var OFFICE_ID=document.getElementById("txtOffId").value;
	var element=document.getElementById("deduc_ele").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	   var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=details&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
	   url=url+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&EMPLOYEE_ID="+EMPLOYEE_ID+"&PAY_ELEMENT_ID="+element;

	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
function getCaption(){
	var element=document.getElementById("deduc_ele").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=getcaption&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID;
	   url=url+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&PAY_ELEMENT_ID="+element+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID;
	  // alert(url);
	   var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}
function getpayelement(){
	
	
	var sub_type=document.getElementById("deduc_sub_type").value;
	var deduc_ele=document.getElementById("deduc_ele");
    var child=deduc_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	deduc_ele.removeChild(child[c]);
    }
    hide_details();
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=getpayelement&sub_type="+sub_type;
	
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		 }

function process_id(){
	
	 if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
	 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Office Code ");
			return false;
		}
		 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
				alert("select Paybill group id");
				return false;
			}
		 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
				alert("Enter Year ");
				return false;
			}
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
				alert("Select Month ");
				return false;
			}
		 else{
			 //alert("process_id");
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var pay_process_id=document.getElementById("pay_process_id");
    var child=pay_process_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_process_id.removeChild(child[c]);
    }
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	url=url+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id;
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
function getsubgroup(){
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}

function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="getsubgroup"){
		            	
	            	  loadsubgroup(baseresponse);
	              }
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 document.getElementById("deduc_ele").selectedIndex=0;
	            	    	 document.getElementById("com_dur_txt").value="";
	            	    	 hide_details();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="update")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");
	            
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 document.getElementById("deduc_ele").selectedIndex=0;
	            	    	
	            	    	 hide_details();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="delete")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record deleted Successfully");
	  
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 document.getElementById("deduc_ele").selectedIndex=0;
	            	    	 hide_details();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record validated Successfully");
	
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 document.getElementById("deduc_ele").selectedIndex=0;
	            	    	 hide_details();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	            //Monthly Deduction Validation Form Using This function
	              
	              else if(command=="ValidateRecord")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record validated Successfully");
	            	    	clearone();
	
	               	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              
	           
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	 
	            		  var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
	            		  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	            		  document.getElementById("emp_name").value=emp_name;
	                      pay_group=baseresponse.getElementsByTagName("Pay_Bill_Group_Id")[0].firstChild.nodeValue;
	                      pay_sub_value=baseresponse.getElementsByTagName("PAY_BILL_SUBGROUP_ID")[0].firstChild.nodeValue;
	                      //alert(pay_sub_value);
	                      document.getElementById("desg_name").value=DESIGNATION; 
	                      document.getElementById("pay_group_id").value=pay_group;
	                      process_id();
	                     // var child=pay_subgroup_id.childNodes;
	                      var status=baseresponse.getElementsByTagName("STATUS")[0].firstChild.nodeValue;
	            		  //met();
//	                      alert(status);
	                      if(status==1 || status=="1")
	                      {
	                      apprise('This Employee Already Relieved from Your Office , Do you Want to Include this Employee for Regular Bill Process?', {'verify':true}, function(r)
	          				    {
	          				    if(r)
	          				        {
	          				    	
	          				        }
	          				    else
	          				        {
	          				    	document.getElementById("pay_group_id").value="";
	      	            		    document.getElementById("pay_process_id").value="";
	      	            		  	document.getElementById("emp_name").value="";
	      		            		document.getElementById("desg_name").value="";
	      		            		document.getElementById("txtEmployeeid").value="";
	      		            		document.getElementById("deduc_ele").selectedIndex=0;
	      		            		document.getElementById("deduc_sub_type").selectedIndex=0;
	      		            		document.getElementById("pay_subgroup_id").selectedIndex=0;
	      	            		  clear_all();
	          				        }
	          				    });
	            	  }
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this paybill group");
	            			//document.getElementById("emp_name").value="";
	            		  document.getElementById("pay_group_id").value="";
	            		  document.getElementById("pay_process_id").value="";
	            		  	document.getElementById("emp_name").value="";
		            		document.getElementById("desg_name").value="";
		            		document.getElementById("txtEmployeeid").value="";
		            		document.getElementById("deduc_ele").selectedIndex=0;
		            		document.getElementById("deduc_sub_type").selectedIndex=0;
		            		document.getElementById("pay_subgroup_id").selectedIndex=0;
	            		  clear_all();
	            	  }
	            		if(document.getElementById("deduc_ele").selectedIndex!=null){
	            		document.getElementById("deduc_ele").selectedIndex=0;
	            		}
	            		document.getElementById("deduc_sub_type").selectedIndex=0;
	           
	            		clear_all();
	              }
	              else if(command=="details"){
	            	  loadDetails(baseresponse);
	              }
	              else if(command=="processid"){
	            	  loadProcess(baseresponse);
	              }
	              else if(command=="getpayelement"){
	            	  loadelement(baseresponse);
	              }
	              else if(command=="getcaption"){
	            	  loadcaption(baseresponse);
	              }
	              else if(command=="checkgradepay"){
	            	 
	            	  RentRecovery(baseresponse);
	              }
		}
	}
}
function RentRecovery(baseresponse){

	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

	if(flag=='success')
    {
		hide_details();
    }
	else{
		alert("GradePay less than 1900");
		document.getElementById("deduc_ele").selectedIndex=0;
	}
}
function  loadcaption(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		var PAY_ELEMENT_CAPTION=baseresponse.getElementsByTagName("caption")[0].firstChild.nodeValue;
		var PAY_ELEMENT_CAPTION_SHORT=baseresponse.getElementsByTagName("short_desc")[0].firstChild.nodeValue;
		var flow_id=baseresponse.getElementsByTagName("flow_id")[0].firstChild.nodeValue;
		document.getElementById("mis_caption").value=PAY_ELEMENT_CAPTION;
		document.getElementById("mis_des").value=PAY_ELEMENT_CAPTION_SHORT;
		document.getElementById("flow_id").value=flow_id;
	
    }
	else{
		
		document.getElementById("mis_caption").value="";
		document.getElementById("mis_des").value="";
		document.getElementById("flow_id").value="";
	
 
	}
}
function loadelement(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("deduc_ele");
         for(var i=0;i<count.length;i++)
         {
            var PAY_ELEMENT_ID=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
            var PAY_ELEMENT_NAME=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(PAY_ELEMENT_NAME);
            opt.setAttribute("value",PAY_ELEMENT_ID);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
     
    }
	document.getElementById("deduc_ele").selectedIndex=0;
    
	clear_all();
}
function loadProcess(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	if(baseresponse.getElementsByTagName("flag")[0]!=undefined){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	}
	if(flag=='success')
    {		
	
			var itemcombo=document.getElementById("pay_process_id");   
			var leng=baseresponse.getElementsByTagName("PAY_PROCESS_ID").length;
		
			for(i=0;i<leng;i++)
			{
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
           var pay_desc=PAY_PROCESS_ID+"-"+PAY_PROCESS_DESC;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(pay_desc);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  
			}
         //  document.getElementById("pay_process_id").value=PAY_PROCESS_ID;
           getsubgroup();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		getsubgroup();
	}
}
function loadsubgroup(baseresponse){
	//alert("Hello");
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	
	if(flag=='success')
    {
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("pay_subgroup_id");
         for(var i=0;i<count.length;i++)
         {
            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(sub_desc);
            opt.setAttribute("value",sub_id);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
     	
    }
	//alert(pay_sub_value);
	document.getElementById("pay_subgroup_id").value=pay_sub_value;
//	document.getElementById("emp_name").value="";
//	document.getElementById("desg_name").value="";
//	document.getElementById("txtEmployeeid").value="";
//	document.getElementById("deduc_ele").selectedIndex=0;
//	document.getElementById("deduc_sub_type").selectedIndex=0;
//	document.getElementById("pay_subgroup_id").selectedIndex=0;
//	clear_all();
}
function Cleargroups()
{
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("deduc_ele").selectedIndex=0;
	document.getElementById("deduc_sub_type").selectedIndex=0;
	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pay_process_id").selectedIndex=0;
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	clear_all();
	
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
      // alert('test11111');     
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}

function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
//    document.getElementById("emp_name").value=name;
//    document.getElementById("desg_name").value=designation;
    
    emp_check();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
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
    var urlhh="../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn;
    //alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
        	  //alert("hai");
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
           
                    
                   
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                 
                    //ExistDetails();
                   
                    
                    
                     
                
          }
        }
       
    }; var opt =document.createElement("option"); 
    var text=document.createTextNode(sub_desc);
    opt.setAttribute("value",sub_id);
    opt.appendChild(text);
    itemcombo.appendChild(opt);  
    xmlhttp.send(null);
    }
   
}
function emp_check(){
	var month=document.getElementById("smonth").value;
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
	}
	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id+"&pay_subgroup_id="+pay_subgroup_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}
//	}
}

function emp_check1(){
	var month=document.getElementById("smonth").value;
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
	}
	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=empcheck1&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id+"&pay_subgroup_id="+pay_subgroup_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}
//	}
}

function check(){
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
	}
	else
		servicepopupSR();
}
function   loadDetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		 LOAN_ADVANCE_AMOUNT=baseresponse.getElementsByTagName("LOAN_ADVANCE_AMOUNT")[0].firstChild.nodeValue;
		 TOTAL_NO_INSTALMENTS=baseresponse.getElementsByTagName("TOTAL_NO_INSTALMENTS")[0].firstChild.nodeValue;
		 AMT_RECOVD_UPTO_PRV_MONTH=baseresponse.getElementsByTagName("AMT_RECOVD_UPTO_PRV_MONTH")[0].firstChild.nodeValue;
		 AMT_TOBE_RECOVD_DUR_MONTH=baseresponse.getElementsByTagName("AMT_TOBE_RECOVD_DUR_MONTH")[0].firstChild.nodeValue;
		 AMT_RECOVD_DUR_MONTH=baseresponse.getElementsByTagName("AMT_RECOVD_DUR_MONTH")[0].firstChild.nodeValue;
		 BAL_TO_BE_RECOVERED=baseresponse.getElementsByTagName("BAL_TO_BE_RECOVERED")[0].firstChild.nodeValue;
		 CURRENT_INST_NO=baseresponse.getElementsByTagName("CURRENT_INST_NO")[0].firstChild.nodeValue;
		 HBA_TYPE=baseresponse.getElementsByTagName("HBA_TYPE")[0].firstChild.nodeValue;
		 ACC_HEAD_CODE=baseresponse.getElementsByTagName("ACC_HEAD_CODE")[0].firstChild.nodeValue;
		 REG_SUBS_AMT=baseresponse.getElementsByTagName("REG_SUBS_AMT")[0].firstChild.nodeValue;
		 ARR_SUBS_AMT=baseresponse.getElementsByTagName("ARR_SUBS_AMT")[0].firstChild.nodeValue;
		 ARR_SUBS_INST_NO=baseresponse.getElementsByTagName("ARR_SUBS_INST_NO")[0].firstChild.nodeValue;
		 ARR_SUBS_TOT_INST=baseresponse.getElementsByTagName("ARR_SUBS_TOT_INST")[0].firstChild.nodeValue;
		 REFUND_AMOUNT=baseresponse.getElementsByTagName("REFUND_AMOUNT")[0].firstChild.nodeValue;
		 REFUND_INST_NO=baseresponse.getElementsByTagName("REFUND_INST_NO")[0].firstChild.nodeValue;
		 REFUND_TOT_INST=baseresponse.getElementsByTagName("REFUND_TOT_INST")[0].firstChild.nodeValue;
		 GPF_IMP_1PERC_DA=baseresponse.getElementsByTagName("GPF_IMP_1PERC_DA")[0].firstChild.nodeValue;
		 REL_YEAR=baseresponse.getElementsByTagName("REL_YEAR")[0].firstChild.nodeValue;
		 REL_MONTH=baseresponse.getElementsByTagName("REL_MONTH")[0].firstChild.nodeValue;
		 PLI_ACCT_NO=baseresponse.getElementsByTagName("PLI_ACCT_NO")[0].firstChild.nodeValue;
		 LIC_POLICY_NO=baseresponse.getElementsByTagName("LIC_POLICY_NO")[0].firstChild.nodeValue;
		
		 INSTN_CATEGORY_CODE=baseresponse.getElementsByTagName("INSTN_CATEGORY_CODE")[0].firstChild.nodeValue;
		 INSTN_ID=baseresponse.getElementsByTagName("INSTN_ID")[0].firstChild.nodeValue;
		 INSTN_BRANCH_ID=baseresponse.getElementsByTagName("INSTN_BRANCH_ID")[0].firstChild.nodeValue;
		 INSTN_OLD_CODE=baseresponse.getElementsByTagName("INSTN_OLD_CODE")[0].firstChild.nodeValue;
		 INSTN_OLD_DESC=baseresponse.getElementsByTagName("INSTN_OLD_DESC")[0].firstChild.nodeValue;
		
		 PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
		if(baseresponse.getElementsByTagName("REMARKS")[0].firstChild!=null){
		 REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		 }
		 EFFECTIVE_FROM_YEAR=baseresponse.getElementsByTagName("EFFECTIVE_FROM_YEAR")[0].firstChild.nodeValue;
		 EFFECTIVE_FROM_MONTH=baseresponse.getElementsByTagName("EFFECTIVE_FROM_MONTH")[0].firstChild.nodeValue;
		 BAL_INST_NO1=baseresponse.getElementsByTagName("BAL_INST_NO1")[0].firstChild.nodeValue;
		 BAL_INST_REC_AMT1=baseresponse.getElementsByTagName("BAL_INST_REC_AMT1")[0].firstChild.nodeValue;
		 BAL_INST_NO2=baseresponse.getElementsByTagName("BAL_INST_NO2")[0].firstChild.nodeValue;
		 BAL_INST_NO2=baseresponse.getElementsByTagName("BAL_INST_NO2")[0].firstChild.nodeValue;
		 BAL_INST_REC_AMT2=baseresponse.getElementsByTagName("BAL_INST_REC_AMT2")[0].firstChild.nodeValue;
		 element=document.getElementById("deduc_ele").value;
		 document.getElementById("ins_dur_txt").value="";
		 document.getElementById("ins_dur_txt").style.display='none';
		 document.getElementById("com_dur_txt").style.display='none';
		 document.getElementById("hba_dur_txt").style.display='none';
		 document.getElementById("hba_int_dur_txt").style.display='none';
		 document.getElementById("fest_dur_txt").style.display='none';
		 document.getElementById("ins_dur_month").style.display='';
		 document.getElementById("com_dur_month").style.display='';
		 document.getElementById("hba_amt_rec_dur_month").style.display='';
		 document.getElementById("hba_int_amt_rec_dur_month").style.display='';
		 document.getElementById("fest_amt_rec_dur_month").style.display='';
		 document.getElementById("rein_no").checked=true;
		 if(element=="D01" || element=="D05"){
				//alert("handloom");
				document.getElementById("other_amt_rec").value=REG_SUBS_AMT;
	
				
			}
			else if(element=="D02"){
				AMT_RECOVD_DUR_MONTH=REG_SUBS_AMT;
				document.getElementById("com_rec_amt").value=LOAN_ADVANCE_AMOUNT;
				document.getElementById("com_tot_inst").value=TOTAL_NO_INSTALMENTS;
				document.getElementById("com_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
				var select=document.getElementById("com_dur_month");
				
			    var child=select.childNodes;
			    for(var c=child.length-1;c>=1;c--)
			    {
			    	select.removeChild(child[c]);
			    }
				 var opt =document.createElement("option"); 
		            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
		            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
		            opt.appendChild(text);
		          select.appendChild(opt);
				document.getElementById("com_dur_month").value=REG_SUBS_AMT;
				document.getElementById("com_bal_rec").value=BAL_TO_BE_RECOVERED;		
				document.getElementById("com_cur_inst").value=CURRENT_INST_NO;
				document.getElementById("com_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
//				if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
					
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
			            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
			            opt.appendChild(text);
			          select.appendChild(opt);
//					}
				
			}
			else if( element=="D03" || element=="D04" ){
				document.getElementById("arrear_sub_amt").value=ARR_SUBS_AMT;
				document.getElementById("arrear_tot_inst_no").value=ARR_SUBS_TOT_INST;
				document.getElementById("curent_inst").value=CURRENT_INST_NO;
				document.getElementById("rel_year").value=REL_YEAR;
				document.getElementById("rel_month").value=REL_MONTH;
			}
			else if(element=="D06"){
			
				 
				 if(LOAN_ADVANCE_AMOUNT!=0 ){
					 AMT_RECOVD_DUR_MONTH=ARR_SUBS_AMT;
					 	document.getElementById("com_rec_amt").value=LOAN_ADVANCE_AMOUNT;
						document.getElementById("com_tot_inst").value=TOTAL_NO_INSTALMENTS;
						document.getElementById("com_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
						var select=document.getElementById("com_dur_month");
						
					    var child=select.childNodes;
					    for(var c=child.length-1;c>=1;c--)
					    {
					    	select.removeChild(child[c]);
					    }
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
				            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
				            opt.appendChild(text);
				          select.appendChild(opt);
						document.getElementById("com_dur_month").value=AMT_RECOVD_DUR_MONTH;
						document.getElementById("com_bal_rec").value=BAL_TO_BE_RECOVERED;		
						document.getElementById("com_cur_inst").value=CURRENT_INST_NO;
						document.getElementById("com_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
						document.getElementById("instal").checked=true;
						document.getElementById("instal").disabled=true;
						document.getElementById("one_time").disabled=true;
				
//						if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
							
							 var opt =document.createElement("option"); 
					            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
					            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
					            opt.appendChild(text);
					          select.appendChild(opt);
//							}
						ded_type_change();
					 }
					 else 
					 {
				
							document.getElementById("one_time").checked=true;
							 document.getElementById("other_amt_rec").value=ARR_SUBS_AMT;
								document.getElementById("instal").disabled=true;
								document.getElementById("one_time").disabled=true;
								ded_type_change();
					 }
					 
				
			}
			else if(element=="D09" || element=="D36" || element=="D37" || element=="D38" || element=="D47" || element=="D48" || element=="D49" || element=="D50"  || element=="D51"  || element=="D52"  || element=="D53"    || element=="D55"  || element=="D56"  || element=="D59"  || element=="D60"){
				 
			 if(LOAN_ADVANCE_AMOUNT!=0 ){
				 	document.getElementById("com_rec_amt").value=LOAN_ADVANCE_AMOUNT;
					document.getElementById("com_tot_inst").value=TOTAL_NO_INSTALMENTS;
					document.getElementById("com_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
					var select=document.getElementById("com_dur_month");
					
				    var child=select.childNodes;
				    for(var c=child.length-1;c>=1;c--)
				    {
				    	select.removeChild(child[c]);
				    }
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.appendChild(text);
			          select.appendChild(opt);
					document.getElementById("com_dur_month").value=AMT_RECOVD_DUR_MONTH;
					document.getElementById("com_bal_rec").value=BAL_TO_BE_RECOVERED;		
					document.getElementById("com_cur_inst").value=CURRENT_INST_NO;
					document.getElementById("com_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
					document.getElementById("instal").checked=true;
					document.getElementById("instal").disabled=true;
					document.getElementById("one_time").disabled=true;
//					if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
						
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.appendChild(text);
				          select.appendChild(opt);
//						}
					ded_type_change();
				 }
				 else 
				 {
						document.getElementById("one_time").checked=true;
						 document.getElementById("other_amt_rec").value=AMT_RECOVD_DUR_MONTH;
							document.getElementById("instal").disabled=true;
							document.getElementById("one_time").disabled=true;
							ded_type_change();
				 }
				 
			}
	else if( element=="D10" ){
		document.getElementById("rein_no").checked=true;
		document.getElementById("rec_year").value=EFFECTIVE_FROM_YEAR;
		document.getElementById("rec_month").value=EFFECTIVE_FROM_MONTH;
		document.getElementById("gpf_mod").style.display='none';
		
				if(EFFECTIVE_FROM_YEAR==0){
					document.getElementById("rec_year").value=0;
					 document.getElementById("rec_month").selectedIndex=0;
					document.getElementById("rec").style.display='none';

					
					document.getElementById("rec").style.display='none';
					 document.getElementById("rec_year").disabled=true;
					 document.getElementById("rec_month").disabled=true;
					 document.getElementById("ins_dur_txt").style.display='none';
					 document.getElementById("ins_dur_month").style.display='';
					 var select=document.getElementById("ins_dur_month");
					 
					    var child=select.childNodes;
					    for(var c=child.length-1;c>=1;c--)
					    {
					    	select.removeChild(child[c]);
					    }
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
				            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
				            opt.appendChild(text);
				          select.appendChild(opt);		
							 document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
//								if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
									
									 var opt =document.createElement("option"); 
							            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
							            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
							            opt.appendChild(text);
							          select.appendChild(opt);
//									}
								document.getElementById("gpf_mod").style.display='';

								// alert("Else");
				
				}
				else
				{
					var year=document.getElementById("syear").value;
					var month=document.getElementById("smonth").value;
					var eff_year=document.getElementById("rec_year").value;
					var eff_month=document.getElementById("rec_month").value;
					year = parseInt(year);
					month = parseInt(month);
					eff_year = parseInt(eff_year);
					eff_month = parseInt(eff_month);
					if(year==eff_year && month<eff_month && CURRENT_INST_NO==0){		
						
								document.getElementById("gpf_mod").style.display='none';
								document.getElementById("rec").style.display='';
								 document.getElementById("ins_dur_txt").style.display='';
								 document.getElementById("ins_dur_month").style.display='none';
								 document.getElementById("rec_year").disabled=false;
								 document.getElementById("rec_month").disabled=false;
								 document.getElementById("ins_dur_txt").value=AMT_TOBE_RECOVD_DUR_MONTH;
						//alert("First If");
						
						
					}
					else if(year<eff_year && CURRENT_INST_NO==0){
				
						document.getElementById("gpf_mod").style.display='none';
					
								
								document.getElementById("rec").style.display='';
								 document.getElementById("ins_dur_txt").style.display='';
								 document.getElementById("ins_dur_month").style.display='none';
								 document.getElementById("rec_year").disabled=false;
								 document.getElementById("rec_month").disabled=false;
								 document.getElementById("ins_dur_txt").value=AMT_TOBE_RECOVD_DUR_MONTH;
							
								// alert("First else If");
					}
			
					else{
						
						document.getElementById("rec").style.display='none';
						 document.getElementById("rec_year").disabled=true;
						 document.getElementById("rec_month").disabled=true;
						 document.getElementById("ins_dur_txt").style.display='none';
						 document.getElementById("ins_dur_month").style.display='';
						 var select=document.getElementById("ins_dur_month");
						 
						    var child=select.childNodes;
						    for(var c=child.length-1;c>=1;c--)
						    {
						    	select.removeChild(child[c]);
						    }
							 var opt =document.createElement("option"); 
					            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
					            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
					            opt.appendChild(text);
					          select.appendChild(opt);		
								 document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
//									if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
										
										 var opt =document.createElement("option"); 
								            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
								            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
								            opt.appendChild(text);
								          select.appendChild(opt);
//										}
									document.getElementById("gpf_mod").style.display='';

									 //alert("Else");
					}


				
				}
				
				document.getElementById("ins_loan_amt").value=LOAN_ADVANCE_AMOUNT;
				 document.getElementById("ins_tot_inst").value=TOTAL_NO_INSTALMENTS;
				 document.getElementById("ins_bal_rec").value=BAL_TO_BE_RECOVERED;
				 document.getElementById("ins_cur_inst").value=CURRENT_INST_NO;	
				 document.getElementById("ins_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);			
			
				 document.getElementById("ins_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
				 //alert("End");
			}
			else if(element=="D24" || element=="D26" || element=="D28" || element=="D30" || element=="D32" || element=="D34"  || element=="D35" || element=="D45" || element=="D57" ||  element=="D17"){
				
				document.getElementById("ins_loan_amt").value=LOAN_ADVANCE_AMOUNT;
				 document.getElementById("ins_tot_inst").value=TOTAL_NO_INSTALMENTS;
					var select=document.getElementById("ins_dur_month");
					
				    var child=select.childNodes;
				    for(var c=child.length-1;c>=1;c--)
				    {
				    	select.removeChild(child[c]);
				    }
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.appendChild(text);
			          select.appendChild(opt);	
			          
			
				 document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
				 document.getElementById("ins_bal_rec").value=BAL_TO_BE_RECOVERED;
				 document.getElementById("ins_cur_inst").value=CURRENT_INST_NO;	
				 document.getElementById("ins_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
				// alert((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO)));
//				if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
						
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.appendChild(text);
				          select.appendChild(opt);
//						}
				document.getElementById("gpf_mod").style.display='';
				 document.getElementById("ins_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
			}

			else if(element=="D25" || element=="D27" || element=="D29" || element=="D31" || element=="D46" || element=="D58" ){
				document.getElementById("ins_loan_amt").value=LOAN_ADVANCE_AMOUNT;
				 document.getElementById("ins_tot_inst").value=TOTAL_NO_INSTALMENTS;
				 document.getElementById("ins_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
				 
				 var select=document.getElementById("ins_dur_month");
					
				    var child=select.childNodes;
				    for(var c=child.length-1;c>=1;c--)
				    {
				    	select.removeChild(child[c]);
				    }
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.appendChild(text);
			            select.appendChild(opt);	
			
				 document.getElementById("ins_bal_rec").value=BAL_TO_BE_RECOVERED;
				 document.getElementById("ins_cur_inst").value=CURRENT_INST_NO;	
				 document.getElementById("ins_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
				 //alert((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO)));
//					if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
						//alert("Hello");
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.appendChild(text);
				          select.appendChild(opt);
//						}
					document.getElementById("gpf_mod").style.display='';
					 document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
			}


			else if(element=="D12" || element=="D14" || element=="D16" || element=="D19" || element=="D21" || element=="D23" ){
			//	alert("h1");
					document.getElementById("hba_int_type").value=HBA_TYPE;
					document.getElementById("hba_int_ac_head_code").value=ACC_HEAD_CODE;
					document.getElementById("hba_int_amt_advance").value=LOAN_ADVANCE_AMOUNT;
				 	document.getElementById("hba_int_tot_inst").value=TOTAL_NO_INSTALMENTS;
				 	document.getElementById("hba_int_amt_rec_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
				 	
	var select=document.getElementById("hba_int_amt_rec_dur_month");
					
				    var child=select.childNodes;
				    for(var c=child.length-1;c>=1;c--)
				    {
				    	select.removeChild(child[c]);
				    }
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.appendChild(text);
			            select.appendChild(opt);	
					
					
				
				 	document.getElementById("hba_int_bal_recovered").value=BAL_TO_BE_RECOVERED;
					document.getElementById("hba_int_current_inst").value=CURRENT_INST_NO;
				 	 document.getElementById("hba_int_total_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
//				 	if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
						
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.appendChild(text);
				          select.appendChild(opt);
//						}
				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
				 	document.getElementById("gpf_mod").style.display='';
				 	document.getElementById("hba_int_amt_rec_dur_month").value=AMT_RECOVD_DUR_MONTH;
			}
			else if(element=="D11" || element=="D13" || element=="D15" || element=="D18" || element=="D20" || element=="D22"){
			//	alert("h2");
					document.getElementById("hba_type").value=HBA_TYPE;
					document.getElementById("hba_ac_head_code").value=ACC_HEAD_CODE;
					document.getElementById("hba_amt_advance").value=LOAN_ADVANCE_AMOUNT;
					document.getElementById("hba_tot_inst").value=TOTAL_NO_INSTALMENTS;
					document.getElementById("hba_amt_rec_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
					
				 	
					var select=document.getElementById("hba_amt_rec_dur_month");
									
								    var child=select.childNodes;
								    for(var c=child.length-1;c>=1;c--)
								    {
								    	select.removeChild(child[c]);
								    }
									 var opt =document.createElement("option"); 
							            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
							            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
							            opt.appendChild(text);
							            select.appendChild(opt);	
									
				
					document.getElementById("hba_bal_recovered").value=BAL_TO_BE_RECOVERED;
				 	document.getElementById("hba_current_inst").value=CURRENT_INST_NO;	
				 	 document.getElementById("hba_total_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
					//alert(AMT_TOBE_RECOVD_DUR_MONTH);
//				 	if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
						
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.appendChild(text);
				          select.appendChild(opt);
//						}
				 	document.getElementById("gpf_mod").style.display='';
					document.getElementById("hba_amt_rec_dur_month").value=AMT_RECOVD_DUR_MONTH;
			}
			else if(element=="D33"){
				//alert("festival");
				 document.getElementById("fest_amt_advance").value=LOAN_ADVANCE_AMOUNT;
				 document.getElementById("fest_tot_inst").value=TOTAL_NO_INSTALMENTS;
				 document.getElementById("fest_amt_rec_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
				 
					var select=document.getElementById("fest_amt_rec_dur_month");
					
				    var child=select.childNodes;
				    for(var c=child.length-1;c>=1;c--)
				    {
				    	select.removeChild(child[c]);
				    }
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
			            opt.appendChild(text);
			            select.appendChild(opt);	
			
				 document.getElementById("fest_bal_recovered").value=BAL_TO_BE_RECOVERED;
				 document.getElementById("fest_current_inst").value=CURRENT_INST_NO;	
				 document.getElementById("fest_total_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
					//alert(AMT_TOBE_RECOVD_DUR_MONTH);
//					if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
						
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
				            opt.appendChild(text);
				          select.appendChild(opt);
//						}
					document.getElementById("gpf_mod").style.display='';
					 document.getElementById("fest_amt_rec_dur_month").value=AMT_RECOVD_DUR_MONTH;
			}
//			else if(element=="D17"){	
//				
//			
//				document.getElementById("spl_reg_sub_amt").value=REG_SUBS_AMT;
//				document.getElementById("spl_arrear_sub_amt").value=ARR_SUBS_AMT;
//				document.getElementById("spl_arrear_inst_no").value=ARR_SUBS_INST_NO;
//				document.getElementById("spl_arrear_tot_inst_no").value=ARR_SUBS_TOT_INST;
//				document.getElementById("spl_refund_width").value=REFUND_AMOUNT;
//				document.getElementById("spl_curent_inst").value=REFUND_INST_NO;
//				document.getElementById("spl_tot_inst").value=REFUND_TOT_INST;		
//				document.getElementById("spl_gpf_rel_year").value=REL_YEAR;
//				document.getElementById("spl_gpf_rel_month").value=REL_MONTH;
//				document.getElementById("spl_gpf_da").value=GPF_IMP_1PERC_DA;
//				
//				
//				
//			}
//			else if(element=="D10"){
//				document.getElementById("gpf_reg_sub_amt").value=REG_SUBS_AMT;
//				document.getElementById("gpf_arrear_sub_amt").value=ARR_SUBS_AMT;
//				document.getElementById("gpf_arrear_inst_no").value=ARR_SUBS_INST_NO;
//				document.getElementById("gpf_arrear_tot_inst_no").value=ARR_SUBS_TOT_INST;
//				document.getElementById("gpf_refund_width").value=REFUND_AMOUNT;
//				document.getElementById("gpf_curent_inst").value=REFUND_INST_NO;
//				document.getElementById("gpf_tot_inst").value=REFUND_TOT_INST;		
//				document.getElementById("gpf_rel_year").value=REL_YEAR;
//				document.getElementById("gpf_rel_month").value=REL_MONTH;
//				document.getElementById("gpf_gpf_da").value=GPF_IMP_1PERC_DA;
//			}
			else if(element=="D54"){
				document.getElementById("prof_amt_rec").value=AMT_RECOVD_DUR_MONTH;
				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
			}
			else if(element=="D07"){
				document.getElementById("fbf_amt_rec").value=AMT_RECOVD_DUR_MONTH;
				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
			}
			else if(element=="D44"){
				document.getElementById("ewf_amt_rec").value=AMT_RECOVD_DUR_MONTH;
				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
			}
			else if(element=="D52"){
				document.getElementById("co_che_amt_rec").value=AMT_RECOVD_DUR_MONTH;
				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
			}
//			else if(element=="D53"){
//				//alert("other");
//				AMT_RECOVD_DUR_MONTH=document.getElementById("co_other_amt_rec").value;
//				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
//			}
			else if(element=="D42"){
				//alert("pli");
				document.getElementById("pli_amt_tobe_rec").value=AMT_RECOVD_DUR_MONTH;
				document.getElementById("pli_acc_no").value=PLI_ACCT_NO;
				document.getElementById("pli_branch").value=BRANCH;
			}
			else if(element=="D08"){
				document.getElementById("phf_amt_rec").value=AMT_RECOVD_DUR_MONTH;
			}
			else if(element=="D43"){
				document.getElementById("inc_tax_amt_rec").value=AMT_RECOVD_DUR_MONTH;
			}
			else if(element=="D39"){
				document.getElementById("lic_amt_rec").value=AMT_RECOVD_DUR_MONTH;
				document.getElementById("lic_policy").value=LIC_POLICY_NO;
				document.getElementById("lic_branch").value=BRANCH;
			}
			else if(element=="D91" || element=="D92" || element=="D93" || element=="D94" || element=="D95"){
				 
				 if(CURRENT_INST_NO>=1){
						document.getElementById("com_rec_amt").value=LOAN_ADVANCE_AMOUNT;
						document.getElementById("com_tot_inst").value=TOTAL_NO_INSTALMENTS;
						document.getElementById("com_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
						var select=document.getElementById("com_dur_month");
						
					    var child=select.childNodes;
					    for(var c=child.length-1;c>=1;c--)
					    {
					    	select.removeChild(child[c]);
					    }
						 var opt =document.createElement("option"); 
				            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
				            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
				            opt.appendChild(text);
				          select.appendChild(opt);
						document.getElementById("com_dur_month").value=AMT_RECOVD_DUR_MONTH;
						document.getElementById("com_bal_rec").value=BAL_TO_BE_RECOVERED;		
						document.getElementById("com_cur_inst").value=CURRENT_INST_NO;
						document.getElementById("com_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
						document.getElementById("instal").checked=true;
						document.getElementById("instal").disabled=true;
						document.getElementById("one_time").disabled=true;
//						if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
							
							 var opt =document.createElement("option"); 
					            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
					            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
					            opt.appendChild(text);
					          select.appendChild(opt);
//							}
						
						ded_type_change();
				 }
				 else 
				 {			
						
						 document.getElementById("other_amt_rec").value=AMT_RECOVD_DUR_MONTH;
						 document.getElementById("one_time").checked=true;
							document.getElementById("instal").disabled=true;
							document.getElementById("one_time").disabled=true;
							ded_type_change();
				 }
				 
			}
			else {
				if(element!="")
				document.getElementById("other_amt_rec").value=AMT_RECOVD_DUR_MONTH;

			}
//		 		if(element=="D10")
//				document.getElementById("gpf_mod").style.display='';
			if(document.getElementById("deduc_sub_type").value=="MSD")
			{
				document.getElementById("mis_caption").value=PAY_ELEMENT_CAPTION;
				document.getElementById("mis_des").value=PAY_ELEMENT_CAPTION_SHORT;
				
			}
			if(REMARKS=='null')
				document.getElementById("remark").value="";
			else
			document.getElementById("remark").value=REMARKS;
		if(PROCESS_FLOW_ID=='FR'){
			 alert("Your Record Already validated");
    		 document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=true;
	    	 document.getElementById("CmdDelete").disabled=true;
	    	 document.getElementById("CmdValidate").disabled=true;
			 document.getElementById("rec_year").disabled=true;
			 document.getElementById("rec_month").disabled=true;
		}else{
			document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=false;
	    	 document.getElementById("CmdDelete").disabled=false;
	    	 document.getElementById("CmdValidate").disabled=false;
	    	 	
		}
		document.getElementById("ins_loan_amt").disabled=true;
		 document.getElementById("ins_tot_inst").disabled=true;
		 document.getElementById("arrear_sub_amt").disabled=false;
		 document.getElementById("arrear_tot_inst_no").disabled=true;
		 	document.getElementById("arrear_sub_amt").disabled=false;
			 document.getElementById("arrear_tot_inst_no").disabled=true;
		 document.getElementById("curent_inst").disabled=false;
		 document.getElementById("rel_year").disabled=false;
		 document.getElementById("rel_month").disabled=false;
			document.getElementById("com_rec_amt").disabled=true;
			 document.getElementById("com_tot_inst").disabled=true;
		 document.getElementById("hba_int_type").disabled=true;
			document.getElementById("hba_int_ac_head_code").disabled=true;
			document.getElementById("hba_int_amt_advance").disabled=true;
		 	document.getElementById("hba_int_tot_inst").disabled=true;
		 	document.getElementById("hba_type").disabled=true;
			document.getElementById("hba_ac_head_code").disabled=true;
			document.getElementById("hba_amt_advance").disabled=true;
			document.getElementById("hba_tot_inst").disabled=true;
			 document.getElementById("fest_amt_advance").disabled=true;
			 document.getElementById("fest_tot_inst").disabled=true;
			 document.getElementById("fest_amt_rec_pre_month").disabled=true;
			 	document.getElementById("com_rec_amt").disabled=true;
				 document.getElementById("com_tot_inst").disabled=true;
				 document.getElementById("com_pre_month").disabled=true;
				 document.getElementById("com_cur_inst").disabled=true;
					document.getElementById("pli_acc_no").disabled=true;
					 document.getElementById("pli_branch").disabled=true;
					 document.getElementById("lic_policy").disabled=true;
					 document.getElementById("lic_branch").disabled=true;
    }
	else{
		clear_detail();
	}
	if(document.getElementById("deduc_sub_type").value=="MSD")
		getCaption();
}
function calculation_gpf(){
	
}
function cur_inst2(id,tot,cur,loan_amt,bal_amt,pre_month){
	var elementval=document.getElementById("deduc_ele").value;
	var loanamt=document.getElementById(loan_amt).value;
	var installment_amt=document.getElementById(id).value;
	loanamt=parseInt(loanamt);
	installment_amt=parseInt(installment_amt);
	 if(document.getElementById(id).value=="" || document.getElementById(id).length==0){
		alert("Amount TO BE Recovered");
		document.getElementById(pre_month).value="";
		document.getElementById(cur).value="";
		document.getElementById(tot).value="";
		document.getElementById(bal_amt).value="";
		check_to_be=0;
		return false;
	}
	 else if(loanamt<=installment_amt)
		{
			alert("Your Installment Amount Exceeds the Loan Advance Amount");
			document.getElementById(id).value="";
			document.getElementById(tot).value="";
			document.getElementById(cur).value="";
			document.getElementById(bal_amt).value="";
			document.getElementById(pre_month).value="";
			return false;
		}
	else{
	idval=parseInt(document.getElementById(id).value);
	if((document.getElementById(pre_month).value=="" || document.getElementById(pre_month).value==0) && elementval=='D10')
	{
	if(elementval=='D10'){
		if(document.getElementById("rec_year").value=="" || document.getElementById("rec_year").length==0){
			alert("Enter Recovery Starting year");
		}
		else if(document.getElementById("rec_month").value=="" || document.getElementById("rec_month").selectedIndex==0){
			alert("Select Recovery Starting Month");
		}
		else{
		document.getElementById(bal_amt).value="";
		document.getElementById(cur).value="";
		document.getElementById(tot).value="";
		
			document.getElementById(pre_month).value=0;
		var effect_year=document.getElementById("rec_year").value;
		var effect_month=document.getElementById("rec_month").value;
		var year=document.getElementById("syear").value;
		var month=document.getElementById("smonth").value;
		effect_year=parseInt(effect_year);
		effect_month=parseInt(effect_month);
		check_to_be=idval;
		year=parseInt(year);
		month=parseInt(month);
		if(effect_year==year){
			if(effect_month==month){
				//alert("Same Effect Month and Year");

				if(document.getElementById(pre_month).value>0){
					alert("Check Previous month Value");
					document.getElementById(pre_month).value="";
					document.getElementById(bal_amt).value="";
					document.getElementById(cur).value="";
					document.getElementById(tot).value="";
				}
				else{
			
				document.getElementById(tot).value=parseInt(idval)+parseInt(document.getElementById(pre_month).value);
				document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value)-parseInt(document.getElementById(tot).value);
				if(document.getElementById(pre_month).value==0){
					document.getElementById(cur).value=1;
					}
					else
					{
						var current=document.getElementById(tot).value;
						//alert(current);
						//alert(idval);
						current=parseInt(current)/parseInt(idval);
						document.getElementById(cur).value=current;
						
					}
				}
			}
			else if(effect_month>month){
				//alert("Same year but Effect Month > Month ");
				if(document.getElementById(pre_month).value>0){
					alert("Check Previous month Value");
					document.getElementById(pre_month).value="";
					document.getElementById(bal_amt).value="";
					document.getElementById(cur).value="";
					document.getElementById(tot).value="";
				}
				else{
				document.getElementById(cur).value=0;
				document.getElementById(tot).value=0;
				document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value);
				}
			}
			else{
				if(parseInt(document.getElementById(pre_month).value)==0){
					alert("Enter Previous Month Value");
					document.getElementById(pre_month).value="";
					document.getElementById(bal_amt).value="";
					document.getElementById(cur).value="";
					document.getElementById(tot).value="";
				}
				else{
					document.getElementById(tot).value=parseInt(idval)+parseInt(document.getElementById(pre_month).value);
					document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value)-parseInt(document.getElementById(tot).value);
					if(document.getElementById(pre_month).value==0){
						document.getElementById(cur).value=1;
						}
						else
						{
							var current=document.getElementById(tot).value;
							//alert(current);
							//alert(idval);
							current=parseInt(current)/parseInt(idval);
							document.getElementById(cur).value=current;
						}
				}
			}
		
		}
		else if(effect_year>year){
			//alert("   Effect year > year ");
			if(document.getElementById(pre_month).value>0){
				alert("Check Previous month Value");
				document.getElementById(pre_month).value="";
				document.getElementById(bal_amt).value="";
				document.getElementById(cur).value="";
				document.getElementById(tot).value="";
			}
			else{
			document.getElementById(cur).value=0;
			document.getElementById(tot).value=0;
			document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value);
			}
		}
		else
		{
			//alert("   Effect year < year ");

			if(parseInt(document.getElementById(pre_month).value)==0){
				alert("Enter Previous Month Value");
				document.getElementById(pre_month).value="";
				document.getElementById(bal_amt).value="";
				document.getElementById(cur).value="";
				document.getElementById(tot).value="";
			}
			else{
				document.getElementById(tot).value=parseInt(idval)+parseInt(document.getElementById(pre_month).value);
				document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value)-parseInt(document.getElementById(tot).value);
				if(document.getElementById(pre_month).value==0){
					document.getElementById(cur).value=1;
					}
					else
					{
						var current=document.getElementById(tot).value;
						//alert(current);
						//alert(idval);
						current=parseInt(current)/parseInt(idval);
						document.getElementById(cur).value=current;
					}
			}
		
		}
		}
	}
	}
	else{
	if(document.getElementById(pre_month).value=="")
	document.getElementById(pre_month).value=0;
	//alert(idval);
	if(idval==0){

		
		
		document.getElementById(cur).value=0;
		document.getElementById(tot).value=0;
		document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value);
	}
	else{
	
		check_to_be=idval;
	
		document.getElementById(tot).value=parseInt(idval)+parseInt(document.getElementById(pre_month).value);
		document.getElementById(bal_amt).value=parseInt(document.getElementById(loan_amt).value)-parseInt(document.getElementById(tot).value);
		if(document.getElementById(pre_month).value==0){
			document.getElementById(cur).value=1;
			}
			else
			{
				var current=document.getElementById(tot).value;
				//alert(current);
				//alert(idval);
				current=parseInt(current)/parseInt(idval);
				document.getElementById(cur).value=current;
				
			}
	}
	}
	}
	
}
function cur_inst(id,tot,cur,pre_amt,bal_amt,tot_amt,tot_inst){
	var pre_month;
	var balance;
	//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	var elementval=document.getElementById("deduc_ele").value;

//	else
//	{
	 if(	document.getElementById(id).value==0){
//		document.getElementById(tot).value=parseInt(document.getElementById(tot).value)+1;
		if(document.getElementById(pre_amt).value=="")
			pre_month=0;
		else 
			pre_month=document.getElementById(pre_amt).value;
		
		if(document.getElementById(bal_amt).value=="")
			balance=0;
		else 
			balance=document.getElementById(bal_amt).value;
	
	//alert(CURRENT_INST_NO);
		if(parseInt(AMT_RECOVD_DUR_MONTH)==0){
			document.getElementById(cur).value=CURRENT_INST_NO;
			
		}
			else
			{
				document.getElementById(cur).value=parseInt(CURRENT_INST_NO)-1;
			}
		
		if(document.getElementById(cur).value==0)
			document.getElementById(tot).value=parseInt(pre_month);
		else
			document.getElementById(tot).value=parseInt(pre_month);
		//document.getElementById(tot).value=(parseInt(document.getElementById(tot_amt).value)-parseInt(pre_month));
		
		document.getElementById(bal_amt).value=(parseInt(document.getElementById(tot_amt).value)-parseInt(document.getElementById(tot).value));
	}
	else if(document.getElementById(id).selectedIndex==2){
		
		document.getElementById(bal_amt).value=0;
		document.getElementById(tot).value=document.getElementById(tot_amt).value;
		if(parseInt(AMT_RECOVD_DUR_MONTH)==0)
			document.getElementById(cur).value=parseInt(CURRENT_INST_NO)+1;
			else
				document.getElementById(cur).value=CURRENT_INST_NO;
	}
	else{
//		document.getElementById(tot).value=parseInt(document.getElementById(tot).value)-1;
		//alert(AMT_TOBE_RECOVD_DUR_MONTH);
		if(parseInt(AMT_RECOVD_DUR_MONTH)==0)
		document.getElementById(cur).value=parseInt(CURRENT_INST_NO)+1;
		else
			document.getElementById(cur).value=CURRENT_INST_NO;
		
		if(document.getElementById(pre_amt).value=="")
			pre_month=0;
		else 
			pre_month=document.getElementById(pre_amt).value;
		if(document.getElementById(bal_amt).value=="")
			balance=0;
		else 
			balance=document.getElementById(bal_amt).value;
		//alert("parseInt(pre_month)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH)="+parseInt(pre_month)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH));
		document.getElementById(tot).value=parseInt(pre_month)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
		document.getElementById(bal_amt).value=parseInt(document.getElementById(tot_amt).value)-(parseInt(pre_month)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH));
	}
//	}
}
function clear_detail(){
	//alert("hello");
	
	 	document.getElementById("ins_loan_amt").value="";
		 document.getElementById("ins_tot_inst").value="";
		 document.getElementById("ins_pre_month").value="";
		 document.getElementById("ins_dur_month").selectedIndex=0;
		 document.getElementById("ins_tot_amt").value="";
		 document.getElementById("ins_cur_inst").value="";
		 document.getElementById("ins_bal_rec").value="";		

		 	
						 
		 	document.getElementById("com_rec_amt").value="";
			 document.getElementById("com_tot_inst").value="";
			 document.getElementById("com_pre_month").value="";
			 document.getElementById("com_dur_month").value="";
			 document.getElementById("com_tot_amt").value="";
			 document.getElementById("com_bal_rec").value="";
			 document.getElementById("com_cur_inst").value="";	
			 document.getElementById("com_dur_txt").value="";
				 
			 	document.getElementById("arrear_sub_amt").value="";
				 document.getElementById("arrear_tot_inst_no").value="";
				 	document.getElementById("arrear_sub_amt").value="";
					 document.getElementById("arrear_tot_inst_no").value="";
				 document.getElementById("curent_inst").value="";
				 document.getElementById("rel_year").value="";
				 document.getElementById("rel_month").value="";
			
		
			document.getElementById("hba_int_type").value="";
			document.getElementById("hba_int_ac_head_code").value="";
			document.getElementById("hba_int_amt_advance").value="";
		 	document.getElementById("hba_int_tot_inst").value="";
		 	document.getElementById("hba_int_amt_rec_pre_month").value="";
		 	document.getElementById("hba_int_amt_rec_dur_month").value="";
		 	document.getElementById("hba_int_bal_recovered").value="";
			document.getElementById("hba_int_current_inst").value="";
		
			document.getElementById("hba_type").value="";
			document.getElementById("hba_ac_head_code").value="";
			document.getElementById("hba_amt_advance").value="";
			document.getElementById("hba_tot_inst").value="";
			document.getElementById("hba_amt_rec_pre_month").value="";
			document.getElementById("hba_amt_rec_dur_month").value="";
			document.getElementById("hba_bal_recovered").value="";
		 	document.getElementById("hba_current_inst").value="";	
		 	
		 
			 
		 document.getElementById("fest_amt_advance").value="";
		 document.getElementById("fest_tot_inst").value="";
		 document.getElementById("fest_amt_rec_pre_month").value="";
		 document.getElementById("fest_amt_rec_dur_month").value="";
		 document.getElementById("fest_bal_recovered").value="";
		 document.getElementById("fest_current_inst").value="";	
	
		
	
		document.getElementById("spl_reg_sub_amt").value="";
		document.getElementById("spl_arrear_sub_amt").value="";
		document.getElementById("spl_arrear_inst_no").value="";
		document.getElementById("spl_arrear_tot_inst_no").value="";
		document.getElementById("spl_refund_width").value="";
		document.getElementById("spl_curent_inst").value="";
		document.getElementById("spl_tot_inst").value="";		
		document.getElementById("spl_gpf_rel_year").value="";
		document.getElementById("spl_gpf_rel_month").value="";
		document.getElementById("spl_gpf_da").value="";
		

		document.getElementById("gpf_reg_sub_amt").value="";
		document.getElementById("gpf_arrear_sub_amt").value="";
		document.getElementById("gpf_arrear_inst_no").value="";
		document.getElementById("gpf_arrear_tot_inst_no").value="";
		document.getElementById("gpf_refund_width").value="";
		document.getElementById("gpf_curent_inst").value="";
		document.getElementById("gpf_tot_inst").value="";		
		document.getElementById("gpf_rel_year").value="";
		document.getElementById("gpf_rel_month").value="";
		document.getElementById("gpf_gpf_da").value="";

		document.getElementById("prof_amt_rec").value="";

		document.getElementById("fbf_amt_rec").value="";

		document.getElementById("ewf_amt_rec").value="";



		document.getElementById("co_che_amt_rec").value="";
		//alert(AMT_TOBE_RECOVD_DUR_MONTH);

		document.getElementById("co_other_amt_rec").value="";




		document.getElementById("pli_amt_tobe_rec").value="";
		document.getElementById("pli_acc_no").value="";
		document.getElementById("pli_branch").value="";


		document.getElementById("phf_amt_rec").value="";

		document.getElementById("rein_yes").checked=false;
		document.getElementById("rein_no").checked=true;
		document.getElementById("inc_tax_amt_rec").value="";
		document.getElementById("other_amt_rec").value="";
		//hide_details();
		document.getElementById("mis_caption").value="";
		document.getElementById("mis_des").value="";
		document.getElementById("flow_id").value="";
		document.getElementById("lic_amt_rec").value="";
		document.getElementById("lic_policy").value="";
		document.getElementById("lic_branch").value="";
		document.getElementById("remark").value="";
		 document.getElementById("ins_dur_txt").style.display='';
		 document.getElementById("com_dur_txt").style.display='';
		 document.getElementById("hba_dur_txt").style.display='';
		 document.getElementById("hba_int_dur_txt").style.display='';
		 document.getElementById("fest_dur_txt").style.display='';
		 document.getElementById("ins_dur_month").style.display='none';
		 document.getElementById("com_dur_month").style.display='none';
		 document.getElementById("hba_amt_rec_dur_month").style.display='none';
		 document.getElementById("hba_int_amt_rec_dur_month").style.display='none';
		 document.getElementById("fest_amt_rec_dur_month").style.display='none';
		 document.getElementById("ins_dur_txt").value="";
		 document.getElementById("com_dur_txt").value="";
		 document.getElementById("hba_dur_txt").value="";
		 document.getElementById("hba_int_dur_txt").value="";
		 document.getElementById("fest_dur_txt").value="";
		 check_to_be=0;
		 EFFECTIVE_FROM_MONTH=0;
		 EFFECTIVE_FROM_YEAR=0;
		 LOAN_ADVANCE_AMOUNT=0;
		 TOTAL_NO_INSTALMENTS=0;
		 AMT_RECOVD_UPTO_PRV_MONTH=0;
		 AMT_TOBE_RECOVD_DUR_MONTH=0;
		 AMT_RECOVD_DUR_MONTH=0;
		 BAL_TO_BE_RECOVERED=0;
		 CURRENT_INST_NO=0;
		 ACC_HEAD_CODE=0;
		 HBA_TYPE="nil";
		 REG_SUBS_AMT=0;
		 ARR_SUBS_AMT=0;
		 RR_SUBS_INST_NO=0;
		 ARR_SUBS_TOT_INST=0;
		 REFUND_AMOUNT=0;
		 REFUND_INST_NO=0;	
		 REFUND_TOT_INST=0;
		 REL_YEAR=0;
		 REL_MONTH=0;
		 GPF_IMP_1PERC_DA=0;
		 PLI_ACCT_NO="nil";
		 LIC_POLICY_NO="nil";
		 BRANCH="nil";
		 REMARKS="nil";
		 PAY_ELEMENT_CAPTION="nil";
		 PAY_ELEMENT_CAPTION_SHORT="nil";
		 document.getElementById("CmdAdd").disabled=false;
    	 document.getElementById("CmdUpdate").disabled=true;
    	 document.getElementById("CmdDelete").disabled=true;
    	 document.getElementById("CmdValidate").disabled=true;
    		document.getElementById("ins_loan_amt").disabled=false;
   		 document.getElementById("ins_tot_inst").disabled=false;
   		 document.getElementById("arrear_sub_amt").disabled=false;
   		 document.getElementById("arrear_tot_inst_no").disabled=false;
   		 	document.getElementById("arrear_sub_amt").disabled=false;
   			 document.getElementById("arrear_tot_inst_no").disabled=false;
   		 document.getElementById("curent_inst").disabled=false;
   		 document.getElementById("rel_year").disabled=false;
   		 document.getElementById("rel_month").disabled=false;
   			
   		
			 	document.getElementById("com_rec_amt").disabled=false;
				 document.getElementById("com_tot_inst").disabled=false;
				 document.getElementById("com_pre_month").disabled=false;
				 document.getElementById("com_cur_inst").disabled=false;
					document.getElementById("hba_type").disabled=false;
					document.getElementById("hba_ac_head_code").disabled=false;
					document.getElementById("hba_amt_advance").disabled=false;
					document.getElementById("hba_tot_inst").disabled=false;
					
					
					document.getElementById("hba_amt_rec_pre_month").disabled=false;				
				 	document.getElementById("hba_current_inst").disabled=false;
					
					
					 document.getElementById("fest_amt_advance").disabled=false;
					 document.getElementById("fest_tot_inst").disabled=false;
					 document.getElementById("fest_total_amt").disabled=true;
					 document.getElementById("fest_current_inst").disabled=true;
					 document.getElementById("fest_amt_rec_pre_month").disabled=false;
					 
					 document.getElementById("hba_int_type").disabled=false;
						document.getElementById("hba_int_ac_head_code").disabled=false;
						document.getElementById("hba_int_amt_advance").disabled=false;
					 	document.getElementById("hba_int_tot_inst").disabled=false;
						document.getElementById("hba_int_current_inst").disabled=false;
						document.getElementById("hba_int_amt_rec_pre_month").disabled=false;
					 	 document.getElementById("com_tot_amt").value="";
						 document.getElementById("ins_tot_amt").value="";
						 document.getElementById("hba_int_total_amt").value="";
						 document.getElementById("hba_total_amt").value="";
						 document.getElementById("fest_total_amt").value="";
						 document.getElementById("instal").disabled=false;
							document.getElementById("one_time").disabled=false;
							document.getElementById("pli_acc_no").disabled=false;
							 document.getElementById("pli_branch").disabled=false;
							 document.getElementById("lic_policy").disabled=false;
							 document.getElementById("lic_branch").disabled=false;
						
							 document.getElementById("rec_year").disabled=false;
							 document.getElementById("rec_month").disabled=false;
							

}
function clear_det(){
	//document.getElementById("emp_name").value="";
	//document.getElementById("desg_name").value="";
	//document.getElementById("txtEmployeeid").value="";
	document.getElementById("deduc_ele").selectedIndex=0;
	document.getElementById("deduc_sub_type").selectedIndex=0;

	clear_all();
}
function clear_all(){

	
	
	clear_detail();
	hide_details();
}
function clearone(){
	 pay_group="";
	 pay_sub_value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("txtEmployeeid").value="";
	 document.getElementById("deduc_ele").selectedIndex=0;
	 document.getElementById("deduc_sub_type").selectedIndex=0;
	document.getElementById("syear").value="";
	document.getElementById("smonth").value="";
	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_group_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	clear_all();
}
function checkvalidation(){
	if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		return false;
	}
 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Office Code ");
		return false;
	}
	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("select Paybill group id");
			return false;
		}
	 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
			alert("Enter Year ");
			return false;
		}
	 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
			alert("Select Month ");
			return false;
		}
	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("Select Pay bill Group Id");
			return false;
		}
	 else if(document.getElementById("pay_process_id").value=="" || 	document.getElementById("pay_process_id").length==0){
			alert("Select Salary Process  Id");
			return false;
		}
	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
			alert("Select Sub Group Id");
			return false;
		}
	 else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
			alert("Enter Employee ID");
			return false;
		}
	 else if(document.getElementById("emp_name").value=="" || 	document.getElementById("emp_name").length==0){
			alert("Enter Employee Name");
			return false;
		}
	 else if(document.getElementById("desg_name").value=="" || 	document.getElementById("desg_name").length==0){
			alert("Enter Employee Designation");
			return false;
		}
	 else if(document.getElementById("deduc_sub_type").value=="" || 	document.getElementById("deduc_sub_type").length==0){
			alert("Select Deduction Sub Type");
			return false;
		}
	 else if(document.getElementById("deduc_ele").value=="" || 	document.getElementById("deduc_ele").length==0){
			alert("Select Deduction Element");
			return false;
		}
	 else {			
			return true;
		}
}
function Checkconstraint()
{
	
	var netamount=0;
	var salary_year=document.getElementById("syear").value;
	var salary_month=document.getElementById("smonth").value;
	var employee_id=document.getElementById("txtEmployeeid").value;
	var element=document.getElementById("deduc_ele").value;
	
	var url="../../../../Hrm_emp_Gpf_Cpf_Check?command=GPFCPF&PAY_ELEMENT_ID="+element+"&salary_year="+salary_year+"&salary_month="+salary_month+"&employee="+employee_id;
	
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
    	if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              //alert(command);
	              if(command=="GetGPFCPF")
	              {
	            	   netamount=baseresponse.getElementsByTagName("amount")[0].firstChild.nodeValue; 
	            	  var amt=document.getElementById("other_amt_rec").value;
	            	 amt=parseInt(amt);
	            	
	            	 netamount=parseInt(netamount);
	       			if(amt<netamount)
	       			{
	       			
	       				alert("Please Atleast Enter Minimum amount Rs."+netamount+" or above");
	       				document.getElementById("other_amt_rec").value="";
	       			//	alert(netamount);
	       				if(REG_SUBS_AMT>netamount)
	       					document.getElementById("other_amt_rec").value=REG_SUBS_AMT;
	       				else
	       				document.getElementById("other_amt_rec").value=netamount;
	       				
	       			}
	       		
	              }
		}
    };
    req.send(null);
	

	
	
}



function callserver(cmd){
	//alert("welcome");
	var val=checkvalidation();
	//alert(val);
	if(val==true){
//	var LOAN_ADVANCE_AMOUNT=0,TOTAL_NO_INSTALMENTS=0,AMT_RECOVD_UPTO_PRV_MONTH=0,AMT_TOBE_RECOVD_DUR_MONTH=0,AMT_RECOVD_DUR_MONTH=0;
//	var BAL_TO_BE_RECOVERED=0,CURRENT_INST_NO=0,ACC_HEAD_CODE=0,HBA_TYPE="nil";
//	var REG_SUBS_AMT=0,ARR_SUBS_AMT=0,ARR_SUBS_INST_NO=0,ARR_SUBS_TOT_INST=0,REFUND_AMOUNT=0,REFUND_INST_NO=0;	
//	var REFUND_TOT_INST=0,REL_YEAR=0,REL_MONTH=0,GPF_IMP_1PERC_DA=0,PLI_ACCT_NO="nil",LIC_POLICY_NO="nil",BRANCH="nil",REMARKS="nil";
//	var PAY_ELEMENT_CAPTION="nil",PAY_ELEMENT_CAPTION_SHORT="nil";
//	int EFFECTIVE_FROM_YEAR=0,EFFECTIVE_FROM_MONTH=0, BAL_INST_NO1=0,BAL_INST_REC_AMT1=0,  BAL_INST_NO2=0,BAL_INST_REC_AMT2=0,INSTN_BRANCH_ID=0;	
	var OFFICE_ID=document.getElementById("txtOffId").value;
	var element=document.getElementById("deduc_ele").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	var deduc_sub_type=document.getElementById("deduc_sub_type").value;
	var flow_id=document.getElementById("flow_id").value;
	var flag="";
if(document.getElementById("one_time").checked==true)
	flag="Y";
else
	flag="N";
	
	if(element=="D01"  || element=="D05"){
		
							
		if(document.getElementById("other_amt_rec").value=="" || 	document.getElementById("other_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else
		{
		REG_SUBS_AMT=document.getElementById("other_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	
		
		}
		
	}
	else if(element=="D02"){
		if(document.getElementById("com_rec_amt").value=="" || 	document.getElementById("com_rec_amt").length==0){
			alert("Enter Total Amount Recovery");
			return false;
		}
		else if(document.getElementById("com_tot_inst").value=="" || 	document.getElementById("com_tot_inst").length==0){
			alert("Enter Total No.of Instalment ");
			return false;
		}
		else if(document.getElementById("com_bal_rec").value=="" || 	document.getElementById("com_bal_rec").length==0){
			alert("Enter Balance Amount TO BE Recovered ");
			return false;
		}
		else if(document.getElementById("com_cur_inst").value=="" || 	document.getElementById("com_cur_inst").length==0){
			alert("Enter Current Instalment Number ");
			return false;
		}		
		else{
		if((document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0) && document.getElementById("com_pre_month").value!="" )
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
		}
		else {
			if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
			{
				alert("Enter Amount TO BE Recovered ");
				return false;
			}
			else
			{
			AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
			if(document.getElementById("com_dur_txt").value=="")
				AMT_RECOVD_UPTO_PRV_MONTH=0;
				else
			AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_dur_txt").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			
			}
		}
		
		BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
		CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
		LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
		TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//		alert("BAL_INST_NO1="+BAL_INST_NO1);
//		alert("BAL_INST_NO2="+BAL_INST_NO2);
//		alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//		alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
		
		if(BAL_TO_BE_RECOVERED==0){
			BAL_INST_NO1=0;
			BAL_INST_REC_AMT1=0;
			BAL_INST_NO2=0;
			BAL_INST_REC_AMT2=0;
		}
		else  if(document.getElementById("rein_yes").checked==true){
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
			//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
					BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		else {
		
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
			//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
//		alert("BAL_INST_NO1="+BAL_INST_NO1);
//		alert("BAL_INST_NO2="+BAL_INST_NO2);
//		alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//		alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
		
		}
		
	}
	else if( element=="D03" || element=="D04" ){
		if(document.getElementById("arrear_sub_amt").value=="" || 	document.getElementById("arrear_sub_amt").length==0){
			alert("Enter Arrear Subscription Amount");
			return false;
		}
//		else if(document.getElementById("arrear_tot_inst_no").value=="" || 	document.getElementById("arrear_tot_inst_no").length==0){
//			alert("Enter Arrear Total Instalments");
//			return false;
//		}
//		else if(document.getElementById("curent_inst").value=="" || 	document.getElementById("curent_inst").length==0){
//			alert("Enter Current Instalment");
//			return false;
//		}
		else if(document.getElementById("rel_year").value=="" || 	document.getElementById("rel_year").length==0){
			alert("Enter Relating year");
			return false;
		}
		else if(document.getElementById("rel_month").value=="" || 	document.getElementById("rel_month").selectedIndex==0){
			alert("Enter Relating month");
			return false;
		}
		else{
		ARR_SUBS_AMT=document.getElementById("arrear_sub_amt").value;
		ARR_SUBS_TOT_INST=document.getElementById("arrear_tot_inst_no").value;
		if( ARR_SUBS_TOT_INST=="" )
			ARR_SUBS_TOT_INST=0;
		CURRENT_INST_NO=document.getElementById("curent_inst").value;
		if( CURRENT_INST_NO=="" )
			CURRENT_INST_NO=0;
		REL_YEAR=document.getElementById("rel_year").value;
		REL_MONTH=document.getElementById("rel_month").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	
		}
	}

	else if(element=="D09" || element=="D36" || element=="D37" || element=="D38" || element=="D47" || element=="D48" || element=="D49" || element=="D50"  || element=="D51"  || element=="D52"  || element=="D53"    || element=="D55"  || element=="D56"  || element=="D59"  || element=="D60" ){
		 //alert("Hai");
		 if(document.getElementById("one_time").checked==true){
			 if(document.getElementById("other_amt_rec").value=="" || 	document.getElementById("other_amt_rec").length==0){
					alert("Enter Amount TO BE Recovered");
					return false;
				}
				else
				AMT_RECOVD_DUR_MONTH=document.getElementById("other_amt_rec").value;
			//alert(AMT_RECOVD_DUR_MONTH);
		 }
		 else 
		 {
//				LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
//				TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//				AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
//				if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
//					AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
//					else 
//						AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
//				BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
//				CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
			 
				if(document.getElementById("com_rec_amt").value=="" || 	document.getElementById("com_rec_amt").length==0){
					alert("Enter Total Amount Recovery");
					return false;
				}
				else if(document.getElementById("com_tot_inst").value=="" || 	document.getElementById("com_tot_inst").length==0){
					alert("Enter Total No.of Instalment ");
					return false;
				}
				else if(document.getElementById("com_bal_rec").value=="" || 	document.getElementById("com_bal_rec").length==0){
					alert("Enter Balance Amount TO BE Recovered ");
					return false;
				}
				else if(document.getElementById("com_cur_inst").value=="" || 	document.getElementById("com_cur_inst").length==0){
					alert("Enter Current Instalment Number ");
					return false;
				}	
				else{
					if((document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0) && document.getElementById("com_pre_month").value!="" )
					{
					AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
					AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
					}
					else {
						if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
						{
							alert("Enter Amount TO BE Recovered ");
							return false;
						}
						else
						{
						AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
						if(document.getElementById("com_dur_txt").value=="")
							AMT_RECOVD_UPTO_PRV_MONTH=0;
							else
						AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
						AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
						
						}
					}
					
					BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
					CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
					LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
					TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//					alert("BAL_INST_NO1="+BAL_INST_NO1);
//					alert("BAL_INST_NO2="+BAL_INST_NO2);
//					alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//					alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
					
					if(BAL_TO_BE_RECOVERED==0){
						BAL_INST_NO1=0;
						BAL_INST_REC_AMT1=0;
						BAL_INST_NO2=0;
						BAL_INST_REC_AMT2=0;
					}
					else  if(document.getElementById("rein_yes").checked==true){
						AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
						if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
							BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
							
							BAL_INST_NO2=1;
							BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
						//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
							BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
							}
							else{
								BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
								BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
								BAL_INST_NO2=0;
								BAL_INST_REC_AMT2=0;
							}
					}
					else {
					
						if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
							BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
							
							BAL_INST_NO2=1;
							BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
						//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
							BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
							}
							else{
								BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
							//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
								BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
								BAL_INST_NO2=0;
								BAL_INST_REC_AMT2=0;
							}
					}
//					alert("BAL_INST_NO1="+BAL_INST_NO1);
//					alert("BAL_INST_NO2="+BAL_INST_NO2);
//					alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//					alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
					
					}
				
		 }
		 //alert(AMT_RECOVD_DUR_MONTH);
	}
	else if(element=="D06" ){
		 //alert("Hai");
		 if(document.getElementById("one_time").checked==true){
			 if(document.getElementById("other_amt_rec").value=="" || 	document.getElementById("other_amt_rec").length==0){
					alert("Enter Amount TO BE Recovered");
					return false;
				}
				else
					ARR_SUBS_AMT=document.getElementById("other_amt_rec").value;
			//alert(AMT_RECOVD_DUR_MONTH);
		 }
		 else 
		 {
//				LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
//				TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//				AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
//				if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
//					AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
//					else 
//						AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
//				BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
//				CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
			 
				if(document.getElementById("com_rec_amt").value=="" || 	document.getElementById("com_rec_amt").length==0){
					alert("Enter Total Amount Recovery");
					return false;
				}
				else if(document.getElementById("com_tot_inst").value=="" || 	document.getElementById("com_tot_inst").length==0){
					alert("Enter Total No.of Instalment ");
					return false;
				}
				else if(document.getElementById("com_bal_rec").value=="" || 	document.getElementById("com_bal_rec").length==0){
					alert("Enter Balance Amount TO BE Recovered ");
					return false;
				}
				else if(document.getElementById("com_cur_inst").value=="" || 	document.getElementById("com_cur_inst").length==0){
					alert("Enter Current Instalment Number ");
					return false;
				}	
				else{
					if((document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0) && document.getElementById("com_pre_month").value!="" )
					{
					AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
					AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
					//alert(AMT_RECOVD_DUR_MONTH);
					}
					else {
						if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
						{
							alert("Enter Amount TO BE Recovered ");
							return false;
						}
						else
						{
						AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
						if(document.getElementById("com_pre_month").value=="")
							AMT_RECOVD_UPTO_PRV_MONTH=0;
							else
						AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
						AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
						
						}
					}
					
					BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
					CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
					LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
					TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//					alert("BAL_INST_NO1="+BAL_INST_NO1);
//					alert("BAL_INST_NO2="+BAL_INST_NO2);
//					alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//					alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
					
					if(BAL_TO_BE_RECOVERED==0){
						BAL_INST_NO1=0;
						BAL_INST_REC_AMT1=0;
						BAL_INST_NO2=0;
						BAL_INST_REC_AMT2=0;
					}
					else  if(document.getElementById("rein_yes").checked==true){
						AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
						if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
							BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
							
							BAL_INST_NO2=1;
							BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
						//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
							BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
							}
							else{
								BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
								BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
								BAL_INST_NO2=0;
								BAL_INST_REC_AMT2=0;
							}
					}
					else {
					
						if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
							BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
							
							BAL_INST_NO2=1;
							BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
						//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
							BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
							}
							else{
								BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
							//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
								BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
								BAL_INST_NO2=0;
								BAL_INST_REC_AMT2=0;
							}
					}
//					alert("BAL_INST_NO1="+BAL_INST_NO1);
//					alert("BAL_INST_NO2="+BAL_INST_NO2);
//					alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//					alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
					
					}
				
				ARR_SUBS_AMT=AMT_RECOVD_DUR_MONTH;
				
		 }
		// alert(AMT_RECOVD_DUR_MONTH);
	}
else if( element=="D10" ){


		
		if(document.getElementById("ins_loan_amt").value=="" || 	document.getElementById("ins_loan_amt").length==0){
			alert("Enter Loan Advance Amount ");
			return false;
		}
		else if(document.getElementById("ins_tot_inst").value=="" || 	document.getElementById("ins_tot_inst").length==0){
			alert("Enter Total No.of Instalment ");
			return false;
		}		
		else if(document.getElementById("ins_bal_rec").value=="" || 	document.getElementById("ins_bal_rec").length==0){
			alert("Enter Balance Amount TO BE Recovered ");
			return false;
		}
		else if(document.getElementById("ins_cur_inst").value=="" || 	document.getElementById("ins_cur_inst").length==0){
			alert("Enter Current Instalment Number ");
			return false;
		}	
		else{
		if((document.getElementById("ins_dur_txt").value=="" || document.getElementById("ins_dur_txt").length==0) && document.getElementById("ins_pre_month").value!="" )
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_month").value;
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
		//alert("AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH);
		}
		else {
			if(document.getElementById("ins_dur_txt").value=="" || document.getElementById("ins_dur_txt").length==0)
			{
				alert("Enter Amount TO BE Recovered ");
				return false;
			}
			else
			{
			AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_txt").value;
			if(document.getElementById("ins_pre_month").value=="")
				AMT_RECOVD_UPTO_PRV_MONTH=0;
				else
			AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			
			}
		}

		if(document.getElementById("ins_cur_inst").value>CURRENT_INST_NO){
			BAL_INST_NO1=parseInt(BAL_INST_NO1)-parseInt(1);
		//	BAL_INST_REC_AMT1=parseInt(BAL_INST_REC_AMT1)-parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
		//	BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
			
		}
		else if(document.getElementById("ins_cur_inst").value<CURRENT_INST_NO){
			BAL_INST_NO1=parseInt(BAL_INST_NO1)+parseInt(1);
		//	BAL_INST_REC_AMT1=parseInt(BAL_INST_REC_AMT1)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
			
		}
		//alert("AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH);
		BAL_TO_BE_RECOVERED=document.getElementById("ins_bal_rec").value;		
		CURRENT_INST_NO=document.getElementById("ins_cur_inst").value;
		LOAN_ADVANCE_AMOUNT=document.getElementById("ins_loan_amt").value;
		TOTAL_NO_INSTALMENTS=document.getElementById("ins_tot_inst").value;
		if(BAL_TO_BE_RECOVERED==0){
			BAL_INST_NO1=0;
			BAL_INST_REC_AMT1=0;
			BAL_INST_NO2=0;
			BAL_INST_REC_AMT2=0;
		}
		else  if(document.getElementById("rein_yes").checked==true){
			 if(document.getElementById("rec_year").value=="" || 	document.getElementById("rec_year").length==0){
				alert("Enter recovery starting year ");
				return false;
			}
			else if(document.getElementById("rec_month").value=="" || 	document.getElementById("rec_month").selectedIndex==0){
				alert("select recovery starting month ");
				return false;
			}
			else{
				
				if(document.getElementById("ins_pre_month").value=="" || document.getElementById("ins_pre_month").value==0){
				EFFECTIVE_FROM_YEAR=document.getElementById("rec_year").value;
				EFFECTIVE_FROM_MONTH=document.getElementById("rec_month").value;
				}
				else
				{
					EFFECTIVE_FROM_YEAR=0;
					EFFECTIVE_FROM_MONTH=0;
				}
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
			//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
			}
		}
		else {
			if(cmd=="add"){ 
				if(document.getElementById("rec_year").value=="" || 	document.getElementById("rec_year").selectedIndex==0){
				alert("Enter recovery starting year ");
				return false;
			}
			else if(document.getElementById("rec_month").value=="" || 	document.getElementById("rec_month").selectedIndex==0){
				alert("select recovery starting month ");
				return false;
			}
//			else{
//				EFFECTIVE_FROM_YEAR=document.getElementById("rec_year").value;
//				EFFECTIVE_FROM_MONTH=document.getElementById("rec_month").value;
//			}
			}
//			else{
//				try{
			if(document.getElementById("ins_pre_month").value=="" || document.getElementById("ins_pre_month").value==0){
				EFFECTIVE_FROM_YEAR=document.getElementById("rec_year").value;
				EFFECTIVE_FROM_MONTH=document.getElementById("rec_month").value;
				}
				else
				{
					EFFECTIVE_FROM_YEAR=0;
					EFFECTIVE_FROM_MONTH=0;
				}
//				}
//				catch(e){

//				}
//			}
			
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
					//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}

		//alert("BAL_INST_NO1="+BAL_INST_NO1);
		//alert("BAL_INST_NO2="+BAL_INST_NO2);
		//alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
		//alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
		if(CURRENT_INST_NO==0){
			AMT_RECOVD_DUR_MONTH=0;
		}
		if(EFFECTIVE_FROM_YEAR=="")
			EFFECTIVE_FROM_YEAR=0;
		if(EFFECTIVE_FROM_MONTH=="")
		EFFECTIVE_FROM_MONTH=0;
		}
		
	}
	else if(element=="D24" || element=="D26" || element=="D28" || element=="D30" || element=="D32" || element=="D34"  || element=="D35" || element=="D45" || element=="D57"  || element=="D17"){		
		if(document.getElementById("ins_loan_amt").value=="" || 	document.getElementById("ins_loan_amt").length==0){
		alert("Enter Loan Advance Amount ");
		return false;
	}
	else if(document.getElementById("ins_tot_inst").value=="" || 	document.getElementById("ins_tot_inst").length==0){
		alert("Enter Total No.of Instalment ");
		return false;
	}
	else if(document.getElementById("ins_bal_rec").value=="" || 	document.getElementById("ins_bal_rec").length==0){
		alert("Enter Balance Amount TO BE Recovered ");
		return false;
	}
	else if(document.getElementById("ins_cur_inst").value=="" || 	document.getElementById("ins_cur_inst").length==0){
		alert("Enter Current Instalment Number ");
		return false;
	}
	else{
	if((document.getElementById("ins_dur_txt").value=="" || document.getElementById("ins_dur_txt").length==0) && document.getElementById("ins_pre_month").value!="" )
	{
	AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_month").value;
	AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
	}
	else {
		if(document.getElementById("ins_dur_txt").value=="" || document.getElementById("ins_dur_txt").length==0)
		{
			alert("Enter Amount TO BE Recovered ");
			return false;
		}
		else
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_txt").value;
		if(document.getElementById("ins_pre_month").value=="")
			AMT_RECOVD_UPTO_PRV_MONTH=0;
			else
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
		AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
		
		}
	}

	if(document.getElementById("ins_cur_inst").value>CURRENT_INST_NO){
		BAL_INST_NO1=parseInt(BAL_INST_NO1)-parseInt(1);
		BAL_INST_REC_AMT1=parseInt(BAL_INST_REC_AMT1)-parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
		
	}
	else if(document.getElementById("ins_cur_inst").value<CURRENT_INST_NO){
		BAL_INST_NO1=parseInt(BAL_INST_NO1)+parseInt(1);
		BAL_INST_REC_AMT1=parseInt(BAL_INST_REC_AMT1)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
		
	}
//	alert("BAL_INST_NO1="+BAL_INST_NO1);
//	alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
	BAL_TO_BE_RECOVERED=document.getElementById("ins_bal_rec").value;		
	CURRENT_INST_NO=document.getElementById("ins_cur_inst").value;
	LOAN_ADVANCE_AMOUNT=document.getElementById("ins_loan_amt").value;
	TOTAL_NO_INSTALMENTS=document.getElementById("ins_tot_inst").value;
	if(BAL_TO_BE_RECOVERED==0){
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
	else  if(document.getElementById("rein_yes").checked==true){
		AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
		if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
			BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
			
			BAL_INST_NO2=1;
			BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
		//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
			BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
			}
			else{
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
			//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				BAL_INST_NO2=0;
				BAL_INST_REC_AMT2=0;
			}
	}
	else {
	

		if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
			BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
			
			BAL_INST_NO2=1;
			BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
			//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
			BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
			}
			else{
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				BAL_INST_NO2=0;
				BAL_INST_REC_AMT2=0;
			}
	}
	}
	}

	else if(element=="D25" || element=="D27" || element=="D29" || element=="D31" || element=="D46" || element=="D58" ){		
		if(document.getElementById("ins_loan_amt").value=="" || 	document.getElementById("ins_loan_amt").length==0){
			alert("Enter Loan Advance Amount ");
			return false;
		}
		else if(document.getElementById("ins_tot_inst").value=="" || 	document.getElementById("ins_tot_inst").length==0){
			alert("Enter Total No.of Instalment ");
			return false;
		}
		else if(document.getElementById("ins_bal_rec").value=="" || 	document.getElementById("ins_bal_rec").length==0){
			alert("Enter Balance Amount TO BE Recovered ");
			return false;
		}
		else if(document.getElementById("ins_cur_inst").value=="" || 	document.getElementById("ins_cur_inst").length==0){
			alert("Enter Current Instalment Number ");
			return false;
		}
		else{
		if((document.getElementById("ins_dur_txt").value=="" || document.getElementById("ins_dur_txt").length==0) && document.getElementById("ins_pre_month").value!="" )
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_month").value;
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
		}
		else {
			if(document.getElementById("ins_dur_txt").value=="" || document.getElementById("ins_dur_txt").length==0)
			{
				alert("Enter Amount TO BE Recovered ");
				return false;
			}
			else
			{
			AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_txt").value;
			if(document.getElementById("ins_pre_month").value=="")
				AMT_RECOVD_UPTO_PRV_MONTH=0;
				else
			AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			
			}
		}

		if(document.getElementById("ins_cur_inst").value>CURRENT_INST_NO){
			BAL_INST_NO1=parseInt(BAL_INST_NO1)-parseInt(1);
			BAL_INST_REC_AMT1=parseInt(BAL_INST_REC_AMT1)-parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
			
		}
		else if(document.getElementById("ins_cur_inst").value<CURRENT_INST_NO){
			BAL_INST_NO1=parseInt(BAL_INST_NO1)+parseInt(1);
			BAL_INST_REC_AMT1=parseInt(BAL_INST_REC_AMT1)+parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
			
		}
	//	alert("BAL_INST_NO1="+BAL_INST_NO1);
	//	alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
		BAL_TO_BE_RECOVERED=document.getElementById("ins_bal_rec").value;		
		CURRENT_INST_NO=document.getElementById("ins_cur_inst").value;
		LOAN_ADVANCE_AMOUNT=document.getElementById("ins_loan_amt").value;
		TOTAL_NO_INSTALMENTS=document.getElementById("ins_tot_inst").value;
		if(BAL_TO_BE_RECOVERED==0){
			BAL_INST_NO1=0;
			BAL_INST_REC_AMT1=0;
			BAL_INST_NO2=0;
			BAL_INST_REC_AMT2=0;
		}
		else  if(document.getElementById("rein_yes").checked==true){
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		else {
		

			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
					//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		}
		}


	else if(element=="D12" || element=="D14" || element=="D16" || element=="D19" || element=="D21" || element=="D23" ){

	
		 if(document.getElementById("hba_int_amt_advance").value=="" || 	document.getElementById("hba_int_amt_advance").length==0){
			alert("Enter Loan Advance Amount ");
			return false;
		}
		else if(document.getElementById("hba_int_tot_inst").value=="" || 	document.getElementById("hba_int_tot_inst").length==0){
			alert("Enter Total No.of Instalment ");
			return false;
		}
		else if(document.getElementById("hba_int_bal_recovered").value=="" || 	document.getElementById("hba_int_bal_recovered").length==0){
			alert("Enter Balance Amount TO BE Recovered ");
			return false;
		}
		else if(document.getElementById("hba_int_current_inst").value=="" || 	document.getElementById("hba_int_current_inst").length==0){
			alert("Enter Current Instalment Number ");
			return false;
		}
		else{
		if((document.getElementById("hba_int_dur_txt").value=="" || document.getElementById("hba_int_dur_txt").length==0) && document.getElementById("hba_int_amt_rec_pre_month").value!="" )
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("hba_int_amt_rec_dur_month").value;
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("hba_int_amt_rec_pre_month").value;
		}
		else {
			if(document.getElementById("hba_int_dur_txt").value=="" || document.getElementById("hba_int_dur_txt").length==0)
			{
				alert("Enter Amount TO BE Recovered ");
				return false;
			}
			else
			{
			AMT_RECOVD_DUR_MONTH=document.getElementById("hba_int_dur_txt").value;
			if(document.getElementById("hba_int_amt_rec_pre_month").value=="")
			AMT_RECOVD_UPTO_PRV_MONTH=0;
			else
				AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("hba_int_amt_rec_pre_month").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			}
		}
		//alert(AMT_RECOVD_DUR_MONTH);
//		HBA_TYPE=document.getElementById("hba_int_type").value;
//		ACC_HEAD_CODE=document.getElementById("hba_int_ac_head_code").value;
		HBA_TYPE="nill";
		ACC_HEAD_CODE="0";
		BAL_TO_BE_RECOVERED=document.getElementById("hba_int_bal_recovered").value;		
		CURRENT_INST_NO=document.getElementById("hba_int_current_inst").value;
		LOAN_ADVANCE_AMOUNT=document.getElementById("hba_int_amt_advance").value;
		TOTAL_NO_INSTALMENTS=document.getElementById("hba_int_tot_inst").value;
		

		
		if(BAL_TO_BE_RECOVERED==0){
			BAL_INST_NO1=0;
			BAL_INST_REC_AMT1=0;
			BAL_INST_NO2=0;
			BAL_INST_REC_AMT2=0;
		}
		else  if(document.getElementById("rein_yes").checked==true){
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
					//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		else {

//alert(AMT_TOBE_RECOVD_DUR_MONTH);
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		
		
		}
//		alert("AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH);
//		alert("BAL_INST_NO1="+BAL_INST_NO1);
//		alert("BAL_INST_NO2="+BAL_INST_NO2);
//		alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//		alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
	}
	else if(element=="D11" || element=="D13" || element=="D15" || element=="D18" || element=="D20" || element=="D22"){
	
		
//		alert("AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH);
//		alert("BAL_INST_NO1="+BAL_INST_NO1);
//		alert("BAL_INST_NO2="+BAL_INST_NO2);
//		alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//		alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
//		if(document.getElementById("hba_type").value=="" || 	document.getElementById("hba_type").length==0){
//			alert("Enter HBA Type ");
//			return false;
//		}
//		else if(document.getElementById("hba_ac_head_code").value=="" || 	document.getElementById("hba_ac_head_code").length==0){
//			alert("Enter Account Head Code ");
//			return false;
//		}
		if(document.getElementById("hba_amt_advance").value=="" || 	document.getElementById("hba_amt_advance").length==0){
			alert("Enter Loan Advance Amount ");
			return false;
		}
		else if(document.getElementById("hba_tot_inst").value=="" || 	document.getElementById("hba_tot_inst").length==0){
			alert("Enter Total No.of Instalment ");
			return false;
		}
		else if(document.getElementById("hba_bal_recovered").value=="" || 	document.getElementById("hba_bal_recovered").length==0){
			alert("Enter Balance Amount TO BE Recovered ");
			return false;
		}
		else if(document.getElementById("hba_current_inst").value=="" || 	document.getElementById("hba_current_inst").length==0){
			alert("Enter Current Instalment Number ");
			return false;
		}
		else{
		if((document.getElementById("hba_dur_txt").value=="" || document.getElementById("hba_dur_txt").length==0) && document.getElementById("hba_amt_rec_pre_month").value!="" )
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("hba_amt_rec_dur_month").value;
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("hba_amt_rec_pre_month").value;
		
		}
		else {
			if(document.getElementById("hba_dur_txt").value=="" || document.getElementById("hba_dur_txt").length==0)
			{
				alert("Enter Amount TO BE Recovered ");
				return false;
			}
			else
			{
			AMT_RECOVD_DUR_MONTH=document.getElementById("hba_dur_txt").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(document.getElementById("hba_amt_rec_pre_month").value=="")
				AMT_RECOVD_UPTO_PRV_MONTH=0;
			else
			AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("hba_amt_rec_pre_month").value;
			}
		}
		
		
		
//		HBA_TYPE=document.getElementById("hba_type").value;
//		ACC_HEAD_CODE=document.getElementById("hba_ac_head_code").value;
		HBA_TYPE="nill";
		ACC_HEAD_CODE="0";
		BAL_TO_BE_RECOVERED=document.getElementById("hba_bal_recovered").value;		
		CURRENT_INST_NO=document.getElementById("hba_current_inst").value;
		LOAN_ADVANCE_AMOUNT=document.getElementById("hba_amt_advance").value;
		TOTAL_NO_INSTALMENTS=document.getElementById("hba_tot_inst").value;
		//alert(AMT_RECOVD_DUR_MONTH);
		if(BAL_TO_BE_RECOVERED==0){
			BAL_INST_NO1=0;
			BAL_INST_REC_AMT1=0;
			BAL_INST_NO2=0;
			BAL_INST_REC_AMT2=0;
		}
		else  if(document.getElementById("rein_yes").checked==true){
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
			//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		else {
		

			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
					//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		
		}
//		alert(AMT_RECOVD_DUR_MONTH);
//		alert("AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH);
//		alert("BAL_INST_NO1="+BAL_INST_NO1);
//		alert("BAL_INST_NO2="+BAL_INST_NO2);
//		alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//		alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
	
	}
	else if(element=="D33"){

		 
		if(document.getElementById("fest_amt_advance").value=="" || 	document.getElementById("fest_amt_advance").length==0){
			alert("Enter Total Amount Instalment");
			return false;
		}
		else if(document.getElementById("fest_tot_inst").value=="" || 	document.getElementById("fest_tot_inst").length==0){
			alert("Enter Total No.of Instalment ");
			return false;
		}
		else if(document.getElementById("fest_bal_recovered").value=="" || 	document.getElementById("fest_bal_recovered").length==0){
			alert("Enter Balance Amount TO BE Recovered ");
			return false;
		}
		else if(document.getElementById("fest_current_inst").value=="" || 	document.getElementById("fest_current_inst").length==0){
			alert("Enter Current Instalment Number ");
			return false;
		}
		else{
		if((document.getElementById("fest_dur_txt").value=="" || document.getElementById("fest_dur_txt").length==0) && document.getElementById("fest_amt_rec_pre_month").value!="" )
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("fest_amt_rec_dur_month").value;
		AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("fest_amt_rec_pre_month").value;
		}
		else {
			if(document.getElementById("fest_dur_txt").value=="" || document.getElementById("fest_dur_txt").length==0)
			{
				alert("Enter Amount TO BE Recovered ");
				return false;
			}
			else
			{
				
			AMT_RECOVD_DUR_MONTH=document.getElementById("fest_dur_txt").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(document.getElementById("fest_amt_rec_pre_month").value=="")
				AMT_RECOVD_UPTO_PRV_MONTH=0;
			else
			AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("fest_amt_rec_pre_month").value;
	
			}
		}
	
		BAL_TO_BE_RECOVERED=document.getElementById("fest_bal_recovered").value;		
		CURRENT_INST_NO=document.getElementById("fest_current_inst").value;
		LOAN_ADVANCE_AMOUNT=document.getElementById("fest_amt_advance").value;
		TOTAL_NO_INSTALMENTS=document.getElementById("fest_tot_inst").value;
		if(BAL_TO_BE_RECOVERED==0){
			BAL_INST_NO1=0;
			BAL_INST_REC_AMT1=0;
			BAL_INST_NO2=0;
			BAL_INST_REC_AMT2=0;
		}
		else  if(document.getElementById("rein_yes").checked==true){
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
				//BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		else {
		

			if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
				BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
				
				BAL_INST_NO2=1;
				BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
			//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
				BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
				}
				else{
					BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
				//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
					BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
					BAL_INST_NO2=0;
					BAL_INST_REC_AMT2=0;
				}
		}
		
		}
			//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	}
//	else if(element=="D17"){	
//		
//	
//		REG_SUBS_AMT=document.getElementById("spl_reg_sub_amt").value;
//		ARR_SUBS_AMT=document.getElementById("spl_arrear_sub_amt").value;
//		ARR_SUBS_INST_NO=document.getElementById("spl_arrear_inst_no").value;
//		ARR_SUBS_TOT_INST=document.getElementById("spl_arrear_tot_inst_no").value;
//		REFUND_AMOUNT=document.getElementById("spl_refund_width").value;
//		REFUND_INST_NO=document.getElementById("spl_curent_inst").value;
//		REFUND_TOT_INST=document.getElementById("spl_tot_inst").value;		
//		REL_YEAR=document.getElementById("spl_gpf_rel_year").value;
//		REL_MONTH=document.getElementById("spl_gpf_rel_month").value;
//		GPF_IMP_1PERC_DA=document.getElementById("spl_gpf_da").value;
//		
//		
//		
//	}
//	else if(element=="D10"){
//		REG_SUBS_AMT=document.getElementById("gpf_reg_sub_amt").value;
//		ARR_SUBS_AMT=document.getElementById("gpf_arrear_sub_amt").value;
//		ARR_SUBS_INST_NO=document.getElementById("gpf_arrear_inst_no").value;
//		ARR_SUBS_TOT_INST=document.getElementById("gpf_arrear_tot_inst_no").value;
//		REFUND_AMOUNT=document.getElementById("gpf_refund_width").value;
//		REFUND_INST_NO=document.getElementById("gpf_curent_inst").value;
//		REFUND_TOT_INST=document.getElementById("gpf_tot_inst").value;		
//		REL_YEAR=document.getElementById("gpf_rel_year").value;
//		REL_MONTH=document.getElementById("gpf_rel_month").value;
//		GPF_IMP_1PERC_DA=document.getElementById("gpf_gpf_da").value;
//	}
	else if(element=="D54"){
		if(document.getElementById("prof_amt_rec").value=="" || 	document.getElementById("prof_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("prof_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
		//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	}
	else if(element=="D07"){
		if(document.getElementById("fbf_amt_rec").value=="" || 	document.getElementById("fbf_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("fbf_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
		//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	}
	else if(element=="D44"){
		if(document.getElementById("ewf_amt_rec").value=="" || 	document.getElementById("ewf_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("ewf_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
		//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	}
	else if(element=="D52"){
		if(document.getElementById("co_che_amt_rec").value=="" || 	document.getElementById("co_che_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("co_che_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
		//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	}
//	else if(element=="D53"){
//		//alert("other");
//		AMT_RECOVD_DUR_MONTH=document.getElementById("co_other_amt_rec").value;
//		//alert(AMT_TOBE_RECOVD_DUR_MONTH);
//	}
	else if(element=="D42"){
		//alert("pli");
		if(document.getElementById("pli_amt_tobe_rec").value=="" || 	document.getElementById("pli_amt_tobe_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else if(document.getElementById("pli_acc_no").value=="" || 	document.getElementById("pli_acc_no").length==0){
			alert("Enter Amount Policy Account No");
			return false;
		}
		else if(document.getElementById("pli_branch").value=="" || 	document.getElementById("pli_branch").length==0){
			alert("Enter Amount Branch");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("pli_amt_tobe_rec").value;
		PLI_ACCT_NO=document.getElementById("pli_acc_no").value;
		BRANCH=document.getElementById("pli_branch").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	
		}
	}
	else if(element=="D08"){
		if(document.getElementById("phf_amt_rec").value=="" || 	document.getElementById("phf_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("phf_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
	}
	else if(element=="D43"){
		if(document.getElementById("inc_tax_amt_rec").value=="" || 	document.getElementById("inc_tax_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("inc_tax_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	}
	}
	else if(element=="D39"){
		if(document.getElementById("lic_amt_rec").value=="" || 	document.getElementById("lic_amt_rec").length==0){
			alert("Enter Amount TO BE Recovered");
			return false;
		}
		else if(document.getElementById("lic_policy").value=="" || 	document.getElementById("lic_policy").length==0){
			alert("Enter Amount Policy Account No");
			return false;
		}
		else if(document.getElementById("lic_branch").value=="" || 	document.getElementById("lic_branch").length==0){
			alert("Enter Amount Branch");
			return false;
		}
		else{
		AMT_RECOVD_DUR_MONTH=document.getElementById("lic_amt_rec").value;
		LIC_POLICY_NO=document.getElementById("lic_policy").value;
		BRANCH=document.getElementById("lic_branch").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	
		}
	}
	else if(element=="D91" || element=="D92" || element=="D93" || element=="D94" || element=="D95"){
		 //alert("Hai");
		 if(document.getElementById("one_time").checked==true){
			 if(document.getElementById("other_amt_rec").value=="" || 	document.getElementById("other_amt_rec").length==0){
					alert("Enter Amount TO BE Recovered");
					return false;
				}
				else
				AMT_RECOVD_DUR_MONTH=document.getElementById("other_amt_rec").value;
			//alert(AMT_RECOVD_DUR_MONTH);
		 }
		 else 
		 {
//				LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
//				TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//				AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
//				if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
//					AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
//					else 
//						AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
//				BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
//				CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
			 
				if(document.getElementById("com_rec_amt").value=="" || 	document.getElementById("com_rec_amt").length==0){
					alert("Enter Total Amount Recovery");
					return false;
				}
				else if(document.getElementById("com_tot_inst").value=="" || 	document.getElementById("com_tot_inst").length==0){
					alert("Enter Total No.of Instalment ");
					return false;
				}
				else if(document.getElementById("com_bal_rec").value=="" || 	document.getElementById("com_bal_rec").length==0){
					alert("Enter Balance Amount TO BE Recovered ");
					return false;
				}
				else if(document.getElementById("com_cur_inst").value=="" || 	document.getElementById("com_cur_inst").length==0){
					alert("Enter Current Instalment Number ");
					return false;
				}	
				else{
					if((document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0) && document.getElementById("com_pre_month").value!="" )
					{
					AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_month").value;
					AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
					}
					else {
						if(document.getElementById("com_dur_txt").value=="" || document.getElementById("com_dur_txt").length==0)
						{
							alert("Enter Amount TO BE Recovered ");
							return false;
						}
						else
						{
						AMT_RECOVD_DUR_MONTH=document.getElementById("com_dur_txt").value;
						if(document.getElementById("com_dur_txt").value=="")
							AMT_RECOVD_UPTO_PRV_MONTH=0;
							else
						AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("com_pre_month").value;
						AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
						
						}
					}
					
					BAL_TO_BE_RECOVERED=document.getElementById("com_bal_rec").value;		
					CURRENT_INST_NO=document.getElementById("com_cur_inst").value;
					LOAN_ADVANCE_AMOUNT=document.getElementById("com_rec_amt").value;
					TOTAL_NO_INSTALMENTS=document.getElementById("com_tot_inst").value;
//					alert("BAL_INST_NO1="+BAL_INST_NO1);
//					alert("BAL_INST_NO2="+BAL_INST_NO2);
//					alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//					alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
					
					if(BAL_TO_BE_RECOVERED==0){
						BAL_INST_NO1=0;
						BAL_INST_REC_AMT1=0;
						BAL_INST_NO2=0;
						BAL_INST_REC_AMT2=0;
					}
					else  if(document.getElementById("rein_yes").checked==true){
						AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
						if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_RECOVD_DUR_MONTH)){
							BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_RECOVD_DUR_MONTH));
							
							BAL_INST_NO2=1;
							BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
						//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
							BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
							}
							else{
								BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
								BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_RECOVD_DUR_MONTH));
								BAL_INST_NO2=0;
								BAL_INST_REC_AMT2=0;
							}
					}
					else {
					
						if(LOAN_ADVANCE_AMOUNT!=(TOTAL_NO_INSTALMENTS*AMT_TOBE_RECOVD_DUR_MONTH)){
							BAL_INST_REC_AMT2=(LOAN_ADVANCE_AMOUNT-((TOTAL_NO_INSTALMENTS-1)*AMT_TOBE_RECOVD_DUR_MONTH));
							
							BAL_INST_NO2=1;
							BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(CURRENT_INST_NO)+parseInt(1));
						//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-((CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH)+BAL_INST_REC_AMT2));
							BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
							}
							else{
								BAL_INST_NO1=parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO);
							//	BAL_INST_REC_AMT1=(LOAN_ADVANCE_AMOUNT-(CURRENT_INST_NO*AMT_TOBE_RECOVD_DUR_MONTH));
								BAL_INST_REC_AMT1=AMT_TOBE_RECOVD_DUR_MONTH;
								BAL_INST_NO2=0;
								BAL_INST_REC_AMT2=0;
							}
					}
//					alert("BAL_INST_NO1="+BAL_INST_NO1);
//					alert("BAL_INST_NO2="+BAL_INST_NO2);
//					alert("BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1);
//					alert("BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2);
					
					}
				
		 }
		 //alert(AMT_RECOVD_DUR_MONTH);
	}
	else {
		if(element!="")
		{
		AMT_RECOVD_DUR_MONTH=document.getElementById("other_amt_rec").value;
		BAL_INST_NO1=0;
		BAL_INST_REC_AMT1=0;
		BAL_INST_NO2=0;
		BAL_INST_REC_AMT2=0;
	
		}

	}
	
	if(document.getElementById("deduc_sub_type").value=="MSD")
	{
		PAY_ELEMENT_CAPTION=document.getElementById("mis_caption").value;
		PAY_ELEMENT_CAPTION_SHORT=document.getElementById("mis_des").value;
		
	}
	REMARKS=document.getElementById("remark").value;
	
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command="+cmd+"&PAY_ELEMENT_ID="+element;
	url=url+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID+"&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH;
	url=url+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&PAY_BILL_SUBGROUP_ID="+PAY_BILL_SUBGROUP_ID+"&EMPLOYEE_ID="+EMPLOYEE_ID;
	url=url+"&LOAN_ADVANCE_AMOUNT="+LOAN_ADVANCE_AMOUNT+"&TOTAL_NO_INSTALMENTS="+TOTAL_NO_INSTALMENTS+"&AMT_RECOVD_UPTO_PRV_MONTH="+AMT_RECOVD_UPTO_PRV_MONTH+"&AMT_TOBE_RECOVD_DUR_MONTH="+AMT_TOBE_RECOVD_DUR_MONTH+"&AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH;
	url=url+"&BAL_TO_BE_RECOVERED="+BAL_TO_BE_RECOVERED+"&CURRENT_INST_NO="+CURRENT_INST_NO+"&ACC_HEAD_CODE="+ACC_HEAD_CODE;
	url=url+"&HBA_TYPE="+HBA_TYPE+"&REG_SUBS_AMT="+REG_SUBS_AMT+"&ARR_SUBS_AMT="+ARR_SUBS_AMT;
	url=url+"&ARR_SUBS_INST_NO="+ARR_SUBS_INST_NO+"&ARR_SUBS_TOT_INST="+ARR_SUBS_TOT_INST+"&REFUND_AMOUNT="+REFUND_AMOUNT;
	url=url+"&REFUND_INST_NO="+REFUND_INST_NO+"&REFUND_TOT_INST="+REFUND_TOT_INST+"&REL_YEAR="+REL_YEAR;
	url=url+"&REL_MONTH="+REL_MONTH+"&GPF_IMP_1PERC_DA="+GPF_IMP_1PERC_DA+"&PLI_ACCT_NO="+PLI_ACCT_NO+"&LIC_POLICY_NO="+LIC_POLICY_NO+"&BRANCH="+BRANCH+"&REMARKS="+REMARKS+"&OFFICE_ID="+OFFICE_ID;
	url=url+"&PAY_ELEMENT_CAPTION="+PAY_ELEMENT_CAPTION+"&PAY_ELEMENT_CAPTION_SHORT="+PAY_ELEMENT_CAPTION_SHORT+"&deduc_sub_type="+deduc_sub_type+"&flow_id="+flow_id+"&flag="+flag;
	url=url+"&BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1+"&BAL_INST_NO1="+BAL_INST_NO1+"&BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2+"&BAL_INST_NO2="+BAL_INST_NO2;
	url=url+"&EFFECTIVE_FROM_YEAR="+EFFECTIVE_FROM_YEAR+"&EFFECTIVE_FROM_MONTH="+EFFECTIVE_FROM_MONTH;
	//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	//alert(url);
	if(cmd=="delete"){
		apprise('Are You Confirm to Delete this Record?', {'verify':true}, function(r)
			    {
			    if(r)
			        {
			    	var req=getTransport();
			        req.open("POST",url,true);
			        req.onreadystatechange=function()
			        {
			            processResponse(req);
			        };
			        req.send(null);
			        }
			    else
			        {
			      
			        }
			    });
	}
	else{
		
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
	}
	}
}
	
function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("syear").value=year;
	 loadMonth();
	 hide_details();
}

function hide_details(){
	// alert("welcome");
	// pay_group="";
	// pay_sub_value="";
	
	 document.getElementById("remark").value="";
	 
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	 
	 document.getElementById("hand_group").style.display='none';
	 document.getElementById("hba_group").style.display='none';
	 document.getElementById("festival_group").style.display='none';
	 document.getElementById("spl_group").style.display='none';
	 document.getElementById("prof_tax").style.display='none';
	 document.getElementById("fbf_group").style.display='none';
	 document.getElementById("pli_group").style.display='none';
	 document.getElementById("phf_group").style.display='none';	 
	 document.getElementById("mis").style.display='none';
	 document.getElementById("spf_standared").style.display='none';
	 document.getElementById("ins_check").style.display='none';
	 document.getElementById("gpf_mod").style.display='none';
	 document.getElementById("rec").style.display='none';
		var select=document.getElementById("ins_dur_month");
		
	    var child=select.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	select.removeChild(child[c]);
	    }
	    
		var select=document.getElementById("fest_amt_rec_dur_month");
		
	    var child=select.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	select.removeChild(child[c]);
	    }
	    var select=document.getElementById("hba_amt_rec_dur_month");
		
	    var child=select.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	select.removeChild(child[c]);
	    }
	 	
		var select=document.getElementById("hba_int_amt_rec_dur_month");
						
					    var child=select.childNodes;
					    for(var c=child.length-1;c>=1;c--)
					    {
					    	select.removeChild(child[c]);
					    }
						var select=document.getElementById("com_dur_month");
						
					    var child=select.childNodes;
					    for(var c=child.length-1;c>=1;c--)
					    {
					    	select.removeChild(child[c]);
					    }
					
	var deduc_sub_type=document.getElementById("deduc_sub_type").value;
	var element=document.getElementById("deduc_ele").value;
	
	
	 document.getElementById("ins_dur_txt").style.display='none';
	 document.getElementById("com_dur_txt").style.display='none';
	 document.getElementById("hba_dur_txt").style.display='none';
	 document.getElementById("hba_int_dur_txt").style.display='none';
	 document.getElementById("fest_dur_txt").style.display='none';

//alert(element);
	if(deduc_sub_type=="MSD" ){
		 document.getElementById("mis").style.display='';
		 document.getElementById("ins_check").style.display='';
		 document.getElementById("one_time").checked=true;
		 ded_type_change();
		 
	}
//	else if(element=="D02"){
//		 document.getElementById("spf_standared").style.display='';
//		 document.getElementById("D02").style.display='';
//		 document.getElementById("D03").style.display='none';
//	}
	else if(element=="D10" ){
	 document.getElementById("hand_group").style.display='';	
	document.getElementById("installment").style.display='';
	document.getElementById("common_rec").style.display='none';
	document.getElementById("rec").style.display='';
	 var dt=new Date();
	 var year=dt.getFullYear();
	 var month=dt.getMonth();
	
	 document.getElementById("rec_year").value=year;
	 document.getElementById("rec_month").value=parseInt(month)+1;
	}
	else if(element=="D24" || element=="D26" || element=="D28" || element=="D30" || element=="D32"  || element=="D34"  || element=="D35" || element=="D45" || element=="D57" ||   element=="D17"){
		document.getElementById("hand_group").style.display='';	
		document.getElementById("installment").style.display='';
		document.getElementById("common_rec").style.display='none';
	}
	else if(element=="D25" || element=="D27" || element=="D29" || element=="D31" || element=="D46" || element=="D58" ){
		document.getElementById("hand_group").style.display='';	
		document.getElementById("installment").style.display='';
		document.getElementById("common_rec").style.display='none';
	}

	else if(element=="D11" || element=="D13" || element=="D15" || element=="D18" || element=="D20" || element=="D22" ){
		//alert("Hello");
		document.getElementById("hba_group").style.display='';
		document.getElementById("hba").style.display='';
		document.getElementById("hba_interest").style.display='none';
	}
	else if(element=="D12" || element=="D14" || element=="D16" || element=="D19" || element=="D21" || element=="D23"){
		document.getElementById("hba_group").style.display='';
		document.getElementById("hba").style.display='none';
		document.getElementById("hba_interest").style.display='';
	}
	else if(element=="D33"){
		document.getElementById("festival_group").style.display='';
		document.getElementById("festival").style.display='';
	}
//	else if(element=="D17"){
//		document.getElementById("spl_group").style.display='';
//		document.getElementById("spl_pf").style.display='';
//		document.getElementById("gpf").style.display='none';
//	}
//	else if(element=="D10" ){
//		document.getElementById("spl_group").style.display='';
//		document.getElementById("spl_pf").style.display='none';
//		document.getElementById("gpf").style.display='';
//	}
	else if(element=="D54"){
		document.getElementById("prof_tax").style.display='';
		document.getElementById("prof").style.display='';
	}
	else if(element=="D07"){
		document.getElementById("fbf_group").style.display='';
		document.getElementById("fbf").style.display='';
		document.getElementById("ewf").style.display='none';
		document.getElementById("co_chennai").style.display='none';
		document.getElementById("co_other").style.display='none';
	}
	else if(element=="D44"){
		document.getElementById("fbf_group").style.display='';
		document.getElementById("fbf").style.display='none';
		document.getElementById("ewf").style.display='';
		document.getElementById("co_chennai").style.display='none';
		document.getElementById("co_other").style.display='none';
	}
//	else if(element=="D52"){
//		document.getElementById("fbf_group").style.display='';
//		document.getElementById("fbf").style.display='none';
//		document.getElementById("ewf").style.display='none';
//		document.getElementById("co_chennai").style.display='';
//		document.getElementById("co_other").style.display='none';
//	}
//	else if(element=="D53"){
//		document.getElementById("fbf_group").style.display='';
//		document.getElementById("fbf").style.display='none';
//		document.getElementById("ewf").style.display='none';
//		document.getElementById("co_chennai").style.display='none';
//		document.getElementById("co_other").style.display='';
//	}
	else if(element=="D42"){
		document.getElementById("pli_group").style.display='';
		document.getElementById("pli").style.display='';
	}
	else if(element=="D08"){
		document.getElementById("phf_group").style.display='';
		document.getElementById("phf").style.display='';
		document.getElementById("inc_tax").style.display='none';
		document.getElementById("lic").style.display='none';
		document.getElementById("others").style.display='none';
	}
	else if(element=="D43"){
		document.getElementById("phf_group").style.display='';
		document.getElementById("phf").style.display='none';
		document.getElementById("inc_tax").style.display='';
		document.getElementById("lic").style.display='none';
		document.getElementById("others").style.display='none';
	}
	else if(element=="D39"){
		document.getElementById("phf_group").style.display='';
		document.getElementById("phf").style.display='none';
		document.getElementById("inc_tax").style.display='none';
		document.getElementById("lic").style.display='';
		document.getElementById("others").style.display='none';
	}
	else if(element=="D02" ){

		document.getElementById("hand_group").style.display='';
		document.getElementById("installment").style.display='none';
		document.getElementById("common_rec").style.display='';
	}
	else if( element=="D03" || element=="D04" ){
		
		document.getElementById("arrear").style.display='';
		 document.getElementById("spf_standared").style.display='';
	}
	else if(element=="D09" || element=="D36" || element=="D37" || element=="D38" || element=="D47" || element=="D48" || element=="D49" || element=="D50"  || element=="D51"  || element=="D52"  || element=="D53"    || element=="D55"  || element=="D56"  || element=="D59"  || element=="D60" || element=="D06"){
		 document.getElementById("ins_check").style.display='';
		 document.getElementById("one_time").checked=true;
		 ded_type_change();
	}

	
	else{
		if(element!=""){
		document.getElementById("phf_group").style.display='';
		document.getElementById("phf").style.display='none';
		document.getElementById("inc_tax").style.display='none';
		document.getElementById("lic").style.display='none';
		document.getElementById("others").style.display='';
		}
	}
	check_to_be=0;
	LOAN_ADVANCE_AMOUNT=0;
	TOTAL_NO_INSTALMENTS=0;
	AMT_RECOVD_UPTO_PRV_MONTH=0;
	AMT_TOBE_RECOVD_DUR_MONTH=0;
	AMT_RECOVD_DUR_MONTH=0;
	BAL_TO_BE_RECOVERED=0;
	CURRENT_INST_NO=0;
	ACC_HEAD_CODE=0;
	HBA_TYPE="nil";
	REG_SUBS_AMT=0;
	ARR_SUBS_AMT=0;
	ARR_SUBS_INST_NO=0;
	ARR_SUBS_TOT_INST=0;
	REFUND_AMOUNT=0;
	REFUND_INST_NO=0;	
	REFUND_TOT_INST=0;
	REL_YEAR=0;
	REL_MONTH=0;
	GPF_IMP_1PERC_DA=0;
	PLI_ACCT_NO="nil";
	LIC_POLICY_NO="nil";
	BRANCH="nil";
	REMARKS="nil";
	PAY_ELEMENT_CAPTION="nil";
	PAY_ELEMENT_CAPTION_SHORT="nil";
	BAL_INST_NO1=0;
	BAL_INST_REC_AMT1=0;
	BAL_INST_NO2=0;
	BAL_INST_REC_AMT2=0;
	rentState=0;
//alert(element);
	if(element!="")
	ExistDetails();
	
}
function ded_type_change(){
	//Change Deduction type installment based or One time Recovery.its only for non-standard deduction.
	if(document.getElementById("one_time").checked==true){
		// if one time is checked then come to this block
		document.getElementById("phf_group").style.display='';
		document.getElementById("phf").style.display='none';
		document.getElementById("inc_tax").style.display='none';
		document.getElementById("lic").style.display='none';
		document.getElementById("others").style.display='';
		document.getElementById("hand_group").style.display='none';
	}
	else{
		// if Recovery is installment based then come to this block, 
		document.getElementById("phf_group").style.display='none';
		document.getElementById("hand_group").style.display='';
		document.getElementById("installment").style.display='none';
		document.getElementById("common_rec").style.display='';
	}
		
}
function filter_real(evt,item,n,pre)
{
         var charCode = (evt.which) ? evt.which : evt.keyCode
        // allow "." for one time 
         if(charCode==46)
         {
                        //	csscody.alert("Position of . "+item.value.indexOf("."));
                                if(item.value.indexOf(".")<0)	return (item.value.length>0)?true:false;
                                else return false;
         }
         if (!(charCode > 31 && (charCode < 48 || charCode > 57)))
         {
                // to avoid over flow
                        if(item.value.indexOf(".")<0)
                        {
        //			csscody.alert("Length without . ="+item.value.length);
                                return (item.value.length<n)?true:false;
                        }
                        if(item.value.indexOf(".")>0)
                        {
                        //	csscody.alert("precision count ="+item.value.split(".")[1].length);
                                if(item.value.split(".")[1].length<pre) return true;
                                else return false;
                        }
                        return false;
        }else
        {
                        return false;
        }
}
function numbersonly1(e,t)
{
     var unicode=e.charCode? e.charCode : e.keyCode;
     if(unicode==13)
      {
        try{t.blur();}catch(e){}
        return true;
      
      }
      if (unicode!=8 && unicode !=9  )
      {
          if (unicode<48||unicode>57 ) 
              return false; 
      }
}

//calculate installment amount
function calculate_intamt(instamt,tot,cur,loan_amount,bal_amt,pre_month,instno){
	
	var loanamt=document.getElementById(loan_amount).value;
	var installment_no=document.getElementById(instno).value;
	var installamt=document.getElementById(instamt).value;
	


	if(loanamt!=""){
		if(installamt!=""){
			if(installment_no!=""){

				var newinstamt="";
				loanamt=parseInt(loanamt);
				installment_no=parseInt(installment_no);
				installamt=parseInt(installamt);
				newinstamt=loanamt/installamt;
				newinstamt=parseInt(newinstamt);
			
				if(newinstamt==installment_no){
					cur_inst2(instamt,tot,cur,loan_amount,bal_amt,pre_month);
				}
				else
				{
					alert("Check Your Installment Details");
					
					document.getElementById(instamt).value="";
					document.getElementById(pre_month).value="";
					document.getElementById(bal_amt).value="";
					document.getElementById(cur).value="";
					document.getElementById(tot).value="";
					return false;
				}
				
			}
			else
				alert("Enter Total Installment Amount");
		}
		else
		{
			alert("Enter Installment Amount");
		}
	}
	else{
		alert("Enter Loan Advance Amount");
	}
//	if(installment_no!=0 && loanamt!=0){
//		var amt=loanamt%installment_no;
//		
//		amt=parseInt(amt);
//		if(amt==0){
//			document.getElementById(instamt).value=parseInt(loanamt/installment_no);
//			if(loanamt<=(parseInt(loanamt/installment_no)))
//			{
//				alert("Your Installment Amount Exceeds the Loan Advance Amount");
//				document.getElementById(instamt).value="";
//				document.getElementById(pre_month).value="";
//				document.getElementById(bal_amt).value="";
//				document.getElementById(cur).value="";
//				document.getElementById(tot).value="";
//				return false;
//			}
//			else
//			cur_inst2(instamt,tot,cur,loan_amount,bal_amt,pre_month);
//		}
//		else
//		{
//			document.getElementById(instamt).value="";
//			document.getElementById(pre_month).value="";
//			document.getElementById(bal_amt).value="";
//			document.getElementById(cur).value="";
//			document.getElementById(tot).value="";
//			return false;
//		}
//		
//		
//		
//	}
//	
//	
}
//Re-initialize Deduction Values for the particular Employee.
function re_initial()
{
	if(document.getElementById("rein_yes").checked==true){
		//if Re-initialize is "YES" then come to this block 
		if(element=="D10"){
			document.getElementById("rec").style.display='';

			 document.getElementById("ins_loan_amt").value="";
			 document.getElementById("ins_tot_inst").value="";
			 document.getElementById("ins_pre_month").value="";
			 document.getElementById("ins_dur_month").selectedIndex=0;
			 document.getElementById("ins_tot_amt").value="";
			 document.getElementById("ins_cur_inst").value="";
			 document.getElementById("ins_bal_rec").value="";	
			 document.getElementById("ins_dur_txt").value="";	
			 var dt=new Date();
			 var year=dt.getFullYear();
			 var month=dt.getMonth();
			
			 document.getElementById("rec_year").value=year;
			 document.getElementById("rec_month").value=parseInt(month)+1;
			 document.getElementById("rec_year").disabled=false;
			 document.getElementById("rec_month").disabled=false;
				document.getElementById("ins_loan_amt").disabled=false;
		   		 document.getElementById("ins_tot_inst").disabled=false;
		   		document.getElementById("ins_dur_month").style.display='none';
		   		document.getElementById("ins_dur_txt").style.display='';
			
		}
		else if(element=="D24" ||  element=="D26" || element=="D28" || element=="D30" || element=="D32" || element=="D34"  || element=="D35" || element=="D45" || element=="D57" ||  element=="D17" || element=="D25" || element=="D27" || element=="D29" || element=="D31" || element=="D46" || element=="D58"){
		 document.getElementById("ins_loan_amt").value="";
		 document.getElementById("ins_tot_inst").value="";
		 document.getElementById("ins_pre_month").value="";
		 document.getElementById("ins_dur_month").selectedIndex=0;
		 document.getElementById("ins_tot_amt").value="";
		 document.getElementById("ins_cur_inst").value="";
		 document.getElementById("ins_bal_rec").value="";	
		 document.getElementById("ins_dur_txt").value="";	
	
	  
	
			document.getElementById("ins_loan_amt").disabled=false;
	   		 document.getElementById("ins_tot_inst").disabled=false;
	   		document.getElementById("ins_dur_month").style.display='none';
	   		document.getElementById("ins_dur_txt").style.display='';

		}
		else if(element=="D12" || element=="D14" || element=="D16" || element=="D19" || element=="D21" || element=="D23" ){
			document.getElementById("hba_int_type").value="";
			document.getElementById("hba_int_ac_head_code").value="";
			document.getElementById("hba_int_amt_advance").value="";
		 	document.getElementById("hba_int_tot_inst").value="";
		 	document.getElementById("hba_int_amt_rec_pre_month").value="";
		 	document.getElementById("hba_int_amt_rec_dur_month").value=0;
		 	document.getElementById("hba_int_bal_recovered").value="";
			document.getElementById("hba_int_current_inst").value="";
			document.getElementById("hba_int_total_amt").value="";
			document.getElementById("hba_int_type").disabled=false;
			document.getElementById("hba_int_ac_head_code").disabled=false;
			document.getElementById("hba_int_amt_advance").disabled=false;
		 	document.getElementById("hba_int_tot_inst").disabled=false;
		 	document.getElementById("hba_int_amt_rec_pre_month").disabled=false;
			document.getElementById("hba_int_current_inst").disabled=false;
			document.getElementById("hba_int_amt_rec_dur_month").style.display='none';
	   		document.getElementById("hba_int_dur_txt").style.display='';
	  	
	   		document.getElementById("hba_int_dur_txt").value="";
	
		}
		else if(element=="D11" || element=="D13" || element=="D15" || element=="D18" || element=="D20" || element=="D22"){
			
			document.getElementById("hba_type").value="";
			document.getElementById("hba_ac_head_code").value="";
			document.getElementById("hba_amt_advance").value="";
			document.getElementById("hba_tot_inst").value="";
			document.getElementById("hba_amt_rec_pre_month").value="";
			document.getElementById("hba_amt_rec_dur_month").value="";
			document.getElementById("hba_bal_recovered").value="";
		 	document.getElementById("hba_current_inst").value="";
			document.getElementById("hba_total_amt").value="";
			document.getElementById("hba_type").disabled=false;
			document.getElementById("hba_ac_head_code").disabled=false;
			document.getElementById("hba_amt_advance").disabled=false;
			document.getElementById("hba_tot_inst").disabled=false;
			document.getElementById("hba_amt_rec_pre_month").disabled=false;
		 	document.getElementById("hba_current_inst").disabled=false;
			document.getElementById("hba_amt_rec_dur_month").style.display='none';
	   		document.getElementById("hba_dur_txt").style.display='';
		}
		else if(element=="D33"){
			 document.getElementById("fest_amt_advance").value="";
			 document.getElementById("fest_tot_inst").value="";
			 document.getElementById("fest_amt_rec_pre_month").value="";
			 document.getElementById("fest_amt_rec_dur_month").value="";
			 document.getElementById("fest_bal_recovered").value="";
			 document.getElementById("fest_current_inst").value="";	
			 document.getElementById("fest_total_amt").value="";	
			 
			 document.getElementById("fest_amt_advance").disabled=false;
			 document.getElementById("fest_tot_inst").disabled=false;
			 document.getElementById("fest_amt_rec_pre_month").disabled=false;
			 document.getElementById("fest_amt_rec_dur_month").disabled=false;
		
			 document.getElementById("fest_current_inst").disabled=false;
			 	document.getElementById("fest_amt_rec_dur_month").style.display='none';
		   		document.getElementById("fest_dur_txt").style.display='';
		   	 document.getElementById("fest_dur_txt").value="";
		}
	}
	else{
	
		if(element=="D10"){
			var year=document.getElementById("syear").value;
			var month=document.getElementById("smonth").value;
			var eff_year=document.getElementById("rec_year").value;
			var eff_month=document.getElementById("rec_month").value;
			year = parseInt(year);
			month = parseInt(month);
			eff_year = parseInt(eff_year);
			eff_month = parseInt(eff_month);
			if(year==eff_year && month<eff_month && CURRENT_INST_NO==0){
				
				 document.getElementById("rec_year").value=EFFECTIVE_FROM_YEAR;
				 document.getElementById("rec_month").value=EFFECTIVE_FROM_MONTH;
						document.getElementById("rec").style.display='';
						 document.getElementById("rec_year").disabled=false;
						 document.getElementById("rec_month").disabled=false;
				
			}
			else if(year<eff_year && CURRENT_INST_NO==0){
				
		
				 document.getElementById("rec_year").value=EFFECTIVE_FROM_YEAR;
				 document.getElementById("rec_month").value=EFFECTIVE_FROM_MONTH;
						document.getElementById("rec").style.display='';
						 document.getElementById("rec_year").disabled=false;
						 document.getElementById("rec_month").disabled=false;
				
			}
	
			else{
				 document.getElementById("rec_year").value="";
				 document.getElementById("rec_month").selectedIndex=0;
				document.getElementById("rec").style.display='none';
				 document.getElementById("rec_year").disabled=true;
				 document.getElementById("rec_month").disabled=true;
			}
			document.getElementById("ins_loan_amt").disabled=true;
	  		 document.getElementById("ins_tot_inst").disabled=true;
	  		document.getElementById("ins_dur_month").style.display='';
	  		document.getElementById("ins_dur_txt").style.display='none';
	  		document.getElementById("ins_dur_txt").value="";
	  		document.getElementById("ins_loan_amt").value=LOAN_ADVANCE_AMOUNT;
			 document.getElementById("ins_tot_inst").value=TOTAL_NO_INSTALMENTS;
			 document.getElementById("ins_dur_txt").value="";


			
			 
				var select=document.getElementById("ins_dur_month");
				
			    var child=select.childNodes;
			    for(var c=child.length-1;c>=1;c--)
			    {
			    	select.removeChild(child[c]);
			    }
				 var opt =document.createElement("option"); 
		            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
		            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
		            opt.appendChild(text);
		          select.appendChild(opt);	
		          
			 document.getElementById("ins_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
			 document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
			 document.getElementById("ins_bal_rec").value=BAL_TO_BE_RECOVERED;
			 document.getElementById("ins_cur_inst").value=CURRENT_INST_NO;	
			
			 document.getElementById("ins_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
			// alert((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO)));
//			if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
					
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
			            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
			            opt.appendChild(text);
			          select.appendChild(opt);
//					}
				
		}
		//if Re-initialize is "NO" than come to this block 
		else if(element=="D24" ||  element=="D26" || element=="D28" || element=="D30" || element=="D32" || element=="D34"  || element=="D35" || element=="D45" || element=="D57" ||  element=="D17" || element=="D25" || element=="D27" || element=="D29" || element=="D31" || element=="D46" || element=="D58"){
		document.getElementById("ins_loan_amt").disabled=true;
  		 document.getElementById("ins_tot_inst").disabled=true;
  		document.getElementById("ins_dur_month").style.display='';
  		document.getElementById("ins_dur_txt").style.display='none';
  		document.getElementById("ins_dur_txt").value="";
  		document.getElementById("ins_loan_amt").value=LOAN_ADVANCE_AMOUNT;
		 document.getElementById("ins_tot_inst").value=TOTAL_NO_INSTALMENTS;
		 document.getElementById("ins_dur_txt").value="";
		 document.getElementById("rec_year").value=EFFECTIVE_FROM_YEAR;
		 document.getElementById("rec_month").value=EFFECTIVE_FROM_MONTH;
		 document.getElementById("rec_year").disabled=true;
		 document.getElementById("rec_month").disabled=true;
	 		document.getElementById("rec").style.display='none';
			 document.getElementById("rec_year").value=0;
			 document.getElementById("rec_month").selectedIndex=0;
		 
			var select=document.getElementById("ins_dur_month");
			
		    var child=select.childNodes;
		    for(var c=child.length-1;c>=1;c--)
		    {
		    	select.removeChild(child[c]);
		    }
			 var opt =document.createElement("option"); 
	            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
	            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
	            opt.appendChild(text);
	          select.appendChild(opt);	
	          
		 document.getElementById("ins_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
		 document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
		 document.getElementById("ins_bal_rec").value=BAL_TO_BE_RECOVERED;
		 document.getElementById("ins_cur_inst").value=CURRENT_INST_NO;	
		
		 document.getElementById("ins_tot_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
		// alert((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO)));
//		if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
				
				 var opt =document.createElement("option"); 
		            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
		            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
		            opt.appendChild(text);
		          select.appendChild(opt);
//				}
			
	}
		else if(element=="D12" || element=="D14" || element=="D16" || element=="D19" || element=="D21" || element=="D23" ){
			document.getElementById("hba_int_type").value=HBA_TYPE;
			document.getElementById("hba_int_ac_head_code").value=ACC_HEAD_CODE;
			document.getElementById("hba_int_amt_advance").value=LOAN_ADVANCE_AMOUNT;
		 	document.getElementById("hba_int_tot_inst").value=TOTAL_NO_INSTALMENTS;
		 	document.getElementById("hba_int_amt_rec_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
		 	
var select=document.getElementById("hba_int_amt_rec_dur_month");
			
		    var child=select.childNodes;
		    for(var c=child.length-1;c>=1;c--)
		    {
		    	select.removeChild(child[c]);
		    }
			 var opt =document.createElement("option"); 
	            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
	            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
	            opt.appendChild(text);
	            select.appendChild(opt);	
			
			
		 	document.getElementById("hba_int_amt_rec_dur_month").value=AMT_RECOVD_DUR_MONTH;
		 	document.getElementById("hba_int_bal_recovered").value=BAL_TO_BE_RECOVERED;
			document.getElementById("hba_int_current_inst").value=CURRENT_INST_NO;
		 	 document.getElementById("hba_int_total_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
//		 	if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
				
				 var opt =document.createElement("option"); 
		            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
		            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
		            opt.appendChild(text);
		          select.appendChild(opt);
//				}
		 	
			document.getElementById("hba_int_type").disabled=true;
			document.getElementById("hba_int_ac_head_code").disabled=true;
			document.getElementById("hba_int_amt_advance").disabled=true;
		 	document.getElementById("hba_int_tot_inst").disabled=true;
		 	document.getElementById("hba_int_amt_rec_pre_month").disabled=true;
			document.getElementById("hba_int_current_inst").disabled=true;
	  		document.getElementById("hba_int_amt_rec_dur_month").style.display='';
	   		document.getElementById("hba_int_dur_txt").style.display='none';
	   		document.getElementById("hba_int_dur_txt").value="";
	   		
		}
		else if(element=="D11" || element=="D13" || element=="D15" || element=="D18" || element=="D20" || element=="D22"){
			document.getElementById("hba_type").value=HBA_TYPE;
			document.getElementById("hba_ac_head_code").value=ACC_HEAD_CODE;
			document.getElementById("hba_amt_advance").value=LOAN_ADVANCE_AMOUNT;
			document.getElementById("hba_tot_inst").value=TOTAL_NO_INSTALMENTS;
			document.getElementById("hba_amt_rec_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
			
		 	
			var select=document.getElementById("hba_amt_rec_dur_month");
							
						    var child=select.childNodes;
						    for(var c=child.length-1;c>=1;c--)
						    {
						    	select.removeChild(child[c]);
						    }
							 var opt =document.createElement("option"); 
					            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
					            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
					            opt.appendChild(text);
					            select.appendChild(opt);	
							
			document.getElementById("hba_amt_rec_dur_month").value=AMT_RECOVD_DUR_MONTH;
			document.getElementById("hba_bal_recovered").value=BAL_TO_BE_RECOVERED;
		 	document.getElementById("hba_current_inst").value=CURRENT_INST_NO;	
		 	 document.getElementById("hba_total_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
			//alert(AMT_TOBE_RECOVD_DUR_MONTH);
//		 	if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
				
				 var opt =document.createElement("option"); 
		            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
		            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
		            opt.appendChild(text);
		          select.appendChild(opt);
//				}
		 	
		 	document.getElementById("hba_type").disabled=true;
			document.getElementById("hba_ac_head_code").disabled=true;
			document.getElementById("hba_amt_advance").disabled=true;
			document.getElementById("hba_tot_inst").disabled=true;
			document.getElementById("hba_amt_rec_pre_month").disabled=true;
		 	document.getElementById("hba_current_inst").disabled=true;
		 	document.getElementById("hba_amt_rec_dur_month").style.display='';
		 	document.getElementById("hba_dur_txt").style.display='none';
	   		document.getElementById("hba_dur_txt").value="";
			
		}
		else if(element=="D33"){
			 document.getElementById("fest_amt_advance").value=LOAN_ADVANCE_AMOUNT;
			 document.getElementById("fest_tot_inst").value=TOTAL_NO_INSTALMENTS;
			 document.getElementById("fest_amt_rec_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
			 
				var select=document.getElementById("fest_amt_rec_dur_month");
				
			    var child=select.childNodes;
			    for(var c=child.length-1;c>=1;c--)
			    {
			    	select.removeChild(child[c]);
			    }
				 var opt =document.createElement("option"); 
		            var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
		            opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
		            opt.appendChild(text);
		            select.appendChild(opt);	
			 document.getElementById("fest_amt_rec_dur_month").value=AMT_RECOVD_DUR_MONTH;
			 document.getElementById("fest_bal_recovered").value=BAL_TO_BE_RECOVERED;
			 document.getElementById("fest_current_inst").value=CURRENT_INST_NO;	
			 document.getElementById("fest_total_amt").value=parseInt(AMT_RECOVD_DUR_MONTH)+parseInt(AMT_RECOVD_UPTO_PRV_MONTH);
				//alert(AMT_TOBE_RECOVD_DUR_MONTH);
//				if((parseInt(TOTAL_NO_INSTALMENTS)-parseInt(CURRENT_INST_NO))<=5){ 
					
					 var opt =document.createElement("option"); 
			            var text=document.createTextNode( parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
			            opt.setAttribute("value",parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
			            opt.appendChild(text);
			          select.appendChild(opt);
//					}
	
				 document.getElementById("fest_amt_advance").disabled=true;
				 document.getElementById("fest_tot_inst").disabled=true;
				 document.getElementById("fest_amt_rec_pre_month").disabled=true;
				 document.getElementById("fest_amt_rec_dur_month").disabled=false;		
				 document.getElementById("fest_current_inst").disabled=true;
					document.getElementById("fest_amt_rec_dur_month").style.display='';
			   		document.getElementById("fest_dur_txt").style.display='none';
			   	 document.getElementById("fest_dur_txt").value="";
		}
	}
	
}
function checkgradepay_RentRecovery(){
	var  element1= document.getElementById("deduc_ele").value;
	//alert(element1);
	 if(element1=="D09"){
	

	var emp_id=document.getElementById("txtEmployeeid").value;

   
var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=checkgradepay&emp_id="+emp_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	 }
	 else
		 hide_details();
}
