
var ssss=" ";var seq = 0;
PAY_ELEMENT_ID = new Array();
PAY_ELEMENT_NAME = new Array();
PROCESS_YEAR = new Array();
PROCESS_MONTH = new Array();
VOUCHER_NO = new Array();
VOUC_DATE = new Array();
LTA_CODE=new Array();
AMOUNT_RECOVERED =new Array();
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

	var proYear=document.Hrm_LTA_Manual_delete.pro_Year.value;
	
	var length=proYear.length;
	
	var ProMonth=document.getElementById("ProMonth");
	var child=ProMonth.childNodes;
	   for(var c=child.length-1;c>=1;c--)
	   {
		   ProMonth.removeChild(child[c]);
	   }
	
	   
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
  
     
     
    if(proYear!=year){
    	       month=12;
    	    
    }
       
    
    if(proYear>2011)
    {
       if(proYear != 2012)
          {
	         for(i=month-1;i>=0;i--)
	           {
			        var opt =document.createElement("option"); 
			        var text=document.createTextNode(monthNames[i]);
			        
			        opt.setAttribute("value",i+1);
			        opt.appendChild(text);
			        ProMonth.appendChild(opt);
	       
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
			         ProMonth.appendChild(opt);
		          }
	       
	         }
  
        }
    }
    document.getElementById("ProMonth").value="";
}
function getemp_details()
{
	var val=nullcheck();
	if(val==true)
		{
	        var req=getTransport();
			var emp_id=document.getElementById("emp_id").value;
			url="../../../../Hrm_LTA_Manual_delete?command=getemp_details&emp_id="+emp_id;
			//alert(url);
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		        { 	  
		    	   newResponse(req);
		        };
		       req.send(null); 
		}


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
	  
  
	//var acUnitID=document.getElementById("acUnitID").value;
	var emp_id=document.getElementById("emp_id").value;
	var pro_Year=document.getElementById("pro_Year").value;
	var ProMonth=document.getElementById("ProMonth").value;
	var ltaCode=document.getElementById("ltaCode").value;
	var elementID=document.getElementById("elementID").value;
	var journal_amt=document.getElementById("journal_amt").value;
	
	 url="../../../../Hrm_LTA_Manual_delete?command="+cmd+"&emp_id="+emp_id+"&pro_Year="+pro_Year+"&ProMonth="+ProMonth+"&ltaCode="+ltaCode;
	 url=url+"&elementID="+elementID+"&journal_amt="+journal_amt

	//alert(url);
	  var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResp(req);
	    };
	    req.send(null);
  }

}

function processResp(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="Delete")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		              if(flag=="success")
		            	  {
		            	     alert("Sucessfully Deleted");
		            	    // getdata();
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


//********************************** Get Response From Servlet *****************************************************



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
	 var len = baseresponse.getElementsByTagName("count").length;
	 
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
	var len = baseresponse.getElementsByTagName("count").length;
	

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
  		
  		    var EMPLOYEE_ID=baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
  		    var designation=baseresponse.getElementsByTagName("designation")[i].firstChild.nodeValue;
  		    var empname=baseresponse.getElementsByTagName("empname")[i].firstChild.nodeValue;
  		    
  		    var sub=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
  		    PAY_ELEMENT_NAME[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
  		    PROCESS_YEAR[i]=baseresponse.getElementsByTagName("PROCESS_YEAR")[i].firstChild.nodeValue;
  		    PROCESS_MONTH[i]=baseresponse.getElementsByTagName("PROCESS_MONTH")[i].firstChild.nodeValue;
  		    LTA_CODE[i]=baseresponse.getElementsByTagName("LTA_CODE")[i].firstChild.nodeValue;
  		    PAY_ELEMENT_ID[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
  		    PAY_ELEMENT_NAME[i]=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
  		    AMOUNT_RECOVERED[i]=baseresponse.getElementsByTagName("AMOUNT_RECOVERED")[i].firstChild.nodeValue;
	    	REMARKS[i]=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	    	//var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
	    	 
	    	
	    	document.getElementById("emp_name").value=empname;
	    	document.getElementById("emp_desig").value=designation;
	    	ssss=sub;
	    	//PAY_ELEMENT_ID[i]=sub;
	    	//ssss=sub;
	    	
	    	 var ss=monthNames[PROCESS_MONTH[i]-1];
	    	 var tr=document.createElement("tr");
	 
	    	
	    	
	    		   // var tr=document.createElement("tr");
			    	var td=document.createElement("td");
			    	var txtnode=document.createTextNode("Edit");
			    	var anchr=document.createElement("a");
			    	anchr.setAttribute("href", "#");
			    	anchr.setAttribute("onclick", "editFunction("+i+")");
			    	anchr.appendChild(txtnode);
			    	td.appendChild(anchr);
			    	tr.appendChild(td);
				
	    	
				//var tr=document.createElement("tr");
			  	var td=document.createElement("td");
			  	td.innerHTML=PROCESS_YEAR[i]+" - "+ss;
			  	tr.appendChild(td);
			  	
			  	
			  	
			  	/*var td=document.createElement("td");
			  	td.innerHTML=VOUCHER_NO[i]+" - "+VOUC_DATE[i];
			  	td.setAttribute("align", "center");
			  	tr.appendChild(td);*/
			  	
			  	
			  	
			  	var td=document.createElement("td");
			  	td.innerHTML=PAY_ELEMENT_ID[i]+ " - " + PAY_ELEMENT_NAME[i];
			  	tr.appendChild(td);
			  	
			  	
			  	
			  
			  	var td=document.createElement("td");
			  	td.innerHTML=AMOUNT_RECOVERED[i]+".00";
			  	td.setAttribute("align", "right");
			  	tr.appendChild(td);
			  	
			  /*	var td=document.createElement("td");
			  	td.innerHTML=MODE_OF_RECOVERY[i];
				td.setAttribute("align", "center");
			  	tr.appendChild(td);*/
			  	
			  	var td=document.createElement("td");
			  	td.innerHTML=REMARKS[i];
			  	tr.appendChild(td);
			  	
			  	tlist.appendChild(tr);
		  //	i++;
		  	}
  	
		  }
	  
	}
}


function editFunction(i)
{
	
	document.getElementById("ltaCode").value=LTA_CODE[i];
	//alert(PROCESS_YEAR[i])
	document.getElementById("pro_Year").value=PROCESS_YEAR[i];
	loadMonth();
	document.getElementById("ProMonth").value=PROCESS_MONTH[i];
	document.getElementById("elementID").value=PAY_ELEMENT_ID[i];
	get_pay_ele();
	document.getElementById("journal_amt").value=AMOUNT_RECOVERED[i];
	document.getElementById("detailsOfRecovery").value=REMARKS[i];
	document.getElementById("cmdDelete").disabled=false;
    ssss=PAY_ELEMENT_ID[i];
}
function nullcheck()
{
	
    if(document.getElementById("emp_id").value==0 || document.getElementById("emp_id").value==null)
	 {
	    alert("Please Enter Employee Id ");
	    document.getElementById("emp_id").focus();
	    return false;
	 }
	
	return true;
	
}

function clear()
{
	document.getElementById("emp_id").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("emp_desig").value="";
	document.getElementById("pro_Year").selectedIndex=0;
	document.getElementById("ProMonth").selectedIndex=0;
	document.getElementById("ltaCode").selectedIndex=0;
	document.getElementById("elementID").selectedIndex=0;
	document.getElementById("journal_amt").value="";
	document.getElementById("detailsOfRecovery").value="";
	var tlist = document.getElementById("grid1");

	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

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