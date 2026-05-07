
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
	window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}
function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	 call('empdetails')	;
	

}

function getxmlhttpObject()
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



function call(command) {
	
		xmlhttp = getxmlhttpObject();
		xmlhttp1 = getxmlhttpObject();
		xmlhttpp = getxmlhttpObject();
		if (xmlhttp == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		if (xmlhttp1 == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		if (xmlhttpp == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		
		var url = "",url1="",url11="";
		
		if (command == "empdetails") {

			var empid=document.getElementById("txtEmployeeid").value;
		
			url11 = "../../../../DP_Charge_Memo?command=empdetails&empid="+empid;
		alert(url11);
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		
		if (command == "addvalues") {

			var empid=document.getElementById("txtEmployeeid").value;
			var designation=document.getElementById("desg_id").value;
			var officeid=document.getElementById("txtOffId").value;
			var memono=document.getElementById("memono").value;
			var memodate=document.getElementById("memodate").value;
			var memogist=document.getElementById("memogist").value;
			
			var naturememo="";
			for (var i=0; i < document.chargememo.naturememo.length; i++)
			   {
			   if (document.chargememo.naturememo[i].checked)
			      {
				   naturememo = document.chargememo.naturememo[i].value;
			      }
			   }
			var authorityname=document.getElementById("authorityname").value;
			var authoritydesignation=document.getElementById("authoritydesignation").value;
			
			
			memostatus=document.getElementById("memostatus").value;
			var remarks=document.getElementById("remarks").value;
			
			url11 = "../../../../DP_Charge_Memo?command=Add&empid="+empid+"&designation="+designation+"&memono="+memono+"&memodate="+memodate+"&memogist="+memogist+"&naturememo="+naturememo+"&authorityname="+authorityname+"&authoritydesignation="+authoritydesignation+"&memostatus="+memostatus+"&remarks="+remarks+"&officeid="+officeid+"";
		alert(url11);
			xmlhttpp.open("POST", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		
		
}

function stateChanged() {
	
	 
	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			
			 var i=0;
  	 
  	  
  	    var responsee="";
  	  responsee = xmlhttpp.responseXML.getElementsByTagName("response")[0];
			command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
			
		
			if (command1 == "empdetails") {
			
				if (flag1 == 'success') {
					
					document.getElementById("emp_name").value=responsee.getElementsByTagName("empname")[0].firstChild.nodeValue;	
					document.getElementById("desg_name").value=responsee.getElementsByTagName("designation")[0].firstChild.nodeValue;	
					document.getElementById("desg_id").value=responsee.getElementsByTagName("designationid")[0].firstChild.nodeValue;	
					document.getElementById("empofficeid").value=responsee.getElementsByTagName("empofficeid")[0].firstChild.nodeValue;	
				}
			}
			
			if (command1 == "Add") {
				
				if (flag1 == 'success') {
					
					alert('Record Added Successfully');
					clearAll();
					
				}else{
					alert('Erro in insert');
				}
			}
			
		}
	}
}

function clearAll()
{
	try
	{

	document.getElementById("remarks").value="";
	document.getElementById("memostatus").selectedIndex=0;
	document.getElementById("authoritydesignation").value="";
	
	document.getElementById("authorityname").value="";
	
	document.getElementById("memogist").value="";
	document.getElementById("memodate").value="";
	
	
	document.getElementById("memono").value="";
	//document.getElementById("memono").length=1;
	document.getElementById("desg_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	for (var i=0; i < document.chargememo.naturememo.length; i++)
	   {
	  
		 document.chargememo.naturememo[i].checked=false;
	     
	   }
	}
	catch(f)
	{
		alert(f);
	}
	
}

