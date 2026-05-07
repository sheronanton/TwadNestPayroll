var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");

/*function getTransport()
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
} */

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



function loadMonth()
{

	var sales_year=document.Emp_pay_slip.year.value;
	
	var length=sales_year.length;
	
	var sales_month=document.getElementById("eff_month");
	var child=sales_month.childNodes;
	   for(var c=child.length-1;c>1;c--)
	   {
	       sales_month.removeChild(child[c]);
	   }
	
	   
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
  
     
     
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
    if(sales_year>2011)
    {
       if(sales_year != 2012)
          {
	         for(i=month-1;i>=0;i--)
	           {
			        var opt =document.createElement("option"); 
			        var text=document.createTextNode(monthNames[i]);
			        
			        opt.setAttribute("value",i+1);
			        opt.appendChild(text);
			        sales_month.appendChild(opt);
	       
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
			         sales_month.appendChild(opt);
		          }
	       
	         }
  
        }
    }
    document.getElementById("eff_month").value="";
}


function validation()
{
	if(document.getElementById("year").selectedIndex == 0)
	{
		alert("Select the Year");
		return false;
	}
 else  if (document.getElementById("eff_month").selectedIndex == 0) 
    {
		alert("Select the Month");
		return false;
	}
	return true;
	

}
function processid()
{
	
	var val=validation();
	    if(val==true)
	         {					
					var eid=document.getElementById("eid").value;
					var year=document.getElementById("year").value;
					var eff_month=document.getElementById("eff_month").value;
					var output=document.getElementById("output").value;
					url="../../../../hrm_emp_pay_slip?command=getProcess&eid="+eid+"&year="+year+"&eff_month="+eff_month+"&output="+output;
					//alert(url);
					var req=getTransport();
				    req.open("POST",url,true);
				    req.onreadystatechange=function()
				        {
				  	  
				  	       newResponse(req);
				  	     var response=req.responseXML.getElementsByTagName("response")[0];
				  	  
				        };
				       req.send(null); 
	           }
}



function newResponse(req)
{
	
	 if(req.readyState==4)
	    {
	        if(req.status==200)
	        {
	        	  response=req.responseXML.getElementsByTagName("response")[0];
	        	  
	        	 // alert("response===>"+response);
	        	  
	        	  command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
	        	  var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        	
              	if(command=="getProcess")
              	{
              		//alert("command===>"+command);
              	//	alert("flag===>"+flag);
              		if(flag=="success")
              		{
              			
              			var PAY_PROCESS_STATUS_ID = response.getElementsByTagName("PAY_PROCESS_STATUS_ID")[0].firstChild.nodeValue;
              		  
              			if(PAY_PROCESS_STATUS_ID == 7)
              		    {
              				
              				document.Emp_pay_slip.submit();
              				
              		    }
              		    else
              		    {
              		    	
              		    	alert("Employee Pay Process Id Not Freezed");
              		    }
              		}
              		else if(flag=="failure")
              		{
              			//alert("Record Not Found For This Employee");
              			
              			var PAY_PROCESS_STATUS_ID = response.getElementsByTagName("PAY_PROCESS_STATUS_ID")[0].firstChild.nodeValue;
              		  
              			if(PAY_PROCESS_STATUS_ID == 7)
              		    {
              				
              				document.Emp_pay_slip.submit();
              				
              		    }
              		    else
              		    {
              		    	
              		    	alert("Employee Pay Process Id Not Freezed");
              		    }
              		}
              	}
		}
	}
}



