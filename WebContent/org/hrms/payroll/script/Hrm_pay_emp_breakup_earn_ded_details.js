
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


	var earnings=document.getElementById("earn");
    var child=earnings.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	earnings.removeChild(child[c]);
    }
    
    
    var deduction=document.getElementById("ded");
    var child=deduction.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	deduction.removeChild(child[c]);
    }
    
    
    document.getElementById("rev_no").checked=true;
    document.getElementById("sixth").checked=true;
    document.getElementById("new_payband").selectedIndex=0;
    document.getElementById("new_gpay").selectedIndex=0;
    document.getElementById("new_effdate").value="";
}

function getBreakup()
{
	
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0)
		alert("Enter Salary Year");
	else{
	clear_rows();
	   

	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	alert(txtEmployeeid);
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
    	  alert("Hello");
          //alert(req.responseText); 
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
           var tagCommand=baseResponse.getElementsByTagName("command")[0];
           var command=tagCommand.firstChild.nodeValue;
           
           if(command=="Breakupno")
           {
        	   var breaklength=baseResponse.getElementsByTagName("breakupdetails").length;
        	   
        	   var tables2=document.getElementById("earn");
        	   
              var newtab=document.getElementById("brkid");
              //alert(col);
              //alert(wid);
              
               for(var i=0;i<breaklength;i++)
               {
            	   var ros=document.createElement("tr");
            	   var td=document.createElement("td");
                  var breakupno=baseResponse.getElementsByTagName("breakup")[i].firstChild.nodeValue;
                  var period=baseResponse.getElementsByTagName("period")[i].firstChild.nodeValue;
                 
                  var text=document.createTextNode(breakupno+"-"+period);
                  
                  td.appendChild(text);
                  td.setAttribute("align", "center");
                  td.setAttribute("class", "tdH");
                  //td.setAttribute("width", wid+"%");
          
                  row1.appendChild(td);  
                  break_slno[i]=breakupno;
                  
                  var td1=document.createElement("td");
                  var text1=document.createTextNode(breakupno);
                  td1.appendChild(text1);
                  td1.setAttribute("align", "center");
                  td1.setAttribute("class", "tdH");         
                  ros.appendChild(td1);  
                  var td1=document.createElement("td");
                  var text1=document.createTextNode(period);
                  td1.appendChild(text1);
                  td1.setAttribute("align", "center");
                  td1.setAttribute("class", "tdH");         
                  ros.appendChild(td1); 
                  
                  var td1=document.createElement("td");
                  var pay=document.createElement("input");
                  pay.setAttribute("type", "checkbox");
                  pay.setAttribute("name", "brk_"+breakupno);
                  pay.setAttribute("id", "brk_"+breakupno);                           
                  td1.setAttribute("align", "center");   
                  td1.setAttribute("class", "tdH");
                  td1.appendChild(pay); 
                  td1.setAttribute("align", "center");
                  td1.setAttribute("class", "tdH");         
                  ros.appendChild(td1);
                  newtab.appendChild(ros);
                  
               }
          
               tables.appendChild(row1);
               var paylength=baseResponse.getElementsByTagName("payelement").length;
               var ear=0,ded=0;
               for(var j=0;j<paylength;j++)
               {
            	   tables="";
            	   var pay_id=baseResponse.getElementsByTagName("payelemtn_id")[j].firstChild.nodeValue;
            	   var pay_desc=baseResponse.getElementsByTagName("payelement_desc")[j].firstChild.nodeValue;
            	   var pay_type=baseResponse.getElementsByTagName("payelement_type")[j].firstChild.nodeValue;
            	   if(pay_type=="E")
            	    tables=document.getElementById("earn");
            	   else
            		   tables=document.getElementById("ded");
            	   pay_elements[j]=pay_id;
            	   element_type[j]=pay_type;
            	   if(ear==0 && pay_type=='E'){
//            		   var row1=document.createElement("tr");
//            		   var td1=document.createElement("th");
//                       var pay=document.createTextNode("Earnings");
//                       td1.setAttribute("align", "center");
//                       td1.setAttribute("colspan", cols);
//                       td1.appendChild(pay);                   
//                       row1.appendChild(td1);
//                       tables.appendChild(row1);
                       ear++;
            	   }
            	   else if(ded==0 && pay_type=='D'){
            		   
            		   
            		   var rows=document.createElement("tr");
            		   var td1=document.createElement("td");
                       var pay=document.createTextNode("Already Pay Drawn");
                       td1.setAttribute("align", "center");
                       td1.setAttribute("colspan", "2");
                       td1.setAttribute("class", "tdH");
                       td1.appendChild(pay); 
                       rows.appendChild(td1);
                       for(var m=0;m<breaklength;m++)                    	   
                       {
                    	   var td1=document.createElement("td");
                           var pay=document.createElement("input");
                           pay.setAttribute("type", "checkbox");
                           pay.setAttribute("name", "drawn_"+break_slno[m]);
                           pay.setAttribute("id", "drawn_"+break_slno[m]);                           
                           td1.setAttribute("align", "center");   
                           td1.setAttribute("class", "tdH");
                           td1.appendChild(pay); 
                           rows.appendChild(td1);
                    	   
                       }
                       
                       
                       tables2.appendChild(rows);
            		   
            		   
//            		   var rows=document.createElement("tr");
//            		   var td1=document.createElement("th");
//                       var pay=document.createTextNode("Deductions");
//                       td1.setAttribute("align", "center");
//                       td1.setAttribute("colspan", cols);
//                       td1.appendChild(pay); 
//                       rows.appendChild(td1);
//                       tables.appendChild(rows);
                       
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
            	   var row=document.createElement("tr");
            	   
                   var td1=document.createElement("td");
                   var check=document.createElement("input");
                   check.setAttribute("type", "checkbox");
                   check.setAttribute("name", pay_id);
                   check.setAttribute("id", pay_id);
                   check.setAttribute("onclick", 'enablefield('+j+')');
               
                   if(pay_type=="D")
                	   td1.setAttribute("colspan", "2");
                   td1.appendChild(check);
                   var pay=document.createTextNode("   "+pay_id +" - " + pay_desc);
                   td1.setAttribute("align", "center");
                   td1.appendChild(pay);                   
                   row.appendChild(td1);      
                   
                   
                   
                   
                   if(pay_id!="E06" && pay_id!="E07"){
                	   if(pay_type=="E")
                       {
                		   var td1=document.createElement("td");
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
                   row.appendChild(td1);   
                       }
                	   else if(pay_type=="D")
                   {
                		   var td1=document.createElement("td");
                	   var check=document.createElement("input");
                       check.setAttribute("type", "text");
                       check.setAttribute("name", pay_id+"_loan");
                       check.setAttribute("id", pay_id+"_loan");
                       check.setAttribute("maxlength", '6');
                       check.setAttribute("size", "15");   
                       check.setAttribute("onblur", 'checking_fields('+j+')');
                       check.setAttribute("readonly", "readonly");
                       check.setAttribute("onkeypress", "return numbersonly1(event)"); 
                       td1.appendChild(check);
                       row.appendChild(td1);   
                       var td1=document.createElement("td");
                       var check=document.createElement("input");
                       check.setAttribute("type", "text");
                       check.setAttribute("name", pay_id+"_totinst");
                       check.setAttribute("id", pay_id+"_totinst");
                       check.setAttribute("maxlength", '6');
                       check.setAttribute("size", "15");   
                       check.setAttribute("onblur", 'checking_fields('+j+')');
                       check.setAttribute("readonly", "readonly");
                       check.setAttribute("onkeypress", "return numbersonly1(event)"); 
                       td1.appendChild(check);
                       row.appendChild(td1);   
                       var td1=document.createElement("td");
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
                       row.appendChild(td1);   
                       var td1=document.createElement("td");
                       var check=document.createElement("input");
                       check.setAttribute("type", "text");
                       check.setAttribute("name", pay_id+"_curinst");
                       check.setAttribute("id", pay_id+"_curinst");
                       check.setAttribute("maxlength", '6');
                       check.setAttribute("size", "15");   
                       check.setAttribute("onblur", 'checking_fields('+j+')');
                       check.setAttribute("readonly", "readonly");
                       check.setAttribute("onkeypress", "return numbersonly1(event)"); 
                       td1.appendChild(check);
                       row.appendChild(td1);   
                   }
               
                  
                   }
                
                   if(pay_type=="E"){
                   for(var k=0;k<breaklength;k++)
                   {
                	   var slno=baseResponse.getElementsByTagName("breakup")[k].firstChild.nodeValue;
                	   var td1=document.createElement("td");
                	   
                	   
                       var field=document.createElement("input");
                       if(pay_id=="E06" || pay_id=="E07"){
                    	   field.setAttribute("type", "text");     
                    	   field.setAttribute("maxlength", '6');
                           field.setAttribute("readonly", "readonly"); 
                           field.setAttribute("size", "15");   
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
                   }
                   
                   tables.appendChild(row);
                   
             
            	   
               }
             
            	   field="D07_amt";
            	   field1="D08_amt";
            	   field2="D44_amt";
            	   document.getElementById("D07").checked=true;
            	   document.getElementById("D08").checked=true;
            	   document.getElementById("D44").checked=true;
            	
            	   
            	   document.getElementById(field).value="40";
            	   document.getElementById(field1).value="20";
            	   document.getElementById(field2).value="25";
       
               
               
        	   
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
	
	if(document.getElementById("sixth").checked==true){
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
		document.getElementById("new_payband").disabled=false;
		document.getElementById("new_gpay").disabled=false;
	}
	else
	{
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
		document.getElementById("new_payband").disabled=true;
		document.getElementById("new_gpay").disabled=true;
	}
}


function clear_fix(){
	
	if(document.getElementById("rev_yes").checked==true)
	{
		document.getElementById("new_payband").selectedIndex=0;
		document.getElementById("new_gpay").selectedIndex=0;
		document.getElementById("new_effdate").value="";
		document.getElementById("new_payfix_id").value=0;

	}
	else
	{
		document.getElementById("new_payband").value=PAY_BAND_ID;
	
		document.getElementById("new_effdate").value=EFFECTIVE_FROM;
		document.getElementById("new_payfix_id").value=PAY_FIXATION_ID;
//		newload('grade');
		getgradepay();
	}
	
}
function enablefield(newid)
{
	//alert(newid);
	 var payfield=pay_elements[newid]+"_amt";
	 
	 if(pay_elements[newid]!="E06" && pay_elements[newid]!="E07" && pay_elements[newid]!='D07' && pay_elements[newid]!='D08' && pay_elements[newid]!='D44'){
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
	
	 if(pay_elements[newid]=="E06" || pay_elements[newid]=="E07" ){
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
{
//	var txtPayEleType=document.getElementById("txtPayEleType").value;
//
//	var Caty=document.func_as_pay_ele_form.txtPayEleSub.value;
//	if(Caty!=0)
//	{
//		url="../../../../HRM_Pay_Element_Config?command=EleName&txtPayEleType=" + Caty;
//		
//		var req=getxmlhttpObject();
//		req.open("GET",url,true);   
//		 req.onreadystatechange=function()
//	       { 
//			 processed(req);
//	       }
//	       req.send(null);
//	}
}




function processed(req)
{
//	
//
//		if(req.readyState==4)
//		{ 
//			if(req.status==200)
//			{  
//				var response=req.responseXML.getElementsByTagName("response")[0];
//				var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
//				if(res=="success")
//				{
//					
//					var arrlen=newarray1.length;
//					
//					for(var lm=0;lm<arrlen;lm++)
//					{
//						newarray1.pop();
//					}
//					
//					var leva = document.getElementById("tablevalues");
//					leva.style.display = 'block';
//
//					var tlssist = document.getElementById("tblload");
//					try {
//						tlssist.innerHTML = "";
//					} catch (e) {
//						tlssist.innerText = "";
//					}
//					
//					idlen = response.getElementsByTagName("PAY_ELEMENT_ID").length;
//					
//					for (var i = 0; i <= idlen; i++) {
//						var tr = document.createElement("TR");
//
//						
//
//						var anc = document.createElement("A");
//						try
//						{
//							
//							var disp=response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
//							var ids=response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
//							newarray1.push(ids);
//							
//							
//							if( brow=="nets")
//							{
//								tr.setAttribute("id",ids+"_tr");
//								
//							}else if(brow=="iex")
//							{
//								tr.setAttribute("id",ids+"_tr");
//							}
//							
//							var td = document.createElement("TD");
//							var newRadioButton = document.createElement("INPUT");
//							newRadioButton.type="CHECKBOX";
//							newRadioButton.name=ids;
//							newRadioButton.id=ids;
//							
//							newRadioButton.onclick=CheckingDisable;
//							td.appendChild(newRadioButton);
//							
//							var disp = document.createTextNode(disp);
//							td.appendChild(disp);
//
//							if(i%2==0)
//							{
//								
//								if( brow=="nets")
//								{
//									tr.setAttribute("class","light");
//								}else if(brow=="iex")
//								{
//									tr.setAttribute("className","light");
//								}
//								
//							}
//							else
//							{
//								
//							}
//							td.setAttribute("align", "left");
//							tr.appendChild(td);
//						
//
//							  var rollcatcell =document.createElement("TD");   
//							  rollcatcell.align="left";
//				              var select=document.createElement("select"); 
//                                
//				                 select.setAttribute("name", ids+"cgy");
//				                 select.setAttribute("id",  ids+"cgy");
//				                 select.setAttribute("onchange", "newfun('"+ids+"')");
//				                 sele=select.getAttribute("id");
//				                 select.disabled=true;
//				                  
//				                 select.options[0] = new Option("DIRECT","DIRECT");
//				                 select.options[1] = new Option("FIXED","FIXED");
//				                 select.options[2] = new Option("FUNCTION","FUNCTION");
//				                 rollcatcell.appendChild(select); 
//				                 
//				                 rollcatcell.align="left";
//				                 tr.appendChild(rollcatcell);          
//						
//				               var descell =document.createElement("TD");   
//				               var text=document.createElement("input");
//	                           text.setAttribute("type", "text");
//	                           text.setAttribute("name", ids+"value");
//	                           text.setAttribute("id", ids+"value");
//	                           sele=text.getAttribute("id");
//	                       
//	                         
//	                           descell.appendChild(text);
//	                           tr.appendChild(descell);
//							
//	                          
//							tlssist.appendChild(tr);
//							 document.getElementById(sele).style.display='';
//							
//							 
//
//
//
//						}
//						catch(Ex)
//						{
//
//						}
//					}
//
//					Load_Previous();
//				}
//			}
//		}
//	
//	
}
function Load_Previous()
{
//
//
//	var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
//	var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.selectedIndex;
//	var syear=document.getElementById("syear").value;
//	var smonth=document.getElementById("smonth").value;
//	var breakup=document.getElementById("pay_breakup").value;
//	if(txtPayEleType==0)
//	{
//		alert("Please select Pay Element Type");
//		document.func_as_pay_ele_form.txtPayEleType.focus();
//		return false;
//	}
//
//
//	var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.selectedIndex;
//	
//	if(txtPayEleSub==0)
//	{
//		alert("Please select Pay Element Sub Type");
//		document.func_as_pay_ele_form.txtPayEleSub.focus();
//		return false;
//	}
//	
//	var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.value;
//	var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.value;
//	url = "../../../../Hrm_pay_emp_breakup_earn_ded_details?command=Delete&txtEmployeeid=" + empid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub+"&syear="+syear+"&smonth="+smonth+"&breakup="+breakup;
//	
//	var req=getxmlhttpObject();
//	req.open("POST",url,true);   
//	req.onreadystatechange=function()
//	{
//		if(req.readyState==4)
//		{ 
//			if(req.status==200)
//			{
//				var response=req.responseXML.getElementsByTagName("response")[0];
//				var command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
//				var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
//				if(command=="selected")
//				{
//					if(res=="success")
//					{
//						var len = response.getElementsByTagName("pay_element_id").length;
//						for(var i=0;i<len;i++)
//						{
//							var pay_element_id=response.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
//							
//							var element_value_type=response.getElementsByTagName("element_value_type")[i].firstChild.nodeValue;
//							var pay_element_value=response.getElementsByTagName("pay_element_value")[i].firstChild.nodeValue;
//						
//						
//							
//							var vali=response.getElementsByTagName("vali")[i].firstChild.nodeValue;
//							var docheck=document.getElementById(pay_element_id);
//							docheck.checked=true;
//							var radiosel=pay_element_id+"cgy";
//							var payval=pay_element_id+"value";
//							document.getElementById(radiosel).value=element_value_type;
//							document.getElementById(payval).value=pay_element_value;
//							var radiosel_obj=document.getElementsByName(radiosel);
//							 var payval_obj=document.getElementsByName(payval);
//							var ln= radiosel_obj.length;
//							for(var m=0;m<ln;m++)
//							{
//                                 
//								if(radiosel_obj[m].value==element_value_type)
//								{
//								
//									var nm=pay_element_id+"_tr";
//
//									var tr_freze=document.getElementById(nm);
//								
//									
//									if( brow=="nets")
//									{
//										tr_freze.setAttribute("class","freeze");
//										
//									}else if(brow=="iex")
//									{
//										
//										tr_freze.setAttribute("className","freeze");
//									}
//									if(element_value_type=='FUNCTION')
//									document.getElementById(payval).style.display='none';
//									else
//										document.getElementById(payval).style.display='';
//									
//									
//									}
//							}
//							if(vali=='DISABLE')
//							{
//								docheck.disabled=true;
//								for(var k=0;k<ln;k++)
//								{
//									radiosel_obj[k].disabled=true;
//									payval_obj[k].disabled=true;
//								}
//							}
//							else
//							{
//								for(var k=0;k<ln;k++)
//								{
//									radiosel_obj[k].disabled=false;
//									payval_obj[k].disabled=false;
//								}
//								call_chek(pay_element_id);
//
//							}
//
//						}
//
//
//					}
//				}
//			}
//		}
//	};   
//	req.send(null);
//

}

function call_chek(nn)
{
////alert("call_chek"+nn);
//
//	url = "../../../../emp_app_pay_ele_mst?command=Check&typein=" + nn;
//	//alert("url us"+url);
//	var riieq=getxmlhttpObject();
//	riieq.open("GET",url,true);        
//	riieq.onreadystatechange=function()
//	{
//		if(riieq.readyState==4)
//		{ 
//			if(riieq.status==200)
//			{
//				var response=riieq.responseXML.getElementsByTagName("response")[0];
//				//alert(response);
//				// var
//				// command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
//				var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
//				if(res=="avail")
//				{
//
//				}
//				else if(res=="no")
//				{
//					//alert("no also avail");
//					var kk=nn+"rad";
//					var radiox= document.getElementsByName(kk);
//
//					for(var it=0;it<radiox.length;it++)
//					{
//
//						if(radiox[it].value=="CFG")
//						{
//							radiox[it].disabled=true;
//
//						}
//					}
//
//				}
//			}
//		}
//
//	};   
//	riieq.send(null);
//}




//
//function newfun(ids)
//{
//	var id=ids+"cgy";
//	
//	var value=document.getElementById(id).value;
//	
//	var idval=ids+"value";
//	if(value=="FUNCTION")
//	document.getElementById(idval).style.display='none';
//	else 
//		document.getElementById(idval).style.display='';
//	
//	
}




var CheckingDisable=function()
{
//
//
//	var dis=this.id;
//	var dis_new= document.getElementById(dis);
//	tempstr=(this.id)+"cgy";
//	payval=(this.id)+"value";
//	if (dis_new.checked==true)
//	{
//		
//			var radio_box= document.getElementsByName(tempstr);
//			var payvalue=document.getElementById(payval);
//          
//			for(var it=0;it<radio_box.length;it++)
//			{
//				radio_box[it].disabled=false;
//				
//			}
//			//call_chek(dis);
//			check_selected=check_selected+1;
//		
//	}
//	if(dis_new.checked==false)
//	{
//		
//		check_selected=0;
//		var radio_box= document.getElementsByName(tempstr);
//		var payvalue=document.getElementById(payval);
//		for(var it=0;it<radio_box.length;it++)
//		{
//			radio_box[it].disabled=true;
//			
//			//radio_box[it].checked=false;
//		}
//	}
//
//
};


function AddPayElement(command)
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

var payfix_ref="test";
var payfix_date="";
var purpose="OTH";
var paydrawn="";
if(document.getElementById("sixth").checked==true)
	type=6;
else
	type=5;

for(var i=0;i<break_slno.length;i++){
	var fiel="drawn_"+break_slno[i];
	if(document.getElementById(fiel).checked==true)
	paydrawn=paydrawn+"&paydrawn=Y&breaks="+break_slno[i];
	else
	paydrawn=paydrawn+"&paydrawn=N&breaks="+break_slno[i];
	
}

var surl="";
var payvalue="";


for(var j=0;j<pay_elements.length;j++)
{
	if(document.getElementById(pay_elements[j]).checked==true)
	{

	if(element_type[j]=="E")
	{
	for(var i=0;i<break_slno.length;i++){
		
		
		if(pay_elements[j]=="E06" || pay_elements[j]=="E07"){
			
			var val=document.getElementById(pay_elements[j]+"_"+break_slno[i]).value;
			if(val!="" || val!=0)
				surl=surl+"&payelement="+pay_elements[j]+"&breakup="+break_slno[i]+"&payvalue="+val;
			
		}
		
		else
		{
			//alert(pay_elements[j]+"_amt");
		var val=document.getElementById(pay_elements[j]+"_amt").value;
		if(document.getElementById(pay_elements[j]+"_"+break_slno[i]).checked==true)
			surl=surl+"&payelement="+pay_elements[j]+"&breakup="+break_slno[i]+"&payvalue="+val;
		}
		
		
	}
	
	
	}
	
	else{
		
		
		var val=document.getElementById(pay_elements[j]+"_amt").value;
		//alert(val);
		if(val!="" || val!=0)
			surl=surl+"&payelement="+pay_elements[j]+"&breakup="+associatebreakup+"&payvalue="+val;
	}
	
	}
	
}	
var basic=document.getElementById("E01_amt").value;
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

var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command="+command+"&office_id="+office_id+"&unit_id="+unit_id+"&acc_offid="+acc_offid;
url=url+"&emp_id="+emp_id+"&payfix_ref="+payfix_ref+"&payfix_date="+payfix_date+"&payband="+payband+"&grad_pay="+grad_pay+"&eff_date="+eff_date;
url=url+"&purpose="+purpose+"&syear="+syear+"&smonth="+smonth+"&fix_id="+fix_id+"&type="+type+"&basic="+basic+"&special="+special+"&personal="+personal+"&personal5="+personal5+surl+paydrawn;

var req=getxmlhttpObject();
req.open("POST",url,true);
req.onreadystatechange=function()
{ 
    newresponse(req);
}
req.send(null);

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
  			}
  				else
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
  		
  		else if(command=="getDetails"){
  			if(flag=="success"){
  				
  				var count =  baseresponse.getElementsByTagName("count");
  				//alert(count.length);
  				    document.getElementById("D07").checked=false;
					document.getElementById("D08").checked=false;
					document.getElementById("D44").checked=false;
				
			
		         	   PAY_FIXATION_ID= baseresponse.getElementsByTagName("PAY_FIXATION_ID")[0].firstChild.nodeValue;
		         	 
//		         	   var PAY_FIX_ORDER_REF_NO=baseResponse.getElementsByTagName("PAY_FIX_ORDER_REF_NO")[0].firstChild.nodeValue;
//		         	   var PAY_FIX_ORDER_REF_DATE=baseResponse.getElementsByTagName("PAY_FIX_ORDER_REF_DATE")[0].firstChild.nodeValue;
		         	   EFFECTIVE_FROM=  baseresponse.getElementsByTagName("EFFECTIVE_FROM")[0].firstChild.nodeValue;
//		         	   var PAY_FIX_PURPOSE_ID=baseResponse.getElementsByTagName("PAY_FIX_PURPOSE_ID")[0].firstChild.nodeValue;
		         	   APPLICABLE_PAY_COMMSN=  baseresponse.getElementsByTagName("APPLICABLE_PAY_COMMSN")[0].firstChild.nodeValue;
		         	   PAY_BAND_ID=  baseresponse.getElementsByTagName("PAY_BAND_ID")[0].firstChild.nodeValue;
		         	   GRADE_PAY_ID=  baseresponse.getElementsByTagName("GRADE_PAY_ID")[0].firstChild.nodeValue;
		      		
		         	   document.getElementById("new_payfix_id").value=PAY_FIXATION_ID;
//		         	   document.getElementById("payfix_ref").value=PAY_FIX_ORDER_REF_NO;
//		         	   document.getElementById("new_payfix_date").value=PAY_FIX_ORDER_REF_DATE;
		         	   document.getElementById("new_payband").value=PAY_BAND_ID;
//		         	   document.getElementById("new_gpay").value=;
		         	   document.getElementById("new_effdate").value=EFFECTIVE_FROM;
//		         	   document.getElementById("new_pay_fix").value=PAY_FIX_PURPOSE_ID;
		         	 try{
		         		var pay =  baseresponse.getElementsByTagName("pay");
		         		for(var q=0;q<count.length;q++){
		         			var REP_PERD_BREAKUP_SLNO =  baseresponse.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[q].firstChild.nodeValue;
		      				var PAY_DRAWN =  baseresponse.getElementsByTagName("PAY_DRAWN")[q].firstChild.nodeValue;
		      				if(PAY_DRAWN=='Y')
		      					document.getElementById("drawn_"+REP_PERD_BREAKUP_SLNO).checked=true;
		      				else
		      					document.getElementById("drawn_"+REP_PERD_BREAKUP_SLNO).checked=false;
		         		}
		         	 }
		         	 catch(e){
		         	 }
  				for(var p=0;p<count.length;p++){
  				var element =  baseresponse.getElementsByTagName("payelement")[p].firstChild.nodeValue;
  				var slno =  baseresponse.getElementsByTagName("breakslno")[p].firstChild.nodeValue;
  				var payval =  baseresponse.getElementsByTagName("pay_val")[p].firstChild.nodeValue;
  				var flow =  baseresponse.getElementsByTagName("flow_id")[p].firstChild.nodeValue;
  				
  				
  				

  				
  				

  				try{
  					
  						var field=element+"_amt";
						var sl=element+"_"+slno;
						document.getElementById(element).checked=true;
  							if(element=="E06" || element=="E07"){
  								document.getElementById(sl).value=payval;
  								document.getElementById(sl).readOnly=false;
  							}
  							else
  							{
  								
  	  							document.getElementById(field).value=payval;  	  							
  	  							document.getElementById(sl).checked=true;
  	  							document.getElementById(field).readOnly=false;
  							}
  							if(flow!="FR" && element!='D07' && element!='D08' && element!='D44'){
  							for(var i=0;i<break_slno.length;i++){
  								var fiel=element+"_"+break_slno[i];
  								if(element=="E06" || element=="E07")
  									document.getElementById(fiel).readOnly=false;
  								else
  								document.getElementById(fiel).disabled=false;
  							}
  							
  							}
  				}
  				catch(e)
  				{
  				}
  							

  				}
  				
//  				newload('grade');
  				getgradepay();
  			}
  				
  			}
  			
  		}
       }
    }

function ViewDef()
{}















