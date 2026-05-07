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



var val1=0, val2=0,val3=0;
function caltotl1()
{
     val1=0,val2=0,val3=0;
     val1=document.bulkSanction.amount1.value;
    val2= document.bulkSanction.period1.value;
    if(val1!="" && val2!="")
        {
    val3=parseInt(val1)*parseInt(val2);
   document.bulkSanction.subtotal1.value=val3;
   totalmake();
        }
    else
    	{
    	 document.bulkSanction.subtotal1.value="";
    	 totalmake();
    	}
    
}

function caltotl3()
{
    val1=0,val2=0,val3=0;
     val1=document.bulkSanction.amount3.value;
    val2= document.bulkSanction.period3.value;
  
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.bulkSanction.subtotal3.value=val3;
   totalmake();
    }
    else
	{
	 document.bulkSanction.subtotal3.value="";
	 totalmake();
	}
}

function caltotl2()
{
    val1=0,val2=0,val3=0;
     val1=document.bulkSanction.amount2.value;
    val2= document.bulkSanction.period2.value;
    if(val1!="" && val2!="")
    {
    val3=parseInt(val1)*parseInt(val2);
   document.bulkSanction.subtotal2.value=val3;
   totalmake();
    }
    else
	{
	 document.bulkSanction.subtotal2.value="";
	 totalmake();
	}
   
}
var val4=0;
function totalmake()
{
	val1=0,val2=0,val3=0,val4=0;
	val1=document.bulkSanction.subtotal1.value;
	val2= document.bulkSanction.subtotal2.value;
	val3= document.bulkSanction.subtotal3.value;
  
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
   
   
   document.bulkSanction.totally.value=val4;
          
     
   
}



function getTransport(){	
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
var loan_type="",ename="",empname="",designation="",officeid="",remarks="";
function changepagesize() {	
	pagesize = document.getElementById("cmbpagination").value;
	var res=request1.responseXML.getElementsByTagName("response")[0];
	var len = res.getElementsByTagName("LOAN_ID").length;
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
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var res1= request1.responseXML.getElementsByTagName("response")[0];
	var len = res1.getElementsByTagName("LOAN_ID").length;	
	if(res1.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{		
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;		
	try{		
	for ( var i = ll; i < ul; i++) {		
 		loan_type=res1.getElementsByTagName("LOAN_ID")[i].firstChild.nodeValue; 		
		ename=res1.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;		
		empname=res1.getElementsByTagName("EMPLOYEE_NAME")[i].firstChild.nodeValue;		
		designation=res1.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;		
		officeid=res1.getElementsByTagName("OFFICE_ID")[i].firstChild.nodeValue;		
		remarks=res1.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;		
		var view=res1.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;		
		if(remarks==null || remarks=='null'){
			remarks="";
		}else{
			remarks=res1.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		}		
		var tr=document.createElement("TR");
		tr.id = seq;
		var tdc=document.createElement("TD");
        var select1 = document.createElement("input");        
        //var url = "javascript:viewDetails('" + ename + "')";
        select1.type = "checkbox";
        select1.name = "select";
        select1.id = "select";
        select1.value=ename;        
        /*select1.addEventListener('click',function (e) {
        		viewDetails(ename);
        	},true);*/
		tdc.appendChild(select1);			
		tr.appendChild(tdc);
		var td=document.createElement("TD");
		var tdlon=document.createTextNode(loan_type);
		td.appendChild(tdlon);
		tr.appendChild(td);
		var td1 = document.createElement("TD");
		var tide = document.createTextNode(empname);
		td1.appendChild(tide);
		tr.appendChild(td1);		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(ename);
		td4.appendChild(tides);
		tr.appendChild(td4);
		var td2=document.createElement("TD");
		var tdfrom=document.createTextNode(designation);
		td2.appendChild(tdfrom);
		tr.appendChild(td2);		
		var td5=document.createElement("TD");
		var tdnoday=document.createTextNode(officeid);
		td5.appendChild(tdnoday);
		tr.appendChild(td5);
		var tdr=document.createElement("TD");
		var tdre=document.createTextNode(remarks);
		tdr.appendChild(tdre);
		tr.appendChild(tdr);
		tlist.appendChild(tr);
		//addRow(loan_type,ename,empname,designation,officeid,remarks);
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
		
	document.bulkSanction.loantype.selectedIndex = 0;    
    document.bulkSanction.eventName.value = "";
    document.bulkSanction.eventDate.value = "";
    document.bulkSanction.amountLoan.value = "";    
    document.bulkSanction.spn.value = "";
    document.bulkSanction.sandate.value = "";
    document.bulkSanction.samt.value = "";
    document.bulkSanction.saname.value = "";
    document.bulkSanction.sadesg.value = "";
    
    
    document.bulkSanction.poff.value="";
    document.bulkSanction.poffsuf.value="";
	document.bulkSanction.poffdsg.value="";
	document.bulkSanction.prd_sub.value="";
	document.bulkSanction.prd_ref1.value="";
	document.bulkSanction.prd_ref2.value="";
	document.bulkSanction.cpy2.value="";
	document.bulkSanction.evtdate.value="";
	document.bulkSanction.prd_ref.value="";
	document.bulkSanction.drwoffdsg.value="";
	document.bulkSanction.hoacc.value="";
	document.bulkSanction.dofid.value="";
	document.bulkSanction.hoaccnm.value="";
	document.bulkSanction.dofnm.value="";
	
	document.bulkSanction.subtotal1.value="";
	document.bulkSanction.subtotal2.value="";
	document.bulkSanction.subtotal3.value="";
	document.bulkSanction.totally.value="";

    document.bulkSanction.amount1.value = "";
    document.bulkSanction.amount2.value = "";
    document.bulkSanction.amount3.value = "";
    document.bulkSanction.period1.value = "";
    document.bulkSanction.period2.value = "";
    document.bulkSanction.period3.value = "";
    
    document.bulkSanction.recYear.value = "";
    document.bulkSanction.recMonth.value=0;
    document.bulkSanction.rremarks.value = "";
    var theTable=document.getElementById('tblList');
	theTable.innerHTML="";
    
    document.getElementById('RCmdAdd').disabled = false;
    document.getElementById('RCCmdUpdate').disabled = true;
    document.getElementById('RCmdDelete').disabled = true;
    document.getElementById('RCCmdValidate').disabled = true;
   

}



function checknull_R(){
	if (document.bulkSanction.loantype.value == "select") {
		alert("Select loan type");
		return false;
	}
	if (document.bulkSanction.eventName.value=="") {
		alert("Enter event name");
		return false;
	}
	if (document.bulkSanction.eventDate.value=="") {
		alert("Enter event date");
		return false;
	}
	if (document.bulkSanction.amountLoan.value == "") {
		alert("Enter the amount");
		return false;
	}		
	if(bulkstr.length==0 || bulkstr==""){
		alert("Employees not added for this loan sanction");
		return false;
	}
	if (document.bulkSanction.spn.value == ""){
		alert("Enter The Sanction Proceeding No.");
		return false;
	}
	if (document.bulkSanction.sandate.value == "") {
		alert("Enter The Sanction Proceeding Date");
		return false;
	}
	if (document.bulkSanction.samt.value == "") {
		alert("Enter The Amount Sanction");
		return false;
	}
	if (document.bulkSanction.saname.value == "") {
		alert("Enter The Sanction Authority Name");
		return false;
	}
	if (document.bulkSanction.sadesg.value == "") {
		alert("Enter The Sanction Authority Designation");
		return false;
	}	
	if(document.bulkSanction.poff.value==""){
		alert("Enter The Pre Officer Name");
		return false;
	}
	if(document.bulkSanction.poffsuf.value==""){
		alert("Enter The Pre Officer Suffix");
		return false;
	}
	if(document.bulkSanction.poffdsg.value==""){
		alert("Enter The Pre Officer Designation");
		return false;
	}
	if(document.bulkSanction.prd_sub.value==""){
		alert("Enter The Proceed Subject");
		return false;
	}
	if(document.bulkSanction.cpy2.value==""){
		alert("Enter The Copy TO");
		return false;
	}
	if(document.bulkSanction.evtdate.value==""){
		alert("Enter The Event Date.");
		return false;
	}
	if(document.bulkSanction.prd_ref.value==""){
		alert("Enter The Proceed Reference");
		return false;
	}
	if(document.bulkSanction.drwoffdsg.value==""){
		alert("Enter The Draw Officer Designation");
		return false;
	}
	if(document.bulkSanction.hoacc.value==""){
		alert("Enter The Head of Account");
		return false;
	}
	if(document.bulkSanction.dofid.value==""){
		alert("Enter The Draw Office Id");
		return false;
	}	
	if (document.bulkSanction.amount1.value == "") {
		alert("Enter The Installment Amount1");
		return false;
	}
	if (document.bulkSanction.period1.value == "") {
		alert("Enter The Period1 in Month");
		return false;
	}
	if (document.bulkSanction.amount2.value == "") {
		alert("Enter The Installment Amount2");
		return false;
	}
	if (document.bulkSanction.period2.value == "") {
		alert("Enter The Period2 in Month");
		return false;
	}
	if (document.bulkSanction.amount3.value == "") {
		alert("Enter The Installment Amount3");
		return false;
	}
	if (document.bulkSanction.period3.value == "") {
		alert("Enter The Period3 in Month");
		return false;
	}
	if (document.bulkSanction.recYear.value == "") {
		alert("Enter The Recovery Starting Year");
		return false;
	}
	if (parseInt(document.bulkSanction.samt.value)>parseInt(document.bulkSanction.amountLoan.value) ) {
		alert("The Amount Sanction is higher than Applied Loan Amount");
		return false;
	}

	//alert(document.bulkSanction.samt.value+" "+document.bulkSanction.loan_amt.value);

	if(parseInt(document.bulkSanction.samt.value)!=parseInt(document.bulkSanction.totally.value)) {	
		alert("The Total Proposed Recovery Amount is not matching with The Sanction Amount");

		return false;
	}

	return true;
}

//----------------------------

function callRServer(command, param) {	
	var eventName=document.bulkSanction.eventName.value;
	var eventDate=document.bulkSanction.eventDate.value;
	var amountLoan=document.bulkSanction.amountLoan.value;	
	var laid1=document.bulkSanction.loantype.value;
	var sancproceedno=document.bulkSanction.spn.value;
	var sancprocessdate=document.bulkSanction.sandate.value;
	var proceedOffName=document.bulkSanction.poff.value;
	var proceedOffSuffix=document.bulkSanction.poffsuf.value;
	var proceedOffDesg=document.bulkSanction.poffdsg.value;
	var proceedSub=document.bulkSanction.prd_sub.value;	
	var prd_ref=document.bulkSanction.prd_ref.value;
	var prd_ref1=document.bulkSanction.prd_ref1.value;
	var prd_ref2=document.bulkSanction.prd_ref2.value;
	var cpy2=document.bulkSanction.cpy2.value;
	var samt=document.bulkSanction.samt.value;
	var saname=document.bulkSanction.saname.value;
	var sadesg=document.bulkSanction.sadesg.value;
	var evtdt=document.bulkSanction.evtdate.value;
	var hoa=document.bulkSanction.hoacc.value;
	var Doffdsg=document.bulkSanction.drwoffdsg.value;	
	var Doffid=document.bulkSanction.dofid.value;
	var dofnm=document.bulkSanction.dofnm.value;
	var amt1=document.bulkSanction.amount1.value;
	var amt2=document.bulkSanction.amount2.value ;
	var amt3=document.bulkSanction.amount3.value;	
	var prd1=document.getElementById("period1").value;
	var prd2= document.getElementById("period2").value;
	var prd3= document.getElementById("period3").value;
	var recyr=document.getElementById("recYear").value;
	var recmonth=document.getElementById("recMonth").value;
	var rremarks=document.getElementById("rremarks").value;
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
	if (command == "Add") {		
		//viewDetails();
		var flag = checknull_R();
		//alert("flag "+flag);
		if(flag){
			var req = getTransport();
			//alert("bulkstr "+bulkstr);
			url1 = "../../../../HRM_loan_bulkSanction?command=RAdd"+"&array="+bulkstr+"&eventName="+eventName+"&eventDate="+eventDate+"&sancproceedno="+sancproceedno
			+"&sancprocessdate="+sancprocessdate+"&prd1="+prd1+"&prd2="+prd2+"&prd3="+prd3+"&recyr="+recyr+"&recmonth="+recmonth+"&rremarks="+rremarks
			+"&samt="+samt+"&saname="+saname+"&sadesg="+sadesg+"&remarks="+remarks+"&amountLoan="+amountLoan+"&preoffname="+proceedOffName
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
		}

	}

	
}
function getLoan()
{
	//clearAll();
	 var eid1 = document.bulkSanction.eid.value;
	url= "../../../../HRM_loan_bulkSanction?command=GetLoan&eid="+eid1;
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
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue=="add"){
			if(flag=="new"){
				alert("Records Added Successfully");
				clearAll();
			}else if(flag=="already"){
				var len=response.getElementsByTagName("name").length;
				var name="";
				for(var i=0; i<len; i++){
					name+=response.getElementsByTagName("name")[i].firstChild.nodeValue+" ";
				}
				alert(name+" These employees are already got loan for this year ");
				clearAll();
			}
			return;			
		}else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			clearAll();
			//callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			clearAll();
			//callServer('Get', 'null');
		}

		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
		}
	}else if (res=="Notadded") {
		alert("Data already added");
		clearAll();
		return;
	}else{
		alert("Process failure");
		clearAll();
	}

}
var request1="";
function checkLoan(){
	var loantype=document.getElementById("loantype").value;	
	url= "../../../../HRM_loan_bulkSanction?command=checkLoan&loantype="+loantype;
	request1=getTransport();
	request1.open("GET",url, true);
	request1.onreadystatechange=function(){		
		responseLoan(request1);
	};
	request1.send(null);
}
var statusflag=false;
function responseLoan(re){
	if (re.readyState == 4) {
		if (re.status == 200) {				
				changepagesize();
				statusflag=true;						
		}
	}
}
function clear(){
	document.bulkSanction.eid.value = "";
    document.bulkSanction.ename.value = "";    
    document.bulkSanction.edesg.value = "";
    document.bulkSanction.laid.selectedIndex = 0;
    document.bulkSanction.laid.length=1;
    document.bulkSanction.appldate.value = "";
    document.bulkSanction.remarks.value = "";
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
             //var chkbox = row.cells[0].childNodes[0];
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
setDatEven=function(){
	document.getElementById('evtdate').value=document.getElementById('eventDate').value;
};
