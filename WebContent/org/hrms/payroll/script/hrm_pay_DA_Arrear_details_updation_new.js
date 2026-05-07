var winemp;
function getTransport() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e1) {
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

function met_new() {
	if (document.getElementById("txtEmployeeid").value == ""
			|| document.getElementById("txtEmployeeid").length == 0) {

		alert("Enter Employee Id");
		javascript: location.reload(true);
	} else {
		var txtEmployeeid = document.getElementById("txtEmployeeid").value;
		var office = document.getElementById("cmbOffice_code").value;

		// document.getElementById("smonth").selectedIndex=0;
		var url = "../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=getemployee&employee="
				+ txtEmployeeid + "&office=" + office;
		var req = getTransport();
		req.open("POST", url, true);
		req.onreadystatechange = function() {
			newresponse(req);
		}
		req.send(null);
	}
}

function newresponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			
			
			var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
	  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	  		
	  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  		if(command=="getEmployee"){
	  			if(flag=="success"){
	  				
	  				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
	  				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
	  				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	  				PAY= baseresponse.getElementsByTagName("PAY_BAND")[0].firstChild.nodeValue;
	  				GRA= baseresponse.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
	  				CPS= baseresponse.getElementsByTagName("CPS")[0].firstChild.nodeValue;
	  				document.getElementById("emp_name").value=empname;
	  				document.getElementById("desg").value=DESIGNATION;
	  				document.getElementById("cps_no").value=CPS;
	  				getDADetails();
	  			var status= baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;

	  			if(status=="1")
	  			{
	  				apprise('This Employee Already Relieved from Your Office , Do you Want to Include this Employee for Supplement Process?', {'verify':true}, function(r)
	  					    {
	  					    if(r)
	  					        {
	  					    	
	  					        }
	  					    else
	  					        {
	  					    	javascript:location.reload(true);
	  					        }
	  					    });
	  				
	  			}
	  			
	  			}
	  			else
	  			{
	  				//alert("Come here");
	  				alert("Employee Not Belongs to your Paybill Group");
	  				javascript:location.reload(true);
	  				
	  			}
	  			
	  			
	  			}
	  		
	  		else if(command=="getDAdetails")
	  		{
	  			loadDADetails(baseresponse);
	  		}
	  		else if(command=="modifyDetails")
	  		{
	  			var flag= baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  			if(flag=="success")
	  			{
	  				alert("Pay Details Updated Successfully");
	  				javascript:location.reload(true);
	  			}
	  			else
	  			{
	  				alert("Failure To Update Pay Details");
	  			}
	  		}

		}
	}
}
function getDADetails()
{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var da_slno=document.getElementById("da_slno").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var req = getTransport();
	var url = "../../../../hrm_pay_DA_Arrear_bill_updation?command=getDAdetails&emp_id="
		+ emp_id + "&da_slno=" + da_slno+ "&cmbOffice_code=" + cmbOffice_code;
	req.open("POST", url, true);
	req.onreadystatechange = function() {
		newresponse(req);
	}
	req.send(null);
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
   
//    callServer('GET1');
    getPayProcess();
   document.getElementById("bo").style.display='none';
}


//********************************************* GET PROCESS ID ********************************************************************

function getPayProcess()
{
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../hrm_pay_da_arrear_month_updation?command=procid&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
//	alert(url);
	xmlhttp.open("POST", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("process_id");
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


var DA_DUE_PERCENT =  0;
var DA_DRAWN_PERCENT =  0;
var NO_OF_MONTHS = 0;
var DA_ARREAR_FROM_MONTH = 0;
var DA_ARREAR_TO_MONTH =0

var SALARY_MONTH =  new Array();
var SALARY_YEAR = new Array();
var DA_ARR_TRANS_TYPE =  new Array();
var BASIC_PAY_AMT = new Array();
var DA_ARR_DUE_AMT =  new Array();

var DA_ARR_DRAWN_AMT = new Array();
var DA_ARR_DIFF_AMT = new Array();
var REP_PERD_BREAKUP_SLNO = new Array();
var NDAYS =  new Array();
var NO_OF_DAYS_FULL_PAY = new Array();
var REMARKS=new Array();


//***************************************** loadDADetails(baseresponse); ***********************

function loadDADetails(baseresponse)
{
	flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	var tbody=document.getElementById("earn");
	if(flag=="success")
	{
		DA_DUE_PERCENT =  baseresponse.getElementsByTagName("DA_DUE_PERCENT")[0].firstChild.nodeValue;
		DA_DRAWN_PERCENT =  baseresponse.getElementsByTagName("DA_DRAWN_PERCENT")[0].firstChild.nodeValue;
		NO_OF_MONTHS =  baseresponse.getElementsByTagName("NO_OF_MONTHS")[0].firstChild.nodeValue;
		DA_ARREAR_FROM_MONTH =  baseresponse.getElementsByTagName("DA_ARREAR_FROM_MONTH")[0].firstChild.nodeValue;
		DA_ARREAR_TO_MONTH =  baseresponse.getElementsByTagName("DA_ARREAR_TO_MONTH")[0].firstChild.nodeValue;
		var cnt =  baseresponse.getElementsByTagName("count");

		for(var i=0; i<cnt.length;i++)
		{
			var syr=baseresponse.getElementsByTagName("SALARY_YEAR")[i].firstChild.nodeValue;
			var smn=baseresponse.getElementsByTagName("SALARY_MONTH")[i].firstChild.nodeValue;
			if(smn==0 || syr==0 )
			{
			}
			else
			{
			
			SALARY_MONTH[i] =  baseresponse.getElementsByTagName("SALARY_MONTH")[i].firstChild.nodeValue;
			SALARY_YEAR[i] =  baseresponse.getElementsByTagName("SALARY_YEAR")[i].firstChild.nodeValue;
			DA_ARR_TRANS_TYPE[i] =  baseresponse.getElementsByTagName("DA_ARR_TRANS_TYPE")[i].firstChild.nodeValue;
			BASIC_PAY_AMT[i] =  baseresponse.getElementsByTagName("BASIC_PAY_AMT")[i].firstChild.nodeValue;
			DA_ARR_DUE_AMT[i] =  baseresponse.getElementsByTagName("DA_ARR_DUE_AMT")[i].firstChild.nodeValue;
			REMARKS[i]=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
			DA_ARR_DRAWN_AMT[i] =  baseresponse.getElementsByTagName("DA_ARR_DRAWN_AMT")[i].firstChild.nodeValue;
			DA_ARR_DIFF_AMT[i] =  baseresponse.getElementsByTagName("DA_ARR_DIFF_AMT")[i].firstChild.nodeValue;
			REP_PERD_BREAKUP_SLNO[i] =  baseresponse.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[i].firstChild.nodeValue;
//			NDAYS[i] =  baseresponse.getElementsByTagName("NDAYS")[i].firstChild.nodeValue;
			NO_OF_DAYS_FULL_PAY[i] =  baseresponse.getElementsByTagName("NO_OF_DAYS_FULL_PAY")[i].firstChild.nodeValue;
			
			NDAYS[i]=LastDayOfMonth(SALARY_YEAR[i],SALARY_MONTH[i]);
			if(DA_ARR_TRANS_TYPE[i]=="SLS")
				NO_OF_DAYS_FULL_PAY[i]=15;
			}
		
		}
		
		
//			document.getElementById("arr_year").value=SALARY_YEAR[0];
			var month =new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
			var combo=document.getElementById("arr_month");
			DA_ARREAR_FROM_MONTH=parseInt(DA_ARREAR_FROM_MONTH);
			DA_ARREAR_TO_MONTH=parseInt(DA_ARREAR_TO_MONTH);
//			alert(DA_ARREAR_FROM_MONTH);
//			alert(DA_ARREAR_TO_MONTH);
		
			for(var j=DA_ARREAR_FROM_MONTH;j<=DA_ARREAR_TO_MONTH;j++)
			{
	
				var opt = document.createElement("option");
				opt.setAttribute("value",j);
				var txt=document.createTextNode(month[j-1]);
				opt.appendChild(txt);
				combo.appendChild(opt);				
			
			}
		
		grid();
	}
	else
	{
		var tr=document.createElement("tr");
		var td=document.getElementById("td");
		td.setAttribute("align","center");
		td.innerHTML=" This Employee Doesn't have Period..." ;
		tr.appendChild(td);
		tbody.appendChild(tr);
	}
}


function grid()
{
	

//	alert("Hello");
	var month =new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
	
	var tbody=document.getElementById("earn").innerHTML="";
	var netAmt=0;
	for(var i=0;i<SALARY_MONTH.length;i++)
	{
		var tbody=document.getElementById("earn");
		var row=document.createElement("tr");
	row.setAttribute("style", "color:#254117");
	var td=document.createElement("td");
	if(DA_ARR_TRANS_TYPE[i]=="REG")
		td.innerHTML=month[SALARY_MONTH[i]-1]+" - "+SALARY_YEAR[i];
	else	
	td.innerHTML=DA_ARR_TRANS_TYPE[i]+" - "+month[SALARY_MONTH[i]-1]+" - "+SALARY_YEAR[i];	
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.innerHTML=REP_PERD_BREAKUP_SLNO[i];
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.innerHTML= NO_OF_DAYS_FULL_PAY[i];	
	row.appendChild(td);
	
	
	var td=document.createElement("td");
	td.innerHTML= BASIC_PAY_AMT[i];	
	row.appendChild(td);	
	
	var td=document.createElement("td");
	td.innerHTML= DA_ARR_DUE_AMT[i];	
	row.appendChild(td);
	
	
	var td=document.createElement("td");
	td.innerHTML= DA_ARR_DRAWN_AMT[i];	
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.innerHTML= DA_ARR_DIFF_AMT[i];	
	row.appendChild(td);
	
	
	
	
	
	var td=document.createElement("td");
	if(SALARY_MONTH[i]==SALARY_MONTH[i+1] && DA_ARR_TRANS_TYPE[i]==DA_ARR_TRANS_TYPE[i+1])
	{
		netAmt=parseFloat(netAmt)+parseFloat(DA_ARR_DIFF_AMT[i]);
	}
	else
	{
		netAmt=parseFloat(netAmt)+parseFloat(DA_ARR_DIFF_AMT[i]);
		netAmt=Math.round(netAmt);
		td.innerHTML= netAmt;		
		netAmt=0;
	}
	row.appendChild(td);
	if(REMARKS[i]=="null")
		REMARKS[i]="";
	var td=document.createElement("td");
	td.innerHTML= REMARKS[i];	
	row.appendChild(td);
	
	
	var td=document.createElement("td");
	var a=document.createElement("a");
	a.setAttribute("href", "#");
	a.setAttribute("style", "color:#254117");
	a.setAttribute("onclick", "loadData("+i+")");
	var txt =document.createTextNode("Edit");
	a.appendChild(txt);
	td.appendChild(a);
	var txt =document.createTextNode(" ");
	td.appendChild(txt);
	var a=document.createElement("a");
	a.setAttribute("href", "#");
	a.setAttribute("style", "color:red");
	var txt =document.createTextNode("Delete");
	a.setAttribute("onclick", "DeleteData("+i+")");
	a.appendChild(txt);
	td.appendChild(a);	
	row.appendChild(td);	
	tbody.appendChild(row);
	
	}
	
	sumallvalue();

	

}
function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
};


function add_pay_arrear_period()
{
	if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
	var url="hrm_pay_DA_more_period_popup.jsp?DA_ARREAR_FROM_MONTH="+DA_ARREAR_FROM_MONTH+"&DA_ARREAR_TO_MONTH="+DA_ARREAR_TO_MONTH+"&SALYEAR="+SALARY_YEAR[0];
	
	  
winemp= window.open(url,"mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
    winemp.moveTo(500,500);  
    winemp.focus();
}


function putValue(fryear,frmonth,toyear,tomonth)
{
	var month =new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
	for(var j=frmonth;j<=tomonth;j++)
	{
		var i=SALARY_YEAR.length;
		var ret=true;
		for(var k=0;k<SALARY_MONTH.length;k++)
		{
			if(SALARY_MONTH[k]==j && DA_ARR_TRANS_TYPE[k]=="INC")
			{
				alert("This Particular Period Already Exist");
				ret=false;
			}
		}
		if(ret==true)
		{
		SALARY_MONTH[i] =j ;
		SALARY_YEAR[i] =fryear;
		DA_ARR_TRANS_TYPE[i]="INC"  ;
		BASIC_PAY_AMT[i] =0;
		DA_ARR_DUE_AMT[i] =0 ;

		DA_ARR_DRAWN_AMT[i] =0;
		DA_ARR_DIFF_AMT[i]=0 ;
		REP_PERD_BREAKUP_SLNO[i]=0 ;
		NDAYS[i]  =0;
		NO_OF_DAYS_FULL_PAY[i]=0 ;
		REMARKS[i]="";
		

		var tbody=document.getElementById("pay");
	var row=document.createElement("tr");
	
	var td=document.createElement("td");
	if(DA_ARR_TRANS_TYPE[i]=="REG")
		td.innerHTML=month[SALARY_MONTH[i]-1]+" - "+SALARY_YEAR[i];
	else	
	td.innerHTML=DA_ARR_TRANS_TYPE[i]+" - "+month[SALARY_MONTH[i]-1]+" - "+SALARY_YEAR[i];	
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.innerHTML=REP_PERD_BREAKUP_SLNO[i];
	row.appendChild(td);
	
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "atten_"+i);
	input.setAttribute("id", "atten_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("value", NO_OF_DAYS_FULL_PAY[i]);	
	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);
	
	
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "basic_"+i);
	input.setAttribute("id", "basic_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("value", BASIC_PAY_AMT[i]);	
	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);
	
	
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "due_"+i);
	input.setAttribute("id", "due_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("value", DA_ARR_DUE_AMT[i]);	
	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);
	
	
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "drawn_"+i);
	input.setAttribute("id", "drawn_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("value", DA_ARR_DRAWN_AMT[i]);	
	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);
	
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "diff_"+i);
	input.setAttribute("id", "diff_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("value", DA_ARR_DIFF_AMT[i]);	
	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);
	
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("value", DA_ARR_DIFF_AMT[i]);	
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "net_"+i);
	input.setAttribute("id", "net_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);
	
	if(REMARKS[i]=="null")
		REMARKS[i]="";
	var td=document.createElement("td");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("size", "5");
	input.setAttribute("onblur", "cal_amt("+i+")");
	input.setAttribute("name", "remarks_"+i);
	input.setAttribute("id", "remarks_"+i);
	input.setAttribute("size", "5");
	input.setAttribute("value", REMARKS[i]);	
//	input.setAttribute("onkeypress", "return numbersonly1(event)");
	td.appendChild(input);
	row.appendChild(td);	
	tbody.appendChild(row);
	
	}
	}
}

function LastDayOfMonth(year,month)
{
	
		var m = [31,28,31,30,31,30,31,31,30,31,30,31];
		if (month != 2) return m[month - 1];
		if (year%4 != 0) return m[1];
		if (year%100 == 0 && year%400 != 0) return m[1];
		
		return m[1] + 1;
		 
}


function callc_amount()
{
	var syear=document.getElementById("arr_year").value;
	var smonth=document.getElementById("arr_month").value;
	var type=document.getElementById("type").value;
	var rep_perd=document.getElementById("rep_perd").value;
	var i=-1;
//	alert(i);
	if(type=="SLS" || type=="INC")
		rep_perd=0;
	if(syear=="")
	{
		alert("Enter year");
	}
	else if(smonth=="" || smonth=="0")
	{
		alert("Select Month");
	}
	else
	{
	for(var j=0;j<SALARY_MONTH.length;j++)
	{
		if(parseInt(SALARY_YEAR[j])==parseInt(syear) && parseInt(SALARY_MONTH[j])==parseInt(smonth) && DA_ARR_TRANS_TYPE[j]==type && parseInt(REP_PERD_BREAKUP_SLNO[j])==parseInt(rep_perd))
		{
			i=j;
//			alert(i);
		}
		
	}
	if(i==-1)
		i=SALARY_MONTH.length;
	
	SALARY_YEAR[i]=syear;
	SALARY_MONTH[i]=smonth;
	REP_PERD_BREAKUP_SLNO[i]=rep_perd;
	DA_ARR_TRANS_TYPE[i]=type;
	cal_amt(i);
	}
}
function cal_amt(i)
{
//	alert(i);
	var syear=SALARY_YEAR[i];
	var smonth=SALARY_MONTH[i];
	var rep_prd= REP_PERD_BREAKUP_SLNO[i];
	var type=DA_ARR_TRANS_TYPE[i];
	SALARY_MONTH[i] = document.getElementById("arr_month").value;
	SALARY_YEAR[i] = document.getElementById("arr_year").value;
	DA_ARR_TRANS_TYPE[i] =   document.getElementById("type").value;
	BASIC_PAY_AMT[i] =  document.getElementById("basic").value;
	DA_ARR_DUE_AMT[i] =  document.getElementById("da_due").value;
	REMARKS[i]= document.getElementById("remarks").value;
	DA_ARR_DRAWN_AMT[i] =   document.getElementById("da_drawn").value;
	DA_ARR_DIFF_AMT[i] =  document.getElementById("diff_amt").value;
	
	if(DA_ARR_TRANS_TYPE[i]=="INC" || DA_ARR_TRANS_TYPE[i] == "SLS")
		REP_PERD_BREAKUP_SLNO[i]=0;
	else
	REP_PERD_BREAKUP_SLNO[i] =   document.getElementById("rep_perd").value;
//	alert(LastDayOfMonth(SALARY_YEAR[i], SALARY_MONTH[i]));
	NDAYS[i] =   LastDayOfMonth(SALARY_YEAR[i], SALARY_MONTH[i]);
	
//	alert(NDAYS[i]);
	NO_OF_DAYS_FULL_PAY[i] =  document.getElementById("atten_days").value;
	
	if(BASIC_PAY_AMT[i] !="" && NO_OF_DAYS_FULL_PAY[i]!="" && NO_OF_DAYS_FULL_PAY[i] !=0)
	{
		if(DA_ARR_TRANS_TYPE[i] == "SLS")
		{
			DA_ARR_DUE_AMT[i]=(parseInt(BASIC_PAY_AMT[i]) * parseInt(NO_OF_DAYS_FULL_PAY[i]) * DA_DUE_PERCENT)/(parseInt(NO_OF_DAYS_FULL_PAY[i]) * 100);
			DA_ARR_DRAWN_AMT[i]=(parseInt(BASIC_PAY_AMT[i]) * parseInt(NO_OF_DAYS_FULL_PAY[i]) * DA_DRAWN_PERCENT)/(parseInt(NO_OF_DAYS_FULL_PAY[i]) * 100);
			DA_ARR_DUE_AMT[i]=DA_ARR_DUE_AMT[i]/2;
			DA_ARR_DRAWN_AMT[i]=DA_ARR_DRAWN_AMT[i]/2;
		}
		else
		{
			DA_ARR_DUE_AMT[i]=(parseInt(BASIC_PAY_AMT[i]) * parseInt(NO_OF_DAYS_FULL_PAY[i]) * DA_DUE_PERCENT)/(parseInt(NDAYS[i]) * 100);
			DA_ARR_DRAWN_AMT[i]=(parseInt(BASIC_PAY_AMT[i]) * parseInt(NO_OF_DAYS_FULL_PAY[i]) * DA_DRAWN_PERCENT)/(parseInt(NDAYS[i]) * 100);
		}
	DA_ARR_DRAWN_AMT[i]=Math.round(DA_ARR_DRAWN_AMT[i]);
	DA_ARR_DIFF_AMT[i]=parseFloat(DA_ARR_DUE_AMT[i])-parseFloat(DA_ARR_DRAWN_AMT[i]);
	DA_ARR_DUE_AMT[i]=parseFloat(DA_ARR_DUE_AMT[i]).toFixed(2);
	DA_ARR_DIFF_AMT[i]=parseFloat(DA_ARR_DIFF_AMT[i]).toFixed(2)
	
	document.getElementById("da_due").value=parseFloat(DA_ARR_DUE_AMT[i]).toFixed(2);
	document.getElementById("diff_amt").value=DA_ARR_DIFF_AMT[i];
	document.getElementById("da_drawn").value=parseFloat(DA_ARR_DRAWN_AMT[i]).toFixed(2);
	sumallvalue();
	}
	
}

function sumallvalue()
{

	var tot_drawn=0;
	var netAmt=0;
	var tot_net=0;	

	for(var i=0;i<SALARY_YEAR.length;i++)
	{
		if(SALARY_MONTH[i]==SALARY_MONTH[i+1] && DA_ARR_TRANS_TYPE[i]==DA_ARR_TRANS_TYPE[i+1] )
		{
			netAmt=parseFloat(netAmt)+parseFloat(DA_ARR_DIFF_AMT[i]);
		}
		else
		{
			netAmt=parseFloat(netAmt)+parseFloat(DA_ARR_DIFF_AMT[i]);
			netAmt=Math.round(netAmt);
//			document.getElementById("net_amt").value=netAmt;
			tot_net=parseInt(tot_net)+parseInt(netAmt);
			netAmt=0;
		}
		tot_drawn=parseInt(tot_drawn)+parseInt(DA_ARR_DRAWN_AMT[i]);
	}
	
	document.getElementById("drawn_tot").value=tot_drawn;
	document.getElementById("net_tot").value=tot_net;
	var cps_amt=0;
//	--- for cps ----------------------------------
	
	if(document.getElementById("cps_no").value=="YES") 
		cps_amt=Math.round(tot_net*0.10) ;
	
		
	
	document.getElementById("cps_tot").value=cps_amt;	
	document.getElementById("fin_tot").value=tot_net-cps_amt;
	
}
function saveFunction()
{
	if(document.getElementById("process_id").value=="")
	{
		alert("DA Arrear Process ID Not found ");
	}
	else if(document.getElementById("txtEmployeeid").value=="")
	{
		alert("Enter Employee ID");
	}
	else if(SALARY_MONTH.length<=0)
	{
		alert("pay Details Not found for this Employee");
	}
	else
	{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var da_slno=document.getElementById("da_slno").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var process_id=document.getElementById("process_id").value;
	var eff_year=document.getElementById("eff_year").value;
	var eff_month=document.getElementById("eff_month").value;
	
	var url = "../../../../hrm_pay_DA_Arrear_bill_updation?command=modifyDetails&emp_id="
		+ emp_id + "&da_slno=" + da_slno+ "&cmbOffice_code=" + cmbOffice_code+ "&process_id=" + process_id+ "&eff_year=" + eff_year+ "&eff_month=" + eff_month;
	
	var surl="";
	for(var i=0;i<SALARY_MONTH.length;i++)
	{
		
		var syear=SALARY_YEAR[i];
		var smonth=SALARY_MONTH[i];
		var rep_prd= REP_PERD_BREAKUP_SLNO[i];
		var type=DA_ARR_TRANS_TYPE[i];
		
		var basic=BASIC_PAY_AMT[i];
		var due_amt=DA_ARR_DUE_AMT[i];
		var drawn_amt=DA_ARR_DRAWN_AMT[i];
		var diff_amt=DA_ARR_DIFF_AMT[i];
		var no_of_days=NO_OF_DAYS_FULL_PAY[i];
		var remark=REMARKS[i];
	
		surl=surl+"&syear="+syear+"&smonth="+smonth+"&rep_prd="+rep_prd+"&type="+type+"&basic="+basic;
		surl=surl+"&due_amt="+due_amt+"&drawn_amt="+drawn_amt+"&diff_amt="+diff_amt+"&no_of_days="+no_of_days+"&remark="+remark;
		
		
	}
	url=url+surl;
//	alert(url);
	var req = getTransport();	
	req.open("POST", url, true);
	req.onreadystatechange = function() {
		newresponse(req);
	}
	req.send(null);
	}
}

function loadData(i)
{
//	alert(SALARY_MONTH[i]);
	document.getElementById("arr_month").value=SALARY_MONTH[i];
	document.getElementById("arr_year").value=SALARY_YEAR[i];
	document.getElementById("type").value=DA_ARR_TRANS_TYPE[i];
	document.getElementById("basic").value=BASIC_PAY_AMT[i];
	document.getElementById("da_due").value=DA_ARR_DUE_AMT[i];
	document.getElementById("remarks").value=REMARKS[i];
	document.getElementById("da_drawn").value=DA_ARR_DRAWN_AMT[i];
	document.getElementById("diff_amt").value=DA_ARR_DIFF_AMT[i];
	document.getElementById("rep_perd").value=REP_PERD_BREAKUP_SLNO[i];
	NDAYS[i] =   LastDayOfMonth(SALARY_YEAR[i], SALARY_MONTH[i]);
	document.getElementById("atten_days").value=NO_OF_DAYS_FULL_PAY[i];
}
function loadGrid()
{
	var syear=document.getElementById("arr_year").value;
	var smonth=document.getElementById("arr_month").value;
	var type=document.getElementById("type").value;
	var rep_perd=document.getElementById("rep_perd").value;
	var i=-1;
	if(type=="SLS" || type=="INC")
		rep_perd=0;
//	alert(i);
	if(syear=="")
	{
		alert("Enter year");
	}
	else if(smonth=="" || smonth=="0")
	{
		alert("Select Month");
	}
	else
	{
	for(var j=0;j<SALARY_MONTH.length;j++)
	{
		if(parseInt(SALARY_YEAR[j])==parseInt(syear) && parseInt(SALARY_MONTH[j])==parseInt(smonth) && DA_ARR_TRANS_TYPE[j]==type && parseInt(REP_PERD_BREAKUP_SLNO[j])==parseInt(rep_perd))
		{
			i=j;
//			alert(i);
		}
		
	}
	if(i==-1)
		i=SALARY_MONTH.length;
	
//	alert(i);
	
	SALARY_MONTH[i] = document.getElementById("arr_month").value;
	SALARY_YEAR[i] = document.getElementById("arr_year").value;
	DA_ARR_TRANS_TYPE[i] =   document.getElementById("type").value;
	BASIC_PAY_AMT[i] =  document.getElementById("basic").value;
	DA_ARR_DUE_AMT[i] =  document.getElementById("da_due").value;
	REMARKS[i]= document.getElementById("remarks").value;
	DA_ARR_DRAWN_AMT[i] =   document.getElementById("da_drawn").value;
	DA_ARR_DIFF_AMT[i] =  document.getElementById("diff_amt").value;
	REP_PERD_BREAKUP_SLNO[i] =   document.getElementById("rep_perd").value;
	NDAYS[i] =   LastDayOfMonth(SALARY_YEAR[i], SALARY_MONTH[i]);
	NO_OF_DAYS_FULL_PAY[i] =  document.getElementById("atten_days").value;
	
	if(DA_ARR_TRANS_TYPE[i]=="SLS")
		NO_OF_DAYS_FULL_PAY[i]=15;
	
	
	document.getElementById("arr_month").selectedIndex=0;
	document.getElementById("net_amt").value="";
	document.getElementById("type").selectedIndex=0;
	document.getElementById("basic").value="";
	document.getElementById("da_due").value="";
	document.getElementById("remarks").value="";
	document.getElementById("da_drawn").value="";
	document.getElementById("diff_amt").value="";
	document.getElementById("rep_perd").value="1";
	document.getElementById("atten_days").value="";
	
	
	grid();
	}
	
}

function getDays()
{
	var syr=document.getElementById("arr_year").value;
	var smn=document.getElementById("arr_month").value;
	document.getElementById("atten_days").value=LastDayOfMonth(syr, smn);
}

function DeleteData(i)
{
//	alert("HAI");
	
	SALARY_MONTH.splice(i,1);  
	SALARY_YEAR.splice(i,1); 
	DA_ARR_TRANS_TYPE.splice(i,1);  
	BASIC_PAY_AMT.splice(i,1); 
	DA_ARR_DUE_AMT.splice(i,1);  

	DA_ARR_DRAWN_AMT.splice(i,1); 
	DA_ARR_DIFF_AMT.splice(i,1); 
	REP_PERD_BREAKUP_SLNO.splice(i,1); 
	NDAYS.splice(i,1);  
	NO_OF_DAYS_FULL_PAY.splice(i,1); 
	grid();
}