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
function value(i)
{
	var mon;
	
	if(i==1)
	{
		 mon="JAN";
	}
	if(i==2)
	{
		 mon="FEB";
	}
	if(i==3)
	{
		 mon="MAR";
	}
	if(i==4)
	{
		 mon="APR";
	}
	if(i==5)
	{
		 mon="MAY";
	}
	if(i==6)
	{
		 mon="JUNE";
	}
	if(i==7)
	{
		 mon="JULY";
	}
	if(i==8)
	{
		 mon="AUG";
	}
	if(i==9)
	{
		 mon="SEP";
	}
	if(i==10)
	{
		 mon="OCT";
	}
	if(i==11)
	{
		 mon="NOV";
	}
	if(i==12)
	{
		 mon="DEC";
	}
	return mon;
}
function off_details()
{
	nullchecking();
	document.getElementById("paybill_group_id").innerHTML="";
	document.getElementById("accid").innerHTML="";
	
	document.getElementById("accofid").innerHTML="";
	document.getElementById("paybill_process_id").innerHTML="";
	
	
    var offid=document.getElementById("office_id").value;
    var url="../../../../Unfreeze_Earnings_And_Deductions?command=sel&offid="+offid;
    
    var req=getTransport();
	req.open("post",url,true);
//	alert(url);
	req.onreadystatechange=function()
	{
		viewResponses(req);
	};
	req.send(null);
	nullchecking();
}

function loadMonth()
{
	
	document.getElementById('div').checked=true;
	document.getElementById('rowhidding').style.display = 'none';

	
	var sales_year=document.getElementById("year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("month");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>=1;c--)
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
    
   
    fetchPid();
	

}

function nullchecknew()
{
		var offid=document.getElementById("office_id").value;
		if(offid=="")
		{
			alert("Please Enter Office ID");
			document.getElementById("office_id").focus();
			return false;
		}
		
		
		var offname=document.getElementById("office_name").value;
		if(offname=="")
		{
			alert("Please Enter Office NAME");
			document.getElementById("office_name").focus();
			return false;
		}
		var accid=document.getElementById("accid").value;
		if(accid=="--select--")
		{
			alert("Please Select Account Unit ID");
			document.getElementById("accid").focus();
			return false;
		}
		var accofid=document.getElementById("accofid").value;
		if(accofid=="--Select--")
		{
			alert("Please Enter Account for Office ID");
			document.getElementById("accofid").focus();
			return false;
		}
		
		var year=document.getElementById("year").value;
		if(year=="")
		{
			alert("Please Enter Year");
			document.getElementById("year").focus();
			return false;
		}
		
		var month=document.getElementById("month").value;
		if(month=="")
		{
			alert("Please Select Month");
			document.getElementById("month").focus();
			return false;
		}
		
		var paybill_group_id=document.getElementById("paybill_group_id").value;
		if(paybill_group_id=="")
		{
			alert("Please Select paybill group ID");
			document.getElementById("paybill_group_id").focus();
			return false;
		}
		
		var paybill_process_id=document.getElementById("paybill_process_id").value;
		if(paybill_process_id=="")
		{
			alert("Please Select paybill Process ID");
			document.getElementById("paybill_process_id").focus();
			return false;
		}
		
		if(document.getElementById("emp").checked==true)
		{
			var employee_id=document.getElementById("employee_id").value;
			if(employee_id=="")
			{
				alert("Please Enter Employee ID");
				document.getElementById("employee_id").focus();
				return false;
			}
			
			var employee_name=document.getElementById("employee_name").value;
			if(employee_name=="")
			{
				alert("Please Enter Emplyee Name");
				document.getElementById("employee_name").focus();
				return false;
			}
			var design=document.getElementById("design").value;
			if(design=="")
			{
				alert("Please Enter Designation");
				document.getElementById("design").focus();
				return false;
			}
			
		}
		
		
}

function unfree()
{
	nullchecknew();
	
	var salary_year=0;
	var salary_month=0;
	if(document.getElementById("div").checked==true)
	{
		salary_year=document.getElementById("year").value;
		 salary_month=document.getElementById("month").value;
		var processid=document.getElementById("paybill_process_id").value;
		var url3="../../../../Unfreeze_Earnings_And_Deductions?fl=div&command=unfreeze&processid="+processid+"&year="+salary_year+"&month="+salary_month;
		var req=getTransport();
		req.open("post",url3,true);
		//alert("first-->"+url3);
		req.onreadystatechange=function()
		{
			viewResponses(req);
		};
		req.send(null);
	}
	else
	{
	salary_year=document.getElementById("year").value;
	 salary_month=document.getElementById("month").value;
	var employee_id=document.getElementById("employee_id").value;
	var processid=document.getElementById("paybill_process_id").value;
	var url="../../../../Unfreeze_Earnings_And_Deductions?fl=emp&command=unfreeze&processid="+processid+"&empid="+employee_id+"&year="+salary_year+"&month="+salary_month;
	//alert("second--->"+url);
	var req=getTransport();
	req.open("post",url,true);
	req.onreadystatechange=function()
	{
		viewResponses(req);
	};
	req.send(null);
}
}

function viewResponses(req)
{
	
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			
			//alert(req.responseText);
			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
            var tagCommand=baseresponse.getElementsByTagName("command")[0];
            var command=tagCommand.firstChild.nodeValue;
            if(command=="update")
            {
            	 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	 if(flag=="updated")
            	 {
            		 alert("Details Unfreezed Successfully");
            		 document.getElementById("employee_id").value="";
            		 document.getElementById("employee_name").value="";
            		 document.getElementById("design").value="";


            	 }
            }
            if(command=="sel")
            {
            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
          	    
          	    if(flag=='successsel')
          	    {
            	
            	var offname=baseresponse.getElementsByTagName("oname")[0].firstChild.nodeValue;	
            	document.getElementById("office_name").value=offname;
            	var itemcombo2=document.getElementById("accid");
         	   
     	    		
     	    		var accuntnam=baseresponse.getElementsByTagName("accnam")[0].firstChild.nodeValue;
     	    		
     	    		 var accuntid=baseresponse.getElementsByTagName("accid")[0].firstChild.nodeValue;
     	    	 
     	    	
     	    		
     	    	    var opt =document.createElement("option"); 
     	    	    var text=document.createTextNode(accuntnam);
     	    	    opt.setAttribute("value",accuntid);
     	    	    
     	    	    opt.appendChild(text);
     	    	    itemcombo2.appendChild(opt);  

     	    	    document.getElementById("accid").value=accuntid;
     	    	   var itemcombo3=document.getElementById("accofid");
     	    	   var ofnam=baseresponse.getElementsByTagName("acofnam")[0].firstChild.nodeValue;
   	    		
  	    		 var aofid=baseresponse.getElementsByTagName("acofid")[0].firstChild.nodeValue;
  	    	 
  	    	
  	    		
  	    	    var opt =document.createElement("option"); 
  	    	    var text=document.createTextNode(ofnam);
  	    	    opt.setAttribute("value",aofid);
  	    	    
  	    	    opt.appendChild(text);
  	    	    itemcombo3.appendChild(opt);  

  	    	    document.getElementById("accofid").value=aofid;
  	    	  var itemcombo1=document.getElementById("paybill_group_id"); 
  	    	var countpb=baseresponse.getElementsByTagName("countpb");
  	    	
  	    	
  	    	for(var j=0;j<countpb.length;j++)
  	    	{
  	    		var pbid=baseresponse.getElementsByTagName("pay_bill_gid")[j].firstChild.nodeValue;
          		 var pbdesc=baseresponse.getElementsByTagName("pbdesc")[j].firstChild.nodeValue;
          		 var option=document.createElement("option");
          		 var text=document.createTextNode(pbdesc);
          		 option.setAttribute("value",pbid);
          		 option.appendChild(text);
          		 itemcombo1.appendChild(option);
  	    		
  	    	}  
     	    	
  	    	fetchPid();
            }
		}
            
            if(command=="fetchPid")
            {
	            	 
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    
	            	    if(flag=='successpid')
	            	    {
	            	    	var paycombo=document.getElementById("paybill_process_id");
	            	    	var countpay=baseresponse.getElementsByTagName("countpay");
	            	   
	            	    	for(var j=0;j<countpay.length;j++)
	            	    	{
	            	    		var payid=baseresponse.getElementsByTagName("payid")[j].firstChild.nodeValue;
			            		 var paydesc=baseresponse.getElementsByTagName("paydesc")[j].firstChild.nodeValue;			          	 
			            		 var option=document.createElement("option");
			            		 var text=document.createTextNode(paydesc);
			            		 option.setAttribute("value",payid);
			            		 option.appendChild(text);
			            		 paycombo.appendChild(option);
	            	    		
	            	    	}
	            	    	
	            	    	
	            	    }
            }
            if(command=="fetcheid")
            {
	       
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	    
	            	    if(flag=='successemp')
	            	    {
	            	    	var ename=baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
	            	    	var desg=baseresponse.getElementsByTagName("desg")[0].firstChild.nodeValue;
	            	    	document.getElementById("employee_name").value=ename;
	            	    	document.getElementById("design").value=desg;
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("Employee_id not Belongs to this office");
	            	    	document.getElementById("employee_id").value="";	
	            	    	document.getElementById("employee_name").value="";
	            	    	document.getElementById("design").value="";
	            	    	
	            	    }
            }
	}
}
}         
function fetchPid()
{
	var accid=document.getElementById("accid").value;
	var accofid=document.getElementById("accofid").value;
	var months=document.getElementById("month").value;
	var year=document.getElementById("year").value;

	document.getElementById("paybill_process_id").innerHTML="";
	

var paygrpid=document.getElementById("paybill_group_id").value;

var url1="../../../../Unfreeze_Earnings_And_Deductions?command=fetchPid&paygrpid="+paygrpid+"&accofid="+accofid+"&accid="+accid+"&year="+year+"&month="+months;
var req=getTransport();
req.open("post",url1,true);
//alert(url1);
req.onreadystatechange=function()
{
	viewResponses(req);
};
req.send(null);

}
function empdetails()
{
	var empid=document.getElementById("employee_id").value;	
	var accofid=document.getElementById("accofid").value;	
	var url2="../../../../Unfreeze_Earnings_And_Deductions?command=fetcheid&empid1="+empid+"&accofid="+accofid;
	var req=getTransport();
	req.open("post",url2,true);
//	alert(url2);
	req.onreadystatechange=function()
	{
		viewResponses(req);
	};
	req.send(null);

}
function clear()
{
	document.getElementById("office_id").value="";
	document.getElementById("office_name").value="";
	document.getElementById("accid").value="";
	document.getElementById("accofid").value="";
	document.getElementById("month").value="";
	document.getElementById("paybill_group_id").value="";
	document.getElementById("paybill_process_id").value="";
	document.getElementById("office_id").focus();

}
function clr()
{
document.getElementById("paybill_group_id").value="";	
document.getElementById("paybill_process_id").value="";	
}
var winjob;
function jobpopup()
{
	
    if (winjob && winjob.open && !winjob.closed) 
    {
    	
       winjob.resizeTo(500,500);
       winjob.moveTo(250,250); 
       winjob.focus();
       return;
    }
    else
    {
        winjob=null;
    }

    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winjob.moveTo(250,250);  
    winjob.focus();
    
}
function doParentJob(jobid,deptid)
{
	
    document.test.dept_id.value=deptid;    
    document.getElementById("office_id").value=jobid;
   
    off_details();
   

}
function callServer1(command,param)
{

    var url="";
    var Office_Id="";
    var c= nullcheck();
    if(c==true)
    if(command=="Load")
    {
        Office_Id=document.getElementById("office_id").value;
     
        
        url="../../../../../HRE_OfficeDetailServ.view?command=Load&OfficeId="+Office_Id+"&txtDept_Id="+"TWAD";
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {      	
        	processResponse(req);
        };
        if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();
    }
} 
    
    function processResponse(req)
          {
            if(req.readyState==4)
            {
                if(req.status==200)
                {
                     
                      var OfficeId=document.getElementById("office_id");
                      
                      
                      var response=req.responseXML.getElementsByTagName("response")[0];
                      var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                      if(flag=="failure")
                      {
                         alert("failed to retrieve the values");
                        document.test.office_id.value='';
                  
                        document.test.office_id.focus();
                      }
                      else if(flag=="sessionout")
            {
                alert('Session is closed');
                try{
              
                }catch(e){}
                self.close();
                return;
            }
                      else
                      {
                                             
                         var value=response.getElementsByTagName("options");
                          for(var i=0;i<value.length;i++)
                          {
                              var tmpoption=value.item(i);
                              var id=tmpoption.getElementsByTagName("id")[0].firstChild.nodeValue;
                              var name=tmpoption.getElementsByTagName("name")[0].firstChild.nodeValue;
                              var officeAddress1=tmpoption.getElementsByTagName("officeAddress1")[0].firstChild.nodeValue;
                              var officeAddress2=tmpoption.getElementsByTagName("officeAddress2")[0].firstChild.nodeValue;
                              var officeAddress3=tmpoption.getElementsByTagName("officeAddress3")[0].firstChild.nodeValue;
                            
                            
                              document.Hrm_TransJoinForm.txtOffName.value=name;
                         
                              if(officeAddress1!="null")
                              {
                              document.Hrm_TransJoinForm.txtOffAddr.value=officeAddress1;
                              }
                              if(officeAddress2!="null")
                              {
                                document.Hrm_TransJoinForm.txtOffAddr.value+=" "+officeAddress2;
                              }
                              if(officeAddress3!="null")
                              {
                                   document.Hrm_TransJoinForm.txtOffAddr.value+=" "+officeAddress3;
                             }
                             
                             
                             
                          }
                          
                      }   
                     

            }
        }
    }


function loadOffice(id)
{   
    if(id=="" || id==null)
    {
        alert("Enter or (Select An Office..Then Click choose..)");
        document.getElementById("office_id").focus();
    }
    else
    {
            startwaiting(document.test) ;
            var dept_id=document.test.dept_id.value;
            if(dept_id=="")
                dept_id="TWAD";
            if(dept_id!="TWAD")
            {
                var url="../../../../../ServletLoadOfficeDetails.con?command=OtherOffice&ID="+id+"&DeptId="+dept_id;                    
            }
            else
            {
                var url="../../../../../ServletLoadOfficeDetails.con?command=TwadOffice&ID="+id;            
            }
            var req=getTransport();
            req.open("GET",url,true);       
            req.onreadystatechange=function()
            {                
               LoadOfficeDetails(req);             
            }
            req.send(null);        
    }
}

function nullchecking()
{
	
	document.getElementById("month").value="";
	document.getElementById("paybill_group_id").value="";
	document.getElementById("paybill_process_id").value="";

	
}

function clearss()
{
	document.getElementById("office_id").value="";
	document.getElementById("office_name").value="";
	document.getElementById("accid").value="";
	document.getElementById("accofid").value="";
	document.getElementById("month").value="";
	document.getElementById("paybill_group_id").value="";
	document.getElementById("paybill_process_id").value="";
	document.getElementById("div").checked=true;
	
}

function hide()
{
	
		
	document.getElementById('rowhidding').style.display = 'none';
	 document.getElementById("employee_id").value="";
	 document.getElementById("employee_name").value="";
	 document.getElementById("design").value="";

		
	
}

function show()
{
	
	
		document.getElementById('rowhidding').style.display = '';
		 document.getElementById("employee_id").value="";
		 document.getElementById("employee_name").value="";
		 document.getElementById("design").value="";

			
}