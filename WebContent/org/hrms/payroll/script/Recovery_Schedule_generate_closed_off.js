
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

function loadMonth()
{
	
	var sales_year=document.recovery_schedule_cl_off.syear.value;
	var length=sales_year.length;
//	alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.recovery_schedule_cl_off.syear.value;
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
   
   if(sales_year>year)
   {
   	alert("year is should be "+year+" or less than "+year);
   }
   else
   {
	    if(sales_year!=year){
 	       month=12;
 	    
 }
    
// alert(year);
// alert(month);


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
   payprocessid1();
}

function payprocessid1()
{

	var pro=document.getElementById("pay_process_id");
	 var child=pro.childNodes;
	   for(var c=child.length-1;c>=0;c--)
	   {
		   pro.removeChild(child[c]);
	   }
	
	var acc_unit_id=document.getElementById("cmbAcc_UnitCode").value;
	var acc_office_code=document.getElementById("cmbOffice_code").value;
	var sales_year=document.getElementById("syear").value;
	var sales_month=document.getElementById("smonth").value;
	var group=document.getElementById("pay_bill_group_id").value;
	var url="../../../../Recovery_Schedule_Generation_closed_off?command=LoadProcess&acc_unit_id="+acc_unit_id+"&acc_office_code="+acc_office_code+"&sales_year="+sales_year+"&sales_month="+sales_month+"&group="+group;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    }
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
	            
	              
	              if(command=="LoadProcess")
	              {
	                    loadProcess(baseresponse);
	              }
	              
	              
	              
		}
		
	}
	
}
function loadProcess(baseresponse)
{

    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
  //  alert(flag);
    if(flag=='success')
    {
    	
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("pay_process_id");
         for(var i=0;i<count.length;i++)
         {
            var process_id=baseresponse.getElementsByTagName("SALARY_PROCESS_ID")[i].firstChild.nodeValue;
            var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
           
            var opt =document.createElement("option"); 
            var text=document.createTextNode(process_id+"-"+PAY_PROCESS_DESC);
            opt.setAttribute("value",process_id);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
    }
}

function GenerateReport()
{
	var acc_unit_id=document.getElementById("cmbAcc_UnitCode").value;
	var acc_office_code=document.getElementById("cmbOffice_code").value;
	var sales_year=document.getElementById("syear").value;
	var sales_month=document.getElementById("smonth").value;
	var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var month_name=monthNames[parseInt(sales_month)-1];
	var pay_process_id=document.getElementById("pay_process_id").value;
	var pay_bill_group_id=document.getElementById("pay_bill_group_id").value;
	var recovery_code=document.getElementById("recovery_code").value;
	var cmbreporttype=document.getElementById("cmbreporttype").value;
	var url="../../../../Recovery_Schedule_Generation_closed_off?month_name="+month_name+"&acc_unit_id="+acc_unit_id+"&acc_office_code="+acc_office_code;
	url=url+"&sales_year="+sales_year+"&sales_month="+sales_month+"&pay_process_id="+pay_process_id+"&pay_bill_group_id="+pay_bill_group_id;
	url=url+"&recovery_code="+recovery_code+"&cmbreporttype="+cmbreporttype;
	//alert(url);
	document.recovery_schedule.action=url;
    document.recovery_schedule.submit();
	
}

function nullcheck()
{
 if((document.getElementById("smonth").value=="" ) || (document.getElementById("smonth").value==0 ) || (document.getElementById("smonth").value==null))
	 {
	  alert("please select month");
	  return false;
	 }
 else if((document.getElementById("pay_process_id").value=="" ) || (document.getElementById("pay_process_id").value==0 ) || (document.getElementById("pay_process_id").value==null))
	 {
	  alert("Please selecyt Pay Process Id");
	  return false;
	 }
 else if((document.getElementById("recovery_code").value=="" ) || (document.getElementById("recovery_code").value==0 ) || (document.getElementById("recovery_code").value==null))
 {
  alert("Please selecyt Recovery Type");
  return false;
 }
 return true;
}




