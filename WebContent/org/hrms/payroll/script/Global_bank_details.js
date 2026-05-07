var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var micrcode, ifsccode, aliascode1,aliascode2,remarks;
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
                     // var d_id=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
                      // var dob=response.getElementsByTagName("date_of_birth")[0].firstChild.nodeValue;
                     //   var gpfno=response.getElementsByTagName("gpf_no")[0].firstChild.nodeValue;
                      //  var emp_id=response.getElementsByTagName("emp_id")[0].firstChild.nodeValue;
                    document.getElementById("emp_name").value=empname;
                  //  document.getElementById("txtDOB").value=dob;
                    //document.getElementById("txtGpfNo").value=gpfno;
                  //  document.getElementById("designation").value=d_id;
                   // document.getElementById("txtEmpId").value=emp_id;
 
                     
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
	var len = response.getElementsByTagName("BANK_ID").length;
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
function changepage() 
{
	//alert("change");
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	var len = response.getElementsByTagName("BANK_ID").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
	{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{

		var BANK_ID = response.getElementsByTagName("BANK_ID")[i].firstChild.nodeValue;
		var BANK_NAME = response.getElementsByTagName("BANK_NAME")[i].firstChild.nodeValue;
		var BANK_SHORT_NAME = response.getElementsByTagName("BANK_SHORT_NAME")[i].firstChild.nodeValue;
	/*	var MICR_CODE = response.getElementsByTagName("MICR_CODE")[i].firstChild.nodeValue;
		var IFSC_CODE = response.getElementsByTagName("IFSC_CODE")[i].firstChild.nodeValue;
		var ALIAS_CODE1= response.getElementsByTagName("ALIAS_CODE1")[i].firstChild.nodeValue;
		var ALIAS_CODE2= response.getElementsByTagName("ALIAS_CODE2")[i].firstChild.nodeValue;
		var REMARKS = response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;*/
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	
		if(BANK_SHORT_NAME == "null")
		{
			BANK_SHORT_NAME="";
			
		}

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
            td.appendChild(vali);
            td.style.color ='green';
			td.align='center';
            tr.appendChild(td);
			
		} 
		else 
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
	        sch_id.value="bankid="+BANK_ID;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(BANK_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(BANK_NAME);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(BANK_SHORT_NAME);
		td3.appendChild(grad);
		tr.appendChild(td3);
		
	/*	var td4 = document.createElement("TD");
		var micr = document.createTextNode(MICR_CODE);
		td4.appendChild(micr);
		tr.appendChild(td4);
		
		var td5 = document.createElement("TD");
		var micr = document.createTextNode(IFSC_CODE);
		td5.appendChild(micr);
		tr.appendChild(td5);
		
		var td6 = document.createElement("TD");
		var ac1 = document.createTextNode(ALIAS_CODE1);
		td6.appendChild(ac1);
		tr.appendChild(td6);
		
		var td7 = document.createElement("TD");
		var ac2 = document.createTextNode(ALIAS_CODE2);
		td7.appendChild(ac2);
		tr.appendChild(td7);
		
		
		var td8 = document.createElement("TD");
		var micr = document.createTextNode(REMARKS);
		td8.appendChild(micr);
		tr.appendChild(td8);
		*/
	
		tlist.appendChild(tr);

		seq++;
	}
	}
	else
	{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=9>There is No Date to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=9>There is No Date to Display</td></tr>";
	}
	   document.Grade_paydetails_Form.CmdAdd.disabled=false;
	   document.Grade_paydetails_Form.CmdUpdate.disabled=true;
	   document.Grade_paydetails_Form.CmdDelete.disabled=true;
	   document.Grade_paydetails_Form.CmdValidate.disabled=true;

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
   document.Global_bankdetails_Form.bankid.value="";
   document.Global_bankdetails_Form.bankname.value=""; 
   document.Global_bankdetails_Form.bankshortname.value="";
/*   document.Global_bankdetails_Form.micrcode.value="";
   document.Global_bankdetails_Form.ifsccode.value="";
   document.Global_bankdetails_Form.remarks.value="";
   document.Global_bankdetails_Form.aliascode1.value="";
   document.Global_bankdetails_Form.aliascode2.value="";*/
      
   document.Global_bankdetails_Form.bankid.disabled=false;
  
   document.Global_bankdetails_Form.CmdAdd.disabled=false;
   document.Global_bankdetails_Form.CmdUpdate.disabled=true;
   document.Global_bankdetails_Form.CmdDelete.disabled=true;
   document.Global_bankdetails_Form.CmdValidate.disabled=true;
   document.Global_bankdetails_Form.CmdClear.disabled=false;
    
 }
 
 function Exit()
 {
    self.close();
 }
 
 
 function nullCheck()
 {
	 //  alert("nullcheck1");
           if((document.Global_bankdetails_Form.bankid.value==""))
           { 
                alert("Please Enter the Bank ID");
                document.Global_bankdetails_Form.bankid.focus();
                return false;
           }
          else if(document.Global_bankdetails_Form.bankname.value=="")
           { 
                alert("Please Enter the bank Name");
                document.Global_bankdetails_Form.bankname.focus();
                return false;
           }
           else if(document.Global_bankdetails_Form.bankshortname.value=="")
          { 
               alert("Please Enter the Bank short Name");
               document.Global_bankdetails_Form.bankshortname.focus();
               return false;
          }
     /*      else if(document.Global_bankdetails_Form.micrcode.value=="")
           { 
                alert("Please Enter the MICR Code");
                document.Global_bankdetails_Form.micrcode.focus();
                return false;
           }
           else if(document.Global_bankdetails_Form.ifsccode.value=="")
           { 
                alert("Please Enter the IFSC Code");
                document.Global_bankdetails_Form.ifsccode.focus();
                return false;
           }
           else if(document.Global_bankdetails_Form.aliascode1.value=="")
           { 
                alert("Please Enter the Bank aliascode1");
                document.Global_bankdetails_Form.aliascode1.focus();
                return false;
           }
           else if(document.Global_bankdetails_Form.aliascode2.value=="")
           { 
                alert("Please Enter the Bank aliascode2");
                document.Global_bankdetails_Form.aliascode2.focus();
                return false;
           }
           else if(document.Global_bankdetails_Form.remarks.value=="")
           { 
                alert("Please Enter the Remarks");
                document.Global_bankdetails_Form.remarks.focus();
                return false;
           }
           
           var len1 = (document.Global_bankdetails_Form.bankid.value).length;  
             //alert("len1&&&&&="+len1);
        	 if(parseInt(len1)<3)
        	 {
        		 alert("Bank ID should be minimum Three Digits!");
        		 document.Global_bankdetails_Form.bankid.focus();
        		 return false;
        	 }*/
          
        
           return true;
  } 
 
 function nullChecknew()
 {
 //alert("checking null new");
	 if((document.Global_bankdetails_Form.bankid.value==""))
     { 
          alert("Please Enter the Bank ID");
          document.Global_bankdetails_Form.bankid.focus();
          return false;
     }
    else if(document.Global_bankdetails_Form.bankname.value=="")
     { 
          alert("Please Enter the bank Name");
          document.Global_bankdetails_Form.bankname.focus();
          return false;
     }
     else if(document.Global_bankdetails_Form.bankshortname.value=="")
    { 
         alert("Please Enter the Bank short Name");
         document.Global_bankdetails_Form.bankshortname.focus();
         return false;
    }
 /*    else if(document.Global_bankdetails_Form.micrcode.value=="")
     { 
          alert("Please Enter the MICR Code");
          document.Global_bankdetails_Form.micrcode.focus();
          return false;
     }
     else if(document.Global_bankdetails_Form.ifsccode.value=="")
     { 
          alert("Please Enter the IFSC Code");
          document.Global_bankdetails_Form.ifsccode.focus();
          return false;
     }
     else if(document.Global_bankdetails_Form.aliascode1.value=="")
     { 
          alert("Please Enter the Bank aliascode1");
          document.Global_bankdetails_Form.aliascode1.focus();
          return false;
     }
     else if(document.Global_bankdetails_Form.aliascode2.value=="")
     { 
          alert("Please Enter the Bank aliascode2");
          document.Global_bankdetails_Form.aliascode2.focus();
          return false;
     }
     else if(document.Global_bankdetails_Form.remarks.value=="")
     { 
          alert("Please Enter the Remarks");
          document.Global_bankdetails_Form.remarks.focus();
          return false;
     }
	 
	 var len1 = (document.Global_bankdetails_Form.bankid.value).length;
	 //alert("len1="+len1);
  	 if(parseInt(len1)<3)
  	 {
  		 alert("Bank ID should be minimum Three Digits");
  		 document.Global_bankdetails_Form.bankid.focus();
  		 return false;
  	 }*/
     
     else
          {
           	   callServer('Check','null');
          }
                  
           return true;
     } 
 
 function callServer(command,param)
 {

        var bankid=document.Global_bankdetails_Form.bankid.value;
        var bankname=document.Global_bankdetails_Form.bankname.value;
        var bankshortname=document.Global_bankdetails_Form.bankshortname.value;
     /*   var micrcode=document.Global_bankdetails_Form.micrcode.value;
        var ifsccode=document.Global_bankdetails_Form.ifsccode.value;
        var remarks=document.Global_bankdetails_Form.remarks.value;
        var aliascode1=document.Global_bankdetails_Form.aliascode1.value;
        var aliascode2=document.Global_bankdetails_Form.aliascode2.value;
        */
        
      
        var url="";
        
       if(command=="Add")
    	          {
    	       //alert("add inside 1");
    	           var flag=nullChecknew();
                    if(flag==true)
                    {
                    	//alert("add inside 2");	
                    url="../../../../Global_bank_details_serv?command=Add&bankid=" + bankid+"&bankname=" + bankname+"&bankshortname="+bankshortname+
                           "&micrcode="+micrcode+"&ifsccode="+ifsccode+"&remarks="+remarks+"&aliascode1="+aliascode1+"&aliascode2="+aliascode2;
                 //alert("url="+url);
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
                    	
                    url="../../../../Global_bank_details_serv?command=update&bankid=" + bankid+"&bankname=" + bankname+"&bankshortname="+bankshortname+
                         "&micrcode="+micrcode+"&ifsccode="+ifsccode+"&remarks="+remarks+"&aliascode1="+aliascode1+"&aliascode2="+aliascode2;
                    //alert("url="+url);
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
        	       url="../../../../Global_bank_details_serv?command=delete&bankid=" + bankid;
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
                    	
                     url="../../../../Global_bank_details_serv?command=validate&bankid=" + bankid+"&bankname=" + bankname+"&bankshortname="+bankshortname+
                           "&micrcode="+micrcode+"&ifsccode="+ifsccode+"&remarks="+remarks+"&aliascode1="+aliascode1+"&aliascode2="+aliascode2;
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
        	
        	//alert("get inside");
            url="../../../../Global_bank_details_serv?command=Get";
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
                    var flag=document.Global_bankdetails_Form.bankid.value;
                    if(flag.length>0)
                    {
                    url="../../../../Global_bank_details_serv?command=Check&bankid=" + bankid;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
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
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the Particular bank id");			
 			clearAll();
 			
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
 			alert("Bank Id Already Exists");
 			document.Global_bankdetails_Form.bankid.value="";
 		    document.Global_bankdetails_Form.bankid.focus();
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
         {   response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../Global_bank_details_serv?command=edit&"+jid;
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
	 		var bankid=response.getElementsByTagName("bankid")[0].firstChild.nodeValue;
	 		var bankname=response.getElementsByTagName("bankname")[0].firstChild.nodeValue;
	 		var bankshortname=response.getElementsByTagName("bankshortname")[0].firstChild.nodeValue;
	 	/*	var micrcode=response.getElementsByTagName("micrcode")[0].firstChild.nodeValue;
	 		var ifsccode=response.getElementsByTagName("ifsccode")[0].firstChild.nodeValue;
	 		var aliascode1=response.getElementsByTagName("alias_code1")[0].firstChild.nodeValue;
			var aliascode2=response.getElementsByTagName("alias_code2")[0].firstChild.nodeValue;
	 		var remarks=response.getElementsByTagName("remarks")[0].firstChild.nodeValue;*/	 	
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	 		
	 		document.Global_bankdetails_Form.bankid.value=bankid;
	 		document.Global_bankdetails_Form.bankname.value=bankname;
	 		document.Global_bankdetails_Form.bankshortname.value=bankshortname;
	 		/*document.Global_bankdetails_Form.micrcode.value=micrcode;
	 		document.Global_bankdetails_Form.ifsccode.value=ifsccode;
	 		document.Global_bankdetails_Form.aliascode1.value=aliascode1;
	 		document.Global_bankdetails_Form.aliascode2.value=aliascode2;
	 		document.Global_bankdetails_Form.remarks.value=remarks;*/
	 		
    		document.Global_bankdetails_Form.bankid.disabled=true;
    		
	 	   document.Global_bankdetails_Form.CmdAdd.disabled=true;
	 	   document.Global_bankdetails_Form.CmdUpdate.disabled=false;
	 	   document.Global_bankdetails_Form.CmdDelete.disabled=false;
	 	   
	 	   if(ProcessFlow=='FR')
	 	   {
	 		  document.Global_bankdetails_Form.CmdValidate.disabled=true;
	 		  document.Global_bankdetails_Form.CmdUpdate.disabled=true;
		 	  document.Global_bankdetails_Form.CmdDelete.disabled=true;
	 	   }
	 	   else
	 	   {
	 		  document.Global_bankdetails_Form.CmdValidate.disabled=false;
	 		 document.Global_bankdetails_Form.CmdUpdate.disabled=false;   
	 		 document.Global_bankdetails_Form.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }

 function isNumberKey(evt)
 {
    var charCode = (evt.which) ? evt.which : event.keyCode
    if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
           {                
               return true;
           }
 	else
 	{
 		alert("Enter Only Numbers");
           return false;
 	}
 }
	  
	  
	  