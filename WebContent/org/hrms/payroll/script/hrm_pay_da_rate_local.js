var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var seq = 0;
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
   
   document.hrm_pay_da_rate.board_pro.value="";
   document.hrm_pay_da_rate.board_pro_date.value="";
   document.hrm_pay_da_rate.da_rate.value="";
   document.hrm_pay_da_rate.date_from.value="";
   document.hrm_pay_da_rate.date_to.value="";
   window.location.reload(true);
   document.hrm_pay_da_rate.Add.disabled=false;
   document.hrm_pay_da_rate.Update.disabled=true;
   document.hrm_pay_da_rate.Delete.disabled=true;
   document.hrm_pay_da_rate.Validate.disabled=true;
  
  
 }
 
 function Exit()
 {
    self.close();
 }
 
     function nullCheck()
        {     
    	 
             
                  if((document.hrm_pay_da_rate.board_pro.value=="") || (document.hrm_pay_da_rate.board_pro.value<=0))
                  { 
                       alert("Please Enter the Board Proceeding Details");
                       document.hrm_pay_da_rate.board_pro.focus();
                       return false;
                  }
                 else if((document.hrm_pay_da_rate.board_pro_date.value=="") || (document.hrm_pay_da_rate.board_pro_date.value<=0))
                  { 
                       alert("Please Enter the Board Proceeding Date");
                       document.hrm_pay_da_rate.board_pro_date.focus();
                       return false;
                  }

                  if((document.hrm_pay_da_rate.da_rate.value=="") || (document.hrm_pay_da_rate.da_rate.value<=0))
                  { 
                       alert("Please Enter the DA Rate");
                       document.hrm_pay_da_rate.da_rate.focus();
                       return false;
                  }
                 else if((document.hrm_pay_da_rate.date_from.value=="") || (document.hrm_pay_da_rate.date_from.value<=0))
                  { 
                       alert("Please Enter the Starting Date");
                       document.hrm_pay_da_rate.date_from.focus();
                       return false;
                  }

                  if((document.hrm_pay_da_rate.date_to.value=="") || (document.hrm_pay_da_rate.date_to.value<=0))
                  { 
                       alert("Please Enter the End Date");
                       document.hrm_pay_da_rate.date_to.focus();
                       return false;
                  }
                  if((document.hrm_pay_da_rate.billyear.value=="") || (document.hrm_pay_da_rate.billyear.value<=0))
                  { 
                       alert("Please Enter the Year");
                       document.hrm_pay_da_rate.billyear.focus();
                       return false;
                  }
                  if((document.hrm_pay_da_rate.billmonth.value==0))
                  { 
                       alert("Please Select the month");
                       document.hrm_pay_da_rate.billmonth.focus();
                       return false;
                  }
                
               
                  return true;
            } 
            
            
            
    
     function changepagesize()
     {
       	pagesize = document.getElementById("cmbpagination").value;
     	var len = response.getElementsByTagName("da_slno").length;
     	 var cmbpage = document.getElementById("cmbpage");

     	try {
     		cmbpage.innerHTML = "";
     	} catch (e) {
     		cmbpage.innerText = "";
     	}

     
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

     	var len = response.getElementsByTagName("da_slno").length;
     	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
     		{
     	var pageno = document.getElementById("cmbpage").value;

     	var ul = 0, ll = 0;

     	ul = pageno * pagesize;
     	ll = ul - pagesize;

     	for ( var i = ll; i < ul; i++) {
     	
     		var da_slno= response.getElementsByTagName("da_slno")[i].firstChild.nodeValue;
     		var board_pro = response.getElementsByTagName("board_pro")[i].firstChild.nodeValue;
     		var board_pro_date = response.getElementsByTagName("board_pro_date")[i].firstChild.nodeValue;
     		var da_rate = response.getElementsByTagName("da_rate")[i].firstChild.nodeValue;
     		var date_from = response.getElementsByTagName("date_from")[i].firstChild.nodeValue;
     		var date_to = response.getElementsByTagName("date_to")[i].firstChild.nodeValue;
     		var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
     		var REG_BILL_EFFECT_MONTH=response.getElementsByTagName("REG_BILL_EFFECT_MONTH")[0].firstChild.nodeValue;
     		var REG_BILL_EFFECT_YEAR=response.getElementsByTagName("REG_BILL_EFFECT_YEAR")[0].firstChild.nodeValue;
     		
     		var tr = document.createElement("TR");
     		tr.id = seq;
     		var td = document.createElement("TD");
     		var anc = document.createElement("A");

     		if (PROCESS_FLOW_ID == "FR")
     		{
     			var am = document.createTextNode("Validated");
                 td.appendChild(am);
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
     	        sch_id.value=da_slno;
     	        td.appendChild(sch_id);
     			tr.appendChild(td);
     		}

     		var td1 = document.createElement("TD");
     		var tid = document.createTextNode(da_slno);
     		td1.appendChild(tid);
     		tr.appendChild(td1);

     		var td2 = document.createElement("TD");
     		var tdesc = document.createTextNode(board_pro);
     		td2.appendChild(tdesc);
     		tr.appendChild(td2);

     		var td3 = document.createElement("TD");
     		var grad = document.createTextNode(board_pro_date);
     		td3.appendChild(grad);
     		tr.appendChild(td3);
     		
     		
     		var td4 = document.createElement("TD");
     		var grad1 = document.createTextNode(da_rate);
     		td4.appendChild(grad1);
     		tr.appendChild(td4);
     		
     		
     		var td5 = document.createElement("TD");
     		var grad2 = document.createTextNode(date_from);
     		td5.appendChild(grad2);
     		tr.appendChild(td5);
     		
     		var td6 = document.createElement("TD");
     		var grad3 = document.createTextNode(date_to);
     		td6.appendChild(grad3);
     		tr.appendChild(td6);
     		
      		var td7 = document.createElement("TD");
     		var grad3 = document.createTextNode(REG_BILL_EFFECT_MONTH);
     		td7.appendChild(grad3);
     		tr.appendChild(td7);
     		
     		
      		var td8 = document.createElement("TD");
     		var grad3 = document.createTextNode(REG_BILL_EFFECT_YEAR);
     		td8.appendChild(grad3);
     		tr.appendChild(td8);
     	
     		tlist.appendChild(tr);

     		seq++;
     	}
     	}
     	else{
     		 var iframe=document.getElementById("tblList");
              iframe.focus();
     		 if(navigator.appName.indexOf('Microsoft')!=-1)
                  iframe.innerHTML="<tr><td align=center colspan=9>There is No Data to Display</td></tr>";
              else
                  iframe.innerText="There is No Date to Display";
              iframe.innerHTML="<tr><td align=center colspan=9>There is No Data to Display</td></tr>";
     	}
     	   document.hrm_pay_da_rate.Add.disabled=false;
     	   document.hrm_pay_da_rate.Update.disabled=true;
     	   document.hrm_pay_da_rate.Delete.disabled=true;
     	   document.hrm_pay_da_rate.Validate.disabled=true;

     }
         
            
            
 function callServer(command,param)
 {
	  
       var da_slno=document.hrm_pay_da_rate.da_slno.value;
       var board_pro=document.hrm_pay_da_rate.board_pro.value;
       var board_pro_date=document.hrm_pay_da_rate.board_pro_date.value;
       var da_rate=document.hrm_pay_da_rate.da_rate.value;
       var date_from=document.hrm_pay_da_rate.date_from.value;
       var date_to=document.hrm_pay_da_rate.date_to.value;
       var billyear=document.hrm_pay_da_rate.billyear.value;
       var billmonth=document.hrm_pay_da_rate.billmonth.value;
       var remarks=document.hrm_pay_da_rate.remarks.value;
      var accno=document.hrm_pay_da_rate.cmbAcc_UnitCode.value;
       
        var url="";
        
       
       if(command=="Add")
        {     
    	 
    	   if(!nullCheck())
    	   {
    	        return false;
    	   }
    	   
    	    else        
//    	       if(!check_date())
//    	       {
//    	      
//    	           return false;
//    	       }
    	   	
                    	 url="../../../../hrm_pay_da_rate_local?command=Add&board_pro=" + board_pro+"&board_pro_date="+board_pro_date+"&da_rate="+da_rate+"&date_from="+date_from+"&date_to="+date_to;
                    	 url=url+"&billyear="+billyear+"&billmonth="+billmonth+"&remarks="+remarks+"&da_slno="+da_slno+"&accno="+accno;
                   // alert(url);
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }
                   
                    
        
        else if(command=="Update")
        {
        	   //alert("update");
        	 if(!nullCheck())
      	   {
      	        return false;
      	   }
      	   
      	    else        
//      	       if(!check_date())
//      	       {
//      	      
//      	           return false;
//      	       }
      	    	url="../../../../hrm_pay_da_rate_local?command=Update&board_pro=" + board_pro+"&board_pro_date="+board_pro_date+"&da_rate="+da_rate+"&date_from="+date_from+"&date_to="+date_to;
       	 url=url+"&billyear="+billyear+"&billmonth="+billmonth+"&remarks="+remarks+"&da_slno="+da_slno+"&accno="+accno;
                    	//  url="../../../../hrm_pay_da_rate_local?command=Update&da_slno="+da_slno+"&board_pro=" + board_pro+"&board_pro_date="+board_pro_date+"&da_rate="+da_rate+"&date_from="+date_from+"&date_to="+date_to;
                    	// alert(url);
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        
        
        else if(command=="Delete")
        	
        {  
             
        	url="../../../../hrm_pay_da_rate_local?command=Delete&board_pro=" + board_pro+"&board_pro_date="+board_pro_date+"&da_rate="+da_rate+"&date_from="+date_from+"&date_to="+date_to;
          	 url=url+"&billyear="+billyear+"&billmonth="+billmonth+"&remarks="+remarks+"&da_slno="+da_slno+"&accno="+accno;
      
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="Get")
        {               
                          url="../../../../hrm_pay_da_rate_local?command=Get&accno="+accno;
                         
                          seq=0;  
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
            	viewResponse(req);
            	
            }   
                    req.send(null);
        }
        else if(command=="Validate")
        {               
        	 
        	url="../../../../hrm_pay_da_rate_local?command=Validate&board_pro=" + board_pro+"&board_pro_date="+board_pro_date+"&da_rate="+da_rate+"&date_from="+date_from+"&date_to="+date_to;
         	 url=url+"&billyear="+billyear+"&billmonth="+billmonth+"&remarks="+remarks+"&da_slno="+da_slno+"&accno="+accno;
        	
                         //alert(url);
                          seq=0;  
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
            	processResponse(req);
            	
            }   
                    req.send(null);
        }
        else if(command=="Print")
        {        
        	  var output=document.hrm_pay_da_rate.output.value;  
                          url="../../../../hrm_pay_da_rate?command=report&output="+output;
                        
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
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


 function viewDetails(id,accno)
 {
	
	 var jid=document.getElementById("id"+id).value;
	 var accno=document.hrm_pay_da_rate.cmbAcc_UnitCode.value;
	 url="../../../../hrm_pay_da_rate_local?command=edit&da_slno="+jid+"&accno="+accno;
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
	 		
	 		var da_slno= response.getElementsByTagName("da_slno")[0].firstChild.nodeValue;
     		var board_pro = response.getElementsByTagName("board_pro")[0].firstChild.nodeValue;
     		var board_pro_date = response.getElementsByTagName("board_pro_date")[0].firstChild.nodeValue;
     		var da_rate = response.getElementsByTagName("da_rate")[0].firstChild.nodeValue;
     		var date_from = response.getElementsByTagName("date_from")[0].firstChild.nodeValue;
     		var date_to = response.getElementsByTagName("date_to")[0].firstChild.nodeValue;
     		var PROCESS_FLOW_ID=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
     		var REG_BILL_EFFECT_MONTH=response.getElementsByTagName("REG_BILL_EFFECT_MONTH")[0].firstChild.nodeValue;
     		var REG_BILL_EFFECT_YEAR=response.getElementsByTagName("REG_BILL_EFFECT_YEAR")[0].firstChild.nodeValue;
     		var remarks=response.getElementsByTagName("remarks")[0].firstChild.nodeValue;
	
     			document.hrm_pay_da_rate.da_slno.value=da_slno;
	 		
	 		document.hrm_pay_da_rate.board_pro.value=board_pro;
	 		document.hrm_pay_da_rate.board_pro_date.value=board_pro_date;
	 		document.hrm_pay_da_rate.da_rate.value=da_rate;
	 		document.hrm_pay_da_rate.date_from.value=date_from;
	 		document.hrm_pay_da_rate.date_to.value=date_to;
	 		//alert(remarks);
	 		document.hrm_pay_da_rate.billyear.value=REG_BILL_EFFECT_YEAR;
	 	    document.hrm_pay_da_rate.billmonth.value=REG_BILL_EFFECT_MONTH;
	 	    document.hrm_pay_da_rate.remarks.value=remarks;
	 		 		
	 	
	 		document.hrm_pay_da_rate.Add.disabled=true;
	 	   document.hrm_pay_da_rate.Update.disabled=false;
	 	   document.hrm_pay_da_rate.Delete.disabled=false;
	 	   if(PROCESS_FLOW_ID=='FR'){
	 		  document.hrm_pay_da_rate.Validate.disabled=true;
	 		  document.hrm_pay_da_rate.Update.disabled=true;
		 	   document.hrm_pay_da_rate.Delete.disabled=true;
	 	   }
	 	   else{
	 		  document.hrm_pay_da_rate.Validate.disabled=false;
	 		 document.hrm_pay_da_rate.Update.disabled=false;   
	 		 document.hrm_pay_da_rate.Delete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }


 function numbersonly1(e, t) {
		var unicode = e.charCode ? e.charCode : e.keyCode;
		if (unicode == 13) {
			try {
				t.blur();
			} catch (e) {
			}

			return true;

		}
		if (unicode != 8 && unicode != 9) {
			
			
			if (unicode < 48 || unicode > 57)

				return false
			
		}
		
	}
 function check_date()
 {

     var board_pro_date=new Date(document.hrm_pay_da_rate.board_pro_date.value);
     var date_to=new Date(document.hrm_pay_da_rate.date_to.value);
     var date_from=new Date(document.hrm_pay_da_rate.date_from.value);
     if(date_from>=board_pro_date)
     {
         if(date_to>board_pro_date)
         {
             if(date_to>date_from)
             {
           
                 return true;
             }
             else
             {
                 alert("Mismatch in From Date and To Date ");
                 return false;
             }
            
         }
         else
         {
             alert("Mismatch in Board Proceeding  Date and To Date");
             return false;
         }
        
     }
     else
     {
         alert("Mismatch in From Date and Board Proceeding Date ");
         return false;
     }

        
    
 }

 


 
 function spl_char(field) 
 {
 	var txtvalue;
 	var i;
 	txtvalue = new String(field.value);
 	i = (txtvalue.indexOf("'") + txtvalue.indexOf('"'));
 	i = (i + txtvalue.indexOf("<") + txtvalue.indexOf('>') + txtvalue.indexOf('%'));
 	i = (i + txtvalue.indexOf("&") + txtvalue.indexOf("#") + txtvalue.indexOf("("));
 	i = (i + txtvalue.indexOf("+") + txtvalue.indexOf(")") + txtvalue.indexOf("@"));
 	i = (i + txtvalue.indexOf("~") + txtvalue.indexOf("`") + txtvalue.indexOf("!"));
 	i = (i + txtvalue.indexOf("^") + txtvalue.indexOf("*") + txtvalue.indexOf("="));
 	i = (i + txtvalue.indexOf("|") + txtvalue.indexOf(";") + txtvalue.indexOf("$"));
 	i = (i + txtvalue.indexOf(",") + txtvalue.indexOf("?"));
 	i = (i + txtvalue.indexOf("[") + txtvalue.indexOf("]"));
 	i = (i + txtvalue.indexOf("{") + txtvalue.indexOf("}"));
 	
 	if (i != -26) 
 	{
 		alert("Special character(s) are not allowed");
 		field.value="";
 		field.focus();
 		return false; 
 	}
 	else 
 	{
 		return true;
 	}
 }
