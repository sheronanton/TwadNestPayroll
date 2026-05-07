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

function ChangeFromDate1()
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
	

	document.getElementById("no_of_days").value="";

	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	
	document.getElementById("remark").value="";
	
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	
	
}
function clear_all(){
	
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	
	document.getElementById("from_date").value="";
	document.getElementById("to_date").value="";
	document.getElementById("no_of_days").value="";
	document.getElementById("associate_office").value="";
	document.getElementById("associate_acc_unit").value="";
	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	
	document.getElementById("remark").value="";
	document.getElementById("rep_period").style.visibility='hidden';
	document.getElementById("rep_period").style.display='none';
	document.getElementById("report_period").style.visibility='visible';
	document.getElementById("report_period").style.display='';
	
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	 try
	 {
		 document.getElementById("tblList").innerHTML="";
	 }
	 catch(err)
	 {
		 document.getElementById("tblList").innerText="";
	 }
	 
}
function totalcheck()
{
	$no_days=$('#no_of_days').val();
    $no_days=parseInt($no_days);	
    if($('#no_days_with_pay').val()=="")
    {
    	$no_days_with_pay=0;
    	 $no_days_with_pay=parseInt($no_days_with_pay);
     }
    else
    {
    	 $no_days_with_pay=$('#no_days_with_pay').val();
    	 $no_days_with_pay=parseInt($no_days_with_pay);
    }
    	
    if($('#no_days_half_pay').val()=="")
    {
    	$no_days_half_pay=0;
    	 $no_days_half_pay=parseInt($no_days_half_pay);
    }
    else
    {
    	 $no_days_half_pay=$('#no_days_half_pay').val();
    	    $no_days_half_pay=parseInt($no_days_half_pay);
    }
    	
    
    if($('#no_days_without_pay').val()=="")
    {
    	$no_days_without_pay=0;
    	 $no_days_without_pay=parseInt($no_days_without_pay);
    }
    else
    {
    	 $no_days_without_pay=$('#no_days_without_pay').val();
    	    $no_days_without_pay=parseInt($no_days_without_pay);
    }
    	
    
    if($('#suspension_days_five').val()=="")
    {
    	$suspension_days_five=0;
    	  $suspension_days_five=parseInt($suspension_days_five);
    }
    else 
    {
    	  $suspension_days_five=$('#suspension_days_five').val();
    	    $suspension_days_five=parseInt($suspension_days_five);
    }
    	
    if($('#suspension_days_seven').val()=="")
    {
    	$suspension_days_seven=0;
    	 $suspension_days_seven=parseInt($suspension_days_seven);
    }
    else
    {
    	 $suspension_days_seven=$('#suspension_days_seven').val();
    	    $suspension_days_seven=parseInt($suspension_days_seven);
    }
    	
    $total=$no_days_with_pay+$no_days_half_pay+$no_days_without_pay+$suspension_days_five+$suspension_days_seven;
    
    if($total==$no_days)
    {
    	return true;
    }
    else 
    {
    	
    	alert("Your No.of Days and Break up days Values are mismatched ");
    	return false;
    
    }
    
}
function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("syear").value=year;
	 loadMonth();
	 
}


function Checkdays()
{

    document.getElementById("reason_id").style.visibility = 'hidden';
	document.getElementById("reason_id").style.display='none';
	
	 $no_days=$('#no_of_days').val();
	
	 $no_days=parseInt($no_days);
	

	
	 $no_days_with_pay=$('#no_days_with_pay').val();
	 if($no_days_with_pay!=="")
	 {
		 
	 
		  $no_days_with_pay=parseInt($no_days_with_pay);
		  $remain=$no_days;
		  if($remain<$no_days_with_pay)
			{
				
				alert("Your Entry is exceeded the no.of days");
				document.getElementById("no_days_with_pay").value="";
				document.getElementById("no_days_with_pay").focus();
			}
		 
	 }
	 $no_days_half_pay=$('#no_days_half_pay').val();
	 if($no_days_half_pay!=="")
	 {
		 $no_days_half_pay=parseInt($no_days_half_pay);
		 $remain=$remain-$no_days_with_pay;
		 if($remain<$no_days_half_pay)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("no_days_half_pay").value="";
			 document.getElementById("no_days_half_pay").focus();
		 }
		
		 
	 }
	 $no_days_without_pay=$('#no_days_without_pay').val();
	 if($no_days_without_pay!=="" && parseInt($no_days_without_pay)!==0)
	 {
		 $no_days_without_pay=parseInt($no_days_without_pay);
		 
		 $remain=$remain-$no_days_half_pay;
		 if($remain<$no_days_without_pay)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("no_days_without_pay").value="";
			 document.getElementById("no_days_without_pay").focus();
		 }
		
		    document.getElementById("reason_id").style.visibility = 'visible';
			document.getElementById("reason_id").style.display='';
		 
	 }
	 $suspension_days_five=$('#suspension_days_five').val();
	 if($suspension_days_five!=="")
	 {
		 $suspension_days_five=parseInt($suspension_days_five);
		 $remain=$remain-$no_days_without_pay;
		 if($remain<$suspension_days_five)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("suspension_days_five").value="";
			 document.getElementById("suspension_days_five").focus();
		 }
		 
		 
		 
	 }
	 $suspension_days_seven=$('#suspension_days_seven').val();
	 if($suspension_days_seven!=="")
	 {
		 $suspension_days_seven=parseInt($suspension_days_seven);
		
		 $remain=$remain-$suspension_days_five;
		
		 if($remain<$suspension_days_seven)
		 {
			 alert("Your Entry is exceeded the no.of days");
			 document.getElementById("suspension_days_seven").value="";
		 }
					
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
    if(sales_year>year)
    {
    	alert("Salaray Year doesn't greater than the Current Year");
    	return false;
    }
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
    for(i=month-1;i>month-7;i--)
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
else if($('#no_days_without_pay').val()!="" && parseInt($('#no_days_without_pay').val())!=0)
{
  if($('#reason_id').val()==0)
  {
	  alert ("Please Select No Pay Reason Id");
  }
}

return true;
	
}




$(document).ready(function(){
	
		
	$("#CmdAdd").click(function(){
		var val=checkvalidation();
		
		var tot=totalcheck();
		
		if(val && tot)
		{
			
	    $office_id=$('#txtOffId').val();
	    $breakupno=$('#report_period').val();
		$sales_year= $('#syear').val(); 
		$sales_month=$('#smonth').val();
		$account_unit_code=$('#cmbAcc_UnitCode').val();
		$account_office_code=$('#cmbOffice_code').val();
		$employee_id=$('#txtEmployeeid').val();
		$employee_name=$('#emp_name').val();
	    $from_date=$('#from_date').val();
	    $to_date=$('#to_date').val();
	    $no_of_days=$('#no_of_days').val();
	    $no_reason_id=0;
	    $no_days_from="";
	    $no_days_to="";
	    $no_days_half_from="";
	    $no_days_half_to="";
	    $no_days_without_from="";
	    $no_days_without_to="";
	    $no_days_five_from="";
	    $no_days_five_to="";
	    $no_days_seven_from="";
	    $no_days_seven_to="";
	    
	    
	    if($('#no_days_with_pay').val()=="")
	    {
	    	$no_days_with_pay=0;
	    	 $no_days_with_pay=parseInt($no_days_with_pay);
	     }
	    else
	    {
	    	 $no_days_with_pay=$('#no_days_with_pay').val();
	    	 $no_days_with_pay=parseInt($no_days_with_pay);
	    	 $no_days_from = $('#no_days_with_pay_from').val();
	    	 $no_days_to = $('#no_days_with_pay_to').val();
	    }
	    	
	    if($('#no_days_half_pay').val()=="")
	    {
	    	$no_days_half_pay=0;
	    	 $no_days_half_pay=parseInt($no_days_half_pay);
	    }
	    else
	    {
	    	 $no_days_half_pay=$('#no_days_half_pay').val();
	    	    $no_days_half_pay=parseInt($no_days_half_pay);
	    	    $no_days_half_from = $('#no_days_half_pay_from').val();
		    	$no_days_half_to = $('#no_days_half_pay_to').val();
	    }
	    	
	    
	    if($('#no_days_without_pay').val()=="")
	    {
	    	$no_days_without_pay=0;
	    	 $no_days_without_pay=parseInt($no_days_without_pay);
	    }
	    else
	    {
	    	 $no_days_without_pay=$('#no_days_without_pay').val();
	    	    $no_days_without_pay=parseInt($no_days_without_pay);
	    	    $no_days_without_from = $('#no_days_without_pay_from').val();
		        $no_days_without_to = $('#no_days_without_pay_to').val();
	    }
	    	
	    
	    if($('#suspension_days_five').val()=="")
	    {
	    	$suspension_days_five=0;
	    	  $suspension_days_five=parseInt($suspension_days_five);
	    }
	    else 
	    {
	    	  $suspension_days_five=$('#suspension_days_five').val();
	    	    $suspension_days_five=parseInt($suspension_days_five);
	    	    $no_days_five_from = $('#suspension_days_five_from').val();
		        $no_days_five_to = $('#suspension_days_five_to').val();
	    }
	    	
	    if($('#suspension_days_seven').val()=="")
	    {
	    	$suspension_days_seven=0;
	    	 $suspension_days_seven=parseInt($suspension_days_seven);
	    }
	    else
	    {
	    	    $suspension_days_seven=$('#suspension_days_seven').val();
	    	    $suspension_days_seven=parseInt($suspension_days_seven);
	    	    $no_days_seven_from = $('#suspension_days_seven_from').val();
		        $no_days_seven_to = $('#suspension_days_seven_to').val();
	    }
	    $remark=$('#remark').val();
	    
	   
	    if($('#no_days_without_pay').val()!="" && parseInt($('#no_days_without_pay').val())!=0)
	    {
	    	$no_reason_id=$('#reason_id').val();
	 	   
	    }
	    
	    
	    
	    
	    
	    
	   
	     var url="../../../../Hrm_Pay_acting_arrangement?command=Addition&sales_year="+$sales_year+"&sales_month="+$sales_month;
	         url=url+"&employee_id="+$employee_id+"&from_date="+$from_date+"&to_date="+$to_date+"&breakupno="+$breakupno;
	         url=url+"&no_days_with_pay="+$no_days_with_pay+"&no_days_half_pay="+$no_days_half_pay+"&no_days_without_pay="+$no_days_without_pay+"&suspenision_days_five="+$suspension_days_five;
	         url=url+"&suspension_days_seven="+$suspension_days_seven+"&no_of_days="+$no_of_days+"&remark="+$remark+"&reason_id="+$no_reason_id;

	         url=url+"&no_days_from="+$no_days_from+"&no_days_to="+$no_days_to+"&no_days_half_from="+$no_days_half_from+"&no_days_half_to="+$no_days_half_to;
	         url=url+"&no_days_without_from="+$no_days_without_from+"&no_days_without_to="+$no_days_without_to+"&no_days_five_from="+$no_days_five_from+"&no_days_five_to="+$no_days_five_to;
	         url=url+"&no_days_seven_from="+$no_days_seven_from+"&no_days_seven_to="+$no_days_seven_to;
	         
	       	         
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
		var tot=totalcheck();
		//alert(tot);
		if(val && tot)
		{

			    $office_id=$('#txtOffId').val();
			    
			    var rep_period=document.getElementById("rep_period").value;
			    var breakup=rep_period.substr(0,1);
			   // alert(breakup);
				$sales_year= $('#syear').val(); 
				$sales_month=$('#smonth').val();
				$account_unit_code=$('#cmbAcc_UnitCode').val();
				$account_office_code=$('#cmbOffice_code').val();
				$employee_id=$('#txtEmployeeid').val();
				$employee_name=$('#emp_name').val();
			    $from_date=$('#from_date').val();
			    $to_date=$('#to_date').val();
			    $no_of_days=$('#no_of_days').val();
			    $no_days_with_pay=$('#no_days_with_pay').val();
			    $no_reason_id=0;
			    $no_days_from="";
			    $no_days_to="";
			    $no_days_half_from="";
			    $no_days_half_to="";
			    $no_days_without_from="";
			    $no_days_without_to="";
			    $no_days_five_from="";
			    $no_days_five_to="";
			    $no_days_seven_from="";
			    $no_days_seven_to="";
			    
			    
			    if($no_days_with_pay=="")
			    	$no_days_with_pay=0;
			    
			    $no_days_half_pay=$('#no_days_half_pay').val();
			    if($no_days_half_pay=="")
			    	$no_days_half_pay=0;
			    $no_days_without_pay=$('#no_days_without_pay').val();
			    if($no_days_without_pay=="")
			    	$no_days_without_pay=0;
			    $suspension_days_five=$('#suspension_days_five').val();
			    if($suspension_days_five=="")
			    	$suspension_days_five=0;
			    
			    $suspension_days_seven=$('#suspension_days_seven').val();
			    if($suspension_days_seven=="")
			    	$suspension_days_seven=0;

				    $no_days_from = $('#no_days_with_pay_from').val();
			        $no_days_to = $('#no_days_with_pay_to').val();
			        
			        $no_days_half_from = $('#no_days_half_pay_from').val();
			    	$no_days_half_to = $('#no_days_half_pay_to').val();
		    	
		    	    $no_days_without_from = $('#no_days_without_pay_from').val();
			        $no_days_without_to = $('#no_days_without_pay_to').val();
		    	
			        $no_days_five_from = $('#suspension_days_five_from').val();
			        $no_days_five_to = $('#suspension_days_five_to').val();
			        
			        $no_days_seven_from = $('#suspension_days_seven_from').val();
			        $no_days_seven_to = $('#suspension_days_seven_to').val();
			        
			    $remark=$('#remark').val();
			    
			    
			    if($('#no_days_without_pay').val()!="" && parseInt($('#no_days_without_pay').val())!=0)
			    {
			    	$no_reason_id=$('#reason_id').val();
			 	   
			    }
		   
			    var url="../../../../Hrm_Pay_acting_arrangement?command=Update&sales_year="+$sales_year+"&sales_month="+$sales_month;
		         url=url+"&employee_id="+$employee_id+"&from_date="+$from_date+"&to_date="+$to_date+"&breakupno="+breakup;
		         url=url+"&no_days_with_pay="+$no_days_with_pay+"&no_days_half_pay="+$no_days_half_pay+"&no_days_without_pay="+$no_days_without_pay+"&suspenision_days_five="+$suspension_days_five;
		         url=url+"&suspension_days_seven="+$suspension_days_seven+"&no_of_days="+$no_of_days+"&remark="+$remark+"&reason_id="+$no_reason_id;
                  
		         url=url+"&no_days_from="+$no_days_from+"&no_days_to="+$no_days_to+"&no_days_half_from="+$no_days_half_from+"&no_days_half_to="+$no_days_half_to;
		         url=url+"&no_days_without_from="+$no_days_without_from+"&no_days_without_to="+$no_days_without_to+"&no_days_five_from="+$no_days_five_from+"&no_days_five_to="+$no_days_five_to;
		         url=url+"&no_days_seven_from="+$no_days_seven_from+"&no_days_seven_to="+$no_days_seven_to;
		         
		         
		       //  alert(url);
		         
		        var req=getTransport();
		 	    req.open("GET",url,true);
		 	    req.onreadystatechange=function()
		 	    {
		 	        processResponse(req);
		 	    };
		 	    req.send(null);
			
		}
		else
		{
			
		}
	
	});
	
	$("#CmdValidate").click(function(){
		
		var val=checkvalidation();
		var tot=totalcheck();
		if(val && tot)
		{

			   $office_id=$('#txtOffId').val();
			  

			    var rep_period=document.getElementById("rep_period").value;
			    var breakup=rep_period.substr(0,1);
			  
				$sales_year= $('#syear').val(); 
				$sales_month=$('#smonth').val();
				$account_unit_code=$('#cmbAcc_UnitCode').val();
				$account_office_code=$('#cmbOffice_code').val();
				$employee_id=$('#txtEmployeeid').val();
				$employee_name=$('#emp_name').val();
			    $from_date=$('#from_date').val();
			    $to_date=$('#to_date').val();
			    $no_of_days=$('#no_of_days').val();
			    $no_reason_id=0;
			    
			    
			    $no_days_from="";
			    $no_days_to="";
			    $no_days_half_from="";
			    $no_days_half_to="";
			    $no_days_without_from="";
			    $no_days_without_to="";
			    $no_days_five_from="";
			    $no_days_five_to="";
			    $no_days_seven_from="";
			    $no_days_seven_to="";
			    
			    
			    
			    
			    
			    
			    if($('#no_days_with_pay').val()=="")
			    {
			    	$no_days_with_pay=0;
			    	 $no_days_with_pay=parseInt($no_days_with_pay);
			     }
			    else
			    {
			    	 $no_days_with_pay=$('#no_days_with_pay').val();
			    	 $no_days_with_pay=parseInt($no_days_with_pay);
			    	 $no_days_from = $('#no_days_with_pay_from').val();
			    	 $no_days_to = $('#no_days_with_pay_to').val();
			    }
			    	
			    if($('#no_days_half_pay').val()=="")
			    {
			    	$no_days_half_pay=0;
			    	 $no_days_half_pay=parseInt($no_days_half_pay);
			    }
			    else
			    {
			    	 $no_days_half_pay=$('#no_days_half_pay').val();
			    	 $no_days_half_pay=parseInt($no_days_half_pay);
			    	 $no_days_half_from = $('#no_days_half_pay_from').val();
				     $no_days_half_to = $('#no_days_half_pay_to').val();
			    }
			    	
			    
			    if($('#no_days_without_pay').val()=="")
			    {
			    	$no_days_without_pay=0;
			    	 $no_days_without_pay=parseInt($no_days_without_pay);
			    }
			    else
			    {
			    	 $no_days_without_pay=$('#no_days_without_pay').val();
			    	 $no_days_without_pay=parseInt($no_days_without_pay);
			    	 $no_days_without_from = $('#no_days_without_pay_from').val();
				     $no_days_without_to = $('#no_days_without_pay_to').val();
			    	
			    }
			    	
			    
			    if($('#suspension_days_five').val()=="")
			    {
			    	$suspension_days_five=0;
			    	  $suspension_days_five=parseInt($suspension_days_five);
			    }
			    else 
			    {
			    	  $suspension_days_five=$('#suspension_days_five').val();
			    	  $suspension_days_five=parseInt($suspension_days_five);
			    	  $no_days_five_from = $('#suspension_days_five_from').val();
				        $no_days_five_to = $('#suspension_days_five_to').val();
			    }
			    	
			    if($('#suspension_days_seven').val()=="")
			    {
			    	$suspension_days_seven=0;
			    	 $suspension_days_seven=parseInt($suspension_days_seven);
			    }
			    else
			    {
			    	 $suspension_days_seven=$('#suspension_days_seven').val();
			    	 $suspension_days_seven=parseInt($suspension_days_seven);
			    	 $no_days_seven_from = $('#suspension_days_seven_from').val();
				     $no_days_seven_to = $('#suspension_days_seven_to').val();
				          
			    }
			    $remark=$('#remark').val();
			    
			    
			    if($('#no_days_without_pay').val()!="" && parseInt($('#no_days_without_pay').val())!=0)
			    {
			    	$no_reason_id=$('#reason_id').val();
			 	   
			    }
			    
			    var url="../../../../Hrm_Pay_acting_arrangement?command=Validate&sales_year="+$sales_year+"&sales_month="+$sales_month;
		         url=url+"&employee_id="+$employee_id+"&from_date="+$from_date+"&to_date="+$to_date+"&breakupno="+breakup;
		         url=url+"&no_days_with_pay="+$no_days_with_pay+"&no_days_half_pay="+$no_days_half_pay+"&no_days_without_pay="+$no_days_without_pay+"&suspenision_days_five="+$suspension_days_five;
		         url=url+"&suspension_days_seven="+$suspension_days_seven+"&no_of_days="+$no_of_days+"&remark="+$remark+"&reason_id="+$no_reason_id;

		         url=url+"&no_days_from="+$no_days_from+"&no_days_to="+$no_days_to+"&no_days_half_from="+$no_days_half_from+"&no_days_half_to="+$no_days_half_to;
		         url=url+"&no_days_without_from="+$no_days_without_from+"&no_days_without_to="+$no_days_without_to+"&no_days_five_from="+$no_days_five_from+"&no_days_five_to="+$no_days_five_to;
		         url=url+"&no_days_seven_from="+$no_days_seven_from+"&no_days_seven_to="+$no_days_seven_to;
		         
		         
		         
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
		 var rep_period=document.getElementById("rep_period").value;
		    var breakup=rep_period.substr(0,1);
		   //            alert(breakup);
		var url="../../../../Hrm_Pay_acting_arrangement?command=Delete&sales_year="+$sales_year+"&sales_month="+$sales_month+"&employee_id="+$employee_id+"&breakupno="+breakup;
		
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
	            	    	Griddetails();
	            	    	 document.getElementById("report_period").options[0].selected='---Select ---';
	            		   	 document.getElementById("report_period").length=1;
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
		            	    	 Griddetails();
		            	    	 document.getElementById("report_period").options[0].selected='---Select ---';
		            		   	 document.getElementById("report_period").length=1;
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
		            	    	 Griddetails();
		            	    	 document.getElementById("report_period").options[0].selected='---Select ---';
		            		   	  document.getElementById("report_period").length=1;
		            	    	 ExistDetails();
		            	    	 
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
		            	    	 Griddetails();
		            	    	 document.getElementById("report_period").options[0].selected='---Select ---';
		            		   	  document.getElementById("report_period").length=1;
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="empcheck"){
	            	
	            		document.getElementById("no_days_with_pay").value="";
	            		document.getElementById("no_days_half_pay").value="";
	            		document.getElementById("no_days_without_pay").value="";
	            		document.getElementById("suspension_days_five").value="";
	            		document.getElementById("suspension_days_seven").value="";
	              		document.getElementById("remark").value="";
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	            	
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
	            	  else{
	            		  alert("Employee ID not belongs to this pay bill group  ");
	            		  document.getElementById("txtEmployeeid").value="";
		            	  document.getElementById("emp_name").value="";
		            		document.getElementById("desg_name").value="";
	            	  }
	              }
	              
	              else if(command=="Details")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {

	            	         var count=baseresponse.getElementsByTagName("count");
	            	         var itemcombo=document.getElementById("report_period");
	            	       
	            	         for(var i=0;i<count.length;i++)
	            	         {
	            	            var breakupno=baseresponse.getElementsByTagName("breakupno")[i].firstChild.nodeValue;
	            	            var from_date=baseresponse.getElementsByTagName("from_date")[i].firstChild.nodeValue;
	            	            var to_date=baseresponse.getElementsByTagName("to_date")[i].firstChild.nodeValue;
	            	            var transit=baseresponse.getElementsByTagName("transit")[i].firstChild.nodeValue;
	            	            var display_name=breakupno+"--"+from_date+"--"+to_date;
	            	            var opt =document.createElement("option"); 
	            	            var text=document.createTextNode(display_name);
	            	            opt.setAttribute("value",breakupno);
	            	            opt.appendChild(text);
	            	            itemcombo.appendChild(opt);  
	            	         }
	            	        Griddetails();
	            	    	            	    	 
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	
	            	    }
	              }
	              else if(command=="Gettingdate")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	  if(flag=='success')
	            	  {
	            		  var FROM_DATE = baseresponse.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
	            		  var TO_DATE = baseresponse.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
	            		  var NO_OF_DAYS = baseresponse.getElementsByTagName("NO_OF_DAYS")[0].firstChild.nodeValue;
	            		  var OFFICE_NAME = baseresponse.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
	          		      var ACCOUNTING_UNIT_NAME = baseresponse.getElementsByTagName("ACCOUNTING_UNIT_NAME")[0].firstChild.nodeValue;
	          		      var IS_TRANSIT_PERIOD = baseresponse.getElementsByTagName("IS_TRANSIT_PERIOD")[0].firstChild.nodeValue;
	          		      
	          		      if(IS_TRANSIT_PERIOD=="Y")
	          		      {
	          		    	  alert("This is your Transit Period");
	          		    	  document.getElementById("report_period").selectedIndex=0;
	          		      }
	          		      else
	          		      {
	            		  document.getElementById("from_date").value=FROM_DATE;
	            		  document.getElementById("to_date").value=TO_DATE;
	            		  document.getElementById("no_of_days").value=NO_OF_DAYS;
	            		  document.getElementById("associate_office").value=OFFICE_NAME;
	            		  document.getElementById("associate_acc_unit").value=ACCOUNTING_UNIT_NAME;
	          		      }
	            		  
	            	  }
	            	  
	              }
	              
	              
	              
		}
		
	}
	
}

function clear(){
	
	

	document.getElementById("rep_period").style.visibility='hidden';
	document.getElementById("rep_period").style.display='none';
	document.getElementById("report_period").style.visibility='visible';
	document.getElementById("report_period").style.display='';
	
	document.getElementById("reason_id").style.visibility = 'hidden';
	document.getElementById("reason_id").style.display='none';
	
	
	
	document.getElementById("from_date").value="";
	document.getElementById("to_date").value="";
	document.getElementById("no_of_days").value="";
	document.getElementById("associate_office").value="";
	document.getElementById("associate_acc_unit").value="";
	
	
	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	//document.getElementById("total_days").value="";
	document.getElementById("remark").value="";
	document.getElementById("no_days_with_pay_from").value="";
	document.getElementById("no_days_with_pay_to").value="";
	
	document.getElementById("no_days_without_pay_from").value="";
	document.getElementById("no_days_without_pay_to").value="";
	
	document.getElementById("no_days_half_pay_from").value="";
	document.getElementById("no_days_half_pay_to").value="";
	
	document.getElementById("suspension_days_five_from").value="";
	document.getElementById("suspension_days_five_to").value="";
	document.getElementById("suspension_days_seven_from").value="";
	document.getElementById("suspension_days_seven_to").value="";
	
	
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
	//();	
	document.getElementById("report_period").options[0].selected='---Select ---';
	   	  document.getElementById("report_period").length=1;
	
	
if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
	alert("Enter  Year");
	document.getElementById("txtEmployeeid").value="";
}
else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").length==0){
	alert("select month");
	document.getElementById("txtEmployeeid").value="";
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
                    
                   
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);
                   emp_check();
                   
                  // ExistDetails();
                 
                 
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
	  Griddetails();
	
}
function Griddetails()
{
	  $emp_id=$('#txtEmployeeid').val();
	   $salary_year=$('#syear').val();
	   $salary_month=$('#smonth').val();
	
	   var url="../../../../Hrm_Pay_acting_arrangement?command=Grid&emp_id="+$emp_id+"&salary_year="+$salary_year+"&salary_month="+$salary_month;
	
	   var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    };
	    req.send(null);
}

function viewResponse(req){
	 if(req.readyState==4){ 
        if(req.status==200){
       response=req.responseXML.getElementsByTagName("response")[0]; 
       // alert(baseres.length);
          	changepagesize();
			changepage();
           statusflag=true;
        }
    }
}

function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("grid").length;

	var cmbpage = document.getElementById("cmbpage");	 

	try {	
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try {
			cmbpage.add(option);
		} catch (errorObject) {
			cmbpage.add(option, null);
		}
	}
	changepage();

}

function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("grid").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {
		var REP_PERD_BREAKUP_SLNO = response.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[i].firstChild.nodeValue;
		var NO_OF_DAYS_FULL_PAY = response.getElementsByTagName("NO_OF_DAYS_FULL_PAY")[i].firstChild.nodeValue;				
		var NO_OF_DAYS_HALF_PAY = response.getElementsByTagName("NO_OF_DAYS_HALF_PAY")[i].firstChild.nodeValue;
		var NO_OF_DAYS_NO_PAY = response.getElementsByTagName("NO_OF_DAYS_NO_PAY")[i].firstChild.nodeValue;
		var NO_OF_DAYS_SUSPENSION_50 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_50")[i].firstChild.nodeValue;
		var NO_OF_DAYS_SUSPENSION_75 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_75")[i].firstChild.nodeValue;
		var FROM_DATE = response.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		var TO_DATE = response.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		
		var NO_OF_DAYS = response.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;
		
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");
		if (view == "FR") {
			var tid = document.createTextNode("Validated");
			td.appendChild(tid);
			 td.style.color ='green';
			tr.appendChild(td);
		}else{
			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="&REP_PERD_BREAKUP_SLNO="+REP_PERD_BREAKUP_SLNO;	        
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		var td1 = document.createElement("TD");
		
		var tid = document.createTextNode(REP_PERD_BREAKUP_SLNO);
		td1.appendChild(tid);
		td1.align="center";
		tr.appendChild(td1);
		
		var td2 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS);
		td2.appendChild(tides);
		td2.align="center";
		tr.appendChild(td2);
		
		var td3 = document.createElement("TD");
		var tides = document.createTextNode(FROM_DATE);
		td3.appendChild(tides);
		td3.align="center";
		tr.appendChild(td3);
		
		var td9 = document.createElement("TD");
		var tides = document.createTextNode(TO_DATE);
		td9.appendChild(tides);
		td9.align="center";
		tr.appendChild(td9);
		
		
		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_FULL_PAY);
		td4.appendChild(tides);
		td4.align="center";
		tr.appendChild(td4);		
		var td5 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_HALF_PAY);
		td5.appendChild(tides);
		td5.align="center";
		tr.appendChild(td5);		
		
		var td6 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_NO_PAY);
		td6.appendChild(tides);
		td6.align="center";
		tr.appendChild(td6);
		
		var td7 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_SUSPENSION_50);
		td7.appendChild(tides);
		td7.align="center";
		tr.appendChild(td7);
		
		var td8 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_SUSPENSION_75);
		td8.appendChild(tides);
		td8.align="center";
		tr.appendChild(td8);
		
		tlist.appendChild(tr);
		seq++;
	}
	}catch(err){
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}				
		document.getElementById("CmdAdd").disabled=false;
		document.getElementById("CmdUpdate").disabled=true;
		document.getElementById("CmdDelete").disabled=true;
		document.getElementById("CmdValidate").disabled=true;

}

function viewDetails(id)
{
	
	 var jid=document.getElementById("id"+id).value;
	 $sales_year= $('#syear').val();
	 $sales_month=$('#smonth').val();		
	 $employee_id=$('#txtEmployeeid').val();
	 
	 url="../../../../Hrm_Pay_acting_arrangement?command=edit&"+jid+"&employee_id="+$employee_id+"&sales_month="+$sales_month+"&sales_year="+$sales_year;
	//alert(url);
    var req=getTransport();
     req.open("GET",url,true);        
     req.onreadystatechange=function()
     {
        editview(req);
     }   
     req.send(null);
}

function editview(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)
        {  
       	var baseResponse=req.responseXML.getElementsByTagName("response")[0];
     	   editResponse(baseResponse);
        }
    } 
}
function editResponse(response)
{
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(res);
	 	if(res=="success")
	 	{      
	 		var REP_PERD_BREAKUP_SLNO = response.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[0].firstChild.nodeValue;
			var NO_OF_DAYS_FULL_PAY = response.getElementsByTagName("NO_OF_DAYS_FULL_PAY")[0].firstChild.nodeValue;				
			var NO_OF_DAYS_HALF_PAY = response.getElementsByTagName("NO_OF_DAYS_HALF_PAY")[0].firstChild.nodeValue;
			var NO_OF_DAYS_NO_PAY = response.getElementsByTagName("NO_OF_DAYS_NO_PAY")[0].firstChild.nodeValue;
			var NO_OF_DAYS_SUSPENSION_50 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_50")[0].firstChild.nodeValue;
			var NO_OF_DAYS_SUSPENSION_75 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_75")[0].firstChild.nodeValue;
			var FROM_DATE = response.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
			var TO_DATE = response.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
			var NO_OF_DAYS = response.getElementsByTagName("NO_OF_DAYS")[0].firstChild.nodeValue;
			var ProcessFlow = response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
			var OFFICE_NAME = response.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
			var ACCOUNTING_UNIT_NAME = response.getElementsByTagName("ACCOUNTING_UNIT_NAME")[0].firstChild.nodeValue;
			var REMARKS = response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
			var NOSALARY_REASON_ID = response.getElementsByTagName("NOSALARY_REASON_ID")[0].firstChild.nodeValue;
			
			var FULL_PAY_FROM = response.getElementsByTagName("FULL_PAY_FROM")[0].firstChild.nodeValue;
			var FULL_PAY_TO = response.getElementsByTagName("FULL_PAY_TO")[0].firstChild.nodeValue;
			var HALF_PAY_FROM = response.getElementsByTagName("HALF_PAY_FROM")[0].firstChild.nodeValue;
			var HALF_PAY_TO = response.getElementsByTagName("HALF_PAY_TO")[0].firstChild.nodeValue;
			var NO_PAY_FROM = response.getElementsByTagName("NO_PAY_FROM")[0].firstChild.nodeValue;
			var NO_PAY_TO = response.getElementsByTagName("NO_PAY_TO")[0].firstChild.nodeValue;
			var SUS_PAY_50_FROM = response.getElementsByTagName("SUS_PAY_50_FROM")[0].firstChild.nodeValue;
			var SUS_PAY_50_TO = response.getElementsByTagName("SUS_PAY_50_TO")[0].firstChild.nodeValue;
			var SUS_PAY_75_FROM = response.getElementsByTagName("SUS_PAY_75_FROM")[0].firstChild.nodeValue;
			var SUS_PAY_75_TO = response.getElementsByTagName("SUS_PAY_75_TO")[0].firstChild.nodeValue;
			//alert(SUS_PAY_75_TO);
			if(FULL_PAY_FROM=='null')
				FULL_PAY_FROM="";
			if(FULL_PAY_TO=='null')
				FULL_PAY_TO="";
			if(HALF_PAY_FROM=='null')
				HALF_PAY_FROM="";
			if(HALF_PAY_TO=='null')
				HALF_PAY_TO="";
			if(NO_PAY_FROM=='null')
				NO_PAY_FROM="";
			if(NO_PAY_TO=='null')
				NO_PAY_TO="";
			if(SUS_PAY_50_FROM=='null')
				SUS_PAY_50_FROM="";
			if(SUS_PAY_50_TO=='null')
				SUS_PAY_50_TO="";
			if(SUS_PAY_75_FROM=='null')
				SUS_PAY_75_FROM="";
			if(SUS_PAY_75_TO=='null')
				SUS_PAY_75_TO="";
			
			if(NO_OF_DAYS_FULL_PAY=='0')
				NO_OF_DAYS_FULL_PAY="";
			if(NO_OF_DAYS_HALF_PAY=='0')
				NO_OF_DAYS_HALF_PAY="";
			if(NO_OF_DAYS_NO_PAY=='0')
				NO_OF_DAYS_NO_PAY="";
			if(NO_OF_DAYS_SUSPENSION_50=='0')
				NO_OF_DAYS_SUSPENSION_50="";
			if(NO_OF_DAYS_SUSPENSION_75=='0')
				NO_OF_DAYS_SUSPENSION_75="";
			
			document.getElementById("report_period").style.visibility='hidden';
			document.getElementById("report_period").style.display='none';
			document.getElementById("rep_period").style.visibility='visible';
	 		document.getElementById("rep_period").style.display='';
	 		document.getElementById("rep_period").disabled=true;
	 		document.getElementById("rep_period").value=REP_PERD_BREAKUP_SLNO+"--"+FROM_DATE+"--"+TO_DATE;
			document.getElementById("no_days_with_pay").value=NO_OF_DAYS_FULL_PAY;
			document.getElementById("no_days_half_pay").value=NO_OF_DAYS_HALF_PAY;
			document.getElementById("no_days_without_pay").value=NO_OF_DAYS_NO_PAY;
			document.getElementById("suspension_days_five").value=NO_OF_DAYS_SUSPENSION_50;
			
			document.getElementById("suspension_days_seven").value=NO_OF_DAYS_SUSPENSION_75;
			document.getElementById("from_date").value=FROM_DATE;
			document.getElementById("to_date").value=TO_DATE;
			document.getElementById("no_of_days").value=NO_OF_DAYS;
			document.getElementById("associate_office").value=OFFICE_NAME;
			document.getElementById("associate_acc_unit").value=ACCOUNTING_UNIT_NAME;
			
			document.getElementById("no_days_with_pay_from").value=FULL_PAY_FROM;
			document.getElementById("no_days_with_pay_to").value=FULL_PAY_TO;
			
			document.getElementById("no_days_without_pay_from").value=NO_PAY_FROM;
			document.getElementById("no_days_without_pay_to").value=NO_PAY_TO;
			
			document.getElementById("no_days_half_pay_from").value=HALF_PAY_FROM;
			document.getElementById("no_days_half_pay_to").value=HALF_PAY_TO;
			
			document.getElementById("suspension_days_five_from").value=SUS_PAY_50_FROM;
			document.getElementById("suspension_days_five_to").value=SUS_PAY_50_TO;
			document.getElementById("suspension_days_seven_from").value=SUS_PAY_75_FROM;
			document.getElementById("suspension_days_seven_to").value=SUS_PAY_75_TO;
			
			
			
			document.getElementById("remark").value=REMARKS;
	 		
			if(NOSALARY_REASON_ID!=0)
			{
				document.getElementById("reason_id").style.visibility = 'visible';
				document.getElementById("reason_id").style.display='';
				document.getElementById("reason_id").value=NOSALARY_REASON_ID;
				
			}
	 	
	 	     document.getElementById("CmdAdd").disabled=true;
	 		  document.getElementById("CmdValidate").disabled=false;
	 		  document.getElementById("CmdUpdate").disabled=false;   
	 		  document.getElementById("CmdDelete").disabled=false;   
	 		 
	 	   
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
}
function  whenever()
{

	document.getElementById("reason_id").style.visibility = 'hidden';
	document.getElementById("reason_id").style.display='none';


document.getElementById("rep_period").style.visibility='hidden';
document.getElementById("rep_period").style.display='none';
document.getElementById("report_period").style.visibility='visible';
document.getElementById("report_period").style.display='';
LoadingEvent();
}

function GettingDate()
{
	 $sales_year= $('#syear').val();
	 $sales_month=$('#smonth').val();		
	 $employee_id=$('#txtEmployeeid').val();
	 $breakupslno=$('#report_period').val();
	 

	 url="../../../../Hrm_Pay_acting_arrangement?command=Gettingdate&employee_id="+$employee_id+"&sales_month="+$sales_month+"&sales_year="+$sales_year+"&breakupno="+$breakupslno;
	//alert(url);
    var req=getTransport();
     req.open("GET",url,true);        
     req.onreadystatechange=function()
     {
    	 processResponse(req);
     };   
     req.send(null);
	 
	 
}




//calendar code start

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


