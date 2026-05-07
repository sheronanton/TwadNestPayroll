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
    document.gpf_temp_advance_sanction.gpfNo.focus();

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
	 document.gpf_temp_advance_sanction.accountUnit.selectedIndex=0;
	 document.gpf_temp_advance_sanction.accountingOffice.selectedIndex=0;
	 document.gpf_temp_advance_sanction.accountingOffice.length=1;
	 document.gpf_temp_advance_sanction.gpfNo.value="";
	 document.gpf_temp_advance_sanction.ename.value="";
	 document.gpf_temp_advance_sanction.edesg.value="";
	 document.gpf_temp_advance_sanction.eid.value="";
	 document.gpf_temp_advance_sanction.payband.value="";
	 document.gpf_temp_advance_sanction.payband1.value="";
	 document.gpf_temp_advance_sanction.payband2.value="";
	 document.gpf_temp_advance_sanction.gradepay.value="";
	 document.gpf_temp_advance_sanction.basicpay.value="";
	 document.gpf_temp_advance_sanction.tempAdvanceAppl.selectedIndex=0;
	 document.gpf_temp_advance_sanction.tempAdvanceAppl.length=1;
	 document.gpf_temp_advance_sanction.subDate.value="";
	 document.gpf_temp_advance_sanction.reason.value="";	 
	 document.gpf_temp_advance_sanction.amountAppl.value="";
	 document.gpf_temp_advance_sanction.remarks.value="";	 
	 clearAnex();
	 document.gpf_temp_advance_sanction.RCmdAdd.disabled=false;
	 document.gpf_temp_advance_sanction.RCmdUpdate.disabled=true;
	 document.gpf_temp_advance_sanction.RCmdDelete.disabled=true;
	 document.gpf_temp_advance_sanction.RCmdValidate.disabled=true;
 }
 clearAnex=function(){
	 document.gpf_temp_advance_sanction.proceedingNo.value="";
	 document.gpf_temp_advance_sanction.sancDate.value="";
	 document.gpf_temp_advance_sanction.sanctionAmount.value="";
	 document.gpf_temp_advance_sanction.aggregateAmount.value="";
	 document.gpf_temp_advance_sanction.instalNo1.value="";
	 document.gpf_temp_advance_sanction.instalAmount1.value="";
	 document.gpf_temp_advance_sanction.instalTotal1.value="";
	 document.gpf_temp_advance_sanction.instalNo2.value="";
	 document.gpf_temp_advance_sanction.instalAmount2.value="";
	 document.gpf_temp_advance_sanction.instalTotal2.value="";
	 document.gpf_temp_advance_sanction.fulltotal.value="";
	 document.gpf_temp_advance_sanction.recoverYear.value="";
	 document.gpf_temp_advance_sanction.month.selectedIndex=0;
	 document.gpf_temp_advance_sanction.month.length=1;
 };
 function Exit(){
    self.close();
 }
 function nullCheck(){	 
	 if(document.gpf_temp_advance_sanction.accountUnit.value=="select"){ 
          alert("Please select the account unit");          
          return false;
     }
	 if(document.gpf_temp_advance_sanction.accountingOffice.value=="select"){ 
          alert("Please select the accounting office");          
          return false;
     }
	 if(document.gpf_temp_advance_sanction.gpfNo.value==""){ 
         alert("Please enter GPF No");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.tempAdvanceAppl.value=="select"){ 
         alert("Please Select the Temporary Application Id");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.proceedingNo.value==""){ 
         alert("Please enter Proceeding No");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.sancDate.value==""){ 
         alert("Please enter Sanction Proceeding Date");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.sanctionAmount.value==""){ 
         alert("Please enter Sanction Amount");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.aggregateAmount.value==""){ 
         alert("Please enter Aggregate Amount");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.instalNo1.value==""){ 
         alert("Please enter Instal No 1");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.instalAmount1.value==""){ 
         alert("Please enter Instal Amount 1");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.instalNo2.value==""){ 
         alert("Please enter Instal No 2");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.instalAmount2.value==""){ 
         alert("Please enter Instal Amount 2");          
         return false;
    }
	 if(document.gpf_temp_advance_sanction.recoverYear.value==""){ 
         alert("Please enter Recover Year");          
         return false;
    }
	 
	if (parseInt(document.gpf_temp_advance_sanction.sanctionAmount.value)>parseInt(document.gpf_temp_advance_sanction.amountAppl.value) ) {
			alert("The Amount Sanction is higher than Applied Loan Amount");			
			return false;
	}
	if(parseInt(document.gpf_temp_advance_sanction.aggregateAmount.value)!=parseInt(document.gpf_temp_advance_sanction.fulltotal.value)) {	
		alert("The Total Proposed Recovery Amount is not matching with The Aggregate Amount");		
		return false;
	}
    return true;
 }
 function callServer(command) {
	 var tempAdvanceApplId=document.getElementById('tempAdvanceAppl').value;
	 var gpfNo=document.getElementById('gpfNo').value;
	 var proceedingNo=document.getElementById('proceedingNo').value;
	 var sancDate=document.getElementById('sancDate').value;
	 var sanctionAmount=document.getElementById('sanctionAmount').value;
	 var instalNo1=document.getElementById('instalNo1').value;
	 var instalAmount1=document.getElementById('instalAmount1').value;
	 var instalNo2=document.getElementById('instalNo2').value;
	 var instalAmount2=document.getElementById('instalAmount2').value;
	 var recoverYear=document.getElementById('recoverYear').value;
	 var month=document.getElementById('month').value;
	 var remarks=document.getElementById('remarks').value;
	 var offid=document.getElementById('offid').value;	 
	 var aggregateAmount=document.getElementById('aggregateAmount').value;
     var url="";
       if(command=="Add"){
    	   	var flag=nullCheck();    	   	
            if(flag==true){            	
            	url="../../../../Gpf_Temp_Advance_Sanction_details?command=Add&tempAdvanceApplId="+tempAdvanceApplId
            	+"&gpfNo="+gpfNo+"&proceedingNo="+proceedingNo+"&sancDate="+sancDate
            	+"&sanctionAmount="+sanctionAmount+"&instalNo1="+instalNo1+"&instalAmount1="+instalAmount1+"&instalNo2="+instalNo2
            	+"&remarks="+remarks+"&instalAmount2="+instalAmount2+"&recoverYear="+recoverYear+"&month="+month
            	+"&offid="+offid+"&aggregateAmount="+aggregateAmount;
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
                    	+"&check=update"+"&tempAdvanceApplId="+tempAdvanceApplId;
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
                    	+"&check=validate"+"&tempAdvanceApplId="+tempAdvanceApplId;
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
 			clear(); 			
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
    if (gpfId == ""||gpfId>12646||officeId=="select") {
    } else {
        var urlhh = "../../../../Gpf_Temp_Advance_Sanction_details?command=loadempedit&gpfId="+gpfId+"&officeId="+officeId;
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
                            document.getElementById("gradepay").value="";
                        }else{
                        	document.getElementById("payband").value=responsee.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue; 
                            document.getElementById("payband1").value=responsee.getElementsByTagName("LOW")[0].firstChild.nodeValue;
                            document.getElementById("payband2").value=responsee.getElementsByTagName("HIGH")[0].firstChild.nodeValue;
                            document.getElementById("basicpay").value=responsee.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
                            document.getElementById("gradepay").value=responsee.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
                        }                       
                        if(responsee.getElementsByTagName("flag")[0].firstChild.nodeValue=="yes"){
                        	var lent=responsee.getElementsByTagName("TEMP_ADV_APPL_ID").length;
                            var selectdiv1=document.getElementById('tempAdvanceAppl');
                            var listpt=document.createElement("option");
                            selectdiv1.length=0;
                            selectdiv1.appendChild(listpt);
                            listpt.text="select";
                            listpt.value="select";
                            for(var i=0; i<lent; i++){
                            	if(responsee.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue=="FR"){
                            		listpt=document.createElement("option");
                                	selectdiv1.appendChild(listpt);
                                	listpt.text=responsee.getElementsByTagName("TEMP_ADV_APPL_ID")[i].firstChild.nodeValue;
                                	listpt.value=responsee.getElementsByTagName("TEMP_ADV_APPL_ID")[i].firstChild.nodeValue;
                            	}                            		                    		
                            }
                        }else{
                        	alert("Temporary Advance Application doesn't exist for this GPF No");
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
		if(response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue=="FR"){
			document.getElementById('subDate').value=response.getElementsByTagName("DATE_OF_APPLICATION")[0].firstChild.nodeValue;		
			document.getElementById('amountAppl').value=response.getElementsByTagName("AMOUNT_APPLIED")[0].firstChild.nodeValue;
			document.getElementById('reason').value=response.getElementsByTagName("WITHDRAWAL_REASON_ID")[0].firstChild.nodeValue;
			if(response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue==null||response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue=='null')
				response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue="";
			document.getElementById('remarks').value=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
			if(response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue==null||response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue=='null')
				response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue=0;
			document.getElementById('amountOutstand').value=response.getElementsByTagName("OUTSTANDING_LOAN_AMT")[0].firstChild.nodeValue;
		}else{			
		}
	}else{
		alert("Temporary Application doesn't exist for this GPF No");
	}
}

var val1=0, val2=0,val3=0;
function caltotl1()
{
     val1=0,val2=0,val3=0;
     val1=document.gpf_temp_advance_sanction.instalNo1.value;
    val2= document.gpf_temp_advance_sanction.instalAmount1.value;
    if(val1!="" && val2!="")
        {
    val3=parseInt(val1)*parseInt(val2);
   document.gpf_temp_advance_sanction.instalTotal1.value=val3;
   totalmake();
        }
    else
    	{
    	 document.gpf_temp_advance_sanction.instalTotal1.value="";
    	 totalmake();
    	}
    
}

/*function caltotl3()
{
    val1=0,val2=0,val3=0;
     val1="";//document.gpf_temp_advance_sanction.amount3.value;
    val2="";// document.gpf_temp_advance_sanction.period3.value;
  
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.gpf_temp_advance_sanction.subtotal3.value=val3;
   totalmake();
    }
    else
	{
	 //document.gpf_temp_advance_sanction.subtotal3.value="";
	 totalmake();
	}
}*/
function caltotl2()
{
    val1=0,val2=0,val3=0;
     val1=document.gpf_temp_advance_sanction.instalNo2.value;
    val2= document.gpf_temp_advance_sanction.instalAmount2.value;
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.gpf_temp_advance_sanction.instalTotal2.value=val3;
   totalmake();
    }
    else
	{
	 document.gpf_temp_advance_sanction.instalTotal2.value="";
	 totalmake();
	}
   
}
var val4=0;
function totalmake()
{
	val1=0,val2=0,val3=0,val4=0;
	val1=document.gpf_temp_advance_sanction.instalTotal1.value;
	val2= document.gpf_temp_advance_sanction.instalTotal2.value;
	val3="";// document.gpf_temp_advance_sanction.subtotal3.value;
  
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
   
   
   document.gpf_temp_advance_sanction.fulltotal.value=val4;   
}
aggregateCalc=function(){
	if(document.getElementById('sanctionAmount').value !=""){
		document.getElementById('aggregateAmount').value=parseInt(document.getElementById('sanctionAmount').value)+parseInt(document.getElementById('amountOutstand').value);
	}else{
		document.getElementById('aggregateAmount').value="";
	}
};
function loadMonth(){	
	var sales_year=document.gpf_temp_advance_sanction.recoverYear.value;
	var length=sales_year.length;	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.gpf_temp_advance_sanction.recoverYear.value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("month");    	
    if(sales_year!=year){
    	 month=12;    	    
    }       
    var child=sales_month.childNodes;
    for(var c=child.length-1;c>0;c--) {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++){
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);       
    }    
}
function check_field(){
	 if(document.getElementById("recoverYear").value=="" || document.getElementById("recoverYear").length==0){
	        alert("Please fill the   Year");
	    }
	
}
function year_cal(){
	// alert("Draft");

   var d = new Date();
var curr_date = d.getDate();
var curr_month = d.getMonth();
var curr_year = d.getFullYear();
document.gpf_temp_advance_sanction.recoverYear.value=curr_year;
loadMonth();
}