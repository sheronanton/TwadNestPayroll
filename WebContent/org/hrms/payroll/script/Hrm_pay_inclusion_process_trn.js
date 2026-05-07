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
   //  alert("get");
	call('get');
    // return true;
}


function loadMonth()
{
	document.getElementById("smonth").length=1;
	var sales_year=document.bill_processing.syear.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check Processing Year ");
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.bill_processing.syear.value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year>year)
    {
    	alert("Processing Year Should be Less than or equal to Current Year");
    	document.bill_processing.syear.value='';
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
    		document.bill_processing.syear.value='';
    		 var child=sales_month.childNodes;
    		   for(var c=child.length-1;c>1;c--)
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
    }
}
function getPay_sub(){
	//call('get'); 
	//alert("getPay_sub");
	var pay_group_id=document.bill_processing.pay_group_id.value;
	var txtOffId=document.bill_processing.txtOffId.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup="+pay_group_id+"&txtOffId="+txtOffId;
	
	     var req=getxmlhttpObject();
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
		    			 document.forms["bill_processing"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
	    
}
function frmrolevalidate()
{
 var sele_bnk="";
 bnk=document.bill_processing.bank.value;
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
   
    
 
       var exclude_list="";
       var include_list='';
       var pay_group_id=document.bill_processing.pay_group_id.value;
		var sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var pro_id=document.bill_processing.pro_id.value;
      
       
        
        if(document.bill_processing.sel_bnk.length)
        {
                  for(i=0;i<document.bill_processing.sel_bnk.length;i++)
                    {
                	  include_list= include_list+"&include_list="+document.bill_processing.sel_bnk[i].value;
  
                    }
                    
        }
        if(document.bill_processing.glo_bnk.length)
        {
                  for(i=0;i<document.bill_processing.glo_bnk.length;i++)
                    {
                	  exclude_list= exclude_list+document.bill_processing.glo_bnk[i].value +",";      
                    }
                    
        }
        xmlhttp2 = getxmlhttpObject();
        if (xmlhttp2 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}
    	
        var url2=null;
        if(exclude_list=="")
        {
        	exclude_list=0;
        }
        if(include_list=="")
        {
        	include_list="&include_list=";
        }
     //  alert("include_list "+include_list); alert("exclude_list "+exclude_list);
       
       // alert(sele_bnk);
       // alert("a/c unit id"+acc);
       // acc=document.bill_processing.cmbsgroup1.value;
        url2 = "../../../../Hrm_pay_inclusion_process_trn?command=submitt"+include_list+"&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&exclude_list="+exclude_list+"&proc_id="+pro_id;
 //alert(url2);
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
  	  
    }
 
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
	  	
	    }
}

var acc=0;
function getDesignation1()
{
	bnk=document.bill_processing.bank.value;
	dist=document.bill_processing.dist.value;
	
	call('get');
	 document.bill_processing.Submit3.disabled=false;
	  document.bill_processing.Submit4.disabled=false;
	  document.bill_processing.validate.disabled=false;
	  document.bill_processing.Button.disabled=false;
	  document.bill_processing.Submit2.disabled=false;
	  document.bill_processing.submit.disabled=false;
}

function call(command) {
//alert(command);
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
	var syear=document.bill_processing.syear.value;
	var smonth=document.bill_processing.smonth.value;
	var acc_off_id=document.bill_processing.txtOffId.value;
	var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	var pay_group_id=document.bill_processing.pay_group_id.value;
	if (command == "get") {

	
		
		url = "../../../../Hrm_pay_inclusion_process_trn?command=getdetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
		
		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange=function()
		{

			
			 var bank=document.getElementById("pro_id");
			 
			  var child=bank.childNodes;
			   for(var c=child.length-1;c>1;c--)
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
							
		                 getPay_sub();

						}else if(flag1 == 'notexist'){
							alert("Data Not Found");
							getPay_sub();
						}else {
							alert("Failure in loading values");
							getPay_sub();
						}

					} 
					

					

				}
			}

			 

		};
		
		xmlhttp.send(null);
		
		 
		
		
	} 
	else if (command == "empcheck") {

		var pay_group_id=document.bill_processing.pay_group_id.value;
		var sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var pro_id=document.bill_processing.pro_id.value;
	//alert("a/c unit id is "+acc);
		url11 = "../../../../Hrm_pay_inclusion_process_trn?command=empcheck&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pro_id="+pro_id;
	//alert(url11);
		xmlhttpp.open("GET", url11, true);
		xmlhttpp.onreadystatechange = stateChanged5;
		xmlhttpp.send(null);
		
		
		
	} 
	else if (command == "getall") {

		var pro_id=document.bill_processing.pro_id.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
	
	//alert("a/c unit id is "+acc);
		url11 = "../../../../Hrm_pay_inclusion_process_trn?command=getall&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pro_id="+pro_id;
	//   alert(url11);
		xmlhttpp.open("GET", url11, true);
		xmlhttpp.onreadystatechange = stateChanged2;
		xmlhttpp.send(null);
		
		
		
	} 
	else if (command == "empcheck_select") {

		var pay_group_id=document.bill_processing.pay_group_id.value;
		var sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var acc_off_id=document.bill_processing.txtOffId.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var pro_id=document.bill_processing.pro_id.value;
		//alert("a/c unit id is "+acc);
			url11 = "../../../../Hrm_pay_inclusion_process_trn?command=empcheck_select&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pro_id="+pro_id;
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
		} 

}






function stateChanged() {
	
	  var bank=document.getElementById("sel_bnk");
	  bank.innerHTML='';
	//  alert(bank);
	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			
			 var i=0;
			 var proceddflow=0;
			 var cr=0;
    	    var responsee="";
    	  responsee = xmlhttpp.responseXML.getElementsByTagName("response")[0];
			command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
			var bank_id = responsee.getElementsByTagName("emp").length;
		
			if (command1 == "empcheck_select") {
			
				if (flag1 == 'success') {
					  
				
					var value=responsee.getElementsByTagName("emp").length;
                //  alert("value"+value);
                     var option=document.createElement("OPTION");
                    for(var i=0;i<=value;i++)
                     {
                        var id=responsee.getElementsByTagName("emp_id")[i].firstChild.nodeValue;
                        var name=responsee.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
                        processflow=responsee.getElementsByTagName("processflow")[i].firstChild.nodeValue;
                        var option=document.createElement("OPTION");
                          option.text=name;
                          option.value=id;
                          if( processflow=='FR'){
                            	 proceddflow=proceddflow+1;          	
                            	 try{           		 
                            		 option.style.color = "green";
                            		 option.style.backgroundColor = "#fafafa";
                            		bank.add(option);
                                 }catch(errorObject){
                                	 option.style.color = "green";
                                	 option.style.backgroundColor = "#fafafa";
                                	bank.add(option,null);
                                 }
                             }else{           	 
                            	 cr=cr+1;
                          try
                          {
                         	 bank.add(option);
                          }
                          catch(errorObject)
                          {
                         	 bank.add(option,null);
                          }
                    }
				}
					
					

				} 
			} 
			

			

		}
	}

}


function stateChanged5() {
	
	  var bank=document.getElementById("glo_bnk");
  	  bank.innerHTML='';
  	
	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			
			 var i=0;
      	 
      	  
      	    var responsee="";
      	  responsee = xmlhttpp.responseXML.getElementsByTagName("response")[0];
			command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
			var bank_id = responsee.getElementsByTagName("emp").length;
			//alert("len"+bank_id);
			if (command1 == "empcheck") {
			
				if (flag1 == 'success') {
					  
				
					var value=responsee.getElementsByTagName("emp").length;
                   
                       var option=document.createElement("OPTION");
                      for(var i=0;i<value;i++)
                       {
                    	  
                           var id=responsee.getElementsByTagName("emp_id")[i].firstChild.nodeValue;
                           var name=responsee.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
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
					
                     call('empcheck_select');

				}else if(flag1 == 'notexist'){
					//alert("Detached Employee List Not Found");
					 call('empcheck_select');
				} else {

					
					alert("Failure in loading values");
					 call('empcheck_select');
				}

			} 
			

			

		}
	}

}

function clearall()
{
	document.bill_processing.pay_group_id.selectedIndex = 0;
	document.bill_processing.pro_id.selectedIndex = 0;
	document.bill_processing.pay_bill_subgroup_id.selectedIndex = 0;

	var des1=document.getElementById("sel_bnk");
      des1.innerHTML=''; 
      var des=document.getElementById("glo_bnk");
	      des.innerHTML='';
	  //	document.bill_processing.doj.value="";
		document.getElementById("ifsc").value="";
		document.getElementById("micr").value="";
	      document.bill_processing.Submit3.disabled=false;
    	  document.bill_processing.Submit4.disabled=false;
    	  document.bill_processing.validate.disabled=false;
    	  document.bill_processing.Button.disabled=false;
    	  document.bill_processing.Submit2.disabled=false;
    	  document.bill_processing.submit.disabled=false;
      
	
}
function stateChanged_final() {
	
	if (xmlhttp.readyState == 4) {
		if (xmlhttp.status == 200) {
			
			 var i=0;
      	   
      	       var des1=document.getElementById("sel_bnk");
      	       des1.innerHTML=''; 
      	     var response2="";
			response2 = xmlhttp1.responseXML.getElementsByTagName("response")[0];
			command = response2.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response2.getElementsByTagName("status")[0].firstChild.nodeValue;
		
			 var processflow="";  var proceddflow=0,cr=0;
			if (command == "submitt") {

				if (flag == 'success') {
					alert("Added Successfully");
				} else {

					
					alert("Failure in Submitting values");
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
			command = response3.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag = response3.getElementsByTagName("status")[0].firstChild.nodeValue;
			
			if (command == "submitt") {
			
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


function clearone(){
	document.getElementById("pay_group_id").selectedIndex=0;
	document.getElementById("pro_id").selectedIndex=0;
	document.getElementById("pay_bill_subgroup_id").selectedIndex=0;
	var bank=document.getElementById("pro_id");
	 
	  var child=bank.childNodes;
	   for(var c=child.length-1;c>1;c--)
	   {
		   bank.removeChild(child[c]);
	   }
}
