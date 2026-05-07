var winemp=null;
var xmlhttp;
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

function stateChanged(xmlhttp)
{

    var flag,command,response;
  
   
    if(xmlhttp.readyState==4)
    {
       if(xmlhttp.status==200)
       {
    	    response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
           
            if(command=="Add")
            {
                if(flag=='success')
                {
                	call('get');
                	alert("Added Successfully");  
                	clearAll();
                }
            }
            else if(command=="get"){
            	
            	if(flag=='success')
                {
            		
            		try{
                		var tlist=document.getElementById("tlist");
	                    while (tlist.childNodes.length > 0) {
	                   	 tlist.removeChild(tlist.firstChild);
	                    }
	                    var len=response.getElementsByTagName("emp_id").length;
	                    var seq1=0;
	                    for(var i=0;i<len;i++)
	                    {
	                    	var emp_id=response.getElementsByTagName("emp_id")[i].firstChild.nodeValue;
		                    var emp_name=response.getElementsByTagName("emp_name")[i].firstChild.nodeValue;
		                    var office_id=response.getElementsByTagName("office_id")[i].firstChild.nodeValue;
		                    var off_name=response.getElementsByTagName("office_name")[i].firstChild.nodeValue;
		                    var acc_id=response.getElementsByTagName("acc_id")[i].firstChild.nodeValue;
		                    var acc_name=response.getElementsByTagName("acc_name")[i].firstChild.nodeValue;
		    	 			var ded_code=response.getElementsByTagName("ded_code")[i].firstChild.nodeValue;
		    	 			var ded_name=response.getElementsByTagName("ded_name")[i].firstChild.nodeValue;
		    	 			var cutoff_date=response.getElementsByTagName("cutoff_date")[i].firstChild.nodeValue;
		    	 			var ded_amt=response.getElementsByTagName("ded_amt")[i].firstChild.nodeValue;
		    	 			var tot_inst=response.getElementsByTagName("tot_inst")[i].firstChild.nodeValue;
		    	 			var LAST_RECOVERED_INST_NO=response.getElementsByTagName("LAST_RECOVERED_INST_NO")[i].firstChild.nodeValue;
		    	 			var LAST_RECOVERED_YEAR=response.getElementsByTagName("LAST_RECOVERED_YEAR")[i].firstChild.nodeValue;
		    	 			var LAST_RECOVERED_Month=response.getElementsByTagName("LAST_RECOVERED_Month")[i].firstChild.nodeValue;//month in alphabet
		    	 			var month=response.getElementsByTagName("month")[i].firstChild.nodeValue;//numeric
		    	 			var UPDATED_BY=response.getElementsByTagName("UPDATED_BY")[i].firstChild.nodeValue;
		    	 			var remark=response.getElementsByTagName("remark")[i].firstChild.nodeValue;
		    	 			var desig=response.getElementsByTagName("designation")[i].firstChild.nodeValue;
		    	 			if(remark=='null')
		    	 				remark=" ";
		    	 			var process_flow_id=response.getElementsByTagName("process_id")[i].firstChild.nodeValue;
		    	 		
		    	 		var tr=document.createElement("TR");
		    	 		tr.id=seq1;
		    	 		
	                    var td=document.createElement("TD");
	                    var anc=document.createElement("A");
	                    var url="javascript:pick('"+seq1+"')";
	                    anc.href=url;
	                    if(process_flow_id=='FR'){
	                    	var edit=document.createTextNode("Validated");
		                   	td.appendChild(edit);
	                    }
	                    else{
	                    	
		                	var edit=document.createTextNode("Edit");
		                   	anc.appendChild(edit);
		                   	td.appendChild(anc);
	                    }
	                    
	                    tr.appendChild(td);
	                    var td1=document.createElement("TD");
	                    var emp_name=document.createTextNode(emp_name);
	                    td1.appendChild(emp_name);
	                    
	                    var hab2=document.createElement("TEXT");
	                    hab2.type="hidden";
	                    hab2.name="emp_id"+seq1;
	                    hab2.id="emp_id"+seq1;
	                    hab2.value=emp_id;
	                    td1.appendChild(hab2);
	                    tr.appendChild(td1); 
	                                     
	                    var td2=document.createElement("TD");
	                    var acc_name=document.createTextNode(acc_name);
	                    td2.appendChild(acc_name);
	                    
	                    
	                    var hab4=document.createElement("TEXT");
	                    hab4.type="hidden";
	                    hab4.name="acc_id"+seq1;
	                    hab4.id="acc_id"+seq1;
	                    hab4.value=office_id;
	                    td2.appendChild(hab4);	
	                    tr.appendChild(td2); 
	                    
	                     
	                    
	                    var td3=document.createElement("TD");
	                    var ded_name=document.createTextNode(ded_name);
	                    td3.appendChild(ded_name);
	                    
	                    var hab1=document.createElement("TEXT");
	                    hab1.type="hidden";
	                    hab1.name="ded_code"+seq1;
	                    hab1.id="ded_code"+seq1;
	                    hab1.value=ded_code;
	                
	                    td3.appendChild(hab1);
	                   
	                    tr.appendChild(td3);  
	                    
	                    var td4=document.createElement("TD");
	                    var cut_date=document.createTextNode(cutoff_date);
	                    td4.appendChild(cut_date);
	                    
	                    var hab3=document.createElement("TEXT");
	                    hab3.type="hidden";
	                    hab3.name="office_id"+seq1;
	                    hab3.id="office_id"+seq1;
	                    hab3.value=office_id;
	                    td4.appendChild(hab3);
	                    
	                    tr.appendChild(td4); 
	                    
	                    var td5=document.createElement("TD");
	                    var ded_amt=document.createTextNode(ded_amt);
	                    td5.appendChild(ded_amt);
	                    
	                    var hab5=document.createElement("TEXT");
	                    hab5.type="hidden";
	                    hab5.name="desig"+seq1;
	                    hab5.id="desig"+seq1;
	                    hab5.value=desig;
	                    td5.appendChild(hab5);
	                    tr.appendChild(td5); 
	                    
	                    var td6=document.createElement("TD");
	                    var tot_inst=document.createTextNode(tot_inst);
	                    td6.appendChild(tot_inst);
	                    tr.appendChild(td6);
	                    
	                    var td7=document.createElement("TD");
	                    var LAST_RECOVERED_INST_NO=document.createTextNode(LAST_RECOVERED_INST_NO);
	                    td7.appendChild(LAST_RECOVERED_INST_NO);
	                    tr.appendChild(td7); 
	                    
	                    var td8=document.createElement("TD");
	                    var LAST_RECOVERED_YEAR=document.createTextNode(LAST_RECOVERED_YEAR);
	                    td8.appendChild(LAST_RECOVERED_YEAR);
	                    tr.appendChild(td8); 
	
	                   
	                    var td9=document.createElement("TD");
	                    var LAST_RECOVERED_MONTH=document.createTextNode(LAST_RECOVERED_Month);
	                    td9.appendChild(LAST_RECOVERED_MONTH);
	                
	                    var hab6=document.createElement("TEXT");
	                    hab6.type="hidden";
	                    hab6.name="month"+seq1;
	                    hab6.id="month"+seq1;
	                    hab6.value=month;
	                    td9.appendChild(hab6);
	                    tr.appendChild(td9); 
	                    
	                    var td10=document.createElement("TD");
	                    var remarks=document.createTextNode(remark);
	                    td10.appendChild(remarks);
	                    tr.appendChild(td10); 
	                    
	                    tlist.appendChild(tr);                     
	                    seq1++;
	                    }
                	}
                	catch(e){ //alert("Error Here"+e);
                	}
            }
         }
  
       else if(command=="update"){           
    	   if(flag=='success')
           {
    		   alert("Update Successfully");
    		   call('get'); 
    		   clearAll();
           }
       }
       else if(command=="validate"){           
    	   if(flag=='success')
           {
    		   alert("Successfully Validate");
    		   call('get');   
    		   clearAll();
           }
       }
       else if(command=="delete"){
    	   if(flag=='success')
           {
    		   alert("Deleted Successfully");
    		   call('get');
    		   clearAll();
           }
       }
       else if(command=="check")
       {
    	  
    	   if(flag=='y')
    	   {
    		   document.getElementById("checkblock").style.display="block";
    		   
              }
    	   else
    		   document.getElementById("checkblock").style.display="none";
       }
       }
    }
}

function doParentEmp(emp,name,designation)
{
	document.getElementById("emp_id").value=emp;
	document.getElementById("emp_name").value=name;
	document.getElementById("designation").value=designation;
}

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
            return false 
    }
 }
function clearAll(){
	document.getElementById("emp_id").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("designation").value="";
}
var empn=0;
function met()
{
    xmlhttp = getxmlhttpObject();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    empn=document.getElementById("emp_id").value;
    var offid=document.getElementById("office_id").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
               //stopwaiting(document.HRM_EmpSearch);
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               
                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                    clear1();
                    alert("Sorry! Employee ID Not Found");
                   
                }
                else if(flag=="Success")
                {
                    //alert("success");
                    if(document.getElementById("office_id").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                    document.getElementById("designation").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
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
    xmlhttp.send(null);
    }
   
}




function call(command){
	xmlhttp=getxmlhttpObject();
	if(xmlhttp==null){
	    alert("Your browser doesnot support AJAX");
	    return;
	}   
    if(command=="Add"){ 
 	if(nullCheck()){
    	var emp_id=document.getElementById("emp_id").value;    	
    	var office_id=document.getElementById("office_id").value;
    	var cut_off_date=document.getElementById("date").value;
 		var ded_code=document.getElementById("std_deduction").value;
 		var ded_amt=document.getElementById("ded_amt").value;
 		var tot_inst=document.getElementById("tot_inst").value;
 		var last_recover_inst=document.getElementById("last_recovered_inst_no").value;
 		var last_recover_year=document.getElementById("last_recovered_year").value;
 		var last_recover_month=document.getElementById("last_recovered_month").value;
 		var remarks=document.getElementById("remarks").value;
 		
        url="../../../../Hrm_Pay_Emp_StdDeduct_Cutoff?command=Add&emp_id="+emp_id+"&office_id="+office_id;
        url=url+"&date="+cut_off_date+"&std_deduction="+ded_code+"&ded_amt="+ded_amt;
        url=url+"&tot_inst="+tot_inst+"&last_recovered_inst_no="+last_recover_inst+"&last_recovered_year="+last_recover_year;
        url=url+"&last_recovered_month="+last_recover_month+"&remarks="+remarks;
        
       
        url=url+"&sid="+Math.random();
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null); 
    }
    }
    if(command=="get")
    { 
    	
    	document.getElementById("add").disabled=false;
    	document.getElementById("update").disabled=true;
    	url="../../../../Hrm_Pay_Emp_StdDeduct_Cutoff?command=get";
        url=url+"&sid="+Math.random();
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null);  
    }

    if(command=="Update")
    {      
    	if(nullCheck()){
        	var emp_id=document.getElementById("emp_id").value;    	
        	var office_id=document.getElementById("office_id").value;
        	var cut_off_date=document.getElementById("date").value;
     		var ded_code=document.getElementById("std_deduction").value;
     		var ded_amt=document.getElementById("ded_amt").value;
     		var tot_inst=document.getElementById("tot_inst").value;
     		var last_recovered_inst_no=document.getElementById("last_recovered_inst_no").value;
     		var last_recover_year=document.getElementById("last_recovered_year").value;
     		var last_recover_month=document.getElementById("last_recovered_month").value;
     		var remarks=document.getElementById("remarks").value;
            url="../../../../Hrm_Pay_Emp_StdDeduct_Cutoff?command=Update&emp_id="+emp_id+"&office_id="+office_id;
            url=url+"&date="+cut_off_date+"&std_deduction="+ded_code+"&ded_amt="+ded_amt;
            url=url+"&tot_inst="+tot_inst+"&last_recovered_inst_no="+last_recovered_inst_no+"&last_recovered_year="+last_recover_year;
            url=url+"&last_recovered_month="+last_recover_month+"&remarks="+remarks;
            
        
        url=url+"&sid="+Math.random();
       
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null);  
    }
    }
    if(command=="Validate")
    {      
    	var emp_id=document.getElementById("emp_id").value;    	
    	var ded_code=document.getElementById("std_deduction").value;
    	url="../../../../Hrm_Pay_Emp_StdDeduct_Cutoff?command=Validate&emp_id="+emp_id+"&std_deduction="+ded_code;
        url=url+"&sid="+Math.random();
    	xmlhttp.open("GET",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	}
    	xmlhttp.send(null);  
    }
    
    if(command=="Delete")
    { 
    	var emp_id=document.getElementById("emp_id").value;      	
    	var ded_code=document.getElementById("std_deduction").value;
    	
    	url="../../../../Hrm_Pay_Emp_StdDeduct_Cutoff?command=Delete&emp_id="+emp_id+"&std_deduction="+ded_code;
        url=url+"&sid="+Math.random();
     	xmlhttp.open("GET",url,true);
     	xmlhttp.onreadystatechange=function()
     	{
     		stateChanged(xmlhttp);
     	}
     	xmlhttp.send(null);  
    }
    if (command == "print") {
        var cmbReportType = document.getElementById("cmbReportType").value;
        document.Hrm_Pay_Emp_StdDeduct_CutoffMaster.action = "../../../../Hrm_Pay_Emp_StdDeduct_Cutoff_Report?type="+ cmbReportType;
        document.Hrm_Pay_Emp_StdDeduct_CutoffMaster.method = "POST";
        document.Hrm_Pay_Emp_StdDeduct_CutoffMaster.submit();
        return true;
    }
    if(command=="check")
    {
    		var ded_code=document.getElementById("std_deduction").value;
    	
    	url="../../../../Hrm_Pay_Emp_StdDeduct_Cutoff?command=check&emp_id="+emp_id+"&std_deduction="+ded_code;
        url=url+"&sid="+Math.random();
     	xmlhttp.open("GET",url,true);
     	xmlhttp.onreadystatechange=function()
     	{
     		stateChanged(xmlhttp);
     	}
     	xmlhttp.send(null);  
    }
}

function pick(i){	
	var row=document.getElementById(i); 	
	var rcells=row.cells;
	var emp_name=rcells.item(1).firstChild.nodeValue;
	var emp_id=rcells.item(1).lastChild.value;
	var ded_name=rcells.item(3).firstChild.nodeValue;
	var ded_code=rcells.item(3).lastChild.value;
	var cutoff_date=rcells.item(4).firstChild.nodeValue;
	var ded_amt=rcells.item(5).firstChild.nodeValue;
	var desig=rcells.item(5).lastChild.value;
	var tot_inst=rcells.item(6).firstChild.nodeValue;
	var last_inst_no=rcells.item(7).firstChild.nodeValue;
	var last_year=rcells.item(8).firstChild.nodeValue;
	var last_month=rcells.item(9).firstChild.nodeValue;
	var last_month_numeric=rcells.item(9).lastChild.value;
	
	var remark=rcells.item(10).firstChild.nodeValue;

document.getElementById("emp_id").value=emp_id;
document.getElementById("emp_name").value=emp_name;
document.getElementById("designation").value=desig;

document.getElementById("date").value=cutoff_date.substring(8,10)+"/"+cutoff_date.substring(5,7)+"/"+cutoff_date.substring(0,4);
document.getElementById("std_deduction").value=ded_code;
document.getElementById("ded_amt").value=ded_amt;	
document.getElementById("tot_inst").value=tot_inst;	
document.getElementById("last_recovered_inst_no").value=last_inst_no;	
document.getElementById("last_recovered_year").value=last_year;	
document.getElementById("last_recovered_month").value=last_month_numeric;
document.getElementById("remarks").value=remark;	
document.getElementById("add").disabled=true;
document.getElementById("update").disabled=false;
document.getElementById("delete").disabled=false;
document.getElementById("validate").disabled=false;
}
function clearAll(){
	document.getElementById("emp_id").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("designation").value="";

	document.getElementById("date").value="";
	document.getElementById("std_deduction").value=0;
	document.getElementById("ded_amt").value="";	
	document.getElementById("tot_inst").value="";	
	document.getElementById("last_recovered_inst_no").value="";	
	document.getElementById("last_recovered_year").value="";	
	document.getElementById("last_recovered_month").value=0;
	document.getElementById("remarks").value="";	
	document.getElementById("add").disabled=false;
	document.getElementById("update").disabled=false;
	document.getElementById("delete").disabled=false;
	document.getElementById("validate").disabled=false;
}
function nullCheck(){
	 if(document.getElementById("emp_id").value==0 ||document.getElementById("emp_id").value=="")
     {
	     alert("Enter Employee ID ");               
	     return 0;
     }
     else if(document.getElementById("date").value==0 && document.getElementById("date").value=="")
     {
	     alert("select Cutoff Date  ");               
	     return 0;
     }
     
     else if(document.getElementById("std_deduction").value==0 && document.getElementById("std_deduction").value=="")
     {
	     alert("select Standard Deduction  ");               
	     return 0;
     }
     else if(document.getElementById("ded_amt").value==0 && document.getElementById("ded_amt").value=="")
     {
	     alert("Enter Deduction Amount");               
	     return 0;
     }
     else if(document.getElementById("last_recovered_year").value==0 && document.getElementById("last_recovered_year").value=="")
     {
	     alert("Enter Recovered Year");               
	     return 0;
     }
     else if(document.getElementById("last_recovered_month").value==0 && document.getElementById("last_recovered_month").value=="")
     {
    	 alert("Enter Recovered Month");             
	     return 0;
     }
     
return 1;

}