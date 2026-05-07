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
	 checkEmp();
}

function met()
{

		var txtEmployeeid=document.getElementById("eid").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		
		   var url="../../../../Hrm_Pay_adhoc_bills_trn?command=getemployee&employee="+txtEmployeeid+"&office="+office;
	       //alert(url)
		   var req=getxmlhttpObject();
	       req.open("POST",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   processResponse(req);
	       };
	       req.send(null);
}
 
function checkEmp()
{
	try
	{


        for ( var i = 0; i < employeeid.length; i++) 
       {
			var tempemp=document.getElementById("eid").value;
			var temp=employeeid[i];
			if(tempemp==temp)
				{
						alert("This Employee Id Already Exist for the Given Date !");
						document.getElementById("eid").value="";
						document.getElementById("ename").value="";
						document.getElementById("edesg").value="";
						document.getElementById("posting_pl").value="";
						document.getElementById("bill_type_id").selectedIndex=0;
						document.getElementById("ecs_amt").value="";
						document.getElementById("remarks").value="";
						document.getElementById("eid").focus();
						return false;
				}
	    }
	}
	catch(e)
	{
		
	}
	met();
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
		        				var office_name= baseresponse.getElementsByTagName("office_name")[0].firstChild.nodeValue;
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
	               if(command=="addvalues")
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
	               if(command=="getdetails")
            	   {
	            	    document.getElementById("grid").innerHTML="";
	            		document.getElementById("grid").innerTEXT="";
            	    var flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        		//alert(flag)	;
            	    var tlist = document.getElementById("grid");
            	    try 
            	    {
            	        tlist.innerHTML = "";
            	    } catch (e)
            	    {
            	        tlist.innerText = "";
            	    }
	            	if(flag=="success")
	            	{
	            		 var len = flag =  baseresponse.getElementsByTagName("tot").length;
	            		 //alert(len)
	            		 if(len>0)
	            			 {
	            		 for ( var i = 0; i < len; i++) 
	            		    {
	            		    	
	            			
	            			
	            			var EMPLOYEE_ID = baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;	
	              			var ECS_TRANS_DATE = baseresponse.getElementsByTagName("ECS_TRANS_DATE")[i].firstChild.nodeValue;
	            			//var DESIGNATION_ID = baseresponse.getElementsByTagName("DESIGNATION_ID")[i].firstChild.nodeValue;
	            			//var OFFICE_ID = baseresponse.getElementsByTagName("OFFICE_ID")[i].firstChild.nodeValue;
	            			var ADHOC_BILL_TYPE_ID = baseresponse.getElementsByTagName("ADHOC_BILL_TYPE_ID")[i].firstChild.nodeValue;	
	            			var ECS_AMOUNT = baseresponse.getElementsByTagName("ECS_AMOUNT")[i].firstChild.nodeValue;
	            			var REMARKS = baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	            			var PROCESS_FLOW_ID = baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	            			var ADHOC_BILL_TYPE_DESC = baseresponse.getElementsByTagName("ADHOC_BILL_TYPE_DESC")[i].firstChild.nodeValue;
	            		   
	            			
	            			
	            			
	            			employeeid[i]=EMPLOYEE_ID;

	            			ecs_trans_dt[i]=ECS_TRANS_DATE;
	            			adhoc_bill_id[i]=ADHOC_BILL_TYPE_ID;
	            			ecs_amt[i]=ECS_AMOUNT;
	            			remarks[i]=REMARKS;
	            			
	            			
	            			if(EMPLOYEE_ID==null || EMPLOYEE_ID=="" ||  EMPLOYEE_ID=="null")
	            				{
	            				EMPLOYEE_ID="";
	            				}

	            			if(ECS_TRANS_DATE==null || ECS_TRANS_DATE=="" || ECS_TRANS_DATE=="null")
	            				{
	            				ECS_TRANS_DATE="";
	            				}

	            			if(ADHOC_BILL_TYPE_ID==null || ADHOC_BILL_TYPE_ID=="" || ADHOC_BILL_TYPE_ID=="null")
	            				{
	            				ADHOC_BILL_TYPE_ID="";
	            				}

	            			if(ECS_AMOUNT==null || ECS_AMOUNT=="" || ECS_AMOUNT=="null")
	            				{
	            				ECS_AMOUNT="";
	            				}

	            			if(REMARKS==null || REMARKS=="" || REMARKS=="null") 
	            				{
	            				REMARKS="";
	            				}
	            			
	            			
	            			 var tr = document.createElement("TR");
	            		     tr.id = seq;
	            		     var td = document.createElement("TD");
	            		     var anc = document.createElement("A");

	            		     if (PROCESS_FLOW_ID == "FR")
	            		     {
	            		         var am = document.createTextNode("Validated");
	            		         td.appendChild(am);
	            		         td.style.color ='green';
	            					td.align='center';
	            		         tr.appendChild(td);
	            		     }
	            		     else 
	            		     
	            		     {
	            		         var url = "javascript:getvalue('" + i + "')";
	            		         anc.href = url;
	            		         var edit = document.createTextNode("Edit");
	            		         anc.appendChild(edit);
	            		         td.style.color ='#0B615E';
	            		         td.align='center';
	            		         td.appendChild(anc);
	            		         tr.appendChild(td);
	            		         
	            		     }

	            		     
	            		    // alert(EMPLOYEE_ID)
	            		     
	            		    
	            		     var td = document.createElement("TD");
	            		     ECS_TRANS_DATE = document.createTextNode(ECS_TRANS_DATE);
	            		     td.appendChild(ECS_TRANS_DATE);
	            		     tr.appendChild(td);
	            		     
	            		     var td = document.createElement("TD");
	            		     EMPLOYEE_ID = document.createTextNode(EMPLOYEE_ID);
	            		     td.appendChild(EMPLOYEE_ID);
	            		     tr.appendChild(td);
	            		     
	            		     
	            		     
	            		     
	            		     var td = document.createElement("TD");
	            		     ADHOC_BILL_TYPE_DESC = document.createTextNode(ADHOC_BILL_TYPE_DESC);
	            		     td.appendChild(ADHOC_BILL_TYPE_DESC);
	            		     tr.appendChild(td);
	            		     
	            		     
	            		     var td = document.createElement("TD");
	            		     ADHOC_BILL_TYPE_ID = document.createTextNode(ADHOC_BILL_TYPE_ID);
	            		     td.appendChild(ADHOC_BILL_TYPE_ID);
	            		     td.setAttribute("style", "display:none");
	            		     tr.appendChild(td);
	            		    
	            		     
	            		     ECS_AMOUNT=ECS_AMOUNT+".00";
	            		     var td = document.createElement("TD");
	            		     ECS_AMOUNT = document.createTextNode(ECS_AMOUNT);
	            		     td.setAttribute("align", "right");
	            		     td.appendChild(ECS_AMOUNT);
	            		     tr.appendChild(td);

	            		     var td = document.createElement("TD");
	            		     REMARKS = document.createTextNode(REMARKS);
	            		     //td.setAttribute("style", "display:none");
	            		     td.appendChild(REMARKS);
	            		     tr.appendChild(td);
	            			
	            		      tlist.appendChild(tr);

	            		        seq++;
	            			
	            		    
	            		    }
	            			 }
	            		 else
	            			 {
	            			 

	            			 var iframe=document.getElementById("grid");
	            		     iframe.focus();
	            			 if(navigator.appName.indexOf('Microsoft')!=-1)
	            				 {
	            				 
	            		         iframe.innerHTML="<tr bgcolor='b6eaff'><td align=center colspan=10>There is No Data to Display</td></tr>";
	            		        
	            				 }
	            		     else
	            		    	 {
	            		    	 
	            		         iframe.innerText="There is No Data to Display";
	            		         iframe.innerHTML="<tr bgcolor='b6eaff' ><td align=center colspan=10>There is No Data to Display</td></tr>";
	            		        
	            		    	 }
	            		    
	            			 }
	            	}
            	   }
	               if(command=="get_adhoc_det")
	            	   {

	            	    document.getElementById("grid").innerHTML="";
	            		document.getElementById("grid").innerTEXT="";
           	    var flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        		//alert(flag)	;
           	    var tlist = document.getElementById("grid");
           	    try 
           	    {
           	        tlist.innerHTML = "";
           	    } catch (e)
           	    {
           	        tlist.innerText = "";
           	    }
	            	if(flag=="success")
	            	{
	            		 var len = flag =  baseresponse.getElementsByTagName("tot").length;
	            		 //alert(len)
	            		 if(len>0)
	            			 {
	            		 for ( var i = 0; i < len; i++) 
	            		    {
	            		    	
	            			
	            			
	            			var EMPLOYEE_ID = baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;	
	              			var ECS_TRANS_DATE = baseresponse.getElementsByTagName("ECS_TRANS_DATE")[i].firstChild.nodeValue;
	            			//var DESIGNATION_ID = baseresponse.getElementsByTagName("DESIGNATION_ID")[i].firstChild.nodeValue;
	            			//var OFFICE_ID = baseresponse.getElementsByTagName("OFFICE_ID")[i].firstChild.nodeValue;
	            			var ADHOC_BILL_TYPE_ID = baseresponse.getElementsByTagName("ADHOC_BILL_TYPE_ID")[i].firstChild.nodeValue;	
	            			var ECS_AMOUNT = baseresponse.getElementsByTagName("ECS_AMOUNT")[i].firstChild.nodeValue;
	            			var REMARKS = baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	            			var PROCESS_FLOW_ID = baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	            			var ADHOC_BILL_TYPE_DESC = baseresponse.getElementsByTagName("ADHOC_BILL_TYPE_DESC")[i].firstChild.nodeValue;
	            		   
	            			
	            			
	            			
	            			employeeid[i]=EMPLOYEE_ID;

	            			ecs_trans_dt[i]=ECS_TRANS_DATE;
	            			adhoc_bill_id[i]=ADHOC_BILL_TYPE_ID;
	            			ecs_amt[i]=ECS_AMOUNT;
	            			remarks[i]=REMARKS;
	            			
	            			
	            			if(EMPLOYEE_ID==null || EMPLOYEE_ID=="" ||  EMPLOYEE_ID=="null")
	            				{
	            				EMPLOYEE_ID="";
	            				}

	            			if(ECS_TRANS_DATE==null || ECS_TRANS_DATE=="" || ECS_TRANS_DATE=="null")
	            				{
	            				ECS_TRANS_DATE="";
	            				}

	            			if(ADHOC_BILL_TYPE_ID==null || ADHOC_BILL_TYPE_ID=="" || ADHOC_BILL_TYPE_ID=="null")
	            				{
	            				ADHOC_BILL_TYPE_ID="";
	            				}

	            			if(ECS_AMOUNT==null || ECS_AMOUNT=="" || ECS_AMOUNT=="null")
	            				{
	            				ECS_AMOUNT="";
	            				}

	            			if(REMARKS==null || REMARKS=="" || REMARKS=="null") 
	            				{
	            				REMARKS="";
	            				}
	            			
	            			
	            			 var tr = document.createElement("TR");
	            		     tr.id = seq;
	            		     var td = document.createElement("TD");
	            		     var anc = document.createElement("A");

	            		     if (PROCESS_FLOW_ID == "FR")
	            		     {
	            		         var am = document.createTextNode("Validated");
	            		         td.appendChild(am);
	            		         td.style.color ='green';
	            					td.align='center';
	            		         tr.appendChild(td);
	            		     }
	            		     else 
	            		     
	            		     {
	            		         var url = "javascript:getvalue('" + i + "')";
	            		         anc.href = url;
	            		         var edit = document.createTextNode("Edit");
	            		         anc.appendChild(edit);
	            		         td.style.color ='#0B615E';
	            		         td.align='center';
	            		         td.appendChild(anc);
	            		         tr.appendChild(td);
	            		         
	            		     }

	            		     
	            		    // alert(EMPLOYEE_ID)
	            		     
	            		    
	            		     var td = document.createElement("TD");
	            		     ECS_TRANS_DATE = document.createTextNode(ECS_TRANS_DATE);
	            		     td.appendChild(ECS_TRANS_DATE);
	            		     tr.appendChild(td);
	            		     
	            		     var td = document.createElement("TD");
	            		     EMPLOYEE_ID = document.createTextNode(EMPLOYEE_ID);
	            		     td.appendChild(EMPLOYEE_ID);
	            		     tr.appendChild(td);
	            		     
	            		     
	            		     
	            		     
	            		     var td = document.createElement("TD");
	            		     ADHOC_BILL_TYPE_DESC = document.createTextNode(ADHOC_BILL_TYPE_DESC);
	            		     td.appendChild(ADHOC_BILL_TYPE_DESC);
	            		     tr.appendChild(td);
	            		     
	            		     
	            		     var td = document.createElement("TD");
	            		     ADHOC_BILL_TYPE_ID = document.createTextNode(ADHOC_BILL_TYPE_ID);
	            		     td.appendChild(ADHOC_BILL_TYPE_ID);
	            		     td.setAttribute("style", "display:none");
	            		     tr.appendChild(td);
	            		    
	            		     
	            		     ECS_AMOUNT=ECS_AMOUNT+".00";
	            		     var td = document.createElement("TD");
	            		     ECS_AMOUNT = document.createTextNode(ECS_AMOUNT);
	            		     td.setAttribute("align", "right");
	            		     td.appendChild(ECS_AMOUNT);
	            		     tr.appendChild(td);

	            		     var td = document.createElement("TD");
	            		     REMARKS = document.createTextNode(REMARKS);
	            		     //td.setAttribute("style", "display:none");
	            		     td.appendChild(REMARKS);
	            		     tr.appendChild(td);
	            			
	            		      tlist.appendChild(tr);

	            		        seq++;
	            			
	            		    
	            		    }
	            			 }
	            		 else
	            			 {
	            			 

	            			 var iframe=document.getElementById("grid");
	            		     iframe.focus();
	            			 if(navigator.appName.indexOf('Microsoft')!=-1)
	            				 {
	            				 
	            		         iframe.innerHTML="<tr bgcolor='b6eaff'><td align=center colspan=10>There is No Data to Display</td></tr>";
	            		        
	            				 }
	            		     else
	            		    	 {
	            		    	 
	            		         iframe.innerText="There is No Data to Display";
	            		         iframe.innerHTML="<tr bgcolor='b6eaff' ><td align=center colspan=10>There is No Data to Display</td></tr>";
	            		        
	            		    	 }
	            		    
	            			 }
	            	}
           	   
	            	   }
	              
	              
		}
	}
}


function add(cmdval)
{	
	var val=nullcheck();
	if(val==true)
		{
			if(cmdval==0)
			{
				j=employeeid.length;
			}
			else
			{
				
				for(var i=0;i<employeeid.length;i++)
				{
				
					if(employeeid[i]==document.getElementById("eid").value)
					{
						
						j=i;
						
					}
				}
			}
		 ecs_trans_dt[j]=document.getElementById("ecs_trns_dt").value;
		 employeeid[j]=document.getElementById("eid").value;
		 off_id[j]=document.getElementById("txtOffId").value;
		 adhoc_bill_id[j]=document.getElementById("bill_type_id").value;
		 ecs_amt[j]=document.getElementById("ecs_amt").value;
		 remarks[j]=document.getElementById("remarks").value;
		
	     grid();
		}
}






function grid()
{
	
	
    i=0;
	
	document.getElementById("grid").innerHTML="";
	
	document.getElementById("grid").innerTEXT="";
	
	
	var tbody =document.getElementById("grid");
	
	for(var i=0;i<employeeid.length;i++)
	{
		
		var tr=document.createElement("tr");
		
		var td=document.createElement("td");
		var text=document.createTextNode("EDIT");
		var a=document.createElement("a");
		a.setAttribute("href", "#");
		a.setAttribute("onclick", "loadValue("+i+")");
		a.appendChild(text);
		td.appendChild(a);
		tr.appendChild(td);
		
		
		
		
		
		var td=document.createElement("td");
		td.innerHTML=ecs_trans_dt[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		td.innerHTML=employeeid[i];
		tr.appendChild(td);
		
		
		
		/*var td=document.createElement("td");
		td.innerHTML=off_id[i];
		tr.appendChild(td);*/
		
		
		var td=document.createElement("td");
		td.innerHTML=adhoc_bill_id[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		td.innerHTML=ecs_amt[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		td.innerHTML=remarks[i];
		tr.appendChild(td);
		
		
		tbody.appendChild(tr);
	}
	document.getElementById("eid").value="";
	document.getElementById("ename").value="";
	document.getElementById("edesg").value="";
	document.getElementById("posting_pl").value="";
	//document.getElementById("bill_type_id").selectedIndex=0;
	document.getElementById("ecs_amt").value="";
	document.getElementById("remarks").value="";
	
	
}


function delvalues()
{
	
	var val=0;
		for(var i=0;i<employeeid.length;i++)
		{
			if(employeeid[i]==document.getElementById("eid").value)
			{
				val=i;
			}
		}
	
	
	employeeid.splice(val,1); 
	adhoc_bill_id.splice(val,1); 
	ecs_amt.splice(val,1); 
	remarks.splice(val,1); 
	document.getElementById("ADD").disabled=false;
  	document.getElementById("Update").disabled=true;
  	document.getElementById("Delete").disabled=true;
	grid();
}
function loadValue(j)
{
	
	document.getElementById("eid").value=employeeid[j];
	document.getElementById("ecs_trns_dt").value=ecs_trans_dt[j];
	document.getElementById("bill_type_id").value=adhoc_bill_id[j];
	document.getElementById("ecs_amt").value=ecs_amt[j];
	document.getElementById("remarks").value=remarks[j];
  	
  	document.getElementById("ADD").disabled=true;
  	document.getElementById("Update").disabled=false;
  	document.getElementById("Delete").disabled=false;
  	met();
}

function getvalue(i)
{
	
	document.getElementById("eid").value=employeeid[i];
	document.getElementById("ecs_trns_dt").value=ecs_trans_dt[i];
	document.getElementById("bill_type_id").value=adhoc_bill_id[i];
	document.getElementById("ecs_amt").value=ecs_amt[i];
	if(remarks[i]==null || remarks[i]=="" || remarks[i]=="null")
		{
		remarks[i]="";
		}
	document.getElementById("remarks").value=remarks[i];
	met();
	
  	document.getElementById("ADD").disabled=true;
  	document.getElementById("Update").disabled=false;
  	document.getElementById("Delete").disabled=false;
}


function callserver(cmd)
{
	
	var surl="";
	var url="";
	if(document.getElementById("ecs_trns_dt").value==0 || document.getElementById("ecs_trns_dt").value=="null" || document.getElementById("ecs_trns_dt").value==null)
		
		{
			alert("Please Enter ECS Transaction Date ");
			document.getElementById("ecs_trns_dt").focus();
			return false;
		}
	else
	{
		
		
		if(cmd=="addvalues")
		{
		
				for(var i=0;i<employeeid.length;i++)
				{
					
					surl=surl+"&employee_id="+employeeid[i];
					surl=surl+"&ecs_trans_dt="+ecs_trans_dt[i]+"&adhoc_bill_id="+adhoc_bill_id[i]+"&ecs_amt="+ecs_amt[i];
					surl=surl+"&remarks="+remarks[i];
				}
				
				 url="../../../../Hrm_Pay_adhoc_bills_trn?command=addvalues";
				 url=url+surl;
			
				 var req=getxmlhttpObject();
				 req.open("POST",url,true);        
				 req.onreadystatechange=function()
			     {
				   processResponse(req);
				 };
			  req.send(null);
		 }
					
    }
}
function get_adhoc_det()
{
	 var ecs_trs_dt=document.getElementById("ecs_trns_dt").value;
	 var bill_type_id=document.getElementById("bill_type_id").value;
		url="../../../../Hrm_Pay_adhoc_bills_trn?command=get_adhoc_det&ecs_trs_dt="+ecs_trs_dt+"&bill_type_id="+bill_type_id;
		
		//alert(url)
		var req=getxmlhttpObject();
		req.open("POST",url,true);        
		req.onreadystatechange=function()
		     {
		        processResponse(req);
		     };
		 req.send(null);
}

function getdetails()
{
	document.getElementById("grid").innerHTML= "";
	document.getElementById("grid").innerTEXT="";
	
	cleardata();
	
    var ecs_trs_dt=document.getElementById("ecs_trns_dt").value;
	url="../../../../Hrm_Pay_adhoc_bills_trn?command=getdetails&ecs_trs_dt="+ecs_trs_dt;
	
	//alert(url)
	var req=getxmlhttpObject();
	req.open("POST",url,true);        
	req.onreadystatechange=function()
	     {
	        processResponse(req);
	     };
	 req.send(null);
}

function cleardata()
{
	var i=0;
	while(i<employeeid.length)
	{
		val=i;
		employeeid.splice(val,1); 
		adhoc_bill_id.splice(val,1); 
		ecs_amt.splice(val,1); 
		remarks.splice(val,1); 
	}
	document.getElementById("eid").value="";
	document.getElementById("ename").value="";
	document.getElementById("edesg").value="";
	document.getElementById("posting_pl").value="";
	document.getElementById("bill_type_id").selectedIndex=0;
	document.getElementById("ecs_amt").value="";
	document.getElementById("remarks").value="";
	document.getElementById("ADD").disabled=false;
  	document.getElementById("Update").disabled=true;
  	document.getElementById("Delete").disabled=true;
}


function nullcheck()
{

	if(document.getElementById("ecs_trns_dt").value==0 || document.getElementById("ecs_trns_dt").value=="" || document.getElementById("ecs_trns_dt").value=="null")
		{
		   alert("Please Enter ECS Transaction Date");
		   document.getElementById("ecs_trns_dt").foucs();
		   return false;
		}
	else if(document.getElementById("eid").value==0 || document.getElementById("eid").value=="" || document.getElementById("eid").value=="null")
        {
		   alert("Please Enter Employee Id ");
		   document.getElementById("eid").foucs();
		   return false;
		 
        }
	else if(document.getElementById("bill_type_id").selectedIndex==0)
    {
	   alert("Please Select Adhoc bill Type Name");
	   document.getElementById("bill_type_id").foucs();
	   return false;
	 
    }
	else if(document.getElementById("ecs_amt").value==0 || document.getElementById("ecs_amt").value=="" || document.getElementById("ecs_amt").value=="null")
    {
		   alert("Please Enter ECS Amount");
		   document.getElementById("ecs_amt").foucs();
		   return false;
		 
	}
	return true;
}
function data_clr()
{
	document.getElementById("eid").value="";
	document.getElementById("ename").value="";
	document.getElementById("edesg").value="";
	document.getElementById("posting_pl").value="";
	document.getElementById("ecs_amt").value="";
	document.getElementById("remarks").value="";
	
	get_adhoc_det();
}
function clearAll()
{
location.reload(true);	
}
