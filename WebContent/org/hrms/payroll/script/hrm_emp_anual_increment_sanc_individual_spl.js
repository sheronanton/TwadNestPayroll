var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;

var employee_id=new Array();
var increment_sanc=new Array();
var basic_payvalue=new Array();
var revised_payvalue=new Array();
var total_payvalue=new Array();
var employee_name =new Array();
var emp_designation=new Array();
var basic_per=new Array();
var process=new Array();
var pflag= new Array();
var inc=0;
var inc2=0;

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

//function getsubgroup_new(){
//	document.getElementById("pay_subgroup_id").selectedIndex=0;
//	document.getElementById("san_pro_no").value="";
//	document.getElementById("san_pro_date").value="";
//	document.getElementById("inc_quarter").selectedIndex=0;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
//	var san_emp=document.getElementById("san_emp");
//    var child=san_emp.childNodes;
//    for(var c=child.length-1;c>=0;c--)
//    {
//    	san_emp.removeChild(child[c]);
//    }
//
//    for(var i=0;i<employee_id.length;i++){
//    	employee_id.splice(i,1);
//    	increment_sanc.splice(i,1);
//    	basic_payvalue.splice(i,1);
//    	revised_payvalue.splice(i,1);
//    	total_payvalue.splice(i,1);
//    	employee_name .splice(i,1);
//    	emp_designation.splice(i,1);
//    	basic_per.splice(i,1);
//    	
//    	process.splice(i,1);
//
//    }
//     inc=0;
//     inc2=0;
//	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
//	var off_id=document.getElementById("cmbOffice_code").value;
//	var group_id=document.getElementById("pay_group_id").value;
//
//    var child=pay_subgroup_id.childNodes;
//    for(var c=child.length-1;c>1;c--)
//    {
//    	pay_subgroup_id.removeChild(child[c]);
//    }
//var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//
//	 var req=getTransport();
//	    req.open("GET",url,true);
//	    req.onreadystatechange=function()
//	    {
//	        processResponse(req);
//	    };
//	    req.send(null);
//}
function nullCheck()
{
	if (document.getElementById("pay_group_id").value=="") {
		alert("Select Pay Bill Group Id");
		return false;
	}
//else if (document.getElementById("pay_subgroup_id").value=="") {
//		alert("Select Pay Bill Sub Group Idr");
//		return false;
//	}

	else if(document.getElementById("inc_quarter").value=="")
	{
		alert("Select Increment Quarter");
		return false;
	}
	return true;
}




function mets()
{
	

		if(document.getElementById("emp_id").value=="" || document.getElementById("emp_id").length==0)
		{
			
			alert("Enter Employee Id");
			javascript:location.reload(true);
		}
		else
		{
			var txtEmployeeid=document.getElementById("emp_id").value;	
			var office=document.getElementById("cmbOffice_code").value;	
		
			//document.getElementById("smonth").selectedIndex=0;
			   var url="../../../../Hrm_pay_emp_breakup_earn_ded_details?command=getemployee&employee="+txtEmployeeid+"&office="+office;
		       var req=getTransport();
		       req.open("POST",url,true);
		       req.onreadystatechange=function()
		       { 
		    	   reqResponse(req);
		       }
		       req.send(null);
		}

}



/*function getEmployee(){
	
	document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";	
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }

    for(var i=0;i<employee_id.length;i++){
    	employee_id.splice(i,1);
    	increment_sanc.splice(i,1);
    	basic_payvalue.splice(i,1);
    	revised_payvalue.splice(i,1);
    	total_payvalue.splice(i,1);
    	employee_name .splice(i,1);
    	emp_designation.splice(i,1);
    	process.splice(i,1);
    	basic_per.splice(i,1);

    }
   
//	if(document.getElementById("pay_subgroup_id").value=="" || document.getElementById("pay_subgroup_id").selectedIndex==0){
//		alert("Select Pay Subgroup Id");
//		document.getElementById("inc_quarter").selectedIndex=0;
//		return false;
//	}
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var inc_quarter=document.getElementById("inc_quarter").value;
	
 	inc=0;
    inc2=0;
var url="../../../../hrm_emp_anual_increment_sanc_individual_spl?command=getEmployee&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&inc_quarter="+inc_quarter;
alert(url);
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    
	    };
	    req.send(null);
}*/
function getEmployee1(){
	
	document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";	
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }
try
{
    for(var i=0;i<employee_id.length;i++){
    	employee_id.splice(i,1);
    	increment_sanc.splice(i,1);
    	basic_payvalue.splice(i,1);
    	revised_payvalue.splice(i,1);
    	total_payvalue.splice(i,1);
    	employee_name .splice(i,1);
    	emp_designation.splice(i,1);
    	process.splice(i,1);
    	basic_per.splice(i,1);

    }
}
catch(e)
{
	}
   
   

	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var inc_quarter=document.getElementById("inc_quarter").value;
	var emp_id=document.getElementById("emp_id").value;
	
 	inc=0;
    inc2=0;
var url="../../../../hrm_emp_anual_increment_sanc_individual_spl?command=getEmployee&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&inc_quarter="+inc_quarter+"&emp_id="+emp_id;
//alert(url);
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    
	    };
	    req.send(null);
}
function vali(){
	
	if(document.getElementById("inc_quarter").value=="" || document.getElementById("inc_quarter").length==0){
		alert("select Increment Quarter");
		return false;
	}
	else if(document.getElementById("emp_id").value=="" ){
		alert("Enter Employee ID");
		return false;
	}
	else if(document.getElementById("san_pro_no").value=="" || document.getElementById("san_pro_no").length==0){
		alert("Enter Sanction Proceeding No");
		return false;
	}
	else if(document.getElementById("san_pro_date").value=="" || document.getElementById("san_pro_date").length==0){
		alert("Enter Sanction Proceeding Date");
		return false;
	}
	else 
		return true;
}
function call(cmd){
	var val=vali();
	if(val==true){
	var id_val=0;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var inc_quarter=document.getElementById("inc_quarter").value;
	var san_pro_no=document.getElementById("san_pro_no").value;
	var san_pro_date=document.getElementById("san_pro_date").value;
	var effect_date=document.getElementById("eff_from_date").value;
	tbody=document.getElementById("san_emp");
	//var emp_id=document.getElementById("emp_id").value;
	var row_len=tbody.rows.length;
	row_len=parseInt(row_len);

	//var emp_id="";
	var surl="";
//	alert(employee_id);
	for(var i=0;i<employee_id.length;i++){
		
		id_val=i;
		
		var yes="inc_sanc_no_"+id_val;
		var basic_col="basic_col_"+id_val;
		var revised_col="revised_col_"+id_val;		
		var inc_sanc_yes="inc_sanc_yes_"+id_val;
		
		
			 
			 surl=surl+"&emp_id="+employee_id[i];
			
			if(increment_sanc[i]=="N"){
				surl=surl+"&inc_san=N"+"&basic=0&revised=0";
				
			}
			else{			
			
					
					surl=surl+"&inc_san=Y"+"&basic="+basic_payvalue[i]+"&revised="+total_payvalue[i];
			}
	}

	var url="../../../../hrm_emp_anual_increment_sanc_individual_spl?command="+cmd+"&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&inc_quarter="+inc_quarter;
	url=url+"&inc_quarter="+inc_quarter+"&san_pro_no="+san_pro_no+"&san_pro_date="+san_pro_date+"&effect_date="+effect_date+surl;
//alert(url);
		 var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	reqResponse(req);
		    };
		    req.send(null);
	
}
}

function payvalue(){
	tbody=document.getElementById("san_emp");
	var row_len=tbody.rows.length;
	row_len=parseInt(row_len);
	
	var id_val=0;
	for(var j=0;j<employee_id.length;j++){

		var basic_col="basic_col_"+j;
		var revised_col="revised_col_"+j;
		var basic_per="basic_per_"+j;
		var inc_sanc_yes="inc_sanc_yes_"+j;		
		//alert("payvalue:"+increment_sanc[j]+j);
		try{
		if(increment_sanc[j]=="Y"){
			if(process[j]=="FR"){
			var yes="inc_sanc_yes_"+j;
			document.getElementById(yes).disabled=true;
			}
		}
		else{
				
			try{
				document.getElementById(basic_col).innerHTML="";
				document.getElementById(revised_col).innerHTML="";
				document.getElementById(basic_per).innerHTML="";
			}
			catch(e){
				document.getElementById(basic_col).innerText="";
				document.getElementById(revised_col).innerText="";
				document.getElementById(basic_per).innerHTML="";
			}
		}
		}
		catch(e){
		}
		
	}
}
function getPayvalue(basic_pay,revised_pay,id_val,basic_per_pay){
id_val=parseInt(id_val);
var basic_col="basic_col_"+id_val;
var basic_per="basic_per_"+id_val;
var revised_col="revised_col_"+id_val;
var inc_sanc_yes="inc_sanc_yes_"+id_val;
var rev_pay="revi_"+id_val;
//alert("before"+increment_sanc[id_val]+id_val);
var revised=parseInt(basic_pay)+parseInt(revised_pay);
if(document.getElementById(inc_sanc_yes).checked==true){
	increment_sanc[id_val]="Y";
	try{
		document.getElementById(basic_col).innerHTML=basic_pay+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
		document.getElementById(revised_col).innerHTML="&nbsp;&nbsp;&nbsp;&nbsp;"+basic_pay+"+"+revised_pay+"="+revised+"&nbsp;&nbsp;&nbsp;&nbsp;";
		document.getElementById(basic_per).innerHTML=basic_per_pay+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
	}
	catch(e){
		document.getElementById(basic_col).innerText=basic_pay+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
		document.getElementById(revised_col).innerText="&nbsp;&nbsp;&nbsp;&nbsp;"+basic_pay+"+"+revised_pay+"="+revised+"&nbsp;&nbsp;&nbsp;&nbsp;";
		document.getElementById(basic_per).innerText=basic_per_pay+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
	}
}
else{
	increment_sanc[id_val]="N";
	try{
		document.getElementById(basic_col).innerHTML="";
		document.getElementById(revised_col).innerHTML="";
		document.getElementById(basic_per).innerHTML="";
	}
	catch(e){
		document.getElementById(basic_col).innerText="";
		document.getElementById(revised_col).innerText="";
		document.getElementById(basic_per).innerText="";
	}
}
//alert("After"+increment_sanc[id_val]);
}


function reqResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
			
		{		
			//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	       
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	     
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	 
	            	    	location.reload(true);
	            	    	//clear_data();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else  if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");	
	            	    	location.reload(true);
	            	    	//clear_data();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	             
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
	             
	              else if(command=="getEmployee"){
	            	var   flag =  baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        			if(flag=="success"){
	        				
	        				emp= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
	        				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
	        				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	        				document.getElementById("emp_name").value=empname;
	        				document.getElementById("desig").value=DESIGNATION;
	        				 getEmployee1();
	        			}
	        			else
	        			{
	        				alert("Employee Id does not belongs to this office . ");
	        				javascript:location.reload(true);
	        			}
	        			
	        			
	        			}
	              else if(command=="getRecords"){
	            	
	            	  setRecords(baseresponse);
	              }
		}
	}
}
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
		 var EMPL=response.getElementsByTagName("EMPLOYEE_ID")[j].firstChild.nodeValue;
         var emp_name=response.getElementsByTagName("emp_name")[j].firstChild.nodeValue;
         var DESIGNATION=response.getElementsByTagName("DESIGNATION")[j].firstChild.nodeValue;
         var BASIC_PAY=response.getElementsByTagName("BASIC_PAY")[j].firstChild.nodeValue;
         var rebasic=response.getElementsByTagName("rebasic")[j].firstChild.nodeValue;
         var LEVEL_OF_PAY=response.getElementsByTagName("LEVEL_OF_PAY")[j].firstChild.nodeValue;
         var payfalg=response.getElementsByTagName("payfalg")[j].firstChild.nodeValue;
         var emp_name=response.getElementsByTagName("emp_name")[j].firstChild.nodeValue;
         var DESIGNATION=response.getElementsByTagName("DESIGNATION")[j].firstChild.nodeValue;
         var paynextvalue=response.getElementsByTagName("paynextvalue")[j].firstChild.nodeValue;
//         alert(j);
	       employee_id[j]=EMPL;
	       employee_name[j]=emp_name;
	       emp_designation[j]=DESIGNATION;
	       increment_sanc[j]="Y";     
	       pflag[j]=payfalg;
	       
	       
	       if(payfalg=="N"){
	          basic_payvalue[j]=BASIC_PAY;	       
	          BASIC_PAY=parseInt(BASIC_PAY);
	       }
	       else{
	    	  
	    	   basic_payvalue[j]=rebasic;
	    	   BASIC_PAY=parseInt(rebasic);
	       }
	       
	      
	      
	       
	       
	       
           var revised_pay=(BASIC_PAY*3)/100;
           var revised_pay2=(BASIC_PAY*3)/100;
          //alert(revised_pay);
           revised_pay=parseInt(revised_pay);
           //revised_pay=revised_pay+0.5;
          // alert(revised_pay);
          // revised_pay= Math.round(revised_pay);
          var revised_pay1=revised_pay%10;
         // alert(revised_pay1);
          if(revised_pay1==0){
        	  
        	//  alert(revised_pay);
          }
          else{
        	  revised_pay=revised_pay/10;
           revised_pay=revised_pay+0.5;
           //alert(revised_pay);
           revised_pay= Math.round(revised_pay);
          // alert(revised_pay);
           //alert("after conver"+revised_pay+0);
           revised_pay=revised_pay*10;
           //alert(revised_pay);
          }
          
           var revised_pay_ind=parseInt(revised_pay);
           
           

				 if (payfalg == "N") {
					revised_pay_ind = parseInt(revised_pay_ind);
					revised_pay = revised_pay_ind + BASIC_PAY;
					var revised = BASIC_PAY + "+" + revised_pay_ind + "="
							+ revised_pay;
					revised_payvalue[j] = revised_pay_ind;
					total_payvalue[j] = revised_pay;
					basic_per[j] = revised_pay2;
				} else {
					revised_pay = parseInt(paynextvalue);
					basic_per[j] = (parseInt(paynextvalue, 0) - parseInt(
							rebasic, 0));
					revised_payvalue[j] = (parseInt(paynextvalue, 0) - parseInt(
							rebasic, 0));
					total_payvalue[j] = parseInt(paynextvalue);

				}
      }
}
	 
	for ( var i = ll; i < ul; i++) {
		
          
	       if(pflag[i]=="Y"){
	    	   pflag[i]="7th Pay";
	       }else{
	    	   pflag[i]="6th Pay";
	       }

//		alert(i);
		try{
		// var count=response.getElementsByTagName("count");
		
       
			//alert(employee_id[i]);
//			 alert(basic_payvalue[i]);
//			 alert(revised_payvalue[i]);
//			 alert(total_payvalue[i]);
       	// I=parseInt(I)+1;
			if(basic_payvalue[i]>0){
			
				var itemcombo=document.getElementById("san_emp");
       	 
//           var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
        
//				alert(employee_id);
           var row=document.createElement("tr");
        
           var td1=document.createElement("td");
           var emp_id=document.createTextNode(employee_id[i]);
           td1.appendChild(emp_id);
           td1.setAttribute("align", "center");
           td1.setAttribute("id", employee_id[i]);
           row.appendChild(td1);
      	
           var td2=document.createElement("td");
           var emp_na=document.createTextNode(employee_name[i]);
           td2.appendChild(emp_na);
           td2.setAttribute("align", "left");
           row.appendChild(td2);
         
           var td3=document.createElement("td");
           var design=document.createTextNode(emp_designation[i]);
           td3.appendChild(design);
           td3.setAttribute("align", "left");
           row.appendChild(td3);
     	
           var td4=document.createElement("td");
           var y=document.createElement("input");
           y.setAttribute("type", "radio");
           y.setAttribute("name", "inc_sanc_"+i);
           y.setAttribute("id", "inc_sanc_yes_"+i);
           y.setAttribute("value", "Y");
           if(increment_sanc[i]=="Y")
        	   y.setAttribute("checked", true);
           y.setAttribute("onchange", "getPayvalue("+basic_payvalue[i]+","+revised_payvalue[i]+","+i+","+basic_per[i]+")");
           td4.appendChild(y);
           var yes=document.createTextNode("Yes");
           td4.appendChild(yes);
           var n=document.createElement("input");
           n.setAttribute("type", "radio");
           n.setAttribute("name", "inc_sanc_"+i);
           n.setAttribute("id", "inc_sanc_no_"+i);
           if(increment_sanc[i]=="N")
        	   n.setAttribute("checked", true);
           n.setAttribute("value", "N");
           n.setAttribute("onchange", "getPayvalue("+basic_payvalue[i]+","+revised_payvalue[i]+","+i+","+basic_per[i]+")");
           td4.appendChild(n);
           var no=document.createTextNode("No");
           td4.appendChild(no);
           td4.setAttribute("align", "center");
           row.appendChild(td4);
     	
     	
           var td4=document.createElement("td");
           var basic=document.createTextNode(basic_payvalue[i]);
           
           td4.appendChild(basic);
         try{
        	 td4.innerHTML=basic_payvalue[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         catch(e){
        	 td4.innerText=basic_payvalue[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         
           td4.setAttribute("align", "right");
           td4.setAttribute("id", "basic_col_"+i);
           row.appendChild(td4);
     	
           
           var td7=document.createElement("td");
           var basic=document.createTextNode(basic_per[i]);
           
           td7.appendChild(basic);
         try{
        	 td7.innerHTML=basic_per[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         catch(e){
        	 td7.innerText=basic_per[i]+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
         }
         
         td7.setAttribute("align", "right");
         td7.setAttribute("id", "basic_per_"+i);
           row.appendChild(td7);
           
           var td5=document.createElement("td");
           var re_pay=document.createTextNode(basic_payvalue[i]+"+"+revised_payvalue[i]+"="+total_payvalue[i]);
           td5.setAttribute("id", "revised_col_"+i);
           td5.appendChild(re_pay);
           td5.setAttribute("align", "right");
           try{
          	 td5.innerHTML="&nbsp;&nbsp;&nbsp;&nbsp;"+basic_payvalue[i]+"+"+revised_payvalue[i]+"="+total_payvalue[i]+"&nbsp;&nbsp;&nbsp;&nbsp;";
           }
           catch(e){
          	 td5.innerText="&nbsp;&nbsp;&nbsp;&nbsp;"+basic_payvalue[i]+"+"+revised_payvalue[i]+"="+total_payvalue[i]+"&nbsp;&nbsp;&nbsp;&nbsp;";
           }
           row.appendChild(td5);
           
           var td8=document.createElement("td");
           var pflagdsc=document.createTextNode(pflag[i]);
           td8.appendChild(pflagdsc);
           td8.setAttribute("align", "left");
           if(pflag[i]=="7th Pay"){
           td8.style.color = 'green';
           }
           else{
        	   td8.style.color = 'red';
           }
           row.appendChild(td8);
           
           
           
           itemcombo.appendChild(row);
           document.getElementById("basic_col_"+i).style.color="green";
           document.getElementById("basic_per_"+i).style.color="BLUE";
           document.getElementById("revised_col_"+i).style.color='#800080';
           
			}
		}
		catch(e){
			getRecords_new();
		}
        }
	
	
	
	
		}
	else{
		 var iframe=document.getElementById("san_emp");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=8>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=8>There is No Data to Display</td></tr>";
	}

		if(inc2==0){
			getRecords_new();
		}
		else{
			payvalue();

		}
		

}


function clear_data(){
	document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";
	document.getElementById("eff_from_date").value="";
	document.getElementById("inc_quarter").selectedIndex=0;
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }
   // set=0;
    
    
    for(var i=0;i<employee_id.length;i++){
    	employee_id.splice(i,1);
    	increment_sanc.splice(i,1);
    	basic_payvalue.splice(i,1);
    	revised_payvalue.splice(i,1);
    	total_payvalue.splice(i,1);
    	employee_name .splice(i,1);
    	emp_designation.splice(i,1);
    	process.splice(i,1);
 		basic_per[j]=revised_pay2;

    }
     inc=0;
     inc2=0;
}
function   setRecords(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	
	 //set++;
	 if(inc2==0){
	if(flag=='success')
    {
		inc2=1;
		var SANC_PROC_NO=baseresponse.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
		var SAN_PROC_DATE=baseresponse.getElementsByTagName("SAN_PROC_DATE")[0].firstChild.nodeValue;
		var EFFECT_DATE=baseresponse.getElementsByTagName("DATE_EFFECT")[0].firstChild.nodeValue;
		
		document.getElementById("san_pro_no").value=SANC_PROC_NO;
		document.getElementById("san_pro_date").value=SAN_PROC_DATE;
		document.getElementById("eff_from_date").value=EFFECT_DATE;
		//alert(SANC_PROC_NO);
		 var count=baseresponse.getElementsByTagName("count");
		 

		 for(var i=0;i<count.length;i++)
         {
			 var emp_id="";
			 //var i=0;
			 try{
			  var EMPLOYEE_ID=baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
			  var IS_INCREMENT_EFFECTED=baseresponse.getElementsByTagName("IS_INCREMENT_EFFECTED")[i].firstChild.nodeValue;
			  var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
			  process[i]=PROCESS_FLOW_ID;
			  tbody=document.getElementById("san_emp");
				var row_len=tbody.rows.length;
				row_len=parseInt(row_len);
				//alert(IS_INCREMENT_EFFECTED+i);
			  for(var j=0;j<count.length;j++){
					
					//i=parseInt(i)+1;
					var id="emp_id_"+j;
					//alert(id);
					var yes="inc_sanc_yes_"+j;
					var no="inc_sanc_no_"+j;

						
						
						if(employee_id[j]==EMPLOYEE_ID){
							if(IS_INCREMENT_EFFECTED=="Y"){
								increment_sanc[j]="Y";
								document.getElementById(yes).checked=true;
								
								
							}
							else{
								increment_sanc[j]="N";
								document.getElementById(no).checked=true;
								
							}
							if(PROCESS_FLOW_ID=="FR"){
								if(document.getElementById(yes).checked==true){
								document.getElementById(yes).disabled=true;
								document.getElementById(no).disabled=true;								
								}
								else{
									document.getElementById(yes).disabled=false;
									document.getElementById(no).disabled=false;
								}
							}
							else{
								document.getElementById(yes).disabled=false;
								document.getElementById(no).disabled=false;
							}
						}
						
			  }
			 }
			 catch(e){
			 }
         }
		
		 payvalue();
    }
	 }
}

function getRecords_new(){
	
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var inc_quarter=document.getElementById("inc_quarter").value;
	var url="../../../../hrm_emp_anual_increment_sanc_individual_spl?command=getRecords&inc_quarter="+inc_quarter+"&unit_code="+unit_code+"&group_id="+group_id+"&off_id="+off_id;
	//alert(url);
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
    	reqResponse(req);
    };
    req.send(null);

}
//function loadsubgroup(baseresponse){
//	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
//	if(flag=='success')
//    {
//		
//         var count=baseresponse.getElementsByTagName("count");
//         var itemcombo=document.getElementById("pay_subgroup_id");
//         for(var i=0;i<count.length;i++)
//         {
//        	 
//            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
//            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
//            var opt =document.createElement("option"); 
//            var text=document.createTextNode(sub_desc);
//            opt.setAttribute("value",sub_id);
//            opt.appendChild(text);
//            itemcombo.appendChild(opt);  
//         }
//     
//    }
//	inc=0;
//	inc2=0;
//}




function numbersonly1(e,t)
{
	
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
       try{t.blur();}catch(e){}
      return true;
    
    }
    if (unicode!=8 && unicode !=9  )
    {
        if (unicode<48||unicode>57 ) 
            return false;
    }
 }