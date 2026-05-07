var xmlhttp;
function getxmlhttpObject()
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
function getElementSubTypes(formname){
	xmlhttp=getxmlhttpObject();
	if(xmlhttp==null){
	    alert("Your browser doesnot support AJAX");
	    return;
	}
	var tlist = document.getElementById("tlist");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	element_type_id=document.getElementById("element_type").value;
	url="../../../../Hrm_Pay_Elements_Get_Details?command=getSubType&element_type_id="+element_type_id;
	url=url+"&sid="+Math.random();
	xmlhttp.open("POST",url,true);
 	xmlhttp.onreadystatechange=function()
 	{
 		 if(xmlhttp.readyState==4)
	     { 
	         if(xmlhttp.status==200)
	         {
			     response=xmlhttp.responseXML.getElementsByTagName("response")[0];
			     res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			  	if(res=="success")
			  	{
			  		    var len = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
			  			document.getElementById('element_sub_type').length = 1;
			  			for ( var i =0; i <len; i++) {
			  				var INSTN_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
			  				var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_NAME")[i].firstChild.nodeValue;
				    		 var opt = document.createElement("option");
			    			 opt.setAttribute('value',INSTN_ID);
			    			 opt.innerHTML =INSTN_NAME;
			    			 document.forms[formname].elements["element_sub_type"].appendChild(opt);
				    	  }
				 }
	         }
	     }
 	};
 	xmlhttp.send(null);
}

function getElementNames(formname){
	call('get');
	xmlhttp=getxmlhttpObject();
	if(xmlhttp==null){
	    alert("Your browser doesnot support AJAX");
	    return;
	}  
	element_sub_type_id=document.getElementById("element_sub_type").value;
	url="../../../../Hrm_Pay_Elements_Get_Details?command=getElementNames&element_sub_type_id="+element_sub_type_id;
	url=url+"&sid="+Math.random();
 	xmlhttp.open("POST",url,true);
 	xmlhttp.onreadystatechange=function()
 	{
 		if(xmlhttp.readyState==4)
	     { 
	         if(xmlhttp.status==200)
	         {
			     response=xmlhttp.responseXML.getElementsByTagName("response")[0];
			     res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			  	if(res=="success")
			  	{
			  		    var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
			  			document.getElementById('element_name').length = 1;
			  			for ( var i =0; i <len; i++) {
			  				var INSTN_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
			  				var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
				    		 var opt = document.createElement("option");
			    			 opt.setAttribute('value',INSTN_ID);
			    			 opt.innerHTML =INSTN_NAME;
			    			 document.forms[formname].elements["element_name"].appendChild(opt);
				    	  }
				 }
	         }
	     }
 	};
 	xmlhttp.send(null);  
}

