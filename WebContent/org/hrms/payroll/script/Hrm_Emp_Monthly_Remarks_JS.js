var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var rentState=0;
var check_to_be=0;
var LOAN_ADVANCE_AMOUNT=0,TOTAL_NO_INSTALMENTS=0,AMT_RECOVD_UPTO_PRV_MONTH=0,AMT_TOBE_RECOVD_DUR_MONTH=0,AMT_RECOVD_DUR_MONTH=0;
var BAL_TO_BE_RECOVERED=0,CURRENT_INST_NO=0,ACC_HEAD_CODE=0,HBA_TYPE="nil";
var REG_SUBS_AMT=0,ARR_SUBS_AMT=0,ARR_SUBS_INST_NO=0,ARR_SUBS_TOT_INST=0,REFUND_AMOUNT=0,REFUND_INST_NO=0;	
var REFUND_TOT_INST=0,REL_YEAR=0,REL_MONTH=0,GPF_IMP_1PERC_DA=0,PLI_ACCT_NO="nil",LIC_POLICY_NO="nil",BRANCH="nil",REMARKS="nil";
var PAY_ELEMENT_CAPTION="nil",PAY_ELEMENT_CAPTION_SHORT="nil";
var EFFECTIVE_FROM_YEAR=0,EFFECTIVE_FROM_MONTH=0;
var BAL_INST_NO1=0;
var BAL_INST_REC_AMT1=0;
var BAL_INST_NO2=0;
var BAL_INST_REC_AMT2=0;
var pay_group="";
var pay_sub_value="";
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

/* Monthly Deduction Validation Using This Function */

/*   ****************START*************************** */

function btnsubmit()
{}
function ListView()
{}

function LoadingData(req)
{}

function LoadDeductiondata(req)
{}


function CheckValid()
{
	if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		return false;
	}
 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Office Code ");
		return false;
	}
 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter Year ");
		return false;
	}
else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("Select Month ");
		return false;
	}
	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("select Paybill group id");
			return false;
		}

	 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
			alert("Select Pay bill Group Id");
			return false;
		}
	 else if(document.getElementById("pay_process_id").value=="" || 	document.getElementById("pay_process_id").length==0){
			alert("Select Salary Process  Id");
			return false;
		}
	 else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").length==0){
			alert("Select Sub Group Id");
			return false;
		}
	 else 
		 return true;
}

function ClearRecent()
{}



function LoadDeduction()
{}


function LoadData(emp_id,salary_year,salary_month)
{}

/* ********************END********************** */


function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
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
    for(i=month-1;i>=month-7;i--)
    {
    	if(i>=0)
    	{
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
    	}
       
    }
    
   
   
}




function process_id(){
	
	 if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
	 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Office Code ");
			return false;
		}
		 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
				alert("select Paybill group id");
				return false;
			}
		 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
				alert("Enter Year ");
				return false;
			}
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
				alert("Select Month ");
				return false;
			}
		 else{
			 //alert("process_id");
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var pay_process_id=document.getElementById("pay_process_id");
    var child=pay_process_id.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
    	pay_process_id.removeChild(child[c]);
    }
	var url="../../../../hrm_emp_monthly_remarks?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	url=url+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id;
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
function getsubgroup(){
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
var url="../../../../hrm_emp_monthly_remarks?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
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
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="getsubgroup"){
		            	
	            	  loadsubgroup(baseresponse);
	              }
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");	   
	            	    	
	            	    	 clearAll();
	         
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	      
	              
	              
	           
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	 
	            		  var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
	            		  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	            		  document.getElementById("emp_name").value=emp_name;
	                      pay_group=baseresponse.getElementsByTagName("Pay_Bill_Group_Id")[0].firstChild.nodeValue;
	                      pay_sub_value=baseresponse.getElementsByTagName("PAY_BILL_SUBGROUP_ID")[0].firstChild.nodeValue;
	                      //alert(pay_sub_value);
	                      document.getElementById("desg_name").value=DESIGNATION; 
	                      document.getElementById("pay_group_id").value=pay_group;
	                      process_id();
	                     // var child=pay_subgroup_id.childNodes;
	              
	            		  //met();
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this paybill group");
	            		  clearAll();
	            		
	            	  }
	            		
	            	//	document.getElementById("deduc_ele").selectedIndex=0;
	            		//document.getElementById("deduc_sub_type").selectedIndex=0;
	           
	            		//clear_all();
	              }
	              else if(command=="details"){
	            	  loadDetails(baseresponse);
	              }
	              else if(command=="processid"){
	            	  loadProcess(baseresponse);
	              }
	             
		}
	}
}
function clearAll(){
	document.getElementById("remark").value="";
	document.getElementById("CmdAdd").style.display='';
  	document.getElementById("Cmdupdate").style.display='none';   
  	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pay_process_id").selectedIndex=0;
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("pay_subgroup_id").selectedIndex=0;
}
function  loadDetails(baseresponse){
	document.getElementById("remark").value="";
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	
		
		
		
		
           var remark=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
      if(remark=='null')
    	  remark="";
	        document.getElementById("remark").value=remark;
	        document.getElementById("CmdAdd").style.display='none';
	    	 document.getElementById("Cmdupdate").style.display='';      
	        
       
    }
	else{
		document.getElementById("remark").value="";
		document.getElementById("CmdAdd").style.display='';
   	 document.getElementById("Cmdupdate").style.display='none';     
	}
}
function loadProcess(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	//var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(baseresponse.getElementsByTagName("flag")[0] == null){
		var flag = "";
	}else{
		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	}
	
	if(flag=='success')
    {		
	
			var itemcombo=document.getElementById("pay_process_id");   
			var leng=baseresponse.getElementsByTagName("PAY_PROCESS_ID").length;
		
			for(i=0;i<leng;i++)
			{
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
           var pay_desc=PAY_PROCESS_ID+"-"+PAY_PROCESS_DESC;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(pay_desc);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  
			}
           document.getElementById("pay_process_id").value=PAY_PROCESS_ID;
           getsubgroup();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		getsubgroup();
	}
}
function loadsubgroup(baseresponse){
	//alert("Hello");
	document.getElementById("pay_subgroup_id").selectedIndex==0;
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
	//alert(pay_sub_value);
	document.getElementById("pay_subgroup_id").value=pay_sub_value;
	getdetails();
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
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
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
//    document.getElementById("emp_name").value=name;
//    document.getElementById("desg_name").value=designation;
    
    emp_check();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}

function emp_check(){
	var month=document.getElementById("smonth").value;
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
	}
	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var url="../../../../hrm_emp_monthly_remarks?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id+"&pay_subgroup_id="+pay_subgroup_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}
//	}
}



function check(){
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
	}
	else
		servicepopupSR();
}







	
function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("syear").value=year;
	 loadMonth();
	
}
function getdetails(){

	var emp_id=document.getElementById("txtEmployeeid").value;
	var pay_process_id=document.getElementById("pay_process_id").value;
	var remark=document.getElementById("remark").value;
	var url="../../../../hrm_emp_monthly_remarks?command=details&emp_id="+emp_id+"&pay_process_id="+pay_process_id;
	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);

}
function ADD(){
	if(document.getElementById("txtEmployeeid").value=="")
		alert("Enter Employee id");
	else
	{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var pay_process_id=document.getElementById("pay_process_id").value;
	var remark=document.getElementById("remark").value;
	var url="../../../../hrm_emp_monthly_remarks?command=add&emp_id="+emp_id+"&pay_process_id="+pay_process_id+"&remark="+remark;
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
}
}
function update(){
	if(document.getElementById("txtEmployeeid").value=="")
		alert("Enter Employee id");
	else
	{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var pay_process_id=document.getElementById("pay_process_id").value;
	var remark=document.getElementById("remark").value;
	var url="../../../../hrm_emp_monthly_remarks?command=update&emp_id="+emp_id+"&pay_process_id="+pay_process_id+"&remark="+remark;
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
	}

}


function filter_real(evt,item,n,pre)
{
         var charCode = (evt.which) ? evt.which : evt.keyCode
        // allow "." for one time 
         if(charCode==46)
         {
                        //	csscody.alert("Position of . "+item.value.indexOf("."));
                                if(item.value.indexOf(".")<0)	return (item.value.length>0)?true:false;
                                else return false;
         }
         if (!(charCode > 31 && (charCode < 48 || charCode > 57)))
         {
                // to avoid over flow
                        if(item.value.indexOf(".")<0)
                        {
        //			csscody.alert("Length without . ="+item.value.length);
                                return (item.value.length<n)?true:false;
                        }
                        if(item.value.indexOf(".")>0)
                        {
                        //	csscody.alert("precision count ="+item.value.split(".")[1].length);
                                if(item.value.split(".")[1].length<pre) return true;
                                else return false;
                        }
                        return false;
        }else
        {
                        return false;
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


