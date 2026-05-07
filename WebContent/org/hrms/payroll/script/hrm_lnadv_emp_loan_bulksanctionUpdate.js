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
var winAccHeadCode;
var array=new Array();
var bulkstr="";
function doFunction(Command,param){	
	if(param.length<4){
		alert("Wrong office id");
		return;
	}	
	if(Command=="office"){		
	            var oid=param;	            
	            var url="../../../../Create_Transfer_OrderServ?Command=office&oid="+oid;
	            //alert(url);
	            var req=getTransport();
	            req.open("GET",url,true); 
	            req.onreadystatechange=function(){
	            	if(req.readyState==4){
	                  if(req.status==200){	            	
	            	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	            	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;	            	  
	            	  if(flag=="success"){
	            		  document.getElementById("dofnm").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
	            		  return true;
	            	  }else{
	            	     alert("Office Id '"+oid+"' doesn't Exists");
	            	     document.getElementById("dofid").value="";
	            	     document.getElementById("dofnm").value="";
	            	     return false;

	            	  }
	            }
	  }

	            } ;
	                   if(window.XMLHttpRequest)
	                        req.send(null);
	                else req.send();
	                    
	   }
}
function jobpopup(){
    if (winAccHeadCode && winAccHeadCode.open && !winAccHeadCode.closed){
    	winAccHeadCode.resizeTo(500,500);
       winAccHeadCode.moveTo(250,250); 
       winAccHeadCode.focus();
    }else{
    	winAccHeadCode=null;
    }        
    winAccHeadCode= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP_TRN.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winAccHeadCode.moveTo(250,250);  
    winAccHeadCode.focus();
    
}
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
function doParentJob(jobid,deptid)
{

    document.getElementById('dofid').value=jobid;
    doFunction('office',jobid);
    
}
function doParentAccHead(code)
{
   document.getElementById("hoacc").value=code;

	 //alert("delete");
	 		var req = getTransport();
	 		url = "../../../../hrm_lnadv_emp_loan_SanctionDR?command=Acc&hacc="+code;

	 		req.open("GET", url, true);
	 		req.onreadystatechange = function() {
	 			if (req.readyState == 4) {

	 				if (req.status == 200) {
	 	               var response=req.responseXML.getElementsByTagName("response")[0];
	 					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
//	 					alert(res);
	 					if (res == "success") {
	 						document.getElementById("hoaccnm").value=response.getElementsByTagName("Accname")[0].firstChild.nodeValue;
	 							
	 						}
	 					else
	 					{
	 						
	 						alert("Wrong Head of Account");
	 						document.getElementById("hoaccnm").value="";
	 						document.getElementById("hoacc").value="";
	 					}

	 				
	 				}
	 			}
	 		};
	 		req.send(null);
     return true;
}
function changepagesize() {	
	pagesize = document.getElementById("cmbpagination").value;
	var res=request1.responseXML.getElementsByTagName("response")[0];
	var len = res.getElementsByTagName("LOAN_CODE").length;
	var cmbpage = document.getElementById("cmbpage");	
	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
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
function changepage() {
	var subtotal1=0,subtotal2=0,subtotal3=0;
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var res1= request1.responseXML.getElementsByTagName("response")[0];
	var len = res1.getElementsByTagName("LOAN_CODE").length;	
	if(res1.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
		var l=document.getElementById("loantype").length;
		for(var k=0;k<l;k++){
			if(res1.getElementsByTagName("LOAN_TYPE")[0].firstChild.nodeValue==document.getElementById("loantype")[k].value){
				document.getElementById("loantype")[k].selected=true;
				//alert("va "+document.getElementById("loantype").value);
				break;
			}
			//document.getElementById("loantype")[k].value=res1.getElementsByTagName("LOAN_TYPE")[0].firstChild.nodeValue;			
		}		
		document.getElementById("eventName").value=res1.getElementsByTagName("EVENT_NAME")[0].firstChild.nodeValue;
		document.getElementById("eventDate").value=res1.getElementsByTagName("EVENT_DATE")[0].firstChild.nodeValue;
		document.getElementById("amountLoan").value=res1.getElementsByTagName("SANCTIONED_LOAN_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("poff").value=res1.getElementsByTagName("PRE_OFFICER_NAME")[0].firstChild.nodeValue;
		document.getElementById("poffsuf").value=res1.getElementsByTagName("PRE_OFFICER_SUFFIX")[0].firstChild.nodeValue;
		document.getElementById("poffdsg").value=res1.getElementsByTagName("PRE_OFFICER_DESIG")[0].firstChild.nodeValue;
		document.getElementById("spn").value=res1.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
		document.getElementById("sandate").value=res1.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
		document.getElementById("prd_sub").value=res1.getElementsByTagName("PROCEED_SUBJECT")[0].firstChild.nodeValue;
		document.getElementById("prd_ref").value=res1.getElementsByTagName("PROCEED_REFERENCE")[0].firstChild.nodeValue;
		document.getElementById("prd_ref1").value=res1.getElementsByTagName("REF_ADDL_PARA_1")[0].firstChild.nodeValue;
		document.getElementById("prd_ref2").value=res1.getElementsByTagName("REF_ADDL_PARA_2")[0].firstChild.nodeValue;
		document.getElementById("cpy2").value=res1.getElementsByTagName("COPY_TO")[0].firstChild.nodeValue;
		document.getElementById("samt").value=res1.getElementsByTagName("TOTAL_SANC_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("saname").value=res1.getElementsByTagName("SIGN_AUTHORITY_NAME")[0].firstChild.nodeValue;
		document.getElementById("sadesg").value=res1.getElementsByTagName("SIGN_AUTHORITY_DESIG")[0].firstChild.nodeValue;
		document.getElementById("evtdate").value=res1.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
		document.getElementById("hoacc").value=res1.getElementsByTagName("HEAD_OF_ACCT")[0].firstChild.nodeValue;
		document.getElementById("hoaccnm").value=res1.getElementsByTagName("ACCOUNT_HEAD_DESC")[0].firstChild.nodeValue;
		document.getElementById("drwoffdsg").value=res1.getElementsByTagName("DRAW_OFFICER_DESIG")[0].firstChild.nodeValue;
		document.getElementById("dofid").value=res1.getElementsByTagName("DRAW_OFFICE_ID")[0].firstChild.nodeValue;
		document.getElementById("dofnm").value=res1.getElementsByTagName("DRAW_OFFICER_NAME")[0].firstChild.nodeValue;
		document.getElementById("amount1").value=res1.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("period1").value=res1.getElementsByTagName("INSTALMENT1_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		document.getElementById("amount2").value=res1.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("period2").value=res1.getElementsByTagName("INSTALMENT2_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		document.getElementById("amount3").value=res1.getElementsByTagName("INSTALMENT3_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("period3").value=res1.getElementsByTagName("INSTALMENT3_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		document.getElementById("recYear").value=res1.getElementsByTagName("RECOVERY_STARTING_YEAR")[0].firstChild.nodeValue;
		var le=document.getElementById("recMonth");
		for(var s=0; s<le; s++){
			if(res1.getElementsByTagName("RECOVERY_STARTING_MONTH")[0].firstChild.nodeValue==document.getElementById("recMonth")[s].value){
				document.getElementById("recMonth")[s].selected=true;				
				break;
			}
		}
		subtotal1=parseInt(document.getElementById("amount1").value)*parseInt(document.getElementById("period1").value);
		document.getElementById("subtotal1").value=subtotal1;
		subtotal2=parseInt(document.getElementById("amount2").value)*parseInt(document.getElementById("period2").value);
		document.getElementById("subtotal2").value=subtotal2;
		subtotal3=parseInt(document.getElementById("amount3").value)*parseInt(document.getElementById("period3").value);
		document.getElementById("subtotal3").value=subtotal3;
		document.getElementById("totally").value=subtotal1+subtotal2+subtotal3;
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {		
		var ename=res1.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		var empname=res1.getElementsByTagName("LOAN_CODE")[i].firstChild.nodeValue;
		var loan_type=res1.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		var nam=res1.getElementsByTagName("EMPLOYEE_NAME")[i].firstChild.nodeValue;
		var event_name=res1.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;
		var from=res1.getElementsByTagName("OFFICE_ID")[i].firstChild.nodeValue;		
		var remarks=res1.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		var view=res1.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		if(remarks==null || remarks=='null'){
			remarks="";
		}else{
			remarks=res1.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		}
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var tdc=document.createElement("TD");
        var select1 = document.createElement("input");        
        select1.type = "checkbox";
        select1.name = "select";
        select1.id = "select";
        //select1.checked=true;
        select1.value=ename;       
		tdc.appendChild(select1);			
		tr.appendChild(tdc);
		var td = document.createElement("TD");
		var tide = document.createTextNode(empname);
		td.appendChild(tide);
		tr.appendChild(td);
		if (view == "FR") {
			document.getElementById('RCmdUpdate').disabled=true;
			document.getElementById('RCmdDelete').disabled=true;			
			select1.disabled=true;
		} else {
			document.getElementById('RCmdUpdate').disabled=false;
			document.getElementById('RCmdDelete').disabled=false;			
			select1.disabled=false;
		}				
		var td1 = document.createElement("TD");
		var tide = document.createTextNode(nam);
		td1.appendChild(tide);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(loan_type);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td2=document.createElement("TD");
		var tdfrom=document.createTextNode(event_name);
		td2.appendChild(tdfrom);
		tr.appendChild(td2);		
		var td5=document.createElement("TD");
		var tdnoday=document.createTextNode(from);
		td5.appendChild(tdnoday);
		tr.appendChild(td5);
		var td6=document.createElement("TD");
		var tdre=document.createTextNode(remarks);
		td6.appendChild(tdre);
		tr.appendChild(td6);
		tlist.appendChild(tr);
		seq++;		
	}
	}catch(err){
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}
}
var val1=0, val2=0,val3=0;
function caltotl1()
{
     val1=0,val2=0,val3=0;
     val1=document.bulkSanctionUpdate.amount1.value;
    val2= document.bulkSanctionUpdate.period1.value;
    if(val1!="" && val2!="")
        {
    val3=parseInt(val1)*parseInt(val2);
   document.bulkSanctionUpdate.subtotal1.value=val3;
   totalmake();
        }
    else
    	{
    	 document.bulkSanctionUpdate.subtotal1.value="";
    	 totalmake();
    	}
    
}

function caltotl3()
{
    val1=0,val2=0,val3=0;
     val1=document.bulkSanctionUpdate.amount3.value;
    val2= document.bulkSanctionUpdate.period3.value;
  
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.bulkSanctionUpdate.subtotal3.value=val3;
   totalmake();
    }
    else
	{
	 document.bulkSanctionUpdate.subtotal3.value="";
	 totalmake();
	}
}

function caltotl2()
{
    val1=0,val2=0,val3=0;
     val1=document.bulkSanctionUpdate.amount2.value;
    val2= document.bulkSanctionUpdate.period2.value;
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.bulkSanctionUpdate.subtotal2.value=val3;
   totalmake();
    }
    else
	{
	 document.bulkSanctionUpdate.subtotal2.value="";
	 totalmake();
	}
   
}
var val4=0;
function totalmake()
{
	val1=0,val2=0,val3=0,val4=0;
	val1=document.bulkSanctionUpdate.subtotal1.value;
	val2= document.bulkSanctionUpdate.subtotal2.value;
	val3= document.bulkSanctionUpdate.subtotal3.value;
  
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
   
   
   document.bulkSanctionUpdate.totally.value=val4;
          
     
   
}



function getTransport() {
	
var xmlhttp=null;
if (window.XMLHttpRequest)
{// code for IE7+, Firefox, Chrome, Opera, Safari
xmlhttp=new XMLHttpRequest();
}
else
{// code for IE6, IE5
xmlhttp=new ActiveXObject("Microsoft.XMLHTTP");
}
return xmlhttp;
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

	try{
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
//			alert(place_id[i]);	

		}

	}
	catch (errorObject) {
		alert(errorObject);

	}

}

function clearAll() {   
	document.bulkSanctionUpdate.bulkSanSlNO.selectedIndex = 0;
    document.bulkSanctionUpdate.loantype.selectedIndex = 0;    
    document.bulkSanctionUpdate.eventName.value = "";
    document.bulkSanctionUpdate.eventDate.value = "";
    document.bulkSanctionUpdate.amountLoan.value = "";    
    document.bulkSanctionUpdate.spn.value = "";
    document.bulkSanctionUpdate.sandate.value = "";
    document.bulkSanctionUpdate.samt.value = "";
    document.bulkSanctionUpdate.saname.value = "";
    document.bulkSanctionUpdate.sadesg.value = "";
    
    
    document.bulkSanctionUpdate.poff.value="";
    document.bulkSanctionUpdate.poffsuf.value="";
	document.bulkSanctionUpdate.poffdsg.value="";
	document.bulkSanctionUpdate.prd_sub.value="";
	document.bulkSanctionUpdate.prd_ref1.value="";
	document.bulkSanctionUpdate.prd_ref2.value="";
	document.bulkSanctionUpdate.cpy2.value="";
	document.bulkSanctionUpdate.evtdate.value="";
	document.bulkSanctionUpdate.prd_ref.value="";
	document.bulkSanctionUpdate.drwoffdsg.value="";
	document.bulkSanctionUpdate.hoacc.value="";
	document.bulkSanctionUpdate.dofid.value="";
	document.bulkSanctionUpdate.hoaccnm.value="";
	document.bulkSanctionUpdate.dofnm.value="";
	
	document.bulkSanctionUpdate.subtotal1.value="";
	document.bulkSanctionUpdate.subtotal2.value="";
	document.bulkSanctionUpdate.subtotal3.value="";
	document.bulkSanctionUpdate.totally.value="";

    document.bulkSanctionUpdate.amount1.value = "";
    document.bulkSanctionUpdate.amount2.value = "";
    document.bulkSanctionUpdate.amount3.value = "";
    document.bulkSanctionUpdate.period1.value = "";
    document.bulkSanctionUpdate.period2.value = "";
    document.bulkSanctionUpdate.period3.value = "";
    
    document.bulkSanctionUpdate.recYear.value = "";
    document.bulkSanctionUpdate.recMonth.value=0;
    document.bulkSanctionUpdate.rremarks.value = "";
    var theTable=document.getElementById('tblList');
	theTable.innerHTML="";    
    
    document.getElementById('RCmdUpdate').disabled = false;
    document.getElementById('RCmdDelete').disabled = false;
    document.getElementById('RCmdValidate').disabled = false;
   

}



function checknull_R(){
	if (document.getElementById("bulkSanSlNO").value=="select") {
		alert("Select The bulk sanction Id");
		return false;
	}
	if (document.bulkSanctionUpdate.laid.value == "select") {
		alert("Select The Loan Application Id");
		return false;
	}
	if (document.bulkSanctionUpdate.eid.value == "") {
		alert("Select The Employee Id");
		return false;
	}
	if (document.bulkSanctionUpdate.appldate.value == "") {
		alert("Select Date");
		return false;
	}	
	/*if(bulkstr.length==0){
		alert("Employees not added for this loan sanction");
		return false;
	}*/
	if (document.bulkSanctionUpdate.spn.value == ""){
		alert("Enter The Sanction Proceeding No.");
		return false;
	}
	if (document.bulkSanctionUpdate.sandate.value == "") {
		alert("Enter The Sanction Proceeding Date");
		return false;
	}
	if (document.bulkSanctionUpdate.samt.value == "") {
		alert("Enter The Amount Sanction");
		return false;
	}
	if (document.bulkSanctionUpdate.saname.value == "") {
		alert("Enter The Sanction Authority Name");
		return false;
	}
	if (document.bulkSanctionUpdate.sadesg.value == "") {
		alert("Enter The Sanction Authority Designation");
		return false;
	}	
	if(document.bulkSanctionUpdate.poff.value==""){
		alert("Enter The Pre Officer Name");
		return false;
	}
	if(document.bulkSanctionUpdate.poffsuf.value==""){
		alert("Enter The Pre Officer Suffix");
		return false;
	}
	if(document.bulkSanctionUpdate.poffdsg.value==""){
		alert("Enter The Pre Officer Designation");
		return false;
	}
	if(document.bulkSanctionUpdate.prd_sub.value==""){
		alert("Enter The Proceed Subject");
		return false;
	}
	if(document.bulkSanctionUpdate.cpy2.value==""){
		alert("Enter The Copy TO");
		return false;
	}
	if(document.bulkSanctionUpdate.evtdate.value==""){
		alert("Enter The Event Date.");
		return false;
	}
	if(document.bulkSanctionUpdate.prd_ref.value==""){
		alert("Enter The Proceed Reference");
		return false;
	}
	if(document.bulkSanctionUpdate.drwoffdsg.value==""){
		alert("Enter The Draw Officer Designation");
		return false;
	}
	if(document.bulkSanctionUpdate.hoacc.value==""){
		alert("Enter The Head of Account");
		return false;
	}
	if(document.bulkSanctionUpdate.dofid.value==""){
		alert("Enter The Draw Office Id");
		return false;
	}
	if (document.bulkSanctionUpdate.laid.value == "") {
		alert("Select The Loan Application Id");
		return false;
	}
	if (document.bulkSanctionUpdate.eid.value == "") {
		alert("Select The Employee Id");
		return false;
	}
	if (document.bulkSanctionUpdate.amount1.value == "") {
		alert("Enter The Installment Amount1");
		return false;
	}
	if (document.bulkSanctionUpdate.period1.value == "") {
		alert("Enter The Period1 in Month");
		return false;
	}
	if (document.bulkSanctionUpdate.amount2.value == "") {
		alert("Enter The Installment Amount2");
		return false;
	}
	if (document.bulkSanctionUpdate.period2.value == "") {
		alert("Enter The Period2 in Month");
		return false;
	}
	if (document.bulkSanctionUpdate.amount3.value == "") {
		alert("Enter The Installment Amount3");
		return false;
	}
	if (document.bulkSanctionUpdate.period3.value == "") {
		alert("Enter The Period3 in Month");
		return false;
	}
	if (document.bulkSanctionUpdate.recYear.value == "") {
		alert("Enter The Recovery Starting Year");
		return false;
	}

	//alert(document.bulkSanctionUpdate.samt.value+" "+document.bulkSanctionUpdate.loan_amt.value);

	if(parseInt(document.bulkSanctionUpdate.samt.value)!=parseInt(document.bulkSanctionUpdate.totally.value)) {	
		alert("The Total Proposed Recovery Amount is not matching with The Sanction Amount");

		return false;
	}

	return true;
}

//----------------------------

function callRServer(command, param) {
	var eventName=document.bulkSanctionUpdate.eventName.value;
	var eventDate=document.bulkSanctionUpdate.eventDate.value;
	var amountLoan=document.bulkSanctionUpdate.amountLoan.value;	
	var laid1=document.bulkSanctionUpdate.loantype.value;
	var sancproceedno=document.bulkSanctionUpdate.spn.value;
	var sancprocessdate=document.bulkSanctionUpdate.sandate.value;
	var proceedOffName=document.bulkSanctionUpdate.poff.value;
	var proceedOffSuffix=document.bulkSanctionUpdate.poffsuf.value;
	var proceedOffDesg=document.bulkSanctionUpdate.poffdsg.value;
	var proceedSub=document.bulkSanctionUpdate.prd_sub.value;	
	var prd_ref=document.bulkSanctionUpdate.prd_ref.value;
	var prd_ref1=document.bulkSanctionUpdate.prd_ref1.value;
	var prd_ref2=document.bulkSanctionUpdate.prd_ref2.value;
	var cpy2=document.bulkSanctionUpdate.cpy2.value;
	var samt=document.bulkSanctionUpdate.samt.value;
	var saname=document.bulkSanctionUpdate.saname.value;
	var sadesg=document.bulkSanctionUpdate.sadesg.value;
	var evtdt=document.bulkSanctionUpdate.evtdate.value;
	var hoa=document.bulkSanctionUpdate.hoacc.value;
	var Doffdsg=document.bulkSanctionUpdate.drwoffdsg.value;	
	var Doffid=document.bulkSanctionUpdate.dofid.value;
	var dofnm=document.bulkSanctionUpdate.dofnm.value;
	var amt1=document.bulkSanctionUpdate.amount1.value;
	var amt2=document.bulkSanctionUpdate.amount2.value ;
	var amt3=document.bulkSanctionUpdate.amount3.value;	
	var prd1=document.getElementById("period1").value;
	var prd2= document.getElementById("period2").value;
	var prd3= document.getElementById("period3").value;
	var recyr=document.getElementById("recYear").value;
	var recmonth=document.getElementById("recMonth").value;
	var rremarks=document.getElementById("rremarks").value;	
	var bulkslNO=document.getElementById("bulkSanSlNO").value;
	for(var i=0; i<document.getElementById('tblList').rows.length; i++){
		//alert("checked "+document.getElementById('tblList').rows[i].cells[0].childNodes[0].checked);
		if(document.getElementById('tblList').rows[i].cells[0].childNodes[0].checked==true){			
			bulkstr+=document.getElementById('tblList').rows[i].cells[1].childNodes[0].data+"_"
					+document.getElementById('tblList').rows[i].cells[2].childNodes[0].data+"_"
					+document.getElementById('tblList').rows[i].cells[3].childNodes[0].data+"_"
					+document.getElementById('tblList').rows[i].cells[4].childNodes[0].data+"_"
					+document.getElementById('tblList').rows[i].cells[5].childNodes[0].data+"_";					
			bulkstr+="|";
		}
		
	}
	if (command == "Update") {
		//viewDetails();
		//var flag = checknull_R();
		var flag = true;
		if(flag||bulkstr.length!=0){			
			var req = getTransport();
			url1 = "../../../../HRM_loan_bulkSanction?command=edit"+"&array="+bulkstr+"&bulkslNO="+bulkslNO+"&eventName="+eventName+"&eventDate="+eventDate+"&sancproceedno="+sancproceedno
			+"&sancprocessdate="+sancprocessdate+"&prd1="+prd1+"&prd2="+prd2+"&prd3="+prd3+"&recyr="+recyr+"&recmonth="+recmonth+"&rremarks="+rremarks
			+"&samt="+samt+"&saname="+saname+"&sadesg="+sadesg+"&amountLoan="+amountLoan+"&preoffname="+proceedOffName
			+"&presuf="+proceedOffSuffix+"&preoffdesg="+proceedOffDesg+"&prd_Sub="+proceedSub+"&prd_ref1="+prd_ref1+ "&prd_ref2="+prd_ref2
			+"&cpy2="+cpy2+"&evtdt="+evtdt+"&prd_ref="+prd_ref+"&doffdsg="+Doffdsg+"&hoa="+hoa+"&doffid="+Doffid+"&amount1="+amt1+"&amount2="+amt2
			+"&amount3="+amt3+"&prd1="+prd1+"&prd2="+prd2+"&prd3="+prd3+"&recyr="+recyr+"&recmonth="+recmonth+"&loanType="+laid1+"&dofnm="+dofnm;			
			//url1="../../../../HRM_loan_bulkSanction?command=RAdd"+"&array="+bulkstr;
			req.open("GET", url1, true);
			req.onreadystatechange = function() {			
			if (req.readyState == 4) {
				if (req.status == 200) {
					processResponse(req);
				}
			}
		};	
		req.send(null);
		}else{
			alert("Employee not selected");
		}

	}
	if (command == "Delete") {
		var req = getTransport();
		url = "../../../../HRM_loan_bulkSanction?command=Delete&bulkslNO="+bulkslNO;
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			if (req.readyState == 4){
				if (req.status == 200){
					processResponse(req);
				}
			}
		};
		req.send(null);
	}

	else if (command == "Get") {
		callServer('Get', 'null');
	}
	else if (command == "Validate") {		
		//var flag = checknull_R();
		//viewDetails();
		var flag=true;
		if(flag){
			var req = getTransport();
			url = "../../../../HRM_loan_bulkSanction?command=validate&loanType="+laid1+"&array="+bulkstr+"&bulkslNO="+bulkslNO;				
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				if (req.readyState == 4) {			
					if (req.status == 200) {
						processResponse(req);
				}
		}
	};
	req.send(null);
	}
}
	
}
function getLoan()
{
	//clearAll();
	 var eid1 = document.bulkSanctionUpdate.eid.value;
	url= "../../../../HRM_loan_bulkSanctionUpdate?command=GetLoan&eid="+eid1;
	//alert(url);
	var req1 = getTransport();
	req1.open("GET",url, true);
	req1.onreadystatechange = function() {
		if (req1.readyState == 4) {
			if (req1.status == 200) {
				var baseResponse = req1.responseXML.getElementsByTagName("response")[0];
				var res=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
			 	if(res=="success"){
			 		var len1=baseResponse.getElementsByTagName('LOAN_CODE').length;
			 		var select=document.getElementById("laid");
			 		listOpt=document.createElement("option");
					select.length=0;
					select.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";	
					for(var i=0; i<len1; i++){
						listOpt=document.createElement("option");
						select.appendChild(listOpt);
						listOpt.text=baseResponse.getElementsByTagName("LOAN_CODE")[i].firstChild.nodeValue;						
					}
			 	}else{
				 	alert("There is No Loan Details For This Employee");
				 	//clearAll();
				 	return false;
				}				
			}
		}
	};	
	req1.send(null);
	
}

function Exit() {
	self.close();
}



function processResponse(req) {
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);	
}
var checkflag = false;
function updateResponse(response) {
	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;	
	if (res=="success") {		
		//clearAll();
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="update"){
			if(flag=="update"){
				alert("Records Updated Successfully");
			}else if(flag=="notupdate"){
				alert("Updation fail please check your data");
			}
			clearAll();			
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "validate") {			
			if(flag=="yesvalidate"){
				alert("Records Validated Successfully");				
			}else if(flag=="notvalidate"){
				alert("Validate process is fail please check your data");				
			}
			clearAll();
			//callServer('Get', 'null');
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			if(flag=="yesdelete"){
				document.bulkSanctionUpdate.bulkSanSlNO.length=1;
				alert("Records Deleted Successfully");
			}else if(flag=="notdelete"){
				alert("Delete process is fail please check your data");
			}			
			clearAll();
		}
	}else{
		alert("Process failure");
	}

}
var request1="";
function getLoanUpdate(){	
	var loanId=document.getElementById("bulkSanSlNO").value;
	if(loanId=="select"){
		alert("Select bulk sanction Id");
		clearAll();
	}else{
		url= "../../../../HRM_loan_bulkSanction?command=getLoanUpdate&loanId="+loanId;
		request1=getTransport();
		request1.open("GET",url, true);
		request1.onreadystatechange=function(){
			responseLoan(request1);
		};
		request1.send(null);
	}
}
var statusflag=false;
function responseLoan(request){
	if (request.readyState == 4){
		if (request.status == 200){	        	        	
	          	changepagesize();
				//changepage();
				statusflag=true;
		}
	}
}
var request2="";
function vgetLoanUpdate(){	
	var loanId=document.getElementById("bulkSanSlNO").value;
	if(loanId=="select"){
		alert("Select bulk sanction Id");
		clearAll();
	}else{
		url= "../../../../HRM_loan_bulkSanction?command=getLoanUpdate&loanId="+loanId;
		request2=getTransport();
		request2.open("GET",url, true);
		request2.onreadystatechange=function(){
			vresponseLoan(request2);
		};
		request2.send(null);
	}
}
var sstatusflag=false;
function vresponseLoan(request){
	if (request.readyState == 4){
		if (request.status == 200){	        	        	
	          	vchangepagesize();
				//changepage();
				sstatusflag=true;
		}
	}
}
function clear(){
	document.bulkSanctionUpdate.eid.value = "";
    document.bulkSanctionUpdate.ename.value = "";    
    document.bulkSanctionUpdate.edesg.value = "";
    document.bulkSanctionUpdate.laid.selectedIndex = 0;
    document.bulkSanctionUpdate.laid.length=1;
    document.bulkSanctionUpdate.appldate.value = "";
    document.bulkSanctionUpdate.remarks.value = "";
}
function addRow() {
	var theTable= document.getElementById('tblList');					
	var newCell;	                 
	//alert("val "+loan_type+ename+empname+designation+officeid+remarks);
	var nowData = [ename,loan_type, empname, ename, designation, officeid, remarks];	                            
	var newCell1;
	var newRow = theTable.insertRow(1);
	//  for (var i = 0; i < nowData.length; i++) {	
	                   //newCell1 = newRow.insertCell(i);
	                   //newCell1.innerHTML = nowData[i];
	                   //bulkstr+=nowData[i]+"_";
	                   //array.push(nowData[i]);	                                
	       // }
	  // bulkstr+="|";	                                                        
	  //theTable.innerHTML="";          
}
function deleteRow() {
    try {
        var table = document.getElementById('tblList');
        var rowCount = table.rows.length;
        for(var i=0; i<rowCount; i++) {
            var row = table.rows[i];           
            var chkbox = row.cells[0];
            if(null != chkbox && false == chkbox.checked) {
                  if(rowCount <= 1) {
                      alert("Cannot delete all the rows.");
                      break;
                   }
                  table.deleteRow(i);
                  rowCount--;
                  i--;
              } 
           }
      }catch(e) {
          alert(e);
      }
}
function vchangepagesize() {	
	pagesize = document.getElementById("cmbpagination").value;
	var res=request2.responseXML.getElementsByTagName("response")[0];
	var len = res.getElementsByTagName("LOAN_CODE").length;
	var cmbpage = document.getElementById("cmbpage");	
	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject) {
			cmbpage.add(option, null);
		}
	}
	vchangepage();

}
function vchangepage() {
	var subtotal1=0,subtotal2=0,subtotal3=0;
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var res1= request2.responseXML.getElementsByTagName("response")[0];
	var len = res1.getElementsByTagName("LOAN_CODE").length;	
	if(res1.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
		var l=document.getElementById("loantype").length;
		for(var k=0;k<l;k++){
			if(res1.getElementsByTagName("LOAN_TYPE")[0].firstChild.nodeValue==document.getElementById("loantype")[k].value){
				document.getElementById("loantype")[k].selected=true;
				//alert("va "+document.getElementById("loantype").value);
				break;
			}
			//document.getElementById("loantype")[k].value=res1.getElementsByTagName("LOAN_TYPE")[0].firstChild.nodeValue;			
		}		
		document.getElementById("eventName").value=res1.getElementsByTagName("EVENT_NAME")[0].firstChild.nodeValue;
		document.getElementById("eventDate").value=res1.getElementsByTagName("EVENT_DATE")[0].firstChild.nodeValue;
		document.getElementById("amountLoan").value=res1.getElementsByTagName("SANCTIONED_LOAN_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("poff").value=res1.getElementsByTagName("PRE_OFFICER_NAME")[0].firstChild.nodeValue;
		document.getElementById("poffsuf").value=res1.getElementsByTagName("PRE_OFFICER_SUFFIX")[0].firstChild.nodeValue;
		document.getElementById("poffdsg").value=res1.getElementsByTagName("PRE_OFFICER_DESIG")[0].firstChild.nodeValue;
		document.getElementById("spn").value=res1.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
		document.getElementById("sandate").value=res1.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
		document.getElementById("prd_sub").value=res1.getElementsByTagName("PROCEED_SUBJECT")[0].firstChild.nodeValue;
		document.getElementById("prd_ref").value=res1.getElementsByTagName("PROCEED_REFERENCE")[0].firstChild.nodeValue;
		document.getElementById("prd_ref1").value=res1.getElementsByTagName("REF_ADDL_PARA_1")[0].firstChild.nodeValue;
		document.getElementById("prd_ref2").value=res1.getElementsByTagName("REF_ADDL_PARA_2")[0].firstChild.nodeValue;
		document.getElementById("cpy2").value=res1.getElementsByTagName("COPY_TO")[0].firstChild.nodeValue;
		document.getElementById("samt").value=res1.getElementsByTagName("TOTAL_SANC_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("saname").value=res1.getElementsByTagName("SIGN_AUTHORITY_NAME")[0].firstChild.nodeValue;
		document.getElementById("sadesg").value=res1.getElementsByTagName("SIGN_AUTHORITY_DESIG")[0].firstChild.nodeValue;
		document.getElementById("evtdate").value=res1.getElementsByTagName("SANC_PROC_DATE")[0].firstChild.nodeValue;
		document.getElementById("hoacc").value=res1.getElementsByTagName("HEAD_OF_ACCT")[0].firstChild.nodeValue;
		document.getElementById("hoaccnm").value=res1.getElementsByTagName("ACCOUNT_HEAD_DESC")[0].firstChild.nodeValue;
		document.getElementById("drwoffdsg").value=res1.getElementsByTagName("DRAW_OFFICER_DESIG")[0].firstChild.nodeValue;
		document.getElementById("dofid").value=res1.getElementsByTagName("DRAW_OFFICE_ID")[0].firstChild.nodeValue;
		document.getElementById("dofnm").value=res1.getElementsByTagName("DRAW_OFFICER_NAME")[0].firstChild.nodeValue;
		document.getElementById("amount1").value=res1.getElementsByTagName("INSTALMENT1_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("period1").value=res1.getElementsByTagName("INSTALMENT1_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		document.getElementById("amount2").value=res1.getElementsByTagName("INSTALMENT2_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("period2").value=res1.getElementsByTagName("INSTALMENT2_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		document.getElementById("amount3").value=res1.getElementsByTagName("INSTALMENT3_AMOUNT")[0].firstChild.nodeValue;
		document.getElementById("period3").value=res1.getElementsByTagName("INSTALMENT3_PERIOD_IN_MTHS")[0].firstChild.nodeValue;
		document.getElementById("recYear").value=res1.getElementsByTagName("RECOVERY_STARTING_YEAR")[0].firstChild.nodeValue;
		var le=document.getElementById("recMonth");		
		for(var s=0; s<le; s++){
			if(res1.getElementsByTagName("RECOVERY_STARTING_MONTH")[0].firstChild.nodeValue==document.getElementById("recMonth")[s].value){
				document.getElementById("recMonth")[s].selected=true;				
				break;
			}
		}		
		subtotal1=parseInt(document.getElementById("amount1").value)*parseInt(document.getElementById("period1").value);
		document.getElementById("subtotal1").value=subtotal1;
		subtotal2=parseInt(document.getElementById("amount2").value)*parseInt(document.getElementById("period2").value);
		document.getElementById("subtotal2").value=subtotal2;
		subtotal3=parseInt(document.getElementById("amount3").value)*parseInt(document.getElementById("period3").value);
		document.getElementById("subtotal3").value=subtotal3;
		document.getElementById("totally").value=subtotal1+subtotal2+subtotal3;
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {		
		var ename=res1.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		var empname=res1.getElementsByTagName("LOAN_CODE")[i].firstChild.nodeValue;
		var loan_type=res1.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		var nam=res1.getElementsByTagName("EMPLOYEE_NAME")[i].firstChild.nodeValue;
		var event_name=res1.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;
		var from=res1.getElementsByTagName("OFFICE_ID")[i].firstChild.nodeValue;		
		var remarks=res1.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		var view=res1.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		if(remarks==null || remarks=='null'){
			remarks="";
		}else{
			remarks=res1.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		}
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var tdc=document.createElement("TD");
        var select1 = document.createElement("input");        
        select1.type = "checkbox";
        select1.name = "select";
        select1.id = "select";
        select1.checked=true;
        select1.value=ename;       
		tdc.appendChild(select1);			
		tr.appendChild(tdc);
		var td = document.createElement("TD");
		var tide = document.createTextNode(empname);
		td.appendChild(tide);
		tr.appendChild(td);		
		if (view == "FR") {			
			document.getElementById('RCmdValidate').disabled=true;
			select1.disabled=true;
		} else {			
			document.getElementById('RCmdValidate').disabled=false;
			select1.disabled=true;
			//select1.disabled=false;
		}		
		var td1 = document.createElement("TD");
		var tide = document.createTextNode(nam);
		td1.appendChild(tide);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(loan_type);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td2=document.createElement("TD");
		var tdfrom=document.createTextNode(event_name);
		td2.appendChild(tdfrom);
		tr.appendChild(td2);		
		var td5=document.createElement("TD");
		var tdnoday=document.createTextNode(from);
		td5.appendChild(tdnoday);
		tr.appendChild(td5);
		var td6=document.createElement("TD");
		var tdre=document.createTextNode(remarks);
		td6.appendChild(tdre);
		tr.appendChild(td6);
		tlist.appendChild(tr);
		seq++;		
	}
	}catch(err){
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}
}