var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var _Service_Period_Beg_Year=1971;

function doFunction(Command,param)
{
   
    if(param.length<4)
    {      
        alert("Wrong office id");
        return;
    }
   
    if(Command=="getuserid")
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
                        
                                    document.getElementById("txtuserId").value="";
                                  //  document.getElementById("office_name").value="";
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

function doParentEmp(jobid)
{

       // document.leave_absconding.txtDept_Id_work.value=deptid;
        document.pay_access_privillages.txtuserId.value=jobid ;
     //   doFunction('office',jobid);
      //  getoffice();
        return true;
   
}

function servicepopupSR()
{
  
    if (winemp && winemp.open && !winemp.closed)
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200);
       winemp.focus();
       return ;
    }
     //   alert('test');    
    winemp= window.open("../../../../org/hrms/payroll/jsp/ EmpSelectionPopupforOfficeforuserID.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
    winemp.moveTo(250,250); 
    winemp.focus();
   
}

function mymeth(aa)
{
	//alert("memeth");
var ids=aa.id;
	req=getTransport();
	   var myval=document.getElementById(ids).value;
	   var  txtOffId=document.getElementById("txtOffId").value;
	   if(myval==""){
		 //alert("Enter office id");  
	   }else{
	   
	       var url="../../../../Hrm_pay_Access_privileges_serv?command=check_id&myval=" + myval+"&txtOffId="+txtOffId;                
	      
   // url=url+"&sid="+Math.random();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
    	 if(req.readyState==4)
    	    {
    	    	
    	       if(req.status==200)
    	       {
    	    	   
    	            response=req.responseXML.getElementsByTagName("response")[0];
    	            command=response.getElementsByTagName("status")[0].firstChild.nodeValue;
    	            if(command!="success")
    	            {
    	            	alert("Invalid UserId ");
    	            	document.getElementById(ids).value="";
    	            	return false;
    	            }
    	          
    	       }
    	    }
    };
    req.send(null); 
}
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
function loadvalue(empid) 
{
	try
	{common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;

	//alert("rcells.item(2).lastchild.value "+rcells.item(2).lastChild.value);
	document.pay_access_privillages.txtuserId.value = rcells.item(3).firstChild.nodeValue;
	document.pay_access_privillages.paybillgroupid.value = rcells.item(2).firstChild.nodeValue;
	document.pay_access_privillages.dtefrom.value = rcells.item(4).firstChild.nodeValue;
	document.pay_access_privillages.paybillgroupid.value = rcells.item(2).lastChild.value;

	document.pay_access_privillages.cmdAdd.disabled = true;
	document.pay_access_privillages.cmddel1.disabled = false;
	}
	catch(d)
	{
		alert(d);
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
	try
	{
		tlist.innerHTML = "";
	} 
	catch (e) 
	{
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
		var PAY_BILL_GROUP_ID = response.getElementsByTagName("PAY_BILL_GROUP_ID")[i].firstChild.nodeValue;
		var PAY_BILL_GROUP_DESC= response.getElementsByTagName("PAY_BILL_GROUP_DESC")[i].firstChild.nodeValue;
		var DATE_EFFECTIVE_FROM = response.getElementsByTagName("DATE_EFFECTIVE_FROM")[i].firstChild.nodeValue;
		var USER_ID = response.getElementsByTagName("USER_ID")[i].firstChild.nodeValue;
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

			//var url = "javascript:viewDetails('" + seq + "')";
			var url = "javascript:loadvalue('" + seq + "')";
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
		var tdesc = document.createTextNode(PAY_BILL_GROUP_DESC);
		td2.appendChild(tdesc);
		//tr.appendChild(td2);
		
		
			var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
			sch_id.value = PAY_BILL_GROUP_ID;
			td2.appendChild(sch_id);
			tr.appendChild(td2);

			
		var td3 = document.createElement("TD");
		var tdescimpl = document.createTextNode(USER_ID);
		td3.appendChild(tdescimpl);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var tdescimpl1 = document.createTextNode(DATE_EFFECTIVE_FROM);
		td4.appendChild(tdescimpl1);
		tr.appendChild(td4);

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
         iframe.innerHTML="<tr><td align=center colspan=5>There is No Data to Display</td></tr>";
	}
	   document.pay_access_privillages.cmdAdd.disabled=false;
	   //document.pay_access_privillages.CmdUpdate.disabled=true;
	   document.pay_access_privillages.cmddel1.disabled=true;
	   //document.pay_access_privillages.CmdValidate.disabled=true;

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

   document.pay_access_privillages.txtuserId.value="";
   document.pay_access_privillages.paybillgroupid.value=0;
   document.pay_access_privillages.dtefrom.value=""; 
   
   document.pay_access_privillages.CmdAdd.disabled = false;
   //document.pay_access_privillages.CmdUpdate.disabled=true;
   document.pay_access_privillages.cmddel1.disabled=true;  
   document.pay_access_privillages.CmdClear.disabled=false;
    
 }
 
 
 function clearAll1()
 {

	 try{
		 document.pay_access_privillages.txtuserId.value="";
		 document.pay_access_privillages.paybillgroupid.value=0;
		 document.pay_access_privillages.dtefrom.value=""; 
		 //document.pay_access_privillages.txtOffId.disabled=false;	
		 //document.getElementById("offimg").style.display="block";


		 document.pay_access_privillages.cmdAdd.disabled = false;
		 //document.pay_access_privillages.CmdUpdate.disabled=true;
		 document.pay_access_privillages.cmddel1.disabled=true;
		 // document.pay_access_privillages.CmdValidate.disabled=true;
		 document.pay_access_privillages.CmdClear.disabled=false;
	 }
	 catch(h)
	 {
		// alert(h);
	 }
    
 }
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
           if((document.pay_access_privillages.txtuserId.value==""))
           { 
                alert("Please Enter User ID");
                document.pay_access_privillages.txtuserId.focus();
                return false;
           }
           else if(document.pay_access_privillages.paybillgroupid.value=="")
           { 
                alert("Please Select Pay bill Group ID");
                document.pay_access_privillages.paybillgroupid.focus();
                return false;
           }
          else if(document.pay_access_privillages.dtefrom.value=="" )
          { 
               alert("Please Enter Date of Implement");
               document.pay_access_privillages.dtefrom.focus();
               return false;
          }
          
              return true;
  } 
 function nullChecknew()
 {
	 if((document.pay_access_privillages.txtuserId.value==""))
     { 
          alert("Please Enter User ID");
          document.pay_access_privillages.txtuserId.focus();
          return false;
     }
     else if(document.pay_access_privillages.paybillgroupid.value=="")
     { 
          alert("Please Select Pay bill Group ID");
          document.pay_access_privillages.paybillgroupid.focus();
          return false;
     }
    else if(document.pay_access_privillages.dtefrom.value=="" )
    { 
         alert("Please Enter Date of Implement");
         document.pay_access_privillages.dtefrom.focus();
         return false;
    }
			/* else
			 {
				 callServer('Check','null');
			 }*/
		
			 return true;      
      
 } 
 
 
 
 function callServer(command,param)
 {
	 
        var txtOffId=document.pay_access_privillages.txtOffId.value;
        var txtuserId=document.pay_access_privillages.txtuserId.value;   
        var paybillgroupid=document.pay_access_privillages.paybillgroupid.value;
        var dtefrom=document.pay_access_privillages.dtefrom.value;
          
       var url="";
       if(command=="Add")
    	   {
    	  
    	         var flag=nullCheck();
    	            
                 if(flag==true)
                {
                    url="../../../../Hrm_pay_Access_privileges_serv?command=Add&txtOffId=" + txtOffId+"&txtuserId="+txtuserId+"&paybillgroupid="+paybillgroupid+"&dtefrom="+dtefrom;                
                    var req=getTransport();
                    req.open("GET",url,true);                      
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    } ;  
                    req.send(null);
                 }  
             }
        /*else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                     url="../../../../Hrm_pay_Access_privileges_serv?command=update&txtOffId=" + txtOffId+"&office_name="+office_name+"&doimpl="+doimpl;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }*/
        
        else if(command=="Delete")
        {  
        	 var paybillgroupid=document.pay_access_privillages.paybillgroupid.value;
        	
        	       url="../../../../Hrm_pay_Access_privileges_serv?command=delete&txtuserId=" + txtuserId+"&paybillgroupid="+paybillgroupid;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    } ;  
                    req.send(null);
        }
        /*else if(command=="Validate")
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

        }*/
        else if(command=="Get")
        {            
        	var officeid=document.getElementById("txtOffId").value;
        	//alert("get inside");
            url="../../../../Hrm_pay_Access_privileges_serv?command=Get&offid="+officeid;

            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }
        /*else if(command=="Check")
        {
                    var flag=document.pay_access_privillages.txtOffId.value;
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

        }*/
       
        /*else if (command == "loadname") 
        {
        	 
            if (flag == 'success') 
            {
            	
                var office_n = response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
                document.getElementById("txtOffice_name").value = office_n;

            }

        }*/
        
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
 			clearAll1();
 			//alert("afterclear");
 			callServer('Get','null');
 			
 			//alert("afterclearsdfas");
 		}
 		
 		
 		/*else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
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
 			document.pay_access_privillages.txtOffId.value="";
 			document.pay_access_privillages.office_name.value="";
 			document.pay_access_privillages.txtOffId.focus();		
 		}*/
 	

 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 	 		
 	 		alert("Record Deleted Successfully");
 	 		clearAll1();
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
        	 
        	
        	 response=	req.responseXML.getElementsByTagName("response")[0];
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
	 //alert(jid);
	
	  url="../../../../Hrm_pay_Access_privileges_serv?command=edit&"+jid;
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
	 		//var txtOffId=response.getElementsByTagName("txtOffId")[0].firstChild.nodeValue;
	 		var txtuserId=response.getElementsByTagName("txtuserId")[0].firstChild.nodeValue;
	 		var paybillgroupid=response.getElementsByTagName("paybillgroupid")[0].firstChild.nodeValue;	
	 		var dtefrom=response.getElementsByTagName("dtefrom")[0].firstChild.nodeValue;	
	 		
	 		//var ids=response.getElementsByTagName("dtefrom")[2].lastchild.value;	
	 		//PAY_BILL_GROUP_ID
	 		
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;        
	 		//document.pay_access_privillages.txtOffId.value=txtOffId;
	 		//officedesig();
	 		document.pay_access_privillages.txtuserId.value=txtuserId;
	 		document.pay_access_privillages.paybillgroupid.value=paybillgroupid;
	 		document.pay_access_privillages.dtefrom.value=dtefrom;
	 	 		
	 	  // document.pay_access_privillages.txtOffId.disabled=true;	
	 	   //document.getElementById("offimg").style.display="none";
	 	     document.pay_access_privillages.cmdAdd.disabled=true;
	 	   //document.pay_access_privillages.CmdUpdate.disabled=false;
	 	     document.pay_access_privillages.cmddel1.disabled=false;
	 	    //document.pay_access_privillages.CmdValidate.disabled=true;
	 		  //document.pay_access_privillages.CmdUpdate.disabled=true;
		 	  //document.pay_access_privillages.CmdValidate.disabled=false;
	 		// document.pay_access_privillages.CmdUpdate.disabled=false;   
	 	}
	 	else
	 	{
	 		alert("Process Failure");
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

	  
	  