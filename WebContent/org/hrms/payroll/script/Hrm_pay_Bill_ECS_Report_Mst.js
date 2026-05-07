var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var ReportIDs=new Array();
var ReportDescs=new Array();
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
             else if(command=="Add")
        	 {
            	 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	 if(flag=="success")
            		 {
            		 alert("Successfully Generate ECS Report ID");
            		 clear_details();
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
             else if(command=="freeze")
        	 {
            	 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	 	if(flag=="success")
            		 {
            		 alert("ECS Report ID Freezed Successfully");
            		 clear_details_freeze();
            		 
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
	else if(document.getElementById("proc_des").value=="")
	{
	alert("Enter ECS Report ID Description ");
	clear_details();
	}
	else
		{
	var pyear=document.getElementById("pro_year").value;
	var pmonth=document.getElementById("smonth").value;
	var offID=document.getElementById("cmbOffice_code").value;
	var unit_id=document.getElementById("unit_id").value;
	var groupID=document.getElementById("pay_bill_Group_id").value;
	var pro_id=document.getElementById("pro_id").value;
	if(pro_id=="")
		pro_id=0;
	var proc_des=document.getElementById("proc_des").value;
	var url="../../../../Hrm_pay_Bill_ECS_Report_Mst?command="+cmd+"&pyear="+pyear+"&pmonth="+pmonth+"&offID="+offID+"&groupID="+groupID;
	url=url+"&pro_id="+pro_id+"&proc_des="+proc_des+"&unit_id="+unit_id;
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
	  var pro_id=document.getElementById("pro_id");
	  var child=pro_id.childNodes;
	  pro_id.removeChild(child[0]);
	  
	  var opt=document.createElement("option");
	  opt.setAttribute("value", "");
	  var txt=document.createTextNode("System Generate");
	  opt.appendChild(txt);
	  pro_id.appendChild(opt);
	  document.getElementById("proc_des").value="";
	  ShowECS_ReportID();
}
function clear_details_freeze()
{
	  var pro_id=document.getElementById("pro_id");
	  var child=pro_id.childNodes;
	  pro_id.removeChild(child[0]);
	  
//	  var opt=document.createElement("option");
//	  opt.setAttribute("value", "");
//	  var txt=document.createTextNode("System Generate");
//	  opt.appendChild(txt);
//	  pro_id.appendChild(opt);
	  document.getElementById("proc_des").value="";
	  ShowECS_ReportID();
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

function loadECSReportID(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
//	alert(flag);
	if(flag=="success"){
		var tbody=document.getElementById("ecsid");
		tbody.innerHTML="";
		var cnt=baseresponse.getElementsByTagName("count");
//		alert(cnt.length);
		for(var i=0;i<cnt.length;i++)
			{
			var ReportID=baseresponse.getElementsByTagName("ReportID")[i].firstChild.nodeValue;
			var ReportDesc=baseresponse.getElementsByTagName("ReportDesc")[i].firstChild.nodeValue;
			var StatusID=baseresponse.getElementsByTagName("StatusID")[i].firstChild.nodeValue;
			
			ReportIDs[i]=ReportID;
			ReportDescs[i]=ReportDesc;
			var row=document.createElement("tr");
			
			var td=document.createElement("td");
			td.setAttribute("id", "id"+i);
			
			if(StatusID=="7")
			td.innerHTML="Freezed";
			else
				{
				var a=document.createElement("a");
				a.setAttribute("href", "#");
				a.setAttribute("onclick", "setValue("+i+")");
				var txt=document.createTextNode("Edit");
				a.appendChild(txt);
				td.appendChild(a);
				}
			row.appendChild(td);
			
			var td1=document.createElement("td");
			td1.innerHTML=i+1;
			td1.setAttribute("align","center");
			row.appendChild(td1);
			
			var td1=document.createElement("td");
			td1.innerHTML=ReportID;
			td1.setAttribute("align","center");
			row.appendChild(td1);
			
			var td1=document.createElement("td");
			td1.innerHTML=ReportDesc;
			td1.setAttribute("align","center");
			row.appendChild(td1);
			
			tbody.appendChild(row);
			if(StatusID=="7")
			document.getElementById("id"+i).style.color="Green";
			}
		
	}
	else if(flag=="freeze")
		{
		
		alert("Please Freeze Previous Month ECS Report ID");
		javascript:location.reload(true);
		
		}
	else 
		{
//		alert("HAI");
		var tbody=document.getElementById("ecsid");
		tbody.innerHTML="";
		var row=document.createElement("tr");
		var td1=document.createElement("td");
		td1.innerHTML="There is No Existing Details for this Month";
		td1.setAttribute("align","center");
		td1.setAttribute("colspan","4");
		row.appendChild(td1);
		tbody.appendChild(row);
		}
	
}