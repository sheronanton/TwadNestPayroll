var xmlHttp1 = null,xmlHttp = null;
var flag, command, response;
var pagesize = 10;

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
function clear_drop(id) {
	var size = document.getElementById(id).options.length;
	
	if (size != 1)
		;
	{
		for (h = size; h > 0; h--)

		{
			try {
			
				document.getElementById(id).remove(h);
			} catch (errorObject) {
				alert(errorObject);

			}
		}
	}
}



function load(serv) {

	var dept = "";
	var url = "";
	xmlHttp1 = getxmlhttpObject();
	if (serv == "dept") {
		
		dept = document.getElementById("department").value;

		url = "../../../../create_deputation?serv=" + serv + "&" + "key="
				+ dept;

		if (dept == "0") {
			
			clear_drop("off_deput");
		
			return;
		}

		xmlHttp1.onreadystatechange = function() {

			if (xmlHttp1.readyState == 4) {

				clear_drop("off_deput");
				
				var val = xmlHttp1.responseXML;

				var cld = val.getElementsByTagName('dprt');
				
				var place = new Array();
				var place_id = new Array();

				for ( var i = 0; i < cld.length; i++) {
					var item = cld.item(i);
					var sourceStr = item.getElementsByTagName('place').item(0).firstChild.data;
					place_id[i] = item.getElementsByTagName('place').item(0)
							.getAttribute("id");
					place[i] = sourceStr;

				}

				createDrop(place, place_id, "off_deput");

			}
		}
	} else {

		dept = document.getElementById("desg_service").value;

		url = "../../../../create_deputation?serv=" + serv + "&" + "key="
				+ dept;
		if (dept == "0") {
			
			clear_drop("desg_twad");
		
			return;
		}
		xmlHttp1.onreadystatechange = function() {

			if (xmlHttp1.readyState == 4) {
				clear_drop("desg_twad");
				var val = xmlHttp1.responseXML;
				//alert(val);

				var cld = val.getElementsByTagName('service');
				var place = new Array();
				var place_id = new Array();
				for ( var i = 0; i < cld.length; i++) {
					var item = cld.item(i);
					var sourceStr = item.getElementsByTagName('desg').item(0).firstChild.data;
					place_id[i] = item.getElementsByTagName('desg').item(0)
					.getAttribute("id");
					place[i] = sourceStr;

				}

				createDrop(place, place_id, "desg_twad");
			
			}
		}

	}

	xmlHttp1.open("GET", url, true);
	xmlHttp1.send(null);

}
function createDrop(place, place_id, id) {

	cty_ele = document.getElementById(id);
	// alert(city.length);
	try {
		if (place_id == null)
			place_id = place;
		for (i = 0; i < place.length; i++) {
			// alert(i);

			option = document.createElement("OPTION");
			option.text = place[i];
			option.value = place_id[i];
			 try
	            {
	                cty_ele.add(option);
	            }
	            catch(aa)
	            {
	                cty_ele.add(option,null);
	            }
		}

	} catch (errorObject) {
		alert(errorObject);

	}

}
function clearAll()
{
	 document.Hrm_mst_deptn_emp.name.value="";
	 document.Hrm_mst_deptn_emp.name_initial.value="";
	 document.Hrm_mst_deptn_emp.name_prf.selectedIndex=0;
	 document.Hrm_mst_deptn_emp.gpf.value="";
	 document.Hrm_mst_deptn_emp.pan_no.value="";
	 document.Hrm_mst_deptn_emp.dob.value="";
	 document.Hrm_mst_deptn_emp.gender[0].checked = false;
	 document.Hrm_mst_deptn_emp.gender[1].checked = false;
	 document.Hrm_mst_deptn_emp.hadicapped[1].checked = true;
	 document.Hrm_mst_deptn_emp.department.selectedIndex=0;
	 document.Hrm_mst_deptn_emp.doj.value="";
	 document.Hrm_mst_deptn_emp.post_or_no.value="";
	 document.Hrm_mst_deptn_emp.pod.value="";
	 document.Hrm_mst_deptn_emp.int_perio_dept.value="";
	 document.Hrm_mst_deptn_emp.remark.value="";
	 document.Hrm_mst_deptn_emp.desg_prnt.value="";
	 document.Hrm_mst_deptn_emp.off_deput.selectedIndex=0;
	 document.Hrm_mst_deptn_emp.desg_twad.selectedIndex=0;
	 document.Hrm_mst_deptn_emp.desg_service.selectedIndex=0;

	 
}
function call_Add_server()
{
	
    if(!checkNull())
   {
        return false;
   }
   
    else        
       if(!check_date())
       {
      
           return false;
       }
    
    var name=document.Hrm_mst_deptn_emp.name.value;
    var name_initial=document.Hrm_mst_deptn_emp.name_initial.value;
    var name_prf=document.Hrm_mst_deptn_emp.name_prf.value;
    var gpf=document.Hrm_mst_deptn_emp.gpf.value;
    var pan_no=document.Hrm_mst_deptn_emp.pan_no.value;
    var dob=document.Hrm_mst_deptn_emp.dob.value;
    
   
    var gender="";
    for (var i=0; i < document.Hrm_mst_deptn_emp.gender.length; i++)
       {
       if (document.Hrm_mst_deptn_emp.gender[i].checked)
          {
           gender= document.Hrm_mst_deptn_emp.gender[i].value;
          }
       }

   
   
    var hadicapped="";
   
    for (var i=0; i < document.Hrm_mst_deptn_emp.hadicapped.length;i++)
       {
       if (document.Hrm_mst_deptn_emp.hadicapped[i].checked)
          {
    	   hadicapped= document.Hrm_mst_deptn_emp.hadicapped[i].value;
          }
       }
    
    
    
    var department=document.Hrm_mst_deptn_emp.department.value;
    var doj= document.Hrm_mst_deptn_emp.doj.value;
    var post_or_no=document.Hrm_mst_deptn_emp.post_or_no.value;
    var pod= document.Hrm_mst_deptn_emp.pod.value;
    var int_perio_dept=document.Hrm_mst_deptn_emp.int_perio_dept.value;
    var remark=document.Hrm_mst_deptn_emp.remark.value;
    var desg_prnt=document.Hrm_mst_deptn_emp.desg_prnt.value;
    var off_deput=document.Hrm_mst_deptn_emp.off_deput.value;
    var desg_twad=document.Hrm_mst_deptn_emp.desg_twad.value;
   
    var url="../../../../create_deputation?name_prf="+name_prf+"&name_initial="+name_initial+"&name="+name+"&gpf="+gpf+"&department="+department+"&off_deput="+off_deput+"&desg_prnt="+desg_prnt+"&desg_twad="+desg_twad+"&doj="+doj+"&post_or_no="+post_or_no+"&pod="+pod+"&int_perio_dept="+int_perio_dept+"&gender="+gender+"&hadicapped="+hadicapped+"&dob="+dob+"&remark="+remark+"&pan_no="+pan_no;

    xmlHttp=getxmlhttpObject();
   
   
    xmlHttp.onreadystatechange=function()
    {
  
        if (xmlHttp.readyState==4 )
        {
        
            if(xmlHttp.status==200)
            {
            	
            	response = xmlHttp.responseXML.getElementsByTagName("response")[0];
    		
    			var flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="success")
                alert("Inserted Succesfully");
                
                else
                    alert("Insertion Failed");
               
      
            }
            clearAll();
        }
    };
    xmlHttp.open("POST",url,true);
    xmlHttp.send(null);
    
  
   
    }
    
   


 /*-----------------Validation for Numeric Entry --------------------------------------  */

function numbersonly1(e, t) {
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}

		return true;

	}
	if (unicode != 8 && unicode != 9) {
		
		
		if (unicode < 48 || unicode > 57)

			return false;
		
	}
	
}


 
/*-----------------------------------------------Date Comparison--------------------------------*/

function check_date()
{

    var doj=new Date(document.Hrm_mst_deptn_emp.doj.value);
    var dob=new Date(document.Hrm_mst_deptn_emp.dob.value);
    var pod=new Date(document.Hrm_mst_deptn_emp.pod.value);
    if(doj>dob)
    {
        if(pod<doj)
        {
            if(pod>dob)
            {
          
                return true;
            }
            else
            {
                alert("Mismatch in Posting Order Date and Date of Birth ");
                
                return false;
            }
           
        }
        else
        {
            alert("Mismatch in Posting Order Date and Date of Joining ");
            document.Hrm_mst_deptn_emp.pod.value="";
            document.Hrm_mst_deptn_emp.doj.value="";
            return false;
        }
       
    }
    else
    {
        alert("Mismatch in Date of Birth and Date of joining ");
        return false;
    }

 //  return true;    
   
}

/*--------------------------------------------------------------------------------------------------------*/

function checkNull() {
	
if (document.Hrm_mst_deptn_emp.name.value == "") {
		alert("Enter the Name");

		return false;
	}
	if (document.Hrm_mst_deptn_emp.department.selectedIndex == 0) {
		alert("Choose Your Department");
		return false;
	}
	if (document.Hrm_mst_deptn_emp.off_deput.selectedIndex == 0) {
		alert("Choose Your Office");
		return false;
	}

	if (document.Hrm_mst_deptn_emp.desg_prnt.value == "") {
		alert("Enter the Designation of Parent Department");

		return false;
	}
	if (document.Hrm_mst_deptn_emp.desg_service.selectedIndex == 0) {
		alert("Choose Your Service Group ");

		return false;
	}
	if (document.Hrm_mst_deptn_emp.desg_twad.selectedIndex == 0) {
		alert("Choose Your Designation");
		return false;
	}

	if (document.Hrm_mst_deptn_emp.doj.value == "") {
		alert("Enter the Date Of Joing");

		return false;
	}
	
	if (document.Hrm_mst_deptn_emp.post_or_no.value == "") {
		alert("Enter the Posting Order No");

		return false;
	}
	if (document.Hrm_mst_deptn_emp.pod.value == "") {
		alert("Enter the Date Of Posting");

		return false;
	}
	if (document.Hrm_mst_deptn_emp.int_perio_dept.value == "") {
		alert("Enter the Period Of Deputation");

		return false;
	}

	if ((document.Hrm_mst_deptn_emp.gender[0].checked == false)
			&& (document.Hrm_mst_deptn_emp.gender[1].checked == false)) {
		alert("Select The Gender");
		return false;
		
	}
	if ((document.Hrm_mst_deptn_emp.hadicapped[0].checked == false)
			&& (document.Hrm_mst_deptn_emp.hadicapped[1].checked == false)) {
		alert("Mention Your Physical Status");
		return false;
	}

	if (document.Hrm_mst_deptn_emp.dob.value == "") {
		alert("Enter the Date Of Birth");

		return false;
	}
	if (document.Hrm_mst_deptn_emp.pan_no.value == "") {
		alert("Enter the PAN CARD No");

		return false;
	}
	
	
	if (document.Hrm_mst_deptn_emp.gpf.value == "") {
		alert("Enter the GPF No");

		return false;
	}
	return true;

}



/*-----------------------Character Entry in Textbox----------------*/

function toCheck() {
	if (document.Hrm_mst_deptn_emp.name_initial.value.length > 0) {

		if (!isNaN(document.Hrm_mst_deptn_emp.name_initial.value)) {
			alert("Please Enter only Characters ");
			document.Hrm_mst_deptn_emp.name_initial.value = "";
			document.Hrm_mst_deptn_emp.name_initial.focus();
			return false;
		}
	}

	else if (document.Hrm_mst_deptn_emp.name.value.length > 0) {

		if (!isNaN(document.Hrm_mst_deptn_emp.name.value)) {
			alert("Please Enter only Characters ");
			document.Hrm_mst_deptn_emp.name.value = "";
			document.Hrm_mst_deptn_emp.name.focus();
			return false;
		}
	}

	else if (document.Hrm_mst_deptn_emp.desg_prnt.value.length > 0) {

		if (!isNaN(document.Hrm_mst_deptn_emp.desg_prnt.value)) {
			alert("Please Enter only Characters ");
			document.Hrm_mst_deptn_emp.desg_prnt.value = "";
			document.Hrm_mst_deptn_emp.desg_prnt.focus();
			return false;
		}
	}
	return true;
}


/*-----------------------------  Special Character Entry in Textbox -------------------------------------------------------------------*/


function spl_char(field) 
{
	var txtvalue;
	var i;
	txtvalue = new String(field.value);
	i = (txtvalue.indexOf("'") + txtvalue.indexOf('"'));
	i = (i + txtvalue.indexOf("<") + txtvalue.indexOf('>') + txtvalue.indexOf('%'));
	i = (i + txtvalue.indexOf("&") + txtvalue.indexOf("#") + txtvalue.indexOf("("));
	i = (i + txtvalue.indexOf("+") + txtvalue.indexOf(")") + txtvalue.indexOf("@"));
	i = (i + txtvalue.indexOf("~") + txtvalue.indexOf("`") + txtvalue.indexOf("!"));
	i = (i + txtvalue.indexOf("^") + txtvalue.indexOf("*") + txtvalue.indexOf("="));
	i = (i + txtvalue.indexOf("|") + txtvalue.indexOf(";") + txtvalue.indexOf("$"));
	i = (i + txtvalue.indexOf(",") + txtvalue.indexOf("?"));
	i = (i + txtvalue.indexOf("[") + txtvalue.indexOf("]"));
	i = (i + txtvalue.indexOf("{") + txtvalue.indexOf("}"));
	
	if (i != -26) 
	{
		alert("Special character(s) are not allowed");
		field.value="";
		field.focus();
		return false; 
	}
	else 
	{
		return true;
	}
}



function pan_len()
{
	
	if((document.Hrm_mst_deptn_emp.pan_no.value.length < 10) ||(  document.Hrm_mst_deptn_emp.pan_no.value.length >10))
	{
	alert("Enter a valid 10 digit PAN CARD NO");
	document.Hrm_mst_deptn_emp.pan_no.value = "";
	document.Hrm_mst_deptn_emp.pan_no.focus();
		return false;
	}
	
}


function gpf_len()
{
	
	if(document.Hrm_mst_deptn_emp.gpf.value.length >5)
	{
	alert("Enter a valid  GPF No");
	document.Hrm_mst_deptn_emp.gpf.value = "";
	document.Hrm_mst_deptn_emp.gpf.focus();
		return false;
	}
	
}






