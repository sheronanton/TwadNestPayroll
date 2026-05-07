 var xmlhttp; 
 function nullCheck()
 {
             if(document.Hrm_Pay_elemnts_Attr.element_name.value==0 ||document.Hrm_Pay_elemnts_Attr.element_name.value=="")
             {
             alert("Choose Pay Element Name ");
                       
             return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.element_value_type[0].checked==false && document.Hrm_Pay_elemnts_Attr.element_value_type[1].checked==false &&  document.Hrm_Pay_elemnts_Attr.element_value_type[2].checked==false)
             {
             alert("select Element Value Type  ");
                       
             return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.show_payslip[0].checked==false && document.Hrm_Pay_elemnts_Attr.show_payslip[1].checked==false )
             {
             alert("select Show in Payslip");                       
             return 0;
             }
             else if((document.Hrm_Pay_elemnts_Attr.recurring_nextmonth[0].checked==false && document.Hrm_Pay_elemnts_Attr.recurring_nextmonth[1].checked==false ))
             {
             alert("select Recurring for next month");                       
             return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.appl_suspension[0].checked==false && document.Hrm_Pay_elemnts_Attr.appl_suspension[1].checked==false )
             {
             alert("select Applicable for Suspension ");
             return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.min_gpf[0].checked==false && document.Hrm_Pay_elemnts_Attr.min_gpf[1].checked==false )
             {
                 alert("select Applicable for Minimum GPF");
                 return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.applicable_income_tax[0].checked==false && document.Hrm_Pay_elemnts_Attr.applicable_income_tax[1].checked==false )
             {
                 alert("select Applicable for Income Tax");
                 return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.applicable_prof_tax[0].checked==false && document.Hrm_Pay_elemnts_Attr.applicable_prof_tax[1].checked==false )
             {
                 alert("select Applicable for Prof. Tax");
                 return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.pension[0].checked==false && document.Hrm_Pay_elemnts_Attr.pension[1].checked==false )
             {
                 alert("select Applicable for Pension");
                 return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.dcrg[0].checked==false && document.Hrm_Pay_elemnts_Attr.dcrg[1].checked==false )
             {
                 alert("select Applicable for DCRG");
                 return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.loss_pay[0].checked==false && document.Hrm_Pay_elemnts_Attr.loss_pay[1].checked==false )
             {
                 alert("select Applicable for Loss of Pay(Prorata calculation)");
                 return 0;
             }
             else if(document.Hrm_Pay_elemnts_Attr.date.value=="" )
             {
                 alert("select Effective From");
                 return 0;
             }
             
     return 1;

 }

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

function clearAll(){
	
	 document.getElementById("element_name").value=0;
	 document.getElementById("element_name").disabled=false;
	 document.getElementById("element_type").disabled=false;
	 document.getElementById("element_sub_type").disabled=false;
	 document.getElementById("entry").checked=true;
	 document.getElementById("function").checked=false;
	 document.getElementById("payslip_yes").checked=true;
	 document.getElementById("payslip_no").checked=false;
	 document.getElementById("recur_yes").checked=true;
	 document.getElementById("recur_no").checked=false;
	 document.getElementById("susp_yes").checked=false ;
	 document.getElementById("susp_no").checked=true;
	 document.getElementById("min_gpf_yes").checked=false;
	 document.getElementById("min_gpf_no").checked=true; 
	 document.getElementById("appl_income_yes").checked=false;
	 document.getElementById("appl_income_no").checked=true; 
	 document.getElementById("appl_prof_yes").checked=false;
	 document.getElementById("appl_prof_no").checked=true;
	 document.getElementById("pension_yes").checked=false;
	 document.getElementById("pension_no").checked=true;
	 document.getElementById("dcrg_yes").checked=false;
	 document.getElementById("dcrg_no").checked=true;
	 document.getElementById("loss_pay_yes").checked=false;
	 document.getElementById("loss_pay_no").checked=true;
	 document.getElementById("date").Value="";
	 document.getElementById("list_order_no").value="";
	 document.getElementById("date").value="";
	 document.getElementById("remarks").value="";
     document.getElementById("list_order_no").value="";
     document.getElementById("pay_fix").style.display='none';
}

function call(command){
	xmlhttp=getxmlhttpObject();
	if(xmlhttp==null){
	    alert("Your browser doesnot support AJAX");
	    return;
	}   
    if(command=="Add"){ 
  	if(nullCheck()){
  		var pay_fixed_value=0;
    	var element_id=document.getElementById("element_name").value;    	
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.element_value_type.length; i++)
 	   {
 	   if (document.Hrm_Pay_elemnts_Attr.element_value_type[i].checked)
 	      {
 	      var element_value_type = document.Hrm_Pay_elemnts_Attr.element_value_type[i].value;
 	      }
 	   }
    	//alert("element_value_type"+element_value_type);
    	
    	if(element_value_type=="FIXED")
    		var pay_fixed_value=document.getElementById("pay_fix_value").value;
 	
 	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.show_payslip.length; i++)
	   	{
 		if (document.Hrm_Pay_elemnts_Attr.show_payslip[i].checked)
 		{
 			var payslip = document.Hrm_Pay_elemnts_Attr.show_payslip[i].value;
 		}
	   	}
 	
 	
 	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.recurring_nextmonth.length; i++)
	   	{
 		if (document.Hrm_Pay_elemnts_Attr.recurring_nextmonth[i].checked)
 		{
 			var sub_month = document.Hrm_Pay_elemnts_Attr.recurring_nextmonth[i].value;
 		}
	   	}
 	
 	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.appl_suspension.length; i++)
	   	{
 		if (document.Hrm_Pay_elemnts_Attr.appl_suspension[i].checked)
 		{
 			var suspension = document.Hrm_Pay_elemnts_Attr.appl_suspension[i].value;
 		}
	   	}
 	
 	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.min_gpf.length; i++)
	   	{
 		if (document.Hrm_Pay_elemnts_Attr.min_gpf[i].checked)
 		{
 			var min_gpf = document.Hrm_Pay_elemnts_Attr.min_gpf[i].value;
 		}
	   	}
 	
 	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.applicable_income_tax.length; i++)
	   	{
 		if (document.Hrm_Pay_elemnts_Attr.applicable_income_tax[i].checked)
 		{
 			var income_tax = document.Hrm_Pay_elemnts_Attr.applicable_income_tax[i].value;
 		}
	   	}
	   for (var i=0; i < document.Hrm_Pay_elemnts_Attr.applicable_prof_tax.length; i++)
	   	{
		if (document.Hrm_Pay_elemnts_Attr.applicable_prof_tax[i].checked)
		{
			var prof_tax = document.Hrm_Pay_elemnts_Attr.applicable_prof_tax[i].value;
		}
	   	}
	  for (var i=0; i < document.Hrm_Pay_elemnts_Attr.pension.length; i++)
	   	{
		if (document.Hrm_Pay_elemnts_Attr.pension[i].checked)
		{
			var pension = document.Hrm_Pay_elemnts_Attr.pension[i].value;
		}
	   	}
	  
	 for (var i=0; i < document.Hrm_Pay_elemnts_Attr.dcrg.length; i++)
	   	{
		if (document.Hrm_Pay_elemnts_Attr.dcrg[i].checked)
		{
			var dcrg = document.Hrm_Pay_elemnts_Attr.dcrg[i].value;
		}
	   	}
	 for (var i=0; i < document.Hrm_Pay_elemnts_Attr.loss_pay.length; i++)
	   	{
		if (document.Hrm_Pay_elemnts_Attr.loss_pay[i].checked)
		{
			var loss_pay = document.Hrm_Pay_elemnts_Attr.loss_pay[i].value;
		}
	   	}
	 
	 
	 for (var i=0; i < document.Hrm_Pay_elemnts_Attr.officespec.length; i++)
	   	{
		if (document.Hrm_Pay_elemnts_Attr.officespec[i].checked)
		{
			var officespec = document.Hrm_Pay_elemnts_Attr.officespec[i].value;
		}
	   	}
	 
    	var date=document.getElementById("date").value;
    	var remarks=document.getElementById("remarks").value;
    	var lst_ord=document.getElementById("list_order_no").value;
    	
        url="../../../../Hrm_Pay_Elements_Attr_MST?command=Add&element_name="+element_id+"&element_value_type="+element_value_type;
        url=url+"&payslip="+payslip+"&sub_month="+sub_month+"&suspension="+suspension;
        url=url+"&min_gpf="+min_gpf+"&income_tax="+income_tax+"&prof_tax="+prof_tax+"&pay_element_value="+pay_fixed_value+"&office_spec="+officespec;
        url=url+"&pension="+pension+"&dcrg="+dcrg+"&loss_pay="+loss_pay+"&date="+date+"&remarks="+remarks+"&lst_ord="+lst_ord;
        
       
        url=url+"&sid="+Math.random();
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null); 
    	}
    }
    if(command=="get")
    { 
    	
    	document.getElementById("pay_fix").style.display='none';
    	
    	document.getElementById("add").disabled=false;
    	document.getElementById("update").disabled=true;
    	var element_type=document.getElementById("element_type").value;
    	var element_sub_type=document.getElementById("element_sub_type").value;
    	url="../../../../Hrm_Pay_Elements_Attr_MST?command=get&element_type="+element_type+"&element_sub_type="+element_sub_type;
        url=url+"&sid="+Math.random();
    	xmlhttp.open("GET",url,true);
    	//alert("url");
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null);  
    }

    if(command=="Update")
    {      
    	if(nullCheck()){
    		var pay_fixed_value=0;
    	var old_element_id=document.getElementById("old_element_id").value;
    	//alert(old_element_id);
    	var element_id=document.getElementById("element_name").value;    	
     	var date=document.getElementById("date").value;
    	var remarks=document.getElementById("remarks").value;
    	
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.element_value_type.length; i++)
    	   {
    	   if (document.Hrm_Pay_elemnts_Attr.element_value_type[i].checked)
    	      {
    	      var element_value_type = document.Hrm_Pay_elemnts_Attr.element_value_type[i].value;
    	      }
    	   }
    	if(element_value_type=="FIXED")
    		var pay_fixed_value=document.getElementById("pay_fix_value").value;
    	
    	//alert("1");
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.show_payslip.length; i++)
 	   	{
    		if (document.Hrm_Pay_elemnts_Attr.show_payslip[i].checked)
    		{
    			var payslip = document.Hrm_Pay_elemnts_Attr.show_payslip[i].value;
    		}
 	   	}
    //	alert("2");
    	
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.recurring_nextmonth.length; i++)
 	   	{
    		if (document.Hrm_Pay_elemnts_Attr.recurring_nextmonth[i].checked)
    		{
    			var sub_month = document.Hrm_Pay_elemnts_Attr.recurring_nextmonth[i].value;
    		}
 	   	}
    //	alert("3");
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.appl_suspension.length; i++)
 	   	{
    		if (document.Hrm_Pay_elemnts_Attr.appl_suspension[i].checked)
    		{
    			var suspension = document.Hrm_Pay_elemnts_Attr.appl_suspension[i].value;
    		}
 	   	}
    	//alert("4");
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.min_gpf.length; i++)
 	   	{
    		if (document.Hrm_Pay_elemnts_Attr.min_gpf[i].checked)
    		{
    			var min_gpf = document.Hrm_Pay_elemnts_Attr.min_gpf[i].value;
    		}
 	   	}
    	
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.applicable_income_tax.length; i++)
 	   	{
    		if (document.Hrm_Pay_elemnts_Attr.applicable_income_tax[i].checked)
    		{
    			var income_tax = document.Hrm_Pay_elemnts_Attr.applicable_income_tax[i].value;
    		}
 	   	}
    	
 	   for (var i=0; i < document.Hrm_Pay_elemnts_Attr.applicable_prof_tax.length; i++)
	   	{
   		if (document.Hrm_Pay_elemnts_Attr.applicable_prof_tax[i].checked)
   		{
   			var prof_tax = document.Hrm_Pay_elemnts_Attr.applicable_prof_tax[i].value;
   		}
	   	}
 	
 	  for (var i=0; i < document.Hrm_Pay_elemnts_Attr.pension.length; i++)
	   	{
 		if (document.Hrm_Pay_elemnts_Attr.pension[i].checked)
 		{
 			var pension = document.Hrm_Pay_elemnts_Attr.pension[i].value;
 		}
	   	}
 	 
 	 for (var i=0; i < document.Hrm_Pay_elemnts_Attr.dcrg.length; i++)
	   	{
		if (document.Hrm_Pay_elemnts_Attr.dcrg[i].checked)
		{
			var dcrg = document.Hrm_Pay_elemnts_Attr.dcrg[i].value;
		}
	   	}
 	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.loss_pay.length; i++)
   	{
	if (document.Hrm_Pay_elemnts_Attr.loss_pay[i].checked)
	{
		var loss_pay = document.Hrm_Pay_elemnts_Attr.loss_pay[i].value;
	}
   	}
	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.officespec.length; i++)
   	{
	if (document.Hrm_Pay_elemnts_Attr.officespec[i].checked)
	{
		var officespec = document.Hrm_Pay_elemnts_Attr.officespec[i].value;
	}
   	}
 	
 	
 	
 	
 	
 	lst_ord=document.getElementById("list_order_no").value;
    	 url="../../../../Hrm_Pay_Elements_Attr_MST?command=Update&element_name="+element_id+"&element_value_type="+element_value_type;
         url=url+"&payslip="+payslip+"&sub_month="+sub_month+"&suspension="+suspension;
         url=url+"&min_gpf="+min_gpf+"&income_tax="+income_tax+"&prof_tax="+prof_tax+"&pay_element_value="+pay_fixed_value+"&office_spec="+officespec;
         url=url+"&pension="+pension+"&dcrg="+dcrg+"&loss_pay="+loss_pay+"&date="+date+"&remarks="+remarks+"&lst_ord="+lst_ord;
        
        url=url+"&sid="+Math.random();
       
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null);  
    }
    }
    if(command=="Validate")
    {      
    	var old_element_id=document.getElementById("old_element_id").value;
    	var element_id=document.getElementById("element_name").value;
    	for (var i=0; i < document.Hrm_Pay_elemnts_Attr.element_value_type.length; i++)
    	   {
    	   if (document.Hrm_Pay_elemnts_Attr.element_value_type[i].checked)
    	      {
    	      var element_value_type = document.Hrm_Pay_elemnts_Attr.element_value_type[i].value;
    	      }
    	   }
    	
    	url="../../../../Hrm_Pay_Elements_Attr_MST?command=Validate&element_name="+element_id+"&old_element_id="+old_element_id;
         
        
        url=url+"&sid="+Math.random();
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null);  
    }
    
    if(command=="Delete")
    { 
    	var old_element_id=document.getElementById("old_element_id").value;
    	var element_id=document.getElementById("element_name").value;
    	 url="../../../../Hrm_Pay_Elements_Attr_MST?command=Delete&old_element_id="+element_id;
    	 url=url+"&sid="+Math.random();
     	xmlhttp.open("GET",url,true);
     	xmlhttp.onreadystatechange=function()
     	{
     		stateChanged(xmlhttp);
     	}
     	xmlhttp.send(null);  
    }
    if (command == "print") {

        var cmbReportType = document.getElementById("cmbReportType").value;

        document.Hrm_Pay_elemnts_Attr.action = "../../../../HRM_Element_Attr_Report?type="+ cmbReportType;
        document.Hrm_Pay_elemnts_Attr.method = "POST";
        document.Hrm_Pay_elemnts_Attr.submit();
        return true;

    }
     if(command=="Check")
    {
    	 var element_id=document.getElementById("element_name").value;
                if(element_id!=0)
                {
                	
                	 url="../../../../Hrm_Pay_Elements_Attr_MST?command=check&element_name="+element_id;;

                     url=url+"&sid="+Math.random();
                 	xmlhttp.open("GET",url,true);
                 	xmlhttp.onreadystatechange=function()
                 	{
                 		stateChanged(xmlhttp);
                 	};
                 	xmlhttp.send(null);  
                 }
                else { 
                	 alert("Please Select Pay Element Name");
                    
                }
    }
}


function stateChanged(xmlhttp)
{
    var flag,command,response;
  
   
    if(xmlhttp.readyState==4)
    {
       if(xmlhttp.status==200)
       {
    	    response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
           
            if(command=="Add")
            {
                if(flag=='success')
                {
                	alert("Added Successfully");
                	call('get');
              	  	clearAll();
                }
            }
            else if(command=="get"){
            	
            	if(flag=='success')
                {            		
                	try{
                		var tlist=document.getElementById("tlist");
	                    while (tlist.childNodes.length > 0) {
	                   	 tlist.removeChild(tlist.firstChild);
	                    }
	                    var len=response.getElementsByTagName("element_id").length;
	                    var seq1=0;
	                    for(var i=0;i<len;i++)
	                    {
	                    	var element_id=response.getElementsByTagName("element_id")[i].firstChild.nodeValue;
		                    var element_name=response.getElementsByTagName("element_name")[i].firstChild.nodeValue;
		                    var element_value_type=response.getElementsByTagName("element_value_type")[i].firstChild.nodeValue;
		                    
		                    var pay_fix_value=response.getElementsByTagName("pay_fix_value")[i].firstChild.nodeValue;
		    	 			var sub_month=response.getElementsByTagName("sub_month")[i].firstChild.nodeValue;
		    	 			
		    	 			var officespec=response.getElementsByTagName("officespec")[i].firstChild.nodeValue;
		    	 			var seq_no=response.getElementsByTagName("seq_no")[i].firstChild.nodeValue;
		    	 			
		    	 			
		    	 		
		    	 			var process_flow_id=response.getElementsByTagName("process_id")[i].firstChild.nodeValue;
		    	 	        if(officespec=="Y")
		    	 	        	officespec="YES";
		    	 	        else
		    	 	        	officespec="NO";
		    	 			
		    	 			
		    	 			
		    	 			var tr=document.createElement("TR");
		    	 			tr.id=seq1;
		    	 			
	                    var td=document.createElement("TD");
	                    var anc=document.createElement("A");
	                    var url="javascript:pick('"+seq1+"')";
	                    anc.href=url;
	                    if(process_flow_id=='FR'){
	                    	var edit=document.createTextNode("Validated");
	                    	
		                   	td.appendChild(edit);
		                   	td.style.color ='green';
		        			td.align='center';
	                    }
	                    else{
		                	var edit=document.createTextNode("Edit");
		                   	anc.appendChild(edit);
		                   	td.appendChild(anc);
	                    }
	                    
	                    tr.appendChild(td);
	                    
	                    var td1=document.createElement("TD");
	                    var element_name=document.createTextNode(element_name);
	                    td1.appendChild(element_name);
	                     
	                    
	                   var hab=document.createElement("TEXT");
	                    hab.type="hidden";
	                    hab.name="element_id"+seq1;
	                    hab.id="element_id"+seq1;
	                    hab.value=element_id;
	                    td1.appendChild(hab);
	                    
	                    var hab1=document.createElement("TEXT");
	                    hab1.type="hidden";
	                    hab1.name="old_element_id";
	                    hab1.value=element_id;
	                    td1.appendChild(hab1); 
	                                     
	                    tr.appendChild(td1); 
	                   
	                   
	                    var td2=document.createElement("TD");
	                    var element_value_type=document.createTextNode(element_value_type);
	                    td2.appendChild(element_value_type);
	                    td2.align="center";

	                   
	                  
	                    tr.appendChild(td2); 

                       
	                  //---------------------------------------------------
	                   
	                    
	                    //---------------------------------------------------------
	                    var td12=document.createElement("TD");
	                    var pay_fix_value=document.createTextNode(pay_fix_value);
	                    td12.appendChild(pay_fix_value);
	                    td12.align="center";
	                    tr.appendChild(td12); 
	                 
	                    
	                   
	                    var td4=document.createElement("TD");
	                    var sub_month=document.createTextNode(sub_month);
	                    
	                    td4.appendChild(sub_month);
	                    td4.align="center";
	                
	                    tr.appendChild(td4);                   
	                    
	               
	                    
	                    var td13=document.createElement("TD");
	                    var officespec=document.createTextNode(officespec);
	                    td13.appendChild(officespec);
	                    tr.appendChild(td13); 
	                    
	                    var td14=document.createElement("TD");
	                    var seq_no=document.createTextNode(seq_no);
	                    td14.appendChild(seq_no);
	                    tr.appendChild(td14); 
	                    
	                   
	                    
	                    
	                   
	 					tlist.appendChild(tr);                     
	                    seq1++;
	                    }
                	}
                	catch(e){ //alert("Error Here"+e);
                	}
            }
            	getElementNames('Hrm_Pay_elemnts_Attr')
         }
    

       else if(command=="update"){           
    	   if(flag=='success')
           {
    		   alert("Update Successfully");
    		   call('get'); 
    		   clearAll();
           }
       }
       else if(command=="validate"){           
    	   if(flag=='success')
           {
    		   alert("Successfully Validate");
    		   call('get');   
    		   clearAll();
           }
       }
       else if(command=="check")
		{
    	   if(flag=='existing')
           {
			alert("Pay Element Name Already Exist");
			document.getElementById("element_name").value=0;
           }
		}
       else if(command=="delete"){
    	   if(flag=='success')
           {
    		   alert("Deleted Successfully");
    		   call('get');
    		   clearAll();
           }
       }
    }
  } 
}
function pick(i){
	
	  	var element_id=document.getElementById(i); 
	  
	  	var rcells=element_id.cells;
   		var element_id=rcells.item(1).firstChild.nodeValue;
   		var ddff="element_id"+i;
   		var payelement_id=document.getElementById(ddff).value;
   		
   		
   		

   	 url="../../../../Hrm_Pay_Elements_Attr_MST?command=gettingvalue&element_name="+payelement_id;
     
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		storedata(xmlhttp);
    	};
    	xmlhttp.send(null);  
   		
   		
}

function storedata(xmlhttp)
{
    if(xmlhttp.readyState==4)
    {
       if(xmlhttp.status==200)
       {
    	   
    	   
    	   response=xmlhttp.responseXML.getElementsByTagName("response")[0];
           command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
           flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
          // alert(flag);
           if(flag=="success")
           {
        	   var payelement=response.getElementsByTagName("element_id")[0].firstChild.nodeValue;
        	   var element_value_type=response.getElementsByTagName("element_value_type")[0].firstChild.nodeValue;
        	   var listorder=response.getElementsByTagName("listorder")[0].firstChild.nodeValue;
        	   var pay_fix_value=response.getElementsByTagName("pay_fix_value")[0].firstChild.nodeValue;
        	   var sub_month=response.getElementsByTagName("sub_month")[0].firstChild.nodeValue;
        	   var officespec=response.getElementsByTagName("officespec")[0].firstChild.nodeValue;
        	   var payslip=response.getElementsByTagName("payslip")[0].firstChild.nodeValue;
        	   var appit=response.getElementsByTagName("appit")[0].firstChild.nodeValue;
        	   var apptax=response.getElementsByTagName("apptax")[0].firstChild.nodeValue;
        	   var appsuspend=response.getElementsByTagName("appsuspend")[0].firstChild.nodeValue;
        	   var appgpf=response.getElementsByTagName("appgpf")[0].firstChild.nodeValue;
        	   var applpension=response.getElementsByTagName("applpension")[0].firstChild.nodeValue;
        	   var appdcrg=response.getElementsByTagName("appdcrg")[0].firstChild.nodeValue;
        	   var apploss=response.getElementsByTagName("apploss")[0].firstChild.nodeValue;
        	   var effectdate=response.getElementsByTagName("effectdate")[0].firstChild.nodeValue;
        	   var remarks=response.getElementsByTagName("remarks")[0].firstChild.nodeValue;
        	   
        	   
        	   document.getElementById("element_name").value=payelement;
     
        	   
        	   if(element_value_type=="FIXED")
        	   {
        		   document.getElementById("fixed").checked=true;
        		   document.getElementById("pay_fix").style.display='';
        	   }
        	   else if(element_value_type=="FUNCTION")
        	         document.getElementById("function").checked=true;
        	   else
        		   document.getElementById("entry").checked=true;
        	   
        	   
        	   document.getElementById("list_order_no").value=listorder;
        	   document.getElementById("pay_fix_value").value=pay_fix_value;
        	  if(payslip=='Y')
        		  document.getElementById("payslip_yes").checked=true;
        	  else
        		  document.getElementById("payslip_no").checked=true;
        	   
        	  if(sub_month=='Y')
        		  document.getElementById("recur_yes").checked=true;
        	  else
        		  document.getElementById("recur_no").checked=true;
        	   
        	  if(appsuspend=='Y')
        		  document.getElementById("susp_yes").checked=true;
        	  else
        		  document.getElementById("susp_no").checked=true;
        	   
        	  if(appgpf=='Y')
        		  document.getElementById("min_gpf_yes").checked=true;
        	  else
        		  document.getElementById("min_gpf_no").checked=true;
        	   
        	  if(appit=='Y')
        		  document.getElementById("appl_income_yes").checked=true;
        	  else
        		  document.getElementById("appl_income_no").checked=true;
        	   
        	  if(apptax=='Y')
        		  document.getElementById("appl_prof_yes").checked=true;
        	  else
        		  document.getElementById("appl_prof_no").checked=true;
        	   
        	  if(applpension=='Y')
        		  document.getElementById("pension_yes").checked=true;
        	  else
        		  document.getElementById("pension_no").checked=true;
        	   
        	  
        	  if(appdcrg=='Y')
        		  document.getElementById("dcrg_yes").checked=true;
        	  else
        		  document.getElementById("dcrg_no").checked=true;
        	   
        	  
        	  
        	  if(apploss=='Y')
        		  document.getElementById("loss_pay_yes").checked=true;
        	  else
        		  document.getElementById("loss_pay_no").checked=true;
        	  
        	  if(officespec=='Y')
        		  document.getElementById("off_spec_yes").checked=true;
        	  else
        		  document.getElementById("off_spec_no").checked=true;
        	   
        	  document.getElementById("date").value=effectdate;
        	  document.getElementById("remarks").value=remarks;
        	  document.getElementById("add").disabled=true;
        	  document.getElementById("update").disabled=false;
        	  document.getElementById("delete").disabled=false;
        	  document.getElementById("validate").disabled=false;
        	  
        	  
        	   
           }
       }
    }
	
	
}
