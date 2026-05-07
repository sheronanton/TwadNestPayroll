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
function servicepopupSR() {

    if (winemp && winemp.open && !winemp.closed) {
        winemp.resizeTo(500, 600);
        winemp.moveTo(200, 200);
        winemp.focus();
        return;
    }

    winemp = window.open("../../../../org/hrms/gpf/jsp/gpfEmpServicePopup.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250, 250);
    winemp.focus();
    document.gpf_temp_advance.gpfNo.focus();

}
function doParentEmp(gpf,name, designation, emp) {
	document.getElementById("gpfNo").value = gpf;
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;	
}
var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}
 function clearAll(){
	 /*location.reload(true);*/
	 document.gpf_temp_advance.accountUnit.selectedIndex=0;
	 document.gpf_temp_advance.accountingOffice.selectedIndex=0;
	 document.gpf_temp_advance.accountingOffice.length=1;
	 document.gpf_temp_advance.gpfNo.value="";
	 document.gpf_temp_advance.ename.value="";
	 document.gpf_temp_advance.edesg.value="";
	 document.gpf_temp_advance.eid.value="";
	 document.gpf_temp_advance.payband.value="";
	 document.gpf_temp_advance.payband1.value="";
	 document.gpf_temp_advance.payband2.value="";
	 document.gpf_temp_advance.applDate.value="";
	 document.gpf_temp_advance.amountAppl.value="";
	 document.gpf_temp_advance.reason.selectedIndex=0;
	 document.gpf_temp_advance.reason.length=1;
	 document.gpf_temp_advance.remarks.value="";
	 document.gpf_temp_advance.basicpay.value="";
	 document.gpf_temp_advance.amountOut.value="";
	 document.gpf_temp_advance.tempAdvanceAppl.selectedIndex=0;
	 document.gpf_temp_advance.tempAdvanceAppl.length=1;
	 document.gpf_temp_advance.loanStatus.selectedIndex=0;
	 document.gpf_temp_advance.loanStatus.length=1;
	 clearAnex();	 
	 /*document.gpf_temp_advance.RCmdAdd.disabled=false;
	 document.gpf_temp_advance.RCmdUpdate.disabled=true;
	 document.gpf_temp_advance.RCmdDelete.disabled=true;
	 document.gpf_temp_advance.RCmdValidate.disabled=true;*/
	 enableButton();
 }
 clearAnex=function(){
	 document.gpf_temp_advance.pay.value="";
	 document.gpf_temp_advance.lastSlip.value="";
	 document.gpf_temp_advance.openBalance.value="";
	 document.gpf_temp_advance.depositRefund.value="";
	 document.gpf_temp_advance.withdrawal.value="";
	 document.gpf_temp_advance.balanceAvail.value="";
 };
 enableButton=function(){
	 	document.getElementById('applDate').disabled=false;
		document.getElementById('amountOut').disabled=false;
		document.getElementById('amountAppl').disabled=false;
		document.getElementById('reason').disabled=false;					
		document.getElementById('remarks').disabled=false;
		document.getElementById('loanStatus').disabled=false;
		document.gpf_temp_advance.RCmdAdd.disabled=false;
		document.getElementById('RCmdUpdate').disabled=false;
		document.getElementById('RCmdDelete').disabled=false;
		document.getElementById('RCmdValidate').disabled=false; 
 };
 function Exit(){
    self.close();
 }
 function nullCheck(){	 
	 if(document.gpf_temp_advance.accountUnit.value=="select"){ 
          alert("Please select the account unit");          
          return false;
     }
	 if(document.gpf_temp_advance.accountingOffice.value=="select"){ 
          alert("Please select the accounting office");          
          return false;
     }
	 if(document.gpf_temp_advance.gpfNo.value==""){ 
         alert("Please enter GPF No");          
         return false;
    }
	 if(document.gpf_temp_advance.applDate.value==""){ 
         alert("Please enter Date of Application");          
         return false;
    }
	 if(document.gpf_temp_advance.amountAppl.value==""){ 
         alert("Please enter Amount Applied");          
         return false;
    }
	 if(document.gpf_temp_advance.reason.value=="select"){ 
         alert("Please select Reason");          
         return false;
    }
	 if(document.gpf_temp_advance.loanStatus.value=="select"){ 
         alert("Please select Loan Appliction Status");          
         return false;
    }
    return true;
 }
 function callServer(command) {	 
	 var accountUnit=document.getElementById('accountUnit').value;
	 var accountingOffice=document.getElementById('accountingOffice').value;
	 var gpfNo=document.getElementById('gpfNo').value;
	 var eid=document.getElementById('eid').value;
	 var basicpay=document.getElementById('basicpay').value;
	 var applDate=document.getElementById('applDate').value;
	 var amountAppl=document.getElementById('amountAppl').value;
	 var reason=document.getElementById('reason').value;
	 var remarks=document.getElementById('remarks').value;
	 var loanStatus=document.getElementById('loanStatus').value;
	 var lastSlip=document.getElementById('lastSlip').value;
	 var openBalance=document.getElementById('openBalance').value;
	 var depositRefund=document.getElementById('depositRefund').value;
	 var withdrawal=document.getElementById('withdrawal').value;
	 var balanceAvail=document.getElementById('balanceAvail').value;
	 var amountOut=document.getElementById('amountOut').value;
     var url="";
       if(command=="Add"){
    	   	var flag=nullCheck();    	   	
            if(flag==true){            	
            	url="../../../../Gpf_Temp_Advance_Appl_details?command=Add&accountUnit="+accountUnit
            	+"&accountingOffice="+accountingOffice+"&gpfNo="+gpfNo+"&eid="+eid
            	+"&basicpay="+basicpay+"&applDate="+applDate+"&amountAppl="+amountAppl+"&reason="+reason
            	+"&remarks="+remarks+"&loanStatus="+loanStatus+"&lastSlip="+lastSlip+"&openBalance="+openBalance
            	+"&depositRefund="+depositRefund+"&withdrawal="+withdrawal+"&balanceAvail="+balanceAvail+"&amountOut="+amountOut;
                var req=getTransport();
                req.open("POST",url,true);   
                req.onreadystatechange=function(){
                       processResponse(req);
                 };   
                 req.send(null);
                }
        }else if(command=="Update"){
        			var tempAdvanceApplId=document.getElementById('tempAdvanceAppl').value;
                    var flag=nullCheck();
                    if(flag==true && tempAdvanceApplId !="select"){                    	
        				//alert("previous "+document.getElementById('previous_lid').value+" lrid "+document.getElementById('previous_lrid').value);
                    	url="../../../../Gpf_Temp_Advance_Appl_details?command=Update&accountUnit="+accountUnit
                    	+"&accountingOffice="+accountingOffice+"&gpfNo="+gpfNo+"&eid="+eid
                    	+"&basicpay="+basicpay+"&applDate="+applDate+"&amountAppl="+amountAppl+"&reason="+reason
                    	+"&remarks="+remarks+"&loanStatus="+loanStatus+"&lastSlip="+lastSlip+"&openBalance="+openBalance
                    	+"&depositRefund="+depositRefund+"&withdrawal="+withdrawal+"&balanceAvail="+balanceAvail
                    	+"&check=update"+"&tempAdvanceApplId="+tempAdvanceApplId+"&amountOut="+amountOut;
                    	 var req=getTransport();
                    	 req.open("POST",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                   }
        }else if(command=="Delete"){ 
        		var tempAdvanceApplId=document.getElementById('tempAdvanceAppl').value;
        		if(tempAdvanceApplId !="select"){
        			url="../../../../Gpf_Temp_Advance_Appl_details?command=delete&accountingOffice="+accountingOffice+"&tempAdvanceApplId="+tempAdvanceApplId;
                    var req=getTransport();
                    req.open("POST",url,true);        
                    req.onreadystatechange=function(){
                        processResponse(req);
                    };   
                        req.send(null);
        		}        		
        }else if(command=="Validate"){
        			var tempAdvanceApplId=document.getElementById('tempAdvanceAppl').value;	
                    var flag=nullCheck();
                    if(flag==true && tempAdvanceApplId !="select"){                    	        				
                    	url="../../../../Gpf_Temp_Advance_Appl_details?command=Update&accountUnit="+accountUnit
                    	+"&accountingOffice="+accountingOffice+"&gpfNo="+gpfNo+"&eid="+eid
                    	+"&basicpay="+basicpay+"&applDate="+applDate+"&amountAppl="+amountAppl+"&reason="+reason
                    	+"&remarks="+remarks+"&loanStatus="+loanStatus+"&lastSlip="+lastSlip+"&openBalance="+openBalance
                    	+"&depositRefund="+depositRefund+"&withdrawal="+withdrawal+"&balanceAvail="+balanceAvail
                    	+"&check=validate"+"&tempAdvanceApplId="+tempAdvanceApplId+"&amountOut="+amountOut;
                    	 var req=getTransport();
                    	 req.open("POST",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    }
        }        
}  
 function processResponse(req)
 {
	 if(req.readyState==4)
     { 
         if(req.status==200)
         {  
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   updateResponse(baseResponse);
         }
     }
 }
var checkflag=false;
 function updateResponse(response){
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success"){
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="added"){
 			var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 			if(flag=='success'){
 				alert("Records Added Successfully");
 			}else{
 				alert("Records are not saved");
 			}
 			clearAll(); 			
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Notadded"){
 			alert("Data already added for the particular Leave code & Leave name");
 			clearAll(); 			
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="update"){
 			var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 			if(flag=='success'){
 				alert("Records Updated Successfully");
 				clearAll();
 			}else{
 				alert("Records are not updated");
 				clearAll();
 			} 			
 			//clear(); 			
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate"){
 			var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 			if(flag=='success'){
 				alert("Records Validated Successfully");
 				clearAll();
 			}else{
 				alert("Records are not validated");
 				clearAll();
 			} 			
 			clearAll(); 			
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="delete"){
 		alert("Records Deleted Successfully");
 		clearAll(); 		
 		}
 	}else{
 		alert("Process failure");
 	}
 } 
 function calins(e,t) {
     var unicode=e.charCode? e.charCode : e.keyCode;
         //alert(unicode);
         //if(unicode !=8)
          
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
         {
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false; 
         }
 }
 //Account for office Id
 getAccountingOffice = function() {	
		document.getElementById('accountingOffice').selectedIndex=0;
		document.getElementById('accountingOffice').length=1;
		xmlhttp = getTransport();
		if (xmlhttp == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var offid = document.getElementById("offid").value;
		var accountId= document.getElementById("accountUnit").value;		
		if ((offid == "")||(accountId=="select")) {
			alert("please select office id and account unit");
			clearAll();
		}else{		
			var req=getTransport();
			var urlhh = "../../../../HRM_Pay_Profession_Tax_Mst?command=accoffid&accountId="+accountId;
			req.open("POST", urlhh, true);
			req.onreadystatechange = function() {
				getReqId(req);
			};		
			req.send(null);
		}

};
function getReqId(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			var responsee = req.responseXML.getElementsByTagName("response")[0];
			var command=responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;			
				if(command=="account"){
					var selectdiv=document.getElementById('accountingOffice');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					if (flag == "nodata"){
						alert("Sorry! Accounting office is Not Found for this Accounting unit ");
						selectdiv.selectedIndex=0;
						selectdiv.length=1;
					}else if(flag == "success"){
						var len=responsee.getElementsByTagName("ACCOUNTING_OFFICE_ID").length;						
						for(var i=0; i<len; i++){
							listOpt=document.createElement("option");
							selectdiv.appendChild(listOpt);
							listOpt.text=responsee.getElementsByTagName("OFFICE_NAME")[i].firstChild.nodeValue;
							listOpt.value=responsee.getElementsByTagName("ACCOUNTING_OFFICE_ID")[i].firstChild.nodeValue;
						}
					}
				}			
			}
		}
}
function numbersonly1(e, t) {
	//alert("t.length "+t.value.length);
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
getGPFdetail=function(){
    var xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }		
	var officeId=document.getElementById("accountingOffice").value;
	var gpfId=document.getElementById("gpfNo").value;
	var updat=document.getElementById("updat").value;
    if (gpfId == ""||gpfId>12646||officeId=="select") {
    } else {
        var urlhh = "../../../../Gpf_Temp_Advance_Appl_details?command=loadempedit&gpfId="+gpfId+"&officeId="+officeId+"&updat="+updat;
        //alert("hi");
        xmlhttp.onreadystatechange = function() {
            if (xmlhttp.readyState == 4) {
            	document.body.style.cursor = "default";                       
                document.getElementById("PHPDATA").innerHTML="";
                if (xmlhttp.status == 200) {
                	document.getElementById("PHPDATA").style.display  = "none";
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];                                      
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    var emp_status1="";
                    //alert("test");
                    if ((flag == "success") || (flag == ("sr")) ){
                       
                        document.getElementById("ename").value=responsee.getElementsByTagName("EMPLOYEE_NAME")[0].firstChild.nodeValue;
                        document.getElementById("edesg").value=responsee.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
                        document.getElementById("eid").value=responsee.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;                        
                        if(responsee.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue=="not"){
                        	alert("Pay band doesn't exsit for this GPF No");
                        	clearAnex();
                        	document.getElementById("payband").value="";
                        	document.getElementById("payband1").value="";
                        	document.getElementById("payband2").value="";
                            document.getElementById("basicpay").value="";
                            document.getElementById("pay").value="";
                        }else{
                        	document.getElementById("payband").value=responsee.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue; 
                            document.getElementById("payband1").value=responsee.getElementsByTagName("LOW")[0].firstChild.nodeValue;
                            document.getElementById("payband2").value=responsee.getElementsByTagName("HIGH")[0].firstChild.nodeValue;
                            document.getElementById("basicpay").value=responsee.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
                            document.getElementById("pay").value=responsee.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
                        }                        
                        document.getElementById("lastSlip").value=responsee.getElementsByTagName("slip_fin_year")[0].firstChild.nodeValue;
                        document.getElementById("openBalance").value=responsee.getElementsByTagName("close_bal")[0].firstChild.nodeValue;
                        document.getElementById("depositRefund").value=responsee.getElementsByTagName("sub_total")[0].firstChild.nodeValue;
                        document.getElementById("withdrawal").value=responsee.getElementsByTagName("with_total")[0].firstChild.nodeValue;
                        document.getElementById("balanceAvail").value=responsee.getElementsByTagName("balanceAvail")[0].firstChild.nodeValue;
                        if(responsee.getElementsByTagName("flag")[0].firstChild.nodeValue !="not"){
                        	if(responsee.getElementsByTagName("flag")[0].firstChild.nodeValue =="yes"){
                        		var lent=responsee.getElementsByTagName("TEMP_ADV_APPL_ID").length;
                                var selectdiv1=document.getElementById('tempAdvanceAppl');
                            	var listpt=document.createElement("option");
                            	selectdiv1.length=0;
                            	selectdiv1.appendChild(listpt);
                            	listpt.text="select";
                            	listpt.value="select";
                            	for(var i=0; i<lent; i++){
                            		listpt=document.createElement("option");
                            		selectdiv1.appendChild(listpt);
                            		listpt.text=responsee.getElementsByTagName("TEMP_ADV_APPL_ID")[i].firstChild.nodeValue;
                            		listpt.value=responsee.getElementsByTagName("TEMP_ADV_APPL_ID")[i].firstChild.nodeValue;                    		
                            	}
                        	}else{
                        		alert("Temporary Advance Application doesn't exist for this GPF No");
                        	}
                        }
                        var len=responsee.getElementsByTagName("WITHDRAWAL_REASON_ID").length;
                        var selectdiv=document.getElementById('reason');
                    	var listOpt=document.createElement("option");
                    	selectdiv.length=0;
                    	selectdiv.appendChild(listOpt);
                    	listOpt.text="select";
                    	listOpt.value="select";
                    	for(var i=0; i<len; i++){
                    		listOpt=document.createElement("option");
                    		selectdiv.appendChild(listOpt);
                    		listOpt.text=responsee.getElementsByTagName("WITHDRAWAL_REASON_DESC")[i].firstChild.nodeValue;
                    		listOpt.value=responsee.getElementsByTagName("WITHDRAWAL_REASON_ID")[i].firstChild.nodeValue;                    		
                    	}
                    	var len1=responsee.getElementsByTagName("WITHDRAWAL_STATUS_ID").length;
                        var selectloan=document.getElementById('loanStatus');
                    	var listOpt1=document.createElement("option");
                    	selectloan.length=0;
                    	selectloan.appendChild(listOpt1);
                    	listOpt1.text="select";
                    	listOpt1.value="select";
                    	for(var i=0; i<len1; i++){
                    		listOpt1=document.createElement("option");
                    		selectloan.appendChild(listOpt1);
                    		listOpt1.text=responsee.getElementsByTagName("WITHDRAWAL_STATUS_DESC")[i].firstChild.nodeValue;
                    		listOpt1.value=responsee.getElementsByTagName("WITHDRAWAL_STATUS_ID")[i].firstChild.nodeValue;                    		
                    	}
                    }
                    else if(flag == "not_sr"){
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN")){
                           
                            document.getElementById('eid').value = "";
                            document.getElementById('ename').value = "";
                            document.getElementById('edesg').value = "";
                            alert("This Employee Retired!");
                        }else
                        {
                            document.getElementById('eid').value = "";
                            document.getElementById('ename').value = "";
                            document.getElementById('edesg').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('eid').value = "";
                        document.getElementById('ename').value = "";
                        document.getElementById('edesg').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('eid').value = "";
                        document.getElementById('ename').value = "";
                        document.getElementById('edesg').value = "";
                        alert("loading failure");
                        }
                   

                }else{
                    document.getElementById("PHPDATA").style.display  = "none";
                }
            }else {
        		document.body.style.cursor = "wait";
                document.getElementById("PHPDATA").style.display  = "block";
                var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
                document.getElementById("PHPDATA").innerHTML=temp;                
            }

        };
        xmlhttp.open("POST", urlhh, true);
        xmlhttp.send(null);
    }    
};
tempApplicationDetail=function(){
	xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var gpfNo = document.getElementById("gpfNo").value;
	var tempApplId= document.getElementById("tempAdvanceAppl").value;		
	if ((gpfNo == "")||(tempApplId=="select")) {
		alert("please select office id and account unit");
		//clearAll();
	}else{		
		var req=getTransport();
		var urlhh = "../../../../Gpf_Temp_Advance_Appl_details?command=getTemp&gpfNo="+gpfNo+"&tempApplId="+tempApplId;
		req.open("POST", urlhh, true);
		req.onreadystatechange = function() {			
			getTempApplDetail(req);
		};		
		req.send(null);
	}
};
function getTempApplDetail(req){
	if (req.readyState == 4) {
		document.body.style.cursor = "default";                       
        document.getElementById("PHPDATA").innerHTML="";
		if (req.status == 200) {
			document.getElementById("PHPDATA").style.display  = "none";
			response=req.responseXML.getElementsByTagName("response")[0];			
			getTempResponse();				
		}else{
           document.getElementById("PHPDATA").style.display  = "none";
       }
	}else {
		document.body.style.cursor = "wait";
        document.getElementById("PHPDATA").style.display  = "block";
        var temp ="<br/><table align=center CELLPADDING=0 CELLSPACING=0 WIDTH=300><tr><td align=center><FONT FACE=Arial SIZE=4 COLOR=black><b>Processing please wait</b></font></td></tr><tr><td align=center><img width=250 height=40 src=../../../../images/loading_bar.gif /></td></tr></table>";
        document.getElementById("PHPDATA").innerHTML=temp;        
    }
}
function getTempResponse(){
	var flag = response.getElementsByTagName("status")[0].firstChild.nodeValue;	
	if(flag=="success"){		
		document.getElementById('applDate').value=response.getElementsByTagName("DATE_OF_APPLICATION")[0].firstChild.nodeValue;		
		document.getElementById('amountAppl').value=response.getElementsByTagName("AMOUNT_APPLIED")[0].firstChild.nodeValue;
		document.getElementById('reason').value=response.getElementsByTagName("WITHDRAWAL_REASON_ID")[0].firstChild.nodeValue;
		if(response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue==null||response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue=='null')
			response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue="";
		document.getElementById('remarks').value=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		if(response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue==null||response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue=='null')
			response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue=0;
		document.getElementById('amountOut').value=response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue;
		document.getElementById('loanStatus').value=response.getElementsByTagName("LOAN_APPL_STATUS_ID")[0].firstChild.nodeValue;
		if(response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue=="FR"){
			document.getElementById('applDate').disabled=true;
			document.getElementById('amountOut').disabled=true;
			document.getElementById('amountAppl').disabled=true;
			document.getElementById('reason').disabled=true;			
			document.getElementById('remarks').disabled=true;
			document.getElementById('loanStatus').disabled=true;
			document.getElementById('RCmdUpdate').disabled=true;
			document.getElementById('RCmdDelete').disabled=true;
			document.getElementById('RCmdValidate').disabled=true;
			alert("This Temporary advance application id has been validated");
		}else{
			enableButton();
		}
	}else{
		alert("Temporary Application doesn't exist for this GPF No");
	}
}