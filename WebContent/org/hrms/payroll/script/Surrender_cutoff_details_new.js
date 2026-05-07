var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;


function loadvalue(empid) 
{
    common = empid;
    var emp_id = document.getElementById(empid);
    var rcells = emp_id.cells;
    
    document.hrm_pay_emp_surr_date.emp_id.value = rcells.item(1).firstChild.nodeValue;
    document.hrm_pay_emp_surr_date.emp_name.value = rcells.item(2).firstChild.nodeValue;
  
     document.hrm_pay_emp_surr_date.desig.value = rcells.item(3).firstChild.nodeValue;
     var surdate=rcells.item(4).firstChild.nodeValue;
//     alert(surdate);
     if(surdate=="" || surdate=="null")
    	 {
     document.getElementById("yesj").checked=true;
     document.hrm_pay_emp_surr_date.surrender_date.value = "";
     
    	 }
     else
    	 {
    	 document.getElementById("noj").checked=true;
    	 document.hrm_pay_emp_surr_date.surrender_date.value =surdate;
    	 }
     
     
     document.hrm_pay_emp_surr_date.remark.value = rcells.item(5).firstChild.nodeValue;
     Disable_lastSurrender();
    // document.FrmPaybillsubgroup.txtsubgrpid.disabled=true;
    document.hrm_pay_emp_surr_date.add.disabled = true;
    document.hrm_pay_emp_surr_date.update.disabled = false;
    document.hrm_pay_emp_surr_date.delete1.disabled = false;
    document.hrm_pay_emp_surr_date.validate.disabled = false;

}
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
   
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {               
              return true;
          }
    else
    {
          alert("Enter Only Numbers");
          return false;
    }
}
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

function changepagesize() 
{
	
    pagesize = document.getElementById("cmbpagination").value;
    var len = response.getElementsByTagName("EMPLOYEE_ID").length;
    //alert("length"+len);
    var cmbpage = document.getElementById("cmbpage");

    try {
        cmbpage.innerHTML = "";
    } catch (e) {
        cmbpage.innerText = "";
    }

    var i = 1;
    for (i = 1; i <= ((len / pagesize) + 1); i++) 
    {
        var option = document.createElement("OPTION");
        option.text = i;
        option.value = i;
        try 
        {
            cmbpage.add(option);
        } catch (errorObject) 
        {
            cmbpage.add(option, null);
        }
    }
    changepage();

}
function changepage()
{
	
    var tlist = document.getElementById("tblList");
    try {
        tlist.innerHTML = "";
    } catch (e) {
        tlist.innerText = "";
    }

    var len = response.getElementsByTagName("EMPLOYEE_ID").length;
//alert("len--->"+len);
    var pageno = document.getElementById("cmbpage").value;

    var ul = 0, ll = 0;

    ul = pageno * pagesize;
    ll = ul - pagesize;

    for ( var i = ll; i < ul; i++) 
    {

    	
var EMPLOYEE_ID = response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
var surrenderdate = response.getElementsByTagName("surrenderdate")[i].firstChild.nodeValue;
var REMARKS = response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
var PROCESS_FLOW_ID = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
var employee_name = response.getElementsByTagName("employee_name")[i].firstChild.nodeValue;
var designation = response.getElementsByTagName("designation")[i].firstChild.nodeValue;

        var tr = document.createElement("TR");
        tr.id = seq;
        var td = document.createElement("TD");
        var anc = document.createElement("A");

        if (PROCESS_FLOW_ID == "FR")
        {
            var am = document.createTextNode("Validated");
            td.appendChild(am);
            td.style.color ='red';
			td.align='center';
            tr.appendChild(td);
        }
        else 
        
        {
            var url = "javascript:loadvalue('" + seq + "')";
            anc.href = url;
            var edit = document.createTextNode("Edit");
            anc.appendChild(edit);
            td.style.color ='#0B615E';
            td.align='center';
            td.appendChild(anc);
            tr.appendChild(td);
            
        }

        var td = document.createElement("TD");
        var EMPLOYEE_ID = document.createTextNode(EMPLOYEE_ID);
        td.appendChild(EMPLOYEE_ID);
        tr.appendChild(td);
       
        var td = document.createElement("TD");
        var employee_name = document.createTextNode(employee_name);
        td.appendChild(employee_name);
        tr.appendChild(td);

        var td = document.createElement("TD");
        var designation = document.createTextNode(designation);
        td.appendChild(designation);
         tr.appendChild(td);

       if(surrenderdate=="null" || surrenderdate=="")
    	   surrenderdate="";
       
         var td = document.createElement("TD");
         var surrenderdate = document.createTextNode(surrenderdate);
          td.appendChild(surrenderdate);
          tr.appendChild(td);
          
          var td = document.createElement("TD");
          var REMARKS = document.createTextNode(REMARKS);
           td.appendChild(REMARKS);
           td.setAttribute("style", "display:none");
           tr.appendChild(td);
         
           
        tlist.appendChild(tr);

        seq++;
    }

	   document.hrm_pay_emp_surr_date.add.disabled=false;
	   document.hrm_pay_emp_surr_date.update.disabled=true;
	   document.hrm_pay_emp_surr_date.delete1.disabled=true;
	   document.hrm_pay_emp_surr_date.validate.disabled=true;

}


 
function stateChanged_new() 
{
	
	
    if (xmlhttp.readyState == 4) 
    {
        if (xmlhttp.status == 200) 
        {
            response = xmlhttp.responseXML.getElementsByTagName("response")[0];
            command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
        }
    }
}

function stateChanged() 
{
	
	
    if (xmlhttp.readyState == 4) 
    {
        if (xmlhttp.status == 200) 
        {
            response = xmlhttp.responseXML.getElementsByTagName("response")[0];
            command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            //
            if (command == "get") 
            {
            	
                if (flag == 'success')
                {
                	
                    changepagesize();
                   
                    changepage();

                } 
              
            }
            if(command=="loademp")
            	{

                
               
                var flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if ((flag == "success"))
                {
                   
                    document.getElementById("emp_name").value = response.getElementsByTagName("EMPLOYEE_NAME")[0].firstChild.nodeValue;
                    document.getElementById("desig").value = response.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
               emp();
                }
            
                else
                    {
                    document.getElementById('emp_id').value = "";
                    document.getElementById('emp_name').value = "";
                    document.getElementById('desig').value = "";
                    alert("Employee ID Doesn't belongs to this office!");
                    }
               

            
            	}
            else if (command == "getemployee") 
            {
            	
                if (flag == 'success')
                {
                	
                    changepagesize();
                   
                    changepage();

                } 
              
            }
            else if (command == "Add") 
            {
                if (flag == 'success')
                {
                	
                	
                   
                    alert("Record Added Successfully");                                     
//                    call1('get');
                   
//                    clear1();
                    javascript:location.reload(true);

                } 
                else if(flag == 'failure1')
                {
                	 alert("Employee Already Exit");    
                }
                else
                {
                    alert("Record not Saved");
                    clear1();
                }
                
            } 
            else if (command == "Update") 
            {
                if (flag == 'success') 
                {
                   
                    alert("Record Updated  Successfully");
                   
//                    clear1();
                    javascript:location.reload(true);
                   

                } 
                else
                    alert("Failure in Update");
            } 
            else if (command == "Delete") 
            {
                if (flag == 'success') 
                {

                    
                    alert("Record Deleted Successfully");  
                    javascript:location.reload(true);
                   
//                    clear1();
                   
                } 
                else 
                {
                    alert("Not success in Delete");
                }

            } 
            else if (command == "validate") 
            {

                if (flag == 'success') 
                {

                 
                
                    alert("Record validated Successfully");
                  
                    javascript:location.reload(true);
             
//                    clear1();
                    
                  

                } 
                else 
                {
                    alert("Validation Failure");
                }

            } 
            

        }
    }

}
function clear1() 
{   
	

   
    document.hrm_pay_emp_surr_date.emp_id.value = "";
    document.hrm_pay_emp_surr_date.emp_name.value = "";
    document.hrm_pay_emp_surr_date.desig.value = "";
    document.hrm_pay_emp_surr_date.surrender_date.value = "";
    document.hrm_pay_emp_surr_date.remark.value = "";
   
   
}

function Disable_lastSurrender() 
{  
	document.getElementById("sur").style.display='';
	if(document.getElementById("yesj").checked==true)
		document.getElementById("sur").style.display='none';
}

function clearall() 
{   
	

    
    document.getElementById("paybillgroupid").options[0].selected='---Select Pay Bill---';
    document.FrmPaybillsubgroup.txtsubgrpid.value = "";
    document.FrmPaybillsubgroup.txtsubgrpdesc.value = "";
    document.FrmPaybillsubgroup.txtsubgrpshortdesc.value = "";
    document.FrmPaybillsubgroup.order_seq_no.value = "";
    var tlist = document.getElementById("tblList");
    try 
    {
        tlist.innerHTML = "";
    } 
    catch (e) 
    {
        tlist.innerText = "";
    }
 
  
    document.hrm_pay_emp_surr_date.add.disabled = false;
    document.hrm_pay_emp_surr_date.update.disabled = true;
    document.hrm_pay_emp_surr_date.delete1.disabled = true;
    document.hrm_pay_emp_surr_date.validate.disabled = true;
   
}



function call1(command) 
{

    xmlhttp = getxmlhttpObject();
    if (xmlhttp == null) 
    {
        alert("Your browser doesnot support AJAX");
        return;
    }
    var txtOffice_Id = 0;
    var url = "";
    if (command == "Add") 
    {
    	
        	

		txtOffice_Id = document.getElementById("txtOffice_Id").value;
       
		emp_id=document.getElementById("emp_id").value;
		var isnew="N";
		if(document.getElementById("yesj").checked==true)
			isnew="Y";
			
		surrender_date = document.getElementById("surrender_date").value;
		remark= document.getElementById("remark").value;
		if(nullCheck())
    	{
        url = "../../../../Surrender_cutoff_details_new?command=Add&txtOffice_Id="+txtOffice_Id+"&emp_id="+emp_id+"&surrender_date="+surrender_date+"&remark="+remark+"&isnew="+isnew;
  
        //alert("add url is"+url);
 
        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    	}
    } 
    else if (command == "Update") 
    {
    	
    	
    	txtOffice_Id = document.getElementById("txtOffice_Id").value;
        
		emp_id=document.getElementById("emp_id").value;
		surrender_date = document.getElementById("surrender_date").value;
		remark= document.getElementById("remark").value;
      
       if(nullCheck())
    	{

    	   	var isnew="N";
   			if(document.getElementById("yesj").checked==true)
   			isnew="Y";
        	  url = "../../../../Surrender_cutoff_details_new?command=Update&txtOffice_Id="+txtOffice_Id+"&emp_id="+emp_id+"&surrender_date="+surrender_date+"&remark="+remark+"&isnew="+isnew;;
   //alert(url);
            xmlhttp.open("GET", url, true);           
            xmlhttp.onreadystatechange = stateChanged;
            xmlhttp.send(null);
    	}

    }

    else if (command == "Delete") 
    {
    	emp_id=document.getElementById("emp_id").value;
    	if(nullCheck1())
    	{
    	 url="../../../../Surrender_cutoff_details_new?command=delete&emp_id=" + emp_id;
    	 
        
        //alert("url="+url);
        

        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    	}
    }

    else if (command == "get") 
    {
    	document.getElementById("noj").checked=true;
    	Disable_lastSurrender();
    	var txtOffice_Id=document.getElementById("txtOffice_Id").value;
    	var group_id=document.getElementById("pay_group_id").value;
    	
         url="../../../../Surrender_cutoff_details_new?command=Get&txtOffice_Id="+txtOffice_Id+"&group_id="+group_id;
      //  alert(url);
        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    } 
    else if (command == "validate") 
    {
    	txtOffice_Id = document.getElementById("txtOffice_Id").value;
        //alert("office_id="+office_Id);
		emp_id=document.getElementById("emp_id").value;
		surrender_date = document.getElementById("surrender_date").value;
		remark= document.getElementById("remark").value;
		if(nullCheck())
    	{
			var isnew="N";
			if(document.getElementById("yesj").checked==true)
				isnew="Y";
        url = "../../../../Surrender_cutoff_details_new?command=validate&txtOffice_Id="+txtOffice_Id+"&emp_id="+emp_id+"&surrender_date="+surrender_date+"&remark="+remark+"&isnew="+isnew;;
  //alert(url);
        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    	}
    } 
    
    else if (command == "print") 
    {

        var cmbReportType = document.getElementById("cmbReportType").value;

        document.FrmPaybillsubgroup.action = "../../../../Paybill_subgroup_details_report?type="+ cmbReportType;
        document.FrmPaybillsubgroup.method = "POST";
        document.FrmPaybillsubgroup.submit();
        return true;

    }
}


function nullCheck()
{
	
        if(document.hrm_pay_emp_surr_date.emp_id.value=="" )
          { 
               alert("Please Enter Employee ID");
               document.hrm_pay_emp_surr_date.emp_id.focus();
               return false;
          }
          else if(document.getElementById("noj").checked==true)
         { 
        	  if(document.hrm_pay_emp_surr_date.surrender_date.value=="" )
        	  {
              alert("Please Enter Surrender Date");
              document.hrm_pay_emp_surr_date.surrender_date.focus();
              return false;
        	  }
         }
  
         
           
             return true;
 } 
function nullCheck1()
{
	
        if(document.hrm_pay_emp_surr_date.emp_id.value=="" )
          { 
               alert("Please Enter Employee ID");
               document.hrm_pay_emp_surr_date.emp_id.focus();
               return false;
          }
             return true;
 } 

function getEmployee()
{

	
	txtOffice_Id = document.getElementById("txtOffice_Id").value; 
	emp_id=document.getElementById("emp_id").value;
	pay_group_id=document.getElementById("pay_group_id").value;
	 url = "../../../../Surrender_cutoff_details_new?command=loademp&txtOffice_Id="+txtOffice_Id+"&emp_id="+emp_id+"&pay_group_id="+pay_group_id;
	 // alert(url);
	        xmlhttp.open("GET", url, true);
	        xmlhttp.onreadystatechange = stateChanged;
	        xmlhttp.send(null);
	}
function met() 
{

    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("emp_id").value;   
    var offid = document.getElementById("txtOffice_Id").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                	alert(xmlhttp.responseText);
                    var responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
                    var emp_status1=    responsee.getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desig").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                  // emp();
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('emp_id').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desig').value = "";
                            alert("This Employee Retired!");
                        }
                        else
                        {
                            document.getElementById('emp_id').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desig').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('emp_id').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desig').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('emp_id').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desig').value = "";
                        alert("loading failure");
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

   

}
function emp()
{
	txtOffice_Id = document.getElementById("txtOffice_Id").value; 
	emp_id=document.getElementById("emp_id").value;
	 url = "../../../../Surrender_cutoff_details_new?command=empcheck&txtOffice_Id="+txtOffice_Id+"&emp_id="+emp_id;
	 // alert(url);
	        xmlhttp.open("GET", url, true);
	        xmlhttp.onreadystatechange = Changednew;
	        xmlhttp.send(null);
}
function Changednew() 
{
	
	//alert("hia karthik");
	
    if (xmlhttp.readyState == 4) 
    {
        if (xmlhttp.status == 200) 
        {
            response = xmlhttp.responseXML.getElementsByTagName("response")[0];
            command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag1 = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            //
             if (command == "empcheck") 
            {
            	 PROCESS_FLOW_ID = response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
                if (flag1 == 'success')
                {
                	if(PROCESS_FLOW_ID=='FR')
                	{
                	 alert("Employee Freezed");
                	 document.getElementById("emp_id").focus();
                	 document.getElementById("emp_id").value="";
                	 document.getElementById("emp_name").value="";
                	 document.getElementById("desig").value="";
                	}
                	else 
                	{
                		alert("This Employee Already Have unfreezed Record");
                		document.getElementById("emp_id").focus();
                   	 document.getElementById("emp_id").value="";
                   	 document.getElementById("emp_name").value="";
                   	 document.getElementById("desig").value="";
                	}

                } 
                
               /* else if(flag1 == 'nofreeze')
                {
                	alert("the employee already havae unfreezed record");
                	
                }*/
              
            }
        }
    }
}