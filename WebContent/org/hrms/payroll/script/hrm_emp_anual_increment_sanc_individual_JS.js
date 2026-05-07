var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var basic_pay_value=0;
var revised_pay_value=0;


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

function get_subgroup(){
	//alert("Hai");
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
    document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";
	document.getElementById("inc_quarter").selectedIndex=0;
	document.getElementById("emp_id").selectedIndex=0;
	document.getElementById("inc_sanc_yes").checked=false;
	document.getElementById("inc_sanc_no").checked=false; 
	
	document.getElementById("emp_name").value="";
	document.getElementById("emp_design").value="";
var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}
function serverResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	             //alert(command);
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	//clear_data();
	            	    	clear_new();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");	  
	            	    	clear_new();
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
	            	  //alert("Hai");
	            	  loadeEmp(baseresponse);
	              }
	              else if(command=="getdetail"){
	            	 // alert("Hai");
	            	  setDetails(baseresponse);
	              }
		}
	}
}
function clear_new(){
	//alert("Hello");
	 var itemcombo=document.getElementById("emp_id");
		var child=itemcombo.childNodes;
	  for(var c=child.length-1;c>1;c--)
	  {
		  itemcombo.removeChild(child[c]);
	  }
	 basic_pay_value=0;
	 revised_pay_value=0;
	document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";
	document.getElementById("eff_from_date").value="";
	document.getElementById("inc_quarter").selectedIndex=0;
	document.getElementById("emp_id").selectedIndex=0;
	document.getElementById("inc_sanc_yes").checked=false;
	document.getElementById("inc_sanc_no").checked=false; 
	document.getElementById("emp_name").value="";
	document.getElementById("emp_design").value="";
	try{
		document.getElementById("basic_pay").innerHTML="";
		document.getElementById("basic_per").innerHTML="";
		document.getElementById("revised").innerHTML="";
		}
		catch(e){
			document.getElementById("basic_pay").innerText="";
			document.getElementById("basic_per").innerText="";
			document.getElementById("revised").innerText="";
		}
}
function validate_details(){
	if(document.getElementById("cmbAcc_UnitCode").value=="" || document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Account Unit Id");
		return false;
	}
	else if(document.getElementById("cmbOffice_code").value=="" || document.getElementById("cmbOffice_code").length==0){
		alert("Enter Office Id");
		return false;
	}

	else if(document.getElementById("pay_subgroup_id").value=="" || document.getElementById("pay_subgroup_id").selectedIndex==0){
		alert("select pay Bill Sub Group  id");
		return false;
	}
	else if(document.getElementById("inc_quarter").value=="" || document.getElementById("inc_quarter").selectedIndex==0){
		alert("select increment Quarter");
		return false;
	}
	else if(document.getElementById("inc_quarter").value=="" || document.getElementById("inc_quarter").selectedIndex==0){
		alert("select increment Quarter");
		return false;
	}
	else if(document.getElementById("emp_id").value=="" || document.getElementById("emp_id").selectedIndex==0){
		alert("Select Employee Id");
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
function insertRecords(cmd){
	var val=validate_details();
	if(val==true)
	{
	var inc_sanc="";
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	var inc_quarter=document.getElementById("inc_quarter").value;
	var san_pro_no=document.getElementById("san_pro_no").value;
	var san_pro_date=document.getElementById("san_pro_date").value;
	var effect_date=document.getElementById("eff_from_date").value;
	
	var inc_quarter=document.getElementById("inc_quarter").value;
	var emp_id=document.getElementById("emp_id").value;
	if(document.getElementById("inc_sanc_yes").checked==true){
		inc_sanc="Y";
	}
	else{
		inc_sanc="N";
		 basic_pay_value=0;
		 revised_pay_value=0;
	}
	
	//alert(inc_sanc);
	var url="../../../../hrm_emp_anual_increment_sanc_individual?command="+cmd+"&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&inc_quarter="+inc_quarter+"&pay_subgroup_id="+pay_subgroup_id;
	url=url+"&inc_quarter="+inc_quarter+"&san_pro_no="+san_pro_no+"&san_pro_date="+san_pro_date+"&effect_date="+effect_date+"&emp_id="+emp_id+"&inc_sanc="+inc_sanc+"&basic_pay_value="+basic_pay_value+"&revised_pay_value="+revised_pay_value;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        serverResponse(req);
	    };
	    req.send(null);
	}
}
function load(){
	if(document.getElementById("inc_sanc_yes").checked==true){
		document.getElementById("rowid").style.display='';
		
	}
	else
	{
		document.getElementById("rowid").style.display='none';
	

	}
}
function setDetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	try{
	document.getElementById("basic_pay").innerHTML="";
	document.getElementById("basic_per").innerHTML="";
	document.getElementById("revised").innerHTML="";
	}
	catch(e){
		document.getElementById("basic_pay").innerText="";
		document.getElementById("basic_per").innerText="";
		document.getElementById("revised").innerText="";
	}
	if(flag=='success')
    {
		//alert("Hai");

		var IS_INCREMENT_EFFECTED=baseresponse.getElementsByTagName("IS_INCREMENT_EFFECTED")[0].firstChild.nodeValue;
		var SANC_PROC_NO=baseresponse.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
		var SAN_PROC_DATE=baseresponse.getElementsByTagName("SAN_PROC_DATE")[0].firstChild.nodeValue; 
		var EFFECT_DATE=baseresponse.getElementsByTagName("DATE_EFFECTIVE_FROM")[0].firstChild.nodeValue; 
		
		var BASIC_PAY=baseresponse.getElementsByTagName("BASIC_PAY")[0].firstChild.nodeValue;
		var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
		var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;  
//		document.getElementById("inc_sanc_yes").value=IS_INCREMENT_EFFECTED;
		document.getElementById("san_pro_date").value=SAN_PROC_DATE;
		document.getElementById("san_pro_no").value=SANC_PROC_NO;
		document.getElementById("eff_from_date").value=EFFECT_DATE;
		BASIC_PAY=parseInt(BASIC_PAY);
        var revised_pay=(BASIC_PAY*3)/100;
        var revised_pay2=(BASIC_PAY*3)/100;
        revised_pay=parseInt(revised_pay);	       
        revised_pay= Math.round(revised_pay);
        var revised_pay1=revised_pay%10;	
       if(revised_pay1==0){	        	  
  
       }
       else{
     	  revised_pay=revised_pay/10;
     	  revised_pay=revised_pay+0.5;

     	  revised_pay= Math.round(revised_pay);
       
     	  revised_pay=revised_pay*10;
       
       }
        var revised_pay_ind=parseInt(revised_pay);
        revised_pay_ind=parseInt(revised_pay_ind);
        revised_pay=revised_pay_ind+BASIC_PAY;
        var revised=BASIC_PAY+"+"+revised_pay_ind+"="+revised_pay;
		 basic_pay_value=BASIC_PAY;
		 revised_pay_value=revised_pay;
		 var bas=document.getElementById("basic_pay");
			var doc=document.createTextNode(BASIC_PAY);
			bas.appendChild(doc);
			
			var bas2=document.getElementById("basic_per");
			var doc1=document.createTextNode(revised_pay2);
			bas2.appendChild(doc1);
			
			var bas3=document.getElementById("revised");
			var doc2=document.createTextNode(revised);
			bas3.appendChild(doc2);
		if(IS_INCREMENT_EFFECTED=="Y"){
			document.getElementById("rowid").style.display='';
			document.getElementById("inc_sanc_yes").checked=true;
	
	
		}
		else
		{
			document.getElementById("rowid").style.display='none';
			document.getElementById("inc_sanc_no").checked=true;   
		
		}
		
		
		document.getElementById("emp_name").value=emp_name;
		document.getElementById("emp_design").value=DESIGNATION;
     
       
     
    }

}
function loadeEmp(baseresponse){
	 var itemcombo=document.getElementById("emp_id");
		var child=itemcombo.childNodes;
	  for(var c=child.length-1;c>1;c--)
	  {
		  itemcombo.removeChild(child[c]);
	  }
		var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success')
	    {
			//alert("Hai");
	         var count=baseresponse.getElementsByTagName("count");
	         var itemcombo=document.getElementById("emp_id");
	         for(var i=0;i<count.length;i++)
	         {
	        	 
	            var EMPLOYEE_ID=baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
	           // var sub_desc=baseresponse.getElementsByTagName("sub_desc")[i].firstChild.nodeValue;
	            var opt =document.createElement("option"); 
	            var text=document.createTextNode(EMPLOYEE_ID);
	            opt.setAttribute("value",EMPLOYEE_ID);
	            opt.appendChild(text);
	            itemcombo.appendChild(opt);  
	         }
	     
	    }
	
}
function getdetail(){
	if(document.getElementById("inc_quarter").value=="" || document.getElementById("inc_quarter").selectedIndex==0){
		alert("Select increment quarter");
		document.getElementById("inc_quarter").selectedIndex=0;
		document.getElementById("emp_id").selectedIndex=0;
		return false;
	}
	var inc_quarter=document.getElementById("inc_quarter").value;
	var emp_id=document.getElementById("emp_id").value;
	
	document.getElementById("emp_name").value="";
	document.getElementById("emp_design").value="";
	document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";
	document.getElementById("inc_sanc_yes").checked=false;
	document.getElementById("inc_sanc_no").checked=false; 
	
	var url="../../../../hrm_emp_anual_increment_sanc_individual?command=getdetail&inc_quarter="+inc_quarter+"&emp_id="+emp_id;
	
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        serverResponse(req);
	    };
	    req.send(null);
}
function getEmp(){
	//alert("Hello");	
	if(document.getElementById("pay_group_id").value=="" || document.getElementById("pay_group_id").selectedIndex==0){
		alert("Select Pay Bill Group Id");
		document.getElementById("pay_subgroup_id").selectedIndex=0;
		document.getElementById("inc_quarter").selectedIndex=0;
		return false;
	}
	else if(document.getElementById("pay_subgroup_id").value=="" || document.getElementById("pay_subgroup_id").selectedIndex==0){
		alert("Select Pay Subgroup Id");
		document.getElementById("inc_quarter").selectedIndex=0;
		return false;
	}
	 var itemcombo=document.getElementById("emp_id");
	var child=itemcombo.childNodes;
  for(var c=child.length-1;c>1;c--)
  {
	  itemcombo.removeChild(child[c]);
  }

	var inc_quarter=document.getElementById("inc_quarter").value;

	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	document.getElementById("emp_name").value="";
	document.getElementById("emp_design").value="";
	document.getElementById("san_pro_no").value="";
	document.getElementById("san_pro_date").value="";
	document.getElementById("emp_id").selectedIndex=0;
	document.getElementById("inc_sanc_yes").checked=false;
	document.getElementById("inc_sanc_no").checked=false; 
	
	
//    var child=pay_subgroup_id.childNodes;
//    for(var c=child.length-1;c>1;c--)
//    {
//    	pay_subgroup_id.removeChild(child[c]);
//    }
var url="../../../../hrm_emp_anual_increment_sanc_individual?command=getEmployee&inc_quarter="+inc_quarter+"&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&pay_subgroup_id="+pay_subgroup_id;
//alert(url);
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        serverResponse(req);
	    };
	    req.send(null);
}
