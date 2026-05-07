var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
function getTransport(){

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

function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("pro_year").value=year;
	 loadMonth();
	 
}

function loadMonth()
{
	//alert("hai");
	var sales_year=document.hrm_emp_pay_It.pro_year.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
   // var sales_year=document.hrm_emp_pay_It.pro_year.value;
     var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>=0;i--)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}
function nullCheck()
{

	 if (document.hrm_emp_pay_It.pro_year.value!=4) {
		alert("Enter Valid Year");
		return false;
	}

	 else if(document.getElementById("emp_id").value=="")
	 {
		 alert("Enter Employee ID");
		 return false;
	 }

	else(document.hrm_emp_pay_It.smonth.selectedIndex == 0) 
	{
		alert("Select Month");
		return false;
	}
	 document.hrm_emp_pay_It.submit();
	 return true;
	 }
function getemployee()
{
	
//document.getElementById("emp_id").innerHTML="";
	
	var off_id=document.getElementById("txtOffId").value;
	var pro_year=document.getElementById("pro_year").value;
	var smonth=document.getElementById("smonth").value;
    
	url = "../../../../hrm_pay_emp_It_state?command=Getemp&pro_year="+ pro_year + "&smonth=" + smonth+ "&off_id=" + off_id;
	alert(url);
	 var req=getTransport();
     req.open("GET",url,true);        
     req.onreadystatechange=function()
     {
    	 if(req.readyState == 4)
    	 {
    		if(req.status == 200)
    		{
    		
    			
    			response=req.responseXML.getElementsByTagName("response")[0];
    			 command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
    			 flag=response.getElementsByTagName("status")[0].firstChild.nodeValue;
    			
    			if(command=="Getemp")
    			{
    				if(flag == "success")
    				{
    					var item=document.getElementById("emp_id");
    					var len=response.getElementsByTagName("count").length;
    					
    					for(var i=0;i<=len;i++)
    					{
    						var SLNO=response.getElementsByTagName("SLNO")[i].firstChild.nodeValue;
    						var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
    						
    						var opt=document.createElement("option");
    						var text= document.createTextNode(EMPLOYEE_ID);
    						opt.setAttribute("value", SLNO);
    						opt.appendChild(text);
    						item.appendChild(opt);
    					}
    				}
    				else if(flag == "failure")
    				{
    					alert("employee does not have record");
    				}
    			}
    		}
    	 }
     
     };
     req.send(null);
}

function take_year()
{
	var yr=document.getElementById('pro_year').value;
	 var dt=new Date();
	 var year=dt.getFullYear();
	 if(yr=="")
	 {
		 alert("Please Enter Year");
		 document.getElementById('pro_year').focus();
		 document.getElementById('smonth').selectedIndex=0;
		 return false;

	 }
	 else if((yr<1960) || (yr>year))
	 {
		 alert("Please Enter Valid year");
		 document.getElementById('pro_year').value="";
		 document.getElementById('smonth').selectedIndex=0;
		 return false;
	 }
	 getStatusId1();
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



function clear1() {

	location.reload(true);	

}



