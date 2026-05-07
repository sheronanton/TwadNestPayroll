var xmlHttp1=null,xmlHttpobj=null,xmlHttpreq=null,xmlHttp=null;
var sel_len=0;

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

function call_update_server()
{
	if(!checkNull())
	{
		return;
	}
	
	else{          
		if(!check_date())
		{
			return;
		}
	var id=document.Hrm_mst_deptn_emp.element_id.value;
	var name=document.Hrm_mst_deptn_emp.name.value;
	var name_initial=document.Hrm_mst_deptn_emp.name_initial.value;
	var name_prf=document.Hrm_mst_deptn_emp.name_prf.value;
	var gpf=document.Hrm_mst_deptn_emp.gpf.value;
	var pan=document.Hrm_mst_deptn_emp.pan_no.value;
	var dob=document.Hrm_mst_deptn_emp.dob.value;
	var gender="";
	for (var i=0; i < document.Hrm_mst_deptn_emp.gender.length; i++)
	   {
	   if (document.Hrm_mst_deptn_emp.gender[i].checked)
	      {
		   gender= document.Hrm_mst_deptn_emp.gender[i].value;
	      }
	   }

	
	
	var had="";
	
	for (var i=0; i < document.Hrm_mst_deptn_emp.hadicapped.length;i++)
	   {
	   if (document.Hrm_mst_deptn_emp.hadicapped[i].checked)
	      {
		   had= document.Hrm_mst_deptn_emp.hadicapped[i].value;
	      }
	   }
	
	var department=document.Hrm_mst_deptn_emp.department.value;
	var doj= document.Hrm_mst_deptn_emp.doj.value;
	var post_or_no=document.Hrm_mst_deptn_emp.post_or_no.value;
	var pod= document.Hrm_mst_deptn_emp.pod.value;
	var int_perio_dept=document.Hrm_mst_deptn_emp.int_perio_dept.value;
	var remark=	document.Hrm_mst_deptn_emp.remark.value;
	var desg_service=document.Hrm_mst_deptn_emp.desg_service.value;
	var desg_prnt=document.Hrm_mst_deptn_emp.desg_prnt.value;
	var offdeput=document.Hrm_mst_deptn_emp.off_deput.value;
	var desdeput=document.Hrm_mst_deptn_emp.desg_twad.value;
	
	var url="../../../../Hrm_mst_deput_employees_edit?id="+id+"&name_prf="+name_prf+"&name_initial="+name_initial+"&name="+name+"&gpf="+gpf+"&department="+department+"&off_deput="+offdeput+"&desg_prnt="+desg_prnt+"&desg_service="+desg_service+"&desg_twad="+desdeput+"&doj="+doj+"&post_or_no="+post_or_no+"&pod="+pod+"&int_perio_dept="+int_perio_dept+"&gender="+gender+"&hadicapped="+had+"&dob="+dob+"&remark="+remark+"&pan="+pan;
	
	xmlHttp=GetXmlHttpObject();
	xmlHttp.open("GET",url,true);
	
	xmlHttp.onreadystatechange=function()
	{
		if (xmlHttp.readyState==4 )
		{
			if(xmlHttp.status==200)
			{
				var val=xmlHttp.responseXML;
				var flag=val.getElementsByTagName('status').item(0).firstChild.data;
				
				if(flag=="success")
				{
					alert("Updated Succesfully");
					window.location.reload(true);
				}
				
				else
					alert("Updated Failed");
			}
		}
	};
	
	xmlHttp.send(null);
	}
}





function clear_drop(id)
{
var size=document.getElementById(id).options.length;
	//alert(size);
	if(size!=1);
	{
		for(h=size;h>0;h--)
		
	{
	try{
		//alert(h);
	document.getElementById(id).remove(h);
		}
	catch (errorObject) {
		alert(errorObject);
           
        }
}
}
}

function load(serv)
{
	
var dept="";
var url="";

if(serv=="dept")
{
	xmlHttpobj=GetXmlHttpObject();
 dept= document.getElementById("department").value;
 url="../../../../Hrm_mst_deput_employees?serv="+serv+"&"+"key="+dept;

 if(dept=="0")
{
 //------------
 clear_drop("off_deput");
 //--------------
return;
}
 xmlHttpobj.open("GET",url,true);
xmlHttpobj.onreadystatechange=function()
{
	//alert(xmlHttp1.readyState);
	
			if (xmlHttpobj.readyState==4 )
			{
				if(xmlHttpobj.status==200)
				{
					clear_drop("off_deput");
					var val=xmlHttpobj.responseXML;
					var cld=val.getElementsByTagName('dprt');
					var place=new Array();
					var place_id=new Array();
					
					for(var i=0;i<cld.length;i++)
					{
				    	var item = cld.item(i);
						var sourceStr = item.getElementsByTagName('place').item(0).firstChild.data;
						place_id[i]=item.getElementsByTagName('place').item(0).getAttribute("id");
						place[i]=sourceStr;
						//alert(place[i]+" "+place_id[i]);
					}
				
				createDrop(place,place_id,"off_deput");
				}
			}
				
			
	
	};
	
	xmlHttpobj.send(null);
}
else
{
	xmlHttp1=GetXmlHttpObject();
dept=document.getElementById("desg_service").value;

url="../../../../Hrm_mst_deput_employees?serv="+serv+"&"+"key="+dept;
if(dept=="0")
{
 //------------
 clear_drop("desg_twad");
 //--------------
return false;
}
xmlHttp1.open("GET",url,true);
xmlHttp1.onreadystatechange=function(){
	if (xmlHttp1.readyState==4 )
	{
		if(xmlHttp1.status==200)
		{
		clear_drop("desg_twad");
		var val=xmlHttp1.responseXML;
		
		var cld=val.getElementsByTagName('service');
		var place=new Array();
		var place_id=new Array();
		for(var i=0;i<cld.length;i++)
		{
    	var item = cld.item(i);
		var sourceStr =
  item.getElementsByTagName('desg').item(0).firstChild.data;
		place_id[i]=item.getElementsByTagName('desg').item(0).getAttribute("id");

		place[i]=sourceStr;
		
		}
		
		createDrop(place,place_id,"desg_twad");
		  //alert(cld[i].nodeName);
		document.Hrm_mst_deptn_emp.off_deput.value=off_deput;
		document.Hrm_mst_deptn_emp.desg_twad.value=desg_deput;
	}
}
};


xmlHttp1.send(null);
}


//alert("end");
return;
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
//alert(place_id[i]);	
cty_ele.add(option,null);
}

}
catch (errorObject) {
alert(errorObject);
           
        }

}
function call_frm_cld(id)
{
	window.focus();
//alert("here"+id);
var d1=parseInt(id, 10);
	 xmlHttpreq=GetXmlHttpObject();
	var srv="update";
	url="../../../../Hrm_mst_deput_employees?serv="+srv+"&"+"key="+d1;
	xmlHttpreq.open("GET",url,true);
	xmlHttpreq.onreadystatechange=function()
	{
		if (xmlHttpreq.readyState==4)
		{
			var val=xmlHttpreq.responseXML;
			var flag=val.getElementsByTagName('status').item(0).firstChild.data;
			
			if(flag=="success")
			{
			var cld=val.getElementsByTagName('details');
			var data=new Array();
			for(var i=0;i<cld.length;i++)
			{
	    	var item = cld.item(i);
			var sourceStr =
	  item.getElementsByTagName('data').item(0).firstChild.data;
			
			data[i]=sourceStr;
			//alert(i+" "+sourceStr)
			}
			//--------------------------------
			var cld1=val.getElementsByTagName('twad_dsg');
			var data1=new Array();
			
	    	var item1 = cld1.item(0);
			var data1 =
	  item1.getElementsByTagName('desg').item(0).firstChild.data;
			
			
		//	alert(i+" "+sourceStr)
			//---------------------------------------------
			
			Add_2_fields(data,data1);
			
		}
			else
			{
				alert("Not avail");
			}
		}

		}

	
	
	
	xmlHttpreq.send(null);

}

var off_deput="",desg_deput="";
function Add_2_fields(data,data1)
{
//alert(data1);
document.Hrm_mst_deptn_emp.element_id.value=data[0];
document.Hrm_mst_deptn_emp.name.value=data[1];
document.Hrm_mst_deptn_emp.name_initial.value=data[2];
document.Hrm_mst_deptn_emp.name_prf.value=data[3];
document.Hrm_mst_deptn_emp.gpf.value=data[4];
document.Hrm_mst_deptn_emp.pan_no.value=data[5];
document.Hrm_mst_deptn_emp.dob.value=data[6];

if(data[7]=="M")
{	
	document.Hrm_mst_deptn_emp.gender[0].checked=true;

}else {
	if(data[7]=="F")
	{	
		document.Hrm_mst_deptn_emp.gender[1].checked=true;

	}
}



if(data[8]=="Y")
{	
	document.Hrm_mst_deptn_emp.hadicapped[0].checked=true;

}else {
	if(data[8]=="N")
	{	
		document.Hrm_mst_deptn_emp.hadicapped[1].checked=true;

	}
}

document.Hrm_mst_deptn_emp.department.value=data[9];
load('dept');

//alert("");

 
 
 document.Hrm_mst_deptn_emp.doj.value=data[11];
 document.Hrm_mst_deptn_emp.post_or_no.value=data[12];
 document.Hrm_mst_deptn_emp.pod.value=data[13];

document.Hrm_mst_deptn_emp.int_perio_dept.value=data[14];

document.Hrm_mst_deptn_emp.remark.value=data[15];

document.Hrm_mst_deptn_emp.desg_service.value=data1;
document.Hrm_mst_deptn_emp.desg_prnt.value=data[19];
load('desg');
//alert("Loaded");
off_deput=data[10];
desg_deput=data[20];

}
function Editpopup()
{
	var winemp;
	 if (winemp && winemp.open && !winemp.closed) 
	    {
	       winemp.resizeTo(500,600);
	       winemp.moveTo(200,200); 
	       winemp.focus();
	       return ;
	    }
	    else
	    {
	        winemp=null;
	    }
	   
	    winemp= window.open("DeputPopup.jsp","Employee_Search_for_Emp_Editing","status=1,height=500,width=800,resizable=YES, scrollbars=yes"); 
	    winemp.moveTo(200,200);  
	    winemp.focus();
	   
}
//--------------------------validation--------------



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
 //check date old 
function check_date_old()
{
	var doj=new Date(document.Hrm_mst_deptn_emp.doj.value);
	var dob=new Date(document.Hrm_mst_deptn_emp.dob.value);
	var pod=new Date(document.Hrm_mst_deptn_emp.pod.value);
	if(doj>dob)
	{
		if(pod>=doj)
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
			alert("Mismatch in Posting Order Date and Date of Join ");
			return false;
		}
		
	}
	else
	{
		alert("Mismatch in Date of Birth and Date of join ");
		return false;
	}

		
	
}

/*----------------------------its Modify by kalyan date on 04/1/2012-------------*/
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

		
	
}
function checkNull()
{
//alert("inside");

	if(document.Hrm_mst_deptn_emp.gpf.value.length>5)
	{
		alert("Invalid GPF No.");
		return false;
	}
	
	if(document.Hrm_mst_deptn_emp.pan_no.value.length==10)
	{
	}
	else
	{
		alert("Invalid PAN No.");
		return false;
	}
     if( document.Hrm_mst_deptn_emp.name.value=="")
    {
        alert("Enter the Name");
       
        return false;
    }
     if(document.Hrm_mst_deptn_emp.department.selectedIndex==0)
     {
         alert("Choose Your Department");
         return false;
     }
     if(document.Hrm_mst_deptn_emp.off_deput.selectedIndex==0)
     {
         alert("Choose Your Office");
         return false;
     }
     
     
     if( document.Hrm_mst_deptn_emp.desg_prnt.value=="")
     {
         alert("Enter the Designation of Parent Department");
        
         return false;
     }
     if(document.Hrm_mst_deptn_emp.desg_service.selectedIndex==0)
     {
         alert("Choose Your Service Group ");
         
         return false;
     }
     if(document.Hrm_mst_deptn_emp.desg_twad.selectedIndex==0)
     {
         alert("Choose Your Designation");
         return false;
     }
     
     
     if( document.Hrm_mst_deptn_emp.doj.value=="")
     {
         alert("Enter the Date Of Joing");
        
         return false;
     }
     if( document.Hrm_mst_deptn_emp.post_or_no.value=="")
     {
         alert("Enter the Posting Order No");
        
         return false;
     }
     if( document.Hrm_mst_deptn_emp.pod.value=="")
     {
         alert("Enter the Date Of Posting");
        
         return false;
     }
     if( document.Hrm_mst_deptn_emp.int_perio_dept.value=="")
     {
         alert("Enter the Period Of Deputation");
        
         return false;
     }
     
     if((document.Hrm_mst_deptn_emp.gender[0].checked==false)&&(document.Hrm_mst_deptn_emp.gender[1].checked==false))
     {
     alert("Select The Gender");
     return false;
     document.Hrm_mst_deptn_emp.gender[0].value=="M";
     document.Hrm_mst_deptn_emp.gender[1].value=="F";
     }
     if((document.Hrm_mst_deptn_emp.hadicapped[0].checked==false)&&(document.Hrm_mst_deptn_emp.hadicapped[1].checked==false))
     {
     alert("Mention Your Physical Status");
     return false;
     }
     
     
     
     if( document.Hrm_mst_deptn_emp.dob.value=="")
     {
         alert("Enter the Date Of Birth");
        
         return false;
     }
     if( document.Hrm_mst_deptn_emp.pan_no.value=="")
     {
         alert("Enter the PAN CARD No");
        
         return false;
     }
     if( document.Hrm_mst_deptn_emp.gpf.value=="")
     {
         alert("Enter the GPF No");
        
         return false;
     }
return true;

}

