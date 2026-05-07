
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



function metnew()
{


    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("This Employee Retired!");
                        }
                        else
                        {
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("loading failure");
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

    getPayDetails();
  


}

function getPayDetails()
{
	
	var empn = document.getElementById("txtEmployeeid").value;  
	url="../../../../hrm_pay_band_deails_getExists.html?&pay_fix_mst.emp_id="+empn;
	var req=getTransport();
	req.open("GET",url,true);   

	req.onreadystatechange=function()
	{

		processResponse(req);
	};   
	req.send(null);
	
	
	
	
	
}
function Loadgpay()
{
	var new_payband=document.getElementById("new_payband").value;
	url="../../../../hrm_pay_band_deails_Loadgpay.html?&pay_fix_mst.pay_band="+new_payband;
	var req=getTransport();
	req.open("GET",url,true);   
	var gradepay=document.getElementById("new_gpay");
    var child=gradepay.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	gradepay.removeChild(child[c]);
    }
	req.onreadystatechange=function()
	{
		processResponse(req);
	};   
	req.send(null);
}
function Add()
{
	if(document.getElementById("new_payfix").value=="" || document.getElementById("new_payfix").length==0)
	{
		alert("Enter Pay fix Order Reference No.");
	}
	else if(document.getElementById("new_payfix_date").value=="" || document.getElementById("new_payfix_date").length==0)
	{
		alert("Enter Pay Fix Order Reference Date");
	}
	
	else if(document.getElementById("new_payband").value==0 || document.getElementById("new_payband").length==0 )
	{
		alert("Select PayBand ");
	}
	else if(document.getElementById("new_gpay").value==0 || document.getElementById("new_gpay").length==0)
	{
		alert("Select Grade Pay");
	}
	else if(document.getElementById("new_effdate").value=="" || document.getElementById("new_effdate").length==0)
	{
		alert("Enter Effective Date");
		
	}
	else if(document.getElementById("new_pay_fix_purpose").value==0 || document.getElementById("new_pay_fix_purpose").length==0)
	{
		alert("Select Pay Fixation Purpose");
	}
	else if(document.getElementById("pay_ele_val1").value=="" || document.getElementById("pay_ele_val1").length==0)
	{
		alert(" Enter Basic Pay Amount");
	}
	
	
	else 
	{
	var office_id=document.getElementById("txtOffId").value;
	var empn = document.getElementById("txtEmployeeid").value;  
	var new_payfix = document.getElementById("new_payfix").value;
	var new_payfix_date=document.getElementById("new_payfix_date").value;
	var new_comm1=document.getElementById("new_comm").value;
	if(new_comm1=='After')
		new_comm=6;
	else
		new_comm=5;
	var new_payband=document.getElementById("new_payband").value;
	var new_gpay=document.getElementById("new_gpay").value;
	var new_effdate=document.getElementById("new_effdate").value;
	var new_pay_fix_purpose=document.getElementById("new_pay_fix_purpose").value;
	var pay_ele_val1=document.getElementById("pay_ele_val1").value;
	if(document.getElementById("pay_ele_val2").value!="")
	var pay_ele_val2=document.getElementById("pay_ele_val2").value;
	else
		pay_ele_val2=0;
	var remarks=document.getElementById("remark").value;
	
	url="../../../../hrm_pay_band_deails_Add.html?&pay_fix_mst.emp_id="+empn+"&pay_fix_mst.order_ref_no="+new_payfix+"&pay_fix_mst.order_ref_date="+new_payfix_date;
	url=url+"&pay_fix_mst.office_id="+office_id+"&pay_fix_mst.effective_from="+new_effdate+"&pay_fix_mst.remarks="+remarks+"&pay_fix_mst.pay_fix_purpose="+new_pay_fix_purpose;
	url=url+"&pay_fix_mst.pay_band="+new_payband+"&pay_fix_mst.grade_pay="+new_gpay+"&pay_fix_mst.basic_pay="+pay_ele_val1+"&pay_fix_mst.pay_comm="+new_comm;
	url=url+"&pay_fix_trn.emp_id="+empn+"&pay_fix_trn.office_id="+office_id+"&pay_fix_trn.pay_element_value="+pay_ele_val1+"&pay_fix_trn.pay_element_id=E01";
	url=url+"&splpay.payvalue="+pay_ele_val2+"&splpay.payelement=E02";
	
	
	var req=getTransport();
	req.open("GET",url,true);   

	req.onreadystatechange=function()
	{
		processResponse(req);
	};   
	req.send(null);

	}
	
	
	
	
}

function new_change1() {

	 
	  document.getElementById("payrow3").style.display='';

	  document.getElementById("payrow4").style.display='';
	  document.getElementById("payrowda").style.display='';
		var Dval=document.hrm_mst_emp_Pay_Details.new_comm.length;
		for (index=0;index < Dval;index++) {
			if (document.hrm_mst_emp_Pay_Details.new_comm[index].checked) {
				if(document.hrm_mst_emp_Pay_Details.new_comm[index].value=="After")
				{
		
					document.getElementById("new_payband").disabled = false;
					document.getElementById("new_gpay").disabled = false;
					checkState="After";
				}
				else
				{
				document.getElementById("new_payband").disabled = true;
				document.getElementById("new_gpay").disabled = true;
				document.getElementById('new_payband').value="0";
				clear_drop('new_gpay');
				document.getElementById('new_gpay').value="0";
				checkState="Before";
				}
				break;
			}
		}


	
}

function new_change() {

	 
	  document.getElementById("payrow3").style.display='none';

	  document.getElementById("payrow4").style.display='none';
	  document.getElementById("payrowda").style.display='none';
	
	var Dval=document.hrm_mst_emp_Pay_Details.new_comm.length;
	for (index=0;index < Dval;index++) {
		if (document.hrm_mst_emp_Pay_Details.new_comm[index].checked) {
			if(document.hrm_mst_emp_Pay_Details.new_comm[index].value=="After")
			{
	
				document.getElementById("new_payband").disabled = false;
				document.getElementById("new_gpay").disabled = false;
				checkState="After";
			}
			else
			{
			document.getElementById("new_payband").disabled = true;
			document.getElementById("new_gpay").disabled = true;
			document.getElementById('new_payband').value="0";
			clear_drop('new_gpay');
			document.getElementById('new_gpay').value="0";
			checkState="Before";
			}
			break;
		}
	}


	
}


function change() {

	 
	  document.getElementById("payele3").style.display='none';

	  document.getElementById("payele4").style.display='none';
	  document.getElementById("payeleda").style.display='none';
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
		
			clear_drop('gpay');
			
			checkState="Before";
			}
			break;
		}
	}


	
}
function change1() {

	 
	  document.getElementById("payele3").style.display='';

	  document.getElementById("payele4").style.display='';
	  document.getElementById("payeleda").style.display='';
	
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
			
			clear_drop('gpay');
			checkState="Before";
			}
			break;
		}
	}


	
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




function processResponse(req)
{
	
	 if(req.readyState==4)
    { 
		
    	
        if(req.status==200)
        {  
       	
       	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
       	
     	     updateResponse(baseResponse);
        }
    }
	 
}
function updateResponse(response)
{
	 
	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	
	if(res=="success")
	{
		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getExists")
		{
			
			var pay_id=response.getElementsByTagName("payfixid")[0].firstChild.nodeValue;
			var refno=response.getElementsByTagName("refno")[0].firstChild.nodeValue;
			var refdate=response.getElementsByTagName("refdate")[0].firstChild.nodeValue;
			var paycomm=response.getElementsByTagName("paycomm")[0].firstChild.nodeValue;
			var payband=response.getElementsByTagName("payband")[0].firstChild.nodeValue;
			var gradepay=response.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
			var effectfrom=response.getElementsByTagName("effectfrom")[0].firstChild.nodeValue;
			var paypurpose=response.getElementsByTagName("paypurpose")[0].firstChild.nodeValue;
			var basicpay=response.getElementsByTagName("basicpay")[0].firstChild.nodeValue;
	        document.getElementById("payfix_id").value=pay_id;
	        document.getElementById("payfix").value=refno;
	        document.getElementById("payfix_date").value=refdate;
	        if(paycomm==6)
	            	document.getElementById("sixthcomm").checked=true;
	        else
	        	   document.getElementById("fifthcomm").checked=true;
	       
	        document.getElementById("payband").value=payband;
	        document.getElementById("gpay").value=gradepay;
	        document.getElementById("effdate").value=effectfrom;
	        document.getElementById("pay_fix_purpose").value=paypurpose;
	        document.getElementById("pay_ele_val_old1").value=basicpay;
	        
			
			
		}
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
		{
			alert("Record Saved Successfully");
			location.reload(true);
		}
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Loadgpay")
		{
			var count=response.getElementsByTagName("count");
	         var itemcombo=document.getElementById("new_gpay");
	         for(var i=0;i<count.length;i++)
	         {
	            var sub_id=response.getElementsByTagName("gradepaycode")[i].firstChild.nodeValue;
	            var sub_desc=response.getElementsByTagName("gradepay")[i].firstChild.nodeValue;
	            var opt =document.createElement("option"); 
	            var text=document.createTextNode(sub_desc);
	            opt.setAttribute("value",sub_id);
	            opt.appendChild(text);
	            itemcombo.appendChild(opt);  
	         }
		
		}
	
}
}


