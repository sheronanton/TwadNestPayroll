var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var PAY_BILL_SUBGROUP_ID="";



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
function getsubgroup(){

	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
	
    var child=pay_subgroup_id.childNodes;
    
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }

    var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}
function getsubgroup1(){

	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("newpay_group_id").value;
	var newpay_subgroup_id=document.getElementById("newpay_subgroup_id");
   
	var child1=newpay_subgroup_id.childNodes;
    
    for(var c=child1.length-1;c>1;c--)
    {
    	newpay_subgroup_id.removeChild(child1[c]);
    }
var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	    	if(req.readyState==4)
	    	{
	    		if(req.status==200)
	    		{	
	    			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	    			document.getElementById("newpay_subgroup_id").selectedIndex=0;
	    			var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	    			if(flag=='success')
	    		    {
	    		         var count=baseresponse.getElementsByTagName("count");
	    		         var itemcombo1=document.getElementById("newpay_subgroup_id");
	    		        
	    		         for(var i=0;i<count.length;i++)
	    		         {
	    		            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
	    		            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
	    		            var opt =document.createElement("option"); 
	    		            var text=document.createTextNode(sub_desc);
	    		            opt.setAttribute("value",sub_id);
	    		            opt.appendChild(text);
	    		            itemcombo1.appendChild(opt);  
	    		         }
	    		     
	    		    }
	    		}
	    	}
	    };
	    req.send(null);
}

function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			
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
	            	    	clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else  if(command=="update")
	              {
	            	
	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");	   
	            	    	clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="delete")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record deleted Successfully");
	  
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 
	            	    	 clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	            	  
	              }
	              else if(command=="empcheck"){	
	            	  loadEmployee(baseresponse);
	              }
	              else if(command=="details"){
	            	  loadDetails(baseresponse);
	              }
		}
	}
}

function loadsubgroup(baseresponse){
	
	
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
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
     
    }
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	//alert(PAY_BILL_SUBGROUP_ID);
	document.getElementById("pay_subgroup_id").value=PAY_BILL_SUBGROUP_ID;
//	   document.getElementById("txtEmployeeid").value="";
//	    document.getElementById("emp_name").value="";
//	    document.getElementById("desg_name").value="";
//	    document.getElementById("emp_name").value="";
//	    document.getElementById("desg_name").value="";
//	    document.getElementById("effective_date").value="";
//		document.getElementById("remark").value="";
	getsubgroup1();
}
function loadnewsubgroup(baseresponse){

document.getElementById("newpay_subgroup_id").selectedIndex=0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo1=document.getElementById("newpay_subgroup_id");
        
         for(var i=0;i<count.length;i++)
         {
            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(sub_desc);
            opt.setAttribute("value",sub_id);
            opt.appendChild(text);
            itemcombo1.appendChild(opt);  
         }
     
    }
//	document.getElementById("pay_subgroup_id").selectedIndex=0;
	//alert(PAY_BILL_SUBGROUP_ID);
//	document.getElementById("pay_subgroup_id").value=PAY_BILL_SUBGROUP_ID;
//	   document.getElementById("txtEmployeeid").value="";
//	    document.getElementById("emp_name").value="";
//	    document.getElementById("desg_name").value="";
//	    document.getElementById("emp_name").value="";
//	    document.getElementById("desg_name").value="";
//	    document.getElementById("effective_date").value="";
//		document.getElementById("remark").value="";
}
function loadDetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	PAY_BILL_SUBGROUP_ID="";
	if(flag=='success')
    { 
		var PAY_BILL_GROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_GROUP_ID")[0].firstChild.nodeValue;
		 PAY_BILL_SUBGROUP_ID=baseresponse.getElementsByTagName("PAY_BILL_SUBGROUP_ID")[0].firstChild.nodeValue;
		var DATE_EFFECTIVE_FROM=baseresponse.getElementsByTagName("DATE_EFFECTIVE_FROM")[0].firstChild.nodeValue;
		var REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		document.getElementById("pay_group_id").value=PAY_BILL_GROUP_ID;
	//	document.getElementById("pay_subgroup_id").value=PAY_BILL_SUBGROUP_ID;
	//	document.getElementById("effective_date").value=DATE_EFFECTIVE_FROM;
	//	document.getElementById("remark").value=REMARKS;
		document.getElementById("CmdAdd").disabled=true;
   	 document.getElementById("CmdDelete").disabled=false;
     document.getElementById("txtEmployeeid").disabled=true;
	
   	document.getElementById("pay_group_id").disabled=true;
	document.getElementById("pay_subgroup_id").disabled=true;
	//document.getElementById("effective_date").disabled=true;
	//document.getElementById("remark").disabled=true;
    }
	else
	{
		//clear_detail();
	}
	getsubgroup();	
}




function clear_all(){
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	document.getElementById("newpay_subgroup_id").selectedIndex=0;
	document.getElementById("txtEmployeeid").value="";
	 document.getElementById("emp_name").value="";     
     document.getElementById("desg_name").value="";
     clear_detail();
}
function checkvalidation(){
	 if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		return false;
	}
	 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbOffice_code").length==0){
			alert("Enter Accounting Office Code ");
			return false;
		}

	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
		alert("select pay_subgroup_id ");
		return false;
	}
	 else if(document.getElementById("newpay_subgroup_id").value=="" || 	document.getElementById("newpay_subgroup_id").length==0){
			alert("select new pay_subgroup_id ");
			return false;
		}
	else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee id");
		return false;
	}
	
	else if(document.getElementById("emp_name").value=="" || 	document.getElementById("emp_name").length==0){
		alert("Enter Employee id ");
		return false;
	}
	else if(document.getElementById("desg_name").value=="" || 	document.getElementById("desg_name").length==0){
		alert("Enter  Employee id");
		return false;
	}
	else if(document.getElementById("effective_date").value=="" || 	document.getElementById("effective_date").length==0){
		alert("Enter effective_date ");
		return false;
	}
	else 
		return true;
	
}
function clear_detail(){
	   document.getElementById("txtEmployeeid").value="";
	    document.getElementById("emp_name").value="";
	    document.getElementById("desg_name").value="";
	
	    document.getElementById("desg_name").value="";
	    document.getElementById("effective_date").value="";
	document.getElementById("remark").value="";
	document.getElementById("CmdAdd").disabled=false;
  	 document.getElementById("CmdDelete").disabled=true;
 	document.getElementById("pay_group_id").disabled=false;
	document.getElementById("pay_subgroup_id").disabled=false;
	document.getElementById("effective_date").disabled=false;
	document.getElementById("remark").disabled=false;
	document.getElementById("txtEmployeeid").disabled=false;

}
function callserver(cmd){
	var val=checkvalidation();
	if(val==true)
	{
		
	    var emp_id=document.getElementById("txtEmployeeid").value;
		var txtOffId=document.getElementById("txtOffId").value;
		 var acc_unit_id=document.getElementById("cmbAcc_UnitCode").value;
			var acc_off_id=document.getElementById("cmbOffice_code").value;
			var pay_group_id=document.getElementById("pay_group_id").value;
			var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
			var newpay_group_id=document.getElementById("newpay_group_id").value;
			var newpay_subgroup_id=document.getElementById("newpay_subgroup_id").value;
			var effective_date=document.getElementById("effective_date").value;
			var remark=document.getElementById("remark").value;
			var url="../../../../hrm_emp_paybill_group_entry?command="+cmd+"&txtOffId="+txtOffId+"&emp_id="+emp_id;
			url=url+"&acc_unit_id="+acc_unit_id+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&pay_subgroup_id="+pay_subgroup_id;
			url=url+"&newpay_group_id="+newpay_group_id+"&newpay_subgroup_id="+newpay_subgroup_id+"&effective_date="+effective_date+"&remark="+remark;
			//alert(url);
			var req=getTransport();
			    req.open("POST",url,true);
			    req.onreadystatechange=function()
			    {
			        processResponse(req);
			    };
			    req.send(null);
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
      // alert('test11111');     
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}

function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
    document.getElementById("emp_name").value=name;
    document.getElementById("desg_name").value=designation;
 
    document.getElementById("effective_date").value="";
	document.getElementById("remark").value="";
    met();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}

function met()
{
	emp_check();
   
}
function null_check(){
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
		 else
			 servicepopupSR();
}
function emp_check(){
	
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
		 else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var txtOffId=document.getElementById("cmbOffice_code").value;
//	var pay_group_id=document.getElementById("pay_group_id").value;
	var url="../../../../hrm_emp_paybill_group_entry?command=empcheck&txtOffId="+txtOffId+"&emp_id="+emp_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		 }
}
function employee_check1(){
	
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
		 else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var txtOffId=document.getElementById("cmbOffice_code").value;
	var url="../../../../hrm_emp_paybill_group_entry?command=empcheck&txtOffId="+txtOffId+"&emp_id="+emp_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		 }
}
function  ExistDetails()
{
	
//	var month=document.getElementById("smonth").value;
//	var year=document.getElementById("syear").value;	
//	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
//	var acc_off_id=document.getElementById("cmbOffice_code").value;
//	var pay_group_id=document.getElementById("pay_group_id").value;	
	var emp_id=document.getElementById("txtEmployeeid").value;
	 var acc_unit_id=document.getElementById("cmbAcc_UnitCode").value;
		var acc_off_id=document.getElementById("cmbOffice_code").value;
	   var url="../../../../hrm_emp_paybill_group_entry?command=details&emp_id="+emp_id+"&acc_unit_id="+acc_unit_id+"&acc_off_id="+acc_off_id;

	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
function emp_clear(){
    document.getElementById("txtEmployeeid").value="";
    document.getElementById("emp_name").value="";
    document.getElementById("desg_name").value="";
    document.getElementById("emp_name").value="";
    document.getElementById("desg_name").value="";
    document.getElementById("effective_date").value="";
	document.getElementById("remark").value="";
}
function   loadEmployee(baseresponse){
	//alert("Hello");
	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  if(flag=="success"){
		  //alert("emp_check");
		 // alert("loadEmployee");
//			var emp_status=baseresponse.getElementsByTagName("EMPLOYEE_STATUS_ID")[0].firstChild.nodeValue;
			//alert(emp_status);
//			if(emp_status=="WKG"){
				met_next();
//			}
//			else if(emp_status=="another"){
//				alert("Employee Already in another pay bill group");
//				emp_clear();
//			}
//			else if(emp_status=="lpc"){
//				alert("Employee Pay Fixation Details Not Updated");
//				emp_clear();
//			}
//			else if(emp_status=="DPN"){
//				alert("Employee Working in Another Office");	
//				emp_clear();
//			}
//			else if(emp_status=="TRT"){
//				alert("Joining Report has to be Created");	
//				emp_clear();
//			}
//			else if(emp_status=="VRS" || emp_status=="DTH" || emp_status=="RES" || emp_status=="SAN"){
//				alert("Employee Not Working");	
//				emp_clear();
//			}
//			else
//			{
//				alert("Employee Not Working");	
//				emp_clear();
//			}
		  //met();
	  }
	  else{
		  alert("Employee ID not belongs to this paybill group");
		  emp_clear();
	  }
}
function met_next()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
    // alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                    clear1();
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    
                    if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);                
                    ExistDetails();
                    }
                    else
                    {
                        alert("Employee ID not belongs to this Office.");
                        clear1();
                    }
                    
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}

