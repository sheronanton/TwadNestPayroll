//alert("update page");
var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var SCHEME_NO="";
var DESIGNATION_ID=0 ;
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
	
	var sales_year=document.Hrm_Pay_Arrear_Sanction_Updation.pro_year.value;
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
    for(i=month-1;i>=0;i--)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}

/*function loadMonthda()
{
	    document.getElementById("cmdupdate").disabled = true;
	   // document.getElementById("cmdupdate").style.display='none';
	
	var sales_year=document.Hrm_Pay_Arrear_Sanction_Updation.pro_year.value;
	var length=sales_year.length;
//	alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	var bbdate=document.getElementById("bpno").value;
//	alert(bbdate);
	var dates=new Array();
	dates=bbdate.split('/');
	year=dates[2];
	month=dates[1];
	month=parseInt(month);
    var dt=new Date();
    var year1=dt.getFullYear();
    var month1=dt.getMonth();
    month1=month1+1;
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
//    if(sales_year!=year){
//    	       month=12;
//    	    
//    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
//    for(i=month;i>=0;i--)
//    {
//   alert(month);
   if(parseInt(year)==parseInt(year1))
   {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month-1]);
        
        opt.setAttribute("value",month);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        
        if((month+1)==month)
        {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month]);
        
        opt.setAttribute("value",month+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        }
   }
       
//    }
    document.getElementById("supp_type").selectedIndex=0;
   // document.getElementById("cmdupdate").disabled = true;
   // document.getElementById("cmdupdate").style.display='none';
   
}*/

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
function getxmlhttpObject() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
		try {
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} catch (e2) {
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') {
		req = new XMLHttpRequest();
	}
	return req;

}




//

//




function load_year(){
	try{
		document.getElementById('pro_year').length = 1;
		var pay_bill_Group_id=document.Hrm_Pay_Arrear_Sanction_Updation.pay_bill_Group_id.value;
		var unit_id=document.Hrm_Pay_Arrear_Sanction_Updation.unit_id.value;
		var cmbOffice_code=document.Hrm_Pay_Arrear_Sanction_Updation.cmbOffice_code.value;
		document.getElementById("supp_type").selectedIndex=0;
		if((unit_id!="") && (cmbOffice_code!="") && (pay_bill_Group_id!="")){
			url="../../../../Employee_Sanction_Order_Updation?command=load_year&unit_id=" + unit_id+"&cmbOffice_code="+cmbOffice_code+"&pay_bill_Group_id="+pay_bill_Group_id;
			
			var req=getxmlhttpObject();
			req.open("GET",url,true);   
			req.onreadystatechange=function()
			{
				if(req.readyState==4)
				{ 
					if(req.status==200)
					{  
						var response=req.responseXML.getElementsByTagName("response")[0];
						var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
						if(res=="success")
						{
							var len = response.getElementsByTagName("PAY_PROCESS_YEAR").length;
							//document.getElementById('pay_element_id').length = 1;
							if(len==0)
								{
								alert("No Entry Found !");
								clear_data();
								return false;

							}
							else
							{
							for ( var i =0; i <len; i++) {
								var PAY_PROCESS_YEAR = response.getElementsByTagName("PAY_PROCESS_YEAR")[i].firstChild.nodeValue;
								
								var opt = document.createElement("option");
								opt.setAttribute('value',PAY_PROCESS_YEAR);
								opt.innerHTML =PAY_PROCESS_YEAR;
								document.forms["Hrm_Pay_Arrear_Sanction_Updation"].elements["pro_year"].appendChild(opt);
							}
							clear_data();
							}
						}
					}
				}
			};   
			req.send(null);
		}
		return true;
	}
	catch(E)
	{
		return false;
	}

}
function clear_data(){

	document.getElementById("smonth").selectedIndex=0;

	document.getElementById("pay_bill_type").selectedIndex=0;
	
	clear_next();

}
function clear_next(){
	document.getElementById("pay_bill_type").selectedIndex=0;
	document.getElementById("supp_type").value="";
	clear_nexts();
}
function clear_nexts(){
	document.getElementById('proc_des').value="";
	document.getElementById('pro_id').value="";
	document.getElementById("supp_type").selectedIndex=0;
	document.getElementById("cmdsubmit").disabled=false;
	try{
		document.getElementById('stat').value="";
		document.getElementById('pro_ent_date').value="";
	}
	catch(e){
		
	}
}

function newResponse(req){
	
	if(req.readyState==4)
	{
		
		if(req.status==200)
		{		
				
			
			//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              if(command=="getvalue")
	            	  {
	            	  
	            	 if(flag="SUCCESS")
	              	{
	              		
	              		var count=baseresponse.getElementsByTagName("count").length;
	              		//alert("count is->"+count);
	              		var itemcombo=document.getElementById("Scheme_name");
	              		for(var i=0;i<=count;i++)
	              		{
	              			
	              		var SCH_CODE=baseresponse.getElementsByTagName("SCH_CODE")[i].firstChild.nodeValue;
	              		var SCH_NAME=baseresponse.getElementsByTagName("SCH_NAME")[i].firstChild.nodeValue;
	              
	            		var opt =document.createElement("option"); 
	                    var text=document.createTextNode(SCH_NAME);
	                    opt.setAttribute("value",SCH_CODE);
	                    opt.appendChild(text);
	                    itemcombo.appendChild(opt); 
	                 
	                    
	                   
	                    
	              		}
	              		
	              		document.getElementById("Scheme_name").value=SCHEME_NO;
	              
	                    
	                    
	              	}
	              	
	            	  }
	            	 else if(command=="getEmployee"){
	              
	              		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	          			if(flag=='success'){
	          			
	          				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
	          				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
	          				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	          				DESIGNATION_ID= baseresponse.getElementsByTagName("DESIGNATION_ID")[0].firstChild.nodeValue;
	          				document.getElementById("Emp_name").value=empname;
	          				document.getElementById("Emp_Desig").value=DESIGNATION;
	          			
//	          				alert(DESIGNATION_ID);
	          				if(DESIGNATION_ID == 139 || DESIGNATION_ID ==59)
	          					{
	          				  
	          					var tableRow = document.getElementById('vec');
	          					tableRow.style.display = '';
	          					
	          					}
	          				else
	          					{
	        				
	          					var tableRow = document.getElementById('vec');
	          					tableRow.style.display = 'none';
	          					}
	          				
	          				getDetails();
	          			}
	          		}
	            	 else if(command=="getData")
	            		 {
	             var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	             if(flag=='SUCCESS')
	             {	
	            	
	            	 FROM_DATE= baseresponse.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
	            	 TO_DATE= baseresponse.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
	            	 SCH_SNO= baseresponse.getElementsByTagName("SCH_SNO")[0].firstChild.nodeValue;
	            	 VEHICLE_NO= baseresponse.getElementsByTagName("VEHICLE_NO")[0].firstChild.nodeValue;
	            	 REMARKS= baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	            	 EMPLOYEE_CATEGORY= baseresponse.getElementsByTagName("EMPLOYEE_CATEGORY")[0].firstChild.nodeValue;
	            	 SCHEME_CATEGORY= baseresponse.getElementsByTagName("SCHEME_CATEGORY")[0].firstChild.nodeValue;
	            	
	            	 if(EMPLOYEE_CATEGORY=="REG")
	            			document.getElementById("regs").checked=true;
	            			else
	            				document.getElementById("reg1").checked=true;
	            	 
	            	 document.getElementById("date_from_date").value=FROM_DATE;
	            	 document.getElementById("date_to").value=TO_DATE;
	            	 document.getElementById("Vec_no").value=VEHICLE_NO;
	            	 document.getElementById("Remarks").value=REMARKS;
	            	 document.getElementById("scheme_cate").value=SCHEME_CATEGORY;
	            	 SCHEME_NO=SCH_SNO;
	            	
	            	 getvalue();
	            	 
	            	 
	             }
	            		 }
		}
		}
	
}
	


function getDetails()
{
	var off_id=document.getElementById("off_id").value;
	var emp_id=document.getElementById("Emp_id").value;
	
	url = "../../../../update_emp_Scheme_Assoc_Details?command=getData&off_id="+off_id+"&emp_id="+emp_id;

	//alert(url);
    
	   var req=getTransport();
    req.open("POST",url,true);
   
    req.onreadystatechange=function()
    {
 	   newResponse(req);
 	   
    }
    req.send(null);
}

function Updation()
{
	var val=validation();
	if(val==true)
	{       
	var off_id=document.getElementById("off_id").value;
	var emp_id=document.getElementById("Emp_id").value;
	var date_from_date=document.getElementById("date_from_date").value;
	var date_to=document.getElementById("date_to").value;
	var scheme_cate=document.getElementById("scheme_cate").value;
	var Vec_no=document.getElementById("Vec_no").value;
	var Remarks=document.getElementById("Remarks").value;
	
	if( (DESIGNATION_ID=59 || DESIGNATION_ID== 139) && (Vec_no==""  || Vec_no=="null" ))
	{
		alert("Enter Vehicle No");
		return false;
	}
	
	if(document.getElementById("reg1").checked==true)
		{
		var reg=document.getElementById("reg1").value;
		}
	else
		{
		var reg=document.getElementById("regs").value;
		}
	
	var Scheme_name=document.getElementById("Scheme_name").value;
	
	url = "../../../../update_emp_Scheme_Assoc_Details?command=Update&off_id="+off_id+"&emp_id="
	+ emp_id + "&date_from_date=" + date_from_date+ "&date_to=" + date_to+ "&scheme_cate=" + scheme_cate+ "&Vec_no=" + Vec_no+ "&Remarks=" + Remarks+"&reg="+reg+"&Scheme_name="+Scheme_name;	

	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {

    	if(req.readyState==4)
    	{
    		
    		if(req.status==200)
    		{
    		//alert(req.responseText);
    			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
    			
    			var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
    			
	            if(command=="Update")
	              {		
	            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	 
	            	  if(flag=="SUCCESS")
	            	  {
	            		  alert("Updated Successfully ");
	            		  document.getElementById("Emp_id").value="";
	            		  document.getElementById("date_from_date").value="";
	            		  document.getElementById("date_to").value="";
	            			document.getElementById("scheme_cate").value="";
	            			document.getElementById("Scheme_name").value="";
	            			document.getElementById("Vec_no").value="";
	            			document.getElementById("Remarks").value="";
	            			document.getElementById("Emp_name").value="";
	            			document.getElementById("Emp_Desig").value="";
	            			
	            	  }
	              }	    			
    		}
    		
    	}
    };
    req.send(null); 
	}
}



function validation()

{
	
	if(document.getElementById("Emp_id").value=="")
	{
		alert("Enter Employee Id");
		document.getElementById('Emp_id').focus();
		return false;
	}
	/*if(document.getElementByName("regs").value=="")
	{
		alert("Please Choose Employee Category");
		document.getElementByName('regs').focus();
		return false;
	}*/
	else if(document.getElementById("scheme_cate").value=="")
	{
		alert("Please Choose Scheme Category");
		document.getElementById('scheme_cate').focus();
		return false;
	}
	else if(document.getElementById("Scheme_name").value=="")
	{
		alert("Please Choose Scheme Name");
		document.getElementById('Scheme_name').focus();
		return false;
	}
	else if(document.getElementById("date_from_date").value=="")
	{
		alert("Enter  Effective From Date");
		document.getElementById('date_from_date').focus();
		return false;
	}
	else if(document.getElementById("date_to").value=="")
	{
		alert("Enter Effective To Date");
		document.getElementById('date_to').focus();
		return false;
	}
	else
	return true;
}








function met_new(){
	
	if(document.getElementById("Emp_id").value=="" || document.getElementById("Emp_id").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("Emp_id").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		//document.getElementById("smonth").selectedIndex=0;
		   var url="../../../../emp_Scheme_Assoc_Details?command=getemployee&txtEmployeeid="+txtEmployeeid+"&office="+office;
//	      alert(url);
	      
		   var req=getTransport();
	       req.open("POST",url,true);
	      
	       req.onreadystatechange=function()
	       {
	    	   newResponse(req);
	    	   
	       }
	       req.send(null);
	}
}

function getvalue()
{

	//document.getElementById("Scheme_name").value="";
	var scheme_cate=document.getElementById("scheme_cate").value;
	var off_id=document.getElementById("off_id").value;
	url="../../../../update_emp_Scheme_Assoc_Details?command=getvalue&scheme_cate="+scheme_cate+"&off_id="+off_id;
//   alert(url);
   var req=getTransport();
   req.open("POST",url,true);
 
   req.onreadystatechange=function()
   {
	   newResponse(req);
	   
   }
   req.send(null);
}



function clear1() {

	location.reload(true);	

}

function check_null()
{
	var ret=true;
	if(document.Hrm_Pay_Arrear_Sanction_Updation.pro_year.value=="")
	{
		alert("Enter Process Year!");
		ret=false;
	}
	else if(document.Hrm_Pay_Arrear_Sanction_Updation.smonth.selectedIndex==0)
	{
		alert("Choose Process Month !");
		ret=false;
	}
	
	else if(document.Hrm_Pay_Arrear_Sanction_Updation.off_id.value=="")
	{
		alert("Enter Office ID!");
		ret=false;
	}
	
	else if(document.Hrm_Pay_Arrear_Sanction_Updation.proc_des.value=="")
	{
		alert("Enter Pay Process Description");
		ret=false;
	}
	
		else
			ret=true;
	
	
	return ret;


}
/*function Insert()
{
	
	
	//var val=validation();
	//if(val==true)
	//{        
		var off_id=document.getElementById("off_id").value;
		var emp_id=document.getElementById("Emp_id").value;
		var date_from_date=document.getElementById("date_from_date").value;
		var date_to=document.getElementById("date_to").value;
		var scheme_cate=document.getElementById("scheme_cate").value;
		var Vec_no=document.getElementById("Vec_no").value;
		var Remarks=document.getElementById("Remarks").value;
	//	var arr_eff_to_date=document.getElementById("arr_eff_to_date").value;
		//var remarks=document.getElementById("Remarks").value;
		
//		
		
		url = "../../../../emp_Scheme_Assoc_Details?command=Add&off_id="+off_id+"&emp_id="
			+ emp_id + "&date_from_date=" + date_from_date+ "&date_to=" + date_to+ "&scheme_cate=" + scheme_cate+ "&Vec_no=" + Vec_no+ "&Remarks=" + Remarks;	
		 
		//alert(url);
	    
		var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	
	    	if(req.readyState==4)
	    	{
	    		
	    		if(req.status==200)
	    		{
	    		//alert(req.responseText);
	    			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	    			
	    			var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	    			
		            if(command=="Add")
		              {		            	  
		            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  if(flag=="success")
		            	  {
		            		  alert("Successfully insert Record");
		            		  document.getElementById("Emp_id").value="";
		            		  document.getElementById("date_from_date").value="";
		            		  document.getElementById("date_to").value="";
		            			document.getElementById("scheme_cate").value="";
		            			document.getElementById("Scheme_name").value="";
		            			document.getElementById("Vec_no").value="";
		            			document.getElementById("Remarks").value="";
		            			document.getElementById("Emp_name").value="";
		            			document.getElementById("Emp_Desig").value="";
		            			
		            	  }
		              }	    			
	    		}
	    		
	    	}
	    };
	    req.send(null); 
	    
	    
		//}

	//}
	} 
	*/
/*function validation()

{
	
	if(document.getElementById("Emp_id").value=="")
	{
		alert("Enter Employee Id");
		document.getElementById('Emp_id').focus();
		return false;
	}
	if(document.getElementById("sanc_procng_no").value=="")
	{
		alert("Enter Sanction Proceedig No");
		document.getElementById('sanc_procng_no').focus();
		return false;
	}
	else if(document.getElementById("arr_sanc_procng_date").value=="")
	{
		alert("Enter Arrear Sanction Proceding date");
		document.getElementById('arr_sanc_procng_date').focus();
		return false;
	}
	else if(document.getElementById("purpose_arr_pay").value=="")
	{
		alert("Enter Purpose of Arrear pay");
		document.getElementById('purpose_arr_pay').focus();
		return false;
	}
	else if(document.getElementById("arr_eff_from_date").value=="")
	{
		alert("Enter Arrear Effective From Date");
		document.getElementById('arr_eff_from_date').focus();
		return false;
	}
	else if(document.getElementById("arr_eff_to_date").value=="")
	{
		alert("EnterArrear Effective To Date");
		document.getElementById('arr_eff_to_date').focus();
		return false;
	}
	else
	return true;
}*/





