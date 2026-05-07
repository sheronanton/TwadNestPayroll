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
function clearall()
{ 
	   document.salary_details.cmbAcc_UnitCode.selectedIndex = 0;
	   document.salary_details.cmbOffice_code.selectedIndex = 0;
      
       document.salary_details.eff_month.selectedIndex = 0;
       document.getElementById('pay_bill_subgroup_id').length = 1;
       document.getElementById("pro_id").selectedIndex=0;
       document.salary_details.pay_bill_subgroup_id.selectedIndex = 0;
       document.salary_details.pay_bill_group_id.selectedIndex= 0;
}
function changegroup()
{
	//document.getElementById("pay_bill_group_id").selectedIndex = 0;
	document.getElementById("pro_id").selectedIndex = 0;
	document.getElementById("pay_bill_subgroup_id").selectedIndex = 0;
	//getPay_sub();
}

function type_function(type){
	if(type=='all'){
		document.getElementById("sub").style.display='none';
	}
	else{
		document.getElementById("sub").style.display='';
	}
	
}


function enable(columnid)
{
	var lengthid=columnid+"_length";
	var orderid=columnid+"_order";
	document.getElementById(lengthid).value="";
	document.getElementById(orderid).value="";
	if(document.getElementById(columnid).checked==true)
	{
		document.getElementById(lengthid).readOnly=false;
		document.getElementById(orderid).disabled=false;

	}
	else
	{
		document.getElementById(lengthid).readOnly=true;
		document.getElementById(orderid).disabled=true;
	}
	
}
function call(command)
{
xmlhttp=getxmlhttpObject();
if(xmlhttp==null)
{
    alert("Your borwser doesnot support AJAX");
    return;
    }   
        var office_id;
        var url="";
        if(command=="print")
        { 
                if(nullCheck())
                {
                	  txtOffId=document.getElementById("txtOffId").value;
                      eff_month=document.getElementById("eff_month").value;
                      eff_year=document.getElementById("eff_year").value;
                      url="../../../../../Hrm_pay_Bill_ECS_Report_All?command=print&txtOffId="+txtOffId+"&eff_month="+eff_month+"&eff_year="+eff_year;
                      xmlhttp.open("GET",url,true);
                      xmlhttp.onreadystatechange=stateChanged;
                      xmlhttp.send(null);       
        }
    }
}


function loadMonth()
{
	
	var sales_year=document.getElementById("eff_year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	sales_year=parseInt(sales_year);
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=parseInt(month)+1;
    year=parseInt(year);
    var sales_year=document.getElementById("eff_year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("eff_month");
    var child=sales_month.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
        sales_month.removeChild(child[c]);
    }
    if(sales_year>year)
    {
    	alert("year is should be "+year+" or less than "+year);
    }
    else
    {
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
//    alert(year);
//    alert(month);

   
   if(year==sales_year)
   {
	   month=month-1;
	   for(i=month;i>=0;i--)
	    {
	        var opt =document.createElement("option"); 
	        var text=document.createTextNode(monthNames[i]);
	        
	        opt.setAttribute("value",i+1);
	        opt.appendChild(text);
	        sales_month.appendChild(opt);
	       
	    }
   }
   else
   {
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
   }
    }
    document.getElementById("eff_month").selectedIndex=0;
  
    ShowECS_ReportID();
   
}
function nullCheck()
{
//	if (document.salary_details.cmbAcc_UnitCode.selectedIndex == 0) {
//		alert("Select Accounting Unit Code");
//		return false;
//	}
//	else if (document.salary_details.cmbOffice_code.selectedIndex == 0) {
//		alert("Enter Accounting For Office Code");
//		return false;
//	}
	//alert(document.getElementById("pro_id").value);
	 if (document.salary_details.eff_year.value.length!=4) {
		alert("Enter Valid Year");
		return false;
	}

	 else if(document.getElementById("pro_id").value=="")
	 {
		 alert("Salary Process Id not found for this Month");
		 return false;
	 }

	else if(document.getElementById("group").checked==false){
	 if (document.salary_details.pay_bill_subgroup_id.selectedIndex == 0) {
		alert("Select the Paybill Sub Group");
		return false;
	}
	 else
	 {
		 
		 checkprocess();
		
		
	 }
	}
	else
	{
		   //ddocument.getElementById('pop1').style.display='block';
		 checkprocess();
		
	}
}
function checkprocess(){
	
	var processid=document.salary_details.pro_id.value;


	var  url="../../../../Hrm_pay_Bill_ECS_Report_All?command=pro_status&processid=" + processid;
	     var req=getTransport();
	     req.open("GET",url,true);   
	     req.onreadystatechange=function()
	     {
	    	 processresponse(req);
	   	 
	     };   
	     req.send(null);
}
function paybillprocessing()
{
	//alert("Come here");
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var syear=document.getElementById("eff_year").value;
	var smonth=document.getElementById("eff_month").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_bill_group_id").value;	
	var pay_process_id=document.getElementById("pro_id").value;
	document.getElementById('pop1').style.display='block';

	
	var url = "../../../../Hrm_Pay_Bill_EarnRecv_Calculation?command=PayBill_Process&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&unit_code="+unit_code;
			//alert(url);
			  var req=getTransport();
			  //alert(req);
			     req.open("POST",url,true);   
			     req.onreadystatechange=function()
			     {
			    
			   	  if(req.readyState==4)
			   	     { 
			   	         if(req.status==200)
			   	         {
		   	        	 alert("Pay Bill Processing Calculation Succeeded");
		   	        	
					    
		   	        	document.salary_details.submit();
		   	        	document.getElementById('pop1').style.display='none';
		   	        	 
		   	         }
		   	     }
		     };
			     req.send(null);
	 
}
function processresponse(req)
{
	 if(req.readyState==4)
	     { 
	         if(req.status==200)
	         {
    var response=req.responseXML.getElementsByTagName("response")[0];
    var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
   
 	if(res=="success")
 	{
 		//alert("Hello");
 	     var PAYBILL_PROC_REQUIRED=response.getElementsByTagName("PAYBILL_PROC_REQUIRED")[0].firstChild.nodeValue;
 	    // alert(PAYBILL_PROC_REQUIRED);
 	     if(PAYBILL_PROC_REQUIRED=='Y')
 	     {
 	    	//alert("Kindly Do Paybill Processing");
 	    	paybillprocessing();
 	     }
 	     else
 	    	 document.salary_details.submit();
 	}
 	else
 		alert("Kindly Do Paybill Processing");
	     }
	     }
}
function getPay_sub(){
	getPayProcess();
	var pay_bill_group_id=document.salary_details.pay_bill_group_id.value;
	var txtOffId=document.salary_details.txtOffId.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../Hrm_pay_Bill_ECS_Report_All?command=Get&paygroup=" + pay_bill_group_id+"&txtOffId="+txtOffId;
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
		    			 document.forms["salary_details"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
}



function getPayProcess()
{
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../Hrm_pay_Bill_ECS_Report_All?command=getdetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
	xmlhttp.open("GET", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("pro_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>0;c--)
		   {
			   bank.removeChild(child[c]);
		   }
		if (xmlhttp.readyState == 4) {
			if (xmlhttp.status == 200) {
				 var i=0;
	 	    var responsee="";
	 	  responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
				var bank_id = responsee.getElementsByTagName("pay").length;
				if (command1 == "PAY_PROCESS_ID") {
					if (flag1 == 'success') {
						var value=responsee.getElementsByTagName("pay").length;
	                  var option=document.createElement("OPTION");
	                 for(var i=0;i<value;i++)
	                  {
	                      var id=responsee.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	                      var name=responsee.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	                      var option=document.createElement("OPTION");
	                        option.text=id+"-"+name;
	                        option.value=id;
	                        try
	                        {
	                       	 bank.add(option);
	                        }
	                        catch(errorObject)
	                        {
	                       	 bank.add(option,null);
	                        }
	                  }
					}else if(flag1 == 'notexist'){
						//alert("Data Not Found");
					} else {
						//alert("Failure in loading values");
					}
				} 
			}
		}
	};
	xmlhttp.send(null);

}




function ShowECS_ReportID()
{
	var pyear=document.getElementById("eff_year").value;
	var pmonth=document.getElementById("eff_month").value;
	var offID=document.getElementById("cmbOffice_code").value;
	var groupID=document.getElementById("pay_bill_group_id").value;
	var url="../../../../Hrm_pay_Bill_ECS_Report_Mst?command=getECSID&pyear="+pyear+"&pmonth="+pmonth+"&offID="+offID+"&groupID="+groupID;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse_new(req);
	    };
	    req.send(null);
}
function processResponse_new(req)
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
			
		}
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
	
	}
	else if(flag=="freeze")
		{
		
//		alert("Please Freeze Previous Month ECS Report ID");
		
		
		}
	else 
		{
//		alert("Please Create  ECS Report ID for this Month");
		
		}
	
}
