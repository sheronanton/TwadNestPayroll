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
	document.getElementById("pay_bill_group_id").selectedIndex = 0;
	document.getElementById("pro_id").selectedIndex = 0;
	document.getElementById("pay_bill_subgroup_id").selectedIndex = 0;
	getPay_sub();
//	getPay_sub('CL');
}

function type_function(type){
	if(type=='all'){
		document.getElementById("sub").style.display='none';
	}
	else{
		document.getElementById("sub").style.display='';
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
                	  txtOffId=document.getElementById("cmbOffice_code").value;
                      eff_month=document.getElementById("eff_month").value;
                      eff_year=document.getElementById("eff_year").value;
                      url="../../../../../pay_bill_details?command=print&txtOffId="+txtOffId+"&eff_month="+eff_month+"&eff_year="+eff_year;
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
    type_function('all');
    changegroup();
   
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


	var  url="../../../../pay_bill_details?command=pro_status&processid=" + processid;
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
		   	        
			   	        	document.getElementById('pop1').style.display='none';
					    
		   	      	var url="salary_details_report.jsp";
		   	     if (winemp && winemp.open && !winemp.closed) 
		   	    {
		   	       winemp.resizeTo(1024,768);
		   	       winemp.moveTo(1024,768); 
		   	       winemp.focus();
		   	       return ;
		   	    }
		   	      // alert('test11111');     
		   	  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
		   	    winemp= window.open(url,"mywindow1","menubar=no,toolbar=no"); 
		   	    
		   	    
		   	    winemp.moveTo(250,250);  
		   	    winemp.focus();
		   	    document.salary_details.submit();
		   	     setTimeout("closeWin()",100000);
		   	        	 
		   	        	 
	
		   	        	 
		   	         }
		   	     }
		     };
			     req.send(null);
	 
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
};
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
 	     {
			    
	   	      	var url="salary_details_report.jsp";
	   	     if (winemp && winemp.open && !winemp.closed) 
	   	    {
	   	       winemp.resizeTo(1024,768);
	   	       winemp.moveTo(1024,768); 
	   	       winemp.focus();
	   	       return ;
	   	    }
	   	      // alert('test11111');     
	   	  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	   	    winemp= window.open(url,"mywindow1","menubar=no,toolbar=no"); 
	   	    
	   	    
	   	    winemp.moveTo(250,250);  
	   	    winemp.focus();
	   	    document.salary_details.submit();
	   	     setTimeout("closeWin()",100000);
	   	 
 	     }
 	}
 	else
 		alert("Kindly Do Paybill Processing");
	     }
	     }
}
function getPay_sub(){
	getPayProcess();
	var pay_bill_group_id=document.salary_details.pay_bill_group_id.value;
	var txtOffId=document.salary_details.cmbOffice_code.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	
	var  url="../../../../pay_bill_details?command=Get&paygroup=" + pay_bill_group_id+"&txtOffId="+txtOffId;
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

/*function getPay_sub(rep){
	getPayProcess();
	var pay_bill_group_id=document.salary_details.pay_bill_group_id.value;
	var txtOffId=document.salary_details.cmbOffice_code.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var flag='';
	if(rep=='CL')
	{
		flag='CL';
		
	}
	//alert(rep)
	var  url="../../../../pay_bill_details?command=Get&paygroup=" + pay_bill_group_id+"&txtOffId="+txtOffId+"&flag="+flag;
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
*/



function getPayProcess()
{
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../pay_bill_details?command=getdetails1&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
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









