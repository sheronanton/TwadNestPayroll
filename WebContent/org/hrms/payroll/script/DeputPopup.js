var department="";
var xmlHttp=null;
var response=null;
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



function submit_btn()
 {
	
 var id="";
 var check=0;
 
 //alert(document.Deput_EmpSearch.empid.length);
	for (var i=0; i < document.Deput_EmpSearch.empid.length; i++)
	   {
	   if (document.Deput_EmpSearch.empid[i].checked)
	      {
		  id= document.Deput_EmpSearch.empid[i].value;
		 check++;
	      }
	   }
	if(check==0)
	{
		alert("Select the Employee");
		return false;
	}
//Minimize();
	window.close();
 window.opener.call_frm_cld(id);
 return true;
 }
 function Minimize() 
{
window.resizeTo(0,0);
window.screenX = screen.width;
window.screenY = screen.height;
opener.window.focus();
}
 

 function changepagesize() {
 	pagesize = 5;
 	var cmbpage = document.getElementById("cmbpage");
 	var len = response.getElementsByTagName('employee').length;
 	try {
 		cmbpage.innerHTML = "";
 	} catch (e) {
 		cmbpage.innerText = "";
 	}

 	
 	var i = 1;
 	for (i = 1; i <= ((len / pagesize) + 1); i++) {
 		var option = document.createElement("OPTION");
 		option.text = i;
 		option.value = i;
 		try {
 			cmbpage.add(option);
 		} catch (errorObject) {
 			cmbpage.add(option, null);
 		}
 	}
 	changepage();

 }
 
 function deleteRow(tableID) {
     try {
    	 deltable = document.getElementById('load_row');
     var rowcount = deltable.rows.length-2;
//alert(rowcount);
     for(var i=1; i<=rowcount; i++) {
            deltable.deleteRow(i);
            rowcount--;
            i--;
            
         }
     

     }
    catch(e) {
         alert(e);
     }
 }

 
 function changepage() {
	 var cld=response.getElementsByTagName('employee');
 	var len = cld.length;

 	var pageno = document.getElementById("cmbpage").value;

 	var ul = 0, ll = 0;

 	ul = pageno * pagesize;
 	ll = ul - pagesize;
 	var name="",id="",desg="",podate="";
 	try
 	{
 		deleteRow();
 		
// 		alert(len);
 		if(len>0)
 		{
 	for ( var i = ll; i < ul&&i<len; i++) {
 		
		document.getElementById("table_content").style.display="block";
    	var item = cld.item(i);
		name = item.firstChild.data;
		id=item.getAttribute("id");
		desg=item.getAttribute("desgTwad");
		podate=item.getAttribute("Orderdate");
		table = document.getElementById('load_row');
		 
            var rowCount = table.rows.length-1;
            var row = table.insertRow(rowCount);
 
            var cell1 = row.insertCell(0);
            var element1 = document.createElement("input");
            element1.type = "radio";
            element1.value=id;
            element1.id="empid";
            element1.name="empid";
            cell1.appendChild(element1);
            
            var cell2 = row.insertCell(1);
            cell2.innerHTML = name;
            
            var cell3 = row.insertCell(2);
            cell3.innerHTML = desg;
            
            var cell4= row.insertCell(3);
            cell4.innerHTML = podate;
            
          //  document.getElementById('load_row');
		//alert(name+" "+id+" "+desg+" "+podate);
	
        }
 		}
 		else
 		{
 			alert("No Employee to Select");
 		}
 	}
 	catch(err)
 	{
 		//document.getElementById("table_content").style.display="none";
 		
 	}

 

 }
 
 function load()
 {
	 department=document.getElementById("department").value;
	 var url="../../../../DeputPopup?department="+department;
	 var table="";
		xmlHttp=GetXmlHttpObject();
	
	 xmlHttp.onreadystatechange=function()
		{
		// alert(xmlHttp.readyState);
			if (xmlHttp.readyState==4 )
			{
				if(xmlHttp.status==200)
				{
					var val=xmlHttp.responseXML;
					response=val;
					var cld=response.getElementsByTagName('employee');
					changepagesize();
			         
				}
			}
		};
	 
	
		xmlHttp.open("GET",url,true);
		xmlHttp.send(null);
	
 }