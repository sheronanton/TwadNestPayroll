//alert("welcome");
//var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response, baseresponse;
var pagesize = 10;
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
var SCHEME_NO="";
var empId=new Array();
var Desig=new Array();
var Schem_id=new Array();
var emp_cat=new Array();
var From_date=new Array();
var To_date=new Array();
var Vech_no=new Array();
var schno=new Array();
var Rem=new Array();
var desig_id=new Array();
var emp_name=new Array();

function getTransport(){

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

function LoadingEvent()
{
	 var dt=new Date();
	 var year=dt.getFullYear();
	
	 document.getElementById("pro_year").value=year;
	 loadMonth();
	 
}

function loadMonth()
{
	
	var sales_year=document.Hrm_Pay_Arrear_Sanction_Updation.pro_year.value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=month-1;i>=0;i--)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    document.getElementById("supp_type").selectedIndex=0;
//    document.getElementById("supp").style.display='none';
   
}

/*function loadMonthda()
{
	    document.getElementById("cmdupdate").disabled = true;
	   // document.getElementById("cmdupdate").style.display='none';
	
	var sales_year=document.Hrm_Pay_Arrear_Sanction_Updation.pro_year.value;
	var length=sales_year.length;
//	alert(length);
	if(length!=4)
		alert("Check it your Year ");
	
	var bbdate=document.getElementById("bpno").value;
//	alert(bbdate);
	var dates=new Array();
	dates=bbdate.split('/');
	year=dates[2];
	month=dates[1];
	month=parseInt(month);
    var dt=new Date();
    var year1=dt.getFullYear();
    var month1=dt.getMonth();
    month1=month1+1;
   // var sales_year=document.func_as_pay_ele_form.pro_year.value;
     var sales_month=document.getElementById("smonth");
//    if(sales_year!=year){
//    	       month=12;
//    	    
//    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
//    for(i=month;i>=0;i--)
//    {
//   alert(month);
   if(parseInt(year)==parseInt(year1))
   {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month-1]);
        
        opt.setAttribute("value",month);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        
        if((month+1)==month)
        {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[month]);
        
        opt.setAttribute("value",month+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
        }
   }
       
//    }
    document.getElementById("supp_type").selectedIndex=0;
   // document.getElementById("cmdupdate").disabled = true;
   // document.getElementById("cmdupdate").style.display='none';
   
}*/

function take_year()
{
	var yr=document.getElementById('pro_year').value;
	 var dt=new Date();
	 var year=dt.getFullYear();
	 if(yr=="")
	 {
		 alert("Please Enter Year");
		 document.getElementById('pro_year').focus();
		 document.getElementById('smonth').selectedIndex=0;
		 return false;

	 }
	 else if((yr<1960) || (yr>year))
	 {
		 alert("Please Enter Valid year");
		 document.getElementById('pro_year').value="";
		 document.getElementById('smonth').selectedIndex=0;
		 return false;
	 }
	 getStatusId1();
}






function getsuplementTYPE(){
	var type=document.getElementById("pay_bill_type").value;

	if(type=="SUP"){
		
//		document.getElementById("supp").style.display='';
		document.getElementById("supp_type").selectedIndex=0;
	}
	else{
//		document.getElementById("supp").style.display='none';
		document.getElementById("supp_type").selectedIndex=0;
		
	}
	document.getElementById('proc_des').value="";
	document.getElementById('pro_id').value="";
	document.getElementById("supp_type").selectedIndex=0;
	document.getElementById("cmdsubmit").disabled=false;
	try{
		document.getElementById('stat').value="";
		document.getElementById('pro_ent_date').value="";
	}
	catch(e){
		
	}
	//Load_Name();
}


//

//
//





function clear_data(){

	document.getElementById("smonth").selectedIndex=0;

	document.getElementById("pay_bill_type").selectedIndex=0;
	
	clear_next();

}
function clear_next(){
	document.getElementById("pay_bill_type").selectedIndex=0;
	document.getElementById("supp_type").value="";
	clear_nexts();
}
function clear_nexts(){
	document.getElementById('proc_des').value="";
	document.getElementById('pro_id').value="";
	document.getElementById("supp_type").selectedIndex=0;
	document.getElementById("cmdsubmit").disabled=false;
	try{
		document.getElementById('stat').value="";
		document.getElementById('pro_ent_date').value="";
	}
	catch(e){
		
	}
}

function newResponse(req)
{
	
	document.getElementById("Scheme_name").innerHTML="";
	
	if(req.readyState==4)
	{
		
		if(req.status==200)
		{		
				
			
		//alert(req.responseText);
			       baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              if(command=="getvalue")
	            	  {
	            	  
	            	 if(flag="SUCCESS")
	              	{
	              		
	              		var count=baseresponse.getElementsByTagName("count").length;
	              		
	              		var itemcombo=document.getElementById("Scheme_name");
	              		for(var i=0;i<count;i++)
	              		{
	              			
	              		var SCH_SNO=baseresponse.getElementsByTagName("SCH_SNO")[i].firstChild.nodeValue;
	              		var SCH_NAME=baseresponse.getElementsByTagName("SCH_NAME")[i].firstChild.nodeValue;
	              		
	            		var opt =document.createElement("option"); 
	                    var text=document.createTextNode(SCH_NAME);
	                    opt.setAttribute("value",SCH_SNO);
	                    opt.appendChild(text);
	                    itemcombo.appendChild(opt); 
	                
	                    
	                   
	                    
	              		}
	                    
	              		document.getElementById("Scheme_name").value=SCHEME_NO;

	              	}
	              	
	            	  }
	            	 else if(command=="getEmployee"){
	              		
	              		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	          			if(flag=='success'){
	          			
	          				employee_id= baseresponse.getElementsByTagName("employee_id")[0].firstChild.nodeValue;
	          				empname= baseresponse.getElementsByTagName("empname")[0].firstChild.nodeValue;
	          				DESIGNATION= baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	          				DESIGNATION_ID= baseresponse.getElementsByTagName("DESIGNATION_ID")[0].firstChild.nodeValue;
	          				document.getElementById("Emp_name").value=empname;
	          				document.getElementById("Emp_Desig").value=DESIGNATION;
	          			
	          				if(DESIGNATION_ID == "59")
	          					{
	          				  
	          					var tableRow = document.getElementById('vec');
	          					tableRow.style.display = '';
	          					
	          					}
	          				else
	          					{
	        				
	          					var tableRow = document.getElementById('vec');
	          					tableRow.style.display = 'none';
	          					}
	          				
	          				getvalue();
	          			}
	          		}
	            	 
	            	/* else if(command == "Datas")
	            	 {newResponse
	            		
	            		 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		          		
	            		 if(flag=='success')
		          			{
	            			 var count=baseresponse.getElementsByTagName("count").length;
		          			// alert("count is------>"+count);
		            		  var tbody =document.getElementById("grid");
		            		 
		            		  for(i=0;i<count;i++)
		            		  {
		          				var FROM_DATE= baseresponse.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
		          			    var	TO_DATE= baseresponse.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
		          			
		          			 // alert("from date is->"+FROM_DATE);
		          			// alert("TO_DATE date is->"+TO_DATE);
		          			   var seq = 0;
		          			  var tr = document.createElement("TR");
		          			var td = document.createElement("TD");
		          	        tr.id = seq;
		          	      var anc = document.createElement("A");
		            			
		            			
		          			  /*var td=document.createElement("td");
		            			td.innerHTML=FROM_DATE;
		            			tbody.appendChild(td);
		            			
		          	 
		            			 var url = "javascript:loadvaluess('" + seq + "')";
		            	            anc.href = url;
		            	            var edit = document.createTextNode("Edit");
		            	            anc.appendChild(edit);
		            	            td.appendChild(anc);
		            	            tbody.appendChild(td);
		            			
		            			
		            			var td=document.createElement("td");
		            			td.innerHTML=FROM_DATE;
		            			tbody.appendChild(td);
		            			
		            			var td=document.createElement("td");
		            			td.innerHTML=TO_DATE;
		            			tbody.appendChild(td);
		            		  }
		          			}
	            	 }*/
	            	/* else if(command == "getvalees")
	            	 {
	            		// alert("inside getvaluess");
	            		 var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            		 //alert("flag is->"+flag);
	            		 if(flag=='success')
	            		 {
	            			 //alert("inside  success->");
	            			 var FROM_DATE= baseresponse.getElementsByTagName("FROM_DATE")[0].firstChild.nodeValue;
		          			    var	TO_DATE= baseresponse.getElementsByTagName("TO_DATE")[0].firstChild.nodeValue;
		          			  var	SCH_SNO= baseresponse.getElementsByTagName("SCH_SNO")[0].firstChild.nodeValue;
		          			var	REMARKS= baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		          			var	VEHICLE_NO= baseresponse.getElementsByTagName("VEHICLE_NO")[0].firstChild.nodeValue;
		          			    
		          			    document.getElementById("date_from_date").value=FROM_DATE;
		          			  document.getElementById("date_to").value=TO_DATE;
		          			document.getElementById("Remarks").value=REMARKS;
		          			document.getElementById("Scheme_name").value=SCH_SNO;
		          			document.getElementById("Vec_no").value=VEHICLE_NO;
	            		 }
	            	 }*/
		}
	
}
	
}

/*function loadvaluess()
{
	//var txtEmployeeid=document.getElementById("Emp_id").value;	
	var office=document.getElementById("cmbOffice_code").value;
	var url="../../../../emp_Scheme_Assoc_Details?command=getvalees&office="+office;
	//alert("url is->"+url);
	var req=getTransport();
     req.open("POST",url,true);
    
     req.onreadystatechange=function()
     {
  	  
  	   newResponse(req);
  	   
     };
     req.send(null);

}*/







function met_new(){

	if(document.getElementById("Emp_id").value=="" || document.getElementById("Emp_id").length==0)
	{
		
		alert("Enter Employee Id");
		javascript:location.reload(true);
	}
	else
	{
		var txtEmployeeid=document.getElementById("Emp_id").value;	
		var office=document.getElementById("cmbOffice_code").value;	
	
		
		
		  var url="../../../../emp_Scheme_Assoc_Details?command=getemployee&txtEmployeeid="+txtEmployeeid+"&office="+office;
	     // alert(url);
	      
		   var req=getTransport();
	       req.open("POST",url,true);
	      
	       req.onreadystatechange=function()
	       {
	    	  
	    	   newResponse(req);
	    	   
	       };
	       req.send(null);
	}
	
}

function getvalue()
{
//alert("hai");
	var scheme_cate=document.getElementById("scheme_cate").value;
	var off_id=document.getElementById("off_id").value;
	url="../../../../emp_Scheme_Assoc_Details?command=getvalue&scheme_cate="+scheme_cate+"&off_id="+off_id;
   //alert(url);
   var req=getTransport();
   req.open("POST",url,true);
 
   req.onreadystatechange=function()
   {
	   newResponse(req);
	   
   };
   req.send(null);
}

/*function Datas()
{
//alert("inside datas function");
//	var scheme_cate=document.getElementById("scheme_cate").value;
	var off_id=document.getElementById("off_id").value;
	url="../../../../emp_Scheme_Assoc_Details?command=Datas&off_id="+off_id;
   //alert(url);
   var req=getTransport();
   req.open("POST",url,true);
 
   req.onreadystatechange=function()
   {
	   newResponse(req);
	   
   };
   req.send(null);
}*/


function clear1() {

	location.reload(true);	

}

function check_null()
{
	var ret=true;
	if(document.Hrm_Pay_Arrear_Sanction_Updation.pro_year.value=="")
	{
		alert("Enter Process Year!");
		ret=false;
	}
	else if(document.Hrm_Pay_Arrear_Sanction_Updation.smonth.selectedIndex==0)
	{
		alert("Choose Process Month !");
		ret=false;
	}
	
	else if(document.Hrm_Pay_Arrear_Sanction_Updation.off_id.value=="")
	{
		alert("Enter Office ID!");
		ret=false;
	}
	
	else if(document.Hrm_Pay_Arrear_Sanction_Updation.proc_des.value=="")
	{
		alert("Enter Pay Process Description");
		ret=false;
	}
	
		else
			ret=true;
	
	
	return ret;


}
function Insert()
{
	
	var val=validation();
	if(val==true)
	{        
		var off_id=document.getElementById("off_id").value;
		var emp_id=document.getElementById("Emp_id").value;
		var date_from_date=document.getElementById("date_from_date").value;
		var date_to=document.getElementById("date_to").value;
		var scheme_cate=document.getElementById("scheme_cate").value;
		var Vec_no=document.getElementById("Vec_no").value;
		var Remarks=document.getElementById("Remarks").value;
		if(document.getElementById("reg1").checked==true)
			{
			
		var reg=document.getElementById("reg1").value;
			}else
				{
			var reg=	document.getElementById("regs").value;
				}
		var Scheme_name=document.getElementById("Scheme_name").value;
		

		url = "../../../../emp_Scheme_Assoc_Details?command=Add&off_id="+off_id+"&emp_id="
			+ emp_id + "&date_from_date=" + date_from_date+ "&date_to=" + date_to+ "&scheme_cate=" + scheme_cate+ "&Vec_no=" + Vec_no+ "&Remarks=" + Remarks+"&reg="+reg+"&Scheme_name="+Scheme_name;	
		 
		//alert(url);
	    
		var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	
	    	if(req.readyState==4)
	    	{
	    		
	    		if(req.status==200)
	    		{
	    		
	    			 baseresponse=req.responseXML.getElementsByTagName("response")[0];
	    			
	    			 command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	    			
		            if(command=="Add")
		              {		            	  
		            	   flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  if(flag=="success")
		            	  {
		            		    alert("Successfully insert Record");
		            		    location.reload(true);
		            		    document.getElementById("Emp_id").value="";
		            		    document.getElementById("date_from_date").value="";
		            		    document.getElementById("date_to").value="";
		            			document.getElementById("scheme_cate").value="";
		            			document.getElementById("Scheme_name").value="";
		            			document.getElementById("Vec_no").value="";
		            			document.getElementById("Remarks").value="";
		            			document.getElementById("Emp_name").value="";
		            			document.getElementById("Emp_Desig").value="";
		            			GetDetails();
		            	  }
		              }	    			
	    		}
	    		
	    	}
	    };
	    req.send(null); 
	    
	    


	}
	} 
	

function Update()
{
	
	var val=validation();
	if(val==true)
	{        
		var off_id=document.getElementById("off_id").value;
		var emp_id=document.getElementById("Emp_id").value;
		var date_from_date=document.getElementById("date_from_date").value;
		var date_to=document.getElementById("date_to").value;
		var scheme_cate=document.getElementById("scheme_cate").value;
		var Vec_no=document.getElementById("Vec_no").value;
		var Remarks=document.getElementById("Remarks").value;
		if(document.getElementById("reg1").checked==true)
			{
			
		var reg=document.getElementById("reg1").value;
			}else
				{
			var reg=	document.getElementById("regs").value;
				}
		var Scheme_name=document.getElementById("Scheme_name").value;
		

		url = "../../../../emp_Scheme_Assoc_Details?command=Update&off_id="+off_id+"&emp_id="
			+ emp_id + "&date_from_date=" + date_from_date+ "&date_to=" + date_to+ "&scheme_cate=" + scheme_cate+ "&Vec_no=" + Vec_no+ "&Remarks=" + Remarks+"&reg="+reg+"&Scheme_name="+Scheme_name;	
		 
		//alert(url);
	    
		var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	
	    	if(req.readyState==4)
	    	{
	    		
	    		if(req.status==200)
	    		{
	    		
	    			 baseresponse=req.responseXML.getElementsByTagName("response")[0];
	    			
	    			 command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	    			
		            if(command=="Update")
		              {		            	  
		            	   flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		            	  if(flag=="success")
		            	  {
		            		    alert("Updated Successfully");
		            		  
		            		    document.getElementById("Emp_id").value="";
		            		    document.getElementById("date_from_date").value="";
		            		    document.getElementById("date_to").value="";
		            			document.getElementById("scheme_cate").value="";
		            			document.getElementById("Scheme_name").innerHTML="";
		            			//document.getElementById("Scheme_name").value="";
		            			document.getElementById("Vec_no").value="";
		            			document.getElementById("Remarks").value="";
		            			document.getElementById("Emp_name").value="";
		            			document.getElementById("Emp_Desig").value="";
		            			GetDetails();
		            		 location.reload(true);
		            	  }
		              }	    			
	    		}
	    		
	    	}
	    };
	    req.send(null); 
	    
	    


	}
	} 
function deletion()
{
	var off_id=document.getElementById("off_id").value;
	var emp_id=document.getElementById("Emp_id").value;
	url = "../../../../emp_Scheme_Assoc_Details?command=deletion&off_id="+off_id+"&emp_id="
	+ emp_id;
 
//alert(url);

var req=getTransport();
req.open("POST",url,true);
req.onreadystatechange=function()
{
	
	if(req.readyState==4)
	{
		
		if(req.status==200)
		{
		
			 baseresponse=req.responseXML.getElementsByTagName("response")[0];
			
			 command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
			
            if(command=="deletion")
              {		            	  
            	   flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
            	  if(flag=="success")
            	  {
            		    alert("deleted Successfully");
            		  
            		    document.getElementById("Emp_id").value="";
            		    document.getElementById("date_from_date").value="";
            		    document.getElementById("date_to").value="";
            			document.getElementById("scheme_cate").value="";
            			document.getElementById("Scheme_name").innerHTML="";
            			//document.getElementById("Scheme_name").value="";
            			document.getElementById("Vec_no").value="";
            			document.getElementById("Remarks").value="";
            			document.getElementById("Emp_name").value="";
            			document.getElementById("Emp_Desig").value="";
            			 location.reload(true);
            			GetDetails();
            	  }
              }	    			
		}
		
	}
};
req.send(null); 





}

function validation()

{
	
	if(document.getElementById("Emp_id").value=="")
	{
		alert("Enter Employee Id");
		document.getElementById('Emp_id').focus();
		return false;
	}
	/*else if(document.double_wages.regs[0].checked==false &&document.double_wages.regs[1].checked==false)
	{
			alert("Select Yes  or No  ");
			return false;
	}*/
	
	else if(document.getElementById("scheme_cate").value=="")
	{
		alert("Please Choose Scheme Category");
		document.getElementById('scheme_cate').focus();
		return false;
	}
	else if(document.getElementById("Scheme_name").value=="")
	{
		alert("Please Choose Scheme Name");
		document.getElementById('Scheme_name').focus();
		return false;
	}
	else if(document.getElementById("date_from_date").value=="")
	{
		alert("Enter  Effective From Date");
		document.getElementById('date_from_date').focus();
		return false;
	}
	else if(document.getElementById("date_to").value=="")
	{
		alert("Enter Effective To Date");
		document.getElementById('date_to').focus();
		return false;
	}
	else
	return true;
}


function GetDetails()
{
	var off_id=document.getElementById("off_id").value;
	//var des=document.getElementById("tb").innerHTML="";

	url="../../../../emp_Scheme_Assoc_Details?command=GetDetails&off_id="+off_id;
	//alert(url);
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
    	viewResponse(req);
    	
    };
    	
	          
    req.send(null); 
}
function viewResponse(req)
{
	if(req.readyState==4)
{
	if(req.status==200)
	{
		//alert(req.responseText);
		 baseresponse=req.responseXML.getElementsByTagName("response")[0];
		
        command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
          changepagesize();
          changepage();
	}
}
}
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len=baseresponse.getElementsByTagName("count").length;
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

	var tlist = document.getElementById("grid");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	
	
	if(baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue=="success")
		{
	
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) {
	
		
		var EMPLOYEE_ID=baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		
		var FROM_DATE=baseresponse.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
	  var TO_DATE=baseresponse.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
	  var SCH_SNO=baseresponse.getElementsByTagName("SCH_SNO")[i].firstChild.nodeValue;
	  var REMARKS=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	  var VEHICLE_NO=baseresponse.getElementsByTagName("VEHICLE_NO")[i].firstChild.nodeValue;
	  var SCHEME_CATEGORY=baseresponse.getElementsByTagName("SCHEME_CATEGORY")[i].firstChild.nodeValue;
	  var EMPLOYEE_CATEGORY=baseresponse.getElementsByTagName("EMPLOYEE_CATEGORY")[i].firstChild.nodeValue;
	  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;
	  var empname=baseresponse.getElementsByTagName("empname")[i].firstChild.nodeValue;
	 var DESIGNATION_ID=baseresponse.getElementsByTagName("DESIGNATION_ID")[i].firstChild.nodeValue;
	  
	 

	  
	  
	  empId[i]=EMPLOYEE_ID;
	  Desig[i]=DESIGNATION;
	  desig_id[i]=DESIGNATION_ID;
	  emp_name[i]=empname;
	  Schem_id[i]=SCHEME_CATEGORY;
	  emp_cat[i]=EMPLOYEE_CATEGORY;
	  From_date[i]=FROM_DATE;
	  To_date[i]=TO_DATE;
	  Vech_no[i]=VEHICLE_NO;
		 schno[i]=SCH_SNO;
		 Rem[i]=REMARKS;
		 
		 SCHEME_NO=SCH_SNO;

        /* if(EMPLOYEE_CATEGORY=="reg")
                        document.getElementById("regs").checked=true;
                        else
                                document.getElementById("reg1").checked=true;*/
         
	  
	 var tr=document.createElement("TR");
	 var td=document.createElement("TD");
	 tr.id=seq;
	 
	 var anc=document.createElement("A");
	 var url="javascript:loadvalue('"+ i + "')";
	 anc.href=url;
	 var edit=document.createTextNode("EDIT");
	 anc.appendChild(edit);
	 td.appendChild(anc);
	 tr.appendChild(td);
	
	 var td=document.createElement("td");
     var EMPLOYEE_ID=document.createTextNode(EMPLOYEE_ID);
     td.appendChild(EMPLOYEE_ID);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          
    
     var td=document.createElement("td");
     var empname=document.createTextNode(empname);
     td.appendChild(empname);
     td.setAttribute("align", "center");
    // td.setAttribute("style", "display:none");
     tr.appendChild(td);
     
     var td=document.createElement("td");
     var DESIGNATION=document.createTextNode(DESIGNATION);
     td.appendChild(DESIGNATION);
     td.setAttribute("align", "center");                
     tr.appendChild(td);  
     
    
    
     var td=document.createElement("td");
     var EMPLOYEE_CATEGORY=document.createTextNode(EMPLOYEE_CATEGORY);
     td.appendChild(EMPLOYEE_CATEGORY);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          
    
     var td=document.createElement("td");
     var SCHEME_CATEGORY=document.createTextNode(SCHEME_CATEGORY);
     td.appendChild(SCHEME_CATEGORY);
     td.setAttribute("align", "center"); 
     td.setAttribute("style", "display:none");
     tr.appendChild(td);                                          
    
     var td=document.createElement("td");
     var FROM_DATE=document.createTextNode(FROM_DATE);
     td.appendChild(FROM_DATE);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          
    
     
     var td=document.createElement("td");
     var TO_DATE=document.createTextNode(TO_DATE);
     td.appendChild(TO_DATE);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 
    
     var td=document.createElement("td");
     var VEHICLE_NO=document.createTextNode(VEHICLE_NO);
     td.appendChild(VEHICLE_NO);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 
     
     var td=document.createElement("td");
     var REMARKS=document.createTextNode(REMARKS);
     td.appendChild(REMARKS);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 
    
     tlist.appendChild(tr);


    
	 
	 
  }
  }
	
}


function loadvalue(i)
{
//alert(schno[i]);
	document.getElementById("Emp_id").value=empId[i];
	document.getElementById("Emp_Desig").value=Desig[i];
	document.getElementById("scheme_cate").value=Schem_id[i];
	document.getElementById("Scheme_name").value=schno[i];
	document.getElementById("date_from_date").value=From_date[i];
	document.getElementById("date_to").value=To_date[i];
	document.getElementById("Vec_no").value=Vech_no[i];
	document.getElementById("Emp_name").value=emp_name[i];

	
	document.getElementById("Remarks").value=Rem[i];
	
	if(emp_cat[i] == "reg" )
	{
	
		document.getElementById("regs").checked=true;
	}
	
	else 
	{
		
		 document.getElementById("reg1").checked=true;

	}
	      if(desig_id[i]=="59")
	      {
		  
			var tableRow = document.getElementById('vec');
			tableRow.style.display = '';
			
			}
		else
			{
	
			var tableRow = document.getElementById('vec');
			tableRow.style.display = 'none';
			}
	      if(emp_cat[i]=="reg")
              document.getElementById("regs").checked=true;
              else
                      document.getElementById("reg1").checked=true;
	     
  		
	      getvalue();  
	
}
var winemp=null;
function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed) 
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200); 
		winemp.focus();
		return ;
	}
	//   alert('test');     
	winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	winemp.moveTo(250,250);  
	winemp.focus();

}
function met()
{
	
	
	var txtEmployeeid=document.getElementById("Emp_id").value;	
	var office=document.getElementById("cmbOffice_code").value;	

	if(txtEmployeeid=="")
	{
	}else
	{
		var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+txtEmployeeid;
		var req=getTransport();
	    req.open("GET",urlhh,true);
	    req.onreadystatechange=function()
		{
			if(req.readyState==4)
			{
				if(req.status==200)
				{ 
//				alert(req.responseText);
					 response=req.responseXML.getElementsByTagName("response")[0];

					 flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if(flag=="failure")
					{
						clear1();
						alert("Sorry! Employee ID Not Found");

					}
					else if(flag=="Success")
					{
						
						if(document.getElementById("off_id").value==response.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							  var name =response.getElementsByTagName("empn")[0].firstChild.nodeValue;
					
							  var DESIGNATION=response.getElementsByTagName("Designation")[0].firstChild.nodeValue;
							 
							  var DESIG= response.getElementsByTagName("Desig")[0].firstChild.nodeValue;
							
							  document.getElementById("Emp_name").value=name;
							document.getElementById("Emp_Desig").value =DESIGNATION;
							
							if(DESIG == "59")
          					{
          				  
          					var tableRow = document.getElementById('vec');
          					tableRow.style.display = '';
          					
          					}
          				else
          					{
        				
          					var tableRow = document.getElementById('vec');
          					tableRow.style.display = 'none';
          					}
          				
          				getvalue();
						}
						else
						{
							alert("Employee ID not belongs to this Office.");
							clear1();
						}

					}
				}
			}

		};
		req.send(null);
	}

}
function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.frmCurrentPosting.txtSNo.focus();
      return true;
    
    }
    if (unicode!=8 && unicode !=9  )
    {
        if (unicode<48||unicode>57 ) 
            return false; 
    }
 }



function check_regular(type)
{
	if(type=="REG")
		document.getElementById("wce_emp").style.display='none';
	else
		document.getElementById("wce_emp").style.display='';
}