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
                	  if(document.bill_processing.sel_bnk[i].value.length>0)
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
       
       // alert(sele_bnk);
       // alert("a/c unit id"+acc);
      //  acc=document.bill_processing.cmbsgroup1.value;
        url2 = "../../../../Hrm_Pay_regbill_process_trn.av?command=submitt"+include_list+"&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&exclude_list="+exclude_list+"&proc_id="+pro_id;
        alert(url2);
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
     try
     {
	document.getElementById("tb").innerHTML="";
     }
     catch(err)
     {
    	 document.getElementById("tb").innerText="";
     }
     
  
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
		
		
		
		
		url = "../../../../Hrm_Pay_regbill_process_trn.av?command=getdetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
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
						}else if(flag1 == 'notexist'){
							alert("Data Not Found");
							document.getElementById("pay_group_id").selectedIndex=0;
						} else {
							alert("Failure in loading values");
						}
						//getPay_sub();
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
	//alert("a/c unit id is "+acc);
		url11 = "../../../../Hrm_Pay_regbill_process_trn.av?command=empcheck&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth;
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
		url11 = "../../../../Hrm_Pay_regbill_process_trn.av?command=getall&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pro_id"+pro_id;
	  // alert(url11);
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
		
			url11 = "../../../../Hrm_Pay_regbill_process_trn.av?command=empcheck_select&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth;
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
		} 
	else if(command=="employeedetails")
	{
		
		alert("kk");
		var syear=document.bill_processing.syear.value;
		var smonth=document.bill_processing.smonth.value;
		var acc_off_id=document.bill_processing.cmbOffice_code.value;
		var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
		var pay_group_id=document.bill_processing.pay_group_id.value;
		//var pay_sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
		var pay_process_id=document.bill_processing.pro_id.value;
		var pay_element_id=document.getElementById("pay_element_id").value;
		
		var url = "../../../../Hrm_Pay_Employee_Bulk_Groupwise?command=employeedetails&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&pay_element_id="+pay_element_id;
		alert(url);
		xmlhttpp.open("GET", url, true);
		xmlhttpp.onreadystatechange = ValidationGrid;
		xmlhttpp.send(null);
	}
}
function checkNull() {
	
	for(var i=0;i<checkbox.length;i++){
			
			//	alert("cc "+checkbox[i]);
		//alert(empid[i]);
			//	if(document.getElementsByName("sel")[i].checked==true)
			//	{
				if(checkbox.length==0)
					{
			alert("Select Employee Id ");
			return false;
		}
		
		else{
		
			if(checkbox[i]==true){
			 if(reasonforexclude[i]==''){
				alert("Please fill the Reason for Exclude  for Employee ID :"+empid[i]);
				return false;
			 }
			}
			
		
		}
		}
		return true;
	}

function ValidationGrid()
{

	
	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			

			
			response = xmlhttpp.responseXML
					.getElementsByTagName("response")[0];
	
			var res = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
			
			if (res == "success") {
			
				var len = response.getElementsByTagName("empid").length;

						var Employee_Id;
						var Employee_Name;
						var Designation;
						var processid;
						var pay_element;
						var society_name;
						var soc_total=0;
						 checkbox=null;
						 empid=null;
						 empname=null;
						 desig=null;
						 reasonforexclude=null;
						 reasonforexclude1=null;
						 pay_id=null;
						 society=null;
						 
						 checkbox=new Array();
						 empid=new Array();
						 empname=new Array();
						 desig=new Array();
						 reasonforexclude=new Array();
						 reasonforexclude1=new Array();
						 process_flow_id=new Array();
						 pay_id=new Array();
						 society=new Array();
						 
						 
						 var mm=0;
					for ( var i = 0; i < len; i++) {
						mm++;
						Employee_Id = response.getElementsByTagName("empid")[i].firstChild.nodeValue;
						Employee_Name = response.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
						pay_element=  response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
						Designation = response.getElementsByTagName("designation")[i].firstChild.nodeValue;
						reason=response.getElementsByTagName("AMT_RECOVD_DUR_MONTH")[i].firstChild.nodeValue;
						processid=response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
						soc_total=parseInt(soc_total)+parseInt(reason);
						if(pay_element=='D53')
						{
							society_name=  response.getElementsByTagName("society_name")[i].firstChild.nodeValue;
							pay_id[i]=pay_element;
							society[i]=society_name;
							
						}
						
						
						if(reason=='null' || reason==0)
						{
							reason="";
						//alert(reason);
						}
					
						checkbox[i]=false;
						empid[i]=Employee_Id;
						empname[i]=Employee_Name;
						desig[i]=Designation;
						reasonforexclude[i]=reason;
						process_flow_id[i]=processid;
						reasonforexclude1[i]="select_"+i;;
						   document.getElementById("total_soc").value=soc_total;
						
						if(mm==len){
						changepagesize();
						}
					}
				    if(process_flow_id[0]=='FR')
		            {
		            	
							alert("Record Already Validated");
							document.getElementById("CmdAdd").disabled=true;
							document.getElementById("Cmdupdate").disabled=true;
							
							
						
		            }
				    else{
					document.bill_processing.CmdAdd.disabled = false;
				    document.getElementById("Cmdupdate").disabled=false;
				    }
				    
			}
			else {
				alert("Details Not Found for the Specified Pay Element ID");
			
				document.getElementById("pay_element_id").selectedIndex=0;
				
				return;
			}
		
			
			
			
			
		}
	}
	
	
	
   
}
function callServer(command, param) {
	var surl="";
	
	

	if (command == "Add") {
		
		//alert(checkbox.checked[i].length);
		
		var i=0,j=0,k=0;
	  
		var flag = checkNull();
		
var count=0;
		for(var i=0;i<checkbox.length;i++){
			
	              if(reasonforexclude[i]=="")
	            	  reasonforexclude[i]=0;
			
				count++;
			surl=surl+'&empids='+empid[i];
			surl=surl+'&reasonforexclude='+reasonforexclude[i];
			
			
			
		}
 

		
			var syear=document.bill_processing.syear.value;
			var smonth=document.bill_processing.smonth.value;
			var acc_off_id=document.bill_processing.cmbOffice_code.value;
			var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
			var pay_group_id=document.bill_processing.pay_group_id.value;
			//var pay_sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
			var pay_process_id=document.bill_processing.pro_id.value;
		    var pay_element_id=document.getElementById("pay_element_id").value;
		
		    
		    document.getElementById('pop1').style.display='block';
		    
			url = "../../../../Hrm_Pay_Employee_Bulk_Groupwise?command=Add" +surl+"&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&pay_element_id="+pay_element_id;
			//alert(url);
			var req = getxmlhttpObject();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				LoadResponse(req);
			};
			req.send(null);
		
	 
		
		
	}
	else if(command=="Update")
	{

		
		//alert(checkbox.checked[i].length);
		
		var i=0,j=0,k=0;
	  
		var flag = checkNull();
		
var count=0;
		for(var i=0;i<checkbox.length;i++){
			
            if(reasonforexclude[i]=="")
          	  reasonforexclude[i]=0;
			
				count++;
			surl=surl+'&empids='+empid[i];
			surl=surl+'&reasonforexclude='+reasonforexclude[i];
			
			
			
		}


		
			var syear=document.bill_processing.syear.value;
			var smonth=document.bill_processing.smonth.value;
			var acc_off_id=document.bill_processing.cmbOffice_code.value;
			var unit_code=document.bill_processing.cmbAcc_UnitCode.value;
			var pay_group_id=document.bill_processing.pay_group_id.value;
			//var pay_sub_group_id=document.bill_processing.pay_bill_subgroup_id.value;
			var pay_process_id=document.bill_processing.pro_id.value;
		    var pay_element_id=document.getElementById("pay_element_id").value;
		    
		    
		    document.getElementById('pop1').style.display='block';
		
			url = "../../../../Hrm_Pay_Employee_Bulk_Groupwise?command=Update" +surl+"&pay_group_id="+pay_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+"&pay_element_id="+pay_element_id;
			//alert(url);
			var req = getxmlhttpObject();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				LoadResponse(req);
			};
			req.send(null);
		
	 
		
		
	
	}
	
	
	
}
function clearpayelement()
{
	
	
	document.getElementById("pay_element_id").selectedIndex=0;
	  try
	     {
		document.getElementById("tb").innerHTML="";
	     }
	     catch(err)
	     {
	    	 document.getElementById("tb").innerText="";
	     }
}


function LoadResponse(req)
{

	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}

}
function updateResponse(response)
{
	document.getElementById('pop1').style.display='none';
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Validated Successfully");
			location.reload( true );
			clearupdate();
			return;
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
	        location.reload( true );
	        clearupdate();
			return;
		}
		else if (res == "Notadded") {
			alert("Data not Validated");
			clearupdate();
			return;
		}
	
	
}
}
function changepagesize()
{
           __pagination=document.getElementById("cmbpagination").value;
            var v=document.getElementsByName("sel");
           // alert(v);
        if(v && checkbox)
        {
                            totalblock=0;
                            //alert(parseInt(items1.length/__pagination));
                            if(checkbox.length>0)
                            {
                                    totalblock=parseInt(checkbox.length/__pagination);
                                    if(checkbox.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                                    var cmbpage=document.getElementById("cmbpage");
                                   try{ cmbpage.innerHTML="";
                                   }catch(e){
                                    cmbpage.innerText="";
                                   }
                                    for(i=1;i<=totalblock;i++)
                                    {
                                            var option=document.createElement("OPTION");
                                            option.text=i;
                                            option.value=i;
                                            try
                                            {
                                                cmbpage.add(option);
                                            }catch(errorObject)
                                            {
                                            cmbpage.add(option,null);
                                            }
                                    } 
                            }
                             loadpage(1);
        }
}
function sellectall()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
            if(document.bill_processing.chkall.checked==true)
            {
                for(i=0;i<checkbox.length;i++)
                {
                	checkbox[i]=true;
                }
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=true;
                }
            }
            else
            {
            
                for(i=0;i<checkbox.length;i++)
                {
                	checkbox[i]=false;
                }f
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=false;
                }
            }
        }
}

function welcome()
{
	var num=document.getElementById("cmbpage").value;
	loadpage(num);
}



function inverseselect()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
                for(i=0;i<checkbox.length;i++)
                {
                        if(checkbox[i]==true)
                        {
                        	checkbox[i]=false;
                        }
                        else
                        {
                        	checkbox[i]=true;
                        }
                }
                for(i=0;i<v.length;i++)
                {
                        if(v[i].checked==true)
                        {
                            v[i].checked=false;
                        }
                        else
                        {
                            v[i].checked=true;
                        }
                        
                }
           
        }

}
function loadpage(page)
{
	//alert(page);

	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
       try{var fd=("effect_from"+j).toString();//alert(fd);
   		var onj=document.getElementById(fd);
   	effect_from[j]=onj.value;
   	//alert(onj.value);
       }catch(e){
    	   
       }
    }
            var c=0;
            var p=__pagination*(page-1);
            document.getElementById('oldno').value=p;
            var tbody=document.getElementById("tb");
            try{tbody.innerHTML="";}
            catch(e) {tbody.innerText="";}
            document.getElementById("cmbpage").selectedIndex=page-1;
            var societycheck="";
            
            for(i=p;i<checkbox.length && c<__pagination;i++)
            {
                        c++;
                        var tbody=document.getElementById("tb");
                        var mycurrent_row=document.createElement("TR");
                        var mycurrent_row1=document.createElement("TR");
                        
                        
                        if(pay_id[i]=="D53")
                        {
                        
                        if(i==0)
                        {
                        	 
                             cell2=document.createElement("TD");
                             cell2.setAttribute('align','left');
                             cell2.setAttribute('colspan', 5);
                             cell2.setAttribute("id", "soci");
                             //alert(items[j]);
                           
                           
                            var currentText=document.createTextNode(society[i]);
                            societycheck=society[i];
                             cell2.appendChild(currentText);
                             mycurrent_row1.appendChild(cell2);
                             tbody.appendChild(mycurrent_row1);
                             document.getElementById("soci").style.color='#8B008B';
                             document.getElementById("soci").style.fontSize="25px";
                        }
                        else
                        {
                        	if(societycheck!==society[i])
                        	{
                        		cell2=document.createElement("TD");
                                cell2.setAttribute('align','left');
                                cell2.setAttribute('colspan', 4);
                                cell2.setAttribute("id", "soci_"+i);
                               
                              
                              
                               var currentText=document.createTextNode(society[i]);
                               societycheck=society[i];
                                cell2.appendChild(currentText);
                                mycurrent_row1.appendChild(cell2);
                                tbody.appendChild(mycurrent_row1);
                                document.getElementById("soci_"+i).style.color='#8B008B';
                                document.getElementById("soci_"+i).style.fontSize="25px";
                        	}
                        	
                        }
                        
                        }
                        cell2=document.createElement("TD");
                        cell2.setAttribute('align','left');
                        //alert(items[j]); 
                        if(empid[i]!="null")
                        {
                            var currentText=document.createTextNode(parseInt(i)+1);
                        }
                        else
                        {
                            var currentText=document.createTextNode('');
                        }
                        cell2.appendChild(currentText);
                        mycurrent_row.appendChild(cell2);
                        
                        
                        

                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(empid[i]!="null")
                            {
                                var currentText=document.createTextNode(empid[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            
                            
                            
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(empname[i]!="null")
                            {
                                var currentText=document.createTextNode(empname[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(desig[i]!="null")
                            {
                                var currentText=document.createTextNode(desig[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            
                            descell=document.createElement("TD");
                            descell.setAttribute('align','left');
                           var text=document.createElement("input");
                           text.setAttribute("type", "text");
                           text.setAttribute("name", reasonforexclude1[i]);
                           text.setAttribute("id", reasonforexclude1[i]);
                           sele=text.getAttribute("id");
                           text.setAttribute("onblur", "newfun('"+i+"')");
                           
                           descell.appendChild(text);
                           mycurrent_row.appendChild(descell);
                            
                         
                            
                        tbody.appendChild(mycurrent_row);
                        document.getElementById(sele).value=reasonforexclude[i];
                        if(process_flow_id[i]=="FR")
                        	 document.getElementById(sele).setAttribute("readonly", "true"); 
                   
            
            }
           var cell=document.getElementById("divcmbpage");
                cell.style.display="block";
           var cell=document.getElementById("divpage");
                cell.style.display="block";
                cell.innerText= ' / ' +totalblock;
            if(page<totalblock)
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadpage("+(parseInt(page)+1)+")";
                anc.href=url;
                //anc.setAttribute('style','text-decoratin:none');
                var txtedit=document.createTextNode("<<Next>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            }
             if(page>1)
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
                //cell.innerText='';
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadpage("+(page-1)+")";
                anc.href=url;
                var txtedit=document.createTextNode("<<Previous>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            }

}
function newfun(i){
	
	  var total_sum=0;
	 reasonforexclude[i]=document.getElementById(reasonforexclude1[i]).value;
	 
	 for(var j=0;j<checkbox.length;j++){
			
		
         if(reasonforexclude[j]=="")
       	  reasonforexclude12=0;
         else
        	 reasonforexclude12=reasonforexclude[j];
          

	     total_sum=parseInt(total_sum)+parseInt(reasonforexclude12);
	
	 }
	  document.getElementById("total_soc").value=total_sum;
	 
	 
	 
	// document.getElementById(reasonforexclude[i]).value=reasonforexclude[i];
}
function stateChanged() {
	  var bank=document.getElementById("sel_bnk");
	  bank.innerHTML='';
	//  alert(bank);
	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			 var i=0;
    	    var responsee="";
    	  responsee = xmlhttpp.responseXML.getElementsByTagName("response")[0];
			command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
			var bank_id = responsee.getElementsByTagName("emp").length;
			if (command1 == "empcheck_select") {
				if (flag1 == 'success') {
					var value=responsee.getElementsByTagName("emp").length;
                  //alert("value"+value);
                     var option=document.createElement("OPTION");
                    for(var i=0;i<=value;i++)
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
				}
			} 
		}
	}

}
function setTrue(t,index)
{
	
    if(t.checked==true)
    {
    	checkbox[index]=true;
    //	document.getElementById("'effect_from' +i").disabled=false;
    }
 
    else
    {
    	checkbox[index]=false;
    //	document.getElementById("'effect_from' +i").disabled=true;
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
					alert("Pay bill Employee List Not Found");
					  call('empcheck_select');
				} else {
					alert("Failure in loading values");
					 call('empcheck_select');
				}

			} 
			

			

		}
	}

}
function clearAll() {
	
	document.bill_processing.pay_group_id.selectedIndex = 0;
	document.bill_processing.pro_id.selectedIndex = 0;
	//document.bill_processing.pay_bill_subgroup_id.selectedIndex = 0;
	document.bill_processing.pay_element_id.selectedIndex=0;
	 var cmbpage = document.getElementById("cmbpage");

		try {
			cmbpage.innerHTML = "";
		} catch (e) {
			cmbpage.innerText = "";
		}
		 var tbody=document.getElementById("tb");
		 try{tbody.innerHTML="";}
		 catch(e) {tbody.innerText="";}
		 checkbox=null;
		 empid=null;
		 empname=null;
		 desig=null;
		 reasonforexclude=null;
		
		 checkbox=new Array();
		 empid=new Array();
		 empname=new Array();
		 desig=new Array();
		 reasonforexclude=new Array();
		
	

	
		 document.bill_processing.CmdAdd.disabled = true;
		 document.bill_processing.Cmdupdate.disabled=true;
	
}
function clearupdate()
{
	document.bill_processing.pay_element_id.selectedIndex=0;
	 var cmbpage = document.getElementById("cmbpage");

		try {
			cmbpage.innerHTML = "";
		} catch (e) {
			cmbpage.innerText = "";
		}
		 var tbody=document.getElementById("tb");
		 try{tbody.innerHTML="";}
		 catch(e) {tbody.innerText="";}
		 checkbox=null;
		 empid=null;
		 empname=null;
		 desig=null;
		 reasonforexclude=null;
		
		 checkbox=new Array();
		 empid=new Array();
		 empname=new Array();
		 desig=new Array();
		 reasonforexclude=new Array();
		
	

	
		 document.bill_processing.CmdAdd.disabled = true;
		 document.bill_processing.Cmdupdate.disabled=true;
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



function clearcombo()
{
	document.bill_processing.pay_group_id.selectedIndex = 0;
	document.bill_processing.pro_id.selectedIndex = 0;
	//document.bill_processing.pay_bill_subgroup_id.selectedIndex = 0;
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

					
					alert("Failure in Adding values");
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
