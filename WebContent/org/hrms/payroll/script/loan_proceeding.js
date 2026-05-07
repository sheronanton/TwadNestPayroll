var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
var sel_len = 0;
var counter = 0;
var field = new Array();
var winemp = null;
var checkState = "Before";
var common = "";
var length = 0;
var flag, command, response = "";
var pagesize = 10;
var seq = 0;
var winAccHeadCode;
var winjob;


function report_make()
  {
  var cmbReportType = document.getElementById("cmbReportType").value;
  
   var eid = document.getElementById("eid").value;
    var laid = document.getElementById("laid").value;
    alert(laid);
     //var ladyr = document.getElementById("ladyr").selectedIndex;
      //var laid_v = document.loan_appl.laid[laid].text;
     // alert("laid_v  "+laid_v);
     //var ladyr_v = document.loan_appl.ladyr[ladyr].text;
    // alert("ladyr_v   "+ladyr_v);
   if(eid=="")
   {
   alert("Enter Employee ID.");
   return false;
   }
  
  else if(laid==0)
   {
   alert("Select loan Application ID.");
   return false;
   }
    else{

		document.loan_appl.action = "../../../../Loan_Proceeding_report?type="
				+ cmbReportType+"&eid="+eid+"&laid="+laid;
		document.loan_appl.method = "POST";
		document.loan_appl.submit();
		}
  }
  

function doFunction(Command,param)
{
	
	if(param.length<4)
	{
		
		alert("Wrong office id");
		return;
	}
	
	if(Command=="office")
	  {
		
	            var oid=param;
	            
	            var url="../../../../Create_Transfer_OrderServ?Command=office&oid="+oid;
	            //alert(url);
	            var req=getTransport();
	            req.open("GET",url,true); 
	            req.onreadystatechange=function()
	            {
	            	if(req.readyState==4)
	                {
	                  if(req.status==200)
	                  {
	            	
	            	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	            	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  
	            	  if(flag=="success")
	            	  {
	            		  document.getElementById("dofnm").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
	            	  return true;
	            	  }
	            	  else
	            	  {
	            	     alert("Office Id '"+oid+"' doesn't Exists");
	            	     
	            	                document.getElementById("dofid").value="";
	            	                document.getElementById("dofnm").value="";
	            	                return false;

	            	  }
	            }
	  }

	            } ;
	                   if(window.XMLHttpRequest)
	                        req.send(null);
	                else req.send();
	                    
	   }
}
function jobpopup()
{
    if (winjob && winjob.open && !winjob.closed) 
    {
       winjob.resizeTo(500,500);
       winjob.moveTo(250,250); 
       winjob.focus();
    }
    else
    {
        winjob=null;
    }
        
    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP_TRN.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winjob.moveTo(250,250);  
    winjob.focus();
    
}

function doParentJob(jobid,deptid)
{

    document.getElementById('dofid').value=jobid;
    doFunction('office',jobid);
    
}



function AccHeadpopup()
{
    if (winAccHeadCode && winAccHeadCode.open && !winAccHeadCode.closed)
    {
       winAccHeadCode.resizeTo(500,500);
       winAccHeadCode.moveTo(250,250);
       winAccHeadCode.focus();
    }
    else
    {
        winAccHeadCode=null;
    }
       
    winAccHeadCode= window.open("../../../../org/hrms/payroll/jsp/Acc_Head_Dir_List_InUse.jsp","AccountHeadSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes");
    winAccHeadCode.moveTo(250,250); 
    winAccHeadCode.focus();
   
}

function doParentAccHead(code)
{
   document.getElementById("hoacc").value=code;

	 //alert("delete");
	 		var req = getTransport();
	 		url = "../../../../hrm_lnadv_emp_loan_SanctionDR?command=Acc&hacc="+code;

	 		req.open("GET", url, true);
	 		req.onreadystatechange = function() {
	 			if (req.readyState == 4) {

	 				if (req.status == 200) {
	 	               var response=req.responseXML.getElementsByTagName("response")[0];
	 					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
//	 					alert(res);
	 					if (res == "success") 
	 					{
	 						document.getElementById("hoaccnm").value=response.getElementsByTagName("Accname")[0].firstChild.nodeValue;
	 							
	 						}
	 					else
	 					{
	 						
	 						alert("Wrong Head of Account");
	 						document.getElementById("hoaccnm").value="";
	 						document.getElementById("hoacc").value="";
	 					}

	 				
	 				}
	 			}
	 		};
	 		req.send(null);
     return true;
}



var val1=0, val2=0,val3=0;
function caltotl1()
{
     val1=0,val2=0,val3=0;
     val1=document.loan_appl.amount1.value;
    val2= document.loan_appl.period1.value;
    if(val1!="" && val2!="")
        {
    val3=parseInt(val1)*parseInt(val2);
   document.loan_appl.subtotal1.value=val3;
   totalmake();
        }
    else
    	{
    	 document.loan_appl.subtotal1.value="";
    	 totalmake();
    	}
    
}

/*function caltotl3()
{
    val1=0,val2=0,val3=0;
     val1=document.loan_appl.amount3.value;
    val2= document.loan_appl.period3.value;
  
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.loan_appl.subtotal3.value=val3;
   totalmake();
    }
    else
	{
	 document.loan_appl.subtotal3.value="";
	 totalmake();
	}
}*/

function caltotl2()
{
    val1=0,val2=0,val3=0;
     val1=document.loan_appl.amount2.value;
    val2= document.loan_appl.period2.value;
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.loan_appl.subtotal2.value=val3;
   totalmake();
    }
    else
	{
	 document.loan_appl.subtotal2.value="";
	 totalmake();
	}
   
}
var val4=0;
function totalmake()
{
	val1=0,val2=0,val3=0,val4=0;
	val1=document.loan_appl.subtotal1.value;
	val2= document.loan_appl.subtotal2.value;
	val3= document.loan_appl.subtotal3.value;
  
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
   
   
   document.loan_appl.totally.value=val4;
          
     
   
}



function getTransport() 
{
	
var xmlhttp=null;
if (window.XMLHttpRequest)
{// code for IE7+, Firefox, Chrome, Opera, Safari
xmlhttp=new XMLHttpRequest();
}
else
{// code for IE6, IE5
xmlhttp=new ActiveXObject("Microsoft.XMLHTTP");
}
return xmlhttp;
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

function servicepopupSR() {

	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}
	// alert('test');
	winemp = window.open(
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}

function doParentEmp(emp, name, designation) {
	
	clearAll();
	
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;	
	//getLoan();
	loanAppId();

}

function met()
{
	//alert("on blur");

   var  xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("eid").value;
    var offid=document.getElementById("offid").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
 
    
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                	   document.getElementById('eid').value="";
                       document.getElementById('ename').value="";
                       document.getElementById('edesg').value="";
                       
                       clear_drop('ladyr');
                       clear_drop('laid');
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    //alert("success");
             
                	 //getLoan();
                	loanAppId();
                    if(document.getElementById("offid").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("ename").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    document.getElementById("edesg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                    }                    
                    else
                    {
                        alert("Employee ID not belongs to this Office.");
                        document.getElementById('eid').value="";
                        document.getElementById('ename').value="";
                        document.getElementById('edesg').value="";
                        
                    }
                     
                }
          }
        }
       
    };
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.send(null);
    }
  
 
   
}
function clear_drop(id)
{
var size=document.getElementById(id).options.length;
	// alert(size);
	if(size!=1);
	{
		for(h=size;h>0;h--)
		
	{
	try{
		// alert(h);
	document.getElementById(id).remove(h);
		}
	catch (errorObject) {
		alert(errorObject);
           
        }
	}
	}
}
function createDrop(place,place_id,id)
{

	cty_ele=document.getElementById(id);

	try{
		if(place_id==null)
			place_id=place;
		for(i=0;i<place.length;i++)
		{	

			option=document.createElement("OPTION");
			option.text=place[i];
			option.value=place_id[i];
			try
			{
				cty_ele.add(option);
			}
			catch(aa)
			{
				cty_ele.add(option,null);
			}
//			alert(place_id[i]);	

		}

	}
	catch (errorObject) {
		alert(errorObject);

	}

}

function clearAll() {
	document.getElementById("hoaccnm").value="";
	document.getElementById("dofnm").value="";

	document. getElementById('laid').value="0";  
    document.loan_appl.loan_amt.value = "";
    document.loan_appl.loan_reason.selectedIndex = 0;
    document.loan_appl.loan_apl.selectedIndex = 0;
    document.loan_appl.Remarks.value = "";
    document.loan_appl.appldate.value = "";
    document.loan_appl.spn.value = "";
    document.loan_appl.sandate.value = "";
    document.loan_appl.samt.value = "";
    document.loan_appl.saname.value = "";
    document.loan_appl.sadesg.value = "";
    
    
    document.loan_appl.poff.value="";
    document.loan_appl.poffsuf.value="";
	document.loan_appl.poffdsg.value="";
	document.loan_appl.prd_sub.value="";
	document.loan_appl.prd_ref1.value="";
	document.loan_appl.prd_ref2.value="";
	document.loan_appl.cpy2.value="";
	document.loan_appl.evtdate.value="";
	document.loan_appl.prd_ref.value="";
	document.loan_appl.drwoffdsg.value="";
	document.loan_appl.hoacc.value="";
	document.loan_appl.dofid.value="";
	
	document.loan_appl.subtotal1.value="";
	document.loan_appl.subtotal2.value="";
	//document.loan_appl.subtotal3.value="";
	document.loan_appl.totally.value="";

    document.loan_appl.amount1.value = "";
    document.loan_appl.amount2.value = "";
    //document.loan_appl.amount3.value = "";
    document.loan_appl.period1.value = "";
    document.loan_appl.period2.value = "";
    //document.loan_appl.period3.value = "";
    
    document.loan_appl.recYear.value = "";
    document.loan_appl.recMonth.value=0;
    document.loan_appl.Rremarks.value = "";
    
    
    document.getElementById('reportt').disabled = true;
  

}



function callServer(command, param) {
	
	//alert(command);

	 var offid1 = document.loan_appl.offid.value;
	 var eid1 = document.loan_appl.eid.value;
	 var laid1 = document.loan_appl.laid.value;
	
	 var loan_code = document.loan_appl.loan_apl.value;
	
	 
	 var spn = document.loan_appl.spn.value;
	 var sandate = document.loan_appl.sandate.value;
	 var samt = document.loan_appl.samt.value;
	 var saname = document.loan_appl.saname.value;
	 var sadesg = document.loan_appl.sadesg.value;
	 var Remarks1 = document.loan_appl.Remarks.value;	 
	 //ladyr=document.getElementById('ladyr')[document.getElementById('ladyr').selectedIndex].innerHTML;
	 if (command == "Get") {
	//alert("get");
		var laid1 = document.getElementById('laid').value;
		//document.getElementById('ladyr').value=laid1;
		//alert(laid1);
		if(laid1=="0")
		{			
			
			clearAll();
		}
		 
	 //ladyr=document.getElementById('ladyr')[document.getElementById('ladyr').selectedIndex].innerHTML;
		url = "../../../../hrm_lnadv_emp_loan_SanctionDR?command=Get&laid="+laid1;
		//alert(url);
		var req1 = getTransport();
		
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				
				if (req1.status == 200) {
			var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
			var res=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
			
		 	if(res=="success")
		 	{
		 		document.loan_appl.appldate.value=baseResponse.getElementsByTagName("APPLIED_DATE")[0].firstChild.nodeValue;
		 		
		 		document.loan_appl.loan_reason.value=baseResponse.getElementsByTagName("REASON_CODE")[0].firstChild.nodeValue;
		 		document.loan_appl.loan_amt.value=baseResponse.getElementsByTagName("APPLIED_LOAN_AMOUNT")[0].firstChild.nodeValue;
		 		document.loan_appl.loan_apl.value=baseResponse.getElementsByTagName("LOAN_CODE")[0].firstChild.nodeValue;
		 		
		 		 if(baseResponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue!="null")
		 		document.loan_appl.Remarks.value=baseResponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		 		
		 		
		 		var res2=baseResponse.getElementsByTagName("tab2")[0].firstChild.nodeValue;
		 		if(res2=="success")
			 	{
		 		 document.loan_appl.spn.value=baseResponse.getElementsByTagName("spn")[0].firstChild.nodeValue;
		 		 document.loan_appl.sandate.value=baseResponse.getElementsByTagName("spd")[0].firstChild.nodeValue;
		 		 document.loan_appl.samt.value=baseResponse.getElementsByTagName("slamt")[0].firstChild.nodeValue;
		 		 document.loan_appl.saname.value=baseResponse.getElementsByTagName("sauth")[0].firstChild.nodeValue;
		 		 document.loan_appl.sadesg.value=baseResponse.getElementsByTagName("sauthdsg")[0].firstChild.nodeValue;
		 		 pfid=baseResponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
		 		 
		 		document.loan_appl.poff.value=baseResponse.getElementsByTagName("PRE_OFFICER_NAME")[0].firstChild.nodeValue;
		 		document.loan_appl.poffsuf.value=baseResponse.getElementsByTagName("PRE_OFFICER_SUFFIX")[0].firstChild.nodeValue;
		 		document.loan_appl.poffdsg.value=baseResponse.getElementsByTagName("PRE_OFFICER_DESIG")[0].firstChild.nodeValue;
		 		document.loan_appl.prd_sub.value=baseResponse.getElementsByTagName("PROCEED_SUBJECT")[0].firstChild.nodeValue;

		 		document.loan_appl.cpy2.value=baseResponse.getElementsByTagName("COPY_TO")[0].firstChild.nodeValue;
		 		document.loan_appl.evtdate.value=baseResponse.getElementsByTagName("EVENT_DATE")[0].firstChild.nodeValue;
		 		document.loan_appl.prd_ref.value=baseResponse.getElementsByTagName("PROCEED_REFERENCE")[0].firstChild.nodeValue;
		 		document.loan_appl.drwoffdsg.value=baseResponse.getElementsByTagName("DRAW_OFFICER_DESIG")[0].firstChild.nodeValue;
		 		document.loan_appl.hoacc.value=baseResponse.getElementsByTagName("HEAD_OF_ACCT")[0].firstChild.nodeValue;
		 		document.loan_appl.dofid.value=baseResponse.getElementsByTagName("DRAW_OFFICE_ID")[0].firstChild.nodeValue;
		 		
		 		 if(baseResponse.getElementsByTagName("REF_ADDL_PARA_1")[0].firstChild.nodeValue!="null")
		 		 {
		 			
		 			document.loan_appl.prd_ref1.value=baseResponse.getElementsByTagName("REF_ADDL_PARA_1")[0].firstChild.nodeValue;
			 		
		 		 }
		 	if(baseResponse.getElementsByTagName("REF_ADDL_PARA_2")[0].firstChild.nodeValue!="null")
		 		 {
		 		document.loan_appl.prd_ref2.value=baseResponse.getElementsByTagName("REF_ADDL_PARA_2")[0].firstChild.nodeValue;
		 		 }
		 		// alert(pfid);
		 		
			 	}
		 		
		 		doParentAccHead(baseResponse.getElementsByTagName("HEAD_OF_ACCT")[0].firstChild.nodeValue);
		 		doFunction('office',baseResponse.getElementsByTagName("DRAW_OFFICE_ID")[0].firstChild.nodeValue);
		 		
		 		var res4=baseResponse.getElementsByTagName("tab4")[0].firstChild.nodeValue;
		 		if(res4=="success")
			 	{
		 			
		 			
		 			if(baseResponse.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue=='null')
		 			{
		 				document.loan_appl.amount1.value="";
		 			}
		 			else
		 			{
		 				document.loan_appl.amount1.value=baseResponse.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
		 			}

		 			if(baseResponse.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue=='null')
		 			{
		 				document.loan_appl.amount2.value="";
		 			}
		 			else
		 			{
		 				document.loan_appl.amount2.value=baseResponse.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;

		 			}

		 			/*if(baseResponse.getElementsByTagName("INSTALMENT3_AMOUNT")[0].firstChild.nodeValue=='null')
		 			{
		 				document.loan_appl.amount3.value="";
		 			}
		 			else
		 			{

		 				document.loan_appl.amount3.value=baseResponse.getElementsByTagName("INSTALMENT3_AMOUNT")[0].firstChild.nodeValue;

		 			}*/
		 			
		 			
		 			
		 			if(baseResponse.getElementsByTagName("INSTALMENT1_PERIOD_IN_MTHS")[0].firstChild.nodeValue=='null')
		 			{
		 				 document.loan_appl.period1.value="";
		 			}
		 			else
		 			{
		 				 document.loan_appl.period1.value=baseResponse.getElementsByTagName("INSTALMENT1_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		 				caltotl1();
		 			}

		 			if(baseResponse.getElementsByTagName("INSTALMENT2_PERIOD_IN_MTHS")[0].firstChild.nodeValue=='null')
		 			{
		 				document.loan_appl.period2.value="";
		 			}
		 			else
		 			{
		 				document.loan_appl.period2.value=baseResponse.getElementsByTagName("INSTALMENT2_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		 				caltotl2();
		 			}

		 			/*if(baseResponse.getElementsByTagName("INSTALMENT3_PERIOD_IN_MTHS")[0].firstChild.nodeValue=='null')
		 			{
		 				document.loan_appl.period3.value="";
		 			}
		 			else
		 			{

		 				 document.loan_appl.period3.value=baseResponse.getElementsByTagName("INSTALMENT3_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		 				caltotl3();
		 			}*/
		 			
		 			
		 		
		 			totalmake();
		 		
		 		 
		 		 document.loan_appl.recYear.value=baseResponse.getElementsByTagName("RECOVERY_STARTING_YEAR")[0].firstChild.nodeValue;
		 		 document.loan_appl.recMonth.value=baseResponse.getElementsByTagName("RECOVERY_STARTING_MONTH")[0].firstChild.nodeValue;
		 		
		 		 if(baseResponse.getElementsByTagName("RREMARKS")[0].firstChild.nodeValue!="null")
		 		 document.loan_appl.Rremarks.value=baseResponse.getElementsByTagName("RREMARKS")[0].firstChild.nodeValue;
		 		
		 	
		 		 
		 		 pfid1=baseResponse.getElementsByTagName("RPROCESS_FLOW_ID")[0].firstChild.nodeValue;
		 		//alert(pfid1);
		 		 if(pfid1=='FR')
		 		 {
		 			 
		 			alert("This Loan Has been Validated");
		 			
		 			document.getElementById('reportt').disabled = false;
		 		 }
		 		 else
		 		 {
		 		
		 			document.getElementById('reportt').disabled = true;
		 			alert("This Loan Has not been Validated");
		 		 }
			 	}
		 		

		 
		 	}
		 	else
		 	{
		 		alert("Selected Load ID May Not Validated");
		 		clearAll();
		 	}
		 	
				}
			}
			//alert(command);
		};
	//	alert(command);
		req1.open("GET", url, true);
		req1.send(null);
	}

	
	
}

function loanAppId(){
	var req = getTransport();
	if (req == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}	
	var empName = document.getElementById("eid").value;
	var officeId = document.getElementById("offid").value;	
	if (empName == "") {
	}else{		
		url= "../../../../hrm_lnadv_emp_loan_SanctionDR?command=GetLoan&empName="+empName+"&officeId="+officeId;		
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			loadLoanApplId(req);
		};
		req.send(null);
	}
}
function loadLoanApplId(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			//alert("in added");
			response = req.responseXML.getElementsByTagName("response")[0];
			viewLoanApplId();
		}
	}
}
function viewLoanApplId(){
	var command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
	var flag = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	if(command=="getloanid"){
		if(flag=="success"){
			var len=response.getElementsByTagName("loan_appl_year").length;
			var selectdiv=document.getElementById('laid');
			var listOpt=document.createElement("option");
			selectdiv.length=0;
			selectdiv.appendChild(listOpt);
			listOpt.text="select";
			listOpt.value="select";
			for(var i=0; i<len; i++){
				listOpt=document.createElement("option");
				selectdiv.appendChild(listOpt);
				listOpt.text=response.getElementsByTagName("loan_appl_year")[i].firstChild.nodeValue;
				listOpt.value=response.getElementsByTagName("loan_appl_year")[i].firstChild.nodeValue;
			}
		}else{
			alert("There is no loan application Id for this Employee");
		}
	}else{
		alert("Process Failure");
	}
	
}
function Exit() {
	self.close();
}


