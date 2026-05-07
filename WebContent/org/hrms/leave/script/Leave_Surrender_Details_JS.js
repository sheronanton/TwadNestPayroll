





function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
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
function clear1()
{
	document.Leave_surrender.txtEmployeeid.value='';
}
 function clearAll()
 {
	 document.Leave_surrender.reset();
	
		//alert("fdd");
	 document.Leave_surrender.txtEmployeeid.disabled=false;
	 if(document.Leave_surrender.formstat.value=="Add")
     {
   document.Leave_surrender.CmdAdd.disabled=false;
     }

  
 }
 
 function validateclearAll()
 {
	
	 document.Leave_surrender.leaveno.selectedIndex="";
	 document.Leave_surrender.reset();
	 document.Leave_surrender.txtEmployeeid.disabled=false;
	 document.Leave_surrender.validate.disabled=true;
  
 }
 function updateclearAll()
 {
	
	 document.Leave_surrender.leaveno.selectedIndex="";
	 document.Leave_surrender.reset();
	
  
     document.Leave_surrender.txtEmployeeid.disabled=false;
     document.Leave_surrender.CmdUpdate.disabled=true;
     document.Leave_surrender.CmdDelete.disabled=true;
 
   
  
 }
 
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
	 if(document.Leave_surrender.txtEmployeeid.value.length==0 )
     { 
          alert("Please enter Employee Id");
          document.Leave_surrender.txtEmployeeid.focus();
          return false;
     }
	else if(document.Leave_surrender.presidofficer.value.length==0 )
     { 
          alert("Please Enter Presiding Officer Name");
          document.Leave_surrender.presidofficer.focus();
          return false;
     }
	else  if(document.Leave_surrender.presidofficersuffix.value=="")
           { 
                alert("Please Enter Presiding Officer Suffix name");
                document.Leave_surrender.presidofficersuffix.focus();
                return false;
           }
          else if(document.Leave_surrender.presidingofficerdesig.value=="" )
           { 
                alert("Please Enter Presiding Officer Designation");
                document.Leave_surrender.presidingofficerdesig.focus();
                return false;
           }
          /*      else if(document.Leave_surrender.noOfDays.value.length==0 )
          { 
               alert("Please enter No of Days cancelled");
               document.Leave_cancellation.noOfDays.focus();
               return false;
          }
           else if(document.Leave_surrender.toDate.value.length==0 )
           { 
                alert("Please enter Cancel Upto date");
                document.Leave_cancellation.toDate.focus();
                return false;
           }
//           else if(document.Leave_cancellation.days_suffix.value.length==0 )
//           { 
//                alert("Please enter No of days/Suffix");
//                document.Leave_cancellation.days_suffix.focus();
//                return false;
//           }
           
	 */
          
         
                     
           return true;
     } 
 var winemp=null;
 function servicepopupSR()
 {
	
     if (winemp && winemp.open && !winemp.closed) 
     {
        winemp.resizeTo(500,600);
        winemp.moveTo(200,200); 
        winemp.focus();
        return ;
     }
       // alert('test11111');     
     winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
     winemp.moveTo(250,250);  
     winemp.focus();
     
 }
 function callServer(command,param)
 {
	// alert(command);
	var empId=document.Leave_surrender.txtEmployeeid.value;
	var txtOffId=document.Leave_surrender.txtOffId.value;
	
	var reqDate=document.Leave_surrender.reqDate.value;
	var elbalanceupto=document.Leave_surrender.elbalanceupto.value;
	var elbalanceover=document.Leave_surrender.elbalanceover.value;
	var noofdayssurrender=document.Leave_surrender.noofdayssurrender.value;
	var surrenderamount=document.Leave_surrender.surrenderamount.value;
	var presidofficer=document.Leave_surrender.presidofficer.value;
	var presidofficersuffix=document.Leave_surrender.presidofficersuffix.value;
	var presidingofficerdesig=document.Leave_surrender.presidingofficerdesig.value;
	var proceedingno=document.Leave_surrender.proceedingno.value;
	var proceedingdate=document.Leave_surrender.proceedingdate.value;
	var txtSubject=document.Leave_surrender.txtSubject.value;
	var txtReference=document.Leave_surrender.txtReference.value;
	var addpage1=document.Leave_surrender.addpage1.value;
	var addpage2=document.Leave_surrender.addpage2.value;
	var copyto=document.Leave_surrender.copyto.value;
	var signingauthorityname=document.Leave_surrender.signingauthorityname.value;
	var signingauthoritydesig=document.Leave_surrender.signingauthoritydesig.value;
	var remark=document.Leave_surrender.remark.value;

       
        var url="";
        
       
       if(command=="Add")
    	          {
    	   var leaveSurrenderno=document.Leave_surrender.leaveSurrenderno.value;
    		
    	  
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    	
                    url="../../../../Leave_Surrender_Details?command=Add" ;
                    		url=url+"&empId=" + empId+"&txtOffId=" + txtOffId+"&leaveSurrenderno="+leaveSurrenderno+"&reqDate="+reqDate;
                    		url=url+"&elbalanceupto=" + elbalanceupto+"&elbalanceover=" + elbalanceover+"&noofdayssurrender="+noofdayssurrender;
                    		url=url+"&surrenderamount=" + surrenderamount+"&presidofficer_name="+presidofficer+"&presidofficersuffix="+presidofficersuffix;
                    		url=url+"&presidingofficerdesig=" + presidingofficerdesig+"&proceedingno=" +proceedingno+"&proceedingdate="+proceedingdate;
                    		url=url+"&txtSubject=" + txtSubject+"&txtReference="+txtReference+"&addpage1="+addpage1+"&addpage2="+addpage2;
                    		url=url+"&copyto=" + copyto+"&signingauthorityname="+signingauthorityname+"&signingauthoritydesig="+signingauthoritydesig+"&remark="+remark;
                    		
                    		//alert(url);
                    var req=getTransport();
                    req.open("GET",url,true);   
                   // alert(req);
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    }   
                    req.send(null);
                    	}
                    
                   
                    
        }
        else if(command=="Update")
        {
        	var leaveno=document.Leave_surrender.leaveno.value;
        	
        	//alert("sd");
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	//alert("cal before");
                    	
                    	
                    	  url="../../../../Leave_Surrender_Details?command=update" ;
                    		url=url+"&empId=" + empId+"&txtOffId=" + txtOffId+"&leaveSurrenderno="+leaveno+"&reqDate="+reqDate;
                    		url=url+"&elbalanceupto=" + elbalanceupto+"&elbalanceover=" + elbalanceover+"&noofdayssurrender="+noofdayssurrender;
                    		url=url+"&surrenderamount=" + surrenderamount+"&presidofficer_name="+presidofficer+"&presidofficersuffix="+presidofficersuffix;
                    		url=url+"&presidingofficerdesig=" + presidingofficerdesig+"&proceedingno=" +proceedingno+"&proceedingdate="+proceedingdate;
                    		url=url+"&txtSubject=" + txtSubject+"&txtReference="+txtReference+"&addpage1="+addpage1+"&addpage2="+addpage2;
                    		url=url+"&copyto=" + copyto+"&signingauthorityname="+signingauthorityname+"&signingauthoritydesig="+signingauthoritydesig+"&remark="+remark;
                    		//alert(url);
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
        	var leaveno=document.Leave_surrender.leaveno.value;
        	
        	url="../../../../Leave_Surrender_Details?command=Delete" ;
      		url=url+"&leaveSurrenderno=" + leaveno+"&empId="+empId;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="validate")
        {  
        	
        	var leaveno=document.Leave_surrender.leaveno.value;
        	
        	
        	url="../../../../Leave_Surrender_Details?command=Validate" ;
        	url=url+"&leaveSurrenderno=" + leaveno+"&empId="+empId;
                 var req=getTransport();
                    req.open("GET",url,true); 
                    //alert("valate");
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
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
	 
 	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 	
 	if(res=="success")
 	{
 		//alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
 		{
 			
 			alert("Records Added Successfully");
 			
 			clearAll();
 			//callServer('Get','null');
 		}
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update")
 		{
 			//alert("del");
 			alert("Records Updated Successfully");
 			updateclearAll();
 			document.Leave_surrender.txtEmployeeid.disabled=false;
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate")
 		{
 			//alert("del");
 			alert("Validated Successfully");
 			validateclearAll();
 			document.Leave_surrender.txtEmployeeid.disabled=false;
 			//callServer('Get','null');
 		}
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getDetails")
 		{
 	   
 			var SURRENDER_DATE=response.getElementsByTagName("SURRENDER_DATE")[0].firstChild.nodeValue;
 			var BEFORE_EL_BAL_UPTO_LIMIT=response.getElementsByTagName("BEFORE_EL_BAL_UPTO_LIMIT")[0].firstChild.nodeValue;
 			var BEFORE_EL_BAL_OVER_LIMIT=response.getElementsByTagName("BEFORE_EL_BAL_OVER_LIMIT")[0].firstChild.nodeValue;  
 			var NO_OF_DAYS_OF_SURRENDER=response.getElementsByTagName("NO_OF_DAYS_OF_SURRENDER")[0].firstChild.nodeValue;
 			var SURRENDER_AMOUNT=response.getElementsByTagName("SURRENDER_AMOUNT")[0].firstChild.nodeValue;
 			var PRE_OFFICER_NAME=response.getElementsByTagName("PRE_OFFICER_NAME")[0].firstChild.nodeValue;
 			var PRE_OFFICER_SUFFIX=response.getElementsByTagName("PRE_OFFICER_SUFFIX")[0].firstChild.nodeValue;
 			var PRE_OFFICER_DESIG=response.getElementsByTagName("PRE_OFFICER_DESIG")[0].firstChild.nodeValue;
 			var SANCTION_PROC_NO=response.getElementsByTagName("SANCTION_PROC_NO")[0].firstChild.nodeValue;
 			var SANCTION_PROC_DATE=response.getElementsByTagName("SANCTION_PROC_DATE")[0].firstChild.nodeValue;
 			var PROCEED_SUBJECT=response.getElementsByTagName("PROCEED_SUBJECT")[0].firstChild.nodeValue;
 			var PROCEED_REFERENCE=response.getElementsByTagName("PROCEED_REFERENCE")[0].firstChild.nodeValue;
 			var REF_ADDL_PARA_1=response.getElementsByTagName("REF_ADDL_PARA_1")[0].firstChild.nodeValue;
 			var REF_ADDL_PARA_2=response.getElementsByTagName("REF_ADDL_PARA_2")[0].firstChild.nodeValue;
 			var COPY_TO=response.getElementsByTagName("COPY_TO")[0].firstChild.nodeValue;
 			var SIGN_AUTHORITY_NAME=response.getElementsByTagName("SIGN_AUTHORITY_NAME")[0].firstChild.nodeValue;
 			var SIGN_AUTHORITY_DESIG=response.getElementsByTagName("SIGN_AUTHORITY_DESIG")[0].firstChild.nodeValue;
 			var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	        
 			document.Leave_surrender.reqDate.value=SURRENDER_DATE;
 			document.Leave_surrender.elbalanceupto.value=BEFORE_EL_BAL_UPTO_LIMIT;
 			document.Leave_surrender.elbalanceover.value=BEFORE_EL_BAL_OVER_LIMIT;
 			document.Leave_surrender.noofdayssurrender.value=NO_OF_DAYS_OF_SURRENDER;
 			document.Leave_surrender.surrenderamount.value=SURRENDER_AMOUNT;
 			
 			document.Leave_surrender.presidofficer.value=PRE_OFFICER_NAME;
 			document.Leave_surrender.presidofficersuffix.value=PRE_OFFICER_SUFFIX;
 			document.Leave_surrender.presidingofficerdesig.value=PRE_OFFICER_DESIG;
 			document.Leave_surrender.proceedingno.value=SANCTION_PROC_NO;
 			document.Leave_surrender.proceedingdate.value=SANCTION_PROC_DATE;
 			
 			
 			document.Leave_surrender.txtSubject.value=PROCEED_SUBJECT;
 			document.Leave_surrender.txtReference.value=PROCEED_REFERENCE;
 			document.Leave_surrender.addpage1.value=REF_ADDL_PARA_1;
 			document.Leave_surrender.addpage2.value=REF_ADDL_PARA_2;
 			document.Leave_surrender.copyto.value=COPY_TO;
 			
 			document.Leave_surrender.signingauthorityname.value=SIGN_AUTHORITY_NAME;
 			document.Leave_surrender.signingauthoritydesig.value=SIGN_AUTHORITY_DESIG;
 			document.Leave_surrender.remark.value=REMARKS;
 			
 			
 		    document.Leave_surrender.CmdUpdate.disabled=false;
 		    document.Leave_surrender.CmdDelete.disabled=false;
 		    document.Leave_surrender.validate.disabled=false;
		   
 		 
 			
 		}
 		
 		
 		
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getCutoff")
 		{
 			
 			var cutoffdate=response.getElementsByTagName("cutoffdate")[0].firstChild.nodeValue;
 			var balanceupto=response.getElementsByTagName("balanceupto")[0].firstChild.nodeValue;
	           
 			var balanceover=response.getElementsByTagName("balanceover")[0].firstChild.nodeValue;
	           
 	       
 			var total=response.getElementsByTagName("total")[0].firstChild.nodeValue;
	             
 			
 			document.Leave_surrender.reqDate.value=cutoffdate;
 			document.Leave_surrender.elbalanceupto.value=balanceupto;
 			document.Leave_surrender.elbalanceover.value=balanceover;
 			document.Leave_surrender.noofdayssurrender.value=total;
 			
 			
 		}
 		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="getSurrender")
 		{
 			

 		     var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 		    // alert(flag);
 		     if(flag=='success')
 		     {
 		    	
 		          var count=response.getElementsByTagName("count");
 		         
 		          var itemcombo=document.getElementById("leaveno");
 		          for(var i=0;i<count.length;i++)
 		          {
 		             var surrenderno=response.getElementsByTagName("surrender")[i].firstChild.nodeValue;
 		            
 		             var opt =document.createElement("option"); 
 		             var text=document.createTextNode(surrenderno);
 		             opt.setAttribute("value",surrenderno);
 		             opt.appendChild(text);
 		             itemcombo.appendChild(opt);  
 		             
 		                         
 		              		             
 		          }
 		     }
 		     else{}		
 			
 		}
 		else{
 		
 		alert("Records Deleted Successfully");
 		clearAll();
 		document.Leave_surrender.txtEmployeeid.disabled=false;
 		//callServer('Get','null');
 		}
 	}
 	else
 	{
 		
 		alert("Process failure");
 	}
 		
 }
 function getDetails()
 {
	 var empId=document.Leave_surrender.txtEmployeeid.value;
	 var surrenderno=document.Leave_surrender.leaveno.value;	
	 var url="";
	   url="../../../../Leave_Surrender_Details?command=getDetails" ;
		url=url+"&surrenderno=" + surrenderno+"&empId="+empId;
            var req=getTransport();
             req.open("GET",url,true);        
             req.onreadystatechange=function()
             {
                processResponse(req);
             };   
             req.send(null);
	 
	 
	 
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
 var winemp=null;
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
     winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
     winemp.moveTo(250,250); 
     winemp.focus();
    
 }


 function doParentEmp(emp,name,designation)
 {
	// alert(name);
     //document.frmCurrentPosting.txtEmployeeid.value=emp;
     document.getElementById("txtEmployeeid").value=emp;
   //  document.getElementById("emp_name").value=name;
   //  document.getElementById("desg_name").value=designation;
     closeWin();
     met();
    // checkforValidId();
     //doFunction('loadempedit','null');
 }
 var empn=0;
 function met()
 {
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
     var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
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
                
                 var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                 if(flag=="failure")
                 {
                     clear1();
                     alert("Sorry! Employee ID Not Found");
                    
                 }
                 else if(flag=="Success")
                 {
                     
                     if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                     {
                     document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    
                     document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                  //  alert( document.Leave_surrender.formstat.value);
                     if(document.Leave_surrender.formstat.value=="Add")
                     {
                    	// alert("Hello");
                    	 getCutoff();
                     }
                     else if(document.Leave_surrender.formstat.value=="update")
                     {
                    	
                    	 getupdateSurrenderId();
                     }
                     
                    
                     }
                     else
                     {
                         alert("Employee ID not belongs to this Office.");
                         clear1();
                     }
                      
                 }
           }
         }
        
     };
     xmlhttp.send(null);
     }
    
 }
 function getupdateSurrenderId()
 {
	   var empId=document.Leave_surrender.txtEmployeeid.value;
		url="../../../../Leave_Surrender_Details?command=getSurrender&empId="+empId;
	   
		var req=getTransport();
	    req.open("GET",url,true);  
	    req.onreadystatechange=function()
        {
           processResponse(req);
        };   
        req.send(null);
 }
 
 
 function getCutoff()
 {
	 var empId=document.Leave_surrender.txtEmployeeid.value;
		url="../../../../Leave_Surrender_Details?command=getCutoff&empId="+empId;
		//alert(url);
	    var req=getTransport();
	    req.open("GET",url,true);  
	    req.onreadystatechange=function()
        {
           processResponse(req);
        }   
        req.send(null);
	 
	 
	 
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
	  
	  
	  
	 
	 function setDate1()
	 {
		 var s;
		 try
		 {
		 s=(document.Leave_surrender.fromDate.value).split("/");
		 }
		 catch(e){
			// alert(e);
			 return false;
		 }
		
		if(document.Leave_surrender.fromDate.value.length==10)
		{
		
			var one_day=1000*60*60*24*parseInt(document.Leave_surrender.noOfDays.value); 
			 var date1=new Date(s[2],(s[1]-1),s[0]);
var newmin=one_day+date1.getTime();
var newDate=new Date(newmin);
var newMonth,newday;
if((parseInt(newDate.getMonth())+1)<=9)
{
	newMonth="0"+(parseInt(newDate.getMonth())+1);
}
else
{
	newMonth=parseInt(newDate.getMonth())+1;
}
if((parseInt(newDate.getDate()))<=9)
{
	newday="0"+parseInt(newDate.getDate());
}
else
{
	newday=newDate.getDate();
}
		 document.Leave_surrender.toDate.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
		 }
		 
	 }
	 function check_fromdate(fromDate2)
	 {
		//alert("dfd");
		 //alert(fromDate);
		 try
		 {
		 var fromdate1=new Date;
		 var todate=new Date;
		// alert(fromDate2);
		 var formdate=document.Leave_surrender.fromDate.value.split("/");
		
		 if(parseInt(document.Leave_surrender.count.value)==1)
		 {
			
			 var s=document.Leave_surrender.from1.value;
				//	alert(s);
					var i1=s.split("/");
					fromdate1=new Date(i1[2],i1[1],i1[0]);
					s=document.Leave_surrender.to1.value;
						//	alert(s);
							 i1=s.split("/");
							 todate=new Date(i1[2],i1[1],i1[0]);
			
			// alert(fromdate+"fromdate1"+fromdate1);
		 }
		 else
		 {
		for(i=1;i<(parseInt(document.Leave_surrender.count.value));i++)
		{
			//alert("ddd"+document.getElementById("from"+i).value);
			var temp=new Date;
			var s=document.getElementById("from"+i).value;
		//	alert(s);
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("from"+(i+1)).value;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp=i11;
			}
			if(temp>i22)
			{
				fromdate1=i22;
				temp=i11;
			}
			else
			{
				temp=i22;
				fromdate1=i11;
			}
			
			
		}
		for(i=1;i<(parseInt(document.Leave_surrender.count.value));i++)
		{
			
			var temp1="";
			var temp=new Date;
			var s=document.getElementById("to"+i).value;
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("to"+(i+1)).value;;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp1=i11;
			}
			if(temp1<i22)
			{
				todate=i22;
				temp1=i11;
			}
			else
			{
				temp1=i22;
				todate=i11;
			}
			
			
			
		}
		 }
		
		//alert(formdate[2]+formdate[1]+formdate[0]);
			var checkdate=new Date;
			checkdate=new Date(formdate[2],formdate[1],formdate[0]);
			//alert(fromdate1+"*"+checkdate+"*"+ todate);
			//alert((fromdate1>checkdate));
			//alert((todate<checkdate));
		if((fromdate1>checkdate) || (todate<checkdate))
					
		{
			alert("Cancellation Fromdate is not valid");
			document.Leave_surrender.fromDate.value="";
			
			return false;
		}
		else
		{
			return true;
			check_todate(fromDate);
		}
	 }
		catch(e)
		{
			//alert(e);
			return false;
		}
	 }
	  
	 
	 function check_todate(fromDate)
	 {
		try
		{
		 var fromdate1=new Date;
		 var todate1=new Date;
		 var formdate=document.Leave_surrender.toDate.value.split("/");
		
		 if(parseInt(document.Leave_surrender.count.value)==1)
		 {
			 var s=document.Leave_surrender.from1.value;
				//	alert(s);
					var i1=s.split("/");
					fromdate1=new Date(i1[2],i1[1],i1[0]);
					s=document.Leave_surrender.to1.value;
						//	alert(s);
							 i1=s.split("/");
							 todate=new Date(i1[2],i1[1],i1[0]);
			
			 //alert(fromdate);
		 }
		 else
		 {
		for(i=1;i<(parseInt(document.Leave_surrender.count.value));i++)
		{
			//alert("ddd"+document.getElementById("from"+i).value);
			var temp=new Date;
			var s=document.getElementById("from"+i).value;
		//	alert(s);
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("from"+(i+1)).value;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp=i11;
			}
			if(temp>i22)
			{
				fromdate1=i22;
				temp=i11;
			}
			else
			{
				temp=i22;
				fromdate1=i11;
			}
			
			
		}
		for(i=1;i<(parseInt(document.Leave_surrender.count.value));i++)
		{
			
			var temp1="";
			var temp=new Date;
			var s=document.getElementById("to"+i).value;
			var i1=s.split("/");
			var i11=new Date(i1[2],i1[1],i1[0]);
			var p=document.getElementById("to"+(i+1)).value;;
			var i2=p.split("/");
			var i22=new Date(i2[2],i2[1],i2[0]);
			if(i==0)
			{
				temp1=i11;
			}
			if(temp1<i22)
			{
				todate=i22;
				temp1=i11;
			}
			else
			{
				temp1=i22;
				todate=i11;
			}
			
			
			
		}
		 }
		// alert(fromdate1+"to"+todate+document.Leave_surrender.fromDate.value);
		
			var checkdate=new Date(formdate[2],formdate[1],formdate[0]);
		 //alert(fromdate>document.Leave_surrender.fromDate.value);
		if((fromdate>checkdate) || (todate<checkdate))
					
		{
			alert("Cancellation To Date is not valid");
			document.Leave_surrender.toDate.value="";
			return false;
		}
		else if(fromDate>checkdate)
		{
			alert("ToDate is greater than FromDate");
			return false;
		}
		else
		{
			return true;
		}
		}
		catch(e)
		{
			return false;
		}
	 }
	  
	 
	 