var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var httpp="";
var desc="";

function loading()
{
var index=document.FrmAcheadcode.saltypecode.value;
document.FrmAcheadcode.txtSaltypeDesc.value=index;
callServer('Get');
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

function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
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
var winAccHeadCode;
function AccHeadpopup()
{
    if (winAccHeadCode && winAccHeadCode.open && !winAccHeadCode.closed)
    {
       winAccHeadCode.resizeTo(500,500);
       winAccHeadCode.moveTo(250,250);
       winAccHeadCode.focus();
    }
    else
    {
        winAccHeadCode=null;
    }
       
    winAccHeadCode= window.open("../../../../org/hrms/payroll/jsp/Acc_Head_Dir_List_InUse.jsp","AccountHeadSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes");
    winAccHeadCode.moveTo(250,250); 
    winAccHeadCode.focus();
   
}

function doParentAccHead(code)
{
   document.getElementById("txtCredithead").value=code;
 // document.getElementById("txtDebithead").value=code;
   hesc();
   //doFunction('checkCode',true);
   return true;
}


function hesc()
{

	var accode=document.FrmAcheadcode.txtCredithead.value;
	//var accodedb=document.FrmAcheadcode.txtDebithead.value;
	
	if(accode=="")
	{
	}
	else
	{
		
		//alert("ac code is"+accode);
		xmltp = getTransport();
	    if (xmltp == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
		var urh="../../../../Account_headcodedetails_Serv?command=loadachead&accode="+accode;
		xmltp.open("GET", urh, true);
		xmltp.onreadystatechange = function()
	    {
	        if(xmltp.readyState==4)
	        {
	          if(xmltp.status==200)
	          {
	               //stopwaiting(document.HRM_EmpSearch);
	               var responsee=xmltp.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                    //clear1();
	                   // alert("Sorry! Employee ID Not Found");
	                   
	                }
	                else if(flag=="success")
	                {
	                    //alert("success");
	                   // if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
	                    //{
	                   if(document.getElementById("txtCreditdesc").value=responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue);
	                   //{ 
	                   	
	                       // document.getElementById("txtDebithead").value=responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue;
	                   //}
	                   // else
	                   // {
	                      //  alert("Employee ID not belongs to this Office.");
	                     //   clear1();
	                   // }
	                     
	                }
	          }
	        }
	       
	    };
	    xmltp.send(null);
	    }
	
}




function getachead()
{
    var  xmlhttp =getTransport();
    if (xmlhttp == null) 
    {
        alert("Your borwser doesnot support AJAX");
        return;
    }
  
         var payelement=document.getElementById("payelement").value;
    //var payelement=document.getElementById("txtEmployeeid").value;

    if(payelement=="")
    {
    }
    else
    {
    var urlhh="../../../../Account_headcodedetails_Serv?command=getachead&payelement="+payelement;
   //  alert("add url is"+urlhh);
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
                   // clear1();
                    alert("Sorry! Loading Failure");
                   
                }
                else if(flag=="success")
                {
                    
                    alert("Achead code exists");
                    document.getElementById("txtCredithead").value=responsee.getElementsByTagName("CREDIT_AC_HEAD_CODE")[0].firstChild.nodeValue;
                   // document.getElementById("txtCreditdesc").value=responsee.getElementsByTagName("CHARGE_MEMO_DATE")[0].firstChild.nodeValue;
                   // document.getElementById("txtRemarks").value=responsee.getElementsByTagName("CHARGE_MEMO_GIST")[0].firstChild.nodeValue;
                   
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}


function AccHeadpopup1()
{
    if (winAccHeadCode && winAccHeadCode.open && !winAccHeadCode.closed)
    {
       winAccHeadCode.resizeTo(500,500);
       winAccHeadCode.moveTo(250,250);
       winAccHeadCode.focus();
    }
    else
    {
        winAccHeadCode=null;
    }
       
    winAccHeadCode= window.open("../../../../org/hrms/payroll/jsp/Acc_Head_DirInUse1.jsp","AccountHeadSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes");
    winAccHeadCode.moveTo(250,250); 
    winAccHeadCode.focus();
   
}
function doParentAccHead1(code)
{
	
   document.getElementById("txtDebithead").value=code;
   
   hesc1();


   
   return true;
}

function hesc1()
{

	
	var accode1=document.FrmAcheadcode.txtDebithead.value;
	
	if(accode1=="")
	{
	}
	else
	{
		
		//alert("ac code is"+accode);
		xmltp = getTransport();
	    if (xmltp == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
		var urh="../../../../Account_headcodedetails_Serv?command=loadachead1&accode1="+accode1;
		xmltp.open("GET", urh, true);
		xmltp.onreadystatechange = function()
	    {
	        if(xmltp.readyState==4)
	        {
	          if(xmltp.status==200)
	          {
	               //stopwaiting(document.HRM_EmpSearch);
	               var responsee=xmltp.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                  
	                }
	                else if(flag=="sucess")
	                {
	            //alert(responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue);
	                	if(document.getElementById("txtDebitdesc").value=responsee.getElementsByTagName("headcode")[0].firstChild.nodeValue);
	                        
	                }
	          }
	        }
	       
	    };
	    xmltp.send(null);
	    }
	
}
function changepagesize() 
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
	 var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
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

	try
	{
	var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
		{
		//alert("under loading");
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) 
	{
		
		
	var SALARY_TYPE_CODE = response.getElementsByTagName("SALARY_TYPE_CODE")[i].firstChild.nodeValue;
	 var SALARY_TYPE_DESC = response.getElementsByTagName("SALARY_TYPE_DESC")[i].firstChild.nodeValue;
		var PAY_ELEMENT_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
     var PAY_ELEMENT_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
		var credit_headcode = response.getElementsByTagName("credit_headcode")[i].firstChild.nodeValue;
		      //var debit_headcode = response.getElementsByTagName("debit_headcode")[i].firstChild.nodeValue;
		
		 var remarks = response.getElementsByTagName("remarks")[i].firstChild.nodeValue;
		 if(remarks=="null")
			{
			   remarks="";
			}	 
		     // var debit_des = response.getElementsByTagName("debit_des")[i].firstChild.nodeValue;
		var credit_des = response.getElementsByTagName("credit_des")[i].firstChild.nodeValue;		
		var PAY_ELEMENT_SUBTYPE_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	 var pay_element_type_id = response.getElementsByTagName("pay_element_type_id")[i].firstChild.nodeValue;	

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
		} else 
		{

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);			
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(SALARY_TYPE_CODE);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(SALARY_TYPE_DESC);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var grad = document.createTextNode(PAY_ELEMENT_NAME);
		td3.appendChild(grad);
		tr.appendChild(td3);
		
		    var sch_id = document.createElement("TEXT");
			sch_id.type = "hidden";
			sch_id.name = "hidd";
			sch_id.id = "hidd";
			 sch_id.value = PAY_ELEMENT_ID+"-"+pay_element_type_id+"-"+PAY_ELEMENT_SUBTYPE_ID;		
			 td3.appendChild(sch_id);
			 tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var crhead = document.createTextNode(credit_headcode);
		td4.appendChild(crhead);
		//tr.appendChild(td4);
		
		var sc_id = document.createElement("TEXT");
		sc_id.type = "hidden";
		sc_id.name = "hidd";
		sc_id.id = "hidd";
		sc_id.value = credit_des;		
		 td4.appendChild(sc_id);
		 tr.appendChild(td4);
		
		
		
		/*var td5 = document.createElement("TD");
		var dbhead = document.createTextNode(debit_headcode);
		td5.appendChild(dbhead);
		//tr.appendChild(td5);
		
		
		var schd = document.createElement("TEXT");
		schd.type = "hidden";
		schd.name = "hidd";
		schd.id = "hidd";
		schd.value = debit_des;		
		 td5.appendChild(schd);
		 tr.appendChild(td5);*/
		
		var td5 = document.createElement("TD");
		var rmks = document.createTextNode(remarks);
		td5.appendChild(rmks);
		tr.appendChild(td5);
	
		tlist.appendChild(tr);

		seq++;
	}
		}
	

	
}
catch(e)
{
	//e
}
	   document.FrmAcheadcode.CmdAdd.disabled=false;
	   document.FrmAcheadcode.CmdUpdate.disabled=true;
	   document.FrmAcheadcode.CmdDelete.disabled=true;
	   document.FrmAcheadcode.CmdValidate.disabled=true;

}

 function clearAll()
 {
       document.FrmAcheadcode.saltypecode.value=0;
       document.FrmAcheadcode.saltypecode.disabled=false;
       document.FrmAcheadcode.txtSaltypeDesc.value="";
       document.FrmAcheadcode.payelement.value=0;
       document.FrmAcheadcode.payelement.selectedIndex=0;
       document.FrmAcheadcode.element_sub_type.selectedIndex=0;
       document.FrmAcheadcode.payelement.disabled=false;
       document.FrmAcheadcode.payelementtype.value="0";
       document.FrmAcheadcode.payelementtype.disabled=false;
       document.FrmAcheadcode.element_sub_type.disabled=false;
  
       document.FrmAcheadcode.txtCreditdesc.value="";
       //document.FrmAcheadcode.txtDebitdesc.value="";
       document.FrmAcheadcode.txtCredithead.value="";
       //document.FrmAcheadcode.txtDebithead.value="";
       document.FrmAcheadcode.txtRemarks.value="";
     
   document.FrmAcheadcode.txtSaltypeDesc.disabled=false;
   document.FrmAcheadcode.CmdAdd.disabled=false;
   document.FrmAcheadcode.CmdUpdate.disabled=true;
   document.FrmAcheadcode.CmdDelete.disabled=true;
   document.FrmAcheadcode.CmdValidate.disabled=true;
   
   var tlist=document.getElementById("tblList");
	try
	{
		tlist.innerHTML="";
		
		
	}
	catch(e)
	{
		tlist.innerText="";
	}
 }
 
 function Exit()
 {
    self.close();
 }
 
 function nullCheck()
 {
           if((document.FrmAcheadcode.saltypecode.value==0))
           { 
                alert("Please Select Salary type Code");
                document.FrmAcheadcode.saltypecode.focus();
                return false;
           }
           else if(document.FrmAcheadcode.payelementtype.value==0 )
           { 
                alert("Please Select Pay Element Type");
                document.FrmAcheadcode.payelementtype.focus();
                return false;
           }
           else if(document.FrmAcheadcode.element_sub_type.value==0 )
           { 
                alert("Please Select Pay Element Sub Type");
                document.FrmAcheadcode.element_sub_type.focus();
                return false;
           }
          else if(document.FrmAcheadcode.payelement.value==0 )
           { 
                alert("Please Select Pay Element");
                document.FrmAcheadcode.payelement.focus();
                return false;
           }
           else if(document.FrmAcheadcode.txtCredithead.value=="" )
          { 
               alert("Please Enter  head of A/C");
               document.FrmAcheadcode.txtCredithead.focus();
               return false;
          }
          /* else if(document.FrmAcheadcode.txtDebithead.value=="" )
           { 
                alert("Please Enter Debit head of A/C");
                document.FrmAcheadcode.txtDebithead.focus();
                return false;
           }*/
           /*else if(document.FrmAcheadcode.txtRemarks.value=="" )
           { 
                alert("Please Enter Remarks");
                document.FrmAcheadcode.txtRemarks.focus();
                return false;
           }*/
         
       
           return true;
     } 

 
 function nullCheck1()
 {
	 if((document.FrmAcheadcode.saltypecode.value==0))
     { 
          alert("Please Select Salary type ");
          document.FrmAcheadcode.saltypecode.focus();
          return false;
     }
	 else if(document.FrmAcheadcode.payelementtype.value==0 )
     { 
          alert("Please Select Pay Element Type");
          document.FrmAcheadcode.payelementtype.focus();
          return false;
     }
	 else if(document.FrmAcheadcode.element_sub_type.value==0 )
     { 
          alert("Please Select Pay Element Sub Type");
          document.FrmAcheadcode.element_sub_type.focus();
          return false;
     }
    else if(document.FrmAcheadcode.payelement.value==0 )
     { 
          alert("Please Select Pay Element");
          document.FrmAcheadcode.payelement.focus();
          return false;
     }
     else if(document.FrmAcheadcode.txtCredithead.value=="" )
    { 
         alert("Please Enter Credit head of A/C");
         document.FrmAcheadcode.txtCredithead.focus();
         return false;
    }
     /*else if(document.FrmAcheadcode.txtDebithead.value=="" )
     { 
          alert("Please Enter Debit head of A/C");
          document.FrmAcheadcode.txtDebithead.focus();
          return false;
     }*/
     /*else if(document.FrmAcheadcode.txtRemarks.value=="" )
     { 
          alert("Please Enter Remarks");
          document.FrmAcheadcode.txtRemarks.focus();
          return false;
     }*/
	 var len1 = (document.FrmAcheadcode.txtCredithead.value).length;
  	 if(parseInt(len1)<6)
  	 {
  		 alert("Credit Head of A/C should be 6 Digits");
  		 document.FrmAcheadcode.txtCredithead.focus();
  		 return false;
  	 }
  	 
  	 /*var len2 = (document.FrmAcheadcode.txtDebithead.value).length;
 	 if(parseInt(len2)<6)
 	 {
 		 alert("Debit Head of A/C should be 6 Digits");
 		 document.FrmAcheadcode.txtDebithead.focus();
 		 return false;
 	 }*/
           
     else
     {
        	   callServer('Check','null');
      }
       
           return true;
     } 
 
 
 function callServer(command)
 {
	 
       var saltypecode=document.FrmAcheadcode.saltypecode.value;
       var txtSaltypeDesc=document.FrmAcheadcode.txtSaltypeDesc.value;
       var payelement=document.FrmAcheadcode.payelement.value; 
   //alert("payelement"+payelement);
       var txtCredithead=document.FrmAcheadcode.txtCredithead.value; 
      // var txtDebithead=document.FrmAcheadcode.txtDebithead.value; 
       var txtRemarks=document.FrmAcheadcode.txtRemarks.value;
       
       
       var url="";
       if(command=="Add")
    	  {
    	   var flag=nullCheck1();
                    
    	   if(flag==true)
                    {
                    	
                    url="../../../../Account_headcodedetails_Serv?command=Add&saltypecode="+saltypecode+"&txtSaltypeDesc="+txtSaltypeDesc+"&payelement="+payelement+"&txtCredithead="+txtCredithead+"&txtRemarks="+txtRemarks;
                    var req=getTransport();
                    req.open("GET",url,true);   
                    
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    };  
                    req.send(null);
                    }
                   
                    
        }
       else   if(command=="load")
    	  {
    	   
    	   
                    url="";
                    url="../../../../Account_headcodedetails_Serv?command=load&saltypecode="+saltypecode;
                   
                    var req=getTransport();
                    req.open("GET",url,true);   
                    
                    req.onreadystatechange=function()
                    {
                    	
                    	processResponse(req);
                    };   
                    req.send(null);
                   
                   
                    
        }
        else if(command=="Update")
        {
        	
        	//alert("update inside");
                   // var flag=nullCheck();
                    //if(flag==true)
                    //{
                    	
                    url="../../../../Account_headcodedetails_Serv?command=update&saltypecode="+saltypecode+"&txtSaltypeDesc="+txtSaltypeDesc+"&payelement="+payelement+"&txtCredithead="+txtCredithead+"&txtRemarks="+txtRemarks;   
                // alert("url"+url);
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                   // }

        }
        
        else if(command=="Delete")
        {  
        	       url="../../../../Account_headcodedetails_Serv?command=delete&saltypecode="+saltypecode+"&payelement="+payelement;
        	       //alert("url"+url);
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
                    	
                    url="../../../../Account_headcodedetails_Serv?command=validate&saltypecode="+saltypecode+"&txtSaltypeDesc="+txtSaltypeDesc+"&payelement="+payelement+"&txtCredithead="+txtCredithead+"&txtRemarks="+txtRemarks;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
       
        else if(command=="Get")
        {            
            url="../../../../Account_headcodedetails_Serv?command=Get&saltypecode="+saltypecode;
            var req=getTransport();
            req.open("GET",url,true); 
            seq = 0;
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
                    
        }
       else if(command=="Print")
        {        
        	  var output=document.FrmAcheadcode.output.value;  
                          url="../../../../Ac_headcode_report_serv?command=report&output="+output;
                        
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }
       
     else if (command == "loadtype") 
       {
    	   
    	     etype=document.FrmAcheadcode.payelementtype.value;
    	      httpp=getTransport();
    //  alert("elementtype is "+etype);
    	   url="";
    	   url="../../../../Account_headcodedetails_Serv?command=loadtype&etype="+etype;
    	        //alert("url is ::"+url11);
    	  // alert("url is"+url);
    	   httpp.open("GET", url, true);
    	   httpp.onreadystatechange =function()
            {
    		   stateChanged5();
            };   
    		   
    	   httpp.send(null);
    	       
       } 
       
     else if (command == "loadtype1") 
     {
  	   //alert("thirdcombo");
  	     etype=document.FrmAcheadcode.element_sub_type.value;
  	     saltypecode=document.FrmAcheadcode.saltypecode.value;
  	   // document.FrmAcheadcode.payelement.value = cmb3;
  	   //payelement=document.FrmAcheadcode.payelement.value;
  	 
  	      httpp=getTransport();
   // alert("elementtype is "+etype+"-"+saltypecode);
  	   url="";
  	   url="../../../../Account_headcodedetails_Serv?command=loadtype1&etype="+etype+"&saltypecode="+saltypecode+"&payelement="+cmb3; 	  
   // alert("url is"+url);
    
  	   httpp.open("GET", url, true);
  	 httpp.onreadystatechange =function()
     {
		   stateChanged6();
     }; 
  	   httpp.send(null);
  	       
     } 
     
}  
 
 function stateChanged5()
 {
	    //alert("stateChanged5");

	    if (httpp.readyState == 4) 
	    {
	        if (httpp.status == 200)
	        {
	           
	             //var i=0;
	           try
	           {
	            var payelename=document.getElementById("element_sub_type");
	            payelename.innerHTML='';
	            var responsee="";
	           // alert(httpp.responseText);
	           var  res = httpp.responseXML.getElementsByTagName("response")[0];
	           
	           //alert("response "+res);
	          
               var option="";
               option=document.createElement("OPTION");
               option.text="---Select Pay Element Sub type---";
               option.value="0";
               try
               {
            	   payelename.add(option);
               }
               catch(errorObject)
               {
            	   payelename.add(option,null);
               }
	            var fla1 = res.getElementsByTagName("status")[0].firstChild.nodeValue;
	            var bank_id = res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
	         if (fla1 == 'success') 
	                {	                	
	                  //  alert("success under");
	                    var value=res.getElementsByTagName("count").length;
	                      for(var i=0;i<value;i++)
	                       {
	                        //  alert("looping");
	                           var id=res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
	                           var name=res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
	                            option=document.createElement("OPTION");
	                             option.text=name;
	                             option.value=id;
	                          
	                             try
	                             {
	                            	 payelename.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 payelename.add(option,null);
	                             }
	                       }
	                //  alert("df"+cmb2);
	                      document.FrmAcheadcode.element_sub_type.value =cmb2;
	                      callServer('loadtype1');
	                     // cmb3=myCars[0];
	              		//document.FrmAcheadcode.element_sub_type.value = myCars[0];

	                } 
	                else
	                {
	                	alert("flag failure");
	                }

	        }catch(E)
	        {
	        	alert(E);
	        }
	        }
	    }

	}
 
 function stateChanged6()
 {
	   // alert("stateChanged5");

	    if (httpp.readyState == 4) 
	    {
	        if (httpp.status == 200)
	        {
	           
	             //var i=0;
	           try
	           {
	            var payelename=document.getElementById("payelement");
	            payelename.innerHTML='';
	            var responsee="";
	           // alert(httpp.responseText);
	           var  res = httpp.responseXML.getElementsByTagName("response")[0];
	           
	       //   alert("response "+res);
	           var payelename=document.getElementById("payelement");
               var option="";
              
               option=document.createElement("OPTION");
               option.text="---Select Pay Element---";
               option.value="0";
               try
               {
            	   payelename.add(option);
               }
               catch(errorObject)
               {
            	   payelename.add(option,null);
               }
	            var fla1 = res.getElementsByTagName("status")[0].firstChild.nodeValue;
	            var bank_id = res.getElementsByTagName("PAY_ELEMENT_ID").length;
	         if (fla1 == 'success') 
	                {	                	
	                    //alert("success under");
	                    var value=res.getElementsByTagName("count").length;
	                      for(var i=0;i<value;i++)
	                       {
	                          //alert("looping");
	                           var id=res.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
	                           var name=res.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
	                            option=document.createElement("OPTION");
	                             option.text=name;
	                             option.value=id;
	                          //alert("name"+name+id);
	                             try
	                             {
	                            	 payelename.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 payelename.add(option,null);
	                             }
	                       }
	                   
	                      document.FrmAcheadcode.payelement.value = cmb3;

	                } 
	                else
	                {
	                	alert("flag failure");
	                }

	        }catch(E)
	        {
	        	//alert(E);
	        }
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
 			
 			callServer('Get','null');
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="loaded")
 		{
 			var value=response.getElementsByTagName("desc")[0].firstChild.nodeValue;
 			
 			document.getElementById("txtSaltypeDesc").value=value;
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notexisting")
 		{
 			
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the particular Salary type code");			
 			clearAll();
 			
 		}
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			
 			callServer('Get','null');
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			
 			callServer('Get','null');
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Salary type code Pay element name Already Exist");
 			document.FrmAcheadcode.saltypecode.value=0;
 		    document.FrmAcheadcode.payelement.value=0;
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Record Deleted Successfully");
 		
 		callServer('Get','null');
 		clearAll();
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
 
 var cmb2="";
 var cmb3="";
 function viewDetails(empid)
 {
	    common = empid;
		var emp_id = document.getElementById(empid);
    //alert("emp_id="+emp_id);
		var rcells = emp_id.cells;
	//alert("rcells="+rcells);
	
	//alert(rcells.item(1).firstChild.nodeValue);	
		document.FrmAcheadcode.saltypecode.value = rcells.item(2).firstChild.nodeValue;
 //alert(rcells.item(2).firstChild.nodeValue);		
		document.FrmAcheadcode.txtSaltypeDesc.value = rcells.item(2).firstChild.nodeValue;
	//alert(rcells.item(2).firstChild.value);	
		//document.FrmAcheadcode.payelement.value = rcells.item(3).firstChild.nodeValue;
    	document.FrmAcheadcode.txtCredithead.value = rcells.item(4).firstChild.nodeValue;
    //alert(rcells.item(4).firstChild.nodeValue);
    	document.FrmAcheadcode.txtCreditdesc.value = rcells.item(4).lastChild.value;
  //alert(rcells.item(4).lastChild.nodeValue);
                       // document.FrmAcheadcode.txtDebithead.value = rcells.item(5).firstChild.nodeValue;
		//alert(rcells.item(5).firstChild.nodeValue);
		                //document.FrmAcheadcode.txtDebitdesc.value = rcells.item(5).lastChild.value;
		document.FrmAcheadcode.txtRemarks.value = rcells.item(5).firstChild.nodeValue;
		//alert(rcells.item(6).firstChild.nodeValue); 
		var dt=rcells.item(3).lastChild.value;
		//alert("dt="+dt);
		
		
		//alert("dt"+dt);
		var myCars=new Array();
		myCars = dt.split("-") ;
		//alert(myCars[0]+"-"+myCars[1]+"-"+myCars[2]);
		document.FrmAcheadcode.payelementtype.value = myCars[1];
		cmb3=myCars[0];
		cmb2=myCars[2];
		callServer('loadtype');
		
			cmb3=myCars[0];
			 
		//document.FrmAcheadcode.element_sub_type.value = myCars[0];
		//alert("cmb3"+cmb3);
		document.FrmAcheadcode.payelement.value = cmb3;
		
		 document.FrmAcheadcode.saltypecode.disabled = true;
		 document.FrmAcheadcode.payelement.disabled = true;
		 document.FrmAcheadcode.payelementtype.disabled=true;
		 document.FrmAcheadcode.element_sub_type.disabled=true;
		 document.FrmAcheadcode.txtSaltypeDesc.disabled=true;
		 document.FrmAcheadcode.CmdAdd.disabled = true;
		 document.FrmAcheadcode.CmdUpdate.disabled = false;
		 document.FrmAcheadcode.CmdDelete.disabled = false;
		 document.FrmAcheadcode.CmdValidate.disabled = false;
	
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

	  
	  
	  