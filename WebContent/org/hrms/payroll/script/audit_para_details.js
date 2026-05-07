

//Ajax Function2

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


function Exit()
{
    window.close();
}

//This Coding for Date Validation and Checking 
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
                return false 
        }
       

}

function checkdt(t)
{
  
    if(t.value.length==0)
        return false;
    if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
    {
      
       
        // var c=t.value.replace(/-/g,'/');
         var c=t.value;
        try{
        var f=DateFormat(t,c,event,true,'3');
        }catch(e){
        //exception  start
        
         t.value=c;
            var sc=t.value.split('/');
            var currenDay =sc[0];
            var currentMonth=sc[1];
            var currentYear=sc[2];
            //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
            if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                        alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
                                t.value="";
                                t.focus();
                                return false;
                        }
                    }
                    
            }
            
            t.value=c;
             if(err!=0)
                {
                    t.value="";
                    return false;
                }
            return true;
        
        
        //exception end
        
        }
        if( f==true)
        {
            //alert(f);
            //t.value=c.replace(/\//g,'-');
            t.value=c;
            var sc=t.value.split('/');
            var currenDay =sc[0];
            var currentMonth=sc[1];
            var currentYear=sc[2];
            //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
         
            if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                         alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                                t.value="";
                                t.focus();
                                return false;
                        }
                    }
                    
            }
            
            t.value=c;
           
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

//POPUP TO FECTH EMPLOYEE DETAILS
var winemp1=null;
function servicepopupSR_2()
{

	if (winemp1 && winemp1.open && !winemp1.closed)
	{
		winemp1.resizeTo(500,600);
		winemp1.moveTo(200,200);
		winemp1.focus();
		return ;
	}
	     
	winemp1= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp1.moveTo(250,250); 
	winemp1.focus();

}

function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	document.getElementById("emp_name").value=name; 
	document.getElementById("desg_name").value=designation; 
	closeWin();
	//document.audit_para_details.txtEmployeeid.disabled=true;
	met();

}




//popup to fetch employeeid
var winjob;

function jobpopup()
{
    if (winjob && winjob.open && !winjob.closed) 
    {
       winjob.resizeTo(500,500);
       winjob.moveTo(250,250); 
       winjob.focus();
    }
    else
    {
        winjob=null
    }
        
    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winjob.moveTo(250,250);  
    winjob.focus();
    
}

function doParentJob(jobid,deptid,name)
{
//alert("name "+name +" jobid      "+jobid);
    document.getElementById('office_id_audited').value=jobid;
    document.getElementById('office_name_level').value=name;
    doFunction('office',jobid,name);
    //document.audit_para_details.txtEmployeeid.disabled=true; 
    
}

function doFunction(Command,param)
{
	
	if(param.length<4)
	{
		
		alert("Wrong office id");
		return;
	}
	
	if(Command=="office")
	  {
		
	            var oid=param;
	            
	            var url="../../../../Create_Transfer_OrderServ?Command=office&oid="+oid;
	            //alert(url);
	            var req=getTransport();
	            req.open("GET",url,true); 
	            req.onreadystatechange=function()
	            {
	            	if(req.readyState==4)
	                {
	                  if(req.status==200)
	                  {
	            	
	            	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	            	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  
	            	  if(flag=="success")
	            	  {
	            		  document.getElementById("office_name_level").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;

	            	  return true;
	            	  }
	            	  else
	            	  {
	            	     alert("Office Id '"+oid+"' doesn't Exists");
	            	     
	            	                document.getElementById("sanofficeid").value="";
	            	                document.getElementById("sanofficename").value="";
	            	                return false;

	            	  }
	            }
	  }

	            } ;
	                   if(window.XMLHttpRequest)
	                        req.send(null);
	                else req.send();
	                    
	   }
}



function officedesig()
{
	  var office_id=document.getElementById("Office_Id_Audited").value;
	  
	  var url="../../../../auditparadetails_serv?command=Office&office_id="+office_id;
		//alert(url);
		 var req=getTransport();
	     req.open("GET",url,true); 
	     //alert("valate");
	     req.onreadystatechange=function()
	     {
	        processResponse(req);
	     };   
	     req.send(null);
	  
	  
}



function chk_date() 
{
	var from_dt = new Date(document.audit_para_details.Audit_Period_cover_frm.value);
	var to_dt = new Date(document.audit_para_details.Audit_Period_Cover_To.value);

	if (from_dt > to_dt) {
		alert("To Date should not be greater than From Date");
	}

}




function met()
{
	xmlhttp = getTransport();
	if (xmlhttp == null)
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}

	empn=document.getElementById("txtEmployeeid").value;
	var offid=document.getElementById("txtOffId").value;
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
						
						alert("Sorry! Employee ID Not Found");

					}
					else if(flag=="Success")
					{


						if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
						}
						else
						{
							alert("Employee ID not belongs to this Office.");
							
						}
						
						callServer('cutoffupdate','null');
						callServer('Get', 'null');
						
					}

				}
			}

		};
		xmlhttp.send(null);
	}

}

function callServer(command)
{
	 
	var   url="";
    
      if (command == "loadempid") 
      {
   	   
   	      ltype=document.Leave_cutoff_details_Frm_popup.leavetypeid.value;
   	    
         //alert("elementtype is "+ltype);  	 
   	      
   	   url="../../../../auditparadetails_serv?command=loadempid&ltype="+ltype;
   	       
   	  // alert("url is"+url);
   	     httpp=getTransport();
   	     httpp.open("GET", url, true);
   	     httpp.onreadystatechange =function()
          {
   	    	 if(httpp.readyState==4)
   	      { 
   	 		
   	      	
   	          if(httpp.status==200)
   	          {  
             	 var baseResponse=httpp.responseXML.getElementsByTagName("response")[0];
            	 loadid(baseResponse);
   	          }
   	      }
   		   
           };   
   		   
   	   httpp.send(null);
   	       
      } 
      
      
} 

function loadid(response)
{
	   var flag=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	   // alert(flag);
	     if(flag=='success')
	     {
	    	
	          var count=response.getElementsByTagName("count");
	        //  alert(count.length);
	          var itemcombo=document.getElementById("txtEmployeeid");
	          for(var i=0;i<count.length;i++)
	          {
	             var txtEmp=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
	           //  alert(txtEmp);
	             var opt =document.createElement("option"); 
	             var text=document.createTextNode(txtEmp);
	             opt.setAttribute("value",txtEmp);
	             opt.appendChild(text);
	             itemcombo.appendChild(opt);  
	             
	                         
	              		             
	          }
	     }
	     else{}		
}


function viewResponse(req) {
	if (req.readyState == 4) {

		if (req.status == 200) {
			response = req.responseXML.getElementsByTagName("response")[0];
			changepagesize();
			changepage();

			statusflag = true;

		}
	}
}
















