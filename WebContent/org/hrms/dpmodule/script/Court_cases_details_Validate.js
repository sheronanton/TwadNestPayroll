function numbersonly1(e, t) 
 {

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
                        //getmemoid();                 
                        //getfinalid_update();
                        //getcourtcaseid();
                              			
                   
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
					url = "../../../../Court_cases_details_Serv?command=memoid&txtEmployeeid=" + txtEmployeeid;
			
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
									document.Punishmentchargememo.CmdValidate.disabled = false;
								}
								else if (res == "failure")
								{
									alert("Pending Charge Memo Details are Not Available for this Employee");
									document.Punishmentchargememo.CmdValidate.disabled = true;
									document.Punishmentchargememo.txtEmployeeid.value="";
									document.Punishmentchargememo.emp_name.value="";
									document.Punishmentchargememo.desg_name.value="";
									document.Punishmentchargememo.txtEmployeeid.focus();
			
								}
							}
						}
			
					};
					reqnew.send(null);
					


				
					var  xmlhttp1 =getTransport();
					if (xmlhttp1 == null) 
					{
					    alert("Your borwser doesnot support AJAX");
					    return;
					}

					var txtEmployeeid=document.getElementById("txtEmployeeid").value;


					if(txtEmployeeid=="")
					{
					}
					else
					{
						//alert("getmemoid inside");
					var urlhh="../../../../Court_cases_details_Serv?command=getmemoid&txtEmployeeid="+txtEmployeeid;
	  //alert("add url is"+urlhh);

					xmlhttp1.open("GET", urlhh, true);
					xmlhttp1.onreadystatechange = function()
					{
					    if(xmlhttp1.readyState==4)
					    {
					      if(xmlhttp1.status==200)
					      {
					    //alert("in complete");
					          
					           var responsee=xmlhttp1.responseXML.getElementsByTagName("response")[0];
					           var cmd=responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			           //alert(cmd);      
					            var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					           // alert(flag);
					            if(flag=="failure")
					            {
					              
					                alert("Sorry! Loading Failure");
					               
					            }
					            else if(flag=="success")
					            {
					            	
					            	var len1 = responsee.getElementsByTagName("CHARGE_MEMO_ID").length;
					            	//alert(len1);
					            	document.getElementById("chargememoid").length=1;
					            	for ( var i = 0; i <len1; i++) 
					            	{
					            		var cmemo_id=responsee.getElementsByTagName("CHARGE_MEMO_ID")[i].firstChild.nodeValue;
					            //alert(cmemo_id);
					            		var cmemo_name=responsee.getElementsByTagName("CHARGE_MEMO_NO")[i].firstChild.nodeValue;
					            		
					            		var chargememo_id=document.getElementById("chargememoid");
					            		var dispc=(cmemo_id+'-'+cmemo_name).toString();
					           // alert(dispc);
					            		var option = document.createElement("OPTION");
					            		option.text = dispc;					            		
					            		option.value =cmemo_id;
					            		try 
					            		{
					            			chargememo_id.add(option);
					            		} 
					            		catch (errorObject) 
					            		{
					            			chargememo_id.add(option, null);
					            		}
					            	}
					            	           	
					            }
					      }
					    }
					   
					};
					xmlhttp1.send(null);
					}

					


					var  xmlhttp2 =getTransport();
					if (xmlhttp2 == null) {
					    alert("Your borwser doesnot support AJAX");
					    return;
					}

					var txtEmployeeid=document.getElementById("txtEmployeeid").value;


					if(txtEmployeeid=="")
					{
					}
					else
					{
						
					//alert("hello final id combo for update");
					var urlf="../../../../Court_cases_details_Serv?command=getfinalid_update&txtEmployeeid="+txtEmployeeid;
				//alert("add url is"+urlf);
					
					xmlhttp2.open("GET", urlf, true);
					xmlhttp2.onreadystatechange = function()
					{
					    if(xmlhttp2.readyState==4)
					    {
					      if(xmlhttp2.status==200)
					      {
					   
					        //alert("aftercompplet");
					           var responseef=xmlhttp2.responseXML.getElementsByTagName("response")[0];
					           var cmd=responseef.getElementsByTagName("command")[0].firstChild.nodeValue;
					    //alert(cmd);
					           
					            var flag=responseef.getElementsByTagName("flag")[0].firstChild.nodeValue;
					    //alert(flag);
					            if(flag=="failure")
					            {
					              
					                alert("Sorry! Loading Failure");
					               
					            }
					            else if(flag=="success")
					            {
					            	var lenf = responseef.getElementsByTagName("FINAL_ORDER_ID").length;
					           alert(lenf);
					            	document.getElementById("final_order_id").length=1;
					            	for ( var i = 0; i <lenf; i++) 
					            	{
					            		var fin_id=responseef.getElementsByTagName("FINAL_ORDER_ID")[i].firstChild.nodeValue;
					          alert(fin_id);		
					            		var finalorderid=document.getElementById("final_order_id");
					            		var displ=fin_id;
					            		var option = document.createElement("OPTION");
					            		option.text = displ;            		
					            		option.value =displ;
					            		try 
					            		{
					            			finalorderid.add(option);
					            		} 
					            		catch (errorObject) 
					            		{
					            			finalorderid.add(option, null);
					            		}
					            	}
					            	
					            }
					      }
					    }
					   
					};
					xmlhttp2.send(null);
					}


					// alert("hello surrender");
					var  xmlhttp3 =getTransport();
					if (xmlhttp3 == null) {
					    alert("Your borwser doesnot support AJAX");
					    return;
					}

					var txtEmployeeid=document.getElementById("txtEmployeeid").value;


					if(txtEmployeeid=="")
					{
					}
					else
					{
					var urlhc="../../../../Court_cases_details_Serv?command=getcourtcaseid&txtEmployeeid="+txtEmployeeid;

					xmlhttp3.open("GET", urlhc, true);
					xmlhttp3.onreadystatechange = function()
					{
					    if(xmlhttp3.readyState==4)
					    {
					      if(xmlhttp3.status==200)
					      {
					    	 
					           var responseec=xmlhttp3.responseXML.getElementsByTagName("response")[0];
					           var cmand=responseec.getElementsByTagName("command")[0].firstChild.nodeValue;
					           
					            var flag=responseec.getElementsByTagName("flag")[0].firstChild.nodeValue;
					            if(flag=="failure")
					            {
					            
					                alert("Sorry! Loading Failure");
					               
					            }
					            else if(flag=="success")
					            {
					            	var len = responseec.getElementsByTagName("COURT_CASE_ID").length;
					            	document.getElementById("final_order_id").length=1;
					            	for ( var i = 0; i <len; i++) 
					            	{
					            		var courtcase_id=responseec.getElementsByTagName("COURT_CASE_ID")[i].firstChild.nodeValue;
					            		
					            		var courtid=document.getElementById("court_case_id");
					            		var disp3=courtcase_id;
					            		var option = document.createElement("OPTION");
					            		option.text = disp3;            		
					            		option.value =disp3;
					            		try 
					            		{
					            			courtid.add(option);
					            		} 
					            		catch (errorObject) 
					            		{
					            			courtid.add(option, null);
					            		}
					            	}
					            	
					            }
					      }
					    }
					   
					};
					xmlhttp3.send(null);
					}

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



function getchargememono()
{
	 
	// alert("hello surrender");
   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
        chargememoid=document.getElementById("chargememoid").value;
    var txtEmployeeid=document.getElementById("txtEmployeeid").value;

    
    if(chargememoid=="")
    {
    }
    else
    {
    var urlhh="../../../../Court_cases_details_Serv?command=load_data&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid;
   //  alert("add url is"+urlhh);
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
                	  // alert('for');
                	   if(document.Punishmentchargememo.natureofchargememo[i].value==sel)
                	   {
                		   //alert("if");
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
    var urlhh="../../../../Court_cases_details_Serv?command=load_desig&txtEmployeeid="+txtEmployeeid;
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









function finalid_get_forcasedtls()
{
	 
	// alert("hello surrender");
   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    chargememoid=document.getElementById("chargememoid").value;
    var txtEmployeeid=document.getElementById("txtEmployeeid").value;
    var final_order_id=document.getElementById("final_order_id").value;
    

    if(chargememoid==""&&(final_order_id==""))
    {
    }
    else
    {
    var urlhh="../../../../Court_cases_details_Serv?command=getfinalforcase&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid+"&final_order_id="+final_order_id;
   //  alert("add url is"+urlhh);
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
                    
                    document.getElementById("final_order_id").value=responsee.getElementsByTagName("FINAL_ORDER_ID")[0].firstChild.nodeValue;                    
                    document.getElementById("finalorderdt").value=responsee.getElementsByTagName("FINAL_ORDER_DATE")[0].firstChild.nodeValue;                    
                    document.getElementById("issuingauthoname").value=responsee.getElementsByTagName("FINAL_AUTHORITY_NAME")[0].firstChild.nodeValue;
                    document.getElementById("issueauthodesing").value=responsee.getElementsByTagName("FINAL_AUTHORITY_DESIG")[0].firstChild.nodeValue;
                    document.getElementById("punishdetails").value=responsee.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
                    
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}


/*function checkNull()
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

	return true;
}*/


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
	document.Punishmentchargememo.punishdetails.value="";
	
	
	document.getElementById("court_case_id").options[0].selected='---Select Court Case Id---';
	document.getElementById("court_case_id").length=1;
	document.Punishmentchargememo.courtname.value="";
	document.Punishmentchargememo.courtlocation.value="";
	document.Punishmentchargememo.casefiledt.value="";
	document.Punishmentchargememo.caseno.value="";
	
	
	document.getElementById("Stay_order_issued").checked==false;
	document.Punishmentchargememo.staytdt.value="";
	document.Punishmentchargememo.stayorderdtls.value="";
	
	
	document.getElementById("Stay_vacated").checked==false;
	document.Punishmentchargememo.stayvacateddt.value="";
	document.Punishmentchargememo.reasonfrvacate.value="";
	
	document.Punishmentchargememo.lasthearingdt.value="";
	document.Punishmentchargememo.nexthearingdt.value="";
	document.Punishmentchargememo.lastremark.value="";
	document.Punishmentchargememo.casestatus.value="";

	
	
    window.location.reload(true);
	
	
}
 



function get_courtcaseid()
{
	 

   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    chargememoid=document.getElementById("chargememoid").value;
    var txtEmployeeid=document.getElementById("txtEmployeeid").value;
    var court_case_id=document.getElementById("court_case_id").value;
    

    
    if(chargememoid==""&&(court_case_id==""))
    {
    }
    else
    {
    var urlhh="../../../../Court_cases_details_Serv?command=get_courtcaseid&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid+"&court_case_id="+court_case_id;

    xmlhttp.open("GET", urlhh, true);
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
               
                    alert("Sorry! Loading Failure");
                   
                }
                else if(flag=="success")
                {
                    
                    document.getElementById("court_case_id").value=responsee.getElementsByTagName("COURT_CASE_ID")[0].firstChild.nodeValue;                    
                    document.getElementById("courtname").value=responsee.getElementsByTagName("COURT_NAME")[0].firstChild.nodeValue;                    
                    document.getElementById("courtlocation").value=responsee.getElementsByTagName("COURT_LOCATION")[0].firstChild.nodeValue;
                    document.getElementById("casefiledt").value=responsee.getElementsByTagName("CASE_FILED_ON")[0].firstChild.nodeValue;
                    
                    document.getElementById("caseno").value=responsee.getElementsByTagName("COURT_CASE_NO")[0].firstChild.nodeValue;
                    if(document.getElementById("caseno").value="null")
                    {
                    	document.getElementById("caseno").value="";
                    }
                    
                    
                    try
                    {
                     
                     var IS_STAY_ORDER_ISSUED=responsee.getElementsByTagName("IS_STAY_ORDER_ISSUED")[0].firstChild.nodeValue;
                     if(IS_STAY_ORDER_ISSUED=='Y')
                     {
                    	 document.Punishmentchargememo.Stay_order_issued.checked=true;
                    	 document.Punishmentchargememo.staytdt.value=responsee.getElementsByTagName("STAY_ORDER_DATE")[0].firstChild.nodeValue;
                    	 document.Punishmentchargememo.stayorderdtls.value=responsee.getElementsByTagName("STAY_ORDER_DETAIL")[0].firstChild.nodeValue;
                     }	
                    
                     var IS_STAY_VACATED = responsee.getElementsByTagName("IS_STAY_VACATED")[0].firstChild.nodeValue;
                     if(IS_STAY_VACATED=='Y')
                     {
                    	 document.Punishmentchargememo.Stay_vacated.checked=true;
                    	 document.Punishmentchargememo.stayvacateddt.value= responsee.getElementsByTagName("STAY_VACATED_DATE")[0].firstChild.nodeValue;
                    	 document.Punishmentchargememo.reasonfrvacate.value= responsee.getElementsByTagName("REASON_FOR_VACATE")[0].firstChild.nodeValue;
                     }
                     
                     document.getElementById("lasthearingdt").value=responsee.getElementsByTagName("LAST_HEARING_DATE")[0].firstChild.nodeValue;
                     if(document.getElementById("lasthearingdt").value="null")
                     {
                    	 document.getElementById("lasthearingdt").value="";
                     }
                     document.getElementById("nexthearingdt").value=responsee.getElementsByTagName("NEXT_HEARING_DATE")[0].firstChild.nodeValue;
                     if(document.getElementById("nexthearingdt").value="null")
                     {
                    	 document.getElementById("nexthearingdt").value="";
                     }
                     document.getElementById("casestatus").value=responsee.getElementsByTagName("CASE_STATUS")[0].firstChild.nodeValue;
                     if(document.getElementById("casestatus").value="null")
                     {
                    	 document.getElementById("casestatus").value="";
                     }
                   
                     document.Punishmentchargememo.lastremark.value =responsee.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
                     if(document.Punishmentchargememo.lastremark.value="null")
                     {
                    	 document.Punishmentchargememo.lastremark.value="";
                     }	
                     var PROCESS_FLOW_ID =responsee.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
         	
                    
                    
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
	
	if(document.Punishmentchargememo.final_order_id.value==0)
	{
		alert("Select Final Order ID");
		$('#tabs').tabs({ selected: 1 }); 
		document.Punishmentchargememo.final_order_id.focus();
		return false;
	} 
	/*if(document.Punishmentchargememo.courtname.value=="")
	{
		alert("Enter Court Name");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.courtname.focus();
		return false;
	} 
	if(document.Punishmentchargememo.courtlocation.value=="")
	{
		alert("Enter Court Location");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.courtlocation.focus();
		return false;
	} 
	if(document.Punishmentchargememo.casefiledt.value=="")
	{
		alert("Enter Case File Date");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.casefiledt.focus();
		return false;
	} 
	/*if(document.Punishmentchargememo.caseno.value=="")
	{
		alert("Enter Case No");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.caseno.focus();
		return false;
	}*/ 
	
	/*if((document.getElementById("Stay_order_issued").checked==false) && 
		(document.getElementById("Stay_vacated").checked==false))
	{		
	     {
		       alert("Select Stay order Details");
		       return false;
	     } 
	     
	}
	
	    if(document.getElementById("Stay_order_issued").checked==true) 
	    {
	     
			if(document.Punishmentchargememo.staytdt.value=="")
			{
				alert("Enter Stay Order Date");
				//document.Punishmentchargememo.staytdt.focus();
				return false;
			} 
		    if(document.Punishmentchargememo.stayorderdtls.value=="")
			{
				alert("Enter Stay Order Details");
				//document.Punishmentchargememo.stayorderdtls.focus();
				return false;
			}
	    }	
	
	 if(document.getElementById("Stay_vacated").checked==true)
	  {
		 
		  
			if(document.Punishmentchargememo.stayvacateddt.value=="")
			{
				alert("Enter Stay Vacated Date");
				//document.Punishmentchargememo.stayvacateddt.focus();
				return false;
			} 
			if(document.Punishmentchargememo.reasonfrvacate.value=="")
			{
				alert("Enter Reason for Vacate");
				//document.Punishmentchargememo.reasonfrvacate.focus();
				return false;
			}
	}
	
	if(document.Punishmentchargememo.lasthearingdt.value=="")
	{
		alert("Enter Last hearing Date");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.lasthearingdt.focus();
		return false;
	} 
	if(document.Punishmentchargememo.nexthearingdt.value=="")
	{
		alert("Enter Next hearing Date");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.nexthearingdt.focus();
		return false;
	} 
	if(document.Punishmentchargememo.lastremark.value=="")
	{
		alert("Enter Next hearing Date");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.nexthearingdt.focus();
		return false;
	} 
	if(document.Punishmentchargememo.nexthearingdt.value=="")
	{
		alert("Enter Next hearing Date");
		$('#tabs').tabs({ selected: 2 }); 
		document.Punishmentchargememo.nexthearingdt.focus();
		return false;
	}*/ 
	
	return true;
}

function checkselection()
{ 

	if(document.getElementById("Stay_order_issued").checked==false)
	{
		alert("Select Check Box");
		document.Punishmentchargememo.staytdt.value="";
		return false;
	}
	return true;
	
}

function checkselection2()
{ 

	if(document.getElementById("Stay_vacated").checked==false)
	{
		alert("Select Check Box");
		document.Punishmentchargememo.stayvacateddt.value="";
		return false;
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
	document.Punishmentchargememo.punishdetails.value="";
	
	
	document.getElementById("court_case_id").options[0].selected='---Select Court Case Id---';
	document.getElementById("court_case_id").length=1;
	document.Punishmentchargememo.courtname.value="";
	document.Punishmentchargememo.courtlocation.value="";
	document.Punishmentchargememo.casefiledt.value="";
	document.Punishmentchargememo.caseno.value="";
	
	
	document.getElementById("Stay_order_issued").checked==false;
	document.Punishmentchargememo.staytdt.value="";
	document.Punishmentchargememo.stayorderdtls.value="";
	
	
	document.getElementById("Stay_vacated").checked==false;
	document.Punishmentchargememo.stayvacateddt.value="";
	document.Punishmentchargememo.reasonfrvacate.value="";
	
	document.Punishmentchargememo.lasthearingdt.value="";
	document.Punishmentchargememo.nexthearingdt.value="";
	document.Punishmentchargememo.lastremark.value="";
	document.Punishmentchargememo.casestatus.value="";

	
	
    window.location.reload(true);
	
	
}

function submit_data_Validate()
{
	
	
	var flag = checkNull();
	if (flag)
	{
		
	 try
	 {
  //alert("hello submitdataupdate");
	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var chargememoid=document.getElementById("chargememoid").value;
	var final_order_id=document.getElementById("final_order_id").value;
	//var courtcaseid=document.getElementById("courtcaseid").value;
	var courtname=document.getElementById("courtname").value;
	var courtlocation=document.getElementById("courtlocation").value;
	var casefiledt=document.getElementById("casefiledt").value;
	var caseno=document.getElementById("caseno").value;
	
	var court_case_id=document.getElementById("court_case_id").value;
	
		
    var staytdt="";
    var stayorderdtls="";
	var Is_Stay_order_issued_val="";

	if(document.getElementById("Stay_order_issued").checked==true)
	{
		staytdt=document.getElementById("staytdt").value;
		stayorderdtls=document.getElementById("stayorderdtls").value;
		Is_Stay_order_issued_val="Y";
		
	}	
	else
	{
		Is_Stay_order_issued_val="N";
	}
	
	var Stay_vacated_val="";
	var stayvacateddt="";
	var reasonfrvacate="";
	if(document.getElementById("Stay_vacated").checked==true)
	{
		stayvacateddt=document.getElementById("stayvacateddt").value;
		reasonfrvacate=document.getElementById("reasonfrvacate").value;
		Stay_vacated_val="Y";
	}
	else
	{
		Stay_vacated_val="N";
	}
	
	
	
	var lasthearingdt=document.getElementById("lasthearingdt").value;
	var nexthearingdt=document.getElementById("nexthearingdt").value;
	var lastremark=document.getElementById("lastremark").value;
	var casestatus=document.getElementById("casestatus").value;
	
	
	
	
   var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
   
    
    if(txtEmployeeid=="")
    {
    }
    else
    {
    var urlhh="../../../../Court_cases_details_Serv?command=submit_data_Validate&txtEmployeeid="+txtEmployeeid+"&chargememoid="+chargememoid+
    "&final_order_id="+final_order_id+"&courtname="+courtname+"&courtlocation="+courtlocation+"&casefiledt="+casefiledt+"&caseno="+caseno+
    "&staytdt="+staytdt+"&stayorderdtls="+stayorderdtls+"&Is_Stay_order_issued_val="+Is_Stay_order_issued_val+"&stayvacateddt="+stayvacateddt+"&reasonfrvacate="+reasonfrvacate+   
    "&Stay_vacated_val="+Stay_vacated_val+"&lasthearingdt="+lasthearingdt+"&nexthearingdt="+nexthearingdt+"&lastremark="+lastremark+
    "&casestatus="+casestatus+"&court_case_id="+court_case_id;
    
    //alert("url"+urlhh);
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

	  

