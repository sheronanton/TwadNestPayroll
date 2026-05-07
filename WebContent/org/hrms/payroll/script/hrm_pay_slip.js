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
function getTransport() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
		try {
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} catch (e2) {
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') {
		req = new XMLHttpRequest();
	}
	return req;
}

function numbersonly1(e, t) {
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		return true;
	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}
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
function doFunction(Command,param)
{
    var empid=document.loan_appl.eid.value;
    if(Command=='loadempedit')
    {
        var check=notNull(null);
        if(check)
        {
                startwaiting(document.frmCurrentPosting) ;
                service=null;
                var url="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empid;
                req.open("GET",url,true);
                req.onreadystatechange=handleResponse;
                if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();  
        }        
    }
}
function doParentEmp(emp, name, designation) {
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;
//	callServer('Get', 'null');
}

function met()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("eid").value;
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
//        	  alert(xmlhttp.responseText);               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                    clear1();
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                   // alert("flag=====>");
//                    document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue
                    
                     name=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
//                    alert(name);
                    document.getElementById("ename").value=name;
//                    alert("name========"+name);
                    document.getElementById("edesg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);                
                    //ExistDetails();
                    
                   // else
                  //  {
                   // 	alert("hai");
                    //    alert("Employee ID not belongs to this Office.");
                    //    clear1();
                  //  }
                    
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}

function clearAll() {
	document.getElementById('eid').value = "";
	document.getElementById('ename').value = "";
	document.getElementById('edesg').value = "";
    document.loan_appl.eff_year.value='';
    document.loan_appl.eff_month.selectedIndex = 0;
}
function nullCheck()
{
	if (document.loan_appl.eid.value=="") {
		alert("Enter Employee Id");
		return false;
	}
else if (document.loan_appl.eff_year.value.length!=4) {
		alert("Enter Valid Year");
		return false;
	}
	else if (document.loan_appl.eff_month.selectedIndex == 0) {
		alert("Select the Month");
		return false;
	}
	return true;
}
function Exit() {
	self.close();
}

