var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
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

function ChangeFromDate()
{
	
	clearpartial();
	//alert("clear");
	if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
		alert("Enter  Year");
	}
	else{
	var sales_year=document.acting_arrangement.syear.value;
	var sales_month=document.acting_arrangement.smonth.value;
	if(sales_month<=9)
		document.acting_arrangement.from_date.value="01/0"+sales_month+"/"+sales_year;
	else
	document.acting_arrangement.from_date.value="01/"+sales_month+"/"+sales_year;
	
	
	//alert( 32 - new Date(sales_year, sales_month-1, 32).getDate());
	
	
	  var nodays=32 - new Date(sales_year, sales_month-1, 32).getDate();
     document.acting_arrangement.no_of_days.value=nodays;
     if(sales_month<=9)
	  document.acting_arrangement.to_date.value=nodays+"/0"+sales_month+"/"+sales_year;
     else
    	 document.acting_arrangement.to_date.value=nodays+"/"+sales_month+"/"+sales_year;
	
     return true;
	}
}
function clearpartial()
{
	
//	document.acting_arrangement.txtEmployeeid.value="";
//	document.getElementById("emp_name").value="";
//	document.getElementById("desg_name").value="";
	//alert("test1");
	document.getElementById("no_of_days").value="";
	document.getElementById("no_days_present").value="";
	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	document.getElementById("total_days").value="";
	document.getElementById("remark").value="";
	
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	
	
}
function clear_all(){
	document.acting_arrangement.syear.value="";
	document.acting_arrangement.smonth.selectedIndex=0;
	document.acting_arrangement.txtEmployeeid.value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	//alert("test1");
	document.getElementById("from_date").value="";
	document.getElementById("to_date").value="";
	document.getElementById("no_of_days").value="";
	document.getElementById("no_days_present").value="";
	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	document.getElementById("total_days").value="";
	document.getElementById("remark").value="";
	
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
}
function Checkdays()
{

	
	DaysChange();
	 $no_days=$('#no_of_days').val();
	  $no_days_present=$('#no_days_present').val();
	 $no_days=parseInt($no_days);
	 $no_days_present=parseInt($no_days_present);	 
	if($no_days<$no_days_present)
	{
		
		alert("your Entry is exceeded the no. of days");
	  
		document.getElementById("no_days_present").focus();
	}
	

	document.acting_arrangement.total_days.value=$no_days_present;
	 $no_days_with_pay=$('#no_days_with_pay').val();
	 if($no_days_with_pay!=="")
	 {
	 
		  $no_days_with_pay=parseInt($no_days_with_pay);
		  $remain=$no_days-$no_days_present;
		  if($remain<$no_days_with_pay)
			{
				
				alert("Your Entry is exceeded the no.of days");
				document.getElementById("no_days_with_pay").focus();
			}
		  document.acting_arrangement.total_days.value=$no_days_present+$no_days_with_pay;
	 }
	 $no_days_half_pay=$('#no_days_half_pay').val();
	 if($no_days_half_pay!=="")
	 {
		 $no_days_half_pay=parseInt($no_days_half_pay);
		 $remain=$remain-$no_days_with_pay;
		 if($remain<$no_days_half_pay)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("no_days_half_pay").focus();
		 }
		 document.acting_arrangement.total_days.value=$no_days_present+$no_days_with_pay+$no_days_half_pay;
		 
	 }
	 $no_days_without_pay=$('#no_days_without_pay').val();
	 if($no_days_without_pay!=="")
	 {
		 $no_days_without_pay=parseInt($no_days_without_pay);
		 
		 $remain=$remain-$no_days_half_pay;
		 if($remain<$no_days_without_pay)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("no_days_without_pay").focus();
		 }
		 document.acting_arrangement.total_days.value=$no_days_present+$no_days_with_pay+$no_days_half_pay+$no_days_without_pay;
	 }
	 $suspension_days_five=$('#suspension_days_five').val();
	 if($suspension_days_five!=="")
	 {
		 $suspension_days_five=parseInt($suspension_days_five);
		 $remain=$remain-$no_days_without_pay;
		 if($remain<$suspension_days_five)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("suspension_days_five").focus();
		 }
		 
		 document.acting_arrangement.total_days.value=$no_days_present+$no_days_with_pay+$no_days_half_pay+$no_days_without_pay+$suspension_days_five;
		 
	 }
	 $suspension_days_seven=$('#suspension_days_seven').val();
	 if($suspension_days_seven!=="")
	 {
		 $suspension_days_seven=parseInt($suspension_days_seven);
		
		 $remain=$remain-$suspension_days_five;
		$total= $no_days_present+$no_days_with_pay+$no_days_half_pay+$no_days_without_pay+$suspension_days_five+$suspension_days_seven;
		 if($remain<$suspension_days_seven)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 
		 }
		
		 document.acting_arrangement.total_days.value=$total;
		
	 }
	 
	 
	
}

function DaysChange()
{
	//alert("Welcome");
	var to_date=document.getElementById("to_date").value;
	if(to_date!=""){
	days=to_date.substring(0,2);
	 if(days=="08" )
	    	days="8";
	    	
	 else if(days=="09")
		 days="9";

	
    days=parseInt(days);
   
	//alert(days);
    
	document.getElementById("no_of_days").value=days;
	}
}

function loadMonth()
{
	
	var sales_year=document.acting_arrangement.syear.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.acting_arrangement.syear.value;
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
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}
function checkvalidation()
{
	
	if($('#txtEmployeeid').val()=="")
{
	alert(" Enter the Employee Id");
	return false;
	
}

else if($('#syear').val()=="")
{
	alert("Please Enter the Salary Year");
	return false;
}
else if($('#smonth').val()=="")
	
{
	alert("Please Select the Salary Month");
	return false;
	
}
else if($('#no_of_days').val()!=$('#total_days').val())
{
	
	
		alert("No. of days and total no. of days values mismatched");
		return false;
	
}



return true;
	
}




$(document).ready(function(){
	
		
	$("#CmdAdd").click(function(){
		var val=checkvalidation();
		//alert(val);
		if(val)
		{
	    $office_id=$('#txtOffId').val();
		$sales_year= $('#syear').val(); 
		//alert($sales_year);
		$sales_month=$('#smonth').val();
		$account_unit_code=$('#cmbAcc_UnitCode').val();
		$account_office_code=$('#cmbOffice_code').val();
		$employee_id=$('#txtEmployeeid').val();
		$employee_name=$('#emp_name').val();
	    $from_date=$('#from_date').val();
	    $to_date=$('#to_date').val();
	    $no_days_present=$('#no_days_present').val();
	    $no_days_with_pay=$('#no_days_with_pay').val();
	    $no_days_half_pay=$('#no_days_half_pay').val();
	    $no_days_without_pay=$('#no_days_without_pay').val();
	    $suspension_days_five=$('#suspension_days_five').val();
	    $suspension_days_seven=$('#suspension_days_seven').val();
	    $total_days=$('#total_days').val();
	    $remark=$('#remark').val();
	   
	     var url="../../../../Hrm_Pay_acting_arrangement?command=Addition&acc_unit_id="+$account_unit_code+"&acc_office_code="+$account_office_code+"&sales_year="+$sales_year+"&sales_month="+$sales_month;
	         url=url+"&employee_id="+$employee_id+"&employee_name="+$employee_name+"&from_date="+$from_date+"&to_date="+$to_date+"&no_days_present="+$no_days_present;
	         url=url+"&no_days_with_pay="+$no_days_with_pay+"&no_days_half_pay="+$no_days_half_pay+"&no_days_without_pay="+$no_days_without_pay+"&suspenision_days_five="+$suspension_days_five;
	         url=url+"&suspension_days_seven="+$suspension_days_seven+"&total_days="+$total_days+"&remark="+$remark+"&office_id="+$office_id;

	         
	         
	         
	         
	        var req=getTransport();
	 	    req.open("GET",url,true);
	 	    req.onreadystatechange=function()
	 	    {
	 	        processResponse(req);
	 	    };
	 	    req.send(null);
		}

	});


	$("#CmdUpdate").click(function(){
	
		var val=checkvalidation();
		if(val)
		{

		    $office_id=$('#txtOffId').val();
			$sales_year= $('#syear').val(); 
			
			$sales_month=$('#smonth').val();
			$account_unit_code=$('#cmbAcc_UnitCode').val();
			$account_office_code=$('#cmbOffice_code').val();
			$employee_id=$('#txtEmployeeid').val();
			$employee_name=$('#emp_name').val();
		    $from_date=$('#from_date').val();
		    $to_date=$('#to_date').val();
		    $no_days_present=$('#no_days_present').val();
		    $no_days_with_pay=$('#no_days_with_pay').val();
		    $no_days_half_pay=$('#no_days_half_pay').val();
		    $no_days_without_pay=$('#no_days_without_pay').val();
		    $suspension_days_five=$('#suspension_days_five').val();
		    $suspension_days_seven=$('#suspension_days_seven').val();
		    $total_days=$('#total_days').val();
		    $remark=$('#remark').val();
		   
		    var url="../../../../Hrm_Pay_acting_arrangement?command=Update&acc_unit_id="+$account_unit_code+"&acc_office_code="+$account_office_code+"&sales_year="+$sales_year+"&sales_month="+$sales_month;
		         url=url+"&employee_id="+$employee_id+"&employee_name="+$employee_name+"&from_date="+$from_date+"&to_date="+$to_date+"&no_days_present="+$no_days_present;
		         url=url+"&no_days_with_pay="+$no_days_with_pay+"&no_days_half_pay="+$no_days_half_pay+"&no_days_without_pay="+$no_days_without_pay+"&suspenision_days_five="+$suspension_days_five;
		         url=url+"&suspension_days_seven="+$suspension_days_seven+"&total_days="+$total_days+"&remark="+$remark+"&office_id="+$office_id;

		         
		         
		         
		         
		        var req=getTransport();
		 	    req.open("GET",url,true);
		 	    req.onreadystatechange=function()
		 	    {
		 	        processResponse(req);
		 	    };
		 	    req.send(null);
			
		}
	
	});
	
	$("#CmdValidate").click(function(){
		
		var val=checkvalidation();
		if(val)
		{

		    $office_id=$('#txtOffId').val();
			$sales_year= $('#syear').val(); 
			//alert($sales_year);
			$sales_month=$('#smonth').val();
			$account_unit_code=$('#cmbAcc_UnitCode').val();
			$account_office_code=$('#cmbOffice_code').val();
			$employee_id=$('#txtEmployeeid').val();
			$employee_name=$('#emp_name').val();
		    $from_date=$('#from_date').val();
		    $to_date=$('#to_date').val();
		    $no_days_present=$('#no_days_present').val();
		    $no_days_with_pay=$('#no_days_with_pay').val();
		    $no_days_half_pay=$('#no_days_half_pay').val();
		    $no_days_without_pay=$('#no_days_without_pay').val();
		    $suspension_days_five=$('#suspension_days_five').val();
		    $suspension_days_seven=$('#suspension_days_seven').val();
		    $total_days=$('#total_days').val();
		    $remark=$('#remark').val();
		   
		    var url="../../../../Hrm_Pay_acting_arrangement?command=Validate&acc_unit_id="+$account_unit_code+"&acc_office_code="+$account_office_code+"&sales_year="+$sales_year+"&sales_month="+$sales_month;
		         url=url+"&employee_id="+$employee_id+"&employee_name="+$employee_name+"&from_date="+$from_date+"&to_date="+$to_date+"&no_days_present="+$no_days_present;
		         url=url+"&no_days_with_pay="+$no_days_with_pay+"&no_days_half_pay="+$no_days_half_pay+"&no_days_without_pay="+$no_days_without_pay+"&suspenision_days_five="+$suspension_days_five;
		         url=url+"&suspension_days_seven="+$suspension_days_seven+"&total_days="+$total_days+"&remark="+$remark+"&office_id="+$office_id;

		         
		         
		         
		         
		        var req=getTransport();
		 	    req.open("GET",url,true);
		 	    req.onreadystatechange=function()
		 	    {
		 	        processResponse(req);
		 	    };
		 	    req.send(null);
			
		}
	
	
	});
	
//	$("#CmdClear").click(function(){
//		
//		document.acting_arrangement.reset();
//		 document.getElementById("CmdAdd").disabled=false;
//    	 document.getElementById("CmdUpdate").disabled=true;
//    	 document.getElementById("CmdDelete").disabled=true;
//    	 document.getElementById("CmdValidate").disabled=true;
//		
//	});
	
	
	$("#CmdDelete").click(function(){
	
		$sales_year= $('#syear').val();
		$sales_month=$('#smonth').val();		
		$employee_id=$('#txtEmployeeid').val();
		var url="../../../../Hrm_Pay_acting_arrangement?command=Delete&sales_year="+$sales_year+"&sales_month="+$sales_month+"&employee_id="+$employee_id;
		
		  var req=getTransport();
	 	    req.open("GET",url,true);
	 	    req.onreadystatechange=function()
	 	    {
	 	        processResponse(req);
	 	    };
	 	    req.send(null);
		
		
	});
	

});



function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	            
	              
	              if(command=="Addition")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");
	            	    	//document.acting_arrangement.reset();
	            	    	clear();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="Update")
	              {
	            	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  //  alert(flag);
		            	    if(flag=='success')
		            	    {
		            	    	alert("Record Updated Successfully");
		            	    	//document.acting_arrangement.reset();
		            	    	 document.getElementById("CmdAdd").disabled=false;
		            	    	 document.getElementById("CmdUpdate").disabled=true;
		            	    	 document.getElementById("CmdDelete").disabled=true;
		            	    	 document.getElementById("CmdValidate").disabled=true;
		            	    	 clear();
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="Delete")
	              {
	            	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  //  alert(flag);
		            	    if(flag=='success')
		            	    {
		            	    	alert("Record Deleted Successfully");
		            	    	//document.acting_arrangement.reset();
		            	    	 document.getElementById("CmdAdd").disabled=false;
		            	    	 document.getElementById("CmdUpdate").disabled=true;
		            	    	 document.getElementById("CmdDelete").disabled=true;
		            	    	 document.getElementById("CmdValidate").disabled=true;
		            	    	 clear();
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="Validate")
	              {
	            	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  //  alert(flag);
		            	    if(flag=='success')
		            	    {
		            	    	alert("Record Validated Successfully");
		            	    	//document.acting_arrangement.reset();
		            	    	document.getElementById("CmdAdd").disabled=false;
		            	    	 document.getElementById("CmdUpdate").disabled=true;
		            	    	 document.getElementById("CmdDelete").disabled=true;
		            	    	 document.getElementById("CmdValidate").disabled=true;
		            	    	 clear();
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="empcheck"){
//	            	  document.getElementById("emp_name").value="";
//	            		document.getElementById("desg_name").value="";
	            		document.getElementById("no_days_present").value="";
	            		document.getElementById("no_days_with_pay").value="";
	            		document.getElementById("no_days_half_pay").value="";
	            		document.getElementById("no_days_without_pay").value="";
	            		document.getElementById("suspension_days_five").value="";
	            		document.getElementById("suspension_days_seven").value="";
	            		document.getElementById("total_days").value="";
	            		document.getElementById("remark").value="";
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	            	
	            		  ExistDetails();
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this pay bill group  ");
		            	  document.getElementById("emp_name").value="";
		            		document.getElementById("desg_name").value="";
	            	  }
	              }
	              
	              else if(command=="Details")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {
	            	    	//alert("Hello");
	            	    	 var ACCOUNTING_UNIT_ID=baseresponse.getElementsByTagName("ACCOUNTING_UNIT_ID")[0].firstChild.nodeValue;
	            	    		//alert(ACCOUNTING_UNIT_ID);
	            	    	 var ACCOUNTING_FOR_OFFICE_ID=baseresponse.getElementsByTagName("ACCOUNTING_FOR_OFFICE_ID")[0].firstChild.nodeValue;
	            	    	 var PERIOD_COVERED_FROM=baseresponse.getElementsByTagName("PERIOD_COVERED_FROM")[0].firstChild.nodeValue;
	            	    	 var PERIOD_COVERED_TO=baseresponse.getElementsByTagName("PERIOD_COVERED_TO")[0].firstChild.nodeValue;
	            	    	 var NO_OF_DAYS_PRESENT=baseresponse.getElementsByTagName("NO_OF_DAYS_PRESENT")[0].firstChild.nodeValue;
	            	    	 var NO_OF_DAYS_LEAV_WITH_PAY=baseresponse.getElementsByTagName("NO_OF_DAYS_LEAV_WITH_PAY")[0].firstChild.nodeValue;
	            	    	 var NO_OF_DAYS_LEAV_WITH_HALFPAY=baseresponse.getElementsByTagName("NO_OF_DAYS_LEAV_WITH_HALFPAY")[0].firstChild.nodeValue;
	            	    	 var NO_OF_DAYS_LEAV_WITHOUT_PAY=baseresponse.getElementsByTagName("NO_OF_DAYS_LEAV_WITHOUT_PAY")[0].firstChild.nodeValue;
	            	    	 var NO_OF_DAYS_SUSP_50=baseresponse.getElementsByTagName("NO_OF_DAYS_SUSP_50")[0].firstChild.nodeValue;
	            	    	 var NO_OF_DAYS_SUSP_75=baseresponse.getElementsByTagName("NO_OF_DAYS_SUSP_75")[0].firstChild.nodeValue;
	            	    	 var TOTAL_NO_OF_DAYS=baseresponse.getElementsByTagName("TOTAL_NO_OF_DAYS")[0].firstChild.nodeValue;
	            	    	 var REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	            	    	 var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	            	    	 
	            	        
	            	    
	            	    	 document.getElementById("cmbAcc_UnitCode").value=ACCOUNTING_UNIT_ID;
	            	    	 document.getElementById("cmbOffice_code").value=ACCOUNTING_FOR_OFFICE_ID;
	            	    	 document.getElementById("from_date").value=PERIOD_COVERED_FROM;
	            	    	 document.getElementById("to_date").value=PERIOD_COVERED_TO;
	            	    	 document.getElementById("no_of_days").value=TOTAL_NO_OF_DAYS;
	            	    	 
	            	    	 document.getElementById("no_days_present").value=NO_OF_DAYS_PRESENT;
	            	    	 document.getElementById("no_days_with_pay").value=NO_OF_DAYS_LEAV_WITH_PAY;
	            	    	 document.getElementById("no_days_half_pay").value=NO_OF_DAYS_LEAV_WITH_HALFPAY;
	            	    	 document.getElementById("no_days_without_pay").value=NO_OF_DAYS_LEAV_WITHOUT_PAY;
	            	    	 document.getElementById("suspension_days_five").value=NO_OF_DAYS_SUSP_50;
	            	    	 document.getElementById("suspension_days_seven").value=NO_OF_DAYS_SUSP_75;
	            	    	 document.getElementById("total_days").value=TOTAL_NO_OF_DAYS;
	            	    	 if(REMARKS==null)
	            	    	 {
	            	    		 alert(REMARKS);
	            	    		 document.getElementById("remark").value="-";
	            	    	 }
	            	    	 else
	            	    	 document.getElementById("remark").value=REMARKS;
	            	    	 document.getElementById("CmdAdd").disabled=true;
	            	    	 document.getElementById("CmdUpdate").disabled=false;
	            	    	 document.getElementById("CmdDelete").disabled=false;
	            	    	 document.getElementById("CmdValidate").disabled=false;
	            	    	 
	            	    	 
	            	    	 if(PROCESS_FLOW_ID=="FR")
	            	    	 {
	            	    		 alert("Your Record Already validated");
	            	    		 document.getElementById("CmdAdd").disabled=true;
		            	    	 document.getElementById("CmdUpdate").disabled=true;
		            	    	 document.getElementById("CmdDelete").disabled=true;
		            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    		 
	            	    		 
	            	    	 }
	            	    	 
	            	    	 
	            	    	 
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	ChangeFromDate();
	            	    }
	              }
	              
	              
	              
		}
		
	}
	
}

function clear(){
	alert("bala");
	document.getElementById("txtEmployeeid").selectedIndex=0;
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("no_days_present").value="";
	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	document.getElementById("total_days").value="";
	document.getElementById("remark").value="";
	ChangeFromDate();
}
var winemp=null;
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
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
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


function todatechecked()
{
	 
	var s;

	s=(document.acting_arrangement.from_date.value).split("/");


if(document.acting_arrangement.from_date.value.length==10)
{

     var one_day=1000*60*60*24*parseInt(document.acting_arrangement.no_of_days.value);
    var date1=new Date(s[2],(s[1]-1),s[0]);
    //alert(date1);
    var newmin=one_day+date1.getTime();
    var newDate=new Date(newmin);
    var newMonth,newday;112
    if((parseInt(newDate.getMonth())+1)<=9)
    {
    	newMonth="0"+(parseInt(newDate.getMonth())+1);
    }
    else
    {
    	newMonth=parseInt(newDate.getMonth())+1;
    }
    if((parseInt(newDate.getDate()))<=9)
    {
    	newday="0"+parseInt(newDate.getDate());
    }
    else
    {
    	newday=newDate.getDate();
    }
    
    
      //  alert(newday+"/"+newMonth+"/"+newDate.getFullYear());
    	document.acting_arrangement.to_date.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
}

}



function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
  //  document.getElementById("emp_name").value=name;
  //  document.getElementById("desg_name").value=designation;
    closeWin();
    met();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
var empn=0;
function emp_check(){
	//alert("emp_check");
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var url="../../../../Hrm_Pay_acting_arrangement?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}
function check_pop(){
	if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
		alert("Enter  Year");
	}
	else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").length==0){
		alert("select month");
	}
	else	
		servicepopupSR();
}
function met()
{
if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
	alert("Enter  Year");
}
else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").length==0){
	alert("select month");
}
else	
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
    // alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                    clear1();
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    
                    if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);
                   
                   // ExistDetails();
                 
                  emp_check();
                    }
                    else
                    {
                        alert("Employee ID not belongs to this Office.");
                        clear1();
                    }
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
}
}

function  ExistDetails()
{
	// alert("bala");
	   $emp_id=$('#txtEmployeeid').val();
	   $salary_year=$('#syear').val();
	   $salary_month=$('#smonth').val();
	
	   var url="../../../../Hrm_Pay_acting_arrangement?command=Details&emp_id="+$emp_id+"&salary_year="+$salary_year+"&salary_month="+$salary_month;
	
	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}

//code start

function positionInfo(object) {

	  var p_elm = object;

	  this.getElementLeft = getElementLeft;
	  function getElementLeft() {
	    var x = 0;
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    while (elm != null) {
	      x+= elm.offsetLeft;
	      elm = elm.offsetParent;
	    }
	    return parseInt(x);
	  }

	  this.getElementWidth = getElementWidth;
	  function getElementWidth(){
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    return parseInt(elm.offsetWidth);
	  }

	  this.getElementRight = getElementRight;
	  function getElementRight(){
	    return getElementLeft(p_elm) + getElementWidth(p_elm);
	  }

	  this.getElementTop = getElementTop;
	  function getElementTop() {
	    var y = 0;
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    while (elm != null) {
	      y+= elm.offsetTop;
	      elm = elm.offsetParent;
	    }
	    return parseInt(y);
	  }

	  this.getElementHeight = getElementHeight;
	  function getElementHeight(){
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    return parseInt(elm.offsetHeight);
	  }

	  this.getElementBottom = getElementBottom;
	  function getElementBottom(){
	    return getElementTop(p_elm) + getElementHeight(p_elm);
	  }
	}

	function CalendarControl() {

	  var calendarId = 'CalendarControl';
	  var currentYear = 0;
	  var currentMonth = 0;
	  var currentDay = 0;

	  var selectedYear = 0;
	  var selectedMonth = 0;
	  var selectedDay = 0;

	  var months = ['January','February','March','April','May','June','July','August','September','October','November','December'];
	  var dateField = null;

	  function getProperty(p_property){
	    var p_elm = calendarId;
	    var elm = null;

	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    if (elm != null){
	      if(elm.style){
	        elm = elm.style;
	        if(elm[p_property]){
	          return elm[p_property];
	        } else {
	          return null;
	        }
	      } else {
	        return null;
	      }
	    }
	  }

	  function setElementProperty(p_property, p_value, p_elmId){
	    var p_elm = p_elmId;
	    var elm = null;

	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    if((elm != null) && (elm.style != null)){
	      elm = elm.style;
	      elm[ p_property ] = p_value;
	    }
	  }

	  function setProperty(p_property, p_value) {
	    setElementProperty(p_property, p_value, calendarId);
	  }

	  function getDaysInMonth(year, month) {
	    return [31,((!(year % 4 ) && ( (year % 100 ) || !( year % 400 ) ))?29:28),31,30,31,30,31,31,30,31,30,31][month-1];
	  }

	  function getDayOfWeek(year, month, day) {
	    var date = new Date(year,month-1,day)
	    return date.getDay();
	  }

	  this.clearDate = clearDate;
	  function clearDate() {
	    dateField.value = '';
	    hide();
	  }

	  this.setDate = setDate;
	  function setDate(year, month, day) {
	    if (dateField) {
	      if (month < 10) {month = "0" + month;}
	      if (day < 10) {day = "0" + day;}

	      //var dateString = month+"-"+day+"-"+year;
	      var dateString =day+"/"+ month+"/"+year;
	      dateField.value = dateString;
	      //dateField.blur();
	      hide();
	    }
	    return;
	  }

	  this.changeMonth = changeMonth;
	  function changeMonth(change) 
	  {
	    
	    if(change == -1)
	    {
	        if(currentYear == 1970  )
	        {
	             if(currentMonth == 1 )
	            {
	            
	                    change=0;
	            }
	        }
	    }
	  
	    currentMonth += change;
	    currentDay = 0;
	    if(currentMonth > 12) {
	      currentMonth = 1;
	      currentYear++;
	    } else if(currentMonth < 1) {
	      currentMonth = 12;
	      currentYear--;
	    }

	    calendar = document.getElementById(calendarId);
	    calendar.innerHTML = calendarDrawTable();
	  }

	  this.changeYear = changeYear;
	  function changeYear(change) 
	  {
	    
	      if(change == -1)
	    {
	        
	        if(currentYear == 1970  )
	        {
	                   change=0;
	        }
	       
	         
	    }
	 
	        currentYear += change;
	        if(currentYear == getCurrentYear()  )
	        {
	            if(currentMonth > getCurrentMonth())
	                currentMonth=getCurrentMonth();
	        }
	        currentDay = 0;
	        calendar = document.getElementById(calendarId);
	        calendar.innerHTML = calendarDrawTable();
	    
	  }

	  function getCurrentYear() {
	    var year = new Date().getYear();
	    if(year < 1900) year += 1900;
	    return year;
	  }

	  function getCurrentMonth() {
	    return new Date().getMonth() + 1;
	  } 

	  function getCurrentDay() {
	    return new Date().getDate();
	  }

	  function calendarDrawTable() {

		  
		  var year_new=document.acting_arrangement.syear.value;
		  if(year_new=="")
		  {
			  alert("please Enter Year");
		  }
		  
		  var month_new=document.acting_arrangement.smonth.value;
		  var sele_month=document.acting_arrangement.smonth.selectedIndex;
		  if(month_new=="" && sele_month==0)
		  {
			  alert("please Choose Month");
		  }
		 // alert("year  "+year_new+"            month  "+month_new);
	    var dayOfMonth = 1;
	    var validDay = 0;
	    var startDayOfWeek = getDayOfWeek(year_new, month_new, dayOfMonth);
	    var daysInMonth = getDaysInMonth(year_new, month_new);
	    var css_class = null; //CSS class for each day

	    var table = "<table cellspacing='0' cellpadding='0' border='0'>";
	    table = table + "<tr class='header'>";
	    table = table + "  <td colspan='2' class='previous'><a href='javascript:changeCalendarControlMonth(-1);'>&lt;</a> <a href='javascript:changeCalendarControlYear(-1);'>&laquo;</a></td>";
	    table = table + "  <td colspan='3' class='title'>" + months[month_new-1] + "<br>" + year_new + "</td>";
	    table = table + "  <td colspan='2' class='next'><a href='javascript:changeCalendarControlYear(1);'>&raquo;</a> <a href='javascript:changeCalendarControlMonth(1);'>&gt;</a></td>";
	    table = table + "</tr>";
	    table = table + "<tr><th>S</th><th>M</th><th>T</th><th>W</th><th>T</th><th>F</th><th>S</th></tr>";

	    for(var week=0; week < 6; week++) {
	      table = table + "<tr>";
	      for(var dayOfWeek=0; dayOfWeek < 7; dayOfWeek++) {
	        if(week == 0 && startDayOfWeek == dayOfWeek) {
	          validDay = 1;
	        } else if (validDay == 1 && dayOfMonth > daysInMonth) {
	          validDay = 0;
	        }

	        if(validDay) {
	          if (dayOfMonth == selectedDay && year_new == selectedYear && month_new == selectedMonth) {
	            css_class = 'current';
	          } else if (dayOfWeek == 0 || dayOfWeek == 6) {
	            css_class = 'weekend';
	          } else {
	            css_class = 'weekday';
	          }
	       table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+year_new+","+month_new+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
	      
	       
	          //table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
	          dayOfMonth++;
	        } else {
	          table = table + "<td class='empty'>&nbsp;</td>";
	        }
	      }
	      table = table + "</tr>";
	    }

	    table = table + "<tr class='header'><th colspan='7' style='padding: 3px;'><a href='javascript:clearCalendarControl();'>Clear</a> | <a href='javascript:hideCalendarControl();'>Close</a></td></tr>";
	    table = table + "</table>";

	    return table;
	  }

	  this.show = show;
	  function show(field) {
	    can_hide = 0;
	 
	    // If the calendar is visible and associated with
	    // this field do not do anything.
	    if (dateField == field) {
	      return;
	    } else {
	      dateField = field;
	    }
	     if(dateField) {
	      try {
	        var dateString = new String(dateField.value);
	        var dateParts = dateString.split("/");
	        
	        selectedDay = parseInt(dateParts[0],10);
	        selectedMonth = parseInt(dateParts[1],10);
	        selectedYear = parseInt(dateParts[2],10);
	      } catch(e) {}
	    

	    }

	    if (!(selectedYear && selectedMonth && selectedDay)) {
	      selectedMonth = getCurrentMonth();
	      selectedDay = getCurrentDay();
	      selectedYear = getCurrentYear();
	    }

	    currentMonth = selectedMonth;
	    currentDay = selectedDay;
	    currentYear = selectedYear;

	    if(document.getElementById){

	      calendar = document.getElementById(calendarId);
	      calendar.innerHTML = calendarDrawTable(currentYear, currentMonth);

	      setProperty('display', 'block');


	      var fieldPos = new positionInfo(dateField);
	      var calendarPos = new positionInfo(calendarId);

	      var x = fieldPos.getElementLeft();
	      var y = fieldPos.getElementBottom();

	      setProperty('left', x + "px");
	      setProperty('top', y + "px");
	     
	      if (document.all) {
	        if(navigator.userAgent.indexOf('Opera')==-1)
	        setElementProperty('display', 'block', 'CalendarControlIFrame');
	        
	        setElementProperty('left', x + "px", 'CalendarControlIFrame');
	        setElementProperty('top', y + "px", 'CalendarControlIFrame');
	        setElementProperty('width', calendarPos.getElementWidth() + "px", 'CalendarControlIFrame');
	        setElementProperty('height', calendarPos.getElementHeight() + "px", 'CalendarControlIFrame');
	      }
	      
	/**/
	    }
	   
	  }

	  this.hide = hide;
	  function hide() {
	    if(dateField) {
	      setProperty('display', 'none');
	      setElementProperty('display', 'none', 'CalendarControlIFrame');
	      dateField = null;
	    }
	  }

	  this.visible = visible;
	  function visible() {
	    return dateField
	  }

	  this.can_hide = can_hide;
	  var can_hide = 0;
	}

	var calendarControl = new CalendarControl();

	function showCalendarControl(textField) {
	  // textField.onblur = hideCalendarControl;
	  calendarControl.show(textField);
	}

	function clearCalendarControl() {
	  calendarControl.clearDate();
	}

	function hideCalendarControl() {
	  if (calendarControl.visible()) {
	    calendarControl.hide();
	  }
	}

	function setCalendarControlDate(year, month, day) {
	  calendarControl.setDate(year, month, day);
	}

	function changeCalendarControlYear(change) {
	  calendarControl.changeYear(change);
	}

	function changeCalendarControlMonth(change) {
	  calendarControl.changeMonth(change);
	}

	document.write("<iframe id='CalendarControlIFrame' src='javascript:false;' frameBorder='0' scrolling='no'></iframe>");
	document.write("<div id='CalendarControl' ></div>");


//code end


