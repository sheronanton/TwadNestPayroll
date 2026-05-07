var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var _Service_Period_Beg_Year=2001;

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
                          document.getElementById("office_name").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
                          return true;
                      }
                      else
                      {
                         alert("Office Id '"+oid+"' doesn't Exists");
                        
                                    document.getElementById("txtOffId").value="";
                                    document.getElementById("office_name").value="";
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
        winjob=null;
    }
       
    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp","JobSearch_for_SR","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winjob.moveTo(250,250); 
    winjob.focus();
   
}

function doParentJob(jobid)
{

       // document.leave_absconding.txtDept_Id_work.value=deptid;
        document.officewise_cutooff_frm.txtOffId.value=jobid ;
        doFunction('office',jobid);
      //  getoffice();
        return true;
   
}



function getoffice()
{
	
	req=getTransport();
	   var lastoffice=document.getElementById("last_office").value;
	 
	   if(lastoffice==""){
		 alert("Enter office id");  
	   }else{
	   
	       var url="../../../../Create_Leave_Abscond.av?command=loadoffice&off_id="+lastoffice;
	      
       url=url+"&sid="+Math.random();
       req.open("GET",url,true);
       req.onreadystatechange=stateChanged;
       req.send(null); 
	   }
}
function stateChanged()
{
    var flag,command,response;
    var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
  
    if(xmlhttp.readyState==4)
    {
    	
       if(xmlhttp.status==200)
       {
    	   
            response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            
            if(command=="get")
            {
            	
                if(flag=='success')
                {
                  
                    var empname=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
                
                    document.getElementById("emp_name").value=empname;
              
                     
                }
                else
                    {
                	alert('GPF No Does not Exist.');
                	
                	document.getElementById("gpfname").value="";
                	document.getElementById("emp_name").value="";
                	document.getElementById("designame").value="";
                	document.getElementById("off_name").value="";
                	
                    }
            } if(command=="checkgpf")
            {
            	
                if(flag=='success')
                {
                  
                   alert('This GPF NO Missing Credit/Debit is already submitted');
                   
                    document.getElementById("txtGpfNo").value="";
                    document.getElementById("emp_name").value="";
                    
                }
                
            }
       }
    }
}

function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("OFFICE_ID").length;
	 var cmbpage = document.getElementById("cmbpage");

	try
	{
		cmbpage.innerHTML = "";
	} 
	catch (e) 
	{
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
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
function changepage() 
{


	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("OFFICE_ID").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
   {
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{

		var OFFICE_ID = response.getElementsByTagName("OFFICE_ID")[i].firstChild.nodeValue;
		var OFFICE_NAME = response.getElementsByTagName("OFFICE_NAME")[i].firstChild.nodeValue;
		var DATE_OF_IMPLEMENT = response.getElementsByTagName("DATE_OF_IMPLEMENT")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		//var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
			td.appendChild(vali);
			tr.appendChild(td);
		} else 
		{

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="txtOffId="+OFFICE_ID;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(OFFICE_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);
		
		
		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(OFFICE_NAME);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var tdescimpl = document.createTextNode(DATE_OF_IMPLEMENT);
		td3.appendChild(tdescimpl);
		tr.appendChild(td3);

		tlist.appendChild(tr);

		seq++;
	}
	}
	else
	{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}
	   document.officewise_cutooff_frm.CmdAdd.disabled=false;
	   document.officewise_cutooff_frm.CmdUpdate.disabled=true;
	   document.officewise_cutooff_frm.CmdDelete.disabled=true;
	   document.officewise_cutooff_frm.CmdValidate.disabled=true;

}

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
 
 function clearAll()
 {
   document.officewise_cutooff_frm.txtOffId.value="";
   document.officewise_cutooff_frm.office_name.value="";
   document.officewise_cutooff_frm.doimpl.value=""; 
   document.officewise_cutooff_frm.txtOffId.disabled=false;	
   document.getElementById("offimg").style.display="block";


   document.officewise_cutooff_frm.CmdAdd.disabled=false;
   document.officewise_cutooff_frm.CmdUpdate.disabled=true;
   document.officewise_cutooff_frm.CmdDelete.disabled=true;
   document.officewise_cutooff_frm.CmdValidate.disabled=true;
   document.officewise_cutooff_frm.CmdClear.disabled=false;
    
 }
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
           if((document.officewise_cutooff_frm.txtOffId.value==""))
           { 
                alert("Please Enter Office ID");
                document.officewise_cutooff_frm.txtOffId.focus();
                return false;
           }
          
          else if(document.officewise_cutooff_frm.doimpl.value=="" )
          { 
               alert("Please Enter Date of Implement");
               document.officewise_cutooff_frm.doimpl.focus();
               return false;
          }
          
              return true;
  } 
 function nullChecknew()
 {
			 if((document.officewise_cutooff_frm.txtOffId.value==""))
			 { 
				 alert("Please Enter Office ID");
				 document.officewise_cutooff_frm.txtOffId.focus();
				 return false;
			 }
			
			 else if(document.officewise_cutooff_frm.doimpl.value=="" )
	          { 
	               alert("Please Enter Date of Implement");
	               document.officewise_cutooff_frm.doimpl.focus();
	               return false;
	          }
			 else
			 {
				 callServer('Check','null');
			 }
		
			 return true;      
      
 } 
 
 
 
 function callServer(command,param)
 {
	 
        var txtOffId=document.officewise_cutooff_frm.txtOffId.value;

        var office_name=document.officewise_cutooff_frm.office_name.value;
     
        var doimpl=document.officewise_cutooff_frm.doimpl.value;
     
 
      
        var url="";
       if(command=="Add")
    	        {
    	  
    	           var flag=nullChecknew();
    	            
                 if(flag==true)
                {
                    url="../../../../Leave_orgn_cfgserv?command=Add&txtOffId=" + txtOffId+"&doimpl="+doimpl;
                 
                    var req=getTransport();
                    req.open("GET",url,true);                      
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    }   
                    req.send(null);
                 }  
              }
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                     url="../../../../Leave_orgn_cfgserv?command=update&txtOffId=" + txtOffId+"&office_name="+office_name+"&doimpl="+doimpl;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
        
        else if(command=="Delete")
        {  
        	       url="../../../../Leave_orgn_cfgserv?command=delete&txtOffId=" + txtOffId;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                     url="../../../../Leave_orgn_cfgserv?command=validate&txtOffId=" + txtOffId+"&office_name="+office_name+"&doimpl="+doimpl;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
        else if(command=="Get")
        {            
        	
            url="../../../../Leave_orgn_cfgserv?command=Get";
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
                    req.send(null);
        }
        else if(command=="Check")
        {
                    var flag=document.officewise_cutooff_frm.txtOffId.value;
                    if(flag.length>0)
                    {
                     url="../../../../Leave_orgn_cfgserv?command=check&txtOffId=" + txtOffId;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
       
        else if (command == "loadname") 
        {
        	 
            if (flag == 'success') 
            {
            	
                var office_n = response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
                document.getElementById("txtOffice_name").value = office_n;

            }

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
 var checkflag=false;
 function updateResponse(response)
 {
	 
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			
 			alert("Record Added Successfully");
 			
 			clearAll();
 			callServer('Get','null');
 		}
 		
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Office id Already Exists");
 			document.officewise_cutooff_frm.txtOffId.value="";
 			document.officewise_cutooff_frm.office_name.value="";
 			document.officewise_cutooff_frm.txtOffId.focus();		
 		}
 	

 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 	 		
 	 		alert("Record Deleted Successfully");
 	 		clearAll();
 	 		callServer('Get','null');
 	     }
	}
 	 	
 else
 	 	{
 	 		
 	 		alert("Process failure");
 	 	}
}
 function viewResponse(req)
 {
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {   
        	 
        	
        	 response=req.responseXML.getElementsByTagName("response")[0];
        	// alert("response="+req.responseXML.getElementsByTagName("response")[0]);
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails(id)
 {
	
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../Leave_orgn_cfgserv?command=edit&"+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      }   
      req.send(null);
 }
 function editview(req)
 {
	 if(req.readyState==4)
     { 
     	
         if(req.status==200)
         {  
        	 
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   editResponse(baseResponse);
         }
     } 
 }
 function editResponse(response)
 {
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{      
	 		var txtOffId=response.getElementsByTagName("txtOffId")[0].firstChild.nodeValue;
	 		var doimpl=response.getElementsByTagName("doimpl")[0].firstChild.nodeValue;	 		 	
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	 		
	 		
	 		document.officewise_cutooff_frm.txtOffId.value=txtOffId;
	 		officedesig();
	 		document.officewise_cutooff_frm.doimpl.value=doimpl;
	 	
	 		
	 	   document.officewise_cutooff_frm.txtOffId.disabled=true;	
	 	   document.getElementById("offimg").style.display="none";
	 	   document.officewise_cutooff_frm.CmdAdd.disabled=true;
	 	   document.officewise_cutooff_frm.CmdUpdate.disabled=false;
	 	   document.officewise_cutooff_frm.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR')
	 	   {
	 		  document.officewise_cutooff_frm.CmdValidate.disabled=true;
	 		  document.officewise_cutooff_frm.CmdUpdate.disabled=true;
		 	   document.officewise_cutooff_frm.CmdDelete.disabled=true;
	 	   }
	 	   else
	 	   {
	 		  document.officewise_cutooff_frm.CmdValidate.disabled=false;
	 		 document.officewise_cutooff_frm.CmdUpdate.disabled=false;   
	 		 document.officewise_cutooff_frm.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }

 

 function officedesig()
 {
 	     var office_id=document.getElementById("txtOffId").value;
 	     var url="../../../../Leave_orgn_cfgserv?command=Office&office_id="+office_id;
 		// alert(url);
 		 var req=getTransport();
 	     req.open("GET",url,true); 
 	     //alert("valate");
 	     req.onreadystatechange=function()
 	     {
 	        processResponse2(req);
 	     };   
 	     req.send(null);
 	  
 	  
 }
 function processResponse2(req)
 {
 	 if(req.readyState==4)
      { 
 		
      	
          if(req.status==200)
          {  
         	
         	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
         	
       	      updatedResponse(baseResponse);
          }
      }
 }
 function updatedResponse(response)
 {

   if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Office")
 	{
 		var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 		if(flag=='success')
 		{
 			var office_name=response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
 			
 			document.getElementById("office_name").value=office_name;
 			
 			
 		}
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

	  
	  