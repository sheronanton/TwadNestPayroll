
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
var req=false;
try
{
req=new ActiveXObject("Msxml2.XMLHTTP");
}catch(e1)
 {
    try{
    req=new ActiveXObject("Microsoft.XMLHTTP");
    }
    catch(e2)
    {
    req=false;
    }
 }
    if(!req && typeof XMLHttpRequest!='undefined')
        {
        req=new XMLHttpRequest();
        }
   return req;
}    


function getArrData()
{
	
	
	
	for(var ii=0;ii<newarray1.length;ii++)
	{
		var tempid=document.getElementById(newarray1[ii]);
		//alert(tempid.checked);
		
				
		if(tempid.checked==true)
		{
			tempche=tempche+1;

			var tre=(newarray1[ii])+"cgy";
			var payval=(newarray1[ii])+"value";
            
			var ele=document.getElementsByName(tre);
		    var payval=document.getElementsByName(payval);
           
			for(var n=0;n<ele.length;n++)
			{
				
					tempradi=tempradi+1;
					var sele_val=ele[n].value;
					var val_pay=payval[n].value;
					if(val_pay=="")
						val_pay=0;
					
					
					var strval=tre+'-'+sele_val+'-'+val_pay;
					checkkval.push(strval);
				

			}

		}

	}


}


function clear_rows(){

    try{
	var earnings=document.getElementById("earn");
    var child=earnings.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	earnings.removeChild(child[c]);
    }
}
catch(e)
{
}
    try{
    var deduction=document.getElementById("ded");
    var child=deduction.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	deduction.removeChild(child[c]);
    }
    }
    catch(e)
    {
    }
    try{
    var dedinst=document.getElementById("list");
    var child=dedinst.childNodes;
    for(var c=child.length-1;c>=4;c--)
    {
    	//alert("Hello");
    	dedinst.removeChild(child[c]);
    } 
    }
    catch(e)
    {
    }
    
    try{
        var dedinst=document.getElementById("brkid");
        var child=dedinst.childNodes;
        for(var c=child.length-1;c>=0;c--)
        {
        	//alert("Hello");
        	dedinst.removeChild(child[c]);
        } 
        }
        catch(e)
        {
        }
    document.getElementById("rev_no").checked=true;
  //  document.getElementById("seventh").checked=true;
    document.getElementById("new_payband").selectedIndex=0;
    document.getElementById("new_gpay").selectedIndex=0;
    document.getElementById("paylist_0").selectedIndex=0;
    document.getElementById("new_effdate").value="";
    document.getElementById("inst_amt_0").value="";
    document.getElementById("inst_cur_0").value="";
    document.getElementById("inst_tot_0").value="";
    document.getElementById("multi_0").checked=true;
    document.getElementById("delete_0").style.display='none';
    document.getElementById("another_0").style.display='';
    document.getElementById("inst_cur_0").style.display='';
    document.getElementById("inst_tot_0").style.display='';
    document.getElementById("paylist_0").disabled=false;
    document.getElementById("inst_amt_0").readOnly=false;
    document.getElementById("inst_cur_0").readOnly=false;
    document.getElementById("inst_tot_0").readOnly=false;
    document.getElementById("multi_0").disabled=false;
    document.getElementById("delete_0").disabled=false;
    document.getElementById("another_0").disabled=false;
}
function getband(){
	
	var empid=document.getElementById("txtEmployeeid").value;
	var smonth=document.getElementById("smonth").value;
	var syear=document.getElementById("syear").value;
	
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getband&empid="+empid+"&syear="+syear+"&smonth="+smonth;
  
	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    { 
    	getresponse(req);
    }
    req.send(null);
   
	 
	
}
function getresponse(req){
	 if(req.readyState==4)
	    {
	      if(req.status==200)
	       {   
	    	  
	          //alert(req.responseText); 
	            bandresponse=req.responseXML.getElementsByTagName("response")[0];
	            tagComm=bandresponse.getElementsByTagName("command")[0];
	            cmd=tagComm.firstChild.nodeValue;
	           
	           if(cmd=="getband")
	           {
	        	    fl =  bandresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        	  if(fl=="success"){
	        		
	        		  var cntlen=bandresponse.getElementsByTagName("cnt").length;
	        		  
	        		  if(cntlen>0){
	        		  
	        		  var smonth=document.getElementById("smonth").value;
	        			var syear=document.getElementById("syear").value;
	        		  var levlofpay=bandresponse.getElementsByTagName("levlofpay")[0].firstChild.nodeValue;
	        		  var rebasic=bandresponse.getElementsByTagName("rebasic")[0].firstChild.nodeValue;
	        		  var payband=bandresponse.getElementsByTagName("payband")[0].firstChild.nodeValue;
	        		  var gradepay=bandresponse.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
	        		  var pay_flag=bandresponse.getElementsByTagName("pay_flag")[0].firstChild.nodeValue;
	        		 // alert(pay_flag)
	        		  
	        		  if(pay_flag=="Y"){
	        			document.getElementById("levelofPay").value=levlofpay;
	              		document.getElementById("reBasic").value=rebasic;
	              		
	              		if(syear==2018 && smonth>=4){	            
		              		document.getElementById("payBand").style.display="none";
		              		document.getElementById("gradePay").style.display="none";
		              		document.getElementById("payLevelCom").style.display="";
		              		document.func_as_pay_ele_form.new_comm[0].setAttribute('checked','checked'); 

	              		}else{
	              			document.getElementById("payBand").style.display="";
		              		document.getElementById("gradePay").style.display="";
		              		document.getElementById("payLevelCom").style.display="none";
		              		document.func_as_pay_ele_form.new_comm[1].setAttribute('checked','checked'); 
	              		}
	              		document.func_as_pay_ele_form.new_comm[0].setAttribute('checked','checked');
	        		  }else if(pay_flag=="N"){
	        			  
	        			 // alert("inside pay flag"+payband+"gradepay"+gradepay)
	        			  
	        			 document.getElementById("new_payband").value=payband;
	        			  
	        			 
		              	
	        			  
	        			document.getElementById("payLevelCom").style.display="none";
	              		document.getElementById("payBand").style.display="";
	              		document.getElementById("gradePay").style.display="";
	              		document.getElementById("levelofPay").value="";
	              		document.getElementById("reBasic").value="";
	              		document.func_as_pay_ele_form.new_comm[1].setAttribute('checked','checked'); 
	        		  }
	        		  getBreakup();
	        		   
	        	     }
	        		  
	        		 // 
	        	  }
	        	 // getBreakup();
	        	  }
	          
	           }
	    }
	// getBreakup();
}
function getBreakup()
{
	
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0)
	{
		
		alert("Enter Salary Year");
		clear_rows();
	}
	else{
	clear_rows();
	   

	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	
		
	

	   var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=Breakup&employee="+txtEmployeeid+"&syear="+syear+"&smonth="+smonth;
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
    	  
          //alert(req.responseText); 
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
           var tagCommand=baseResponse.getElementsByTagName("command")[0];
           var command=tagCommand.firstChild.nodeValue;
           
           if(command=="Breakupno")
           {
        	   var breaklength=baseResponse.getElementsByTagName("breakupdetails").length;
        	   var tables=document.getElementById("earn");
               var row1=document.createElement("tr");
               var td1=document.createElement("td");
               td1.setAttribute("class", "tdH");
               var pay_id=document.createTextNode("Pay Element");
               td1.setAttribute("align", "center");
               td1.appendChild(pay_id);               
               row1.appendChild(td1);
              
              var td1=document.createElement("td");
              td1.setAttribute("class", "tdH");
              var pay_id=document.createTextNode("Pay Amount");
              td1.setAttribute("align", "center");            
              td1.appendChild(pay_id);              
              row1.appendChild(td1);
              
              var wid=60/parseInt(breaklength);
              var cols=parseInt(breaklength)+2;
              col=parseInt(cols/2);
              var newtab=document.getElementById("brkid");
              for(var i=0;i<breaklength;i++)
              { 
            	  
            	  var ros=document.createElement("tr");
           	   	 var td=document.createElement("td");
                 var breakupno=baseResponse.getElementsByTagName("breakup")[i].firstChild.nodeValue;
                 var period=baseResponse.getElementsByTagName("period")[i].firstChild.nodeValue;        
                 var NO_OF_DAYS=baseResponse.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;        
                 var text=document.createTextNode(breakupno+"-"+period);
                 
                 td.appendChild(text);
                 td.setAttribute("align", "center");
                 td.setAttribute("class", "tdH");
                 row1.appendChild(td);  
                 break_slno[i]=breakupno;
                 
                 var td1=document.createElement("td");
                 var text1=document.createTextNode(breakupno);
                 td1.appendChild(text1);
                 td1.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1);  
                 
                 var td1=document.createElement("td");
                 var text1=document.createTextNode(period);
                 td1.appendChild(text1);
                 td1.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1); 
                 
                 
                 
                 var td1=document.createElement("td");
                 var text1=document.createTextNode(NO_OF_DAYS);
                 td1.appendChild(text1);
                 td1.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1); 
                 
                 
                 
                 var td1=document.createElement("td");
                 var pay=document.createElement("input");
                 pay.setAttribute("type", "radio");
                 pay.setAttribute("name", "brk_"+breakupno);
                 pay.setAttribute("id", "brk_yes_"+breakupno);
                 
                 td1.setAttribute("align", "center");   
//                 td1.setAttribute("class", "tdH");
                 td1.appendChild(pay); 
                 var text1=document.createTextNode("YES");
                 td1.appendChild(text1);
                 
                 
                 var pay1=document.createElement("input");
                 pay1.setAttribute("type", "radio");
                 pay1.setAttribute("name", "brk_"+breakupno);
                 pay1.setAttribute("id", "brk_no_"+breakupno);
                 pay1.setAttribute("checked", "checked");
                 td1.setAttribute("align", "center");   
//                 td1.setAttribute("class", "tdH");
                 td1.appendChild(pay1); 
                 var text2=document.createTextNode("NO");
                 td1.appendChild(text2);
                 
                 
                 td1.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1);
                 newtab.appendChild(ros);
                 
                 
                 
                 
              }
             tables.appendChild(row1);
        	   
             var paylength=baseResponse.getElementsByTagName("payelement").length;
             var num=0,ded=0;
             for(var j=0;j<paylength;j++)
             {
            	   tables="";
            	   var pay_id=baseResponse.getElementsByTagName("payelemtn_id")[j].firstChild.nodeValue;
            	   var pay_desc=baseResponse.getElementsByTagName("payelement_desc")[j].firstChild.nodeValue;
            	   var pay_type=baseResponse.getElementsByTagName("payelement_type")[j].firstChild.nodeValue;
            	   pay_elements[j]=pay_id;
            	   element_type[j]=pay_type;
            	   if(pay_type=="E")
            	   {
            		   tables=document.getElementById("earn");
                 	   var row=document.createElement("tr");
                	   
                       var td1=document.createElement("td");
                       var check=document.createElement("input");
                       check.setAttribute("type", "checkbox");
                       check.setAttribute("name", pay_id);
                       check.setAttribute("id", pay_id);
                       check.setAttribute("onclick", 'enablefield('+j+')');              
                       td1.appendChild(check);
                       var pay=document.createTextNode("   "+pay_id +" - " + pay_desc);
                      
                       td1.setAttribute("align", "center");
                       td1.appendChild(pay);                   
                       row.appendChild(td1); 
                       
                       var td1=document.createElement("td");
                       if(pay_id!="E06" && pay_id!="E07" && pay_id!="E01" && pay_id!="E05"){
                    	  
                    		
                      var check=document.createElement("input");
                       check.setAttribute("type", "text");
                       check.setAttribute("name", pay_id+"_amt");
                       check.setAttribute("id", pay_id+"_amt");
                       check.setAttribute("maxlength", '6');
                       check.setAttribute("size", "15");   
                       
                       check.setAttribute("onblur", 'checking_fields('+j+')');
                       
                       check.setAttribute("readonly", "readonly");
                       check.setAttribute("onkeypress", "return numbersonly1(event)"); 
                       td1.appendChild(check);  
                      
                          
                   
                      
                       }
                       row.appendChild(td1);   
                       
                      
                           for(var k=0;k<breaklength;k++)
                           {
                        	   var slno=baseResponse.getElementsByTagName("breakup")[k].firstChild.nodeValue;
                        	   var td1=document.createElement("td");
                        	   
                        	   
                               var field=document.createElement("input");
                               if(pay_id=="E06" || pay_id=="E07" || pay_id=="E01" || pay_id=="E05"){
                            	   field.setAttribute("type", "text");     
                            	   field.setAttribute("maxlength", '6');
                                   field.setAttribute("readonly", "readonly"); 
                                   field.setAttribute("size", "15");   
                                   if(pay_id=="E01")
                                   {
                                	   field.setAttribute("onblur", "getDA('"+slno+"')");
                                	  // alert(pay_id+"_amt");
                                   }
                               }
                               else{
                            	      
                            	   field.setAttribute("type", "checkbox");                       
                                   field.setAttribute("disabled", "disabled"); 
                               }
                               field.setAttribute("name", pay_id+"_"+slno);
                               field.setAttribute("id", pay_id+"_"+slno);       
                               td1.appendChild(field);                      
                               td1.setAttribute("align", "center");                            
                               row.appendChild(td1);            
                           }
                           
                           
                           tables.appendChild(row);
                       
                       
                       
                       
            		   
            	   }
            	   else if(pay_type=="D")
            	   {
            		    tables=document.getElementById("ded");
            		   	if(ded==0){
//            			   var rows=document.createElement("tr");
//                		   var td1=document.createElement("td");
//                           var pay=document.createTextNode("Already Pay Drawn");
//                           td1.setAttribute("align", "center");
//                           td1.setAttribute("colspan", "2");
//                           td1.setAttribute("class", "tdH");
//                           td1.appendChild(pay); 
//                           rows.appendChild(td1);
//                           for(var m=0;m<breaklength;m++)                    	   
//                           {
//                        	   var td1=document.createElement("td");
//                               var pay=document.createElement("input");
//                               pay.setAttribute("type", "checkbox");
//                               pay.setAttribute("name", "drawn_"+break_slno[m]);
//                               pay.setAttribute("id", "drawn_"+break_slno[m]);                           
//                               td1.setAttribute("align", "center");   
//                               td1.setAttribute("class", "tdH");
//                               td1.appendChild(pay); 
//                               rows.appendChild(td1);
                        	   
//                           }
            			   
//                           document.getElementById("earn").appendChild(rows);
                           
                           
                           
                           var rows=document.createElement("tr");
                		   var td1=document.createElement("td");
                           var pay=document.createTextNode("Payelement");
                           td1.setAttribute("align", "center");
                           td1.setAttribute("colspan", "2");
                           td1.setAttribute("class", "tdH");
                           td1.appendChild(pay); 
                           rows.appendChild(td1);
                           
                           var td1=document.createElement("td");
                           var pay=document.createTextNode("Deduction Amount");
                           td1.setAttribute("align", "center");
                           td1.setAttribute("colspan", breaklength);
                           td1.setAttribute("class", "tdH");
                           td1.appendChild(pay); 
                           rows.appendChild(td1);
                           tables.appendChild(rows);
                           
                           
                           var rows=document.createElement("tr");
                           
                		   var td1=document.createElement("td");
                           var pay=document.createTextNode("Deductions Breakup");
                           td1.setAttribute("align", "center");
                           td1.setAttribute("colspan", "2");
                           td1.appendChild(pay); 
                           rows.appendChild(td1);
                           
                           
                           var td1=document.createElement("td");
                           var pay=document.createElement("select");
                           pay.setAttribute("name", "deductionbreak");
                           pay.setAttribute("id", "deductionbreak");
                           for(var m=0;m<breaklength;m++)                    	   
                           {
                        	   var opt =document.createElement("option"); 
                               var text=document.createTextNode("BreakUP : "+break_slno[m]);
                               opt.setAttribute("value",break_slno[m]);
                               opt.appendChild(text);
                               pay.appendChild(opt);  
                           }
                           
                           td1.setAttribute("align", "center");
                           td1.setAttribute("colspan", breaklength);  
                           td1.appendChild(pay); 
                           rows.appendChild(td1);
                           
                           tables.appendChild(rows);
                           
                           
                           ded++;
            		   }
            		  
            		   	if(pay_id=='D01' || pay_id=='D05' || pay_id=='D07' || pay_id=='D08' || pay_id=='D44'  )
            		   	{
            		   	tab=document.getElementById("ded");
            		   	var row=document.createElement("tr");
                 	   
                        var td1=document.createElement("td");
                        var check=document.createElement("input");
                        check.setAttribute("type", "checkbox");
                        check.setAttribute("name", pay_id);
                        check.setAttribute("id", pay_id);
                        check.setAttribute("onclick", 'enablefield('+j+')');
                        td1.setAttribute("colspan", "2");
                        td1.appendChild(check);
                        var pay=document.createTextNode("   "+pay_id +" - " + pay_desc);
                        td1.setAttribute("align", "center");
                        td1.appendChild(pay);                   
                        row.appendChild(td1);      
                        
            		    var td1=document.createElement("td");
                        var check=document.createElement("input");
                        check.setAttribute("type", "text");
                        check.setAttribute("name", pay_id+"_amt");
                        check.setAttribute("id", pay_id+"_amt");
                        if(pay_id=="D05" || pay_id=="D01")
                        	check.setAttribute('onblur', 'Checkconstraint("'+pay_id+'")');
                        check.setAttribute("maxlength", '6');
                        check.setAttribute("size", "15");   
//                        check.setAttribute("onblur", 'checking_fields('+j+')');
                        check.setAttribute("readonly", "readonly");
                        check.setAttribute("onkeypress", "return numbersonly1(event)"); 
                        td1.appendChild(check);  
                        row.appendChild(td1);   
                        
                        tab.appendChild(row);
                        
            		   	}
            		   	else
            		   	{
            		   	   	num++;
            		   	 tabs=document.getElementById("paylist_0");
            		   	 //alert(tabs);
//            		   	  	var row=document.createElement("tr");
//            		   	  	
//            		   		var td1=document.createElement("td");
//                            var pay=document.createElement("select");
//                            pay.setAttribute("name", "paylist_0");
//                            pay.setAttribute("id", "paylist_0");
//                            var opt =document.createElement("option"); 
//                            var text=document.createTextNode("   "+pay_id +" - " + pay_desc);
//                            opt.setAttribute("value",pay_id);
//                            opt.appendChild(text);
//                            pay.appendChild(opt);  
            		   	 
            		   	tabs.options[num] = new Option(pay_id+"-"+pay_desc,pay_id);
            		
//                            
//                            td1.setAttribute("align", "center");                     
//                            td1.appendChild(pay); 
//                            row.appendChild(td1);
                          //  tabs.appendChild(pay);
                       
                          
            		   	}
            		   	
            		   	try
            		   	{
            		    field="D07_amt";
                 	   field1="D08_amt";
                 	   field2="D44_amt";
                 	   document.getElementById("D07").checked=true;
                 	   document.getElementById("D08").checked=true;
                 	   document.getElementById("D44").checked=true;
                 	
                 	   
                 	   document.getElementById(field).value="40";
                 	   document.getElementById(field1).value="20";
                 	   document.getElementById(field2).value="180";
            		   	}
            		   	catch(e)
            		   	{
            		   	}
            		   	
            	   }
            	 
             }
              
           }
           getDetails();
          
           
       }
    }
	
}


function getDetails(){
	var emp_id=document.getElementById("txtEmployeeid").value;
//	var payfix_ref=document.getElementById("payfix_ref").value;
//	var payfix_date=document.getElementById("new_payfix_date").value;
//	var payband=document.getElementById("new_payband").value;
//	var grad_pay=document.getElementById("new_gpay").value;
//	var eff_date=document.getElementById("new_effdate").value;
//	var purpose=document.getElementById("new_pay_fix").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getdetails&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;
	//alert(url);
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);

	
}

function getgradepay()
{
	
	var deduc_ele=document.getElementById("new_gpay");
    var child=deduc_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	deduc_ele.removeChild(child[c]);
    }
	var emp_id=document.getElementById("txtEmployeeid").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var band=document.getElementById("new_payband").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=grade&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&payband="+band;
//	alert(url);
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);

	

}
function loadgradepay(base)
{

    var count=base.getElementsByTagName("grade");
    var itemcombo=document.getElementById("new_gpay");
    for(var i=0;i<count.length;i++)
    {
       var PAY_ELEMENT_ID=base.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue;
       var PAY_ELEMENT_NAME=base.getElementsByTagName("GRADEPAY")[i].firstChild.nodeValue;
       var opt =document.createElement("option"); 
       var text=document.createTextNode(PAY_ELEMENT_NAME);
       opt.setAttribute("value",PAY_ELEMENT_ID);
       opt.appendChild(text);
       itemcombo.appendChild(opt);  
    }
//alert(GRADE_PAY_ID);
    document.getElementById("new_gpay").value=GRADE_PAY_ID;
    recentBasic();
}
function newload(serv)
{
	
var par="";
var url="";

if(serv=="grade")
{
	xmlHttpobj=getxmlhttpObject();
 par= document.getElementById("new_payband").value;
 url="../../../../Hrm_mst_Pay_Details?service="+serv+"&"+"key="+par;

 if(par=="0")
{
 //------------
 clear_drop("new_gpay");
 //--------------
return;
}
 xmlHttpobj.open("GET",url,true);
xmlHttpobj.onreadystatechange=function()
{
			if (xmlHttpobj.readyState==4 )
			{
				if(xmlHttpobj.status==200)
				{
				
					clear_drop("new_gpay");
					var val=xmlHttpobj.responseXML;
					var cld=val.getElementsByTagName('pay');
					var place=new Array();
					var place_id=new Array();
//					alert("test");
					for(var i=0;i<cld.length;i++)
					{
				    	var item = cld.item(i);
						var sourceStr = item.getElementsByTagName('grade').item(0).firstChild.data;
						place_id[i]=item.getElementsByTagName('grade').item(0).getAttribute("id");
						place[i]=sourceStr;
						//alert(place[i]+" "+place_id[i]);
					}
					createDropnew(place,place_id,'new_gpay');
					//createDronew_gpayp(place,place_id,'new_gpay');
				}
			}
	};
	
	xmlHttpobj.send(null);
}
return;
}


function clear_drop(id)
{
var size=document.getElementById(id).options.length;

	if(size!=1);
	{
		for(h=size;h>0;h--)
		
	{
	try{

	document.getElementById(id).remove(h);
		}
	catch (errorObject) {
//		alert(errorObject);
           
        }
}
}
}

function createDropnew(place,place_id,id,grad_pay)
{

cty_ele=document.getElementById(id);

try{
	if(place_id==null)
		place_id=place;
for(i=0;i<place.length;i++)
{	
option=document.createElement("OPTION");
option.text=place[i];
option.value=place_id[i];
cty_ele.add(option,null);
}
document.getElementById(id).value=GRADE_PAY_ID;

}
catch (errorObject) {
//alert(errorObject);
           
        }

}

function new_change(){
	
	if(document.getElementById("seventh").checked==true){
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
		document.getElementById("new_payband").disabled=true;
		document.getElementById("new_gpay").disabled=true;
	}
	else
	{
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
		document.getElementById("new_payband").disabled=false;
		document.getElementById("new_gpay").disabled=false;
	}
}


function clear_fix(){
	
	if(document.getElementById("rev_yes").checked==true)
	{
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
		document.getElementById("new_effdate").value="";
		document.getElementById("new_payfix_id").value=0;
		document.getElementById("new_payband").disabled=false;
		
		document.getElementById("new_effdate").disabled=false;
		document.getElementById("new_payfix_id").disabled=false;
		document.getElementById("new_gpay").disabled=false;
		
	}
	else
	{
		document.getElementById("newpays").style.display='';
		document.getElementById("new_payband").value=PAY_BAND_ID;
	
		document.getElementById("new_effdate").value=EFFECTIVE_FROM;
		document.getElementById("new_payfix_id").value=PAY_FIXATION_ID;
		
		document.getElementById("new_payband").disabled=true;
		
		document.getElementById("new_effdate").disabled=true;
		document.getElementById("new_payfix_id").disabled=true;
		document.getElementById("new_gpay").disabled=true;
		
		
//		newload('grade');
		getgradepay();
	}
	
}
function enablefield(newid)
{
	//alert(newid);
	 var payfield=pay_elements[newid]+"_amt";
	 
	 if(pay_elements[newid]!="E06" && pay_elements[newid]!="E07" && pay_elements[newid]!='D07' && pay_elements[newid]!='D08' && pay_elements[newid]!='D44' && pay_elements[newid]!='E01'  && pay_elements[newid]!='E05'){
	 if(document.getElementById(pay_elements[newid]).checked==true  ){
		 document.getElementById(payfield).readOnly=false;
	 }
		 else
		 {
			 document.getElementById(payfield).readOnly=true;
			 document.getElementById(payfield).value="";
		 }
	 }
	 
	 if(element_type[newid]=="E"){
 for(var i=0 ; i<break_slno.length;i++){
	 
	 
	 var field=pay_elements[newid]+"_"+break_slno[i];
	
	 if(pay_elements[newid]=="E06" || pay_elements[newid]=="E07" || pay_elements[newid]=="E01" || pay_elements[newid]=="E05"){
		 if(document.getElementById(pay_elements[newid]).checked==true)
		 document.getElementById(field).readOnly=false;
		 else
		 {
			 document.getElementById(field).readOnly=true;
			 document.getElementById(field).value="";
		 }
	 }
	 else 
	 {
		 if(document.getElementById(pay_elements[newid]).checked==true){
		 document.getElementById(field).disabled=false;
		 document.getElementById(field).checked=true;
		 }
		 else
		 {
			 document.getElementById(field).disabled=true;
			 document.getElementById(field).checked=false;
		 }
	 }

	
	
 }
	 }
	
}

function gettingpayElement()
{}




function processed(req)
{}
function Load_Previous()
{}

function call_chek(nn)
{}




var CheckingDisable=function()
{};


function AddPayElement(command)
{
	if(checkvalidation()==true)
	{	
		
		var office_id=document.getElementById("off_id").value;
		var unit_id=document.getElementById("cmbAcc_UnitCode").value;
		var acc_offid=document.getElementById("cmbOffice_code").value;
		var emp_id=document.getElementById("txtEmployeeid").value;
		var fix_id=document.getElementById("new_payfix_id").value;
		//var payfix_ref=document.getElementById("payfix_ref").value;
		//var payfix_date=document.getElementById("new_payfix_date").value;
		var payband=document.getElementById("new_payband").value;
		var grad_pay=document.getElementById("new_gpay").value;
		var eff_date=document.getElementById("new_effdate").value;
		//var purpose=document.getElementById("new_pay_fix").value;
		var syear=document.getElementById("syear").value;
		var smonth=document.getElementById("smonth").value;
		var associatebreakup=document.getElementById("deductionbreak").value;
		var breakup="";
		var type="";
		if(fix_id=="")
			fix_id=0;
		
		var purpose="OTH";
		
		var payfix_ref="test";
		var payfix_date="";
		
		
		var lvlpay=document.getElementById("levelPay").value;
		
		var paydrawn="";
		if(document.getElementById("seventh").checked==true)
			type=7;
		else
			type=6;
//alert(break_slno.length);
		if(break_slno.length>0){
		    for(var i=0;i<break_slno.length;i++){
			    var fiel="brk_yes_"+break_slno[i];
			      if(document.getElementById(fiel).checked==true)
			         paydrawn=paydrawn+"&paydrawn=Y&breaks="+break_slno[i];
			      else
			         paydrawn=paydrawn+"&paydrawn=N&breaks="+break_slno[i];
		}

		var surl="";
		var payvalue="";
		var newval=0;
		var slnoval=0;
		for(var j=0;j<pay_elements.length;j++){
			if(element_type[j]=="E" || pay_elements[j]=="D01" || pay_elements[j]=="D05" || pay_elements[j]=="D07" || pay_elements[j]=="D08" || pay_elements[j]=="D44"){
			  if(document.getElementById(pay_elements[j]).checked==true){
			     if(element_type[j]=="E"){
			        for(var i=0;i<break_slno.length;i++){
			     	    slnoval=break_slno[i];
				           if(pay_elements[j]=="E06" || pay_elements[j]=="E07" || pay_elements[j]=="E01"  || pay_elements[j]=="E05"){
					         var val=document.getElementById(pay_elements[j]+"_"+break_slno[i]).value;
					           if(val!="" || val!=0)
						            surl=surl+"&payelement="+pay_elements[j]+"&breakup="+break_slno[i]+"&payvalue="+val;
					            }
				               else{
				                    var val=document.getElementById(pay_elements[j]+"_amt").value;
			            	           if(document.getElementById(pay_elements[j]+"_"+break_slno[i]).checked==true)
					                     surl=surl+"&payelement="+pay_elements[j]+"&breakup="+break_slno[i]+"&payvalue="+val;
				                   }
			                   }
			        }
			        else{
				    	 var val=document.getElementById(pay_elements[j]+"_amt").value;
				    	 if(val!="" || val!=0)
						 surl=surl+"&payelement="+pay_elements[j]+"&breakup="+associatebreakup+"&payvalue="+val;
			      }
			 newval++;
			}
		 }	
		}

//alert("Hello");
		var check=0;
		if(payelement_list.length>0)
		{
		  for(var m=0;m<payelement_list.length;m++){
				 try{
						var element="paylist_"+m;
						var amount="inst_amt_"+m;
						var current="inst_cur_"+m;
						var total="inst_tot_"+m;
						var payelement=document.getElementById(element).value;
						var amt=document.getElementById(amount).value;
						
						if(document.getElementById("one_"+m).checked==true){
							surl=surl+"&dedelement="+payelement+"&dedamt="+amt+"&br="+associatebreakup+"&curinst=0&totinst=0";
							check++;
						}
						else if(document.getElementById("multi_"+m).checked==true){
							var cur=document.getElementById(current).value;
							var tot=document.getElementById(total).value;
							surl=surl+"&dedelement="+payelement+"&dedamt="+amt+"&curinst="+cur+"&totinst="+tot+"&br="+associatebreakup;
							check++;
						}
					
				}
			    catch(e){
		        }
		    }
		}
		else{
			surl=surl+"&dedelement=NO&dedamt=0&br="+associatebreakup+"&curinst=0&totinst=0";
			check++;
		}
		
		if(check==0){
			surl=surl+"&dedelement=NO&dedamt=0&br="+associatebreakup+"&curinst=0&totinst=0";
		}



		var basic=document.getElementById("E01_"+slnoval).value;
		var special=document.getElementById("E02_amt").value;
		var personal=document.getElementById("E03_amt").value;
		var personal5=document.getElementById("E04_amt").value;
		
		if(basic=="")
			basic=0;
		if(special=="")
			special=0;
		if(personal=="")
			personal=0;
		if(personal5=="")
			personal5=0;
		if(newval==0){
			alert("Atleast Check One payElement ");
			return false;
		}
		else{
			var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command="+command+"&office_id="+office_id+"&unit_id="+unit_id+"&acc_offid="+acc_offid;
			url=url+"&emp_id="+emp_id+"&payfix_ref="+payfix_ref+"&payfix_date="+payfix_date+"&payband="+payband+"&grad_pay="+grad_pay+"&eff_date="+eff_date;
			url=url+"&lvlpay="+lvlpay+"&purpose="+purpose+"&syear="+syear+"&smonth="+smonth+"&fix_id="+fix_id+"&type="+type+"&basic="+basic+"&special="+special+"&personal="+personal+"&personal5="+personal5+surl+paydrawn;
			//alert(url);
			
			var req=getxmlhttpObject();
			req.open("POST",url,true);
			req.onreadystatechange=function(){ 
			    newresponse(req);
			 }
			req.send(null);
		   }
	}
	else{
			apprise('Please Go to Edit Report Period, atleast One Report period need for proccessing', {'verify':true}, function(r){
				    if(r){
				    	   editperiod();
				        }
				    else{
				      
				        }
				    });

	//alert("Please Go to Edit Report Period, atleast One Report period need for processing ");
             }
       }
}
function newresponse(req){
    if(req.readyState==4)
    {
      if(req.status==200)
       {  
    	// alert(req.responseText);
    	var   baseresponse = req.responseXML.getElementsByTagName("response")[0]; 
  		command =baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
  		
  		flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
  		//alert(flag);
  		if(command=="ADD"){
  			if(flag=="success"){
  				alert("Record Added Successfully");
  				
  			}
  				else
  				{
  					alert("Failure to add Record");
  				}
  			javascript:location.reload(true);
  			}
	
  		
  		else if(command=="validate"){
  			if(flag=="success"){
  				alert("Record validated Successfully");
  			}else
  				{
  					alert("Failure to add Record");
  				}
  			javascript:location.reload(true);
  			}
  		else if(command=="grade"){
  			if(flag=="success"){
  				
  				loadgradepay(baseresponse);
  			}
  				
  			}
  		else if(command=="getEmployee"){
  			if(flag=="success"){
  				document.getElementById("newpays").style.display='';
  				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
  				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
  				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
  				//var levelPay= baseresponse.getElementsByTagName("levelPay")[0].firstChild.nodeValue;
  				
  				var pay_flag=baseresponse.getElementsByTagName("pay_flag")[0].firstChild.nodeValue;
  				var reBasic=baseresponse.getElementsByTagName("reBasic")[0].firstChild.nodeValue;
  				if(baseresponse.getElementsByTagName("levelPay")[0].firstChild!=null){
  				var levelPay=baseresponse.getElementsByTagName("levelPay")[0].firstChild.nodeValue;
  				}
  				
  				//var PAY_BAND_CODE=baseresponse.getElementsByTagName("PAY_BAND_CODE")[0].firstChild.nodeValue;
  				//var GRADEPAY_CODE=baseresponse.getElementsByTagName("GRADEPAY_CODE")[0].firstChild.nodeValue;
  				
            	var payDesc=null;
            	//alert(pay_flag)
            	if(pay_flag=="Y"){
            		payDesc="7th Pay";
            		document.func_as_pay_ele_form.new_comm[0].setAttribute('checked','checked'); 
            		//document.getElementById("levelofPay").value=levelPay;
            		//document.getElementById("reBasic").value=reBasic;
            		document.getElementById("payBand").style.display="none";
            		document.getElementById("gradePay").style.display="none";
            		document.getElementById("payLevelCom").style.display="";
            		document.getElementById("payComm").innerHTML="<span style='font-weight:bold;color:#008000'>"+payDesc+"</span>";
            	    
            		
            		
            	
            	}else if(pay_flag=="N"){
            	
            		document.func_as_pay_ele_form.new_comm[1].setAttribute('checked','checked'); 
            		payDesc="6th Pay";
            		//alert("paydesc"+PAY_BAND_CODE)
            		// document.getElementById("new_payband").value=PAY_BAND_CODE;
            		//alert("fjiosdjio")
            		document.getElementById("payLevelCom").style.display="none";
            		document.getElementById("payBand").style.display="";
            		document.getElementById("gradePay").style.display="";
            		document.getElementById("levelofPay").value="";
            		document.getElementById("reBasic").value="";
            		
            		document.getElementById("payComm").innerHTML="<span style='font-weight:bold;color:#FF0000'>"+payDesc+"</span>";
            	}
  				
  				document.getElementById("emp_name").value=empname;
  				document.getElementById("desg").value=DESIGNATION;
  				document.getElementById("levelPay").value=levelPay;
  				
  				
  			}
  			else
  			{
  				//alert("Come here");
  				document.getElementById("txtEmployeeid").value="";
  				document.getElementById("emp_name").value="";
  				document.getElementById("desg").value="";
  			}
  			clear_rows();
  			
  			}
  		else if(command=="recentBasic")
  		{
  			if(flag=="success"){
  				var basicpay= baseresponse.getElementsByTagName("basicpay")[0].firstChild.nodeValue;
  				var element="E01";
  				for(var j=0;j<break_slno.length;j++){
  	  				try{
  	  				    	var slno =  break_slno[j];
  	  						var field=element+"_amt";
  							var sl=element+"_"+slno;
  							document.getElementById(element).checked=true;
  				//alert("sl=====>"+sl)
  	  							if(element=="E06" || element=="E07" || element=="E01"  || element=="E05"){
  	  								//alert(basicpay)
  	  								//document.getElementById(sl).value=payval;  								
  	  								document.getElementById(sl).readOnly=false;
  	  								document.getElementById(sl).value=basicpay;
  	  							    getDA(slno);
  	  							
  	  							}	
  	  				}
  	  				catch(e)
  	  				{
  	  				}
  	  					}
  			}
  			// getband();
  		}
  		else if(command=="lastpaydrawn")
  		{
  			if(flag=="success"){
  				
  				 try{
		         	  var count =  baseresponse.getElementsByTagName("count");
		         	 try{
		         		
		         		 if(count.length>0)
		         		 {
		         			document.getElementById("D07").checked=false;  
		  					document.getElementById("D08").checked=false;
		  					document.getElementById("D44").checked=false;
		         		 }
		         	
		         
		         	 }
		         	 catch(e){
		         	 }
		         	 var newnum=0;
		         	 newnum=parseInt(newnum);
		         	 //alert(break_slno.length);
  				for(var p=0;p<count.length;p++){
  				
  				var element =  baseresponse.getElementsByTagName("payelement")[p].firstChild.nodeValue;
  				
  				var payval =  baseresponse.getElementsByTagName("pay_val")[p].firstChild.nodeValue;
  				
  				var currentinst =  baseresponse.getElementsByTagName("currentinst")[p].firstChild.nodeValue;
  				var totalinst =  baseresponse.getElementsByTagName("totalinst")[p].firstChild.nodeValue;
  				var PAY_ELEMENT_TYPE_ID =  baseresponse.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[p].firstChild.nodeValue;
  			

  				if(PAY_ELEMENT_TYPE_ID=='E' || element=='D01' || element=='D05' || element=='D07' || element=='D08'  || element=='D44')
  				{
  					for(var j=0;j<break_slno.length;j++){
  						
  				try{
  					    var slno =  break_slno[j];
  						var field=element+"_amt";
						var sl=element+"_"+slno;
						//alert("sl-----"+sl+"payval-->"+payval);
						document.getElementById(element).checked=true;
			
  							if(element=="E06" || element=="E07" || element=="E01"  || element=="E05"){
  								//document.getElementById(sl).value=payval;  								
  								document.getElementById(sl).readOnly=false;
  								document.getElementById(sl).value=payval;
  							}
  							else{
  								
  	  							document.getElementById(field).value=payval;  	  							
  	  							document.getElementById(sl).checked=true;
  	  							document.getElementById(field).readOnly=false;
  	  			
  							}
  							if(element!='D07' && element!='D08' && element!='D44'){
  								
  					
  								var fiel=element+"_"+break_slno[j];
  								if(element=="E06" || element=="E07" || element=="E01" || element=="E05")
  									document.getElementById(fiel).readOnly=false;
  								else
  								{
  								document.getElementById(fiel).disabled=false;
  								document.getElementById(fiel).readOnly=false;
  								}
  							
  							
  							}
  				}
  				catch(e)
  				{
  				}
  					}
  				}
  				else
  				{
  					
  					loadnewelement(newnum,element,payval,currentinst,totalinst,"CR");
  					newnum++;
  					
  				}

  				
  				}
				}
				catch(e)
				{
				}
  				
//  				newload('grade');
				
  			}
  			getgradepay();
  			
  		}
  		else if(command=="getDetails"){
  			if(flag=="success"){
				try{
		         	   PAY_FIXATION_ID= baseresponse.getElementsByTagName("PAY_FIXATION_ID")[0].firstChild.nodeValue;
		         	 
//		         	   var PAY_FIX_ORDER_REF_NO=baseResponse.getElementsByTagName("PAY_FIX_ORDER_REF_NO")[0].firstChild.nodeValue;
//		         	   var PAY_FIX_ORDER_REF_DATE=baseResponse.getElementsByTagName("PAY_FIX_ORDER_REF_DATE")[0].firstChild.nodeValue;
		         	   EFFECTIVE_FROM=  baseresponse.getElementsByTagName("EFFECTIVE_FROM")[0].firstChild.nodeValue;
//		         	   var PAY_FIX_PURPOSE_ID=baseResponse.getElementsByTagName("PAY_FIX_PURPOSE_ID")[0].firstChild.nodeValue;
		         	   APPLICABLE_PAY_COMMSN=  baseresponse.getElementsByTagName("APPLICABLE_PAY_COMMSN")[0].firstChild.nodeValue;
		         	   PAY_BAND_ID=  baseresponse.getElementsByTagName("PAY_BAND_ID")[0].firstChild.nodeValue;
		         	   GRADE_PAY_ID=  baseresponse.getElementsByTagName("GRADE_PAY_ID")[0].firstChild.nodeValue;
		      		
		         	  // alert("--->"+PAY_FIXATION_ID+"--"+APPLICABLE_PAY_COMMSN+"--"+PAY_BAND_ID+"---"+GRADE_PAY_ID);
		         	   
		         	   document.getElementById("new_payfix_id").value=PAY_FIXATION_ID;
//		         	   document.getElementById("payfix_ref").value=PAY_FIX_ORDER_REF_NO;
//		         	   document.getElementById("new_payfix_date").value=PAY_FIX_ORDER_REF_DATE;
		         	   document.getElementById("new_payband").value=PAY_BAND_ID;
//		         	   document.getElementById("new_gpay").value=;
		         	   document.getElementById("new_effdate").value=EFFECTIVE_FROM;
//		         	   document.getElementById("new_pay_fix").value=PAY_FIX_PURPOSE_ID;
		         	   
		         	   document.getElementById("new_payband").disabled=true;
		      		
		         	   document.getElementById("new_effdate").disabled=true;
		         	   document.getElementById("new_payfix_id").disabled=true;
		         	   document.getElementById("new_gpay").disabled=true;
		         	   
				}
				catch(e){
					document.getElementById("rev_yes").checked=true;
					clear_fix();
					document.getElementById("newpays").style.display='none';
				}
				try{
		         	  var count =  baseresponse.getElementsByTagName("count");
		         	 try{
		         		 if(count.length>0){
		         			document.getElementById("D07").checked=false;  
		  					document.getElementById("D08").checked=false;
		  					document.getElementById("D44").checked=false;
		         		 }
		         		
		         		var pay =  baseresponse.getElementsByTagName("pay");
		         		for(var q=0;q<pay.length;q++){
		         			var REP_PERD_BREAKUP_SLNO =  baseresponse.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[q].firstChild.nodeValue;
		      				var PAY_DRAWN =  baseresponse.getElementsByTagName("PAY_DRAWN")[q].firstChild.nodeValue;
		      				var PROCESS_FLOW_ID =  baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[q].firstChild.nodeValue;
		      				if(PAY_DRAWN=='Y')
		      					document.getElementById("brk_yes_"+REP_PERD_BREAKUP_SLNO).checked=true;
		      				else
		      					document.getElementById("brk_no_"+REP_PERD_BREAKUP_SLNO).checked=true;
		      				
		      				if(PROCESS_FLOW_ID=="FR"){
		      					document.getElementById("brk_yes_"+REP_PERD_BREAKUP_SLNO).disabled=true;
		      					document.getElementById("brk_no_"+REP_PERD_BREAKUP_SLNO).disabled=true;
		      				}
		         		}
		         	 }
		         	 catch(e){
		         	 }
		         	 var newnum=0;
		         	 newnum=parseInt(newnum);
		         	 if(count.length>0)
	         		 {
	         			
	         		 
  				for(var p=0;p<count.length;p++){
  				var element =  baseresponse.getElementsByTagName("payelement")[p].firstChild.nodeValue;
  				var slno =  baseresponse.getElementsByTagName("breakslno")[p].firstChild.nodeValue;
  				var payval =  baseresponse.getElementsByTagName("pay_val")[p].firstChild.nodeValue;
  				var flow =  baseresponse.getElementsByTagName("flow_id")[p].firstChild.nodeValue;
  				
  				var currentinst =  baseresponse.getElementsByTagName("currentinst")[p].firstChild.nodeValue;
  				var totalinst =  baseresponse.getElementsByTagName("totalinst")[p].firstChild.nodeValue;
  				var PAY_ELEMENT_TYPE_ID =  baseresponse.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[p].firstChild.nodeValue;
  				
  				if(PAY_ELEMENT_TYPE_ID=='D')
  					document.getElementById("deductionbreak").value=slno;

  				if(PAY_ELEMENT_TYPE_ID=='E' || element=='D01' || element=='D05' || element=='D07' || element=='D08'  || element=='D44')
  				{
  				
  				try{
  					
  						var field=element+"_amt";
						var sl=element+"_"+slno;
						document.getElementById(element).checked=true;
						if(flow=="FR")
						{
						document.getElementById(element).disabled=true;
						document.getElementById("add").disabled=true;
  				}
  							if(element=="E06" || element=="E07" || element=="E01" || element=="E05"){
  								
  								document.getElementById(sl).value=payval;
  								if(flow=="FR")
  									document.getElementById(sl).readOnly=true;
  								else
  								document.getElementById(sl).readOnly=false;
  							}
  							else
  							{
  								
  	  							document.getElementById(field).value=payval;  	  							
  	  							document.getElementById(sl).checked=true;
  	  							document.getElementById(field).readOnly=false;
  	  							
  	  						if(flow=="FR")
  	  						{
  	  						document.getElementById(element).disabled=true;
  	  						document.getElementById(field).readOnly=true;
  	  						document.getElementById("deductionbreak").disabled=true;
  	  						
  	  						}
  							}
  							if(flow!="FR" && element!='D07' && element!='D08' && element!='D44'){
  								
  							for(var i=0;i<break_slno.length;i++){
  								var fiel=element+"_"+break_slno[i];
  								if(element=="E06" || element=="E07" || element=="E01"  || element=="E05")
  									document.getElementById(fiel).readOnly=false;
  								else
  								{
  								document.getElementById(fiel).disabled=false;
  								}
  							}
  							
  							}
  				}
  				catch(e)
  				{
  				}
  				}
  				else
  				{
  					
  					loadnewelement(newnum,element,payval,currentinst,totalinst,flow);
  					newnum++;
  					
  				}
  				}

				getgradepay();
  				}
		         	 else
		         	 {
		         		
		         		lastpaydrawn();
		         	 }
				}
				catch(e)
				{
					
					lastpaydrawn();
				}
  				
//  				newload('grade');
  			}
  			else
  				lastpaydrawn();
  				
  			}
  			
  		}
       }
    }



//*********************************************** GET EMPLOYEE LAST PAY DETAILS ************************************
function lastpaydrawn(){
	
	var emp_id=document.getElementById("txtEmployeeid").value;

	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=lastpaydrawn&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;

	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);

	

}
//************************************************* check Installment Details  ***************************************
function checkinst(val)
{
	var cur=document.getElementById("inst_cur_"+val).value;
	var tot=document.getElementById("inst_tot_"+val).value;
	cur=parseInt(cur);
	tot=parseInt(tot);
	if(document.getElementById("inst_cur_"+val).value!="" && document.getElementById("inst_tot_"+val).value!="")
	{
		if(cur>tot)
		{
			alert("Current Instalment Should be less than Total Instalment");
			document.getElementById("inst_cur_"+val).value="";
			document.getElementById("inst_tot_"+val).value="";
			return false;
		}
		
	}
}
//************************************************ Checking Installment Amount and Details **************************


function checkinstall(val){
	
	var cur=document.getElementById("inst_cur_"+val).value;
	var tot=document.getElementById("inst_tot_"+val).value;
	cur=parseInt(cur);
	tot=parseInt(tot);
	if(document.getElementById("multi_"+val).checked==true)
	{
	if(document.getElementById("inst_cur_"+val).value=="")
	{
		alert("Enter Current Instalment Number");
		return false;
	}
	else if(document.getElementById("inst_tot_"+val).value=="")
	{
		alert("Enter Total Instalment Number");
		return false;
	}
	else if(cur>tot)
	{
		alert("Current Instalment Should be less than Total Instalment");
		return false;
	}
	else 
		return true;
	}
	else
	{
		return true;
	}
	
}

//*************************************************** ADD Select Box With payelement and pay details **************************


function loadpayelement(val)
{
	var value="";
	val=parseInt(val);
	value=val+1;
	var paylist_old="paylist_"+val;
	var paylist_new="paylist_"+value;
	maximum=value;

	var w = document.getElementById(paylist_old).selectedIndex;
if(w==0)
{
	alert("Select Pay Element Id");
}
else if(document.getElementById("inst_amt_"+val).value=="")
{
	alert("Enter Recovery Amount");
}

else if(checkinstall(val)==true)
{
	
	
	payelement_list[val]=document.getElementById(paylist_old).value;
	//alert(payelement_list[val]);
	var tabs= document.getElementById("list");
	
	
	var row1=document.createElement("tr");
	row1.setAttribute("id", "row_"+value);
	var tds=document.createElement("td");
	
	var j=document.getElementById(paylist_old).options.length-1;
    var select = document.createElement("select");
    select.setAttribute('style', 'width:300px;margin:5px 0 5px 0');
    select.setAttribute('id',paylist_new);
    for(i=0;j>=i;i++){
    	select.options[i] = new Option(document.getElementById(paylist_old).options[i].text,document.getElementById(paylist_old).options[i].value);
	}
    tds.appendChild(select);
    
    row1.appendChild(tds);
    
    var td1=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "radio");
    input.setAttribute("name", "instype_"+value);
    input.setAttribute("id", "one_"+value);
    input.setAttribute("onclick", "inst_type("+value+",'one')");
    td1.appendChild(input);
    var text=document.createTextNode("One Time Recovery");
    td1.appendChild(text);
    var input1=document.createElement("input");
    input1.setAttribute("type", "radio");
    input1.setAttribute("name", "instype_"+value);
    input1.setAttribute("id", "multi_"+value);
    input1.setAttribute("onclick", "inst_type("+value+",'multi')");
    input1.setAttribute("checked", "checked");
    td1.appendChild(input1);
    var text1=document.createTextNode("Instalment");
    td1.appendChild(text1);
    row1.appendChild(td1);
    
    var td2=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "text");
    input.setAttribute("name", "inst_amt_"+value);
    input.setAttribute("id", "inst_amt_"+value);
    input.setAttribute("size", "15");
    td2.appendChild(input);
    row1.appendChild(td2);
    
    
    var td=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "text");
    input.setAttribute("name", "inst_cur_"+value);
    input.setAttribute("id", "inst_cur_"+value);
    input.setAttribute("onblur", "checkinst("+value+")");
    input.setAttribute("size", "4");
    td.appendChild(input);
    row1.appendChild(td);
    
    
    var td3=document.createElement("td");
    var input1=document.createElement("input");
    input1.setAttribute("type", "text");
    input1.setAttribute("name", "inst_tot_"+value);
    input1.setAttribute("id", "inst_tot_"+value);
    input.setAttribute("onblur", "checkinst("+value+")");
    input1.setAttribute("size", "4");
    td3.appendChild(input1);
    row1.appendChild(td3);
    
    
    var td4=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "button");
    input.setAttribute("name", "another_"+value);
    input.setAttribute("id", "another_"+value);
    input.setAttribute("value", "Save");
    input.setAttribute("onclick", 'loadpayelement('+value+')');
    td4.appendChild(input);

    
    
   
    var input=document.createElement("input");
    input.setAttribute("type", "button");
    input.setAttribute("name", "delete_"+value);
    input.setAttribute("id", "delete_"+value);
    input.setAttribute("onclick", 'deleteElement('+value+')');
    input.setAttribute("value", "Delete");  
    input.setAttribute("style", "display:none");  
    td4.appendChild(input);
    row1.appendChild(td4);
    
    tabs.appendChild(row1);
    
    
    var w = document.getElementById(paylist_old).selectedIndex;
    document.getElementById(paylist_new).remove(w); 
    
    document.getElementById("another_"+val).style.display='none';
    document.getElementById("delete_"+val).style.display='';
}

}


function inst_type(val,cmd)
{
	var value="";
	val=parseInt(val);
	
	if(cmd=='one')
	{
		document.getElementById("inst_cur_"+val).style.display='none';
		document.getElementById("inst_tot_"+val).style.display='none';
	}
	else if(cmd=='multi')
	{
		document.getElementById("inst_cur_"+val).style.display='';
		document.getElementById("inst_tot_"+val).style.display='';
	}
	
}

//*************************************** load payelement getdetails *************************


function loadnewelement(newnum,element,payval,currentinst,totalinst,flow){
	//alert(currentinst);
	document.getElementById("paylist_"+newnum).value=element;
	document.getElementById("inst_amt_"+newnum).value=payval;
	if(totalinst==0 && currentinst==0)
	{
		//alert(totalinst +""+ currentinst);
		document.getElementById("inst_cur_"+newnum).style.display='none';
		document.getElementById("inst_tot_"+newnum).style.display='none';
		document.getElementById("one_"+newnum).checked=true;
		document.getElementById("multi_"+newnum).checked=false;
		
	}
	else
	{
	document.getElementById("inst_cur_"+newnum).value=currentinst;
	document.getElementById("inst_tot_"+newnum).value=totalinst;
	
	document.getElementById("one_"+newnum).checked=false;
	document.getElementById("multi_"+newnum).checked=true;
	}
	
	if(flow=="FR")
	{
		document.getElementById("one_"+newnum).disabled=true;
		document.getElementById("multi_"+newnum).disabled=true;
		document.getElementById("paylist_"+newnum).disabled=true;
		document.getElementById("inst_cur_"+newnum).readOnly=true;
		document.getElementById("inst_tot_"+newnum).readOnly=true;
		document.getElementById("inst_amt_"+newnum).readOnly=true;
		document.getElementById("another_"+newnum).disabled=true;
		document.getElementById("delete_"+newnum).disabled=true;
		
	}
	else
	{
		document.getElementById("one_"+newnum).disabled=true;
		document.getElementById("multi_"+newnum).disabled=true;
		document.getElementById("paylist_"+newnum).disabled=true;
		document.getElementById("inst_cur_"+newnum).readOnly=false;
		document.getElementById("inst_tot_"+newnum).readOnly=true;
		document.getElementById("inst_amt_"+newnum).readOnly=true;
		document.getElementById("another_"+newnum).disabled=false;
		document.getElementById("delete_"+newnum).disabled=false;
	}
	
	loadpayelement(newnum);
}



//************************************************** Delete Element ********************************************


function deleteElement(val)
{


	var value=parseInt(val)+1;
	var element="paylist_"+val;
	
	var element_new="paylist_"+maximum;
	var rowid="row_"+val;
	//alert(rowid);


	 var select=document.getElementById(element_new);
	 var w = document.getElementById(element).selectedIndex;
 //alert(w);
	 var newoption=document.createElement("option");
	 newoption.text=document.getElementById(element).options[w].text;
	 newoption.value=document.getElementById(element).options[w].value;
	 select.appendChild(newoption);
	 
	 
	 var tbody=document.getElementById("list");
 	//document.getElementById(rowid).style.display='none';
 	//alert(row);
 	tbody.removeChild(document.getElementById(rowid));
 	
}
//****************************************************** GPF and CPS Amount Checking ************************************8
function Checkconstraint(element)
{
	
	var netamount=0;
	var salary_year=document.getElementById("syear").value;
	var salary_month=document.getElementById("smonth").value;
	var employee_id=document.getElementById("txtEmployeeid").value;
	//var element=document.getElementById("deduc_ele").value;
	
	var url="../../../../Hrm_emp_Gpf_Cpf_Check?command=GPFCPF&PAY_ELEMENT_ID="+element+"&salary_year="+salary_year+"&salary_month="+salary_month+"&employee="+employee_id;
	//alert(url);
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
    	if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              //alert(command);
	              if(command=="GetGPFCPF")
	              {
	            	   netamount=baseresponse.getElementsByTagName("amount")[0].firstChild.nodeValue; 
	            	  var amt=document.getElementById(element+"_amt").value;
	            	 amt=parseInt(amt);
	            	
	            	 netamount=parseInt(netamount);
	       			if(amt<netamount)
	       			{
	       			
	       				alert("Please Atleast Enter Minimum amount Rs."+netamount+" or above");
	       				document.getElementById(element+"_amt").value="";
	       				document.getElementById(element+"_amt").value=netamount;
	       			//	alert(netamount);
//	       				if(REG_SUBS_AMT>netamount)
//	       					document.getElementById("other_amt_rec").value=REG_SUBS_AMT;
//	       				else
//	       				document.getElementById("other_amt_rec").value=netamount;
	       				
	       			}
	       		
	              }
		}
    };
    req.send(null);
	

	
	
}

//*******************************************************check Validation *****************************************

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
	else if(document.getElementById("new_payband").selectedIndex==0)
	{
		alert("Select Payband");
		return false;
	}
	else if(document.getElementById("new_gpay").selectedIndex==0)
	{
		alert("Select Grade Pay");
		return false;
	}
	else if(document.getElementById("new_effdate").value=="")
	{
		alert("Enter Effect From ");
		return false;
	}
	else
	{
		var j=0;
		var retu=true;
		while(j<pay_elements.length && retu==true)		
		{
		if(element_type[j]=="E" || pay_elements[j]=="D01" || pay_elements[j]=="D05" || pay_elements[j]=="D07" || pay_elements[j]=="D08" || pay_elements[j]=="D44"){		
			if(document.getElementById(pay_elements[j]).checked==true){
				if(pay_elements[j]=="E06" || pay_elements[j]=="E07" || pay_elements[j]=="E01" || pay_elements[j]=="E05"){
					//alert("Hello");
			        	var i=0;
						while(i<break_slno.length && retu==true){
							if(document.getElementById(pay_elements[j]+"_"+break_slno[i]).value==""){
								alert("Enter Break Amount for the Element of "+ pay_elements[j]);
								retu=false;
							}	
					
					      i++;
						}
				
				}
				else{
					  if(document.getElementById(pay_elements[j]+"_amt").value==""){
						alert("Enter Pay Amount for the Element of "+pay_elements[j]);
						retu=false;
					}	
					
					
				}
				
			}
		
		}
		j++;
		}
		return retu;
	}
	
}

function met_new(){
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0){
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else{
		var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		document.getElementById("smonth").selectedIndex=0;
		   var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getemployee&employee="+txtEmployeeid+"&office="+office;
	      // alert(url)
		   var req=getTransport();
	       req.open("POST",url,true);
	       req.onreadystatechange=function(){ 
	    	   newresponse(req);
	       };
	       req.send(null);
	}
}

function editperiod()
{
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0){
		alert("Select Salary Month");
		clear_rows();
	}
	else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").selectedIndex==0){		
		alert("Select Salary Month");
		clear_rows();
	}
	else{
	  if (winemp && winemp.open && !winemp.closed) {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
	
	var emp=document.getElementById("txtEmployeeid").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
      // alert('test11111');     
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/hrms/payroll/jsp/Hrm_pay_Attendance_Breakup_edit_new.jsp?syear="+syear+"&smonth="+smonth+"&emp="+emp,"mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
    winemp.moveTo(750,750);  
    winemp.focus();
	}
}
/*function gotosearch()
{
	getBreakup();
}*/

function getDA(sno){
	var salary_year=document.getElementById("syear").value;
	var salary_month=document.getElementById("smonth").value;
	var employee_id=document.getElementById("txtEmployeeid").value;
	
	try{
		var basic=document.getElementById("E01_"+sno).value;
	}
	catch(e){
	}
	
	if(basic==""){
		alert("Enter Basic Pay Amount");
		document.getElementById("E01_"+sno).focus();
	}
	else{
	var salesdate="01"+"/"+salary_month+"/"+salary_year;
	//alert(salesdate);
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getda&salesdate="+salesdate+"&employee_id="+employee_id+"&basic="+basic;
	//alert(url);
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function(){
    	if(req.status==200){		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              //alert(command);
	              if(command=="GETDA"){
	            	  netamount=baseresponse.getElementsByTagName("amount")[0].firstChild.nodeValue; 
	            	  document.getElementById("E05_"+sno).value=netamount;
	            	  document.getElementById("E05").checked=true;
	            	  document.getElementById("E01").checked=true;
	    
	            	  for(var i=0;i<break_slno.length;i++){
							var fiel="E05_"+break_slno[i];
							document.getElementById(fiel).readOnly=false;
//							document.getElementById(fiel).disabled=false;
						}
	       		
	              }
		}
    };
    req.send(null);
	}	
}
function servicepopupSR(){
    if (winemp && winemp.open && !winemp.closed){
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
      // alert('test11111');     
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function closeWin(){
  if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function(){
  if (winemp && winemp.open && !winemp.closed) winemp.close();
};

function doParentEmp(emp,name,designation){
    document.getElementById("txtEmployeeid").value=emp;
    met_new();
    closeWin();
}

//========================================================================================

function recentBasic(){
	var emp_id=document.getElementById("txtEmployeeid").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=recentBasic&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;
   //alert(url)
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function(){ 
	    newresponse(req);
	};
	req.send(null);
}

//=========================================================================================

function loadMonth(){
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--){
       sales_month.removeChild(child[c]);
   }
   for(i=0;i<month;i++){
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}
