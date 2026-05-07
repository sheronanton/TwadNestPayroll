
    	var PAY_ELEMENT_ID = new Array();
    	var PAY_ELEMENT_NAME = new Array();
    	var AMOUNT_RECOVERED = new Array();
    	var CURRENT_INST_NO = new Array();
    	var TOTAL_INST_NO = new Array();
    	var MODE_OF_RECOVERY = new Array();
    	var VOUCHER_NO = new Array();
    	var VOUC_DATE = new Array();
    	var REMARKS = new Array();
//*************************************** Request **********************************************************************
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

//********************************** Get Response From Servlet *****************************************************
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
//			alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="getEmployeeDetails"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
	            	  var empName=baseresponse.getElementsByTagName("empName")[0].firstChild.nodeValue;
	            	  var designation=baseresponse.getElementsByTagName("designation")[0].firstChild.nodeValue;
	            	  document.getElementById("empName").value=empName;
	            	  document.getElementById("designation").value=designation;
	            	  getExistingDetails();
		            	  }
		              else
		            	  {
		            	  document.getElementById("").value="";
		            	  alert("Invalid Employee ID");
		            	  location.reload(true);
		            	  }
	              }
	              else if(command=="getExistingDetails"){
	            	  loadDetails(baseresponse);
	            	  
	              }
	              else if(command=="getExistwoemp"){
	            	  loadDetails1(baseresponse);
	            	  
	              }
	              else if(command=="Add"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	  	alert("Sucessfully Added");
		            	  	getExistingDetails();
		            	  }
		              else
	            	  {
	            	
	            	  alert("Failure to Insert Record");
	            	  
	            	  }
	            	  
	              }
	              else if(command=="Add1"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	  	alert("Sucessfully Added");
		            	  	getExistwoemp();
		            	  }
		              else
	            	  {
	            	
	            	  alert("Failure to Insert Record");
	            	  
	            	  }
	            	  
	              }
	              else if(command=="Update"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	  	alert("Sucessfully Updated");
		            	  	document.getElementById("rel_year").disabled=false;
		            		document.getElementById("rel_Month").disabled=false;
		            	  	getExistingDetails();
		            	  }
		              else
	            	  {
	            	
	            	  alert("Failure to Update Record");
	            	  
	            	  }
	            	  
	              } else if(command=="Update1"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	  	alert("Sucessfully Updated");
		            	  	getExistwoemp();
		            	  }
		              else
	            	  {
	            	
	            	  alert("Failure to Update Record");
	            	  
	            	  }
	            	  
	              }
	              else if(command=="Delete"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	  	alert("Sucessfully Deleted");
		            	  	getExistingDetails();
		            	  }
		              else
	            	  {
	            	
	            	  alert("Failure to Delete Record");
	            	  
	            	  }
	            	  
	              }else if(command=="Delete1"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	  	alert("Sucessfully Deleted");
		            	  	getExistwoemp();
		            	  }
		              else
	            	  {
	            	
	            	  alert("Failure to Delete Record");
	            	  
	            	  }
	            	  
	              }
	              
		}
	}
}

//********************************************* Get Existing Details For the Employee ************************************************   
function  getEmployeeDetails()
{

	var empID=document.getElementById("empID").value;
	
	   var url="../../../../Hrm_LTA_Manual_Entry.do?command=getEmployeeDetails&empID="+empID;
//alert(url);
	   var req=getTransport();
 	    req.open("POST",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
//******************************************** SAVE DATE *********************************************

function  saveData(cmd)
{
 var val=nullcheck();
 if(val==true)
	 {
	var empID=document.getElementById("empID").value;
	var acYear=document.getElementById("acYear").value;
	var acMonth=document.getElementById("acMonth").value;
	var ltaCode=document.getElementById("ltaCode").value;
	var acOfficeID=document.getElementById("acOfficeID").value;
	var acUnitID=document.getElementById("acUnitID").value;
	var elementID=document.getElementById("elementID").value;
	var amtOfRecovery=document.getElementById("amtOfRecovery").value;
	var instNo=document.getElementById("instNo").value;
	var totalInstNo=document.getElementById("totalInstNo").value;
	var modeOfRecovery=document.getElementById("modeOfRecovery").value;
	var detailsOfRecovery=document.getElementById("detailsOfRecovery").value;
	var voucherNo=document.getElementById("voucherNo").value;
	var voucherDate=document.getElementById("voucherDate").value;
	var journal_amt=document.getElementById("journal_amt").value;
	var rel_year=document.getElementById("rel_year").value;
	var rel_mth=document.getElementById("rel_Month").value;
	var pre_cls="";
	
	if(instNo=="")
		{
		 instNo=0;
		}
	if(totalInstNo=="")
	{
		totalInstNo=0;
	}
	
	if(rel_year=="")
	{
		rel_year=0;
	}
		if(rel_mth=="")
		{
			rel_mth=0;
		}

	var trans_type=null;
	
	if(document.getElementById("trans_type_cr").checked==true)
		{
		  trans_type='CR';
		}
	else if(document.getElementById("trans_type_db").checked==true)
		{
		   trans_type='DB';
		}
	
	if(document.getElementById("loan_pre1").checked==true)
	{
	   pre_cls='Y';
	}
else if(document.getElementById("loan_pre2").checked==true)
	{
	 pre_cls='N';
	}
	
	//alert("trans_type-->"+trans_type);
	if(voucherNo=="")
		voucherNo=0;
	var url="";
	if(document.getElementById("withemp1").checked==true)
		{
		//alert("inside if")
		   url="../../../../Hrm_LTA_Manual_Entry.do?command="+cmd+"&empID="+empID+"&acYear="+acYear+"&acMonth="+acMonth+"&ltaCode="+ltaCode+"&acOfficeID="+acOfficeID;
		   url=url+"&acUnitID="+acUnitID+"&elementID="+elementID+"&amtOfRecovery="+amtOfRecovery+"&instNo="+instNo+"&totalInstNo="+totalInstNo+"&modeOfRecovery="+modeOfRecovery;
		   url=url+"&rel_year="+rel_year+"&rel_mth="+rel_mth+"&pre_cls="+pre_cls;
		   url=url+"&detailsOfRecovery="+detailsOfRecovery+"&voucherNo="+voucherNo+"&voucherDate="+voucherDate+"&withemp=Y";
	  
		}
	else if(document.getElementById("withemp2").checked==true)
		{
	//alert("inside else")
		    url="../../../../Hrm_LTA_Manual_Entry.do?command="+cmd+"&journal_amt="+journal_amt+"&acYear="+acYear+"&acMonth="+acMonth+"&ltaCode="+ltaCode+"&acOfficeID="+acOfficeID;
		   url=url+"&acUnitID="+acUnitID+"&elementID="+elementID;
		   url=url+"&detailsOfRecovery="+detailsOfRecovery+"&voucherNo="+voucherNo+"&voucherDate="+voucherDate+"&withemp=N"+"&trans_type="+trans_type;		
		//alert(url)
		}
	//alert(url)
	   var req=getTransport();
 	    req.open("POST",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
}
}
//******************************************** Clear Record **********************************
function clearInfo()
{
	
	
	document.getElementById("elementID").selectedIndex=0;
	document.getElementById("amtOfRecovery").value="";
	document.getElementById("instNo").value="";
	document.getElementById("totalInstNo").value="";
	document.getElementById("modeOfRecovery").value="";
	document.getElementById("detailsOfRecovery").value="";
	document.getElementById("journal_amt").value="";
	document.getElementById("voucherNo").value="";
	document.getElementById("voucherDate").value="";
	document.getElementById("rel_year").value="";
	document.getElementById("rel_Month").selectedIndex=0;
	document.getElementById("cmdAdd").disabled=false;
	document.getElementById("cmdUpdate").disabled=true;
	document.getElementById("cmdDelete").disabled=true;

}
//******************************************** Get Existing Details **********************************
function  getExistingDetails()
{

	clearInfo();
	var empID=document.getElementById("empID").value;
	var acYear=document.getElementById("acYear").value;
	var acMonth=document.getElementById("acMonth").value;
	var ltaCode=document.getElementById("ltaCode").value;
	var acOfficeID=document.getElementById("acOfficeID").value;
	
	   var url="../../../../Hrm_LTA_Manual_Entry.do?command=getExistingDetails&empID="+empID+"&acYear="+acYear+"&acMonth="+acMonth+"&ltaCode="+ltaCode+"&acOfficeID="+acOfficeID;
//alert(url)
	   var req=getTransport();
 	    req.open("POST",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}

function  getExistwoemp()
{

	clearInfo();
	//var empID=document.getElementById("empID").value;
	var acYear=document.getElementById("acYear").value;
	var acMonth=document.getElementById("acMonth").value;
	var ltaCode=document.getElementById("ltaCode").value;
	var acOfficeID=document.getElementById("acOfficeID").value;
	
	   var url="../../../../Hrm_LTA_Manual_Entry.do?command=getExistwoemp&acYear="+acYear+"&acMonth="+acMonth+"&ltaCode="+ltaCode+"&acOfficeID="+acOfficeID;

	   var req=getTransport();
 	    req.open("POST",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
//********************************************** Edit Function ****************************************
function editFunction(i)
{
	
	
	document.getElementById("elementID").value=PAY_ELEMENT_ID[i];
	
	document.getElementById("rel_year").value=REL_YEAR[i];
	document.getElementById("rel_Month").value=REL_MONTH[i];
	//alert(PRE_CLOS[i]);
	if(PRE_CLOS[i]=='Y')
		{
		  document.getElementById("loan_pre1").checked=true;
		  document.getElementById("rec_yr_mth_id").style.display="none";
		  document.getElementById("totalInstNo").disabled=true;
		  document.getElementById("instNo").disabled=true;
		  //document.getElementById("rel_year").disabled=true;
		  //document.getElementById("rel_Month").disabled=true;

		}
	else if(PRE_CLOS[i]=='N')
		{
		  document.getElementById("loan_pre2").checked=true;
		  document.getElementById("rec_yr_mth_id").style.display="";
		  document.getElementById("totalInstNo").disabled=false;
		  document.getElementById("instNo").disabled=false;
		  document.getElementById("rel_year").disabled=false;
		  document.getElementById("rel_Month").disabled=false;

		}
	
	
	document.getElementById("amtOfRecovery").value=AMOUNT_RECOVERED[i];
	document.getElementById("instNo").value=CURRENT_INST_NO[i];
	document.getElementById("totalInstNo").value=TOTAL_INST_NO[i];
	document.getElementById("modeOfRecovery").value=MODE_OF_RECOVERY[i];
	document.getElementById("detailsOfRecovery").value=REMARKS[i];
	document.getElementById("voucherNo").value=VOUCHER_NO[i];
	if(VOUC_DATE[i]=="null")
		VOUC_DATE[i]="";
	document.getElementById("voucherDate").value=VOUC_DATE[i];
	
	//document.getElementById("rel_year").disabled=true;
	//document.getElementById("rel_Month").disabled=true;
	
	document.getElementById("cmdAdd").disabled=true;
	document.getElementById("cmdUpdate").disabled=false;
	document.getElementById("cmdDelete").disabled=false;

}

function editFunction1(i)
{
	
	//document.getElementById("withemp2").checked==true
	document.getElementById("elementID").value=PAY_ELEMENT_ID[i];
	document.getElementById("journal_amt").value=AMOUNT_RECOVERED[i];
	//document.getElementById("instNo").value=CURRENT_INST_NO[i];
	//document.getElementById("totalInstNo").value=TOTAL_INST_NO[i];
   if(TRANS_TYPE[i]=="CR")
	   {
	     document.getElementById("trans_type_cr").checked=true; 
	   }
   else if(TRANS_TYPE[i]=="DB")
	   {
	    document.getElementById("trans_type_db").checked=true;
	   }
	document.getElementById("detailsOfRecovery").value=REMARKS[i];
	document.getElementById("voucherNo").value=VOUCHER_NO[i];
	if(VOUC_DATE[i]=="null")
		VOUC_DATE[i]="";
	document.getElementById("voucherDate").value=VOUC_DATE[i];
	document.getElementById("cmdAdd").disabled=true;
	document.getElementById("cmdUpdate").disabled=false;
	document.getElementById("cmdDelete").disabled=false;

}

//******************************************** Load Existing Details **********************************
function loadDetails(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	var tbody=document.getElementById("grid");
	
	
	
	//var tbody=document.getElementById("grid1");
	
	tbody.innerHTML="";
    if(flag=="success")
  	  {
    	
    	var COUNT=baseresponse.getElementsByTagName("COUNT");
    	PAY_ELEMENT_ID = new Array();
    	PAY_ELEMENT_NAME = new Array();
    	AMOUNT_RECOVERED = new Array();
    	CURRENT_INST_NO = new Array();
    	TOTAL_INST_NO = new Array();
    	MODE_OF_RECOVERY = new Array();
    	VOUCHER_NO = new Array();
    	VOUC_DATE = new Array();
    	REMARKS = new Array();
    	REL_YEAR=new Array();
    	REL_MONTH=new Array();
    	PRE_CLOS=new Array();
    	
    	
    	var i=0;
    	while(COUNT.length>i)
    	{
    	PAY_ELEMENT_ID[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
    	PAY_ELEMENT_NAME[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
    	AMOUNT_RECOVERED[i]=baseresponse.getElementsByTagName("AMOUNT_RECOVERED")[i].firstChild.nodeValue;
    	CURRENT_INST_NO[i]=baseresponse.getElementsByTagName("CURRENT_INST_NO")[i].firstChild.nodeValue;
    	TOTAL_INST_NO[i]=baseresponse.getElementsByTagName("TOTAL_INST_NO")[i].firstChild.nodeValue;
    	MODE_OF_RECOVERY[i]=baseresponse.getElementsByTagName("MODE_OF_RECOVERY")[i].firstChild.nodeValue;
    	VOUCHER_NO[i]=baseresponse.getElementsByTagName("VOUCHER_NO")[i].firstChild.nodeValue;
    	VOUC_DATE[i]=baseresponse.getElementsByTagName("VOUC_DATE")[i].firstChild.nodeValue;
    	REMARKS[i]=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
    	
    	REL_YEAR[i]=baseresponse.getElementsByTagName("REL_YEAR")[i].firstChild.nodeValue;
    	REL_MONTH[i]=baseresponse.getElementsByTagName("REL_MONTH")[i].firstChild.nodeValue;
    	PRE_CLOS[i]=baseresponse.getElementsByTagName("PRE_CLOSURE")[i].firstChild.nodeValue;
    	
    	var tr=document.createElement("tr");
    	var td=document.createElement("td");
    	var txtnode=document.createTextNode("Edit");
    	var anchr=document.createElement("a");
    	anchr.setAttribute("href", "#");
    	anchr.setAttribute("onclick", "editFunction("+i+")");
    	anchr.appendChild(txtnode);
    	td.appendChild(anchr);
    	tr.appendChild(td);
    	
    	
    	var td=document.createElement("td");
    	td.innerHTML=PAY_ELEMENT_ID[i]+" - "+PAY_ELEMENT_NAME[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=AMOUNT_RECOVERED[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=CURRENT_INST_NO[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=TOTAL_INST_NO[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=MODE_OF_RECOVERY[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=REMARKS[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=VOUCHER_NO[i]+" - "+VOUC_DATE[i];
    	tr.appendChild(td);
    	
    	tbody.appendChild(tr);
    	i++;
    	}
    	
    	
  	  }
    else
    {
    	
    	
    }



}


function loadDetails1(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	
	var tbody=document.getElementById("grid1");
	tbody.innerHTML="";
    if(flag=="success")
  	  {
    	
    	var COUNT=baseresponse.getElementsByTagName("COUNT");
    	PAY_ELEMENT_ID = new Array();
    	PAY_ELEMENT_NAME = new Array();
    	AMOUNT_RECOVERED = new Array();
    	CURRENT_INST_NO = new Array();
    	TOTAL_INST_NO = new Array();
    	MODE_OF_RECOVERY = new Array();
    	VOUCHER_NO = new Array();
    	VOUC_DATE = new Array();
    	TRANS_TYPE=new Array();
    	REMARKS = new Array();
    	var i=0;
    	while(COUNT.length>i)
    	{
    	PAY_ELEMENT_ID[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
    	PAY_ELEMENT_NAME[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
    	AMOUNT_RECOVERED[i]=baseresponse.getElementsByTagName("JOURNAL_AMOUNT")[i].firstChild.nodeValue;
    	//CURRENT_INST_NO[i]=baseresponse.getElementsByTagName("CURRENT_INST_NO")[i].firstChild.nodeValue;
    	//TOTAL_INST_NO[i]=baseresponse.getElementsByTagName("TOTAL_INST_NO")[i].firstChild.nodeValue;
    	TRANS_TYPE[i]=baseresponse.getElementsByTagName("TRANS_TYPE")[i].firstChild.nodeValue;
    	VOUCHER_NO[i]=baseresponse.getElementsByTagName("VOUCHER_NO")[i].firstChild.nodeValue;
    	VOUC_DATE[i]=baseresponse.getElementsByTagName("VOUC_DATE")[i].firstChild.nodeValue;
    	REMARKS[i]=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
    	
    	var tr=document.createElement("tr");
    	var td=document.createElement("td");
    	var txtnode=document.createTextNode("Edit");
    	var anchr=document.createElement("a");
    	anchr.setAttribute("href", "#");
    	anchr.setAttribute("onclick", "editFunction1("+i+")");
    	anchr.appendChild(txtnode);
    	td.appendChild(anchr);
    	tr.appendChild(td);
    	
    	
    	var td=document.createElement("td");
    	td.innerHTML=PAY_ELEMENT_ID[i]+" - "+PAY_ELEMENT_NAME[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=AMOUNT_RECOVERED[i];
    	tr.appendChild(td);
    	
    	
    	
    
    	var td=document.createElement("td");
    	td.innerHTML=REMARKS[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=VOUCHER_NO[i]+" - "+VOUC_DATE[i];
    	tr.appendChild(td);
    	
    	
    	var td=document.createElement("td");
    	td.innerHTML=TRANS_TYPE[i];
    	tr.appendChild(td);
    	
    	
    	tbody.appendChild(tr);
    	i++;
    	}
    	
    	
  	  }
    else
    {
    	
    	
    }



}
//****************************************** Minimize Window ***********************************
function Minimize() 
{
window.resizeTo(0,0);
window.screenX = screen.width;
window.screenY = screen.height;
opener.window.focus();
}
//****************************************** Minimize Window ***********************************
function checkemp()
{
	
if(document.getElementById("withemp1").checked==true)
	{
	document.getElementById("emprow_id").style.display="";
	document.getElementById("emprow_name").style.display="";
	document.getElementById("emprow_des").style.display="";
	document.getElementById("mode_rec_row").style.display="";
	document.getElementById("rec_yr_mth_id").style.display="";
	
	
	document.getElementById("rec_row").style.display="";
	document.getElementById("jour_id").style.display="none";
	
	document.getElementById("grid").innerText="";
	document.getElementById("grid").innerHTML="";
	document.getElementById("grid").style.display="";
	document.getElementById("withoutepmid").style.display="none";
	document.getElementById("loan_pre_id").style.display="";
	document.getElementById("withepmid").style.display="";
	getEmployeeDetails();
	
	}
else if(document.getElementById("withemp2").checked==true)
{
document.getElementById("emprow_id").style.display="none";
document.getElementById("emprow_name").style.display="none";
document.getElementById("emprow_des").style.display="none";
document.getElementById("mode_rec_row").style.display="none";
document.getElementById("rec_yr_mth_id").style.display="none";
document.getElementById("rec_row").style.display="none";
document.getElementById("jour_id").style.display="";
document.getElementById("grid").innerHTML="";
document.getElementById("grid").style.display="none";
document.getElementById("withoutepmid").style.display="";
document.getElementById("withepmid").style.display="none";
document.getElementById("loan_pre_id").style.display="none";
getExistwoemp();
}
}

function loancheck()
{
	if(document.getElementById("withemp1").checked==true)
		{
		
			if(document.getElementById("loan_pre1").checked==true)
				{
				      document.getElementById("rel_Month").selectedIndex=0;
				      document.getElementById("rel_year").value="";
					  document.getElementById("rec_yr_mth_id").style.display="none";
					  document.getElementById("totalInstNo").disabled=true;
					  document.getElementById("instNo").disabled=true;
					  document.getElementById("totalInstNo").value="";
					  document.getElementById("instNo").value="";
				}
			else if(document.getElementById("loan_pre2").checked==true)
			{
				
		      document.getElementById("rec_yr_mth_id").style.display="";
			  document.getElementById("totalInstNo").disabled=false;
			  document.getElementById("instNo").disabled=false;
			}
		}
	else if(document.getElementById("withemp2").checked==true)
		{
		
				if(document.getElementById("loan_pre2").checked==true)
				{
				  document.getElementById("totalInstNo").disabled=false;
				  document.getElementById("instNo").disabled=false;
				}
		}
}
function nullcheck()
{
	
  if(document.getElementById("elementID").value=="" || document.getElementById("elementID").selectedIndex==0)
	  {
	  
	     alert("Please Select Pay Element Id");
	     return false;
	  }
  else if(document.getElementById("withemp1").checked==true)
	  {
	 
			   if(document.getElementById("loan_pre1").checked==true)
				  {
				     if(document.getElementById("amtOfRecovery").value=="" || document.getElementById("amtOfRecovery").value==0)
				    	 {
				    	   alert("Plase Enter Amt.Of.Recovery ");
				    	   document.getElementById("amtOfRecovery").focus();
				    	   return false;
				    	 }
				  }
			   else if(document.getElementById("loan_pre2").checked==true)
	  {
	    if(document.getElementById("amtOfRecovery").value=="" || document.getElementById("amtOfRecovery").value==0)
	    	 {
	    	   alert("Plase Enter Amt.Of.Recovery ");
	    	   document.getElementById("amtOfRecovery").focus();
	    	   return false;
	    	 }
	     else if(document.getElementById("instNo").value=="" || document.getElementById("instNo").value==0)
		 {
		   alert("Plase Enter Inst.No ");
		   document.getElementById("instNo").focus();
		   return false;
		 }
	     else if(document.getElementById("totalInstNo").value=="" || document.getElementById("totalInstNo").value==0)
		 {
		   alert("Plase Enter Total Inst.No ");
		   document.getElementById("totalInstNo").focus();
		   return false;
		 }
	     else if(document.getElementById("rel_year").value=="" || document.getElementById("rel_year").value==0)
		 {
		   alert("Plase Enter Relative Year");
		   document.getElementById("rel_year").focus();
		   return false;
		 }
	     else if(document.getElementById("rel_Month").value=="" || document.getElementById("rel_Month").selectedIndex==0)
		  {
		  
		     alert("Please Select Relative Month");
		     return false;
		  }
	  }
			   if(document.getElementById("modeOfRecovery").value=="" || document.getElementById("modeOfRecovery").selectedIndex==0)
				  {
				     alert("Please Select Mode Of Recovery ");
				     return false;
				  }
	  }
 
  else if(document.getElementById("withemp2").checked==true)
  {
  if(document.getElementById("journal_amt").value=="" || document.getElementById("journal_amt").value==0)
  {
  
     alert("Please Enter Journal Amount");
     document.getElementById("journal_amt").focus();
     return false;
  }
  }
  return true;
}