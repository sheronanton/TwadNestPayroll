function clearexclude()
{

		
	
		document.getElementById("emp_name").value="";
		document.getElementById("desg_name").value="";
		document.getElementById("txtEmployeeid").value="";
		
	
		document.getElementById("smonth").value="";
		document.getElementById("pay_process_id").value="";
		document.getElementById("pay_group_id").value="";
		document.getElementById("pay_subgroup_id").value="";
		
	
}

function clearotherexclude()
{	
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("txtEmployeeid").value="";

	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_group_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	
	document.getElementById("CmdAdd").disabled=false;
	document.getElementById("CmdDelete").disabled=true;
	
	document.getElementById("CmdValidate").disabled=true;
	

}
function includeemp(command)
{
	var syear=document.bill_processing.syear.value;
	var smonth=document.bill_processing.smonth.value;
	var acc_off_id=document.bill_processing.cmbOffice_code.value;
	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	var pay_group_id=document.bill_processing.pay_group_id.value;
	var pay_sub_group_id=document.bill_processing.pay_subgroup_id.value;
	var pay_process_id=document.bill_processing.pay_process_id.value;
	var employee=document.bill_processing.txtEmployeeid.value;
   
    if(command=="add")
    {
    	
	url = "../../../../Hrm_Pay_Emp_individual_inclusion?command=Add&employee="+employee+"&pay_group_id="+pay_group_id+"&sub_group_id="+pay_sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id;
		
    }
    else if(command=="Update")
    {
    	url = "../../../../Hrm_Pay_Emp_individual_inclusion?command=Update&employee="+employee+"&pay_group_id="+pay_group_id+"&sub_group_id="+pay_sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id;
    	
    }
    else if(command=="delete")
    {
    	url = "../../../../Hrm_Pay_Emp_individual_inclusion?command=Delete&employee="+employee+"&pay_group_id="+pay_group_id+"&sub_group_id="+pay_sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id;
    	
    }
    
    else if(command=="Validate")
    {
    	url = "../../../../Hrm_Pay_Emp_individual_inclusion?command=Validate&employee="+employee+"&pay_group_id="+pay_group_id+"&sub_group_id="+pay_sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id;
    	
    }
    var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
        LoadExclude(req);
    };
    req.send(null); 
}
function LoadExclude(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="Add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	
	            	    if(flag=='success')
	            	    {
	            	    	 alert("Record Added Successfully");	   
	            	    	 clearotherexclude();
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              if(command=="Validate")
	              {  
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	
		          	    if(flag=='success')
		          	    {
		          	    	 alert("Record Validated Successfully");	   
		          	    	 clearotherexclude();
		          	    	
		          	    }
		          	    else
		          	    {
		          	    	alert("process failure");
		          	    }
	            	  
	              }
	              
	              
	              else if(command=="Details")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
		            	
	            	    if(flag=='success')
	            	    {
	            	    	
	            	    	var flow_id=baseresponse.getElementsByTagName("flow_id")[0].firstChild.nodeValue;
	            	    	
	            	    	if(flow_id=="FR")
	            	    	{
	            	    		alert("Record Already Validated");
		            	    	clearotherexclude();
	            	    	}
	            	    	else
	            	    	{
	            	    		document.getElementById("CmdAdd").disabled=true;
		            	    	document.getElementById("CmdDelete").disabled=false;
		            	    	document.getElementById("CmdValidate").disabled=false;
	            	    	}
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	
	            	    }
	              }
	            
	              
	              
	              else if(command=="Delete")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
		            	
	            	    if(flag=='success')
	            	    {
	            	    	 alert("Record Deleted Successfully");	   
	            	    	 clearotherexclude();
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("Record Already Freezed");
	            	    }
	              }

	              
		}
	}
	              
}

function getinclsn()
{
	var syear=document.bill_processing.syear.value;
	var smonth=document.bill_processing.smonth.value;
	var acc_off_id=document.bill_processing.cmbOffice_code.value;
	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	var pay_group_id=document.bill_processing.pay_group_id.value;
	var pay_sub_group_id=document.bill_processing.pay_subgroup_id.value;
	var pay_process_id=document.bill_processing.pay_process_id.value;
	var employee=document.bill_processing.txtEmployeeid.value;
	url = "../../../../Hrm_Pay_Emp_individual_inclusion?command=Details&employee="+employee+"&pay_group_id="+pay_group_id+"&sub_group_id="+pay_sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id;
	
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        LoadExclude(req);
	    };
	    req.send(null); 
	
}

