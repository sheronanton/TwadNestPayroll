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
function doParentEmp(gpf,name, designation, emp) {
	
	//alert("inside");
	document.getElementById("gpfNo").value = gpf;
	document.getElementById("eid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;	
	//document.getElementById("dob").value = dob;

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
	 document.gpf_part_final.sanction_id.selectedIndex=0;
//	 document.gpf_part_final.reason.selectedIndex=0;
//	 document.gpf_part_final.loanStatus.selectedIndex=0;
//	 document.gpf_part_final.applDate.value="";
//	 document.gpf_part_final.amountAppl.value="";
//	 document.gpf_part_final.remarks.value="";
//	 document.gpf_part_final.part_final_appl_id.selectedIndex=0;
//	 document.gpf_part_final.withdrawal.value="";
//	 document.gpf_part_final.openBalance.value="";
//	 document.gpf_part_final.lastSlip.value="";
//	 document.gpf_part_final.balance.value="";
//	 
//	 
//	 document.gpf_part_final.refunds.value="";
	 document.getElementById("payband").value="";
 	document.getElementById("payband1").value="";
 	document.getElementById("payband2").value="";
     document.getElementById("basicpay").value="";
     document.getElementById("gradepay").value="";
     document.getElementById("ename").value="";
     document.getElementById("edesg").value="";
     document.getElementById("eid").value="";
  //   document.getElementById("dob").value="";
     document.getElementById("gpfNo").value="";
	// document.gpf_part_final.CmdUpdate.disabled=true;
	//document.gpf_part_final.CmdDelete.disabled=true;
     
document.getElementById('proceeding_no').value="";
	 
	 document.getElementById('proceeding_date').value="";
	 
	 
	 document.getElementById('Amt_sanctioned').value="";
	 document.getElementById('sanction_remarks').value="";
	 document.getElementById('part_final_appl_id').value="";
     window.location.reload(true);
	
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
	 if(document.gpf_part_final.sanction_id.value=="select"){ 
         alert("Please select the sanction id");          
         return false;
    }
	 if(document.gpf_part_final.gpfNo.value==""){ 
        alert("Please enter GPF No");          
        return false;
   }
	 if(document.gpf_part_final.proceeding_no.value==""){ 
        alert("Enter Proceeding No under sanction details");          
        return false;
   }
	 if(document.gpf_part_final.proceeding_date.value==""){ 
        alert("Please enter proceeding date under sanction details");          
        return false;
   }
	 if(document.gpf_part_final.Amt_sanctioned.value=="select"){ 
        alert("Please enter Amount sanctioned under sanction details");          
        return false;
   }
	
   return true;
}

 function callServer(command) {
	
	 
	 var sanction_id=document.getElementById('sanction_id').value;
	
	 var proceeding_no=document.getElementById('proceeding_no').value;
	 var proceeding_date=document.getElementById('proceeding_date').value;
	 
	 
	 var Amt_sanctioned=document.getElementById('Amt_sanctioned').value;
	 var sanction_remarks=document.getElementById('sanction_remarks').value;
	
 
	 
	 
     var url="";
       if(command=="Update"){
   	   	var flag=nullCheck();    	   	
           if(flag==true){            	
            	url="../../../../Gpf_Part_Final_sanction_details?command=Update&proceeding_no="+proceeding_no+"&proceeding_date="+proceeding_date+"&Amt_sanctioned="+Amt_sanctioned +"&sanction_remarks="+sanction_remarks+"&sanction_id="+sanction_id;
               
           
            	var req=getTransport();
                req.open("POST",url,true);   
                req.onreadystatechange=function(){
                       processResponse(req);
                 };   
                 req.send(null);

       }        
}  
 
       
       if(command=="Delete"){
      	   	var flag=nullCheck();    	   	
              if(flag==true){            	
               	url="../../../../Gpf_Part_Final_sanction_details?command=Delete&sanction_id="+sanction_id	;
                  
             //  alert(url);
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
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update"){
 			
 			
 				alert("Record Updated Successfully");
 				clearAll();
 				
 			}
 						
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Delete"){
 			
 			
				alert("Record Deleted Successfully");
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

function get_sanction_id()
{
	
	var xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }		
	
	var sanction_id=document.getElementById("sanction_id").value;
	
	
   {
        var urlhh = "../../../../Gpf_Part_Final_sanction_details?command=get_sanction_id&sanction_id="+sanction_id;
      // alert(urlhh);
        xmlhttp.onreadystatechange = function() {
            if (xmlhttp.readyState == 4) {
                if (xmlhttp.status == 200) {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];                                      
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    var emp_status1="";
                //    alert("test");
                    if ((flag == "success") || (flag == ("sr")) ){
                       
                   
                      
                        document.getElementById("proceeding_date").value=responsee.getElementsByTagName("DATE_OF_APPLICATION")[0].firstChild.nodeValue; 
                        document.getElementById("Amt_sanctioned").value=responsee.getElementsByTagName("AMOUNT_APPLIED")[0].firstChild.nodeValue;
                      
                        document.getElementById("proceeding_no").value=responsee.getElementsByTagName("WITHDRAWAL_REASON_ID")[0].firstChild.nodeValue;
                       
                        
                        document.getElementById("sanction_remarks").value=responsee.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
                        var remarks1=document.getElementById("sanction_remarks").value;
                        if(remarks1=='null')
                        {document.getElementById("sanction_remarks").value="";
                        }
                      document.getElementById("appl_date").value=responsee.getElementsByTagName("appl_date")[0].firstChild.nodeValue;
                      document.getElementById("amount_applied").value=responsee.getElementsByTagName("amount_applied")[0].firstChild.nodeValue;
			        	
                        
                        
                     //  alert(document.getElementById("basicpay").value);
                       
                    	
                    	
                    	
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
            }

        };
        xmlhttp.open("POST", urlhh, true);
        xmlhttp.send(null);
    }    
};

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
        var urlhh = "../../../../Gpf_Part_Final_sanction_details?command=loadempedit&gpfId="+gpfId+"&officeId="+officeId;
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
                            //document.getElementById("pay").value="";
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
                        
                        met();
                        
                        
                   
                       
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



function met() {

	
	
	xmlhttp = getTransport();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}

	empn = document.getElementById("gpfNo").value;
	
	//alert(empn);
	//var offid = document.getElementById("offid").value;
	if (empn == "") {
	} else {		
		var req=getTransport();
		var urlhh = "../../../../Gpf_Part_Final_sanction_details?command=loadleavereqid1&employeeid="+empn;
		
		
		
		req.open("POST", urlhh, true);
		req.onreadystatechange = function() {
			getReqId1(req);
		};
		
		req.send(null);
	}

	//callServer('Get', 'null');

}
function getReqId1(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			var responsee = req.responseXML.getElementsByTagName("response")[0];
			var flag = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (flag == "failure") {
				alert("Sorry! there are no part final application id for  this employee ");
				
				document.getElementById("payband").value="";
            	document.getElementById("payband1").value="";
            	document.getElementById("payband2").value="";
                document.getElementById("basicpay").value="";
                document.getElementById("gradepay").value="";
                document.getElementById('eid').value = "";
                document.getElementById('ename').value = "";
                document.getElementById('edesg').value = "";
              //  document.getElementById('dob').value = "";
                document.getElementById('gpfNo').value = "";
                
			}else if (flag == "Success") {
				var len=responsee.getElementsByTagName("LEAVE_REQUEST_ID").length;
				var selectdiv=document.getElementById('sanction_id');
				listOpt=document.createElement("option");
				selectdiv.length=0;
				selectdiv.appendChild(listOpt);
				listOpt.text="select";
				listOpt.value="select";
				for(var i=0; i<len; i++){
					listOpt=document.createElement("option");
					selectdiv.appendChild(listOpt);
					listOpt.text=responsee.getElementsByTagName("LEAVE_REQUEST_ID")[i].firstChild.nodeValue;
					listOpt.value=responsee.getElementsByTagName("LEAVE_REQUEST_ID")[i].firstChild.nodeValue;
				}

			}
		}
	}
}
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


function appl_date()
{
	
	//var appl_date=new Date(document.getElementById('applDate').value);
//	var proceeding_date=new Date(document.getElementById('proceeding_date').value);
	
	
	var appl_date=(document.getElementById('appl_date').value);
	var proceeding_date=(document.getElementById('proceeding_date').value);
	
	if (appl_date>proceeding_date)
	{
		
		alert("The sanctioned date  should be greater than Application Date   i.e "+appl_date);
		var proceeding_date=(document.getElementById('proceeding_date').value)="";
		return false;
	}
	return true;
}


function with_amt()
{
	 
	
	 var Amt_sanctioned=(document.getElementById('Amt_sanctioned').value);
	
	 
	 var amountAppl=(document.getElementById('amount_applied').value);
	 
	 
	// var gpfNo=document.getElementById('gpfNo').value;
	
	//var  amountAppl1=(90*amountAppl)/100;
	 
	 
	 if(amountAppl<Amt_sanctioned)
	 {
		 alert("The Sanctioned Amount  should be less than or equal to Applied amount( Rs"+amountAppl+")");
		 document.getElementById('Amt_sanctioned').value="";
	 }
	 
	//return true;
}