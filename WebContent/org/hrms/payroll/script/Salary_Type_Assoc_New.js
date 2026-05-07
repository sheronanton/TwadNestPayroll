//alert('detail');
var role_value='';
var desigval='';
var txtOffice_Id =0;


function getxmlhttpObject() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
		try {
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} catch (e2) {
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') {
		req = new XMLHttpRequest();
	}
	return req;

}
    


function frmrolesubmit()
{
   
    
	txtOffice_Id = document.getElementById("txtOffice_Id").value;
       var sele_bnk="";
        
        
        if(document.frmValidationSummaryRep.sel_bnk.length)
        {
                  for(i=0;i<document.frmValidationSummaryRep.sel_bnk.length;i++)
                    {
                            
                            	sele_bnk= sele_bnk+document.frmValidationSummaryRep.sel_bnk[i].value +",";
                               
                            
                    }
                    
        }
        xmlhttp2 = getxmlhttpObject();
        if (xmlhttp2 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}
    	
        var url2=null;
        if(sele_bnk=="")
        {
        	sele_bnk="nullval";
        }
       
       // alert(sele_bnk);
  
        url2 = "../../../../salary_type_assoc_new?command=submitt&txtOffice_Id="+txtOffice_Id+"&sele_bnk="+sele_bnk;
 
        xmlhttp2.open("GET", url2, true);
		xmlhttp2.onreadystatechange = stateChanged2;
		xmlhttp2.send(null);
      
}

    
function frmrolevalidate()
{
   
    
 
       var sele_bnk="";
       txtOffice_Id = document.getElementById("txtOffice_Id").value;
        
        if(document.frmValidationSummaryRep.sel_bnk.length)
        {
                  for(i=0;i<document.frmValidationSummaryRep.sel_bnk.length;i++)
                    {
                            
                            	sele_bnk= sele_bnk+document.frmValidationSummaryRep.sel_bnk[i].value +",";
                               
                            
                    }
                    
        }
        xmlhttp3 = getxmlhttpObject();
        if (xmlhttp3 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}
    	
        var url3=null;
        if(sele_bnk=="")
        {
        	
        	alert("Empty selected List...Please choose bank List ");
        	sele_bnk=0;
        	document.frmValidationSummaryRep.glo_bnk.focus();
        	return false;
        }
        else
        {
        //alert(sele_bnk);
  
        url3 = "../../../../salary_type_assoc_new?command=validate&txtOffice_Id="+txtOffice_Id+"&sele_bnk="+sele_bnk;
 
        xmlhttp3.open("GET", url3, true);
        xmlhttp3.onreadystatechange = stateChanged3;
        xmlhttp3.send(null);
        }
      
}









var s=0;
var hier=true;
var level=true;
var city=true;
var  other=true;
    
var change=0;
function testFunction(val)
{
    
	//alert(val);
	if(document.frmValidationSummaryRep.sel_bnk[val].style.color == "green")
	{
		//alert("is green");
		 document.frmValidationSummaryRep.Submit3.disabled=true;
		  document.frmValidationSummaryRep.Submit4.disabled=true;
		
		
	}
	else
	{
		document.frmValidationSummaryRep.Submit3.disabled=false;
		  document.frmValidationSummaryRep.Submit4.disabled=true;
	}
	
}

function testFunction1(val)
{
    
	//alert(val);
	if(document.frmValidationSummaryRep.glo_bnk[val].style.color != "green")
	{
		//alert("is green");
		 document.frmValidationSummaryRep.Button.disabled=false;
		  document.frmValidationSummaryRep.Submit2.disabled=false;
		
		
	}
	
}

function moveSelected(fromBox, toBox) {
    
    if(fromBox.length < 1) {
        alert('There is no item(s) in Source Box');
        return false;
    }

    if(fromBox.options.selectedIndex == -1) {
        alert('Please Select an Item in to move');
        return false;
    }
change=0;
    while (fromBox.options.selectedIndex >= 0 ) { 
            var text = fromBox.options[fromBox.options.selectedIndex].text;
            var value = fromBox.options[fromBox.options.selectedIndex].value;
            toBox.options[toBox.length] = new Option(text, value);
            fromBox.remove(fromBox.options.selectedIndex);
            change=change+1;
    }
    
    if(change!=0)
    {
    	document.frmValidationSummaryRep.Submit3.disabled=false;
  	  document.frmValidationSummaryRep.submit1.disabled=false;
  	  //document.frmValidationSummaryRep.validate.disabled=true;
    }
    /*
     * 
     *  document.frmValidationSummaryRep.Submit3.disabled=true;
                    	  document.frmValidationSummaryRep.Submit4.disabled=true;
                    	  document.frmValidationSummaryRep.validate.disabled=true;
     */
    
}    
function moveAll(fromBox, toBox) {
    
    if(fromBox.length < 1) {
        alert('There is no item(s) in Source Box');
        return false;
    }
   change=0;
    var length = fromBox.options.length;
    for(i = 0; i < length; i++) {
        var text = fromBox.options[0].text;
        var value = fromBox.options[0].value;
        toBox.options[toBox.length] = new Option(text, value);
        fromBox.remove(0);
        change=change+1;
    }
    if(change!=0)
    {
    	document.frmValidationSummaryRep.Submit3.disabled=false;
  	  //document.frmValidationSummaryRep.Submit4.disabled=false;
  	  //document.frmValidationSummaryRep.validate.disabled=true;
    }
}

var acc=0;
function getDesignation1()
{
	acc=document.frmValidationSummaryRep.cmbsgroup1.value;
	//alert(acc);
	call('get');
	 document.frmValidationSummaryRep.Submit3.disabled=false;
	  document.frmValidationSummaryRep.Submit4.disabled=false;
	  document.frmValidationSummaryRep.validate.disabled=false;
	  document.frmValidationSummaryRep.Button.disabled=false;
	  document.frmValidationSummaryRep.Submit2.disabled=false;
	  document.frmValidationSummaryRep.submit1.disabled=false;
	  
}

function call(command) {

	xmlhttp = getxmlhttpObject();
	xmlhttp1 = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttp1 == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	
	var url = "",url1="";
	if (command == "get") {
		txtOffice_Id = document.getElementById("txtOffice_Id").value;

	
		
		url = "../../../../salary_type_assoc_new?command=get&txtOffice_Id="+txtOffice_Id;
		
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		
		url1 = "../../../../salary_type_assoc_new?command=get1&txtOffice_Id="+txtOffice_Id;
		
				xmlhttp1.open("GET", url1, true);
				xmlhttp1.onreadystatechange = stateChanged1;
				xmlhttp1.send(null);
		
		
		
		
	} 
	else if (command == "loadname") {
		
		txtOffice_Id = document.getElementById("txtOffice_Id").value;
		
		if(txtOffice_Id=="")
		{
		}
		else
		{
			var urln = "../../../../salary_type_assoc_new?command=loadname&txtOffice_Id="+ txtOffice_Id;
			
			xmlhttp.open("GET", urln, true);
			xmlhttp.onreadystatechange = function()
			{
				if (xmlhttp.readyState == 4) {
					if (xmlhttp.status == 200) {
						
						 var response1="";
						response1 = xmlhttp.responseXML.getElementsByTagName("response")[0];
						command1 = response1.getElementsByTagName("command")[0].firstChild.nodeValue;
						flag1 = response1.getElementsByTagName("flag")[0].firstChild.nodeValue;
						//alert(command1+""+flag1);
				if (command1 == "loadname") {
					if (flag1 == 'success') {
						

						var office_n = response1.getElementsByTagName("office_name")[0].firstChild.nodeValue;
						
						document.getElementById("txtOffice_name").value = office_n;
						
						call('get');

					} 

				}
				
					}
				}
			};
			xmlhttp.send(null);
			
			
			 document.frmValidationSummaryRep.Submit3.disabled=false;
			  document.frmValidationSummaryRep.Submit4.disabled=false;
			  document.frmValidationSummaryRep.validate.disabled=false;
			  document.frmValidationSummaryRep.Button.disabled=false;
			  document.frmValidationSummaryRep.Submit2.disabled=false;
			  document.frmValidationSummaryRep.submit1.disabled=false;
		}
		

	}
	else if (command == "print") {

		var cmbReportType = document.getElementById("cmbReportType").value;
		
		
		document.frmValidationSummaryRep.action = "../../../../office_saltype_link_mst_report?type="
				+ cmbReportType;
		document.frmValidationSummaryRep.method = "POST";
		document.frmValidationSummaryRep.submit();
		
		
		return true;

	}

}

function stateChanged() {

	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			
			
			 var i=0;
      	   var des=document.getElementById("glo_bnk");
      	      des.innerHTML='';
      	    var response1="";
			response1 = xmlhttp.responseXML.getElementsByTagName("response")[0];
			command1 = response1.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = response1.getElementsByTagName("flag")[0].firstChild.nodeValue;
			var bank_id = response1.getElementsByTagName("bank_id").length;
		
			if (command1 == "get") {
			
				if (flag1 == 'success') {
					  
					
					var value=response1.getElementsByTagName("bank_id").length;
                    
                       var option=document.createElement("OPTION");
                      for(var i=0;i<value;i++)
                       {
                   
                           var id=response1.getElementsByTagName("bank_id")[i].firstChild.nodeValue;
                           var name=response1.getElementsByTagName("bank_name")[i].firstChild.nodeValue;
                           var option=document.createElement("OPTION");
                             option.text=name;
                             option.value=id;
                           
                             try
                             {
                                 des.add(option);
                             }
                             catch(errorObject)
                             {
                                 des.add(option,null);
                             }
                       }
					
					

				} else {

					
					alert("Failure in loading values");
				}

			} 	 
			if(bank_id==0)
			{
				document.frmValidationSummaryRep.Button.disabled=true;
				  document.frmValidationSummaryRep.Submit2.disabled=true;
				  document.frmValidationSummaryRep.submit1.disabled=true;
			}

			

		}
	}

}


function clearall()
{
	//document.frmValidationSummaryRep.cmbsgroup1.selectedIndex = 0;
	//document.frmValidationSummaryRep.txtOffice_Id.value="";
	//document.frmValidationSummaryRep.txtOffice_name.value="";
	var des1=document.getElementById("sel_bnk");
      des1.innerHTML=''; 
      var des=document.getElementById("glo_bnk");
	      des.innerHTML='';
	      
	    
    	  
    	  document.frmValidationSummaryRep.Submit3.disabled=false;
    	  document.frmValidationSummaryRep.Submit4.disabled=false;
    	  document.frmValidationSummaryRep.validate.disabled=false;
    	  document.frmValidationSummaryRep.Button.disabled=false;
    	  document.frmValidationSummaryRep.Submit2.disabled=false;
    	  document.frmValidationSummaryRep.submit1.disabled=false;
    	  call('get');
      
	
}
function stateChanged1() {

	if (xmlhttp1.readyState == 4) {
		if (xmlhttp1.status == 200) {
			
			 var i=0;
      	   
      	       var des1=document.getElementById("sel_bnk");
      	       des1.innerHTML=''; 
      	     var response2="";
			response2 = xmlhttp1.responseXML.getElementsByTagName("response")[0];
			command = response2.getElementsByTagName("command1")[0].firstChild.nodeValue;
			flag = response2.getElementsByTagName("flag1")[0].firstChild.nodeValue;
			var bank_id = response2.getElementsByTagName("bank_id1").length;
			  var processflow="";  var proceddflow=0,cr=0;
			if (command == "get1") {

				if (flag == 'success') {
					  
					
					var value=response2.getElementsByTagName("bank_id1").length;
                
                       var option=document.createElement("OPTION");
                     
                      for(var i=0;i<value;i++)
                       {
                   
                          
                    	
                    	  var id=response2.getElementsByTagName("bank_id1")[i].firstChild.nodeValue;
                           var name=response2.getElementsByTagName("bank_name1")[i].firstChild.nodeValue;
                            processflow=response2.getElementsByTagName("process_flow_id1")[i].firstChild.nodeValue;
                           var option=document.createElement("OPTION");
                             option.text=name;
                             option.value=id;
                            
                             if( processflow=='FR')
                             {
                            	 proceddflow=proceddflow+1;
                            	
                            	// alert("process flow id is fr");
                            	 try
	                             {
                            		 
                            		 option.style.color = "green";
                            		 option.style.backgroundColor = "#fafafa";
	                                 des1.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 option.style.color = "green";
	                            	 option.style.backgroundColor = "#fafafa";
	                                 des1.add(option,null);
	                             }
                             }
                             else
                             {
                            	 
                            	 cr=cr+1;
                            	 try
                                 {
                                     des1.add(option);
                                 }
                                 catch(errorObject)
                                 {
                                     des1.add(option,null);
                                 } 
                            	 
                             }
                       }
                             if( proceddflow==value && value!=0)
                             {
                    	  //alert("Already Validated");
                    	  document.frmValidationSummaryRep.Submit3.disabled=true;
                    	  document.frmValidationSummaryRep.Submit4.disabled=true;
                    	  document.frmValidationSummaryRep.validate.disabled=true;
                             }
                             
                             else if(cr==0)
                             {
                            	 document.frmValidationSummaryRep.validate.disabled=true;
                             }
                             else 
                             {
                            	 document.frmValidationSummaryRep.Submit3.disabled=false;
                           	  document.frmValidationSummaryRep.Submit4.disabled=false;
                           	  document.frmValidationSummaryRep.validate.disabled=false; 
                             }
                      
					
					

				} else {

					
					alert("Failure in loading values");
				}

			} 

			

		}
	}

}

function stateChanged2() {

	if (xmlhttp2.readyState == 4) {
		if (xmlhttp2.status == 200) {
			
			 
      	     var response3="";
			response3 = xmlhttp2.responseXML.getElementsByTagName("response")[0];
			command = response3.getElementsByTagName("command2")[0].firstChild.nodeValue;
			flag = response3.getElementsByTagName("flag2")[0].firstChild.nodeValue;
			
			if (command == "submit") {
			
				if (flag == 'success') {
				alert("Insert Successfully");

				} else {

					
					alert("Insertion Failure");
				}

			} 

			

		}
	}
	clearall();
}


function stateChanged3() {

	if (xmlhttp3.readyState == 4) {
		if (xmlhttp3.status == 200) {
			
			// alert("under statechage3 for validate");
      	     var response4="";
			response4 = xmlhttp3.responseXML.getElementsByTagName("response")[0];
			command = response4.getElementsByTagName("command3")[0].firstChild.nodeValue;
			flag = response4.getElementsByTagName("flag3")[0].firstChild.nodeValue;
			
			if (command == "validate") {
			
				if (flag == 'success') {
				alert("Validate Successfully");

				} else {

					
					alert("Validation Failure");
				}

			} 

			

		}
	}
	clearall();
}