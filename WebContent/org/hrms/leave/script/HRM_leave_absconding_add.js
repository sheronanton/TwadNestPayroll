
var service;
var __pagination=10;
// alert('test');
var totalblock=0;
var response="";
var s=0;
var winemp=null;
var my_window;
var jobflag;
_Service_Period_Beg_Year=1966;
function servicepopup()
{
   
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
     //   alert('test');     
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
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
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpPopupSRCtrlOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function doParentEmp(emp)
{
document.leave_absconding.eid.value=emp;
//document.leave_absconding.reset();
//clr();
getEmployee();

}

//////////////   FOR JOB POPUP WINDOW //////////////////////
var winjob;

function jobpopup()
{
    jobflag=true;
    
    if (winjob && winjob.open && !winjob.closed) 
    {
       winjob.resizeTo(500,600);
       winjob.moveTo(200,200); 
       winjob.focus();
       return;
    }
    else
    {
        winjob=null
    }
        
    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp","JobSearch_for_SR","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winjob.moveTo(200,200);  
 
    winjob.focus();
     
}

function forChildOption()
{
    if(jobflag==true)
    {
      if (winjob && winjob.open && !winjob.closed)
      {
       
         winjob.officeSelection(true,true,true,false);
       }
    }
    else
    {
             if (winjob1 && winjob1.open && !winjob1.closed)
              {
               
                 winjob1.officeSelection(false,false,false,true);
               }
    }
}


function doParentJob(jobid)
{

    if(jobflag==true)
    {
       // document.leave_absconding.txtDept_Id_work.value=deptid;
        document.leave_absconding.last_office.value=jobid ;
        getoffice();
        return true;
    }
  

}

//////////////   FOR JOB POPUP WINDOW1 //////////////////////
var winjob1;

function abscondpopup()
{
    jobflag=false;
    //alert('hsi');
    if (winjob1 && winjob1.open && !winjob1.closed) 
    {
       winjob1.resizeTo(500,600);
       winjob1.moveTo(200,200); 
       winjob1.focus();
       return;

    }
    else
    {
        winjob1=null
    }
        
    winjob1= window.open("Empabscondpopup.jsp","abscond_popup","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winjob1.moveTo(200,200);  
 
    winjob1.focus();
    
    
}



 /*function doParentJob(jobid,deptid)
{

    document.leave_absconding.txtOffice_Id.value=jobid;
    document.leave_absconding.txtDept_Id.value=deptid;
    doFunction('Load','null');
    return true

}*/

window.onunload=function()
{

if (winemp && winemp.open && !winemp.closed) winemp.close();
if (winjob && winjob.open && !winjob.closed) winjob.close();
if (winjob1 && winjob1.open && !winjob1.closed) winjob1.close();
if (my_window && my_window.open && !my_window.closed) my_window.close();

}

///////////////////////////////////////////////////////////////////////////////////


//************list all *************************
 function popwindow()
    {
        if((document.leave_absconding.eid.value==null)||(document.leave_absconding.eid.value.length==0))
        {
            alert("Enter the Employee Id");
            document.leave_absconding.eid.focus();
            return false;
        }
        if (my_window && my_window.open && !my_window.closed) 
        {
          
           my_window.focus();
           return;
    
        }
        else
        {
            my_window=null
        }
        var str="frmCurrentPosting_ListAll.jsp?id="+document.leave_absconding.eid.value;
        my_window= window.open(str,"mywindow1","status=1,height=400,width="+screen.availWidth+",resizable=yes, scrollbars=yes"); 
      my_window.moveTo(250,250);    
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

function getEmployee(){
	req=getTransport();
	   var empid=document.getElementById("eid").value;	   
	   if(empid==""){
		 alert('Enter Employee Id');
		 Clear();
	   }else{
	   
	       var url="../../../../Create_Leave_Abscond.av?command=abscondloademp&empId="+empid;
	       
       url=url+"&sid="+Math.random();
       req.open("GET",url,true);
       req.onreadystatechange=stateChanged;
       req.send(null);       
	   }
}
var requs="";
function checkAbscondEmploy(){	
	req=getTransport();
	var empid=document.getElementById("eid").value;
	var empnam=document.getElementById("ename").value;
	var desg=document.getElementById("edesg").value;
	if((empid=="")||(empnam=="")||(desg=="")){
	}else{
		var url="../../../../Create_Leave_Abscond.av?command=checkabscond&empId="+empid;	       
	       url=url+"&sid="+Math.random();
	       req.open("GET",url,true);
	       req.onreadystatechange=stateChanged;
	       req.send(null);	       
	}
}
function abscondingReportDetail(){
	var empid=document.getElementById("eid").value;
	var empnam=document.getElementById("ename").value;
	var desg=document.getElementById("edesg").value;
	var abscondReportId=document.getElementById("Rep_id").value;
	if(abscondReportId=="select"){
		alert("Select Absconding Report Id and Check the Employee Id");
		clearData();
	}else{
		var url="../../../../Create_Leave_Abscond.av?command=abscondingDetail&empId="+empid
				+"&abscondReportId="+abscondReportId;
	       url=url+"&sid="+Math.random();
	       req.open("GET",url,true);
	       req.onreadystatechange=stateChanged;
	       req.send(null);
	}
}
function getoffice(){
	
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
//var gpfcheckstatus;
function stateChanged(){
    var flag,command,response;  
    if(req.readyState==4){    	  
       if(req.status==200){    	  
            response=req.responseXML.getElementsByTagName("response")[0];                  
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;           
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;            
            if(command=="loademp"){            	
                if(flag=='success'){                  
                    var empname=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
                      var d_id=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
                       var dob=response.getElementsByTagName("date_of_birth")[0].firstChild.nodeValue;
                        var gpfno=response.getElementsByTagName("gpf_no")[0].firstChild.nodeValue;
                        var emp_id=response.getElementsByTagName("emp_id")[0].firstChild.nodeValue;
                     document.getElementById("ename").value=empname;
                     document.getElementById("edesg").value=d_id;
                     checkAbscondEmploy();
                }else if(flag=='failure'){
                	document.getElementById("eid").value='';
                	alert('Employee ID Does not Exist');
                	document.getElementById("eid").value="";
                    }
                else if((flag=='failure1')||(flag=='failure2')||(flag=='failure3'))
                {
                	document.getElementById("eid").value='';
                	alert("Employee does not belong to this office");
                }
                else if(flag=='exists')
                {
                	alert("This Employee's Record already Exists ");
                	document.getElementById("eid").value='';
                }
                
            }
            else if(command=="loadoffice")
            {
            	
            	 if(flag=="succuss")
                 {   
            		 office_name=response.getElementsByTagName("officename")[0].firstChild.nodeValue;            	
            		 document.leave_absconding.officename.value=office_name;
                 }
            	 else 
            	 {
            		 alert("Office id does not exist");
            		 document.getElementById("last_office").value='';
            	 }
            }  
            else if(command=="Add")
            {
            	alert("Add");
            	if(flag=='success')
            		alert("Record Added Sucessfully");
            	else
            		alert("Problem in Saving");
              }
            else if(command=="loadreport")
            {
            	alert("loadreport");
            
          }else if(command=="checkabscond"){
        	  if(flag=="exist"){
        		  var len=response.getElementsByTagName("ABSCOND_REPORT_ID").length;        		  
        		  var selectId=document.getElementById("Rep_id");
        		  var listOpt=document.createElement("OPTION");        		  
        		  selectId.length=0;
        		  selectId.appendChild(listOpt);
        		  listOpt.text="select";
        		  listOpt.value="select";
        		  for(var i=0; i<len; i++){
        			  listOpt=document.createElement("option");
        			  selectId.appendChild(listOpt);
        			  listOpt.text=response.getElementsByTagName("ABSCOND_REPORT_ID")[i].firstChild.nodeValue;
        			  listOpt.value=response.getElementsByTagName("ABSCOND_REPORT_ID")[i].firstChild.nodeValue;
        		  }
        	  }else if(flag=="notexist"){
        		  alert("This Employee Id does not exit for Absconding Report");
        	  }
          }else if(command=="absconddetail"){
        	  if(flag=="exist"){
        		  document.getElementById("absent_date").value=response.getElementsByTagName("ABSCOND_FROM_DATE")[0].firstChild.nodeValue;
        		  document.getElementById("last_office").value=response.getElementsByTagName("LAST_WORKING_OFFICE_ID")[0].firstChild.nodeValue;
        		  document.getElementById("officename").value=response.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
        		  document.getElementById("auth_name").value=response.getElementsByTagName("REPORTING_AUTH_NAME")[0].firstChild.nodeValue;
        		  document.getElementById("auth_desig").value=response.getElementsByTagName("REPORTING_AUTH_DESIG")[0].firstChild.nodeValue;
        		  document.getElementById("rep_date").value=response.getElementsByTagName("REPORT_DATE")[0].firstChild.nodeValue;
        		  var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
					 REMARKS=REMARKS.trim();
					 if(REMARKS==null ||REMARKS=='null')
						 REMARKS='';
        		  document.getElementById("remarks").value=REMARKS;
        		  if(response.getElementsByTagName("details_emp_id")[0].firstChild.nodeValue=="null")
        			  {
        			  //alert("no details found");
        			  document.getElementById("Add").disabled=false;
        			  document.leave_absconding.joinSession[0].checked=true;
        			  document.getElementById("days_duty").value="";
            		  document.getElementById("DUTY_DATE_FROM").value="";
            		  document.getElementById("EL_days").value="";
            		  document.getElementById("EL_DATE_FROM").value="";
            		  document.getElementById("EOLPA_days").value="";
            		  document.getElementById("EOLPA_DATE_FROM").value="";
            		  document.getElementById("LOP_days").value="";
            		  document.getElementById("LOP_DATE_FROM").value="";
            		  document.getElementById("clos_remarks").value="";
            		  document.getElementById("app_auth").value="";
            		  document.getElementById("app_desig").value="";
            		  document.getElementById("duty_rep_date").value="";
        			  }else
        				  {
        				  alert("Absconding Report Closure Details Exist");
        				  document.getElementById("Add").disabled=true;
        				  document.getElementById("duty_rep_date").value=response.getElementsByTagName("DUTY_JOINED_DATE")[0].firstChild.nodeValue;
                		  for(var i=0;i<2;i++)
                			  {
                			  if(document.leave_absconding.joinSession[i].value==response.getElementsByTagName("JOIN_SESSION")[0].firstChild.nodeValue)
                				  {
                				  document.leave_absconding.joinSession[i].checked=true;
                				  }
                			  }
        				  
        				 // document.getElementById("joinSession").value=response.getElementsByTagName("JOIN_SESSION")[0].firstChild.nodeValue;
                		  document.getElementById("days_duty").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_DUTY")[0].firstChild.nodeValue;
                		  document.getElementById("DUTY_DATE_FROM").value=response.getElementsByTagName("DUTY_DATE_FROM")[0].firstChild.nodeValue;
                		  document.getElementById("EL_days").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_EL")[0].firstChild.nodeValue;
                		  document.getElementById("EL_DATE_FROM").value=response.getElementsByTagName("EL_DATE_FROM")[0].firstChild.nodeValue;
                		  document.getElementById("EOLPA_days").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_EOLPA")[0].firstChild.nodeValue;
                		  document.getElementById("EOLPA_DATE_FROM").value=response.getElementsByTagName("EOLPA_DATE_FROM")[0].firstChild.nodeValue;
                		  document.getElementById("LOP_days").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_LOP")[0].firstChild.nodeValue;
                		  document.getElementById("LOP_DATE_FROM").value=response.getElementsByTagName("LOP_DATE_FROM")[0].firstChild.nodeValue;
                		  document.getElementById("clos_remarks").value=response.getElementsByTagName("details_remark")[0].firstChild.nodeValue;
                		  document.getElementById("app_auth").value=response.getElementsByTagName("APPR_AUTHORITY_NAME")[0].firstChild.nodeValue;
                		  document.getElementById("app_desig").value=response.getElementsByTagName("APPR_AUTHORITY_DESIG")[0].firstChild.nodeValue;
                		  
        				  
        				  }
        	  }else if(flag=="fail"){
        		  alert("Loading fail");
        	  }
          }
       }
    }
}
function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }


function compareDates (value1, value2) {
	var date1, date2;
	var month1, month2;
	var year1, year2;

	month1 = value1.substring (0, value1.indexOf ("-"));
	date1 = value1.substring (value1.indexOf ("-")+1, value1.lastIndexOf ("-"));
	year1 = value1.substring (value1.lastIndexOf ("-")+1, value1.length);

	month2 = value2.substring (0, value2.indexOf ("-"));
	date2 = value2.substring (value2.indexOf ("-")+1, value2.lastIndexOf ("-"));
	year2 = value2.substring (value2.lastIndexOf ("-")+1, value2.length);

	if (year1 > year2) return 1;
	else if (year1 < year2) return -1;
	else if (month1 > month2) return 1;
	else if (month1 < month2) return -1;
	else if (date1 > date2) return 1;
	else if (date1 < date2) return -1;
	else return 0;
	} 


String.prototype.trim = function() {
	a = this.replace(/^\s+/, '');
	return a.replace(/\s+$/, '');
	};
	
function Clear(){
	document.getElementById("eid").value="";
	document.getElementById("Rep_id").selected=0;
    document.getElementById("Rep_id").length=1;
    document.getElementById("ename").value="";
    document.getElementById("edesg").value="";
    document.getElementById("duty_rep_date").value="";
    document.getElementById("days_duty").value="";
    document.getElementById("DUTY_DATE_FROM").value="";
    document.getElementById("EL_days").value="";
    document.getElementById("EL_DATE_FROM").value="";
    document.getElementById("EOLPA_days").value="";
    document.leave_absconding.joinSession[0].checked=true;
    document.getElementById("EOLPA_DATE_FROM").value="";
    document.getElementById("LOP_days").value="";
    document.getElementById("LOP_DATE_FROM").value="";
    document.getElementById("clos_remarks").value="";
    document.getElementById("app_auth").value="";
    document.getElementById("app_desig").value="";
    clearData();
	}
function clearData(){
	document.getElementById("absent_date").value="";
    document.getElementById("last_office").value="";
    document.getElementById("auth_name").value="";
    document.getElementById("auth_desig").value="";
    document.getElementById("rep_date").value="";
    document.getElementById("remarks").value="";
    document.getElementById("officename").value="";
    
}
function nullcheck()
{
	 var empId=document.getElementById("eid").value;
	 var absent_date=document.getElementById("absent_date").value;
     var last_office=document.getElementById("last_office").value;
     var auth_name=document.getElementById("auth_name").value;
     var auth_desig=document.getElementById("auth_desig").value;
     var rep_date=document.getElementById("rep_date").value;
     var remarks=document.getElementById("remarks").value;
     if(empId==null||empId==""||empId.trim().length==0)
    	 {
    	 alert("Enter Employee Name");
    	 return false;
    	 }
     if(absent_date==null||absent_date=="")
	 {
	 alert("Enter Absent Date");
	 return false;
	 }
     if(last_office==null||last_office=="")
	 {
	 alert("Enter last office");
	 return false;
	 }
     if(auth_name==null||auth_name=="")
	 {
	 alert("Enter authority name");
	 return false;
	 }
     if(auth_desig==null||auth_desig=="")
	 {
	 alert("Enter authority Designation");
	 return false;
	 }
     if(rep_date==null||rep_date=="")
	 {
	 alert("Enter Reporting Date");
	 return false;
	 }
     if(compareDates (absent_date,rep_date)==1)
    	 
    	 {
    	 alert("Reporting Date should be greater than or equal to Absent Date");
    	 document.getElementById("rep_date").value="";
    	 return false;
    	 }
     return true;
     
}

function callServer(command){
	var empId=document.getElementById("eid").value;       
    var absent_date=document.getElementById("absent_date").value;
    var last_office=document.getElementById("last_office").value;
    var auth_name=document.getElementById("auth_name").value;
    var auth_desig=document.getElementById("auth_desig").value;
    var rep_date=document.getElementById("rep_date").value;           
    var offid=document.getElementById("offid").value;
    var rep_id=document.getElementById("Rep_id").value;
    var duty_rep_date=document.getElementById("duty_rep_date").value;
    var days_duty=document.getElementById("days_duty").value;
    var duty_date_from=document.getElementById("DUTY_DATE_FROM").value;
    var el_days=document.getElementById("EL_days").value;
    var el_date_from=document.getElementById("EL_DATE_FROM").value;
    var eolpa_days=document.getElementById("EOLPA_days").value;
    var eolpa_date_from=document.getElementById("EOLPA_DATE_FROM").value;
    var lop_days=document.getElementById("LOP_days").value;
    var lop_date_from=document.getElementById("LOP_DATE_FROM").value;
    var clos_remarks=document.getElementById("clos_remarks").value;
    var app_auth=document.getElementById("app_auth").value;
    var app_desig=document.getElementById("app_desig").value;
    var joinSession="";
    for (var i=0; i < document.leave_absconding.joinSession.length; i++){
		   if (document.leave_absconding.joinSession[i].checked){
			   joinSession = document.leave_absconding.joinSession[i].value;
		      }
		   }
    	var sp=duty_rep_date.split("/");
		var day=parseInt(sp[0])-1;
		var month=parseInt(sp[1]);
		var year=parseInt(sp[2]);				
		var d = new Date(duty_rep_date);		
		d.setFullYear(year, month-1, day);		
		var absentTo=d.getDate()+"/"+(d.getMonth()+1)+"/"+d.getFullYear();	
		if(command=="Add"){
			if(nullcheck()){      
						var url="";    	    		 
	            		url="../../../../Create_Leave_Abscond.av?command=Addreport&empId="+empId+"&absent_date="+absent_date
	            		 +"&joinSession="+joinSession
	            		 +"&rep_id="+rep_id+"&duty_rep_date="+duty_rep_date+"&days_duty="+days_duty+"&duty_date_from="+duty_date_from+"&absentTo="+absentTo
	            		 +"&el_days="+el_days+"&el_date_from="+el_date_from+"&eolpa_days="+eolpa_days+"&eolpa_date_from="+eolpa_date_from
	            		 +"&lop_days="+lop_days+"&lop_date_from="+lop_date_from+"&clos_remarks="+clos_remarks+"&app_auth="+app_auth+"&app_desig="+app_desig;
	            		 url=url+"&sid="+Math.random();	            		
	                     var req=getTransport();
	                      req.open("GET",url,true);        
	                      req.onreadystatechange=function(){
	                    	  serverResponse(req);
	                      };
	                      req.send(null);    	  
					}
    	}else if(command=="Update"){		
    	   if(nullcheck()){    	
    		   url="../../../../Create_Leave_Abscond.av?command=Updateabscond&empId="+empId+"&absent_date="+absent_date
      		 +"&joinSession="+joinSession+"&rep_id="+rep_id+"&duty_rep_date="+duty_rep_date+"&days_duty="+days_duty
      		 +"&duty_date_from="+duty_date_from+"&absentTo="+absentTo+"&el_days="+el_days+"&el_date_from="+el_date_from+"&eolpa_days="+eolpa_days
      		 +"&eolpa_date_from="+eolpa_date_from+"&lop_days="+lop_days+"&lop_date_from="+lop_date_from+"&clos_remarks="+clos_remarks+"&app_auth="+app_auth+"&app_desig="+app_desig;
    		   url=url+"&sid="+Math.random();  		
    		   var req=getTransport();
    		   req.open("GET",url,true);        
    		   req.onreadystatechange=function(){
    			   	serverResponse(req);                 
    		   };           
            req.send(null);
           }
    }else if(command=="Delete"){    	   
           rep_id=rep_id.trim(); 
    	   url="../../../../Create_Leave_Abscond.av?command=deleteabscond&rep_id="+rep_id+"&empId="+empId;
       				var req=getTransport();
                   req.open("GET",url,true);        
                   req.onreadystatechange=function(){
                	   serverResponse(req);                      
                   };
                   req.send(null);
       }else if(command=="validate"){ 
    	  // alert("under validation");
    	   var rep_id=document.getElementById("Rep_id").value;
           
           var duty_rep_date=document.getElementById("duty_rep_date").value;
           var days_duty=document.getElementById("days_duty").value;
           var duty_date_from=document.getElementById("DUTY_DATE_FROM").value;
           var el_days=document.getElementById("EL_days").value;
           var el_date_from=document.getElementById("EL_DATE_FROM").value;
           var eolpa_days=document.getElementById("EOLPA_days").value;
           var eolpa_date_from=document.getElementById("EOLPA_DATE_FROM").value;
           var lop_days=document.getElementById("LOP_days").value;
           var lop_date_from=document.getElementById("LOP_DATE_FROM").value;
           var clos_remarks=document.getElementById("clos_remarks").value;
           var app_auth=document.getElementById("app_auth").value;
           var app_desig=document.getElementById("app_desig").value;
           if(rep_id=="" || rep_id=="null")
           {
        	   alert("please Choose Absconding Report ID");
        	   return false;
           }else if(duty_rep_date=="" || duty_rep_date=="null")
           {
        	   alert("please Enter Date Reported for duty");
        	   return false;
           }else if(days_duty=="" || days_duty=="null")
           {
        	   alert("please Enter No. of days treated as duty");
        	   return false;
           }else if(duty_date_from=="" || duty_date_from=="null")
           {
        	   alert("please Enter Date from treated as duty");
        	   return false;
           }else if(el_days=="" || el_days=="null")
           {
        	   alert("please Enter No. of days treated as EL");
        	   return false;
           }else if(el_date_from=="" || el_date_from=="null")
           {
        	   alert("please Enter Date from treated as EL");
        	   return false;
           }else if(eolpa_days=="" || eolpa_days=="null")
           {
        	   alert("please Enter No. of days treated as EOLPA");
        	   return false;
           }else if(eolpa_date_from=="" || eolpa_date_from=="null")
           {
        	   alert("please Enter Date from treated as EOLPA");
        	   return false;
           }else if(lop_days=="" || lop_days=="null")
           {
        	   alert("please Enter No. of days treated as Loss of pay");
        	   return false;
           }else if(lop_date_from=="" || lop_date_from=="null")
           {
        	   alert("please Enter Date from treated as Loss of pay");
        	   return false;
           }else
        	   {
    	   url="../../../../Create_Leave_Abscond.av?command=validateabscond&empId="+empId+"&absent_date="+absent_date
      		 +"&joinSession="+joinSession+"&rep_id="+rep_id+"&duty_rep_date="+duty_rep_date+"&days_duty="+days_duty
      		 +"&duty_date_from="+duty_date_from+"&absentTo="+absentTo+"&el_days="+el_days+"&el_date_from="+el_date_from+"&eolpa_days="+eolpa_days
      		 +"&eolpa_date_from="+eolpa_date_from+"&lop_days="+lop_days+"&lop_date_from="+lop_date_from+"&clos_remarks="+clos_remarks+"&app_auth="+app_auth+"&app_desig="+app_desig;
    		   url=url+"&sid="+Math.random();  	
       				var req=getTransport();
                   req.open("GET",url,true);        
                   req.onreadystatechange=function(){
                	   serverResponse(req);                       
                   };
                   
                 
                  
                   req.send(null);
                	   }
                  
                   
       }
      
       else if(command=="Get")
       {      
    	   
    	
    	   var rep_id=document.getElementById("Rep_id").value;
    	  
    	   url="../../../../Create_Leave_Abscond.av?command=loadreport&Rep_id="+rep_id;
    	 
    	
		    var req=getTransport();
		            
    	 
           req.open("GET",url,true);    
           req.onreadystatechange=function()
           {
        	   response=req.responseXML.getElementsByTagName("response")[0];
               command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
      
               flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
              
        		if(flag=='success')
            	{
					 var empname=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
					 var ABSCOND_FROM_DATE=response.getElementsByTagName("ABSCOND_FROM_DATE")[0].firstChild.nodeValue;
					 var LAST_WORKING_OFFICE_ID=response.getElementsByTagName("LAST_WORKING_OFFICE_ID")[0].firstChild.nodeValue;
					 var designation=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
					 var emp_id=response.getElementsByTagName("emp_id")[0].firstChild.nodeValue;
					 var REPORT_DATE=response.getElementsByTagName("REPORT_DATE")[0].firstChild.nodeValue;
					 var REPORTING_AUTH_DESIG=response.getElementsByTagName("REPORTING_AUTH_DESIG")[0].firstChild.nodeValue;
					 var REPORTING_AUTH_NAME=response.getElementsByTagName("REPORTING_AUTH_NAME")[0].firstChild.nodeValue;
					 var office_name=response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
					
					 var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
					 REMARKS=REMARKS.trim();
					 if(REMARKS==null ||REMARKS=='null')
						 REMARKS='';
					document.getElementById("ename").value=empname;
					document.getElementById("edesg").value=designation;
					document.getElementById("eid").value=emp_id;
					document.getElementById("absent_date").value=ABSCOND_FROM_DATE;
				     document.getElementById("last_office").value=LAST_WORKING_OFFICE_ID;
				    document.getElementById("auth_name").value=REPORTING_AUTH_NAME;
				     document.getElementById("auth_desig").value=REPORTING_AUTH_DESIG;
				     document.getElementById("rep_date").value=REPORT_DATE;
				     document.getElementById("remarks").value=REMARKS;
				      document.leave_absconding.officename.value=office_name;
				    
            	}
        		else if(flag=='notexist') 
        			alert("Record does not Exists");
        		else if(flag=='already')
        			 alert("Record already Validated");
            	else
            		alert("Problem in Saving");
              };
       

           
           req.send(null); 
         
		           
       }
       else if(command=="Print")
       {            
    	 
    	  url="../../../../Create_Leave_Abscond.av?command=loadreport";
    	 
    	  
		            var req=getTransport();
		            
		            req.open("GET",url,true);
		            
		            req.onreadystatechange=function()
		            {
		            	if(req.readyState==4)
		            		{
		            	//	alert(req.getResponseHeader("Content-Type"));
		            //alert(req.responseText);
		            	//var r=window.open("pages/HR/PAY/index.jsp");
		            	
		                  //	r.document.write(req.responseText);
		            		}
		               // processResponse(req);
		            };  
       
		            req.send(null);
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
            if(currentYear<1970)
            {
            
                    alert('Entered date should be greater than'+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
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
         
            if(currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be greater than'+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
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
            return false;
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
	  
function checkcurdt(t){
	 if(t.value.length==0)
	        return false;
	    if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
	    {
	    	//alert("mydate "+document.getElementById('dathid').value);
	    	var datappl=document.getElementById('absent_date').value;    	    	
	        // var c=t.value.replace(/-/g,'/');
	         var c=t.value;
	        try{
	        var f=DateFormat(t,c,event,true,'3');
	        }catch(e){
	        //exception  start        	
	         t.value=c;
	         	var pd=datappl.split('/');
	         	var pday=pd[0];
	         	var pmonth=pd[1];
	         	var pyear=pd[2];
	            var sc=t.value.split('/');
	            var currenDay =sc[0];
	            var currentMonth=sc[1];
	            var currentYear=sc[2];
	            var dayobj = new Date(currentYear, currentMonth-1, currenDay);
	            //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
	            if(parseInt(currentYear) < parseInt(pyear)  || currentYear<_Service_Period_Beg_Year)
	            {
	            
	                    alert('Entered Year should be greater than Absent date year');
	                    t.value="";
	                    t.focus();
	                    return false;
	           } 
	           else if(currentYear == pyear)
	            {
	                    if( currentMonth < pmonth)
	                    {
	                        alert('Entered Month should be greater than Absent date month');
	                        t.value="";
	                        t.focus();
	                        return false;
	                    }
	                    else if( currentMonth == pmonth)
	                    {
	                        if(currenDay <= pday )
	                        {
	                                alert('Entered day should be greater than Absent date day');
	                                t.value="";
	                                t.focus();
	                                return false;
	                        }
	                    }
	                    
	            }
	           else if(dayobj.getMonth()+1!=currentMonth){
	        	   alert("Enter Valid Month");
	        	   t.value="";
	        	return false;   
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
	         
	            if(currentYear < pyear  || currentYear<_Service_Period_Beg_Year)
	            {
	            
	            		alert('Entered Year should be greater than or equal to Absent date Year');
	                    t.value="";
	                    t.focus();
	                    return false;
	           } 
	           else if(currentYear == pyear)
	            {
	                    if( currentMonth < pmonth)
	                    {
	                    	alert('Entered Month should be greater than or equal to Absent date Month');
	                        t.value="";
	                        t.focus();
	                        return false;
	                    }
	                    else if( currentMonth == pmonth)
	                    {
	                        if(currenDay <= pday )
	                        {
	                        		alert('Entered day should be greater than Absent date day');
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
	  function checkfromdt(t)
	  {	
	      if(t.value.length==0)
	          return false;
	      if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
	      {
	      	//alert("mydate "+document.getElementById('dathid').value);
	      	var datappl=document.getElementById('duty_rep_date').value;    	    	
	          // var c=t.value.replace(/-/g,'/');
	           var c=t.value;
	          try{
	          var f=DateFormat(t,c,event,true,'3');
	          }catch(e){
	          //exception  start        	
	           t.value=c;
	           	var pd=datappl.split('/');
	           	var pday=pd[0];
	           	var pmonth=pd[1];
	           	var pyear=pd[2];
	              var sc=t.value.split('/');
	              var currenDay =sc[0];
	              var currentMonth=sc[1];
	              var currentYear=sc[2];
	              var dayobj = new Date(currentYear, currentMonth-1, currenDay);
	              //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
	              if(parseInt(currentYear) > parseInt(pyear)  || currentYear<_Service_Period_Beg_Year)
	              {
	              
	                      alert('Entered Year should be greater lesser than Date Reported for duty');
	                      t.value="";
	                      t.focus();
	                      return false;
	             } 
	             else if(currentYear == pyear)
	              {
	                      if( currentMonth > pmonth)
	                      {
	                    	  alert('Entered month should be less than Date Reported for duty');
	                          t.value="";
	                          t.focus();
	                          return false;
	                      }
	                      else if( currentMonth == pmonth)
	                      {
	                          if(currenDay >= pday )
	                          {
	                        	  alert('Entered day should be less than Date Reported for duty');
	                                  t.value="";
	                                  t.focus();
	                                  return false;
	                          }
	                      }
	                      
	              }
	             else if(dayobj.getMonth()+1!=currentMonth){
	          	   alert("Enter Valid Month");
	          	   t.value="";
	          	return false;   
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
	           
	              if(currentYear > pyear  || currentYear<_Service_Period_Beg_Year)
	              {
	              
	              		alert('Entered Year should be less than or equal to Date Reported for duty');
	                      t.value="";
	                      t.focus();
	                      return false;
	             } 
	             else if(currentYear == pyear)
	              {
	                      if( currentMonth > getCurrentMonth())
	                      {
	                    	  alert('Entered month should be less than Date Reported for duty');
	                          t.value="";
	                          t.focus();
	                          return false;
	                      }
	                      else if( currentMonth == pmonth)
	                      {
	                          if(currenDay >= pday )
	                          {
	                          		alert('Entered day should be less than Date Reported for duty');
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
	              return false;
	      }
	      return true;
	      
	  }
function days_count(){
	//var dat1=document.getElementById("");
}

function days_between(date1, date2) {
	alert("date1 "+date1+" date2 "+date2);
    var ONE_DAY = 1000 * 60 * 60 * 24;	
	var date1_ms = date1.getTime();
    var date2_ms = date2.getTime();
    var difference_ms = Math.abs(date1_ms - date2_ms);    
    return Math.round(difference_ms/ONE_DAY);

}

function serverResponse(req){
	if (req.readyState == 4) {
		if (req.status == 200) {			 
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}

function updateResponse(req){	    	   
	    var flag=req.getElementsByTagName("flag")[0].firstChild.nodeValue;
	    if(flag=='success'){
	    	if(req.getElementsByTagName("command")[0].firstChild.nodeValue=="Addreport"){  	  	  	  		
	  	  		  alert("Record Added Sucessfully");
	  	  	      Clear();
	  	  	 }else if(req.getElementsByTagName("command")[0].firstChild.nodeValue=="Update"){	    	
		    		alert("Updated Sucessfully");
		    		Clear();        	
		    }else if(req.getElementsByTagName("command")[0].firstChild.nodeValue=="delete"){	    	
            	alert("Deleted Sucessfully");
            	Clear();           
		    }else if(req.getElementsByTagName("command")[0].firstChild.nodeValue="validate"){
		    	alert("Validated Sucessfully");
            	Clear();
		    }else if(req.getElementsByTagName("command")[0].firstChild.nodeValue=="alreadyvalidate"){
		    	alert("Record  already validated");
		    	Clear();
		    }
	    }else{
	    	alert("Problem in Process");
	    }
}
function updateAbscondingReportDetail(){
	var empid=document.getElementById("eid").value;
	var empnam=document.getElementById("ename").value;
	var desg=document.getElementById("edesg").value;
	var abscondReportId=document.getElementById("Rep_id").value;
	if(abscondReportId=="select"){
		alert("Select Absconding Report Id and Check the Employee Id");
		clearData();
	}else{
		requs=getTransport();
		var url="../../../../Create_Leave_Abscond.av?command=listabscond&empId="+empid
				+"&abscondReportId="+abscondReportId;
	       url=url+"&sid="+Math.random();
	       requs.open("GET",url,true);
	       requs.onreadystatechange=stateChanged1;	       
	       requs.send(null);
	}
}
function stateChanged1(){
	var flag,command,response;  
    if(requs.readyState==4){    	  
       if(requs.status==200){    	   
            response=requs.responseXML.getElementsByTagName("response")[0];                  
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;           
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            if(command=="updatelist"){
            	if(flag=="success"){
            		
            		document.getElementById("absent_date").value=response.getElementsByTagName("ABSCOND_FROM_DATE")[0].firstChild.nodeValue;
          		  	document.getElementById("last_office").value=response.getElementsByTagName("LAST_WORKING_OFFICE_ID")[0].firstChild.nodeValue;
          		  	document.getElementById("officename").value=response.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
          		  	document.getElementById("auth_name").value=response.getElementsByTagName("REPORTING_AUTH_NAME")[0].firstChild.nodeValue;
          		  	document.getElementById("auth_desig").value=response.getElementsByTagName("REPORTING_AUTH_DESIG")[0].firstChild.nodeValue;
          		  	document.getElementById("rep_date").value=response.getElementsByTagName("REPORT_DATE")[0].firstChild.nodeValue;
          		  	var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
  					REMARKS=REMARKS.trim();
  					if(REMARKS==null ||REMARKS=='null')
  						 REMARKS='';
  					document.getElementById("remarks").value=REMARKS;
  					if(response.getElementsByTagName("JOIN_SESSION")[0].firstChild.nodeValue=="fn"){
  						document.leave_absconding.joinSession[0].checked=true;
  					}else{
  						document.leave_absconding.joinSession[1].checked=true;
  					}
  					var REMARKS1=response.getElementsByTagName("CREMARKS")[0].firstChild.nodeValue;
  					REMARKS1=REMARKS1.trim();
  					if(REMARKS1==null ||REMARKS1=='null')
  						 REMARKS1='';
  					document.getElementById("duty_rep_date").value=response.getElementsByTagName("DUTY_JOINED_DATE")[0].firstChild.nodeValue;
  					document.getElementById("days_duty").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_DUTY")[0].firstChild.nodeValue;
  					document.getElementById("DUTY_DATE_FROM").value=response.getElementsByTagName("DUTY_DATE_FROM")[0].firstChild.nodeValue;
  					document.getElementById("EL_days").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_EL")[0].firstChild.nodeValue;
  					document.getElementById("EL_DATE_FROM").value=response.getElementsByTagName("EL_DATE_FROM")[0].firstChild.nodeValue;
  					document.getElementById("EOLPA_days").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_EOLPA")[0].firstChild.nodeValue;
  					document.getElementById("EOLPA_DATE_FROM").value=response.getElementsByTagName("EOLPA_DATE_FROM")[0].firstChild.nodeValue;
  					document.getElementById("LOP_days").value=response.getElementsByTagName("NO_OF_DAYS_TREAT_LOP")[0].firstChild.nodeValue;
  					document.getElementById("LOP_DATE_FROM").value=response.getElementsByTagName("LOP_DATE_FROM")[0].firstChild.nodeValue;
  					document.getElementById("clos_remarks").value=REMARKS1;
  					document.getElementById("app_auth").value=response.getElementsByTagName("APPR_AUTHORITY_NAME")[0].firstChild.nodeValue;
  					document.getElementById("app_desig").value=response.getElementsByTagName("APPR_AUTHORITY_DESIG")[0].firstChild.nodeValue;
  					if(response.getElementsByTagName("process_flow_id_details")[0].firstChild.nodeValue=='FR')
  					{
  						document.getElementById("Update").disabled=true;
  						document.getElementById("Delete").disabled=true;
  						document.getElementById("validate").disabled=true;
  						alert("Absconding Report Details Already Validated ");
  					}else
  						if(response.getElementsByTagName("process_flow_id_details")[0].firstChild.nodeValue=='MD'|| response.getElementsByTagName("process_flow_id_details")[0].firstChild.nodeValue=='CR')
  						{
  							document.getElementById("Update").disabled=false;
  	  						document.getElementById("Delete").disabled=false;
  	  					document.getElementById("validate").disabled=false;
  						}
            	}else if(flag=="fail"){
            		clearData();
            		 document.getElementById("duty_rep_date").value="";
            		    document.getElementById("days_duty").value="";
            		    document.getElementById("DUTY_DATE_FROM").value="";
            		    document.getElementById("EL_days").value="";
            		    document.getElementById("EL_DATE_FROM").value="";
            		    document.getElementById("EOLPA_days").value="";
            		    document.leave_absconding.joinSession[0].checked=true;
            		    document.getElementById("EOLPA_DATE_FROM").value="";
            		    document.getElementById("LOP_days").value="";
            		    document.getElementById("LOP_DATE_FROM").value="";
            		    document.getElementById("clos_remarks").value="";
            		    document.getElementById("app_auth").value="";
            		    document.getElementById("app_desig").value="";
            		    document.getElementById("Update").disabled=true;
  						document.getElementById("Delete").disabled=true;
            		alert("Absconding Report Details does not exit for this Employee");
            	}
            }
       }
    }
}

