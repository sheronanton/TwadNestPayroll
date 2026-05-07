
var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var items5=new Array();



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

function Checking()
{
	if(document.getElementById("sanprocno").value=="")
	{
		alert("Enter Sanction Proceeding No.");
		return false;
	}
	else if(document.getElementById("sanprocdate").value=="")
	{
		alert("Enter Sanction Proceeding Date");
		return false;
	}
	else 
		return true;
}


function getsubgroup(){
	
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id");
    var child=pay_subgroup_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_subgroup_id.removeChild(child[c]);
    }
var url="../../../../Hrm_Emp_Increment_Master_Updation?command=getsubgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}

function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="UpdateQuarter")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	clear_all();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="ValidateQuarter")
	              {

	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");	   
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              else if(command=="getQuarter")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){
	            	  var quarter=baseresponse.getElementsByTagName("quarterNo")[0].firstChild.nodeValue;
	            	  var SANC_PROC_NO=baseresponse.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue;
	            	  var SAN_PROC_DATE=baseresponse.getElementsByTagName("SAN_PROC_DATE")[0].firstChild.nodeValue;
	            	  var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
	            	 document.getElementById("increment_qtr").value=quarter;
	            	 document.getElementById("sanprocno").value=SANC_PROC_NO;
	            	 document.getElementById("sanprocdate").value=SAN_PROC_DATE;
	            	 if(PROCESS_FLOW_ID=="FR"){
	            		 alert("Record Validated");
		            	  document.getElementById("CmdUpdate").disabled=true;
		            	  document.getElementById("CmdValidate").disabled=true;
	            	 }
	            	 else
	            	 {
	            		 document.getElementById("CmdUpdate").disabled=false;
		            	  document.getElementById("CmdValidate").disabled=false;
	            	 }
	            	  }
	            	  else
	            	  {
	            		  document.getElementById("increment_qtr").selectedIndex=0;
	 	            	 document.getElementById("sanprocno").value="";
	 	            	 document.getElementById("sanprocdate").value="";
	            		  document.getElementById("CmdUpdate").disabled=false;
		            	  document.getElementById("CmdValidate").disabled=false;
	            	  }
	            	 
	              }
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
	              
	              
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";
	            		document.getElementById("desg_name").value="";            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	            	
	            		  met();
	            	  }
	            	  else{
	            		  alert("Employee ID not belongs to this paybill group");
	            		  clear_all();
	            	  }
	              }
	              
	              else if(command=="getEmployee"){
	            	             	
	            	 loadeRow(baseresponse);
	              }
	              
	              else if(command=="Update")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");	   
	            	    	document.getElementById("pay_subgroup_id").selectedIndex=0;
	            	    	document.getElementById("sanprocno").value="";
	            	    	document.getElementById("sanprocdate").value="";
	            	    	try
	            	    	{
	            	    	document.getElementById("san_emp").innerHTML="";
	            	    	}
	            	    	catch(err)
	            	    	{
	            	    		document.getElementById("san_emp").innerText="";
	            	    	}
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("Process Failure");
	            	    }
	              }
	              else if(command=="Validate")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");	   
	            	    	document.getElementById("pay_subgroup_id").selectedIndex=0;
	            	    	try
	            	    	{
	            	    	document.getElementById("san_emp").innerHTML="";
	            	    	}
	            	    	catch(err)
	            	    	{
	            	    		document.getElementById("san_emp").innerText="";
	            	    	}
	            	    }
	            	    else
	            	    {
	            	    	alert("Process Failure");
	            	    }
	              }
	              
	              
	              
		}
	}
}

function clear_all()
{
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("sanprocno").value="";
	document.getElementById("sanprocdate").value="";
	document.getElementById("increment_qtr").selectedIndex=0;
	document.getElementById("CmdUpdate").disabled=false;
	  document.getElementById("CmdValidate").disabled=false;
	//document.getElementById("change_increment_qtr").selectedIndex=0;
	

}
function loadRow(baseResponse)
{
	
	   try
		{
		document.getElementById("san_emp").innerHTML="";
		}
		catch(err)
		{
			document.getElementById("san_emp").innerText="";
		}	 
		var sancproc=baseResponse.getElementsByTagName("SANC_PROC_NO")[0].firstChild.nodeValue; 
		var sancdate=baseResponse.getElementsByTagName("SAN_PROC_DATE")[0].firstChild.nodeValue; 
		   document.getElementById("sanprocno").value=sancproc;
		   document.getElementById("sanprocdate").value=sancdate;

	   var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	   
	              if(flag=="success")
	              {         
	                        var tbody=document.getElementById("san_emp");
	                        var t=0;
	                        for(t=tbody.rows.length-1;t>=0;t--)
	                        {
	                           tbody.deleteRow(0);
	                        }
	                        var len = response.getElementsByTagName("EMPLOYEE_ID").length;
	                            
	                            items1=new Array();
	                            items2=new Array();
	                            items3=new Array();
	                            items4=new Array();
	                     for(var k=0;k<len;k++)
	                    {
	                          var EMPLOYEE_ID=baseResponse.getElementsByTagName("EMPLOYEE_ID");
	                          var emp_name=baseResponse.getElementsByTagName("emp_name");
	                          var DESIGNATION=baseResponse.getElementsByTagName("DESIGNATION");
	                          var INCREMENTQTR=baseResponse.getElementsByTagName("INCREMENTQTR");
	                           
	                            items1[k]=EMPLOYEE_ID.item(k).firstChild.nodeValue;
	                            items2[k]=emp_name.item(k).firstChild.nodeValue;
	                            items3[k]=DESIGNATION.item(k).firstChild.nodeValue;
	                            items4[k]=INCREMENTQTR.item(k).firstChild.nodeValue;
	                            items5[k]="select_"+k;
	                           
	                            
	                            
	                    }
	                    
	                    totalblock=0;
	                    if(items1.length>0)
	                    {
	                            totalblock=parseInt(items1.length/__pagination);
	                            if(items1.length%__pagination!=0)
	                            {
	                                    totalblock=totalblock+1;
	                            }
	                            
	                            
	                            var cmbpage=document.getElementById("cmbpage");
	                           
	                           try{ cmbpage.innerHTML="";
	                           }catch(e){
	                            cmbpage.innerText="";
	                           }
	                             
	                            
	                            for(i=1;i<=totalblock;i++)
	                            {
	                                    var option=document.createElement("OPTION");
	                                    option.text=i;
	                                    option.value=i;
	                                    try
	                                    {
	                                        cmbpage.add(option);
	                                    }catch(errorObject)
	                                    {
	                                    cmbpage.add(option,null);
	                                    }
	                            }                                 
	                            loadPage(1);
	                    }
	             }
	             else
	             {
	                     alert("Failed to Load Values");
	             }   
	             var flowview=baseResponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue; 
	              if(flowview=='FR')
	              {
	            	  alert("Record Validated");
	            	  document.getElementById("CmdUpdate").disabled=true;
	            	  document.getElementById("CmdValidate").disabled=true;
	            	  
	              }
	              
	              
	              
	 
}

function loadPage(page)
{
	
	if(document.getElementById("pay_subgroup_id").selectedIndex==0)
	{
		alert("Please Select Subgroup Id");
	}
	else
	{

    var i=0;
    var c=0;
    var p=__pagination*(page-1);
    //alert(page);
     var tbody=document.getElementById("san_emp");
              try{tbody.innerHTML="";}
          catch(e) {tbody.innerText="";}
   // document.frmMasterRoles.cmbpagination.selectedIndex=page-1;
   document.getElementById("cmbpage").selectedIndex=page-1;
    for(i=p;i<items1.length && c<__pagination;i++)
    {
                c++;

                //alert( items5[i]); 
            var tbody=document.getElementById("san_emp");
             var mycurrent_row=document.createElement("TR");
             mycurrent_row.id=items1[i];
            
             
                var rollidcell =document.createElement("TD");  
                    
                
                 var RollId=document.createTextNode(items1[i]);                         
                 rollidcell.appendChild(RollId);   
                 rollidcell.align="center";
                 mycurrent_row.appendChild(rollidcell);  
             
                 var rollnamecell =document.createElement("TD");    
                 var RollName=document.createTextNode(items2[i]);                         
                 rollnamecell.appendChild(RollName);       
                 mycurrent_row.appendChild(rollnamecell);  
                 
                 var rollcatcell =document.createElement("TD");    
                 var cat=document.createTextNode(items3[i]);                         
                 rollcatcell.appendChild(cat);       
                 mycurrent_row.appendChild(rollcatcell); 
                 
                 var rollcatcell =document.createElement("TD");   
                 var select=document.createElement("select"); 

                 select.setAttribute("name", items5[i]);
                 select.setAttribute("id", items5[i]);
                 select.setAttribute("onchange", "newfun('"+i+"');");
                 sele=select.getAttribute("id");
                
                  
                 select.options[0] = new Option("JAN-MAR","1");
                 select.options[1] = new Option("APR-JUN","2");
                 select.options[2] = new Option("JUL-SEP","3");
                 select.options[3] = new Option("OCT-DEC","4");


                             //   alert(items4[i]);       
                    rollcatcell.appendChild(select);   
                    rollcatcell.align="center";
                    mycurrent_row.appendChild(rollcatcell);               

                 
                 
                 
                 
                 tbody.appendChild(mycurrent_row); 
                 document.getElementById(sele).value=items4[i];
                 
    }
   var cell=document.getElementById("divcmbpage");
        cell.style.display="block";
   var cell=document.getElementById("divpage");
        cell.style.display="block";
        cell.innerText= ' / ' +totalblock;
    if(page<totalblock)
    {
        var cell=document.getElementById("divnext");
        cell.style.display="block";
        try{cell.innerHTML="";}
          catch(e) {cell.innerText="";}
         var anc=document.createElement("A");
        var url="javascript:loadPage("+(page+1)+")";
        anc.href=url;
        var txtedit=document.createTextNode("<<Next>>");
        anc.appendChild(txtedit);
        cell.appendChild(anc);
    }
    else
    {
        var cell=document.getElementById("divnext");
        cell.style.display="none";
        try{cell.innerHTML="";}
          catch(e) {cell.innerText="";}
    
    }
     if(page>1)
    {
        var cell=document.getElementById("divpre");
        cell.style.display="block";
        try{cell.innerHTML="";}
          catch(e) {cell.innerText="";}
         var anc=document.createElement("A");
        var url="javascript:loadPage("+(page-1)+")";
        anc.href=url;
        var txtedit=document.createTextNode("<<Previous>>");
        anc.appendChild(txtedit);
        cell.appendChild(anc);
    }
    else
    {
        var cell=document.getElementById("divpre");
        cell.style.display="none";
        try{cell.innerHTML="";}
          catch(e) {cell.innerText="";}
    
    }
	}

}


function newfun(i)
{
	//alert(i);
	//alert(items5[i]);
	//alert(items4[i]);
	items4[i]=document.getElementById(items5[i]).value;
	//alert(items4[i]);
}


function changepage()
{
var page=document.getElementById("cmbpage").value;
loadPage(parseInt(page));
}


function changepagesize()
{

           __pagination=document.getElementById("cmbpagination").value;
            var v=document.getElementsByName("sel");
        if(v && items2)
        {
                            totalblock=0;
                            if(items1.length>0)
                            {
                                    totalblock=parseInt(items1.length/__pagination);
                                    if(items1.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                             
                            }
                             loadPage(1);
        }
           
}













function loadeEmployee(req)
{
	if(req.readyState==4)
    { 
    	
        if(req.status==200)
        { 
	
	
        	 response=req.responseXML.getElementsByTagName("response")[0];
      
        	 loadRow(response);
   
          statusflag=true;
   
        }
    }
}


function met()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
   
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn;
  
    xmlhttp.open("GET", urlhh, true);
    xmlhttp.onreadystatechange = function()
    {
        if(xmlhttp.readyState==4)
        {
          if(xmlhttp.status==200)
          {
            
               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
               document.getElementById("emp_name").value=responsee.getElementsByTagName("name")[0].firstChild.nodeValue;
               document.getElementById("desg_name").value=responsee.getElementsByTagName("desg")[0].firstChild.nodeValue;
               if(document.increment_change.formstat.value=="Add")
               {
              	    	 getIncrement();
               }
                
          }
        }
       
    };
    xmlhttp.send(null);
    }
   
}
function getIncrement()
{
	emp_id=document.getElementById("txtEmployeeid").value;
	var url="../../../../Hrm_Emp_Increment_Master_Updation?command=getQuarter&emp_id="+emp_id;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	processResponse(req);
	    };
	    req.send(null);
	
	
}

function loadsubgroup(baseresponse){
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

function getEmployee(){
	document.getElementById("CmdUpdate").disabled=false;
	document.getElementById("CmdValidate").disabled=false;
	
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	var group_id=document.getElementById("pay_group_id").value;
	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
	
	

    var url="../../../../Hrm_Emp_Increment_Master_Updation?command=getEmployee&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id+"&pay_subgroup_id="+pay_subgroup_id;

	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	loadeEmployee(req);
	    };
	    req.send(null);
}


function callserver(command)
{
	var valid=Checking();
	
	if(valid)
	{
	
	var id_val=0;
	var emp_id="";
	   var name="";
	   var surl="";
    var sancprocno=document.getElementById("sanprocno").value;
    var sancdate=document.getElementById("sanprocdate").value;
	var currRow = document.getElementById("san_emp").rows.length;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var off_id=document.getElementById("cmbOffice_code").value;
	

	var myarray=new Array();
	myarray="";
	
	
	for( var i=0;i<items1.length;i++){

		myarray=myarray+items1[i]+",";
	
		myarray=myarray+items4[i]+",";
		
	}
	var r=myarray.lastIndexOf(",");
	myarray=myarray.slice(0, r);
   
	
	if(command=="Update")
	{
			    
		var url="../../../../Hrm_Emp_Increment_Master_Updation?command=Update&value="+myarray+"&sancprocno="+sancprocno+"&sancdate="+sancdate+"&unit_code="+unit_code+"&off_id="+off_id;
		//alert(url);
			 var req=getTransport();
			    req.open("POST",url,true);
			    req.onreadystatechange=function()
			    {
			        processResponse(req);
			    };
			    req.send(null);
	   

	}
	else if(command=="Validate")
	{
		var url="../../../../Hrm_Emp_Increment_Master_Updation?command=Validate&value="+myarray+"&sancprocno="+sancprocno+"&sancdate="+sancdate+"&unit_code="+unit_code+"&off_id="+off_id;
		
		 var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		        processResponse(req);
		    };
		    req.send(null);
	}
	}
	
}


function UpdateQuarter()
{
	//alert("update");
	var Employeeid = document.getElementById("txtEmployeeid").value;
	var increment_qtr=document.getElementById("increment_qtr").value;
	 var sancprocno=document.getElementById("sanprocno").value;
	    var sancdate=document.getElementById("sanprocdate").value;
	//var change_increment_qtr=document.getElementById("change_increment_qtr").value;
	
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;

	var url="../../../../Hrm_Emp_Increment_Master_Updation?command=UpdateQuarter&Employeeid="+Employeeid+"&increment_qtr="+increment_qtr;//+"&change_increment_qtr="+change_increment_qtr;
	    url=url+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code+"&sancprocno="+sancprocno+"&sancdate="+sancdate;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	
}


function ValidateQuarter()
{
	var Employeeid = document.getElementById("txtEmployeeid").value;
	var increment_qtr=document.getElementById("increment_qtr").value;
	 var sancprocno=document.getElementById("sanprocno").value;
	    var sancdate=document.getElementById("sanprocdate").value;
//	var change_increment_qtr=document.getElementById("change_increment_qtr").value;
	
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;

	var url="../../../../Hrm_Emp_Increment_Master_Updation?command=ValidateQuarter&Employeeid="+Employeeid+"&increment_qtr="+increment_qtr;//+"&change_increment_qtr="+change_increment_qtr;
	    url=url+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code+"&sancprocno="+sancprocno+"&sancdate="+sancdate;
	 var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}






