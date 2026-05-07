   var emp_id=new Array();
         var emp_name=new Array();
         var basic_pay=new Array();
         var da_amount=new Array();
         var bonus_amount=new Array();
         var emp_design=new Array();
         var is_bonus_effect=new Array();
         var gradepay=new Array();

         var inc=0;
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


//*************************************************************************************



function loadMonth()
{
	
	var sales_year=document.getElementById("proc_year").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("proc_year").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("porc_month");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>=month-7;i--)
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
    
    getPayProcess();
   
}

//***************************************************************************************************
function getPayProcess()
{
      var syear=document.getElementById("proc_year").value;
      var smonth=document.getElementById("porc_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../pay_bill_details_sup?command=process_bonus&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
//	alert(url);
	xmlhttp.open("GET", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("pay_process_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>0;c--)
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
	                 
	                 getEmployee();
					}else if(flag1 == 'notexist'){
						//alert("Data Not Found");
					} else {
						//alert("Failure in loading values");
					}
				} 
			}
		}
	};
	xmlhttp.send(null);

}

//*********************************************************************************************************

function getEmployee()
{
	inc=0;
	 var syear=document.getElementById("proc_year").value;
     var smonth=document.getElementById("porc_month").value;
     var acc_off_id=document.getElementById("cmbOffice_code").value;
     var unit_code=document.getElementById("cmbAcc_UnitCode").value;
     var pay_group_id=document.getElementById("pay_group_id").value;  
     var pay_process_id=document.getElementById("pay_process_id").value;  
     url = "../../../../hrm_pay_emp_bonus_update?command=getEmpDetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id+"&pay_process_id="+pay_process_id;
//     alert(url);
     var req=getTransport();
     req.open("POST",url,true);   
     req.onreadystatechange=function()
     {
    	 viewResponse_new(req);
   	 
     };   
     req.send(null);
     
     
}
function getEmployee_New()
{
		inc=0;
	 var syear=document.getElementById("proc_year").value;
     var smonth=document.getElementById("porc_month").value;
     var acc_off_id=document.getElementById("cmbOffice_code").value;
     var unit_code=document.getElementById("cmbAcc_UnitCode").value;
     var pay_group_id=document.getElementById("pay_group_id").value;  
     var pay_process_id=document.getElementById("pay_process_id").value;  
     var empID=document.getElementById("empID").value;
     url = "../../../../hrm_pay_emp_bonus_update?command=getEmpDetailsEmp&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id+"&pay_process_id="+pay_process_id+"&empID="+empID;
//     alert(url);
     var req=getTransport();
     req.open("POST",url,true);   
     req.onreadystatechange=function()
     {
    	 viewResponse(req);
   	 
     };   
     req.send(null);
     
     
}


function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("count").length;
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

function onSetFlag(i)
{
	if(document.getElementById("bonus_sanc_yes_"+i).checked==true)
		{
		is_bonus_effect[i]="Y";
		document.getElementById(emp_id[i]).value=bonus_amount[i];
		document.getElementById(emp_id[i]).readOnly=false;
		}
	else
		{
		is_bonus_effect[i]="N";
		document.getElementById(emp_id[i]).value=0;
		 document.getElementById(emp_id[i]).readOnly=true;
		}
	tot_amount();
}

function onSetBonus(i)
{
	 bonus_amount[i]=document.getElementById(emp_id[i]).value;
	 var bonus=parseInt(bonus_amount[i]);
	 if(bonus>7000)
		 {
		 alert("Bonus Amount Should be less or equal to Rs. 7000 /-");
		 bonus_amount[i]=7000;
		 document.getElementById(emp_id[i]).value=bonus_amount[i];
		 }
	 
	 tot_amount();
}
function tot_amount()
{
	var tot_amt=0;
	for(var i=0;i<emp_id.length;i++)
	{
		if(is_bonus_effect[i]=="Y")
			{
			tot_amt=parseInt(tot_amt)+parseInt(bonus_amount[i]);
			}
	
	}
	document.getElementById("tot_amt").innerHTML=tot_amt;
	document.getElementById("tot_amt").style.color="green";
}
function changepage() {

	var tlist = document.getElementById("san_emp");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=1;c--)
    {
    	san_emp.removeChild(child[c]);
    }
	var len = response.getElementsByTagName("count").length;
	var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success'){
			
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	var id_val=0;

if(inc==0){
	 for(var j=0;j<len;j++)
      {
		 inc=1;
		// alert(inc);
		 var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[j].firstChild.nodeValue;
         var EMPLOYEE_NAME=response.getElementsByTagName("EMPLOYEE_NAME")[j].firstChild.nodeValue;
         var DESIGNATION=response.getElementsByTagName("DESIGNATION")[j].firstChild.nodeValue;
         var BASIC_PAY=response.getElementsByTagName("BASIC_PAY")[j].firstChild.nodeValue;
         var DA_AMOUNT=response.getElementsByTagName("DA_AMOUNT")[j].firstChild.nodeValue;
         var SANC_PROC_NO=response.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
         var SAN_PROC_DATE=response.getElementsByTagName("SAN_PROC_DATE")[0].firstChild.nodeValue;
         var IS_BONUS_EFFECTED=response.getElementsByTagName("IS_BONUS_EFFECTED")[j].firstChild.nodeValue;
         var BONUS_AMOUNT=response.getElementsByTagName("BONUS_AMOUNT")[j].firstChild.nodeValue;
         var GRADEPAY=response.getElementsByTagName("GRADEPAY")[j].firstChild.nodeValue;
//         alert(EMPLOYEE_ID);
         document.getElementById("empName").value=EMPLOYEE_NAME;
 	 	document.getElementById("empDesign").value=DESIGNATION;
 	 	
         emp_id[j]=EMPLOYEE_ID;
         emp_name[j]=EMPLOYEE_NAME;
         emp_design[j]=DESIGNATION;
         basic_pay[j]=BASIC_PAY;
         da_amount[j]=DA_AMOUNT;
         bonus_amount[j]=BONUS_AMOUNT;
         is_bonus_effect[j]=IS_BONUS_EFFECTED;
         gradepay[j]=GRADEPAY;
         if(SANC_PROC_NO!="null")
        	 {
        	 	document.getElementById("san_pro_no").value=SANC_PROC_NO;
        	 	document.getElementById("san_pro_date").value=SAN_PROC_DATE;
        	 }
         
      }
}
	 
	for ( var i = ll; i < ul; i++) {

		//alert(i);
		try{
		// var count=response.getElementsByTagName("count");
		
       
			//alert(employee_id[i]);
//			 alert(basic_payvalue[i]);
//			 alert(revised_payvalue[i]);
//			 alert(total_payvalue[i]);
       	// I=parseInt(I)+1;
			if(basic_pay[i]>0){
			
				var itemcombo=document.getElementById("san_emp");
       	 
//           var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
        
           var row=document.createElement("tr");
        
//           var td1=document.createElement("td");
//           var emp_id1=document.createTextNode(emp_id[i]);
//           td1.appendChild(emp_id1);
//           td1.setAttribute("align", "center");
//          
//           row.appendChild(td1);
      	
//           var td2=document.createElement("td");
//           var emp_na=document.createTextNode(emp_name[i]);
//           td2.appendChild(emp_na);
//           td2.setAttribute("align", "left");
//           row.appendChild(td2);
//         
//           var td3=document.createElement("td");
//           var design=document.createTextNode(emp_design[i]);
//           td3.appendChild(design);
//           td3.setAttribute("align", "left");
//           row.appendChild(td3);
     	
           var td4=document.createElement("td");
           var y=document.createElement("input");
           y.setAttribute("type", "radio");
           y.setAttribute("name", "bonus_sanc"+i);
           y.setAttribute("id", "bonus_sanc_yes_"+i);
           y.setAttribute("onclick", "onSetFlag("+i+")");
           y.setAttribute("value", "Y");
           if(is_bonus_effect[i]=="Y")
        	   y.setAttribute("checked", true);
           
           td4.appendChild(y);
           var yes=document.createTextNode("Yes");
           td4.appendChild(yes);
           var n=document.createElement("input");
           n.setAttribute("type", "radio");
           n.setAttribute("name", "bonus_sanc"+i);
           n.setAttribute("id", "bonus_sanc_no_"+i);
           n.setAttribute("onclick", "onSetFlag("+i+")");
           if(is_bonus_effect[i]=="N")
        	   n.setAttribute("checked", true);
           n.setAttribute("value", "N");
//           alert("hai");
           td4.appendChild(n);
           var no=document.createTextNode("No");
           td4.appendChild(no);
           td4.setAttribute("align", "center");
           row.appendChild(td4);
     	
     	
           var td4=document.createElement("td");
           var basic=document.createTextNode(basic_pay[i]);
           
           td4.appendChild(basic);
         try{
        	 td4.innerHTML=basic_pay[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         catch(e){
        	 td4.innerText=basic_pay[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         
           td4.setAttribute("align", "right");
           td4.setAttribute("id", "basic_col_"+i);
           row.appendChild(td4);
     	
           
           var td7=document.createElement("td");
           var basic=document.createTextNode(gradepay[i]);
           
           td7.appendChild(basic);
         try{
        	 td7.innerHTML=gradepay[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         catch(e){
        	 td7.innerText=gradepay[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         
         td7.setAttribute("align", "right");
         td7.setAttribute("id", "da_amount_"+i);
           row.appendChild(td7);
           
           var td5=document.createElement("td");
          var re_pay=document.createElement("input");
          	  re_pay.setAttribute("name",emp_id[i] );
          	re_pay.setAttribute("id",emp_id[i] );
          	re_pay.setAttribute("value",bonus_amount[i] );
          	re_pay.setAttribute("size","3" );
          	re_pay.setAttribute("onchange", "onSetBonus("+i+")");
           td5.setAttribute("id", "revised_col_"+i);
           td5.appendChild(re_pay);
           td5.setAttribute("align", "right");
          
           row.appendChild(td5);
           
           
           itemcombo.appendChild(row);
           document.getElementById("basic_col_"+i).style.color="green";
           document.getElementById("da_amount_"+i).style.color="BLUE";
           document.getElementById(emp_id[i]).style.color='#800080';
           document.getElementById(emp_id[i]).style.align='right';
           onSetFlag(i);
			}
		}
		catch(e){
//			getRecords_new();
		}
        }
	
	tot_amount();
	
	
		}
	else{
		document.getElementById("empID").value="";
		alert("Employee not belongs to your office");
		 var iframe=document.getElementById("san_emp");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
	}

		
		

}


function viewResponse_new(req)
{
	response=req.responseXML.getElementsByTagName("response")[0];
	var command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
	   
// 	if(command=="getEmpDetails")
// 	{
// 		
// 	}
	
	}
//*********************************************************************************************************
function viewResponse(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)
        {   
        	//alert(req.responseText);
        	
        	response=req.responseXML.getElementsByTagName("response")[0];
          		changepagesize();
				
            
            statusflag=true;
          
        }
    }
}
//***************************************************************************************************

function validation()
{
	if(document.getElementById("pay_process_id").value=="")
		{
			alert("Process Id not found for this Month");
			return false;
		}
	else if(document.getElementById("empID").value=="")
	{
		alert("Enter Employee ID");
		return false;
	}
	else if(document.getElementById("san_pro_no").value=="")
	{
		alert("Enter Sanction Proceeding No");
		return false;
	}
	else if(document.getElementById("san_pro_date").value=="")
	{
		alert("Enter Sanction Proceeding Date");
		return false;
	}
	else
		return true;
}
//*******************************************************************************************************
function callServer()
{
	var val=validation();
	if(val==true)
		{
	var syear=document.getElementById("proc_year").value;
    var smonth=document.getElementById("porc_month").value;
    var acc_off_id=document.getElementById("cmbOffice_code").value;
    var unit_code=document.getElementById("cmbAcc_UnitCode").value;
    var pay_group_id=document.getElementById("pay_group_id").value;  
    var pay_process_id=document.getElementById("pay_process_id").value; 
    
    var san_pro_no=document.getElementById("san_pro_no").value; 
    var san_pro_date=document.getElementById("san_pro_date").value; 
    var surl="";
    //alert(emp_id.length);
    for(var i=0;i<emp_id.length;i++)
    	{
//    emp_id[j]=EMPLOYEE_ID;
//    emp_name[j]=EMPLOYEE_NAME;
//    emp_design[j]=DESIGNATION;
//    basic_pay[j]=BASIC_PAY;
//    da_amount[j]=DA_AMOUNT;
//    bonus_amount[j]=BONUS_AMOUNT;
//    is_bonus_effect[j]=IS_BONUS_EFFECTED;
    	
    surl=surl+"&emp_id="+emp_id[i]+"&basic_pay="+basic_pay[i]+"&da_amount="+da_amount[i]+"&bonus_amount="+bonus_amount[i];
    surl=surl+"&is_bonus_effect="+is_bonus_effect[i]+"&gradepay="+gradepay[i];
//    alert(surl);
    
    	}
//    alert(surl);
    
    url = "../../../../hrm_pay_emp_bonus_update?command=savedetails&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id+"&pay_process_id="+pay_process_id;
    url=url+"&san_pro_no="+san_pro_no+"&san_pro_date="+san_pro_date+surl;
  // alert(url);
    var req=getTransport();
    req.open("POST",url,true);   
    req.onreadystatechange=function()
    {
    	processresponse(req);
  	 
    };   
    req.send(null);
		}
	
	
}
//*****************************************************************************************************
function processresponse(req)
{
	 if(req.readyState==4)
	     { 
	         if(req.status==200)
	         {
    var response=req.responseXML.getElementsByTagName("response")[0];
    var command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
   
 	if(command=="savedetails")
 	{
 		 var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 		 if(flag=="success")
 			 {
 			  alert("Details Updated Successfully");
 			  javascript:location.reload(true);
 			 }
 		 else
 			 {
 			alert("Failure to Update Details");
			  javascript:location.reload(true);
 			 }
 		 
 	}

	     
	         }
	     }
}

