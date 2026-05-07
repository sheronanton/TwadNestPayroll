//========================================START PUBLIC VARIABLE DECLARATION ===================================

var employeeid=new Array();				var gradpaycode=new Array();				var basichalf=new Array();

var employeename=new Array();			var gradepayname=new Array();				var dahalf=new Array();

var employeedesign=new Array();			var basicfull=new Array();					var hrahalf=new Array();

var lastAvailDate=new Array();			var dafull=new Array();						var ccahalf=new Array();

var AppliedDate=new Array();			var hrafull=new Array();					var totperhalf=new Array();

var SLSDate=new Array();				var ccafull=new Array();					var nodayshalf=new Array();

var nodays=new Array();					var totperfull=new Array();					var totalhalf=new Array();

var paybandcode=new Array();			var nodaysfull=new Array();					var SLSAMT=new Array();

var paybandname=new Array();			var totalfull=new Array();					var hillfull=new Array();

var hillhalf=new Array();

var winemp;
//======================================= END PUBLIC VARIABLE DECLARATION =====================================
//====================================================START AJAX FUNCTION ===============================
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
//======================================================AJAX FUNCTION END ==============================
//==================================== Strart Nubers Only Function ===============================================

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
//==================================== End Nubers Only Function ===============================================
//========================================== LOAD ALL RESPONSE FROM SERVER ==============================
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
//				  alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="getemployee"){
		            	
	            	  loademployee(baseresponse);
	              }
	              else if(command == "GetBasic")
	              {
	            	  loadBasicDetails(baseresponse);
	              }
	              else if(command == "getDetails")
	              {
	            	  loadgetDetails(baseresponse);
	              }
	              else if(command == "addvalues")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            		if(flag=="success")
	            		{
	            			alert("Record Added Successfully");
	            			javascript:location.reload(true);
	            		}
	            		else
	            		{
	            			alert("Error while Insert");
	            		}
	              }
		}
	}
}
//========================================== End ALL SERVER RESPONSE  ==============================
//===============================START GET EMPLOYEE NAME AND LAST AVAILED DATE =========================
function getEmployee()
{
var val=validate_proceeding();
if(val==true)
{
	var empval=dup_emp();
	if(empval==true)
	{
		var emp_id=document.getElementById("emp_id").value;	
		var acc_off_id=document.getElementById("cmbOffice_code").value;
		var pay_group_id=document.getElementById("pay_bill_Group_id").value;
	
		var url="../../../../hrm_pay_emp_SLS_Updation?command=getemployee&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id;

		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		        processResponse(req);
		    };
		    req.send(null);
	}
}
			
}
function loademployee(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success")
	{
		var last_sur_date=baseresponse.getElementsByTagName("last_sur_date")[0].firstChild.nodeValue;
//		alert(last_sur_date);
		var details=baseresponse.getElementsByTagName("details")[0].firstChild.nodeValue;
		var empstatus=baseresponse.getElementsByTagName("empstatus")[0].firstChild.nodeValue;
		var IS_NEWLY_JOINED=baseresponse.getElementsByTagName("IS_NEWLY_JOINED")[0].firstChild.nodeValue;
		if(last_sur_date=="nodate" && IS_NEWLY_JOINED=="N")
		{
			alert("Please Update Employee LAST SURRENDER AVAILED DATE");
		}
		else if(details > 0)
		{
			var employee_name=baseresponse.getElementsByTagName("employee_name")[0].firstChild.nodeValue;
			var empid=document.getElementById("emp_id").value;
			alert(employee_name +" (" +empid+ " ) Already have Unfreezed record");
			clear_employee();
		}
		else
		{
			var employee_name=baseresponse.getElementsByTagName("employee_name")[0].firstChild.nodeValue;
			var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
			
			document.getElementById("emp_name").value=employee_name;
			document.getElementById("emp_designation").value=DESIGNATION;
//			apprise(last_sur_date);
			if(last_sur_date=="" || last_sur_date=="null" || last_sur_date=="nodate")
				last_sur_date=" ";
			document.getElementById("last_avail_date").value=last_sur_date;
			
		}
		
		if(empstatus==1)
		{
			apprise('This Employee Already Relieved from Your Office , Do you Want to Include this Employee for Supplement Process?', {'verify':true}, function(r)
				    {
				    if(r)
				        {
				    	
				        }
				    else
				        {
				    	clear_employee();
				        }
				    });
			
		}
		
	}
	else
	{
		alert("Employee Not belongs to your Paybill Group");
		clear_employee();
	}
	
}
//===============================END  EMPLOYEE NAME AND LAST AVAILED DATE =========================

//================================= function get EMPLOYEE PAY DETAILS ============================
function GetBasicPayDetails()
{
	
	var val=check_dateformat(document.getElementById("sur_sanc_date"));


	if(val==true)
	{
	var nodays=document.getElementById("no_of_days_sls").value;
	
	var slscod=document.getElementById("last_avail_date").value;
	var applieddate=document.getElementById("sur_sanc_date").value;
	
	 var applied = Date.parse(applieddate);

     var applieddt = new Date(applied); 
	
	 var slsco = Date.parse(slscod);

     var slscoddt = new Date(slsco); 

	if(document.getElementById("last_avail_date").value=="")
	{
		alert("Enter Last EL Surrender availed Date");
		document.getElementById("sur_sanc_date").value="";
		
	}

	else if(parseInt(nodays)>15)
	{
		alert("Surrender Sanction doesn't exceeds 15 Days");
		document.getElementById("no_of_days_sls").value=15;
		
	}
//	else if(slscoddt>=applieddt)
//	{
//		alert("Application Date should be greater than Last EL Surrender availed Date");
//		document.getElementById("sur_sanc_date").value="";
//	}
 
	else{
	
		ret =true;
		if(slscoddt<applieddt)
		 {
				var cod=new Array();
				var app = new Array();
				cod=slscod.split("/");
				app=applieddate.split("/");
				
				if(cod[1]=="08" || cod[1]=="8")
				   cod[1]="08";
				if(app[1]=="08" || app[1]=="8")
				   app[1]="08";
				if(cod[1]=="09" || cod[1]=="9")
				   cod[1]="09";
				if(app[1]=="09" || app[1]=="9")
				   app[1]="09";
				
				
				if(cod[0]=="08" || cod[0]=="8")
				   cod[0]="08";
				if(app[0]=="08" || app[0]=="8")
				   app[0]="08";
				if(cod[0]=="09" || cod[0]=="9")
				   cod[0]="09";
				if(app[0]=="09" || app[0]=="9")
				   app[0]="09";
				
				
				
				if(parseInt(cod[2])>=parseInt(app[2]))
				{
					alert("Aplication date should be 1 year or greater than Last EL Surrender availed Date");
					ret = false;
				}
				else if((parseInt(cod[2])+1)==parseInt(app[2]))
				{
					if(parseInt(cod[1])>parseInt(app[1]))
					{
						alert("Aplication date should be 1 year or greater than Last EL Surrender availed Date");
						ret = false;
						
					}
					else if(parseInt(cod[1])==parseInt(app[1]))
					{
						if(parseInt(cod[0])>parseInt(app[0]))
						{
							alert("Aplication date should be 1 year or greater than Last EL Surrender availed Date");
							ret = false;
							
						}
						else
							ret =true;
					}
					else 
						ret = true;
				}
				else 
					ret = true;
				
//			alert("Hello");
			}
		
		if(ret == true)
		{
		
	var emp_id=document.getElementById("emp_id").value;
	var count_days=document.getElementById("no_of_days_sls").value;
	var slscod=document.getElementById("last_avail_date").value;
	var applieddate=document.getElementById("sur_sanc_date").value;
	
//	alert(applieddate);
	var arr=new Array();
	
	arr=applieddate.split("/");
	
	var syear=arr[2];
	var testmonth=arr[1];
	if(testmonth=='08')
		testmonth='8';
	else if(testmonth=='09')
		testmonth='9';
	var smonth=parseInt(testmonth);
	
   
	var total_days=32 - new Date(syear, smonth-1, 32).getDate();
	var slscod =document.getElementById("sur_sanc_date").value;
	var slsdate=slscod.substring(0,6);
	var d = new Date();
	var year=d.getFullYear();
	  slsdate =slsdate+year;


	 url="../../../../hrm_pay_emp_SLS_Updation?command=getbasic&emp_id="+emp_id+"&count_days="+count_days+"&syear="+syear+"&smonth="+smonth+"&total_days="+total_days+"&slscod="+slsdate;

//	 alert(url);
		 var req=getTransport();
	  req.open("POST",url,true);        
	  req.onreadystatechange=function()
	       {
	          processResponse(req);
	        }   
	   req.send(null);
	}
		else
		{
			document.getElementById("sur_sanc_date").value="";
			clear_paydetails();
		}

	}
	}
}


function loadBasicDetails(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success")
	{

			var payband=baseresponse.getElementsByTagName("payband")[0].firstChild.nodeValue;
			var gradepay=baseresponse.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
			var basic=baseresponse.getElementsByTagName("basic")[0].firstChild.nodeValue;
			var hra=baseresponse.getElementsByTagName("hra")[0].firstChild.nodeValue;
			var da=baseresponse.getElementsByTagName("da")[0].firstChild.nodeValue;
			var cca=baseresponse.getElementsByTagName("cca")[0].firstChild.nodeValue;
			var totalamt=baseresponse.getElementsByTagName("totalamt")[0].firstChild.nodeValue;
			var perday=baseresponse.getElementsByTagName("perday")[0].firstChild.nodeValue;
			var slstot=baseresponse.getElementsByTagName("slstot")[0].firstChild.nodeValue;
			var cca=baseresponse.getElementsByTagName("cca")[0].firstChild.nodeValue;
			
			
			var halfbasic=baseresponse.getElementsByTagName("halfbasic")[0].firstChild.nodeValue;
			var halfda=baseresponse.getElementsByTagName("halfda")[0].firstChild.nodeValue;
			var halfhra=baseresponse.getElementsByTagName("halfhra")[0].firstChild.nodeValue;
			var halfcca=baseresponse.getElementsByTagName("halfcca")[0].firstChild.nodeValue;
			var halftotal=baseresponse.getElementsByTagName("halftotal")[0].firstChild.nodeValue;
			var halfperday=baseresponse.getElementsByTagName("halfperday")[0].firstChild.nodeValue;
			var count_days=baseresponse.getElementsByTagName("count_days")[0].firstChild.nodeValue;
			var total_days=baseresponse.getElementsByTagName("total_days")[0].firstChild.nodeValue;
			var bandcode=baseresponse.getElementsByTagName("bandcode")[0].firstChild.nodeValue;
			var gradecode=baseresponse.getElementsByTagName("gradecode")[0].firstChild.nodeValue;
			
			var hill=baseresponse.getElementsByTagName("hill")[0].firstChild.nodeValue;
			var halfhill=baseresponse.getElementsByTagName("halfhill")[0].firstChild.nodeValue;
			
			try
			{
			var pay_subgroup_id=document.getElementById("payband");
      	  	var child=pay_subgroup_id.childNodes;
      	  	pay_subgroup_id.removeChild(child[0]);
      	  	
      	  	var pay_subgroup_id=document.getElementById("gradpay");
    	  	var child=pay_subgroup_id.childNodes;
    	  	pay_subgroup_id.removeChild(child[0]);
			}
			catch(e)
			{
			}
      	  
      	  	var group=document.getElementById("payband");
      	  	var opt =document.createElement("option"); 
      	  	var text=document.createTextNode(payband);
      	  	opt.setAttribute("value",bandcode);
      	  	opt.appendChild(text);
      	  	group.appendChild(opt);
      	  	
      	  	var group=document.getElementById("gradpay");
    	  	var opt =document.createElement("option"); 
    	  	var text=document.createTextNode(gradepay);
    	  	opt.setAttribute("value",gradecode);
    	  	opt.appendChild(text);
    	  	group.appendChild(opt);
        
        
			document.getElementById("basic_full").value=basic;
			document.getElementById("da_full").value=da;
			document.getElementById("hra_full").value=hra;
			document.getElementById("cca_full").value=cca;
			document.getElementById("total_per_full").value=totalamt;
			document.getElementById("no_days_full").value=total_days;
			document.getElementById("total_full").value=totalamt;
			
			document.getElementById("basic_half").value=halfbasic;
			document.getElementById("da_half").value=halfda;
			document.getElementById("hra_half").value=halfhra;
			document.getElementById("cca_half").value=halfcca;
			document.getElementById("total_per_half").value=halftotal;			
			document.getElementById("no_days_half").value=count_days;
			document.getElementById("total_half").value=halftotal;
			
			document.getElementById("sanc_total").value=halftotal;
			document.getElementById("hill_full").value=hill;
			document.getElementById("hill_half").value=halfhill;
			
			
			
		
	}
	
}
//=================================================== End GET BASIC ===========================
//=========================================== ADD FUNCTION ====================================
function add(cmdval)
{
	var cnt=validate_proceeding();
	if(cnt==true)
	{
		var v=validate_surrender();
		if(v==true)
		{
	var j=0;
	if(cmdval==0)
	{
		j=employeeid.length;
	}
	else
	{
		for(var i=0;i<employeeid.length;i++)
		{
			if(employeeid[i]==document.getElementById("emp_id").value)
			{
				j=i;
			}
		}
	}
	
	
	
	employeeid[j]=document.getElementById("emp_id").value;

	employeename[j]=document.getElementById("emp_name").value;
	employeedesign[j]=document.getElementById("emp_designation").value;
	lastAvailDate[j]=document.getElementById("last_avail_date").value;
	AppliedDate[j]=document.getElementById("applied_date").value;
	SLSDate[j]=document.getElementById("sur_sanc_date").value;
	nodays[j]=document.getElementById("no_of_days_sls").value;
	paybandcode[j]=document.getElementById("payband").value;
	paybandname[j]=(document.getElementById('payband').options[document.getElementById('payband').selectedIndex].text);
	gradpaycode[j]=document.getElementById("gradpay").value;
	gradepayname[j]=(document.getElementById('gradpay').options[document.getElementById('gradpay').selectedIndex].text);
	
	basicfull[j]=document.getElementById("basic_full").value;
	dafull[j]=document.getElementById("da_full").value;
	hrafull[j]=document.getElementById("hra_full").value;
	ccafull[j]=document.getElementById("cca_full").value;
	totperfull[j]=document.getElementById("total_per_full").value;
	nodaysfull[j]=document.getElementById("no_days_full").value;
	totalfull[j]=document.getElementById("total_full").value;
	
	basichalf[j]=document.getElementById("basic_half").value;
	dahalf[j]=document.getElementById("da_half").value;
	hrahalf[j]=document.getElementById("hra_half").value;
	ccahalf[j]=document.getElementById("cca_half").value;
	totperhalf[j]=document.getElementById("total_per_half").value;			
	nodayshalf[j]=document.getElementById("no_days_half").value;
	totalhalf[j]=document.getElementById("total_half").value;	
	SLSAMT[j]=document.getElementById("sanc_total").value;
	
	hillfull[j]=document.getElementById("hill_full").value;
	hillhalf[j]=document.getElementById("hill_half").value;
	
	grid();
		}
}
}


//==================================================== GRID ===================================
function grid()
{
	
	
	
	
//	var employeeid=new Array();				var gradpaycode=new Array();				var basichalf=new Array();
//
//	var employeename=new Array();			var gradepayname=new Array();				var dahalf=new Array();
//
//	var employeedesign=new Array();			var basicfull=new Array();					var hrahalf=new Array();
//
//	var lastAvailDate=new Array();			var dafull=new Array();						var ccahalf=new Array();
//
//	var AppliedDate=new Array();			var hrafull=new Array();					var totperhalf=new Array();
//
//	var SLSDate=new Array();				var ccafull=new Array();					var nodayshalf=new Array();
//
//	var nodays=new Array();					var totperfull=new Array();					var totalhalf=new Array();
//
//	var paybandcode=new Array();			var nodaysfull=new Array();					var SLSAMT=new Array();
//
//	var paybandname=new Array();			var totalfull=new Array();	
	try
	{
	document.getElementById("grid").innerHTML="";
	}
	catch(e)
	{
		document.getElementById("grid").innerTEXT="";
	}
	
	var tbody =document.getElementById("grid");
	
	for(var i=0;i<employeeid.length;i++)
	{
		url="hrm_pay_emp_SLS_view.jsp";
		
//		alert(i);
		
		var tr=document.createElement("tr");
		
		var td=document.createElement("td");
		var text=document.createTextNode("EDIT");
		var a=document.createElement("a");
		a.setAttribute("href", "#");
		a.setAttribute("onclick", "loadValue("+i+")");
		a.appendChild(text);
		td.appendChild(a);
		tr.appendChild(td);
		
		var td=document.createElement("td");
		td.innerHTML=employeeid[i];
		tr.appendChild(td);
		
		var td=document.createElement("td");
		td.innerHTML=employeename[i];
		tr.appendChild(td);
		
		var td=document.createElement("td");
		td.innerHTML=employeedesign[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		td.innerHTML=SLSDate[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		td.innerHTML=nodays[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		td.innerHTML=SLSAMT[i];
		tr.appendChild(td);
		
		
		var td=document.createElement("td");
		var text=document.createTextNode("View Details");
		var a=document.createElement("a");
		a.setAttribute("href", "#");
		a.setAttribute("onclick", "viewDetails("+i+")");
		a.appendChild(text);
		td.appendChild(a);
		tr.appendChild(td);
		
		tbody.appendChild(tr);
	}
	
	document.getElementById("submit").disabled=false;
	document.getElementById("submit2").disabled=false;
	clear_employee();
	
}
//=======================================END GRID ====================================================

//============================================= EDIT VALUES =========================================
function loadValue(j)
{
	
	document.getElementById("emp_id").value=employeeid[j];

	document.getElementById("emp_name").value=employeename[j];
	document.getElementById("emp_designation").value=employeedesign[j];
	document.getElementById("last_avail_date").value=lastAvailDate[j];
	document.getElementById("applied_date").value=AppliedDate[j];
	document.getElementById("sur_sanc_date").value=SLSDate[j];
	document.getElementById("no_of_days_sls").value=nodays[j];
	document.getElementById("basic_full").value=basicfull[j];
	document.getElementById("da_full").value=dafull[j];
	document.getElementById("hra_full").value=hrafull[j];
	document.getElementById("cca_full").value=ccafull[j];
	document.getElementById("total_per_full").value=totperfull[j];
	document.getElementById("no_days_full").value=nodaysfull[j];
	document.getElementById("total_full").value=totalfull[j];
	document.getElementById("hill_full").value=hillfull[j];
	
	document.getElementById("basic_half").value=basichalf[j];
	document.getElementById("da_half").value=dahalf[j];
	document.getElementById("hra_half").value=hrahalf[j];
	document.getElementById("cca_half").value=ccahalf[j];
	document.getElementById("hill_half").value=hillhalf[j];
	document.getElementById("total_per_half").value=totperhalf[j];			
	document.getElementById("no_days_half").value=nodayshalf[j];
	document.getElementById("total_half").value=totalhalf[j];	
	document.getElementById("sanc_total").value=SLSAMT[j];
	
	try
	{
	var pay_subgroup_id=document.getElementById("payband");
	  	var child=pay_subgroup_id.childNodes;
	  	pay_subgroup_id.removeChild(child[0]);
	  	
	  	var pay_subgroup_id=document.getElementById("gradpay");
  	var child=pay_subgroup_id.childNodes;
  	pay_subgroup_id.removeChild(child[0]);
	}
	catch(e)
	{
	}
	  
	  	var group=document.getElementById("payband");
	  	var opt =document.createElement("option"); 
	  	var text=document.createTextNode(paybandname[j]);
	  	opt.setAttribute("value",paybandcode[j]);
	  	opt.appendChild(text);
	  	group.appendChild(opt);
	  	
	  	var group=document.getElementById("gradpay");
  	var opt =document.createElement("option"); 
  	var text=document.createTextNode(gradepayname[j]);
  	opt.setAttribute("value",gradpaycode[j]);
  	opt.appendChild(text);
  	group.appendChild(opt);
  	
  	document.getElementById("ADD").disabled=true;
  	document.getElementById("Update").disabled=false;
  	document.getElementById("Delete").disabled=false;
	
}
//========================================END EDIT VALUES ==========================================================
//========================================= View POP UP WINDOW ============================================
function viewDetails(i)
{
//	hrm_pay_emp_sls_popup_view.jsp
//	
	if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
	var url="";
var	url="../../../../org/hrms/payroll/jsp/hrm_pay_emp_SLS_view.jsp?emp_id="+employeeid[i];
	url=url+"&employeename="+employeename[i]+"&employeedesign="+employeedesign[i]+"&lastAvailDate="+lastAvailDate[i];
	url=url+"&AppliedDate="+AppliedDate[i]+"&SLSDate="+SLSDate[i]+"&nodays="+nodays[i]+"&basicfull="+basicfull[i]+"&dafull="+dafull[i];
	url=url+"&hrafull="+hrafull[i]+"&ccafull="+ccafull[i]+"&totperfull="+totperfull[i]+"&nodaysfull="+nodaysfull[i]+"&totalfull="+totalfull[i];
	url=url+"&basichalf="+basichalf[i]+"&dahalf="+dahalf[i]+"&hrahalf="+hrahalf[i]+"&ccahalf="+ccahalf[i]+"&totperhalf="+totperhalf[i];
	url=url+"&nodayshalf="+nodayshalf[i]+"&totalhalf="+totalhalf[i]+"&SLSAMT="+SLSAMT[i]+"&paybandname="+paybandname[i]+"&gradepayname="+gradepayname[i]+"&value="+i;
	url=url+"&hillfull="+hillfull[i]+"&hillhalf="+hillhalf[i];

   
    winemp= window.open(url,"mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
    winemp.moveTo(500,500);  
    winemp.focus();
	
}
//====================================== Del Values ================================================================
function delvalues()
{
	var val=0;
	for(var i=0;i<employeeid.length;i++)
	{
		if(employeeid[i]==document.getElementById("emp_id").value)
		{
			val=i;
		}
	}
	
	
	employeeid.splice(val,1); 
	employeename.splice(val,1); 
	employeedesign.splice(val,1); 
	lastAvailDate.splice(val,1); 
	AppliedDate.splice(val,1); 
	SLSDate.splice(val,1); 
	nodays.splice(val,1); 
	basicfull.splice(val,1); 
	dafull.splice(val,1); 
	hrafull.splice(val,1); 
	ccafull.splice(val,1); 
	totperfull.splice(val,1); 
	nodaysfull.splice(val,1); 
	totalfull.splice(val,1); 
	basichalf.splice(val,1); 
	dahalf.splice(val,1); 
	hrahalf.splice(val,1); 
	ccahalf.splice(val,1); 
	totperhalf.splice(val,1); 
	nodayshalf.splice(val,1); 
	totalhalf.splice(val,1); 
	SLSAMT.splice(val,1); 
	
	paybandcode.splice(val,1); 
	paybandname.splice(val,1); 
	gradpaycode.splice(val,1); 
	gradepayname.splice(val,1); 
	hillfull.splice(val,1); 
	hillhalf.splice(val,1); 
	
	grid();
	
}


//================================== Clear function ====================================
function clear_proceeding()
{
	
	document.getElementById("sls_proc_no").value="" ;
	document.getElementById("sls_proc_date").value="" ;
	document.getElementById("proc_officer_pre").value="" ;
	document.getElementById("proc_officer_name").value="" ;
	document.getElementById("proc_officer_suf").value="" ;
	document.getElementById("proc_officer_desig").value="";
	document.getElementById("place").value=""; 
	document.getElementById("subject").value="" ;
	
	document.getElementById("reference").value="" ;
	document.getElementById("copy_to").value="";
	document.getElementById("drawing_officer").value="" ;
	document.getElementById("treasury_office").value="" ;
	document.getElementById("fwd_auth_name").value="" ;
	document.getElementById("fwd_auth_desig").value="";
	document.getElementById("remarks").value="";
	clear_employee();
	document.getElementById("grid").innerHTML="";
	var val=0
	var i=0;;
//	var len=employeeid.length;
	while(i<employeeid.length)
	{
		val=i;
//		alert(val);
		employeeid.splice(val,1); 
		employeename.splice(val,1); 
		employeedesign.splice(val,1); 
		lastAvailDate.splice(val,1); 
		AppliedDate.splice(val,1); 
		SLSDate.splice(val,1); 
		nodays.splice(val,1); 
		basicfull.splice(val,1); 
		dafull.splice(val,1); 
		hrafull.splice(val,1); 
		ccafull.splice(val,1); 
		totperfull.splice(val,1); 
		nodaysfull.splice(val,1); 
		totalfull.splice(val,1); 
		basichalf.splice(val,1); 
		dahalf.splice(val,1); 
		hrahalf.splice(val,1); 
		ccahalf.splice(val,1); 
		totperhalf.splice(val,1); 
		nodayshalf.splice(val,1); 
		totalhalf.splice(val,1); 
		SLSAMT.splice(val,1); 
		
		paybandcode.splice(val,1); 
		paybandname.splice(val,1); 
		gradpaycode.splice(val,1); 
		gradepayname.splice(val,1); 
		hillfull.splice(val,1); 
		hillhalf.splice(val,1); 
	}
//	alert("Length :"+employeeid.length);
//	employeeid=new Array();
	
	
	
}
function clear_employee()
{
	document.getElementById("emp_id").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("emp_designation").value="";
	document.getElementById("last_avail_date").value="";
	document.getElementById("applied_date").value="";
	clear_paydetails();
}
function clear_paydetails()
{
	document.getElementById("sur_sanc_date").value="";
//	document.getElementById("no_of_days_sls").value="";
	document.getElementById("payband").value="";
	
	
	document.getElementById("basic_full").value="";
	document.getElementById("da_full").value="";
	document.getElementById("hra_full").value="";
	document.getElementById("cca_full").value="";
	document.getElementById("total_per_full").value="";
	document.getElementById("no_days_full").value="";
	document.getElementById("total_full").value="";
	document.getElementById("hill_full").value="";
	
	document.getElementById("basic_half").value="";
	document.getElementById("da_half").value="";
	document.getElementById("hra_half").value="";
	document.getElementById("cca_half").value="";
	document.getElementById("total_per_half").value="";			
	document.getElementById("no_days_half").value="";
	document.getElementById("total_half").value="";	
	document.getElementById("hill_half").value="";
	document.getElementById("sanc_total").value="";
	
	try
	{
	var pay_subgroup_id=document.getElementById("payband");
	  	var child=pay_subgroup_id.childNodes;
	  	pay_subgroup_id.removeChild(child[0]);
	  	
	  	var pay_subgroup_id=document.getElementById("gradpay");
  	var child=pay_subgroup_id.childNodes;
  	pay_subgroup_id.removeChild(child[0]);
	}
	catch(e)
	{
	}
	
	document.getElementById("ADD").disabled=false;
  	document.getElementById("Update").disabled=true;
  	document.getElementById("Delete").disabled=true;
}
//===============================END CLEAR FUNCTION ==================================================

//================================ INSERT FUNCTION =====================================================

function callserver(cmd)
{

	var cnt=validate_proceeding();
	if(cnt==true)
	{
	
	if(employeeid.length>0)
	{
		var SLNO=0;
		if(cmd=="validate" || cmd=="update")
		{
			if(document.getElementById("sls_id").selectedIndex==0)
			{
				alert("Select SLS Sanction Order Id ")
			}
			else
			{
			SLNO=document.getElementById("sls_id").value;
			}
		}
		else
		{
			SLNO=0;
		}
	var acc_unit_id=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_bill_Group_id=document.getElementById("pay_bill_Group_id").value;
	var sls_id=document.getElementById("sls_id").value;
	var sls_proc_no=document.getElementById("sls_proc_no").value;
	
	var sls_proc_date=document.getElementById("sls_proc_date").value;
	var proc_officer_name=document.getElementById("proc_officer_name").value;
	var proc_officer_desig=document.getElementById("proc_officer_desig").value;
	var place=document.getElementById("place").value;
	var subject=document.getElementById("subject").value;
	
	var reference=document.getElementById("reference").value;
	var copy_to=document.getElementById("copy_to").value;
	var drawing_officer=document.getElementById("drawing_officer").value;
	var treasury_office=document.getElementById("treasury_office").value;
	var fwd_auth_name=document.getElementById("fwd_auth_name").value;
	
	var proc_officer_pre=document.getElementById("proc_officer_pre").value;
	var proc_officer_suf=document.getElementById("proc_officer_suf").value;
	
	var fwd_auth_desig=document.getElementById("fwd_auth_desig").value;
	var remarks=document.getElementById("remarks").value;
	
	
	var murl="";
	
	if (cmd=="validate")
		flowid="FR";
	else
		flowid="CR";
	
	murl=murl+"&acc_unit_id="+acc_unit_id+"&acc_off_id="+acc_off_id+"&pay_bill_Group_id="+pay_bill_Group_id;
	murl=murl+"&sls_id="+sls_id+"&sls_proc_no="+sls_proc_no+"&sls_proc_date="+sls_proc_date;
	murl=murl+"&proc_officer_name="+proc_officer_name+"&proc_officer_desig="+proc_officer_desig+"&place="+place;
	murl=murl+"&subject="+subject+"&reference="+reference+"&copy_to="+copy_to;
	murl=murl+"&drawing_officer="+drawing_officer+"&treasury_office="+treasury_office+"&fwd_auth_name="+fwd_auth_name;
	murl=murl+"&fwd_auth_desig="+fwd_auth_desig+"&remarks="+remarks+"&proc_officer_pre="+proc_officer_pre+"&proc_officer_suf="+proc_officer_suf+"&flowid="+flowid+"&SLNO="+SLNO;
	
	var surl="";
	for(var i=0;i<employeeid.length;i++){
		
		surl=surl+"&employee_id="+employeeid[i];
		surl=surl+"&lastAvailDate="+lastAvailDate[i]+"&AppliedDate="+AppliedDate[i]+"&SLSDate="+SLSDate[i];
		surl=surl+"&nodays="+nodays[i]+"&paybandcode="+paybandcode[i]+"&gradpaycode="+gradpaycode[i];
		surl=surl+"&basicfull="+basicfull[i]+"&dafull="+dafull[i]+"&hrafull="+hrafull[i];
		surl=surl+"&ccafull="+ccafull[i]+"&totperfull="+totperfull[i]+"&nodaysfull="+nodaysfull[i];
		surl=surl+"&totalfull="+totalfull[i]+"&basichalf="+basichalf[i]+"&dahalf="+dahalf[i];
		surl=surl+"&hrahalf="+hrahalf[i]+"&ccahalf="+ccahalf[i]+"&totperhalf="+totperhalf[i];
		surl=surl+"&nodayshalf="+nodayshalf[i]+"&totalhalf="+totalhalf[i]+"&SLSAMT="+SLSAMT[i]+"&hillfull="+hillfull[i]+"&hillhalf="+hillhalf[i];
	}
	
	
	
	

	 url="../../../../hrm_pay_emp_SLS_Updation?command=addvalues";
	 url=url+murl+surl;

//alert(url);
	  var req=getTransport();
	  req.open("POST",url,true);        
	  req.onreadystatechange=function()
	       {
	          processResponse(req);
	        }  ;
	   req.send(null);
	}
	else
	{
		alert("Please Enter Employee Surrender Details");
	}
	}
	
}
//=============================== pop for get employee ==========================================================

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
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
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
};

function doParentEmp(emp,name,designation)
{

    document.getElementById("emp_id").value=emp;

    
    getEmployee();
    closeWin();

}
//================================================= end pop up =======================
//===================================================== PUT VALUES ===========================================
function putValue(val)
{

	
	 loadValue(val);
	 closeWin();
}
//================================================function Validation ===========================================

function validate_proceeding()
{
	var ret=true;
	if(document.getElementById("sls_proc_no").value=="" || document.getElementById("sls_proc_no").length==0)
	{
		ret=false;
		alert("Enter Sanction Proceeding No ");		
		document.getElementById("sls_proc_no").focus();
	}
	else if(document.getElementById("sls_proc_date").value=="" || document.getElementById("sls_proc_date").length==0)
	{
		ret=false;
		alert("Enter Sanction Proceeding Date ");		
		document.getElementById("sls_proc_date").focus();
	}
	
	else if(document.getElementById("proc_officer_name").value=="" || document.getElementById("proc_officer_name").length==0)
	{
		ret=false;
		alert("Enter Proceeding Officer Name ");		
		document.getElementById("proc_officer_name").focus();
	}
	
	else if(document.getElementById("proc_officer_desig").value=="" || document.getElementById("proc_officer_desig").length==0)
	{
		ret=false;
		alert("Enter Proceeding Officer Designation ");		
		document.getElementById("proc_officer_desig").focus();
	}
	else if(document.getElementById("place").value=="" || document.getElementById("place").length==0)
	{
		ret=false;
		alert("Enter Place ");		
		document.getElementById("place").focus();
	}
	else if(document.getElementById("subject").value=="" || document.getElementById("subject").length==0)
	{
		ret=false;
		alert("Enter Subject ");		
		document.getElementById("subject").focus();
	}
	else if(document.getElementById("reference").value=="" || document.getElementById("reference").length==0)
	{
		ret=false;
		alert("Enter Reference ");		
		document.getElementById("reference").focus();
	}
	else if(document.getElementById("copy_to").value=="" || document.getElementById("copy_to").length==0)
	{
		ret=false;
		alert("Enter Copy TO  ");		
		document.getElementById("copy_to").focus();
	}
	else if(document.getElementById("drawing_officer").value=="" || document.getElementById("drawing_officer").length==0)
	{
		ret=false;
		alert("Enter Drawing Officer Details");		
		document.getElementById("drawing_officer").focus();
	}
	else if(document.getElementById("treasury_office").value=="" || document.getElementById("treasury_office").length==0)
	{
		ret=false;
		alert("Enter Treasury Office ");		
		document.getElementById("treasury_office").focus();
	}
	else if(document.getElementById("fwd_auth_name").value=="" || document.getElementById("fwd_auth_name").length==0)
	{
		ret=false;
		alert("Enter Forward by Authority Name  ");		
		document.getElementById("fwd_auth_name").focus();
	}
	else if(document.getElementById("fwd_auth_desig").value=="" || document.getElementById("fwd_auth_desig").length==0)
	{
		ret=false;
		alert("Enter Forward by Authority Designation ");		
		document.getElementById("fwd_auth_desig").focus();
	}
	else 
	{
		ret=true;
		
	}
	return ret;
}

//====================================== End Proceeding Validation ===============================================
//====================================== Employee Surrender Details Validation ===============================================
function validate_surrender()
{
	var ret=true;
	if(document.getElementById("emp_id").value=="" || document.getElementById("emp_id").length==0)
	{
		ret=false;
		alert("Enter Employee Id ");		
		document.getElementById("emp_id").focus();
	}
	else if(document.getElementById("last_avail_date").value=="" || document.getElementById("last_avail_date").length==0)
	{
		ret=false;
		alert("Employee doesn't have Last EL Surrender availed Date ");		
		document.getElementById("last_avail_date").focus();
	}
	else if(document.getElementById("applied_date").value=="" || document.getElementById("applied_date").length==0)
	{
		ret=false;
		alert("Enter Applied Date ");		
		document.getElementById("applied_date").focus();
	}
	else if(document.getElementById("sur_sanc_date").value=="" || document.getElementById("sur_sanc_date").length==0)
	{
		ret=false;
		alert("Enter Surrender Sanction Date ");		
		document.getElementById("sur_sanc_date").focus();
	}
	else if(document.getElementById("no_of_days_sls").value=="" || document.getElementById("no_of_days_sls").length==0)
	{
		ret=false;
		alert("Enter No.of Days Encashment ");		
		document.getElementById("no_of_days_sls").focus();
	}
	
	else 
	{
		ret=true;
		
	}
	return ret;
}
//============================================ END VALIDATION =================================
//=============================================== FUNCTION GET DETAILS ==============================================
function getDetails()
{
	clear_proceeding();
	var sls_id=document.getElementById("sls_id").value;	
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	

	var url="../../../../hrm_pay_emp_SLS_Updation?command=getDetails&acc_off_id="+acc_off_id+"&sls_id="+sls_id;

	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);

	
}
function loadgetDetails(baseresponse)
{
	
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success")
	{

			var SAN_PROCEEDINGS_NO=baseresponse.getElementsByTagName("SAN_PROCEEDINGS_NO")[0].firstChild.nodeValue;
			var SAN_PROCEEDINGS_DATE=baseresponse.getElementsByTagName("SAN_PROCEEDINGS_DATE")[0].firstChild.nodeValue;
			var PRESIDING_OFFICER_PRE=baseresponse.getElementsByTagName("PRESIDING_OFFICER_PRE")[0].firstChild.nodeValue;
			var PRESIDING_OFFICER_NAME=baseresponse.getElementsByTagName("PRESIDING_OFFICER_NAME")[0].firstChild.nodeValue;
			var PRESIDING_OFFICER_SUF=baseresponse.getElementsByTagName("PRESIDING_OFFICER_SUF")[0].firstChild.nodeValue;
			var PRESIDING_OFFICER_DESIG=baseresponse.getElementsByTagName("PRESIDING_OFFICER_DESIG")[0].firstChild.nodeValue;
			var PRESIDING_OFFICER_PLACE=baseresponse.getElementsByTagName("PRESIDING_OFFICER_PLACE")[0].firstChild.nodeValue;
			var PROCEEDINGS_SUBJECT=baseresponse.getElementsByTagName("PROCEEDINGS_SUBJECT")[0].firstChild.nodeValue;
			var PROCEEDINGS_REF=baseresponse.getElementsByTagName("PROCEEDINGS_REF")[0].firstChild.nodeValue;
			var COPY_TO=baseresponse.getElementsByTagName("COPY_TO")[0].firstChild.nodeValue;			
			var DRAWING_OFFICER=baseresponse.getElementsByTagName("DRAWING_OFFICER")[0].firstChild.nodeValue;
			var TREASURY_DETAILS=baseresponse.getElementsByTagName("TREASURY_DETAILS")[0].firstChild.nodeValue;
			var FWD_AUTH_DESIGNATION=baseresponse.getElementsByTagName("FWD_AUTH_DESIGNATION")[0].firstChild.nodeValue;
			var FWD_AUTH_OFFICER_NAME=baseresponse.getElementsByTagName("FWD_AUTH_OFFICER_NAME")[0].firstChild.nodeValue;
			var REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
			
			document.getElementById("sls_proc_no").value=SAN_PROCEEDINGS_NO ;
			document.getElementById("sls_proc_date").value=SAN_PROCEEDINGS_DATE ;
			if(PRESIDING_OFFICER_PRE=="null")
				PRESIDING_OFFICER_PRE="";
			if(PRESIDING_OFFICER_SUF=="null")
				PRESIDING_OFFICER_SUF="";
			if(REMARKS=="null")
				REMARKS="";
			document.getElementById("proc_officer_pre").value=PRESIDING_OFFICER_PRE ;
			document.getElementById("proc_officer_name").value=PRESIDING_OFFICER_NAME ;
			document.getElementById("proc_officer_suf").value=PRESIDING_OFFICER_SUF ;
			document.getElementById("proc_officer_desig").value=PRESIDING_OFFICER_DESIG;
			document.getElementById("place").value=PRESIDING_OFFICER_PLACE; 
			document.getElementById("subject").value=PROCEEDINGS_SUBJECT ;
			
			document.getElementById("reference").value=PROCEEDINGS_REF ;
			document.getElementById("copy_to").value=COPY_TO;
			document.getElementById("drawing_officer").value=DRAWING_OFFICER ;
			document.getElementById("treasury_office").value=TREASURY_DETAILS ;
			document.getElementById("fwd_auth_name").value=FWD_AUTH_DESIGNATION ;
			document.getElementById("fwd_auth_desig").value=FWD_AUTH_OFFICER_NAME;
			document.getElementById("remarks").value=REMARKS;
			
			var COUNT=baseresponse.getElementsByTagName("COUNT");
			
			for(var i=0;i<COUNT.length;i++)
			{
			document.getElementById("emp_id").value=baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;

			document.getElementById("emp_name").value=baseresponse.getElementsByTagName("EMPNAME")[i].firstChild.nodeValue;
			document.getElementById("emp_designation").value=baseresponse.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;
			document.getElementById("last_avail_date").value=baseresponse.getElementsByTagName("LAST_SURRENDER_DATE")[i].firstChild.nodeValue;
			document.getElementById("applied_date").value=baseresponse.getElementsByTagName("APPLIED_DATE")[i].firstChild.nodeValue;
			document.getElementById("sur_sanc_date").value=baseresponse.getElementsByTagName("SURRENDER_DATE")[i].firstChild.nodeValue;
			document.getElementById("no_of_days_sls").value=baseresponse.getElementsByTagName("NO_OF_DAYS_ENCASHED")[i].firstChild.nodeValue;
			document.getElementById("basic_full").value=baseresponse.getElementsByTagName("BASICFULL")[i].firstChild.nodeValue;
			document.getElementById("da_full").value=baseresponse.getElementsByTagName("DAFULL")[i].firstChild.nodeValue;
			document.getElementById("hra_full").value=baseresponse.getElementsByTagName("HRAFULL")[i].firstChild.nodeValue;
			document.getElementById("cca_full").value=baseresponse.getElementsByTagName("CCAFULL")[i].firstChild.nodeValue;
			document.getElementById("total_per_full").value=baseresponse.getElementsByTagName("TOTFULL")[i].firstChild.nodeValue;
			document.getElementById("no_days_full").value=baseresponse.getElementsByTagName("DAYSINMONTH")[i].firstChild.nodeValue;
			document.getElementById("total_full").value=baseresponse.getElementsByTagName("TOTFULL")[i].firstChild.nodeValue;
			
			document.getElementById("basic_half").value=baseresponse.getElementsByTagName("BASICHALF")[i].firstChild.nodeValue;
			document.getElementById("da_half").value=baseresponse.getElementsByTagName("DAHALF")[i].firstChild.nodeValue;
			document.getElementById("hra_half").value=baseresponse.getElementsByTagName("HRAHALF")[i].firstChild.nodeValue;
			document.getElementById("cca_half").value=baseresponse.getElementsByTagName("CCAHALF")[i].firstChild.nodeValue;
			document.getElementById("total_per_half").value=baseresponse.getElementsByTagName("TOTHALF")[i].firstChild.nodeValue;			
			document.getElementById("no_days_half").value=baseresponse.getElementsByTagName("NO_OF_DAYS_ENCASHED")[i].firstChild.nodeValue;
			document.getElementById("total_half").value=baseresponse.getElementsByTagName("TOTHALF")[i].firstChild.nodeValue;	
			document.getElementById("sanc_total").value=baseresponse.getElementsByTagName("TOTHALF")[i].firstChild.nodeValue;
			
			document.getElementById("hill_full").value=baseresponse.getElementsByTagName("HILLFULL")[i].firstChild.nodeValue;
			
			document.getElementById("hill_half").value=baseresponse.getElementsByTagName("HILLHALF")[i].firstChild.nodeValue;
			
			try
			{
			var pay_subgroup_id=document.getElementById("payband");
			  	var child=pay_subgroup_id.childNodes;
			  	pay_subgroup_id.removeChild(child[0]);
			  	
			  	var pay_subgroup_id=document.getElementById("gradpay");
		  	var child=pay_subgroup_id.childNodes;
		  	pay_subgroup_id.removeChild(child[0]);
			}
			catch(e)
			{
			}
			  
			  	var group=document.getElementById("payband");
			  	var opt =document.createElement("option"); 
			  	var text=document.createTextNode(baseresponse.getElementsByTagName("PAYBANDNAME")[i].firstChild.nodeValue);
			  	opt.setAttribute("value",baseresponse.getElementsByTagName("PAYBAND")[i].firstChild.nodeValue);
			  	opt.appendChild(text);
			  	group.appendChild(opt);
			  	
			  	var group=document.getElementById("gradpay");
		  	var opt =document.createElement("option"); 
		  	var text=document.createTextNode(baseresponse.getElementsByTagName("GRADEPAY")[i].firstChild.nodeValue);
		  	opt.setAttribute("value",baseresponse.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue);
		  	opt.appendChild(text);
		  	group.appendChild(opt);
		  	add('0');
			}
			
	}
}


//================================ SUM VALUES ===========================================
function sumallvalues()
{

	var basic=document.getElementById("basic_full").value;
		
	var da=document.getElementById("da_full").value;
	var hra=document.getElementById("hra_full").value;
	var cca=document.getElementById("cca_full").value;
	var hill=document.getElementById("hill_full").value;
	if(basic !="" && da !="" && hra !="" && cca !="" && hill !="")
	{
	var totalamt = parseInt(basic)+parseInt(da)+parseInt(hra)+parseInt(cca)+parseInt(hill);
		document.getElementById("total_per_full").value=totalamt;
		//document.getElementById("perdaytotal").value=perday;
		var halfbasic =parseInt(parseInt(basic)/2);
		var halfda =parseInt(parseInt(da)/2);
		var halfhra =parseInt(parseInt(hra)/2);
		var halfcca =parseInt(parseInt(cca)/2);
		var halfhill =parseInt(parseInt(hill)/2);
		
		var halftotal=parseInt(halfbasic)+parseInt(halfda)+parseInt(halfhra)+parseInt(halfcca)+parseInt(halfhill);
		document.getElementById("basic_half").value=halfbasic;
		document.getElementById("da_half").value=halfda;
		document.getElementById("hra_half").value=halfhra;
		document.getElementById("cca_half").value=halfcca;
		document.getElementById("hill_half").value=halfhill;
		document.getElementById("total_per_half").value=halftotal;
		//document.getElementById("halfperday").value=halfperday;	
		document.getElementById("total_full").value=totalamt;
		document.getElementById("total_half").value=halftotal;
		document.getElementById("sanc_total").value=halftotal;
	}
}
//=============================== Duplicate Check for Employee ================================

function dup_emp()
{
	var ret=true;
	var emp_id=document.getElementById("emp_id").value;
	for(var i=0;i<employeeid.length;i++)
	{
		if(employeeid[i]==emp_id)
		{
			alert(emp_id +" , Already Have Record, Please check in grid");
			document.getElementById("emp_id").value="";
			ret=false;
		}
	}
	return ret;
	

}

//===============================Clear Function ==============================================

function callSer(cmd_val)
{

document.getElementById("cmd").value=cmd_val;
return true;
//document.sls_details_updation.submit();
}