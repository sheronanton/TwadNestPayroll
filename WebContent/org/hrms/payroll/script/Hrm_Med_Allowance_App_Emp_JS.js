var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var employee_id=new Array(); 
var employee_name=new Array();
var emp_designation=new Array();
var medical=new Array();
var sno=new Array();
var process_id=new Array();
var PROCESS="";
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

function getsubgroup_new(){
	document.getElementById("pay_subgroup_id").selectedIndex=0;	
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }

    var len=employee_id.length;
    for(var i=0;i<=len;i++){
    	employee_id.splice(0,1);
    	medical.splice(0,1);
       	employee_name.splice(0,1);
    	emp_designation.splice(0,1);
    	sno.splice(0,1);
    	process_id.splice(0,1);
    	//alert(employee_id);
    	
    }
    PROCESS="";
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;

    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;

	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponsenew(req);
	    };
	    req.send(null);
}

//GET Employee from database

function getEmployeenew(){
	document.getElementById("CmdAdd").disabled=false;
	document.getElementById("CmdValidate").disabled=false;
	PROCESS="";
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }

    document.getElementById("date_effect").value="";
    var len=employee_id.length;
    for(var i=0;i<=len;i++){
    	employee_id.splice(0,1);
    	medical.splice(0,1);
       	employee_name.splice(0,1);
    	emp_designation.splice(0,1);
    	sno.splice(0,1);
    	process_id.splice(0,1);
    	//alert(employee_id);
    	
    }
  //  alert(process_id[0]);
	
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	

var url="../../../../Hrm_Med_Allowance_App_Emp_Serv?command=getEmployee&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&pay_subgroup_id="+pay_subgroup_id;

	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	processResponsenew(req);
	    
	    };
	    req.send(null);
}

function processResponsenew(req)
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
	            	    	clear_data();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	        
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");	   
	            	    	clear_data();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	             
	              else if(command=="getsubgroup"){
	            	  loadsubgroupnew(baseresponse);
	              }
	             
	       
	              else if(command=="getRecords"){
	            	
	            	  setRecords(baseresponse);getdetails
	              }
	              else if(command=="getEmployee"){
		            	
	            	  loadEmployeenew(baseresponse);
	              }
	              else if(command=="getdetails"){
		            	
	            	  loadDetailsnew(baseresponse);
	              }
		}
	}
}


function loadsubgroupnew(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("pay_subgroup_id");
         for(var i=0;i<count.length;i++)
         {
        	 
            var sub_id=baseresponse.getElementsByTagName("sub_id")[i].firstChild.nodeValue;
            var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(sub_desc);
            opt.setAttribute("value",sub_id);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
         
    }

}

function viewResponse(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)
        {   response=req.responseXML.getElementsByTagName("response")[0];
        loadEmployee(response);
				
            
            statusflag=true;
          
        }
    }
}

function getmedallowance(val){
	var check="med_allow_"+val;
	if(document.getElementById(check).checked==true)
		medical[val]='Y';
	else
		medical[val]='N';
	
}

function loadDetailsnew(baseresponse){
	var len = baseresponse.getElementsByTagName("count").length;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success'){
	
		for(var j=0;j<len;j++)
	    {
			
		
	 var emp=baseresponse.getElementsByTagName("EMPLOYEE_ID")[j].firstChild.nodeValue;
     var med_allowance=baseresponse.getElementsByTagName("med_allowance")[j].firstChild.nodeValue;
     var EFFECT_FROM=baseresponse.getElementsByTagName("EFFECT_FROM")[j].firstChild.nodeValue;
     var  PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[j].firstChild.nodeValue;
     document.getElementById("date_effect").value=EFFECT_FROM;
     process_id[j]=PROCESS_FLOW_ID;
     PROCESS=PROCESS_FLOW_ID;
     for(var i=0;i<employee_id.length;i++)
     {
    	 if(employee_id[i]==emp){		 
  	      
  	       medical[i]="Y";      
    		 
    	 }
    	 
     }
    
	}
		
		
	}
	else{
		for(var i=0;i<employee_id.length;i++){
			 medical[i]="Y";      
		}
	}
	changepagesize();
}

function loadEmployeenew(baseresponse){
	var len = baseresponse.getElementsByTagName("count").length;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success'){
		PROCESS="";
	    var lenth=employee_id.length;
	    for(var i=0;i<=lenth;i++){
	    	employee_id.splice(0,1);
	    	medical.splice(0,1);
	       	employee_name.splice(0,1);
	    	emp_designation.splice(0,1);
	    	sno.splice(0,1);
	    	process_id.splice(0,1);
	    	//alert(employee_id);
	    	
	    }
		
	for(var j=0;j<len;j++)
    {
		 
		   
		   // alert(j);
		 var emp=baseresponse.getElementsByTagName("EMPLOYEE_ID")[j].firstChild.nodeValue;
       var emp_name=baseresponse.getElementsByTagName("emp_name")[j].firstChild.nodeValue;
       var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[j].firstChild.nodeValue;
      
	       employee_id[j]=emp;
	       employee_name[j]=emp_name;
	       emp_designation[j]=DESIGNATION;
	       medical[j]="N";      
	       sno[j]=j+1;
	      // process_id[j]=PROCESS_FLOW_ID;
	  	 //alert(employee_id[j]+"    :"+"J="+j);
    }
	//changepagesize();

	getDetails();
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
function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = employee_id.length;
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
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }
	var len = employee_id.length;
	
		//if(flag=='success'){
			
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	
	 
	for ( var i = ll; i < ul; i++) {


		try{

			//if(basic_payvalue[i]>0){
			//alert(i);
			/// alert(employee_id[i]);
			// alert(sno[i]);
			 
				var itemcombo=document.getElementById("san_emp");    	 
//alert("i="+i);

//alert("employee_id="+employee_id.length);
        if(employee_id.length>i){
        	
        	
        	// alert("After="+employee_id[i]+"="+medical[i]);
           var row=document.createElement("tr");
           
           
           var td1=document.createElement("td");
           var serial=document.createTextNode(sno[i]);
           td1.appendChild(serial);
           td1.setAttribute("align", "center");
           td1.setAttribute("id", sno[i]);
           row.appendChild(td1);
         //  alert(employee_name[i]);
           
           var td1=document.createElement("td");
           var emp_id=document.createTextNode(employee_id[i]);
           td1.appendChild(emp_id);
           td1.setAttribute("align", "center");
           td1.setAttribute("id", employee_id[i]);
           row.appendChild(td1);
          // alert(employee_name[i]);
           var td2=document.createElement("td");
           var emp_na=document.createTextNode(employee_name[i]);
           td2.appendChild(emp_na);
           td2.setAttribute("align", "left");
           row.appendChild(td2);
          // alert(employee_name[i]);
           var td3=document.createElement("td");
           var design=document.createTextNode(emp_designation[i]);
           td3.appendChild(design);
           td3.setAttribute("align", "left");
           row.appendChild(td3);
          // alert(employee_name[i]);
           var td4=document.createElement("td");
           var y=document.createElement("input");
           y.setAttribute("type", "checkbox");
           y.setAttribute("name", "med_allow_"+i);
           y.setAttribute("id", "med_allow_"+i);
           if(medical[i]=="Y")
           y.setAttribute("checked", true);
          if(PROCESS=="FR")
        	  y.setAttribute("disabled", true);
           y.setAttribute("onclick", 'getmedallowance('+i+')');
           td4.appendChild(y);
          td4.setAttribute("align", "center");
           row.appendChild(td4);	
          // alert(employee_name[i]);
          
           itemcombo.appendChild(row);
           
        //  alert(employee_id[i]);
        }
           
			}
		//}
		catch(e){
			//getRecords_new();
		}
        }
	
	
//}
	
		
//
//
//		if(inc2==0){
//			//getRecords_new();
//		}
//		else{
//		//	payvalue();
//
//		}
		

if(PROCESS=="FR"){
	document.getElementById("CmdAdd").disabled=true;
	document.getElementById("CmdValidate").disabled=true;
}
else
{
	document.getElementById("CmdAdd").disabled=false;
	document.getElementById("CmdValidate").disabled=false;
}
	

}

function vali(){
	if(document.getElementById("cmbAcc_UnitCode").value=="" || document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code");
		return false;
	}
	if(document.getElementById("cmbOffice_code").value=="" || document.getElementById("cmbOffice_code").length==0){
		alert("Enter Accounting Office Code");
		return false;
	}
	else if(document.getElementById("pay_subgroup_id").value=="" || document.getElementById("pay_subgroup_id").selectedIndex==0){
		alert("Select Paybill Sub Group");
		return false;
	}
	else if(document.getElementById("date_effect").value=="" || document.getElementById("date_effect").length==0){
		alert("Enter Effect From Date");
		return false;
	}
	
	else 
		return true;
}
function call(cmd){
	var val=vali();
	if(val==true){
	var id_val=0;
	

	var effect_date=document.getElementById("date_effect").value;
	tbody=document.getElementById("san_emp");
	var row_len=tbody.rows.length;
	row_len=parseInt(row_len);

	var emp_id="";
	var surl="";
	for(var i=0;i<employee_id.length;i++){	 
		surl=surl+"&medical_all="+medical[i];
			//if(medical[i]=="Y"){
				surl=surl+"&emp_id="+employee_id[i];
				
		//	}
			
	}
if(employee_id.length==0){
	alert("There is No Date to Display");
}
else{
	var url="../../../../Hrm_Med_Allowance_App_Emp_Serv?command="+cmd+"&effect_date="+effect_date+surl;

		 var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	processResponsenew(req);
		    };
		    req.send(null);
		    
		   // alert(url);
	}
	}
}
function getDetails(){
	document.getElementById("CmdAdd").disabled=false;
	document.getElementById("CmdValidate").disabled=false;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	
	PROCESS="";
var url="../../../../Hrm_Med_Allowance_App_Emp_Serv?command=getdetails&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&pay_subgroup_id="+pay_subgroup_id;

	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	processResponsenew(req);
	    
	    };
	    req.send(null);
}
function clear_data(){
	PROCESS="";
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }
    document.getElementById("date_effect").value="";
    var lenth=employee_id.length;
    for(var i=0;i<=lenth;i++){
    	employee_id.splice(0,1);
    	medical.splice(0,1);
       	employee_name.splice(0,1);
    	emp_designation.splice(0,1);
    	sno.splice(0,1);
    	process_id.splice(0,1);
    	//alert(employee_id);
    	
    }
    document.getElementById("pay_subgroup_id").value="";
   // alert(employee_id.length);
}