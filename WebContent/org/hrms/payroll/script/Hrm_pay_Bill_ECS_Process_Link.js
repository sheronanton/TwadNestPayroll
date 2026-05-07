var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var LinkedPayProcessIDs=new Array();
var PayProcessIDs=new Array();
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
function getTransport(){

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

function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("pro_year").value=year;
	 loadMonth();
	 
}

function loadMonth()
{
//	alert("load month------->");
	var sales_year=document.func_as_pay_ele_form.pro_year.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    
  

    month=month+1;
   
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
     
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
	 
       sales_month.removeChild(child[c]);
   }
  // var months=month-3;
  // alert("months==>"+months);
    for(i=month-1;i>=0;i--)
    {
    	
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);

        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    document.getElementById("supp_type").selectedIndex=0;
    document.getElementById("supp").style.display='none';
   
}

function take_year()
{
	var yr=document.getElementById('pro_year').value;
	 var dt=new Date();
	 var year=dt.getFullYear();
	 if(yr=="")
	 {
		 alert("Please Enter Year");
		 document.getElementById('pro_year').focus();
		 document.getElementById('smonth').selectedIndex=0;
		 return false;

	 }
	 else if((yr<1960) || (yr>year))
	 {
		 alert("Please Enter Valid year");
		 document.getElementById('pro_year').value="";
		 document.getElementById('smonth').selectedIndex=0;
		 return false;
	 }
	 getStatusId1();
}


function isNumberKey(evt)
{
	var charCode = (evt.which) ? evt.which : event.keyCode
			if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
			{                
				return true;
			}
			else
			{
				alert("Enter Only Numbers");
				return false;
			}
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
             if(command=="getECSID")
            	 {
            	 	loadECSReportID(baseresponse);
            	 }
             if(command=="GetPayProcessID")
        	 {
        	 	loadGetPayProcessID(baseresponse);
        	 }
             else if(command=="Add")
        	 {
            	 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	 if(flag=="success")
            		 {
            		 alert("Successfully Generate ECS Report ID");
            		 clear_details1();
            		 }
         	 	
         	 }
             else if(command=="update")
        	 {
            	 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	 	if(flag=="success")
            		 {
            		 alert("Updated Successfully");
            		 clear_details();
            		 
            		 }
         	 	
         	 }
			
		}
	}
}
function CallServer(cmd)
{
	if(document.getElementById("pro_year").value=="")
		{
		alert("Enter Process Year");
		javascript:location.reload(true);
		}
	else if(document.getElementById("smonth").value=="0")
		{
		alert("Select Process Month");
		javascript:location.reload(true);
		}
	
	else
		{
	var pyear=document.getElementById("pro_year").value;
	var pmonth=document.getElementById("smonth").value;
	var offID=document.getElementById("cmbOffice_code").value;
	var unit_id=document.getElementById("unit_id").value;
	var groupID=document.getElementById("pay_bill_Group_id").value;
	var ecsID=document.getElementById("ecsID").value;
	var surl="";
	for(var j=0;j<PayProcessIDs.length;j++)
		{
//		alert(PayProcessIDs[j]);
		if(document.getElementById(PayProcessIDs[j]).checked==true)
			surl=surl+"&pay_process_id="+PayProcessIDs[j];
		}

	var url="../../../../Hrm_pay_Bill_ECS_Process_Link?command="+cmd+"&pyear="+pyear+"&pmonth="+pmonth+"&offID="+offID+"&groupID="+groupID;
	url=url+"&ecsID="+ecsID+"&unit_id="+unit_id+surl;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		}
	}
function clear_details()
{
	
		document.getElementById("ecsID").innerHTML="";
		
		ShowECS_ReportID();
}
function clear_details1()
{
	
		document.getElementById("linked").innerHTML="";
		document.getElementById("proids").innerHTML="";
		GetPayProcessID();
}
function ShowECS_ReportID()
{
	var pyear=document.getElementById("pro_year").value;
	var pmonth=document.getElementById("smonth").value;
	var offID=document.getElementById("cmbOffice_code").value;
	var groupID=document.getElementById("pay_bill_Group_id").value;
	var url="../../../../Hrm_pay_Bill_ECS_Report_Mst?command=getECSID&pyear="+pyear+"&pmonth="+pmonth+"&offID="+offID+"&groupID="+groupID;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}

function GetPayProcessID()
{
	var pyear=document.getElementById("pro_year").value;
	var pmonth=document.getElementById("smonth").value;
	var offID=document.getElementById("cmbOffice_code").value;
	var groupID=document.getElementById("pay_bill_Group_id").value;
	var ecsID=document.getElementById("ecsID").value;
	var url="../../../../Hrm_pay_Bill_ECS_Process_Link?command=GetPayProcessID&pyear="+pyear+"&pmonth="+pmonth+"&offID="+offID+"&groupID="+groupID+"&ecsID="+ecsID;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}

function setValue(i)
{
	ReportID=ReportIDs[i];
	ReportDesc=ReportDescs[i];;
	 var pro_id=document.getElementById("pro_id");
	  var child=pro_id.childNodes;
	  pro_id.removeChild(child[0]);
	  
	  var opt=document.createElement("option");
	  opt.setAttribute("value", ReportID);
	  var txt=document.createTextNode(ReportDesc);
	  opt.appendChild(txt);
	  pro_id.appendChild(opt);
	  document.getElementById("proc_des").value=ReportDesc;
}
function loadGetPayProcessID(baseresponse)
{

	var flag=baseresponse.getElementsByTagName("flag_ext")[0].firstChild.nodeValue;

	if(flag=="success"){
	

		var tbody=document.getElementById("linked");
		tbody.innerHTML="";
		var cnt=baseresponse.getElementsByTagName("count_ext");
		for(var i=0;i<cnt.length;i++)
		{
		var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
		var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
		LinkedPayProcessIDs[i]=PAY_PROCESS_ID;
		var input=document.createElement("input");
		input.setAttribute("type", "checkbox");
		input.setAttribute("id", PAY_PROCESS_ID);
		input.setAttribute("name", "pro_id");
		input.setAttribute("checked", "checked");
		input.setAttribute("onclick", "checked_event("+PAY_PROCESS_ID+")");
		var txt=document.createTextNode(PAY_PROCESS_ID+" - "+PAY_PROCESS_DESC);
		var p=document.createElement("p");
		tbody.appendChild(input);
		tbody.appendChild(txt);
		tbody.appendChild(p);
	}
	
	}
	else
		{
		document.getElementById("linked").innerHTML="";
		}
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success"){
		var tbody=document.getElementById("proids");
		tbody.innerHTML="";
		var cnt=baseresponse.getElementsByTagName("count");
		for(var i=0;i<cnt.length;i++)
		{
		var PAY_PROCESS_ID=baseresponse.getElementsByTagName("ReportID")[i].firstChild.nodeValue;
		var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("ReportDesc")[i].firstChild.nodeValue;
		PayProcessIDs[i]=PAY_PROCESS_ID;
		var input=document.createElement("input");
		input.setAttribute("type", "checkbox");
		input.setAttribute("id", PAY_PROCESS_ID);
		input.setAttribute("name", "pro_id");
		input.setAttribute("onclick", "checked_event("+PAY_PROCESS_ID+")");
		var txt=document.createTextNode(PAY_PROCESS_ID+" - "+PAY_PROCESS_DESC);
		var p=document.createElement("p");
		tbody.appendChild(input);
		tbody.appendChild(txt);
		tbody.appendChild(p);
		}
	}
	else
		{
		document.getElementById("proids").innerHTML="";
		alert("Pay process ID not found");
		}
		
		

	
	}
function loadECSReportID(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
//	alert(flag);
	if(flag=="success"){
		var tbody=document.getElementById("ecsID");
		tbody.innerHTML="";
		var cnt=baseresponse.getElementsByTagName("count");
//		alert(cnt.length);
		for(var i=0;i<cnt.length;i++)
			{
			var ReportID=baseresponse.getElementsByTagName("ReportID")[i].firstChild.nodeValue;
			var ReportDesc=baseresponse.getElementsByTagName("ReportDesc")[i].firstChild.nodeValue;
			var StatusID=baseresponse.getElementsByTagName("StatusID")[i].firstChild.nodeValue;
			
			if(StatusID=="1")
				{	
			
				 
				  var opt=document.createElement("option");
				  opt.setAttribute("value", ReportID);
				  var txt=document.createTextNode(ReportID+" - "+ReportDesc);
				  opt.appendChild(txt);
				  tbody.appendChild(opt);
				
				}
			}
		GetPayProcessID();
	}
	else if(flag=="freeze")
		{
		
		alert("Please Freeze Previous Month ECS Report ID");
		javascript:location.reload(true);
		
		}
	else 
		{
		alert("Please Create  ECS Report ID for this Month");
		javascript:location.reload(true);
		}
	
}