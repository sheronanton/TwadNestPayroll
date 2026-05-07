var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var winemp=null;
var my_window;
function servicepopupSR()
{
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
}

function doFunction(Command,param)
{
    var empid=document.frmCurrentPosting.emp_id.value;
    if(Command=='loadempedit')
    {
        var check=notNull(null);
        if(check)
        {
                startwaiting(document.frmCurrentPosting) ;
                service=null;
                var url="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empid;
                req.open("GET",url,true);
                req.onreadystatechange=handleResponse;
                if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();  
        }        
    }
}

function doParentEmp(emp,name,designation)
{
	document.getElementById("emp_id").value=emp;
	document.getElementById("emp_name").value=name;
	document.getElementById("designation").value=designation;
}
var empn=0;
function met()
{
  var  xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    
    //alert("under method");
    empn=document.getElementById("emp_id").value;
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
                	alert("Employee ID Not Found");
                    document.getElementById("emp_id").value="";
                	document.getElementById("emp_name").value="";
                	document.getElementById("designation").value="";
                   
                }
                else if(flag=="Success")
                {
                    //alert("success");
                    if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    document.getElementById("designation").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                    
                    
                    }
                    else
                    {
                        alert("Employee ID not belongs to this Office.");
                        document.getElementById("emp_id").value="";
                    	document.getElementById("emp_name").value="";
                    	document.getElementById("designation").value="";
                       
                    }
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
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
    
     document.CadreForm.emp_id.value="";
     document.CadreForm.date.value="";  
     document.CadreForm.DEDUCTION_CODE.value=0;
     document.CadreForm.InstitutionCategory.value=0;
     document.CadreForm.InstitutionName.value=0;
     document.CadreForm.InstitutionBranch.value=0;
     document.CadreForm.cmbsgroup.value=0;
     document.CadreForm.LOAN_AMOUNT.value="";
     document.CadreForm.AC_NO.value="";
     document.CadreForm.COMMENCEMENT_DATE.value="";
     document.CadreForm.SUM_ASSURED.value="";
     document.CadreForm.PREMIUM_AMOUNT.value="";
     document.getElementById("emp_name").value="";
 	document.getElementById("designation").value="";
     
    document.CadreForm.remark.value="";
   // document.CadreForm.date.disabled=false;  
    document.CadreForm.InstitutionBranch.disabled=false;
    document.CadreForm.InstitutionName.disabled=false;
    document.CadreForm.InstitutionCategory.disabled=false;
    document.CadreForm.LOAN_AMOUNT.disabled=false;
    document.CadreForm.AC_NO.disabled=false;
   // document.CadreForm.COMMENCEMENT_DATE.disabled=false;
   // document.CadreForm.MATURITY_DATE.disabled=false;
    document.CadreForm.SUM_ASSURED.disabled=false;
    document.CadreForm.PREMIUM_AMOUNT.disabled=false;
    document.CadreForm.remark.disabled=false;
    document.CadreForm.DEDUCTION_CODE.disabled=false;
    document.CadreForm.cmbsgroup.disabled=false;
   document.CadreForm.emp_id.disabled=false;
   document.CadreForm.CmdAdd.disabled=false;
   document.CadreForm.CmdUpdate.disabled=true;
   document.CadreForm.CmdDelete.disabled=true;
   document.CadreForm.CmdValidate.disabled=true;
   document.CadreForm.em_ids.style.display='inline';
	  document.CadreForm.cutDate.style.display='inline';
	  document.CadreForm.COMMENCEMENT_img.style.display='inline';
	
 }


 function Load_InsName(){
	 document.getElementById('InstitutionName').length = 1;
	 var Caty=document.CadreForm.InstitutionCategory.value;
	 if(Caty!=0){
	  url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=Load_InsName&Name=" + Caty;
      var req=getTransport();
      req.open("GET",url,true);   
      req.onreadystatechange=function()
      {
    	  if(req.readyState==4)
    	     { 
    	         if(req.status==200)
    	         {
         var response=req.responseXML.getElementsByTagName("response")[0];
         var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
      	if(res=="sucess")
      	{
      		    var len = response.getElementsByTagName("INSTN_ID").length;
      			document.getElementById('InstitutionName').length = 1;
      			for ( var i =0; i <len; i++) {
      				var INSTN_ID = response.getElementsByTagName("INSTN_ID")[i].firstChild.nodeValue;
      				var INSTN_NAME = response.getElementsByTagName("INSTN_NAME")[i].firstChild.nodeValue;
		    		 var opt = document.createElement("option");
	    			 opt.setAttribute('value',INSTN_ID);
	    			 opt.innerHTML =INSTN_NAME;
	    			 document.forms["CadreForm"].elements["InstitutionName"].appendChild(opt);
		    	  }
    	         }
    	     }
    	     }
      };   
      req.send(null);
	 }
 }
 
 function Load_InsBranch(){
	 document.getElementById('InstitutionBranch').length = 1;
	 var Caty=document.CadreForm.InstitutionName.value;
	 if(Caty!=0)
	 {
	  url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=Load_InsBranch&Branch=" + Caty;
      var req=getTransport();
      req.open("GET",url,true);   
      req.onreadystatechange=function()
      {
    	  if(req.readyState==4)
    	     { 
    	         if(req.status==200)
    	         {  
         var response=req.responseXML.getElementsByTagName("response")[0];
         var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
      	if(res=="sucess")
      	{
      		    var len = response.getElementsByTagName("INSTN_BRANCH_ID").length;
      			document.getElementById('InstitutionBranch').length = 1;
      			for ( var i =0; i <len; i++) {
      				var INSTN_BRANCH_ID = response.getElementsByTagName("INSTN_BRANCH_ID")[i].firstChild.nodeValue;
      				var INSTN_BRANCH_NAME = response.getElementsByTagName("INSTN_BRANCH_NAME")[i].firstChild.nodeValue;
		    		 var opt = document.createElement("option");
	    			 opt.setAttribute('value',INSTN_BRANCH_ID);
	    			 opt.innerHTML =INSTN_BRANCH_NAME;
	    			 document.forms["CadreForm"].elements["InstitutionBranch"].appendChild(opt);
		    	  }
    	         }
    	     }
    	     }
      };   
      req.send(null);
	 }
 }
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	 if((document.CadreForm.emp_id.value==""))
     { 
          alert("Please Enter Employee ID");
          document.CadreForm.emp_id.focus();
          return false;
     }
	 else if((document.CadreForm.date.value==""))
     { 
          alert("Please Enter Cutoff Date");
          document.CadreForm.date.focus();
          return false;
     }
	 else if((document.CadreForm.DEDUCTION_CODE.value==0))
           { 
                alert("Please Select Non Standard Deduction");
                document.CadreForm.DEDUCTION_CODE.focus();
                return false;
           }
          else if(document.CadreForm.InstitutionCategory.value==0 )
           { 
                alert("Please Select Institution Category");
                document.CadreForm.InstitutionCategory.focus();
                return false;
           }
          else if(document.CadreForm.InstitutionName.value==0 )
          { 
               alert("Please Select Institution Name");
               document.CadreForm.InstitutionName.focus();
               return false;
          }
          else if(document.CadreForm.InstitutionBranch.value==0 )
          { 
               alert("Please Select Institution Branch");
               document.CadreForm.InstitutionBranch.focus();
               return false;
          }
           else if(document.CadreForm.LOAN_AMOUNT.value=="" )
          { 
               alert("Please Enter Loan Amount");
               document.CadreForm.LOAN_AMOUNT.focus();
               return false;
          }
           else if(document.CadreForm.AC_NO.value=="" )
           { 
                alert("Please Enter Reference Document No.");
                document.CadreForm.AC_NO.focus();
                return false;
           }
           else if(document.CadreForm.COMMENCEMENT_DATE.value=="" )
           { 
                alert("Please Enter Reference Document Date");
                document.CadreForm.COMMENCEMENT_DATE.focus();
                return false;
           }
           else if(document.CadreForm.SUM_ASSURED.value=="" )
           { 
                alert("Please Enter Last Recovered Amount");
                document.CadreForm.SUM_ASSURED.focus();
                return false;
           }
           else if(document.CadreForm.PREMIUM_AMOUNT.value=="" )
           { 
                alert("Please Enter Last Recovered Year");
                document.CadreForm.PREMIUM_AMOUNT.focus();
                return false;
           }
           else if(parseInt(document.CadreForm.PREMIUM_AMOUNT.value)<1900 )
           { 
                alert("Please Enter Valid Year");
                document.CadreForm.PREMIUM_AMOUNT.focus();
                return false;
           }
           else if( document.CadreForm.cmbsgroup.value==0)
           {
                alert("Please Select Last Recovered Months");
                document.CadreForm.cmbsgroup.focus();
                return false;
           }
           return true;
     } 
 function setClass(){
	 document.CadreForm.txtClassCode.value=0;
 }

 function callServer(command,param)
 {
       var txtOffId=document.CadreForm.txtOffId.value;
       var emp_id=document.CadreForm.emp_id.value;
       var date=document.CadreForm.date.value;  
       var DEDUCTION_CODE=document.CadreForm.DEDUCTION_CODE.value;
       var InstitutionBranch=document.CadreForm.InstitutionBranch.value;
       var LOAN_AMOUNT=document.CadreForm.LOAN_AMOUNT.value;
       var AC_NO=document.CadreForm.AC_NO.value;
       var COMMENCEMENT_DATE=document.CadreForm.COMMENCEMENT_DATE.value;
       var SUM_ASSURED=document.CadreForm.SUM_ASSURED.value;
       var PREMIUM_AMOUNT=document.CadreForm.PREMIUM_AMOUNT.value;
       var APPLICABLE_MONTHS=document.CadreForm.cmbsgroup.value;
       var remark=document.CadreForm.remark.value;
        var url="";
       if(command=="Add")
       {
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=Add&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&date="+date
                    +"&DEDUCTION_CODE="+DEDUCTION_CODE+"&InstitutionBranch="+InstitutionBranch+"&LOAN_AMOUNT="+LOAN_AMOUNT+"&AC_NO="+AC_NO+"&COMMENCEMENT_DATE="+COMMENCEMENT_DATE+"&SUM_ASSURED="+SUM_ASSURED+"&PREMIUM_AMOUNT="+PREMIUM_AMOUNT+"&APPLICABLE_MONTHS="+APPLICABLE_MONTHS+"&remark="+remark;
                    var req=getTransport();
                    req.open("GET",url,true);   
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }
        }
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	 url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=update&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&date="+date
                    	 +"&DEDUCTION_CODE="+DEDUCTION_CODE+"&InstitutionBranch="+InstitutionBranch+"&LOAN_AMOUNT="+LOAN_AMOUNT+"&AC_NO="+AC_NO+"&COMMENCEMENT_DATE="+COMMENCEMENT_DATE+"&SUM_ASSURED="+SUM_ASSURED+"&PREMIUM_AMOUNT="+PREMIUM_AMOUNT+"&APPLICABLE_MONTHS="+APPLICABLE_MONTHS+"&remark="+remark;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }
        }
        else if(command=="Delete")
        {  
        	 url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=delete&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&date="+date
                    +"&DEDUCTION_CODE="+DEDUCTION_CODE;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	 url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=validate&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&date="+date
                    	 +"&DEDUCTION_CODE="+DEDUCTION_CODE+"&InstitutionBranch="+InstitutionBranch+"&LOAN_AMOUNT="+LOAN_AMOUNT+"&AC_NO="+AC_NO+"&COMMENCEMENT_DATE="+COMMENCEMENT_DATE+"&SUM_ASSURED="+SUM_ASSURED+"&PREMIUM_AMOUNT="+PREMIUM_AMOUNT+"&APPLICABLE_MONTHS="+APPLICABLE_MONTHS+"&remark="+remark;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }
        }
        else if(command=="Check")
        {
                    var flag=document.CadreForm.emp_id.value;
                    if(flag!="")
                    {
                    	if(document.CadreForm.DEDUCTION_CODE.value!='0'){
                    	 url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=check&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&date="+date
                    +"&DEDUCTION_CODE="+DEDUCTION_CODE;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function()
                    	 {
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    	}
                    	else{
                    		alert("Please Select Non Standard Deduction");
                            document.CadreForm.DEDUCTION_CODE.focus();
                    	}
                    }
                    else { 
                    	 alert("Please Enter Employee ID");
                         document.CadreForm.emp_id.focus();
                    }
        }
       
        else if(command=="Print")
        {        
        	  var output=document.CadreForm.output.value;  
              url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=report&output="+output;
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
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
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			alert("Records Added Successfully");
 			clearAll();
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			alert("Data already added for the particular Pay Element ID & Category Type");
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Records Updated Successfully");
 			clearAll();
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Records Validated Successfully");
 			clearAll();
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Employee ID Already Exist");
 			  document.CadreForm.emp_id.disabled=true;
    	      document.CadreForm.DEDUCTION_CODE.disabled=true;
 			 var Instn_Category_Code=response.getElementsByTagName("Instn_Category_Code")[0].firstChild.nodeValue; 
 			 document.CadreForm.InstitutionCategory.value=Instn_Category_Code;
 			document.getElementById('InstitutionName').length = 1;
 			document.getElementById('InstitutionBranch').length = 1;
 	  	    var Caty=document.CadreForm.InstitutionCategory.value;
 	  		 if(Caty!=0){
 	  		  url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=Load_InsName&Name=" + Caty;
 	  	      var req=getTransport();
 	  	      req.open("GET",url,true);   
 	  	      req.onreadystatechange=function()
 	  	      {
 	  	    	  if(req.readyState==4)
 	  	    	     { 
 	  	    	         if(req.status==200)
 	  	    	         {
 	  	         var response1=req.responseXML.getElementsByTagName("response")[0];
 	  	         var res=response1.getElementsByTagName("status")[0].firstChild.nodeValue;
 	  	      	if(res=="sucess")
 	  	      	{
 	  	      		    var len = response1.getElementsByTagName("INSTN_ID").length;
 	  	      			document.getElementById('InstitutionName').length = 1;
 	  	      			for ( var i =0; i <len; i++) {
 	  	      				var INSTN_ID = response1.getElementsByTagName("INSTN_ID")[i].firstChild.nodeValue;
 	  	      				var INSTN_NAME = response1.getElementsByTagName("INSTN_NAME")[i].firstChild.nodeValue;
 	  			    		 var opt = document.createElement("option");
 	  		    			 opt.setAttribute('value',INSTN_ID);
 	  		    			 opt.innerHTML =INSTN_NAME;
 	  		    			 document.forms["CadreForm"].elements["InstitutionName"].appendChild(opt);
 	  			    	  }
 	  	      		document.CadreForm.InstitutionName.value=Instn_Id;
 	   		  url="../../../../HRM_Pay_Emp_NonStd_CutOff_Mst?command=Load_InsBranch&Branch=" + Instn_Id;
 	   	      var req2=getTransport();
 	   	      req2.open("GET",url,true);   
 	   	      req2.onreadystatechange=function()
 	   	      {
 	   	    	  if(req2.readyState==4)
 	   	    	     { 
 	   	    	         if(req2.status==200)
 	   	    	         { 
 	   	         var response2=req2.responseXML.getElementsByTagName("response")[0];
 	   	         var res2=response2.getElementsByTagName("status")[0].firstChild.nodeValue;
 	   	      	if(res2=="sucess")
 	   	      	{ 
 	   	      		    var len32 = response2.getElementsByTagName("INSTN_BRANCH_ID").length;
 	   	      			document.getElementById('InstitutionBranch').length = 1;
 	   	      			var j=0;
 	   	      			for(j=0; j<len32; j++) {
 	   	      				var INSTN_BRANCH_ID = response2.getElementsByTagName("INSTN_BRANCH_ID")[j].firstChild.nodeValue;
 	   	      				var INSTN_BRANCH_NAME = response2.getElementsByTagName("INSTN_BRANCH_NAME")[j].firstChild.nodeValue;
 	   			    		 var opt2 = document.createElement("option");
 	   		    			 opt2.setAttribute('value',INSTN_BRANCH_ID);
 	   		    			 opt2.innerHTML =INSTN_BRANCH_NAME;
 	   		    			 document.forms["CadreForm"].elements["InstitutionBranch"].appendChild(opt2);
 	   			    	  }
 	   	      			document.CadreForm.InstitutionBranch.value=InstitutionBranch;
 	   	    	         }
 	   	    	     }
 	   	    	     }
 	   	      };   
 	   	      req2.send(null);

 	  	    	         }
 	  	    	     }
 	  	    	     }
 	  	      };   
 	  	      req.send(null);
 	  		 } 
 		   var date=response.getElementsByTagName("CUTOFF_DATE")[0].firstChild.nodeValue;  
 	       var DEDUCTION_CODE=response.getElementsByTagName("DEDUCTION_CODE")[0].firstChild.nodeValue; 
 	       var InstitutionBranch=response.getElementsByTagName("INSTITUTION_BRANCH_ID")[0].firstChild.nodeValue;  
 	       var LOAN_AMOUNT=response.getElementsByTagName("LOAN_AMOUNT")[0].firstChild.nodeValue;  
 	       var AC_NO=response.getElementsByTagName("AC_NO")[0].firstChild.nodeValue;  
 	       var COMMENCEMENT_DATE=response.getElementsByTagName("COMMENCEMENT_DATE")[0].firstChild.nodeValue;  
 	       
 	       var SUM_ASSURED=response.getElementsByTagName("SUM_ASSURED")[0].firstChild.nodeValue;  
 	       var PREMIUM_AMOUNT=response.getElementsByTagName("PREMIUM_AMOUNT")[0].firstChild.nodeValue;  
 	  
	       var APPLICABLE_MONTHS=response.getElementsByTagName("APPLICABLE_MONTHS")[0].firstChild.nodeValue;  
	       var REMARKS=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;  
	       var Instn_Id=response.getElementsByTagName("Instn_Id")[0].firstChild.nodeValue;  
	      if(REMARKS=='null')
	    	  REMARKS="";
	       document.CadreForm.date.value=date;  
 	       document.CadreForm.DEDUCTION_CODE.value=DEDUCTION_CODE;
           document.CadreForm.LOAN_AMOUNT.value=LOAN_AMOUNT;
 	       document.CadreForm.AC_NO.value=AC_NO;
 	       document.CadreForm.InstitutionName.value=Instn_Id;
 	     
 	       document.CadreForm.COMMENCEMENT_DATE.value=COMMENCEMENT_DATE;
 	       document.CadreForm.SUM_ASSURED.value=SUM_ASSURED;
 	       document.CadreForm.PREMIUM_AMOUNT.value=PREMIUM_AMOUNT;
	       document.CadreForm.SUM_ASSURED.value=SUM_ASSURED;
	       document.CadreForm.PREMIUM_AMOUNT.value=PREMIUM_AMOUNT;
	       document.CadreForm.cmbsgroup.value=APPLICABLE_MONTHS;
	       document.CadreForm.InstitutionBranch.value=InstitutionBranch;
	       document.CadreForm.remark.value=REMARKS;
           document.CadreForm.CmdAdd.disabled=true;
	    	  var processId=response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[0].firstChild.nodeValue; 
	    	  if(processId!='FR'){

	    		  document.CadreForm.em_ids.style.display='none';
	    		  document.CadreForm.cutDate.style.display='inline';
	    		  document.CadreForm.COMMENCEMENT_img.style.display='inline';
	    		  
	    	      document.CadreForm.InstitutionBranch.disabled=false;
	    	      document.CadreForm.InstitutionName.disabled=false;
	    	      document.CadreForm.InstitutionCategory.disabled=false;
	    	      document.CadreForm.LOAN_AMOUNT.disabled=false;
	    	      document.CadreForm.AC_NO.disabled=false;
	    	      document.CadreForm.SUM_ASSURED.disabled=false;
	    	      document.CadreForm.PREMIUM_AMOUNT.disabled=false;
	    	      document.CadreForm.remark.disabled=false;
	    	      document.CadreForm.cmbsgroup.disabled=false;
	    	   document.CadreForm.CmdUpdate.disabled=false;
	    	   document.CadreForm.CmdDelete.disabled=false;
	    	   document.CadreForm.CmdValidate.disabled=false;
	    	  }
	    	  else{
	    		  
	    		  document.CadreForm.emp_id.disabled=true;
	    		  document.CadreForm.em_ids.style.display='none';
	    		  document.CadreForm.cutDate.style.display='none';
	    		  document.CadreForm.COMMENCEMENT_img.style.display='none';
	    		 
	    	      document.CadreForm.DEDUCTION_CODE.disabled=true;
	    	      document.CadreForm.InstitutionBranch.disabled=true;
	    	      document.CadreForm.InstitutionName.disabled=true;
	    	      document.CadreForm.InstitutionCategory.disabled=true;
	    	      document.CadreForm.LOAN_AMOUNT.disabled=true;
	    	      document.CadreForm.AC_NO.disabled=true;
	    	      document.CadreForm.SUM_ASSURED.disabled=true;
	    	      document.CadreForm.PREMIUM_AMOUNT.disabled=true;
	    	      document.CadreForm.remark.disabled=true;
	    	      document.CadreForm.cmbsgroup.disabled=true;
	    		  document.CadreForm.CmdUpdate.disabled=true;
            	  document.CadreForm.CmdDelete.disabled=true;
		    	  document.CadreForm.CmdValidate.disabled=true;
	    	  }
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Records Deleted Successfully");
 		clearAll();
 		
 		}
 	}
 	else
 	{
 		alert("Process failure");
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
                 return false; 
         }
 }

	  
	  
	  