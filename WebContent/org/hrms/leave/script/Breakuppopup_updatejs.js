var xmlhttp;var seq=0;var common="",mn,yr,v;
var req;
var arrStr="";


function callparentwin()
{
	
	
	try
	{
      var table=document.getElementById('tlist').rows.length;
	//var len =table.rows.length;
	//alert("len is "+table);
	loadvalue(table);
	}
	catch(rrr)
	{
		//alert(rrr);
	}

}

function loadvalue(empid) 
{
	
	try
	{
		
	common = empid;
	var emp_id = document.getElementById(empid);
	var rcells = emp_id.cells;
	
	document.Leave_cutoff_details_Frm_popup_update.slno.value = rcells.item(0).lastChild.value;
	
	//document.Leave_cutoff_details_Frm_popup_update.noofdaysavail.value = rcells.item(1).firstChild.nodeValue;
	
	document.Leave_cutoff_details_Frm_popup_update.fromdate.value = rcells.item(1).firstChild.nodeValue;
	document.Leave_cutoff_details_Frm_popup_update.noofdays.value = rcells.item(2).firstChild.nodeValue;
	document.Leave_cutoff_details_Frm_popup_update.todate.value = rcells.item(3).firstChild.nodeValue;	
	
	document.Leave_cutoff_details_Frm_popup_update.sanprono.value = rcells.item(2).lastChild.value;
	
	document.Leave_cutoff_details_Frm_popup_update.sanprodate.value = rcells.item(1).lastChild.value;
	
	document.Leave_cutoff_details_Frm_popup_update.sanofficeid.value = rcells.item(4).lastChild.value;
	document.Leave_cutoff_details_Frm_popup_update.remarks1.value = rcells.item(4).firstChild.nodeValue;
	}
	catch(e)
	{
		//alert(e);
	}

}


function Exit()
{
    window.close();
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

var response;



function stateChanged()
{

	  var tlist=document.getElementById("tlist");
	  try{
	  tlist.innerHTML="";
	 // alert("ff");
	  tlist.innerText="";
	  }
	  catch(e){
	  }
	var cc=response.getElementsByTagName("slno").length;
	for ( var i=0;i<cc;i++)
	{
	    
	try
	{
	
	    var slno = response.getElementsByTagName("slno")[i].firstChild.nodeValue;	    
	    var AVAILED_SOFAR = response.getElementsByTagName("AVAILED_SOFAR")[i].firstChild.nodeValue;
 		var fromdate = response.getElementsByTagName("fromdate")[i].firstChild.nodeValue;
 		if (fromdate=="null")
 			fromdate="";
 			
 		var noofdays = response.getElementsByTagName("noofdays")[i].firstChild.nodeValue;
 		if(noofdays=="null")
 			noofdays="";
 		
       	var todate = response.getElementsByTagName("todate")[i].firstChild.nodeValue;
       	if(todate=="null")
       	   todate="";   
       	
		var sanprono = response.getElementsByTagName("sanprono")[i].firstChild.nodeValue;
		var sanprodate = response.getElementsByTagName("sanprodate")[i].firstChild.nodeValue;
		var sanofficeid = response.getElementsByTagName("sanofficeid")[i].firstChild.nodeValue;
		var remarks1 = response.getElementsByTagName("remarks1")[i].firstChild.nodeValue;	
		if (remarks1=="null")
			remarks1="";

		var view = response.getElementsByTagName("process_flow_id")[i].firstChild.nodeValue;
	

		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
		   var vali = document.createTextNode("Validated");
           td.appendChild(vali);
           
		} 
		else 
		{

			var url = "javascript:loadvalue('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);			
			
		}
                   //alert(slno+"sanprono" +sanprono);
					var td1=document.createElement("TEXT");
		 
					 td1.type = "text";
					 td1.name = "sanprono";
					 td1.id = "sanprono";
					 td1.value = slno;	
					 td.appendChild(td1);
					 tr.appendChild(td);
                
         
                   // var td2=document.createElement("TD");
                   // var noofdaysavail=document.createTextNode(AVAILED_SOFAR);
                    //noofdaysavail.type="text";
                    //noofdaysavail.name="noofdaysavail";
                    //noofdaysavail.id="noofdaysavail";
                   // td2.appendChild(noofdaysavail);
                    
                   
                    
                    
                    var td3=document.createElement("TD");
                    var fromdate=document.createTextNode(fromdate);
                    fromdate.type="text";
                    fromdate.name="fromdate";
                    fromdate.id="fromdate";
                    td3.appendChild(fromdate);
                    
                    
                    
                     var sanprodt1 = document.createElement("TEXT");
           		     sanprodt1.type = "hidden";
           		     sanprodt1.name = "sanprd";
           		     sanprodt1.id = "sanprd";
           		     sanprodt1.value = sanprodate;		
           		     td3.appendChild(sanprodt1);
                     tr.appendChild(td3);
                    
                     
                    var td4=document.createElement("TD");
                    var noofdays=document.createTextNode(noofdays);
                    noofdays.type="text";
                    noofdays.name="noofdays";
                    noofdays.id="noofdays";
                    td4.appendChild(noofdays);             
                    tr.appendChild(td4);
                                     
                    var sanprono1 = document.createElement("TEXT");
                    sanprono1.type = "hidden";
                    sanprono1.name = "sanprono";
                    sanprono1.id = "sanprono";
                    sanprono1.value = sanprono;		
                    td4.appendChild(sanprono1);
                    tr.appendChild(td4);
                    
                    
                    
                    
                    var td5=document.createElement("TD");
                    var todate=document.createTextNode(todate);
                    todate.type="text";
                    todate.name="todate";
                    todate.id="todate";
                    td5.appendChild(todate);
                    tr.appendChild(td5);
                    
                    
                    var td6=document.createElement("TD");
                    var remarks1=document.createTextNode(remarks1);
                    remarks1.type="text";
                    remarks1.name="remarks1";
                    remarks1.id="remarks1";
                    td6.appendChild(remarks1);
                    
            		var sanprooff1 = document.createElement("TEXT");
             		sanprooff1.type = "hidden";
             		sanprooff1.name = "sanprdoffid";
             		sanprooff1.id = "sanprdoffid";
             		sanprooff1.value = sanofficeid;		
            		td6.appendChild(sanprooff1);           		 
            		tr.appendChild(td6);
            		 
            		 tlist.appendChild(tr);             
                     seq++;           
	}
	catch(eeee)
	{
		//alert(eeee);
		
	} 
	}
	
	
}
                    /*var td5=document.createElement("TD");
                    var sanprono=document.createTextNode();
                    td5.appendChild(sanprono);
                    tr.appendChild(td5);
                    
                    var td6=document.createElement("TD");
                    var sanprodate=document.createTextNode(sanprodate);
                    td6.appendChild(sanprodate);
                    tr.appendChild(td6);
                    
                    var td7=document.createElement("TD");
                    var sanofficeid=document.createTextNode(sanofficeid);
                    td7.appendChild(sanofficeid);
                    tr.appendChild(td7);*/
                    
   
function deleteRow(tableID) 
{
    try 
    {
    	
    var table = document.getElementById(tableID);
    var rowCount = table.rows.length;

    for(var i=0; i<rowCount; i++) 
    {
        var row = table.rows[i];
        var chkbox = row.cells[0].childNodes[0];
        if(null != chkbox && true == chkbox.checked) 
        {
            table.deleteRow(i);
            rowCount--;
            i--;
        }

    }
    }
    catch(e) 
    {
        //alert(e);
    }
}
function clear1()
{
	
        document.Leave_cutoff_details_Frm_popup_update.slno.value="";     
        document.Leave_cutoff_details_Frm_popup_update.fromdate.value="";
        document.Leave_cutoff_details_Frm_popup_update.noofdays.value="";
        document.Leave_cutoff_details_Frm_popup_update.todate.value="";
        document.Leave_cutoff_details_Frm_popup_update.sanprono.value="";
        document.Leave_cutoff_details_Frm_popup_update.sanprodate.value="";
        document.Leave_cutoff_details_Frm_popup_update.sanofficeid.value="";
        document.Leave_cutoff_details_Frm_popup_update.remarks1.value="";
            
}

function clear2()
{
	
        document.Leave_cutoff_details_Frm_popup_update.slno.value="";     
        document.Leave_cutoff_details_Frm_popup_update.fromdate.value="";
        document.Leave_cutoff_details_Frm_popup_update.noofdays.value="";
        document.Leave_cutoff_details_Frm_popup_update.todate.value="";
        document.Leave_cutoff_details_Frm_popup_update.sanprono.value="";
        document.Leave_cutoff_details_Frm_popup_update.sanprodate.value="";
        document.Leave_cutoff_details_Frm_popup_update.sanofficeid.value="";
        document.Leave_cutoff_details_Frm_popup_update.remarks1.value="";
        window.opener.document.Leave_cutoff_details_Frm.noofdaysavd.value="";
        window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
        window.opener.document.Leave_cutoff_details_Frm.emp_name.value="";
        window.opener.document.Leave_cutoff_details_Frm.desg_name.value="";
            
}





function todatechecked()
{
	 
	var s;

	s=(document.Leave_cutoff_details_Frm_popup_update.fromdate.value).split("/");


if(document.Leave_cutoff_details_Frm_popup_update.fromdate.value.length==10)
{

     var one_day=1000*60*60*24*parseInt(document.Leave_cutoff_details_Frm_popup_update.noofdays.value);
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
    	document.Leave_cutoff_details_Frm_popup_update.todate.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
}

}
/*function updatedb()
{
	var slno=document.Leave_cutoff_details_Frm_popup_update.slno.value;
	//	var noofdaysavail=document.getElementById("noofdaysavail").value;
		var fromdate=document.getElementById("fromdate").value;
		var noofdays=document.getElementById("noofdays").value;
		var todate=document.getElementById("todate").value;
		var sanprono=document.getElementById("sanprono").value;
		var sanprodate=document.getElementById("sanprodate").value;
		var sanofficeid=document.getElementById("sanofficeid").value;
		var remarks1=document.getElementById("remarks1").value;
		
		//var cod= window.opener.document.Leave_cutoff_details_Frm.cod.value;
		var txtEmployeeid= window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value;
		var leave_type= window.opener.document.Leave_cutoff_details_Frm.leave_type.value;				
		var noofdaysavd= window.opener.document.Leave_cutoff_details_Frm.noofdaysavd.value;
	 
	     var currRow = document.getElementById("tlist").rows.length;
	     var other_amount=0;
	    
	     alert(noofdaysavd);
         for(i=0;i<currRow;i++)
         {
      // alert(document.getElementById("tlist").rows[i].cells.item(2).firstChild.nodeValue);
      /// alert(document.getElementById("tlist").rows[i].cells.item(0).lastChild.value);
        	 if(document.Leave_cutoff_details_Frm_popup_update.slno.value != document.getElementById("tlist").rows[i].cells.item(0).lastChild.value)
        	 {
        	alert(other_amount)	; 
                   other_amount=parseInt(other_amount)+parseInt(document.getElementById("tlist").rows[i].cells.item(2).firstChild.nodeValue);
        	 }
        	 else
        	 {
        		 alert("else");
        		 other_amount=parseInt(document.getElementById("noofdays").value);
        	 }
         }
         alert("add"+other_amount);
         if((other_amount)!=noofdaysavd)
         {
        	 alert("Your Entry is Mismatched with No of days Availed");
        	 clear1();		        	 
        	 return false;
        	 
         }
         				         
            url="../../../../Breakuppopupserv?command=Update&slno="+slno+"&fromdate="+fromdate+"&noofdays="+noofdays+"&todate="+todate+"&sanprono="+sanprono+"&sanprodate="+sanprodate+"&sanofficeid="+sanofficeid+"&remarks1="+remarks1+"&txtEmployeeid="+txtEmployeeid+"&leave_type="+leave_type+"&noofdaysavd="+noofdaysavd;
alert("url="+url);
            var req=getTransport();
            req.open("GET",url,true);        
            req.onreadystatechange=function()
            {
               processResponse(req);
            };   
            req.send(null);
}*/

function callServer(command,param)
{
		
	//alert("update call");
	try
	{
		
	            var slno=document.Leave_cutoff_details_Frm_popup_update.slno.value;
			//	var noofdaysavail=document.getElementById("noofdaysavail").value;
				var fromdate=document.getElementById("fromdate").value;
				var noofdays=document.getElementById("noofdays").value;
				var todate=document.getElementById("todate").value;
				var sanprono=document.getElementById("sanprono").value;
				var sanprodate=document.getElementById("sanprodate").value;
				var sanofficeid=document.getElementById("sanofficeid").value;
				var remarks1=document.getElementById("remarks1").value;
				
				//var cod= window.opener.document.Leave_cutoff_details_Frm.cod.value;
				var txtEmployeeid= window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value;
				var leave_type= window.opener.document.Leave_cutoff_details_Frm.leave_type.value;				
				var noofdaysavd= window.opener.document.Leave_cutoff_details_Frm.noofdaysavd.value;
				
				//alert(noofdaysavd);
				
				var url="";
	}
	catch(gg)
	{
		//alert(gg);
	}
				
				
				 
				 if(command=="Update")
			     {
					 
					   var currRow = document.getElementById("tlist").rows.length;
					     var other_amount=0;
					    
					    // alert(noofdaysavd);
				         for(i=0;i<currRow;i++)
				         {
				      // alert(document.getElementById("tlist").rows[i].cells.item(2).firstChild.nodeValue);
				      /// alert(document.getElementById("tlist").rows[i].cells.item(0).lastChild.value);
				        	 if(document.Leave_cutoff_details_Frm_popup_update.slno.value != document.getElementById("tlist").rows[i].cells.item(0).lastChild.value)
				        	 {
				        	//alert(other_amount)	; 
				                   other_amount=parseInt(other_amount)+parseInt(document.getElementById("tlist").rows[i].cells.item(2).firstChild.nodeValue);
				        	 }
				        	 else
				        	 {
				        		// alert("else");
				        		 other_amount=parseInt(document.getElementById("noofdays").value);
				        	 }
				         }
				        // alert("add"+other_amount);
				         if((other_amount)!=noofdaysavd)
				         {
				        	 alert("Your Entry is Mismatched with No of days Availed");
				        	 clear1();		        	 
				        	 return false;
				        	 
				         }
				         				         
				            url="../../../../Breakuppopupserv?command=Update&slno="+slno+"&fromdate="+fromdate+"&noofdays="+noofdays+"&todate="+todate+"&sanprono="+sanprono+"&sanprodate="+sanprodate+"&sanofficeid="+sanofficeid+"&remarks1="+remarks1+"&txtEmployeeid="+txtEmployeeid+"&leave_type="+leave_type+"&noofdaysavd="+noofdaysavd;
				//alert("url="+url);
				            var req=getTransport();
				            req.open("GET",url,true);        
				            req.onreadystatechange=function()
				            {
				               processResponse(req);
				            };   
				            req.send(null);
					 
			     }
				 else if(command=="Delete")
		        {  
		        	       url="../../../../Breakuppopupserv?command=Delete&slno="+slno+"&leave_type="+leave_type+"&txtEmployeeid="+txtEmployeeid;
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
					
					// alert("get inside after update");
					 var emp_id;
					 emp_id=window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value;
					 var leave_type= window.opener.document.Leave_cutoff_details_Frm.leave_type.value;
					 
					 url="../../../../Breakuppopupserv?command=Get&emp_id="+emp_id+"&leave_type="+leave_type;
					 //alert(url);
					 var req=getTransport();
					 req.open("GET",url,true); 
					 seq = 0;
					 req.onreadystatechange=function()
					 {
						 viewResponse(req);
					 };   
					 req.send(null);

				 }

}
function viewResponse(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)
        {   
        	response=req.responseXML.getElementsByTagName("response")[0];
            stateChanged();
            statusflag=true;
          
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

function updateResponse(response)
{
	 

	   var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;	 
	 //alert("res="+response.getElementsByTagName("status")[0].firstChild.nodeValue);
	if(res=="success")
	{
	    if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
		{
			alert("Record Updated Successfully"); alert("afterupdated");	
			clear1();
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
		clear1();
		callServer('Get','null');
		}
	}
	else
	{
		
		alert("Process failure");
	}
		
}

function viewDetails(id)
{
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../Breakuppopupserv?command=edit&"+jid;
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
	 		
	 		
	 		var noofdaysavail = response.getElementsByTagName("noofdaysavail")[i].firstChild.nodeValue;
			var fromdate = response.getElementsByTagName("fromdate")[i].firstChild.nodeValue;
	        var noofdays = response.getElementsByTagName("noofdays")[i].firstChild.nodeValue;
			var todate = response.getElementsByTagName("todate")[i].firstChild.nodeValue;
			var sanprono = response.getElementsByTagName("sanprono")[i].firstChild.nodeValue;
			var sanprodate = response.getElementsByTagName("sanprodate")[i].firstChild.nodeValue;
			var sanofficeid = response.getElementsByTagName("sanofficeid")[i].firstChild.nodeValue;
			var remarks1 = response.getElementsByTagName("remarks1")[i].firstChild.nodeValue;		
			//var view = response.getElementsByTagName("process_flow_id")[i].firstChild.nodeValue;

	 		
	 		document.Leave_cutoff_details_Frm_popup_update.noofdaysavail.value=noofdaysavail;
	 		document.Leave_cutoff_details_Frm_popup_update.fromdate.value=fromdate;
	 		document.Leave_cutoff_details_Frm_popup_update.noofdays.value=noofdays;
	 		document.Leave_cutoff_details_Frm_popup_update.todate.value=todate;
	 		document.Leave_cutoff_details_Frm_popup_update.sanprono.value=sanprono;
	 		document.Leave_cutoff_details_Frm_popup_update.sanprodate.value=sanprodate;
	 		document.Leave_cutoff_details_Frm_popup_update.sanofficeid.value=sanofficeid;
	 		document.Leave_cutoff_details_Frm_popup_update.remarks1.value=remarks1;
	 	
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
}
function nullCheck()
{
if((document.Leave_cutoff_details_Frm_popup_update.noofdaysavail.value==""))
{
alert("Enter the No of Days avail ");
}

else if(document.Leave_cutoff_details_Frm_popup_update.fromdate.value=="")
{
alert("Enter the From Date");
}

else if(document.Leave_cutoff_details_Frm_popup_update.noofdays.value=="")
{
alert("Enter the No of Days");
}

else if(document.Leave_cutoff_details_Frm_popup_update.todate.value=="")
{
alert("Enter the To Date");
}

else if(document.Leave_cutoff_details_Frm_popup_update.sanprono.value=="")
{
alert("Enter the Sanction Proceeding No");
}

else if(document.Leave_cutoff_details_Frm_popup_update.sanprodate.value=="")
{
alert("Enter the Sanction Proceeding Date");
}

else if(document.Leave_cutoff_details_Frm_popup_update.sanofficeid.value=="")
{
alert("Enter the Sanction Proceeding office id");
}


else if(document.Leave_cutoff_details_Frm_popup_update.remarks1.value=="")
{
alert("Enter the Remarks");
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
function getCurrentYear() 
{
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

