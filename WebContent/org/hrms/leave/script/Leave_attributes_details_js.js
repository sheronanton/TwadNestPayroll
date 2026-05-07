var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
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
	document.Leave_attributes_Form.leavetypecode.style.visibility='visible';
	document.Leave_attributes_Form.leave.style.display='none';
	
  
  document.Leave_attributes_Form.leavetypecode.selectedIndex="";
  document.Leave_attributes_Form.paybreakupcode.selectedIndex="";
  
  document.Leave_attributes_Form.countedforservice[0].checked=false;
  document.Leave_attributes_Form.countedforservice[1].checked=false;
  
  document.Leave_attributes_Form.balance[0].checked=false;
  document.Leave_attributes_Form.balance[1].checked=false;
  
  document.Leave_attributes_Form.yearlyorservice[0].checked=false;
  document.Leave_attributes_Form.yearlyorservice[1].checked=false;
  
  document.Leave_attributes_Form.maximum.value="";
  document.Leave_attributes_Form.balance_days.value="";
  document.Leave_attributes_Form.gender[0].checked="";
  document.Leave_attributes_Form.gender[1].checked="";
  document.Leave_attributes_Form.gender[2].checked="";
  
  document.Leave_attributes_Form.spell[0].checked="";
  document.Leave_attributes_Form.spell[1].checked="";
  
  //alert("hai");
 
  document.Leave_attributes_Form.leavetypecode.disabled=false;

  document.Leave_attributes_Form.CmdAdd.disabled=false;
  document.Leave_attributes_Form.CmdUpdate.disabled=true;
  document.Leave_attributes_Form.CmdDelete.disabled=true;
  document.Leave_attributes_Form.CmdValidate.disabled=true;
  document.Leave_attributes_Form.CmdClear.disabled=false;
   
}

 function Exit()
 {
    self.close();
 }
 function valButton(btn) {
	    var cnt = -1;
	    for (var i=btn.length-1; i > -1; i--) {
	        if (btn[i].checked) {cnt = i; i = -1;}
	    }
	    if (cnt > -1) return btn[cnt].value;
	    else return null;
	}
 function nullCheck()
 {
	 
	
         /*  if((document.Leave_attributes_Form.leavetypecode.selectedIndex==""))
           { 
                alert("Please Enter the Select the Leave Type Code");
                document.Leave_attributes_Form.leavetypecode.focus();
                return false;
           }*/
           if(document.Leave_attributes_Form.paybreakupcode.selectedIndex=="" )
           { 
                alert("Please Select the Pay Break Up code");
                document.Leave_attributes_Form.paybreakupcode.focus();
                return false;
           }
         
          else if((document.Leave_attributes_Form.countedforservice[0].checked==false) &&(document.Leave_attributes_Form.countedforservice[1].checked==false) )
          { 
               alert("Please Check the Counted or Service");
               document.Leave_attributes_Form.countedforservice.focus();
               return false;
          }
         
           
          else if((document.Leave_attributes_Form.balance[0].checked==false) &&(document.Leave_attributes_Form.balance[1].checked==false) )
              { 
               alert("Please Check the Attributes Leave type of Balance or Availed ");
               document.Leave_attributes_Form.balance.focus();
               return false;
          }
          else if((document.Leave_attributes_Form.yearlyorservice[0].checked==false) &&(document.Leave_attributes_Form.yearlyorservice[1].checked==false) )
              {
        	   alert("Please Check the Attributes Leave type of Yearly or Service");
        	   document.Leave_attributes_Form.yearlyorservice.focus();
               return false;
           }
           else if(document.Leave_attributes_Form.maximum.value=="" )
           {
        	   alert("Please Enter the Maximum days");
        	   document.Leave_attributes_Form.maximum.focus();
               return false;
           }
           else if(document.Leave_attributes_Form.balance_days.value=="" )
           {
        	   alert("Please Enter the Maximum Balance days Allowed");
        	   document.Leave_attributes_Form.balance_days.focus();
               return false;
           }
           
           
           
           else if((document.Leave_attributes_Form.gender[0].checked==false) &&(document.Leave_attributes_Form.gender[1].checked==false)&&(document.Leave_attributes_Form.gender[2].checked==false) )
               {
        	   alert("Please Check the Applicable Gender value");
        	   document.Leave_attributes_Form.gender.focus();
               return false;
           }
           else if((document.Leave_attributes_Form.spell[0].checked==false) &&(document.Leave_attributes_Form.spell[1].checked==false) )
               {
        	   alert("Please Check the first or second spell");
        	   document.Leave_attributes_Form.spell.focus();
               return false;
           }
           
                  
           return true;
     } 
 function callServer(command,param)
 {
	 
        var leavetypecode=document.Leave_attributes_Form.leavetypecode.value;
        var leave=document.Leave_attributes_Form.leave.value;
        var paybreakupcode=document.Leave_attributes_Form.paybreakupcode.value;
        
        for (var i=0; i < document.Leave_attributes_Form.countedforservice.length; i++)
        {
        if (document.Leave_attributes_Form.countedforservice[i].checked)
           {
           var countedforservice = document.Leave_attributes_Form.countedforservice[i].value;
           }
        }
        
        for (var i=0; i < document.Leave_attributes_Form.balance.length; i++)
        {
        if (document.Leave_attributes_Form.balance[i].checked)
           {
           var balanceavailed = document.Leave_attributes_Form.balance[i].value;
           }
        }
        
        for (var i=0; i < document.Leave_attributes_Form.yearlyorservice.length; i++)
        {
        if (document.Leave_attributes_Form.yearlyorservice[i].checked)
           {
           var yearlyorservice = document.Leave_attributes_Form.yearlyorservice[i].value;
           }
        }
        var maximumdays=document.Leave_attributes_Form.maximum.value;
        var balancedays=document.Leave_attributes_Form.balance_days.value;
        
        for (var i=0; i < document.Leave_attributes_Form.gender.length; i++)
        {
        if (document.Leave_attributes_Form.gender[i].checked)
           {
           var gender = document.Leave_attributes_Form.gender[i].value;
           }
        }
        
        for (var i=0; i < document.Leave_attributes_Form.spell.length; i++)
        {
        if (document.Leave_attributes_Form.spell[i].checked)
           {
           var spell = document.Leave_attributes_Form.spell[i].value;
           }
        }
        
        
       /*var countedforservice=document.Leave_attributes_Form.countedforservice.value;
       var balanceavailed=document.Leave_attributes_Form.balance.value;
        var yearlyorservice=document.Leave_attributes_Form.yearlyorservice.value;
    var gender=document.Leave_attributes_Form.gender.value;
       var spell=document.Leave_attributes_Form.spell.value;
        */
      
        var url="";
       if(command=="Add")
    	          {
    	            var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                    url="../../../../Leave_attributes_details_serv?command=Add&leavetypecode=" + leavetypecode+"&paybreakupcode="+paybreakupcode;
                    url=url+"&countedforservice="+countedforservice+"&balanceavailed="+balanceavailed+"&yearlyorservice="+yearlyorservice+"&maximumdays="+maximumdays+"&balancedays="+balancedays;
                    url=url+"&gender="+gender+"&spell="+spell;
                    //alert("hai"+url);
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
                    	
                    	   url="../../../../Leave_attributes_details_serv?command=update&leavetypecode=" + leave+"&paybreakupcode="+paybreakupcode;
                           url=url+"&countedforservice="+countedforservice+"&balanceavailed="+balanceavailed+"&yearlyorservice="+yearlyorservice+"&maximumdays="+maximumdays+"&balancedays="+balancedays;
                           url=url+"&gender="+gender+"&spell="+spell;
                          // alert(url);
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
        	      url="../../../../Leave_attributes_details_serv?command=delete&leavetypecode=" + leave;
        	     // alert(url);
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
                    	
                    	  url="../../../../Leave_attributes_details_serv?command=validate&leavetypecode=" + leave+"&paybreakupcode="+paybreakupcode;
                          url=url+"&countedforservice="+countedforservice+"&balanceavailed="+balanceavailed+"&yearlyorservice="+yearlyorservice+"&maximumdays="+maximumdays+"&balancedays="+balancedays;
                          url=url+"&gender="+gender+"&spell="+spell;
                         // alert(url);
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
        	document.Leave_attributes_Form.leavetypecode.style.visibility='visible';
        	document.Leave_attributes_Form.leave.style.display='none';
        	
            url="../../../../Leave_attributes_details_serv?command=Get&leavetypecode="+leavetypecode;
           // alert(url);
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
                    req.send(null);
        }
       /* else if(command=="Check")
        {
                    var flag=document.Grade_paydetails_Form.paybandcode.value;
                    if(flag.length>0)
                    {
                    	 url="../../../../Leave_attributes_details_serv?command=check&leavetypecode=" + leavetypecode;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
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
 			
 			alert("Records Added Successfully");
 			
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the particular Leave  Code");
 			
 			clearAll();
 			
 		}
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Records Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Records Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Leave Type code Already Exist");
 			document.Leave_attributes_Form.leavetypecode.value="";
 			document.Leave_attributes_Form.leavetypecode.focus();		
 		}
 		
 		
 		else{
 		
 		alert("Records Deleted Successfully");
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
 function changepagesize()
 {
 	
 	pagesize = document.getElementById("cmbpagination").value;
 	var len = response.getElementsByTagName("LEAVE_TYPE_CODE").length;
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

 	var len = response.getElementsByTagName("LEAVE_TYPE_CODE").length;
 	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
 		{
 	var pageno = document.getElementById("cmbpage").value;

 	var ul = 0, ll = 0;

 	ul = pageno * pagesize;
 	ll = ul - pagesize;

 	for ( var i = ll; i < ul; i++) {

 		var LEAVE_TYPE_CODE = response.getElementsByTagName("LEAVE_TYPE_CODE")[i].firstChild.nodeValue;
 		var LEAVE_TYPE_NAME = response.getElementsByTagName("LEAVE_TYPE_NAME")[i].firstChild.nodeValue;
 		
 		var PAY_BREAKUP_CODE = response.getElementsByTagName("PAY_BREAKUP_CODE")[i].firstChild.nodeValue;
 		var COUNTED_FOR_SERVICE = response.getElementsByTagName("COUNTED_FOR_SERVICE")[i].firstChild.nodeValue;
 		if(COUNTED_FOR_SERVICE=='Y')
 			 COUNTED_FOR_SERVICE='YES';
 			else
 				COUNTED_FOR_SERVICE='NO';
 		var MAX_DAYS_ALLOWED = response.getElementsByTagName("MAX_DAYS_ALLOWED")[i].firstChild.nodeValue;
 		var MAX_BAL_DAYS_ALLOWED = response.getElementsByTagName("MAX_BAL_DAYS_ALLOWED")[i].firstChild.nodeValue;
 		
 		var APPLICABLE_GENDER = response.getElementsByTagName("APPLICABLE_GENDER")[i].firstChild.nodeValue;
 		if(APPLICABLE_GENDER=='M')
 			APPLICABLE_GENDER='MALE';
			else if (APPLICABLE_GENDER=='F') 
				APPLICABLE_GENDER='FEMALE'
			else
				APPLICABLE_GENDER='BOTH';
 		
 		var FIRST_SECOND_SPELL = response.getElementsByTagName("FIRST_SECOND_SPELL")[i].firstChild.nodeValue;
 		
 		if(FIRST_SECOND_SPELL=='Y')
 			FIRST_SECOND_SPELL='YES';
			else
				FIRST_SECOND_SPELL='NO';
 		var valid='VALIDATED';
 		
 		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
 		//var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;

 		var tr = document.createElement("TR");
 		tr.id = seq;
 		var td = document.createElement("TD");
 		var anc = document.createElement("A");

 		if (view == "FR") {
 			
 	 		var tid = document.createTextNode(valid);
 	 		
 	 		td.appendChild(tid);
 	 	    td.style.color ='green';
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
 	        sch_id.value="leavetypecode="+LEAVE_TYPE_CODE;
 	        td.appendChild(sch_id);
 			tr.appendChild(td);
 		}

 		var td1 = document.createElement("TD");
 		var tid = document.createTextNode(LEAVE_TYPE_CODE);
 		td1.appendChild(tid);
 		tr.appendChild(td1);
 		
 		var td2 = document.createElement("TD");
 		var tid = document.createTextNode(LEAVE_TYPE_NAME);
 		td2.appendChild(tid);
 		tr.appendChild(td2);
 		
 		var td3 = document.createElement("TD");
 		var tdesc = document.createTextNode(PAY_BREAKUP_CODE);
 		td3.appendChild(tdesc);
 		tr.appendChild(td3);

 		var td4 = document.createElement("TD");
 		var grad = document.createTextNode(COUNTED_FOR_SERVICE);
 		td4.appendChild(grad);
 		tr.appendChild(td4);
 		
 		var td5 = document.createElement("TD");
 		var days = document.createTextNode(MAX_DAYS_ALLOWED);
 		td5.appendChild(days);
 		tr.appendChild(td5);
 		
 		var td6 = document.createElement("TD");
 		var baldays = document.createTextNode(MAX_BAL_DAYS_ALLOWED);
 		td6.appendChild(baldays);
 		tr.appendChild(td6);
 		
 		
 		var td7 = document.createElement("TD");
 		var gender = document.createTextNode(APPLICABLE_GENDER);
 		td7.appendChild(gender);
 		tr.appendChild(td7);
 		
 		var td8 = document.createElement("TD");
 		var firstorsecondspell = document.createTextNode(FIRST_SECOND_SPELL);
 		td8.appendChild(firstorsecondspell);
 		tr.appendChild(td8);
 		
 	
 		tlist.appendChild(tr);

 		seq++;
 	}
 	}
 	else{
 		 var iframe=document.getElementById("tblList");
          iframe.focus();
 		 if(navigator.appName.indexOf('Microsoft')!=-1)
              iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
          else
              iframe.innerText="There is No Date to Display";
          iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
 	}
 	   document.Leave_attributes_Form.CmdAdd.disabled=false;
 	   document.Leave_attributes_Form.CmdUpdate.disabled=true;
 	   document.Leave_attributes_Form.CmdDelete.disabled=true;
 	   document.Leave_attributes_Form.CmdValidate.disabled=true;

 }

 
 
 
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../Leave_attributes_details_serv?command=edit&"+jid;
	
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
	 		var leavetypecode=response.getElementsByTagName("leavetypecode")[0].firstChild.nodeValue;
	 		//alert(leavetypecode);
	 		var paybreakupcode=response.getElementsByTagName("paybreakupcode")[0].firstChild.nodeValue;
	 		var service=response.getElementsByTagName("service")[0].firstChild.nodeValue;
	 		var balance=response.getElementsByTagName("balance")[0].firstChild.nodeValue;
	 		var year=response.getElementsByTagName("year")[0].firstChild.nodeValue;
	 		var days=response.getElementsByTagName("days")[0].firstChild.nodeValue;
	 		var balancedays=response.getElementsByTagName("balancedays")[0].firstChild.nodeValue;
	 		var gender=response.getElementsByTagName("gender")[0].firstChild.nodeValue;
	 		var spell=response.getElementsByTagName("spell")[0].firstChild.nodeValue;
	 	    
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	 		document.Leave_attributes_Form.leavetypecode.style.visibility='hidden';
	 		document.Leave_attributes_Form.leave.style.display='';
	 		document.Leave_attributes_Form.leave.disabled=true;
	 		
	 		document.Leave_attributes_Form.leave.value=leavetypecode;
	 		document.Leave_attributes_Form.paybreakupcode.value=paybreakupcode;
	 		
	 		if(service=='Y')	 		 
	 		 document.Leave_attributes_Form.countedforservice[0].checked=true;
	 		else
	 			 document.Leave_attributes_Form.countedforservice[1].checked=true;
	 		
	 		if(balance=='B')	 		 
		 		 document.Leave_attributes_Form.balance[0].checked=true;
		 		else
		 			 document.Leave_attributes_Form.balance[1].checked=true;
		 		
		          
	 		if(year=='Y')	 		 
		 		 document.Leave_attributes_Form.yearlyorservice[0].checked=true;
		 		else
		 			 document.Leave_attributes_Form.yearlyorservice[1].checked=true;
		 		
	     
	 		if(gender=='M')	 		 
		 		 document.Leave_attributes_Form.gender[0].checked=true;
		 		else if (gender=='F') 
		 			document.Leave_attributes_Form.gender[1].checked=true;
		 		
		 		else
		 			 document.Leave_attributes_Form.gender[2].checked=true;
		 		
	     
	 		if(spell=='Y')	 		 
		 		 document.Leave_attributes_Form.spell[0].checked=true;
		 		else
		 			 document.Leave_attributes_Form.spell[1].checked=true;
		 		
	     
	      
	     
	     
	 					
	 		 		 		 		
	 		
	 		document.Leave_attributes_Form.maximum.value=days;
	 	
	 		
	 		document.Leave_attributes_Form.balance_days.value=balancedays;
	 	
	 		document.Leave_attributes_Form.leavetypecode.disabled=true;
	 		//document.CadreForm.fin_year.disabled=true;
	 		document.Leave_attributes_Form.CmdAdd.disabled=true;
	 	   document.Leave_attributes_Form.CmdUpdate.disabled=false;
	 	   document.Leave_attributes_Form.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR'){
	 		  document.Leave_attributes_Form.CmdValidate.disabled=true;
	 		  document.Leave_attributes_Form.CmdUpdate.disabled=true;
		 	   document.Leave_attributes_Form.CmdDelete.disabled=true;
	 	   }
	 	   else{
	 		  document.Leave_attributes_Form.CmdValidate.disabled=false;
	 		 document.Leave_attributes_Form.CmdUpdate.disabled=false;   
	 		 document.Leave_attributes_Form.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }

 
	  
	  
	  