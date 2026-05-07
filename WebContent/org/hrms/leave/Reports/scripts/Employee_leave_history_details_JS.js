var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var winemp = null;
var winemp1 = null;
var checkState = "Before";
var common = "";
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var seq = 0;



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
    winemp= window.open("../../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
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


function met()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("emp_id").value;
   // var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
   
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
                   
                    document.getElementById("designation").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
               
                   
                   
                  
               
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}
function doParentEmp(emp,name,designation)
{
	// document.frmCurrentPosting.txtEmployeeid.value=emp;
	document.getElementById("emp_id").value=emp;
	document.getElementById("emp_name").value=name;
	document.getElementById("designation").value=designation;
	if(document.getElementById("emp_id").value!="")
	{
		// alert("not null in empid");
		// document.func_as_pay_ele_form.pay_type.focus();
		met();
		
		
		
	}
	document.getElementById("from_date").value="";
	document.getElementById("to_date").value="";
	return true;
	// payband();
	// doFunction('loadempedit','null');
}


function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }
function div_close(){
	if(document.getElementById("leave_his").value=="all")
	document.getElementById("tbody").style.display='none';
	else
		document.getElementById("tbody").style.display='';
}
function nullcheck()
{
	
	if(document.getElementById('emp_id').value=="")
	{
		alert("Enter Employee Id");
		return false;
	}
	else if(document.getElementById('leave_his').value=="period")
	{
		if(document.getElementById('to_date').value==""){
			alert("Select To Date");
			return false;
		}
		else{
		    var str1 = document.getElementById('from_date').value;
		    var str2 = document.getElementById('to_date').value;
	
		  
	        var dt1  = parseInt(str1.substring(0,2),10);
		    var mon1 = parseInt(str1.substring(3,5),10);
		    var yr1  = parseInt(str1.substring(6,10),10);
		    var dt2  = parseInt(str2.substring(0,2),10);
		    var mon2 = parseInt(str2.substring(3,5),10);
		    var yr2  = parseInt(str2.substring(6,10),10);
		    var date1 = new Date(yr1, mon1, dt1);
	        var date2 = new Date(yr2, mon2, dt2);
	      
	        
		    if(date2 < date1)
		    {
		        alert("To date cannot be greater than from date");
		        return false;
		    } 
		}
		
		
	}
	return true;
}

function Generate12()
{

	var val= nullcheck();
	if(val==true){
	
	var url="../../../../../Leave_History_Details_Serv?command=Report";
	
	  var emp_id=document.getElementById('emp_id').value;
	  var cmbReportType=document.getElementById('report').value;
	  var from_date=document.getElementById('from_date').value;
	  var to_date=document.getElementById('to_date').value;
      url=url+"&empid="+emp_id+"&finyearto="+to_date+"&finyearfrom="+from_date+"&cmbReportType="+cmbReportType;
	 
	  //var url="../../../../../Leave_History_Details_Serv?command=Report&empid="+emp_id+"&finyearto="+fin_year_to+"&finyearfrom="+fin_year_from+"&cmbReportType="+cmbReportType;
 
       // alert(url);
	   document.emp_leave_history.action=url;
	   document.emp_leave_history.submit();
	}
}
function checkvalidation(){
	if(document.emp_leave_history.from_date.value>document.emp_leave_history.to_date.value){
		alert("From year Greaterthan to year");
	return false;
	}
	else
		return true;
}





































