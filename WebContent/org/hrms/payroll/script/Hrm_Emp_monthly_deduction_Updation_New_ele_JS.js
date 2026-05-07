var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var rentState=0;
var check_to_be=0;
var LOAN_ADVANCE_AMOUNT=0,TOTAL_NO_INSTALMENTS=0,AMT_RECOVD_UPTO_PRV_MONTH=0,AMT_TOBE_RECOVD_DUR_MONTH=0,AMT_RECOVD_DUR_MONTH=0;
var BAL_TO_BE_RECOVERED=0,CURRENT_INST_NO=0,ACC_HEAD_CODE=0,HBA_TYPE="";
var REG_SUBS_AMT=0,ARR_SUBS_AMT=0,ARR_SUBS_INST_NO=0,ARR_SUBS_TOT_INST=0,REFUND_AMOUNT=0,REFUND_INST_NO=0;	
var REFUND_TOT_INST=0,REL_YEAR=0,REL_MONTH=0,GPF_IMP_1PERC_DA=0,PLI_ACCT_NO="",LIC_POLICY_NO="",BRANCH="",REMARKS="";
var PAY_ELEMENT_CAPTION="",PAY_ELEMENT_CAPTION_SHORT="";
var EFFECTIVE_FROM_YEAR=0,EFFECTIVE_FROM_MONTH=0,SANCTION_AMT=0;
var BAL_INST_NO1=0;
var BAL_INST_REC_AMT1=0;
var BAL_INST_NO2=0;
var BAL_INST_REC_AMT2=0;
var pay_group="";
var pay_sub_value="";
var EMPLOYEE_TYPE="";
//*************************************** Request **********************************************************************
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


//********************************** Get Response From Servlet *****************************************************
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
	            	    	
	            	    	
	            	  
	            	    	 clearrows();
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
	            	    	
	            	    	
	            	    	 clearrows();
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
	            	    	
	            	    	 clearrows();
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
	            	    	
	            	    	 clearrows();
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
	            	  // alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record validated Successfully");
	            	    	clearrows();
	            	    	
	
	               	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              
	           
	              else if(command=="empcheck"){
	            	  
	            	  document.getElementById("emp_name").value="";
	            	  document.getElementById("desg_name").value=""; 
	            	  try{
	            	  var pay_subgroup_id=document.getElementById("pay_subgroup_id");
	            	  var child=pay_subgroup_id.childNodes;
	            	  pay_subgroup_id.removeChild(child[0]);
	            	    
	            	  var pay_subgroup_id=document.getElementById("pay_group_id");
	            	  var child=pay_subgroup_id.childNodes;
	            	  pay_subgroup_id.removeChild(child[0]);
	                  
	            	  var pay_subgroup_id=document.getElementById("pay_process_id");
	            	  var child=pay_subgroup_id.childNodes;
	            	  pay_subgroup_id.removeChild(child[0]);
	            	  }
	            	  catch(e){
	            	  }

	            	  loadEmployee(baseresponse);
	                     
	            	
	            		
	            			
	            		 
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
//****************************** Start Month Loading *********************************************************************************************
function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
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

//********************************************* Get Existing Details For the Employee ************************************************   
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
	   var url="../../../../Hrm_Emp_monthly_deduction_Updation_NEW?command=getDetails&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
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
	var url="../../../../Hrm_Emp_monthly_deduction_Updation_NEW?command=getcaption&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID;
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
	//alert("Hai");
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		document.getElementById("smonth").selectedIndex=0;
		Cleargroups();
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").selectedIndex==0){
		alert("select Month");
		Cleargroups();
	}
	

	else
	{
	var sub_type=document.getElementById("deduc_sub_type").value;
	var deduc_ele=document.getElementById("deduc_ele");
    var child=deduc_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	deduc_ele.removeChild(child[c]);
    }
	var url="../../../../Hrm_Emp_monthly_deduction_Updation_NEW?command=getpayelement&sub_type="+sub_type;
	
	
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}
		 }

function process_id(){}
function getsubgroup(){}

function checkclear(){
	
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		document.getElementById("smonth").selectedIndex=0;
		Cleargroups();
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").selectedIndex==0){
		alert("select Month");
		Cleargroups();
	}
	else if(document.getElementById("deduc_sub_type").value=="" || 	document.getElementById("deduc_sub_type").selectedIndex==0){
		alert("select deduc_sub_type");
		var deduc_ele=document.getElementById("deduc_ele");
	    var child=deduc_ele.childNodes;
	    for(var c=child.length-1;c>1;c--)
	    {
	    	deduc_ele.removeChild(child[c]);
	    }
		clearrows();
	}
	else
	{
		clearrows();
	}
	
}
function relieved_eployee(emp_details,brk_prd)
{


	if(emp_details[0]=="SUCCESS")
	{
		
		var emp_name=emp_details[2];
		var DESIGNATION=emp_details[3];
		var Pay_Bill_Group_Id=emp_details[4];
		var PAY_BILL_GROUP_Desc=emp_details[5];
		var PAY_BILL_SUBGROUP_ID=emp_details[6];
		var Pay_Bill_Sub_Group_Desc=emp_details[7];
		var PAY_PROCESS_ID=emp_details[9];
		var PAY_PROCESS_DESC=emp_details[10];
		var PAY_PROCESS_STATUS_ID=emp_details[8];
		
		PAY_PROCESS_STATUS_ID=parseInt(PAY_PROCESS_STATUS_ID);

		if(PAY_PROCESS_STATUS_ID==7){
			alert("Pay Process Id "+ PAY_PROCESS_DESC +" Freezed for this Month");
			return false;
		}
		else if(PAY_PROCESS_ID==0)
		{
			alert("Pay Process Id didn't create for this Month");
			return false;
		}
		else{
		document.getElementById("emp_name").value=emp_name;
		document.getElementById("desg_name").value=DESIGNATION;
		
		
		
		var group=document.getElementById("pay_group_id");
		var opt =document.createElement("option"); 
        var text=document.createTextNode(PAY_BILL_GROUP_Desc);
        opt.setAttribute("value",Pay_Bill_Group_Id);
        opt.appendChild(text);
        group.appendChild(opt);  
        
        
    	var subgroup=document.getElementById("pay_subgroup_id");
		var opt =document.createElement("option"); 
        var text=document.createTextNode(Pay_Bill_Sub_Group_Desc);
        opt.setAttribute("value",PAY_BILL_SUBGROUP_ID);
        opt.appendChild(text);
        subgroup.appendChild(opt);  
		
		
		var pro=document.getElementById("pay_process_id");
		var opt =document.createElement("option"); 
        var text=document.createTextNode(PAY_PROCESS_DESC);
        opt.setAttribute("value",PAY_PROCESS_ID);
        opt.appendChild(text);
        pro.appendChild(opt);  
		}
        
		checkgradepay_RentRecovery();
	
    
    
		
	}
	else
	{
		  alert("Employee ID not belongs to this paybill group"); 
		  clearrows();
	}
}

function   loadEmployee(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		
		var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
		var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
		var Pay_Bill_Group_Id=baseresponse.getElementsByTagName("Pay_Bill_Group_Id")[0].firstChild.nodeValue;
		var PAY_BILL_GROUP_Desc=baseresponse.getElementsByTagName("PAY_BILL_GROUP_Desc")[0].firstChild.nodeValue;
		var PAY_BILL_SUBGROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_SUBGROUP_ID")[0].firstChild.nodeValue;
		var Pay_Bill_Sub_Group_Desc=baseresponse.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[0].firstChild.nodeValue;
		var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
		var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
		var PAY_PROCESS_STATUS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_STATUS_ID")[0].firstChild.nodeValue;
		PAY_PROCESS_STATUS_ID=parseInt(PAY_PROCESS_STATUS_ID);

		if(PAY_PROCESS_STATUS_ID==7){
			alert("Pay Process Id "+ PAY_PROCESS_DESC +" Freezed for this Month");
			return false;
		}
		else if(PAY_PROCESS_ID==0)
		{
			alert("Pay Process Id didn't create for this Month");
			return false;
		}
		else{
		document.getElementById("emp_name").value=emp_name;
		document.getElementById("desg_name").value=DESIGNATION;
		
		
		
		var group=document.getElementById("pay_group_id");
		var opt =document.createElement("option"); 
        var text=document.createTextNode(PAY_BILL_GROUP_Desc);
        opt.setAttribute("value",Pay_Bill_Group_Id);
        opt.appendChild(text);
        group.appendChild(opt);  
        
        
    	var subgroup=document.getElementById("pay_subgroup_id");
		var opt =document.createElement("option"); 
        var text=document.createTextNode(Pay_Bill_Sub_Group_Desc);
        opt.setAttribute("value",PAY_BILL_SUBGROUP_ID);
        opt.appendChild(text);
        subgroup.appendChild(opt);  
		
		
		var pro=document.getElementById("pay_process_id");
		var opt =document.createElement("option"); 
        var text=document.createTextNode(PAY_PROCESS_DESC);
        opt.setAttribute("value",PAY_PROCESS_ID);
        opt.appendChild(text);
        pro.appendChild(opt);  
		}
        
		checkgradepay_RentRecovery();
	
		EMPLOYEE_TYPE=baseresponse.getElementsByTagName("EMPLOYEE_TYPE")[0].firstChild.nodeValue;
//		alert(EMPLOYEE_TYPE);
		var element=document.getElementById("deduc_ele").value;
		if((element=="D01" || element=="D10") && EMPLOYEE_TYPE=="CPS" )
			{
				alert("This PayElement not applicable for this Employee");
				clearrows();
			}
		else if((element=="D05" || element=="D06") && EMPLOYEE_TYPE=="GPF" )
			{
				alert("This PayElement not applicable for this Employee");
				clearrows();
			}
		else if((element=="D01" || element=="D10" ||  element=="D05" || element=="D06") && EMPLOYEE_TYPE=="NO")
			{
				alert("This PayElement not applicable for this Employee");
				clearrows();
			}
    }
	else
	{
		var emp_id=document.getElementById("txtEmployeeid").value;		
		var acc_off_id=document.getElementById("cmbOffice_code").value;
		var month=document.getElementById("smonth").value;	
		var year=document.getElementById("syear").value;	
		var data=new Array();
		getEmployeeDetails(emp_id,acc_off_id,year,month);
		
//		  alert("Employee ID not belongs to this paybill group"); 
//    	  clearrows();
	}
	
    }

function RentRecovery(baseresponse){

	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;

	if(flag=='success')
    {
		hide_alldives();
    }
	else{
		alert("GradePay less than 1900");
		document.getElementById("deduc_ele").selectedIndex=0;
		hide_alldives();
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
function clearrows()
{
	document.getElementById("txtEmployeeid").value="";
	 document.getElementById("emp_name").value="";
	  document.getElementById("desg_name").value=""; 
	  try{
	  var pay_subgroup_id=document.getElementById("pay_subgroup_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[0]);
	    
	  var pay_subgroup_id=document.getElementById("pay_group_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[0]);
    
	  var pay_subgroup_id=document.getElementById("pay_process_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[0]);
	  }
	  catch(e){
	  }
	  hide_alldives();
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
	
	clearrows();
}
function loadProcess(baseresponse){}
function loadsubgroup(baseresponse){}
function Cleargroups()
{
	 document.getElementById("txtEmployeeid").value="";
	 document.getElementById("emp_name").value="";
	  document.getElementById("desg_name").value=""; 
	  try{
	  var pay_subgroup_id=document.getElementById("pay_subgroup_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[0]);
	    
	  var pay_subgroup_id=document.getElementById("pay_group_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[0]);
     
	  var pay_subgroup_id=document.getElementById("pay_process_id");
	  var child=pay_subgroup_id.childNodes;
	  pay_subgroup_id.removeChild(child[0]);
	  }
	  catch(e){
	  }
	  document.getElementById("deduc_sub_type").selectedIndex=0;
	  document.getElementById("deduc_ele").selectedIndex=0;
	  var deduc_ele=document.getElementById("deduc_ele");
	    var child=deduc_ele.childNodes;
	    for(var c=child.length-1;c>1;c--)
	    {
	    	deduc_ele.removeChild(child[c]);
	    }
	hide_alldives();
	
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
};

function doParentEmp(emp,name,designation)
{

    document.getElementById("txtEmployeeid").value=emp;

    
    emp_check();
    closeWin();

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
       
    }; 
    var opt =document.createElement("option"); 
    var text=document.createTextNode(sub_desc);
    opt.setAttribute("value",sub_id);
    opt.appendChild(text);
    itemcombo.appendChild(opt);  
    xmlhttp.send(null);
    }
   
}

//****************************** Start Get Employee Details**********************************************************************************************
function emp_check(){
	
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		Cleargroups();
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
		Cleargroups();
	}
	else if(document.getElementById("deduc_sub_type").value=="" || 	document.getElementById("deduc_sub_type").selectedIndex==0){
		alert("select Month");
		clearrows();
	}
	else if(document.getElementById("deduc_ele").value=="" || 	document.getElementById("deduc_ele").selectedIndex==0){
		alert("select Month");
		clearrows();
	}
	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var month=document.getElementById("smonth").value;	
	var year=document.getElementById("syear").value;	
	var url="../../../../Hrm_Emp_monthly_deduction_Updation_NEW?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&month="+month+"&emp_id="+emp_id+"&year="+year;

	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}

}
//****************************** End Function Employee Details **********************************************************************************************
function emp_check1(){}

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
//************************************************ Load Installment Details *******************************
function loadinstallment_details(){
	
	clearfields();
	document.getElementById("ins_dur_month").style.display='';
	 document.getElementById("ins_dur_txt").style.display='none';
	var combo=document.getElementById("ins_dur_month");
    var child=combo.childNodes;
    for(var c=child.length-1;c>=1;c--)
    {
    	combo.removeChild(child[c]);
    }
    var opt =document.createElement("option"); 
    var text=document.createTextNode(AMT_TOBE_RECOVD_DUR_MONTH);
    opt.setAttribute("value",AMT_TOBE_RECOVD_DUR_MONTH);
    opt.appendChild(text);
    combo.appendChild(opt);
	
    
    var amt=(parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(AMT_RECOVD_UPTO_PRV_MONTH));
    var opt =document.createElement("option"); 
    var text=document.createTextNode('PRE-CLOSER : '+amt);
    
    opt.setAttribute("value",amt);
    opt.appendChild(text);
    combo.appendChild(opt);
    document.getElementById("ins_cur_inst").value=CURRENT_INST_NO;
    document.getElementById("ins_tot_inst").value=TOTAL_NO_INSTALMENTS;
	document.getElementById("ins_loan_amt").value=LOAN_ADVANCE_AMOUNT;
	document.getElementById("ins_pre_month").value=AMT_RECOVD_UPTO_PRV_MONTH;
	document.getElementById("ins_bal_rec").value=BAL_TO_BE_RECOVERED;
	document.getElementById("bal_instno1").value=BAL_INST_NO1;
	document.getElementById("bal_amt1").value=BAL_INST_REC_AMT1;
	document.getElementById("bal_instno2").value=BAL_INST_NO2;
	document.getElementById("bal_amt2").value=BAL_INST_REC_AMT2;
	
	document.getElementById("ins_tot_amt").value=parseInt(LOAN_ADVANCE_AMOUNT)-parseInt(BAL_TO_BE_RECOVERED);

	document.getElementById("ins_dur_month").value=AMT_RECOVD_DUR_MONTH;
	
	

	if(document.getElementById("deduc_ele").value=="D10")
	{
		document.getElementById("sanamt").style.display='none';
		document.getElementById("sanamt1").style.display='none';
		if(CURRENT_INST_NO==0 || CURRENT_INST_NO==1)
		{
			document.getElementById("rec_year").value=EFFECTIVE_FROM_YEAR;
			document.getElementById("rec_month").value=EFFECTIVE_FROM_MONTH;
		}
	}

	
}
//**********************************************  Load Existing Details ****************************************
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
		
		 REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		 EFFECTIVE_FROM_YEAR=baseresponse.getElementsByTagName("EFFECTIVE_FROM_YEAR")[0].firstChild.nodeValue;
		 EFFECTIVE_FROM_MONTH=baseresponse.getElementsByTagName("EFFECTIVE_FROM_MONTH")[0].firstChild.nodeValue;
		 BAL_INST_NO1=baseresponse.getElementsByTagName("BAL_INST_NO1")[0].firstChild.nodeValue;
		 BAL_INST_REC_AMT1=baseresponse.getElementsByTagName("BAL_INST_REC_AMT1")[0].firstChild.nodeValue;
		 BAL_INST_NO2=baseresponse.getElementsByTagName("BAL_INST_NO2")[0].firstChild.nodeValue;
		 BAL_INST_NO2=baseresponse.getElementsByTagName("BAL_INST_NO2")[0].firstChild.nodeValue;
		 BAL_INST_REC_AMT2=baseresponse.getElementsByTagName("BAL_INST_REC_AMT2")[0].firstChild.nodeValue;
		 BRANCH=baseresponse.getElementsByTagName("BRANCH")[0].firstChild.nodeValue;
		 SANCTION_AMT=baseresponse.getElementsByTagName("SANCTION_AMT")[0].firstChild.nodeValue;
		var ELEMENT=document.getElementById("deduc_ele").value;
		var  SUB_TYPE=document.getElementById("deduc_sub_type").value;
		document.getElementById("ins_tot_inst").readOnly=true;
		document.getElementById("ins_cur_inst").readOnly=true;
//		if(parseInt(AMT_RECOVD_DUR_MONTH)==0 || parseInt(AMT_RECOVD_DUR_MONTH)==parseInt(AMT_TOBE_RECOVD_DUR_MONTH))
//		CURRENT_INST_NO=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(BAL_INST_NO1)+parseInt(BAL_INST_NO2));
		
		 if(SUB_TYPE=="RCP" || SUB_TYPE=="RCI" || ELEMENT=="D02" || ELEMENT=="D03" || ELEMENT=="D04")//Installment Recovery
			{
			 
			 document.getElementById("ins_dur_txt").value="";
			 document.getElementById("ins_dur_month").style.display='';
			 document.getElementById("ins_dur_txt").style.display='none';
			 document.getElementById("reinitalize").style.display='';		
			 document.getElementById("rein_no").checked=true;
			 
				loadinstallment_details();
			}
		
		 else if((SUB_TYPE=="STD" || SUB_TYPE=="TAX" || SUB_TYPE=="SAV") && (ELEMENT!="D02" && ELEMENT!="D03" && ELEMENT!="D04"  && ELEMENT!="D06" && ELEMENT!="D09") || (ELEMENT=="D52" || ELEMENT=="D53"))//one time Recovery
			{
				if(ELEMENT=="D01" || ELEMENT=="D05")
				{
					
					document.getElementById("other_amt_rec").value=REG_SUBS_AMT;
				}
				else if(ELEMENT=="D06")
				{
					
					if(LOAN_ADVANCE_AMOUNT==0)
					{
						document.getElementById("one_time").checked=true;
						document.getElementById("other_amt_rec").value=AMT_RECOVD_DUR_MONTH;
					}
					else
					{
						document.getElementById("instal").checked=true;
						 document.getElementById("Single").checked=true;
						loadinstallment_details();
					}
				}
				else
				{
					
					document.getElementById("other_amt_rec").value=AMT_RECOVD_DUR_MONTH;
					
					if(ELEMENT=="D39")
					{
						document.getElementById("lic_policy").value=LIC_POLICY_NO;
						document.getElementById("lic_branch").value=BRANCH;
					}
					else if(ELEMENT=="D42")
					{
						document.getElementById("pli_acc_no").value=PLI_ACCT_NO;
						document.getElementById("pli_branch").value=BRANCH;
					}
				
				}
				
			}
		 
			else if((SUB_TYPE=="NSD" || SUB_TYPE=="MSD" || ELEMENT=="D06" || ELEMENT=="D09") && ELEMENT!="D52" && ELEMENT!="D53")                     //one time or installment Recovery
			{
				
				if(LOAN_ADVANCE_AMOUNT==0)
				{
					document.getElementById("one_time").checked=true;
					document.getElementById("onetime").style.display='';
					document.getElementById("instal_details").style.display='none';
					document.getElementById("other_amt_rec").value=AMT_RECOVD_DUR_MONTH;
				}
				else
				{
					//alert(LOAN_ADVANCE_AMOUNT);
						document.getElementById("instal").checked=true;
					 	document.getElementById("Single").checked=true;
					 	document.getElementById("installment").style.display='';
					 	document.getElementById("onetime").style.display='none';
						document.getElementById("inst_type").style.display='';
						 document.getElementById("ins_dur_month").style.display='';
						 document.getElementById("ins_dur_txt").style.display='none';
						document.getElementById("instal_details").style.display='';
						installment_typechange();
					
					loadinstallment_details();
				}
			}
		 
			else if(ELEMENT=="D03" )
			{
				
				document.getElementById("arrear_sub_amt").value=ARR_SUBS_AMT;
				document.getElementById("rel_year").value=REL_YEAR;
				document.getElementById("rel_month").value=REL_MONTH;
				
			}
		 

		
	
		 
		 
    	 document.getElementById("inst_type").style.display='none';
    	 document.getElementById("recovery_type").style.display='none';
		 
		 
		 
    	 document.getElementById("CmdAdd").disabled=true;
		 if(PROCESS_FLOW_ID=="FR")
		 {
    	 document.getElementById("CmdUpdate").disabled=true;
    	 document.getElementById("CmdDelete").disabled=true;
    	 document.getElementById("CmdValidate").disabled=true;
    	 document.getElementById("rein_yes").disabled=true;
    	 document.getElementById("rein_no").disabled=true;
    	 alert("Record Already Validated");
		 }
		 else
		 {
			 document.getElementById("CmdUpdate").disabled=false;
	    	 document.getElementById("CmdDelete").disabled=false;
	    	 document.getElementById("CmdValidate").disabled=false;
	       	 document.getElementById("rein_yes").disabled=false;
	    	 document.getElementById("rein_no").disabled=false;
		 }
 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
    }
	else{
		
		
		clearfunction();
	}
	if(document.getElementById("deduc_sub_type").value=="MSD")
		getCaption();
}
function calculation_gpf(){
	
}
function cur_inst2(id,tot,cur,loan_amt,bal_amt,pre_month){}
function cur_inst(id,tot,cur,pre_amt,bal_amt,tot_amt,tot_inst){}
function clear_detail(){}
function clear_det(){}
function clear_all(){}
function clearone(){}
function checkvalidation(){}


function checkconstraint(cmd)
{

//	var ele=document.getElementById("deduc_ele").value;
//	//alert(ele);
//	if(ele=="D01" || ele=="D05")
//	{
//	var netamount=0;
//	var salary_year=document.getElementById("syear").value;
//	var salary_month=document.getElementById("smonth").value;
//	var employee_id=document.getElementById("txtEmployeeid").value;
//	var element=document.getElementById("deduc_ele").value;
//	try
//	{
//	var url="../../../../Hrm_emp_Gpf_Cpf_Check?command=GPFCPF&PAY_ELEMENT_ID="+element+"&salary_year="+salary_year+"&salary_month="+salary_month+"&employee="+employee_id;
//	//alert(url);
//	var req=getTransport();
//    req.open("POST",url,true);
//    req.onreadystatechange=function()
//    {
//    	if(req.status==200)
//		{		//alert(req.responseText);
//			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
//	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
//	              var command=tagCommand.firstChild.nodeValue;
//	              //alert(command);
//	              if(command=="GetGPFCPF")
//	              {
//	            	   netamount=baseresponse.getElementsByTagName("amount")[0].firstChild.nodeValue; 
//	            	  var amt=document.getElementById("other_amt_rec").value;
//	            	 amt=parseInt(amt);
//	            	
//	            	 netamount=parseInt(netamount);
//	       			if(amt<netamount)
//	       			{
//	       			
//	       				alert("Please Atleast Enter Minimum amount Rs."+netamount+" or above");
//	       				document.getElementById("other_amt_rec").value="";
//	       			//	alert(netamount);
//	       				if(REG_SUBS_AMT>netamount)
//	       					document.getElementById("other_amt_rec").value=REG_SUBS_AMT;
//	       				else
//	       				document.getElementById("other_amt_rec").value=netamount;
//	       				
//	       			}
//	       			else
//	       			{
//	       				//alert("HELLO");
//	       				ServerAction(cmd);
//	       			}
//	       		
//	              }
//		}
//    };
//    req.send(null);
//	
//	}
//	catch(e)
//	{
//		ServerAction(cmd);
//	}
//    
//	}
//	else
//	{
//		ServerAction(cmd);
//	}
	
	ServerAction(cmd);

}


//***************************************** Validation Employee and Process Details *************************
function validation(){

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
	else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee ID");
		return false;
		}
	else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("select Paybill group id");
			return false;
		}
	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
			alert("Select Sub Group Id");
			return false;
		}
	 else if(document.getElementById("pay_process_id").value=="" || 	document.getElementById("pay_process_id").length==0){
			alert("Select Salary Process  Id");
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


function callserver(cmd){}
	
function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("syear").value=year;
	 loadMonth();
	 hide_alldives();
}
function installment_call(){
var val=true;
	if(document.getElementById("Single").checked==true)
	{
		if(document.getElementById("ins_dur_month").length>1 && document.getElementById("rein_no").checked==true)
		{
			AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_month").value;
			val=true;
		}
		else
		{
			
		if(document.getElementById("ins_dur_txt").value=="")
		{
			alert("Enter Installment Amount");
			return false;
		}
		else
		{	if(parseInt(document.getElementById("ins_cur_inst").value)==0)
			{
			AMT_TOBE_RECOVD_DUR_MONTH=document.getElementById("ins_dur_txt").value;
			AMT_RECOVD_DUR_MONTH=0;
			}
			else
			{
			AMT_RECOVD_DUR_MONTH=document.getElementById("ins_dur_txt").value;
			AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			}
		val=true;
		}
	
		
		if(document.getElementById("deduc_ele").value=="D10")
		{
			if(parseInt(document.getElementById("ins_cur_inst").value)==0 || parseInt(document.getElementById("ins_cur_inst").value)==1)
			{
				EFFECTIVE_FROM_YEAR=document.getElementById("rec_year").value;
				EFFECTIVE_FROM_MONTH=document.getElementById("rec_month").value;
			}
			else
			{
				EFFECTIVE_FROM_YEAR=0;
				EFFECTIVE_FROM_MONTH=0;
			}
			SANCTION_AMT=0;
//			if(document.getElementById("rein_yes").checked==true)
//			{
//				if(document.getElementById("ins_san_amt").value=="")
//				{
//					alert("Enter Sanction Amount");
//					return false;
//				}
//				else
//				{
				SANCTION_AMT=document.getElementById("ins_san_amt").value;
				if(SANCTION_AMT=="")
					SANCTION_AMT=0;
//				val=true;
//				
//				}
//			}
		}
		}
		
		if(document.getElementById("ins_tot_inst").value=="")
		{
			alert("Enter Total No.of Installment");
			return false;
		}
		else if(document.getElementById("ins_cur_inst").value=="")
		{
			alert("Enter Current Installment");
			return false;
		}
		else
		{
			TOTAL_NO_INSTALMENTS=document.getElementById("ins_tot_inst").value;
			CURRENT_INST_NO=document.getElementById("ins_cur_inst").value;
			val=true;
		}
		
		
	}
	else
	{
		if(document.getElementById("mult_inst_amount1").value=="")
		{
			alert("Enter Installment Amount 1");
			return false;
		}
		else if(document.getElementById("multi_inst_period1").value=="")
		{
			alert("Enter Installment Period 1");
			return false;
		}
		else if(document.getElementById("mult_inst_amount2").value=="")
		{
			alert("Enter Installment Amount 1");
			return false;
		}
		else if(document.getElementById("multi_inst_period2").value=="")
		{
			alert("Enter Installment Period 2");
			return false;
		}
		else if(document.getElementById("mult_curinst").value=="")
		{
			alert("Enter Current Installment");
			return false;
		}
		else
		{
			TOTAL_NO_INSTALMENTS=document.getElementById("mult_tot_inst").value;
			CURRENT_INST_NO=document.getElementById("mult_curinst").value;
			if(CURRENT_INST_NO!=0)
			{
				AMT_RECOVD_DUR_MONTH=parseInt(document.getElementById("ins_tot_amt").value)-parseInt(document.getElementById("ins_pre_month").value);
				AMT_TOBE_RECOVD_DUR_MONTH=AMT_RECOVD_DUR_MONTH;
			}
			else
			{
				AMT_TOBE_RECOVD_DUR_MONTH=document.getElementById("bal_amt1").value;
				AMT_RECOVD_DUR_MONTH=0;
				EFFECTIVE_FROM_YEAR=document.getElementById("multi_year").value;
				EFFECTIVE_FROM_MONTH=document.getElementById("multi_month").value;
			}
			val=true;
		}
		
	}
	LOAN_ADVANCE_AMOUNT=document.getElementById("ins_loan_amt").value;
	AMT_RECOVD_UPTO_PRV_MONTH=document.getElementById("ins_pre_month").value;
	BAL_TO_BE_RECOVERED=document.getElementById("ins_bal_rec").value;
	BAL_INST_NO1=document.getElementById("bal_instno1").value;
	BAL_INST_REC_AMT1=document.getElementById("bal_amt1").value;
	BAL_INST_NO2=document.getElementById("bal_instno2").value;
	BAL_INST_REC_AMT2=document.getElementById("bal_amt2").value;

return val;


}
//******************************************** INSERT , DELETE , UPDATE *********************************************
function ServerAction(command)
{
	var val=validation();
	if(val==true)
	{
		
//		var LOAN_ADVANCE_AMOUNT=0,TOTAL_NO_INSTALMENTS=0,AMT_RECOVD_UPTO_PRV_MONTH=0,AMT_TOBE_RECOVD_DUR_MONTH=0,AMT_RECOVD_DUR_MONTH=0;
//		var BAL_TO_BE_RECOVERED=0,CURRENT_INST_NO=0,ACC_HEAD_CODE=0,HBA_TYPE="nil";
//		var REG_SUBS_AMT=0,ARR_SUBS_AMT=0,ARR_SUBS_INST_NO=0,ARR_SUBS_TOT_INST=0,REFUND_AMOUNT=0,REFUND_INST_NO=0;	
//		var REFUND_TOT_INST=0,REL_YEAR=0,REL_MONTH=0,GPF_IMP_1PERC_DA=0,PLI_ACCT_NO="nil",LIC_POLICY_NO="nil",BRANCH="nil",REMARKS="nil";
//		var PAY_ELEMENT_CAPTION="nil",PAY_ELEMENT_CAPTION_SHORT="nil";
//		int EFFECTIVE_FROM_YEAR=0,EFFECTIVE_FROM_MONTH=0, BAL_INST_NO1=0,BAL_INST_REC_AMT1=0,  BAL_INST_NO2=0,BAL_INST_REC_AMT2=0,INSTN_BRANCH_ID=0;	
var retu=true;
		var OFFICE_ID=document.getElementById("txtOffId").value;
		var ELEMENT=document.getElementById("deduc_ele").value;
		var ACC_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
		var ACC_OFFICE_ID=document.getElementById("cmbOffice_code").value;
		var SYEAR=document.getElementById("syear").value;
		var SMONTH=document.getElementById("smonth").value;
		var PROCESS_ID=document.getElementById("pay_process_id").value;
		var GROUP_ID=document.getElementById("pay_group_id").value;
		var SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
		var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
		var SUB_TYPE=document.getElementById("deduc_sub_type").value;
		AMT_RECOVD_DUR_MONTH=0;
//		var FLOW_ID=document.getElementById("flow_id").value;
		if(SUB_TYPE=="RCP" || SUB_TYPE=="RCI" || ELEMENT=="D02" || ELEMENT=="D03" || ELEMENT=="D04")//Installment Recovery
		{
			retu=installment_call();
			if(ELEMENT=="D03")
			{
			ARR_SUBS_AMT=AMT_RECOVD_DUR_MONTH;
			ARR_SUBS_INST_NO=CURRENT_INST_NO;
			ARR_SUBS_TOT_INST=TOTAL_NO_INSTALMENTS;
			}
			
			//alert(retu);
		}
		else if((SUB_TYPE=="STD" || SUB_TYPE=="TAX" || SUB_TYPE=="SAV") && (ELEMENT!="D02" && ELEMENT!="D03" && ELEMENT!="D04"  && ELEMENT!="D06" && ELEMENT!="D09") || (ELEMENT=="D52" || ELEMENT=="D53"))//one time Recovery
		{
			if(ELEMENT=="D01" || ELEMENT=="D05")
			{
				REG_SUBS_AMT=document.getElementById("other_amt_rec").value;
			}
			else if(ELEMENT=="D06")
			{
				
				if(document.getElementById("one_time").checked==true)
				{
					AMT_RECOVD_DUR_MONTH=document.getElementById("other_amt_rec").value;
				}
				else
				{
					retu=installment_call();
				}
			}
			else
			{
				AMT_RECOVD_DUR_MONTH=document.getElementById("other_amt_rec").value;
				
				if(ELEMENT=="D39")
				{
					LIC_POLICY_NO=document.getElementById("lic_policy").value;
					BRANCH=document.getElementById("lic_branch").value;
				}
				else if(ELEMENT=="D42")
				{
					PLI_ACCT_NO=document.getElementById("pli_acc_no").value;
					BRANCH=document.getElementById("pli_branch").value;
				}
				retu=true;
			}
			
		}
		else if((SUB_TYPE=="NSD" || SUB_TYPE=="MSD" || ELEMENT=="D06" || ELEMENT=="D09") && ELEMENT!="D52" && ELEMENT!="D53")                     //one time or installment Recovery
		{
			if(SUB_TYPE=="MSD")
			{
				PAY_ELEMENT_CAPTION=document.getElementById("mis_caption").value;
				PAY_ELEMENT_CAPTION_SHORT=document.getElementById("mis_des").value;
			}
			if(document.getElementById("one_time").checked==true)
			{
				AMT_RECOVD_DUR_MONTH=document.getElementById("other_amt_rec").value;
			}
			else
			{
				retu=installment_call();
			}
		}
//		else if(ELEMENT=="D03" )
//		{
//			if(document.getElementById("arrear_sub_amt").value=="")
//			{
//				alert("Enter Arrear Amount");
//				retu=false;
//			}
//			else if(document.getElementById("rel_year").value=="")
//			{
//				alert("Enter Relating Year");
//				retu=false;
//			}
//			else if(document.getElementById("rel_month").selectedIndex==0)
//			{
//				alert("Select Relating Month");
//				retu=false;
//			}
//			else
//			{
//			ARR_SUBS_AMT=document.getElementById("arrear_sub_amt").value;
//			REL_YEAR=document.getElementById("rel_year").value;
//			REL_MONTH=document.getElementById("rel_month").value;
//			retu=true;
//			}
//		}
		
		
//		alert(retu);
		if(retu==true)
		{
		var url="../../../../Hrm_Emp_monthly_deduction_Updation_NEW?command="+command+"&PAY_ELEMENT_ID="+ELEMENT;
		url=url+"&ACCOUNTING_UNIT_ID="+ACC_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACC_OFFICE_ID+"&SALARY_YEAR="+SYEAR+"&SALARY_MONTH="+SMONTH;
		url=url+"&SALARY_PROCESS_ID="+PROCESS_ID+"&PAY_BILL_GROUP_ID="+GROUP_ID+"&PAY_BILL_SUBGROUP_ID="+SUBGROUP_ID+"&EMPLOYEE_ID="+EMPLOYEE_ID;
		url=url+"&LOAN_ADVANCE_AMOUNT="+LOAN_ADVANCE_AMOUNT+"&TOTAL_NO_INSTALMENTS="+TOTAL_NO_INSTALMENTS+"&AMT_RECOVD_UPTO_PRV_MONTH="+AMT_RECOVD_UPTO_PRV_MONTH+"&AMT_TOBE_RECOVD_DUR_MONTH="+AMT_TOBE_RECOVD_DUR_MONTH+"&AMT_RECOVD_DUR_MONTH="+AMT_RECOVD_DUR_MONTH;
		url=url+"&BAL_TO_BE_RECOVERED="+BAL_TO_BE_RECOVERED+"&CURRENT_INST_NO="+CURRENT_INST_NO+"&ACC_HEAD_CODE="+ACC_HEAD_CODE;
		url=url+"&HBA_TYPE="+HBA_TYPE+"&REG_SUBS_AMT="+REG_SUBS_AMT+"&ARR_SUBS_AMT="+ARR_SUBS_AMT;
		url=url+"&ARR_SUBS_INST_NO="+ARR_SUBS_INST_NO+"&ARR_SUBS_TOT_INST="+ARR_SUBS_TOT_INST+"&REFUND_AMOUNT="+REFUND_AMOUNT;
		url=url+"&REFUND_INST_NO="+REFUND_INST_NO+"&REFUND_TOT_INST="+REFUND_TOT_INST+"&REL_YEAR="+REL_YEAR;
		url=url+"&REL_MONTH="+REL_MONTH+"&GPF_IMP_1PERC_DA="+GPF_IMP_1PERC_DA+"&PLI_ACCT_NO="+PLI_ACCT_NO+"&LIC_POLICY_NO="+LIC_POLICY_NO+"&BRANCH="+BRANCH+"&REMARKS="+REMARKS+"&OFFICE_ID="+OFFICE_ID;
		url=url+"&PAY_ELEMENT_CAPTION="+PAY_ELEMENT_CAPTION+"&PAY_ELEMENT_CAPTION_SHORT="+PAY_ELEMENT_CAPTION_SHORT+"&SUB_TYPE="+SUB_TYPE;
		url=url+"&BAL_INST_REC_AMT1="+BAL_INST_REC_AMT1+"&BAL_INST_NO1="+BAL_INST_NO1+"&BAL_INST_REC_AMT2="+BAL_INST_REC_AMT2+"&BAL_INST_NO2="+BAL_INST_NO2;
		url=url+"&EFFECTIVE_FROM_YEAR="+EFFECTIVE_FROM_YEAR+"&EFFECTIVE_FROM_MONTH="+EFFECTIVE_FROM_MONTH+"&SANCTION_AMT="+SANCTION_AMT;
		
		
		//alert(url);
		
		if(command=="delete" || command=="validate"){
			apprise('Are You Confirm to '+command+' this Record?', {'verify':true}, function(r)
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

}
//clear fields
function clearfields()
{

	document.getElementById("other_amt_rec").value="";
	document.getElementById("arrear_sub_amt").value="";
//	document.getElementById("rel_year").value="";
	document.getElementById("rel_month").selectedIndex=0;
//	document.getElementById("rec_year").value="";
	document.getElementById("rec_month").value=document.getElementById("smonth").value;
	document.getElementById("mis_caption").value="";
	document.getElementById("mis_des").value="";
	document.getElementById("lic_policy").value="";
	document.getElementById("pli_branch").value="";
	document.getElementById("pli_acc_no").value="";
	document.getElementById("lic_branch").value="";
	document.getElementById("ins_dur_txt").value="";
	document.getElementById("ins_tot_inst").value="";
	document.getElementById("ins_cur_inst").value="";
	document.getElementById("mult_inst_amount1").value="";
	document.getElementById("multi_inst_period1").value="";
	document.getElementById("mult_inst_amount2").value="";
	document.getElementById("multi_inst_period2").value="";
	document.getElementById("mult_curinst").value="";
	document.getElementById("mult_tot_inst").value="";
	document.getElementById("mult_curinst").value="";
	document.getElementById("ins_loan_amt").value="";
	document.getElementById("ins_pre_month").value="";
	document.getElementById("ins_tot_amt").value="";
	document.getElementById("ins_bal_rec").value="";
	document.getElementById("bal_instno1").value="";
	document.getElementById("bal_amt1").value="";
	document.getElementById("bal_instno2").value="";
	document.getElementById("bal_amt2").value="";
	document.getElementById("multi_tot1").value="";
	document.getElementById("multi_tot2").value="";
	document.getElementById("multi_month").selectedIndex=0;
	document.getElementById("ins_san_amt").value="";
}
function Re_Initialized(){
	if(document.getElementById("rein_yes").checked==true)
	{
		document.getElementById("Single").checked=true;
		document.getElementById("installment").style.display='';
		document.getElementById("inst_type").style.display='';
		document.getElementById("instal_details").style.display='';
		if(document.getElementById("deduc_ele").value=="D10")
		{
		document.getElementById("sanamt").style.display='';
		document.getElementById("sanamt1").style.display='';
		}
		document.getElementById("ins_tot_inst").readOnly=false;
		document.getElementById("ins_cur_inst").readOnly=false;
		clearfields();
		installment_typechange();
		
	}
	else
	{
		document.getElementById("instal").checked=true;
		 document.getElementById("Single").checked=true;
		 document.getElementById("inst_type").style.display='none';
		 document.getElementById("ins_dur_month").style.display='';
		 document.getElementById("ins_dur_txt").style.display='none';
			document.getElementById("sanamt").style.display='none';
			document.getElementById("sanamt1").style.display='none';
			document.getElementById("ins_tot_inst").readOnly=true;
			document.getElementById("ins_cur_inst").readOnly=true;
		 clearfields();
		loadinstallment_details();
	}
	
}
//******************************************** CLEAR ALL FIELDS ********************************************
function clearfunction()
{
	
	
	document.getElementById("other_amt_rec").value="";
	document.getElementById("arrear_sub_amt").value="";
	document.getElementById("rel_year").value="";
	document.getElementById("rel_month").selectedIndex=0;
	document.getElementById("mis_caption").value="";
	document.getElementById("mis_des").value="";
	document.getElementById("lic_policy").value="";
	document.getElementById("pli_branch").value="";
	document.getElementById("pli_acc_no").value="";
	document.getElementById("lic_branch").value="";
	document.getElementById("ins_dur_txt").value="";
	document.getElementById("ins_tot_inst").value="";
	document.getElementById("ins_cur_inst").value="";
	document.getElementById("mult_inst_amount1").value="";
	document.getElementById("multi_inst_period1").value="";
	document.getElementById("mult_inst_amount2").value="";
	document.getElementById("multi_inst_period2").value="";
	document.getElementById("mult_curinst").value="";
	document.getElementById("mult_tot_inst").value="";
	document.getElementById("mult_curinst").value="";
	document.getElementById("ins_loan_amt").value="";
	document.getElementById("ins_pre_month").value="";
	document.getElementById("ins_tot_amt").value="";
	document.getElementById("ins_bal_rec").value="";
	document.getElementById("bal_instno1").value="";
	document.getElementById("bal_amt1").value="";
	document.getElementById("bal_instno2").value="";
	document.getElementById("bal_amt2").value="";
	document.getElementById("multi_tot1").value="";
	document.getElementById("multi_tot2").value="";
	document.getElementById("multi_month").selectedIndex=0;
	document.getElementById("ins_san_amt").value="";
	document.getElementById("one_time").checked=true;
	document.getElementById("rein_no").checked=true;
	document.getElementById("Single").checked=true;
	LOAN_ADVANCE_AMOUNT=0;
	TOTAL_NO_INSTALMENTS=0;
	AMT_RECOVD_UPTO_PRV_MONTH=0;
	AMT_TOBE_RECOVD_DUR_MONTH=0;
	AMT_RECOVD_DUR_MONTH=0;
	BAL_TO_BE_RECOVERED=0;
	CURRENT_INST_NO=0;
	ACC_HEAD_CODE=0;
	HBA_TYPE="";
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
	PLI_ACCT_NO="";
	LIC_POLICY_NO="";
	BRANCH="";
	REMARKS="";
	PAY_ELEMENT_CAPTION="";
	PAY_ELEMENT_CAPTION_SHORT="";
	EFFECTIVE_FROM_YEAR=0;
	EFFECTIVE_FROM_MONTH=0;
	BAL_INST_NO1=0;
	BAL_INST_REC_AMT1=0; 
	BAL_INST_NO2=0;
	BAL_INST_REC_AMT2=0;
	INSTN_BRANCH_ID=0;	
	SANCTION_AMT=0;
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
   	 document.getElementById("rein_yes").disabled=false;
	 document.getElementById("rein_no").disabled=false;

	 var combo=document.getElementById("ins_dur_month");
	    var child=combo.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	combo.removeChild(child[c]);
	    }
	//hide_alldives();

}
//******************************************** Show The Tables Based On Element **************************
function hide_alldives(){

	document.getElementById("mis").style.display='none';
	document.getElementById("recovery_type").style.display='none';
	document.getElementById("reinitalize").style.display='none';
	document.getElementById("installment").style.display='none';
	document.getElementById("inst_type").style.display='none';
	document.getElementById("multiple_ins").style.display='none';
	document.getElementById("pli").style.display='none';
	document.getElementById("lic").style.display='none';
	document.getElementById("onetime").style.display='none';
	document.getElementById("arrear").style.display='none';
	document.getElementById("recovery_effect").style.display='none';
	var payelement=document.getElementById("deduc_ele").value;
	var element_type=document.getElementById("deduc_sub_type").value;
	document.getElementById("instal_details").style.display='none';
	document.getElementById("one_time").checked=true;
	document.getElementById("rein_no").checked=true;
	document.getElementById("Single").checked=true;
	 document.getElementById("sanamt").style.display='none';
	 document.getElementById("sanamt1").style.display='none';
	//alert(payelement);
	  var  employee= document.getElementById("txtEmployeeid").value;
//	  alert(payelement);
	//******************* Open Dives for the Pay Element **************************
	if(employee!="")
	{
	if((element_type=="STD" || element_type=="TAX" || element_type=="SAV") && (payelement!="D02" && payelement!="D03" && payelement!="D04"  && payelement!="D06" && payelement!="D09") || (payelement=="D52" || payelement=="D53"))//one time Recovery
	{
		document.getElementById("onetime").style.display='';
		document.getElementById("instal_details").style.display='none';
	}
	else if(element_type=="RCP" || element_type=="RCI" || payelement=="D02" || payelement=="D03" || payelement=="D04")//Installment Recovery
	{
		document.getElementById("installment").style.display='';
		document.getElementById("inst_type").style.display='';
		document.getElementById("instal_details").style.display='';
		if(payelement=="D10")
		{
			 document.getElementById("sanamt").style.display='';
			 document.getElementById("sanamt1").style.display='';
		}
		else
		{
			 document.getElementById("sanamt").style.display='none';
			 document.getElementById("sanamt1").style.display='none';
		}
		installment_typechange();
	}
	else if((element_type=="NSD" || element_type=="MSD" || payelement=="D06" || payelement=="D09") && payelement!="D52" && payelement!="D53")                     //one time or installment Recovery
	{
		document.getElementById("one_time").checked=true;
		document.getElementById("recovery_type").style.display='';
		document.getElementById("onetime").style.display='';
		//installment_typechange();
	}
//	else if(payelement=="D03" )
//		document.getElementById("arrear").style.display='';
	
	if(payelement=="D39")
		document.getElementById("lic").style.display='';
	else if(payelement=="D42")
		document.getElementById("pli").style.display='';
	else if(element_type=="MSD")
		document.getElementById("mis").style.display='';
	else if(payelement=="D10")
	{
		 document.getElementById("rec_year").value=document.getElementById("syear").value;
		 document.getElementById("rec_month").value=document.getElementById("smonth").value;
		 document.getElementById("recovery_effect").style.display='';
	}
	}
	
	var combo=document.getElementById("ins_dur_month");
    var child=combo.childNodes;
    for(var c=child.length-1;c>=1;c--)
    {
    	combo.removeChild(child[c]);
    }

	if(employee!="")
		ExistDetails();
	else
		clearfunction();
	
}
function hide_details(){}

//*********************************************************************Deduction type change, one time or Installment ****************************
function ded_type_change(){
	//Change Deduction type installment based or One time Recovery.its only for non-standard deduction , Miscellaneous and some other recovery.
	if(document.getElementById("one_time").checked==true){
		// this block execute when  type is One time. 
		document.getElementById("inst_type").style.display='none';
		document.getElementById("onetime").style.display='';
		document.getElementById("lic").style.display='none';
		document.getElementById("pli").style.display='none';
		document.getElementById("multiple_ins").style.display='none';
		document.getElementById("installment").style.display='none';
		document.getElementById("instal_details").style.display='none';
		//alert("Hai");
	}
	else{
		// this block execute when  type is Installment. 
		document.getElementById("inst_type").style.display='';
		document.getElementById("onetime").style.display='none';
		document.getElementById("lic").style.display='none';
		document.getElementById("pli").style.display='none';
		document.getElementById("multiple_ins").style.display='none';
		document.getElementById("installment").style.display='';
		document.getElementById("instal_details").style.display='';
		document.getElementById("Single").checked=true;
		
		installment_typechange();
	}
		
}

//******************************************************************installment Type Change, Multiple or Single Installment *************************
function installment_typechange(){
	if(document.getElementById("Single").checked==true){
		// this block execute when  installment type is Single. 
		document.getElementById("installment").style.display='';
		document.getElementById("multiple_ins").style.display='none';
		document.getElementById("ins_dur_month").style.display='none';
		document.getElementById("ins_dur_txt").style.display='';
		document.getElementById("multimonth").style.display='none';
		document.getElementById("ins_tot_inst").readOnly=false;
		document.getElementById("ins_cur_inst").readOnly=false;
		clearfields();
	}
	else{
		// this block execute when  installment type is Multiple Installment. 
		document.getElementById("installment").style.display='none';
		document.getElementById("multiple_ins").style.display='';
		document.getElementById("multimonth").style.display='none';
		document.getElementById("multi_month").value=document.getElementById("smonth").value;
		clearfields();
	}
	
}
//**************************************************************** Calculation Recovery Update Details *******************************
function cal_recovery_change()
{
	var recamount=document.getElementById("ins_dur_month").value;
	var totinst=document.getElementById("ins_tot_inst").value;
	var curinst=document.getElementById("ins_cur_inst").value;
	if(recamount!="" && totinst!="" && curinst!="")
	{
		recamount=parseInt(recamount);
		totinst=parseInt(totinst);
		curinst=parseInt(curinst);
		AMT_TOBE=parseInt(AMT_TOBE_RECOVD_DUR_MONTH);
		AMT_DUR=parseInt(AMT_RECOVD_DUR_MONTH);
		
//		alert(recamount);
//		alert(AMT_TOBE);
		if(recamount==AMT_DUR)
		{
			loadinstallment_details();
		}
		else if(document.getElementById("ins_dur_month").selectedIndex==1)
		{
			loadinstallment_details();
			document.getElementById("ins_dur_month").value=recamount;
			document.getElementById("ins_tot_amt").value=parseInt(document.getElementById("ins_pre_month").value)+recamount;
			document.getElementById("ins_bal_rec").value=parseInt(document.getElementById("ins_loan_amt").value)-parseInt(document.getElementById("ins_tot_amt").value);
			bal_amt1=parseInt(document.getElementById("bal_amt1").value);
			bal_amt2=parseInt(document.getElementById("bal_amt2").value);
			bal_instno1=parseInt(document.getElementById("bal_instno1").value);
			bal_instno2=parseInt(document.getElementById("bal_instno2").value);
			
			if(parseInt(AMT_RECOVD_DUR_MONTH)!=0 ||  parseInt(AMT_RECOVD_DUR_MONTH)!=parseInt(AMT_TOBE_RECOVD_DUR_MONTH))
			{
				document.getElementById("ins_cur_inst").value=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(BAL_INST_NO1)+parseInt(BAL_INST_NO2));
			}
			
			var cur=document.getElementById("ins_cur_inst").value;
			cur=parseInt(cur);
			if(AMT_DUR==0)
			{
				document.getElementById("ins_cur_inst").value=cur+1;
				if(bal_amt1==AMT_TOBE && bal_instno1!=0)
				{
				document.getElementById("bal_instno1").value=parseInt(document.getElementById("bal_instno1").value)-1;
				}
				else if(bal_amt2==AMT_TOBE && bal_instno2!=0)
				{
				document.getElementById("bal_instno2").value=parseInt(document.getElementById("bal_instno2").value)-1;
				}
				
			}

			
		}
		
		else if(recamount==0)
		{
			
			loadinstallment_details();
			document.getElementById("ins_dur_month").value=0;
			document.getElementById("ins_tot_amt").value=parseInt(document.getElementById("ins_pre_month").value)+recamount;	
			document.getElementById("ins_bal_rec").value=parseInt(document.getElementById("ins_loan_amt").value)-parseInt(document.getElementById("ins_tot_amt").value);
			
			
			if(parseInt(AMT_RECOVD_DUR_MONTH)!=0 ||  parseInt(AMT_RECOVD_DUR_MONTH)!=parseInt(AMT_TOBE_RECOVD_DUR_MONTH))
			{
				document.getElementById("ins_cur_inst").value=parseInt(TOTAL_NO_INSTALMENTS)-(parseInt(BAL_INST_NO1)+parseInt(BAL_INST_NO2));
			}
			var cur=document.getElementById("ins_cur_inst").value;
			cur=parseInt(cur);
			document.getElementById("ins_cur_inst").value=cur-1;
			bal_amt1=parseInt(document.getElementById("bal_amt1").value);
			bal_amt2=parseInt(document.getElementById("bal_amt2").value);
			bal_instno1=parseInt(document.getElementById("bal_instno1").value);
			bal_instno2=parseInt(document.getElementById("bal_instno2").value);
//			alert(bal_amt1);
//			alert(AMT_TOBE);
			
			if(bal_amt1==AMT_TOBE)
			{
			document.getElementById("bal_instno1").value=parseInt(document.getElementById("bal_instno1").value)+1;
			}
			else if(bal_amt2==AMT_TOBE)
			{
			document.getElementById("bal_instno2").value=parseInt(document.getElementById("bal_instno2").value)+1;
			}
			else if(bal_instno1==0 && bal_instno2==0 )
			{
				document.getElementById("bal_instno1").value=parseInt(document.getElementById("bal_instno1").value)+1;
				document.getElementById("bal_amt1").value=AMT_TOBE;
			}
			
			
	
		}
		else if(document.getElementById("ins_dur_month").selectedIndex==2)
		{
			loadinstallment_details();
			document.getElementById("ins_dur_month").selectedIndex=2;
			var cur=document.getElementById("ins_cur_inst").value;
			cur=parseInt(cur);
			document.getElementById("ins_tot_amt").value=document.getElementById("ins_loan_amt").value;
			document.getElementById("ins_tot_amt").value=document.getElementById("ins_loan_amt").value;
			document.getElementById("ins_bal_rec").value=0;
//			document.getElementById("bal_instno1").value=0;
//			document.getElementById("bal_instno2").value=0;
			document.getElementById("ins_cur_inst").value=document.getElementById("ins_tot_inst").value;
			//alert("Hello");
			if(AMT_RECOVD_DUR_MONTH==0)
			{
				//document.getElementById("ins_cur_inst").value=cur+1;
				if(bal_amt1==AMT_TOBE && bal_instno1!=0)
				{
				document.getElementById("bal_instno1").value=parseInt(document.getElementById("bal_instno1").value)-1;
				}
				else if(bal_amt2==AMT_TOBE && bal_instno2!=0)
				{
				document.getElementById("bal_instno2").value=parseInt(document.getElementById("bal_instno2").value)-1;
				}
				
			}

		}
			
	}
}
//****************************************************************** Calculating NEW Recovery Details **********************************************
function cal_recovery_details()
{
	var recamount=document.getElementById("ins_dur_txt").value;
	var totinst=document.getElementById("ins_tot_inst").value;
	var curinst=document.getElementById("ins_cur_inst").value;

	if(recamount!="" && totinst!="" && curinst!="")
	{
		
		recamount=parseInt(recamount);
		totinst=parseInt(totinst);
		curinst=parseInt(curinst);
		
		if(curinst>totinst)
		{
			alert("Total No. Of Installment should be greater than Current Installment");
			//document.getElementById("ins_tot_inst").value="";
			document.getElementById("ins_cur_inst").value="";
			document.getElementById("ins_loan_amt").value="";
			document.getElementById("ins_pre_month").value="";
			document.getElementById("ins_bal_rec").value="";
			document.getElementById("bal_instno1").value="";
			document.getElementById("bal_amt1").value="";
			document.getElementById("bal_instno2").value="";
			document.getElementById("bal_amt2").value="";
			document.getElementById("ins_tot_amt").value="";
		}
		else
		{
		if(totinst==0)
		alert("Total No. Of Installment should be greater than 0");
	
		else
		{
	document.getElementById("ins_loan_amt").value=totinst*recamount;
	if(curinst!=0)
		document.getElementById("ins_pre_month").value=(curinst-1)*recamount;
	else
		document.getElementById("ins_pre_month").value=0;
	document.getElementById("ins_tot_amt").value=curinst*recamount;
	document.getElementById("ins_bal_rec").value=(totinst*recamount)-(curinst*recamount);
	document.getElementById("bal_instno1").value=totinst-curinst;
	document.getElementById("bal_amt1").value=recamount;
	document.getElementById("bal_instno2").value=0;
	document.getElementById("bal_amt2").value=0;
		}
		
		if(document.getElementById("deduc_ele").value=="D10")
		{
			
			
	
			
			document.getElementById("multi_month").value=mnth;
			document.getElementById("multi_year").value=yr;
			
			
			if(parseInt(document.getElementById("ins_cur_inst").value)==0 )
			{
				var mnth=0;
				var yr=0;
				if((parseInt(document.getElementById("smonth").value)+1)>12)
				{
					mnth=(parseInt(document.getElementById("smonth").value)+1)-12;
					yr=(parseInt(document.getElementById("syear").value)+1);
				}
				else
				{
					mnth=parseInt(document.getElementById("smonth").value)+1;
					yr=document.getElementById("syear").value;
				}
				document.getElementById("rec_month").value=mnth;
				document.getElementById("rec_year").value=yr;
			}
			else if(parseInt(document.getElementById("ins_cur_inst").value)==1)
			{
				document.getElementById("rec_month").value=document.getElementById("smonth").value;
				document.getElementById("rec_year").value=document.getElementById("syear").value;
			}
			else
			{
				
				document.getElementById("rec_month").selectedIndex=0;
			}
		}
	}
	}

}

//****************************************************************** Calculating Multiple Installment Details ***************************************
function cal_multipleinst(){
	
	var instamt1=document.getElementById("mult_inst_amount1").value;
	var instper1=document.getElementById("multi_inst_period1").value;
	var instamt2=document.getElementById("mult_inst_amount2").value;
	var instper2=document.getElementById("multi_inst_period2").value;
	var month=document.getElementById("multi_month").value;
	var year=document.getElementById("multi_year").value;
	var curinst=document.getElementById("mult_curinst").value;
	document.getElementById("multimonth").style.display='none';
	if(instamt1!="" && instper1!="")
	{
		instamt1=parseInt(instamt1);
		instper1=parseInt(instper1);
		document.getElementById("multi_tot1").value=instamt1*instper1;
	}
	if(instamt2!="" && instper2!="")
	{
		instamt2=parseInt(instamt2);
		instper2=parseInt(instper2);
		document.getElementById("multi_tot2").value=instamt2*instper2;
	}
	
	if(instamt1!="" &&  instper1!="" && instamt1!="" && instper1!="" && curinst!="")
	{
	
		instamt1=parseInt(instamt1);
		instper1=parseInt(instper1);
		instamt2=parseInt(instamt2);
		instper2=parseInt(instper2);		
		curinst=parseInt(curinst);
		document.getElementById("multi_tot1").value=instamt1*instper1;
		document.getElementById("multi_tot2").value=instamt2*instper2;
		document.getElementById("mult_tot_inst").value=instper1+instper2;
		//document.getElementById("mult_curinst").value=(instamt1*instper1)+(instamt2*instper2);	
		multi=parseInt(document.getElementById("mult_tot_inst").value);
		//alert(curinst+">"+multi);
		if(curinst>multi)
		{
			alert("Total No. Of Installment should be greater than Current Installment");
			document.getElementById("mult_curinst").value="";
			document.getElementById("ins_loan_amt").value="";
			document.getElementById("ins_pre_month").value="";
			document.getElementById("ins_bal_rec").value="";
			document.getElementById("bal_instno1").value="";
			document.getElementById("bal_amt1").value="";
			document.getElementById("bal_instno2").value="";
			document.getElementById("bal_amt2").value="";
			document.getElementById("ins_tot_amt").value="";
			return false;
		}
		else{
		document.getElementById("ins_loan_amt").value=(instamt1*instper1)+(instamt2*instper2);
		
		if(curinst!=0){
			if(instper1>=(curinst-1))
			{
			document.getElementById("ins_pre_month").value=(curinst-1)*instamt1;
			
			}
			else
			{
				document.getElementById("ins_pre_month").value=(instamt1*instper1)+((curinst-instper1-1)*instamt2);
			}
			if(instper1>=(curinst))
			{
			document.getElementById("ins_bal_rec").value=((instamt1*instper1)+(instamt2*instper2))-(curinst*instamt1);
		
			document.getElementById("bal_instno1").value=instper1-curinst;
			if((instper1-curinst)==0)
				document.getElementById("bal_amt1").value=instamt1;
			else
				document.getElementById("bal_amt1").value=instamt1;
			document.getElementById("bal_instno2").value=instper2;
			document.getElementById("bal_amt2").value=instamt2;
			}
			else
			{
				document.getElementById("ins_bal_rec").value=((instamt1*instper1)+(instamt2*instper2))-(instamt1*instper1)-((curinst-instper1)*instamt2);
				document.getElementById("bal_instno1").value=0;
				document.getElementById("bal_amt1").value=instamt1;
				document.getElementById("bal_instno2").value=instper2-(curinst-instper1);
				document.getElementById("bal_amt2").value=instamt2;
			}
			
			document.getElementById("ins_tot_amt").value=parseInt(document.getElementById("ins_loan_amt").value)-parseInt(document.getElementById("ins_bal_rec").value);
			
		}
		else if(curinst==0)
		{
			var mnth=0,yr=0;
			document.getElementById("ins_pre_month").value=0;
			document.getElementById("ins_bal_rec").value=(instamt1*instper1)+(instamt2*instper2);
			document.getElementById("bal_instno1").value=instper1;
			document.getElementById("bal_amt1").value=instamt1;
			document.getElementById("bal_instno2").value=instper2;
			document.getElementById("bal_amt2").value=instamt2;
			document.getElementById("ins_tot_amt").value=0;
			document.getElementById("multimonth").style.display='';
			if((parseInt(document.getElementById("smonth").value)+1)>12)
			{
				mnth=(parseInt(document.getElementById("smonth").value)+1)-12;
				yr=(parseInt(document.getElementById("syear").value)+1);
			}
			else
			{
				mnth=parseInt(document.getElementById("smonth").value)+1;
				yr=document.getElementById("syear").value;
			}
			
			document.getElementById("multi_month").value=mnth;
			document.getElementById("multi_year").value=yr;
		}
		
	}
		
	}
	
}
function filter_real(evt,item,n,pre)
{
         var charCode = (evt.which) ? evt.which : evt.keyCode;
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

function checkgradepay_RentRecovery(){
	
	
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		document.getElementById("smonth").selectedIndex=0;
		Cleargroups();
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
		Cleargroups();
	}
	else if(document.getElementById("txtEmployeeid").value=="")
	{
		alert("Enter Employee Id");
		clearrows();
		
	}

	else
	{
	var  element1= document.getElementById("deduc_ele").value;
	//alert(element1);
	 if(element1=="D09"){
	

	var emp_id=document.getElementById("txtEmployeeid").value;

   
var url="../../../../Hrm_Emp_monthly_deduction_Updation_NEW?command=checkgradepay&emp_id="+emp_id;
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
		 hide_alldives();
	}
}
