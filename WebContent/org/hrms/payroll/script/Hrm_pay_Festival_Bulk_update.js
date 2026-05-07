
var __pagination=10,_Service_Period_Beg_Year=1966;
  var items1;
    var items2;
    var items3;
    var items4;
    var items5;
    var items6;
    
    var items7;
    var items8;
    var items9;
    var items10;
    var items11;
    var items12;
    var totalblock=0;
    
    var checkbox=new Array();
    var empid=new Array();
    var empname=new Array();
    var desig=new Array();
    var noEL=new Array();
    var remark=new Array();
    var effect_from=new Array();
    var UPTO_240=new Array();
    var OVER_240=new Array();
    var NET_UPTO_240=new Array();
    var NET_OVER_240=new Array();
    var REASON=new Array();
    var flag, command, response = "";
    var winemp = null;
    var winemp1 = null;
    var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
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



function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check Processing Year ");
	
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year>year)
    {
    	alert("Processing Year Should be Less than or equal to Current Year");
    	document.getElementById("syear").value='';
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
    		document.getElementById("syear").value='';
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

function call(command) {
     try
     {
	document.getElementById("tb").innerHTML="";
     }
     catch(err)
     {
    	 document.getElementById("tb").innerText="";
     }
     
  
	xmlhttp = getTransport();
	xmlhttp1 = getTransport();
	xmlhttpp = getTransport();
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
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var acc_off_id=document.getElementById("offid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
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
						getPay_sub();
					} 
				}
			}
		};
		xmlhttp.send(null);
	} 
	
}
function loadTable(emp,empnames,desg)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
       try{var fd=("effect_from"+j).toString();
   		var onj=document.getElementById(fd);
   	effect_from[j]=onj.value;
       }catch(e){
    	   
       }
    }
                          i=0;
                          var tbody=document.getElementById("tb");
                          try{tbody.innerHTML="";}
                          catch(e) {tbody.innerText="";}
                          s=0;
                          items1=new Array();
                           items2=new Array();
                           items3=new Array();
                          items4=new Array();
                          items5=new Array();
                          items7=new Array();
                          items8=new Array();
                          items9=new Array();
                         items10=new Array();
                         items11=new Array();
                            for(i=0;i<emp.length;i++)
                            {
                                    var items=new Array();
                                    items1[i]=emp[i];
                                    items2[i]=empnames[i];
                                    items3[i]=desg[i];
                                    items5[i]=false;
                                    // For adding values to existing array
                                    checkbox.splice(checkbox.length,0,false);
                                    empid.splice(checkbox.length,0,emp[i]);
                                    empname.splice(checkbox.length,0,empnames[i]);
                                    desig.splice(checkbox.length,0,desg[i]);
                                    noEL.splice(checkbox.length,0,'15');
                                    remark.splice(checkbox.length,0,'');
                                   
                                    effect_from.splice(checkbox.length,0,'');
                                    UPTO_240.splice(checkbox.length,0,'');
                                    OVER_240.splice(checkbox.length,0,'');
                                    NET_UPTO_240.splice(checkbox.length,0,'');
                                    NET_OVER_240.splice(checkbox.length,0,'');
                                    REASON.splice(checkbox.length,0,'');
                            }                            
                            totalblock=0;
                            document.getElementById('newno').value=0;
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
                                    loadPage(1);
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

function seteffect_from(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("effect_from"+index).value='';
		}
		else
		effect_from[index]=t.value;
		//alert(index+" val"+effect_from[index]);
	}
	
}


function DeleteEmp(){
	var i=0,kk=0,mm=0;
	for(var jjk=0;jjk<checkbox.length;jjk++){
		if(checkbox[jjk]==true)
			kk++;
	}
	if(kk>0){
		for(var j=0;j<kk;j++){
	for(var n=0;n<checkbox.length;n++){
		if(checkbox[n]==true)
		{
		checkbox.splice(n, 1);
		empid.splice(n,1);
		empname.splice(n,1);
        desig.splice(n,1);
       
        effect_from.splice(n,1);
        i=0;
		}
	}
    i=0;
    mm++;
   // alert("MM "+mm+" KK "+kk);
    if(mm==kk){
    var tbody=document.getElementById("tb");
    //alert(tbody.innerHTML);
    try{tbody.innerHTML="";}
    catch(e) {tbody.innerText="";}
  //  alert(tbody.innerHTML);
    s=0;
    items1=new Array();
    items2=new Array();
    items3=new Array();
    items4=new Array();
    items5=new Array();
      for(i=0;i<empid.length;i++)
      {
              var items=new Array();
              items1[i]=empid[i];
              items2[i]=empname[i];
              items3[i]=desig[i];
              items[4]=effect_from[i];
              items5[i]=false;
      }                            
	totalblock=0;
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
            loadPage(1);
    }
	}
    }
}
	else{
	alert("Select Employee_Id  from the List)");	
	}
}
function btncancel()
{
 //document.OfficeSpecificReport.cmbControllingLevel.selectedIndex=0;
 var tbody=document.getElementById("tb");
 try{tbody.innerHTML="";}
 catch(e) {tbody.innerText="";}
}

function changepage()
{
//alert('hai');
var page=document.OfficeSpecificReport.cmbpage.value;
loadPage(parseInt(page));
}

function changepagesize()
{
           __pagination=document.OfficeSpecificReport.cmbpagination.value;
            var v=document.getElementsByName("sel");
            //alert(v);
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
                             loadPage(1);
        }
}
function sellectall()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
            if(document.OfficeSpecificReport.chkall.checked==true)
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
                }
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=false;
                }
            }
        }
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
function numbersonly1(e, t) {
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {
			t.blur();
		} catch (e) {
		}
		return true;
	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}
}
function noEnter(e)
{
  
   isIE=document.all? 1:0
      
   keyEntry = !isIE? e.which:event.keyCode;
                 
   if(keyEntry=='38')
   {
     return false;
   }else return true;
}




function doParent(emp,empname,desg) {
	loadTable(emp,empname,desg);
//	document.getElementById("eid").value = loan_ids;
//	callServer('Get', 'null');
}

function clearAll() {
	
	document.OfficeSpecificReport.pay_group_id.selectedIndex = 0;
	document.OfficeSpecificReport.pay_bill_subgroup_id.selectedIndex = 0;
	document.OfficeSpecificReport.pro_id.selectedIndex=0;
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
		 effect_from=null;
		
		 checkbox=new Array();
		 empid=new Array();
		 empname=new Array();
		 desig=new Array();
		 effect_from=new Array();
		
	

	
		 document.OfficeSpecificReport.CmdAdd.disabled = true;
	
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
	
//	else{
//	
//		if(checkbox[i]==true){
//		 if(effect_from[i]==''){
//			alert("Please fill the Date column  for Employee ID :"+empid[i]);
//			return false;
//		 }
//		}
//		
//	
//	}
	}
	return true;
}


function callServer(command, param) {
	
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
    if(checkbox[j]==false){
       try{var fd=("effect_from"+j).toString();
   		var onj=document.getElementById(fd);
   		effect_from[j]=onj.value;
       }catch(e){
    	   
       }
    }
    }
	var surl='';
	
	var surl1="";
	var surl="";
    
	 var tbody=document.getElementById("tb");
	 try{tbody.innerHTML="";}
	 catch(e) {tbody.innerText="";}

	if (command == "Add") {
		
		
		
		
		var offid=document.getElementById("offid").value;
		var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
		var syear=document.getElementById("syear").value;
		var smonth=document.getElementById("smonth").value;
		var pay_group_id=document.getElementById("pay_group_id").value;
		var pro_id=document.getElementById("pro_id").value;
		var pay_bill_subgroup_id=document.getElementById("pay_bill_subgroup_id").value;
		var pay_element_id=document.getElementById("pay_element_id").value;
		var loan_advance=document.getElementById("loan_advance").value;
		var total_inst=document.getElementById("total_inst").value;
		var curr_inst=document.getElementById("curr_inst").value;
		var proc_no=document.getElementById("proc_no").value;
		var proc_date =document.getElementById("proc_date").value;
		var effect_year=document.getElementById("effect_year").value;
		var eff_month=document.getElementById("eff_month").value;
	

		var flag = checkNull();
		if (flag) {
var count=0;
		for(var i=0;i<checkbox.length;i++){
			
		
			if(checkbox[i]==true)  
				{
				count++;
			surl=surl+'&empids='+empid[i];
		
			}
			
			
		}


		if(count>0)
		{
		
		
			url = "../../../../Hrm_pay_Festival_Bulk_update?command=Add" +surl+"&offid="+offid+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&syear="+syear;
			url=url+"&smonth="+smonth+"&pay_group_id="+pay_group_id+"&pro_id="+pro_id+"&pay_bill_subgroup_id="+pay_bill_subgroup_id+"&pay_element_id="+pay_element_id;
			url=url+"&loan_advance="+loan_advance+"&total_inst="+total_inst+"&curr_inst="+curr_inst+"&proc_no="+proc_no+"&proc_date="+proc_date+"&effect_year="+effect_year+"&eff_month="+eff_month;
			
			
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		
	} 
		
		else
		{
			alert("Select the employees");
		}}
	}
	
	else if (command == "Get") {
		
		
		    var pay_group_id=document.OfficeSpecificReport.pay_group_id.value;
		 	var sub_group_id=document.OfficeSpecificReport.pay_bill_subgroup_id.value;
		 	var acc_off_id=document.OfficeSpecificReport.offid.value;
		 	var unit_code=document.OfficeSpecificReport.cmbAcc_UnitCode.value;
		 	var pro_id=document.OfficeSpecificReport.pro_id.value;
		 	var pay_element_id=document.OfficeSpecificReport.pay_element_id.value;
		 	
		 	
		      
		var prelaid1 ;
		//= document.OfficeSpecificReport.loan_id.value;
		if(pay_group_id.length>0){
		//url = "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		
		
		url= "../../../../Hrm_pay_Festival_Bulk_update?command=get_details&pay_group_id="+pay_group_id+"&sub_group_id="+sub_group_id+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pro_id="+pro_id+"&pay_element_id="+pay_element_id;
//	alert(url);
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					//alert(req1.responseText);
					response = req1.responseXML
							.getElementsByTagName("response")[0];
				//	alert("Hello");
					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						//document.OfficeSpecificReport.year.value = response.getElementsByTagName("Year_Of_Accrual")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.month.value = response.getElementsByTagName("Month_Of_Accrual")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.prono.value = response.getElementsByTagName("Sanc_Proc_No")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.AuthName.value = response.getElementsByTagName("Sanc_Authority_Name")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.AuthDesg.value = response.getElementsByTagName("Sanc_Authority_Desig")[0].firstChild.nodeValue;
						//document.OfficeSpecificReport.prodate.value = response.getElementsByTagName("Sanc_Proc_Date")[0].firstChild.nodeValue;
					//	alert("Hello");
						var len = response.getElementsByTagName("Employee_Id").length;

								var Employee_Id;
								var Employee_Name;
								var Designation;
								checkbox=null;
								 empid=null;
								 empname=null;
								 desig=null;
								 effect_from=null;
								 checkbox=new Array();
								 empid=new Array();
								 empname=new Array();
								 desig=new Array();
								 effect_from=new Array();
								 var mm=0;
							for ( var i = 0; i < len; i++) {
								mm++;
								Employee_Id = response.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
								Employee_Name = response.getElementsByTagName("Employee_Name")[i].firstChild.nodeValue;
								Designation = response.getElementsByTagName("Designation")[i].firstChild.nodeValue;
								//effect_from=response.getElementsByTagName("effect_from")[i].firstChild.nodeValue;
								
								checkbox[i]=false;
								empid[i]=Employee_Id;
								empname[i]=Employee_Name;
								desig[i]=Designation;
								 // effect_from="effect_from"+i;
								//document.getElementById(effect_from).value="";
							//	document.getElementsByName("effect_from").Value="";
								effect_from[i]="";
								if(mm==len){
								changepagesize();
								}
							}
						
							document.OfficeSpecificReport.CmdAdd.disabled = false;
					}
					else {
						alert("Details Not Found for the Specified Pay Group ID");
						
						
						return;
					}
				} 
			}

		};
		req1.open("GET", url, true);
		req1.send(null);
		}
	}

	

	
	
}
function Exit() {
	self.close();
}
function processResponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");
			clearAll();
			return;
		}
		else if (res == "Notadded") {
			alert("Data already added");
			clearAll();
			return;
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			//clearAll();
		//	callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			document.OfficeSpecificReport.CmdValidate.disabled = true;
			//clearAll();
			//callServer('Get', 'null');
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
			var tlist = document.getElementById("tb");
			try {
				tlist.innerHTML = "";
			} catch (e) {
				tlist.innerText = "";
			}
		}
	} else {
		alert("Process failure");
	}
}

function validateDate(dtControl)
{
    var input = document.getElementById(dtControl);
    var validformat=/^\d{1,2}\/\d{1,2}\/\d{4}$/; //Basic check for format validity
    var returnval=false;
    if (!validformat.test(input.value))
    alert('Invalid Date Format. Please correct.');
    else{ //Detailed check for valid date ranges
    var dayfield=input.value.split("/")[0];
    var monthfield=input.value.split("/")[1];
    var yearfield=input.value.split("/")[2];
  
    var dayobj = new Date(yearfield, monthfield-1, dayfield);
    if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
    { alert('Invalid Date');
    input.value='';
    }
    else
    {
        returnval=true;
    }
    }
    if (returnval==false) return false;
    return returnval;
} 

function getPay_sub(){
	//call('get'); 
	//alert("getPay_sub");
	var pay_group_id=document.OfficeSpecificReport.pay_group_id.value;
	var txtOffId=document.OfficeSpecificReport.offid.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup="+pay_group_id+"&txtOffId="+txtOffId;
	//alert(url);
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
		    			 document.forms["OfficeSpecificReport"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
	    
}

//=====================================================
function loadPage(page)
{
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
            document.OfficeSpecificReport.cmbpage.selectedIndex=page-1;
            for(i=p;i<checkbox.length && c<__pagination;i++)
            {
                        c++;
                        var tbody=document.getElementById("tb");
                        var mycurrent_row=document.createElement("TR");
                        var descell=document.createElement("TD");
                        descell.setAttribute('align','center');
                        var sc="";
                         if(checkbox[i]==true)
                         {
                                 if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                 {
                                    sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' checked  onclick='setTrue(this,"+i+")'>");
                                 }
                                 else
                                 {
                                 sc=document.createElement("input");
                                 sc.type="checkbox";
                                 sc.name="sel";
                                 sc.id='sel' +i;
                                 sc.checked=true;
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                  //alert('setTrue(this,'+i+')');
                                 }
                        }
                        else
                        {
                                if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                 {
                                  sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' onclick='setTrue(this,"+i+")' >");
                                 }
                                 else
                                 {
                                 sc=document.createElement("input");
                                 sc.type="checkbox";
                                 sc.name="sel";
                                 sc.id='sel' +i;
                                 sc.checked=false;
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                 //alert('setTrue(this,'+i+')');
                         }
                        
                        }
                         descell.appendChild(sc);
                         mycurrent_row.appendChild(descell);
//                         var cbox=document.getElementById('sel'+i);
//                         alert(cbox.value);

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
                            //alert(items[j]); 
//                            var image='';
//                            if(effect_from[i]!="null")
//                            {
//                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
//                                {
//                                   var sc=document.createElement("<INPUT type='text' name='effect_from" +i+"' value='"+effect_from[i]+"' id='effect_from" +i+"' maxlength='10'" +
//                                   		" size='10' onfocus='javascript:vDateType='3';' onkeypress='return calins(event,this) onblur='validate(this);seteffect_from(this,"+i+")' >");
//                                   image=document.createElement("<img id='"+i+"' src='../../../../images/calendr3.gif'  onclick='setShempfn' alt='Show Calendar'>");
//                                   image.onclick = setShempfn;
//                                   descell.appendChild(sc);
//                                   descell.appendChild(image);
//                                }
//                                else
//                                {
//                                var sc=document.createElement("input");
//                                sc.type="text";
//                                sc.name='effect_from' +i;
//                                sc.id='effect_from' +i;
//                                sc.value=effect_from[i];
//                                sc.setAttribute('onblur','validate(this);seteffect_from(this,'+i+')');
//                                sc.size="10";
//                    			sc.setAttribute('onkeypress','return calins(event,this)');
//                    			sc.maxLength=10;
//                    			image = document.createElement("img");
//                    			image.src = "../../../../images/calendr3.gif";
//                    			image.id=i;
//                    			image.onclick = setShempfn;
//                    			descell.appendChild(sc);
//                                descell.appendChild(image);
//                            }
//                            }
//                            else
//                            {
//                            	if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
//                                {
//                                   var sc=document.createElement("<INPUT type='text' name='effect_from" +i+"' id='effect_from" +i+"' value='"+effect_from[i]+"' maxlength='10'" +
//                                   		" size='10' onfocus='javascript:vDateType='3';' onkeypress='return calins(event,this)' onblur='validate(this);seteffect_from(this,"+i+")' >");
//                                   image=document.createElement("<img id='"+i+"' src='../../../../images/calendr3.gif'  onclick='setShempfn' alt='Show Calendar'>");
//                                   image.onclick = setShempfn;
//                                   descell.appendChild(sc);
//                                   descell.appendChild(image);
//                                }
//                                else
//                                {
//                                var sc=document.createElement("input");
//                                sc.type="text";
//                                sc.name='effect_from' +i;
//                                sc.id='effect_from' +i;
//                                sc.setAttribute('onblur','validate(this);seteffect_from(this,'+i+')');
//                                sc.size="10";
//                                
//                    			sc.setAttribute('onkeypress','return calins(event,this)');
//                    			sc.maxLength=10;
//                    			image = document.createElement("img");
//                    			image.src = "../../../../images/calendr3.gif";
//                    			image.id=i;
//                    			image.onclick = setShempfn;
//                    			descell.appendChild(sc);
//                                descell.appendChild(image);
//                    			}
//                            }
//                            
//                            mycurrent_row.appendChild(descell);
//                            
//                            
//                            descell=document.createElement("TD");
//                            descell.setAttribute('align','left');
//                            //alert(items[j]); 
                            
                      
                            
                        tbody.appendChild(mycurrent_row);
                        document.getElementById('newno').value=i+1;
                            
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
                var url="javascript:loadPage("+(page+1)+")";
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
                var url="javascript:loadPage("+(page-1)+")";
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
var setShempfn=function(){
	try{var tmp_id=this.id;
	//var fd=("effect_from"+tmp_id);
	//alert(tmp_id);
	var onj=document.getElementById("effect_from"+tmp_id);
	var dates=showCalendarControl(onj);
	if(dates.length==10)
	{
		onj.value=dates;
	effect_from[tmp_id]=dates;
	}
	}catch(e){}
	return true;
};


function validate(isField){

	splitDate = isField.value.split("/");
	if (splitDate[2] && splitDate[2].length == 2){
		splitDate[2] = "20"+splitDate[2];
		   }
	refDate = new Date(splitDate[1]+"/"+splitDate[0]+"/"+splitDate[2]);
	if (splitDate[1] < 1 || splitDate[1] > 12 || refDate.getDate() != splitDate[0] || splitDate[2].length != 4 || (!/^20/.test(splitDate[2])))
	{
	alert("Please Enter A Valid Date");
	isField.value = "";
	
	}
	else
	{

		var date_value=isField.value;
	
				var d = new Date();
				var curr_date = d.getDate();
				var curr_month = d.getMonth();
				var curr_year = d.getFullYear();
				var cur_date=(curr_date + "/" + curr_month 
				+ "/" + curr_year);
				
				
			
				
				
				if(cur_date<date_value)
					
				{
					alert("The Date value should not exceed the current Date");
				isField.value = "";
				}

	}
	}
