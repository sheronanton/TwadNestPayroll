
var xmlHttp1=null,xmlHttpobj=null,xmlHttpreq=null,xmlHttp=null;
var sel_len=0;
var counter=0;
var field=new Array();
var winemp=null;
var grad_pay="0";
var pid=0;
var checkState="Before";
var seq=0;
var p_fix_max=0;
var Previous_basic_pay=0;

var LEVEL_IN_PAY_MATRIX="";
var paylevelidstatus=null;
var levelpayarr="";
var paylevelid=null;

var p_fixId_chk=new Array();
var p_fixId=new Array();
var e_FromDate=new Array();
var p_poseArr=new Array();
var p_refDate=new Array();
var p_refNo=new Array();
var paylvlArr=new Array();
var paybasic=new Array();
var paylevslno=new Array();
var paylvlmatrix=new Array();
var spyflag=new Array();
var splpayArr=new Array();
function setcounter(cot)
{
	counter=cot;
}
function calins(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
        //alert(unicode);
        //if(unicode !=8) 
        
        if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
        {
            if(t.value.length==2 || t.value.length==5)
                t.value=t.value + '/';
             if (unicode<48||unicode>57 ) 
                return false ;
        }
       

}



function change() {

	 
	  document.getElementById("payele3").style.display='none';

	  document.getElementById("payele4").style.display='none';
	
	var Dval=document.hrm_mst_emp_Pay_Details.comm.length;
	for (index=0;index < Dval;index++) {
		if (document.hrm_mst_emp_Pay_Details.comm[index].checked) {
			if(document.hrm_mst_emp_Pay_Details.comm[index].value=="After")
			{
	
				document.getElementById("payband").disabled = false;
				document.getElementById("gpay").disabled = false;
				checkState="After";
			}
			else
			{
			document.getElementById("payband").disabled = true;
			document.getElementById("gpay").disabled = true;
			document.getElementById('payband').value="0";
			clear_drop('gpay');
			document.getElementById('gpay').value="0";
			checkState="Before";
			}
			break;
		}
	}
	
	

	
}
function change1() {

	 
	  document.getElementById("payele3").style.display='';

	  document.getElementById("payele4").style.display='';
	
	var Dval=document.hrm_mst_emp_Pay_Details.comm.length;
	for (index=0;index < Dval;index++) {
		if (document.hrm_mst_emp_Pay_Details.comm[index].checked) {
			if(document.hrm_mst_emp_Pay_Details.comm[index].value=="After")
			{
	
				document.getElementById("payband").disabled = false;
				document.getElementById("gpay").disabled = false;
				checkState="After";
			}
			else
			{
			document.getElementById("payband").disabled = true;
			document.getElementById("gpay").disabled = true;
			document.getElementById('payband').value="0";
			clear_drop('gpay');
			document.getElementById('gpay').value="0";
			checkState="Before";
			}
			break;
		}
	}


	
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
     //   alert('test');    
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250,250); 
    winemp.focus();
   
}
function Report(){

    var yer=document.getElementById('output').value;
	document.hrm_mst_emp_Pay_Details.action="../../../../Hrm_mst_Pay_Details?output="+yer;
    document.hrm_mst_emp_Pay_Details.method="POST";
    document.hrm_mst_emp_Pay_Details.submit();

}

function doParentEmp(emp,name,designation)
{
 
    document.getElementById("eid").value=emp;
    document.getElementById("ename").value=name;
    document.getElementById("edesg").value=designation;
//    clear_all();
    met_new();
   // alert("parent"+grad_pay);
    
   
}
var empn=0;
function met()
{
    xmlhttp = GetXmlHttpObject();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("eid").value;
    var offid=document.getElementById("offid").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
 
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                	   document.getElementById('eid').value="";
                       document.getElementById('ename').value="";
                       document.getElementById('edesg').value="";
                       
                   
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    //alert("success");
                    if(document.getElementById("offid").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
	                    document.getElementById("ename").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
	                    document.getElementById("edesg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
	                  //  var desi=responsee.getElementsByTagName("Desig")[0].firstChild.nodeValue;
	                   // alert("------"+desi);
                    }
                    else
                    {
                        alert("Employee ID not belongs to this Office.");
                        document.getElementById('eid').value="";
                        document.getElementById('ename').value="";
                        document.getElementById('edesg').value="";
                        
                    }
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
    clear_all();
    emp_checker();
   
}

function metold()
{
	document.getElementById("payfix_id").options[0].selected='---Select Pay Fixation ID---';
	document.getElementById("payfix_id").length=1;
    xmlhttp = GetXmlHttpObject();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("eid").value;
    var offid=document.getElementById("offid").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
 
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                	   document.getElementById('eid').value="";
                       document.getElementById('ename').value="";
                       document.getElementById('edesg').value="";
                       
                   
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    //alert("success");
                    if(document.getElementById("offid").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("ename").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    document.getElementById("edesg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                    }
                    else
                    {
                        alert("Employee ID not belongs to this Office.");
                        document.getElementById('eid').value="";
                        document.getElementById('ename').value="";
                        document.getElementById('edesg').value="";
                        
                    }
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
    clear_all();
    getPayId();
   
}

function GetXmlHttpObject()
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


function load(serv)
{
	
var par="";
var url="";

if(serv=="grade")
{
	xmlHttpobj=GetXmlHttpObject();
 par= document.getElementById("payband").value;
 url="../../../../Hrm_mst_Pay_Details?service="+serv+"&"+"key="+par;

 if(par=="0")
{
 //------------
 clear_drop("gpay");
 //--------------
return;
}
 xmlHttpobj.open("GET",url,true);
xmlHttpobj.onreadystatechange=function()
{
			if (xmlHttpobj.readyState==4 )
			{
				if(xmlHttpobj.status==200)
				{
					clear_drop("gpay");
					var val=xmlHttpobj.responseXML;
					var cld=val.getElementsByTagName('pay');
					var place=new Array();
					var place_id=new Array();
					
					for(var i=0;i<cld.length;i++)
					{
				    	var item = cld.item(i);
						var sourceStr = item.getElementsByTagName('grade').item(0).firstChild.data;
						place_id[i]=item.getElementsByTagName('grade').item(0).getAttribute("id");
						place[i]=sourceStr;
						//alert(place[i]+" "+place_id[i]);
					}
					
				createDrop(place,place_id,"gpay");
				}
			}
	};
	
	xmlHttpobj.send(null);
}
return;
}

function loadnew(serv,grad)
{

	
	var par="";
	var url="";

	if(serv=="grade")
	{
		xmlHttpobj=GetXmlHttpObject();
	 par= document.getElementById("payband").value;
	 url="../../../../Hrm_mst_Pay_Details?service="+serv+"&"+"key="+par;

	 if(par=="0")
	{
	 //------------
	 clear_drop("gpay");
	 //--------------
	return;
	}
	 xmlHttpobj.open("GET",url,true);
	xmlHttpobj.onreadystatechange=function()
	{
				if (xmlHttpobj.readyState==4 )
				{
					if(xmlHttpobj.status==200)
					{
						clear_drop("gpay");
						var val=xmlHttpobj.responseXML;
						var cld=val.getElementsByTagName('pay');
						var place=new Array();
						var place_id=new Array();
						
						for(var i=0;i<cld.length;i++)
						{
					    	var item = cld.item(i);
							var sourceStr = item.getElementsByTagName('grade').item(0).firstChild.data;
							place_id[i]=item.getElementsByTagName('grade').item(0).getAttribute("id");
							place[i]=sourceStr;
							//alert()
							//alert(place[i]+" "+place_id[i]);
						}
						//alert(grad);
						
					createDropnew(place,place_id,"gpay",grad);
					}
				}
		};
		
		xmlHttpobj.send(null);
	}
	return;

}




function newload(serv)
{
	
var par="";
var url="";

if(serv=="grade")
{
	xmlHttpobj=GetXmlHttpObject();
 par= document.getElementById("new_payband").value;
 url="../../../../Hrm_mst_Pay_Details?service="+serv+"&"+"key="+par;

 if(par=="0")
{
 //------------
 clear_drop("new_gpay");
 //--------------
return;
}
 xmlHttpobj.open("GET",url,true);
xmlHttpobj.onreadystatechange=function()
{
			if (xmlHttpobj.readyState==4 )
			{
				if(xmlHttpobj.status==200)
				{
					clear_drop("new_gpay");
					var val=xmlHttpobj.responseXML;
					var cld=val.getElementsByTagName('pay');
					var place=new Array();
					var place_id=new Array();
					
					for(var i=0;i<cld.length;i++)
					{
				    	var item = cld.item(i);
						var sourceStr = item.getElementsByTagName('grade').item(0).firstChild.data;
						place_id[i]=item.getElementsByTagName('grade').item(0).getAttribute("id");
						place[i]=sourceStr;
						//alert(place[i]+" "+place_id[i]);
					}
					createDropnew(place,place_id,'new_gpay');
					//createDronew_gpayp(place,place_id,'new_gpay');
				}
			}
	};
	
	xmlHttpobj.send(null);
}
return;
}




function clear_drop(id)
{
var size=document.getElementById(id).options.length;

	if(size!=1);
	{
		for(h=size;h>0;h--)
		
	{
	try{

	document.getElementById(id).remove(h);
		}
	catch (errorObject) {
		alert(errorObject);
           
        }
}
}
}

function createDrop(place,place_id,id)
{

cty_ele=document.getElementById(id);

try{
	if(place_id==null)
		place_id=place;
for(i=0;i<place.length;i++)
{	
option=document.createElement("OPTION");
option.text=place[i];
option.value=place_id[i];
cty_ele.add(option,null);
}
document.getElementById(id).value=grad_pay;

}
catch (errorObject) {
alert(errorObject);
           
        }

}

function createDropnew(place,place_id,id,grad_pay)
{

cty_ele=document.getElementById(id);

try{
	if(place_id==null)
		place_id=place;
for(i=0;i<place.length;i++)
{	
option=document.createElement("OPTION");
option.text=place[i];
option.value=place_id[i];
cty_ele.add(option,null);
}
document.getElementById(id).value=grad_pay;

}
catch (errorObject) {
alert(errorObject);
           
        }

}



function clear_all()
{
	document.getElementById('payfix_id').value="";
	
	document.getElementById('payfix_id').value="";
	document.getElementById('payband').value="0";
	clear_drop('gpay');
	
	document.getElementById('gpay').value="0";
	document.getElementById('payfix').value="";
	document.getElementById('payfix_date').value="";
	document.getElementById('effdate').value="";
	document.getElementById('pay_fix').value="0";

	change();

	if(counter>0)
	{
		for(var ts=1;ts<=counter;ts++)
		document.getElementById('pay_ele_val'+ts).value="";
	}


}

function emp_checker()
{
	

	var param=document.getElementById('eid').value;
	//alert(param);
	xmlHttp1=GetXmlHttpObject();
	 url="../../../../Hrm_mst_Pay_Details?service=check&"+"key="+param;
	 xmlHttp1.open("GET",url,true);
		xmlHttp1.onreadystatechange=function()
		{
			if (xmlHttp1.readyState==4 )
			{
				if(xmlHttp1.status==200)
				{
					
				load_content(xmlHttp1);
				
				}
				
			}
	
		
		};

		xmlHttp1.send(null);
		
		
		
}

function load_content(res_xml)
{
	//alert(res_xml.responseText)
	var resval=xmlHttp1.responseXML;
	var flag=resval.getElementsByTagName('status').item(0).firstChild.data;

	if(flag=="success")
	{

		
		var id=resval.getElementsByTagName('payid').item(0).firstChild.data;
		var ref_no=resval.getElementsByTagName('ref_no').item(0).firstChild.data;
		date_ref=resval.getElementsByTagName('date_ref').item(0).firstChild.data;
		pay_band=resval.getElementsByTagName('pay_band').item(0).firstChild.data;
		grad_pay=resval.getElementsByTagName('grad_pay').item(0).firstChild.data;
		eff=resval.getElementsByTagName('eff').item(0).firstChild.data;
		pay_prop=resval.getElementsByTagName('pay_prop').item(0).firstChild.data;
		prst=resval.getElementsByTagName('prst').item(0).firstChild.data;
		var pay_comm=resval.getElementsByTagName('paycomm').item(0).firstChild.data;
		
		//alert(prst);
		if(prst=='FR')
		{
			document.getElementById("Submit").disabled=false;
			document.getElementById("Validate").disabled=true;
		}
		else
		{
			document.getElementById("Submit").disabled=false;
			document.getElementById("Validate").disabled=false;
		}
		
		
		if(pay_band!="null")
		{
			//document.hrm_mst_emp_Pay_Details.comm[0].checked="true";
			change();
		}
		if(pay_comm=='6')
		{
			document.hrm_mst_emp_Pay_Details.comm[0].checked="true";
			  document.getElementById("payele3").style.display='none';
			  document.getElementById("payele4").style.display='none';
			  document.getElementById("payrow3").style.display='none';
			  document.getElementById("payrow4").style.display='none';
		}
		else
		{
			document.hrm_mst_emp_Pay_Details.comm[1].checked="true";
			document.getElementById("payele3").style.display='';

			  document.getElementById("payele4").style.display='';
			
			
		}
	
		document.getElementById("payband").value=pay_band;
		load('grade');
		document.getElementById('payfix_id').value=id;
		document.getElementById('payfix').value=ref_no;
        
		document.getElementById('payfix_date').value=date_ref;
		document.getElementById('effdate').value=eff;
		document.getElementById('pay_fix').value=pay_prop;
		var cld=resval.getElementsByTagName('trans');
		//alert("sdsds"+cld.length);
		for(var itr=0;itr<cld.length;itr++)
		{
		var item = cld.item(itr);
		var sourceStr = item.firstChild.data;
		var ident=item.getAttribute("id");
		for(var elec=1;elec<=4;elec++)
			{
		if(document.getElementById('payelement'+elec).value==ident)
		document.getElementById('pay_ele_val'+elec).value=sourceStr;
		}
		}
		
		document.getElementById('Submit').value="Update";
	}
	else
	{
		document.getElementById('Submit').value="Submit";
		document.getElementById("Submit").disabled=false;
		document.getElementById("Validate").disabled=false;
	}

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

function call_val_server(count)
{
	xmlHttp=GetXmlHttpObject();
	var payele=new Array(count);
	var payeleval=new Array(count);
	counter=count;
	
	for(var itm=1;itm<=count;itm++)
	{
		var variable="payelement"+itm;
		var variableval="pay_ele_val"+itm;
		payele[itm]=document.getElementById(variable).value;
		payeleval[itm]=document.getElementById(variableval).value;
	}
	
	var pram2="";
	for(var itm1=1;itm1<=count;itm1++)
	{
		if(payeleval[itm1].length>0)
			if(payeleval[itm1].length>5)
			{
				 alert("Invalid Pay element Value");
				 return false;
			}
		
		
		var variables="payele"+itm1+"="+payele[itm1];
		var variablesval="payeleval"+itm1+"="+payeleval[itm1];
		
		pram2+="&"+variables+"&"+variablesval;
	}
	pram2+="&count="+count;
	

	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
	var Pay_fix_ref=document.getElementById("payfix").value;
	var pay_fix_ord=document.getElementById("payfix_date").value;
	var payband=document.getElementById("payband").value;
	var gpay=document.getElementById("gpay").value;
	var effdate=document.getElementById("effdate").value;
	var pay_fix=document.getElementById("pay_fix").value;
	
	var remark=document.getElementById("remark").value;
	
	
	
	var pay_comm="";
    if(document.hrm_mst_emp_Pay_Details.comm[0].checked)	
   	 pay_comm=6;
    else 
   	 pay_comm=5;

	if(Pay_fix_ref==""||pay_fix==""||Pay_fix_ref==""||effdate==""||pay_fix=="0")
	{
		alert("Don't Leave the Field Empty");
		return false;
	}
	if(payband=="0"||gpay=="0")
		if(checkState=="After")
		{
			alert("Select Pay Band and Grade Pay Values");
			return false;
		}
	
	var url="../../../../Hrm_mst_Pay_Details";
	var operation="";
	if(document.getElementById('Submit').value=="Submit")
		operation="insert";
	else
		operation="update";

	pid=document.getElementById('payfix_id').value;
		
param="service=validate"+"&pid="+pid;
param+=pram2;
param+="&offid="+offid+"&eid="+eid+"&Pay_fix_ref="+Pay_fix_ref+"&pay_fix_ord="+pay_fix_ord+"&payband="+payband+"&gpay="+gpay+"&effdate="+effdate+"&pay_fix="+pay_fix+"&remark="+remark+"&pay_comm="+pay_comm;
//alert(url+"?"+param);

	xmlHttp.open("GET",url+"?"+param,true);
	xmlHttp.onreadystatechange=function()
	{
		if (xmlHttp.readyState==4 )
		{
			if(xmlHttp.status==200)
			{
				var resval=xmlHttp.responseXML;
				var flag=resval.getElementsByTagName('status').item(0).firstChild.data;
				//alert(flag);
				 window.location.reload( true );

			}
		}
	};

	xmlHttp.send(null);
	
}









function call_insert_server(count)
{
	xmlHttp=GetXmlHttpObject();
	var payele=new Array(count);
	var payeleval=new Array(count);
	counter=count;
	
	for(var itm=1;itm<=count;itm++)
	{
		var variable="payelement"+itm;
		var variableval="pay_ele_val"+itm;
		payele[itm]=document.getElementById(variable).value;
		payeleval[itm]=document.getElementById(variableval).value;
	}
	
	var pram2="";
	for(var itm1=1;itm1<=count;itm1++)
	{
		if(payeleval[itm1].length>0)
			if(payeleval[itm1].length>5)
			{
				 alert("Invalid Pay element Value");
				 return false;
			}
		
		
		var variables="payele"+itm1+"="+payele[itm1];
		var variablesval="payeleval"+itm1+"="+payeleval[itm1];
		
		pram2+="&"+variables+"&"+variablesval;
	}
	pram2+="&count="+count;
	

	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
	var Pay_fix_ref=document.getElementById("payfix").value;
	var pay_fix_ord=document.getElementById("payfix_date").value;
	var payband=document.getElementById("payband").value;
	var gpay=document.getElementById("gpay").value;
	var effdate=document.getElementById("effdate").value;
	var pay_fix=document.getElementById("pay_fix").value;
	var remark=document.getElementById("remark").value;
	var pay_comm="";
     if(document.hrm_mst_emp_Pay_Details.comm[0].checked)	
    	 pay_comm=6;
     else 
    	 pay_comm=5;
	if(Pay_fix_ref==""||pay_fix==""||Pay_fix_ref==""||effdate==""||pay_fix=="0")
	{
		alert("Don't Leave the Field Empty");
		return false;
	}
	if(payband=="0"||gpay=="0")
		if(checkState=="After")
		{
			alert("Select Pay Band and Grade Pay Values");
			return false;
		}
	
	var url="../../../../Hrm_mst_Pay_Details";
	var operation="";
	if(document.getElementById('Submit').value=="Submit")
		operation="insert";
	else
		operation="update";

	pid=document.getElementById('payfix_id').value;
		
param="service="+operation+"&pid="+pid;
param+=pram2;
param+="&offid="+offid+"&eid="+eid+"&Pay_fix_ref="+Pay_fix_ref+"&pay_fix_ord="+pay_fix_ord+"&payband="+payband+"&gpay="+gpay+"&effdate="+effdate+"&pay_fix="+pay_fix+"&remark="+remark+"&pay_comm="+pay_comm;

//alert(url+"?"+param);

	xmlHttp.open("GET",url+"?"+param,true);
	xmlHttp.onreadystatechange=function()
	{
		if (xmlHttp.readyState==4 )
		{
			if(xmlHttp.status==200)
			{
				var resval=xmlHttp.responseXML;
				var flag=resval.getElementsByTagName('status').item(0).firstChild.data;
				alert(flag);
				 window.location.reload( true );

			}
		}
	};

	xmlHttp.send(null);
	
}
function call_insert_server_new(count)
{
	xmlHttp=GetXmlHttpObject();
	var payele=new Array(count);
	var payeleval=new Array(count);
	counter=count;
	
	for(var itm=1;itm<=count;itm++)
	{
		var variable="payelemen"+itm;
		var variableval="pay_val"+itm;
		payele[itm]=document.getElementById(variable).value;
		payeleval[itm]=document.getElementById(variableval).value;
	}
	
	var pram2="";
	for(var itm1=1;itm1<=count;itm1++)
	{
		if(payeleval[itm1].length>0)
			if(payeleval[itm1].length>5)
			{
				 alert("Invalid Pay element Value");
				 return false;
			}
		
		
		var variables="payele"+itm1+"="+payele[itm1];
		var variablesval="payeleval"+itm1+"="+payeleval[itm1];
		
		pram2+="&"+variables+"&"+variablesval;
	}
	pram2+="&count="+count;
	

	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
	var Pay_fix_ref=document.getElementById("new_payfix").value;
	var pay_fix_ord=document.getElementById("new_payfix_date").value;
	var payband=document.getElementById("new_payband").value;
	var gpay=document.getElementById("new_gpay").value;
	var effdate=document.getElementById("new_effdate").value;
	var pay_fix=document.getElementById("new_pay_fix").value;
	var remark=document.getElementById("remark").value;
	var pay_comm="";
     if(document.hrm_mst_emp_Pay_Details.new_comm[0].checked)	
    	 pay_comm=6;
     else 
    	 pay_comm=5;

	if(Pay_fix_ref==""||pay_fix==""||Pay_fix_ref==""||effdate==""||pay_fix=="0")
	{
		alert("Don't Leave the Field Empty");
		return false;
	}
	if(payband=="0"||gpay=="0")
		if(checkState=="After")
		{
			alert("Select Pay Band and Grade Pay Values");
			return false;
		}
	
	var url="../../../../Hrm_mst_Pay_Details";
	var operation="";

		operation="insert";

	pid=document.getElementById('payfix_id').value;
		
param="service="+operation+"&pid="+pid;
param+=pram2;
param+="&offid="+offid+"&eid="+eid+"&Pay_fix_ref="+Pay_fix_ref+"&pay_fix_ord="+pay_fix_ord+"&payband="+payband+"&gpay="+gpay+"&effdate="+effdate+"&pay_fix="+pay_fix+"&pay_comm="+pay_comm+"&remark="+remark;

//alert(url+"?"+param);

	xmlHttp.open("GET",url+"?"+param,true);
	xmlHttp.onreadystatechange=function()
	{
		if (xmlHttp.readyState==4 )
		{
			if(xmlHttp.status==200)
			{
				var resval=xmlHttp.responseXML;
				var flag=resval.getElementsByTagName('status').item(0).firstChild.data;
				alert(flag);
				 window.location.reload( true );

			}
		}
	};

	xmlHttp.send(null);
	
}

function getPayId()
{
	var emp_id =document.getElementById("eid").value;
	var url="../../../../Hrm_mst_Pay_Details?service=GetPayID&emp_id="+emp_id;
	
	 var req= GetXmlHttpObject();;
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	}

function processResponse(req)
{
	if (req.readyState==4 )
	{
		if(req.status==200)
		{
			var resval=req.responseXML;
			 var baseresponse=req.responseXML.getElementsByTagName("response")[0];
			  var paycount=resval.getElementsByTagName("payfixid").length;
			 // alert(paycount);
			  var itemcombo=document.getElementById("payfix_id");
			  for(var i=0;i<paycount;i++)
 	         {
 	            var payfixid=baseresponse.getElementsByTagName("payfixid")[i].firstChild.nodeValue;
 	           
 	           
 	            var opt =document.createElement("option"); 
 	            var text=document.createTextNode(payfixid);
 	            opt.setAttribute("value",payfixid);
 	            opt.appendChild(text);
 	            itemcombo.appendChild(opt);  
 	         }
 	     
			
			
			
		}
	}
	
}
function GetPayDetails()
{
	
	document.getElementById("payfix").value="";
	document.getElementById("payfix_date").value="";
	document.getElementById("payband").selectedIndex=0;
	document.getElementById("gpay").selectedIndex=0;
	document.getElementById("effdate").value="";
	document.getElementById("pay_fix").selectedIndex=0;
	document.getElementById("remark").value="";
	document.getElementById("pay_ele_val1").value="";
	document.getElementById("pay_ele_val2").value="";
//alert("Wait");
	
	var emp_id =document.getElementById("eid").value;
	var payid=document.getElementById("payfix_id").value;
	var url="../../../../Hrm_mst_Pay_Details?service=GetPayDetails&emp_id="+emp_id+"&payid="+payid;
	
	 var req1= GetXmlHttpObject();;
	    req1.open("GET",url,true);
	    req1.onreadystatechange=function()
	    {
	        LoadDetails(req1);
	    };
	    req1.send(null);
	}
function LoadDetails(req1)
{
	if (req1.readyState==4 )
	{
		if(req1.status==200)
		{
		
			 
		 
			 var baseresponse=req1.responseXML.getElementsByTagName("response")[0];
			 var PAY_FIX_ORDER_REF_NO=baseresponse.getElementsByTagName("PAY_FIX_ORDER_REF_NO")[0].firstChild.nodeValue;
			 var PAY_FIX_ORDER_REF_DATE=baseresponse.getElementsByTagName("PAY_FIX_ORDER_REF_DATE")[0].firstChild.nodeValue;
			 var EFFECTIVE_FROM=baseresponse.getElementsByTagName("EFFECTIVE_FROM")[0].firstChild.nodeValue;
			 var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
			 var REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
			 var BASIC_PAY=baseresponse.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
			 var GRADE_PAY_ID=baseresponse.getElementsByTagName("GRADE_PAY_ID")[0].firstChild.nodeValue;
			 var PAY_BAND_ID=baseresponse.getElementsByTagName("PAY_BAND_ID")[0].firstChild.nodeValue;
			 var APPLICABLE_PAY_COMMSN=baseresponse.getElementsByTagName("APPLICABLE_PAY_COMMSN")[0].firstChild.nodeValue;
			 var PAY_FIX_PURPOSE_ID=baseresponse.getElementsByTagName("PAY_FIX_PURPOSE_ID")[0].firstChild.nodeValue;
			 try{
			 var payelement1=baseresponse.getElementsByTagName("payelement1")[0].firstChild.nodeValue;
			 }
			 catch(e){
				 var payelement1=0;
			 }
			 try{
				 var payelement2=baseresponse.getElementsByTagName("payelement2")[0].firstChild.nodeValue;
				 }
				 catch(e){
					 var payelement2=0;
				 }
			
			 
			 document.getElementById("payband").value=PAY_BAND_ID;
			 loadnew('grade',GRADE_PAY_ID);
			 document.getElementById("payfix").value=PAY_FIX_ORDER_REF_NO;
			 document.getElementById("payfix_date").value=PAY_FIX_ORDER_REF_DATE;
			
			
			
			
			
			 document.getElementById("effdate").value=EFFECTIVE_FROM;
			 document.getElementById("pay_fix").value=PAY_FIX_PURPOSE_ID;
			 document.getElementById("pay_ele_val1").value=payelement1;
			 document.getElementById("pay_ele_val2").value=payelement2;
			 document.getElementById("remark").value=REMARKS;
			 // alert(APPLICABLE_PAY_COMMSN);
	
			
			 
			 if(PROCESS_FLOW_ID=='FR')
			 {
				 alert("Record Validated");
				 document.getElementById("Submit").disabled=true;
				 document.getElementById("Validate").disabled=true;
			 }
			
		}
	}
	
}


//***************************** After Changes By Kalyan****************************************


function getTransport()
{
var req=false;
try
{
req=new ActiveXObject("Msxml2.XMLHTTP");
}catch(e1)
 {
    try{
    req=new ActiveXObject("Microsoft.XMLHTTP");
    }
    catch(e2)
    {
    req=false;
    }
 }
    if(!req && typeof XMLHttpRequest!='undefined')
        {
        req=new XMLHttpRequest();
        }
   return req;
}   



function met_new(){
	 
	
	

    
	if(document.getElementById("eid").value=="" || document.getElementById("eid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("eid").value;	
		var office=document.getElementById("offid").value;	
	

		
		   var url="../../../../hrm_emp_7th_pay_revision?service=getemployee_payfix_new&employee="+txtEmployeeid+"&office="+office;
		   //alert("url is---->"+url);
	       var req=getTransport();
	       req.open("GET",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   newresponse(req);
	       }
	       req.send(null);
	}
}
function getPay1Lvl(LEVEL_IN_PAY_MATRIX,employee_id){
debugger;

	//alert(LEVEL_IN_PAY_MATRIX)
    var levl=LEVEL_IN_PAY_MATRIX;
    var emp_id=employee_id
//alert("levl-->"+levl)
var url="../../../../hrm_emp_7th_pay_revision?service=getPayLevelMst&levl="+levl+"&emp_id="+emp_id;
 alert("url is---->"+url);
  var req=getTransport();
  req.open("GET",url,true);
  req.onreadystatechange=function()
  { 
	   newresponse(req);
  };
  req.send(null);

}
function getPayLvl(LEVEL_OF_PAY){
	
	    var levl=LEVEL_OF_PAY;
    alert("levl-->"+levl)
	var url="../../../../hrm_emp_7th_pay_revision?service=getPayLevelMst&levl="+levl;
	// alert("url is---->"+url);
      var req=getTransport();
      req.open("GET",url,true);
      req.onreadystatechange=function()
      { 
   	   newresponse(req);
      };
      req.send(null);
}
function getlevelamt(){
	
	
    var amt=0;
	var hiddenBasic=document.getElementById("hiddenBasic").value;
	/*if(hiddenBasic==parseInt(0)){
		 amt=document.getElementById("basic").value;
	}
	else{
		 amt=document.getElementById("hiddenBasic").value;
	}*/
	amt=hiddenBasic;
	var levelId=document.getElementById("levelId").value;
	//var amt=document.getElementById("basic").value;
	var url="../../../../Hrm_mst_Pay_Details_7th?service=getlevelamt&levelId="+levelId+"&amt="+amt;
	//alert("url  orininal is---->"+url);
     var req=getTransport();
     req.open("GET",url,true);
     req.onreadystatechange=function()
     { 
  	   newresponse(req);
     };
     req.send(null);
}
function newresponse(req){
	//alert(req.responseText);
	
    if(req.readyState==4)
    {
      if(req.status==200)
       {  
    	//alert(req.responseText);
    	var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
  		
  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
  		
  		  		
  		 if(command=="grade"){
  			if(flag=="success"){
  				
  				loadgradepay(baseresponse);
  			}
  				
  			}
  		 
  		 if(command=="Add"){
   			if(flag=="success"){
   				
   				alert("Pay Revised Successfully");
   				javascript:location.reload(true);
   			}
   			else
   			{
   				alert("Pay Revised failure");
   			}
   				
   			}
  		 else if(command=="update"){
   			if(flag=="success"){
   				
   				alert("Pay Revised updated Successfully");
   				javascript:location.reload(true);
   			}
   			else
   			{
   				alert("Pay Revised failure");
   			}
   				
   			}
  		else if(command=="validate"){
   			if(flag=="success"){
   				
   				alert("Pay Revised validated Successfully");
   				javascript:location.reload(true);
   			}
   			else
   			{
   				alert("Pay Revised failure");
   			}
   				
   			}
  		 
  		 
  		else if(command=="getEmployee"){
  			if(flag=="success"){
  				
  				

  				var tlist = document.getElementById("tbodyval");
  				try {
  					tlist.innerHTML = "";
  				} catch (e) {
  					tlist.innerText = "";
  				}
  				
  				
  				var cnt = baseresponse.getElementsByTagName("count")[0].firstChild.nodeValue;
  				
  				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
  				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
  				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
  				DESIGNATION_ID=baseresponse.getElementsByTagName("DESIGNATION_ID")[0].firstChild.nodeValue;
  				splpayflag=baseresponse.getElementsByTagName("splpayflag")[0].firstChild.nodeValue;
  				
  				document.getElementById("ename").value=empname;
  				document.getElementById("edesg").value=DESIGNATION;
  				
  				Previous_basic_pay=baseresponse.getElementsByTagName("Previous_basic_pay")[0].firstChild.nodeValue;
 				alert(Previous_basic_pay);
  				document.getElementById("Previous_basic_pay").value=Previous_basic_pay;
  				/*if(splpayflag=="Y"){
					   document.getElementById("sp_pay").disabled=false;
				   }else{
					   document.getElementById("sp_pay").disabled=true;
				   }*/
  				
  				
  				//document.getElementById("desid").value=DESIGNATION_ID;
  				if(cnt >0)
  					{
  					
  					var len=baseresponse.getElementsByTagName('len').length;
  					//var tlist = document.getElementById("value");
  					 tbodyval = document.getElementById("tbodyval");
  					 for ( var i =0; i <len; i++)
           		    {
  						
  						payDesc="7th Pay";
		  				document.getElementById("payComm").innerHTML="<span style='font-weight:bold;color:#008000'>"+payDesc+"</span>";
						 
						PAY_FIXATION_ID = baseresponse
								.getElementsByTagName("fixid")[i].firstChild.nodeValue;
						PAYLEVEL = baseresponse
						.getElementsByTagName("PAYLEVEL")[i].firstChild.nodeValue;
						
						slno = baseresponse
						.getElementsByTagName("slno")[i].firstChild.nodeValue;
						
						EFFECTIVE_FROM = baseresponse
								.getElementsByTagName("EFFECTIVE_FROM")[i].firstChild.nodeValue;
						
						basic = baseresponse.getElementsByTagName("BASIC_PAY")[i].firstChild.nodeValue;
						last_basic = baseresponse.getElementsByTagName("BASIC_PAY")[i].firstChild.nodeValue;
						//p_fixId_chk[i]=basic;
						if(last_basic>p_fix_max)
							{
							p_fix_max=last_basic;

							}
						
						splpay = baseresponse
								.getElementsByTagName("SPL_PAY")[i].firstChild.nodeValue;
						
						levelPay = baseresponse
								.getElementsByTagName("LEVEL_OF_PAY")[i].firstChild.nodeValue;
						
						paypurdesc= baseresponse
						.getElementsByTagName("paypurdesc")[i].firstChild.nodeValue;
						
						PAY_FIX_PURPOSE_ID= baseresponse
						.getElementsByTagName("PAY_FIX_PURPOSE_ID")[i].firstChild.nodeValue;
						
						
						PROCESS_FLOW_ID =baseresponse
						.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
						
						if(baseresponse.getElementsByTagName("PAY_FIX_ORDER_REF_NO")[i].firstChild!=null){
						PAY_FIX_ORDER_REF_NO=baseresponse.getElementsByTagName("PAY_FIX_ORDER_REF_NO")[i].firstChild.nodeValue;
						}
						
						PAY_FIX_ORDER_REF_DATE=baseresponse
						.getElementsByTagName("PAY_FIX_ORDER_REF_DATE")[i].firstChild.nodeValue;
						
						
						
						LEVEL_IN_PAY_MATRIX=baseresponse
						.getElementsByTagName("LEVEL_IN_PAY_MATRIX")[i].firstChild.nodeValue;
						
						LEVEL_IN=baseresponse
						.getElementsByTagName("LEVEL_IN_PAY_MATRIX")[i].firstChild.nodeValue;
						
						REVISED_BASIC_PAY=baseresponse
						.getElementsByTagName("REVISED_BASIC_PAY")[i].firstChild.nodeValue;
						
						LIST_SLNO=baseresponse
						.getElementsByTagName("LIST_SLNO")[i].firstChild.nodeValue;
						
						document.getElementById("hiddenBasic").value=REVISED_BASIC_PAY;
						
						document.getElementById("lastBasic").value=p_fix_max;
						
						
						 if(splpayflag=="Y"){
							   document.getElementById("sp_pay").disabled=false;
						   }else{
							   document.getElementById("sp_pay").disabled=true;
						   }
						// alert(p_fixId_chk[i]+"-basic123");
						 
						//alert(LEVEL_IN_PAY_MATRIX)
						//alert(LIST_SLNO)
						
						
						spyflag[i]=splpayflag;
						 splpayArr[i]=splpay;
						
						 p_fixId[i]=PAY_FIXATION_ID;
						 e_FromDate[i]=EFFECTIVE_FROM.trim();
						 p_poseArr[i]=PAY_FIX_PURPOSE_ID.trim();
						 p_refDate[i]=PAY_FIX_ORDER_REF_DATE.trim();
						 p_refNo[i]=PAY_FIX_ORDER_REF_NO.trim();
						 paylvlArr[i]=levelPay.trim();
						 paybasic[i]=REVISED_BASIC_PAY.trim();
						 levelpayarr=levelPay.trim();
						 paylevslno[i]=LIST_SLNO.trim();
						 
						 paylvlmatrix[i]=LEVEL_IN_PAY_MATRIX;
						 
						
						 var tr = document.createElement("TR");
					     tr.id = seq;
					     var td = document.createElement("TD");
					     var anc = document.createElement("A");

					     if (PROCESS_FLOW_ID == "FR"){
					         var am = document.createTextNode("Validated");
					         td.appendChild(am);
					         td.style.color ='green';
							 td.align='center';
					         tr.appendChild(td);
					     }
					     else {
					         var url = "javascript:viewDetails('" + i + "')";
					         anc.href = url;
					         var edit = document.createTextNode("Edit");
					         anc.appendChild(edit);
					         td.style.color ='#0B615E';
					         td.align='center';
					         td.appendChild(anc);
					         tr.appendChild(td);
					         
					     }
						
						
						var td = document.createElement("td");
						var slno = document
								.createTextNode(slno);
						td.appendChild(slno);
						td.setAttribute("align", "center");
						tr.appendChild(td);
						
						var td = document.createElement("td");
						var PAY_FIXATION_ID = document
								.createTextNode(PAY_FIXATION_ID);
						td.appendChild(PAY_FIXATION_ID);
						td.setAttribute("align", "center");
						tr.appendChild(td);
						
						var td = document.createElement("td");
						var PAYLEVEL = document.createTextNode(PAYLEVEL);
						td.appendChild(PAYLEVEL);
						td.setAttribute("align", "center");
						tr.appendChild(td);

						var td = document.createElement("td");
						var levelPay = document.createTextNode(levelPay);
						td.appendChild(levelPay);
						td.setAttribute("align", "center");
						tr.appendChild(td);
						

						var td = document.createElement("td");
						var LIST_SLNO = document.createTextNode(LIST_SLNO);
						td.appendChild(LIST_SLNO);
						td.setAttribute("align", "center");
						td.setAttribute("style", "display:none");
						tr.appendChild(td);

						var td = document.createElement("td");
						var LEVEL_IN_PAY_MATRIX = document.createTextNode(LEVEL_IN_PAY_MATRIX);
						td.appendChild(LEVEL_IN_PAY_MATRIX);
						td.setAttribute("align", "center");
						td.setAttribute("style", "display:none");
						tr.appendChild(td);

						
						/*var td = document.createElement("td");
						var PAY_FIX_PURPOSE_ID = document.createTextNode(PAY_FIX_PURPOSE_ID);
						td.appendChild(PAY_FIX_PURPOSE_ID);
						td.setAttribute("align", "center");
						tr.appendChild(td);*/
						
						

						var td = document.createElement("td");
						var basic = document.createTextNode(basic);
						td.appendChild(basic);
						td.setAttribute("align", "center");
						tr.appendChild(td);

						var td = document.createElement("td");
						var splpay = document.createTextNode(splpay);
						td.appendChild(splpay);
						td.setAttribute("align", "center");
						tr.appendChild(td);

						
						var td = document.createElement("td");
						var PAY_FIX_PURPOSE_ID = document
								.createTextNode(paypurdesc);
						td.appendChild(PAY_FIX_PURPOSE_ID);
						td.setAttribute("align", "center");
						tr.appendChild(td);
						
						
						var td = document.createElement("td");
						var EFFECTIVE_FROM = document
								.createTextNode(EFFECTIVE_FROM);
						td.appendChild(EFFECTIVE_FROM);
						td.setAttribute("align", "center");
						tr.appendChild(td);
						
						tbodyval.appendChild(tr);
						
	  						
           		 }
//  					
//					  p_fix_max= Math.max(p_fixId_chk[i])
//						 alert(p_fix_max+"-*-*-*");
  					
					
  				}
  				else
  					{
  						alert("Pay Details Not Found for this Employee");
  						
  						
  		  				
  		  				
  					}
  				getPay1Lvl(LEVEL_IN,employee_id);
				getlevemt(REVISED_BASIC_PAY,LEVEL_IN);
  				//getvalue();
				

  			}
  			else if(flag=="exist"){
				  alert("Please fix Employee Pay Fixation and then Process Pay Revision");
				document.getElementById("eid").value="";
				document.getElementById("ename").value="";
				document.getElementById("edesg").value="";
			}
  			else
  			{
  				alert("Employee_id does not belong to this office");
  				document.getElementById("eid").value="";
  				document.getElementById("ename").value="";
  				document.getElementById("edesg").value="";
  				
  			 				
  				document.getElementById("payfix_id").value="";
  				document.getElementById("payfix").value="";
  				
  				document.getElementById("payfix_date").value="";
  				
  					//document.getElementById("A").checked=true;
  			
  				
  			//	document.getElementById("payband").value="";
  				//document.getElementById("gpay").value="";  		
  				
  				
  				document.getElementById("effdate").value="";
  				document.getElementById("pay_fix").value="";
  	
  				document.getElementById("basic").value="";
  				document.getElementById("splpay").value="";
  			}
  			
  			
  			}
  	
  		else if(command=='getPayLevelMst'){
  			
  			if(flag=="success"){  			   
  				 var count=baseresponse.getElementsByTagName("cnt");
  			    var itemcombo=document.getElementById("levelId");
  			    
  			   var levelId=document.getElementById("levelId");
  		       var child=levelId.childNodes;
  		       for(var c=child.length-1;c>1;c--)
  		        {
  		    	 levelId.removeChild(child[c]);
  		        }

  		     var paylvlid="";
  		     var PAY_LEVEL_ID="";
  		    
  			    for(var i=0;i<count.length;i++)
  			    {
  			    	
  			        paylvlid=baseresponse.getElementsByTagName("paylvlid")[i].firstChild.nodeValue;
  			        PAY_LEVEL_ID=baseresponse.getElementsByTagName("PAY_LEVEL_ID")[i].firstChild.nodeValue;
  			       
  			       var opt =document.createElement("option"); 
  			       var text=document.createTextNode(paylvlid);
  			       opt.setAttribute("value",PAY_LEVEL_ID);
  			       opt.appendChild(text);
  			       itemcombo.appendChild(opt); 
  			    }

   			  
  			   
  			     //alert( document.getElementById("levelId").value=paylevelidstatus);
  			
  			     document.getElementById("levelId").value=paylevelidstatus;
  			}
  			 
  			 
  		}
  		else if(command=="getlevelamt"){
	    	 
	    	
    	    var count=baseresponse.getElementsByTagName("cnt");
    	    var itemcombo=document.getElementById("basic_pay");
    	   
    	    var basic_pay=document.getElementById("basic_pay");
    	    var child=basic_pay.childNodes;
    	    for(var c=child.length-1;c>1;c--)
    	    {
    	    	basic_pay.removeChild(child[c]);
    	    }
    	    
    	    for(var i=0;i<count.length;i++){
    	    	/*var payLevelId = baseresponse
				.getElementsByTagName("payLevelId")[i].firstChild.nodeValue;*/
	    	 var payListNo = baseresponse
				.getElementsByTagName("payListNo")[i].firstChild.nodeValue;
	    	 var payFixAmt = baseresponse
				.getElementsByTagName("payFixAmt")[i].firstChild.nodeValue;
    	       var opt =document.createElement("option"); 
    	       var text=document.createTextNode(payFixAmt);
    	       opt.setAttribute("value",payListNo);
    	       opt.appendChild(text);
    	       itemcombo.appendChild(opt);  
    	    }
    	  //  alert(paylevslno)
    	   
          }
  		 document.getElementById("basic_pay").value=paylevelid;
  		// document.getElementById("basic_pay").value='25';
  		 console.log(paylevelid)
  			
  		}
       }
    
    }

function getgradepay()
{
	var deduc_ele=document.getElementById("new_gpay");
    var child=deduc_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	deduc_ele.removeChild(child[c]);
    }
	var emp_id=document.getElementById("eid").value;
	var syear=0;
	var smonth=0;
	var band=document.getElementById("new_payband").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=grade&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&payband="+band;
	//alert(url);
	var req=getTransport();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);

	

}


function loadgradepay(base)
{

    var count=base.getElementsByTagName("grade");
    var itemcombo=document.getElementById("new_gpay");
    for(var i=0;i<count.length;i++)
    {
       var PAY_ELEMENT_ID=base.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue;
       var PAY_ELEMENT_NAME=base.getElementsByTagName("GRADEPAY")[i].firstChild.nodeValue;
       var opt =document.createElement("option"); 
       var text=document.createTextNode(PAY_ELEMENT_NAME);
       opt.setAttribute("value",PAY_ELEMENT_ID);
       opt.appendChild(text);
       itemcombo.appendChild(opt);  
    }

}
function retnullcheck()
{ 
	if(document.getElementById("eid").value=="")
	{
		alert("Enter Employee Id ");
		return false;
	}
	else if(document.getElementById("new_payfix").value=="")
	{
		alert("Enter Pay Fixation Order Reference No ");
		return false;
	}
	else if(document.getElementById("new_payfix_date").value=="")
	{
		alert("Enter Pay Fixation Order Reference Date ");
		return false;
	}
	else if(document.getElementById("new_effdate").value=="")
	{
		alert("Enter Effective From Date ");
		return false;
	}
	else if(document.getElementById("basic_pay").value=="")
	{
		alert("Enter Basic Pay Amount ");
		return false;
	}
	else if(document.getElementById("new_pay_fix").selectedIndex==0)
	{
		alert("Select Pay Fixation Purpose ");
		return false;
	}
	else{
		return true;
	}
}
function insert_cmd()
{
	
	
	var val=retnullcheck();
	//alert(val)
	if(val==true)
	{
	var payarr=new Array();
	var levelarr=new Array();
	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
//	var payband=document.getElementById("payband").value;
	var levelId=document.getElementById("levelId").value;

//	payarr=payband.split("-");
	//payband_old=payarr[0];
	
	levelarr=levelId.split(":");
	var levelofpay=levelarr[0];
	//alert("levelofpay----"+levelofpay);
//	var gpay_old="";
	var new_payfix_ref=document.getElementById("new_payfix").value;
	var new_payfix_date=document.getElementById("new_payfix_date").value;
	//if(document.getElementById("new_comm").checked==true)
	/*{
		var new_payband=document.getElementById("new_payband").value;
		var new_gpay=document.getElementById("new_gpay").value;
		var paycom=7;
		var per_pay="";
		var per_pay_5="";
	}
	else
	{
		var per_pay=document.getElementById("per_pay").value;
		var per_pay_5=document.getElementById("per_pay_5").value;
		var new_payband="";
		var new_gpay=0;
		var paycom=6;
	}*/
		
	var new_effdate=document.getElementById("new_effdate").value;
	var new_pay_fix_purpose=document.getElementById("new_pay_fix").value;
	//var basic_pay=document.getElementById("basic_pay").value;
	var sp_pay=document.getElementById("sp_pay").value;
	var remark=document.getElementById("remark").value;
	
	
	var lastBasic=document.getElementById("lastBasic").value;
	var sel = document.getElementById("basic_pay");
	var recentBasic= sel.options[sel.selectedIndex].text;
	
	
	var maxeffdate = document.getElementById("lastefftfrom").value;
	
	
	var val="";
	
	if(new_pay_fix_purpose=="INC"){
		
		var eff_date_result = confirm("Yours Previous Effect Date  is Rs "+maxeffdate+" Yours New Updated Effect Date is "+new_effdate+"");
	    if(eff_date_result){
	    	val=true;
	    }else{
	    	val=false;
	    }
	    
	}
	else{
		val=true;
	}
	
	//if(parseInt(lastBasic,0) < parseInt(basic_pay,0) ){
	var result = confirm("Yours Previous basic pay is Rs "+lastBasic+" Yours Updated Basic pay is Rs "+recentBasic+"");
	if (result) {
	
		
		
	/*var existPay=document.getElementById("existPay").value;
	
	if(existPay<basic_pay){
		alert("Revised Pay Should be Greater than Old Pay");
	}
	*/
	
	if(sp_pay=="")
		sp_pay=0;
	//if(per_pay=="")
	//	per_pay=0;
	/*if(per_pay=="")
		per_pay=0;
	if(per_pay_5=="")
		per_pay_5=0;*/
	var paycom=7;
	
	var url="../../../../hrm_emp_7th_pay_revision?service=Add&offid="+offid+"&eid="+eid+"&new_payfix_ref="+new_payfix_ref+"&new_payfix_date="+new_payfix_date;
	url=url+"&paycom="+paycom+"&new_effdate="+new_effdate+"&new_pay_fix_purpose="+new_pay_fix_purpose+"&basic_pay="+recentBasic+"&sp_pay="+sp_pay+"&remark="+remark+"&levelofpay="+levelofpay;
	//alert(url);
	var req=getTransport();
	req.open("GET",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);
	}
	}
	else{
		
	}
	
}

function update_cmd(){

	
	
	var val=retnullcheck();
	//alert(val)
	if(val==true)
	{
	var payarr=new Array();
	var levelarr=new Array();
	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
//	var payband=document.getElementById("payband").value;
	var levelId=document.getElementById("levelId").value;
    var payfixid=document.getElementById("new_payfix_id").value;
//	payarr=payband.split("-");
	//payband_old=payarr[0];
	
	levelarr=levelId.split(":");
	var levelofpay=levelarr[0];
	//alert("levelofpay----"+levelofpay);
//	var gpay_old="";
	var new_payfix_ref=document.getElementById("new_payfix").value;
	var new_payfix_date=document.getElementById("new_payfix_date").value;
	//if(document.getElementById("new_comm").checked==true)
	/*{
		var new_payband=document.getElementById("new_payband").value;
		var new_gpay=document.getElementById("new_gpay").value;
		var paycom=7;
		var per_pay="";
		var per_pay_5="";
	}
	else
	{
		var per_pay=document.getElementById("per_pay").value;
		var per_pay_5=document.getElementById("per_pay_5").value;
		var new_payband="";
		var new_gpay=0;
		var paycom=6;
	}*/
	
	var new_effdate=document.getElementById("new_effdate").value;
	var new_pay_fix_purpose=document.getElementById("new_pay_fix").value;
	//var basic_pay=document.getElementById("basic_pay").value;
	var sp_pay=document.getElementById("sp_pay").value;
	var remark=document.getElementById("remark").value;
	
	
	var lastBasic=document.getElementById("lastBasic").value;
	var sel = document.getElementById("basic_pay");
	var recentBasic= sel.options[sel.selectedIndex].text;
	
	var Previous_basic_pay=document.getElementById("Previous_basic_pay").value;
	//alert("Previous_basic_pay----"+Previous_basic_pay);
	/*var maxeffdate = document.getElementById("lastefftfrom").value;
	var val="";
*/	
	/*if(new_pay_fix_purpose=="INC"){
		
		var eff_date_result = confirm("Yours Previous Effect Date  is Rs "+maxeffdate+" Yours New Updated Effect Date is "+new_effdate+"");
	    if(eff_date_result){
	    	val=true;
	    }else{
	    	val=false;
	    }
	    
	}
	else{
		val=true;
	}*/
	
	//if(parseInt(lastBasic,0) < parseInt(basic_pay,0) ){
	var result = confirm("Yours Previous basic pay is Rs "+Previous_basic_pay+" Yours Updated Basic pay is Rs "+recentBasic+"");
	if (result) {
	
		
		
		
	/*var existPay=document.getElementById("existPay").value;
	
	if(existPay<basic_pay){
		alert("Revised Pay Should be Greater than Old Pay");
	}
	*/
	
	if(sp_pay=="")
		sp_pay=0;
	//if(per_pay=="")
	//	per_pay=0;
	/*if(per_pay=="")
		per_pay=0;
	if(per_pay_5=="")
		per_pay_5=0;*/
	var paycom=7;
	
	var url="../../../../hrm_emp_7th_pay_revision?service=update&offid="+offid+"&eid="+eid+"&new_payfix_ref="+new_payfix_ref+"&new_payfix_date="+new_payfix_date;
	url=url+"&paycom="+paycom+"&new_effdate="+new_effdate+"&new_pay_fix_purpose="+new_pay_fix_purpose+"&basic_pay="+recentBasic+"&sp_pay="+sp_pay+"&remark="+remark+"&levelofpay="+levelofpay;
	url=url+"&payfixid="+payfixid;
	//alert(url);
	var req=getTransport();
	req.open("GET",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);
	}
	}
	else{
		
	}
	

}
function validate_cmd(){


	
	
	var val=retnullcheck();
	//alert(val)
	if(val==true)
	{
	var payarr=new Array();
	var levelarr=new Array();
	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
//	var payband=document.getElementById("payband").value;
	var levelId=document.getElementById("levelId").value;
    var payfixid=document.getElementById("new_payfix_id").value;
//	payarr=payband.split("-");
	//payband_old=payarr[0];
	
	levelarr=levelId.split(":");
	var levelofpay=levelarr[0];
	//alert("levelofpay----"+levelofpay);
//	var gpay_old="";
	var new_payfix_ref=document.getElementById("new_payfix").value;
	var new_payfix_date=document.getElementById("new_payfix_date").value;
	//if(document.getElementById("new_comm").checked==true)
	/*{
		var new_payband=document.getElementById("new_payband").value;
		var new_gpay=document.getElementById("new_gpay").value;
		var paycom=7;
		var per_pay="";
		var per_pay_5="";
	}
	else
	{
		var per_pay=document.getElementById("per_pay").value;
		var per_pay_5=document.getElementById("per_pay_5").value;
		var new_payband="";
		var new_gpay=0;
		var paycom=6;
	}*/
		
	var new_effdate=document.getElementById("new_effdate").value;
	var new_pay_fix_purpose=document.getElementById("new_pay_fix").value;
	//var basic_pay=document.getElementById("basic_pay").value;
	var sp_pay=document.getElementById("sp_pay").value;
	var remark=document.getElementById("remark").value;
	
	
	var lastBasic=document.getElementById("lastBasic").value;
	var sel = document.getElementById("basic_pay");
	var recentBasic= sel.options[sel.selectedIndex].text;
	var Previous_basic_pay=document.getElementById("Previous_basic_pay").value;
	
	//var maxeffdate = document.getElementById("lastefftfrom").value;
//	var val="";
	
	/*if(new_pay_fix_purpose=="INC"){
		
		var eff_date_result = confirm("Yours Previous Effect Date  is Rs "+maxeffdate+" Yours New Updated Effect Date is "+new_effdate+"");
	    if(eff_date_result){
	    	val=true;
	    }else{
	    	val=false;
	    }
	    
	}
	else{
		val=true;
	}*/
	
	//if(parseInt(lastBasic,0) < parseInt(basic_pay,0) ){
	var result = confirm("Yours Previous basic pay is Rs "+Previous_basic_pay+" Yours Updated Basic pay is Rs "+recentBasic+"");
	if (result) {
	
		
		
	/*var existPay=document.getElementById("existPay").value;
	
	if(existPay<basic_pay){
		alert("Revised Pay Should be Greater than Old Pay");
	}
	*/
	
	if(sp_pay=="")
		sp_pay=0;
	//if(per_pay=="")
	//	per_pay=0;
	/*if(per_pay=="")
		per_pay=0;
	if(per_pay_5=="")
		per_pay_5=0;*/
	var paycom=7;
	
	var url="../../../../hrm_emp_7th_pay_revision?service=validate&offid="+offid+"&eid="+eid+"&new_payfix_ref="+new_payfix_ref+"&new_payfix_date="+new_payfix_date;
	url=url+"&paycom="+paycom+"&new_effdate="+new_effdate+"&new_pay_fix_purpose="+new_pay_fix_purpose+"&basic_pay="+recentBasic+"&sp_pay="+sp_pay+"&remark="+remark+"&levelofpay="+levelofpay;
	url=url+"&payfixid="+payfixid;
	//alert(url);
	var req=getTransport();
	req.open("GET",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);
	}
	}
	else{
		
	}
	


}

//===================================================================================================


function getvalue()
{
//alert("hai ------------>")
	var tbodyval=document.getElementById("tbodyvalue").innerHTML="";
	if(document.getElementById("eid").value=="" || document.getElementById("eid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("eid").value;	
		var office=document.getElementById("offid").value;	
		

		
		   var url="../../../../Hrm_mst_Pay_Details_7th?service=getemployee_value&employee="+txtEmployeeid+"&office="+office;
		// alert(url);
	       var req=getTransport();
	       req.open("GET",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   newresponses(req);
	       }
	       req.send(null);
	}

}



function  newresponses(req)
{
//	var list=document.getElementById("value").innerHTML="";
	 //var tbodyval=document.getElementById("tbodyvalue").innerHTML="";
	 if(req.readyState==4)
	    {
	      if(req.status==200)
	       {  
    	 // alert(req.responseText);
	    	var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
	  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	  		//alert("command--->"+command)
	  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  		 if(command=="getemployee_value")
	  		 {
	  				if(flag=="success")
	  				{
	  					
	  					var len=baseresponse.getElementsByTagName('count').length;
	  					var tlist = document.getElementById("value");
	  					 tbodyval = document.getElementById("tbodyvalue");
	  					for ( var i =0; i <len; i++)
	           		 {
	  						
	  						
	  						
                        //  alert("pay_flag--->"+pay_flag)
						
							 
							PAY_FIXATION_ID = baseresponse
									.getElementsByTagName("PAY_FIXATION_ID")[i].firstChild.nodeValue;
							PAYLEVEL = baseresponse
							.getElementsByTagName("PAYLEVEL")[i].firstChild.nodeValue;
							
							slno = baseresponse
							.getElementsByTagName("slno")[i].firstChild.nodeValue;
							
							EFFECTIVE_FROM = baseresponse
									.getElementsByTagName("EFFECTIVE_FROM")[i].firstChild.nodeValue;
							basic = baseresponse.getElementsByTagName("basic")[i].firstChild.nodeValue;
							splpay = baseresponse
									.getElementsByTagName("splpay")[i].firstChild.nodeValue;
							levelPay = baseresponse
									.getElementsByTagName("LEVEL_OF_PAY")[i].firstChild.nodeValue;
							PAY_FIX_PURPOSE_ID= baseresponse
							.getElementsByTagName("PAY_FIX_PURPOSE_ID")[i].firstChild.nodeValue;
						//alert(GRADEPAY)
							
							var tr = document.createElement("TR");
							var td = document.createElement("TD");

							
							var td = document.createElement("td");
							var slno = document
									.createTextNode(slno);
							td.appendChild(slno);
							td.setAttribute("align", "center");
							tr.appendChild(td);
							
							var td = document.createElement("td");
							var PAY_FIXATION_ID = document
									.createTextNode(PAY_FIXATION_ID);
							td.appendChild(PAY_FIXATION_ID);
							td.setAttribute("align", "center");
							tr.appendChild(td);
							
							var td = document.createElement("td");
							var PAYLEVEL = document.createTextNode(PAYLEVEL);
							td.appendChild(PAYLEVEL);
							td.setAttribute("align", "center");
							tr.appendChild(td);

							var td = document.createElement("td");
							var levelPay = document.createTextNode(levelPay);
							td.appendChild(levelPay);
							td.setAttribute("align", "center");
							tr.appendChild(td);
							
							/*var td = document.createElement("td");
							var PAY_FIX_PURPOSE_ID = document.createTextNode(PAY_FIX_PURPOSE_ID);
							td.appendChild(PAY_FIX_PURPOSE_ID);
							td.setAttribute("align", "center");
							tr.appendChild(td);*/
							
							

							var td = document.createElement("td");
							var basic = document.createTextNode(basic);
							td.appendChild(basic);
							td.setAttribute("align", "center");
							tr.appendChild(td);

							var td = document.createElement("td");
							var splpay = document.createTextNode(splpay);
							td.appendChild(splpay);
							td.setAttribute("align", "center");
							tr.appendChild(td);

							
							var td = document.createElement("td");
							var PAY_FIX_PURPOSE_ID = document
									.createTextNode(PAY_FIX_PURPOSE_ID);
							td.appendChild(PAY_FIX_PURPOSE_ID);
							td.setAttribute("align", "center");
							tr.appendChild(td);
							
							
							var td = document.createElement("td");
							var EFFECTIVE_FROM = document
									.createTextNode(EFFECTIVE_FROM);
							td.appendChild(EFFECTIVE_FROM);
							td.setAttribute("align", "center");
							tr.appendChild(td);
							
							tbodyval.appendChild(tr);
						
 	  						
	           		 }
	  			
	  				}
	  				}
	  		  else if(command=="getinc"){
	  			if(flag=="success")
  				{
	  				
	  				//alert("response----"+req.responseText);
	  				//alert("Previous_basic_pay----"+Previous_basic_pay);
	  				
	  				maxeffdate = baseresponse
							.getElementsByTagName("maxeffdate")[0].firstChild.nodeValue;
	  				Previous_basic_pay = baseresponse
					.getElementsByTagName("Previous_basic_pay")[0].firstChild.nodeValue;
	  				document.getElementById("lastefftfrom").value=maxeffdate;
	  				document.getElementById("Previous_basic_pay").value=Previous_basic_pay;
	  				
	  				
  				}
	  		 }
	  		  else if(command=="getpaydetailsemp"){
	  			if(flag=="success")
  				{
	  				BASIC_PAY = baseresponse
					.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
	  				LEVEL_OF_PAY = baseresponse
					.getElementsByTagName("LEVEL_OF_PAY")[0].firstChild.nodeValue;
	  				
	  				//document.getElementById("hiddenBasic").value=BASIC_PAY;
	  				
	  				//LEVEL_OF_PAY=21;
	  				//getPayLevelMst(LEVEL_OF_PAY);
	  				//getlevemt(BASIC_PAY,LEVEL_OF_PAY);
  				}
	  		  }
	       }
	    }

}



function getinc(){
	
	var new_pay_fix=document.getElementById("new_pay_fix").value;
	var eid =document.getElementById("eid").value;
	
	if(new_pay_fix.trim()=='INC'){
		  var url="../../../../hrm_emp_7th_pay_revision?service=getinc&eid="+eid;
			// alert(url);
		       var req=getTransport();
		       req.open("GET",url,true);
		       req.onreadystatechange=function()
		       { 
		    	   newresponses(req);
		       }
		       req.send(null);
	}
	else{
		
	}
}
/*
function getpaydetailsemp(){
	
	var eff_from=document.getElementById("new_effdate").value;
	var eid =document.getElementById("eid").value;
	var url="../../../../Hrm_mst_Pay_Details_7th?service=getpaydetailsemp&eff_from="+eff_from+"&eid="+eid;
	 //alert(url);
       var req=getTransport();
       req.open("GET",url,true);
       req.onreadystatechange=function()
       { 
    	   newresponses(req);
       };
       req.send(null);
}*/

function getlevemt(BASIC_PAY,LEVEL_OF_PAY){
	
	/*var basic_pay=document.getElementById("basic_pay");
    var child=basic_pay.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	basic_pay.removeChild(child[c]);
    }*/
	
	
	
	var levelId=LEVEL_OF_PAY;
	var amt=BASIC_PAY;
	var url="../../../../hrm_emp_7th_pay_revision?service=getlevelamt&levelId="+levelId+"&amt="+amt;
	//alert(url)
	
     var req=getTransport();
     req.open("GET",url,true);
     req.onreadystatechange=function()
     { 
  	   newresponse(req);
     };
     req.send(null);
}
function viewDetails(i){
	//alert(paylvlArr[i])
	//alert(paylvlmatrix[i])
	/*alert("paylevslno"+paylevslno[i])
   alert(paylevslno.join(','))*/

document.getElementById("new_payfix_id").value=p_fixId[i];
document.getElementById("new_effdate").value =e_FromDate[i];
document.getElementById("new_pay_fix").value =p_poseArr[i];
document.getElementById("new_payfix_date").value =p_refDate[i];
document.getElementById("new_payfix").value= p_refNo[i];



getPayLvl(paylvlmatrix[i]);

if(paylvlmatrix[i]!=paylvlArr){
	alert("2393");

	getlevemt(paybasic[i],paylvlArr[i]);
}
else{
	alert("2398");

	getlevemt(paybasic[i],paylvlmatrix[i]);
}

paylevelidstatus=paylvlArr[i];
paylevelid=paylevslno[i];
document.getElementById("levelId").value=paylvlArr[i];
document.getElementById("basic_pay").value=paylevslno[i];
document.getElementById("sp_pay").value=splpayArr[i];
//document.getElementById("levelId").value=paylvlArr[i];

document.getElementById("CmdUpdate").disabled=false;
document.getElementById("CmdValidate").disabled=false;
document.getElementById("CmdAdd").disabled=true;



if(spyflag[i]=="Y"){
	   document.getElementById("sp_pay").disabled=false;
}else{
	   document.getElementById("sp_pay").disabled=true;
}

}