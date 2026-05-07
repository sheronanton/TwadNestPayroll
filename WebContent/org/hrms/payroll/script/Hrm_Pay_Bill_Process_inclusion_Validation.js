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

function validate(){
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_bill_subgroup_id").value;
	var pro_id=document.getElementById("pro_id").value;
	var year=document.getElementById("syear").value;
	var month=document.getElementById("smonth").value;
	

var url="../../../../Hrm_Pay_Bill_Process_inclusion_Validation?command=validate&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&pro_id="+pro_id+"&pay_subgroup_id="+pay_subgroup_id+"&year="+year+"&month="+month;
var req=getTransport();
req.open("POST",url,true);
req.onreadystatechange=function()
{
	requestResponse(req);

};
req.send(null);
}
function getEmployeelist(){
	
	
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }   
	
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_bill_subgroup_id").value;
	var pro_id=document.getElementById("pro_id").value;
	var year=document.getElementById("syear").value;
	var month=document.getElementById("smonth").value;
	

var url="../../../../Hrm_Pay_Bill_Process_inclusion_Validation?command=getEmployee&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&pro_id="+pro_id+"&pay_subgroup_id="+pay_subgroup_id+"&year="+year+"&month="+month;

	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    
	    };
	    req.send(null);
}
function clearlist(){
	document.getElementById("smonth").selectedIndex=0;
	document.getElementById("pro_id").selectedIndex=0;
	document.getElementById("pay_group_id").selectedIndex=0;
	clear_data();
}
function clear_data(){
	document.getElementById("pay_bill_subgroup_id").selectedIndex=0;
	var san_emp=document.getElementById("san_emp");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=0;c--)
    {
    	san_emp.removeChild(child[c]);
    }   
}
function requestResponse(req){

	 if(req.readyState==4)
   { 
   	
       if(req.status==200)    {  
       	
       		//alert(req.responseText);
 	      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
          var tagCommand=baseresponse.getElementsByTagName("command")[0];
          var command=tagCommand.firstChild.nodeValue;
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

         
       }
   }

}
function viewResponse(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)    {  
        	
        		//alert(req.responseText);
        		response=req.responseXML.getElementsByTagName("response")[0];
       
          		changepagesize1();
          	
                statusflag=true;
 
          
        }
    }
}

function changepagesize1()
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
	changepage1();

}
function changepage1() {

	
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



	for ( var i = ll; i < ul; i++) {

		 var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
         var emp_name=response.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
         var DESIGNATION=response.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;

		try{
	
		

	
			
				var itemcombo=document.getElementById("san_emp");
       	 
//           var EMPLOYEE_ID=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
        
           var row=document.createElement("tr");
        
           var td1=document.createElement("td");
           var emp_id=document.createTextNode(EMPLOYEE_ID);
           td1.appendChild(emp_id);
           td1.setAttribute("align", "center");
           td1.setAttribute("id", EMPLOYEE_ID);
           row.appendChild(td1);
      	
           var td2=document.createElement("td");
           var emp_na=document.createTextNode(emp_name);
           td2.appendChild(emp_na);
           td2.setAttribute("align", "left");
           
           row.appendChild(td2);
         
           var td3=document.createElement("td");
           var design=document.createTextNode(DESIGNATION);
           td3.appendChild(design);
           td3.setAttribute("align", "left");
           row.appendChild(td3);
     	
           
           
           
           itemcombo.appendChild(row);
           document.getElementById(EMPLOYEE_ID).style.color="green";
          
		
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
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
	}

		

}