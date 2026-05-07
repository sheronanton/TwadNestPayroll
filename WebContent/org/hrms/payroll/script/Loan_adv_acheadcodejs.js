var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var httpp="";
var desc="";
function loading()
{
var index=document.FrmAcheadcode.saltypecode.value;
document.FrmAcheadcode.txtSaltypeDesc.value=index;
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




function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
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


var winAccHeadCode;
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
   document.getElementById("txtCredithead").value=code;
 // document.getElementById("txtDebithead").value=code;
   hesc();
   //doFunction('checkCode',true);
   return true;
}


function hesc()
{

	var accode=document.FrmAcheadcode.txtCredithead.value;
	//var accodedb=document.FrmAcheadcode.txtDebithead.value;
	
	if(accode=="")
	{
	}
	else
	{
		
		//alert("ac code is"+accode);
		xmltp = getTransport();
	    if (xmltp == null) 
	    {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
		var urh="../../../../Loan_adv_acheadcode_servlet?command=loadachead&accode="+accode;
		xmltp.open("GET", urh, true);
		xmltp.onreadystatechange = function()
	    {
	        if(xmltp.readyState==4)
	        {
	          if(xmltp.status==200)
	          {
	               //stopwaiting(document.HRM_EmpSearch);
	               var responsee=xmltp.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                    //clear1();
	                   // alert("Sorry! Employee ID Not Found");
	                   
	                }
	                else if(flag=="success")
	                {
	                  
	                   if(document.getElementById("txtCreditdesc").value=responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue);
	                  
	                }
	          }
	        }
	       
	    };
	    xmltp.send(null);
	    }
	
}

function AccHeadpopup1()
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
       
    winAccHeadCode= window.open("../../../../org/hrms/payroll/jsp/Acc_Head_DirInUse1.jsp","AccountHeadSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes");
    winAccHeadCode.moveTo(250,250); 
    winAccHeadCode.focus();
   
}
function doParentAccHead1(code)
{
	
   document.getElementById("txtDebithead").value=code;
   
   hesc1();


   
   return true;
}

function hesc1()
{

	
	var accode1=document.FrmAcheadcode.txtDebithead.value;
	
	if(accode1=="")
	{
	}
	else
	{
		
		//alert("ac code is"+accode);
		xmltp = getTransport();
	    if (xmltp == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
		var urh="../../../../Loan_adv_acheadcode_servlet?command=loadachead1&accode1="+accode1;
		xmltp.open("GET", urh, true);
		xmltp.onreadystatechange = function()
	    {
	        if(xmltp.readyState==4)
	        {
	          if(xmltp.status==200)
	          {
	               //stopwaiting(document.HRM_EmpSearch);
	               var responsee=xmltp.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                  
	                }
	                else if(flag=="sucess")
	                {
	            //alert(responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue);
	                	if(document.getElementById("txtDebitdesc").value=responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue);
	                        
	                }
	          }
	        }
	       
	    };
	    xmltp.send(null);
	    }
	
}
function changepagesize() 
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("LOAN_CODE").length;
	 var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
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



function viewDetails(empid)
{
	common = empid;
	var emp_id = document.getElementById(empid);
	//alert("emp_id="+emp_id);
	var rcells = emp_id.cells;
	//alert("rcells="+rcells);

	//alert(rcells.item(4).lastChild.value);	
	document.FrmAcheadcode.loantype.value = rcells.item(4).lastChild.value;
// alert(rcells.item(1).firstChild.nodeValue);	
	document.FrmAcheadcode.txtCredithead.value = rcells.item(2).firstChild.nodeValue;
 //alert(rcells.item(2).firstChild.nodeValue);
	document.FrmAcheadcode.txtCreditdesc.value = rcells.item(2).lastChild.value;
 //alert(rcells.item(2).lastChild.nodeValue);
	document.FrmAcheadcode.txtDebithead.value = rcells.item(3).firstChild.nodeValue;

	document.FrmAcheadcode.txtDebitdesc.value = rcells.item(3).lastChild.value;
	
	document.FrmAcheadcode.effectivefrom.value = rcells.item(4).firstChild.nodeValue;

	document.FrmAcheadcode.txtRemarks.value = rcells.item(5).firstChild.nodeValue;
	



	document.FrmAcheadcode.CmdAdd.disabled = true;
	document.FrmAcheadcode.CmdUpdate.disabled = false;
	document.FrmAcheadcode.CmdDelete.disabled = false;
	document.FrmAcheadcode.CmdValidate.disabled = false;

}


function changepage() 
{

	var tlist = document.getElementById("tblList");
	try 
	{
		tlist.innerHTML = "";
	} catch (e) 
	{
		tlist.innerText = "";
	}

	try
	{
	var len = response.getElementsByTagName("LOAN_CODE").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
		//alert("under loading");
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) 
	{
		
		
		var LOAN_CODE = response.getElementsByTagName("LOAN_CODE")[i].firstChild.nodeValue;
		var LOAN_DESC = response.getElementsByTagName("LOAN_DESC")[i].firstChild.nodeValue;	

		var credit_headcode = response.getElementsByTagName("credit_headcode")[i].firstChild.nodeValue;
		var credit_des = response.getElementsByTagName("credit_des")[i].firstChild.nodeValue;

		var debit_headcode = response.getElementsByTagName("debit_headcode")[i].firstChild.nodeValue;
		var debit_des = response.getElementsByTagName("debit_des")[i].firstChild.nodeValue;

		var EFFECTIVE_FROM = response.getElementsByTagName("EFFECTIVE_FROM")[i].firstChild.nodeValue;
		var remarks = response.getElementsByTagName("remarks")[i].firstChild.nodeValue;

		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;


		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
			td.appendChild(vali);
			tr.appendChild(td);
		} else 
		{

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);			
			tr.appendChild(td);
		}
		
		

		var td1 = document.createElement("TD");
		//var tid = document.createTextNode(LOAN_CODE);
		
		
		
		

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(LOAN_DESC);
		td2.appendChild(tdesc);
		tr.appendChild(td2);


		var td3 = document.createElement("TD");
		var crhead = document.createTextNode(credit_headcode);
		td3.appendChild(crhead);
		//tr.appendChild(td4);

		var sc_id = document.createElement("TEXT");
		sc_id.type = "hidden";
		sc_id.name = "hidd";
		sc_id.id = "hidd";
		sc_id.value = credit_des;		
		td3.appendChild(sc_id);
		tr.appendChild(td3);



		var td4 = document.createElement("TD");
		var dbhead = document.createTextNode(debit_headcode);
		td4.appendChild(dbhead);
		
		
	
		var schd = document.createElement("TEXT");
		schd.type = "hidden";
		schd.name = "hidd";
		schd.id = "hidd";
		schd.value = debit_des;		
		td4.appendChild(schd);
		tr.appendChild(td4);


		
		var td5 = document.createElement("TD");
		var effec = document.createTextNode(EFFECTIVE_FROM);
		td5.appendChild(effec);
		tr.appendChild(td5);
		
		
		var sc_iid = document.createElement("TEXT");
		sc_iid.type = "hidden";
		sc_iid.name = "hidd";
		sc_iid.id = "hidd";
		sc_iid.value = LOAN_CODE;		
		td5.appendChild(sc_iid);
		tr.appendChild(td5);

		
		var td6 = document.createElement("TD");
		var rmks = document.createTextNode(remarks);
		td6.appendChild(rmks);
		tr.appendChild(td6);

		tlist.appendChild(tr);

		seq++;
	}
	
		}
	

	
}
catch(e)
{
	//e
}
	   document.FrmAcheadcode.CmdAdd.disabled=false;
	   document.FrmAcheadcode.CmdUpdate.disabled=true;
	   document.FrmAcheadcode.CmdDelete.disabled=true;
	   document.FrmAcheadcode.CmdValidate.disabled=true;

}

 function clearAll()
 {
	
	 document.FrmAcheadcode.loantype.selectedIndex=0;
	 document.FrmAcheadcode.txtCreditdesc.value="";
	 document.FrmAcheadcode.txtDebitdesc.value="";
	 document.FrmAcheadcode.txtCredithead.value="";
	 document.FrmAcheadcode.txtDebithead.value="";
	 document.FrmAcheadcode.effectivefrom.value="";
	 document.FrmAcheadcode.txtRemarks.value="";

	
	 document.FrmAcheadcode.CmdAdd.disabled=false;
	 document.FrmAcheadcode.CmdUpdate.disabled=true;
	 document.FrmAcheadcode.CmdDelete.disabled=true;
	 document.FrmAcheadcode.CmdValidate.disabled=true;
 }
 
 function Exit()
 {
    self.close();
 }
 
 function nullCheck()
 {
           
	 if((document.FrmAcheadcode.loantype.value==0))
	 { 
		 alert("Please Select Type of Loan");
		 document.FrmAcheadcode.loantype.focus();
		 return false;
	 }
	 if((document.FrmAcheadcode.effectivefrom.value==""))
	 { 
		 alert("Please Enter Effective From");
		 document.FrmAcheadcode.effectivefrom.focus();
		 return false;
	 }


	 else if(document.FrmAcheadcode.txtCredithead.value=="" )
	 { 
		 alert("Please Enter Credit head of A/C");
		 document.FrmAcheadcode.txtCredithead.focus();
		 return false;
	 }
	 else if(document.FrmAcheadcode.txtDebithead.value=="" )
	 { 
		 alert("Please Enter Debit head of A/C");
		 document.FrmAcheadcode.txtDebithead.focus();
		 return false;
	 }
	 else if(document.FrmAcheadcode.txtRemarks.value=="" )
	 { 
		 alert("Please Enter Remarks");
		 document.FrmAcheadcode.txtRemarks.focus();
		 return false;
	 }

       
           return true;
 } 

 
 function nullCheck1()
 {
	 if((document.FrmAcheadcode.loantype.value==0))
     { 
          alert("Please Select Type of Loan");
          document.FrmAcheadcode.loantype.focus();
          return false;
     }
	 if((document.FrmAcheadcode.effectivefrom.value==""))
     { 
          alert("Please Enter Effective From");
          document.FrmAcheadcode.effectivefrom.focus();
          return false;
     }
	 
	
     else if(document.FrmAcheadcode.txtCredithead.value=="" )
    { 
         alert("Please Enter Credit head of A/C");
         document.FrmAcheadcode.txtCredithead.focus();
         return false;
    }
     else if(document.FrmAcheadcode.txtDebithead.value=="" )
     { 
          alert("Please Enter Debit head of A/C");
          document.FrmAcheadcode.txtDebithead.focus();
          return false;
     }
     else if(document.FrmAcheadcode.txtRemarks.value=="" )
     { 
          alert("Please Enter RemaPAY_ELEMENT_SUBTYPE_IDrks");
          document.FrmAcheadcode.txtRemarks.focus();
          return false;
     }
	 
	 var len1 = (document.FrmAcheadcode.txtCredithead.value).length;
  	 if(parseInt(len1)<6)
  	 {
  		 alert("Credit Head of A/C should be 6 Digits");
  		 document.FrmAcheadcode.txtCredithead.focus();
  		 return false;
  	 }
  	 
  	 var len2 = (document.FrmAcheadcode.txtDebithead.value).length;
 	 if(parseInt(len2)<6)
 	 {
 		 alert("Debit Head of A/C should be 6 Digits");
 		 document.FrmAcheadcode.txtDebithead.focus();
 		 return false;
 	 }
           
     else
      {
        	   callServer('Check','null');
      }
       
           return true;
     } 
 
 
 
 
 function callServer(command)
 {
	 
       var loantype=document.FrmAcheadcode.loantype.value;
       var effectivefrom=document.FrmAcheadcode.effectivefrom.value;  
       var txtCredithead=document.FrmAcheadcode.txtCredithead.value; 
       var txtDebithead=document.FrmAcheadcode.txtDebithead.value; 
       var txtRemarks=document.FrmAcheadcode.txtRemarks.value;
       var ac_unit=document.FrmAcheadcode.ac_unit.value;
       var txtOffId=document.FrmAcheadcode.txtOffId.value;
       
       
       var url="";
       if(command=="Add")
    	  {
    	   var flag=nullCheck1();
                    
    	   if(flag==true)
                    {
                    	
                    url="../../../../Loan_adv_acheadcode_servlet?command=Add&loantype="+loantype+"&effectivefrom="+effectivefrom+"&txtCredithead="+txtCredithead+"&txtDebithead="
                         +txtDebithead+"&txtRemarks="+txtRemarks+"&ac_unit="+ac_unit+"&txtOffId="+txtOffId;
                    
                    alert ("url="+url);
                    var req=getTransport();
                    req.open("GET",url,true);   
                    
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    };  
                    req.send(null);
                    }
                   
                    
        }
      
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    url="../../../../Loan_adv_acheadcode_servlet?command=update&loantype="+loantype+"&effectivefrom="+effectivefrom+"&txtCredithead="+txtCredithead+"&txtDebithead="
                         +txtDebithead+"&txtRemarks="+txtRemarks+"&ac_unit="+ac_unit+"&txtOffId="+txtOffId;
                    
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
        
        else if(command=="Delete")
        {  
        	       url="../../../../Loan_adv_acheadcode_servlet?command=delete&loantype="+loantype+"&txtOffId="+txtOffId;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    url="../../../../Loan_adv_acheadcode_servlet?command=validate&loantype="+loantype+"&effectivefrom="+effectivefrom+"&txtCredithead="+txtCredithead+"&txtDebithead="
                         +txtDebithead+"&txtRemarks="+txtRemarks+"&ac_unit="+ac_unit+"&txtOffId="+txtOffId;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
       
        else if(command=="Get")
        {            
            url="../../../../Loan_adv_acheadcode_servlet?command=Get";
            var req=getTransport();
            req.open("GET",url,true); 
            seq = 0;
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
                    
        }
       /*else if(command=="Print")
        {        
        	  var output=document.FrmAcheadcode.output.value;  
                          url="../../../../Loan_adv_acheadcode_servlet?command=report&output="+output;
                        
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }*/
       
     
   
     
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
 function updateResponse(response)
 {
	 
 
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			
 			alert("Record Added Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="loaded")
 		{
 			var value=response.getElementsByTagName("desc")[0].firstChild.nodeValue;
 			
 			document.getElementById("txtSaltypeDesc").value=value;
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notexisting")
 		{
 			
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the particular Salary type code");
 			
 			clearAll();
 			
 		}
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Salary type code Pay element name Already Exist");
 			document.FrmAcheadcode.saltypecode.value=0;
 		    document.FrmAcheadcode.payelement.value=0;
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Record Deleted Successfully");
 		clearAll();
 		callServer('Get','null');
 		}
 	}
 	else
 	{
 		
 		alert("Process failure");
 	}
 		
 }
 function viewResponse(req)
 {
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {   
        	 
        	 response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }

 
 
 
 function checkdt(t)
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
             alert('Date format  should be (dd/mm/yyyy)');
             t.value="";
             //t.focus();
             return false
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
 function getCurrentYear() 
 {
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

	  
	  
	  