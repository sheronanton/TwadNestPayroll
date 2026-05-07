var xmlhttp;var seq=0;var common="",mn,yr,v;

var arrStr="";

var _Service_Period_Beg_Year=1966;
function callparentwin()
{
	       
         
	try
	{
      var table=document.getElementById('tlist').rows.length;
	
	loadvalue(table);
	}
	catch(rrr)
	{
		
	}

}


function loadvalue(empid) 
{
	try
	{
	common = empid;
	
	var myarray=new Array();
	//arrStr="";
	for(var n=0;n<empid;n++)
	{
		
		var emp_id = document.getElementById(n);
		var rcells = emp_id.cells;

		var fir=rcells.item(1).firstChild.nodeValue;
		        
		arrStr=arrStr+fir+",";
		var fir_h=rcells.item(1).lastChild.value;
		//alert ("fir_h="+ fir_h);
		       
		arrStr=arrStr+fir_h+",";
		var sec=rcells.item(2).firstChild.nodeValue;
		
		         
		arrStr=arrStr+sec+",";
		var sec_h=rcells.item(2).lastChild.value;
		         
		arrStr=arrStr+sec_h+",";
		var thr=rcells.item(3).firstChild.nodeValue;
		         
		arrStr=arrStr+thr+",";
		
		var fou=rcells.item(4).firstChild.nodeValue;
		        
		arrStr=arrStr+fou+",";
		var fiv=rcells.item(5).firstChild.nodeValue;
		         
		arrStr=arrStr+fiv+",";
		var thr_h=rcells.item(5).lastChild.value;
		        
		arrStr=arrStr+thr_h+",";
		
		arrStr=arrStr+"__";
		
	
	}
	//alert(arrStr);
	}
	catch(e)
	{
		//alert(e);
	}
	//alert(arrStr);
	
	var empidd=window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value;
	var lea=window.opener.document.Leave_cutoff_details_Frm.leavetypeid.value;
	var cod= window.opener.document.Leave_cutoff_details_Frm.cod.value;
	var off= window.opener.document.Leave_cutoff_details_Frm.txtOffId.value;
	var noofdayav= window.opener.document.Leave_cutoff_details_Frm.noofdaysavd.value;
//alert("old form value  "+noofdayav+" tmp_val  "+tmp_val);
	if(tmp_val==noofdayav)
		
	call('pass',empidd,lea,cod,arrStr,off,noofdayav);
	else
	{
		alert(" Your Entry is Mismatched with No of days Availed");
		location.reload(true);
		return false;
	}
	

}

function callvalue()
{
	 alert("call value");
	var txt1=document.getElementById("noofdaysavail").value;
	var txt2=document.getElementById("noofdays").value;

    if(txt2=txt1)
    {
    	(document.getElementById('noofdays').value = document.getElementById('noofdaysavail').value);
    }
	else
	{
		alert("No of days availed and no of days should be same");
	}
}

function Exit()
{
    window.close();
}

function getxmlhttpObject()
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

var tmp_val=0;
function stateChanged()
{
	
    var slno=document.getElementById("slno").value;
    var noofdaysavail=document.getElementById("noofdaysavail").value;
    var fromdate=document.getElementById("fromdate").value;
    var noofdays=document.getElementById("noofdays").value;
    var todate=document.getElementById("todate").value;
    var sanprono=document.getElementById("sanprono").value;
    var sanprodate=document.getElementById("sanprodate").value;
    var sanofficeid=document.getElementById("sanofficeid").value;
    var remarks1=document.getElementById("remarks1").value;
    var tlist=document.getElementById("tlist");
              
                   
                   
                    var tr=document.createElement("TR");
                    //alert(seq);
                    tr.id=seq;
                    
                    var td=document.createElement("TD");
                    var select1 = document.createElement("input");
                    select1.type = "checkbox";
                    select1.name = "select";
                    select1.id = "select";
        			td.appendChild(select1);			
        			tr.appendChild(td);
                   
                
         
                    var td2=document.createElement("TD");
                    var noofdaysavail_1=document.createTextNode(noofdaysavail);
                    noofdaysavail_1.type="text";
                    noofdaysavail_1.name="noofdaysavail";
                    noofdaysavail_1.id="noofdaysavail";
                    td2.appendChild(noofdaysavail_1);
                    tmp_val=parseInt(tmp_val)+parseInt(noofdaysavail);
                    
                    var sanprono1 = document.createElement("TEXT");
                    sanprono1.type = "hidden";
                    sanprono1.name = "sanprono";
                    sanprono1.id = "sanprono";
                    sanprono1.value = sanprono;		
                    td2.appendChild(sanprono1);
                    tr.appendChild(td2);
                    
                    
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
            		 
                     clear1();
                     
            		 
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
   
                    
                 
}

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
        alert(e);
    }
}
function clear1()
{
	

	    //window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
	   // window.opener.document.Leave_cutoff_details_Frm.cod.value="";
	    //window.opener.document.Leave_cutoff_details_Frm.leavetypeid.selectedIndex=0;
	
        document.Leave_cutoff_details_Frm_popup.slno.value="";
        document.Leave_cutoff_details_Frm_popup.noofdaysavail.value="";
        document.Leave_cutoff_details_Frm_popup.fromdate.value="";
        document.Leave_cutoff_details_Frm_popup.noofdays.value="";
        document.Leave_cutoff_details_Frm_popup.todate.value="";
        document.Leave_cutoff_details_Frm_popup.sanprono.value="";
        document.Leave_cutoff_details_Frm_popup.sanprodate.value="";
        document.Leave_cutoff_details_Frm_popup.sanofficeid.value="";
        document.Leave_cutoff_details_Frm_popup.remarks1.value="";
        
        
        window.opener.document.Leave_cutoff_details_Frm.cmdsubmit.disabled=true;
        window.opener.document.Leave_cutoff_details_Frm.CmdClear.disabled=false;
        window.opener.document.Leave_cutoff_details_Frm.exit.disabled=true;
        window.opener.document.Leave_cutoff_details_Frm.breakup.disabled=true;
     
             
}



function call(command,empidd,lea,cod,arrStr, off,noofdayav)
{
	//alert("calling pass "+noofdayav);
	
			xmlhttp=getxmlhttpObject();

			if(xmlhttp==null)
			{
	
	 
				alert("Your borwser doesnot support AJAX");
				return;
			}   
      
			try{
			var url="";
			if(command=="pass")
			{ 
 
				url="../../../../Leave_cutoff_details_serv?command=pass&empidd="+empidd+"&lea="+lea+
				"&cod="+cod+ "&arrStr="+arrStr+ "&off="+off+"&noofdayav="+noofdayav;
       //alert("pass "+url);
				xmlhttp.open("GET",url,true);
				xmlhttp.onreadystatechange=stateChanged1;
				xmlhttp.send(null);       
			}
			}
			catch(fff)
			{
				alert(fff);
			}
   
}

function todatechecked()
{
	 
	var s;

	s=(document.Leave_cutoff_details_Frm_popup.fromdate.value).split("/");


if(document.Leave_cutoff_details_Frm_popup.fromdate.value.length==10)
{

     var one_day=1000*60*60*24*parseInt(document.Leave_cutoff_details_Frm_popup.noofdays.value);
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
    	document.Leave_cutoff_details_Frm_popup.todate.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
}

}


function nullCheck()
{
if((document.Leave_cutoff_details_Frm_popup.noofdaysavail.value==""))
{
alert("Enter the No of Days avail ");
}

else if(document.Leave_cutoff_details_Frm_popup.fromdate.value=="")
{
alert("Enter the From Date");
}

else if(document.Leave_cutoff_details_Frm_popup.noofdays.value=="")
{
alert("Enter the No of Days");
}

else if(document.Leave_cutoff_details_Frm_popup.todate.value=="")
{
alert("Enter the To Date");
}

else if(document.Leave_cutoff_details_Frm_popup.sanprono.value=="")
{
alert("Enter the Sanction Proceeding No");
}

else if(document.Leave_cutoff_details_Frm_popup.sanprodate.value=="")
{
alert("Enter the Sanction Proceeding Date");
}

else if(document.Leave_cutoff_details_Frm_popup.sanofficeid.value=="")
{
alert("Enter the Sanction Proceeding office id");
}


else if(document.Leave_cutoff_details_Frm_popup.remarks1.value=="")
{
alert("Enter the Remarks");
}

}



function stateChanged1()
{
	if (xmlhttp.readyState == 4) 
	{
		if (xmlhttp.status == 200) 
		{
			response = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			if (command == "pass") 
			{
				if (flag == 'success') 
				{

                    alert("Record Inserted Successfully");
                   // clear1();
                    window.close();
                    if (window.opener && !window.opener.closed) 
                    {
                    	//alert("under success condition");
                    	window.opener.location.reload();
                    	window.opener.location.reload();
                    	
                       window.opener.document.Leave_cutoff_details_Frm.txtEmployeeid.value="";
                 	   window.opener.document.Leave_cutoff_details_Frm.cod.value="";
                 	   window.opener.document.Leave_cutoff_details_Frm.emp_name.value="";
                	   window.opener.document.Leave_cutoff_details_Frm.desg_name.value="";
                	   
                	   window.opener.document.Leave_cutoff_details_Frm.cmdsubmit.disabled=false;
                       window.opener.document.Leave_cutoff_details_Frm.CmdClear.disabled=false;
                       window.opener.document.Leave_cutoff_details_Frm.exit.disabled=false;
                       window.opener.document.Leave_cutoff_details_Frm.breakup.disabled=true;
                	                  	  
                    }

                   // window.opener.location.reload();
 				} 
				else 
				{

				
					alert("Failure in loading values");
				}

			} 

		}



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