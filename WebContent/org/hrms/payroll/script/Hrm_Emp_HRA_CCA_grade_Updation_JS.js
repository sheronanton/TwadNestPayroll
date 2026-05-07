var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var from=new Array();
var todate=new Array();
var rep_breakup=new Array();
var emp_data=new Array();
var pay_sub_id="";
var textboxid="";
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

function getsubgroup_new(){
	//alert("Hai");
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
    
    document.getElementById("pay_subgroup_id").selectedIndex=0;
//    document.getElementById("txtEmployeeid").value="";
//	  document.getElementById("emp_name").value="";
//	    document.getElementById("desg_name").value="";
		var san_emp=document.getElementById("san_emp");
	    var child=san_emp.childNodes;
	    for(var c=child.length-1;c>0;c--)
	    {
	    	san_emp.removeChild(child[c]);
	    }
var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	    	hraResponse(req);
	    };
	    req.send(null);
}

function vali(){
	if(document.getElementById("inc_quarter").value=="" || document.getElementById("inc_quarter").length==0){
		alert("select Increment Quarter");
		return false;
	}
	else if(document.getElementById("san_pro_no").value=="" || document.getElementById("san_pro_no").length==0){
		alert("Enter Sanction Proceeding No");
		return false;
	}
	else if(document.getElementById("san_pro_date").value=="" || document.getElementById("san_pro_date").length==0){
		alert("Enter Sanction Proceeding Date");
		return false;
	}
	else 
		return true;
}

function hraResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
			
		{		
			alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	             //alert(command);
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	clear_alldata();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");	   
	            	    	clear_alldata();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	             
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
	              else if(command=="GetHraValue")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=='success')
	            	    {
	            		 
	            		 var hracodevalue= baseresponse.getElementsByTagName("hra_value")[0].firstChild.nodeValue;
	            		 
	            		  document.getElementById(textboxid).value=hracodevalue;
	            		 
	            	    }

	              }
	              else if(command=="GetCca")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=='success')
	            	    {
	            		 var ccacodevalue= baseresponse.getElementsByTagName("cca_value")[0].firstChild.nodeValue;
	            		  document.getElementById(textboxid).value=ccacodevalue;
	            		 
	            	    }

	              }
	              else if(command=="getEmployee"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //alert(flag);
	            	  pay_sub_id="";
	            	  if(flag=="success"){
	            		  var EMPLOYEE_ID=baseresponse.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
	            		  var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
	            		  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	              		  var PAY_BILL_GROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_GROUP_ID")[0].firstChild.nodeValue;
	              		  var PAY_BILL_SUBGROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_SUBGROUP_ID")[0].firstChild.nodeValue;
	            		  document.getElementById("txtEmployeeid").value=EMPLOYEE_ID;
	            		    document.getElementById("emp_name").value=emp_name;
	            		    document.getElementById("desg_name").value=DESIGNATION;
	            		    document.getElementById("pay_group_id").value=PAY_BILL_GROUP_ID;
	            		    pay_sub_id=PAY_BILL_SUBGROUP_ID;
	            		    getsubgroup_new();
	            		 // getBreakupdetails();
	            	  }
	            	  else{
	            		  
	            		  
	            		    var emp_id=document.getElementById("txtEmployeeid").value;
	            		    var office_id=document.getElementById("cmbOffice_code").value;
	            		    var syear=document.getElementById("syear").value;
	            		    var smonth=document.getElementById("smonth").value;
	            		  
	            		  getEmployeeDetails(emp_id,office_id,syear,smonth);
//	            		  alert("Employee Id not belongs to this paybill group id");
//	            		  document.getElementById("txtEmployeeid").value="";
//	            		  document.getElementById("emp_name").value="";
//	            		    document.getElementById("desg_name").value="";
//	            		    document.getElementById("pay_group_id").selectedIndex=0;
//	            		    document.getElementById("pay_subgroup_id").selectedIndex=0;
//	            			var san_emp=document.getElementById("san_emp");
//	            		    var child=san_emp.childNodes;
//	            		    for(var c=child.length-1;c>0;c--)
//	            		    {
//	            		    	san_emp.removeChild(child[c]);
//	            		    }
//	            		  return false;
	            	  }
	              }
	              else if(command=="breakupdetails"){
	            	//  alert("hello");
	            	  loadbreakupdetails(baseresponse);
	              }
	              else if(command=="checkdetail"){
		            	 //alert("hello");
		            	  loadcheckdetail(baseresponse);
		              }
		}
	}
}

function relieved_eployee(emp_details,brk_prd)
{

	if(emp_details[0]=="SUCCESS")
	{
	var emp_name=emp_details[2];
	var DESIGNATION=emp_details[3];
	var Pay_Bill_Group_Id=emp_details[4];
	var PAY_BILL_GROUP_Desc=emp_details[5];
	var PAY_BILL_SUBGROUP_ID=emp_details[6];
	var Pay_Bill_Sub_Group_Desc=emp_details[7];
	var PAY_PROCESS_ID=emp_details[9];
	var PAY_PROCESS_DESC=emp_details[10];
	var PAY_PROCESS_STATUS_ID=emp_details[8];
	
	PAY_PROCESS_STATUS_ID=parseInt(PAY_PROCESS_STATUS_ID);

	if(PAY_PROCESS_STATUS_ID==7){
		alert("Pay Process Id "+ PAY_PROCESS_DESC +" Freezed for this Month");
		return false;
	}
	else if(PAY_PROCESS_ID==0)
	{
		alert("Pay Process Id didn't create for this Month");
		return false;
	}
	else{
		 
	
		    document.getElementById("emp_name").value=emp_name;
		    document.getElementById("desg_name").value=DESIGNATION;
		    document.getElementById("pay_group_id").value=Pay_Bill_Group_Id;
		    pay_sub_id=PAY_BILL_SUBGROUP_ID;
		    getsubgroup_new();
		 // getBreakupdetails();
	  }
	}
	else
	{
		alert("Employee Id not belongs to this paybill group id");
		  document.getElementById("txtEmployeeid").value="";
		  document.getElementById("emp_name").value="";
		    document.getElementById("desg_name").value="";
		    document.getElementById("pay_group_id").selectedIndex=0;
		    document.getElementById("pay_subgroup_id").selectedIndex=0;
			var san_emp=document.getElementById("san_emp");
		    var child=san_emp.childNodes;
		    for(var c=child.length-1;c>0;c--)
		    {
		    	san_emp.removeChild(child[c]);
		    }
		  return false;
	}
}

function clear_old(){
	document.getElementById("txtEmployeeid").value="";
	  document.getElementById("emp_name").value="";
	    document.getElementById("desg_name").value="";
		var san_emp=document.getElementById("san_emp");
	    var child=san_emp.childNodes;
	    for(var c=child.length-1;c>0;c--)
	    {
	    	san_emp.removeChild(child[c]);
	    }
}
function clear_alldata(){
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	 document.getElementById("txtEmployeeid").value="";
	 document.getElementById("emp_name").value="";
	 document.getElementById("desg_name").value="";
	  //document.getElementById("syear").value="";
	 document.getElementById("smonth").selectedIndex=0;
	// alert("test");
		var san_emp=document.getElementById("san_emp");
	    var child=san_emp.childNodes;
	    for(var c=child.length-1;c>=0;c--)
	    {
	    	san_emp.removeChild(child[c]);
	    }
}
function  loadcheckdetail(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success"){		
		 var count=baseresponse.getElementsByTagName("count");
		var FLOW_ID="";
		 for(var i=0;i<count.length;i++)
         {
			 var slno="";
			 var hra="";
			 var cca="";
			 var id_val=0;
			  var SLNO=baseresponse.getElementsByTagName("ATTENDANCE_BREAKUP_SLNO")[i].firstChild.nodeValue;
			  var ELIGIBLE_HRA_CLASS_CODE=baseresponse.getElementsByTagName("ELIGIBLE_HRA_CLASS_CODE")[i].firstChild.nodeValue;
			  var ELIGIBLE_CCA_CLASS_CODE=baseresponse.getElementsByTagName("ELIGIBLE_CCA_CLASS_CODE")[i].firstChild.nodeValue;
			  var ELIGIBLE_HRA_VALUE=baseresponse.getElementsByTagName("ELIGIBLE_HRA_VALUE")[i].firstChild.nodeValue;
			  var ELIGIBLE_CCA_VALUE=baseresponse.getElementsByTagName("ELIGIBLE_CCA_VALUE")[i].firstChild.nodeValue;
			  var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
			  tbody=document.getElementById("san_emp");
				var row_len=tbody.rows.length;
				row_len=parseInt(row_len);
				//alert(EMPLOYEE_ID);
			  for(var j=0;j<row_len;j++){
					
					id_val=parseInt(id_val)+1;
					var slno="slno_"+id_val;
					//alert(id);
					var hra="hra_"+id_val;
					var cca="cca_"+id_val;
					var hravalues="HRAVALUE_"+id_val;
					var ccavalues="CCAVALUE_"+id_val;
					//alert(SLNO);
				var slno_old=document.getElementById(slno).value;
				//alert(slno_old);
//				var hra_break=document.getElementById(hra);
//				var cca_break=document.getElementById(cca);
				if(slno_old==SLNO){
					document.getElementById(hra).value=ELIGIBLE_HRA_CLASS_CODE;
					document.getElementById(cca).value=ELIGIBLE_CCA_CLASS_CODE;
					document.getElementById(hravalues).value=ELIGIBLE_HRA_VALUE;
					document.getElementById(ccavalues).value=ELIGIBLE_CCA_VALUE;
//					if(PROCESS_FLOW_ID=="FR"){
//						document.getElementById(hra).disabled=true;
//						document.getElementById(cca).disabled=true;
//						document.getElementById(hravalues).disabled=true;
//						document.getElementById(ccavalues).disabled=true;
//						
//					}
				}
						
			  }
         }
		 
//		 if(FLOW_ID=="FR"){
//			 alert("Record Already Validated");
//		 }
    }
}
function loadbreakupdetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success"){
		//alert("test");
		 var count=baseresponse.getElementsByTagName("count");
			var san_emp=document.getElementById("san_emp");
		    var child=san_emp.childNodes;
		    for(var c=child.length-1;c>=0;c--)
		    {
		    	san_emp.removeChild(child[c]);
		    }
		    var id_val=0;
      for(var i=0;i<count.length;i++)
      {
    	  var REP_PERD_BREAKUP_SLNO=baseresponse.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[i].firstChild.nodeValue;
    	  var FROM_DATE=baseresponse.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
    	  var TO_DATE=baseresponse.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
    	  var OFFICE_NAME=baseresponse.getElementsByTagName("OFFICE_NAME")[i].firstChild.nodeValue;
     	 id_val=parseInt(id_val)+1;
     	from[id_val]=FROM_DATE;
     	todate[id_val]=TO_DATE;
     	rep_breakup[id_val]=REP_PERD_BREAKUP_SLNO;
     	 var itemcombo=document.getElementById("san_emp");
     	var row=document.createElement("tr");
     	
     	
     	 var td1=document.createElement("td");
         var emp_id=document.createTextNode(FROM_DATE+"-"+TO_DATE);
         td1.appendChild(emp_id);
         var br=document.createElement("br");
         td1.appendChild(br);
         var off_name=document.createTextNode(OFFICE_NAME);
         td1.appendChild(off_name);
     	td1.setAttribute("align", "left");
     	var slno=document.createElement("input");
     	slno.setAttribute("type", "hidden");
     	slno.setAttribute("id", "slno_"+id_val);
     	slno.setAttribute("value", REP_PERD_BREAKUP_SLNO);
     	td1.appendChild(slno);
     	td1.setAttribute("id", "emp_id_"+id_val);
     	row.appendChild(td1);
         
         var td2=document.createElement("td");
         var hra_count=baseresponse.getElementsByTagName("hra_count");
         var select=document.createElement("select");
         for(var j=0;j<hra_count.length;j++)
         {
        	// alert(j);
        	 var CLASS_CODE=baseresponse.getElementsByTagName("CLASS_CODE")[j].firstChild.nodeValue;
        	 var CLASS_DESC=baseresponse.getElementsByTagName("CLASS_DESC")[j].firstChild.nodeValue;
        	 
        	 select.options[j] = new Option(CLASS_CODE+"-"+CLASS_DESC,CLASS_CODE);
        	
         }
         select.setAttribute("id", "hra_"+id_val);
         select.setAttribute("onchange", "hrafuction('"+id_val+"')");
         td2.setAttribute("align", "center");
         td2.appendChild(select);
     	row.appendChild(td2);
         var td5=document.createElement("td");
         var textbox=document.createElement("input");
         textbox.setAttribute("type", "text");
         textbox.setAttribute("name", "HRAVALUE_"+id_val);
         textbox.setAttribute("id", "HRAVALUE_"+id_val);
       
         td5.appendChild(textbox);
      	row.appendChild(td5);
         var td3=document.createElement("td");
         var cca_count=baseresponse.getElementsByTagName("cca_count");
         var select1=document.createElement("select");
         for(var k=0;k<cca_count.length;k++)
         {
        	 //alert(k);
        	 var cca_CLASS_CODE=baseresponse.getElementsByTagName("cca_CLASS_CODE")[k].firstChild.nodeValue;
        	 var cca_CLASS_DESC=baseresponse.getElementsByTagName("cca_CLASS_DESC")[k].firstChild.nodeValue;
        	 
        	 select1.options[k] = new Option(cca_CLASS_CODE+"-"+cca_CLASS_DESC,cca_CLASS_CODE);
        	
         }
         select1.setAttribute("id", "cca_"+id_val);
         select1.setAttribute("onchange", "ccafuction('"+id_val+"')");
         td3.setAttribute("align", "center");
         td3.appendChild(select1);
    
     	row.appendChild(td3);
        var td6=document.createElement("td");
        var textbox=document.createElement("input");
        textbox.setAttribute("type", "text");
        textbox.setAttribute("name", "CCAVALUE_"+id_val);
        textbox.setAttribute("id", "CCAVALUE_"+id_val);
   
        td6.appendChild(textbox);
     	row.appendChild(td6);
     	itemcombo.appendChild(row);
      }
      checkRecord();
      
	}
	else{
		alert("No breakup for this Employee Id");
	}
}
function hrafuction(id){

	 var emp_id= document.getElementById("txtEmployeeid").value;
	 var syear= document.getElementById("syear").value;
	 var smonth= document.getElementById("smonth").value;

		var hra="hra_"+id;
		var employeehra=document.getElementById(hra).value;
		textboxid="HRAVALUE_"+id;
		 
		var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=GetHra&hravalue="+employeehra+"&breakup="+rep_breakup[id]+"&salary_year="+syear+"&salary_month="+smonth+"&from_date="+from[id]+"&empid="+emp_id;

			var req=getTransport();
			    req.open("POST",url,true);
			    req.onreadystatechange=function()
			    {
			    	hraResponse(req);
			    };
			    req.send(null);

		
		
		
		

}
function ccafuction(id){
	 var emp_id= document.getElementById("txtEmployeeid").value;
	 var syear= document.getElementById("syear").value;
	 var smonth= document.getElementById("smonth").value;

		var cca="cca_"+id;
		var employeecca=document.getElementById(cca).value;
		textboxid="CCAVALUE_"+id;
	 
	var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=GetCca&ccavalue="+employeecca+"&breakup="+rep_breakup[id]+"&salary_year="+syear+"&salary_month="+smonth+"&from_date="+from[id]+"&empid="+emp_id;
		//alert(url);
		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	hraResponse(req);
		    };
		    req.send(null);
	
}
function checkRecord(){
	 var emp_id= document.getElementById("txtEmployeeid").value;
	 var syear= document.getElementById("syear").value;
	 var smonth= document.getElementById("smonth").value;
	 
	 var url="../../../../Hrm_Emp_HRA_CCA_grade_Updation_Serv?command=checkdetail&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;
		//alert(url);
		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		        hraResponse(req);
		    };
		    req.send(null);
}
function nullcheck(){
	validation();
}
function inserRecord(cmd){
	var val=validation();
	if(val==true){
	var id_val=0;
	var emp_id=document.getElementById("txtEmployeeid").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;	
	tbody=document.getElementById("san_emp");
	var row_len=tbody.rows.length;
	row_len=parseInt(row_len);
	//alert(row_len);
//	try {
// 		cmbpage.innerHTML = "";
// 	} catch (e) {
// 		cmbpage.innerText = "";
// 	}
//	var txtnode= document.getElementById(edit).innerHTML;
	var slno="";
	var hra="";
	var cca="";
	var surl="";
	for(var i=0;i<row_len;i++){
		
		id_val=parseInt(id_val)+1;
		var slno="slno_"+id_val;
		var hra="hra_"+id_val;
		var cca="cca_"+id_val;
		var hravalue=document.getElementById("HRAVALUE_"+id_val).value;
		var ccavalue=document.getElementById("CCAVALUE_"+id_val).value;
		if(hravalue=="")
			hravalue=0;
		if(ccavalue=="")
			ccavalue=0;
//		if(document.getElementById(yes).checked==true){
//		try{
//		 emp_id=document.getElementById(id).innerHTML;
//		 surl=surl+"&emp_id="+emp_id;
//		}
//		catch(e){
//		 emp_id=document.getElementById(id).innerText;
//		 surl=surl+"&emp_id="+emp_id;
//		}
//		alert(surl)
//		}
		
		var break_slno=document.getElementById(slno).value;	
		var hra_grade=document.getElementById(hra).value;	
		var cca_grade=document.getElementById(cca).value;	
		surl=surl+"&break_slno="+break_slno+"&hra_grade="+hra_grade+"&cca_grade="+cca_grade+"&hravalue="+hravalue+"&ccavalue="+ccavalue;
		
	}
	//alert(surl);
	var url="../../../../Hrm_Emp_HRA_CCA_grade_Updation_Serv?command="+cmd+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+surl;
	//alert(url);
		 var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	hraResponse(req);
		    };
		    req.send(null);
	
}
}
function getBreakupdetails(){
	  if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
			alert("Enter Employee id");
			return false;
		}
	  else{
		 var emp_id= document.getElementById("txtEmployeeid").value;
		 var syear= document.getElementById("syear").value;
		 var smonth= document.getElementById("smonth").value;
		 
		 var url="../../../../Hrm_Emp_HRA_CCA_grade_Updation_Serv?command=breakupdetails&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;
			//alert(url);
			var req=getTransport();
			    req.open("POST",url,true);
			    req.onreadystatechange=function()
			    {
			        hraResponse(req);
			    };
			    req.send(null);
		 
		 
		 
	  }
	  
}
function servicepopupSR()
{	var val=validation();
	if(val==true){
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
      // alert('test11111');     
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpOfficepopup.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
	}
}
function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
//    document.getElementById("emp_name").value=name;
//    document.getElementById("desg_name").value=designation;
    employee_check();
    //met();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
function validation(){
	 if(document.getElementById("txtOffId").value=="" || 	document.getElementById("txtOffId").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
	 else if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
		 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbOffice_code").length==0){
				alert("Enter Accounting Office Code ");
				return false;
			}

		 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
				alert("Enter Salary year");
				return false;
			}
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").selectedIndex==0){
				alert("Select Salary Month  ");
				return false;
			}
		 else 
			 return true;
}
function employee_check(){
	
	var val=validation();
	//alert(val);
		if(val==true){
			
	var emp_id=document.getElementById("txtEmployeeid").value;
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
//	var pay_group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_Emp_HRA_CCA_grade_Updation_Serv?command=getEmployee&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&emp_id="+emp_id+"&cmbOffice_code="+cmbOffice_code;
	//alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        hraResponse(req);
	    };
	    req.send(null);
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
function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4){
		alert("Check it your Year ");
		return false;
	}
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    }
function loadsubgroup(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		//alert("Hai");
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("pay_subgroup_id");
         for(var i=0;i<count.length;i++)
         {
        	 
            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(sub_desc);
            opt.setAttribute("value",sub_id);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
         document.getElementById("pay_subgroup_id").value=pay_sub_id;
         
    }
	getBreakupdetails();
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