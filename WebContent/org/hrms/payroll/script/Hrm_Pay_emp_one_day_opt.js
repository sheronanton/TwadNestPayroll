var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;

var ecs_trans_dt=new Array();	
var employeeid=new Array();	
var off_id=new Array();	
var adhoc_bill_id=new Array();	
var ecs_amt=new Array();	
var remarks=new Array();	
var seq = 0;

var winemp1 = null;


function getxmlhttpObject()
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
function getemp()
{

    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    } 
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}
function doParentEmp(emp, name, designation) 
{
	document.getElementById("eid").value = emp;
	//document.getElementById("ename").value = name;
	//document.getElementById("edesg").value = designation;
	met();
}

function met()
{

		var txtEmployeeid=document.getElementById("eid").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		
		   var url="../../../../Hrm_Pay_emp_one_day_opt?command=getemployee&employee="+txtEmployeeid+"&office="+office;
	       //alert(url)
		   var req=getxmlhttpObject();
	       req.open("POST",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   processResponse(req);
	       };
	       req.send(null);
}
 
function Add_values()
{
	var val=nullcheck();
	if(val ==true)
		{
		var txtEmployeeid=document.getElementById("eid").value;	
		var one_day_opt=null;
		
		 if(document.getElementById("one_day_opt_yes").checked==true)
			 one_day_opt="Y";
			else
				one_day_opt="N";
		 var url="../../../../Hrm_Pay_emp_one_day_opt?command=Add_values&employee="+txtEmployeeid+"&one_day_opt="+one_day_opt;
	     //alert(url)
		   var req=getxmlhttpObject();
	     req.open("POST",url,true);
	     req.onreadystatechange=function()
	     { 
	  	   processResponse(req);
	     };
	     req.send(null)
		}
}
	

function update_values()
{
	var val=nullcheck();
	if(val ==true)
		{
		var txtEmployeeid=document.getElementById("eid").value;	
		var one_day_opt=null;
		
		 if(document.getElementById("one_day_opt_yes").checked==true)
			 one_day_opt="Y";
			else
				one_day_opt="N";
		 var url="../../../../Hrm_Pay_emp_one_day_opt?command=update_values&employee="+txtEmployeeid+"&one_day_opt="+one_day_opt;
	     //alert(url)
		   var req=getxmlhttpObject();
	     req.open("POST",url,true);
	     req.onreadystatechange=function()
	     { 
	  	   processResponse(req);
	     };
	     req.send(null)
		}
}
function delvalues()
{
	var val=nullcheck();
	if(val ==true)
	{
	var txtEmployeeid=document.getElementById("eid").value;	
	
	
	 var url="../../../../Hrm_Pay_emp_one_day_opt?command=delvalues&employee="+txtEmployeeid;
     //alert(url)
	   var req=getxmlhttpObject();
     req.open("POST",url,true);
     req.onreadystatechange=function()
     { 
  	   processResponse(req);
     };
     req.send(null)
	}
}
function processResponse(req)
{
	
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			//alert(req.responseText);
			
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	               if(command=="getemployee")
	               {
		            	var   flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	
		            	if(flag=="success")
		            	  {
		            		
		        				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
		        				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
		        				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
		        				ONE_DAY_OPT= baseresponse.getElementsByTagName("ONE_DAY_OPT")[0].firstChild.nodeValue;
		        				
		        				if(ONE_DAY_OPT==null || ONE_DAY_OPT=="" || ONE_DAY_OPT=="null")
		        					{
		        					  document.getElementById("ADD").disabled=false;
		        					  document.getElementById("Update").disabled=true;
		        					  document.getElementById("Delete").disabled=true;
		        					}
		        				else if(ONE_DAY_OPT=="Y")
		        					{
		        					  document.getElementById("one_day_opt_yes").checked=true;
		        					  document.getElementById("ADD").disabled=true;
		        					  document.getElementById("Update").disabled=false;
		        					  document.getElementById("Delete").disabled=false;
		        					}
		        				
		        				else if(ONE_DAY_OPT=="N")
	        					{
		        				  document.getElementById("one_day_opt_no").checked=true;
	        					  document.getElementById("ADD").disabled=true;
	        					  document.getElementById("Update").disabled=false;
	        					  document.getElementById("Delete").disabled=false;
	        					}
		        				
		        				//var office_name= baseresponse.getElementsByTagName("office_name")[0].firstChild.nodeValue;
		        				document.getElementById("ename").value=empname;
		        				document.getElementById("edesg").value=DESIGNATION;
		        				document.getElementById("posting_pl").value=office_name;
		        				 
		        			}
		        			else
		        			{
		        				alert("Employee Id does not belongs to this office . ");
		        				document.getElementById("eid").value="";
		        				document.getElementById("ename").value="";
		        				document.getElementById("edesg").value="";
		        				document.getElementById("posting_pl").value="";
		        			}
		        			
		        			
		        	 }
	               if(command=="Add_values")
	            	   {
	            	     var   flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		        		//alert(flag)	
			            	if(flag=="success")
			            	{
			            		alert("Record Inserted Successfully ");
			            		location.reload(true);
			            	}
			            	else if(flag=="error")
			            	{
			            		alert("Record Not Inserted ");
			            		location.reload(true);
			            	}
	            	   }
	              
	               if(command=="update_values")
            	   {
            	     var   flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        		//alert(flag)	
		            	if(flag=="success")
		            	{
		            		alert("Record Updated Successfully ");
		            		location.reload(true);
		            	}
		            	else if(flag=="error")
		            	{
		            		alert("Record Not Updated ");
		            		location.reload(true);
		            	}
            	   }
	               if(command=="delvalues")
            	   {
            	     var   flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        		//alert(flag)	
		            	if(flag=="success")
		            	{
		            		alert("Record Deleted Successfully ");
		            		location.reload(true);
		            	}
		            	else if(flag=="error")
		            	{
		            		alert("Record Not Deleted ");
		            		location.reload(true);
		            	}
            	   }
	              
	              
		}
	}
}











function nullcheck()
{
	if(document.getElementById("eid").value==0 || document.getElementById("eid").value=="" || document.getElementById("eid").value=="null")
		{
		   alert("Please Enter Employee Id");
		   document.getElementById("eid").foucs();
		   return false;
		}
	
	return true;
}
function data_clr()
{
	document.getElementById("eid").value="";
	document.getElementById("ename").value="";
	document.getElementById("edesg").value="";
	
	
}
function clearAll()
{
location.reload(true);	
}
