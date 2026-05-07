var browserName=navigator.appName; 
var brow="";

if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}
self.moveTo(0,0);
self.resizeTo(screen.availWidth,screen.availHeight);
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






function callServer(command)
{
	 
	var   url="";
    
      if (command == "loadempid") 
      {
    	  document.getElementById("txtEmployeeid").options[0].selected='---Select Employee ID---';
   	   	  document.getElementById("txtEmployeeid").length=1;
   	   	  document.getElementById("emp_name").value="";
   	   	  document.getElementById("desg_name").value="";
   	   	  document.getElementById("cod").value="";
   	   	  document.getElementById("noofdaysavailed").value="";
   	   	  try
   	   	  {
   	   	document.getElementById("tlist").innerHTML="";
   	   	  }
   	   	  catch(err)
   	   	  {
   	   	document.getElementById("tlist").innerText="";
   	   	  }
   	   
   	      ltype=document.Leave_cutoff_details_Frm_popup.leavetypeid.value;
   	    
         //alert("elementtype is "+ltype);  	 
   	      
   	   url="../../../../MtlorEolBreakup_Serv?command=loadempid&ltype="+ltype;
   	       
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
      else  if (command == "loadempid_v") 
      {
    	  document.getElementById("txtEmployeeid").options[0].selected='---Select Employee ID---';
   	   	  document.getElementById("txtEmployeeid").length=1;
   	   	  document.getElementById("emp_name").value="";
   	   	  document.getElementById("desg_name").value="";
   	   	  document.getElementById("cod").value="";
   	   	  document.getElementById("noofdaysavailed").value="";
   	   	  try
   	   	  {
   	   	document.getElementById("tlist").innerHTML="";
   	   	  }
   	   	  catch(err)
   	   	  {
   	   	document.getElementById("tlist").innerText="";
   	   	  }
   	   
   	      ltype=document.Leave_cutoff_details_Frm_popup.leavetypeid.value;
   	    
         //alert("elementtype is "+ltype);  	 
   	      
   	   url="../../../../MtlorEolBreakup_Serv?command=loadempid_v&ltype="+ltype;
   	       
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



var empn=0;
function met()
{
	 
	// alert("hello surrender");fromdate
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn;
    // alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
               // var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                //alert(flag);
             
            
                    
                   
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);
                   
                   	// alert("Hello");
                   	 getCutoffDate();
                   
                   
                    
                   
                   
                  
                     
               
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}
function met_v()
{
	 
	// alert("hello surrender");fromdate
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn;
    // alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
               // var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                //alert(flag);
             
            
                    
                   
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);
                   
                   	// alert("Hello");
                   	 getCutoffDate_v();
                   
                   
                    
                   
                   
                  
                     
               
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}
function getCutoffDate_v()
{
	 var leave_type_id=document.getElementById("leavetypeid").value;
     var emp_id=document.getElementById("txtEmployeeid").value;
	 var url="../../../../MtlorEolBreakup_Serv?command=getCutoff_v&leavetype_id="+leave_type_id+"&employee_id="+emp_id;
	
	  var req=getTransport();
      req.open("GET",url,true); 
      //alert("valate");
      req.onreadystatechange=function()
      {
         processResponse(req);
      };   
      req.send(null);
	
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
	if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getCutoff_v")
		{
		var CUTOFF_DATE=response.getElementsByTagName("CUTOFF_DATE")[0].firstChild.nodeValue;
	    var AVAILED_SOFAR=response.getElementsByTagName("AVAILED_SOFAR")[0].firstChild.nodeValue;	
	  
	    
	    var tlist = document.getElementById("tlist");
		document.getElementById("cod").value=CUTOFF_DATE;
		document.getElementById("noofdaysavailed").value=AVAILED_SOFAR;
		var ls=response.getElementsByTagName("FROM_DATE").length;
		for(var i=0;i<ls;i++)
			{
			  var FROM_DATE=response.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;	
			    var TO_DATE=response.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;	
			    var NO_OF_DAYS=response.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;	
			    var remarks=response.getElementsByTagName("remarks")[i].firstChild.nodeValue;	
			    if(remarks=="" || remarks=="null")
			    	{
			    	remarks="";
			    	}
			
			var tr = document.createElement("tr");
		var td = document.createElement("TD");
		var chk = document.createTextNode(FROM_DATE);		
		td.appendChild(chk);
		tr.appendChild(td);

	
		var td1 = document.createElement("TD");
		var sele = document.createTextNode(NO_OF_DAYS);
		td1.appendChild(sele);
		tr.appendChild(td1);
		
		
		var td2 = document.createElement("TD");
		var frm_date = document.createTextNode(TO_DATE);		
		td2.appendChild(frm_date);			
		tr.appendChild(td2);
		
		var td3 = document.createElement("TD");
		var nofdays = document.createTextNode(remarks);			
		td3.appendChild(nofdays);		
		tr.appendChild(td3);
		
		if(brow=="iex")
		{

			var vartab = tlist.insertRow(-1);

			vartab.appendChild(td);
			vartab.appendChild(td1);
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			

		}else
		{
			tlist.appendChild(tr);
		}
		
			}
		//my_load_val();
		
		}
	else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Addition")
	{
		var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success')
		{			
		alert("Record Added Successfully");
		
		document.Leave_cutoff_details_Frm_popup.reset();
		try
		{
		document.getElementById("tlist").innerHTML="";
		}
		catch(err)
		{
			document.getElementById("tlist").innerText="";
		}
		}
		
		
		
		
	}
	else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Addition_v")
	{
		var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success')
		{			
		alert("Record Validated Successfully");
		
		document.Leave_cutoff_details_Frm_popup.reset();
		try
		{
		document.getElementById("tlist").innerHTML="";
		}
		catch(err)
		{
			document.getElementById("tlist").innerText="";
		}
		}
		
		
		
		
	}
	else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Office")
	{
		var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success')
		{
			var office_name=response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
			
			document.getElementById("sanofficename").value=office_name;
			
			
		}
		
	}
	
	
}
function clearAll()
{
	document.Leave_cutoff_details_Frm_popup.reset();
	try
	{
	document.getElementById("tlist").innerHTML="";
	}
	catch(err)
	{
		document.getElementById("tlist").innerText="";
	}
}



function todatechecked()
{
	 
	var s=document.Leave_cutoff_details_Frm_popup.noofdays.value;
	if(s==0)
		{
		alert("Please Enter Valid No Of days!");
		return false;
		}else
			{
			
			s=parseInt(s)-1;
			

	//s=(document.Leave_cutoff_details_Frm_popup.fromdate.value).split("/");
var	old_to_date=document.Leave_cutoff_details_Frm_popup.fromdate.value;
	 to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+old_to_date+"&no_of_day="+s ;
	 var to_dt_ajax_obj= getTransport();
		if (to_dt_ajax_obj == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		if((old_to_date!="")){
			
		// to_dth = "../../../../To_date_finder?command=to_dt_find_old&input_dt="+old_to_date ;

		to_dt_ajax_obj.onreadystatechange = function() {
			if (to_dt_ajax_obj.readyState == 4) {
			
				if (to_dt_ajax_obj.status == 200) {
					
					var re = to_dt_ajax_obj.responseXML
					.getElementsByTagName("response")[0];

					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					//alert(cmd);
					if (flag == "failure") {
						alert("Date Calculation Failure! Please give correct Format.");

					} else if (flag == "success") {
						//alert("flag success");
						if(cmd=="to_dt_find_old")
						{
							//alert("command ok");
							document.Leave_cutoff_details_Frm_popup.todate.value = re.getElementsByTagName("to_date")[0].firstChild.nodeValue;
						}
					}
				}
			}
		};
		to_dt_ajax_obj.open("GET", to_dth, true);
		to_dt_ajax_obj.send(null);	
		}
//
//if(document.Leave_cutoff_details_Frm_popup.fromdate.value.length==10)
//{
//
//     var one_day=1000*60*60*24*parseInt(document.Leave_cutoff_details_Frm_popup.noofdays.value);
//    var date1=new Date(s[2],(s[1]-1),s[0]);
//    //alert(date1);
//    var newmin=one_day+date1.getTime();
//    var newDate=new Date(newmin);
//    var newMonth,newday;
//    if((parseInt(newDate.getMonth())+1)<=9)
//    {
//    	newMonth="0"+(parseInt(newDate.getMonth())-1);
//    }
//    else
//    {
//    	newMonth=parseInt(newDate.getMonth())-1;
//    }
//    if((parseInt(newDate.getDate()))<=9)
//    {
//    	newday="0"+parseInt(newDate.getDate());
//    }
//    else
//    {
//    	newday=newDate.getDate();
//    }
//    
//    
//      //  alert(newday+"/"+newMonth+"/"+newDate.getFullYear());
//    	document.Leave_cutoff_details_Frm_popup.todate.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
//}
			}

}





function checkcurdt(t)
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
            if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                        alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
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
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                         alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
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
            alert('Date format  should be (dd-mm-yyyy)');
            t.value="";
            //t.focus();
            return false;
    }
    return true;
    
}



function noEnter(e)
{
   
   isIE=document.all? 1:0
       
   keyEntry = !isIE? e.which:event.keyCode;
                  
   if(keyEntry=='38')
   {
     return false;
   }
}



function getCurrentYear() {
	    var year = new Date().getYear();
	    if(year < 1900) year += 1900;
	    return year;
	  }

	  function getCurrentMonth() {
	    return new Date().getMonth() + 1;
	  } 

	  function getCurrentDay() {
	    return new Date().getDate();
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
	  	
	  function nullCheck()
	  {
	  if((document.Leave_cutoff_details_Frm_popup.noofdaysavail.value==""))
	  {
	  alert("Enter the No of Days avail ");
	  }

	  else if(document.Leave_cutoff_details_Frm_popup.fromdate.value=="")
	  {
	  alert("Enter the From Date");
	  }

	  else if(document.Leave_cutoff_details_Frm_popup.noofdays.value=="")
	  {
	  alert("Enter the No of Days");
	  }

	  else if(document.Leave_cutoff_details_Frm_popup.todate.value=="")
	  {
	  alert("Enter the To Date");
	  }

	  else if(document.Leave_cutoff_details_Frm_popup.sanprono.value=="")
	  {
	  alert("Enter the Sanction Proceeding No");
	  }

	  else if(document.Leave_cutoff_details_Frm_popup.sanprodate.value=="")
	  {
	  alert("Enter the Sanction Proceeding Date");
	  }

	  else if(document.Leave_cutoff_details_Frm_popup.sanofficeid.value=="")
	  {
	  alert("Enter the Sanction Proceeding office id");
	  }


	  else if(document.Leave_cutoff_details_Frm_popup.remarks1.value=="")
	  {
	  alert("Enter the Remarks");
	  }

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
	  	            		  document.getElementById("sanofficename").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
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

	  function doParentJob(jobid,deptid)
	  {

	      document.getElementById('sanofficeid').value=jobid;
	      doFunction('office',jobid);
	      
	  }


	  function officedesig()
	  {
		  var office_id=document.getElementById("sanofficeid").value;
		  var url="../../../../MtlorEolBreakup_Serv?command=Office&office_id="+office_id;
			// alert(url);
			 var req=getTransport();
		     req.open("GET",url,true); 
		     //alert("valate");
		     req.onreadystatechange=function()
		     {
		        processResponse(req);
		     };   
		     req.send(null);
		  
		  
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
	              
	                      alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
	                      t.value="";
	                      t.focus();
	                      return false;
	             } 
	             else if(currentYear == getCurrentYear())
	              {
	                      if( currentMonth > getCurrentMonth())
	                      {
	                          alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
	                          t.value="";
	                          t.focus();
	                          return false;
	                      }
	                      else if( currentMonth == getCurrentMonth())
	                      {
	                          if(currenDay > getCurrentDay() )
	                          {
	                                  alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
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
	              
	                      alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
	                      t.value="";
	                      t.focus();
	                      return false;
	             } 
	             else if(currentYear == getCurrentYear())
	              {
	                      if( currentMonth > getCurrentMonth())
	                      {
	                           alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
	                          t.value="";
	                          t.focus();
	                          return false;
	                      }
	                      else if( currentMonth == getCurrentMonth())
	                      {
	                          if(currenDay > getCurrentDay() )
	                          {
	                                  alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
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
	  
	  
	  
	  function clearprevious()
	  {
		  
		  
		   if(document.getElementById("txtEmployeeid").selectedIndex==0 || document.getElementById("txtEmployeeid").value=="" )
		   {
			   alert("Select Employee ID");
			   return false;
		   }
	  else if(document.getElementById("fromdate").value=="")
		  {
			  alert("Please Enter From Date ");
			  return false;
		  }
		  else if(document.getElementById("noofdays").value=="")
		  {
			  alert("Please Enter the No. of days");
			  return false;
		  }
		  
		
		  return true;
	  }
	  	 
	  var seq=0;
	  
	  function stateChanged()
	  {
	  	
		  
		  var as=clearprevious();
		  if(as==true)
		  {
	      
		  var slno1=Math.floor(Math.random()*11);
		  var slno=slno1+5;
	      var fromdate=document.getElementById("fromdate").value;
	      var noofdays=document.getElementById("noofdays").value;
	      var todate=document.getElementById("todate").value;
	      var sanprono=document.getElementById("sanprono").value;
	      var sanprodate=document.getElementById("sanprodate").value;
	      var sanofficeid=document.getElementById("sanofficeid").value;
	      var sanofficename=document.getElementById("sanofficename").value;
	      var remarks1=document.getElementById("remarks1").value;
	      
	      
	      var tbody = document.getElementById("tlist");
		  var row = document.createElement("tr");
		  var val=tbody.rows.length;
		  id=parseInt(val)+1;	  
		  row.id="row_"+id;
		  var td1 = document.createElement("td");    
		  td1.id="edit_"+id;	
		  var link=document.createElement("A");
		  link.setAttribute('href', 'javascript:get('+id+')');
		  var txtnode=document.createTextNode("EDIT");
		  link.appendChild(txtnode);
		  td1.appendChild(link);
		  row.appendChild(td1);
		  

		  
		  
		  var td3=document.createElement("td");
		  var txtnode=document.createTextNode(fromdate);
		  td3.appendChild(txtnode);
		  td3.setAttribute("id", "fromdate_"+id);
		  row.appendChild(td3);
		  
		  var td4=document.createElement("td");
		  var txtnode=document.createTextNode(noofdays);
		  td4.appendChild(txtnode);
		  td4.setAttribute("id", "noofdays_"+id);
		  row.appendChild(td4);
		  
		  var td5=document.createElement("td");
		  var txtnode=document.createTextNode(todate);
		  td5.appendChild(txtnode);
		  td5.setAttribute("id", "todate_"+id);
		  row.appendChild(td5);
		  
		  var td9=document.createElement("td");
		  var txtnode=document.createTextNode(remarks1);
		  td9.appendChild(txtnode);
		  td9.setAttribute("id", "remarks1_"+id);
		  row.appendChild(td9);
		  
		  var td2=document.createElement("td");
		  var txtnode=document.createTextNode(slno);
		  td2.appendChild(txtnode);
		  td2.setAttribute("id", "slno_"+id);
		  td2.style.display='none';
		  row.appendChild(td2);
		  
		  
		  var td6=document.createElement("td");
		  var txtnode1=document.createTextNode(sanprono);
		  td6.appendChild(txtnode1);
		  td6.setAttribute("id", "sanprono_"+id);
		  td6.style.display='none';
		  row.appendChild(td6);
		  
		  var td6=document.createElement("td");
		  var txtnode1=document.createTextNode(sanprodate);
		  td6.appendChild(txtnode1);
		  td6.setAttribute("id", "sanprodate_"+id);
		  td6.style.display='none';
		  row.appendChild(td6);
		  
		  
		  var td7=document.createElement("td");
		  var txtnode2=document.createTextNode(sanofficeid);
		  td7.appendChild(txtnode2);
		  td7.setAttribute("id", "sanofficeid_"+id);
		  td7.style.display='none';
		  row.appendChild(td7);
		  
		  var td8=document.createElement("td");
		  var txtnode3=document.createTextNode(sanofficename);
		  td8.appendChild(txtnode3);
		  td8.setAttribute("id", "sanofficename_"+id);
		  td8.style.display='none';
		  row.appendChild(td8);

		  tbody.appendChild(row);
		  clear1();
		  }
		  
	                      
	                   
	  }
	  
	  function get(val){
			//alert(val);
			var edit="edit_"+val;
			var slno1=Math.floor(Math.random()*11);
			  var slno=slno1+5;
			var fromdate="fromdate_"+val;
			var noofdays="noofdays_"+val;
			var todate="todate_"+val;
			var sanprono="sanprono_"+val;
			var sanprodate="sanprodate_"+val;
			var sanofficeid="sanofficeid_"+val;
			var remarks1="remarks1_"+val;
			var sanofficename="sanofficename_"+val;
			
			var txtnode= document.getElementById(edit).innerHTML;

			
			document.getElementById("slno").value=slno;
			
			var sec=document.getElementById(fromdate).innerHTML;
			document.getElementById("fromdate").value=sec;
			
			var third=document.getElementById(noofdays).innerHTML;
			document.getElementById("noofdays").value=third;
			
			var fourth=document.getElementById(todate).innerHTML;
			document.getElementById("todate").value=fourth;
			
			var fifth=document.getElementById(sanprono).innerHTML;
			document.getElementById("sanprono").value=fifth;
			
			var sixth=document.getElementById(sanprodate).innerHTML;
			document.getElementById("sanprodate").value=sixth;
			
			var seventh=document.getElementById(sanofficeid).innerHTML;
			document.getElementById("sanofficeid").value=seventh;
			
			var eight=document.getElementById(sanofficename).innerHTML;
			document.getElementById("sanofficename").value=eight;
			
			var nine=document.getElementById(remarks1).innerHTML;
			document.getElementById("remarks1").value=nine;
			
			
			document.getElementById("hid_value").value=val;
		    document.getElementById("cmdAdd").disabled=true;
		    document.getElementById("cmdUpdate").disabled=false;
		    document.getElementById("cmdDelete").disabled=false;
		}  
	  
	  
	  
	  
	  
	  function update(){

			var value=document.getElementById("hid_value").value;
			var slno=document.getElementById("slno").value;
			 var fromdate=document.getElementById("fromdate").value;
		      var noofdays=document.getElementById("noofdays").value;
		      var todate=document.getElementById("todate").value;
		      var sanprono=document.getElementById("sanprono").value;
		      var sanprodate=document.getElementById("sanprodate").value;
		      var sanofficeid=document.getElementById("sanofficeid").value;
		      var sanofficename=document.getElementById("sanofficename").value;
		      var remarks1=document.getElementById("remarks1").value;

			var slno1="slno_"+value;
			var fromdate1="fromdate_"+value;
			var noofdays1="noofdays_"+value;
			var todate1="todate_"+value;
			var sanprono1="sanprono_"+value;
			var sanprodate1="sanprodate_"+value;	
			var sanofficeid1="sanofficeid_"+value;
			var sanofficename1="sanofficename_"+value;	
			var remarks11="remarks1_"+value;
		
           try
           {
			document.getElementById(slno1).innerHTML=slno;
			document.getElementById(fromdate1).innerHTML=fromdate;
			document.getElementById(noofdays1).innerHTML=noofdays;
			document.getElementById(todate1).innerHTML=todate;
			document.getElementById(sanprono1).innerHTML=sanprono;
			document.getElementById(sanprodate1).innerHTML=sanprodate;
			document.getElementById(sanofficeid1).innerHTML=sanofficeid;
			document.getElementById(sanofficename1).innerHTML=sanofficename;
			document.getElementById(remarks11).innerHTML=remarks1;
           }
           catch(err)
           {
        	document.getElementById(slno1).innerText=slno;
   			document.getElementById(fromdate1).innerText=fromdate;
   			document.getElementById(noofdays1).innerText=noofdays;
   			document.getElementById(todate1).innerText=todate;
   			document.getElementById(sanprono1).innerText=sanprono;
   			document.getElementById(sanprodate1).innerText=sanprodate;
   			document.getElementById(sanofficeid1).innerText=sanofficeid;
   			document.getElementById(sanofficename1).innerText=sanofficename;
   			document.getElementById(remarks11).innerText=remarks1; 
           }
			
		    clear1();
		   // alert("Record Updated Successfully");
		    document.getElementById("cmdAdd").disabled=false;
		    document.getElementById("cmdUpdate").disabled=true;
		    document.getElementById("cmdDelete").disabled=true;
		}
	  
	  
	  
	  function del(){

			var value=document.getElementById("hid_value").value;
			var tbody = document.getElementById("tlist");
			var row_id="row_"+value;
			var row=document.getElementById(row_id);
			tbody.removeChild(row); 
			   clear1();
			   alert("Record Deleted Successfully");
				 document.getElementById("cmdAdd").disabled=false;
				    document.getElementById("cmdUpdate").disabled=true;
				    document.getElementById("cmdDelete").disabled=true;
		}
	  
function Additon()
{

	
	var leavetype=document.getElementById("leavetypeid").value;
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var office_id=document.getElementById("txtOffId").value;
	var daysavailed=document.getElementById("noofdaysavailed").value;
	var currRow = document.getElementById("tlist").rows.length;
	var s=0;
   for( var i=0;i<currRow;i++){
		
		for(var j=2;j<=2;j++)
		{
		
		s=s+parseInt(document.getElementById("tlist").rows[i].cells.item(j).firstChild.nodeValue);
		
		}
		//alert(s);
	}
   var dayss=parseInt(daysavailed);
	if(s!=dayss)
	{
         alert("No. of Days are mismatched  check your no.of days Entry");	
         return false;
	}
	
	var myarray=new Array();
	myarray="";
	var st="";
	for( var i=0;i<currRow;i++){
		
		for(var j=1;j<=8;j++)
		{
		 
			  try{
			  st=document.getElementById("tlist").rows[i].cells.item(j).firstChild.nodeValue;
			  }
			  catch(err)
			  {
				  st="";
			  }
		 
		  
		myarray=myarray+st+",";
		
		}
		
	}
	
	var r=myarray.lastIndexOf(",");
	myarray=myarray.slice(0, r);
	
	 var url="../../../../MtlorEolBreakup_Serv?command=Addition&leavetype_id="+leavetype+"&employee_id="+txtEmployeeid+"&officeid="+office_id+"&values="+myarray;
	
	 var req=getTransport();
     req.open("GET",url,true); 
   
     req.onreadystatechange=function()
     {
        processResponse(req);
     };   
     req.send(null);
	
	
	
	
	
}

function Additon_v()
{

	
	var leavetype=document.getElementById("leavetypeid").value;
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	
	
	
	 var url="../../../../MtlorEolBreakup_Serv?command=Addition_v&leavetype_id="+leavetype+"&employee_id="+txtEmployeeid;
	
	 var req=getTransport();
     req.open("GET",url,true); 
   
     req.onreadystatechange=function()
     {
        processResponse(req);
     };   
     req.send(null);
	
	
	
	
	
}
function beforeUnload() {
	  return "Are you sure you want to quit?";
	}



 function handleOnClose() {  
	 
	return window.confirm("You are closing the window. do you want to continue. Click 'Ok' to close or click 'Cancel' to stay back");  
	
	 
           }  	  

 



function datecheck()
{
	var str1=document.getElementById("cod").value;
	var str2=document.getElementById("fromdate").value;
	
	
  
 
    var dt1  = parseInt(str1.substring(0,2),10);
    var mon1 = parseInt(str1.substring(3,5),10);
    var yr1  = parseInt(str1.substring(6,10),10);
    var dt2  = parseInt(str2.substring(0,2),10);
    var mon2 = parseInt(str2.substring(3,5),10);
    var yr2  = parseInt(str2.substring(6,10),10);
    var cutod = new Date(yr1, mon1, dt1);
    var fromdate = new Date(yr2, mon2, dt2);
 
   
  
	if(cutod<fromdate)
	{
		alert("Your From date Must be less than the Cut-Off Date");
		document.getElementById("fromdate").value="";
	}
}



	  
function clear1()
{
	document.getElementById("slno").value="";
	document.getElementById("fromdate").value="";
    document.getElementById("noofdays").value="";
    document.getElementById("todate").value="";
    document.getElementById("sanprono").value="";
    document.getElementById("sanprodate").value="";
   
    document.getElementById("remarks1").value="";
     
	
}
	  
