



var xmlhttp;var seq=0;var common="",mn,yr,v;
function Exit()
{
    window.close();
}

var winemp;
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
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}
function emp_check()
{

	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_bill_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_pay_emp_suspended?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id+"&pay_subgroup_id="+pay_subgroup_id;
	//alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	
}

function getPay_sub(){
	
	var pay_bill_group_id=document.suspended.pay_bill_group_id.value;
	var txtOffId=document.suspended.txtOffId.value;
	document.getElementById('pay_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup=" + pay_bill_group_id+"&txtOffId="+txtOffId;
	     var req=getTransport();
	     req.open("GET",url,true);   
	     req.onreadystatechange=function()
	     {
	   	  if(req.readyState==4)
	   	     { 
	   	         if(req.status==200)
	   	         {
	        var response=req.responseXML.getElementsByTagName("response")[0];
	        var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	     	if(res=="sucess")
	     	{
	     		    var len = response.getElementsByTagName("Pay_Bill_Subgroups").length;
	     			for ( var i =0; i <len; i++) {
	     				var INSTN_ID = response.getElementsByTagName("Pay_Bill_Subgroup_Id")[i].firstChild.nodeValue;
	     				var INSTN_NAME = response.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[i].firstChild.nodeValue;
			    		 var opt = document.createElement("option");
		    			 opt.setAttribute('value',INSTN_ID);
		    			 opt.innerHTML =INSTN_NAME;
		    			 document.forms["suspended"].elements["pay_subgroup_id"].appendChild(opt);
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
		{		
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="empcheck")
	              {
	            		
	            	    document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	 
	            		  var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
	            		  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	            		  document.getElementById("emp_name").value=emp_name;
	                      
	                      document.getElementById("desg_name").value=DESIGNATION;
	                    
	            		 
	            	  }
	            	/*  else{
	            		    alert("Employee ID not belongs to this paybill group");
	            		    document.getElementById("emp_name").value="";
		            		document.getElementById("desg_name").value="";
		            		document.getElementById("txtEmployeeid").value="";
		            		
		            
	            		 // clear_all();
	            	  }*/
	            		
	            		empstatus();
	           
	            		//clear_all();
	              
	              }
	              else if(command=="Add")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		  alert("Data Added Successfully");
	            		  clear_det();
	            	  }
	            	  else 
	            	  {
	            		  alert("Process Failure");
	            	  }
	            	  
	            	  
	              }
	              else if(command=="Validate")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		  alert("Data Validated Successfully");
	            		  clear_det();
	            	  }
	            	  else 
	            	  {
	            		  alert("Process Failure");
	            	  }
	              }
	              
	              
	              
		}
	}
	
}
function empstatus()
{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var  url="../../../../Hrm_pay_emp_suspended?command=GetStatus&emp_id=" + emp_id;
    var req=getTransport();
    req.open("POST",url,true);   
    req.onreadystatechange=function()
    {
  	  if(req.readyState==4)
  	     { 
  	         if(req.status==200)
  	         {
       var response=req.responseXML.getElementsByTagName("response")[0];
       var res=response.getElementsByTagName("empstatus")[0].firstChild.nodeValue;
    	if(res=="SUS")
    	{
    		
        document.getElementById("emp_status").value="Suspended"
    	
        	 var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
        	if(flag=="entry")
        	{
        		var empdate=response.getElementsByTagName("effectdate")[0].firstChild.nodeValue;
        		var remark=response.getElementsByTagName("remark")[0].firstChild.nodeValue;
        		
        		document.getElementById("emp_date").value=empdate;
        		document.getElementById("remark").value=remark;
        		
        		document.getElementById("CmdAdd").disabled=true;
        		document.getElementById("CmdValidate").disabled=false;
        		
        		
        	}
        	else
        	{
        		
        	}
        	
        	
  	         }
    	else
    	{
    		alert("The Employee is not Suspended ");
    		clear_det();
    	}
  	     }
  	     }
    };   
    req.send(null);
}
function clear_det()
{
	    document.getElementById("emp_name").value="";
		document.getElementById("desg_name").value="";
		document.getElementById("txtEmployeeid").value="";
		document.getElementById("emp_status").value="";
		document.getElementById("emp_date").value="";
		document.getElementById("remark").value="";
		document.getElementById("CmdAdd").disabled=false;
		document.getElementById("CmdValidate").disabled=true;
	
}

function callserver(command)
{
	var employee_id=document.getElementById("txtEmployeeid").value;
	var unit_id=document.getElementById("cmbAcc_UnitCode").value;
	var office_id=document.getElementById("cmbOffice_code").value;
	var pay_group=document.getElementById("pay_bill_group_id").value;
	var pay_subgroup=document.getElementById("pay_subgroup_id").value;
	
	var emp_date=document.getElementById("emp_date").value;
	var remark=document.getElementById("remark").value;
	
	if(command=="add")
	{
	var  url="../../../../Hrm_pay_emp_suspended?command=Add&emp_id=" + employee_id+"&unit_id="+unit_id+"&office_id="+office_id+"&pay_group="+pay_group+"&pay_subgroup="+pay_subgroup+"&emp_date="+emp_date+"&remark="+remark;
	}
	else if(command=="validate")
	{
	var  url="../../../../Hrm_pay_emp_suspended?command=Validate&emp_id=" + employee_id+"&unit_id="+unit_id+"&office_id="+office_id+"&pay_group="+pay_group+"&pay_subgroup="+pay_subgroup+"&emp_date="+emp_date+"&remark="+remark;
		
	}
	var req=getTransport();
    req.open("POST",url,true);   
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
}


