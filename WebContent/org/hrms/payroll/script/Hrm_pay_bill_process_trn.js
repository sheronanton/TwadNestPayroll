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

function ChangeFromDate()
{
	
	clearpartial();
	//alert("clear");
	
	var s_year=document.acting_arrangement.syear.value;
	var s_month=document.acting_arrangement.smonth.value;
	if(s_month<=9)
		document.acting_arrangement.from_date.value="01/0"+s_month+"/"+s_year;
	else
	document.acting_arrangement.from_date.value="01/"+s_month+"/"+s_year;
	
	
	//alert( 32 - new Date(s_year, s_month-1, 32).getDate());
	
	
	  var nodays=32 - new Date(s_year, s_month-1, 32).getDate();
     document.bill_processing.no_of_days.value=nodays;
     if(s_month<=9)
	  document.bill_processing.to_date.value=nodays+"/0"+s_month+"/"+s_year;
     else
    	 document.bill_processing.to_date.value=nodays+"/"+s_month+"/"+s_year;
	
     return true;
}


function loadMonth()
{
	
	var sales_year=document.bill_processing.syear.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.bill_processing.syear.value;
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
    for(i=month-1;i>month-4;i--)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
}
function getPay_sub(){
	
	var pay_group_id=document.salary_details.pay_group_id.value;
	var txtOffId=document.salary_details.txtOffId.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup=" + pay_group_id+"&txtOffId="+txtOffId;
	     var req=getTransport();
	     req.open("GET",url,true);   
	     req.onreadystatechange=function()
	     {
	   	  if(req.readyState==4)
	   	     { 
	   	         if(req.status==200)
	   	         {
	        var response=req.responseXML.getElementsByTagName("response")[0];
	        var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	     	if(res=="sucess")
	     	{
	     		    var len = response.getElementsByTagName("Pay_Bill_Subgroups").length;
	     			for ( var i =0; i <len; i++) {
	     				var INSTN_ID = response.getElementsByTagName("Pay_Bill_Subgroup_Id")[i].firstChild.nodeValue;
	     				var INSTN_NAME = response.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[i].firstChild.nodeValue;
			    		 var opt = document.createElement("option");
		    			 opt.setAttribute('value',INSTN_ID);
		    			 opt.innerHTML =INSTN_NAME;
		    			 document.forms["salary_details"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
}
function frmrolevalidate()
{
   
    
 //alert("validate----");
 var sele_bnk="";
 bnk=document.bill_processing.bank.value;
 //alert("bank id is   ____"+bnk);
 var doj=document.bill_processing.doj.value;

 
  
  if(document.bill_processing.sel_bnk.length)
  {
            for(i=0;i<document.bill_processing.sel_bnk.length;i++)
              {
                      
                      	sele_bnk= sele_bnk+document.bill_processing.sel_bnk[i].value +",";
                         
                      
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
        	
        	alert("Empty Selected bank List");
        	document.bill_processing.sel_bnk.focus();
        	return false;
        }
        else
        {
       
        //alert(sele_bnk);
       // alert("a/c unit id"+acc);
        //alert(sele_bnk);
        	acc=document.bill_processing.cmbsgroup1.value;
        	 url3 = "../../../../Local_bnk_bran_mst_detail?command=validate&acc="+acc+"&sele_bnk="+sele_bnk+"&bnk="+bnk+"&doj="+doj;
 
        xmlhttp3.open("GET", url3, true);
        xmlhttp3.onreadystatechange = stateChanged3;
        xmlhttp3.send(null);
        }
      
}



function frmrolesubmit()
{
   
    
 
       var sele_bnk="";
       bnk=document.bill_processing.bank.value;
      // alert("bank id is   ____"+bnk);
       var doj=document.bill_processing.doj.value;
      
       
        
        if(document.bill_processing.sel_bnk.length)
        {
                  for(i=0;i<document.bill_processing.sel_bnk.length;i++)
                    {
                            
                            	sele_bnk= sele_bnk+document.bill_processing.sel_bnk[i].value +",";
                               
                            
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
        	sele_bnk=0;
        }
       
       // alert(sele_bnk);
       // alert("a/c unit id"+acc);
        acc=document.bill_processing.cmbsgroup1.value;
        url2 = "../../../../Local_bnk_bran_mst_detail?command=submitt&acc="+acc+"&sele_bnk="+sele_bnk+"&bnk="+bnk+"&doj="+doj;
 
        xmlhttp2.open("GET", url2, true);
		xmlhttp2.onreadystatechange = stateChanged2;
		xmlhttp2.send(null);
      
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
	if(document.bill_processing.sel_bnk[val].style.color == "green")
	{
		//alert("is green");
		 document.bill_processing.Submit3.disabled=true;
		  document.bill_processing.Submit4.disabled=true;
		
		
	}
	else
	{
		document.bill_processing.Submit3.disabled=false;
		  document.bill_processing.Submit4.disabled=true;
	}
	
}

function testFunction1(val)
{
    
	//alert(val);
	if(document.bill_processing.glo_bnk[val].style.color != "green")
	{
		//alert("is green");
		 document.bill_processing.Button.disabled=false;
		  document.bill_processing.Submit2.disabled=false;
		
		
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
    	document.bill_processing.Submit3.disabled=false;
  	  //document.bill_processing.Submit4.disabled=false;
  	  //document.bill_processing.validate.disabled=true;
    }
    /*
     * 
     *  document.bill_processing.Submit3.disabled=true;
                    	  document.bill_processing.Submit4.disabled=true;
                    	  document.bill_processing.validate.disabled=true;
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
	    	document.bill_processing.Submit3.disabled=false;
	  	  //document.bill_processing.Submit4.disabled=false;
	  	  //document.bill_processing.validate.disabled=true;
	    }
}

var acc=0;
function getDesignation1()
{
	bnk=document.bill_processing.bank.value;
	dist=document.bill_processing.dist.value;
	//alert("bank id"+bnk+"dist code"+dist);
	call('get');
	 document.bill_processing.Submit3.disabled=false;
	  document.bill_processing.Submit4.disabled=false;
	  document.bill_processing.validate.disabled=false;
	  document.bill_processing.Button.disabled=false;
	  document.bill_processing.Submit2.disabled=false;
	  document.bill_processing.submit.disabled=false;
}

function call(command) {

	xmlhttp = getxmlhttpObject();
	xmlhttp1 = getxmlhttpObject();
	xmlhttpp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttp1 == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	if (xmlhttpp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	
	var url = "",url1="",url11="";
	
	if (command == "get") {

	
		
		url = "../../../../Local_bnk_bran_mst_detail?command=get&acc="+acc+"&bnk="+bnk+"&dist="+dist;
		
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);
		
		url1 = "../../../../Local_bnk_bran_mst_detail?command=get1&acc="+acc+"&bnk="+bnk+"&dist="+dist;
		
				xmlhttp1.open("GET", url1, true);
				xmlhttp1.onreadystatechange = stateChanged1;
				xmlhttp1.send(null);
		
		
		
		
	} 
	else if (command == "loadbank") {

	//alert("under loadbank command");
	acc=document.bill_processing.cmbsgroup1.value;
	//alert("a/c unit id is "+acc);
		url11 = "../../../../Local_bnk_bran_mst_detail?command=loadbank&acc="+acc;
		//alert("url is ::"+url11);
		xmlhttpp.open("GET", url11, true);
		xmlhttpp.onreadystatechange = stateChanged5;
		xmlhttpp.send(null);
		
		
		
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
			

			

		}
	}

}


function stateChanged5() {
	//alert("stateChanged5");

	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			
			 var i=0;
      	 
      	    var bank=document.getElementById("bank");
      	  bank.innerHTML='';
      	    var responsee="";
      	  responsee = xmlhttpp.responseXML.getElementsByTagName("response")[0];
			command1 = responsee.getElementsByTagName("commandlo")[0].firstChild.nodeValue;
			flag1 = responsee.getElementsByTagName("flag1")[0].firstChild.nodeValue;
			var bank_id = responsee.getElementsByTagName("bank_idlo").length;
		
			if (command1 == "loadbank") {
			
				if (flag1 == 'success') {
					  
					//alert("success under");
					var value=responsee.getElementsByTagName("bank_idlo").length;
                    
                       var option=document.createElement("OPTION");
                      for(var i=0;i<value;i++)
                       {
                    	  //alert("looping");
                           var id=responsee.getElementsByTagName("bank_idlo")[i].firstChild.nodeValue;
                           var name=responsee.getElementsByTagName("bank_namelo")[i].firstChild.nodeValue;
                           var option=document.createElement("OPTION");
                             option.text=name;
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
					
					

				} else {

					
					alert("Failure in loading values");
				}

			} 
			

			

		}
	}

}

function clearall()
{
	//document.bill_processing.cmbsgroup1.selectedIndex = 0;
	document.bill_processing.bank.selectedIndex = 0;
	document.bill_processing.dist.selectedIndex = 0;
	document.bill_processing.doj.value="";
	document.getElementById("ifsc").value="";
	document.getElementById("micr").value="";
	var des1=document.getElementById("sel_bnk");
      des1.innerHTML=''; 
      var des=document.getElementById("glo_bnk");
	      des.innerHTML='';
	      
	      document.bill_processing.Submit3.disabled=false;
    	  document.bill_processing.Submit4.disabled=false;
    	  document.bill_processing.validate.disabled=false;
    	  document.bill_processing.Button.disabled=false;
    	  document.bill_processing.Submit2.disabled=false;
    	  document.bill_processing.submit.disabled=false;
      
	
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
					  
					//alert("under success");
					var value=response2.getElementsByTagName("bank_id1").length;
                
                       var option=document.createElement("OPTION");
                      for(var i=0;i<value;i++)
                       {
                   
                    	 // alert("under loop");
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
                    	  document.bill_processing.Submit3.disabled=true;
                    	  document.bill_processing.Submit4.disabled=true;
                    	  document.bill_processing.validate.disabled=true;
                             }
                             
                             else if(cr==0)
                             {
                            	 document.bill_processing.validate.disabled=true;
                             }
                             else 
                             {
                            	 document.bill_processing.Submit3.disabled=false;
                           	  document.bill_processing.Submit4.disabled=false;
                           	  document.bill_processing.validate.disabled=false; 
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
				clearall();
				} else {

					
					alert("Insertion Failure");
					clearall();
				}

			} 

			

		}
	}
	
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
				clearall();

				} else {

					
					alert("Validation Failure");
					clearall();
				}

			} 

			

		}
	}

}
