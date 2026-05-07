
var com_id=0;
seq=0;
var checkkval=new Array();  
var newarray1= new Array();
var break_slno=new Array();
var pay_elements=new Array();
var pay_elements_desc=new Array();
var salary_year=new Array();
var salary_month=new Array();
var break_perd=new Array();
var no_days=new Array();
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
var breakarraylength=0;
var sequence=new Array();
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
function getpayelement()
{
	
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0)
	{
		
		alert("Enter Process Year");
		document.getElementById("smonth").selectedInex=0;
		document.getElementById("process_id").selectedInex=0;
		clear_break();
	}
	else if(document.getElementById("smonth").value=="" || document.getElementById("syear").selectedIndex==0)
	{
		
		alert("Select Process Month");
		document.getElementById("process_id").selectedInex=0;
		clear_break();
		
	}
	else if(document.getElementById("process_id").value=="" || document.getElementById("process_id").selectedIndex==0)
	{
		
		alert("select Payprocess_id");
		clear_break();
	}
	else if(document.getElementById("brkid").childNodes.length==0)
	{
		
		alert("Atlease One Report Period Need for Process");
		clear_break();
	}
	else{
		clear_tabs();
	   

	//alert(document.getElementById("brkid").childNodes.length);
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
	var syear=document.getElementById("salyear").value;
	var smonth=document.getElementById("salmonth").value;
	var process_id=document.getElementById("process_id").value;
	//alert(txtEmployeeid);
	   var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=Breakup&employee="+txtEmployeeid+"&syear="+syear+"&smonth="+smonth+"&process_id="+process_id;
       var req=getTransport();
       req.open("POST",url,true);
       req.onreadystatechange=function()
       { 
           GettingData1(req);
       }
       req.send(null);
	}
	
}

function GettingData1(req)
{
    if(req.readyState==4)
    {
      if(req.status==200)
       {   
    	  
          alert(req.responseText); 
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
           var tagCommand=baseResponse.getElementsByTagName("command")[0];
           var command=tagCommand.firstChild.nodeValue;
           
           if(command=="Breakupno")
           {
        	   var breaklength=breakarraylength;
        	   var tables=document.getElementById("earn");
               var row1=document.createElement("tr");
               var td1=document.createElement("td");
               td1.setAttribute("class", "tdH");
               var pay_id=document.createTextNode("Pay Element");
               td1.setAttribute("align", "center");
               td1.appendChild(pay_id);               
               row1.appendChild(td1);
              
//   alert(breaklength);
//              
              var wid=60/parseInt(breaklength);
              var cols=parseInt(breaklength)+2;
              col=parseInt(cols/2);
              var newtab=document.getElementById("brkid");
             var tbd=document.getElementById("ded");
              for(var i=0;i<breaklength;i++)
              {
//            	  break_slno[breakarraylength]=breakupno;
//                  salary_year[breakarraylength]=SALARY_YEAR;
//                  salary_month[breakarraylength]=SALARY_MONTH;
            	  //var sl=break_slno[i];
            	  var td1=document.createElement("td");
                  td1.setAttribute("class", "tdH");
                  var pay_id=document.createTextNode(break_slno[i]+"  - "+break_perd[i]);
                  td1.setAttribute("align", "center");
                  td1.appendChild(pay_id);               
                  row1.appendChild(td1);
                  
                  
                  var tb1=document.createElement("tbody");
                  tb1.setAttribute("id", "tlist_"+i);
                  
                  
                  var tr=document.createElement("tr");
                  tr.setAttribute("class", "tdH");
                  var td=document.createElement("td");
                  var txt =document.createTextNode("Recovery for the Reporting Period :        "+ break_slno[i]+"      -     "+break_perd[i]);
                  td.appendChild(txt);
                  td.setAttribute("colspan", "6");
                  tr.appendChild(td);
                  tb1.appendChild(tr);
                  
                  var tr=document.createElement("tr");
                  tr.setAttribute("class", "tdH");
                  var td=document.createElement("td");
                  var txt =document.createTextNode("Pay Element Id");
                  td.setAttribute("align", "center");
                  td.appendChild(txt);
                  tr.appendChild(td);
                  
                  var td=document.createElement("td");
                  var txt =document.createTextNode("Deduction Type");
                  td.setAttribute("align", "center");
                  td.appendChild(txt);
                  tr.appendChild(td);
                  
                  var td=document.createElement("td");
                  var txt =document.createTextNode("Installment Amount");
                  td.setAttribute("align", "center");
                  td.appendChild(txt);
                  tr.appendChild(td);
                  
                  
                  var td=document.createElement("td");
                  var txt =document.createTextNode("current Installment No");
                  td.setAttribute("align", "center");
                  td.appendChild(txt);
                  tr.appendChild(td);
                  
                  
                  var td=document.createElement("td");
                  var txt =document.createTextNode("Total No.of Installment");
                  td.setAttribute("align", "center");
                  td.appendChild(txt);
                  td.setAttribute("colspan", "2");
                  tr.appendChild(td);
                  tb1.appendChild(tr);
                
                  var tr=document.createElement("tr");
                  tr.setAttribute("id", "row"+i+"_0");
                  var td=document.createElement("td");
                  var sel=document.createElement("select");
                  sel.setAttribute("style", "width:300px;margin:5px 0 5px 0;");
                  sel.setAttribute("id", "paylist"+i+"_0");                  
                  var opt=document.createElement("option");
                  opt.setAttribute("value", "");
                  var txt =document.createTextNode("--select PayElement --");
                  opt.appendChild(txt);
                  sel.appendChild(opt);
                  td.appendChild(sel);
                  tr.appendChild(td);
                  
                  var td1=document.createElement("td");
                  var input=document.createElement("input");
                  input.setAttribute("type", "radio");
                  input.setAttribute("name", "instype"+i+"_0");
                  input.setAttribute("id", "one"+i+"_0");
                  input.setAttribute("onclick", "inst_type("+i+",0,'one')");
                  td1.appendChild(input);
                  var text=document.createTextNode("One Time Recovery");
                  td1.appendChild(text);
                  var input1=document.createElement("input");
                  input1.setAttribute("type", "radio");
                  input1.setAttribute("name", "instype"+i+"_0");
                  input1.setAttribute("id", "multi"+i+"_0");
                  input1.setAttribute("onclick", "inst_type("+i+",0,'multi')");
                  input1.setAttribute("checked", "checked");
                  td1.appendChild(input1);
                  var text1=document.createTextNode("Instalment");
                  td1.appendChild(text1);
                  tr.appendChild(td1);
                  
                  var td2=document.createElement("td");
                  var input=document.createElement("input");
                  input.setAttribute("type", "text");
                  input.setAttribute("name", "inst_amt"+i+"_0");
                  input.setAttribute("id", "inst_amt"+i+"_0");
                  input.setAttribute("size", "15");
                  td2.appendChild(input);
                  tr.appendChild(td2);
                  
                  
                  var td=document.createElement("td");
                  var input=document.createElement("input");
                  input.setAttribute("type", "text");
                  input.setAttribute("name", "inst_cur"+i+"_0");
                  input.setAttribute("id", "inst_cur"+i+"_0");
                  input.setAttribute("onblur", "checkinst("+i+",0)");
                  input.setAttribute("size", "4");
                  td.appendChild(input);
                  tr.appendChild(td);
                  
                  
                  var td3=document.createElement("td");
                  var input1=document.createElement("input");
                  input1.setAttribute("type", "text");
                  input1.setAttribute("name", "inst_tot"+i+"_0");
                  input1.setAttribute("id", "inst_tot"+i+"_0");
                  input.setAttribute("onblur", "checkinst("+i+",0)");
                  input1.setAttribute("size", "4");
                  td3.appendChild(input1);
                  tr.appendChild(td3);
                  
                  
                  var td4=document.createElement("td");
                  
                  var input=document.createElement("input");
                  input.setAttribute("type", "button");
                  input.setAttribute("name", "another"+i+"_0");
                  input.setAttribute("id", "another"+i+"_0");
                  input.setAttribute("value", "Save");
                  input.setAttribute("onclick", 'loadpayelement('+i+',0)');
                  td4.appendChild(input);

                  
                  
                 
                  var input=document.createElement("input");
                  input.setAttribute("type", "button");
                  input.setAttribute("name", "delete"+i+"_0");
                  input.setAttribute("id", "delete"+i+"_0");
                  input.setAttribute("onclick", 'deleteElement('+i+',0)');
                  input.setAttribute("value", "Delete");  
                  input.setAttribute("style", "display:none");  
                  td4.appendChild(input);
                  tr.appendChild(td4);
                  
        
             
                  
                  
                  tb1.appendChild(tr);
                  
                  tbd.appendChild(tb1);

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
            	   pay_elements_desc[j]=pay_desc;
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
                       var pay=document.createTextNode( pay_desc);
                       td1.setAttribute("align", "center");
                       td1.appendChild(pay);                   
                       row.appendChild(td1); 
                       

                      
                           for(var k=0;k<breaklength;k++)
                           {
                        	   var slno=break_slno[k];
                        	   var td1=document.createElement("td");
                        	   
                        	   
                               var field=document.createElement("input");
//                               if(pay_id=="E06" || pay_id=="E07"){
                            	   field.setAttribute("type", "text");     
                            	   field.setAttribute("maxlength", '6');
                                   field.setAttribute("readonly", "readonly"); 
                                   field.setAttribute("size", "15");   
                                   if(pay_id=="E01")
                                	   field.setAttribute("onblur", "getDA("+k+")"); 
//                               }
//                               else{
//                            	      
//                            	   field.setAttribute("type", "checkbox");                       
//                                   field.setAttribute("disabled", "disabled"); 
//                               }
                               field.setAttribute("name", pay_id+"_"+k);
                               field.setAttribute("id", pay_id+"_"+k);  
                               field.setAttribute("onkeypress", "return numbersonly1(event)"); 
                               td1.appendChild(field);                      
                               td1.setAttribute("align", "center");                            
                               row.appendChild(td1);            
                           }
                           
                           
                           tables.appendChild(row);
                       
                       
                       
                       
            		   
            	   }
            	   else if(pay_type=="D")
            	   {

            		   		
            		   	   	num++;
   		   	 
                         for(var r=0;r<breaklength;r++)
         	              {                        	 
                        	 
                		   	 
                             tabs=document.getElementById("paylist"+r+"_0");
                        	 tabs.options[num] = new Option(pay_id+"-"+pay_desc,pay_id);
                           	 
         	              }
            		   	 

            	   }
            	 
             }
              
           }
           getDetails();
           
           
       }
    }
	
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
		
		alert("Enter Process Year");
		clear_break();
	}
	else if(document.getElementById("smonth").value=="" || document.getElementById("syear").selectedIndex==0)
	{
		
		alert("Select Process Month");
		clear_break();
	}
	else if(document.getElementById("process_id").value=="" || document.getElementById("process_id").selectedIndex==0)
	{
		
		alert("Select Process ID");
		clear_break();
	}
	else{
	clear_tabs();
	   

	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var process_id=document.getElementById("process_id").value;
	//alert(txtEmployeeid);
	   var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=Breakup&employee="+txtEmployeeid+"&syear="+syear+"&smonth="+smonth+"&process_id="+process_id;
	  // alert(url);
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

          
              var wid=60/parseInt(breaklength);
              var cols=parseInt(breaklength)+2;
              col=parseInt(cols/2);
              var newtab=document.getElementById("brkid");
              for(var i=0;i<breaklength;i++)
              { 
            	  
            	  var ros=document.createElement("tr");
           	   	
                 var breakupno=baseResponse.getElementsByTagName("breakup")[i].firstChild.nodeValue;
                 var period=baseResponse.getElementsByTagName("period")[i].firstChild.nodeValue;        
                 var NO_OF_DAYS=baseResponse.getElementsByTagName("NO_OF_DAYS")[i].firstChild.nodeValue;    
                 var SALARY_YEAR=baseResponse.getElementsByTagName("SALARY_YEAR")[i].firstChild.nodeValue;    
                 var SALARY_MONTH=baseResponse.getElementsByTagName("SALARY_MONTH")[i].firstChild.nodeValue;    
                 
                 break_slno[breakarraylength]=breakupno;
                 salary_year[breakarraylength]=SALARY_YEAR;
                 salary_month[breakarraylength]=SALARY_MONTH;
                 break_perd[breakarraylength]=period;
                 no_days[breakarraylength]=NO_OF_DAYS;
                 sequence[breakarraylength]=0;
//                 var td=document.createElement("td");
//                 var text=document.createTextNode(breakupno+"-"+period);
//                 td.appendChild(text);
//                 td.setAttribute("align", "center");
//                 td.setAttribute("class", "tdH");
//                 row1.appendChild(td);  
                 
                 
                 
                 var td1=document.createElement("td");
                 var t=document.createElement("input");
                 t.setAttribute("type", "checkbox");
                 t.setAttribute("name", "check_"+i);
                 t.setAttribute("id", "check_"+i);
                 t.setAttribute("checked", "checked");
//                 t.setAttribute("onclick", "getpayelement();");
                 td1.appendChild(t);
                 td1.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td1);  
                 
                 
                 var td10=document.createElement("td");
                 var text10=document.createTextNode(SALARY_YEAR);
                 td10.appendChild(text10);
                 td10.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td10);  
                 
                 var td10=document.createElement("td");
                 var text10=document.createTextNode(SALARY_MONTH);
                 td10.appendChild(text10);
                 td10.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td10);
                 
                 
                 
                 var td10=document.createElement("td");
                 var text10=document.createTextNode(breakupno);
                 td10.appendChild(text10);
                 td10.setAttribute("align", "center");
//                 td1.setAttribute("class", "tdH");         
                 ros.appendChild(td10);
                 
                 
                 var td1=document.createElement("td");
                 var text1=document.createTextNode(breakupno+"-"+period);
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
                 pay.setAttribute("name", "brk_"+breakarraylength);
                 pay.setAttribute("id", "brk_yes_"+breakarraylength);
                 
                 td1.setAttribute("align", "center");   
//                 td1.setAttribute("class", "tdH");
                 td1.appendChild(pay); 
                 var text1=document.createTextNode("YES");
                 td1.appendChild(text1);
                 
                 
                 var pay1=document.createElement("input");
                 pay1.setAttribute("type", "radio");
                 pay1.setAttribute("name", "brk_"+breakarraylength);
                 pay1.setAttribute("id", "brk_no_"+breakarraylength);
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
                 
                 breakarraylength=breakarraylength+1;
                 
                 
              }

              
           }

           
           
       }
    }
	
}


function getDetails(){
	
	
//	
//	 break_slno[breakarraylength]=breakupno;
//     salary_year[breakarraylength]=SALARY_YEAR;
//     salary_month[breakarraylength]=SALARY_MONTH;
//     break_perd[breakarraylength]=period;
     
     
	var emp_id=document.getElementById("txtEmployeeid").value;

	var surl="";
	
	for(var i=0;i<break_slno.length;i++)
	{
		//if(document.getElementById("check_"+i).checked==true)
		surl=surl+"&break_slno="+break_slno[i]+"&salary_year="+salary_year[i]+"&salary_month="+salary_month[i]+"&no_days="+no_days[i];
	}
	
	
	var proc_year=document.getElementById("syear").value;
	var proc_month=document.getElementById("smonth").value;
	var proc_id=document.getElementById("process_id").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=getdetails&emp_id="+emp_id+"&proc_year="+proc_year+"&proc_month="+proc_month+"&proc_id="+proc_id;
	url=url+surl;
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
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=grade&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth+"&payband="+band;
//	alert(url);
	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);

	

}
function loadprocess(base)
{

    var count=base.getElementsByTagName("count");
    var itemcombo=document.getElementById("process_id");
    for(var i=0;i<count.length;i++)
    {
       var PAY_ELEMENT_ID=base.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
       var PAY_ELEMENT_NAME=base.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
       var opt =document.createElement("option"); 
       var text=document.createTextNode(PAY_ELEMENT_NAME);
       opt.setAttribute("value",PAY_ELEMENT_ID);
       opt.appendChild(text);
       itemcombo.appendChild(opt);  
    }
//alert(GRADE_PAY_ID);
//    document.getElementById("new_gpay").value=GRADE_PAY_ID;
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
	var newids=pay_elements[newid];
    for(var k=0;k<break_slno.length;k++)
    {
    	var payid=newids+"_"+k;
    	
    	if(document.getElementById(newids).checked==true)
    	{
    		document.getElementById(payid).readOnly=false;
    	}
    	else
    	{
    		document.getElementById(payid).value="";
    		document.getElementById(payid).readOnly=true;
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
		//alert("HELLO");
var office_id=document.getElementById("off_id").value;
var unit_id=document.getElementById("cmbAcc_UnitCode").value;
var acc_offid=document.getElementById("cmbOffice_code").value;
var emp_id=document.getElementById("txtEmployeeid").value;
//var fix_id=document.getElementById("new_payfix_id").value;
//var payfix_ref=document.getElementById("payfix_ref").value;
//var payfix_date=document.getElementById("new_payfix_date").value;
//var payband=document.getElementById("new_payband").value;
//var grad_pay=document.getElementById("new_gpay").value;
//var eff_date=document.getElementById("new_effdate").value;
//var purpose=document.getElementById("new_pay_fix").value;
var proc_year=document.getElementById("syear").value;
var proc_month=document.getElementById("smonth").value;
var proc_id=document.getElementById("process_id").value;

var breakup="";
var type="";







var surl="";
var payvalue="";
var newval=0;

for(var j=0;j<pay_elements.length;j++)
{
	
	
try
{
	
	if(document.getElementById(pay_elements[j]).checked==true && element_type[j]=="E")
	{
		
		try
		{
		for(var i=0;i<break_slno.length;i++)
		{	
			var val=document.getElementById(pay_elements[j]+"_"+i).value;
			
			
			if(val!="" || val!=0)
			{
				//alert(pay_elements[j]);
				if(document.getElementById("check_"+i).checked==true)
				{
					//alert(pay_elements[j]+"_"+salary_year[i]+"_"+salary_month[i]+"_"+break_slno[i]);
				surl=surl+"&payelement="+pay_elements[j]+"&breakup="+break_slno[i]+"&payvalue="+val;
				surl=surl+"&salary_year="+salary_year[i]+"&salary_month="+salary_month[i]+"&curinst=0&totinst=0";
				newval++;
				}
			}
			
		}
		}
		catch(e)
		{
		}
		
	}

}
catch(e)
{
}
	
	
	
}
//sequence[sl];
//alert("Hello");
var check=0;

for(var i=0;i<break_slno.length;i++)
{
	if(document.getElementById("check_"+i).checked==true);
	{
	for(var m=0;m<sequence[i];m++)
	{
		try{
			var element="paylist"+i+"_"+m;
			var amount="inst_amt"+i+"_"+m;
			var current="inst_cur"+i+"_"+m;
			var total="inst_tot"+i+"_"+m;
			var payelement=document.getElementById(element).value;
			var amt=document.getElementById(amount).value;
			

				var cur=document.getElementById(current).value;
				var tot=document.getElementById(total).value;
				
				if(cur=="")
					cur=0;
				if(tot=="")
					tot=0;
				if(amount!=0 || amount!="")
				{
				surl=surl+"&payelement="+payelement+"&payvalue="+amt+"&curinst="+cur+"&totinst="+tot+"&breakup="+break_slno[i];
				surl=surl+"&salary_year="+salary_year[i]+"&salary_month="+salary_month[i];
				
				check++;
				}
			
		}
		catch(e)
		{
		}
		
	}
	}
}



if(check==0)
{
	surl=surl+"&dedelement=NO&dedamt=0&br=0&curinst=0&totinst=0";
	surl=surl+"&s_year=0&s_month=0";
}





if(newval==0)
{
	alert("Select Payelement");
}
else
{
var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command="+command+"&office_id="+office_id+"&unit_id="+unit_id+"&acc_offid="+acc_offid;
url=url+"&emp_id="+emp_id+"&proc_year="+proc_year+"&proc_month="+proc_month+"&proc_id="+proc_id+surl;
//alert(url);

var req=getxmlhttpObject();
req.open("POST",url,true);
req.onreadystatechange=function()
{ 
    newresponse(req);
}
req.send(null);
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
  		else if(command=="getprocessid"){
  			if(flag=="success"){
  				
  				loadprocess(baseresponse);
  			}
  				
  			}
  		else if(command=="getduplicate"){
  			if(flag=="success"){
  				process_flow_id= baseresponse.getElementsByTagName("process_flow_id")[0].firstChild.nodeValue;
  				if(process_flow_id =="FR")
  					alert("This Employee Record has already validated");
  				else
  				alert("This Employee Already Have Unfreezed Record, Please GOTO Validate");
  				
  			}
  				
  			}
  		else if(command=="getEmployee"){
  			if(flag=="success"){
  				
  				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
  				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
  				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
  				PAY= baseresponse.getElementsByTagName("PAY_BAND")[0].firstChild.nodeValue;
  				GRA= baseresponse.getElementsByTagName("GRADEPAY")[0].firstChild.nodeValue;
  				document.getElementById("emp_name").value=empname;
  				document.getElementById("desg").value=DESIGNATION;
  				document.getElementById("new_payband").value=PAY;
  				document.getElementById("new_gpay").value=GRA;
  				
  			var status= baseresponse.getElementsByTagName("status")[0].firstChild.nodeValue;

  			if(status=="1")
  			{
  				apprise('This Employee Already Relieved from Your Office , Do you Want to Include this Employee for Supplement Process?', {'verify':true}, function(r)
  					    {
  					    if(r)
  					        {
  					    	
  					        }
  					    else
  					        {
  					    	javascript:location.reload(true);
  					        }
  					    });
  				
  			}
  			
  			}
  			else
  			{
  				//alert("Come here");
  				document.getElementById("txtEmployeeid").value="";
  				document.getElementById("emp_name").value="";
  				document.getElementById("desg").value="";
  				document.getElementById("new_payband").value="";
  				document.getElementById("new_gpay").value="";
  				
  			}
  			document.getElementById("smonth").selectedIndex=0;
  			document.getElementById("process_id").selectedIndex=0;
  			var earn=document.getElementById("process_id");

  			var child=earn.childNodes;
  			   for(var c=child.length-1;c>1;c--)
  			   {
  				   earn.removeChild(child[c]);
  			   }
  			clear_break();
  			
  			}

  		else if(command=="getDetails"){
  			if(flag=="success"){
  				
  				
  	
  			

				try{
		         	  var count =  baseresponse.getElementsByTagName("count");
		     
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
  				var SALARY_MONTH =  baseresponse.getElementsByTagName("SALARY_MONTH")[p].firstChild.nodeValue;
  				var SALARY_YEAR =  baseresponse.getElementsByTagName("SALARY_YEAR")[p].firstChild.nodeValue;
  				var totalinst =  baseresponse.getElementsByTagName("totalinst")[p].firstChild.nodeValue;
  				var PAY_ELEMENT_TYPE_ID =  baseresponse.getElementsByTagName("PAY_ELEMENT_TYPE_ID")[p].firstChild.nodeValue;
  				
//  				break_slno[breakarraylength]=breakupno;
//                salary_year[breakarraylength]=SALARY_YEAR;
//                salary_month[breakarraylength]=SALARY_MONTH;
//                break_perd[breakarraylength]=period;
//                no_days[breakarraylength]=NO_OF_DAYS;

  				
  				
  				
  				if(PAY_ELEMENT_TYPE_ID=='E')
  				{
  				
  				try{
  					for(var s=0;s<break_slno.length;s++)
  					{
  						if(SALARY_YEAR==salary_year[s] && SALARY_MONTH==salary_month[s] && slno==break_slno[s])
  						{
  							document.getElementById(element).checked=true;
  							document.getElementById(element+"_"+s).value=payval;
  							document.getElementById(element+"_"+s).readOnly=false;
  							
  							document.getElementById("check_"+s).checked=true;
  						}
  						
  					}
  					
  					
  					
  					
  				}
  				catch(e)
  				{
  				}
  				}
  				else
  				{
  					
  					
  					for(var m=0;m<break_slno.length;m++)
  					{
  						//alert(SALARY_YEAR+"=="+salary_year[m] +"&&"+ SALARY_MONTH+"=="+salary_month[m] +"&&"+ slno+"=="+break_slno[m]);
  						if(SALARY_YEAR==salary_year[m] && SALARY_MONTH==salary_month[m] && slno==break_slno[m])
  						{
  					
  							loadnewelement(m,sequence[m],element,payval,currentinst,totalinst,flow);
//  							sequence[m]=parseInt(sequence[m])+1;
  						}
  					}
  					
  				}
  				}

				//getgradepay();
  				}
		         	 else
		         	 {
		         		
		         		//lastpaydrawn();
		         	 }
				}
				catch(e)
				{
					
					//lastpaydrawn();
				}
  				
//  				newload('grade');
  			}

  				
  			}
  			
  		}
       }
    }



//*********************************************** GET EMPLOYEE LAST PAY DETAILS ************************************
function lastpaydrawn(){

	var emp_id=document.getElementById("txtEmployeeid").value;

	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=lastpaydrawn&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;

	var req=getxmlhttpObject();
	req.open("POST",url,true);
	req.onreadystatechange=function()
	{ 
	    newresponse(req);
	}
	req.send(null);

	

}
//************************************************* check Installment Details  ***************************************
function checkinst(sl,val)
{
	var cur=document.getElementById("inst_cur"+sl+"_"+val).value;
	var tot=document.getElementById("inst_tot"+sl+"_"+val).value;
	cur=parseInt(cur);
	tot=parseInt(tot);
	if(document.getElementById("inst_cur"+sl+"_"+val).value!="" && document.getElementById("inst_tot"+sl+"_"+val).value!="")
	{
		if(cur>tot)
		{
			alert("Current Instalment Should be less than Total Instalment");
			document.getElementById("inst_cur"+sl+"_"+val).value="";
			document.getElementById("inst_tot"+sl+"_"+val).value="";
			return false;
		}
		
	}
}
//************************************************ Checking Installment Amount and Details **************************


function checkinstall(sl,val){
	
	var cur=document.getElementById("inst_cur"+sl+"_"+val).value;
	var tot=document.getElementById("inst_tot"+sl+"_"+val).value;
	cur=parseInt(cur);
	tot=parseInt(tot);
	if(document.getElementById("multi"+sl+"_"+val).checked==true)
	{
	if(document.getElementById("inst_cur"+sl+"_"+val).value=="")
	{
		alert("Enter Current Instalment Number");
		return false;
	}
	else if(document.getElementById("inst_tot"+sl+"_"+val).value=="")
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
		var ret=true;
		//alert("paylist"+sl+"_"+val);
		if(document.getElementById("paylist"+sl+"_"+val).value=="D01")
		{
			 ret=Checkconstraint(sl,val);
			 return ret;
		}
		else if(document.getElementById("paylist"+sl+"_"+val).value=="D05")
		{
			ret=Checkconstraint(sl,val);
			return ret;
		}
		else
		{
		return true;
		}
		//alert(ret);
		
	}
	
}

//*************************************************** ADD Select Box With payelement and pay details **************************


function loadpayelement(sl,val)
{
	//alert("hello");
	//alert(sl);
	var value="";
	val=parseInt(val);
	value=val+1;
	var paylist_old="paylist"+sl+"_"+val;
	var paylist_new="paylist"+sl+"_"+value;
	maximum=value;
	sequence[sl]=parseInt(sequence[sl])+1;
	var w = document.getElementById(paylist_old).selectedIndex;
if(w==0)
{
	alert("Select Pay Element Id");
}
else if(document.getElementById("inst_amt"+sl+"_"+val).value=="")
{
	alert("Enter Recovery Amount");
}

else if(checkinstall(sl,val)==true)
{
	
	
	//payelement_list[val]=document.getElementById(paylist_old).value;
	//alert(payelement_list[val]);
	var tabs= document.getElementById("tlist_"+sl);
	
	
	var row1=document.createElement("tr");
	row1.setAttribute("id", "row"+sl+"_"+value);
	var tds=document.createElement("td");
	
	var j=document.getElementById(paylist_old).options.length-1;
    var select = document.createElement("select");
    select.setAttribute('style', 'width:300px;margin:5px 0 5px 0');
    select.setAttribute('id',paylist_new);
    for(i=0;j>=i;i++)
	{
    	select.options[i] = new Option(document.getElementById(paylist_old).options[i].text,document.getElementById(paylist_old).options[i].value);
		}
    tds.appendChild(select);
    
    row1.appendChild(tds);
    
    var td1=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "radio");
    input.setAttribute("name", "instype"+sl+"_"+value);
    input.setAttribute("id", "one"+sl+"_"+value);
    input.setAttribute("onclick", "inst_type("+sl+","+value+",'one')");
    td1.appendChild(input);
    var text=document.createTextNode("One Time Recovery");
    td1.appendChild(text);
    var input1=document.createElement("input");
    input1.setAttribute("type", "radio");
    input1.setAttribute("name", "instype"+sl+"_"+value);
    input1.setAttribute("id", "multi"+sl+"_"+value);
    input1.setAttribute("onclick", "inst_type("+sl+","+value+",'multi')");
    input1.setAttribute("checked", "checked");
    td1.appendChild(input1);
    var text1=document.createTextNode("Instalment");
    td1.appendChild(text1);
    row1.appendChild(td1);
    
    var td2=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "text");
    input.setAttribute("name", "inst_amt"+sl+"_"+value);
    input.setAttribute("id", "inst_amt"+sl+"_"+value);
    input.setAttribute("size", "15");
    td2.appendChild(input);
    row1.appendChild(td2);
    
    
    var td=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "text");
    input.setAttribute("name", "inst_cur"+sl+"_"+value);
    input.setAttribute("id", "inst_cur"+sl+"_"+value);
    input.setAttribute("onblur", "checkinst("+sl+","+value+")");
    input.setAttribute("size", "4");
    td.appendChild(input);
    row1.appendChild(td);
    
    
    var td3=document.createElement("td");
    var input1=document.createElement("input");
    input1.setAttribute("type", "text");
    input1.setAttribute("name", "inst_tot"+sl+"_"+value);
    input1.setAttribute("id", "inst_tot"+sl+"_"+value);
    input.setAttribute("onblur", "checkinst("+sl+","+value+")");
    input1.setAttribute("size", "4");
    td3.appendChild(input1);
    row1.appendChild(td3);
    
    
    var td4=document.createElement("td");
    var input=document.createElement("input");
    input.setAttribute("type", "button");
    input.setAttribute("name", "another"+sl+"_"+value);
    input.setAttribute("id", "another"+sl+"_"+value);
    input.setAttribute("value", "Save");
    input.setAttribute("onclick", 'loadpayelement('+sl+','+value+')');
    td4.appendChild(input);

    
    
   
    var input=document.createElement("input");
    input.setAttribute("type", "button");
    input.setAttribute("name", "delete"+sl+"_"+value);
    input.setAttribute("id", "delete"+sl+"_"+value);
    input.setAttribute("onclick", 'deleteElement('+sl+','+value+')');
    input.setAttribute("value", "Delete");  
    input.setAttribute("style", "display:none");  
    td4.appendChild(input);
    row1.appendChild(td4);
    
    tabs.appendChild(row1);
    
    
    var w = document.getElementById(paylist_old).selectedIndex;
    document.getElementById(paylist_new).remove(w); 
    
    document.getElementById("another"+sl+"_"+val).style.display='none';
    document.getElementById("delete"+sl+"_"+val).style.display='';
}

}


function inst_type(sl,val,cmd)
{
	var value="";
	val=parseInt(val);
	
	if(cmd=='one')
	{
		document.getElementById("inst_cur"+sl+"_"+val).style.display='none';
		document.getElementById("inst_tot"+sl+"_"+val).style.display='none';
		document.getElementById("inst_cur"+sl+"_"+val).value="";
		document.getElementById("inst_tot"+sl+"_"+val).value="";
	}
	else if(cmd=='multi')
	{
		document.getElementById("inst_cur"+sl+"_"+val).style.display='';
		document.getElementById("inst_tot"+sl+"_"+val).style.display='';
		document.getElementById("inst_cur"+sl+"_"+val).value="";
		document.getElementById("inst_tot"+sl+"_"+val).value="";
	}
	
}

//*************************************** load payelement getdetails *************************


function loadnewelement(sl,newnum,element,payval,currentinst,totalinst,flow){
	//alert(currentinst);
	//alert(sl);
	//alert(newnum)
	document.getElementById("paylist"+sl+"_"+newnum).value=element;
	document.getElementById("inst_amt"+sl+"_"+newnum).value=payval;
	if(totalinst==0 && currentinst==0)
	{
		
		document.getElementById("inst_cur"+sl+"_"+newnum).style.display='none';
		document.getElementById("inst_tot"+sl+"_"+newnum).style.display='none';

		//alert("one_"+sl+""+newnum);
		document.getElementById("one"+sl+"_"+newnum).checked=true;
		document.getElementById("multi"+sl+"_"+newnum).checked=false;
		
	}
	else
	{
	document.getElementById("inst_cur"+sl+"_"+newnum).value=currentinst;
	document.getElementById("inst_tot"+sl+"_"+newnum).value=totalinst;
	
	document.getElementById("one"+sl+"_"+newnum).checked=false;
	document.getElementById("multi"+sl+"_"+newnum).checked=true;
	}
	
	if(flow=="FR")
	{
		document.getElementById("one"+sl+"_"+newnum).disabled=true;
		document.getElementById("multi"+sl+"_"+newnum).disabled=true;
		document.getElementById("paylist"+sl+"_"+newnum).disabled=true;
		document.getElementById("inst_cur"+sl+"_"+newnum).readOnly=true;
		document.getElementById("inst_tot"+sl+"_"+newnum).readOnly=true;
		document.getElementById("inst_amt"+sl+"_"+newnum).readOnly=true;
		document.getElementById("another"+sl+"_"+newnum).disabled=true;
		document.getElementById("delete"+sl+"_"+newnum).disabled=true;
		
	}
	else
	{
		document.getElementById("one"+sl+"_"+newnum).disabled=true;
		document.getElementById("multi"+sl+"_"+newnum).disabled=true;
		document.getElementById("paylist"+sl+"_"+newnum).disabled=true;
		document.getElementById("inst_cur"+sl+"_"+newnum).readOnly=true;
		document.getElementById("inst_tot"+sl+"_"+newnum).readOnly=true;
		document.getElementById("inst_amt"+sl+"_"+newnum).readOnly=true;
		document.getElementById("another"+sl+"_"+newnum).disabled=false;
		document.getElementById("delete"+sl+"_"+newnum).disabled=false;
	}
	//alert("hai");
	loadpayelement(sl,newnum);
}



//************************************************** Delete Element ********************************************


function deleteElement(sl,val)
{


	var value=parseInt(val)+1;
	var element="paylist"+sl+"_"+val;
	
	var element_new="paylist"+sl+"_"+maximum;
	var rowid="row"+sl+"_"+val;
	//alert(rowid);


	 var select=document.getElementById(element_new);
	 var w = document.getElementById(element).selectedIndex;
 //alert(w);
	 var newoption=document.createElement("option");
	 newoption.text=document.getElementById(element).options[w].text;
	 newoption.value=document.getElementById(element).options[w].value;
	 select.appendChild(newoption);
	 
	 
	 var tbody=document.getElementById("tlist_"+sl);
 	//document.getElementById(rowid).style.display='none';
 	//alert(row);
 	tbody.removeChild(document.getElementById(rowid));
 	
}
//****************************************************** GPF and CPS Amount Checking ************************************8
function Checkconstraint(sl,val)
{
	
	var netamount=0;

//	var salary_year=document.getElementById("syear").value;
//	var salary_month=document.getElementById("smonth").value;
    var sal_year=salary_year[sl];
   // alert("HELLO");
    var sal_month=salary_month[sl];
   // alert("HELLO");
	var employee_id=document.getElementById("txtEmployeeid").value;
	var element=document.getElementById("paylist"+sl+"_"+val).value;
	//alert("HELLO");
	//var element=document.getElementById("deduc_ele").value;
	
	var url="../../../../Hrm_emp_Gpf_Cpf_Check?command=GPFCPF&PAY_ELEMENT_ID="+element+"&salary_year="+sal_year+"&salary_month="+sal_month+"&employee="+employee_id;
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
	              var retu=true;
	              if(command=="GetGPFCPF")
	              {
	            	   netamount=baseresponse.getElementsByTagName("amount")[0].firstChild.nodeValue; 
	            	  var amt=document.getElementById("inst_amt"+sl+"_"+val).value;
	            	 amt=parseInt(amt);
	            	
	            	 netamount=parseInt(netamount);
	       			if(amt<netamount)
	       			{
	       			
	       				alert("Please Atleast Enter Minimum amount Rs."+netamount+" or above");
	       				document.getElementById("inst_amt"+sl+"_"+val).value="";
	       				document.getElementById("inst_amt"+sl+"_"+val).value=netamount;
	       				retu=false;
	       			//	alert(netamount);
//	       				if(REG_SUBS_AMT>netamount)
//	       					document.getElementById("other_amt_rec").value=REG_SUBS_AMT;
//	       				else
//	       				document.getElementById("other_amt_rec").value=netamount;
	       				
	       			}
	       			else
	       				retu=true;
	       		
	              }
	              return retu;
		}
    };
    req.send(null);
	

    return true;
	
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
		alert("Enter Pay Process year");
		return false;
	}
	else if(document.getElementById("smonth").selectedIndex==0)
	{
		alert("Select Pay Process Month");
		return false;
	}
	else if(document.getElementById("process_id").selectedIndex==0)
	{
		alert("Select Pay process Id");
		return false;
	}

	else
	{
		var j=0;
		var retu=true;
		while(j<pay_elements.length && retu==true)		
		{
		if(element_type[j]=="E")
		{
			
			if(document.getElementById(pay_elements[j]).checked==true)
			{

		
				var i=0;
						while(i<break_slno.length && retu==true)
						{
							if(document.getElementById(pay_elements[j]+"_"+i).value=="")
							{
								alert("Enter Break Amount for the Element of "+ pay_elements_desc[j]);
								retu=false;
							}	
					
					i++;
						}
				
				
			
				
			}
		
		}
		j++;
		}
		return retu;
	}
	
}

function met_new(){
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("txtEmployeeid").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		//document.getElementById("smonth").selectedIndex=0;
		   var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=getemployee&employee="+txtEmployeeid+"&office="+office;
	       var req=getTransport();
	       req.open("POST",url,true);
	       req.onreadystatechange=function()
	       { 
	    	   newresponse(req);
	       }
	       req.send(null);
	}
}

function editperiod()
{
	if(document.getElementById("txtEmployeeid").value=="" || document.getElementById("txtEmployeeid").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else if(document.getElementById("syear").value=="" || document.getElementById("syear").length==0)
	{
		
		alert("Select Salary Month");
		clear_rows();
	}
	else if(document.getElementById("smonth").value=="" || document.getElementById("smonth").selectedIndex==0)
	{
		
		alert("Select Salary Month");
		clear_rows();
	}
	else
	{
	if (winemp && winemp.open && !winemp.closed) 
    {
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
function gotosearch()
{
	getBreakup();
}

function getDA(val)
{
	
//alert(val);
    
    

	var sal_year=salary_year[val];
	var sal_month=salary_month[val];
	var employee_id=document.getElementById("txtEmployeeid").value;
	//var element=document.getElementById("deduc_ele").value;
try
{
	var basic=document.getElementById('E01_'+val).value;
}
catch(e)
{
}
	//alert(basic);
	if(basic=="")
	{
		//alert("Enter Basic Pay Amount");
		document.getElementById("E01_"+val).focus();
	}
	else
	{

	var salesdate="01"+"/"+sal_month+"/"+sal_year;
	//alert(salesdate);
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getda&salesdate="+salesdate+"&employee_id="+employee_id+"&basic="+basic;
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
	              if(command=="GETDA")
	              {
	            	   netamount=baseresponse.getElementsByTagName("amount")[0].firstChild.nodeValue; 
	            	
	            	  document.getElementById("E05_"+val).value=netamount;
	            	  document.getElementById("E05").checked=true;
	            	  document.getElementById("E01").checked=true;
	    
	      
	       		
	              }
		}
    };
    req.send(null);
	}
	

	
	
}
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
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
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

function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
//    document.getElementById("emp_name").value=name;
//    document.getElementById("desg_name").value=designation;
    
    met_new();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}

function loadMonth1()
{
	
	var sales_year=document.getElementById("salyear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("salyear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("salmonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>0;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}

function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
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
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}
//********************************************CLEAR BREAKUP *********************************************
function clear_break()
{
	document.getElementById("salmonth").selectedIndex=0;
	var earn=document.getElementById("brkid");
	var child=earn.childNodes;
	   for(var c=child.length-1;c>=0;c--)
	   {
		   earn.removeChild(child[c]);
	   }
	   
	   clear_tabs();
	   
}
//********************************************CLEAR TABLES ***********************************************

function clear_tabs()
{
	
	var earn=document.getElementById("earn");
	var dedu=document.getElementById("ded");
	var child=earn.childNodes;
	   for(var c=child.length-1;c>=0;c--)
	   {
		   earn.removeChild(child[c]);
	   }
	   
	   
		var child1=dedu.childNodes;
		   for(var c=child1.length-1;c>=0;c--)
		   {
			   dedu.removeChild(child1[c]);
		   }
		   
		   for(var i=0;i<break_slno.length;i++)
		   sequence[i]=0;
	//alert("HELLO");
}

//******************************************* GET DUPLICATES ************************************
function getDuplicates()
{	

	
	clear_break();
	
	var proc_id=document.getElementById("process_id").value;
	var emp_id=document.getElementById("txtEmployeeid").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=getduplicate&proc_id="+proc_id+"&emp_id="+emp_id;
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    { 
 	   newresponse(req);
    }
    req.send(null);
}

//******************************************* GET PROCESS ID **********************************************
function getProcess_id()
{
	document.getElementById("process_id").selectedIndex=0;
	var earn=document.getElementById("process_id");

	var child=earn.childNodes;
	   for(var c=child.length-1;c>1;c--)
	   {
		   earn.removeChild(child[c]);
	   }
	clear_break();
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var url="../../../../Hrm_pay_emp_breakup_earn_ded_sup?command=getprocessid&syear="+syear+"&smonth="+smonth+"&off_id="+off_id+"&group_id="+group_id;
    var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    { 
 	   newresponse(req);
    }
    req.send(null);
}