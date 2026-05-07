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
function ValidateEarn()
{
	var OFFICE_ID=document.getElementById("txtOffId").value;
	var ACCOUNTING_UNIT_ID=document.getElementById("cmbAcc_UnitCode").value;
	var ACCOUNTING_FOR_OFFICE_ID=document.getElementById("cmbOffice_code").value;
	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var SALARY_PROCESS_ID=document.getElementById("pay_process_id").value;
	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_Emp_monthly_earnings_Validation?command=ValidateData&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
	   url=url+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID+"&OFFICE_ID="+OFFICE_ID;
	   url=url+"&PAY_BILL_SUBGROUP_ID="+PAY_BILL_SUBGROUP_ID;
	   var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	ValidateData(req);
	    };
	    req.send(null); 
	
	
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
	var url="../../../../Hrm_Emp_monthly_earnings_Validation?command=View&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH+"&SALARY_PROCESS_ID="+SALARY_PROCESS_ID;
	   url=url+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&ACCOUNTING_UNIT_ID="+ACCOUNTING_UNIT_ID+"&ACCOUNTING_FOR_OFFICE_ID="+ACCOUNTING_FOR_OFFICE_ID+"&OFFICE_ID="+OFFICE_ID;
	   url=url+"&PAY_BILL_SUBGROUP_ID="+PAY_BILL_SUBGROUP_ID;
	   var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    };
	    req.send(null); 
	
}

function viewResponse(req){
	 if(req.readyState==4){ 
       if(req.status==200){
      response=req.responseXML.getElementsByTagName("response")[0]; 
      // alert(baseres.length);
         	changepagesize();
			//changepage();
          statusflag=true;
       }
   }
}

function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("count").length;

	var cmbpage = document.getElementById("cmbpage");	 

	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject) {
			cmbpage.add(option, null);
		}
	}
	changepage();

}

function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("count").length;	
	
	
	
	
	
	if(response.getElementsByTagName("flag")[0].firstChild.nodeValue=="success")
		{
		
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
		
		
	for ( var i = ll; i < ul; i++) {
		var SLNO = response.getElementsByTagName("SINO")[i].firstChild.nodeValue;
		
		var EMP_ID = response.getElementsByTagName("EMP_ID")[i].firstChild.nodeValue;				
		var EMP_NAME = response.getElementsByTagName("EMP_NAME")[i].firstChild.nodeValue;
		var DESIG = response.getElementsByTagName("DESIG")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		
		var tr = document.createElement("TR");
		
		
		
		var td1 = document.createElement("TD");
		
		var tid = document.createTextNode(SLNO);
		td1.appendChild(tid);
		td1.align="center";
		tr.appendChild(td1);
		
		var td2 = document.createElement("TD");
		var tides = document.createTextNode(EMP_ID);
		td2.appendChild(tides);
		td2.align="center";
		tr.appendChild(td2);
		
		var td3 = document.createElement("TD");
		var tides = document.createTextNode(EMP_NAME);
		td3.appendChild(tides);
		
		tr.appendChild(td3);
		
		var td9 = document.createElement("TD");
		var tides = document.createTextNode(DESIG);
		td9.appendChild(tides);
		
		tr.appendChild(td9);
		

		var td4=document.createElement("td");
		var but=document.createElement("input");
		but.setAttribute("type", "button");
		but.setAttribute("id", EMP_ID);
		but.setAttribute("name", EMP_ID);
		but.setAttribute("value", "View Earnings Breakup");
		but.setAttribute("onclick", "LoadData("+EMP_ID+")");
		td4.setAttribute("align", "center");
		td4.appendChild(but);
		tr.appendChild(td4);
		
		tlist.appendChild(tr);
		seq++;
	}
	
	
	}catch(err){
	}
	var view1 = response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	if(view1=="FR")
	{
		alert("Record Validated");
		document.getElementById("Validate").disabled=true;
	}
	
	
	
	}
				
		
}

function LoadEarnings()
{
	 var emp_id=document.getElementById("txtEmployeeid").value;
	 var salary_year=document.getElementById("salary_year").value;
	 var salary_month=document.getElementById("salary_month").value;
	 
		
	 empnameshow();
	 var url="../../../../Hrm_Emp_monthly_earnings_Validation?command=Loadingdata&emp_id="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        LoadEarningsdata(req);
	    };
	    req.send(null);
	
}

function LoadingEarnings(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{	
			 var iframe=document.getElementById("showearningsdata");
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


function LoadEarningsdata(req)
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

function  LoadingBreakupDetails(breakupno,emp_id)
{
	
	var salary_year=document.getElementById("salary_year").value;
	var salary_month=document.getElementById("salary_month").value;
	
	 if (winemp && winemp.open && !winemp.closed) 
	    {
	       winemp.resizeTo(500,600);
	       winemp.moveTo(200,200); 
	       winemp.focus();
	       return ;
	    }
	      // alert('test11111');     
	    winemp= window.open("../../../../org/hrms/payroll/jsp/Hrm_Emp_earningspopupView.jsp?empId="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month+"&breakupno="+breakupno,"Employeesearch1","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	    winemp.moveTo(250,250);  
	    winemp.focus();
	   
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
	
}






function LoadData(emp_id)
{
	var salary_year=document.getElementById("syear").value;
	var salary_month=document.getElementById("smonth").value;
	
	
	 if (winemp && winemp.open && !winemp.closed) 
	    {
	       winemp.resizeTo(500,600);
	       winemp.moveTo(200,200); 
	       winemp.focus();
	       return ;
	    }
	      // alert('test11111');     
	    winemp= window.open("../../../../org/hrms/payroll/jsp/Hrm_Emp_earningspopup1.jsp?empId="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month,"Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	    winemp.moveTo(250,250);  
	    winemp.focus();
	   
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
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}

function LoadEarningsView()
{

	 var emp_id=document.getElementById("txtEmployeeid").value;
	 var salary_year=document.getElementById("salary_year").value;
	 var salary_month=document.getElementById("salary_month").value;
	 var breakupno=document.getElementById("breakupno").value;
		
	 empnameshow();
	 emphracca();
	 var url="../../../../Hrm_Emp_monthly_earnings_Validation?command=LoadingEarnings&emp_id="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month+"&breakupno="+breakupno;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	LoadingEarnings(req);
	    };
	    req.send(null);
	

}
function emphracca()
{
	 var emp_id=document.getElementById("txtEmployeeid").value;
	 var salary_year=document.getElementById("salary_year").value;
	 var salary_month=document.getElementById("salary_month").value;
	 var breakupno=document.getElementById("breakupno").value;
	 var url="../../../../Hrm_Emp_monthly_earnings_Validation?command=LoadingBasicHRA&emp_id="+emp_id+"&salary_year="+salary_year+"&salary_month="+salary_month+"&breakupno="+breakupno;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        LoadBasicHRAdata(req);
	    };
	    req.send(null);
	 
}
function LoadBasicHRAdata(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{
			 var response=req.responseXML.getElementsByTagName("response")[0];
             
             var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            
             if(flag=='success')
             {
            	 document.getElementById("pay_band").value=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
            	 document.getElementById("grade_pay").value=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
            	 document.getElementById("hra_code").value=response.getElementsByTagName("hra")[0].firstChild.nodeValue;
            	 document.getElementById("cca_code").value=response.getElementsByTagName("cca")[0].firstChild.nodeValue;
            	 
             }
             else
             {
             }
			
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
	   //alert(url);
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
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              //alert(command);
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    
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
	
	               	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	            	
	            		  met();
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this paybill group");
	            		  clear_all();
	            	  }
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
		}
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
}
function loadProcess(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	//alert("Hello");
			var itemcombo=document.getElementById("pay_process_id");       
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
           var pay_desc=PAY_PROCESS_ID+"-"+PAY_PROCESS_DESC;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(pay_desc);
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
}
function Cleargroups()
{
	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pay_process_id").selectedIndex=0;
	document.getElementById("pay_subgroup_id").selectedIndex=0;

	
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
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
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
	
    document.getElementById("txtEmployeeid").value=emp;
    document.getElementById("emp_name").value=name;
    document.getElementById("desg_name").value=designation;
    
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
               
           
                    
                   
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);                
                    //ExistDetails();
                   
                    
                    
                     
                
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
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id;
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
function clear_all(){
	document.getElementById("lic_amt_rec").value="";
	document.getElementById("lic_policy").value="";
	document.getElementById("lic_branch").value="";
	document.getElementById("remark").value="";
	document.getElementById("syear").value="";
	document.getElementById("smonth").value="";
	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_group_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	clear_detail();
	hide_details();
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
	
	
	 else {			
			return true;
		}
}
	
function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("syear").value=year;
	 loadMonth();
	 
}
