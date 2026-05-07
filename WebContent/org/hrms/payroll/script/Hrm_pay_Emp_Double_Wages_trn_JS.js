var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var holiday_len=0;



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
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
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
function getsubgroup(){

	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
var url="../../../../Hrm_emp_double_wages_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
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
	            
	              
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="update")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");
	            
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="delete")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record deleted Successfully");
	  
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record validated Successfully");
	
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	 clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
	              else if(command=="holiday"){
	            	  loadHoliday(baseresponse);
	              }
	              else if(command=="empcheck"){
	            	  document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";
//	            		document.getElementById("no_days_present").value="";
//	            		document.getElementById("no_days_with_pay").value="";
//	            		document.getElementById("no_days_half_pay").value="";
//	            		document.getElementById("no_days_without_pay").value="";
//	            		document.getElementById("suspension_days_five").value="";
//	            		document.getElementById("suspension_days_seven").value="";
//	            		document.getElementById("total_days").value="";
//	            		document.getElementById("remark").value="";
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	            	
	            		  met();
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this paybill group");
	            		  clear_all();
	            	  }
	              }
	              else if(command=="details"){
	            	  loadDetails(baseresponse);
	              }
	              else if(command=="getpaydetail"){
	            	  loadpaydetails(baseresponse);
	              }
		}
	}
}
function  loadpaydetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		var PAY_BAND=baseresponse.getElementsByTagName("PAY_BAND")[0].firstChild.nodeValue;
		var GRADEPAY=baseresponse.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
		var BASIC_PAY=baseresponse.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
		var SPL_PAY=baseresponse.getElementsByTagName("SPL_PAY")[0].firstChild.nodeValue;
		var PP=baseresponse.getElementsByTagName("PP")[0].firstChild.nodeValue;
		var PP_5=baseresponse.getElementsByTagName("PP_5")[0].firstChild.nodeValue;
		document.getElementById("pay_band_id").value=PAY_BAND;
		document.getElementById("grade_pay").value=GRADEPAY;
		document.getElementById("basic_pay").value=BASIC_PAY;
		document.getElementById("special_pay").value=SPL_PAY;
		document.getElementById("pp_pay").value=PP;
		document.getElementById("PP_per").value=PP_5;
		ExistDetails();
    }
	else{
		alert("Employee ID not belongs to this paybill group");
		clear_all();
	}
}
function   loadDetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		//var no_of_days=baseresponse.getElementsByTagName("NO_OF_DAYS_DBL_WAGE_CLAIMED")[0].firstChild.nodeValue;y
		var holiday_val=baseresponse.getElementsByTagName("DATE_WORKED_FOR_DBL_WAGES").length;
		
		//alert(holiday_len);
		//var holiday=baseresponse.getElementsByTagName("DATE_WORKED_FOR_DBL_WAGES")[0].firstChild.nodeValue;
		var regular=baseresponse.getElementsByTagName("TO_BE_CLAIMED_IN_REG_SUP")[0].firstChild.nodeValue;
		var claim_val=baseresponse.getElementsByTagName("IS_CLAIM_PROCESSED")[0].firstChild.nodeValue;
		var remark=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		var flow_id=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
		document.getElementById("no_of_days").value=holiday_val;
		//alert(regular);
		
			if(regular=="reg")
			document.double_wages.regular[0].checked=true;	
			else
				document.double_wages.regular[1].checked=true;	
	
		//alert(regular);
		
	
			
				if(claim_val=="Y")
					document.double_wages.claim[0].checked=true;
				else
					document.double_wages.claim[1].checked=true;

				if(remark=="null")
					remark="";
		document.getElementById("remark").value=remark;
		//alert(holiday_len);
		for(i=0;i<holiday_val;i++)
		{
			var holiday=baseresponse.getElementsByTagName("DATE_WORKED_FOR_DBL_WAGES")[i].firstChild.nodeValue;
		   
			
		    //var holi_len=document.double_wages.holiday_detail.length;
		    //alert(holiday_len);
			if(holiday_len==1)
			{
				document.double_wages.holiday_detail_1.checked=true;
			}
			else
			{
						
		    for(j=0;j<holi_len;j++)
		    {
		    var holi_value=document.double_wages.holiday_detail[j].value;
		 //   alert(holi_value+holiday);
		    if(holiday==holi_value)
			 holiday=document.double_wages.holiday_detail[j].checked=true;
		    }
			}
		}
		
		
		
		/*var holiday_array= new Array();
		holiday_array=holiday.split(",");
		for(var len=0;len<holiday_array.length;len++){
			if(holiday_len>1){
		for(var i=0; i < holiday_len; i++){			
			
			if(document.double_wages.holiday_detail[i].value==holiday_array[len]){				
					holiday=document.double_wages.holiday_detail[i].checked=true;				
			}
		}
			}
			else if(holiday_len==1){
				if(document.getElementById("holiday_detail_1").value==holiday_array[len])
					document.getElementById("holiday_detail_1").checked=true;		
			}
		}*/
		//alert(holiday);
		if(flow_id=='FR'){
			 alert("Your Record Already validated");
    		 document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=true;
	    	 document.getElementById("CmdDelete").disabled=true;
	    	 document.getElementById("CmdValidate").disabled=true;
	    	 
	    	 for(var i=0; i < document.double_wages.regular.length; i++){
	    			
	    				document.double_wages.regular[i].disabled=true;
	    			
	    		}
	    	
	    			for(var i=0; i < document.double_wages.claim.length; i++){
	    				
	    					document.double_wages.claim[i].disabled=true;
	    				
	    			}
	    			
	    		document.getElementById("remark").disabled=true;
	    	 
	    		
	    		if(holiday_len>1){
	    			for(var j=0; j < holiday_len; j++){
	    				
	    				
	    				document.double_wages.holiday_detail[j].disabled=true;	
	    					
	    				
	    			}
	    			}
	    			else if(holiday_len==1){
	    				
	    		
	    		document.getElementById("holiday_detail_1").disabled=true;
	    			
	    			}
	    		
	    		
	    		
		}else{
			document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=false;
	    	 document.getElementById("CmdDelete").disabled=false;
	    	 document.getElementById("CmdValidate").disabled=false;
		}
    }
	else{
		clear_detail();
	}
}
function clear_fun(){
	document.getElementById("smonth").value="";
	document.getElementById("syear").value="";
	document.getElementById("pay_group_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	var data_id=document.getElementById("data_id");
    var child=data_id.childNodes;
    //alert(child.length);
    for(var c=child.length-1;c>=0;c--)
    {
    	data_id.removeChild(child[c]);
    }
  clear_all();
	//alert("Hello");
}
function clear_all(){
document.getElementById("txtEmployeeid").value="";
document.getElementById("emp_name").value="";
document.getElementById("desg_name").value="";

//	var data_id=document.getElementById("data_id");
//    var child=data_id.childNodes;
//    for(var c=child.length;c>0;c--)
//    {
//    	data_id.removeChild(child[c]);
//    }
    document.getElementById("pay_band_id").value="";
	document.getElementById("grade_pay").value="";
	document.getElementById("basic_pay").value="";
	document.getElementById("special_pay").value="";
	document.getElementById("pp_pay").value="";
	document.getElementById("PP_per").value="";
    clear_detail();
}
function clear_detail(){
	
	
	document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;	
    document.getElementById("no_of_days").value="";
	for(var i=0; i < document.double_wages.claim.length; i++){
					document.double_wages.claim[i].checked=false;
					document.double_wages.claim[i].disabled=false;
		
	}
	for(var i=0; i < document.double_wages.regular.length; i++){
				document.double_wages.regular[i].checked=false;		
				document.double_wages.regular[i].disabled=false;			
	}
	document.getElementById("remark").value="";
	document.getElementById("remark").disabled=false;

	
	
	
	
	if(holiday_len>1){
		for(var j=0; j < holiday_len; j++){
			
			document.double_wages.holiday_detail[j].checked=false;
			document.double_wages.holiday_detail[j].disabled=false;	
				
			
		}
		}
		else if(holiday_len==1){
			
	document.getElementById("holiday_detail_1").checked=false;
	document.getElementById("holiday_detail_1").disabled=false;
		
		}
	
	
	
	
	
	
	
	

}
function getpay(){
	var emp_id=document.getElementById("txtEmployeeid").value;

	   var url="../../../../Hrm_emp_double_wages_entry?command=getpaydetail&emp_id="+emp_id;
	   var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}
function loadHoliday(baseresponse){
	//alert("hello");
	var month=document.getElementById("smonth").value;
	var year=document.getElementById("syear").value;
	month=parseInt(month);
	year=parseInt(year);
	//alert(year);
	//alert(month);
	holiday_len=0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    if(flag=='success')
    {
          var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("data_id");
        // holiday_len=count.length;
         for(var i=0;i< count.length;i++)
         {
        	 var HOLIDAY_DATE=baseresponse.getElementsByTagName("HOLIDAY_DATE")[i].firstChild.nodeValue;
        	 mon=HOLIDAY_DATE.substring(3,5);
        	 ye=HOLIDAY_DATE.substring(6,10);
        	 mon=parseInt(mon);
        	 ye=parseInt(ye);
        	 if(month==mon && year==ye){
        		 holiday_len=holiday_len+1;
            var HOLIDAY_SLNO=baseresponse.getElementsByTagName("HOLIDAY_SLNO")[i].firstChild.nodeValue;
            var HOLIDAY_DESC=baseresponse.getElementsByTagName("HOLIDAY_DESC")[i].firstChild.nodeValue;
            
            var opt =document.createElement("input"); 
            opt.setAttribute("type", "checkbox");
            opt.setAttribute("name", "holiday_detail");
            opt.setAttribute("id", "holiday_detail_"+holiday_len);
            opt.setAttribute("onchange", "holiday_count()");
            opt.setAttribute("value",HOLIDAY_DATE);
            var text=document.createTextNode(HOLIDAY_DATE +"     "+HOLIDAY_DESC);
            itemcombo.appendChild(opt); 
            itemcombo.appendChild(text);
            var bre=document.createElement("br");
            itemcombo.setAttribute("colour", "green");
            itemcombo.appendChild(bre);
           // alert(opt.getAttribute("id"));
        	 }
         }
       
         clear_all();
    }
}
function loadsubgroup(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("pay_subgroup_id");
         for(var i=0;i<count.length;i++)
         {
            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(sub_desc);
            opt.setAttribute("value",sub_id);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
     
    }
	clear_all();
}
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

function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
    document.getElementById("emp_name").value=name;
    document.getElementById("desg_name").value=designation;
    
    met();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
var empn=0;
function check(){
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
	}
	else
		servicepopupSR();
}
function emp_check(){
	var month=document.getElementById("smonth").value;
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		document.getElementById("txtEmployeeid").value="";
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
		document.getElementById("txtEmployeeid").value="";
	}
	else if(document.getElementById("pay_subgroup_id").value=="" || 	document.getElementById("pay_subgroup_id").selectedIndex==0){
		alert("select Pay bill Sub Group");
		document.getElementById("txtEmployeeid").value="";
	}
	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var url="../../../../Hrm_emp_double_wages_entry?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id+"&pay_subgroup_id="+pay_subgroup_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}
//	}
}
function callserver(cmd){
	var val=checkvalidation();
	if(val==true){
	var office_id=document.getElementById("txtOffId").value;
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var no_of_days=document.getElementById("no_of_days").value;
	var regular="";
	for(var i=0; i < document.double_wages.regular.length; i++){
		if(document.double_wages.regular[i].checked==true)
			regular=document.double_wages.regular[i].value;
		
	}
	//alert(regular);
	claim_val="";
		for(var i=0; i < document.double_wages.claim.length; i++){
			if(document.double_wages.claim[i].checked==true)
				claim_val=document.double_wages.claim[i].value;
			
		}
		//alert(claim_val);
	var remark=document.getElementById("remark").value;
//	if(remark=="")
//		remark=
	var holiday="";
	if(holiday_len>1){
	for(var i=0; i < holiday_len; i++){
		//alert("hello");
		//alert(i);
	
		if(document.double_wages.holiday_detail[i].checked==true){
			if(holiday=="")				
				holiday=document.double_wages.holiday_detail[i].value;
			else
					holiday=holiday+" "+document.double_wages.holiday_detail[i].value;
		}
	}
	}
	else if(holiday_len==1){
		//alert("Come Here");
		if(document.getElementById("holiday_detail_1").checked==true)
			holiday=document.getElementById("holiday_detail_1").value;
	
	}
	else{
		alert("Select Holiday Date");
		return false;
	}
	//alert(holiday);
	var url="../../../../Hrm_emp_double_wages_entry?command="+cmd+""+"&office_id="+office_id+"&cmbAcc_UnitCode="+cmbAcc_UnitCode;
	url=url+"&cmbOffice_code="+cmbOffice_code+"&cmbOffice_code="+cmbOffice_code+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id;
	url=url+"&pay_subgroup_id="+pay_subgroup_id+"&txtEmployeeid="+txtEmployeeid+"&no_of_days="+no_of_days+"&regular="+regular+"&remark="+remark+"&holiday="+holiday+"&claim_val="+claim_val;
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
function holiday_count(){
	//alert("hello");
	cnt=0;

//	len==document.double_wages.holiday_detail.length;
//	if(len<0)
//		len=1;
	//alert(holiday_len);
	if(holiday_len>1){
	for(var j=0; j < holiday_len; j++){
		//alert(cnt);
		if(document.double_wages.holiday_detail[j].checked==true){
			
			cnt++;		
			//alert(cnt);
		}
	}
	}
	else if(holiday_len==1){
		//alert("Come Here");
		if(document.getElementById("holiday_detail_1").checked==true)
		cnt++;
	
	}
	else
		cnt=0;
		
		
	//alert(cnt);
	document.getElementById("no_of_days").value=cnt;
}
function getHoliday(){
	//alert("Holiday");
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		document.getElementById("smonth").selectedIndex=0;
	}
	else{
	var month=document.getElementById("smonth").value;
	var year=document.getElementById("syear").value;
	var data_id=document.getElementById("data_id");
	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pay_subgroup_id").selectedIndex=0;
    var child=data_id.childNodes;
    //alert(child.length);
    for(var c=child.length-1;c>=0;c--)
    {
    	data_id.removeChild(child[c]);
    }
	var url="../../../../Hrm_emp_double_wages_entry?command=holiday&month="+month+"&year="+year;
	   var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}
}
function met()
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
                   
                    getpay();
                 
                   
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
	//alert("bala");
//	var month=document.getElementById("smonth").value;
//	var year=document.getElementById("syear").value;	
//	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
//	var acc_off_id=document.getElementById("cmbOffice_code").value;
//	var pay_group_id=document.getElementById("pay_group_id").value;	
	var emp_id=document.getElementById("txtEmployeeid").value;
var year=document.getElementById("syear").value;
var month=document.getElementById("smonth").value;
	   var url="../../../../Hrm_emp_double_wages_entry?command=details&emp_id="+emp_id+"&year="+year+"&month="+month;
	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
function checkvalidation(){
	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
		alert("Enter year");
		return false;
	}
	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
		alert("select Month");
		return false;
	}
	else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee id");
		return false;
	}
	else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee id");
		return false;
	}
	else if(document.getElementById("no_of_days").value=="" || 	document.getElementById("no_of_days").value==0 || 	document.getElementById("no_of_days").length==0){
		alert("Seelect Holiday Date ");
		return false;
	}
	else if(document.double_wages.regular[0].checked==false &&	document.double_wages.regular[1].checked==false){
		alert("Select Regular or Sublement  ");
		return false;
	}
	else if(document.double_wages.claim[0].checked==false &&	document.double_wages.claim[1].checked==false){
		alert("Select Yes  or No  ");
		return false;
	}
	else 
		return true;

}





function numbersonly1(e,t)
{
	
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
       try{t.blur();}catch(e){}
      return true;
    
    }
    if (unicode!=8 && unicode !=9  )
    {
        if (unicode<48||unicode>57 ) 
            return false;
    }
 }