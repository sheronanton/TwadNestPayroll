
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
	window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}
function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	 call('empdetails')	;
	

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



function call(command) {
	
		xmlhttp = getxmlhttpObject();
		xmlhttp1 = getxmlhttpObject();
		xmlhttpp = getxmlhttpObject();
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
		
		if (command == "empdetails") {

			var empid=document.getElementById("employee").value;
		
			url11 = "../../../../DP_Charge_Memo?command=empdetails&empid="+empid;
		
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		if (command == "loaddata") {

		
		
			url11 = "../../../../DP_Charge_Memo_Validate?command=loaddata";
	
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		
		if (command == "loadmemoid") {

			var empid=document.getElementById("employee").value;
		
			url11 = "../../../../DP_Charge_Memo_Validate?command=loadmemoid&empid="+empid;
	
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		if (command == "loadmemodetails") {

			var empid=document.getElementById("employee").value;
			var memoid=document.getElementById("memoid").value;
			url11 = "../../../../DP_Charge_Memo_Validate?command=loadmemodetails&empid="+empid+"&memoid="+memoid+"";
		
			xmlhttpp.open("GET", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		if (command == "addvalues") {

			var empid=document.getElementById("txtEmployeeid").value;
			var designation=document.getElementById("desg_id").value;
			var officeid=document.getElementById("txtOffId").value;
			var memono=document.getElementById("memono").value;
			var memodate=document.getElementById("memodate").value;
			var memogist=document.getElementById("memogist").value;
			
			var naturememo="";
			for (var i=0; i < document.chargememo.naturememo.length; i++)
			   {
			   if (document.chargememo.naturememo[i].checked)
			      {
				   naturememo = document.chargememo.naturememo[i].value;
			      }
			   }
			var authorityname=document.getElementById("authorityname").value;
			var authoritydesignation=document.getElementById("authoritydesignation").value;
			
			var memostatus="";
			for (var i=0; i < document.chargememo.memostatus.length; i++)
			   {
			   if (document.chargememo.memostatus[i].checked)
			      {
				   memostatus = document.chargememo.memostatus[i].value;
			      }
			   }
		
			var remarks=document.getElementById("remarks").value;
			
			url11 = "../../../../DP_Charge_Memo?command=Add&empid="+empid+"&designation="+designation+"&memono="+memono+"&memodate="+memodate+"&memogist="+memogist+"&naturememo="+naturememo+"&authorityname="+authorityname+"&authoritydesignation="+authoritydesignation+"&memostatus="+memostatus+"&remarks="+remarks+"&officeid="+officeid+"";
		
			xmlhttpp.open("POST", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		if (command == "update") {

			var empid=document.getElementById("employee").value;
			var designation=document.getElementById("desg_id").value;
			var officeid=document.getElementById("txtOffId").value;
			var memono=document.getElementById("memono").value;
			var memodate=document.getElementById("memodate").value;
			var memogist=document.getElementById("memogist").value;
			
			var naturememo="";
			for (var i=0; i < document.chargememo.naturememo.length; i++)
			   {
			   if (document.chargememo.naturememo[i].checked)
			      {
				   naturememo = document.chargememo.naturememo[i].value;
			      }
			   }
			var authorityname=document.getElementById("authorityname").value;
			var authoritydesignation=document.getElementById("authoritydesignation").value;
			
			var memostatus=document.getElementById("memostatus").value;
			var memoid=document.getElementById("memoid").value;
		
			var remarks=document.getElementById("remarks").value;
			
			url11 = "../../../../DP_Charge_Memo_Validate?command=update&empid="+empid+"&designation="+designation+"&memono="+memono+"&memodate="+memodate+"&memogist="+memogist+"&naturememo="+naturememo+"&authorityname="+authorityname+"&authoritydesignation="+authoritydesignation+"&memostatus="+memostatus+"&remarks="+remarks+"&officeid="+officeid+"&memoid="+memoid+"";
		
			xmlhttpp.open("POST", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		if (command == "validate") {

			var empid=document.getElementById("employee").value;
			var designation=document.getElementById("desg_id").value;
			var officeid=document.getElementById("txtOffId").value;
			var memono=document.getElementById("memono").value;
			var memodate=document.getElementById("memodate").value;
			var memogist=document.getElementById("memogist").value;
			
			var naturememo="";
			for (var i=0; i < document.chargememo.naturememo.length; i++)
			   {
			   if (document.chargememo.naturememo[i].checked)
			      {
				   naturememo = document.chargememo.naturememo[i].value;
			      }
			   }
			var authorityname=document.getElementById("authorityname").value;
			var authoritydesignation=document.getElementById("authoritydesignation").value;
			
			var memostatus=document.getElementById("memostatus").value;
			var memoid=document.getElementById("memoid").value;
		
			var remarks=document.getElementById("remarks").value;
			
			url11 = "../../../../DP_Charge_Memo_Validate?command=validate&empid="+empid+"&designation="+designation+"&memono="+memono+"&memodate="+memodate+"&memogist="+memogist+"&naturememo="+naturememo+"&authorityname="+authorityname+"&authoritydesignation="+authoritydesignation+"&memostatus="+memostatus+"&remarks="+remarks+"&officeid="+officeid+"&memoid="+memoid+"";
		
			xmlhttpp.open("POST", url11, true);
			xmlhttpp.onreadystatechange = stateChanged;
			xmlhttpp.send(null);
			
			
			
		} 
		
}


function clearAll()
{
	try{
	document.getElementById("memoid").selectedIndex=0;
	document.getElementById("memoid").length=1;
	document.getElementById("remarks").value="";
	document.getElementById("memostatus").selectedIndex=0;
	document.getElementById("authoritydesignation").value="";
	document.getElementById("authorityname").value="";
	document.getElementById("memogist").value="";
	document.getElementById("memodate").value="";
	document.getElementById("memono").value="";
	//document.getElementById("memono").length=1;
	document.getElementById("desg_id").value="";
	document.getElementById("employee").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	for (var i=0; i < document.chargememo.naturememo.length; i++)
	   {
	  
		 document.chargememo.naturememo[i].checked=false;
	     
	   }
	}
	catch(f)
	{
		alert(f);
	}
	
}
function stateChanged() {
	
	 
	if (xmlhttpp.readyState == 4) {
		if (xmlhttpp.status == 200) {
			
			 var i=0;
  	 
  	  
  	    var responsee="";
  	  responsee = xmlhttpp.responseXML.getElementsByTagName("response")[0];
			command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			flag1 = responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
			
		
			if (command1 == "empdetails") {
			
				if (flag1 == 'success') {
					
					document.getElementById("emp_name").value=responsee.getElementsByTagName("empname")[0].firstChild.nodeValue;	
					document.getElementById("desg_name").value=responsee.getElementsByTagName("designation")[0].firstChild.nodeValue;	
					document.getElementById("desg_id").value=responsee.getElementsByTagName("designationid")[0].firstChild.nodeValue;	
					call('loadmemoid');
				}
			}
			
			if (command1 == "Add") {
				
				if (flag1 == 'success') {
					
					alert('Successfully Added');
					clearAll()
					
				}else{
					alert('Erro in insert');
					clearAll()
				}
			}
			if (command1 == "update") {
				
				if (flag1 == 'success') {
					
					alert('Successfully Updated');
					clearAll()
					
				}else{
					alert('Erro in Update');
					clearAll()
				}
			}if (command1 == "validate") {
				
				if (flag1 == 'success') {
					
					alert('Successfully validated');
					clearAll()
					
				}else{
					alert('Erro in validate');
					clearAll()
				}
			}
			
			if (command1 == "loaddata") {
				
				if (flag1 == 'success') {
			var employee=document.getElementById("employee");  
                   
                    clear_Combo(employee);
                     var child=employee.childNodes;
                    // var childone=txtsltype.childNodes;
                     for(var i=child.length-1;i>1;i--)
                     {
                  	   	  txtUnitId.removeChild(child[i]);
                     }      
                    /* for(var i=childone.length-1;i>1;i--)
                     {
                  	   txtsltype.removeChild(child[i]);
                     }   */
                     var items_id=new Array();
                     var items_name=new Array();                                    
                     var oid=responsee.getElementsByTagName("empid");
                     for(var k=0;k<oid.length;k++)
                     {
                            items_id[k]=responsee.getElementsByTagName("empid")[k].firstChild.nodeValue;
                            items_name[k]=responsee.getElementsByTagName("empname")[k].firstChild.nodeValue;			       	                                                  
                            var option=document.createElement("OPTION");
                            option.text=items_name[k];
                            option.value=items_id[k];
                            try
                            {
                            	employee.add(option);
                          	 
                            }
                            catch(errorObject)
                            {
                          	  
                            	employee.add(option,null);
                               
                            }
                     }
					
					
					
				}
			}if (command1 == "loadmemoid") {
				
				if (flag1 == 'success') {
			     var employee=document.getElementById("memoid");  
                   
                    clear_Combo(employee);
                     var child=employee.childNodes;
                    // var childone=txtsltype.childNodes;
                     for(var i=child.length-1;i>1;i--)
                     {
                  	   	  txtUnitId.removeChild(child[i]);
                     }      
                    /* for(var i=childone.length-1;i>1;i--)
                     {
                  	   txtsltype.removeChild(child[i]);
                     }   */
                     var items_id=new Array();
                     var items_name=new Array();                                    
                     var oid=responsee.getElementsByTagName("memoid");
                     for(var k=0;k<oid.length;k++)
                     {
                            items_id[k]=responsee.getElementsByTagName("memoid")[k].firstChild.nodeValue;
                           // items_name[k]=responsee.getElementsByTagName("empname")[k].firstChild.nodeValue;			       	                                                  
                            var option=document.createElement("OPTION");
                            option.text=items_id[k];
                            option.value=items_id[k];
                            try
                            {
                            	employee.add(option);
                          	 
                            }
                            catch(errorObject)
                            {
                          	  
                            	employee.add(option,null);
                               
                            }
                     }
					
					
					
				}
			}
			if (command1 == "loadmemodetails") {
				
				if (flag1 == 'success') {
					
					document.getElementById("memono").value=responsee.getElementsByTagName("memono")[0].firstChild.nodeValue;	
					document.getElementById("memodate").value=responsee.getElementsByTagName("memodate")[0].firstChild.nodeValue;	
					document.getElementById("memogist").value=responsee.getElementsByTagName("memogist")[0].firstChild.nodeValue;	
					document.getElementById("authorityname").value=responsee.getElementsByTagName("authname")[0].firstChild.nodeValue;	
					document.getElementById("authoritydesignation").value=responsee.getElementsByTagName("authdesig")[0].firstChild.nodeValue;	
					document.getElementById("remarks").value=responsee.getElementsByTagName("remarks")[0].firstChild.nodeValue;	
						var naturmemo=Trim(responsee.getElementsByTagName("naturememo")[0].firstChild.nodeValue);	
						
					for (var i=0; i < document.chargememo.naturememo.length; i++)
					   {
					   if (document.chargememo.naturememo[i].value==naturmemo)
					      {
						 document.chargememo.naturememo[i].checked=true;
					      }
					   }
					
				}
			}
			
		}
	}
}

function Trim(str)

{

    while (str.substring(0,1) == ' ') // check for white spaces from beginning

    {

        str = str.substring(1, str.length);

    }

    while (str.substring(str.length-1, str.length) == ' ') // check white space from end

    {

        str = str.substring(0,str.length-1);

    }

   

    return str;

}

function clear_Combo(combo)
{       
        var cmbSL_Code=document.getElementById(combo.id);   
        cmbSL_Code.innerHTML="";
        var option=document.createElement("OPTION");
        option.text="--Select--";
        option.value="";
        try
        {
        	cmbSL_Code.add(option);
        }catch(errorObject)
        {
        	cmbSL_Code.add(option,null);
        } 
}

