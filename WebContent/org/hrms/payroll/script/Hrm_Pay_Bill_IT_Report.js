var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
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




function loadMonth()
{
	
	var sales_year=document.hrm_pay_it_report.syear.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check Processing Year ");
	
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.hrm_pay_it_report.syear.value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year>year)
    {
    	alert("Processing Year Should be Less than or equal to Current Year");
    	document.hrm_pay_it_report.syear.value='';
    	 var child=sales_month.childNodes;
    	   for(var c=child.length-1;c>1;c--)
    	   {
    	       sales_month.removeChild(child[c]);
    	   }
    }
    else
    {
    	if(sales_year<year-5)
    	{
    		alert("Check Processing Year");
    		document.hrm_pay_it_report.syear.value='';
    		 var child=sales_month.childNodes;
    		   for(var c=child.length-1;c>0;c--)
    		   {
    		       sales_month.removeChild(child[c]);
    		   }
    }
    	else
    	{
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    var child=sales_month.childNodes;
   for(var c=child.length-1;c>0;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>month-7;i--)
    {
    	if(i>=0)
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
}





function getDetails(){

var offid=document.getElementById("txtOffId").value;
var year=document.getElementById("syear").value;
var month=document.getElementById("smonth").value;



var chkbill="";
 if(document.hrm_pay_it_report.billType.length > 0){
           
  for(i=0;i<document.hrm_pay_it_report.billType.length;i++) {
    if(document.hrm_pay_it_report.billType[i].checked==true)
         chkbill= chkbill+document.hrm_pay_it_report.billType[i].value +",";  
                         
       }
  }

 var urls="";
urls=urls+"&officeid="+offid.trim()+"&pyear="+year.trim()+"&pmonth="+month.trim()+"&chkbill="+chkbill;

       window.location="Hrm_Pay_IT_Rep_Det.jsp?"+urls;                 

}







