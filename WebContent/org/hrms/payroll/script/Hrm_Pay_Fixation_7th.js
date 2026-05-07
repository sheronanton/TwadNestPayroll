var payLevelId=null;
var paylevelid=null;
var gradepay=null;
var seq=0;
var employeeId=new Array();
var employeeName=new Array();
var designation=new Array();
var postStausDesc=new Array();

var payPaybandDet=new Array();
var gpayAmt=new Array();
var drnsAllowance=new Array();
var preEmolts=new Array();

var reBasicPay=new Array();
var rePersPay=new Array();

var offOrderProNo=new Array();
var offOrderRegDate=new Array();
var OtherRelavantInfo=new Array();

var appLevelCellMatrix=new Array();
var empGradeTypye=new Array();
var amtRoundtext=new Array();

var prePayBandcombo=new Array();
var preGradePaycombo=new Array();
var payLevelMinMaxtext=new Array();
var levelPayMatrixcombo=new Array();
var signOffDesigcombo=new Array();
var paybandmatrix=new Array();
var desigidform=new Array();
var paydixason=new Array();
var spyflag=new Array();

function getxmlhttpObject(){
 var req = false;
 try {
       req= new ActiveXObject("Msxml2.XMLHTTP");
 }
 catch (e) {
       try {
            req = new ActiveXObject("Microsoft.XMLHTTP");
       }
       catch (e2) {
            req = false;
       }
 }
 if (!req && typeof XMLHttpRequest != 'undefined') {
       req = new XMLHttpRequest();
 }   
 return req;
} 
var winemp=null;
function servicepopupSR(){
	
    if (winemp && winemp.open && !winemp.closed){
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }  
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_7th.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus(); 
}
function doParentEmp(emp,name,designation){
    document.getElementById("empId").value=emp;
    getEmp();
}
function desigpopup(){
    if (winemp && winemp.open && !winemp.closed) {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }  
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/Hrm_pay_Desig_popup.jsp","Desigsearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
}
function doDesig(desig){
	var desigIdDesc = desig.split("-");
	document.getElementById("desigId").value=desigIdDesc[0];
	document.getElementById("empDesig").value=desigIdDesc[1];
}

function getvalue(){
	
	var dat=document.getElementById("payfixDate").value;
	document.getElementById("existhead").innerHTML="Existing Pay Details under 6th Pay Commission " + dat;
 	document.getElementById("preHead").innerHTML="Basic Pay (Pay in the Pay Band + Grade Pay)<br> in the Pre-Revised Structure as on  " + dat;
 	document.getElementById("prvdaHead").innerHTML="Dearness Allowance Sanctioned as on  " + dat;
 	document.getElementById("emlHead").innerHTML="Emoluments as on  " + dat;
 	document.getElementById("desgHead").innerHTML="Designation as on  " + dat;
 	document.getElementById("reviHead").innerHTML="Revised Pay Details as per 7th Pay Commission as on  " + dat;
 	
 	getnewEmpDet();
 	
}
function getnewEmpDet(){

	var empId=document.getElementById("empId").value;
	var dat=document.getElementById("payfixDate").value;
	 
	
	var spiltyear=dat.split("/");
	var fixyear=spiltyear[2];
	var fixmonth=spiltyear[1];
	
	
	
	var url = "../../../../Hrm_Pay_Fixation_7th?command=getnewEmpDet&empId="+empId+"&fixyear="+fixyear+"&fixmonth="+fixmonth; 
	//alert(url)
	 var req=getxmlhttpObject();
	   req.open("POST",url,true);
	   req.onreadystatechange=function(){
	        processResponse(req);
	   };
	   req.send(null);

}

function getEmp(){
	var empId=document.getElementById("empId").value;
	var url = "../../../../Hrm_Pay_Fixation_7th?command=getEmp&empId="+empId; 
	//alert(url)
	 var req=getxmlhttpObject();
	   req.open("POST",url,true);
	   req.onreadystatechange=function(){
	        processResponse(req);
	   };
	   req.send(null);
}
function getgradepay(){
	
	var deduc_ele=document.getElementById("new_gpay");
    var child=deduc_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	deduc_ele.removeChild(child[c]);
    }
	var emp_id=document.getElementById("empId").value;
	var band=document.getElementById("new_payband").value;

	var url="../../../../Hrm_Pay_Fixation_7th?command=grade&emp_id="+emp_id+"&payband="+band;
	//alert(url);
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	};
	req.send(null);
}
function getpayband() {
	var band="";
	var payid=document.getElementById("new_payband");	
	band=payid.options[payid.selectedIndex].text;
	document.getElementById("payBand").value=band;
	document.getElementById("gradeBand").value="";
}
function getgrade(){
	var gradepayband="";
	var gradeid=document.getElementById("new_gpay");	
	gradepayband=gradeid.options[gradeid.selectedIndex].text;
	document.getElementById("gradeBand").value=gradepayband;
	
}
function newresponse(req){
    if(req.readyState==4)
    {
      if(req.status==200)
       {  
   	 //alert(req.responseText);
    	var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
  		 if(command=="grade"){
  			if(flag=="success"){
  				     loadgradepay(baseresponse);
  			   }
  				
  		}
       }
    }
}
function getDAPercen(){
var dat=document.getElementById("payfixDate").value;
	 
	
	var spiltyear=dat.split("/");
	var fixyear=spiltyear[2];
	var fixmonth=spiltyear[1];
	var url="../../../../Hrm_Pay_Fixation_7th?command=getDAPercen&fixyear="+fixyear+"&fixmonth="+fixmonth;
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
		processResponse(req);
	};
	req.send(null);
}
function getLevelPay(){
	//alert("getLevelPay");
	var gradePay="";
	gradePay=document.getElementById("gradepayonly").value;
	var url="../../../../Hrm_Pay_Fixation_7th?command=getLevelPay&gradePay="+gradePay;
	//alert("QQQ=> "+url);
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
		processResponse(req);
	};
	req.send(null);
}
function loadgradepay(base){
    var count=base.getElementsByTagName("grade");
    var itemcombo=document.getElementById("new_gpay");
    for(var i=0;i<count.length;i++){
       var PAY_ELEMENT_ID=base.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue;
       var PAY_ELEMENT_NAME=base.getElementsByTagName("GRADEPAY")[i].firstChild.nodeValue;
       var opt =document.createElement("option"); 
       var text=document.createTextNode(PAY_ELEMENT_NAME);
       opt.setAttribute("value",PAY_ELEMENT_ID);
       opt.appendChild(text);
       itemcombo.appendChild(opt);  
    }
    document.getElementById("new_gpay").value=gradepay;
}
function getLevelPayMst(cmdValue){
	
	
	var sugApplicableAmt=document.getElementById("sugApplicableAmt");
    var child=sugApplicableAmt.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	sugApplicableAmt.removeChild(child[c]);
    }
	
	var revisedPay=document.getElementById("revisedPay").value;
	var url="../../../../Hrm_Pay_Fixation_7th?command=getLevelPayMst&cmdValue="+cmdValue+"&revisedPay="+revisedPay;
	//alert(url)
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
		processResponse(req);
	};
	req.send(null);
}
function processResponse(req){
	if(req.readyState==4){
		if(req.status==200){		
		//	alert(req.responseText);
		if(req.responseXML.getElementsByTagName("response")[0]!=null){
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
			      }
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              if(command=="getEmp"){
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	if(document.getElementById("txtOffId").value==baseresponse.getElementsByTagName("Office_Id")[0].firstChild.nodeValue){
			            	    	
	            	    		   /* var employee_id = baseresponse
									.getElementsByTagName("employee_id")[0].firstChild.nodeValue;*/
			            	    	var empname = baseresponse
									.getElementsByTagName("empname")[0].firstChild.nodeValue;
			            	    	var Designation_Id = baseresponse
									.getElementsByTagName("Designation_Id")[0].firstChild.nodeValue;
			            	    	var Designation = baseresponse
									.getElementsByTagName("Designation")[0].firstChild.nodeValue;
			            	    	var PAY_BAND_CODE = baseresponse
									.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue;
			            	    	var PAY_BAND = baseresponse
									.getElementsByTagName("PAY_BAND")[0].firstChild.nodeValue;
			            	    	var GRADEPAY = baseresponse
									.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
			            	    	
			            	    	var BASIC_PAY = baseresponse
									.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
			            	    	
			            	    	var BASIC_E01 = baseresponse
									.getElementsByTagName("BASIC_E01")[0].firstChild.nodeValue;
		            	    	
			            	        var EMPLOYEE_GRADE=baseresponse
			            	        .getElementsByTagName("EMPLOYEE_GRADE")[0].firstChild.nodeValue;
			            	    	var GRADEPAY_CODE=baseresponse
			            	        .getElementsByTagName("GRADEPAY_CODE")[0].firstChild.nodeValue;
			            	    	
			            	    	var splpayflag=baseresponse
			            	    	.getElementsByTagName("splpayflag")[0].firstChild.nodeValue;
			            	    	
			            	    	
			            	    	var elidate=baseresponse
			            	    	.getElementsByTagName("elidate")[0].firstChild.nodeValue;
			            	    	
		            	    	  //var payCodeBand=PAY_BAND_CODE+" . "+PAY_BAND;
		            	    	      
			            	    	//alert("BASIC_E01--->"+BASIC_E01)
			            	    	//alert("BASIC_PAY--->"+BASIC_PAY)
			            	    	
			            	    	//alert("Designation_Id--->"+Designation_Id);
								   if(splpayflag=="Y"){
									   document.getElementById("personalPay").disabled=false;
								   }else{
									   document.getElementById("personalPay").disabled=true;
								   }
								  var todate="01/01/2016";
								            	    	
			            	    	
			            	    	
			            	    	BASIC_E01=BASIC_E01.trim();
			            	    	var basicElementValue=0;
			            	    	
			            	    	if(parseInt(BASIC_E01,0)<=parseInt(BASIC_PAY,0)){		
			            	    		   basicElementValue=BASIC_E01;
			            	    	}else if(parseInt(BASIC_E01,0)=="0"){
			            	    		   basicElementValue=BASIC_PAY;
			            	    	}
			            	    	else if(parseInt(BASIC_E01,0)==parseInt(BASIC_PAY,0)){
			            	    		basicElementValue=BASIC_E01;
			            	    	}
			            	    	
			            	    //	alert("basicElementValue-->"+basicElementValue);
			            	    	
			            	    	
			            	    	if(Designation=="null" || Designation=="" || Designation==null){
			            	    		Designation="";
			            	    	}
			            	    	if(PAY_BAND=="null" || PAY_BAND=="" || PAY_BAND==null){
			            	    		PAY_BAND="";
			            	    	}
			            	    	if(GRADEPAY=="null" || GRADEPAY=="" || GRADEPAY==null){
			            	    		GRADEPAY="";
			            	    	}
			            	    	if(BASIC_PAY=="null" || BASIC_PAY=="" || BASIC_PAY==null){
			            	    		BASIC_PAY="";
			            	    	}
			            	    
			            	    	
			            	    	if(EMPLOYEE_GRADE=="Normal"){
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[0].checked=true;
			            	    	}
			            	    	else if(EMPLOYEE_GRADE=="Selection"){
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[1].checked=true;
			            	    	}
			            	    	else if(EMPLOYEE_GRADE=="Special"){
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[2].checked=true;
			            	    	}
			            	    	else if(EMPLOYEE_GRADE=="Super Grade") {
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[3].checked=true;
			            	    	}
			            	    	
			            	    	
			            	    	var originalBasic=0;
		            	    	
			            	    	//alert("elidate"+elidate)
			            	    	
			            	    //	document.getElementById("empId").value=employee_id;
			            	    	document.getElementById("empName").value=empname;
			            	    	document.getElementById("payfixDate").value=elidate;
			            	    	document.getElementById("desigId").value=Designation_Id;
			            	    	document.getElementById("empDesig").value=Designation;
			            	    	document.getElementById("payBand").value=PAY_BAND;
			            	    	document.getElementById("new_payband").value=PAY_BAND_CODE;
			            	    	document.getElementById("gradeBand").value=GRADEPAY;
			            	    	getgradepay();
			            	    	
			            	    	document.getElementById("new_gpay").value=GRADEPAY_CODE;
			            	    	originalBasic=basicElementValue-GRADEPAY;
			            	    	getDAPercen();
			            	    	//alert(originalBasic)
			            	    	
			            	    	document.getElementById("basisPay").value=basicElementValue;
			            	    	document.getElementById("basicE01").value=originalBasic;
			            	    	document.getElementById("gradepayonly").value=GRADEPAY;
			            	    	
			            	    	gradepay=GRADEPAY_CODE;
			            	    	//alert("hi")
			            	    	//CompareDate_new(elidate, todate);
			            	    	
	                        }
	            	        else{
		            	    		alert("Employee ID not belongs to this Office");
		            	    		document.getElementById("empId").value="";
		 	            	    	document.getElementById("empName").value="";
		 	            	    	document.getElementById("empDesig").value="";
		 	            	    	document.getElementById("payBand").value="";
		 	            	    	document.getElementById("gradeBand").value="";
		 	            	    	document.getElementById("basisPay").value="";
		 	            	    	document.getElementById("desigId").value="";
		 	            	    	location.reload(true);
	            	    		}
	            	    }
	            	    else if(flag=='failure')
	            	    	{
		            	    	     alert("Invalid Employee Id !");
		            	    	     document.getElementById("empId").value="";
			 	            	     document.getElementById("empName").value="";
			 	            	     document.getElementById("empDesig").value="";
			 	            	     document.getElementById("payBand").value="";
			 	            	     document.getElementById("gradeBand").value="";
			 	            	     document.getElementById("basisPay").value="";
			 	            	     document.getElementById("desigId").value="";
	            	    	}
	            	    else if(flag="Exist"){
	            	    	var RECORD_STATUS_ID = baseresponse
							.getElementsByTagName("RECORD_STATUS_ID")[0].firstChild.nodeValue;
	            	    	
	            	    	
	            	    	if(RECORD_STATUS_ID !=="FR"){
	            	    		alert("This Employee Already Have Unfreezed Record Please Validate! ");
	            	    	}
	            	    	else if(RECORD_STATUS_ID=="FR"){
	            	    	  alert("The Employee Record Already Exists! Please go to 'Pay Revision after 7th pay fixation ' menu item and Enter further Pay Revision details if any ");
	            	    	  document.getElementById("empId").value="";
	            	    	}
	            	    }
	              }     
	              else if(command=="getnewEmpDet"){

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	if(document.getElementById("txtOffId").value==baseresponse.getElementsByTagName("Office_Id")[0].firstChild.nodeValue){
			            	    	
	            	    		   /* var employee_id = baseresponse
									.getElementsByTagName("employee_id")[0].firstChild.nodeValue;*/
			            	    	var empname = baseresponse
									.getElementsByTagName("empname")[0].firstChild.nodeValue;
			            	    	var Designation_Id = baseresponse
									.getElementsByTagName("Designation_Id")[0].firstChild.nodeValue;
			            	    	var Designation = baseresponse
									.getElementsByTagName("Designation")[0].firstChild.nodeValue;
			            	    	var PAY_BAND_CODE = baseresponse
									.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue;
			            	    	var PAY_BAND = baseresponse
									.getElementsByTagName("PAY_BAND")[0].firstChild.nodeValue;
			            	    	var GRADEPAY = baseresponse
									.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
			            	    	
			            	    	var BASIC_PAY = baseresponse
									.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
			            	    	
			            	    	var BASIC_E01 = baseresponse
									.getElementsByTagName("BASIC_E01")[0].firstChild.nodeValue;
		            	    	
			            	        var EMPLOYEE_GRADE=baseresponse
			            	        .getElementsByTagName("EMPLOYEE_GRADE")[0].firstChild.nodeValue;
			            	    	var GRADEPAY_CODE=baseresponse
			            	        .getElementsByTagName("GRADEPAY_CODE")[0].firstChild.nodeValue;
			            	    	
			            	    	var splpayflag=baseresponse
			            	    	.getElementsByTagName("splpayflag")[0].firstChild.nodeValue;
		            	    	  //var payCodeBand=PAY_BAND_CODE+" . "+PAY_BAND;
		            	    	      
			            	    	//alert("BASIC_E01--->"+BASIC_E01)
			            	    	//alert("BASIC_PAY--->"+BASIC_PAY)
			            	    	
			            	    	//alert("Designation_Id--->"+Designation_Id);
								   if(splpayflag=="Y"){
									   document.getElementById("personalPay").disabled=false;
								   }else{
									   document.getElementById("personalPay").disabled=true;
								   }
								            	    	
			            	    	
			            	    	

			            	    	BASIC_E01=BASIC_E01.trim();
			            	    	var basicElementValue=0;
			            	    	
			            	    	if(parseInt(BASIC_E01,0)<=parseInt(BASIC_PAY,0)){		
			            	    		   basicElementValue=BASIC_E01;
			            	    	}else if(parseInt(BASIC_E01,0)=="0"){
			            	    		   basicElementValue=BASIC_PAY;
			            	    	}
			            	    	else if(parseInt(BASIC_E01,0)==parseInt(BASIC_PAY,0)){
			            	    		basicElementValue=BASIC_E01;
			            	    	}
			            	    	
			            	    //	alert("basicElementValue-->"+basicElementValue);
			            	    	
			            	    	
			            	    	if(Designation=="null" || Designation=="" || Designation==null){
			            	    		Designation="";
			            	    	}
			            	    	if(PAY_BAND=="null" || PAY_BAND=="" || PAY_BAND==null){
			            	    		PAY_BAND="";
			            	    	}
			            	    	if(GRADEPAY=="null" || GRADEPAY=="" || GRADEPAY==null){
			            	    		GRADEPAY="";
			            	    	}
			            	    	if(BASIC_PAY=="null" || BASIC_PAY=="" || BASIC_PAY==null){
			            	    		BASIC_PAY="";
			            	    	}
			            	    
			            	    	
			            	    	if(EMPLOYEE_GRADE=="Normal"){
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[0].checked=true;
			            	    	}
			            	    	else if(EMPLOYEE_GRADE=="Selection"){
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[1].checked=true;
			            	    	}
			            	    	else if(EMPLOYEE_GRADE=="Special"){
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[2].checked=true;
			            	    	}
			            	    	else if(EMPLOYEE_GRADE=="Super Grade") {
			            	    		document.Hrm_Pay_Fixation_7th.desigGrade[3].checked=true;
			            	    	}
			            	    	
			            	    	
			            	    	var originalBasic=0;
		            	    	
			            	    //	document.getElementById("empId").value=employee_id;
			            	    	document.getElementById("empName").value=empname;
			            	    	document.getElementById("desigId").value=Designation_Id;
			            	    	document.getElementById("empDesig").value=Designation;
			            	    	document.getElementById("payBand").value=PAY_BAND;
			            	    	document.getElementById("new_payband").value=PAY_BAND_CODE;
			            	    	document.getElementById("gradeBand").value=GRADEPAY;
			            	    	getgradepay();
			            	    	
			            	    	document.getElementById("new_gpay").value=GRADEPAY_CODE;
			            	    	originalBasic=basicElementValue-GRADEPAY;
			            	    	getDAPercen();
			            	    	//alert(originalBasic)
			            	    	
			            	    	document.getElementById("basisPay").value=basicElementValue;
			            	    	document.getElementById("basicE01").value=originalBasic;
			            	    	document.getElementById("gradepayonly").value=GRADEPAY;
			            	    	
			            	    	gradepay=GRADEPAY_CODE;
			            	    	
			            	    	
			            	    	
	                        }
	            	        else{
		            	    		alert("Employee   ID not belongs to this Office");
		            	    		document.getElementById("empId").value="";
		 	            	    	document.getElementById("empName").value="";
		 	            	    	document.getElementById("empDesig").value="";
		 	            	    	document.getElementById("payBand").value="";
		 	            	    	document.getElementById("gradeBand").value="";
		 	            	    	document.getElementById("basisPay").value="";
		 	            	    	document.getElementById("desigId").value="";
		 	            	    	
		 	            	    	location.reload(true);
	            	    		}
	            	    }
	            	    else if(flag=="joinsuccess"){
	            	    	var elidate = baseresponse
							.getElementsByTagName("elidate")[0].firstChild.nodeValue;
	            	    	alert("Employee joining date is "+elidate+" so please change Effect date");
	            	    }
	            	    else if(flag=='failure')
	            	    	{
		            	    	     alert("Invalid Employee Id !");
		            	    	     document.getElementById("empId").value="";
			 	            	     document.getElementById("empName").value="";
			 	            	     document.getElementById("empDesig").value="";
			 	            	     document.getElementById("payBand").value="";
			 	            	     document.getElementById("gradeBand").value="";
			 	            	     document.getElementById("basisPay").value="";
			 	            	     document.getElementById("desigId").value="";
	            	    	}
	            	    else if(flag="Exist"){
	            	    	alert("The Employee Record Already Exists! Please go to 'Pay Revision after 7th pay fixation ' menu item and Enter further Pay Revision details if any ");
	            	    	  document.getElementById("empId").value="";
	            	    }
	              
	              }
	              else if(command=="getDAPercen"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	 var da_rate = baseresponse
								.getElementsByTagName("da_rate")[0].firstChild.nodeValue;
	            	    	 var basicpay=parseInt(10);
	            	    	 basicpay=document.getElementById("basisPay").value;
	            	    	 var dearnessAllowance=parseInt(10);
	            	    	 dearnessAllowance=(basicpay*da_rate)/100;
	            	    	 dearnessAllowance=Math.round(dearnessAllowance);
	            	    	 document.getElementById("dearnessallo").value=dearnessAllowance;
	            	    	 document.getElementById("finalBaasic").value=parseInt(parseInt(basicpay)+parseInt(dearnessAllowance));
	            	    	
	            	    	 
	            	    	 //document.getElementById("revisedPay").value=(Math.ceil(basicpay*2.57/10)*10);
	            	    	//document.getElementById("revisedPay").value=(Math.round(basicpay*2.57))+"-"+(Math.ceil(basicpay*2.57/10)*10);
	            	    	 document.getElementById("revisedPay").value=(Math.ceil(basicpay*2.57/10)*10);
	            	    	 getLevelPay();
	            	    }
	              }
	              else if(command=="getLevelPay"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	  payLevelId = baseresponse
								.getElementsByTagName("payLevelId")[0].firstChild.nodeValue;
	            	    	 //alert("13-->"+payLevelId);
	            	    	 var payLevelMin = baseresponse
								.getElementsByTagName("payLevelMin")[0].firstChild.nodeValue;
	            	    	 var payLevelMax = baseresponse
								.getElementsByTagName("payLevelMax")[0].firstChild.nodeValue;
	            	    	 document.getElementById("applicablePay").value=payLevelId+" :  "+payLevelMin+"-"+payLevelMax;
	            	    	
	            	    	
	            	    	 getLevelPayMst(payLevelId);
	            	    	
	            	    }
	              }
	              else if(command=="getLevelPayMst"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=='success'){
	            	    	 
	            	    	
	            	    	    var count=baseresponse.getElementsByTagName("cnt");
	            	    	    var itemcombo=document.getElementById("sugApplicableAmt");
	            	    	   
	            	    	    for(var i=0;i<count.length;i++){
	            	    	    	/*var payLevelId = baseresponse
									.getElementsByTagName("payLevelId")[i].firstChild.nodeValue;*/
		            	    	 var payListNo = baseresponse
									.getElementsByTagName("payListNo")[i].firstChild.nodeValue;
		            	    	 var payFixAmt = baseresponse
									.getElementsByTagName("payFixAmt")[i].firstChild.nodeValue;
	            	    	       var opt =document.createElement("option"); 
	            	    	       var text=document.createTextNode(payFixAmt);
	            	    	       opt.setAttribute("value",payListNo);
	            	    	       opt.appendChild(text);
	            	    	       itemcombo.appendChild(opt);  
	            	    	    }
	            	    	    document.getElementById("sugApplicableAmt").value=payLevelId;
	            	    	    //alert("12=>"+payLevelId);
	            	    }
	            	    
	              }
	              else if(command=="Add"){
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	
	            	    	  alert("Record Inserted Successfully ! ");
	            	    	  getPayFixDetails();
	            	    	  clearall();
	            	    	    
	            	    }
	            	    else if(flag=="failure"){
	            	    	alert("Failure to Insert");
	            	    	 clearall();
	            	    }
	              }
	              else if(command=="Update"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	
	            	    	  alert("Record Updated Successfully ! ");
	            	    	  getPayFixDetails();
	            	    	  clearall();
	            	    	    document.getElementById("CmdUpd").style.display="none";
	            	    	 	document.getElementById("CmdVal").style.display="none";
	            	    	 	document.getElementById("CmdAdd").style.display="";
	            	    }
	            	    else if(flag=="failure"){
	            	    	alert("Failure to Update");            	    	
	            	    	clearall();
	            	    }
	              }
	              else if(command=="validate"){
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    if(flag=='success'){
	            	    	 
	            	    	  alert("Record Validated Successfully ! ");
	            	    	  getPayFixDetails();
	            	    	  clearall();
	            	    	    document.getElementById("CmdUpd").style.display="none";
	            	    	 	document.getElementById("CmdVal").style.display="none";
	            	    	 	document.getElementById("CmdAdd").style.display="";
	            	    }
	            	    else if(flag=="failure"){
	            	    	alert("Failure to Validate");
	            	    	clearall();
	            	    }
	              }
		}
	}
}
function newgradpay(cmd){
	document.Hrm_Pay_Fixation_7th.wait();
	document.getElementById("new_gpay").value=cmd;
}
function getRevise(){
	var sel = document.getElementById("sugApplicableAmt");
    document.getElementById("finalRevisedBasicPay").value= sel.options[sel.selectedIndex].text; 
}
function callServer(cmd){
	if(cmd=="Add"){
		
		
		
		/*var ret=CompareDate_new(fdate,tdate);
		if(ret==true)
		{*/
		  var val=valid();
		   if(val==true){
			var empId         = document.getElementById("empId").value;
			var desigId       = document.getElementById("desigId").value;
			var prePayBand       = document.getElementById("new_payband").value;
			var pregradeBand     = document.getElementById("new_gpay").value;
			var basicE01      = document.getElementById("basicE01").value;
			var gradepayonly = document.getElementById("gradepayonly").value;
			var basisPay    = document.getElementById("basisPay").value;
			var dearnessallo   = document.getElementById("dearnessallo").value;
            var  payMatrix_cell =document.getElementById("applicablePay").value;
            var resapplPayMatrix = payMatrix_cell.split(":");
            var applPayMatrix =resapplPayMatrix[0];
            var revisedPay    =0;
            revisedPay=document.getElementById("revisedPay").value;
            var sugApplicableAmt =document.getElementById("sugApplicableAmt").value;
           // var finalRevisedBasicPay=document.getElementById("finalRevisedBasicPay").value;
            alert(sugApplicableAmt+"==-=-");
			var otherInfo     = document.getElementById("otherInfo").value;
			var desigHead     = document.getElementById("desigHead").value;
			var sancNo        = document.getElementById("offOrderNo").value;
			var sancDate      = document.getElementById("offOrderDate").value;
			var payfixDate    =document.getElementById("payfixDate").value;
		
			
		
			var finalRevisedBasicPay=document.getElementById("finalRevisedBasicPay").value;
			var personalPay   = 0;
			personalPay=document.getElementById("personalPay").value;
			if(personalPay==null || personalPay=="null" || personalPay==""){
				personalPay   =0;
			}
			else{
			     personalPay=document.getElementById("personalPay").value;
			}
			
			var txtOffId      = document.getElementById("txtOffId").value;
			
			/*var postStatusId="";
			
			if(document.Hrm_Pay_Fixation_7th.postStatus[0].checked==true){
				postStatusId="S";
			}
			else if(document.Hrm_Pay_Fixation_7th.postStatus[1].checked==true){
				postStatusId="O";
			}
			
			*/
			
			
			var url = "../../../../Hrm_Pay_Fixation_7th?command=Add&empId="+empId;
			url=url+"&desigId="+desigId+"&prePayBand="+prePayBand+"&pregradeBand="+pregradeBand;
			//url=url+"&desigId="+desigId+"&prePayBand="+prePayBand+"&pregradeBand="+pregradeBand+"&postStatusId="+postStatusId;
			url=url+"&basicE01="+basicE01+"&gradepayonly="+gradepayonly+"&basisPay="+basisPay;
			url=url+"&dearnessallo="+dearnessallo+"&applPayMatrix="+applPayMatrix+"&otherInfo="+otherInfo;
			url=url+"&desigHead="+desigHead+"&sancNo="+sancNo+"&sancDate="+sancDate;
			url=url+"&revisedPay="+revisedPay+"&sugApplicableAmt="+sugApplicableAmt+"&txtOffId="+txtOffId;
			url=url+"&finalRevisedBasicPay="+finalRevisedBasicPay+"&personalPay="+personalPay+"&payfixDate="+payfixDate;
			//alert("url--->"+url);
			var req=getxmlhttpObject();
			   req.open("POST",url,true);
			   req.onreadystatechange=function(){
			        processResponse(req);
			   };
			   req.send(null);	
		}
	 //}
	}
	else if(cmd=="Update"){
		var val=valid();
		if(val==true){
			var empId         = document.getElementById("empId").value;
			var desigId       = document.getElementById("desigId").value;
			var prePayBand       = document.getElementById("new_payband").value;
			var pregradeBand     = document.getElementById("new_gpay").value;
			var basicE01      = document.getElementById("basicE01").value;
			var gradepayonly = document.getElementById("gradepayonly").value;
			var basisPay    = document.getElementById("basisPay").value;
			var dearnessallo   = document.getElementById("dearnessallo").value;
            var  payMatrix_cell =document.getElementById("applicablePay").value;
            var resapplPayMatrix = payMatrix_cell.split(":");
            var applPayMatrix =resapplPayMatrix[0];
            var revisedPay    =0;
            revisedPay=document.getElementById("revisedPay").value;
            var sugApplicableAmt =document.getElementById("sugApplicableAmt").value;
           // var finalRevisedBasicPay=document.getElementById("finalRevisedBasicPay").value;
			var otherInfo     = document.getElementById("otherInfo").value;
			var desigHead     = document.getElementById("desigHead").value;
			var sancNo        = document.getElementById("offOrderNo").value;
			var sancDate      = document.getElementById("offOrderDate").value;
			var payfixDate    =document.getElementById("payfixDate").value;
			applPayMatrix=applPayMatrix.trim();
			
		
			var finalRevisedBasicPay=document.getElementById("finalRevisedBasicPay").value;
			var personalPay   =0;
			personalPay=document.getElementById("personalPay").value;
			
			if(personalPay==null || personalPay=="null" || personalPay==""){
				personalPay   =0;
			}
			else{
			     personalPay=document.getElementById("personalPay").value;
			}
			var txtOffId      = document.getElementById("txtOffId").value;
			
			
			/*var postStatusId="";	
			if(document.Hrm_Pay_Fixation_7th.postStatus[0].checked==true){
				postStatusId="S";
			}
			else if(document.Hrm_Pay_Fixation_7th.postStatus[1].checked==true){
				postStatusId="O";
			}
		*/	
			
			
			
			var url = "../../../../Hrm_Pay_Fixation_7th?command=Update&empId="+empId;
			url=url+"&desigId="+desigId+"&prePayBand="+prePayBand+"&pregradeBand="+pregradeBand;
			//url=url+"&desigId="+desigId+"&prePayBand="+prePayBand+"&pregradeBand="+pregradeBand+"&postStatusId="+postStatusId;
			url=url+"&basicE01="+basicE01+"&gradepayonly="+gradepayonly+"&basisPay="+basisPay;
			url=url+"&dearnessallo="+dearnessallo+"&applPayMatrix="+applPayMatrix+"&otherInfo="+otherInfo;
			url=url+"&desigHead="+desigHead+"&sancNo="+sancNo+"&sancDate="+sancDate;
			url=url+"&revisedPay="+revisedPay+"&sugApplicableAmt="+sugApplicableAmt+"&txtOffId="+txtOffId;
			url=url+"&finalRevisedBasicPay="+finalRevisedBasicPay+"&personalPay="+personalPay+"&payfixDate="+payfixDate;
			//alert("url--->"+url);
			var req=getxmlhttpObject();
			   req.open("POST",url,true);
			   req.onreadystatechange=function(){
			        processResponse(req);
			   };
			   req.send(null);	
		}
	}
	else if(cmd=="Validate"){

		var val=valid();
		if(val==true){
			var empId         = document.getElementById("empId").value;
			var desigId       = document.getElementById("desigId").value;
			var prePayBand       = document.getElementById("new_payband").value;
			var pregradeBand     = document.getElementById("new_gpay").value;
			var basicE01      = document.getElementById("basicE01").value;
			var gradepayonly = document.getElementById("gradepayonly").value;
			var basisPay    = document.getElementById("basisPay").value;
			var dearnessallo   = document.getElementById("dearnessallo").value;
            var  payMatrix_cell =document.getElementById("applicablePay").value;
            var resapplPayMatrix = payMatrix_cell.split(":");
            var applPayMatrix =resapplPayMatrix[0];
            var revisedPay    =document.getElementById("revisedPay").value;
            var sugApplicableAmt =document.getElementById("sugApplicableAmt").value;
           // var finalRevisedBasicPay=document.getElementById("finalRevisedBasicPay").value;
			var otherInfo     = document.getElementById("otherInfo").value;
			var desigHead     = document.getElementById("desigHead").value;
			var sancNo        = document.getElementById("offOrderNo").value;
			var sancDate      = document.getElementById("offOrderDate").value;
			var payfixDate    =document.getElementById("payfixDate").value;
		
			applPayMatrix=applPayMatrix.trim();
		
			var finalRevisedBasicPay=document.getElementById("finalRevisedBasicPay").value;
			var personalPay   = 0;
			personalPay=document.getElementById("personalPay").value;
			if(personalPay==null || personalPay=="null" || personalPay==""){
				personalPay   =0;
			}
			else{
			     personalPay=document.getElementById("personalPay").value;
			}
			
			var txtOffId      = document.getElementById("txtOffId").value;
			
			/*var postStatusId="";
			
			if(document.Hrm_Pay_Fixation_7th.postStatus[0].checked==true){
				postStatusId="S";
			}
			else if(document.Hrm_Pay_Fixation_7th.postStatus[1].checked==true){
				postStatusId="O";
			}
			*/
			
			
			
			var url = "../../../../Hrm_Pay_Fixation_7th?command=Validate&empId="+empId;
			url=url+"&desigId="+desigId+"&prePayBand="+prePayBand+"&pregradeBand="+pregradeBand;
			//url=url+"&desigId="+desigId+"&prePayBand="+prePayBand+"&pregradeBand="+pregradeBand+"&postStatusId="+postStatusId;
			url=url+"&basicE01="+basicE01+"&gradepayonly="+gradepayonly+"&basisPay="+basisPay;
			url=url+"&dearnessallo="+dearnessallo+"&applPayMatrix="+applPayMatrix+"&otherInfo="+otherInfo;
			url=url+"&desigHead="+desigHead+"&sancNo="+sancNo+"&sancDate="+sancDate;
			url=url+"&revisedPay="+revisedPay+"&sugApplicableAmt="+sugApplicableAmt+"&txtOffId="+txtOffId;
			url=url+"&finalRevisedBasicPay="+finalRevisedBasicPay+"&personalPay="+personalPay+"&payfixDate="+payfixDate;
			//alert("url--->"+url);
			var req=getxmlhttpObject();
			   req.open("POST",url,true);
			   req.onreadystatechange=function(){
			        processResponse(req);
			   };
			   req.send(null);	
		}
	
	}
		
}



function clearall(){
	document.getElementById("empId").value="";
 	document.getElementById("empName").value="";
 	document.getElementById("empDesig").value="";
 	document.getElementById("payBand").value="";
 	document.getElementById("new_payband").value="";
 	document.getElementById("gradeBand").value="";
 	document.getElementById("new_gpay").value="";
 	document.getElementById("basisPay").value="";
 	document.getElementById("basicE01").value="";
 	document.getElementById("gradepayonly").value="";
 	document.getElementById("dearnessallo").value="";
 	document.getElementById("finalBaasic").value="";
 	document.getElementById("applicablePay").value="";
 	document.getElementById("revisedPay").value="";
 	document.getElementById("finalRevisedBasicPay").value="";
 	document.ge41200tElementById("sugApplicableAmt").selectedIndex="0";
 	document.getElementById("personalPay").value="";
 	document.getElementById("otherInfo").value="";
 	//document.getElementById("desigHead").value="";
 	document.getElementById("offOrderNo").value="";
 	document.getElementById("offOrderDate").value="";
 	document.getElementById("payfixDate").value="";
 	document.getElementById("desigId").value="";
 	var sugApplicableAmt=document.getElementById("sugApplicableAmt");
    var child=sugApplicableAmt.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	sugApplicableAmt.removeChild(child[c]);
    }
    
    
    var new_gpay=document.getElementById("new_gpay");
    var child=new_gpay.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	new_gpay.removeChild(child[c]);
    }
}
function valid(){
	
	var otherInfo     = document.getElementById("otherInfo").value;
	
	if(document.getElementById("empId").value=="" || document.getElementById("empId").value==null || document.getElementById("empId").value=="null" ){
		alert("Please Enter Employee Id");
		document.getElementById("empId").focus();
		return false;
	}
	else if(document.getElementById("payBand").value=="" || document.getElementById("payBand").value==null || document.getElementById("payBand").value=="null"){
		alert("Please Enter PayBand");
		document.getElementById("payBand").focus();
		return false;		
	}	
	else if(document.getElementById("payfixDate").value=="" || document.getElementById("payfixDate").value==null || document.getElementById("payfixDate").value=="null"){
		alert("Please Enter Pay commission Effect Date ");
		document.getElementById("payfixDate").focus();
		return false;
	}
	else if(document.getElementById("gradeBand").value=="" || document.getElementById("gradeBand").value==null || document.getElementById("gradeBand").value=="null"){
		alert("Please Enter Grade Pay");
		document.getElementById("gradeBand").focus();
		return false;		
	}
	else if(document.getElementById("basisPay").value=="" || document.getElementById("basisPay").value==null || document.getElementById("basisPay").value=="null"){
		alert("Please Enter Basic Pay Including Grade Pay");
		document.getElementById("basisPay").focus();
		return false;		
	}
	else if(document.getElementById("applicablePay").value=="" || document.getElementById("applicablePay").value==null || document.getElementById("applicablePay").value=="null"){
		alert("Please Enter Applicable Level of Pay");
		document.getElementById("applicablePay").focus();
		return false;		
	}
	else if(document.getElementById("revisedPay").value=="" || document.getElementById("revisedPay").value==null || document.getElementById("revisedPay").value=="null"){
		alert("Please Enter Revised Basic Pay");
		document.getElementById("revisedPay").focus();
		return false;		
	}
	else if(document.getElementById("offOrderDate").value=="" || document.getElementById("offOrderDate").value==null || document.getElementById("offOrderDate").value=="null"){
		alert("Please Enter Signing Office Order Date ");
		document.getElementById("offOrderDate").focus();
		return false;
	}
	
	else if(document.getElementById("desigHead").selectedIndex=="0"){
		 alert("Please Select Signing Authority Designation");
		 return false;		
	}
	/*else if ( ( document.Hrm_Pay_Fixation_7th.postStatus[0].checked == false ) && ( document.Hrm_Pay_Fixation_7th.postStatus[1].checked == false ) ){
		alert ( "Please Select Post Status Id" );
		return false;
		}*/
	else if(stringCheck(otherInfo)){
		 return true;
	}
	else{
		     alert("Please Enter Valid Relevant Information ");
		     document.getElementById("otherInfo").value="";
		     document.getElementById("otherInfo").focus();
             return false;
     }
	return true;
}

function stringCheck(chkString){

   var keyWords = ['char(', 'ascii(', ' union ', 'having ',' group by', ' order by', 'xp_', '0x', 'cast(', 'insert into', 'delete from', 'drop '
                   , 'exec(', 'declare', '@@', 'sp_', 'update ', 'select ', '-', '--' , '#' , '1=1' , ' or ' , '(' , ')' , '/*' , '*/', ';' , ':' ,'|','&', 'case ','<','>','^','@','$'];
    var flagcount=0;
    
    for(var i=0; i < keyWords.length; i++){ 	
            if (chkString.indexOf(keyWords[i]) != -1){
                            flagcount=1;
            }
    }
    if(flagcount==1){
            return false;
    }
    else{
    	return true;
    }
}
function getPayFixDetails(){
	
	var txtOffId      = document.getElementById("txtOffId").value;
	var url = "../../../../Hrm_Pay_Fixation_7th?command=getPayFixDetails&txtOffId="+txtOffId;
	var req=getxmlhttpObject();
	   req.open("POST",url,true);
	   req.onreadystatechange=function(){
	        procResponse(req);
	   };
	   req.send(null);	
}
function procResponse(req){
	if(req.readyState==4){
		if(req.status==200){		
			//alert(req.responseText);
			       baseresponse=req.responseXML.getElementsByTagName("response")[0];
	               tagCommand=baseresponse.getElementsByTagName("command")[0];
	               command=tagCommand.firstChild.nodeValue;
	              changepagesize();
	              changepage();
	              
		}
	}
}
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	
	var len=baseresponse.getElementsByTagName("cnt").length;
	//alert("len-------->"+len);
	 var cmbpage = document.getElementById("cmbpage");
	//	alert("cmbpage-------->"+cmbpage);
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
	
	var tlist = document.getElementById("grid");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	
	if(baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue=="success"){
	
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	for ( var i = ll; i < ul; i++) {		
		var empId=baseresponse.getElementsByTagName("empId")[i].firstChild.nodeValue;
		var empname=baseresponse.getElementsByTagName("empName")[i].firstChild.nodeValue;
		var desigId=baseresponse.getElementsByTagName("desig")[i].firstChild.nodeValue;
		var DESIGNATON_ID=baseresponse.getElementsByTagName("DESIGNATON_ID")[i].firstChild.nodeValue;
		var payFixation=baseresponse.getElementsByTagName("payFixation")[i].firstChild.nodeValue;
		//var postStatus=baseresponse.getElementsByTagName("postStatus")[i].firstChild.nodeValue;
		var splpayflag=baseresponse.getElementsByTagName("splpayflag")[i].firstChild.nodeValue;
		
		var payInPayband=baseresponse.getElementsByTagName("payInPayband")[i].firstChild.nodeValue;
		var gradePayAmt=baseresponse.getElementsByTagName("gradePayAmt")[i].firstChild.nodeValue;
		var dearAllo=baseresponse.getElementsByTagName("dearAllo")[i].firstChild.nodeValue;
		var basicPay=baseresponse.getElementsByTagName("basicPay")[i].firstChild.nodeValue;
		
		var revisedBasicpay=baseresponse.getElementsByTagName("revisedBasicpay")[i].firstChild.nodeValue;
		var revisedPersonal=baseresponse.getElementsByTagName("revisedPersonal")[i].firstChild.nodeValue;
	
		var offRegNo=baseresponse.getElementsByTagName("offRegNo")[i].firstChild.nodeValue;
		var offOrderDate=baseresponse.getElementsByTagName("offOrderDate")[i].firstChild.nodeValue;
		var otherInfo=baseresponse.getElementsByTagName("otherInfo")[i].firstChild.nodeValue;
		
		var appCell=baseresponse.getElementsByTagName("appCell")[i].firstChild.nodeValue;
		var employeeGrade=baseresponse.getElementsByTagName("employeeGrade")[i].firstChild.nodeValue;
		
		
		var pregradecode=baseresponse.getElementsByTagName("pregradecode")[i].firstChild.nodeValue;
		var prepaybandcode=baseresponse.getElementsByTagName("prepaybandcode")[i].firstChild.nodeValue;
		var recordStatusId=baseresponse.getElementsByTagName("recordStatusId")[i].firstChild.nodeValue;
		
		var levelPayMatrix=baseresponse.getElementsByTagName("levelPayMatrix")[i].firstChild.nodeValue;
		var amtRound=baseresponse.getElementsByTagName("amtRound")[i].firstChild.nodeValue;
		var payLevelMinMax=baseresponse.getElementsByTagName("payLevelMinMax")[i].firstChild.nodeValue;
		var payband=baseresponse.getElementsByTagName("payband")[i].firstChild.nodeValue;
		var signOffDesig=baseresponse.getElementsByTagName("signOffDesig")[i].firstChild.nodeValue;
		
        var singoff=baseresponse.getElementsByTagName("singoff")[i].firstChild.nodeValue;
        var remk=baseresponse.getElementsByTagName("remk")[i].firstChild.nodeValue;
        var offregno=baseresponse.getElementsByTagName("offregno")[i].firstChild.nodeValue;
        var Offorderdr=baseresponse.getElementsByTagName("Offorderdr")[i].firstChild.nodeValue;
        
        
         spyflag[i]=splpayflag;
        
		 desigidform[i]=DESIGNATON_ID;
		 paydixason[i]=payFixation;
		 prePayBandcombo[i]=prepaybandcode;
		 preGradePaycombo[i]=pregradecode;
		 amtRoundtext[i]=amtRound;
		 payLevelMinMaxtext[i]=payLevelMinMax;
		 employeeId[i]=empId;
		 employeeName[i]=empname;
		 designation[i]=desigId;
		// postStausDesc[i]=postStatus;
		 reBasicPay[i]=revisedBasicpay;
		 rePersPay[i]=revisedPersonal;
		
		 payPaybandDet[i]=payInPayband;
		 gpayAmt[i]=gradePayAmt;
	     drnsAllowance[i]=dearAllo;
		 preEmolts[i]=basicPay;
		 paybandmatrix[i]=payband;
		 signOffDesigcombo[i]=signOffDesig;

		 offOrderProNo[i]=offRegNo;
		 offOrderRegDate[i]=offOrderDate;
		 OtherRelavantInfo[i]=otherInfo;
		 appLevelCellMatrix[i]=appCell;
		 empGradeTypye[i]=employeeGrade;
		 levelPayMatrixcombo[i]=levelPayMatrix;
		
		 var tr = document.createElement("TR");
	     tr.id = seq;
	     var td = document.createElement("TD");
	     var anc = document.createElement("A");

	     if (recordStatusId == "FR"){
	         var am = document.createTextNode("Validated");
	         td.appendChild(am);
	         td.style.color ='green';
			 td.align='center';
	         tr.appendChild(td);
	     }
	     else {
	         var url = "javascript:loadvalue('" + i + "')";
	         anc.href = url;
	         var edit = document.createTextNode("Edit");
	         anc.appendChild(edit);
	         td.style.color ='#0B615E';
	         td.align='center';
	         td.appendChild(anc);
	         tr.appendChild(td);
	         
	     }

		document.getElementById("desigHead").value=singoff;
		document.getElementById("otherInfo").value=remk;
		document.getElementById("offOrderNo").value=offregno;
		document.getElementById("offOrderDate").value=Offorderdr;
		 
		 var td=document.createElement("td");
	     var empId=document.createTextNode(empId);
	     td.appendChild(empId);
	     td.setAttribute("align", "center");  
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var empname=document.createTextNode(empname);
	     td.appendChild(empname);
	     td.setAttribute("align", "left");  
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var desigId=document.createTextNode(desigId);
	     td.appendChild(desigId);
	     td.setAttribute("align", "left");  
	     tr.appendChild(td); 
	     
	     /*var td=document.createElement("td");
	     var postStatus=document.createTextNode(postStatus);
	     td.appendChild(postStatus);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); */
	     
	     
	     var td=document.createElement("td");
	     var payInPayband=document.createTextNode(payInPayband);
	     td.appendChild(payInPayband);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     
	     var td=document.createElement("td");
	     var gradePayAmt=document.createTextNode(gradePayAmt);
	     td.appendChild(gradePayAmt);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     
	     var td=document.createElement("td");
	     var dearAllo=document.createTextNode(dearAllo);
	     td.appendChild(dearAllo);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     
	     var td=document.createElement("td");
	     var basicPay=document.createTextNode(basicPay);
	     td.appendChild(basicPay);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var offRegNo=document.createTextNode(offRegNo);
	     td.appendChild(offRegNo);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var offOrderDate=document.createTextNode(offOrderDate);
	     td.appendChild(offOrderDate);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var otherInfo=document.createTextNode(otherInfo);
	     td.appendChild(otherInfo);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	    
	     
	   
	     var td=document.createElement("td");
	     var appCell=document.createTextNode(appCell);
	     td.appendChild(appCell);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var employeeGrade=document.createTextNode(employeeGrade);
	     td.appendChild(employeeGrade);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var prepaybandcode=document.createTextNode(prepaybandcode);
	     td.appendChild(prepaybandcode);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     
	     var td=document.createElement("td");
	     var splpayflag=document.createTextNode(splpayflag);
	     td.appendChild(splpayflag);
	     td.setAttribute("align", "left");  
	     td.setAttribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     
	     var td=document.createElement("td");
	     var pregradecode=document.createTextNode(pregradecode);
	     td.appendChild(pregradecode);
	     td.setAttribute("align", "left");  
	     td.set41200Attribute("style", "display:none");
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var levelPayMatrixpayLevelMinMax=document.createTextNode(levelPayMatrix+" : " + payLevelMinMax);
	     td.appendChild(levelPayMatrixpayLevelMinMax);
	     td.setAttribute("align", "left");  
	     tr.appendChild(td); 
	     
	    /* var td=document.createElement("td");
	     var amtRound=document.createTextNode(amtRound+".00");
	     td.appendChild(amtRound);
	     td.setAttribute("align", "right");  
	     tr.appendChild(td); */
	     
	     var td=document.createElement("td");
	     var revisedBasicpay=document.createTextNode(revisedBasicpay+".00");
	     td.appendChild(revisedBasicpay);
	     td.setAttribute("align", "right");  
	     tr.appendChild(td);
	     
	     var td=document.createElement("td");
	     var revisedPersonal=document.createTextNode(revisedPersonal+".00");
	     td.appendChild(revisedPersonal);
	     td.setAttribute("align", "right");  
	     tr.appendChild(td); 
	     
	     var td=document.createElement("td");
	     var payFixation=document.createTextNode(payFixation);
	     td.appendChild(payFixation);
	     td.setAttribute("align", "center");  
	     tr.appendChild(td); 
	     
	     
	     
	     tlist.appendChild(tr);

	} 
  }41200
	
}
function loadvalue(i){
	var finlaEml=parseInt(preEmolts[i])+parseInt(drnsAllowance[i]);
	document.getElementById("empId").value=employeeId[i];
	document.getElementById("empName").value=employeeName[i];
	document.getElementById("desigId").value=desigidform[i];
 	document.getElementById("empDesig").value=designation[i];
 	document.getElementById("basicE01").value=payPaybandDet[i];
 	document.getElementById("gradepayonly").value=gpayAmt[i];
 	document.getElementById("dearnessallo").value=drnsAllowance[i];
 	document.getElementById("finalBaasic").value=finlaEml;
 	document.getElementById("finalRevisedBasicPay").value=reBasicPay[i];
 	document.getElementById("personalPay").value=rePersPay[i];
 	document.getElementById("offOrderNo").value=offOrderProNo[i];
 	document.getElementById("offOrderDate").value=offOrderRegDate[i];
 	document.getElementById("otherInfo").value=OtherRelavantInfo[i];
 	document.getElementById("sugApplicableAmt").value=appLevelCellMatrix[i];
 	
 	document.getElementById("applicablePay").value=levelPayMatrixcombo[i] +" : " + payLevelMinMaxtext[i];
 	document.getElementById("basisPay").value=parseInt(payPaybandDet[i])+parseInt(gpayAmt[i]);
 	
 	document.getElementById("new_payband").value=prePayBandcombo[i];
 	document.getElementById("gradeBand").value=gpayAmt[i];
 	
 	document.getElementById("new_gpay").value=preGradePaycombo[i];
 	document.getElementById("revisedPay").value=amtRoundtext[i];
 	
 	document.getElementById("payBand").value=paybandmatrix[i];
 	document.getElementById("desigHead").value=signOffDesigcombo[i];
 	document.getElementById("payfixDate").value=paydixason[i];
 	
 	getLevelPayMst(levelPayMatrixcombo[i]);
 	gradepay=preGradePaycombo[i];
 	paylevelid=appLevelCellMatrix[i];
 	
 	
 	
 	if(spyflag[i]=="Y"){
		   document.getElementById("personalPay").disabled=false;
	   }else{
		   document.getElementById("personalPay").disabled=true;
	   }
 	
 	
 	/*if(postStausDesc[i]=="S"){
 		document.Hrm_Pay_Fixation_7th.postStatus[0].checked=true;
 	}
 	else if(postStausDesc[i]=="O"){
 		document.Hrm_Pay_Fixation_7th.postStatus[1].checked=true;
 	}*/
 	
 	
 	if(empGradeTypye[i]=="Normal"){
 		document.Hrm_Pay_Fixation_7th.desigGrade[0].checked=true;
 	}
 	else if(empGradeTypye[i]=="Selection"){
		document.Hrm_Pay_Fixation_7th.desigGrade[1].checked=true;
	}
	else if(empGradeTypye[i]=="Special"){
		document.Hrm_Pay_Fixation_7th.desigGrade[2].checked=true;
	}
	else if(empGradeTypye[i]=="Super Grade") {
		document.Hrm_Pay_Fixation_7th.desigGrade[3].checked=true;
	}
 		
 			
 		
 	getgradepay();
 	
 	document.getElementById("CmdUpd").style.display="";
 	document.getElementById("CmdVal").style.display="";
 	document.getElementById("CmdAdd").style.display="none";
 	
}


function getsubtotal(){
	var valbasicpay=document.getElementById("basisPay").value;
	//var basicE01=document.getElementById("basicE01").value;
	var gradepayonly=document.getElementById("gradepayonly").value;
	basicE01= parseInt(valbasicpay,0)-parseInt(gradepayonly,0);
	
	document.getElementById("basicE01").value=basicE01;
	
	
	var dearnessallo=document.getElementById("dearnessallo").value
	
	var finalBaasicman=parseInt(valbasicpay,0)+parseInt(dearnessallo,0);
	document.getElementById("finalBaasic").value=finalBaasicman;
	var revisedPay= (Math.ceil(valbasicpay*2.57/10)*10)
	document.getElementById("revisedPay").value=revisedPay;
	getLevelPay();
	getDAPercen();
}


/*
function CompareDate_new(fdate,tdate)
{
alert("inside comparedate"+fdate+"----"+tdate)
	//var fromDate=document.getElementById(fdate).value;
	//var toDate=document.getElementById(tdate).value;
	
	
	var fromDate=fdate;
	var toDate=tdate;
	
	var ret=true;
	if(fromDate =="" || toDate == "")
	{
	}
	else
	{
		var fret=check_dateformat(fromDate);
		var tret=check_dateformat(toDate);
		if(fret==true && tret==true)
		{
	var f_date =new Array();
	var t_date =new Array();
	
	f_date=fromDate.split("/");
	t_date=toDate.split("/");
	
	var fromYear=0,toYear=0,fromMonth=0,toMonth=0,fromDay=0,toDay=0;
	
	if(f_date[1]=='08' || f_date[1] =='8')
		f_date[1]="08";
	
	if(f_date[1]=='09' || f_date[1] =='9')
		f_date[1]="09";
	
	if(f_date[0]=='08' || f_date[0] =='8')
		f_date[0]="08";
	
	if(f_date[0]=='09' || f_date[0] =='9')
		f_date[0]="09";
	
	if(t_date[1]=='08' || t_date[1] =='8')
		t_date[1]="08";
	
	if(t_date[1]=='09' || t_date[1] =='9')
		t_date[1]="09";
	
	if(t_date[0]=='08' || t_date[0] =='8')
		t_date[0]="08";
	
	if(t_date[0]=='09' || t_date[0] =='9')
		t_date[0]="09";
	
	fromYear=parseInt(f_date[2]);
	fromMonth=parseInt(f_date[1]);
	fromDay=parseInt(f_date[0]);
	
	toYear=parseInt(t_date[2]);
	toMonth=parseInt(t_date[1]);
	toDay=parseInt(t_date[0]);
	
	if(fromYear>toYear)
	{
		ret= false;
	}
	else if(fromYear < toYear)
	{
		ret= true;
	}
	else if(fromMonth > toMonth)
	{
		ret= false;
		
	}
	else if(fromMonth < toMonth)
	{
		ret= true;
		
	}
	else if(fromDay <= toDay)
	{
		ret= true;
		
	}
	else if(fromDay > toDay)
	{
		ret= false;
		
	}
	
	}
	}
	
	if(ret==false)
	{
		alert("From Date Should be less than TO Date");
		//document.getElementById(fdate).value="";
		//document.getElementById(tdate).value="";
		return false;
	}
	else
	{
		return true;
	}
	
}



function check_dateformat(field)
{
	
	var arr=new Array();
	
	var field_value=field.value;
	field_value=field_value.trim();

	if(field_value=="")
	{
	}
	else
	{

		
	arr=field_value.split("/");
	
//	alert(arr.length);
	if(arr.length==3)
	{
		var ret=check_validdate(arr[0],arr[1],arr[2]);
		if(ret==false)
		{
			alert("Invalid Date.");
			field.value="";
			return false;
		}
		else
		{
			return true;
		}
	}
	else
	{
		alert("Date format Should be DD/MM/YYYY");
		field.value="";
		return false;
	}
	
	}
	
}



function check_validdate(Day,Mn,Yr){
    var DateVal = Mn + "/" + Day + "/" + Yr;
    var dt = new Date(DateVal);
    
    if(parseInt(Yr)<=1900 || parseInt(Yr)>2100)
	{
		return false;
	}
	else if(dt.getDate()!=Day)
	{
       return(false);
        
	}
    else if(dt.getMonth()!=Mn-1)
    {        
        return(false);
       
    }
    else if(dt.getFullYear()!=Yr)
    {
    	return(false);
    }
    else
    {
    	return true;
    }

 }



*/







