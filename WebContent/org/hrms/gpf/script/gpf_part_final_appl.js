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

    
//    winemp = window
//	.open(
//			"../../../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup_TRN_Order.jsp",
//			"mywindow1",
//			"status=1,height=500,width=500,resizable=YES, scrollbars=yes");
    winemp = window.open("../../../../org/hrms/gpf/jsp/gpfEmpServicePopup.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250, 250);
    winemp.focus();
    document.gpf_part_final.gpfNo.focus();

}
function doParentEmp(gpf,name, designation,emp,dob) {
	
	alert("inside");
	document.getElementById("gpfNo").value = gpf;
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;	
	//document.getElementById("dob").value = dob;
//alert(dob);
}
var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}
function clearAll(){
	
	 document.gpf_part_final.accountUnit.selectedIndex=0;
	 document.gpf_part_final.accountingOffice.selectedIndex=0;
	 document.gpf_part_final.accountingOffice.length=1;
	 document.gpf_part_final.reason.selectedIndex=0;
	 document.gpf_part_final.loanStatus.selectedIndex=0;
	 document.gpf_part_final.applDate.value="";
	 document.gpf_part_final.amountAppl.value="";
	 document.gpf_part_final.remarks.value="";
	 document.gpf_part_final.part_final_appl_id.selectedIndex=0;
	 document.gpf_part_final.withdrawal.value="";
	 document.gpf_part_final.openBalance.value="";
	 document.gpf_part_final.lastSlip.value="";
	 document.gpf_part_final.balance.value="";
	 
	 
	 document.gpf_part_final.refunds.value="";
	 document.getElementById("payband").value="";
	document.getElementById("payband1").value="";
	document.getElementById("payband2").value="";
    document.getElementById("basicpay").value="";
    document.getElementById("gradepay").value="";
    document.getElementById("ename").value="";
    document.getElementById("edesg").value="";
    document.getElementById("eid").value="";
    //document.getElementById("dob").value="";
    document.getElementById("gpfNo").value="";
	
	
}


 function Exit(){
    self.close();
 }
 function nullCheck(){	 
	 if(document.gpf_part_final.accountUnit.value=="select"){ 
          alert("Please select the account unit");          
          return false;
     }
	 if(document.gpf_part_final.accountingOffice.value=="select"){ 
          alert("Please select the accounting office");          
          return false;
     }
	 if(document.gpf_part_final.gpfNo.value==""){ 
         alert("Please enter GPF No");          
         return false;
    }
	 if(document.gpf_part_final.applDate.value==""){ 
         alert("Please select Application date");          
         return false;
    }
	 if(document.gpf_part_final.amountAppl.value==""){ 
         alert("Please enter part final withdrawal amount");          
         return false;
    }
	 if(document.gpf_part_final.reason.value=="select"){ 
         alert("Please select the reason for withdrawal");          
         return false;
    }
	
    return true;
 }
 function callServer(command) {
	 var officeId=document.getElementById('offid').value;
	 var accountUnit=document.getElementById('accountUnit').value;
	 var accountingOffice=document.getElementById('accountingOffice').value;
	 
	 var applDate=document.getElementById('applDate').value;
	 var refunds=document.getElementById('refunds').value;
	 var withdrawal=document.getElementById('withdrawal').value;
	 
	 var balance=document.getElementById('balance').value;
	 var remarks=document.getElementById('remarks').value;
	 var eid=document.getElementById('eid').value;
	 
	 var amountAppl=document.getElementById('amountAppl').value;
	 var reason=document.getElementById('reason').value;
	 var loanStatus=document.getElementById('loanStatus').value;
	 
	 var gpfNo=document.getElementById('gpfNo').value;
	
	 
	 var openBalance=document.getElementById('openBalance').value;
	 
	 
	 var lastSlip=document.getElementById('lastSlip').value;
	 var basicpay=document.getElementById('basicpay').value;
	 
	 
	 
	 
	 
     var url="";
       if(command=="Add"){
   	   	var flag=nullCheck();    	   	
           if(flag==true){            	
            	url="../../../../Gpf_Part_Final_Appl_details?command=Add&officeId="+officeId+"&accountUnit="+accountUnit
            	+"&accountingOffice="+accountingOffice+"&applDate="+applDate+"&gpfNo="+gpfNo
            	+"&lastSlip="+lastSlip+"&openBalance="+openBalance+"&remarks="+remarks
            	
            	+"&loanStatus="+loanStatus+"&reason="+reason+"&amountAppl="+amountAppl
            	+"&eid="+eid+"&balance="+balance+"&withdrawal="+withdrawal +"&refunds="+refunds+"&basicpay="+basicpay	;
               
            //	alert(url);
            	var req=getTransport();
                req.open("POST",url,true);   
                req.onreadystatechange=function(){
                       processResponse(req);
                 };   
                 req.send(null);

       }        
}  
       
       if(command=="with_amt"){
      	   	var flag=nullCheck();    	   	
              if(flag==true){            	
               	url="../../../../Gpf_Part_Final_Appl_details?command=with_amt&gpfNo="+gpfNo+"&balance="+balance+"&amountAppl="+amountAppl;
                  
               	alert(url);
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
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add"){
 			
 			
 				alert("Record Added Successfully");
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
    //	alert("The given GPF No does not exist");
    } else {
        var urlhh = "../../../../Gpf_Part_Final_Appl_details?command=loadempedit&gpfId="+gpfId+"&officeId="+officeId;
       // alert(urlhh);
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
                //    alert("test");
                    if ((flag == "success") || (flag == ("sr")) ){
                       
                        document.getElementById("ename").value=responsee.getElementsByTagName("EMPLOYEE_NAME")[0].firstChild.nodeValue;
                        document.getElementById("edesg").value=responsee.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
                        document.getElementById("eid").value=responsee.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
                      //  document.getElementById("dob").value=responsee.getElementsByTagName("DATE_OF_BIRTH")[0].firstChild.nodeValue;
                        if(responsee.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue=="not"){
                        	alert("Pay band doesn't exsit for this GPF No");
                        	document.getElementById("payband").value="";
                        	document.getElementById("payband1").value="";
                        	document.getElementById("payband2").value="";
                            document.getElementById("basicpay").value="";
                            document.getElementById("gradepay").value="";
                            document.getElementById("ename").value="";
                            document.getElementById("edesg").value="";
                            document.getElementById("eid").value="";
                           // document.getElementById("dob").value="";
                            document.getElementById("gpfNo").value="";
                        }
                        else
                        {
                        
                      
                        document.getElementById("payband").value=responsee.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue; 
                        document.getElementById("payband1").value=responsee.getElementsByTagName("LOW")[0].firstChild.nodeValue;
                        document.getElementById("payband2").value=responsee.getElementsByTagName("HIGH")[0].firstChild.nodeValue;
                        document.getElementById("basicpay").value=responsee.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
                     //   document.getElementById("pay").value=responsee.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
                        document.getElementById("gradepay").value=responsee.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
                        }
			        	//alert(responsee.getElementsByTagName("slip_fin_year")[0].firstChild.nodeValue);
			        	//alert(document.getElementById("lastSlip").value);
                        document.getElementById("lastSlip").value=responsee.getElementsByTagName("slip_fin_year")[0].firstChild.nodeValue;
                        document.getElementById("openBalance").value=responsee.getElementsByTagName("close_bal")[0].firstChild.nodeValue;
                        document.getElementById("refunds").value=responsee.getElementsByTagName("sub_total")[0].firstChild.nodeValue;
                        document.getElementById("withdrawal").value=responsee.getElementsByTagName("with_total")[0].firstChild.nodeValue;
                        document.getElementById("balance").value=responsee.getElementsByTagName("balanceAvail")[0].firstChild.nodeValue;

                        
                        
                     //  alert(document.getElementById("basicpay").value);
//                        var len=responsee.getElementsByTagName("WITHDRAWAL_REASON_ID").length;
//                        var selectdiv=document.getElementById('reason');
//                    	var listOpt=document.createElement("option");
//                    	selectdiv.length=0;
//                    	selectdiv.appendChild(listOpt);
//                    	listOpt.text="select";
//                    	listOpt.value="select";
//                    	for(var i=0; i<len; i++){
//                    		listOpt=document.createElement("option");
//                    		selectdiv.appendChild(listOpt);
//                    		listOpt.text=responsee.getElementsByTagName("WITHDRAWAL_REASON_DESC")[i].firstChild.nodeValue;
//                    		listOpt.value=responsee.getElementsByTagName("WITHDRAWAL_REASON_ID")[i].firstChild.nodeValue;                    		
//                    	}
//                    	var len1=responsee.getElementsByTagName("WITHDRAWAL_STATUS_ID").length;
//                        var selectloan=document.getElementById('loanStatus');
//                    	var listOpt1=document.createElement("option");
//                    	selectloan.length=0;
//                    	selectloan.appendChild(listOpt1);
//                    	listOpt1.text="select";
//                    	listOpt1.value="select";
//                    	for(var i=0; i<len1; i++){
//                    		listOpt1=document.createElement("option");
//                    		selectloan.appendChild(listOpt1);
//                    		listOpt1.text=responsee.getElementsByTagName("WITHDRAWAL_STATUS_DESC")[i].firstChild.nodeValue;
//                    		listOpt1.value=responsee.getElementsByTagName("WITHDRAWAL_STATUS_ID")[i].firstChild.nodeValue;                    		
//                    	}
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
                   

                }
                else{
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

function with_amt()
{
	 
	 var balance=(document.getElementById('withdrawal').value);
	
	 
	 var amountAppl=(document.getElementById('amountAppl').value);
	 
	 
	 var gpfNo=document.getElementById('gpfNo').value;
	
	var  balance1=(90*balance)/100;
	 
	 
	 if(balance1<amountAppl)
	 {
		 alert("The Withdrawal Amount entered should be less than Rs. "+balance1+   "(90 % of your Balance Amount)");
		 document.getElementById('amountAppl').value="";
	 }
	 
	return true;
}
