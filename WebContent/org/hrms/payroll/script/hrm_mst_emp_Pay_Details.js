
var xmlHttp1=null,xmlHttpobj=null,xmlHttpreq=null,xmlHttp=null;
var sel_len=0;
var counter=0;
var field=new Array();
var winemp=null;
var grad_pay="0";
var pid=0;
var checkState="Before";
function setcounter(cot)
{
	counter=cot;
}
function new_change() {

	if(document.getElementById("new_comm1").checked==true)
	{
		document.getElementById("5pay").style.display='';
		document.getElementById("new_payband").disabled=true;
		document.getElementById("new_gpay").disabled=true;
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
	}
	else
	{
		document.getElementById("5pay").style.display='none';
		document.getElementById("new_payband").disabled=false;
		document.getElementById("new_gpay").disabled=false;
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
	}

	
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
function new_change1() {

	if(document.getElementById("new_comm1").checked==true)
	{
		document.getElementById("5pay").style.display='';
		document.getElementById("new_payband").disabled=true;
		document.getElementById("new_gpay").disabled=true;
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
	}
	else
	{
		document.getElementById("5pay").style.display='none';
		document.getElementById("new_payband").disabled=false;
		document.getElementById("new_gpay").disabled=false;
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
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
				alert(flag);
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
	
			
			 if(APPLICABLE_PAY_COMMSN==6)
				 document.hrm_mst_emp_Pay_Details.comm[0].checked=true;
			 else
				 document.hrm_mst_emp_Pay_Details.comm[1].checked=true;
			 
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
	

		
		   var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getemployee_payfix_new&employee="+txtEmployeeid+"&office="+office;
//		 alert("url is---->"+url);
	       var req=getTransport();
	       req.open("POST",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   newresponse(req);
	       }
	       req.send(null);
	}
}


function newresponse(req){
    if(req.readyState==4)
    {
      if(req.status==200)
       {  
//    	 alert(req.responseText);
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
  		else if(command=="getEmployee"){
  			if(flag=="success"){
  				
  				var cnt = baseresponse.getElementsByTagName("count")[0].firstChild.nodeValue;
  				
  				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
  				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
  				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
  				document.getElementById("ename").value=empname;
  				document.getElementById("edesg").value=DESIGNATION;
  				if(cnt >1)
  					{
  				fixid= baseresponse.getElementsByTagName("fixid")[0].firstChild.nodeValue;
  				PAY_FIX_PURPOSE_ID= baseresponse.getElementsByTagName("PAY_FIX_PURPOSE_ID")[0].firstChild.nodeValue;
  				APPLICABLE_PAY_COMMSN= baseresponse.getElementsByTagName("APPLICABLE_PAY_COMMSN")[0].firstChild.nodeValue;
  				payband= baseresponse.getElementsByTagName("payband")[0].firstChild.nodeValue;
  				grad= baseresponse.getElementsByTagName("grad")[0].firstChild.nodeValue;
  				BASIC_PAY= baseresponse.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
  				SPL_PAY= baseresponse.getElementsByTagName("SPL_PAY")[0].firstChild.nodeValue;
  				EFFECTIVE_FROM= baseresponse.getElementsByTagName("EFFECTIVE_FROM")[0].firstChild.nodeValue;
  				PAY_FIX_ORDER_REF_NO= baseresponse.getElementsByTagName("PAY_FIX_ORDER_REF_NO")[0].firstChild.nodeValue;
  				PAY_FIX_ORDER_REF_DATE= baseresponse.getElementsByTagName("PAY_FIX_ORDER_REF_DATE")[0].firstChild.nodeValue;
  				
  				
  				
  				document.getElementById("payfix_id").value=fixid;
  				document.getElementById("payfix").value=PAY_FIX_ORDER_REF_NO;
  				
  				document.getElementById("payfix_date").value=PAY_FIX_ORDER_REF_DATE;
  				if(APPLICABLE_PAY_COMMSN==6)
  					document.getElementById("A").checked=true;
  				else
  					document.getElementById("B").checked=true;
  				
  				document.getElementById("payband").value=payband;
  				document.getElementById("gpay").value=grad;  		
  				
  				
  				document.getElementById("effdate").value=EFFECTIVE_FROM;
  				document.getElementById("pay_fix").value=PAY_FIX_PURPOSE_ID;
  	
  				document.getElementById("basic").value=BASIC_PAY;
  				document.getElementById("splpay").value=SPL_PAY;
  					}
  				else
  					{
  						alert("Pay Details Not Found for this Employee");
  						
  						document.getElementById("payfix_id").value="";
  		  				document.getElementById("payfix").value="";
  		  				
  		  				document.getElementById("payfix_date").value="";
  		  				
  		  					document.getElementById("A").checked=true;
  		  			
  		  				
  		  				document.getElementById("payband").value="";
  		  				document.getElementById("gpay").value="";  		
  		  				
  		  				
  		  				document.getElementById("effdate").value="";
  		  				document.getElementById("pay_fix").value="";
  		  	
  		  				document.getElementById("basic").value="";
  		  				document.getElementById("splpay").value="";
  		  				
  		  				
  					}
  				getvalue();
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
  				
  					document.getElementById("A").checked=true;
  			
  				
  				document.getElementById("payband").value="";
  				document.getElementById("gpay").value="";  		
  				
  				
  				document.getElementById("effdate").value="";
  				document.getElementById("pay_fix").value="";
  	
  				document.getElementById("basic").value="";
  				document.getElementById("splpay").value="";
  			}
  			
  			
  			}
  	
  		
  			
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
	else
	{
		if(document.getElementById("new_comm").checked==true)
		{
			if(document.getElementById("new_payband").selectedIndex==0)
			{
				alert("Select Pay Band ");
				return false;
			}
			else if(document.getElementById("new_gpay").selectedIndex==0)
			{
				alert("Select Grade Pay ");
				return false;
			}
			else
			{
				return true;
			}
		}
		else
		{
			return true;
		}
	}
}
function insert_cmd()
{
	
	var val=retnullcheck()
	if(val==true)
	{
	var payarr=new Array();
	
	var offid=document.getElementById("offid").value;
	var eid=document.getElementById("eid").value;
	var payband=document.getElementById("payband").value;

	payarr=payband.split("-");
	payband_old=payarr[0];
	
	var gpay_old="";
	var new_payfix_ref=document.getElementById("new_payfix").value;
	var new_payfix_date=document.getElementById("new_payfix_date").value;
	if(document.getElementById("new_comm").checked==true)
	{
		var new_payband=document.getElementById("new_payband").value;
		var new_gpay=document.getElementById("new_gpay").value;
		var paycom=6;
		var per_pay="";
		var per_pay_5="";
	}
	else
	{
		var per_pay=document.getElementById("per_pay").value;
		var per_pay_5=document.getElementById("per_pay_5").value;
		var new_payband="";
		var new_gpay=0;
		var paycom=5;
	}
	
	var new_effdate=document.getElementById("new_effdate").value;
	var new_pay_fix_purpose=document.getElementById("new_pay_fix").value;
	var basic_pay=document.getElementById("basic_pay").value;
	var sp_pay=document.getElementById("sp_pay").value;
	var remark=document.getElementById("remark").value;
	
	
	if(sp_pay=="")
		sp_pay=0;
	if(per_pay=="")
		per_pay=0;
	if(per_pay=="")
		per_pay=0;
	if(per_pay_5=="")
		per_pay_5=0;

	
	var url="../../../../Hrm_mst_Pay_Details?service=Add&offid="+offid+"&eid="+eid+"&payband_old="+payband_old+"&gpay_old="+gpay_old+"&new_payfix_ref="+new_payfix_ref+"&new_payfix_date="+new_payfix_date+"&new_payband="+new_payband+"&new_gpay="+new_gpay;
	url=url+"&paycom="+paycom+"&per_pay="+per_pay+"&per_pay_5="+per_pay_5+"&new_effdate="+new_effdate+"&new_pay_fix_purpose="+new_pay_fix_purpose+"&basic_pay="+basic_pay+"&sp_pay="+sp_pay+"&remark="+remark;
//	alert(url);
	var req=getTransport();
	req.open("GET",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);
	}
}
//===================================================================================================


function getvalue()
{
//alert("hai ------------>")
	
	if(document.getElementById("eid").value=="" || document.getElementById("eid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("eid").value;	
		var office=document.getElementById("offid").value;	
		

		
		   var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getemployee_value&employee="+txtEmployeeid+"&office="+office;
		// alert(url);
	       var req=getTransport();
	       req.open("POST",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   newresponses(req);
	       }
	       req.send(null);
	}

}



function  newresponses(req)
{
	
	var list=document.getElementById("value").innerHTML="";
	 if(req.readyState==4)
	    {
	      if(req.status==200)
	       {  
    	// alert(req.responseText);
	    	var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
	  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	  		
	  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  		 if(command=="getemployee_value")
	  		 {
	  				if(flag=="success")
	  				{
	  					
	  					var len=baseresponse.getElementsByTagName('count').length;
	  					var tlist = document.getElementById("value");
	  					for ( var i =0; i <len; i++)
	           		 {
	  				
	           			PAY_FIXATION_ID= baseresponse.getElementsByTagName("PAY_FIXATION_ID")[i].firstChild.nodeValue;
	           			PAY= baseresponse.getElementsByTagName("PAY")[i].firstChild.nodeValue;
	           			PAY_FIX_PURPOSE_ID= baseresponse.getElementsByTagName("PAY_FIX_PURPOSE_ID")[i].firstChild.nodeValue;
	           			EFFECTIVE_FROM= baseresponse.getElementsByTagName("EFFECTIVE_FROM")[i].firstChild.nodeValue;
	           			GRADEPAY= baseresponse.getElementsByTagName("GRADEPAY")[i].firstChild.nodeValue;
	           			GRADEPAY_CODE= baseresponse.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue;
	           			basic= baseresponse.getElementsByTagName("basic")[i].firstChild.nodeValue;
	           			splpay= baseresponse.getElementsByTagName("splpay")[i].firstChild.nodeValue;
	           			
	  				
	  				
	  				 
	  				
	  				var tr=document.createElement("TR");
	  				 var td=document.createElement("TD");
	  				 
	  				 var td=document.createElement("td");
	  			     var PAY_FIXATION_ID=document.createTextNode(PAY_FIXATION_ID);
	  			     td.appendChild(PAY_FIXATION_ID);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);    
	  			     
	  			     var td=document.createElement("td");
	  			     var PAY=document.createTextNode(PAY);
	  			     td.appendChild(PAY);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);   
	  			     
	  			    var td=document.createElement("td");
	  			    var gpay=GRADEPAY_CODE+'-'+GRADEPAY;
	  			     var gpay=document.createTextNode(gpay);
	  			     td.appendChild(gpay);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);   

	  			     var td=document.createElement("td");
	  			     var basic=document.createTextNode(basic);
	  			     td.appendChild(basic);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);  
	  			     
	  			     var td=document.createElement("td");
	  			     var splpay=document.createTextNode(splpay);
	  			     td.appendChild(splpay);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);  
	  			     
	  			     var td=document.createElement("td");
	  			     var PAY_FIX_PURPOSE_ID=document.createTextNode(PAY_FIX_PURPOSE_ID);
	  			     td.appendChild(PAY_FIX_PURPOSE_ID);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);   
	  			     
	  			     var td=document.createElement("td");
	  			     var EFFECTIVE_FROM=document.createTextNode(EFFECTIVE_FROM);
	  			     td.appendChild(EFFECTIVE_FROM);
	  			     td.setAttribute("align", "center");                
	  			     tr.appendChild(td);  
	  			     
	  			     tlist.appendChild(tr);
	           		 }
	  			
	  				}
	  				}
	       }
	    }
}