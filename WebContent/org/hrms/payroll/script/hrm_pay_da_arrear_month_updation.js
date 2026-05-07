var NO_OF_M =0;
var PAY_PROCESS_YEAR=0;
var PAY_PROCESS_MONTH=0;

//*************************************** Request **********************************************************************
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

//****************************************** Commands ******************************************************************
function callServer(cmd)
{
	if(cmd=="GET")
	{
		   var office_id=document.getElementById("cmbOffice_code").value;	
		   
		   var url="../../../../hrm_pay_da_arrear_month_updation?command=getdetails&office_id="+office_id;
		 // alert(url);

		   var req=getTransport();
	 	    req.open("POST",url,true);
	 	    req.onreadystatechange=function()
	 	    {
	 	        processResponse(req);
	 	    };
	 	    req.send(null);
	}
	if(cmd=="GET1")
	{
			var office_id=document.getElementById("cmbOffice_code").value;	
		   var url="../../../../hrm_pay_da_arrear_month_updation?command=getdetails1&office_id="+office_id;
//		  alert(url);

		   var req=getTransport();
	 	    req.open("POST",url,true);
	 	    req.onreadystatechange=function()
	 	    {
	 	        processResponse(req);
	 	    };
	 	    req.send(null);
	}
	else if(cmd=="Add")
	{
		var office_id=document.getElementById("cmbOffice_code").value;	
		var unit_id=document.getElementById("cmbAcc_UnitCode").value;	
		var da_slno=document.getElementById("da_slno").value;
		var da_rate=document.getElementById("da_rate").value;
		var date_from=document.getElementById("date_from").value;
		var date_to=document.getElementById("date_to").value;
		var monthfrom=0;
		var year=0;
		var monthto=0;
		var nomonth=0;
		var len=document.getElementById("damonth").childNodes.length;

		for(var i=0;i<len;i++)
		{
			 
			 try
			 {
			if(document.getElementById("month_"+i).checked==true)
			{
				//alert(i);
				nomonth=parseInt(nomonth)+1;
				if(monthfrom==0)
					monthfrom=document.getElementById("month_"+i).value;				
			}
			 }
			 catch(e)
			 {
			 }
			
		}
		
//		alert(len);
		for(var i=len-1;i>=0;i--)
		{
			//alert("month_"+i);
			 try
			 {
			if(document.getElementById("month_"+i).checked==true)
			{
				//nomonth=parseInt(nomonth)+1;
				if(monthto==0)
					monthto=document.getElementById("month_"+i).value;				
			}
			 }
			 catch(e)
			 {
			 }
		}
		var arr=new Array();
		arr=date_from.split("/");
		year=arr[2];
		var url="../../../../hrm_pay_da_arrear_month_updation?command=add&da_slno="+da_slno+"&da_rate="+da_rate+"&office_id="+office_id+"&unit_id="+unit_id+"&monthfrom="+monthfrom+"&year="+year+"&monthto="+monthto+"&nomonth="+nomonth;
		  
//alert(url);
		   var req=getTransport();
	 	    req.open("POST",url,true);
	 	    req.onreadystatechange=function()
	 	    {
	 	        processResponse(req);
	 	    };
	 	    req.send(null);
		
	}
	else if(cmd=="Validate")
	{
		var office_id=document.getElementById("cmbOffice_code").value;	
		var unit_id=document.getElementById("cmbAcc_UnitCode").value;	
		var da_slno=document.getElementById("da_slno").value;
		var da_rate=document.getElementById("da_rate").value;
		var date_from=document.getElementById("date_from").value;
		var date_to=document.getElementById("date_to").value;
		var monthfrom=0;
		var year=0;
		var monthto=0;
		var nomonth=0;
		var len=document.getElementById("damonth").childNodes.length;

		for(var i=0;i<len;i++)
		{
			 
			 try
			 {
			if(document.getElementById("month_"+i).checked==true)
			{
				//alert(i);
				nomonth=parseInt(nomonth)+1;
				if(monthfrom==0)
					monthfrom=document.getElementById("month_"+i).value;				
			}
			 }
			 catch(e)
			 {
			 }
			
		}
		
		//alert(len);
		for(var i=len-1;i>=0;i--)
		{
			//alert("month_"+i);
			 try
			 {
			if(document.getElementById("month_"+i).checked==true)
			{
				//nomonth=parseInt(nomonth)+1;
				if(monthto==0)
					monthto=document.getElementById("month_"+i).value;				
			}
			 }
			 catch(e)
			 {
			 }
		}
		var arr=new Array();
		arr=date_from.split("/");
		year=arr[2];
		var url="../../../../hrm_pay_da_arrear_month_updation?command=validate&da_slno="+da_slno+"&da_rate="+da_rate+"&office_id="+office_id+"&unit_id="+unit_id+"&monthfrom="+monthfrom+"&year="+year+"&monthto="+monthto+"&nomonth="+nomonth;
		  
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

//****************************************** Response ******************************************************************
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              if(command=="getdetails"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		  var DA_RATE_SLNO=baseresponse.getElementsByTagName("DA_RATE_SLNO")[0].firstChild.nodeValue;
	            		  var BP_NO=baseresponse.getElementsByTagName("BP_NO")[0].firstChild.nodeValue;
	            		  var BP_DATE=baseresponse.getElementsByTagName("BP_DATE")[0].firstChild.nodeValue;
	            		  var DA_RATE=baseresponse.getElementsByTagName("DA_RATE")[0].firstChild.nodeValue;
	            		  var DATE_EFFECTIVE_FROM=baseresponse.getElementsByTagName("DATE_EFFECTIVE_FROM")[0].firstChild.nodeValue;
	            		  var DATE_EFFECTIVE_TO=baseresponse.getElementsByTagName("DATE_EFFECTIVE_TO")[0].firstChild.nodeValue;
	            		  var NO_OF_MONTHS=baseresponse.getElementsByTagName("NO_OF_MONTHS")[0].firstChild.nodeValue;
	            		  var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	            		  document.getElementById("da_slno").value=DA_RATE_SLNO;
	            		  document.getElementById("board_pro").value=BP_NO;
	            		  document.getElementById("board_pro_date").value=BP_DATE;
	            		  document.getElementById("da_rate").value=DA_RATE;
	            		  document.getElementById("date_from").value=DATE_EFFECTIVE_FROM;
	            		  document.getElementById("date_to").value=DATE_EFFECTIVE_TO;
	            		  
	            		  var month=new Array("January","February","March","April","May","June","July","August","September","October","November","December");
	            		  var smonth=new Array();
	            		  var emonth=new Array();
	            		  var year="";
	            		
	            		  var tot_month="";
	            		  smonth=DATE_EFFECTIVE_FROM.split("/");
	            		  var startmonth=smonth[1];
	            		  
	            		  emonth=BP_DATE.split("/");
	            	
	            		  var endmonth=emonth[1];
	            		  
	            		  
	            		  
	            		  if(emonth[0]<20)
	            			  endmonth= parseInt(emonth[1])-1;
	            		
	            		
	            		  if(parseInt(emonth[0])<20)
	            			  {
            			      
	            			  if(NO_OF_MONTHS==0)
		            			  NO_OF_MONTHS=parseInt(endmonth);
		            		  else		            			  
		            			  NO_OF_MONTHS=parseInt(startmonth)+parseInt(NO_OF_MONTHS)-1;
 
	            			  }
	            		  else
	            			  {
	            			 
	            			  	if(NO_OF_MONTHS==0)
	            			  		NO_OF_MONTHS=parseInt(endmonth)-1;
	            			  	else
	            			  		NO_OF_MONTHS=parseInt(startmonth)+parseInt(NO_OF_MONTHS)-1;
	            			  }	            		
	            		  var tableid=document.getElementById("damonth");
	            		  var j=0;
	            		  for(var i=startmonth;i<=endmonth;i++)
	            		  {
	            			  var p=document.createElement("p");
	            			  tableid.appendChild(p);
	            			  var input=document.createElement("input");
	            			  input.setAttribute("type", "checkbox");
	            			  input.setAttribute("name", "no_of_month");
	            			  input.setAttribute("id", "month_"+j);
	            			  input.setAttribute("value", i);
	            			  input.setAttribute("onclick", "check_month("+i+","+j+")");
	            			  var text=document.createTextNode(month[parseInt(i)-1]+"-"+smonth[2]);
	            			  tableid.appendChild(input);
	            			  tableid.appendChild(text);
	            			  if(PROCESS_FLOW_ID=="FR")
	            			  {
	            				  document.getElementById("month_"+j).disabled=true;
	            			  }
	            			  j++;
	            		  }
	            		  j=0;
//	            		  alert(NO_OF_MONTHS);
//	            		  alert(startmonth);
	            		  for(var i=startmonth;i<=NO_OF_MONTHS;i++)
	            		  {
//	            			  alert("month_"+j);
	            			  document.getElementById("month_"+j).checked=true;
	            			 j++;
	            		  }
	            		  
	            		  if(PROCESS_FLOW_ID=="NO")
            			  {
            				  document.getElementById("Add").disabled=false;
            				  document.getElementById("Validate").disabled=true;
            			  }
	            		  else if(PROCESS_FLOW_ID=="FR")
	            		  {
            				  document.getElementById("Add").disabled=true;
            				  document.getElementById("Validate").disabled=true;  
            				  alert("Record Validated");
	            		  }
	            		  else
	            		  {
	            			  document.getElementById("Add").disabled=true;
            				  document.getElementById("Validate").disabled=false;
	            		  }
	            		  
	            		  PAY_PROCESS_YEAR=baseresponse.getElementsByTagName("PAY_PROCESS_YEAR")[0].firstChild.nodeValue;
	            		  PAY_PROCESS_MONTH=baseresponse.getElementsByTagName("PAY_PROCESS_MONTH")[0].firstChild.nodeValue;
	            		  
//	            		  alert(PAY_PROCESS_YEAR);
	            		  
	            	  }
	            	  else
	            	  {
	            		  alert("Please Update DA RATE ");
	            	  }
	              }
	              
	              
	              else if(command=="getdetails1"){
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		  var DA_RATE_SLNO=baseresponse.getElementsByTagName("DA_RATE_SLNO")[0].firstChild.nodeValue;
	            		  var BP_NO=baseresponse.getElementsByTagName("BP_NO")[0].firstChild.nodeValue;
	            		  var BP_DATE=baseresponse.getElementsByTagName("BP_DATE")[0].firstChild.nodeValue;
	            		  var DA_RATE=baseresponse.getElementsByTagName("DA_RATE")[0].firstChild.nodeValue;
	            		  var DATE_EFFECTIVE_FROM=baseresponse.getElementsByTagName("DATE_EFFECTIVE_FROM")[0].firstChild.nodeValue;
	            		  var DATE_EFFECTIVE_TO=baseresponse.getElementsByTagName("DATE_EFFECTIVE_TO")[0].firstChild.nodeValue;
	            		  var NO_OF_MONTHS=baseresponse.getElementsByTagName("NO_OF_MONTHS")[0].firstChild.nodeValue;
	            		  var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	            		  var DA_DRAWN_PERCENT=baseresponse.getElementsByTagName("DA_DRAWN_PERCENT")[0].firstChild.nodeValue;
	            		  document.getElementById("da_slno").value=DA_RATE_SLNO;
	            		  document.getElementById("board_pro").value=BP_NO;
	            		  document.getElementById("board_pro_date").value=BP_DATE;
	            		  document.getElementById("da_rate").value=DA_RATE;
	            		  document.getElementById("date_from").value=DATE_EFFECTIVE_FROM;
	            		  document.getElementById("date_to").value=DATE_EFFECTIVE_TO;
	            		  document.getElementById("da_drawn_rate").value=DA_DRAWN_PERCENT;
	            		  
	            		  var month=new Array("January","February","March","April","May","June","July","August","September","October","November","December");
	            		  var smonth=new Array();
	            		  var emonth=new Array();
	            		  var year="";
	            		
	            		  var tot_month="";
                          smonth=DATE_EFFECTIVE_FROM.split("/");
                          var startmonth=smonth[1];
                         
//                          emonth=BP_DATE.split("/");
//                          var endmonth=emonth[1];
                         
//                          if(NO_OF_MONTHS==0)
//                              NO_OF_MONTHS=parseInt(endmonth)-1;
                          NO_OF_M=NO_OF_MONTHS;
//                          alert(startmonth);
//                          alert(NO_OF_M);
                          var tableid=document.getElementById("damonth");
                          var j=0;
                       
//                              alert("alert endmonth-->"+startmonth);
                          while(NO_OF_MONTHS>j)
                              {
                              j++;
                              var p=document.createElement("p");
                              tableid.appendChild(p);
                             
                              var text=document.createTextNode(month[parseInt(startmonth)-1]+"-"+smonth[2]);
                              startmonth=parseInt(startmonth)+1;
                              tableid.appendChild(text);
                              }

	            		 
	            		  
	            	  }
	            
	              }
	              else if(command=="add"){
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		  alert("Record Added Successfully");
	            		  javascript:location.reload(true);
	            	  }
	            	  else
	            		  alert("Submit failure");
	            	  
	              }
	              else if(command=="validate"){
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		  javascript:location.reload(true);
	            	  }
	            	  else
	            		  alert("Submit failure");
	            	  
	              }
		}
	}
}
//*************************************************************** DA ARREAR BILL CALCULATION ************************************



function loadMonth()
{
	
	var sales_year=document.getElementById("eff_year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	sales_year=parseInt(sales_year);
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=parseInt(month)+1;
    year=parseInt(year);
    var sales_year=document.getElementById("eff_year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("eff_month");
    var child=sales_month.childNodes;
    for(var c=child.length-1;c>0;c--)
    {
        sales_month.removeChild(child[c]);
    }
    if(sales_year>year)
    {
    	alert("year is should be "+year+" or less than "+year);
    }
    else
    {
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
//    alert(year);
//    alert(month);

   
   if(year==sales_year)
   {
	   month=month-1;
	   for(i=month;i>=0;i--)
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
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
   }
    }
    document.getElementById("eff_month").selectedIndex=0;
   
    callServer('GET1');
    getPayProcess();
   document.getElementById("bo").style.display='none';
}

//********************************************* GET PROCESS ID ********************************************************************

function getPayProcess()
{
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../hrm_pay_da_arrear_month_updation?command=procid&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
	//alert(url);
	xmlhttp.open("POST", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("pro_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>0;c--)
		   {
			   bank.removeChild(child[c]);
		   }
		if (xmlhttp.readyState == 4) {
			if (xmlhttp.status == 200) {
				 var i=0;
	 	    var responsee="";
	 	  responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
				var bank_id = responsee.getElementsByTagName("pay").length;
				if (command1 == "PAY_PROCESS_ID") {
					if (flag1 == 'success') {
						var value=responsee.getElementsByTagName("pay").length;
	                  var option=document.createElement("OPTION");
	                 for(var i=0;i<value;i++)
	                  {
	                      var id=responsee.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	                      var name=responsee.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	                      var option=document.createElement("OPTION");
	                        option.text=id+"-"+name;
	                        option.value=id;
	                        try
	                        {
	                       	 bank.add(option);
	                        }
	                        catch(errorObject)
	                        {
	                       	 bank.add(option,null);
	                        }
	                  }
					}else if(flag1 == 'notexist'){
						//alert("Data Not Found");
					} else {
						//alert("Failure in loading values");
					}
				} 
			}
		}
	};
	xmlhttp.send(null);

}
//***************************************************** CALCULATE DA ARREAR BILL PROCESSING ******************************************



function da_processing()
{
	document.getElementById("pop1").style.display='';
	document.getElementById("popup").style.display='';
	
	
	
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
      
      var da_slno=document.getElementById("da_slno").value; 
      var pro_id=document.getElementById("pro_id").value; 
  
	var xmlhttp=getTransport();
	
	
	
	if(NO_OF_M == 0)
	{
		alert("Please Update Arrear Month");
	}
	else
	{
	url = "../../../../hrm_pay_da_arrear_month_updation?command=calc&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id+"&da_slno="+da_slno+"&pro_id="+pro_id;
	//alert(url);
	xmlhttp.open("POST", url, true);
	xmlhttp.onreadystatechange=function()
	{
	
		if (xmlhttp.readyState == 4) 
		{
			if (xmlhttp.status == 200) 
			{
				document.getElementById('pop1').style.display='none';
				var i=0;
			 	var responsee="";
			 	responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
				alert("DA Arrear Bill Processing Calculation Succeeded");
			
			}
		}
	};
	xmlhttp.send(null);
	}

}


function check_month(mon,j)
{

	 var month=new Array("January","February","March","April","May","June","July","August","September","October","November","December");
	

	 mon=parseInt(mon);
	 PAY_PROCESS_MONTH=parseInt(PAY_PROCESS_MONTH);
	if(PAY_PROCESS_MONTH<mon)
	{
		alert("Please Freeze "+month[mon-1]+" Month Regular Bill Process Id");
		document.getElementById("month_"+j).checked=false;
		
	
	}
	else
	{
		
	}
	
}