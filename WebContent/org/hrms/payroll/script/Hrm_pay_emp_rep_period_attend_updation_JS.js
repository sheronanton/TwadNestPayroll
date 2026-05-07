var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var days;
var brk_days=new Array();
var com_id=0;
seq=0;
var checkkval=new Array();  
var newarray1= new Array();
var break_slno=new Array();
var pay_elements=new Array();
var GRADE_PAY_ID="";
var PAY_FIXATION_ID="";
var EFFECTIVE_FROM="";
var APPLICABLE_PAY_COMMSN="";
var PAY_BAND_ID="";
var element_type=new Array();
var payelement_list=new Array();
var array_value=new Array();
var pay_type=new Array();
var maximum="";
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
function getBreakup()
{
	try
	{
		document.getElementById("brkid").innerHTML="";
		document.getElementById("earn").innerHTML="";
	}
	catch(e)
	{
	}
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0)
	{
		
		alert("Enter Salary Year");
		//clear_rows();
	}
	else{
	//clear_rows();
	   

	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	//alert(txtEmployeeid);
	   var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=Breakup&employee="+txtEmployeeid+"&syear="+syear+"&smonth="+smonth;
       var req=getTransport();
       req.open("POST",url,true);
       req.onreadystatechange=function()
       { 
           GettingData(req);
       }
       req.send(null);
	}
	
}
function GettingData(req)
{
    if(req.readyState==4)
    {
      if(req.status==200)
       {    
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
           var tagCommand=baseResponse.getElementsByTagName("command")[0];
           var command=tagCommand.firstChild.nodeValue;
       
           var header=new Array("I.No of days pay claimed","a.No of days Present","b.No of days Leave with Full pay","c.No of days Leave with Half pay","II.No of days pay not claimed","d.No of days pay not claimed and to be processed as supplement(If any)","e.No of days of loss of pay(If any)","III.No of days of suspension with 50% subsitence allowance","IV.No of days of suspension with 75% subsistence allowance","Period wise total no of days");
        //   alert(header.length);
           var val=0;
           if(command=="Breakupno")
           {
        	   var breaklength=baseResponse.getElementsByTagName("breakupdetails").length;
        	   var nosallength=baseResponse.getElementsByTagName("nosalary_id").length;
               var nosal_id=baseResponse.getElementsByTagName("nosalary_id")[0].firstChild.nodeValue;        
               var nosal_desc=baseResponse.getElementsByTagName("nosalary_desc")[0].firstChild.nodeValue;        

               
               if(breaklength>0)
               {
        	   var tables=document.getElementById("earn");
               var row1=document.createElement("tr");
    
               var td1=document.createElement("td");
               td1.setAttribute("class", "tdH");
               var pay_id=document.createTextNode("Attendance Summary");
               td1.setAttribute("align", "center");
        
               td1.appendChild(pay_id);               
               row1.appendChild(td1);

               
               var wid=80/parseInt(breaklength);
              var cols=parseInt(breaklength)+2;
              col=parseInt(cols/2);
              var newtab=document.getElementById("brkid");
              for(var i=0;i<breaklength;i++)
              {    
            	 var ros=document.createElement("tr"); 
           	   	 var td=document.createElement("td");
                 td.setAttribute("class", "table");
                 var breakupno=baseResponse.getElementsByTagName("breakup")[i].firstChild.nodeValue;
                 var period=baseResponse.getElementsByTagName("period")[i].firstChild.nodeValue;        
                 var NO_OF_DAYS=baseResponse.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;
                 document.getElementById("tot_brk_days").value=parseInt(document.getElementById("tot_brk_days").value)+parseInt(NO_OF_DAYS);
                 
                 var text=document.createTextNode(breakupno+"-"+period);
                 td.appendChild(text);
                 td.setAttribute("align", "center");

                td.setAttribute("class", "tdH");
                 row1.appendChild(td);  
                 break_slno[i]=breakupno;
//                 alert(break_slno[i]);
                 var td1=document.createElement("td");
                 var text1=document.createTextNode(breakupno);
                 td1.appendChild(text1);
                 td1.setAttribute("align", "center");
                 td1.setAttribute("colspan", "4");
           //    td1.setAttribute("class", "table");         
                 ros.appendChild(td1);  
                 
                var td1=document.createElement("td");
                 var text1=document.createTextNode(period);
                 td1.appendChild(text1);
                 td1.setAttribute("align", "center");
                 td1.setAttribute("colspan", "3");
            //    td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1); 
                 
                 
                 var td1=document.createElement("td");
                 var text1=document.createTextNode(NO_OF_DAYS);
                 td1.appendChild(text1);
                 td1.setAttribute("align", "center");
                 td1.setAttribute("colspan", "3");
            //    td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1); 
                               
                 
//                 var td1=document.createElement("td");
//                 var pay=document.createElement("input");
//                 pay.setAttribute("type", "radio");
//                 pay.setAttribute("name", "brk_"+breakupno);
//                 pay.setAttribute("id", "brk_yes_"+breakupno);
//                
//                 td1.setAttribute("align", "center");  
//                 td1.setAttribute("colspan", "3");
//                 td1.appendChild(pay); 
//                 var text1=document.createTextNode("YES");
//                 td1.appendChild(text1);
//                 
//                 
//                 var pay1=document.createElement("input");
//                 pay1.setAttribute("type", "radio");
//                 pay1.setAttribute("name", "brk_"+breakupno);
//                 pay1.setAttribute("id", "brk_no_"+breakupno);   
//                 pay1.setAttribute("checked", "checked");
//                 td1.setAttribute("align", "center");   
//                 td1.appendChild(pay1); 
//                 var text2=document.createTextNode("NO");
//                 td1.appendChild(text2);
//                 
//                 
//                 td1.setAttribute("align", "center");        
//                 ros.appendChild(td1);
                 newtab.appendChild(ros);               
              }
             tables.appendChild(row1);
        	   
             var paylength=10;
             var num=0,ded=0;
         
             for(var j=0;j<paylength;j++)
             {
            	   tables="";
            	   var pay_id="";
            	   var pay_desc="";
            	   var pay_type="";
            	   pay_elements[j]=pay_id;
            	   element_type[j]=pay_type;
           
            		   tables=document.getElementById("earn");
                 	   var row=document.createElement("tr");
                 	  var td2=document.createElement("td");
                  
                  	
                      if(j==0 || j==4){
//                    	alert(j);  
                  	   try{
            	        	 td2.innerHTML=header[j];
            	         }
            	         catch(e){
            	        	 td2.innerText=header[j];
            	         }
                        td2.setAttribute("align", "left");
                       td2.setAttribute("class", "tdH");
                       td2.setAttribute("colspan", breaklength+1);
//                       td1.appendChild(pay);                   
                       row.appendChild(td2);
                       tables.appendChild(row);
                      }    
                      else {
                    	  if(j==7 || j==8){
                       	   try{
                 	        	 td2.innerHTML=header[j];
                 	         }
                 	         catch(e){
                 	        	 td2.innerText=header[j];
                 	         }
                          td2.setAttribute("align", "left");
                          td2.setAttribute("class", "tdH");
//                          td2.setAttribute("colspan", breaklength+1);
//                          td2.appendChild(pay);                   
                          row.appendChild(td2); 
                    	  }
                    	  else{
                   	   try{
             	        	 td2.innerHTML="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+header[j];
             	        	 td2.setAttribute("width","30%");
             	         }
             	         catch(e){
             	        	 td2.innerText="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+header[j];
             	        	 td2.setAttribute("width","30%");
             	         }
                   	         
                      td2.setAttribute("align", "left");
//                      td2.appendChild(pay);                   
                      row.appendChild(td2); 
                    	  }  
                    	  var colspan=70/breaklength;
                    	  colspan=parseInt(colspan);
                         for(var k=0;k<breaklength;k++)
                          {
                         	   var slno=baseResponse.getElementsByTagName("breakup")[k].firstChild.nodeValue;
                         	   
                         	   
                         	   
                         	   
                         	  var tds=document.createElement("td"); 
                        	  if(j==9){
                        		    
                         	       var field3=document.createElement("input");
                               	  field3.setAttribute("type", "text");                            
                                  field3.setAttribute("size", "5");  
                                  field3.setAttribute("value", "0");
                                  field3.setAttribute("name", "totdays_"+slno);
                                  field3.setAttribute("id", "totdays_"+slno);  
//                                  alert("totdays_"+slno);
                                  tds.setAttribute("width", colspan+"%");
                                  tds.appendChild(field3);  
                                  tds.setAttribute("align", "left");                            
                                  row.appendChild(tds);
                                 }
                        	  else{
                       	  var tb=document.createElement("table");
                       	  tb.setAttribute("width", "100%");
//                       	  tb.setAttribute("border", "1");
                       	  var rw=document.createElement("tr");
                       	  var td2=document.createElement("td");
                       	   		var txt=document.createTextNode("No of Days");
                       	   		td2.appendChild(txt);
                       	   		td2.setAttribute("width", "15%");
                       	   		rw.appendChild(td2);
                       	   		
                       	   	var td2=document.createElement("td");
                              var field=document.createElement("input");
                           	  field.setAttribute("type", "text");                            
                              field.setAttribute("size", "2");   
                              field.setAttribute("name", "noofdays_"+j+"_"+slno);
                              field.setAttribute("id", "noofdays_"+j+"_"+slno);  
                              field.setAttribute('onblur', 'Add_days()');
                             // alert('noofdays_'+j+'_'+slno);
                              td2.appendChild(field);  
                              td2.setAttribute("width", colspan+"%");
                              td2.setAttribute("align", "left");                            
                              
                              
                               
                              if(j==5){
                                  var combo=document.createElement("select"); 
                                  combo.setAttribute("name","nosalary_"+slno);
                                  combo.setAttribute("id","nosalary_"+slno);
//                                  combo.setAttribute("value", "select");
                                  combo.setAttribute('style', 'width:100px;margin:5px 0 5px 0');
                                  combo.options[0] = new Option("select no pay reason","");
                                  var m=1;
                                  for(i=0;i<nosallength;i++){
                                	 
                                	  var nosalary_id=baseResponse.getElementsByTagName("nosalary_id")[i].firstChild.nodeValue;
                                	  var nosalary_desc=baseResponse.getElementsByTagName("nosalary_desc")[i].firstChild.nodeValue;
                                  	combo.options[m] = new Option(nosalary_desc,nosalary_id);
                                  	m++;
                                  }
                                  td2.appendChild(combo);                      
                                  td2.setAttribute("align", "left");                            
                                 
                                  }
                              rw.appendChild(td2);
                              tb.appendChild(rw);
                              
                              
//                              var br1= document.createElement("br");
//                              td2.appendChild(br1);
                              
                              var rw=document.createElement("tr");
                           	  var td2=document.createElement("td");
                          	var txt=document.createTextNode("From Date    ");
                   	   		td2.appendChild(txt);
                   	   	td2.setAttribute("width", "15%")
               	   		rw.appendChild(td2);
               	   		
               	   	var td2=document.createElement("td");
                   	   		
                              var field2=document.createElement("input");
                              field2.setAttribute("type", "text");     
                              field2.setAttribute("size", "7");  
                              field2.setAttribute("name","from_"+j+"_"+slno);
                              field2.setAttribute("id","from_"+j+"_"+slno);
                              td2.appendChild(field2);                      
                              td2.setAttribute("align", "left");                            
                             
                              
                              var date1=document.createElement("img");
                              date1.setAttribute("src", "../../../../images/calendr3.gif");
                              date1.setAttribute("onclick", 'showCalendarControl(document.acting_arrangement.from_'+j+'_'+slno+')');
                              td2.appendChild(date1);
                              rw.appendChild(td2);
                              tb.appendChild(rw);
                             
                              var rw=document.createElement("tr");
                           	  var td2=document.createElement("td");
                          	var txt=document.createTextNode("To Date");
                   	   		td2.appendChild(txt);
                   	   	td2.setAttribute("width", "15%")
               	   		rw.appendChild(td2);
                   	 var td2=document.createElement("td");
                              var field3=document.createElement("input");
                              field3.setAttribute("type", "text");     
                              field3.setAttribute("size", "7");  
                              field3.setAttribute("name","to_"+j+"_"+slno);
                              field3.setAttribute("id","to_"+j+"_"+slno);
                              td2.appendChild(field3);                      
                              td2.setAttribute("align", "left");      
                              
                              var date2=document.createElement("img");
                              date2.setAttribute("src", "../../../../images/calendr3.gif");
                              date2.setAttribute("onclick",'showCalendarControl(document.acting_arrangement.to_'+j+'_'+slno+')');
                              td2.appendChild(date2);
                              
                              rw.appendChild(td2);
                              tb.appendChild(rw);
                              tds.appendChild(tb);
                              row.appendChild(tds);
                          }
                        	  
                              tables.appendChild(row);
                              val=val+1;
                          }    
                }  
             }
      	   var tables=document.getElementById("earn");
           var row3=document.createElement("tr");
             var td1=document.createElement("td");
             var tot_id=document.createTextNode("Total No of Days");
             td1.setAttribute("align", "left");
             td1.appendChild(tot_id);               
             row3.appendChild(td1);
   
             
             var td2=document.createElement("td");   
   	       var field4=document.createElement("input");
         	  field4.setAttribute("type", "text");                            
            field4.setAttribute("size", "10");   
            field4.setAttribute("name", "totalldays");
            field4.setAttribute("id", "totalldays");  
            td2.setAttribute("width", colspan+"%");
            td2.appendChild(field4);  
            td2.setAttribute("align", "center");                            
            row3.appendChild(td2);
            
            tables.appendChild(row3);
           }  
               else
               {
            	   document.getElementById("brkid").innerHTML="Reporting Period not found for this Month";
            	   
               }
           AddPayElement('Check');
           }
           
       }
    }
	
}
function daysInMonth(month, year) {
    return new Date(year, month, 0).getDate();
}

function Add_days()
{
//	alert("Hello");
	document.getElementById("totalldays").value=0;
	for(var i=0;i<break_slno.length;i++)
	{
//		alert(break_slno[i]);
		var noofdays=0;
		for(var j=0;j<9;j++)
		{
			if(j== 0 || j==4)
			{
			}
			else
			{
				var id="noofdays_"+j+"_"+break_slno[i];
//				alert(id);
				var ndays=document.getElementById(id).value;
				if(ndays!="")
					noofdays=parseInt(noofdays)+parseInt(ndays);
			}
		}
		document.getElementById("totdays_"+break_slno[i]).value=noofdays;
		document.getElementById("totalldays").value=parseInt(document.getElementById("totalldays").value)+parseInt(noofdays);
	}
//	var id="noofdays_"+j+"_"+slno;
//	var periodtot="totdays_"+slno;
//	alert(id);
//	var noofdays=document.getElementById(id).value;
//	var totdays=document.getElementById(periodtot).value;
//	document.getElementById(periodtot).value=parseInt(noofdays)+parseInt(totdays);
//	alert(noofdays);
}
function ChangeFromDate1()
{
	
	clearpartial();
	//alert("clear");
	if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
		alert("Enter  Year");
	}
	else{
	var sales_year=document.acting_arrangement.syear.value;
	var sales_month=document.acting_arrangement.smonth.value;
	if(sales_month<=9)
		document.acting_arrangement.from_date.value="01/0"+sales_month+"/"+sales_year;
	else
	document.acting_arrangement.from_date.value="01/"+sales_month+"/"+sales_year;
	
	
	//alert( 32 - new Date(sales_year, sales_month-1, 32).getDate());
	
	
	  var nodays=32 - new Date(sales_year, sales_month-1, 32).getDate();
     document.acting_arrangement.no_of_days.value=nodays;
     if(sales_month<=9)
	  document.acting_arrangement.to_date.value=nodays+"/0"+sales_month+"/"+sales_year;
     else
    	 document.acting_arrangement.to_date.value=nodays+"/"+sales_month+"/"+sales_year;
	
     return true;
	}
}
function clearpartial()
{
	

	document.getElementById("no_of_days").value="";

	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	
	document.getElementById("remark").value="";
	
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	
	
}


function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("syear").value=year;
	 loadMonth(); 
}

function DaysChange()
{
	//alert("Welcome");
	var to_date=document.getElementById("to_date").value;
	if(to_date!=""){
	days=to_date.substring(0,2);
	 if(days=="08" )
	    	days="8";
	    	
	 else if(days=="09")
		 days="9";

	
    days=parseInt(days);
   
	//alert(days);
    
	document.getElementById("no_of_days").value=days;
	}
}

function loadMonth()
{
	
	var sales_year=document.acting_arrangement.syear.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    if(sales_year>year)
    {
    	alert("Salaray Year doesn't greater than the Current Year");
    	return false;
    }
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.acting_arrangement.syear.value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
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
function clear_all(){
	
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	
	for(j=0;j<break_slno.length;j++)
	{
		document.getElementById("noofdays_1_"+break_slno[j]).value ="";
		document.getElementById("noofdays_2_"+break_slno[j]).value ="";
		document.getElementById("noofdays_3_"+break_slno[j]).value ="";
		document.getElementById("noofdays_5_"+break_slno[j]).value ="";
		document.getElementById("noofdays_6_"+break_slno[j]).value ="";
		document.getElementById("noofdays_7_"+break_slno[j]).value ="";
		document.getElementById("noofdays_8_"+break_slno[j]).value ="";
		document.getElementById("from_1_"+break_slno[j]).value = "";
		document.getElementById("from_2_"+break_slno[j]).value = "";
		document.getElementById("from_3_"+break_slno[j]).value = "";
		document.getElementById("from_5_"+break_slno[j]).value = "";
		document.getElementById("from_6_"+break_slno[j]).value = "";
		document.getElementById("from_7_"+break_slno[j]).value = "";
		document.getElementById("from_8_"+break_slno[j]).value = "";
		
		document.getElementById("to_1_"+break_slno[j]).value = "";
		document.getElementById("to_2_"+break_slno[j]).value = "";
		document.getElementById("to_3_"+break_slno[j]).value = "";
		document.getElementById("to_5_"+break_slno[j]).value = "";
		document.getElementById("to_6_"+break_slno[j]).value = "";
		document.getElementById("to_7_"+break_slno[j]).value = "";
		document.getElementById("to_8_"+break_slno[j]).value = "";
		
	}
	
	 document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	 try
	 {
		 document.getElementById("earn").innerHTML="";
	 }
	 catch(err)
	 {
		 document.getElementById("earn").innerText="";
	 }
	 try
	 {
		 document.getElementById("brkid").innerHTML="";
	 }
	 catch(err)
	 {
		 document.getElementById("brkid").innerText="";
	 }
	 
}
function checkvalidation()
{
	
	if(document.getElementById("txtEmployeeid").value=="")
	{
		alert("Enter Employee Id");
		return false;
	}
	else if(document.getElementById("syear").value=="")
	{
		alert("Enter Salary year");
		return false;
	}
	else if(document.getElementById("smonth").selectedIndex==0)
	{
		alert("Select Salary Month");
		return false;
	}
	else if(document.getElementById("totalldays").value!=document.getElementById("tot_brk_days").value)
	{
		alert("Total No.of Days mismatch");
		return false;
	}
	
	else
	{
		var retu=true;
		for(j=0;j<break_slno.length;j++)
		{
			if((document.getElementById("noofdays_1_"+break_slno[j]).value !="") && (document.getElementById("noofdays_1_"+break_slno[j]).value !=0) && ((document.getElementById("from_1_"+break_slno[j]).value =="") || (document.getElementById("to_1_"+break_slno[j]).value =="")))
			{	
				alert("Enter the correct from-to date for No of days present");
				retu=false;
			}
			else if((document.getElementById("noofdays_2_"+break_slno[j]).value !="") && (document.getElementById("noofdays_2_"+break_slno[j]).value !=0) && ((document.getElementById("from_2_"+break_slno[j]).value =="" || document.getElementById("to_2_"+break_slno[j]).value =="")))
			{
				alert("Enter the correct from-to date for No of days Leave with full pay");
				retu=false;
			}
			else if((document.getElementById("noofdays_3_"+break_slno[j]).value !="") && (document.getElementById("noofdays_3_"+break_slno[j]).value !=0) && ((document.getElementById("from_3_"+break_slno[j]).value =="" || document.getElementById("to_3_"+break_slno[j]).value =="")))
			{
				alert("Enter the correct from-to date for No of days Leave with half pay");
				retu=false;
			}
			else if((document.getElementById("noofdays_5_"+break_slno[j]).value !="") && (document.getElementById("noofdays_5_"+break_slno[j]).value !=0) && ((document.getElementById("from_5_"+break_slno[j]).value =="" || document.getElementById("to_5_"+break_slno[j]).value =="")))
			{
				alert("Enter the correct from-to date for No of days pay not claimed");
				retu=false;
			}
			else if((document.getElementById("noofdays_6_"+break_slno[j]).value !="") && (document.getElementById("noofdays_6_"+break_slno[j]).value !=0) && ((document.getElementById("from_6_"+break_slno[j]).value =="" || document.getElementById("to_6_"+break_slno[j]).value =="")))
			{
				alert("Enter the correct from-to date for No of days of loss of pay");
				retu=false;
			}
			else if((document.getElementById("noofdays_7_"+break_slno[j]).value !="") && (document.getElementById("noofdays_7_"+break_slno[j]).value !=0) && ((document.getElementById("from_7_"+break_slno[j]).value =="" || document.getElementById("to_7_"+break_slno[j]).value =="")))
			{
				alert("Enter the correct from-to date for No of days suspension with 50%");
				retu=false;
			}
			else if((document.getElementById("noofdays_8_"+break_slno[j]).value !="") && (document.getElementById("noofdays_8_"+break_slno[j]).value !=0) && ((document.getElementById("from_8_"+break_slno[j]).value =="" || document.getElementById("to_8_"+break_slno[j]).value =="")))
			{
				alert("Enter the correct from-to date for No of days suspension with 75%");
				retu=false;
			}
		}
		return retu;
	}
}
function AddPayElement(command)
{
	if(command == 'Add')
	{
	if(checkvalidation()==true)
	{	

	var surl="";
var emp_id=document.getElementById("txtEmployeeid").value;
var syear=document.getElementById("syear").value;
var smonth=document.getElementById("smonth").value;
//var associatebreakup=document.getElementById("deductionbreak").value;
//var breakup="";

for(var i=0;i<break_slno.length;i++)
{		
			var ndays1 = "noofdays_"+1+"_"+break_slno[i];
			var ndayspresent = document.getElementById(ndays1).value;
			if(ndayspresent=="")
				ndayspresent=0;
			var ndays2 = "noofdays_"+2+"_"+break_slno[i];
			var ndaysfullpay = document.getElementById(ndays2).value;
			if(ndaysfullpay=="")
				ndaysfullpay=0;
			var ndays3 = "noofdays_"+3+"_"+break_slno[i];
			var ndayshalfpay = document.getElementById(ndays3).value;
			if(ndayshalfpay=="")
				ndayshalfpay=0;
			var ndays5 = "noofdays_"+5+"_"+break_slno[i];
			var ndaysnopay = document.getElementById(ndays5).value;
			if(ndaysnopay=="")
				ndaysnopay=0;
			var ndays6 = "noofdays_"+6+"_"+break_slno[i];
			var ndayslosspay = document.getElementById(ndays6).value;
			if(ndayslosspay=="")
				ndayslosspay=0;
			var ndays7 = "noofdays_"+7+"_"+break_slno[i];
			var ndayssus50 = document.getElementById(ndays7).value;
			if(ndayssus50=="")
				ndayssus50=0;
			var ndays8 = "noofdays_"+8+"_"+break_slno[i];
			var ndayssus75 = document.getElementById(ndays8).value;
			if(ndayssus75=="")
				ndayssus75=0;
			
			var fdate1="from_"+1+"_"+break_slno[i];
			var fdatepresent=document.getElementById(fdate1).value;
			var fdate2="from_"+2+"_"+break_slno[i];
			var fdatefullpay=document.getElementById(fdate2).value;
			var fdate3="from_"+3+"_"+break_slno[i];
			var fdatehalfpay=document.getElementById(fdate3).value;
			var fdate5="from_"+5+"_"+break_slno[i];
			var fdatenopay=document.getElementById(fdate5).value;
			var fdate6="from_"+6+"_"+break_slno[i];
			var fdatelosspay=document.getElementById(fdate6).value;
			var fdate7="from_"+7+"_"+break_slno[i];
			var fdatesus50=document.getElementById(fdate7).value;
			var fdate8="from_"+8+"_"+break_slno[i];
			var fdatesus75=document.getElementById(fdate8).value;
			
			var tdate1="to_"+1+"_"+break_slno[i];
			var tdatepresent=document.getElementById(tdate1).value;
			var tdate2="to_"+2+"_"+break_slno[i];
			var tdatefullpay=document.getElementById(tdate2).value;
			var tdate3="to_"+3+"_"+break_slno[i];
			var tdatehalfpay=document.getElementById(tdate3).value;
			var tdate5="to_"+5+"_"+break_slno[i];
			var tdatenopay=document.getElementById(tdate5).value;
			var tdate6="to_"+6+"_"+break_slno[i];
			var tdatelosspay=document.getElementById(tdate6).value;
			var tdate7="to_"+7+"_"+break_slno[i];
			var tdatesus50=document.getElementById(tdate7).value;
			var tdate8="to_"+8+"_"+break_slno[i];
			var tdatesus75=document.getElementById(tdate8).value;
			
			
			surl=surl+"&breakupslno="+break_slno[i]+"&ndayspresent="+ndayspresent+"&ndaysfullpay="+ndaysfullpay+"&ndayshalfpay="+ndayshalfpay;
			surl=surl+"&ndaysnopay="+ndaysnopay+"&ndayslosspay="+ndayslosspay+"&ndayssus50="+ndayssus50+"&ndayssus75="+ndayssus75;
			surl=surl+"&fdatepresent="+fdatepresent+"&fdatefullpay="+fdatefullpay+"&fdatehalfpay="+fdatehalfpay+"&fdatenopay="+fdatenopay;
			surl=surl+"&fdatelosspay="+fdatelosspay+"&fdatesus50="+fdatesus50+"&fdatesus75="+fdatesus75;
			surl=surl+"&tdatepresent="+tdatepresent+"&tdatefullpay="+tdatefullpay+"&tdatehalfpay="+tdatehalfpay+"&tdatenopay="+tdatenopay;
			surl=surl+"&tdatelosspay="+tdatelosspay+"&tdatesus50="+tdatesus50+"&tdatesus75="+tdatesus75;
			
			var periodtotdays = document.getElementById("totdays_"+break_slno[i]).value;
			
			var nosal_reasonid = document.getElementById("nosalary_"+break_slno[i]).value;
			if(nosal_reasonid=="")
				nosal_reasonid=0;

			surl=surl+"&periodtotdays="+periodtotdays+"&nosal_reasonid="+nosal_reasonid;
			
}

var totaldays = document.getElementById("totalldays").value;


var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command="+command;
url=url+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&totaldays="+totaldays+surl;


var req=getTransport();
req.open("GET",url,true);
req.onreadystatechange=function()
{ 
    processResponse(req);
}
req.send(null);
}
	}
	else if(command == 'Check'){
//		alert("inside check");
		var emp_id=document.getElementById("txtEmployeeid").value;
		var syear=document.getElementById("syear").value;
		var smonth=document.getElementById("smonth").value;
		var breakup = break_slno.length;

		var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command="+command;
		url=url+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&breakup="+breakup;
		var req=getTransport();
		req.open("GET",url,true);
		req.onreadystatechange=function()
		{ 
		    processResponse(req);
		}
		req.send(null);
	}
	else if(command == 'Update')
	{
	if(checkvalidation()==true)
	{	

	var surl="";
var emp_id=document.getElementById("txtEmployeeid").value;
var syear=document.getElementById("syear").value;
var smonth=document.getElementById("smonth").value;
//var associatebreakup=document.getElementById("deductionbreak").value;
//var breakup="";

for(var i=0;i<break_slno.length;i++)
{		
			var ndays1 = "noofdays_"+1+"_"+break_slno[i];
			var ndayspresent = document.getElementById(ndays1).value;
			if(ndayspresent=="")
				ndayspresent=0;
			var ndays2 = "noofdays_"+2+"_"+break_slno[i];
			var ndaysfullpay = document.getElementById(ndays2).value;
			if(ndaysfullpay=="")
				ndaysfullpay=0;
			var ndays3 = "noofdays_"+3+"_"+break_slno[i];
			var ndayshalfpay = document.getElementById(ndays3).value;
			if(ndayshalfpay=="")
				ndayshalfpay=0;
			var ndays5 = "noofdays_"+5+"_"+break_slno[i];
			var ndaysnopay = document.getElementById(ndays5).value;
			if(ndaysnopay=="")
				ndaysnopay=0;
			var ndays6 = "noofdays_"+6+"_"+break_slno[i];
			var ndayslosspay = document.getElementById(ndays6).value;
			if(ndayslosspay=="")
				ndayslosspay=0;
			var ndays7 = "noofdays_"+7+"_"+break_slno[i];
			var ndayssus50 = document.getElementById(ndays7).value;
			if(ndayssus50=="")
				ndayssus50=0;
			var ndays8 = "noofdays_"+8+"_"+break_slno[i];
			var ndayssus75 = document.getElementById(ndays8).value;
			if(ndayssus75=="")
				ndayssus75=0;
			
			var fdate1="from_"+1+"_"+break_slno[i];
			var fdatepresent=document.getElementById(fdate1).value;
			var fdate2="from_"+2+"_"+break_slno[i];
			var fdatefullpay=document.getElementById(fdate2).value;
			var fdate3="from_"+3+"_"+break_slno[i];
			var fdatehalfpay=document.getElementById(fdate3).value;
			var fdate5="from_"+5+"_"+break_slno[i];
			var fdatenopay=document.getElementById(fdate5).value;
			var fdate6="from_"+6+"_"+break_slno[i];
			var fdatelosspay=document.getElementById(fdate6).value;
			var fdate7="from_"+7+"_"+break_slno[i];
			var fdatesus50=document.getElementById(fdate7).value;
			var fdate8="from_"+8+"_"+break_slno[i];
			var fdatesus75=document.getElementById(fdate8).value;
			
			var tdate1="to_"+1+"_"+break_slno[i];
			var tdatepresent=document.getElementById(tdate1).value;
			var tdate2="to_"+2+"_"+break_slno[i];
			var tdatefullpay=document.getElementById(tdate2).value;
			var tdate3="to_"+3+"_"+break_slno[i];
			var tdatehalfpay=document.getElementById(tdate3).value;
			var tdate5="to_"+5+"_"+break_slno[i];
			var tdatenopay=document.getElementById(tdate5).value;
			var tdate6="to_"+6+"_"+break_slno[i];
			var tdatelosspay=document.getElementById(tdate6).value;
			var tdate7="to_"+7+"_"+break_slno[i];
			var tdatesus50=document.getElementById(tdate7).value;
			var tdate8="to_"+8+"_"+break_slno[i];
			var tdatesus75=document.getElementById(tdate8).value;
			
			
			surl=surl+"&breakupslno="+break_slno[i]+"&ndayspresent="+ndayspresent+"&ndaysfullpay="+ndaysfullpay+"&ndayshalfpay="+ndayshalfpay;
			surl=surl+"&ndaysnopay="+ndaysnopay+"&ndayslosspay="+ndayslosspay+"&ndayssus50="+ndayssus50+"&ndayssus75="+ndayssus75;
			surl=surl+"&fdatepresent="+fdatepresent+"&fdatefullpay="+fdatefullpay+"&fdatehalfpay="+fdatehalfpay+"&fdatenopay="+fdatenopay;
			surl=surl+"&fdatelosspay="+fdatelosspay+"&fdatesus50="+fdatesus50+"&fdatesus75="+fdatesus75;
			surl=surl+"&tdatepresent="+tdatepresent+"&tdatefullpay="+tdatefullpay+"&tdatehalfpay="+tdatehalfpay+"&tdatenopay="+tdatenopay;
			surl=surl+"&tdatelosspay="+tdatelosspay+"&tdatesus50="+tdatesus50+"&tdatesus75="+tdatesus75;
			
			var periodtotdays = document.getElementById("totdays_"+break_slno[i]).value;
			
			var nosal_reasonid = document.getElementById("nosalary_"+break_slno[i]).value;
			if(nosal_reasonid=="")
				nosal_reasonid=0;

			surl=surl+"&periodtotdays="+periodtotdays+"&nosal_reasonid="+nosal_reasonid;
			
}

var totaldays = document.getElementById("totalldays").value;


var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command="+command;
url=url+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&totaldays="+totaldays+surl;


var req=getTransport();
req.open("GET",url,true);

req.onreadystatechange=function()
{ 
	
    processResponse(req);
}
req.send(null);
}
	}
	else if(command == 'Delete'){
//		alert("inside Delete");
		var emp_id=document.getElementById("txtEmployeeid").value;
		var syear=document.getElementById("syear").value;
		var smonth=document.getElementById("smonth").value;
		var breakup = break_slno.length;

		var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command="+command;
		url=url+"&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&breakup="+breakup;
		var req=getTransport();
		req.open("GET",url,true);
		req.onreadystatechange=function()
		{ 
		    processResponse(req);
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
			
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
			     
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	   
	              
	              if(command=="Addition")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");
	            	    	//document.acting_arrangement.reset();
	            	    //	clear();
	            	    //	Griddetails();
	            	    //	 document.getElementById("report_period").options[0].selected='---Select ---';
	            		//   	 document.getElementById("report_period").length=1;
	            	    	javascript:location.reload(true);
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="Check")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
//	            	    alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	var count =  baseresponse.getElementsByTagName("count");
//	            	    	alert(count.length);
			         		for(var q=0;q<=count.length;q++){
								 
			         			var breakupslno =  baseresponse.getElementsByTagName("breakupslno")[q].firstChild.nodeValue;
			         			
			         			if(baseresponse.getElementsByTagName("breakupslno")[q] == undefined){
									  var breakupslno = ""
								 }else {
									 var breakupslno = baseresponse.getElementsByTagName("breakupslno")[q].firstChild.nodeValue;
							 }
								 
								 if(baseresponse.getElementsByTagName("nosalid")[q] == undefined){
									  var nosalid = ""
							 }else {
								 var nosalid = baseresponse.getElementsByTagName("nosalid")[q].firstChild.nodeValue;
							}
			         			//var nosalid =  baseresponse.getElementsByTagName("nosalid")[q].firstChild.nodeValue;
//			         			alert(nosalid);
			         			document.getElementById("nosalary_"+breakupslno).value = nosalid;
			      				document.getElementById("noofdays_"+2+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndayspresent")[q].firstChild.nodeValue;
			      				document.getElementById("noofdays_"+1+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndaysfullpay")[q].firstChild.nodeValue;
			      				document.getElementById("noofdays_"+3+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndayshalfpay")[q].firstChild.nodeValue;
			      				document.getElementById("noofdays_"+5+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndaysnopay")[q].firstChild.nodeValue;
			      				document.getElementById("noofdays_"+7+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndayssus50")[q].firstChild.nodeValue;
			      				document.getElementById("noofdays_"+8+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndayssus75")[q].firstChild.nodeValue;
			      				document.getElementById("noofdays_"+6+"_"+breakupslno).value = baseresponse.getElementsByTagName("ndayslosspay")[q].firstChild.nodeValue;

			      				var fdatepresent = baseresponse.getElementsByTagName("fdatepresent")[q].firstChild.nodeValue;
			      				if(fdatepresent == "null")
			      					document.getElementById("from_"+2+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("from_"+2+"_"+breakupslno).value =	fdatepresent;
			      				
			      				var fdatefullpay= baseresponse.getElementsByTagName("fdatefullpay")[q].firstChild.nodeValue;
			      				if(fdatefullpay == "null")
			      					document.getElementById("from_"+1+"_"+breakupslno).value ="";
			      				else
			      					document.getElementById("from_"+1+"_"+breakupslno).value = fdatefullpay;
			      				
			      				var fdatehalfpay = baseresponse.getElementsByTagName("fdatehalfpay")[q].firstChild.nodeValue;
			      				if(fdatehalfpay == "null")
			      					document.getElementById("from_"+3+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("from_"+3+"_"+breakupslno).value = fdatehalfpay;
			      				
			      				var fdatenopay = baseresponse.getElementsByTagName("fdatenopay")[q].firstChild.nodeValue;
			      				if(fdatenopay == "null")
			      					document.getElementById("from_"+5+"_"+breakupslno).value =	"";
			      				else
			      						document.getElementById("from_"+5+"_"+breakupslno).value = fdatenopay;
			      				
			      				var fdatesus50 = baseresponse.getElementsByTagName("fdatesus50")[q].firstChild.nodeValue;
			      				if(fdatesus50=="null")
			      					document.getElementById("from_"+7+"_"+breakupslno).value = "";
			      				else
			      						document.getElementById("from_"+7+"_"+breakupslno).value = fdatesus50;
			      				
			      				var fdatesus75 = baseresponse.getElementsByTagName("fdatesus75")[q].firstChild.nodeValue;
			      				if(fdatesus75 == "null")
			      						document.getElementById("from_"+8+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("from_"+8+"_"+breakupslno).value = fdatesus75; 
			      				
			      				var fdatelosspay = baseresponse.getElementsByTagName("fdatelosspay")[q].firstChild.nodeValue;
			      				if(fdatelosspay == "null")
			      					document.getElementById("from_"+6+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("from_"+6+"_"+breakupslno).value = fdatelosspay;
			      				
			      				var tdatepresent = baseresponse.getElementsByTagName("tdatepresent")[q].firstChild.nodeValue;
			      				if(tdatepresent == "null")
			      					document.getElementById("to_"+2+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+2+"_"+breakupslno).value = tdatepresent;
			      				
			      				var tdatefullpay = baseresponse.getElementsByTagName("tdatefullpay")[q].firstChild.nodeValue;
			      			
			      				if(tdatefullpay=="null")
			      					document.getElementById("to_"+1+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+1+"_"+breakupslno).value = tdatefullpay;
			      				
			      				var tdatehalfpay = baseresponse.getElementsByTagName("tdatehalfpay")[q].firstChild.nodeValue;
			      				if(tdatehalfpay == "null")
			      					document.getElementById("to_"+3+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+3+"_"+breakupslno).value = tdatehalfpay;
			      				
			      				var tdatenopay = baseresponse.getElementsByTagName("tdatenopay")[q].firstChild.nodeValue;
			      				if(tdatenopay == "null")
			      					document.getElementById("to_"+5+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+5+"_"+breakupslno).value = tdatenopay;
			      				
			      				
			      				
			      				var tdatesus75 = baseresponse.getElementsByTagName("tdatesus75")[q].firstChild.nodeValue;
			      				if(tdatesus75 == "null")
			      					document.getElementById("to_"+8+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+8+"_"+breakupslno).value = tdatesus75;
			      				
			      				var tdatelosspay = baseresponse.getElementsByTagName("tdatelosspay")[q].firstChild.nodeValue;
			      				if(tdatelosspay == "null")
			      					document.getElementById("to_"+6+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+6+"_"+breakupslno).value = tdatelosspay;
			      				
			      				
			      				
			      				var tdatesus50 = baseresponse.getElementsByTagName("tdatesus50")[q].firstChild.nodeValue;
//			      				alert(tdatesus50);
			      				if(tdatesus50 == "null")
			      					document.getElementById("to_"+7+"_"+breakupslno).value = "";
			      				else
			      					document.getElementById("to_"+7+"_"+breakupslno).value = tdatesus50;
			      				
			      				
			      				if(document.getElementById("noofdays_"+5+"_"+breakupslno).value==0)
			      				{
			      					document.getElementById("from_"+5+"_"+breakupslno).value ="";
			      					document.getElementById("to_"+5+"_"+breakupslno).value ="";
			      					document.getElementById("noofdays_"+5+"_"+breakupslno).value="";
			      					document.getElementById("nosalary_"+breakupslno).selectedIndex=0;
			      				}
			      				
			      				document.getElementById("CmdAdd").disabled=true;
		            	    	 document.getElementById("CmdUpdate").disabled=false;
		            	    	 document.getElementById("CmdDelete").disabled=false;
		            	    	 document.getElementById("CmdValidate").disabled=false;
		            	    	 document.getElementById("CmdClear").disabled=false;
//			      				alert("check finish");
		            	    	 Add_days();
			         		}
			         		
//			         		Add_days();
	            	    }
	            	    else
	            	    {
//	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="Updation")
	              {
//	            	  alert("update");
	            	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
//		            	   alert(flag);
		            	    if(flag=='success')
		            	    {
		            	    	alert("Record Updated Successfully");
		            	    	javascript:location.reload(true);
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="Delete")
	              {
	            	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  //  alert(flag);
		            	    if(flag=='success')
		            	    {
		            	    	alert("Record Deleted Successfully");
		            	    	javascript:location.reload(true);
		            	    	//document.acting_arrangement.reset();
//		            	    	 document.getElementById("CmdAdd").disabled=false;
//		            	    	 document.getElementById("CmdUpdate").disabled=true;
//		            	    	 document.getElementById("CmdDelete").disabled=true;
//		            	    	 document.getElementById("CmdValidate").disabled=true;
//		            	    	 clear_all();
		            	    	 
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="Validate")
	              {
	            	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  //  alert(flag);
		            	    if(flag=='success')
		            	    {
		            	    	alert("Record Validated Successfully");
		            	    	//document.acting_arrangement.reset();
		            	    	document.getElementById("CmdAdd").disabled=false;
		            	    	 document.getElementById("CmdUpdate").disabled=true;
		            	    	 document.getElementById("CmdDelete").disabled=true;
		            	    	 document.getElementById("CmdValidate").disabled=true;
		            	    	 clear();
		            	    	 Griddetails();
		            	    	 document.getElementById("report_period").options[0].selected='---Select ---';
		            		   	  document.getElementById("report_period").length=1;
		            	    }
		            	    else
		            	    {
		            	    	alert("process failure");
		            	    }
	              }
	              else if(command=="empcheck"){
	            	
	            		document.getElementById("no_days_with_pay").value="";
	            		document.getElementById("no_days_half_pay").value="";
	            		document.getElementById("no_days_without_pay").value="";
	            		document.getElementById("suspension_days_five").value="";
	            		document.getElementById("suspension_days_seven").value="";
	              		document.getElementById("remark").value="";
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	            	
	            		   $emp_id=$('#txtEmployeeid').val();
	            		   $salary_year=$('#syear').val();
	            		   $salary_month=$('#smonth').val();
	            		
	            		   var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=Details&emp_id="+$emp_id+"&salary_year="+$salary_year+"&salary_month="+$salary_month;
	            		
	            		   var req=getTransport();
	            	 	    req.open("GET",url,true);
	            	 	    req.onreadystatechange=function()
	            	 	    {
	            	 	        processResponse(req);
	            	 	    };
	            	 	    req.send(null);
	            		 
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this pay bill group  ");
	            		  document.getElementById("txtEmployeeid").value="";
		            	  document.getElementById("emp_name").value="";
		            		document.getElementById("desg_name").value="";
	            	  }
	              }
	              
	              else if(command=="Details")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {

	            	         var count=baseresponse.getElementsByTagName("count");
	            	         var itemcombo=document.getElementById("report_period");
	            	       
	            	         for(var i=0;i<count.length;i++)
	            	         {
	            	            var breakupno=baseresponse.getElementsByTagName("breakupno")[i].firstChild.nodeValue;
	            	            var from_date=baseresponse.getElementsByTagName("from_date")[i].firstChild.nodeValue;
	            	            var to_date=baseresponse.getElementsByTagName("to_date")[i].firstChild.nodeValue;
	            	            var transit=baseresponse.getElementsByTagName("transit")[i].firstChild.nodeValue;
	            	            var display_name=breakupno+"--"+from_date+"--"+to_date;
	            	            var opt =document.createElement("option"); 
	            	            var text=document.createTextNode(display_name);
	            	            opt.setAttribute("value",breakupno);
	            	            opt.appendChild(text);
	            	            itemcombo.appendChild(opt);  
	            	         }
	            	        Griddetails();
	            	    	            	    	 
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	
	            	    }
	              }
	              else if(command=="Gettingdate")
	              {
	            	  var flag=baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;
	            	  if(flag=='success')
	            	  {
	            		  var FROM_DATE = baseresponse.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
	            		  var TO_DATE = baseresponse.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
	            		  var NO_OF_DAYS = baseresponse.getElementsByTagName("NO_OF_DAYS")[0].firstChild.nodeValue;
	            		  var OFFICE_NAME = baseresponse.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
	          		      var ACCOUNTING_UNIT_NAME = baseresponse.getElementsByTagName("ACCOUNTING_UNIT_NAME")[0].firstChild.nodeValue;
	          		      var IS_TRANSIT_PERIOD = baseresponse.getElementsByTagName("IS_TRANSIT_PERIOD")[0].firstChild.nodeValue;
	          		      
	          		      if(IS_TRANSIT_PERIOD=="Y")
	          		      {
	          		    	  alert("This is your Transit Period");
	          		    	  document.getElementById("report_period").selectedIndex=0;
	          		      }
	          		      else
	          		      {
	            		  document.getElementById("from_date").value=FROM_DATE;
	            		  document.getElementById("to_date").value=TO_DATE;
	            		  document.getElementById("no_of_days").value=NO_OF_DAYS;
	            		  document.getElementById("associate_office").value=OFFICE_NAME;
	            		  document.getElementById("associate_acc_unit").value=ACCOUNTING_UNIT_NAME;
	          		      }
	            		  
	            	  }
	            	  
	              }
	              
	              
	              
		}
		
	}
	
}

function clear(){
	
	

	document.getElementById("rep_period").style.visibility='hidden';
	document.getElementById("rep_period").style.display='none';
	document.getElementById("report_period").style.visibility='visible';
	document.getElementById("report_period").style.display='';
	
	document.getElementById("reason_id").style.visibility = 'hidden';
	document.getElementById("reason_id").style.display='none';
	
	
	
	document.getElementById("from_date").value="";
	document.getElementById("to_date").value="";
	document.getElementById("no_of_days").value="";
	document.getElementById("associate_office").value="";
	document.getElementById("associate_acc_unit").value="";
	
	
	document.getElementById("no_days_with_pay").value="";
	document.getElementById("no_days_half_pay").value="";
	document.getElementById("no_days_without_pay").value="";
	document.getElementById("suspension_days_five").value="";
	document.getElementById("suspension_days_seven").value="";
	//document.getElementById("total_days").value="";
	document.getElementById("remark").value="";
	document.getElementById("no_days_with_pay_from").value="";
	document.getElementById("no_days_with_pay_to").value="";
	
	document.getElementById("no_days_without_pay_from").value="";
	document.getElementById("no_days_without_pay_to").value="";
	
	document.getElementById("no_days_half_pay_from").value="";
	document.getElementById("no_days_half_pay_to").value="";
	
	document.getElementById("suspension_days_five_from").value="";
	document.getElementById("suspension_days_five_to").value="";
	document.getElementById("suspension_days_seven_from").value="";
	document.getElementById("suspension_days_seven_to").value="";
	
	
}
var winemp=null;
function servicepopupSR()
{
	
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
      // alert('test11111');     
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}


function todatechecked()
{
	 
	var s;

	s=(document.acting_arrangement.from_date.value).split("/");


if(document.acting_arrangement.from_date.value.length==10)
{

     var one_day=1000*60*60*24*parseInt(document.acting_arrangement.no_of_days.value);
    var date1=new Date(s[2],(s[1]-1),s[0]);
    //alert(date1);
    var newmin=one_day+date1.getTime();
    var newDate=new Date(newmin);
    var newMonth,newday;112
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
    
    
      //  alert(newday+"/"+newMonth+"/"+newDate.getFullYear());
    	document.acting_arrangement.to_date.value=newday+"/"+newMonth+"/"+newDate.getFullYear();
}

}



function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
  //  document.getElementById("emp_name").value=name;
  //  document.getElementById("desg_name").value=designation;
    closeWin();
    met();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
var empn=0;
function emp_check(){
	//alert("emp_check");
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&pay_group_id="+pay_group_id+"&emp_id="+emp_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}
function check_pop(){
	if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
		alert("Enter  Year");
	}
	else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").length==0){
		alert("select month");
	}
	else	
		servicepopupSR();
}
function met()
{ 
	//();	
//	document.getElementById("report_period").options[0].selected='---Select ---';
//	   	  document.getElementById("report_period").length=1;
	
	
if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
	alert("Enter  Year");
	document.getElementById("txtEmployeeid").value="";
}
else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").length==0){
	alert("select month");
	document.getElementById("txtEmployeeid").value="";
}
else	
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
    // alert("add url is"+urlhh);
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                    clear1();
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    
                   
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);
//                   emp_check();
                   getBreakup();
                  // ExistDetails();
                 
                 
                    }
                    else
                    {
                    	var emp_id=document.getElementById("txtEmployeeid").value;
                    	var acc_off_id=document.getElementById("txtOffId").value;
                    	var syear=document.getElementById("syear").value;
                    	var smonth=document.getElementById("smonth").value;
                    	getEmployeeDetails(emp_id,acc_off_id,syear,smonth);	
//                        alert("Employee ID not belongs to this Office.");
//                        
//                        clear1();
                    }
                     
                }
          }
        }
       
    };
    xmlhttp.send(null);
    }
}

function relieved_eployee(emp_details,brk_prd)
{

	if(emp_details[0]=="SUCCESS")
	{
	var emp_name=emp_details[2];
	var DESIGNATION=emp_details[3];
	var Pay_Bill_Group_Id=emp_details[4];
	var PAY_BILL_GROUP_Desc=emp_details[5];
	var PAY_BILL_SUBGROUP_ID=emp_details[6];
	var Pay_Bill_Sub_Group_Desc=emp_details[7];
	var PAY_PROCESS_ID=emp_details[9];
	var PAY_PROCESS_DESC=emp_details[10];
	var PAY_PROCESS_STATUS_ID=emp_details[8];
	
	PAY_PROCESS_STATUS_ID=parseInt(PAY_PROCESS_STATUS_ID);

	if(PAY_PROCESS_STATUS_ID==7){
		alert("Pay Process Id "+ PAY_PROCESS_DESC +" Freezed for this Month");
		return false;
	}
	else if(PAY_PROCESS_ID==0)
	{
		alert("Pay Process Id didn't create for this Month");
		return false;
	}
	else{
		document.getElementById("emp_name").value=emp_name;
        
        document.getElementById("desg_name").value=DESIGNATION;
     //  alert( document.Leave_surrender.formstat.value);
//       emp_check();
       getBreakup();
	}
	}
	else
	{
      alert("Employee ID not belongs to this Office.");      
      clear1();
	}
}
function  ExistDetails()
{
	// alert("bala");
	   $emp_id=$('#txtEmployeeid').val();
	   $salary_year=$('#syear').val();
	   $salary_month=$('#smonth').val();
	
	   var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=Details&emp_id="+$emp_id+"&salary_year="+$salary_year+"&salary_month="+$salary_month;
	
	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	  Griddetails();
	
}
function Griddetails()
{
	  $emp_id=$('#txtEmployeeid').val();
	   $salary_year=$('#syear').val();
	   $salary_month=$('#smonth').val();
	
	   var url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=Grid&emp_id="+$emp_id+"&salary_year="+$salary_year+"&salary_month="+$salary_month;
	
	   var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    };
	    req.send(null);
}

function viewResponse(req){
	 if(req.readyState==4){ 
        if(req.status==200){
       response=req.responseXML.getElementsByTagName("response")[0]; 
       // alert(baseres.length);
          	changepagesize();
			changepage();
           statusflag=true;
        }
    }
}

function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("grid").length;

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
	var len = response.getElementsByTagName("grid").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
	for ( var i = ll; i < ul; i++) {
		var REP_PERD_BREAKUP_SLNO = response.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[i].firstChild.nodeValue;
		var NO_OF_DAYS_FULL_PAY = response.getElementsByTagName("NO_OF_DAYS_FULL_PAY")[i].firstChild.nodeValue;				
		var NO_OF_DAYS_HALF_PAY = response.getElementsByTagName("NO_OF_DAYS_HALF_PAY")[i].firstChild.nodeValue;
		var NO_OF_DAYS_NO_PAY = response.getElementsByTagName("NO_OF_DAYS_NO_PAY")[i].firstChild.nodeValue;
		var NO_OF_DAYS_SUSPENSION_50 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_50")[i].firstChild.nodeValue;
		var NO_OF_DAYS_SUSPENSION_75 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_75")[i].firstChild.nodeValue;
		var FROM_DATE = response.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		var TO_DATE = response.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		
		var NO_OF_DAYS = response.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;
		
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");
		if (view == "FR") {
			var tid = document.createTextNode("Validated");
			td.appendChild(tid);
			 td.style.color ='green';
			tr.appendChild(td);
		}else{
			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="&REP_PERD_BREAKUP_SLNO="+REP_PERD_BREAKUP_SLNO;	        
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		var td1 = document.createElement("TD");
		
		var tid = document.createTextNode(REP_PERD_BREAKUP_SLNO);
		td1.appendChild(tid);
		td1.align="center";
		tr.appendChild(td1);
		
		var td2 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS);
		td2.appendChild(tides);
		td2.align="center";
		tr.appendChild(td2);
		
		var td3 = document.createElement("TD");
		var tides = document.createTextNode(FROM_DATE);
		td3.appendChild(tides);
		td3.align="center";
		tr.appendChild(td3);
		
		var td9 = document.createElement("TD");
		var tides = document.createTextNode(TO_DATE);
		td9.appendChild(tides);
		td9.align="center";
		tr.appendChild(td9);
		
		
		
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_FULL_PAY);
		td4.appendChild(tides);
		td4.align="center";
		tr.appendChild(td4);		
		var td5 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_HALF_PAY);
		td5.appendChild(tides);
		td5.align="center";
		tr.appendChild(td5);		
		
		var td6 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_NO_PAY);
		td6.appendChild(tides);
		td6.align="center";
		tr.appendChild(td6);
		
		var td7 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_SUSPENSION_50);
		td7.appendChild(tides);
		td7.align="center";
		tr.appendChild(td7);
		
		var td8 = document.createElement("TD");
		var tides = document.createTextNode(NO_OF_DAYS_SUSPENSION_75);
		td8.appendChild(tides);
		td8.align="center";
		tr.appendChild(td8);
		
		tlist.appendChild(tr);
		seq++;
	}
	}catch(err){
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}				
		document.getElementById("CmdAdd").disabled=false;
		document.getElementById("CmdUpdate").disabled=true;
		document.getElementById("CmdDelete").disabled=true;
		document.getElementById("CmdValidate").disabled=true;

}

function viewDetails(id)
{
	
	 var jid=document.getElementById("id"+id).value;
	 $sales_year= $('#syear').val();
	 $sales_month=$('#smonth').val();		
	 $employee_id=$('#txtEmployeeid').val();
	 
	 url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=edit&"+jid+"&employee_id="+$employee_id+"&sales_month="+$sales_month+"&sales_year="+$sales_year;
	//alert(url);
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
	// alert(res);
	 	if(res=="success")
	 	{      
	 		var REP_PERD_BREAKUP_SLNO = response.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[0].firstChild.nodeValue;
			var NO_OF_DAYS_FULL_PAY = response.getElementsByTagName("NO_OF_DAYS_FULL_PAY")[0].firstChild.nodeValue;				
			var NO_OF_DAYS_HALF_PAY = response.getElementsByTagName("NO_OF_DAYS_HALF_PAY")[0].firstChild.nodeValue;
			var NO_OF_DAYS_NO_PAY = response.getElementsByTagName("NO_OF_DAYS_NO_PAY")[0].firstChild.nodeValue;
			var NO_OF_DAYS_SUSPENSION_50 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_50")[0].firstChild.nodeValue;
			var NO_OF_DAYS_SUSPENSION_75 = response.getElementsByTagName("NO_OF_DAYS_SUSPENSION_75")[0].firstChild.nodeValue;
			var FROM_DATE = response.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
			var TO_DATE = response.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
			var NO_OF_DAYS = response.getElementsByTagName("NO_OF_DAYS")[0].firstChild.nodeValue;
			var ProcessFlow = response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
			var OFFICE_NAME = response.getElementsByTagName("OFFICE_NAME")[0].firstChild.nodeValue;
			var ACCOUNTING_UNIT_NAME = response.getElementsByTagName("ACCOUNTING_UNIT_NAME")[0].firstChild.nodeValue;
			var REMARKS = response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
			var NOSALARY_REASON_ID = response.getElementsByTagName("NOSALARY_REASON_ID")[0].firstChild.nodeValue;
			
			var FULL_PAY_FROM = response.getElementsByTagName("FULL_PAY_FROM")[0].firstChild.nodeValue;
			var FULL_PAY_TO = response.getElementsByTagName("FULL_PAY_TO")[0].firstChild.nodeValue;
			var HALF_PAY_FROM = response.getElementsByTagName("HALF_PAY_FROM")[0].firstChild.nodeValue;
			var HALF_PAY_TO = response.getElementsByTagName("HALF_PAY_TO")[0].firstChild.nodeValue;
			var NO_PAY_FROM = response.getElementsByTagName("NO_PAY_FROM")[0].firstChild.nodeValue;
			var NO_PAY_TO = response.getElementsByTagName("NO_PAY_TO")[0].firstChild.nodeValue;
			var SUS_PAY_50_FROM = response.getElementsByTagName("SUS_PAY_50_FROM")[0].firstChild.nodeValue;
			var SUS_PAY_50_TO = response.getElementsByTagName("SUS_PAY_50_TO")[0].firstChild.nodeValue;
			var SUS_PAY_75_FROM = response.getElementsByTagName("SUS_PAY_75_FROM")[0].firstChild.nodeValue;
			var SUS_PAY_75_TO = response.getElementsByTagName("SUS_PAY_75_TO")[0].firstChild.nodeValue;
			//alert(SUS_PAY_75_TO);
			if(FULL_PAY_FROM=='null')
				FULL_PAY_FROM="";
			if(FULL_PAY_TO=='null')
				FULL_PAY_TO="";
			if(HALF_PAY_FROM=='null')
				HALF_PAY_FROM="";
			if(HALF_PAY_TO=='null')
				HALF_PAY_TO="";
			if(NO_PAY_FROM=='null')
				NO_PAY_FROM="";
			if(NO_PAY_TO=='null')
				NO_PAY_TO="";
			if(SUS_PAY_50_FROM=='null')
				SUS_PAY_50_FROM="";
			if(SUS_PAY_50_TO=='null')
				SUS_PAY_50_TO="";
			if(SUS_PAY_75_FROM=='null')
				SUS_PAY_75_FROM="";
			if(SUS_PAY_75_TO=='null')
				SUS_PAY_75_TO="";
			
			if(NO_OF_DAYS_FULL_PAY=='0')
				NO_OF_DAYS_FULL_PAY="";
			if(NO_OF_DAYS_HALF_PAY=='0')
				NO_OF_DAYS_HALF_PAY="";
			if(NO_OF_DAYS_NO_PAY=='0')
				NO_OF_DAYS_NO_PAY="";
			if(NO_OF_DAYS_SUSPENSION_50=='0')
				NO_OF_DAYS_SUSPENSION_50="";
			if(NO_OF_DAYS_SUSPENSION_75=='0')
				NO_OF_DAYS_SUSPENSION_75="";
			
			/*document.getElementById("report_period").style.visibility='hidden';
			document.getElementById("report_period").style.display='none';
			document.getElementById("rep_period").style.visibility='visible';
	 		document.getElementById("rep_period").style.display='';
	 		document.getElementById("rep_period").disabled=true;
	 		document.getElementById("rep_period").value=REP_PERD_BREAKUP_SLNO+"--"+FROM_DATE+"--"+TO_DATE;
			document.getElementById("no_days_with_pay").value=NO_OF_DAYS_FULL_PAY;
			document.getElementById("no_days_half_pay").value=NO_OF_DAYS_HALF_PAY;
			document.getElementById("no_days_without_pay").value=NO_OF_DAYS_NO_PAY;
			document.getElementById("suspension_days_five").value=NO_OF_DAYS_SUSPENSION_50;
			
			document.getElementById("suspension_days_seven").value=NO_OF_DAYS_SUSPENSION_75;
			document.getElementById("from_date").value=FROM_DATE;
			document.getElementById("to_date").value=TO_DATE;
			document.getElementById("no_of_days").value=NO_OF_DAYS;
			document.getElementById("associate_office").value=OFFICE_NAME;
			document.getElementById("associate_acc_unit").value=ACCOUNTING_UNIT_NAME;
			
			document.getElementById("no_days_with_pay_from").value=FULL_PAY_FROM;
			document.getElementById("no_days_with_pay_to").value=FULL_PAY_TO;
			
			document.getElementById("no_days_without_pay_from").value=NO_PAY_FROM;
			document.getElementById("no_days_without_pay_to").value=NO_PAY_TO;
			
			document.getElementById("no_days_half_pay_from").value=HALF_PAY_FROM;
			document.getElementById("no_days_half_pay_to").value=HALF_PAY_TO;
			
			document.getElementById("suspension_days_five_from").value=SUS_PAY_50_FROM;
			document.getElementById("suspension_days_five_to").value=SUS_PAY_50_TO;
			document.getElementById("suspension_days_seven_from").value=SUS_PAY_75_FROM;
			document.getElementById("suspension_days_seven_to").value=SUS_PAY_75_TO;
			
			
			
			document.getElementById("remark").value=REMARKS;*/
	 		
			if(NOSALARY_REASON_ID!=0)
			{
				document.getElementById("reason_id").style.visibility = 'visible';
				document.getElementById("reason_id").style.display='';
				document.getElementById("reason_id").value=NOSALARY_REASON_ID;
				
			}
	 	
	 	     document.getElementById("CmdAdd").disabled=true;
	 		  document.getElementById("CmdValidate").disabled=false;
	 		  document.getElementById("CmdUpdate").disabled=false;   
	 		  document.getElementById("CmdDelete").disabled=false;   
	 		 
	 	   
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
}

function clear_employee()
{
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("brkid").innerHTML="";
	document.getElementById("earn").innerHTML="";
	
}
function  whenever()
{

//	document.getElementById("reason_id").style.visibility = 'hidden';
//	document.getElementById("reason_id").style.display='none';


/*document.getElementById("rep_period").style.visibility='hidden';
document.getElementById("rep_period").style.display='none';
document.getElementById("report_period").style.visibility='visible';
document.getElementById("report_period").style.display='';*/
LoadingEvent();
}

function GettingDate()
{
	 $sales_year= $('#syear').val();
	 $sales_month=$('#smonth').val();		
	 $employee_id=$('#txtEmployeeid').val();
	 $breakupslno=$('#report_period').val();
	 

	 url="../../../../Hrm_pay_emp_rep_period_attend_updation?command=Gettingdate&employee_id="+$employee_id+"&sales_month="+$sales_month+"&sales_year="+$sales_year+"&breakupno="+$breakupslno;
	//alert(url);
    var req=getTransport();
     req.open("GET",url,true);        
     req.onreadystatechange=function()
     {
    	 processResponse(req);
     };   
     req.send(null);
	 
	 
}




//calendar code start

function positionInfo(object) {

	  var p_elm = object;

	  this.getElementLeft = getElementLeft;
	  function getElementLeft() {
	    var x = 0;
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    while (elm != null) {
	      x+= elm.offsetLeft;
	      elm = elm.offsetParent;
	    }
	    return parseInt(x);
	  }

	  this.getElementWidth = getElementWidth;
	  function getElementWidth(){
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    return parseInt(elm.offsetWidth);
	  }

	  this.getElementRight = getElementRight;
	  function getElementRight(){
	    return getElementLeft(p_elm) + getElementWidth(p_elm);
	  }

	  this.getElementTop = getElementTop;
	  function getElementTop() {
	    var y = 0;
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    while (elm != null) {
	      y+= elm.offsetTop;
	      elm = elm.offsetParent;
	    }
	    return parseInt(y);
	  }

	  this.getElementHeight = getElementHeight;
	  function getElementHeight(){
	    var elm;
	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    return parseInt(elm.offsetHeight);
	  }

	  this.getElementBottom = getElementBottom;
	  function getElementBottom(){
	    return getElementTop(p_elm) + getElementHeight(p_elm);
	  }
	}


	function CalendarControl() {

	  var calendarId = 'CalendarControl';
	  var currentYear = 0;
	  var currentMonth = 0;
	  var currentDay = 0;

	  var selectedYear = 0;
	  var selectedMonth = 0;
	  var selectedDay = 0;

	  var months = ['January','February','March','April','May','June','July','August','September','October','November','December'];
	  var dateField = null;

	  function getProperty(p_property){
	    var p_elm = calendarId;
	    var elm = null;

	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    if (elm != null){
	      if(elm.style){
	        elm = elm.style;
	        if(elm[p_property]){
	          return elm[p_property];
	        } else {
	          return null;
	        }
	      } else {
	        return null;
	      }
	    }
	  }

	  function setElementProperty(p_property, p_value, p_elmId){
	    var p_elm = p_elmId;
	    var elm = null;

	    if(typeof(p_elm) == "object"){
	      elm = p_elm;
	    } else {
	      elm = document.getElementById(p_elm);
	    }
	    if((elm != null) && (elm.style != null)){
	      elm = elm.style;
	      elm[ p_property ] = p_value;
	    }
	  }

	  function setProperty(p_property, p_value) {
	    setElementProperty(p_property, p_value, calendarId);
	  }

	  function getDaysInMonth(year, month) {
	    return [31,((!(year % 4 ) && ( (year % 100 ) || !( year % 400 ) ))?29:28),31,30,31,30,31,31,30,31,30,31][month-1];
	  }

	  function getDayOfWeek(year, month, day) {
	    var date = new Date(year,month-1,day)
	    return date.getDay();
	  }

	  this.clearDate = clearDate;
	  function clearDate() {
	    dateField.value = '';
	    hide();
	  }

	  this.setDate = setDate;
	  function setDate(year, month, day) {
	    if (dateField) {
	      if (month < 10) {month = "0" + month;}
	      if (day < 10) {day = "0" + day;}

	      //var dateString = month+"-"+day+"-"+year;
	      var dateString =day+"/"+ month+"/"+year;
	      dateField.value = dateString;
	      //dateField.blur();
	      hide();
	    }
	    return;
	  }

	  this.changeMonth = changeMonth;
	  function changeMonth(change) 
	  {
	    
	    if(change == -1)
	    {
	        if(currentYear == 1970  )
	        {
	             if(currentMonth == 1 )
	            {
	            
	                    change=0;
	            }
	        }
	    }
	  
	    currentMonth += change;
	    currentDay = 0;
	    if(currentMonth > 12) {
	      currentMonth = 1;
	      currentYear++;
	    } else if(currentMonth < 1) {
	      currentMonth = 12;
	      currentYear--;
	    }

	    calendar = document.getElementById(calendarId);
	    calendar.innerHTML = calendarDrawTable();
	  }

	  this.changeYear = changeYear;
	  function changeYear(change) 
	  {
	    
	      if(change == -1)
	    {
	        
	        if(currentYear == 1970  )
	        {
	                   change=0;
	        }
	       
	         
	    }
	 
	        currentYear += change;
	        if(currentYear == getCurrentYear()  )
	        {
	            if(currentMonth > getCurrentMonth())
	                currentMonth=getCurrentMonth();
	        }
	        currentDay = 0;
	        calendar = document.getElementById(calendarId);
	        calendar.innerHTML = calendarDrawTable();
	    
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

	  function calendarDrawTable() {

		  
		  var year_new=document.acting_arrangement.syear.value;
		  if(year_new=="")
		  {
			  alert("please Enter Year");
		  }
		  
		  var month_new=document.acting_arrangement.smonth.value;
		  var sele_month=document.acting_arrangement.smonth.selectedIndex;
		  if(month_new=="" && sele_month==0)
		  {
			  alert("please Choose Month");
		  }
		 // alert("year  "+year_new+"            month  "+month_new);
	    var dayOfMonth = 1;
	    var validDay = 0;
	    var startDayOfWeek = getDayOfWeek(year_new, month_new, dayOfMonth);
	    var daysInMonth = getDaysInMonth(year_new, month_new);
	    var css_class = null; //CSS class for each day

	    var table = "<table cellspacing='0' cellpadding='0' border='0'>";
	    table = table + "<tr class='header'>";
	    table = table + "  <td colspan='2' class='previous'><a href='javascript:changeCalendarControlMonth(-1);'>&lt;</a> <a href='javascript:changeCalendarControlYear(-1);'>&laquo;</a></td>";
	    table = table + "  <td colspan='3' class='title'>" + months[month_new-1] + "<br>" + year_new + "</td>";
	    table = table + "  <td colspan='2' class='next'><a href='javascript:changeCalendarControlYear(1);'>&raquo;</a> <a href='javascript:changeCalendarControlMonth(1);'>&gt;</a></td>";
	    table = table + "</tr>";
	    table = table + "<tr><th>S</th><th>M</th><th>T</th><th>W</th><th>T</th><th>F</th><th>S</th></tr>";

	    for(var week=0; week < 6; week++) {
	      table = table + "<tr>";
	      for(var dayOfWeek=0; dayOfWeek < 7; dayOfWeek++) {
	        if(week == 0 && startDayOfWeek == dayOfWeek) {
	          validDay = 1;
	        } else if (validDay == 1 && dayOfMonth > daysInMonth) {
	          validDay = 0;
	        }

	        if(validDay) {
	          if (dayOfMonth == selectedDay && year_new == selectedYear && month_new == selectedMonth) {
	            css_class = 'current';
	          } else if (dayOfWeek == 0 || dayOfWeek == 6) {
	            css_class = 'weekend';
	          } else {
	            css_class = 'weekday';
	          }
	       table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+year_new+","+month_new+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
	      
	       
	          //table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
	          dayOfMonth++;
	        } else {
	          table = table + "<td class='empty'>&nbsp;</td>";
	        }
	      }
	      table = table + "</tr>";
	    }

	    table = table + "<tr class='header'><th colspan='7' style='padding: 3px;'><a href='javascript:clearCalendarControl();'>Clear</a> | <a href='javascript:hideCalendarControl();'>Close</a></td></tr>";
	    table = table + "</table>";

	    return table;
	  }

	  this.show = show;
	  function show(field) {
	    can_hide = 0;
	 
	    // If the calendar is visible and associated with
	    // this field do not do anything.
	    if (dateField == field) {
	      return;
	    } else {
	      dateField = field;
	    }
	     if(dateField) {
	      try {
	        var dateString = new String(dateField.value);
	        var dateParts = dateString.split("/");
	        
	        selectedDay = parseInt(dateParts[0],10);
	        selectedMonth = parseInt(dateParts[1],10);
	        selectedYear = parseInt(dateParts[2],10);
	      } catch(e) {}
	    

	    }

	    if (!(selectedYear && selectedMonth && selectedDay)) {
	      selectedMonth = getCurrentMonth();
	      selectedDay = getCurrentDay();
	      selectedYear = getCurrentYear();
	    }

	    currentMonth = selectedMonth;
	    currentDay = selectedDay;
	    currentYear = selectedYear;

	    if(document.getElementById){

	      calendar = document.getElementById(calendarId);
	      calendar.innerHTML = calendarDrawTable(currentYear, currentMonth);

	      setProperty('display', 'block');


	      var fieldPos = new positionInfo(dateField);
	      var calendarPos = new positionInfo(calendarId);

	      var x = fieldPos.getElementLeft();
	      var y = fieldPos.getElementBottom();

	      setProperty('left', x + "px");
	      setProperty('top', y + "px");
	     
	      if (document.all) {
	        if(navigator.userAgent.indexOf('Opera')==-1)
	        setElementProperty('display', 'block', 'CalendarControlIFrame');
	        
	        setElementProperty('left', x + "px", 'CalendarControlIFrame');
	        setElementProperty('top', y + "px", 'CalendarControlIFrame');
	        setElementProperty('width', calendarPos.getElementWidth() + "px", 'CalendarControlIFrame');
	        setElementProperty('height', calendarPos.getElementHeight() + "px", 'CalendarControlIFrame');
	      }
	      
	/**/
	    }
	   
	  }

	  this.hide = hide;
	  function hide() {
	    if(dateField) {
	      setProperty('display', 'none');
	      setElementProperty('display', 'none', 'CalendarControlIFrame');
	      dateField = null;
	    }
	  }

	  this.visible = visible;
	  function visible() {
	    return dateField
	  }

	  this.can_hide = can_hide;
	  var can_hide = 0;
	}

	var calendarControl = new CalendarControl();

	function showCalendarControl(textField) {
	  // textField.onblur = hideCalendarControl;
	  calendarControl.show(textField);
	}

	function clearCalendarControl() {
	  calendarControl.clearDate();
	}

	function hideCalendarControl() {
	  if (calendarControl.visible()) {
	    calendarControl.hide();
	  }
	}

	function setCalendarControlDate(year, month, day) {
	  calendarControl.setDate(year, month, day);
	}

	function changeCalendarControlYear(change) {
	  calendarControl.changeYear(change);
	}

	function changeCalendarControlMonth(change) {
	  calendarControl.changeMonth(change);
	}

	document.write("<iframe id='CalendarControlIFrame' src='javascript:false;' frameBorder='0' scrolling='no'></iframe>");
	document.write("<div id='CalendarControl' ></div>");


//code end


