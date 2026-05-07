var employee_id =new Array();
var employee_name =new Array();
var designation =new Array();
var pay_value =new Array();
var society_name =new Array();
var inc=0;
var total=0;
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
		alert("Check it your Year ");
	
	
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
   for(var c=child.length-1;c>0;c--)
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
    

    
    process_id();
   
}

function process_id(){
	

		if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
				alert("Enter Year ");
				return false;
			}
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
				alert("Select Month ");
				return false;
			}
		 else{
			 //alert("process_id");
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var pay_process_id=document.getElementById("pro_id");
   var child=pay_process_id.childNodes;
   for(var c=child.length-1;c>0;c--)
   {
   	pay_process_id.removeChild(child[c]);
   }
	var url="../../../../Hrm_Emp_monthly_deduction_Updation?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	url=url+"&syear="+syear+"&smonth="+smonth+"&pay_group_id="+pay_group_id;
	//alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		 }
}
function getEmployee()
{
	var process_id =document.getElementById("pro_id").value;
	if(process_id=="")
	{
	}
	else
	{
		var url="../../../../Hrm_Pay_Emp_coop_soc_upload?command=getEmployee&process_id="+process_id;
		//alert(url);
		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	viewResponse(req);
		    };
		    req.send(null);
			 
	}
}
function loadProcess(baseresponse){

	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
	
			var itemcombo=document.getElementById("pro_id");   
			var leng=baseresponse.getElementsByTagName("PAY_PROCESS_ID").length;
		
			for(i=0;i<leng;i++)
			{
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
           var pay_desc=PAY_PROCESS_ID+"-"+PAY_PROCESS_DESC;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(pay_desc);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  
			}
     
			getEmployee();
    }
	else{
		alert("Process flow not belongs to this accounting details");
	
	}

}
function viewResponse(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)
        {   
        	//alert(req.responseText);
        	inc=0;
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
	
	if(inc==0){
		total=0;
		 for(var j=0;j<len;j++)
	      {
			 inc=1;
			// alert(inc);
			 
			 var EMP_ID=response.getElementsByTagName("employee_id")[j].firstChild.nodeValue;
	         var emp_name=response.getElementsByTagName("employee_name")[j].firstChild.nodeValue;	     
	         var desig=response.getElementsByTagName("designation")[j].firstChild.nodeValue;
	         var soc_name=response.getElementsByTagName("society_name")[j].firstChild.nodeValue;
	         var pay_ele_value=response.getElementsByTagName("pay_element_value")[j].firstChild.nodeValue;
	         society_name[j]=soc_name;
	         employee_id[j]=EMP_ID;
	         employee_name[j]=emp_name;
	         designation[j]=desig;
	         pay_value[j]=pay_ele_value;
	         total=parseInt(total)+parseInt(pay_ele_value);
	         
	      }
		 document.getElementById("total_soc").value=total;
	}
	
	var itemcombo=document.getElementById("san_emp");
var soc=0;
var society="";
	for ( var i = ll; i < ul; i++) {
		try
		{
			
			if(i<employee_id.length)
			{
				
				if(soc==0)
				{
					 society=society_name[i];
					 //alert(society);
					 var s="";
					 if(society=="null")
						 s="Society Name Not Updated";
					 else
						 s=society;
					 
						var row=document.createElement("tr");
					
					   var td1=document.createElement("td");				   
			           var serial=document.createTextNode(s);
			           td1.appendChild(serial);
			           td1.setAttribute("align", "left");		
			           td1.setAttribute("id", "soci_"+i);		
			           td1.setAttribute("colspan", "5");
			           
			           row.appendChild(td1);
			           itemcombo.appendChild(row);
			           soc=parseInt(soc)+1;
			           document.getElementById("soci_"+i).style.color='#8B008B';
                       document.getElementById("soci_"+i).style.fontSize="25px";
				}
				
				if(society!=society_name[i])
				{
					 society=society_name[i];
					// alert(society);
					 var s="";
					 if(society=="null")
						 s="Society Name Not Updated";
					 else
						 s=society;
					 
						var row=document.createElement("tr");
					
					   var td1=document.createElement("td");				   
			           var serial=document.createTextNode(s);
			           td1.appendChild(serial);
			           td1.setAttribute("align", "left");		
			           td1.setAttribute("id", "soci_"+i);		
			           td1.setAttribute("colspan", "5");
			           
			           row.appendChild(td1);
			           itemcombo.appendChild(row);
			           soc=parseInt(soc)+1;
			           document.getElementById("soci_"+i).style.color='#8B008B';
                       document.getElementById("soci_"+i).style.fontSize="25px";
				}
				
					var seq=0;
					seq=parseInt(i)+1;
					var row=document.createElement("tr");
				
				   var td1=document.createElement("td");				   
		           var serial=document.createTextNode(seq);
		           td1.appendChild(serial);
		           td1.setAttribute("align", "center");		     
		           row.appendChild(td1);
		           
		           var td2=document.createElement("td");
		           var emp_na=document.createTextNode(employee_id[i]);
		           td2.appendChild(emp_na);
		           td2.setAttribute("align", "left");
		           row.appendChild(td2);
		           
		           var td2=document.createElement("td");
		           var emp_na=document.createTextNode(employee_name[i]);
		           td2.appendChild(emp_na);
		           td2.setAttribute("align", "left");
		           row.appendChild(td2);
		           
		           var td2=document.createElement("td");
		           var emp_na=document.createTextNode(designation[i]);
		           td2.appendChild(emp_na);
		           td2.setAttribute("align", "left");
		           row.appendChild(td2);
		           		           
		           var td2=document.createElement("td");
		           var emp_na=document.createElement("input");
		           emp_na.setAttribute("name", "pay_val_"+i);
		           emp_na.setAttribute("id", "pay_val_"+i);
		           emp_na.setAttribute("onblur", 'society_total('+i+')');
		           emp_na.setAttribute("value",pay_value[i]);
		           td2.appendChild(emp_na);
		           td2.setAttribute("align", "left");
		           row.appendChild(td2);
		           
		           itemcombo.appendChild(row);
			}
			
			
		}
		catch(e)
		{
		}
		
		
		
	}
	
		}
		
		else{
			 var iframe=document.getElementById("san_emp");
	         iframe.focus();
			 if(navigator.appName.indexOf('Microsoft')!=-1)
	             iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
	         else
	             iframe.innerText="There is No Date to Display";
	         iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
		}
		
		
		
		
		
		
}

function callServer()
{
	document.getElementById('pop1').style.display='block';
	document.getElementById("Cmdupdate").disabled=true;
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var pay_process_id=document.getElementById("pro_id").value;
	surl="";
	for(var m=0;m<employee_id.length;m++)
	{
		surl=surl+"&employee_id="+employee_id[m]+"&pay_value="+pay_value[m];
	}
	var url="../../../../Hrm_Pay_Emp_coop_soc_upload?command=update&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	url=url+"&pay_group_id="+pay_group_id+"&syear="+syear+"&smonth="+smonth+"&pay_process_id="+pay_process_id+surl;
	//alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	processResponse(req);
	    };
	    req.send(null);
	
}
function society_total(val)
{
	pay_value[val]=document.getElementById("pay_val_"+val).value;
	
	total=0;
	for(var k=0;k<pay_value.length;k++)
		
	{
		total=parseInt(total)+parseInt(pay_value[k]);
	}
	document.getElementById("total_soc").value=total;
}
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              if(command=="processid"){
	            	  loadProcess(baseresponse);
	              }
	              if(command=="update"){
	            	 var flag= baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	 if(flag=='success')
	            	 {
	            		 
	            		 //document.write("<html><body><table><tr class='tdH'><td height='20px'></td></tr><tr><td> Successfully Update Records....<input type='button' value='EXIT' onclick='javascript:self.close()></input></td></tr></table></body></html>  ");
	            		 
	            		 document.getElementById('pop1').style.display='none';
	            		 self.location='hrm_pay_soc_upload_result.jsp';
	            		 document.getElementById("Cmdupdate").disabled=false;
	            	 }
	            	 else
	            	 {
	            		 alert("Server ERROR");
	            		 document.getElementById('pop1').style.display='none';
	            		 document.getElementById("Cmdupdate").disabled=false;
	            	 }
	              }
		}
	}
}