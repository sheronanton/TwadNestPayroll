
var xmlHttp1=null;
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
 xmlHttp1=GetXmlHttpObject();
if(serv=="dept")
{
 dept= document.getElementById("department").value;
 
 
 url="../../../../Hrm_mst_deput_employees?serv="+serv+"&"+"key="+dept;
 
 if(dept=="0")
{
 //------------
 clear_drop("off_deput");
 //--------------
return;
}

xmlHttp1.onreadystatechange=function(){

	if (xmlHttp1.readyState==4)
	{

		clear_drop("off_deput");
		var val=xmlHttp1.responseXML;
		
		var cld=val.getElementsByTagName('dprt');
		var place=new Array();
		var place_id=new Array();
		
		for(var i=0;i<cld.length;i++)
		{
    	var item = cld.item(i);
		var sourceStr = item.getElementsByTagName('place').item(0).firstChild.data;
		place_id[i]=item.getElementsByTagName('place').item(0).getAttribute("id");
		place[i]=sourceStr;
	      
		
		}
		
		createDrop(place,place_id,"off_deput");
		
	}
	}
}
else
{

dept=document.getElementById("desg_service").value;

url="../../../../Hrm_mst_deput_employees?serv="+serv+"&"+"key="+dept;
if(dept=="0")
{
 //------------
 clear_drop("desg_twad");
 //--------------
return;
}
xmlHttp1.onreadystatechange=function(){

	if (xmlHttp1.readyState==4)
	{
		clear_drop("desg_twad");
		var val=xmlHttp1.responseXML;
		
		var cld=val.getElementsByTagName('service');
		var place=new Array();
		for(var i=0;i<cld.length;i++)
		{
    	var item = cld.item(i);
		var sourceStr =
  item.getElementsByTagName('desg').item(0).firstChild.data;
		
		place[i]=sourceStr;
		
		}
		
		createDrop(place,null,"desg_twad");
		  //alert(cld[i].nodeName);
		
	}
}


}


xmlHttp1.open("GET",url,true);
xmlHttp1.send(null);

}
function createDrop(place,place_id,id)
{

cty_ele=document.getElementById(id);
//alert(city.length);
try{
	if(place_id==null)
		place_id=place;
for(i=0;i<place.length;i++)
{
//alert(i);
	
		
option=document.createElement("OPTION");
option.text=place[i];
option.value=place_id[i];
cty_ele.add(option,null);
}

}
catch (errorObject) {
alert(errorObject);
           
        }

}
function call_frm_cld(id)
{
	
	var xmlHttpreq=GetXmlHttpObject();
	var srv="update";
	url="../../../../Hrm_mst_deput_employees?serv="+srv+"&"+"key="+id;
	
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
		//	alert(i+" "+sourceStr)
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

	
	
	xmlHttpreq.open("GET",url,true);
	xmlHttpreq.send(null);

}



/*
var xmlHttp1=null;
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
	alert(serv);
var dept="";
var url="";
 xmlHttp1=GetXmlHttpObject();
if(serv=="dept")
{

 dept= document.getElementById("department").value;
 url="../../../../Hrm_mst_deput_employees?serv="+serv+"&"+"key="+dept;
 alert(url);
 if(dept=="0")
{
 //------------
 clear_drop("off_deput");
 //--------------
return;
}

xmlHttp1.onreadystatechange=function(){

	if (xmlHttp1.readyState==4)
	{

		clear_drop("off_deput");
		var val=xmlHttp1.responseXML;
		
		var cld=val.getElementsByTagName('dprt');
		var place=new Array();
		for(var i=0;i<cld.length;i++)
		{
    	var item = cld.item(i);
		var sourceStr = item.getElementsByTagName('place').item(0).firstChild.data;
		place_id[i]=item.getElementsByTagName('place').item(0).getAttribute("id");
		place[i]=sourceStr;
	
		
		}
		
		createDrop(place,"off_deput");
		  //alert(cld[i].nodeName);
		
	}
	}
}

else
{

dept=document.getElementById("desg_service").value;

url="../../../../Hrm_mst_deput_employees?serv="+serv+"&"+"key="+dept;
if(dept=="0")
{
 //------------
 clear_drop("desg_twad");
 //--------------
return;
}
xmlHttp1.onreadystatechange=function(){

	if (xmlHttp1.readyState==4)
	{
		clear_drop("desg_twad");
		var val=xmlHttp1.responseXML;
		
		var cld=val.getElementsByTagName('service');
		var place=new Array();
		for(var i=0;i<cld.length;i++)
		{
    	var item = cld.item(i);
		var sourceStr =
  item.getElementsByTagName('desg').item(0).firstChild.data;
		
		place[i]=sourceStr;
		
		}
		
		createDrop(place,null,"desg_twad");
		  //alert(cld[i].nodeName);
		
	}
}


}


xmlHttp1.open("GET",url,true);
xmlHttp1.send(null);

}
function createDrop(place_id,id)
{

cty_ele=document.getElementById(id);
//alert(city.length);
try{
	if(place_id==null)
		place_id=place;
for(i=0;i<place.length;i++)
{
//alert(i);
option=document.createElement("OPTION");
option.text=place[i];
option.value=place_id[i];
cty_ele.add(option,null);
}

}
catch (errorObject) {
alert(errorObject);
           
        }

}



*/
/*----------------------------------------------------------------------------------------------------

/*  numberonly for  initial deputation field  */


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
            return false 
    }
 }
 



/*------------------------------------------------------------------------
/*  Date format */

function checkdt1(t)
{

   if(t.value.length==0)
       return false;
   if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
   {


        var c=t.value;
       try{
       var f=DateFormat(t,c,event,true,'3');
       }catch(e){
       //exception  start

        
       }
       if( f==true)
       {
           return true;
        }
       else
       {
               if(err!=0)
               {
                   t.value="";
                   return false;
               }
       }

   }
   else
   {
           alert('Date format  should be (dd/mm/yyyy)');
           t.value="";
           //t.focus();
           return false
   }

}


/* -----------------------------------------------------------------------------------------------------

/*  Date Validation*/

function checkdt1(t)
{

   if(t.value.length==0)
       return false;
   if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
   {


        var c=t.value;
       try{
       var f=DateFormat(t,c,event,true,'3');
       }catch(e){
       //exception  start

        
       }
       if( f==true)
       {
           return true;
        }
       else
       {
               if(err!=0)
               {
                   t.value="";
                   return false;
               }
       }

   }
   else
   {
           alert('Date format  should be (dd/mm/yyyy)');
           t.value="";
           //t.focus();
           return false
   }

}



function calins(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
        //alert(unicode);
        //if(unicode !=8)
        if(t.value.length==2 || t.value.length==5)
                t.value=t.value + '/';
        if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39  )
        {
        
            
            if (unicode<48||unicode>57 ) 
                return false 
        }
       

}

/*-----------------------------------------------


/* to check max(date)*/



function checkdatemax()
{

     if(maxfromdate==null || maxfromdate=='empty' || maxfromdate=='null' )
     {
            //alert('check1');
            return true;
     }
     else
     {
        //alert('check2');
        
        var fromdt=maxfromdate;
        var todt=document.Hrm_mst_deptn_emp.doj.value;
        
        var frm=fromdt.split('/');
        var to=todt.split('/');
        
        var fday=frm[0];
        var fmon=frm[1];
        var fyear=frm[2];
        
        var tday=to[0];
        var tmon=to[1];
        var tyear=to[2];
        
        if(fyear>tyear)
        {
            alert(' Joing Date Should be greater than or equal to '+maxfromdate);
            //document.EmpRelieval.txtDateTo.focus();
            return false;
        }
        else if(fyear==tyear)
        {
                if(fmon>tmon)
                {
                    alert('Joing Date Should be greater than  or equal to  '+maxfromdate);
                    //document.EmpRelieval.txtDateTo.focus();
                    return false;
                }
                else if(fmon==tmon)
                {
                        if(fday>tday)
                        {
                             alert('Joing Date Should be greater than  or equal to  '+maxfromdate);
                           // document.EmpRelieval.txtDateTo.focus();
                            return false;
                        }
                         else (fday==tday)
                        {
                                var radvalue;
                                   if(document.EmpRelieval.rad_DORelieval[0].checked==true)
                                   {
                                            radvalue=document.EmpRelieval.rad_DORelieval[0].value;
                                   }
                                   else
                                   {
                                            radvalue=document.EmpRelieval.rad_DORelieval[1].value;
                                   }
                                 
                        
                        }
                        
                }
        }
    }
        return true;

}

/*-----------------------------------------*/

function checkNull()
{
   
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


/*function callServer(command,param)
{
      
    
        if(command=="Add")
       {
         
       var strname_prf=document.frmEmployee.name_prf.value;
       var strname_initial=document.frmEmployee.name_initial.value.toUpperCase();
       var strname=document.frmEmployee.name.value.toUpperCase();
      
       var strdepartment=document.frmEmployee.department.value;
       var stroff_deput=document.frmEmployee.off_deput.value;
       var strdesg_prnt=document.frmEmployee.desg_prnt.value;
       
       var strdesg_service=document.frmEmployee.desg_service.value;
       var strdesg_twad=document.frmEmployee.desg_twad.value;
       var strdoj=document.frmEmployee.doj.value;
       
       var strpost_or_no=document.frmEmployee.post_or_no.value;
       var strpod=document.frmEmployee.pod.value;
       var strint_perio_dept=document.frmEmployee.int_perio_dept.value;
       
       var strgender=document.frmEmployee.gender.value;    
       var strhadicapped=document.frmEmployee.hadicapped.value;
       var strdob=document.frmEmployee.dob.value;
       
       var strpan_no=document.frmEmployee.pan_no.value;
       var strgpf=document.frmEmployee.gpf.value;
       var strremark=document.frmEmployee.remark.value;
       
       
       
       var handicapped1;
       if(document.frmEmployee.handicapped1[0].checked==true)
         consolidate='N';
       else
          consolidate='Y';
       
      
       var gender1;
       if(document.frmEmployee.gender[0].checked==true)
         consolidate='M';
       else
          consolidate='F';
          var flag=nullCheck();
          if(flag==true)
          {
          startwaiting(document.frmEmployee) ; 
            url="../../../../Hrm_mst_deputn.con?command=Add&EmpPref=" + strEmpPref + "&EmpInit=" + strEmpInit + "&EmpName=" + strEmpName +"&EmpGpf=" + strEmpGpf+"&consolidate="+consolidate;
            alert(url);
                     var req=GetXmlHttpObject();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               processResponse(req);
            }   
                    if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();
           }
           
       }
}*/
