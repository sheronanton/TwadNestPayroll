
 function isNumberKey(evt)
 {
    var charCode = (evt.which) ? evt.which : event.keyCode
    if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
           {                
               return true;
           }
 	else
 	{
 		alert("Enter Only Numbers");
           return false;
 	}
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



function Exit()
{
    window.close();
}

var winemp;
function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed)
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200);
		winemp.focus();
		return ;
	}
	 
	window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}


function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	met();
	closeWin();
	

}
var empn=0;
function met() 
{

    xmlhttp = getTransport();
    if (xmlhttp == null) 
    {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") 
    {
    } 
    else 
    {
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
                        
                        
                        callServer('memoid','null');
                        getmemoid_validate();
                        load_desig();
                        
            			
                   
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

   

}


function callServer(command,param)
{
	 
	var   url="";

	 if(command == "memoid")
	{

		  //alert("inside memoid");
		var txtEmployeeid = document.Punishmentchargememo.txtEmployeeid.value;
		url = "../../../../Punishment_Charge_memo_Serv?command=memoid&txtEmployeeid=" + txtEmployeeid;

		var reqnew = getTransport();
		reqnew.open("GET", url, true);
		reqnew.onreadystatechange = function()
		{
			if (reqnew.readyState == 4) 
			{

				if (reqnew.status == 200) 
				{

					var resval = reqnew.responseXML.getElementsByTagName("response")[0];
					var res = resval.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if (res == "Success") 
					{						
						var Dt = resval.getElementsByTagName("CHARGE_MEMO_ID")[0].firstChild.nodeValue;						
						document.Punishmentchargememo.CmdAdd.disabled = false;
					}
					else if (res == "failure")
					{
						alert("Pending Charge Memo Details are Not Available for this Employee");
						document.Punishmentchargememo.CmdAdd.disabled = true;
						document.Punishmentchargememo.txtEmployeeid.value="";
						document.Punishmentchargememo.emp_name.value="";
						document.Punishmentchargememo.desg_name.value="";
						document.Punishmentchargememo.txtEmployeeid.focus();

					}
				}
			}

		};
		reqnew.send(null);
	 }	

} 

function loadid(response)
{
	   var flag=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	   // alert(flag);
	     if(flag=='success')
	     {
	    	
	          var count=response.getElementsByTagName("count");
	        //  alert(count.length);
	          var itemcombo=document.getElementById("txtEmployeeid");
	          for(var i=0;i<count.length;i++)
	          {
	             var txtEmp=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
	           //  alert(txtEmp);
	             var opt =document.createElement("option"); 
	             var text=document.createTextNode(txtEmp);
	             opt.setAttribute("value",txtEmp);
	             opt.appendChild(text);
	             itemcombo.appendChild(opt);  
	             
	                         
	              		             
	          }
	     }
	     else
	     {}		
}



function getchargememono_validate()
{
	 
 //alert("hello surrender");
   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
  //alert("under method");
    chargememoid=document.getElementById("chargememoid").value;
    var txtEmployeeid=document.getElementById("txtEmployeeid").value;
//    var memodate=document.getElementById("memodate").value;
//    var chrgmemogist=document.getElementById("chrgmemogist").value;
//    var natureofchargememo=document.getElementById("natureofchargememo").value;s
    
    if(chargememoid=="")
    {
    }
    else
    {
    var urlhh="../../../../Punishment_Charge_memo_Serv?command=load_data_validate&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid;
 //alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
        	 // alert("in sc");
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                   // clear1();
                    alert("Sorry! Loading Failure");
                   
                }
                else if(flag=="success")
                {
                    
                    document.getElementById("memono").value=responsee.getElementsByTagName("CHARGE_MEMO_NO")[0].firstChild.nodeValue;
                    document.getElementById("memodate").value=responsee.getElementsByTagName("CHARGE_MEMO_DATE")[0].firstChild.nodeValue;
                    document.getElementById("chrgmemogist").value=responsee.getElementsByTagName("CHARGE_MEMO_GIST")[0].firstChild.nodeValue;
                    document.getElementById("authrtyname").value=responsee.getElementsByTagName("AUTHORITY_NAME")[0].firstChild.nodeValue;
                    document.getElementById("authdesign").value=responsee.getElementsByTagName("AUTHORITY_DESIG")[0].firstChild.nodeValue;
                    document.getElementById("statuscharge").value=responsee.getElementsByTagName("CHARGE_MEMO_STATUS")[0].firstChild.nodeValue;
                    document.getElementById("chargeremarks").value=responsee.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
                    var sel=responsee.getElementsByTagName("TYPE_OF_CHARGE")[0].firstChild.nodeValue;
                    //alert(document.Punishmentchargememo.natureofchargememo.length);
                    
                   for(var i=0;i< document.Punishmentchargememo.natureofchargememo.length;i++)
                   {
                	 
                	   if(document.Punishmentchargememo.natureofchargememo[i].value==sel)
                	   {
                		   
                		   document.Punishmentchargememo.natureofchargememo[i].checked=true;
                	   }
                   }
                   
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}


function validate_get()
{
	 
	
   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    chargememoid=document.getElementById("chargememoid").value;
    var txtEmployeeid=document.getElementById("txtEmployeeid").value;
    var final_order_id=document.getElementById("final_order_id").value;
    

    
    if(chargememoid==""&&(final_order_id==""))
    {
    }
    else
    {
    var urlhh="../../../../Punishment_Charge_memo_Serv?command=validate_get&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid+"&final_order_id="+final_order_id;
   //  alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
        	 // alert("in sc");
          
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                  
                    alert("Sorry! Loading Failure");
                   
                }
                else if(flag=="success")
                {
                    
                    document.getElementById("final_order_id").value=responsee.getElementsByTagName("FINAL_ORDER_ID")[0].firstChild.nodeValue;
                    
                    document.getElementById("finalorderdt").value=responsee.getElementsByTagName("FINAL_ORDER_DATE")[0].firstChild.nodeValue;                    
                    document.getElementById("issuingauthoname").value=responsee.getElementsByTagName("FINAL_AUTHORITY_NAME")[0].firstChild.nodeValue;
                    document.getElementById("issueauthodesing").value=responsee.getElementsByTagName("FINAL_AUTHORITY_DESIG")[0].firstChild.nodeValue;
                   
                    try
                    {
                     var sel=responsee.getElementsByTagName("IS_CENSURE")[0].firstChild.nodeValue;
                     if(sel=='Y')
                	 {
                		   document.Punishmentchargememo.Censure_chk.checked=true;
                	 }
                     var IS_FINED=responsee.getElementsByTagName("IS_FINED")[0].firstChild.nodeValue;
                     if(IS_FINED=='Y')
                     {
                    	 document.Punishmentchargememo.Recovery_chk.checked=true;
                    	 document.Punishmentchargememo.fineamt.value=responsee.getElementsByTagName("FINE_RECOVERY_AMT")[0].firstChild.nodeValue;
                     }	
                    
                     var IS_INCREMENT_STOP = responsee.getElementsByTagName("IS_INCREMENT_STOP")[0].firstChild.nodeValue;
                     if(IS_INCREMENT_STOP=='Y')
                     {
                    	 document.Punishmentchargememo.withholdinginc_chk.checked=true;
                    	 document.Punishmentchargememo.withholddt.value= responsee.getElementsByTagName("INCEREMENT_STOP_UPTO")[0].firstChild.nodeValue;
                     }
         			
                     var IS_SUSPENDED =responsee.getElementsByTagName("IS_SUSPENDED")[0].firstChild.nodeValue;
                     if(IS_SUSPENDED=='Y')
                     {
                    	 document.Punishmentchargememo.suspension_chk.checked=true;
                    	 document.Punishmentchargememo.suspensiondtfrom.value=responsee.getElementsByTagName("SUSPENDED_FROM")[0].firstChild.nodeValue;
                    	 document.Punishmentchargememo.susensiondtto.value=responsee.getElementsByTagName("SUSPENDED_UPTO")[0].firstChild.nodeValue;
                     }
         			
                     var IS_PROMOTION_STOP =responsee.getElementsByTagName("IS_PROMOTION_STOP")[0].firstChild.nodeValue;
                     if(IS_PROMOTION_STOP=='Y')
                     {
                    	 document.Punishmentchargememo.wtihholdpromo_chk.checked=true;
                    	 document.Punishmentchargememo.dateupto.value=responsee.getElementsByTagName("PROMOTION_STOP_UPTO")[0].firstChild.nodeValue;
                     }
         			
                     var IS_REDUCTION_IN_RANK =responsee.getElementsByTagName("IS_REDUCTION_IN_RANK")[0].firstChild.nodeValue;
                     if(IS_REDUCTION_IN_RANK=='Y')
                     {
                    	 document.Punishmentchargememo.reductionrank_chk.checked=true;
                    	 document.Punishmentchargememo.reducdesign.value =responsee.getElementsByTagName("REDUCED_RANK_DESIG_ID")[0].firstChild.nodeValue;
                    	 document.Punishmentchargememo.designation.value =responsee.getElementsByTagName("REDUCTION_EFFECT_FROM")[0].firstChild.nodeValue;
                     }
         			
                     document.Punishmentchargememo.lastremark.value =responsee.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
                     var PROCESS_FLOW_ID =responsee.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
         			
                     var IS_COMPLSRY_RETRMNT =responsee.getElementsByTagName("IS_COMPLSRY_RETRMNT")[0].firstChild.nodeValue;
                     if(IS_COMPLSRY_RETRMNT=='Y')
                     {
                    	 document.Punishmentchargememo.compuretmnt_chk.checked=true;
                    	 document.Punishmentchargememo.effectfrm.value=responsee.getElementsByTagName("RETIREMNT_EFFECT_FROM")[0].firstChild.nodeValue;
                     }
         			
                     var IS_DISSMISS_REMOVAL =responsee.getElementsByTagName("IS_DISSMISS_REMOVAL")[0].firstChild.nodeValue;
                     if(IS_DISSMISS_REMOVAL=='Y')
                     {
                    	 document.Punishmentchargememo.disorremoval_chk.checked=true;
                    	 document.Punishmentchargememo.disorrmvaldateeff.value=responsee.getElementsByTagName("DISMISS_REMVL_EFFECT_FROM")[0].firstChild.nodeValue;
                     }
                    //alert(document.Punishmentchargememo.natureofchargememo.length);
                    
                    
                    }
                    catch(jj)
                    {
                    	alert(jj);
                    }
                	     
                    
                   
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}



function load_desig()
{
	 
	// alert("hello surrender");
   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
   
    var txtEmployeeid=document.getElementById("txtEmployeeid").value;

    
    if(txtEmployeeid=="")
    {
    }
    else
    {
    var urlhh="../../../../Punishment_Charge_memo_Serv?command=load_desig&txtEmployeeid="+txtEmployeeid;
   //  alert("add url is"+urlhh);
    document.getElementById("reducdesign").length=1;
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
        	 // alert("in sc");
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                   // clear1();
                    alert("Sorry! Loading Failure");
                   
                }
                else if(flag=="success")
                {
                	
                	var len = responsee.getElementsByTagName("designation_id").length;
                	for ( var i = 0; i <len; i++) 
                	{
                		var des_id=responsee.getElementsByTagName("designation_id")[i].firstChild.nodeValue;
                		var des_name=responsee.getElementsByTagName("designation")[i].firstChild.nodeValue;
                		var reducdesign_id=document.getElementById("reducdesign");
                		
                		var option = document.createElement("OPTION");
                		option.text = des_name;
                		option.value =des_id;
                		try 
                		{
                			reducdesign_id.add(option);
                		} 
                		catch (errorObject) 
                		{
                			reducdesign_id.add(option, null);
                		}
                	}
                	
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}


function getmemoid_validate()
{

 //alert("get memo id validate");
var  xmlhttp =getTransport();
if (xmlhttp == null) {
    alert("Your borwser doesnot support AJAX");
    return;
}

var txtEmployeeid=document.getElementById("txtEmployeeid").value;


if(txtEmployeeid=="")
{
}
else
{
var urlhh="../../../../Punishment_Charge_memo_Serv?command=getmemoid_validate&txtEmployeeid="+txtEmployeeid;
//  alert("add url is"+urlhh);
document.getElementById("reducdesign").length=1;
xmlhttp.open("GET", urlhh, true);
xmlhttp.onreadystatechange = function()
{
    if(xmlhttp.readyState==4)
    {
      if(xmlhttp.status==200)
      {
    	 // alert("in sc");
           //stopwaiting(document.HRM_EmpSearch);
           var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
           
            var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
            if(flag=="failure")
            {
               // clear1();
                alert("Sorry! Loading Failure");
               
            }
            else if(flag=="success")
            {
            	
            	var len = responsee.getElementsByTagName("CHARGE_MEMO_ID").length;
            	document.getElementById("chargememoid").length=1;
            	for ( var i = 0; i <len; i++) 
            	{
            		var des_id=responsee.getElementsByTagName("CHARGE_MEMO_ID")[i].firstChild.nodeValue;
            		var des_name=responsee.getElementsByTagName("CHARGE_MEMO_NO")[i].firstChild.nodeValue;
            		var reducdesign_id=document.getElementById("chargememoid");
            		var disp=(des_id+'-'+des_name).toString();
            		var option = document.createElement("OPTION");
            		option.text = disp;
            		
            		option.value =des_id;
            		try 
            		{
            			reducdesign_id.add(option);
            		} 
            		catch (errorObject) 
            		{
            			reducdesign_id.add(option, null);
            		}
            	}
            	
            	var len = responsee.getElementsByTagName("FINAL_ORDER_ID").length;
            	document.getElementById("final_order_id").length=1;
            	for ( var i = 0; i <len; i++) 
            	{
            		var des_id=responsee.getElementsByTagName("FINAL_ORDER_ID")[i].firstChild.nodeValue;
            		
            		var reducdesign_id=document.getElementById("final_order_id");
            		var disp=des_id;
            		var option = document.createElement("OPTION");
            		option.text = disp;
            		
            		option.value =disp;
            		try 
            		{
            			reducdesign_id.add(option);
            		} 
            		catch (errorObject) 
            		{
            			reducdesign_id.add(option, null);
            		}
            	}
            	
            }
      }
    }
   
};
xmlhttp.send(null);
}

}



function checkNull()
{
		
		
			if(document.Punishmentchargememo.txtEmployeeid.value=="")
			{
				alert("Enter Employee ID");
				return false;
			}    
			if(document.Punishmentchargememo.chargememoid.selectedIndex==0)
			{
				alert("Select Charge Memo ID");
				$('#tabs').tabs({ selected: 0 }); 
				document.Punishmentchargememo.chargememoid.focus();
				return false;
			} 
			
			if(document.Punishmentchargememo.final_order_id.selectedIndex==0)
			{
				alert("Enter Final Order ID");
				$('#tabs').tabs({ selected: 1 }); 
				document.Punishmentchargememo.final_order_id.focus();
				return false;
			} 
			
			if(document.Punishmentchargememo.finalorderdt.value=="")
			{
				alert("Enter Final Order Date");
				$('#tabs').tabs({ selected: 1 }); 
				document.Punishmentchargememo.finalorderdt.focus();
				return false;
			} 
			
			if(document.Punishmentchargememo.issuingauthoname.value=="")
			{
				alert("Enter Issuing Authority Name");
				$('#tabs').tabs({ selected: 1 }); 
				document.Punishmentchargememo.issuingauthoname.focus();
				return false;
			} 
			if(document.Punishmentchargememo.issueauthodesing.value=="")
			{
				alert("Enter Issuing Authority Designation");
				$('#tabs').tabs({ selected: 1 }); 
				document.Punishmentchargememo.issueauthodesing.focus();
				return false;
			} 
			
			
			    if((document.getElementById("Censure_chk").checked==false)&&
			     (document.getElementById("Recovery_chk").checked==false)&&
			    (document.getElementById("withholdinginc_chk").checked==false)&&
			    (document.getElementById("suspension_chk").checked==false)&&
			    (document.getElementById("wtihholdpromo_chk").checked==false)&&
			    (document.getElementById("reductionrank_chk").checked==false)&&
			    (document.getElementById("compuretmnt_chk").checked==false) &&
			    (document.getElementById("disorremoval_chk").checked==false))
			    
					
			       {
				       alert("Select at Least one Punishment Detail");
				       return false;
			       }
			
			    if(document.getElementById("Recovery_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.fineamt.value=="")
					{
						alert("Enter Fine Amount");
						
						return false;
					} 
				   
			    }
			    if(document.getElementById("withholdinginc_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.withholddt.value=="")
					{
						alert("Enter Date Effective From");
						
						return false;
					} 
				   
			    }
			    if(document.getElementById("suspension_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.suspensiondtfrom.value=="")
					{
						alert("Enter Suspension From Date");
						
						return false;
					} 
				   
					if(document.Punishmentchargememo.susensiondtto.value=="")
					{
						alert("Enter Suspension To Date ");
						
						return false;
					} 
			    }
			    if(document.getElementById("wtihholdpromo_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.dateupto.value=="")
					{
						alert("Enter Date Upto");
						
						return false;
					} 
				   
			    }
			    if(document.getElementById("reductionrank_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.reducdesign.value==0)
					{
						alert("Enter Reduced Designation");
						
						return false;
					}
					if(document.Punishmentchargememo.designation.value=="")
					{
						alert("Enter Effective From");
						
						return false;
					} 
				   
			    }
			    
			    if(document.getElementById("compuretmnt_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.effectfrm.value=="")
					{
						alert("Enter Effective from Date");
						
						return false;
					} 
				   
			    }
			    if(document.getElementById("disorremoval_chk").checked==true) 
			    {
			     
					if(document.Punishmentchargememo.disorrmvaldateeff.value=="")
					{
						alert("Enter Effective from Date");
						
						return false;
					} 
				   
			    }
			
			
			    
		return true;		
					
}	


function clearAll()
{
	document.Punishmentchargememo.txtEmployeeid.value="";
	document.Punishmentchargememo.emp_name.value="";
	document.Punishmentchargememo.desg_name.value="";
	

	document.getElementById("chargememoid").options[0].selected='---Select Charge memo ID---';
	document.getElementById("chargememoid").length=1;
	document.Punishmentchargememo.memono.value="";
	document.Punishmentchargememo.memodate.value="";
	document.Punishmentchargememo.chrgmemogist.value="";
	
	document.getElementById("natureofchargememo_9a").checked = false;
	document.getElementById("natureofchargememo_9b").checked = false;
    
	document.Punishmentchargememo.authrtyname.value="";
	document.Punishmentchargememo.authdesign.value="";
	document.getElementById("statuscharge").options[0].selected='---Select Status---';
	document.getElementById("statuscharge").length=1;
	document.Punishmentchargememo.chargeremarks.value="";
	

	document.getElementById("final_order_id").options[0].selected='---Select Final Order Id---';
	document.getElementById("final_order_id").length=1;
	document.Punishmentchargememo.finalorderdt.value="";
	document.Punishmentchargememo.issuingauthoname.value="";
	document.Punishmentchargememo.issueauthodesing.value="";
	
	document.getElementById("Censure_chk").checked==false;
	document.getElementById("Recovery_chk").checked==false;
	document.getElementById("withholdinginc_chk").checked==false;
	document.getElementById("suspension_chk").checked==false;
	document.getElementById("wtihholdpromo_chk").checked==false;
	document.getElementById("reductionrank_chk").checked==false;
	document.getElementById("compuretmnt_chk").checked==false;
	document.getElementById("disorremoval_chk").checked==false;
	
    window.location.reload(true);
	
	
}
	 



function submit_data_Validate()
{
	
	
	var flag = checkNull();
	if (flag)
	{
		
	 try
	 {
	// alert("hello surrender");
	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var chargememoid=document.getElementById("chargememoid").value;
	var finalorderdt=document.getElementById("finalorderdt").value;
	var issuingauthoname=document.getElementById("issuingauthoname").value;
	var issueauthodesing=document.getElementById("issueauthodesing").value;
		
	var Censure_val="";
	if(document.getElementById("Censure_chk").checked==true)
	{
		Censure_val="Y";
	}
	else
	{
		Censure_val="N";
	}
		
	var Recovery_val="";
	var Recovery_val_amt="";
	if(document.getElementById("Recovery_chk").checked==true)
	{
		Recovery_val_amt=document.getElementById("fineamt").value;
		Recovery_val="Y";
		
	}	
	else
	{
		Recovery_val="N";
	}
	
	var withholdinginc_val="";
	var withholdinginc_val_dt="";
	if(document.getElementById("withholdinginc_chk").checked==true)
	{
		withholdinginc_val_dt=document.getElementById("withholddt").value;
		withholdinginc_val="Y";
	}
	else
	{
		withholdinginc_val="N";
	}
	
	var suspension_val_fr_dt="";
	var suspension_val_to_dt="";
	var suspension_chk_val="N";
	if(document.getElementById("suspension_chk").checked==true)
	{
		suspension_val_fr_dt=document.getElementById("suspensiondtfrom").value;
		suspension_val_to_dt=document.getElementById("susensiondtto").value;
		suspension_chk_val="Y";
	}
	
	var wtihholdpromo_val="N";
	var wtihholdpromo_val_upto="";
	if(document.getElementById("wtihholdpromo_chk").checked==true)
	{
		wtihholdpromo_val_upto=document.getElementById("dateupto").value;
		wtihholdpromo_val="Y";
	}	
	
	var reductionrank_rank_vl="";
	var reductionrank_rank_eff_fr="";
	var reductionrank_rank_val="N";
	if(document.getElementById("reductionrank_chk").checked==true)
	{
		reductionrank_rank_vl=document.getElementById("reducdesign").value;
		reductionrank_rank_eff_fr=document.getElementById("designation").value;
		reductionrank_rank_val="Y";
	}
	
	var compuretmnt_val="N";
	var compuretmnt_val_from="";
	if(document.getElementById("compuretmnt_chk").checked==true)
	{
		compuretmnt_val_from=document.getElementById("effectfrm").value;
		compuretmnt_val="Y";
	}
	
	var disorremoval_val="N";
	var disorremoval_val_eff="";
	if(document.getElementById("disorremoval_chk").checked==true)
	{
		disorremoval_val_eff=document.getElementById("disorrmvaldateeff").value;
		disorremoval_val="Y";
	}
	
	var lastremark=document.getElementById("lastremark").value;
	var final_order_id=document.getElementById("final_order_id").value;
	
	
   var  xmlhttp =getTransport();
    if (xmlhttp == null) 
    {
        alert("Your borwser doesnot support AJAX");
        return;
    }
   
    
    if(txtEmployeeid==""&& final_order_id=="")
    {
    }
    else
    {
    var urlhh="../../../../Punishment_Charge_memo_Serv?command=submit_data_validate&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid+"&finalorderdt="+finalorderdt+"&Censure_val="+Censure_val+
    "&Recovery_val="+Recovery_val+"&Recovery_val_amt="+Recovery_val_amt+"&withholdinginc_val="+withholdinginc_val+"&withholdinginc_val_dt="+withholdinginc_val_dt+"&suspension_val_fr_dt="+suspension_val_fr_dt+
    "&suspension_val_to_dt="+suspension_val_to_dt+"&suspension_chk_val="+suspension_chk_val+"&wtihholdpromo_val="+wtihholdpromo_val+"&wtihholdpromo_val="+wtihholdpromo_val
    +"&wtihholdpromo_val_upto="+wtihholdpromo_val_upto+"&reductionrank_rank_val="+reductionrank_rank_val+"&reductionrank_rank_vl="+reductionrank_rank_vl+"&reductionrank_rank_eff_fr="+reductionrank_rank_eff_fr+
    "&compuretmnt_val="+compuretmnt_val+"&compuretmnt_val_from="+compuretmnt_val_from+"&disorremoval_val="+disorremoval_val+
    "&disorremoval_val_eff="+disorremoval_val_eff+"&lastremark="+lastremark+"&issuingauthoname="+issuingauthoname+"&issueauthodesing="+issueauthodesing+"&final_order_id="+final_order_id;
   // alert("add url is"+urlhh);
    //document.getElementById("reducdesign").length=1;
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
        	if(xmlhttp.status==200)
        	{
        		// alert("in sc");
        		//stopwaiting(document.HRM_EmpSearch);
        		var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];

        		var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
        		if(flag=="failure")
        		{
        			// clear1();
        			alert("Sorry! Insert Failure");

        		}
        		else if(flag=="success")
        		{

        			alert(" Record Validated Successfully");
        			window.location.reload(true);


        		}
        	}
        }

    };
    xmlhttp.send(null);
    }
	 }
	 catch(f)
	 {
		 alert(f);
	 }
	} 
}


function call(command) 
{
	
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
		
		if (command == "empdetails") 
		{

			var empid=document.getElementById("txtEmployeeid").value;
		
			url11 = "../../../../DP_Charge_Memo?command=empdetails&empid="+empid;
		alert(url11);
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		
		if (command == "Add") 
		{

			var finalorderid=document.getElementById("finalorderid").value;
			var finalorderdt=document.getElementById("finalorderdt").value;
			var issuingauthoname=document.getElementById("issuingauthoname").value;
			var issueauthodesing=document.getElementById("issueauthodesing").value;
			var censure=document.getElementById("censure").value;
			var recvryfine=document.getElementById("recvryfine").value;
			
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
		//alert(url11);
			xmlhttpp.open("POST", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		
		
}
function getcharg()
{
	 var chargememoid=document.getElementById("chargememoid").value;
	 
    
	 var url="../../../../Punishment_Charge_memo_Serv.java?command=getchargeno&chargememoid="+chargememoid;
	  var req=getTransport();
      req.open("GET",url,true); 
      //alert("valate");
      req.onreadystatechange=function()
      {
         processResponse(req);
      };   
      req.send(null);
	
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


function updateResponse(response)
{
	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getchargeno")
    {

		//var CHARGE_MEMO_ID=response.getElementsByTagName("CHARGE_MEMO_ID")[0].firstChild.nodeValue;
		var CHARGE_MEMO_NO=response.getElementsByTagName("CHARGE_MEMO_NO")[0].firstChild.nodeValue;
		var CHARGE_MEMO_GIST=response.getElementsByTagName("CHARGE_MEMO_GIST")[0].firstChild.nodeValue;
		var CHARGE_MEMO_DATE=response.getElementsByTagName("CHARGE_MEMO_DATE")[0].firstChild.nodeValue;
	    var CHARGE_MEMO_STATUS=response.getElementsByTagName("CHARGE_MEMO_STATUS")[0].firstChild.nodeValue;	
		
	    document.getElementById("memono").value=CHARGE_MEMO_NO;
	    document.getElementById("memodate").value=CHARGE_MEMO_DATE;
	    document.getElementById("chrgmemogist").value=CHARGE_MEMO_GIST;
	    document.getElementById("natureofchargememo").value=CHARGE_MEMO_STATUS;
		document.getElementById("noofdaysavailed").value=AVAILED_SOFAR;
		
	}


	
}



function checkcurdt(t)
{
  
    if(t.value.length==0)
        return false;
    if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
    {
      
       
        // var c=t.value.replace(/-/g,'/');
         var c=t.value;
        try{
        var f=DateFormat(t,c,event,true,'3');
        }catch(e){
        //exception  start
        
         t.value=c;
            var sc=t.value.split('/');
            var currenDay =sc[0];
            var currentMonth=sc[1];
            var currentYear=sc[2];
     
            //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
            if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                        alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
                                t.value="";
                                t.focus();
                                return false;
                        }
                    }
                    
            }
            
            t.value=c;
             if(err!=0)
                {
                    t.value="";
                    return false;
                }
            return true;
        
        
        //exception end
        
        }
        if( f==true)
        {
            //alert(f);
            //t.value=c.replace(/\//g,'-');
            t.value=c;
            var sc=t.value.split('/');
            var currenDay =sc[0];
            var currentMonth=sc[1];
            var currentYear=sc[2];
            //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
         
            if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                         alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                                t.value="";
                                t.focus();
                                return false;
                        }
                    }
                    
            }
            
            t.value=c;
           
            return true;
            
        }
        else
        {
                if(err!=0)
                {
                    t.value="";
                    return false;
                }
        }
            
    }
    else
    {
            alert('Date format  should be (dd-mm-yyyy)');
            t.value="";
            //t.focus();
            return false;
    }
    return true;
    
}



function noEnter(e)
{
   
   isIE=document.all? 1:0
       
   keyEntry = !isIE? e.which:event.keyCode;
                  
   if(keyEntry=='38')
   {
     return false;
   }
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
	  	

	  function positionInfo(object) {

	    var p_elm = object;

	    this.getElementLeft = getElementLeft;
	    function getElementLeft() {
	      var x = 0;
	      var elm;
	      if(typeof(p_elm) == "object"){
	        elm = p_elm;
	      } else {
	        elm = document.getElementById(p_elm);
	      }
	      while (elm != null) {
	        x+= elm.offsetLeft;
	        elm = elm.offsetParent;
	      }
	      return parseInt(x);
	    }

	    this.getElementWidth = getElementWidth;
	    function getElementWidth(){
	      var elm;
	      if(typeof(p_elm) == "object"){
	        elm = p_elm;
	      } else {
	        elm = document.getElementById(p_elm);
	      }
	      return parseInt(elm.offsetWidth);
	    }

	    this.getElementRight = getElementRight;
	    function getElementRight(){
	      return getElementLeft(p_elm) + getElementWidth(p_elm);
	    }

	    this.getElementTop = getElementTop;
	    function getElementTop() {
	      var y = 0;
	      var elm;
	      if(typeof(p_elm) == "object"){
	        elm = p_elm;
	      } else {
	        elm = document.getElementById(p_elm);
	      }
	      while (elm != null) {
	        y+= elm.offsetTop;
	        elm = elm.offsetParent;
	      }
	      return parseInt(y);
	    }

	    this.getElementHeight = getElementHeight;
	    function getElementHeight(){
	      var elm;
	      if(typeof(p_elm) == "object"){
	        elm = p_elm;
	      } else {
	        elm = document.getElementById(p_elm);
	      }
	      return parseInt(elm.offsetHeight);
	    }

	    this.getElementBottom = getElementBottom;
	    function getElementBottom(){
	      return getElementTop(p_elm) + getElementHeight(p_elm);
	    }
	  }

	  function CalendarControl() {

	    var calendarId = 'CalendarControl';
	    var currentYear = 0;
	    var currentMonth = 0;
	    var currentDay = 0;

	    var selectedYear = 0;
	    var selectedMonth = 0;
	    var selectedDay = 0;

	    var months = ['January','February','March','April','May','June','July','August','September','October','November','December'];
	    var dateField = null;

	    function getProperty(p_property){
	      var p_elm = calendarId;
	      var elm = null;

	      if(typeof(p_elm) == "object"){
	        elm = p_elm;
	      } else {
	        elm = document.getElementById(p_elm);
	      }
	      if (elm != null){
	        if(elm.style){
	          elm = elm.style;
	          if(elm[p_property]){
	            return elm[p_property];
	          } else {
	            return null;
	          }
	        } else {
	          return null;
	        }
	      }
	    }

	    function setElementProperty(p_property, p_value, p_elmId){
	      var p_elm = p_elmId;
	      var elm = null;

	      if(typeof(p_elm) == "object"){
	        elm = p_elm;
	      } else {
	        elm = document.getElementById(p_elm);
	      }
	      if((elm != null) && (elm.style != null)){
	        elm = elm.style;
	        elm[ p_property ] = p_value;
	      }
	    }

	    function setProperty(p_property, p_value) {
	      setElementProperty(p_property, p_value, calendarId);
	    }

	    function getDaysInMonth(year, month) {
	      return [31,((!(year % 4 ) && ( (year % 100 ) || !( year % 400 ) ))?29:28),31,30,31,30,31,31,30,31,30,31][month-1];
	    }

	    function getDayOfWeek(year, month, day) {
	      var date = new Date(year,month-1,day)
	      return date.getDay();
	    }

	    this.clearDate = clearDate;
	    function clearDate() {
	      dateField.value = '';
	      hide();
	    }

	    this.setDate = setDate;
	    function setDate(year, month, day) {
	      if (dateField) {
	        if (month < 10) {month = "0" + month;}
	        if (day < 10) {day = "0" + day;}

	        //var dateString = month+"-"+day+"-"+year;
	        var dateString =day+"/"+ month+"/"+year;
	        dateField.value = dateString;
	        //dateField.blur();
	        hide();
	      }
	      return;
	    }

	    this.changeMonth = changeMonth;
	    function changeMonth(change) 
	    {
	      
	      if(change == -1)
	      {
	          if(currentYear == 1970  )
	          {
	               if(currentMonth == 1 )
	              {
	              
	                      change=0;
	              }
	          }
	      }
	    
	      currentMonth += change;
	      currentDay = 0;
	      if(currentMonth > 12) {
	        currentMonth = 1;
	        currentYear++;
	      } else if(currentMonth < 1) {
	        currentMonth = 12;
	        currentYear--;
	      }

	      calendar = document.getElementById(calendarId);
	      calendar.innerHTML = calendarDrawTable();
	    }

	    this.changeYear = changeYear;
	    function changeYear(change) 
	    {
	      
	        if(change == -1)
	      {
	          
	          if(currentYear == 1970  )
	          {
	                     change=0;
	          }
	         
	           
	      }
	   
	          currentYear += change;
	          if(currentYear == getCurrentYear()  )
	          {
	              if(currentMonth > getCurrentMonth())
	                  currentMonth=getCurrentMonth();
	          }
	          currentDay = 0;
	          calendar = document.getElementById(calendarId);
	          calendar.innerHTML = calendarDrawTable();
	      
	    }

	    function getCurrentYear() {
	      var year = new Date().getYear();
	      if(year < 1900) year += 1900;
	      return year;
	    }

	    function getCurrentMonth() {
	      return new Date().getMonth() + 1;
	    } 

	    function getCurrentDay() {
	      return new Date().getDate();
	    }

	    function calendarDrawTable() {

	      var dayOfMonth = 1;
	      var validDay = 0;
	      var startDayOfWeek = getDayOfWeek(currentYear, currentMonth, dayOfMonth);
	      var daysInMonth = getDaysInMonth(currentYear, currentMonth);
	      var css_class = null; //CSS class for each day

	      var table = "<table cellspacing='0' cellpadding='0' border='0'>";
	      table = table + "<tr class='header'>";
	      table = table + "  <td colspan='2' class='previous'><a href='javascript:changeCalendarControlMonth(-1);'>&lt;</a> <a href='javascript:changeCalendarControlYear(-1);'>&laquo;</a></td>";
	      table = table + "  <td colspan='3' class='title'>" + months[currentMonth-1] + "<br>" + currentYear + "</td>";
	      table = table + "  <td colspan='2' class='next'><a href='javascript:changeCalendarControlYear(1);'>&raquo;</a> <a href='javascript:changeCalendarControlMonth(1);'>&gt;</a></td>";
	      table = table + "</tr>";
	      table = table + "<tr><th>S</th><th>M</th><th>T</th><th>W</th><th>T</th><th>F</th><th>S</th></tr>";

	      for(var week=0; week < 6; week++) {
	        table = table + "<tr>";
	        for(var dayOfWeek=0; dayOfWeek < 7; dayOfWeek++) {
	          if(week == 0 && startDayOfWeek == dayOfWeek) {
	            validDay = 1;
	          } else if (validDay == 1 && dayOfMonth > daysInMonth) {
	            validDay = 0;
	          }

	          if(validDay) {
	            if (dayOfMonth == selectedDay && currentYear == selectedYear && currentMonth == selectedMonth) {
	              css_class = 'current';
	            } else if (dayOfWeek == 0 || dayOfWeek == 6) {
	              css_class = 'weekend';
	            } else {
	              css_class = 'weekday';
	            }
	         table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
	        
	         
	            //table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
	            dayOfMonth++;
	          } else {
	            table = table + "<td class='empty'>&nbsp;</td>";
	          }
	        }
	        table = table + "</tr>";
	      }

	      table = table + "<tr class='header'><th colspan='7' style='padding: 3px;'><a href='javascript:clearCalendarControl();'>Clear</a> | <a href='javascript:hideCalendarControl();'>Close</a></td></tr>";
	      table = table + "</table>";

	      return table;
	    }

	    this.show = show;
	    function show(field) {
	      can_hide = 0;
	   
	      // If the calendar is visible and associated with
	      // this field do not do anything.
	      if (dateField == field) {
	        return;
	      } else {
	        dateField = field;
	      }
	       if(dateField) {
	        try {
	          var dateString = new String(dateField.value);
	          var dateParts = dateString.split("/");
	          
	          selectedDay = parseInt(dateParts[0],10);
	          selectedMonth = parseInt(dateParts[1],10);
	          selectedYear = parseInt(dateParts[2],10);
	        } catch(e) {}
	      

	      }

	      if (!(selectedYear && selectedMonth && selectedDay)) {
	        selectedMonth = getCurrentMonth();
	        selectedDay = getCurrentDay();
	        selectedYear = getCurrentYear();
	      }

	      currentMonth = selectedMonth;
	      currentDay = selectedDay;
	      currentYear = selectedYear;

	      if(document.getElementById){

	        calendar = document.getElementById(calendarId);
	        calendar.innerHTML = calendarDrawTable(currentYear, currentMonth);

	        setProperty('display', 'block');


	        var fieldPos = new positionInfo(dateField);
	        var calendarPos = new positionInfo(calendarId);

	        var x = fieldPos.getElementLeft();
	        var y = fieldPos.getElementBottom();

	        setProperty('left', x + "px");
	        setProperty('top', y + "px");
	       
	        if (document.all) {
	          if(navigator.userAgent.indexOf('Opera')==-1)
	          setElementProperty('display', 'block', 'CalendarControlIFrame');
	          
	          setElementProperty('left', x + "px", 'CalendarControlIFrame');
	          setElementProperty('top', y + "px", 'CalendarControlIFrame');
	          setElementProperty('width', calendarPos.getElementWidth() + "px", 'CalendarControlIFrame');
	          setElementProperty('height', calendarPos.getElementHeight() + "px", 'CalendarControlIFrame');
	        }
	        
	  /**/
	      }
	     
	    }

	    this.hide = hide;
	    function hide() {
	      if(dateField) {
	        setProperty('display', 'none');
	        setElementProperty('display', 'none', 'CalendarControlIFrame');
	        dateField = null;
	      }
	    }

	    this.visible = visible;
	    function visible() {
	      return dateField
	    }

	    this.can_hide = can_hide;
	    var can_hide = 0;
	  }

	  var calendarControl = new CalendarControl();

	  function showCalendarControl(textField) {
	    // textField.onblur = hideCalendarControl;
	    calendarControl.show(textField);
	  }

	  function clearCalendarControl() {
	    calendarControl.clearDate();
	  }

	  function hideCalendarControl() {
	    if (calendarControl.visible()) {
	      calendarControl.hide();
	    }
	  }

	  function setCalendarControlDate(year, month, day) {
	    calendarControl.setDate(year, month, day);
	  }

	  function changeCalendarControlYear(change) {
	    calendarControl.changeYear(change);
	  }

	  function changeCalendarControlMonth(change) {
	    calendarControl.changeMonth(change);
	  }

	  document.write("<iframe id='CalendarControlIFrame' src='javascript:false;' frameBorder='0' scrolling='no'></iframe>");
	  document.write("<div id='CalendarControl' ></div>");

	  

