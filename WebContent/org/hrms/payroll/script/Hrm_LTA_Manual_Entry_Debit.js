var ssss=" ";var seq = 0;
PAY_ELEMENT_ID = new Array();
PAY_ELEMENT_NAME = new Array();
AC_YEAR = new Array();
AC_MONTH = new Array();
VOUCHER_NO = new Array();
VOUC_DATE = new Array();
HBA_CODE=new Array();
JOURNAl_AMT =new Array();
MODE_OF_RECOVERY = new Array();
REMARKS = new Array();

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

var monthNames = new Array("Jan","Feb","March","April","May","June","July","Aug","Sep","Oct","Nov","Dec");
function loadMonth()
{

	var acYear=document.Hrm_LTA_Manual_Entry_Credit.acYear.value;
	
	var length=acYear.length;
	
	var acMonth=document.getElementById("acMonth");
	var child=acMonth.childNodes;
	   for(var c=child.length-1;c>=1;c--)
	   {
	       acMonth.removeChild(child[c]);
	   }
	
	   
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
  
     
     
    if(acYear!=year){
    	       month=12;
    	    
    }
       
    
    if(acYear>2011)
    {
       if(acYear != 2012)
          {
	         for(i=month-1;i>=0;i--)
	           {
			        var opt =document.createElement("option"); 
			        var text=document.createTextNode(monthNames[i]);
			        
			        opt.setAttribute("value",i+1);
			        opt.appendChild(text);
			        acMonth.appendChild(opt);
	       
	            }
	 
           }
    else
       {
	     for(i=month-2;i>=0;i--)
	       {
			    if(month>8 && i>=8)
			     {
			         var opt =document.createElement("option"); 
			         var text=document.createTextNode(monthNames[i]);
			        
			         opt.setAttribute("value",i+1);
			         opt.appendChild(text);
			         acMonth.appendChild(opt);
		          }
	       
	         }
  
        }
    }
    document.getElementById("acMonth").value="";
}

function get_pay_ele()
{
	
	var req=getTransport();
	var ltaCode=document.getElementById("ltaCode").value;
	document.getElementById("elementID").innerHTML="";
	url="../../../../Hrm_LTA_Manual_Entry_Debit?command=get_pay_ele&ltaCode="+ltaCode;
	//alert(url);
    req.open("POST",url,true);
    req.onreadystatechange=function()
        { 	  
  	       newResponseproc(req);
        };
       req.send(null); 

}


function newResponseproc(req)
{
	
	 if(req.readyState==4)
	    {
	        if(req.status==200)
	        {
	        	//alert(req.responseText)
	        	 var response=req.responseXML.getElementsByTagName("response")[0];
	        	  
	        	 
	        	  
	        	  command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
	        	  var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        	
              	if(command=="get_pay_ele")
              	{
              
              		if(flag=="success")
              		{
              			

	                     var count=response.getElementsByTagName("count");
	                     var itemcombo=document.getElementById("elementID");
	                     
	                     var option=document.createElement("OPTION");
	                     option.text="--Select Pay Element ID--";
	                     option.value="0";
	                     try
	                     {
	                    	 itemcombo.add(option);
	                     }catch(errorObject)
	                     {
	                    	 itemcombo.add(option,null);
	                     }
	                     
	    
	                     for(var i=0;i<count.length;i++)
	                     {
	                    	 var tmpoption=count.item(i);
	                       
	                           
	                           var pay_id=tmpoption.getElementsByTagName("PAY_ELEMENT_ID")[0].firstChild.nodeValue;
	        	    	       var pay_desc=tmpoption.getElementsByTagName("PAY_ELEMENT_NAME")[0].firstChild.nodeValue;
	        	    	    	
	        	    	    	
	        	    	    	 var option=document.createElement("OPTION");
	                             option.text=pay_desc;
	                             option.value=pay_id;
	            
	                             try
	                             {
	                            	 itemcombo.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 itemcombo.add(option,null);
	                             }
	                        
	                     }
	                    
	                    document.getElementById("elementID").value=ssss;
              		}
              		
              	}
	        }
	    }
}



function  saveData(cmd)
{
  var val=nullcheck();
  if(val==true)
  {
	  
  
	var acUnitID=document.getElementById("acUnitID").value;
	var acOfficeID=document.getElementById("acOfficeID").value;
	var acYear=document.getElementById("acYear").value;
	var acMonth=document.getElementById("acMonth").value;
	var voucherNo=document.getElementById("voucherNo").value;
	var voucherDate=document.getElementById("voucherDate").value;
	var ltaCode=document.getElementById("ltaCode").value;
	var elementID=document.getElementById("elementID").value;
	var journal_amt=document.getElementById("journal_amt").value;
	var modeOfRecovery=document.getElementById("modeOfRecovery").value;
	var detailsOfRecovery=document.getElementById("detailsOfRecovery").value;
	
	 url="../../../../Hrm_LTA_Manual_Entry_Debit?command="+cmd+"&acUnitID="+acUnitID+"&acOfficeID="+acOfficeID+"&acYear="+acYear+"&acMonth="+acMonth;
	 url=url+"&voucherNo="+voucherNo+"&voucherDate="+voucherDate+"&ltaCode="+ltaCode;
	 url=url+"&elementID="+elementID+"&journal_amt="+journal_amt+"&modeOfRecovery="+modeOfRecovery+"&detailsOfRecovery="+detailsOfRecovery;
	//alert(url);
	  var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
  }

}
//********************************** Get Response From Servlet *****************************************************
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="Add")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	     alert("Sucessfully Added");
		            	     getdata();
		            	     clear();
		            	  }
		              else
	            	  {
	            	       alert("Failure to Insert Record");
	            	  }
	              }
	              
	              else if(command=="Update")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	     alert("Sucessfully Updated");
		            	     getdata();
		            	     clear();
		            	  }
		              else
	            	  {
	            	       alert("Failure to Update Record");
	            	  }
	              }
	              else if(command=="Validate")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	     alert("Sucessfully Validated");
		            	     getdata();
		            	     clear();
		            	  }
		              else
	            	  {
	            	       alert("Failure to Validate Record");
	            	  }
	              }
	              
	              else if(command=="Delete")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	     alert("Sucessfully Deleted");
		            	     getdata();
		            	     clear();
		            	  }
		              else
	            	  {
	            	       alert("Failure to Delete Record");
	            	  }
	              }
		}
	}
	
}

function getdata()
{

	var acUnitID=document.getElementById("acUnitID").value;
	var acOfficeID=document.getElementById("acOfficeID").value;
	url="../../../../Hrm_LTA_Manual_Entry_Debit?command=getdata&acUnitID="+acUnitID+"&acOfficeID="+acOfficeID;
	//alert(url)
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
        newResponse(req);
        
    };
    req.send(null);
  
}


function newResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{
			 baseresponse=req.responseXML.getElementsByTagName("response")[0];
             command = baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
            changepagesize();
    		changepage();
		}
	}
	
}



function changepagesize() {

	try 
	{
		document.getElementById("grid1").innerHTML = "";
	} catch (e) 
	{
		document.getElementById("grid1").innerTEXT = "";
	}
	 pagesize = document.getElementById("cmbpagination").value;
	 var len = baseresponse.getElementsByTagName("COUNT").length;
	 
	 var cmbpage = document.getElementById("cmbpage");

	try 
	{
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



function changepage() 
{

	var tlist = document.getElementById("grid1");

	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = baseresponse.getElementsByTagName("COUNT").length;
	

	if (len != 0) 
	{

	  if (baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue == "success")
		  {
	
		  var pageno = document.getElementById("cmbpage").value;
		 
			var ul = 0, ll = 0;

			ul = pageno * pagesize;
			
			ll = ul - pagesize;
			
  	for ( var i = ll; i < ul; i++) 
  	{
  		
  		    var sub=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
  		    PAY_ELEMENT_NAME[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
  		    AC_YEAR[i]=baseresponse.getElementsByTagName("AC_YEAR")[i].firstChild.nodeValue;
	    	AC_MONTH[i]=baseresponse.getElementsByTagName("AC_MONTH")[i].firstChild.nodeValue;
	    	HBA_CODE[i]=baseresponse.getElementsByTagName("LTA_CODE")[i].firstChild.nodeValue;
	    	VOUCHER_NO[i]=baseresponse.getElementsByTagName("VOUCHER_JOURNAL_NO")[i].firstChild.nodeValue;
	    	VOUC_DATE[i]=baseresponse.getElementsByTagName("VOUCHER_JOURNAL_DATE")[i].firstChild.nodeValue;
	    	JOURNAl_AMT[i]=baseresponse.getElementsByTagName("JOURNAL_AMOUNT")[i].firstChild.nodeValue;
	    	MODE_OF_RECOVERY[i]=baseresponse.getElementsByTagName("MODE_OF_RECOVERY")[i].firstChild.nodeValue;
	    	REMARKS[i]=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	    	var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	    	 
	    	PAY_ELEMENT_ID[i]=sub;
	    	ssss=sub;
	    	
	    	 var ss=monthNames[AC_MONTH[i]-1];
	    	 var tr=document.createElement("tr");
	 
	    	if(PROCESS_FLOW_ID=='FR')
	    		{

		    	  
	               var td=document.createElement("TD");
	               var va=document.createTextNode("validated");
	               td.style.color ='green';
	               td.appendChild(va);
	               tr.appendChild(td);
	    		}
	    	else
	    		{
	    	
	    		   // var tr=document.createElement("tr");
			    	var td=document.createElement("td");
			    	var txtnode=document.createTextNode("Edit");
			    	var anchr=document.createElement("a");
			    	anchr.setAttribute("href", "#");
			    	anchr.setAttribute("onclick", "editFunction("+i+")");
			    	anchr.appendChild(txtnode);
			    	td.appendChild(anchr);
			    	tr.appendChild(td);
				}
	    	
				//var tr=document.createElement("tr");
			  	var td=document.createElement("td");
			  	td.innerHTML=AC_YEAR[i]+" - "+ss;
			  	tr.appendChild(td);
			  	
			  	
			  	
			  	var td=document.createElement("td");
			  	td.innerHTML=VOUCHER_NO[i]+" - "+VOUC_DATE[i];
			  	td.setAttribute("align", "center");
			  	tr.appendChild(td);
			  	
			  	
			  	
			  	var td=document.createElement("td");
			  	td.innerHTML=PAY_ELEMENT_ID[i]+ " - " + PAY_ELEMENT_NAME[i];
			  	tr.appendChild(td);
			  	
			  	
			  	
			  
			  	var td=document.createElement("td");
			  	td.innerHTML=JOURNAl_AMT[i]+".00";
			  	td.setAttribute("align", "right");
			  	tr.appendChild(td);
			  	
			  	var td=document.createElement("td");
			  	td.innerHTML=MODE_OF_RECOVERY[i];
				td.setAttribute("align", "center");
			  	tr.appendChild(td);
			  	
			  	var td=document.createElement("td");
			  	td.innerHTML=REMARKS[i];
			  	tr.appendChild(td);
			  	
			  	tlist.appendChild(tr);
		  //	i++;
		  	}
  	
		  }
	  
	}
}
function loadDetails(baseresponse)
{
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	
	var tbody=document.getElementById("grid1");
	tbody.innerHTML="";
    if(flag=="success")
  	  {
    	
    	
    	
    	alert(COUNT)
    	var i=0;
    	while(COUNT.length>i)
    	{
    		var sub=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
    		PAY_ELEMENT_NAME[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
    		AC_YEAR[i]=baseresponse.getElementsByTagName("AC_YEAR")[i].firstChild.nodeValue;
	    	AC_MONTH[i]=baseresponse.getElementsByTagName("AC_MONTH")[i].firstChild.nodeValue;
	    	HBA_CODE[i]=baseresponse.getElementsByTagName("LTA_CODE")[i].firstChild.nodeValue;
	    	VOUCHER_NO[i]=baseresponse.getElementsByTagName("VOUCHER_JOURNAL_NO")[i].firstChild.nodeValue;
	    	VOUC_DATE[i]=baseresponse.getElementsByTagName("VOUCHER_JOURNAL_DATE")[i].firstChild.nodeValue;
	    	JOURNAl_AMT[i]=baseresponse.getElementsByTagName("JOURNAL_AMOUNT")[i].firstChild.nodeValue;
	    	MODE_OF_RECOVERY[i]=baseresponse.getElementsByTagName("MODE_OF_RECOVERY")[i].firstChild.nodeValue;
	    	REMARKS[i]=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	    	var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	    	 PAY_ELEMENT_ID[i]=sub;
	    	ssss=sub;
	    	alert(JOURNAl_AMT[i])
	    	var ss=monthNames[AC_MONTH[i]-1];
	    	
	    	
	    	if(PROCESS_FLOW_ID=='FR')
	    		{

         		 var tr=document.createElement("TR");
                 var td=document.createElement("TD");
                 var va=document.createTextNode("validated");
                 td.style.color ='green';
                 td.appendChild(va);
                 tr.appendChild(td);
	    		}
	    	else
	    		{
	    	
			    	var tr=document.createElement("tr");
			    	var td=document.createElement("td");
			    	var txtnode=document.createTextNode("Edit");
			    	var anchr=document.createElement("a");
			    	anchr.setAttribute("href", "#");
			    	anchr.setAttribute("onclick", "editFunction("+i+")");
			    	anchr.appendChild(txtnode);
			    	td.appendChild(anchr);
			    	tr.appendChild(td);
		    		}
    	
    	var td=document.createElement("td");
    	td.innerHTML=AC_YEAR[i]+" - "+ss;
    	tr.appendChild(td);
    	
    	
    	
    	var td=document.createElement("td");
    	td.innerHTML=VOUCHER_NO[i]+" - "+VOUC_DATE[i];
    	tr.appendChild(td);
    	
    	
    	
    	var td=document.createElement("td");
    	td.innerHTML=PAY_ELEMENT_ID[i]+ " - " + PAY_ELEMENT_NAME[i];
    	tr.appendChild(td);
    	
    	
    	
    
    	var td=document.createElement("td");
    	td.innerHTML=JOURNAl_AMT[i]+".00";
    	td.setAttribute(align,"right");
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=MODE_OF_RECOVERY[i];
    	tr.appendChild(td);
    	
    	var td=document.createElement("td");
    	td.innerHTML=REMARKS[i];
    	tr.appendChild(td);
    	
    	tbody.appendChild(tr);
    	i++;
    	}
    	
    	
  	  }
    else
    {
    	 alert("Failure to Load");
    	
    }



}

function editFunction(i)
{
	
	document.getElementById("acYear").value=AC_YEAR[i];
	loadMonth();
	document.getElementById("acMonth").value=AC_MONTH[i];
	document.getElementById("voucherNo").value=VOUCHER_NO[i];
	document.getElementById("voucherDate").value=VOUC_DATE[i];
	document.getElementById("ltaCode").value=HBA_CODE[i];
	get_pay_ele();
	//
	//alert(PAY_ELEMENT_ID[i])
	document.getElementById("elementID").value=PAY_ELEMENT_ID[i];
	document.getElementById("journal_amt").value=JOURNAl_AMT[i];
	document.getElementById("modeOfRecovery").value=MODE_OF_RECOVERY[i];
	document.getElementById("detailsOfRecovery").value=REMARKS[i];
	document.getElementById("cmdAdd").disabled=true;
	document.getElementById("cmdUpdate").disabled=false;
	document.getElementById("cmdvalidate").disabled=false;
	document.getElementById("cmdDelete").disabled=false;
    ssss=PAY_ELEMENT_ID[i];
}
function nullcheck()
{
	
    if(document.getElementById("acYear").selectedIndex==0)
	 {
	    alert("Please Select Accounting Year ");
	    return false;
	 }
	 else  if(document.getElementById("acMonth").selectedIndex==0)
	 {
		    alert("Please Select Accounting Month ");
		    return false;
	 }
	 else  if(document.getElementById("voucherNo").value==0  || document.getElementById("voucherNo").value==null)
	 {
		    alert("Please Enter Voucher No / Journal No ");
		    document.getElementById("voucherNo").focus();
		    return false;
	 }
	 else  if(document.getElementById("voucherDate").value==0  || document.getElementById("voucherDate").value==null)
	 {
		    alert("Please Enter Voucher / Journal Date ");
		    document.getElementById("voucherDate").focus();
		    return false;
	 }
	 else  if(document.getElementById("ltaCode").selectedIndex==0)
	 {
		    alert("Please Select LTA Code ");
		    return false;
	 }
	 else  if(document.getElementById("elementID").selectedIndex==0)
	 {
		    alert("Please Select Pay Element ID ");
		    return false;
	 }
	 else  if(document.getElementById("journal_amt").value==0  || document.getElementById("journal_amt").value==null)
	 {
		    alert("Please Enter Journal Amount");
		    document.getElementById("journal_amt").focus();
		    return false;
	 }
	 else  if(document.getElementById("modeOfRecovery").selectedIndex==0)
	 {
		    alert("Please Select Mode Of Recovery ");
		    return false;
	 }
	return true;
	
}


function dateseparator(e,t)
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

function check_dateformat(field)
{
	
	var arr=new Array();
	
	var field_value=field.value;
	field_value=field_value.trim();

	if(field_value=="")
	{
	}
	else
	{

		
	arr=field_value.split("/");
	
//	alert(arr.length);
	if(arr.length==3)
	{
		var ret=check_validdate(arr[0],arr[1],arr[2]);
		if(ret==false)
		{
			alert("Invalid Date.");
			field.value="";
			return false;
		}
		else
		{
			return true;
		}
	}
	else
	{
		alert("Date format Should be DD/MM/YYYY");
		field.value="";
		return false;
	}
	
	}
	
}


function check_validdate(Day,Mn,Yr){
    var DateVal = Mn + "/" + Day + "/" + Yr;
    var dt = new Date(DateVal);
    
    if(parseInt(Yr)<=1900 || parseInt(Yr)>2100)
	{
		return false;
	}
	else if(dt.getDate()!=Day)
	{
       return(false);
        
	}
    else if(dt.getMonth()!=Mn-1)
    {        
        return(false);
       
    }
    else if(dt.getFullYear()!=Yr)
    {
    	return(false);
    }
    else
    {
    	return true;
    }

 }
function clear()
{
	
	document.getElementById("acYear").value="";
	document.getElementById("acMonth").value="";
	document.getElementById("voucherNo").value="";
	document.getElementById("voucherDate").value="";
	document.getElementById("ltaCode").selectedIndex=0;;
	document.getElementById("elementID").selectedIndex=0;
	document.getElementById("journal_amt").value="";
	document.getElementById("modeOfRecovery").selectedIndex=0;
	document.getElementById("detailsOfRecovery").value="";
 

}
function numbersonly1(e,t)
{
     var unicode=e.charCode? e.charCode : e.keyCode;
     if(unicode==13)
      {
        try{t.blur();}catch(e){}
        return true;
      
      }
      if (unicode!=8 && unicode !=9  )
      {
          if (unicode<48||unicode>57 ) 
              return false; 
      }
}