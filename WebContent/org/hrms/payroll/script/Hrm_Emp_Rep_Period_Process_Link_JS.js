var break_slno=new Array();
var break_id=new Array();
var ASSOCIATED_PAY_PROCESS=new Array();
var slno_val=0;
var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var pay_sub_id="";
var pay_bill_processid=new Array();
var bill_type=new Array();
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

function loadMonth(yea,mon)
{
	 
	var sales_year=document.getElementById(yea).value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById(yea).value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById(mon);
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
var url="../../../../Hrm_Emp_Rep_Period_Process_Link_Serv?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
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
	//alert(pay_sub_id);
	document.getElementById("pay_subgroup_id").value=pay_sub_id;
//	document.getElementById("pay_process_id").value="";
//document.getElementById("pay_subgroup_id").selectedIndex=0;
//	document.getElementById("txtEmployeeid").value="";
//	document.getElementById("earning_sub_type").selectedIndex=0;

	clear_dt();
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
	              //alert(command);
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    clear_dt();
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    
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
//	            	    	 document.getElementById("CmdUpdate").disabled=true;
//	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	    clear_dt();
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
//	            	    	 document.getElementById("CmdUpdate").disabled=true;
//	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	    clear_dt();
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
//	            	    	 document.getElementById("CmdUpdate").disabled=true;
//	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	  clear_dt();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="breakup"){
	            	  
	            		 var pay_process_id=document.getElementById("break_up");
	            		    var child=pay_process_id.childNodes;
	            		    for(var c=child.length-1;c>=0;c--)
	            		    {
	            		    	pay_process_id.removeChild(child[c]);
	            		    }
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	 
	            		  len=0;
	            		  var count=baseresponse.getElementsByTagName("count");
	            		  var itemcombo=document.getElementById("break_up");
	            		  var bill_types=document.getElementById("earning_sub_type").value;
	            		  for(var i=0;i<count.length;i++)
	            	         {
	            	            var slno=baseresponse.getElementsByTagName("slno")[i].firstChild.nodeValue;
	            	            var FROM_DATE=baseresponse.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
	            	            var TO_DATE=baseresponse.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
	            	           var  ASSOCIATED_PAY_PROCESS_ID=baseresponse.getElementsByTagName("ASSOCIATED_PAY_PROCESS_ID")[i].firstChild.nodeValue;
	            	           var  BILL_TYPE_ID=baseresponse.getElementsByTagName("BILL_TYPE_ID")[i].firstChild.nodeValue;
	            	           ASSOCIATED_PAY_PROCESS_ID=parseInt(ASSOCIATED_PAY_PROCESS_ID);
	            	           ASSOCIATED_PAY_PROCESS[i]=ASSOCIATED_PAY_PROCESS_ID;
	            	            slno_val=slno_val+1;
	            	            break_slno[i]=slno;
	            	            break_id[i]="slno_"+slno_val;
	            	            var opt =document.createElement("input"); 
	            	            opt.setAttribute("type", "checkbox");
	            	            opt.setAttribute("name", "slno");
	            	            opt.setAttribute("id", break_id[i]);
	            	            opt.setAttribute("onchange", "holiday_count()");
	            	            opt.setAttribute("value",slno);
	            	            var text=document.createTextNode(slno+"-"+FROM_DATE +" _ "+TO_DATE);
	            	            itemcombo.appendChild(opt); 
	            	            itemcombo.appendChild(text);
	            	            var bre=document.createElement("br");
	            	            itemcombo.setAttribute("colour", "green");
	            	            itemcombo.appendChild(bre);
	            	            if(ASSOCIATED_PAY_PROCESS_ID!=0){
	            	            	if(bill_types==BILL_TYPE_ID)
	            	            	document.getElementById(break_id[i]).checked=true;
	            	            	else
	            	            		document.getElementById(break_id[i]).checked=false;
	            	            	document.getElementById(break_id[i]).disabled=true;
	            	            }
	            	            else
	            	            	ASSOCIATED_PAY_PROCESS[i]=0;
	            	         }
	            		  getDetails();
	            	  }
	            	  else{
	            		  alert("Period Break up id Not found to this Employee id Or Already the Breakup Associated with the Process Id");
	            		  clear_one();
	            		  var pay_process_id=document.getElementById("break_up");
		            	    var child=pay_process_id.childNodes;
		            	    for(var c=child.length-1;c>=1;c--)
		            	    {
		            	    	pay_process_id.removeChild(child[c]);
		            	    }
	            	  }
	              }
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
	              else if(command=="processid"){
	            	  loadProcess(baseresponse);
	              }
	              else if(command=="getDetails"){
	            	  loadDetails(baseresponse);
	              }
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";
	            		  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            		  pay_sub_id="";
	            		  if(flag=="success"){
	            			  var PAY_BILL_GROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_GROUP_ID")[0].firstChild.nodeValue;
	            			  var PAY_BILL_SUBGROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_SUBGROUP_ID")[0].firstChild.nodeValue;
		            		  var empname=baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
		            		  var design=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
		            		  document.getElementById("emp_name").value=empname;
			            		document.getElementById("desg_name").value=design;
		            		  document.getElementById("pay_group_id").value=PAY_BILL_GROUP_ID;
		            		  pay_sub_id=PAY_BILL_SUBGROUP_ID;
		            		  getsubgroup();
//		            		  met();
		            		  clear_detail();
		            	  }
		            	  else{
		            		  alert("Employee ID not belongs to this Office");
		            	
		            		  
			            		clear_one();
		            	  }
	              }
		}
	}
}
function process_id(){
	
	if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		document.getElementById("pmonth").selectedIndex=0;
		return false;
	}
 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Office Code ");
		document.getElementById("pmonth").selectedIndex=0;
		return false;
	}
	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("select Paybill group id");
			document.getElementById("pmonth").selectedIndex=0;
			return false;
		}
	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
			alert("select Paybill Sub group id");
			document.getElementById("pmonth").selectedIndex=0;
			return false;
		}
	 else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
			alert("Enter Employee Id");
			document.getElementById("pmonth").selectedIndex=0;
			return false;
		}
	 else if(document.getElementById("pyear").value=="" || 	document.getElementById("pyear").length==0){
	alert("Enter Process year");
	document.getElementById("pmonth").selectedIndex=0;
	return false;
}
		 else{
			 //alert("process_id");
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var syear=document.getElementById("pyear").value;
	var smonth=document.getElementById("pmonth").value;
	var pay_process_id=document.getElementById("pay_process_id");
   var child=pay_process_id.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
   	pay_process_id.removeChild(child[c]);
   }
	var url="../../../../Hrm_Emp_Rep_Period_Process_Link_Serv?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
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
function loadProcess(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
		//alert("Hello");
			var itemcombo=document.getElementById("pay_process_id"); 
			
			
			var leng=baseresponse.getElementsByTagName("PAY_PROCESS_ID").length;
			for(i=0;i<leng;i++)
			{
				
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
           var BILL_TYPE_ID=baseresponse.getElementsByTagName("BILL_TYPE_ID")[i].firstChild.nodeValue;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(PAY_PROCESS_DESC);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  
           pay_bill_processid[i]=PAY_PROCESS_ID;
           bill_type[i]=BILL_TYPE_ID;
			}
           //getsubgroup();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		//getsubgroup();
	}
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("remark").value="";

	document.getElementById("smonth").selectedIndex=0;

	 var pay_process_id=document.getElementById("break_up");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=0;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
}
function getbilltype(){
////	alert("Welcome");
//	var subtype=document.getElementById("earning_sub_type");
//	   var child=subtype.childNodes;
	   var pay_process_id=document.getElementById("pay_process_id").value;
//	   alert(pay_bill_processid.length);
//	   alert(bill_type.length);
	for(var i=0;i<pay_bill_processid.length;i++){

//		alert(pay_bill_processid[i]);
		if(pay_bill_processid[i]==pay_process_id){
			
			document.getElementById("earning_sub_type").value=bill_type[i];
		}
	}
	clear();
}
function emp_check(){
	
	if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		document.getElementById("txtEmployeeid").value="";
		return false;
	}
 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Office Code ");
		document.getElementById("txtEmployeeid").value="";
		return false;
	}
//	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
//			alert("select Paybill group id");
//			document.getElementById("txtEmployeeid").value="";
//			return false;
//		}
//	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
//			alert("select Paybill Sub group id");
//			document.getElementById("txtEmployeeid").value="";
//			return false;
//		}
	
	 else{
	
	var month=document.getElementById("smonth").value;
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
//	var pay_group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;

	var url="../../../../Hrm_Emp_Rep_Period_Process_Link_Serv?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&emp_id="+emp_id;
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

function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
    document.getElementById("emp_name").value="";
    document.getElementById("desg_name").value="";
   // document.getElementById("slno_no").value="";
    emp_check();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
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
};

function getBreakup(){
	var month=document.getElementById("smonth").value;
	document.getElementById("remark").value="";
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
	
	   for(var i=0;i<break_slno.length;i++){
	    	break_slno.splice(i,1);
	    	break_id.splice(i,1);
	 
	    }
	    var slno_val=0;
	
	    if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Unit Code ");
			document.getElementById("smonth").selectedIndex=0;
			return false;
		}
	 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Office Code ");
			document.getElementById("smonth").selectedIndex=0;
			return false;
		}
		 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
				alert("select Paybill group id");
				document.getElementById("smonth").selectedIndex=0;
				return false;
			}
		 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
				alert("select Paybill Sub group id");
				document.getElementById("smonth").selectedIndex=0;
				return false;
			}
		 else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
				alert("Enter Employee Id");
				document.getElementById("smonth").selectedIndex=0;
				return false;
			}
		 else if(document.getElementById("pyear").value=="" || 	document.getElementById("pyear").length==0){
		alert("Enter Process year");
		document.getElementById("smonth").selectedIndex=0;
		return false;
	}
	else if(document.getElementById("pmonth").value=="" || 	document.getElementById("pmonth").length==0){
		alert("select Process Month");
		document.getElementById("smonth").selectedIndex=0;
		return false;
	}
	else if(document.getElementById("pmonth").value=="" || 	document.getElementById("pmonth").length==0){
		alert("select Process Month");
		document.getElementById("smonth").selectedIndex=0;
		return false;
	}
	else if(document.getElementById("pay_process_id").value=="" || 	document.getElementById("pay_process_id").length==0){
		alert("Select Pay  Process Id");
		document.getElementById("smonth").selectedIndex=0;
		return false;
	}
	else if(document.getElementById("earning_sub_type").value=="" || 	document.getElementById("earning_sub_type").length==0){
		alert("Select Pay Bill Type");
		document.getElementById("smonth").selectedIndex=0;
		return false;
	}
	else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter Salary year");
		document.getElementById("smonth").selectedIndex=0;
		return false;
	}
	
	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
//	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_Emp_Rep_Period_Process_Link_Serv?command=breakup&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&pay_subgroup_id="+pay_subgroup_id;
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

function getDetails(){
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var PROCESS_YEAR=document.getElementById("pyear").value;
	var PROCESS_MONTH=document.getElementById("pmonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	var url="../../../../Hrm_Emp_Rep_Period_Process_Link_Serv?command=getDetails";
	url=url+"&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH;
	url=url+"&PROCESS_YEAR="+PROCESS_YEAR+"&PROCESS_MONTH="+PROCESS_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
	url=url+"&EMPLOYEE_ID="+EMPLOYEE_ID;
	//alert(url);
	
	
	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
}
function loadDetails(baseresponse){
	//alert("loadDetails");
	document.getElementById("remark").value.disabled=false;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	var amt_to_given=document.getElementById("earning_sub_type").value;
	if(flag=='success')
    {	var count=baseresponse.getElementsByTagName("count");
    
		for(var i=0;i<count.length;i++)
		{
			var SL_NO=baseresponse.getElementsByTagName("SL_NO")[i].firstChild.nodeValue;
			var BILL_TYPE=baseresponse.getElementsByTagName("BILL_TYPE")[i].firstChild.nodeValue;
			var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
			//alert("SL_NO="+SL_NO);
		if(BILL_TYPE==amt_to_given){
			for(var j=0;j<break_slno.length;j++){
				if(SL_NO==break_slno[j]){
					document.getElementById(break_id[j]).checked=true;
					if(PROCESS_FLOW_ID=='FR'){
						// alert("Your Record Already validated");
						document.getElementById(break_id[j]).disabled=true;
//						document.getElementById("remark").disabled=true;
						 document.getElementById("CmdAdd").disabled=false;
//           	    	 document.getElementById("CmdUpdate").disabled=true;
//           	    	 document.getElementById("CmdDelete").disabled=true;
				    	 document.getElementById("CmdValidate").disabled=false;
					}
					else{
						 document.getElementById("CmdAdd").disabled=false;
//				    	 document.getElementById("CmdUpdate").disabled=false;
//				    	 document.getElementById("CmdDelete").disabled=false;
				    	 document.getElementById("CmdValidate").disabled=false;
					}
				}
			}
		}
		else{
			for(var k=0;k<break_slno.length;k++){
				//alert("SL_NO="+SL_NO);
				//alert("break_slno["+k+"]="+break_slno[k]);
				if(SL_NO==break_slno[k]){
					document.getElementById(break_id[k]).disabled=true;
					var REMARKS=baseresponse.getElementsByTagName("REMARKS")[k].firstChild.nodeValue;
					if(REMARKS==null)
						document.getElementById("remark").value="";
					else
					document.getElementById("remark").value=REMARKS;
				}
			}
		}
		}
		
    }
	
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
	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
			alert("select Paybill Sub group id");
			return false;
		}

else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
	alert("Enter Employee Id");
	return false;
}
else if(document.getElementById("pyear").value=="" || 	document.getElementById("pyear").length==0){
	alert("Enter Process year");
	return false;
}
else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
	alert("select Process Month");
	return false;
}
else if(document.getElementById("pay_process_id").value=="" || 	document.getElementById("pay_process_id").length==0){
	alert("Select Pay  Process Id");
	return false;
}
else if(document.getElementById("earning_sub_type").value=="" || 	document.getElementById("earning_sub_type").length==0){
	alert("Select Pay Bill Type");
	return false;
}
else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
	alert("Enter Salary year");
	return false;
}
else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
	alert("select Salary Month");
	return false;
}
else{
	var cnt=0;
	for(var i=0;i<break_id.length;i++)
	{
		if(document.getElementById(break_id[i]).checked==true){
				cnt=cnt+1;
		}
	}
	if(cnt>0){
		return true;
	}
	else
	{
			alert("Select Period Break Up SLNO");
		return false;
	}
	
	
}
}
function callserver(cmd){
	var val=checkvalidation();
	
	if(val==true){
	var slno="";
	var OFFICE_ID=document.getElementById("txtOffId").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var PROCESS_YEAR=document.getElementById("pyear").value;
	var PROCESS_MONTH=document.getElementById("pmonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	var amt_to_given=document.getElementById("earning_sub_type").value;
	var remarks=document.getElementById("remark").value;
	//var slno=document.getElementById("slno_no").value;
	for(var i=0;i<break_id.length;i++)
	{
		if(document.getElementById(break_id[i]).checked==true && ASSOCIATED_PAY_PROCESS[i]==0)
			slno=slno+"&slno="+break_slno[i];
	}
	var url="../../../../Hrm_Emp_Rep_Period_Process_Link_Serv?command="+cmd;
	url=url+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&PAY_BILL_SUBGROUP_ID="+PAY_BILL_SUBGROUP_ID;
	url=url+"&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH;
	url=url+"&PROCESS_YEAR="+PROCESS_YEAR+"&PROCESS_MONTH="+PROCESS_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
	url=url+"&EMPLOYEE_ID="+EMPLOYEE_ID+"&OFFICE_ID="+OFFICE_ID;
	url=url+"&amt_to_given="+amt_to_given+"&remarks="+remarks+slno;
	//alert(AMT_TOBE_RECOVD_DUR_MONTH);
	//alert(url);

		
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
	}
}
function clear_one(){
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
    document.getElementById("desg_name").value="";
	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	clear_dt();
}
function clear_dt(){

    document.getElementById("remark").disabled=false;
	document.getElementById("CmdAdd").disabled=false;
//	 document.getElementById("CmdUpdate").disabled=true;
//	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
    clear_detail();
}
function clear_detail(){
	
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("remark").value="";
	//document.getElementById("syear").value="";
	document.getElementById("smonth").selectedIndex=0;
	//document.getElementById("pyear").value="";
	document.getElementById("pmonth").selectedIndex=0;
	document.getElementById("pay_process_id").value="";
	 var pay_process_id=document.getElementById("break_up");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=0;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }

	    for(var i=0;i<break_slno.length;i++){
	    	break_slno.splice(i,1);
	    	break_id.splice(i,1);
	 
	    }
	    var slno_val=0;
	
}
function clear(){

	document.getElementById("remark").value="";

	document.getElementById("smonth").selectedIndex=0;

	 var pay_process_id=document.getElementById("break_up");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=0;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
	    for(var i=0;i<break_slno.length;i++){
	    	break_slno.splice(i,1);
	    	break_id.splice(i,1);
	 
	    }
	    var slno_val=0;
}