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
function getTransport() {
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

	
	getLoan();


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
	                       
	                   
	                    alert("Sorry! Employee ID Not Found");
	                   
	                }
	                else if(flag=="Success")
	                {
	                    //alert("success");
	             
	                	 getLoan();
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

try
{
	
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
//	alert(place_id[i]);	

}
}
catch(err)
{
	//alert(err);
}

}

function clearAll() {
	document.getElementById('eid').value="";
    document.getElementById('ename').value="";
    document.getElementById('edesg').value="";
    clear_drop('laid');
    clear_drop('ladyr');
  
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
	    
    document.loan_appl.CmdAdd.disabled = false;
    document.loan_appl.CmdUpdate.disabled = true;
    document.loan_appl.CmdDelete.disabled = true;
    document.loan_appl.CmdValidate.disabled = true;

}

function checkNull() {


	if (document.loan_appl.laid.value == "") {
		alert("Select The Loan Application Id");

		return false;
	}
	if (document.loan_appl.eid.value == "") {
		alert("Select The Employee Id");

		return false;
	}
	if (document.loan_appl.spn.value == "") {
		alert("Enter The Sanction Proceeding No.");

		return false;
	}

	if (document.loan_appl.sandate.value == "") {
		alert("Enter The Sanction Proceeding Date");
		return false;
	}

	if (document.loan_appl.samt.value == "") {
		alert("Enter The Amount Sanction");

		return false;
	}
	
	if (document.loan_appl.saname.value == "") {
		alert("Enter The Sanction Authority Name");

		return false;
	}
	if (document.loan_appl.sadesg.value == "") {
		alert("Enter The Sanction Authority Designation");

		return false;
	}
	if (document.loan_appl.loan_apl.value == 0) {
		alert("Enter The Loan Applied for");

		return false;
	}
if (parseInt(document.loan_appl.samt.value)>parseInt(document.loan_appl.loan_amt.value) ) {
		
		
		alert("The Amount Sanction is higher than Applied Loan Amount");

		return false;
	}
if(document.loan_appl.poff.value="")
{
	alert("Enter The Pre Officer Name");
	return false;
}
if(document.loan_appl.poffsuf.value=="")
{
	alert("Enter The Pre Officer Suffix");
	return false;
}
if(document.loan_appl.poffdsg.value=="")
{
	alert("Enter The Pre Officer Designation");
	return false;
}
if(document.loan_appl.prd_sub.value=="")
{
	alert("Enter The Proceed Subject");
	return false;
}
if(document.loan_appl.cpy2.value=="")
{
	alert("Enter The Copy TO");
	return false;
}
if(document.loan_appl.evtdate.value=="")
{
	alert("Enter The Event Date.");
	return false;
}
if(document.loan_appl.prd_ref.value=="")
{
	alert("Enter The Proceed Reference");
	return false;
}
if(document.loan_appl.drwoffdsg.value=="")
{
	alert("Enter The Draw Officer Designation");
	return false;
}
if(document.loan_appl.hoacc.value=="")
{
	alert("Enter The Head of Account");
	return false;
}
if(document.loan_appl.dofid.value=="")
{
	alert("Enter The Draw Office Id");
	return false;
}
	return true;

}

function callServer(command, param) {
	
	//alert(command);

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
	 
	var preoffname=document.loan_appl.poff.value;
	var presuf=document.loan_appl.poffsuf.value;
	var preoffdesg=document.loan_appl.poffdsg.value;
	var prd_Sub=document.loan_appl.prd_sub.value;
	var prd_ref1=document.loan_appl.prd_ref1.value;
	var prd_ref2=document.loan_appl.prd_ref2.value;
	var cpy2=document.loan_appl.cpy2.value;
	var evtdt=document.loan_appl.evtdate.value;
	var prd_ref=document.loan_appl.prd_ref.value;
	var Doffdsg=document.loan_appl.drwoffdsg.value;
	var hoa=document.loan_appl.hoacc.value;
	var Doffid=document.loan_appl.dofid.value;
	 
	 ladyr=document.getElementById('ladyr')[document.getElementById('ladyr').selectedIndex].innerHTML;

	// var url = "";

	if (command == "Add") {
		var flag = checkNull();
		if(flag)
		{	
			
			url = "../../../../hrm_lnadv_emp_loan_Sanction?command=Add"+"&eid1=" + eid1+ "&offid1=" + offid1+"&laid="+laid1+"&loan_code="+loan_code+"&spn="+spn+"&sandate="+sandate+"&samt="+samt+"&saname="+saname+"&sadesg="+sadesg+"&Remarks1=" + Remarks1+"&ladyr="+ladyr;
			url+="&preoffname="+preoffname+"&presuf="+presuf+"&preoffdesg="+preoffdesg+"&prd_Sub="+prd_Sub+"&prd_ref1="+prd_ref1+ "&prd_ref2="+prd_ref2;
			 url+="&cpy2="+cpy2+"&evtdt="+evtdt+"&prd_ref="+prd_ref+"&Doffdsg="+Doffdsg+"&hoa="+hoa+"&Doffid="+Doffid;
			
			
	//	alert(url);
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
		}

	} else if (command == "Update") {
		var flag =checkNull();
//alert("update");
	if(flag)
	{
			url = "../../../../hrm_lnadv_emp_loan_Sanction?command=Update"+"&laid="+laid1+"&loan_code="+loan_code+"&spn="+spn+"&sandate="+sandate+"&samt="+samt+"&saname="+saname+"&sadesg="+sadesg+"&Remarks1=" + Remarks1+"&ladyr="+ladyr;
			url+="&preoffname="+preoffname+"&presuf="+presuf+"&preoffdesg="+preoffdesg+"&prd_Sub="+prd_Sub+"&prd_ref1="+prd_ref1+ "&prd_ref2="+prd_ref2;
			url+="&cpy2="+cpy2+"&evtdt="+evtdt+"&prd_ref="+prd_ref+"&Doffdsg="+Doffdsg+"&hoa="+hoa+"&Doffid="+Doffid;
			 //alert(url);
			var req1 = getTransport();
			
			req1.onreadystatechange = function() {
				processResponse(req1);
			};
			req1.open("GET", url, true);
			req1.send(null);

	}
	}

	else if (command == "Delete") {

		url = "../../../../hrm_lnadv_emp_loan_Sanction?command=Delete&laid="+laid1+"&ladyr="+ladyr;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}
	else if (command == "Get") {

		var laid1 = document.getElementById('laid').value;
		document.getElementById('ladyr').value=laid1;
		//alert(laid1);
		var req1 = getTransport();
		if(laid1=="0")
		{
		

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
		 	    document.getElementById('ladyr').value="0";
		 	    
		 	    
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
		 	    
		 	    
		 	    
		 	    
		 	    
		 	    
		 	    
		 	    
		 	    document.loan_appl.CmdAdd.disabled = false;
		 	    document.loan_appl.CmdUpdate.disabled = true;
		 	    document.loan_appl.CmdDelete.disabled = true;
		 	    document.loan_appl.CmdValidate.disabled = true;
		 	    
		 		return;
		}
		 
		ladyr=document.getElementById('ladyr')[document.getElementById('ladyr').selectedIndex].innerHTML;
		url = "../../../../hrm_lnadv_emp_loan_Sanction?command=Get&laid="+laid1+"&ladyr="+ladyr;
		
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				
				if (req1.status == 200) {
					
					var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
					var res=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
				 	if(res=="success")
				 	{
				 	    document.loan_appl.loan_amt.value = "";
				 	    document.loan_appl.loan_reason.value = 0;
				 	    document.loan_appl.loan_apl.value = 0;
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
				 	    
				 	    
				 	    
				 	   document.loan_appl.CmdAdd.disabled = false;
				 	    document.loan_appl.CmdUpdate.disabled = true;
				 	    document.loan_appl.CmdDelete.disabled = true;
				 	    document.loan_appl.CmdValidate.disabled = true;
				 	    //-----------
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
				 		// alert(pfid);
				 		 
				 		 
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
				 		 
				 		 if(pfid=='FR')
				 		 {
				 			 
				 			 //alert("Loan Application Id:"+laid1+" is already Validated For Sanction Details");
				 			document.loan_appl.CmdAdd.disabled =true;
					 	    document.loan_appl.CmdUpdate.disabled = true;
					 	    document.loan_appl.CmdDelete.disabled = true;
					 	    document.loan_appl.CmdValidate.disabled = true;
				 		 }
				 		 else
				 		 {
				 		document.loan_appl.CmdAdd.disabled =true;
				 	    document.loan_appl.CmdUpdate.disabled = false;
				 	    document.loan_appl.CmdDelete.disabled = false;
				 	    document.loan_appl.CmdValidate.disabled = false;
				 		 }
					 	}
				 	 //   ----------
				 	    
					
				 	    
				 	}
				}
			}
		};
		req1.open("GET", url, true);
		req1.send(null);
	}

	else if (command == "Validate") {
		//alert("validate");
		
		var flag = checkNull();
//alert("update");
	if(flag)
	{
	url = "../../../../hrm_lnadv_emp_loan_Sanction?command=Validate"+"&laid="+laid1+"&ladyr="+ladyr;
	var req = getTransport();
	req.open("GET", url, true);
	req.onreadystatechange = function() {
		processResponse(req);
	};
	req.send(null);
	}
}
	
}

function getLoan()
{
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
   
    
 var eid1 = document.loan_appl.eid.value;
url= "../../../../hrm_lnadv_emp_loan_Sanction?command=GetLoan&eid="+eid1;
//alert(url);
var req1 = getTransport();

req1.onreadystatechange = function() {
	if (req1.readyState == 4) {
		if (req1.status == 200) {
			var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
			var res=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
		 	if(res=="success")
		 	{
		 		var cld=baseResponse.getElementsByTagName('LOAN_APPL_ID');
		 		cld1=baseResponse.getElementsByTagName('LOAN_APPL_YEAR');
		 		var yrs=new Array();
		 		 clear_drop('ladyr');
		 		 
		 		for(var ii=0;ii<cld1.length;ii++)
				{
		    	var item = cld1.item(ii);
				var sourceStr =
		  item.firstChild.data;
				yrs[ii]=sourceStr;
				//alert(yrs[ii]);
				//alert(sourceStr);
				
				}
		 		
				var place=new Array();
			    clear_drop('laid');
				for(var i=0;i<cld.length;i++)
				{
		    	var item = cld.item(i);
				var sourceStr =
		  item.firstChild.data;
				

				place[i]=sourceStr;
			
				
				}
				createDrop(yrs,place,"ladyr");
				createDrop(place,null,"laid");

		 	}
		 	else
		 	{
			 	alert("There is No Loan Details For This Employee");
			 	clearAll();
			 	return false;
			 	}
		 	
			
			
			
			
		}
	}
};

req1.open("GET",url, true);
req1.send(null);

}

function Exit() {
	self.close();
}



function processResponse(req) {

	if (req.readyState == 4) {
		
		if (req.status == 200) {
//			alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}

var checkflag = false;
function updateResponse(response) {

	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	//alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {
		
		
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");
			
			  	document.loan_appl.laid.value = 0;
				document.loan_appl.loan_amt.value = "";
		 	    document.loan_appl.loan_reason.value = 0;
		 	    document.loan_appl.loan_apl.value = 0;
		 	    document.loan_appl.Remarks.value = "";
		 	    document.loan_appl.appldate.value = "";
		 	    document.loan_appl.spn.value = "";
		 	    document.loan_appl.sandate.value = "";
		 	    document.loan_appl.samt.value = "";
		 	    document.loan_appl.saname.value = "";
		 	    document.loan_appl.sadesg.value = "";
		 	    document.getElementById('ladyr').value=0;
		 	    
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
		 	    
		 	    
		 	    document.loan_appl.CmdAdd.disabled = false;
		 	    document.loan_appl.CmdUpdate.disabled = true;
		 	    document.loan_appl.CmdDelete.disabled = true;
		 
		 	    
			return;
		}

		else if (res == "Notadded") {

			alert("Data already added");

			clearAll();
			return;

		}  else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			clearAll();
			callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			clearAll();
			callServer('Get', 'null');
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
		}
	} else {

		alert("Process failure");
	}

}





