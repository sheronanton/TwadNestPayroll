var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;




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
    for(i=month-1;i>month-7;i--)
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

function  ExistDetails()
{

	var element=document.getElementById("earning_ele").value;

	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var slno_no=document.getElementById("slno_no").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	   var url="../../../../Hrm_Emp_monthly_Earnings_Updation?command=details&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH;
	   url=url+"&EMPLOYEE_ID="+EMPLOYEE_ID+"&PAY_ELEMENT_ID="+element+"&slno_no="+slno_no;

	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
function getpayelement(){
	var sub_type=document.getElementById("earning_sub_type").value;
	var earning_ele=document.getElementById("earning_ele");
    var child=earning_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	earning_ele.removeChild(child[c]);
    }
    
	var url="../../../../Hrm_Emp_monthly_Earnings_Updation?command=getpayelement&sub_type="+sub_type;
	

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
	var url="../../../../Hrm_Emp_monthly_Earnings_Updation?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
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
var url="../../../../Hrm_Emp_monthly_Earnings_Updation?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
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
		{		
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	             
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	document.getElementById("earning_ele").selectedIndex=0;
	            	    	clear_detail();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    	document.getElementById("earning_ele").selectedIndex=0;
	            	    	clear_detail();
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
	            	    		document.getElementById("earning_ele").selectedIndex=0;
	            	    		clear_detail();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    	document.getElementById("earning_ele").selectedIndex=0;
	            	    	clear_detail();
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
	            	    		document.getElementById("earning_ele").selectedIndex=0;
	            	    		clear_detail();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    	document.getElementById("earning_ele").selectedIndex=0;
	            	    	clear_detail();
	            	    }
	              }
	              else if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record validated Successfully");
	
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    		document.getElementById("earning_ele").selectedIndex=0;
	            	    		clear_detail();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	          
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";

	            		var pay_process_id=document.getElementById("slno_no");
	            	    var child=pay_process_id.childNodes;
	            	    for(var c=child.length-1;c>=1;c--)
	            	    {
	            	    	pay_process_id.removeChild(child[c]);
	            	    }
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	  
	            		  var count=baseresponse.getElementsByTagName("count");
	            		  var itemcombo=document.getElementById("slno_no");
	            		  for(var i=0;i<count.length;i++)
	            	         {
	            	            var slno=baseresponse.getElementsByTagName("slno")[i].firstChild.nodeValue;
	            	            var FROM_DATE=baseresponse.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
	            	            var TO_DATE=baseresponse.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
	            	            var opt =document.createElement("option"); 
	            	            var text=document.createTextNode(FROM_DATE +" - " + TO_DATE);
	            	            opt.setAttribute("value",slno);
	            	            opt.appendChild(text);
	            	            itemcombo.appendChild(opt);  
	            	         }
	            		  document.getElementById("emp_name").value=baseresponse.getElementsByTagName("Emp_Name")[0].firstChild.nodeValue;
	            		  document.getElementById("pay_subgroup_id").value=baseresponse.getElementsByTagName("subgroup_desc")[0].firstChild.nodeValue;
	            		  document.getElementById("pay_group_id").value=baseresponse.getElementsByTagName("group_desc")[0].firstChild.nodeValue;
	            		  document.getElementById("desg_name").value=baseresponse.getElementsByTagName("Designation")[0].firstChild.nodeValue;
	            		  document.getElementById("pay_process_id").value=baseresponse.getElementsByTagName("process_desc")[0].firstChild.nodeValue;
	            		document.getElementById("earning_sub_type").selectedIndex=0;
	            		document.getElementById("earning_ele").selectedIndex=0;
	            		clear_detail();
//	            		  met();
	            	  }
	            	  else if(flag=="breakup"){
	            		  alert("Period Break up id Not found to this Employee id");
	            		  document.getElementById("txtEmployeeid").value="";
	            		  var pay_process_id=document.getElementById("slno_no");
		            	    var child=pay_process_id.childNodes;
		            	    for(var c=child.length-1;c>=1;c--)
		            	    {
		            	    	pay_process_id.removeChild(child[c]);
		            	    }
	            			document.getElementById("earning_sub_type").selectedIndex=0;
		            		document.getElementById("earning_ele").selectedIndex=0;
	            		  clear_all();
	            	  }
	            	  else{
	            		  
	            		  
	            		  	var emp_id=document.getElementById("txtEmployeeid").value;
	            			
	            			var acc_off_id=document.getElementById("cmbOffice_code").value;
//	            			
	            			var syear=document.getElementById("syear").value;
	            			var smonth=document.getElementById("smonth").value;
	            			getEmployeeDetails(emp_id,acc_off_id,syear,smonth)
	            		  
//	            		  alert("Employee ID not belongs to this paybill group");
//	            		  var pay_process_id=document.getElementById("slno_no");
//		            	    var child=pay_process_id.childNodes;
//		            	    for(var c=child.length-1;c>=1;c--)
//		            	    {
//		            	    	pay_process_id.removeChild(child[c]);
//		            	    }
//	            			document.getElementById("earning_sub_type").selectedIndex=0;
//		            		document.getElementById("earning_ele").selectedIndex=0;
//	            			document.getElementById("txtEmployeeid").value="";
//	            		  clear_all();
	            	  }
	              }
	              else if(command=="details"){
	            	  loadDetails(baseresponse);
	              }
	            
	              else if(command=="getpayelement"){
	            	  loadelement(baseresponse);
	              }
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
		}
	}
}
function clear_subtype(){
document.getElementById("earning_sub_type").selectedIndex=0;
document.getElementById("earning_ele").selectedIndex=0;
clear_detail();

}
function loadelement(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("earning_ele");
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
	document.getElementById("earning_ele").selectedIndex=0;
	clear_detail();
}
function loadProcess(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
		
			var itemcombo=document.getElementById("pay_process_id");       
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(PAY_PROCESS_DESC);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  

           getsubgroup();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		getsubgroup();
	}
}
function loadsubgroup(baseresponse){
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
	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("earning_ele").selectedIndex=0;
	clear_all();
}
function clear_det(){
//	document.getElementById("pay_process_id").value="";
//	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("earning_ele").selectedIndex=0;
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
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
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
    document.getElementById("emp_name").value="";
    document.getElementById("desg_name").value="";
    document.getElementById("slno_no").value="";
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
                 //  alert( document.Leave_surrender.formstat.value);                
                    //ExistDetails();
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
function emp_check(){
	var month=document.getElementById("smonth").value;
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
	 var pay_process_id=document.getElementById("slno_no");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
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
//	var pay_group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
//	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_Emp_monthly_Earnings_Updation?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;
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
		var amt_to_be_given=baseresponse.getElementsByTagName("PAY_ELEMENT_VALUE")[0].firstChild.nodeValue;
		if(baseresponse.getElementsByTagName("REMARKS")[0].firstChild!=null){
		var REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		}
		var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
		document.getElementById("amt_to_given").value=amt_to_be_given;
		document.getElementById("remark").value=REMARKS;
		if(PROCESS_FLOW_ID=='FR'){
			 alert("Your Record Already validated");
			 document.getElementById("amt_to_given").disabled=true;
				document.getElementById("remark").disabled=true;
    		 document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=true;
	    	 document.getElementById("CmdDelete").disabled=true;
	    	 document.getElementById("CmdValidate").disabled=true;
		}else{
			 document.getElementById("amt_to_given").disabled=false;
				document.getElementById("remark").disabled=false;
			document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=false;
	    	 document.getElementById("CmdDelete").disabled=false;
	    	 document.getElementById("CmdValidate").disabled=false;
		}
    }
	else if(flag=="NOT")
		{
			alert("Special Compensatory Allowance not applicable for this Employee");
			document.getElementById("earning_ele").selectedIndex=0;
			clear_detail();
		}
	else{
		clear_detail();
	}
}
function clear_detail(){
	
	document.getElementById("amt_to_given").value="";
	document.getElementById("remark").value="";
	document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	 document.getElementById("amt_to_given").disabled=false;
		document.getElementById("remark").disabled=false;
	
		
}
function clear_all(){


//	document.getElementById("smonth").selectedIndex=0;

	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("amt_to_given").value="";
	 document.getElementById("slno_no").value="";
	 var pay_process_id=document.getElementById("slno_no");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
	clear_detail();
}
function clear_one(){
	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_group_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("earning_ele").selectedIndex=0;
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

	 else if(document.getElementById("slno_no").value=="" || 	document.getElementById("slno_no").length==0){
		alert("Enter Period Break no");
		return false;
	}
	 else if(document.getElementById("earning_sub_type").value=="" || 	document.getElementById("earning_sub_type").length==0){
			alert("Select Earnings Sub Type");
			return false;
		}
	 else if(document.getElementById("earning_ele").value=="" || 	document.getElementById("earning_ele").length==0){
			alert("Select Earnings Element");
			return false;
		}
	 else if(document.getElementById("amt_to_given").value=="" || 	document.getElementById("amt_to_given").length==0){
			alert("Select Amount TO BE Given");
			return false;
		}
	 else {			
			return true;
		}
}
function callserver(cmd){
	var val=checkvalidation();
	
	if(val==true){
	
	var OFFICE_ID=document.getElementById("txtOffId").value;
	var element=document.getElementById("earning_ele").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	var amt_to_given=document.getElementById("amt_to_given").value;
	var remarks=document.getElementById("remark").value;
	var slno=document.getElementById("slno_no").value;
	var url="../../../../Hrm_Emp_monthly_Earnings_Updation?command="+cmd+"&PAY_ELEMENT_ID="+element;
	url=url+"&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH;
	url=url+"&EMPLOYEE_ID="+EMPLOYEE_ID+"&OFFICE_ID="+OFFICE_ID;
	url=url+"&amt_to_given="+amt_to_given+"&remarks="+remarks+"&slno="+slno;
	//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	//alert(url);
	amt_to_given=parseInt(amt_to_given);
//	alert(amt_to_given);
	if(element=='E14' && amt_to_given!=50 && amt_to_given!=75 && amt_to_given!=100 && amt_to_given!=150 && amt_to_given!=200 && amt_to_given!=250 )
		{
			alert("Special Compensatory Amount should be 50,75,100 . ");
			document.getElementById("amt_to_given").value="";
			
		}
	else
		{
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
	


function relieved_eployee(emp_details,brk_prd)
{

	if(emp_details[0]=="SUCCESS")
	{
		var j=0;
	var emp_name=emp_details[2];
	var DESIGNATION=emp_details[3];
	var Pay_Bill_Group_Id=emp_details[4];
	var PAY_BILL_GROUP_Desc=emp_details[5];
	var PAY_BILL_SUBGROUP_ID=emp_details[6];
	var Pay_Bill_Sub_Group_Desc=emp_details[7];
	var PAY_PROCESS_ID=emp_details[9];
	var PAY_PROCESS_DESC=emp_details[10];
	var PAY_PROCESS_STATUS_ID=emp_details[8];

		document.getElementById("emp_name").value="";

		var pay_process_id=document.getElementById("slno_no");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
	 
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
		document.getElementById("pay_subgroup_id").value=PAY_BILL_SUBGROUP_ID+" - "+Pay_Bill_Sub_Group_Desc;
		document.getElementById("pay_group_id").value=Pay_Bill_Group_Id+" - "+PAY_BILL_GROUP_Desc;
		document.getElementById("desg_name").value=DESIGNATION;
		document.getElementById("pay_process_id").value=PAY_PROCESS_ID+" - "+PAY_PROCESS_DESC;
		  
		  
		 
		  var itemcombo=document.getElementById("slno_no");
		  try
		  {
		  for(var i=0;i<parseInt(brk_prd[0]);i++)
	         {
			  	j=j+1;
	            var slno=brk_prd[j];
	        	j=j+1;
	            var FROM_DATE=brk_prd[j];
	        	j=j+1;
	            var TO_DATE=brk_prd[j];
	            var opt =document.createElement("option"); 
	            var text=document.createTextNode(FROM_DATE +" - " + TO_DATE);
	            opt.setAttribute("value",slno);
	            opt.appendChild(text);
	            itemcombo.appendChild(opt);  
	        	j=j+1;
	        	j=j+1;
	        	j=j+1;
	         }
		  }
		  catch(e)
		  {
			  
		  }
		document.getElementById("earning_sub_type").selectedIndex=0;
		document.getElementById("earning_ele").selectedIndex=0;
		clear_detail();
//		  met();
	  }
	  if(brk_prd[0]=="FAIL"){
		  alert("Period Break up id Not found to this Employee id");
		  document.getElementById("txtEmployeeid").value="";
		  var pay_process_id=document.getElementById("slno_no");
  	    var child=pay_process_id.childNodes;
  	    for(var c=child.length-1;c>=1;c--)
  	    {
  	    	pay_process_id.removeChild(child[c]);
  	    }
			document.getElementById("earning_sub_type").selectedIndex=0;
  		document.getElementById("earning_ele").selectedIndex=0;
		  clear_all();
	  }
	  

	
	
	}
	else{
	  
	  alert("Employee ID not belongs to this paybill group");
	 javascript:location.reload(true);
  }
}
