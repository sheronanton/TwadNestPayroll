var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var _Service_Period_Beg_Year=1971;
var paytotal=0;
var encashtotal=0;
var uelencashtot=0;
self.moveTo(0,0);self.resizeTo(screen.availWidth,screen.availHeight);
			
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
	metnew();
	closeWin();
	

}
var empn=0;



function getEmployee()
{

	
		var emp_id=document.getElementById("txtEmployeeid").value;	
		var acc_off_id=document.getElementById("cmbOffice_code").value;

	
		var url="../../../../Hrm_Emp_encashment_Add?command=getemployee&acc_off_id="+acc_off_id+"&emp_id="+emp_id;

		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		        processResponse(req);
		    };
		    req.send(null);
	}


function metnew()
{
	getEmployee();

/**
    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("This Employee Retired!");
                        }
                        else
                        {
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("loading failure");
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

 
    var formvalue=document.getElementById("formvalue").value;
    
    if(formvalue=="Add")
    	getvalidadd();
    else
    	getvalidupdate();
    	
    	*/

   

}
function  getvalidadd()
{
	Checklimit();
	var emp_id=document.getElementById("txtEmployeeid").value;
	
	

	url="../../../../Encashment_Details_Getvalidadd.html?&detail.empid="+emp_id;
   
	var req=getTransport();
	req.open("GET",url,true);   

	req.onreadystatechange=function()
	{

		processResponse(req);
	};   
	req.send(null);
}
function getvalidupdate()
{
	Checklimit();
	var emp_id=document.getElementById("txtEmployeeid").value;
	
	

	url="../../../../Encashment_Details_Getvalidupdate.html?&detail.empid="+emp_id;
   
	var req=getTransport();
	req.open("GET",url,true);   

	req.onreadystatechange=function()
	{

		processResponse(req);
	};   
	req.send(null);

	
}




function getEncashmentDetails()
{
	Checklimit();
	var emp_id=document.getElementById("txtEmployeeid").value;
	var sancdays=document.getElementById("encash_days").value;
	var uel_sancdays=document.getElementById("uel_encash_days").value;
	

	url="../../../../Encashment_Details_GetEncashment.html?&detail.empid="+emp_id+"&mst.noofdaysanc="+sancdays+"&mst.daysuelencash="+uel_sancdays;
   
	var req=getTransport();
	req.open("GET",url,true);   

	req.onreadystatechange=function()
	{

		processResponse(req);
	};   
	req.send(null);

}








function  getDetails()
{
	Checklimit();
	var emp_id=document.getElementById("txtEmployeeid").value;
	var sancdays=document.getElementById("encash_days").value;
	

	url="../../../../Encashment_Details_GetDetails.html?&detail.empid="+emp_id;
   
	var req=getTransport();
	req.open("GET",url,true);   

	req.onreadystatechange=function()
	{

		processResponse(req);
	};   
	req.send(null);
}







function Checklimit()
{
	var sancdays=document.getElementById("encash_days").value;
	var uelsancdays=document.getElementById("uel_encash_days").value;
	if(parseInt(uelsancdays)>90)
	{
		alert("Maximum 90 UEL Days Allowed Only");
		document.getElementById("uel_encash_days").value=90;
	}
	if(parseInt(sancdays)>240)
	{
		alert("Maximum 240 Days Allowed Only");
		document.getElementById("encash_days").value=240;
	}
	
}





function closeWin()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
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







 function clearAll()
 {
	 location.reload(true);

 }
 
 function Exit()
 {
    self.close();
 }

 



 
 function calins(e,t)
 {
     var unicode=e.charCode? e.charCode : e.keyCode;
         //alert(unicode);
         //if(unicode !=8)
         
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
         {
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false ;
         }
        

 }


 function processResponse(req)
 {
	alert(req.responseText);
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
 function updateResponse(response)
 {
	 
 	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 	
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
 		{
 			
 			alert("Details Updated Successfully");			
 			document.sls_details_updation.reset();
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getemployee")
 		{
 			var empname=response.getElementsByTagName("employee_name")[0].firstChild.nodeValue;
 			var designation=response.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
 			var exist=response.getElementsByTagName("exist")[0].firstChild.nodeValue;
 			var remarks=response.getElementsByTagName("remarks")[0].firstChild.nodeValue;
 			document.getElementById("emp_name").value=empname;
 			document.getElementById("desg_name").value=designation;
 			
 			if(exist=='freezed')
 			{
 				alert(empname + " Already have Record");
 				document.getElementById('txtEmployeeid').value = "";
                document.getElementById('emp_name').value = "";
                document.getElementById('desg_name').value = "";
 			}
 			else if(exist=='freezed')
 			{
 				alert(empname + " Already have Unfreezed Record, so kindly go to Validate Encashment ");
 				document.getElementById('txtEmployeeid').value = "";
                document.getElementById('emp_name').value = "";
                document.getElementById('desg_name').value = "";
 			}
 			else
 			{
 				if(remarks=='releived')
 				{
 					apprise(empname +' Already Relieved from Your Office , Do you Want to Include this Employee for Encashment?', {'verify':true}, function(r)
 						    {
 						    if(r)
 						        {
 						    	getEncashmentDetails();
 						    	
 						        }
 						    else
 						        {
 						    	document.getElementById('txtEmployeeid').value = "";
 		                        document.getElementById('emp_name').value = "";
 		                        document.getElementById('desg_name').value = "";
 						        }
 						    });
 				}
 				else
 					getEncashmentDetails();
 				
 			}
 			
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Records")
 		{
 			var count=response.getElementsByTagName("recordlength")[0].firstChild.nodeValue;
 			var employee=response.getElementsByTagName("employee")[0].firstChild.nodeValue;
 			if(parseInt(count)>0)
 			{
 				alert("The Employee "+employee+" Already Have a Record");
 				document.sls_details_updation.reset();
 			/*	document.getElementById("txtEmployeeid").value="";
 				document.getElementById("emp_name").value="";
 				document.getElementById("desg_name").value="";
 				document.sls_details_updation.txtEmployeeid.focus();*/
 				
 			}
 			else
 			{
 				getEncashmentDetails();
 			}
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue==="RecordsValidate")
 		{
 			var count=response.getElementsByTagName("recordlength")[0].firstChild.nodeValue;
 			var addcount=response.getElementsByTagName("addcount")[0].firstChild.nodeValue;
 			var employee=response.getElementsByTagName("employee")[0].firstChild.nodeValue;
 			if(parseInt(count)>0)
 			{
 				alert("The Employee "+employee+" Encashment Record Already Validated");
 				document.sls_details_updation.reset();
 				/*document.getElementById("txtEmployeeid").value="";
 				document.getElementById("emp_name").value="";
 				document.getElementById("desg_name").value="";
 				document.sls_details_updation.txtEmployeeid.focus();
 				*/
 			}
 			else
 			{
 				if(parseInt(addcount)>0)
 				{
 					getDetails();
 				}
 				else
 				{
 					alert("The Employee "+employee+"  doen't have a Encashment Record");
 					document.sls_details_updation.reset();
 					/*document.getElementById("txtEmployeeid").value="";
 	 				document.getElementById("emp_name").value="";
 	 				document.getElementById("desg_name").value="";
 	 				document.sls_details_updation.txtEmployeeid.focus();*/
 				}
 			}
 			
 			
 			
 		}
 		
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Getpay")
 		{
 			var payband=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
 			var gradepay=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
 			document.getElementById("payband").value=payband;
 			document.getElementById("gradepay").value=gradepay;
 						
 		
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Details")
 		{
 			var paytotal=0;
 			var encashtotal=0;
 			var uelencashtot=0;
 			
 			var paybandid=response.getElementsByTagName("pay_band_id")[0].firstChild.nodeValue;
 			var gradepaycode=response.getElementsByTagName("grade_pay_code")[0].firstChild.nodeValue;
 		//	var slsadate=response.getElementsByTagName("slsadate")[0].firstChild.nodeValue;
 			//var processflow=response.getElementsByTagName("processflow")[0].firstChild.nodeValue;
 			var offname=response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
 			var offdesig=response.getElementsByTagName("officer_desig")[0].firstChild.nodeValue;
 			var sanprocno=response.getElementsByTagName("san_procno")[0].firstChild.nodeValue;
 			var uel_sanc_days=response.getElementsByTagName("uel_sanc_days")[0].firstChild.nodeValue;
 			
 			//var uel_encash_days=response.getElementsByTagName("uel_encash_days")[0].firstChild.nodeValue;
 			var sanprocdate=response.getElementsByTagName("san_proc_date")[0].firstChild.nodeValue;
 			var sancdays=response.getElementsByTagName("sanc_days")[0].firstChild.nodeValue;
 			var remark=response.getElementsByTagName("remarks")[0].firstChild.nodeValue;
 			var applieddate =response.getElementsByTagName("applied_date")[0].firstChild.nodeValue;
 			var san_proc_date=response.getElementsByTagName("san_proc_date")[0].firstChild.nodeValue;
 			
 			var payband=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
 			var gradepay=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
 			
 			var recordlen=response.getElementsByTagName("record").length;
 			for(k=0;k<recordlen;k++)
 			{
 				var payid=response.getElementsByTagName("payid")[k].firstChild.nodeValue;
 				var payvalue=response.getElementsByTagName("monthvalue")[k].firstChild.nodeValue;
 				var encashvalue=response.getElementsByTagName("encashvalue")[k].firstChild.nodeValue;
 				var uelencashvalue=response.getElementsByTagName("uelvalue")[k].firstChild.nodeValue;
 				if(payid=="E01")
 				{
 					document.getElementById("monthbasic").value=payvalue;
 					document.getElementById("encashbasic").value=encashvalue;
 					document.getElementById("uelencashbasic").value=uelencashvalue;
 				}
 				else if(payid=="E05")
 				{
 					document.getElementById("monthda").value=payvalue;
 					document.getElementById("encashda").value=encashvalue;
 					document.getElementById("uelencashda").value=uelencashvalue;
 				}
 				else if(payid=="E06")
 				{
 					document.getElementById("monthhra").value=payvalue;
 					document.getElementById("encashhra").value=encashvalue;
 					document.getElementById("uelencashhra").value=uelencashvalue;
 				}
 				else if(payid=="E07")
 				{
 					document.getElementById("monthcca").value=payvalue;
 					document.getElementById("encashcca").value=encashvalue;
 					document.getElementById("uelencashcca").value=uelencashvalue;
 					
 				}
              paytotal=parseInt(paytotal)+parseInt(payvalue);
              encashtotal=parseInt(encashtotal)+parseInt(encashvalue);
              uelencashtot=parseInt(uelencashtot)+parseInt(uelencashvalue);
 			}
 			//alert(slsadate);
 			//document.getElementById("slscod").value="";
 			//document.getElementById("slscod").value=slsadate;
 			document.getElementById("uel_encash_days").value=uel_sanc_days;
 			document.getElementById("presid_officer").value=offname;
 			document.getElementById("presid_desig").value=offdesig;
 			document.getElementById("sancprocno").value=sanprocno;
 			document.getElementById("applieddate").value=applieddate;
 			document.getElementById("slsprocdate").value=san_proc_date;
 			document.getElementById("uelencashdays").value=uel_sanc_days;
 			document.getElementById("encash_days").value=sancdays;
 			document.getElementById("encashdays").value=sancdays;
 			document.getElementById("remark").value=remark;
 			document.getElementById("bandcode").value=paybandid;
 			document.getElementById("gradecode").value=gradepaycode;
            document.getElementById("payband").value=payband;
            document.getElementById("gradepay").value=gradepay;
            document.getElementById("permonthtotal").value=paytotal;
            document.getElementById("encashtotal").value=encashtotal;
            document.getElementById("totalamount").value=paytotal;
            document.getElementById("encashtotalamount").value=encashtotal;
           // document.getElementById("uel_encash_days").value=uel_encash_days;
            document.getElementById("uelencashtotal").value=uelencashtot;
            document.getElementById("uelencashtotalamount").value=uelencashtot;
            
            var itvalue=response.getElementsByTagName("it_dedcut")[0].firstChild.nodeValue;
 			var educessvalue=response.getElementsByTagName("cess_deduct")[0].firstChild.nodeValue;
 			var uel_deduct=response.getElementsByTagName("tot_uel_deduct")[0].firstChild.nodeValue;
 			
 			document.getElementById("it_amt").value=itvalue;
 			document.getElementById("cess_value").value=educessvalue;
 			document.getElementById("uel_final_encash").value=uel_deduct;
 			
            
            
            
            document.getElementById("sls_sanc_amt").value=parseInt(encashtotal)+parseInt(uel_deduct);
 			
 			
 		}
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="EncashmentDetails")
 		{
 			var payband=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
 			var gradepay=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
 			var basic=response.getElementsByTagName("basic")[0].firstChild.nodeValue;
 			var hra=response.getElementsByTagName("hra")[0].firstChild.nodeValue;
 			var da=response.getElementsByTagName("da")[0].firstChild.nodeValue;
 			var cca=response.getElementsByTagName("cca")[0].firstChild.nodeValue;
 			var totalamt=response.getElementsByTagName("totalamt")[0].firstChild.nodeValue;
 			var perday=response.getElementsByTagName("perday")[0].firstChild.nodeValue;
 			var encash_tot=response.getElementsByTagName("encash_tot")[0].firstChild.nodeValue;
 			var uel_encash_tot=response.getElementsByTagName("uel_encash_tot")[0].firstChild.nodeValue;
 			var uel_encash_days=response.getElementsByTagName("uel_encash_days")[0].firstChild.nodeValue;
 			
 			var cca=response.getElementsByTagName("cca")[0].firstChild.nodeValue;
 			
 			
 			var encashbasic=response.getElementsByTagName("encashbasic")[0].firstChild.nodeValue;
 			var encashda=response.getElementsByTagName("encashda")[0].firstChild.nodeValue;
 			var encashhra=response.getElementsByTagName("encashhra")[0].firstChild.nodeValue;
 			var encashcca=response.getElementsByTagName("encashcca")[0].firstChild.nodeValue;
 			
 			var uelbasic=response.getElementsByTagName("uelbasic")[0].firstChild.nodeValue;
 			var uelda=response.getElementsByTagName("uelda")[0].firstChild.nodeValue;
 			var uelhra=response.getElementsByTagName("uelhra")[0].firstChild.nodeValue;
 			var uelcca=response.getElementsByTagName("uelcca")[0].firstChild.nodeValue;
 			
 			var itvalue=response.getElementsByTagName("itvalue")[0].firstChild.nodeValue;
 			var educessvalue=response.getElementsByTagName("cessvalue")[0].firstChild.nodeValue;
 			var uel_deduct=response.getElementsByTagName("uel_deduct")[0].firstChild.nodeValue;
 			
 	

 			var count_days=response.getElementsByTagName("count_days")[0].firstChild.nodeValue;
 			var total_days=response.getElementsByTagName("total_days")[0].firstChild.nodeValue;
 			
 			var bandcode=response.getElementsByTagName("bandcode")[0].firstChild.nodeValue;
 			var gradecode=response.getElementsByTagName("gradecode")[0].firstChild.nodeValue;
 			
 			
 			document.getElementById("payband").value=payband;
 			document.getElementById("gradepay").value=gradepay;
 			document.getElementById("monthbasic").value=basic;
 			document.getElementById("monthda").value=da;
 			document.getElementById("monthhra").value=hra;
 			document.getElementById("monthcca").value=cca;
 			document.getElementById("permonthtotal").value=totalamt;
 			
 			document.getElementById("it_amt").value=itvalue;
 			document.getElementById("cess_value").value=educessvalue;
 			document.getElementById("uel_final_encash").value=uel_deduct;
 			
 			document.getElementById("encashbasic").value=encashbasic;
 			document.getElementById("encashda").value=encashda;
 			document.getElementById("encashhra").value=encashhra;
 			document.getElementById("encashcca").value=encashcca;
 			
 			document.getElementById("uelencashbasic").value=uelbasic;
 			document.getElementById("uelencashda").value=uelda;
 			document.getElementById("uelencashhra").value=uelhra;
 			document.getElementById("uelencashcca").value=uelcca;
 				
 			
 			document.getElementById("encashtotal").value=encash_tot;
 			document.getElementById("uelencashtotal").value=uel_encash_tot;
 			document.getElementById("uelencashtotalamount").value=uel_encash_tot;
 			document.getElementById("totaldays").value=total_days;
 			document.getElementById("totalamount").value=totalamt;
 			document.getElementById("encashdays").value=count_days;
 			//document.getElementById("uel_encash_days").value=uel_encash_days;
 			document.getElementById("uelencashdays").value=uel_encash_days;
 			document.getElementById("encashtotalamount").value=encash_tot;
 			
 			
 			document.getElementById("sls_sanc_amt").value=parseInt(encash_tot)+parseInt(uel_deduct);
 			document.getElementById("bandcode").value=bandcode;
 			document.getElementById("gradecode").value=gradecode;
 		
 			
 		}
 		
 	
	}
 	 	
 else
 	 	{
	  if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getemployee")
		{
		  alert("Invalid Employee Id");
		  javascript:location.reload(true);
		  
		}
	
 	 	}
}






 function Add()
 {
	 
	
	 var val=checkvalidation();
	
	 if(val==true)
	 {
 	
 	var office_id=document.getElementById("txtOffId").value;
 	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
 	var applieddate =document.getElementById("applieddate").value;
 	var acct_unit_id=document.getElementById("cmbAcc_UnitCode").value;
 	var presid_name=document.getElementById("presid_officer").value;
 	var presid_desig=document.getElementById("presid_desig").value;
 	var sancprocno=document.getElementById("sancprocno").value;
 	var sanprocdate=document.getElementById("slsprocdate").value;
 	var encash_days=document.getElementById("encash_days").value;
 	var remarks=document.getElementById("remark").value;
 	
 
 	var payband=document.getElementById("bandcode").value;
 	var gradepay=document.getElementById("gradecode").value;
 	var monthbasic=document.getElementById("monthbasic").value;
 	var monthda=document.getElementById("monthda").value;
 	var monthhra=document.getElementById("monthhra").value;
 	var monthcca=document.getElementById("monthcca").value;
 	var encashbasic=document.getElementById("encashbasic").value;
 	var encashda=document.getElementById("encashda").value;
 	var encashhra=document.getElementById("encashhra").value;
 	var encashcca=document.getElementById("encashcca").value;
    var formvalue=document.getElementById("formvalue").value;
    
    var noday_uel=document.getElementById("uel_encash_days").value;
    var el_encash_amt=document.getElementById("encashtotalamount").value;
    var uel_encash_amt=document.getElementById("uelencashtotalamount").value;
    var total_encash=document.getElementById("sls_sanc_amt").value;
    
    
    var uelbasic=document.getElementById("uelencashbasic").value;
    var uelda=document.getElementById("uelencashda").value;
    var uelhra=document.getElementById("uelencashhra").value;
    var uelcca=document.getElementById("uelencashcca").value;
    
    var ueldeduct=document.getElementById("uel_final_encash").value;
    var itvalue=document.getElementById("it_amt").value;
    var cessvalue=document.getElementById("cess_value").value;
    
       
// 	
// 	var url="../../../../Encashment_Details_Add.html?detail.empid="+txtEmployeeid+"&detail.encash_sanc_date="+sanprocdate+"&detail.pay_band_id="+payband+"&detail.grade_pay_code="+gradepay;
// 	  
// 	    url=url+"&mst.empid="+txtEmployeeid+"&mst.applieddate="+applieddate+"&mst.sanprocno="+sancprocno+"&mst.sanprocdate="+sanprocdate+"&mst.noofdaysanc="+encash_days;
// 	    url=url+"&mst.officername="+presid_name+"&mst.officerdesig="+presid_desig+"&mst.officeid="+office_id+"&mst.remarks="+remarks+"&mst.unit_id="+acct_unit_id;
// 	    url=url+"&mst.daysuelencash="+noday_uel+"&mst.elencashamount="+el_encash_amt+"&mst.uelencashamount="+uel_encash_amt+"&mst.totalencashamt="+total_encash+"&mst.totalueldeduct="+ueldeduct+"&mst.itdeduct="+itvalue+"&mst.cessdeduct="+cessvalue;
// 	    url=url+"&trn.empid="+txtEmployeeid;
// 	    url=url+"&element_dao.monthbasic="+monthbasic+"&element_dao.monthda="+monthda+"&element_dao.monthhra="+monthhra+"&element_dao.monthcca="+monthcca;
// 	    url=url+"&element_dao.halfbasic="+encashbasic+"&element_dao.halfda="+encashda+"&element_dao.halfhra="+encashhra+"&element_dao.halfcca="+encashcca;
//        url=url+"&element_dao.uelbasic="+uelbasic+"&element_dao.uelda="+uelda+"&element_dao.uelhra="+uelhra+"&element_dao.uelcca="+uelcca;
//	   
//	 	    url=url+"&detail.processflowid=CR&mst.processflowid=CR&trn.processflowid=CR";
	 	   
    
	
 	var url="../../../../Hrm_Emp_encashment_Add?command=Add&emp_id="+txtEmployeeid+"&encash_sanc_date="+sanprocdate+"&pay_band_id="+payband+"&grade_pay_code="+gradepay;
 	  
 	    url=url+"&applieddate="+applieddate+"&sanprocno="+sancprocno+"&sanprocdate="+sanprocdate+"&noofdaysanc="+encash_days;
 	    url=url+"&officername="+presid_name+"&officerdesig="+presid_desig+"&officeid="+office_id+"&remarks="+remarks+"&unit_id="+acct_unit_id;
 	    url=url+"&daysuelencash="+noday_uel+"&elencashamount="+el_encash_amt+"&uelencashamount="+uel_encash_amt+"&totalencashamt="+total_encash+"&totalueldeduct="+ueldeduct+"&itdeduct="+itvalue+"&cessdeduct="+cessvalue;
 	    
 	    url=url+"&monthbasic="+monthbasic+"&monthda="+monthda+"&monthhra="+monthhra+"&monthcca="+monthcca;
 	    url=url+"&halfbasic="+encashbasic+"&halfda="+encashda+"&halfhra="+encashhra+"&halfcca="+encashcca;
        url=url+"&uelbasic="+uelbasic+"&uelda="+uelda+"&uelhra="+uelhra+"&uelcca="+uelcca;
	   
	 	    url=url+"&processflowid=CR";
	 	    
// 	   alert(url);
 	    var req=getTransport();
 	 req.open("POST",url,true);        
 	 req.onreadystatechange=function()
 	       {
 	          processResponse(req);
 	        }   
 	  req.send(null);
 	
	 }
 }

function Update()
{

	 
	 var val=checkvalidation();
	
	 if(val==true)
	 {
		 	
		 	var office_id=document.getElementById("txtOffId").value;
		 	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
		 	var applieddate =document.getElementById("applieddate").value;
		 	var acct_unit_id=document.getElementById("cmbAcc_UnitCode").value;
		 	var presid_name=document.getElementById("presid_officer").value;
		 	var presid_desig=document.getElementById("presid_desig").value;
		 	var sancprocno=document.getElementById("sancprocno").value;
		 	var sanprocdate=document.getElementById("slsprocdate").value;
		 	var encash_days=document.getElementById("encash_days").value;
		 	var remarks=document.getElementById("remark").value;
		 	
		 
		 	var payband=document.getElementById("bandcode").value;
		 	var gradepay=document.getElementById("gradecode").value;
		 	var monthbasic=document.getElementById("monthbasic").value;
		 	var monthda=document.getElementById("monthda").value;
		 	var monthhra=document.getElementById("monthhra").value;
		 	var monthcca=document.getElementById("monthcca").value;
		 	var encashbasic=document.getElementById("encashbasic").value;
		 	var encashda=document.getElementById("encashda").value;
		 	var encashhra=document.getElementById("encashhra").value;
		 	var encashcca=document.getElementById("encashcca").value;
		    var formvalue=document.getElementById("formvalue").value;
		    
		    var noday_uel=document.getElementById("uel_encash_days").value;
		    var el_encash_amt=document.getElementById("encashtotalamount").value;
		    var uel_encash_amt=document.getElementById("uelencashtotalamount").value;
		    var total_encash=document.getElementById("sls_sanc_amt").value;
		    
		    
		    var uelbasic=document.getElementById("uelencashbasic").value;
		    var uelda=document.getElementById("uelencashda").value;
		    var uelhra=document.getElementById("uelencashhra").value;
		    var uelcca=document.getElementById("uelencashcca").value;
		    
		    var ueldeduct=document.getElementById("uel_final_encash").value;
		    var itvalue=document.getElementById("it_amt").value;
		    var cessvalue=document.getElementById("cess_value").value;
		    
		       
		// 	
//		 	var url="../../../../Encashment_Details_Add.html?detail.empid="+txtEmployeeid+"&detail.encash_sanc_date="+sanprocdate+"&detail.pay_band_id="+payband+"&detail.grade_pay_code="+gradepay;
//		 	  
//		 	    url=url+"&mst.empid="+txtEmployeeid+"&mst.applieddate="+applieddate+"&mst.sanprocno="+sancprocno+"&mst.sanprocdate="+sanprocdate+"&mst.noofdaysanc="+encash_days;
//		 	    url=url+"&mst.officername="+presid_name+"&mst.officerdesig="+presid_desig+"&mst.officeid="+office_id+"&mst.remarks="+remarks+"&mst.unit_id="+acct_unit_id;
//		 	    url=url+"&mst.daysuelencash="+noday_uel+"&mst.elencashamount="+el_encash_amt+"&mst.uelencashamount="+uel_encash_amt+"&mst.totalencashamt="+total_encash+"&mst.totalueldeduct="+ueldeduct+"&mst.itdeduct="+itvalue+"&mst.cessdeduct="+cessvalue;
//		 	    url=url+"&trn.empid="+txtEmployeeid;
//		 	    url=url+"&element_dao.monthbasic="+monthbasic+"&element_dao.monthda="+monthda+"&element_dao.monthhra="+monthhra+"&element_dao.monthcca="+monthcca;
//		 	    url=url+"&element_dao.halfbasic="+encashbasic+"&element_dao.halfda="+encashda+"&element_dao.halfhra="+encashhra+"&element_dao.halfcca="+encashcca;
//		        url=url+"&element_dao.uelbasic="+uelbasic+"&element_dao.uelda="+uelda+"&element_dao.uelhra="+uelhra+"&element_dao.uelcca="+uelcca;
//			   
//			 	    url=url+"&detail.processflowid=CR&mst.processflowid=CR&trn.processflowid=CR";
			 	   
		    
			
		 	var url="../../../../Hrm_Emp_encashment_Add?command=Add&emp_id="+txtEmployeeid+"&encash_sanc_date="+sanprocdate+"&pay_band_id="+payband+"&grade_pay_code="+gradepay;
		 	  
		 	    url=url+"&applieddate="+applieddate+"&sanprocno="+sancprocno+"&sanprocdate="+sanprocdate+"&noofdaysanc="+encash_days;
		 	    url=url+"&officername="+presid_name+"&officerdesig="+presid_desig+"&officeid="+office_id+"&remarks="+remarks+"&unit_id="+acct_unit_id;
		 	    url=url+"&daysuelencash="+noday_uel+"&elencashamount="+el_encash_amt+"&uelencashamount="+uel_encash_amt+"&totalencashamt="+total_encash+"&totalueldeduct="+ueldeduct+"&itdeduct="+itvalue+"&cessdeduct="+cessvalue;
		 	    
		 	    url=url+"&monthbasic="+monthbasic+"&monthda="+monthda+"&monthhra="+monthhra+"&monthcca="+monthcca;
		 	    url=url+"&halfbasic="+encashbasic+"&halfda="+encashda+"&halfhra="+encashhra+"&halfcca="+encashcca;
		        url=url+"&uelbasic="+uelbasic+"&uelda="+uelda+"&uelhra="+uelhra+"&uelcca="+uelcca;
			   
			 	    url=url+"&processflowid=CR";
			 	    
		 	   
		 	    var req=getTransport();
		 	 req.open("POST",url,true);        
		 	 req.onreadystatechange=function()
		 	       {
		 	          processResponse(req);
		 	        }   
		 	  req.send(null);
		 	
			 }
	

}
function Validate()
{

	 
	 var val=checkvalidation();
	
	 if(val==true)
	 {
		 	
		 	var office_id=document.getElementById("txtOffId").value;
		 	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
		 	var applieddate =document.getElementById("applieddate").value;
		 	var acct_unit_id=document.getElementById("cmbAcc_UnitCode").value;
		 	var presid_name=document.getElementById("presid_officer").value;
		 	var presid_desig=document.getElementById("presid_desig").value;
		 	var sancprocno=document.getElementById("sancprocno").value;
		 	var sanprocdate=document.getElementById("slsprocdate").value;
		 	var encash_days=document.getElementById("encash_days").value;
		 	var remarks=document.getElementById("remark").value;
		 	
		 
		 	var payband=document.getElementById("bandcode").value;
		 	var gradepay=document.getElementById("gradecode").value;
		 	var monthbasic=document.getElementById("monthbasic").value;
		 	var monthda=document.getElementById("monthda").value;
		 	var monthhra=document.getElementById("monthhra").value;
		 	var monthcca=document.getElementById("monthcca").value;
		 	var encashbasic=document.getElementById("encashbasic").value;
		 	var encashda=document.getElementById("encashda").value;
		 	var encashhra=document.getElementById("encashhra").value;
		 	var encashcca=document.getElementById("encashcca").value;
		    var formvalue=document.getElementById("formvalue").value;
		    
		    var noday_uel=document.getElementById("uel_encash_days").value;
		    var el_encash_amt=document.getElementById("encashtotalamount").value;
		    var uel_encash_amt=document.getElementById("uelencashtotalamount").value;
		    var total_encash=document.getElementById("sls_sanc_amt").value;
		    
		    
		    var uelbasic=document.getElementById("uelencashbasic").value;
		    var uelda=document.getElementById("uelencashda").value;
		    var uelhra=document.getElementById("uelencashhra").value;
		    var uelcca=document.getElementById("uelencashcca").value;
		    
		    var ueldeduct=document.getElementById("uel_final_encash").value;
		    var itvalue=document.getElementById("it_amt").value;
		    var cessvalue=document.getElementById("cess_value").value;
		    
		       
		// 	
//		 	var url="../../../../Encashment_Details_Add.html?detail.empid="+txtEmployeeid+"&detail.encash_sanc_date="+sanprocdate+"&detail.pay_band_id="+payband+"&detail.grade_pay_code="+gradepay;
//		 	  
//		 	    url=url+"&mst.empid="+txtEmployeeid+"&mst.applieddate="+applieddate+"&mst.sanprocno="+sancprocno+"&mst.sanprocdate="+sanprocdate+"&mst.noofdaysanc="+encash_days;
//		 	    url=url+"&mst.officername="+presid_name+"&mst.officerdesig="+presid_desig+"&mst.officeid="+office_id+"&mst.remarks="+remarks+"&mst.unit_id="+acct_unit_id;
//		 	    url=url+"&mst.daysuelencash="+noday_uel+"&mst.elencashamount="+el_encash_amt+"&mst.uelencashamount="+uel_encash_amt+"&mst.totalencashamt="+total_encash+"&mst.totalueldeduct="+ueldeduct+"&mst.itdeduct="+itvalue+"&mst.cessdeduct="+cessvalue;
//		 	    url=url+"&trn.empid="+txtEmployeeid;
//		 	    url=url+"&element_dao.monthbasic="+monthbasic+"&element_dao.monthda="+monthda+"&element_dao.monthhra="+monthhra+"&element_dao.monthcca="+monthcca;
//		 	    url=url+"&element_dao.halfbasic="+encashbasic+"&element_dao.halfda="+encashda+"&element_dao.halfhra="+encashhra+"&element_dao.halfcca="+encashcca;
//		        url=url+"&element_dao.uelbasic="+uelbasic+"&element_dao.uelda="+uelda+"&element_dao.uelhra="+uelhra+"&element_dao.uelcca="+uelcca;
//			   
//			 	    url=url+"&detail.processflowid=CR&mst.processflowid=CR&trn.processflowid=CR";
			 	   
		    
			
		 	var url="../../../../Hrm_Emp_encashment_Add?command=Add&emp_id="+txtEmployeeid+"&encash_sanc_date="+sanprocdate+"&pay_band_id="+payband+"&grade_pay_code="+gradepay;
		 	  
		 	    url=url+"&applieddate="+applieddate+"&sanprocno="+sancprocno+"&sanprocdate="+sanprocdate+"&noofdaysanc="+encash_days;
		 	    url=url+"&officername="+presid_name+"&officerdesig="+presid_desig+"&officeid="+office_id+"&remarks="+remarks+"&unit_id="+acct_unit_id;
		 	    url=url+"&daysuelencash="+noday_uel+"&elencashamount="+el_encash_amt+"&uelencashamount="+uel_encash_amt+"&totalencashamt="+total_encash+"&totalueldeduct="+ueldeduct+"&itdeduct="+itvalue+"&cessdeduct="+cessvalue;
		 	    
		 	    url=url+"&monthbasic="+monthbasic+"&monthda="+monthda+"&monthhra="+monthhra+"&monthcca="+monthcca;
		 	    url=url+"&halfbasic="+encashbasic+"&halfda="+encashda+"&halfhra="+encashhra+"&halfcca="+encashcca;
		        url=url+"&uelbasic="+uelbasic+"&uelda="+uelda+"&uelhra="+uelhra+"&uelcca="+uelcca;
			   
			 	    url=url+"&processflowid=FR";
			 	    
		 	   
		 	    var req=getTransport();
		 	 req.open("POST",url,true);        
		 	 req.onreadystatechange=function()
		 	       {
		 	          processResponse(req);
		 	        }   
		 	  req.send(null);
		 	
			 }

}

function checkvalidation()
{
	if(document.getElementById("txtEmployeeid").value=="")
	{
		alert("Enter Employee ID");
		return false;
	}
	
	else if(document.getElementById("presid_officer").value=="")
	{
		alert("Enter the Presiding Officer Name");
		return false;
	}
	else if(document.getElementById("presid_desig").value=="")
	{
		alert("Enter the Presiding Officer Designation");
		return false;
	}
	else if(document.getElementById("applieddate").value=="")
	{
		alert("Enter the Application Date");
		return false;
	}
	else if(document.getElementById("sancprocno").value=="")
	{
		alert("Enter the Sanction Proceeding No.");
		return false;
	}
	else if(document.getElementById("slsprocdate").value=="")
	{
		alert("Enter the Sanction Proceeding Date");
		return false;
	}
	else if(document.getElementById("encash_days").value=="")
	{
		alert("Enter the EL Encashment Days");
		return false;
	}
	else if(document.getElementById("uel_encash_days").value=="")
	{
		alert("Enter the UEL Encashment Days");
		return false;
	}
		
	else
		return true;
	
	
}



function Sum_MonthlyPay()
{
	var Basic=document.getElementById("monthbasic").value;
	var Da=document.getElementById("monthda").value;
	var Hra=document.getElementById("monthhra").value;
	var Cca=document.getElementById("monthcca").value;
	var Ndays=document.getElementById("totaldays").value;
	
		if(Basic!="" && Da!=""  && Hra!=""  && Cca!="" && Ndays!="")
		{
			Basic=parseInt(Basic);
			Da=parseInt(Da);
			Hra=parseInt(Hra);
			Cca=parseInt(Cca);
			Ndays=parseInt(Ndays);
			var Total=Basic+Da+Hra+Cca;
			
			document.getElementById("permonthtotal").value=Total;
			document.getElementById("totalamount").value=Total;
			Sum_ElPay();
		}

}
function Sum_ElPay()
{
	var Basic=document.getElementById("monthbasic").value;
	var Da=document.getElementById("monthda").value;
	var Hra=document.getElementById("monthhra").value;
	var Cca=document.getElementById("monthcca").value;
	var Ndays=document.getElementById("totaldays").value;
	
	var ElBasic=document.getElementById("encashbasic").value;
	var ElDa=document.getElementById("encashda").value;
	var ElHra=document.getElementById("encashhra").value;
	var ElCca=document.getElementById("encashcca").value;
	var ElNdays=document.getElementById("encashdays").value;
		if(Basic!="" && Da!=""  && Hra!=""  && Cca!="" && Ndays!="")
		{
			Basic=parseInt(Basic);
			Da=parseInt(Da);
			Hra=parseInt(Hra);
			Cca=parseInt(Cca);
			Ndays=parseInt(Ndays);
			
			//El Encash Calculation;
			ElNdays=parseInt(ElNdays);
			ElBasic=(Basic/Ndays)*ElNdays;
			ElDa=(Da/Ndays)*ElNdays;
			ElHra=(Hra/Ndays)*ElNdays;
			ElCca=(Cca/Ndays)*ElNdays;
			ElBasic=Math.round(ElBasic);
			ElDa=Math.round(ElDa);
			ElHra=Math.round(ElHra);
			ElCca=Math.round(ElCca);
			
			var ElTotal=parseInt(ElBasic)+parseInt(ElDa)+parseInt(ElHra)+parseInt(ElCca);
			
			document.getElementById("encashbasic").value=ElBasic;
			document.getElementById("encashda").value=ElDa;
			document.getElementById("encashhra").value=ElHra;
			document.getElementById("encashcca").value=ElCca;
			document.getElementById("encashdays").value=ElNdays;
			
			document.getElementById("encashtotal").value=ElTotal;
			document.getElementById("encashtotalamount").value=ElTotal;
			
			
			//UEL 
			var UElNdays=document.getElementById("uelencashdays").value;
			UElNdays=parseInt(UElNdays);
			var UElBasic=(Basic/Ndays)*UElNdays;
			var UElDa=(Da/Ndays)*UElNdays;
			var UElHra=(Hra/Ndays)*UElNdays;
			var UElCca=(Cca/Ndays)*UElNdays;
			UElBasic=Math.round(UElBasic);
			UElDa=Math.round(UElDa);
			UElHra=Math.round(UElHra);
			UElCca=Math.round(UElCca);
			
			var Total=parseInt(UElBasic)+parseInt(UElDa)+parseInt(UElHra)+parseInt(UElCca);
			
			document.getElementById("uelencashbasic").value=UElBasic;
			document.getElementById("uelencashda").value=UElDa;
			document.getElementById("uelencashhra").value=UElHra;
			document.getElementById("uelencashcca").value=UElCca;
			document.getElementById("uelencashdays").value=UElNdays;
			
			document.getElementById("uelencashtotal").value=Total;
			document.getElementById("uelencashtotalamount").value=Total;
		
			var ITax=(Total*10)/100;
			ITax=Math.round(ITax);
			
			var Ecess=(ITax*3)/100;
			Ecess=Math.round(Ecess);
			
			var FinalUEL=parseInt(Total)-parseInt(ITax)-parseInt(Ecess);
			document.getElementById("it_amt").value=ITax;
			document.getElementById("cess_value").value=Ecess;
			document.getElementById("uel_final_encash").value=FinalUEL;			
			
			document.getElementById("sls_sanc_amt").value=parseInt(FinalUEL)+parseInt(ElTotal);			
		}

}




     
	  
	  