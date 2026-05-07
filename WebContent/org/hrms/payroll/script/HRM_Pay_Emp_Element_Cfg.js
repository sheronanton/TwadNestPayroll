//alert("test");
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var winemp=null;
var my_window;
var accno="";
var pan_no="";
var bank_id="";
var branch_id="";
var district="";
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

function getdistrict()
{
	
	//	alert('30');
	
	var id=document.getElementById("bankName").value;
	
	if(id.length==0)
	{
		alert("Select Bank");
		return false;
	}
	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=district&bankName="+id ;
     
 	 // alert(url);
      
       var req=getTransport();
       req.open("GET",url,true);        
       req.onreadystatechange=function()
       {
    	   //alert('lop');
    	   
    		//   alert('lop');
    	   if(req.readyState==4)
    	   {
    	       if(req.status==200)
    	       {    
    	         
    		   var type=document.getElementById("district");   
    		   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
               //alert(baseResponse);
              // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    			var len=0;
    			try{
    			len=baseResponse.getElementsByTagName("record").length;
    			//alert("gg"+len);
    			}
    			catch (e) {
    				//alert("gg");
    				var append="<option value='0'>--Select--</option>";
    				  type.innerHTML=append;
					// TODO: handle exception
				}
    			var append="<option value='0'>--Select--</option>";
    	         //var   
    			for(var k=0;k<len;k++)
    	        {
    				
    				var id = baseResponse.getElementsByTagName("branchId")[k].firstChild.nodeValue;
    				var name = baseResponse.getElementsByTagName("BANK_BRANCH_NAME")[k].firstChild.nodeValue;
    				
    				if(id==branchName)
    				{
    					append+="<option value='"+id+"' selected>"+name+"</option>";
    				}
    				else
    				{
    					append+="<option value='"+id+"'>"+name+"</option>";
    				}
    				
    				//alert(name);
    	        }
    			 document.getElementById("district").value=name;
    			//alert(append);
    			//alert(append);
    		   type.innerHTML=append;
    			//type.innerText=append;
    		 //  alert(brachName);
    		  // alert("ds");
    		  // alert(branchName);
    		  // document.CadreForm.branchName.Value=branchName;
    		 //  alert("ds");
    		   if(district!="")
    		   {
    		   document.getElementById("district").value=district;
    		   getSlab_Master();
    		   }
    	       }
    	       }	   
           
       }
      
                       req.send(null);
            //  alert(brachName);
                      
	}

function getSlab_Master()
{
	
	//alert('117');
	
	var id=document.getElementById("bankName").value;
	var district=document.getElementById("district").value;
	
	if(id.length==0)
	{
		alert("Select Bank");
		return false;
	}
	if(district.length==0)
	{
		alert("Select District");
		return false;
	}
	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=branchName&bankName="+id ;
	 //alert(url)
     
 	 // alert(url);
      
       var req=getTransport();
       req.open("GET",url,true);        
       req.onreadystatechange=function()
       {
    	   //alert('lop');
    	   
    		//   alert('lop');
    	   if(req.readyState==4)
    	   {
    	       if(req.status==200)
    	       {    
    	         
    		   var type=document.getElementById("branchName");   
    		   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
               //alert(baseResponse);
              // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    			var len=0;
    			try{
    			len=baseResponse.getElementsByTagName("record").length;
    		//	alert("gg"+len);
    			}
    			catch (e) {
    				//alert("gg");
    				var append="<option value='0'>--Select--</option>";
    				  type.innerHTML=append;
					// TODO: handle exception
				}
    			var append="<option value='0'>--Select--</option>";
    	         //var   
    			for(var k=0;k<len;k++)
    	        {
    				//alert('hi before');
    				var id = baseResponse.getElementsByTagName("branchId")[k].firstChild.nodeValue;
    				var name = baseResponse.getElementsByTagName("BANK_BRANCH_NAME")[k].firstChild.nodeValue;
    				
    				if(id==branchName)
    				{
    					append+="<option value='"+id+"' selected>"+name+"</option>";
    				}
    				else
    				{
    					append+="<option value='"+id+"'>"+name+"</option>";
    				}
    				 
    				
    				 
    	        }
    			 document.getElementById("branchName").value=name;
    			//alert(append);
    			//alert(append);
    		   type.innerHTML=append;
    			//type.innerText=append;
    		 //  alert(brachName);
    		  // alert("ds");
    		  // alert(branchName);
    		  // document.CadreForm.branchName.Value=branchName;
    		 //  alert("ds");
    		   
    		   document.getElementById("branchName").value=branch_id;
    	       }
    	       }	   
           
       }
      
                       req.send(null);
            //  alert(brachName);
                      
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
	// callServer('edit','null');
	viewDetails();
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
               var flag1=responsee.getElementsByTagName("flag1")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                	alert("Employee ID Not Found");
                    document.getElementById("emp_id").value="";
                	document.getElementById("emp_name").value="";
                	document.getElementById("designation").value="";
                	document.getElementById("Pay_Band").value="";
                	document.getElementById("Grade_Pay").value="";
                }
                else if(flag=="Success")
                {
                    //alert("success");
                    if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    document.getElementById("designation").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                   callServer('Check','null');
                    }
                    else if(flag1=="true")
                    {

                        document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                        document.getElementById("designation").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                       callServer('Check','null');
                    }
                    else
                    	{
                        alert("Employee ID not belongs to this Office.");
                        document.getElementById("emp_id").value="";
                    	document.getElementById("emp_name").value="";
                    	document.getElementById("designation").value="";
                    	document.getElementById("Pay_Band").value="";
                    	document.getElementById("Grade_Pay").value="";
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

function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;

	var len = response.getElementsByTagName("Employee_Id").length;
	 var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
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
function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("Employee_Id").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) {
		var Employee_Id=response.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
 		var Salary_Type_Desc=response.getElementsByTagName("Salary_Type_Desc")[i].firstChild.nodeValue;
 		var PAY_BILL_GROUP_DESC=response.getElementsByTagName("PAY_BILL_GROUP_DESC")[i].firstChild.nodeValue;
 		var Vehicle_Acct_Applicable=response.getElementsByTagName("Vehicle_Acct_Applicable")[i].firstChild.nodeValue;
 		var Scheme_Acct_Applicable=response.getElementsByTagName("Scheme_Acct_Applicable")[i].firstChild.nodeValue;
 		var Effective_Date_From=response.getElementsByTagName("Effective_Date_From")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");
		if (view == "FR") {
			var tid = document.createTextNode("Validated");
			td.appendChild(tid);
			tr.appendChild(td);
		} else {
			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="emp_id="+Employee_Id;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		
		var td14 = document.createElement("TD");
		var grad111 = document.createTextNode(Employee_Id);
		td14.appendChild(grad111);
		tr.appendChild(td14);
		
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(Salary_Type_Desc);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(PAY_BILL_GROUP_DESC);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(Vehicle_Acct_Applicable);
		td3.appendChild(grad);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var grad1 = document.createTextNode(Scheme_Acct_Applicable);
		td4.appendChild(grad1);
		tr.appendChild(td4);
		
		var td5 = document.createElement("TD");
		var grad15 = document.createTextNode(Effective_Date_From);
		td5.appendChild(grad15);
		tr.appendChild(td5);
		/*
		 * 
		 * var sch_id=document.createElement("input");
                      sch_id.type="text";
                      sch_id.name="adjyear";
                      sch_id.value=adjyear;
		 */
		//var td4 = document.createElement("TD");
		
	
		tlist.appendChild(tr);

		seq++;
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=7>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=7>There is No Data to Display</td></tr>";
	}
	 document.CadreForm.CmdAdd.disabled=false;
	   document.CadreForm.CmdUpdate.disabled=true;
	   document.CadreForm.CmdDelete.disabled=true;
	   document.CadreForm.CmdValidate.disabled=true;
}
 function clearAll()
 {
   document.CadreForm.emp_id.value="";
   document.CadreForm.SALARY_TYPE_CODE.value=0;
   document.CadreForm.PAY_BILL_GROUP_ID.value=0;
   document.CadreForm.date.value="";
   document.CadreForm.emp_name.value="";
   document.CadreForm.designation.value="";
   document.CadreForm.Pay_Band.value="";
   document.CadreForm.Grade_Pay.value="";
   document.getElementById("bankName").options[0].selected='selected';
   document.getElementById("branchName").options[0].selected='selected';
//   document.getElementById("empId").value="";
   document.getElementById("accountNo").value="";
   document.getElementById("dateofreq").value="";
   document.getElementById("panNo").value="";
   //document.CadreForm.fin_year.disabled=false;
   document.CadreForm.emp_id.disabled=false;
//   document.getElementById("designame").value="";
	//document.getElementById("off_name").value="";
   document.CadreForm.CmdAdd.disabled=false;
   document.CadreForm.CmdUpdate.disabled=true;
   document.CadreForm.CmdDelete.disabled=true;
   document.CadreForm.CmdValidate.disabled=true; 
   document.CadreForm.em_ids.style.display='inline';
   document.CadreForm.cutDate.style.display='inline';
	  document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].disabled=false;
		 document.CadreForm.VEHICLE_ACCT_APPLICABLE[1].disabled=false;
		document.CadreForm.SCHEME_ACCT_APPLICABLE[0].disabled=false;
		document.CadreForm.SCHEME_ACCT_APPLICABLE[1].disabled=false;
		document.CadreForm.SALARY_TYPE_CODE.disabled=false;
		document.CadreForm.PAY_BILL_GROUP_ID.disabled=false;
 }
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {		 
	 var bankName=document.getElementById("bankName").value;
     
     var branchName=document.getElementById("branchName").value;
     var accType="";
     for(i=0;i<document.CadreForm.accType.length;i++)
     {
   	  if(document.CadreForm.accType[i].checked)
   	  {
   		  accType=document.CadreForm.accType[i].value;
   	  }
     }
     var accountNo=document.getElementById("accountNo").value;
  
   var dateofreq=document.getElementById("dateofreq").value;
   var panNo=document.getElementById("panNo").value;
           if((document.CadreForm.emp_id.value==""))
           { 
                alert("Please Enter Employee ID");
                document.CadreForm.emp_id.focus();
                return false;
           }
      /*    else if(document.CadreForm.SALARY_TYPE_CODE.value==0)
           { 
                alert("Please Select Salary Type");
                document.CadreForm.SALARY_TYPE_CODE.focus();
                return false;
           }
           else if(document.CadreForm.PAY_BILL_GROUP_ID.value==0 )
          { 
               alert("Please Select Pay Bill Group");
               document.CadreForm.PAY_BILL_GROUP_ID.focus();
               return false;
          }*/
         /* else if(document.CadreForm.date.value=="" )
          { 
               alert("Please Select Date Effective From");
               document.CadreForm.date.focus();
               return false;
          }*/
          else if(bankName==0)
		  {
  		  	alert("Select Bank Name");
  		  return false;
  		  }
    	  else if(branchName==0)
    		  {
    		  alert("Select the branchName");
    		  return false;
    		  }
    	  else if(accountNo.trim().length==0)
		  {
  		  	alert("Enter the AccountNo");
  		  return false;
  		  }
    	  else if(panNo.trim().length==0)
		  {
  		  	alert("Enter the PAN NUMBER");
  		  return false;
  		  }
    	  else if(dateofreq.trim().length==0)
		  {
  		  	alert("Enter the Bank Effective date");
  		  return false;
  		  }
        return true;
     } 
 function amountCheck(){
	
 }
 function nullCheck1()
 {	 
	 if((document.CadreForm.emp_id.value==""))
     { 
          alert("Please Enter Employee ID");
          document.CadreForm.emp_id.focus();
          return false;
     }
    /*else if(document.CadreForm.SALARY_TYPE_CODE.value==0)
     { 
          alert("Please Select Salary Type");
          document.CadreForm.SALARY_TYPE_CODE.focus();
          return false;
     }
     else if(document.CadreForm.PAY_BILL_GROUP_ID.value==0 )
    { 
         alert("Please Select Pay Bill Group");
         document.CadreForm.PAY_BILL_GROUP_ID.focus();
         return false;
    }*/
   /* else if(document.CadreForm.date.value=="" )
    { 
         alert("Please Select Date Effective From");
         document.CadreForm.date.focus();
         return false;
    }*/
       
           return true;
     } 
 function callServer(command,param)
 {
	  
	 var txtOffId=document.CadreForm.txtOffId.value;
	 var emp_id=document.CadreForm.emp_id.value;
       var SALARY_TYPE_CODE=document.CadreForm.SALARY_TYPE_CODE.value;
        var PAY_BILL_GROUP_ID=document.CadreForm.PAY_BILL_GROUP_ID.value;
       var VEHICLE_ACCT_APPLICABLE;
       if(document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].checked==true)
    	   VEHICLE_ACCT_APPLICABLE=document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].value;
       else
    	   VEHICLE_ACCT_APPLICABLE=document.CadreForm.VEHICLE_ACCT_APPLICABLE[1].value;
       var SCHEME_ACCT_APPLICABLE;
       if(document.CadreForm.SCHEME_ACCT_APPLICABLE[0].checked==true)
    	   SCHEME_ACCT_APPLICABLE=document.CadreForm.SCHEME_ACCT_APPLICABLE[0].value;
       else
    	   SCHEME_ACCT_APPLICABLE=document.CadreForm.SCHEME_ACCT_APPLICABLE[1].value;
       var date=document.CadreForm.date.value;    
       var bankName=document.getElementById("bankName").value;
       
       var branchName=document.getElementById("branchName").value;
       var accType="";
       for(i=0;i<document.CadreForm.accType.length;i++)
       {
     	  if(document.CadreForm.accType[i].checked)
     	  {
     		  accType=document.CadreForm.accType[i].value;
     	  }
       }
       var accountNo=document.getElementById("accountNo").value;
    
     var dateofreq=document.getElementById("dateofreq").value;
     var panNo=document.getElementById("panNo").value;
     //alert(panNo);
        var url="";
       // alert(command);
       if(command=="Add")
    	          {
    	   var flag=nullCheck1();
                    if(flag==true)
                    {
                    url="../../../../HRM_Pay_Emp_Element_Cfg?command=Add&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&SALARY_TYPE_CODE="+SALARY_TYPE_CODE+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&VEHICLE_ACCT_APPLICABLE="+VEHICLE_ACCT_APPLICABLE+"&SCHEME_ACCT_APPLICABLE="+SCHEME_ACCT_APPLICABLE+"&date="+date;
                    url=url+"&bankName="+bankName+"&branchName="+branchName;
               	   url=url+"&accType="+accType+"&accountNo="+accountNo+"&dateofreq="+dateofreq+"&panNo="+panNo;
                    var req=getTransport();
                   // alert(url);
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
                    	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=update&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&SALARY_TYPE_CODE="+SALARY_TYPE_CODE+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&VEHICLE_ACCT_APPLICABLE="+VEHICLE_ACCT_APPLICABLE+"&SCHEME_ACCT_APPLICABLE="+SCHEME_ACCT_APPLICABLE+"&date="+date;
                    	 url=url+"&bankName="+bankName+"&branchName="+branchName;
                  	   url=url+"&accType="+accType+"&accountNo="+accountNo+"&dateofreq="+dateofreq+"&panNo="+panNo;
                  	  // alert(url);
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
        	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=delete&txtOffId=" + txtOffId+"&emp_id=" + emp_id;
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
                    	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=validate&txtOffId=" + txtOffId+"&emp_id=" + emp_id+"&SALARY_TYPE_CODE="+SALARY_TYPE_CODE+"&PAY_BILL_GROUP_ID="+PAY_BILL_GROUP_ID+"&VEHICLE_ACCT_APPLICABLE="+VEHICLE_ACCT_APPLICABLE+"&SCHEME_ACCT_APPLICABLE="+SCHEME_ACCT_APPLICABLE+"&date="+date;
                    	 url=url+"&bankName="+bankName+"&branchName="+branchName;
                    	   url=url+"&accType="+accType+"&accountNo="+accountNo+"&dateofreq="+dateofreq+"&panNo="+panNo;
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
                    	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=Check&txtOffId=" + txtOffId+"&emp_id=" + emp_id;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                  
        }
        else if(command=="Get")
        {            
                          url="../../../../HRM_Pay_Emp_Element_Cfg?command=Get&txtOffId=" + txtOffId;
                          seq=0;
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }
        else if(command=="Print")
        {        
        	  var output=document.CadreForm.output.value;  
                          url="../../../../HRM_Pay_Emp_Element_Cfg?command=report&output="+output;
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
 	//alert(res);
 	if(res=="success")
 	{
 		//alert(response.getElementsByTagName("value")[0].firstChild.nodeValue);
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			alert("Records Added Successfully");
 			clearAll();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			alert("Data already added for the particular Class Code");
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Records Updated Successfully");
 			clearAll();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Records Validated Successfully");
 			clearAll();
 		//	callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			
 			var jid=document.CadreForm.emp_id.value;
 			 url="../../../../HRM_Pay_Emp_Element_Cfg?command=edit&emp_id="+jid;
 			// alert(url);
 		     var req=getTransport();
 		      req.open("GET",url,true);        
 		      req.onreadystatechange=function()
 		      {
 		         editview(req);
 		      };   
 		      req.send(null);
 			//alert("Employee ID Already Exist");
 			
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notexisting")
 		{
 			//alert("Hello");
 			var Gradepay=response.getElementsByTagName("Gradepay")[0].firstChild.nodeValue;
	 		var Pay_Band_Id=response.getElementsByTagName("Pay_Band_Id")[0].firstChild.nodeValue;
	 		if(Pay_Band_Id=='null')
	 			Pay_Band_Id="";
	 		if(Gradepay=='null')
	 			Gradepay="";
	 		document.CadreForm.Grade_Pay.value=Gradepay;
	 		document.CadreForm.Pay_Band.value=Pay_Band_Id;
	 		
	 	//	bank_id=response.getElementsByTagName("BANK_ID")[0].firstChild.nodeValue;
	 		
	 		if(response.getElementsByTagName("BANK_ID")[0] == undefined){
				 bank_id = ""
			 }else{
				 bank_id=response.getElementsByTagName("BANK_ID")[0].firstChild.nodeValue;
			 }
			 
			 	if(response.getElementsByTagName("BANK_BRANCH_ID")[0] == undefined){
				 branch_id = ""
			 }else{
				 branch_id=response.getElementsByTagName("BANK_BRANCH_ID")[0].firstChild.nodeValue;
			 }
	 		
	 		
	 		//branch_id=response.getElementsByTagName("BANK_BRANCH_ID")[0].firstChild.nodeValue;
	 		//EMP_BANK_ACCOUNT_NO=response.getElementsByTagName("EMP_BANK_ACCOUNT_NO")[0].firstChild.nodeValue;
	 			if(response.getElementsByTagName("EMP_BANK_ACCOUNT_NO")[0] == undefined){
				 EMP_BANK_ACCOUNT_NO = ""
			 }else{
				 EMP_BANK_ACCOUNT_NO=response.getElementsByTagName("EMP_BANK_ACCOUNT_NO")[0].firstChild.nodeValue;
			 }
	 		
	 		
	 		
	 		
	 		//accType=response.getElementsByTagName("ACCOUNT_TYPE")[0].firstChild.nodeValue;
	 			if(response.getElementsByTagName("ACCOUNT_TYPE")[0] == undefined){
				 accType = ""
			 }else{
				 accType=response.getElementsByTagName("ACCOUNT_TYPE")[0].firstChild.nodeValue;
			 }
	 		
	 		
	 	//	PAN_NO=response.getElementsByTagName("PAN_NO")[0].firstChild.nodeValue;
	 			if(response.getElementsByTagName("PAN_NO")[0] == undefined){
				 PAN_NO = ""
			 }else{
				 PAN_NO=response.getElementsByTagName("PAN_NO")[0].firstChild.nodeValue;
			 }
	 		
	 		//district=response.getElementsByTagName("DISTRICT_CODE")[0].firstChild.nodeValue;
	 		
	 		if(response.getElementsByTagName("DISTRICT_CODE")[0] == undefined){
				 district = ""
			 }else{
				 district=response.getElementsByTagName("DISTRICT_CODE")[0].firstChild.nodeValue;
			 }
	 		
	 		
	 		//alert(bank_id);
	 		if(bank_id!=0)
	 		{
	 		document.getElementById("bankName").value=bank_id;
	 		document.getElementById("accountNo").value=EMP_BANK_ACCOUNT_NO;
	 		if(accType=='Savings Account')
	 		{
	 			document.CadreForm.accType[0].checked=true;
	 		}
	 		else
	 		{
	 			document.CadreForm.accType[1].checked=true;
	 		}
//	 		document.getElementById("dateofreq").value=dateofreq;
	 		document.getElementById("panNo").value=PAN_NO;
	 		var EFFECTIVE_FROM_DATE=response.getElementsByTagName("EFFECTIVE_FROM_DATE")[0].firstChild.nodeValue;
	 		var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	 		document.getElementById("dateofreq").value=EFFECTIVE_FROM_DATE;
	 		
	 		if(PROCESS_FLOW_ID=="FR")
	 		{
	 			document.getElementById("CmdAdd").disabled=true;
	 			document.getElementById("CmdUpdate").disabled=true;
	 			document.getElementById("CmdDelete").disabled=true;
	 		}
	 		else
	 		{
	 			document.getElementById("CmdAdd").disabled=true;
	 			document.getElementById("CmdUpdate").disabled=false;
	 			document.getElementById("CmdDelete").disabled=false;
	 		}
	 		
	 		getdistrict();
	 		}
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Records Deleted Successfully");
 		clearAll();
 		//callServer('Get','null');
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
         {   response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("emp_id").value;
	 
	 url="../../../../HRM_Pay_Emp_Element_Cfg?command=edit&emp_id="+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      };   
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
 var branchName="";
 function editResponse(response)
 {
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{  
	 		//alert("success");
	 		var Employee_Id=response.getElementsByTagName("Employee_Id")[0].firstChild.nodeValue;
	 		var Salary_Type_Code=response.getElementsByTagName("Salary_Type_Code")[0].firstChild.nodeValue;
	 		var Pay_Bill_Group_Id=response.getElementsByTagName("Pay_Bill_Group_Id")[0].firstChild.nodeValue;
	 		var Vehicle_Acct_Applicable=response.getElementsByTagName("Vehicle_Acct_Applicable")[0].firstChild.nodeValue;
	 		var Scheme_Acct_Applicable=response.getElementsByTagName("Scheme_Acct_Applicable")[0].firstChild.nodeValue;
	 		var Effective_Date_From=response.getElementsByTagName("Effective_Date_From")[0].firstChild.nodeValue;
	 		var Gradepay=response.getElementsByTagName("Gradepay")[0].firstChild.nodeValue;
	 		var Pay_Band_Id=response.getElementsByTagName("Pay_Band_Id")[0].firstChild.nodeValue;
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	 		
	 		var Designation=response.getElementsByTagName("Designation")[0].firstChild.nodeValue;
	 		var Employee_Name=response.getElementsByTagName("Employee_Name")[0].firstChild.nodeValue;
	 		
	 		
	 		//alert(EMP_BANK_ACCOUNT_NO);
//	 		 branchName=response.getElementsByTagName("branchName")[0].firstChild.nodeValue;
//	 		var accountNo=response.getElementsByTagName("accountNo")[0].firstChild.nodeValue;
//	 		var accType=response.getElementsByTagName("accType")[0].firstChild.nodeValue;
//	 		var dateofreq=response.getElementsByTagName("dateofreq")[0].firstChild.nodeValue;
//	 		var panNo=response.getElementsByTagName("PAN_NO")[0].firstChild.nodeValue;
	 		
	 		document.CadreForm.emp_id.value=Employee_Id;
	 		document.CadreForm.emp_name.value=Employee_Name;
	 		document.CadreForm.designation.value=Designation;
	 		if(Pay_Band_Id=='null')
	 			Pay_Band_Id="";
	 		if(Gradepay=='null')
	 			Gradepay="";
	 		document.CadreForm.Grade_Pay.value=Gradepay;
	 		document.CadreForm.Pay_Band.value=Pay_Band_Id;
//	 		document.CadreForm.SALARY_TYPE_CODE.value=Salary_Type_Code;
//	 		document.CadreForm.PAY_BILL_GROUP_ID.value=Pay_Bill_Group_Id;
//	 		if(document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].value==Vehicle_Acct_Applicable){
//	 			document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].checked=true;
//	 		}
//	 		else{
//	 			document.CadreForm.VEHICLE_ACCT_APPLICABLE[1].checked=true;
//	 		}
//	 		if(document.CadreForm.SCHEME_ACCT_APPLICABLE[0].value==Scheme_Acct_Applicable){
//	 			document.CadreForm.SCHEME_ACCT_APPLICABLE[0].checked=true;
//	 		}
//	 		else{
//	 			document.CadreForm.SCHEME_ACCT_APPLICABLE[1].checked=true;
//	 		}
//	 		document.CadreForm.date.value=Effective_Date_From;
	 		//alert(bankName);
	 		//document.getElementById("bankName").value=bankName;
	 		//getSlab_Master(branchName);
	 		//document.getElementById("branchName").value=branchName;
	 		//document.getElementById("empId").value="";
	 		
	 		document.getElementById("accountNo").value=EMP_BANK_ACCOUNT_NO;
	 		if(accType=='Savings Account')
	 		{
	 			document.CadreForm.accType[0].checked=true;
	 		}
	 		else
	 		{
	 			document.CadreForm.accType[1].checked=true;
	 		}
//	 		alert("Hello");
//	 		document.getElementById("dateofreq").value=dateofreq;
	 		document.getElementById("panNo").value=PAN_NO;
	 		document.CadreForm.emp_id.disabled=true;
	 		document.CadreForm.CmdAdd.disabled=true;
	 	   if(ProcessFlow=='FR'){
	 		 alert("Record Already Validated");
	 		  document.CadreForm.CmdValidate.disabled=true;
	 		 document.CadreForm.CmdUpdate.disabled=true;
		 	   document.CadreForm.CmdDelete.disabled=true;
		 	  document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].disabled=true;
		 		 document.CadreForm.VEHICLE_ACCT_APPLICABLE[1].disabled=true;
		 		document.CadreForm.SCHEME_ACCT_APPLICABLE[0].disabled=true;
		 		document.CadreForm.SCHEME_ACCT_APPLICABLE[1].disabled=true;
		 		document.CadreForm.SALARY_TYPE_CODE.disabled=true;
		 		document.CadreForm.PAY_BILL_GROUP_ID.disabled=true;
		 	   document.CadreForm.em_ids.style.display='none';
		 	   document.CadreForm.cutDate.style.display='none';
	 	   }
	 	   else{
	 		  document.CadreForm.CmdValidate.disabled=false;   
	 		 document.CadreForm.CmdUpdate.disabled=false;
		 	   document.CadreForm.CmdDelete.disabled=false;
		 	  document.CadreForm.VEHICLE_ACCT_APPLICABLE[0].disabled=false;
		 		 document.CadreForm.VEHICLE_ACCT_APPLICABLE[1].disabled=false;
		 		document.CadreForm.SCHEME_ACCT_APPLICABLE[0].disabled=false;
		 		document.CadreForm.SCHEME_ACCT_APPLICABLE[1].disabled=false;
		 		document.CadreForm.SALARY_TYPE_CODE.disabled=false;
		 		document.CadreForm.PAY_BILL_GROUP_ID.disabled=false;
		 	   document.CadreForm.em_ids.style.display='none';
		 	   document.CadreForm.cutDate.style.display='inline';
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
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
                 return false 
         }
        

 }

	  
	  
	  