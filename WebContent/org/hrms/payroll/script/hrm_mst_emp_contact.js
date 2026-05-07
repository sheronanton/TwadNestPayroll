var xmlhttp=null,xmlhttp1=null;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;

function clear() {
	pin= document.hrm_mst_emp_contact.pin.value;
	if(pin==0)
		document.hrm_mst_emp_contact.pin.value="";
	disct=document.hrm_mst_emp_contact.disct.value;
	if(disct==0)
		document.hrm_mst_emp_contact.disct.value="";
	
	phone=document.hrm_mst_emp_contact.phone.value;
	if(phone==0)
		document.hrm_mst_emp_contact.phone.value="";
	
	PerPin=document.hrm_mst_emp_contact.PerPin.value;
	if(PerPin==0)
		document.hrm_mst_emp_contact.PerPin.value="";
	
	  PerDisct=document.hrm_mst_emp_contact.PerDisct.value;
	  if(PerDisct==0)
			document.hrm_mst_emp_contact.PerDisct.value="";
	

	  Mob=document.hrm_mst_emp_contact.Mob.value;
	  if(Mob==0)
			document.hrm_mst_emp_contact.Mob.value="";
	
	  Adrs1=document.hrm_mst_emp_contact.Adrs1.value;
	  if(Adrs1=="null")
			document.hrm_mst_emp_contact.Adrs1.value="";
	  var Adrs2=document.hrm_mst_emp_contact.Adrs2.value;
	  if(Adrs2=="null")
			document.hrm_mst_emp_contact.Adrs2.value="";
	  
	  var Adrs3=document.hrm_mst_emp_contact.Adrs3.value;
	  
	  if(Adrs3=="null")
			document.hrm_mst_emp_contact.Adrs3.value="";
	  PerAdrs1=document.hrm_mst_emp_contact.PerAdrs1.value;
	  if(PerAdrs1=="null")
			document.hrm_mst_emp_contact.PerAdrs1.value="";
	  PerAdrs2=document.hrm_mst_emp_contact.PerAdrs2.value;
	  if(PerAdrs2=="null")
			document.hrm_mst_emp_contact.PerAdrs2.value="";
	  PerAdrs3=document.hrm_mst_emp_contact.PerAdrs3.value;
	  if(PerAdrs3=="null")
			document.hrm_mst_emp_contact.PerAdrs3.value="";
	  Perphone=document.hrm_mst_emp_contact.Perphone.value;
	  if(Perphone=="null")
			document.hrm_mst_emp_contact.Perphone.value="";
	  email=document.hrm_mst_emp_contact.email.value;
	  if(email=="null")
			document.hrm_mst_emp_contact.email.value="";
	  
	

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
function call_insert_server(cmd)
{
	//alert(cmd);
  var id=document.hrm_mst_emp_contact.empid.value;
  var Adrs1=document.hrm_mst_emp_contact.Adrs1.value;
  var Adrs2=document.hrm_mst_emp_contact.Adrs2.value;
  var Adrs3=document.hrm_mst_emp_contact.Adrs3.value;
  pin= document.hrm_mst_emp_contact.pin.value;
  disct=document.hrm_mst_emp_contact.disct.value;
  phone=document.hrm_mst_emp_contact.phone.value;
  
  PerAdrs1=document.hrm_mst_emp_contact.PerAdrs1.value;
  PerAdrs2=document.hrm_mst_emp_contact.PerAdrs2.value;
  PerAdrs3=document.hrm_mst_emp_contact.PerAdrs3.value;
  PerPin=document.hrm_mst_emp_contact.PerPin.value;
  PerDisct=document.hrm_mst_emp_contact.PerDisct.value;
  Perphone=document.hrm_mst_emp_contact.Perphone.value;
  email=document.hrm_mst_emp_contact.email.value;
  Mob=document.hrm_mst_emp_contact.Mob.value;
  if(pin.length==0)
	  pin=0;
  
  if(PerPin.length==0)
	  PerPin=0;
 
  if(Mob.length==0)
	  Mob=0;
  

  if(phone.length==0)
	  phone=0;
  
  if(Perphone.length==0)
  Perphone=0;
  
  if(pin.length>0)
  if(pin.length!=6)
  {
	  alert("Wrong PinCode");
	  return false;
	  
  }
  if(PerPin.length>0)
  if(PerPin.length!=6)
  {
	  alert("Wrong Permanent PinCode");
	  return false;
  }
  
 
  if(email.length>0)
  if(!validate())
  {
	  return false;
  }
xmlhttp=getxmlhttpObject();
	
if(cmd=="insert")
{
var url="../../../../hrm_mst_emp_contact?id="+id+"&Adrs1="+Adrs1+"&Adrs2="+Adrs2+"&Adrs3="+Adrs3+"&pin="+pin+"&disct="+disct+"&phone="+phone;
url+="&PerAdrs1="+PerAdrs1+"&PerAdrs2="+PerAdrs2+"&PerAdrs3="+PerAdrs3+"&PerPin="+PerPin+"&PerDisct="+PerDisct+"&Perphone="+Perphone+"&Mob="+Mob+"&email="+email+"&command=insert";
//alert(url);

xmlhttp.onreadystatechange=function()
{

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			
			var val=xmlhttp.responseXML;
			var flag=val.getElementsByTagName('flag').item(0).firstChild.data;
			if(flag=="success")
			alert("Inserted Succesfully");
			else
				alert("Insertion Failed");
		}
	}
	
};
xmlhttp.open("GET", url, true);
xmlhttp.send(null);
}
}

function validate() {
	   var reg = /^([A-Za-z0-9_\-\.])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;
	   var address = document.hrm_mst_emp_contact.email.value;
	   if(reg.test(address) == false) {
	      alert('Invalid Email Address');
	      return false;
	   }
	   return true;
	}

