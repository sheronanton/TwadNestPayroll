var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var hracounting=0;
var ccacounting=0;
var hraposition=0;
var emp_data=new Array();
var items5=new Array();
var  items8=new Array();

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
    
    document.getElementById("pay_subgroup_id").selectedIndex=0;
    document.getElementById("txtEmployeeid").value="";
	  document.getElementById("emp_name").value="";
	    document.getElementById("desg_name").value="";
		var san_emp=document.getElementById("san_emp");
	    var child=san_emp.childNodes;
	    for(var c=child.length-1;c>0;c--)
	    {
	    	san_emp.removeChild(child[c]);
	    }
var url="../../../../hrm_emp_paybill_group_entry?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	    	hraResponse(req);
	    };
	    req.send(null);
}

function vali(){
	if(document.getElementById("inc_quarter").value=="" || document.getElementById("inc_quarter").length==0){
		alert("select Increment Quarter");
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

function hraResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
			
		{		
			//alert(req.responseText);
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
	            	    	clear_alldata();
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
	            	    	clear_alldata();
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
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //alert(flag);
	            	  if(flag=="success"){
	            		  var EMPLOYEE_ID=baseresponse.getElementsByTagName("EMPLOYEE_ID")[0].firstChild.nodeValue;
	            		  var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
	            		  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[0].firstChild.nodeValue;
	            		  document.getElementById("txtEmployeeid").value=EMPLOYEE_ID;
	            		    document.getElementById("emp_name").value=emp_name;
	            		    document.getElementById("desg_name").value=DESIGNATION;
	            		    
	            		  getBreakupdetails();
	            	  }
	            	  else{
	            		  alert("Employee Id not belongs to this paybill group id");
	            		  document.getElementById("txtEmployeeid").value="";
	            		  document.getElementById("emp_name").value="";
	            		    document.getElementById("desg_name").value="";
	            			var san_emp=document.getElementById("san_emp");
	            		    var child=san_emp.childNodes;
	            		    for(var c=child.length-1;c>0;c--)
	            		    {
	            		    	san_emp.removeChild(child[c]);
	            		    }
	            		  return false;
	            	  }
	              }
	              else if(command=="breakupdetails"){
	            	//  alert("hello");
	            	  loadbreakupdetails(baseresponse);
	              }
	              else if(command=="checkdetail"){
		            	 //alert("hello");
		            	  loadcheckdetail(baseresponse);
		              }
		}
	}
}
function clear_old(){
	
		var san_emp=document.getElementById("san_emp");
	    var child=san_emp.childNodes;
	    for(var c=child.length-1;c>0;c--)
	    {
	    	san_emp.removeChild(child[c]);
	    }
}
function clear_alldata(){
	document.getElementById("pay_subgroup_id").selectedIndex=0;
	 document.getElementById("txtEmployeeid").value="";
	 document.getElementById("emp_name").value="";
	 document.getElementById("desg_name").value="";
	  document.getElementById("syear").value="";
	 document.getElementById("smonth").selectedIndex=0;
		var san_emp=document.getElementById("san_emp");
	    var child=san_emp.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	san_emp.removeChild(child[c]);
	    }
}
function  loadcheckdetail(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success"){		
		 var count=baseresponse.getElementsByTagName("count");
		 for(var i=0;i<count.length;i++)
         {
			 var slno="";
			 var hra="";
			 var cca="";
			 var id_val=0;
			  var SLNO=baseresponse.getElementsByTagName("ATTENDANCE_BREAKUP_SLNO")[i].firstChild.nodeValue;
			  var ELIGIBLE_HRA_CLASS_CODE=baseresponse.getElementsByTagName("ELIGIBLE_HRA_CLASS_CODE")[i].firstChild.nodeValue;
			  var ELIGIBLE_CCA_CLASS_CODE=baseresponse.getElementsByTagName("ELIGIBLE_CCA_CLASS_CODE")[i].firstChild.nodeValue;
			  var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
			  tbody=document.getElementById("san_emp");
				var row_len=tbody.rows.length;
				row_len=parseInt(row_len);
				//alert(EMPLOYEE_ID);
			  for(var j=0;j<row_len;j++){
					
					id_val=parseInt(id_val)+1;
					var slno="slno_"+id_val;
					//alert(id);
					var hra="hra_"+id_val;
					var cca="cca_"+id_val;
					
					//alert(SLNO);
				var slno_old=document.getElementById(slno).value;
				//alert(slno_old);
//				var hra_break=document.getElementById(hra);
//				var cca_break=document.getElementById(cca);
				if(slno_old==SLNO){
					document.getElementById(hra).value=ELIGIBLE_HRA_CLASS_CODE;
					document.getElementById(cca).value=ELIGIBLE_CCA_CLASS_CODE ;
					if(PROCESS_FLOW_ID=="FR"){
//						document.getElementById(hra).disabled=true;
//						document.getElementById(cca).disabled=true;
						
					}
				}
						
			  }
         }
    }
}
function loadbreakupdetails1(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=="success"){
		 var count=baseresponse.getElementsByTagName("count");
			var san_emp=document.getElementById("san_emp");
		    var child=san_emp.childNodes;
		    for(var c=child.length-1;c>=1;c--)
		    {
		    	san_emp.removeChild(child[c]);
		    }
		    var id_val=0;
      for(var i=0;i<count.length;i++)
      {
    	  var REP_PERD_BREAKUP_SLNO=baseresponse.getElementsByTagName("REP_PERD_BREAKUP_SLNO")[i].firstChild.nodeValue;
    	  var FROM_DATE=baseresponse.getElementsByTagName("FROM_DATE")[i].firstChild.nodeValue;
    	  var TO_DATE=baseresponse.getElementsByTagName("TO_DATE")[i].firstChild.nodeValue;
    	  var OFFICE_NAME=baseresponse.getElementsByTagName("OFFICE_NAME")[i].firstChild.nodeValue;
    	  var employee_id=baseresponse.getElementsByTagName("Employee_id")[i].firstChild.nodeValue;
    	  var employee_name=baseresponse.getElementsByTagName("employee_name")[i].firstChild.nodeValue;
    	  var designation=baseresponse.getElementsByTagName("designation")[i].firstChild.nodeValue;
    	  
     	 id_val=parseInt(id_val)+1;
     	 var itemcombo=document.getElementById("san_emp");
     	var row=document.createElement("tr");
     	 
     	var td5=document.createElement("td");
     	     var empid1=document.createTextNode(employee_id);
     	     td5.appendChild(empid1);
     	     row.appendChild(td5);
     	     
     	     var td6=document.createElement("td");
     	     var name=document.createTextNode(employee_name);
     	     td6.appendChild(name);
     	     row.appendChild(td6);
     	     
     	     td7=document.createElement("td");
     	     var desig=document.createTextNode(designation);
     	     td7.appendChild(desig);
     	     row.appendChild(td7);
     	
     	
     	
     	 var td1=document.createElement("td");
         var emp_id=document.createTextNode(FROM_DATE+"-"+TO_DATE);
         td1.appendChild(emp_id);
         var br=document.createElement("br");
         td1.appendChild(br);
         var off_name=document.createTextNode(OFFICE_NAME);
         td1.appendChild(off_name);
     	td1.setAttribute("align", "left");
     	var slno=document.createElement("input");
     	slno.setAttribute("type", "hidden");
     	slno.setAttribute("id", "slno_"+id_val);
     	slno.setAttribute("value", REP_PERD_BREAKUP_SLNO);
     	td1.appendChild(slno);
     	td1.setAttribute("id", "emp_id_"+id_val);
     	row.appendChild(td1);
         
         var td2=document.createElement("td");
         var hra_count=baseresponse.getElementsByTagName("hra_count");
         var select=document.createElement("select");
         for(var j=0;j<hra_count.length;j++)
         {
        	// alert(j);
        	 var CLASS_CODE=baseresponse.getElementsByTagName("CLASS_CODE")[j].firstChild.nodeValue;
        	 var CLASS_DESC=baseresponse.getElementsByTagName("CLASS_DESC")[j].firstChild.nodeValue;
        	 
        	 select.options[j] = new Option(CLASS_CODE+"-"+CLASS_DESC,CLASS_CODE);
        	
         }
         select.setAttribute("id", "hra_"+id_val);
         td2.setAttribute("align", "center");
         td2.appendChild(select);
     	row.appendChild(td2);
         
         var td3=document.createElement("td");
         var cca_count=baseresponse.getElementsByTagName("cca_count");
         var select1=document.createElement("select");
         for(var k=0;k<cca_count.length;k++)
         {
        	 //alert(k);
        	 var cca_CLASS_CODE=baseresponse.getElementsByTagName("cca_CLASS_CODE")[k].firstChild.nodeValue;
        	 var cca_CLASS_DESC=baseresponse.getElementsByTagName("cca_CLASS_DESC")[k].firstChild.nodeValue;
        	 
        	 select1.options[k] = new Option(cca_CLASS_CODE+"-"+cca_CLASS_DESC,cca_CLASS_CODE);
        	
         }
         select1.setAttribute("id", "cca_"+id_val);
         td3.setAttribute("align", "center");
         td3.appendChild(select1);
     	row.appendChild(td3);
     	itemcombo.appendChild(row);
      }
     // checkRecord();
      
	}
	else{
		alert("No breakup for this Employee Id");
	}
}

function welcome()
{
	var num=document.getElementById("cmbpage").value;
	loadPage(num);
}


function changepagesize()
{
           __pagination=document.getElementById("cmbpagination").value;
        
                         
                                    var cmbpage=document.getElementById("cmbpage");
                                   try{ cmbpage.innerHTML="";
                                   }catch(e){
                                    cmbpage.innerText="";
                                   }
                                    for(i=1;i<=__pagination;i++)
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


function loadbreakupdetails(baseresponse)
{
	
	   try
		{
		document.getElementById("san_emp").innerHTML="";
		}
		catch(err)
		{
			document.getElementById("san_emp").innerText="";
		}	 
		

	   var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	   
	              if(flag=="success")
	              {         
	                        var tbody=document.getElementById("san_emp");
	                        var t=0;
	                        for(t=tbody.rows.length-1;t>=0;t--)
	                        {
	                           tbody.deleteRow(0);
	                        }
	                        var len = baseresponse.getElementsByTagName("Employee_id").length;
	                            
	                            items1=new Array();
	                            items2=new Array();
	                            items3=new Array();
	                            items4=new Array();
	                            items6=new Array();
	                            items7=new Array();
	                            items11=new Array();
	                            items12=new Array();
	                            items13=new Array();
	                            items14=new Array();
	                            emphra=new Array();
	                            empcca=new Array();
	                            hraslabvalue=new Array();
	                            ccaslabvalue=new Array();
	                            hraname=new Array();
	                            ccaname=new Array();
	                            
	                     for(var k=0;k<len;k++)
	                    {
	                      var REP_PERD_BREAKUP_SLNO=baseresponse.getElementsByTagName("REP_PERD_BREAKUP_SLNO");
	                   	  var FROM_DATE=baseresponse.getElementsByTagName("FROM_DATE");
	                   	  var TO_DATE=baseresponse.getElementsByTagName("TO_DATE");
	                   	  var OFFICE_NAME=baseresponse.getElementsByTagName("OFFICE_NAME");
	                   	  var employee_id=baseresponse.getElementsByTagName("Employee_id");
	                   	  var employee_name=baseresponse.getElementsByTagName("employee_name");
	                   	  var designation=baseresponse.getElementsByTagName("designation");
	                      var hra_count=baseresponse.getElementsByTagName("hra_count");
	                      var employeehra=baseresponse.getElementsByTagName("ELIGIBLE_HRA_CLASS_CODE");
	                      var employeecca=baseresponse.getElementsByTagName("ELIGIBLE_CCA_CLASS_CODE");
	                   	  var eligiblehravalue=baseresponse.getElementsByTagName("HRA_CLASS_VALUE");
	                   	  var eligibleccavalue=baseresponse.getElementsByTagName("CCA_CLASS_VALUE");
	                   	  
	                   	  hracounting=hra_count.length;
	                      for(var j=0;j<hra_count.length;j++)
	                      {
	                     	// alert(j);
	                     	 var CLASS_CODE=baseresponse.getElementsByTagName("CLASS_CODE");
	                     	 var CLASS_DESC=baseresponse.getElementsByTagName("CLASS_DESC");
	                     	 
	                     	items11[j]=CLASS_CODE.item(j).firstChild.nodeValue;
	                     	items12[j]=CLASS_DESC.item(j).firstChild.nodeValue;
	                     	
	                      }
	                      var cca_count=baseresponse.getElementsByTagName("cca_count");
	                      ccacounting=cca_count.length;
	                      
	                      for(var m=0;m<cca_count.length;m++)
	                      {
	                     	 //alert(k);
	                     	 var cca_CLASS_CODE=baseresponse.getElementsByTagName("cca_CLASS_CODE");
	                     	 var cca_CLASS_DESC=baseresponse.getElementsByTagName("cca_CLASS_DESC");
	                     	 items13[m]=cca_CLASS_CODE.item(m).firstChild.nodeValue;
	                     	 items14[m]=cca_CLASS_DESC.item(m).firstChild.nodeValue;
	                     	
	                      }
	                   	  
	                   	  
	                   	  
	                            items1[k]=employee_id.item(k).firstChild.nodeValue;
	                            items2[k]=employee_name.item(k).firstChild.nodeValue;
	                            items3[k]=designation.item(k).firstChild.nodeValue;
	                            items4[k]=REP_PERD_BREAKUP_SLNO.item(k).firstChild.nodeValue;
	                            items6[k]=FROM_DATE.item(k).firstChild.nodeValue;
	                            items7[k]=TO_DATE.item(k).firstChild.nodeValue;
	                            emphra[k]=employeehra.item(k).firstChild.nodeValue;
	                            empcca[k]=employeecca.item(k).firstChild.nodeValue;
	                            hraslabvalue[k]=eligiblehravalue.item(k).firstChild.nodeValue;
	                            ccaslabvalue[k]=eligibleccavalue.item(k).firstChild.nodeValue;
	                           
	                            items5[k]="select_"+k;
	                            items8[k]="cca_"+k;
	                            hraname[k]="hravalue_"+k;
	                            ccaname[k]="ccavalue_"+k;
	                            
	                            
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
	          
	              
	              
	              
	 
}




function loadPage(page)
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
                 
                 var rollslnocell=document.createElement("TD");
                 var slno=document.createTextNode(items4[i]+"-"+items6[i]+"-"+items7[i]);
                 rollslnocell.appendChild(slno);
                 mycurrent_row.appendChild(rollslnocell); 
                 
        
                 var rollcatcell =document.createElement("TD");   
                 var select=document.createElement("select"); 

              //   var hra_count=baseresponse.getElementsByTagName("hra_count");
                 
                 select.setAttribute("name", items5[i]);
                 select.setAttribute("id", items5[i]);
                 select.setAttribute("onchange", "newfun('"+i+"');");
                 sele=select.getAttribute("id");
                 for(var j=0;j<hracounting;j++)
                 {
                	// alert(j);
                	
                	 
                	 select.options[j] = new Option(items11[j]+"-"+items12[j],items11[j]);
                	
                 }

                             //   alert(items4[i]);       
                    rollcatcell.appendChild(select);   
                    rollcatcell.align="center";
                    mycurrent_row.appendChild(rollcatcell);      
                    
                    var rollcatcell=document.createElement("TD");
                    var hraselect=document.createElement("input");
                    hraselect.setAttribute("name", hraname[i]);
                    hraselect.setAttribute("id", hraname[i]);
                    hraselect.setAttribute("onchange", "hraslab('"+i+"');");
                    hrasele=hraselect.getAttribute("id");
                    rollcatcell.appendChild(hraselect);   
                    rollcatcell.align="center";
                    mycurrent_row.appendChild(rollcatcell);  
                    

                    var rollcatcell =document.createElement("TD");   
                    var select1=document.createElement("select"); 
                   // var cca_count=baseresponse.getElementsByTagName("cca_count");
                    select1.setAttribute("name", items8[i]);
                    select1.setAttribute("id", items8[i]);
                    hraselect.setAttribute("size", 5);
                    hraselect.setAttribute("maxlength", 5);
                    select1.setAttribute("onchange", "newfuncca('"+i+"');");
                    sele1=select1.getAttribute("id");
                    for(var k=0;k<ccacounting;k++)
                    {
                   	 //alert(k);
                   
                   	 
                   	 select1.options[k] = new Option(items13[k]+"-"+items14[k],items13[k]);
                   	
                    }
                                //   alert(items4[i]);       
                       rollcatcell.appendChild(select1);   
                       rollcatcell.align="center";
                       mycurrent_row.appendChild(rollcatcell);    
                       
                       var rollcatcell=document.createElement("TD");
                       var ccaselect=document.createElement("input");
                       ccaselect.setAttribute("name", ccaname[i]);
                       ccaselect.setAttribute("id", ccaname[i]);
                       ccaselect.setAttribute("size", 5);
                       ccaselect.setAttribute("maxlength", 5);
                       
                       ccaselect.setAttribute("onchange", "ccaslab('"+i+"');");
                       ccasele=ccaselect.getAttribute("id");
                       rollcatcell.appendChild(ccaselect);   
                       rollcatcell.align="center";
                       mycurrent_row.appendChild(rollcatcell);  
                       
                       
                       
                 
                 tbody.appendChild(mycurrent_row); 
                document.getElementById(sele).value=emphra[i];
                document.getElementById(sele1).value=empcca[i];
                document.getElementById(hrasele).value=hraslabvalue[i];
                document.getElementById(ccasele).value=ccaslabvalue[i];
                 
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




function hraslab(i)
{
	hraslabvalue[i]=document.getElementById(hraname[i]).value;
	
	}

function ccaslab(i)
{
	ccaslabvalue[i]=document.getElementById(ccaname[i]).value;
}



function newfun(i)
{
	hraposition=i;
	emphra[i]=document.getElementById(items5[i]).value;
	
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	 
	var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=GetHra&hravalue="+emphra[i]+"&breakup="+items4[i]+"&salary_year="+syear+"&salary_month="+smonth+"&from_date="+items6[i]+"&empid="+items1[i];
		//alert(url);
		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	processResponse(req);
		    };
		    req.send(null);

	
	
	
	
}
function newfuncca(i)
{
	hraposition=i;
	empcca[i]=document.getElementById(items8[i]).value;
	
	
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	 
	var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=GetCca&ccavalue="+empcca[i]+"&breakup="+items4[i]+"&salary_year="+syear+"&salary_month="+smonth+"&from_date="+items6[i]+"&empid="+items1[i];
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
	              //apprise(command);
	           
	              if(command=="Update")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  apprise(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");
	            
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	            	    
	            	    
	            	    window.location.href=window.location.href;
	            	    
	            	    
	            	  /*  try
            	    	{
            	    	document.getElementById("san_emp").innerHTML="";
            	    	}
            	    	catch(err)
            	    	{
            	    		document.getElementById("san_emp").innerText="";
            	    	}*/
	            	    
	            	    
	            	    
	              }
	           
	              else if(command=="Validate")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  apprise(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Validated Successfully");
	            
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	                    }
	            	    window.location.href=window.location.href;
	            /*	    
	            	    document.getElementById("smonth").selectedIndex==0;
	            	    try
            	    	{
            	    	document.getElementById("san_emp").innerHTML="";
            	    	}
            	    	catch(err)
            	    	{
            	    		document.getElementById("san_emp").innerText="";
            	    	}*/
	        
	              }
	              else if(command=="GetHraValue")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=='success')
	            	    {
	            		 var hracodevalue= baseresponse.getElementsByTagName("hra_value")[0].firstChild.nodeValue;
	            		  document.getElementById(hraname[hraposition]).value=hracodevalue;
	            		  hraslab(hraposition);
	            	    }

	              }
	              else if(command=="GetCca")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=='success')
	            	    {
	            		 var ccacodevalue= baseresponse.getElementsByTagName("cca_value")[0].firstChild.nodeValue;
	            		  document.getElementById(ccaname[hraposition]).value=ccacodevalue;
	            		  ccaslab(hraposition);
	            	    }

	              }
		}
	}
}

function checkRecord(){
	 var emp_id= document.getElementById("txtEmployeeid").value;
	 var syear= document.getElementById("syear").value;
	 var smonth= document.getElementById("smonth").value;
	 
	 var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=checkdetail&emp_id="+emp_id+"&syear="+syear+"&smonth="+smonth;
		//alert(url);
		var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		        hraResponse(req);
		    };
		    req.send(null);
}
function nullcheck(){
	validation();
}
function inserRecord(command){
	var val=validation();
	if(val==true){
		
		
		var id_val=0;
		var emp_id="";
		   var name="";
		   var surl="";
	  
		var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
		var cmbOffice_code=document.getElementById("cmbOffice_code").value;
		var pay_group_id=document.getElementById("pay_group_id").value;
		var syear=document.getElementById("syear").value;
		var smonth=document.getElementById("smonth").value;

		var hracode=new Array();
		hracode="";
		var hracellvalue=new Array();
		hracellvalue="";
		var breakupno=new Array();
		breakupno="";
		
		for( var i=0;i<items1.length;i++){
			
			breakupno=breakupno+items1[i]+",";
			breakupno=breakupno+items4[i]+",";
		
			
			
		}
		var r=breakupno.lastIndexOf(",");
		breakupno=breakupno.slice(0, r);
		
		for( var i=0;i<items1.length;i++){

			hracellvalue=hracellvalue+items1[i]+",";
		
			hracellvalue=hracellvalue+hraslabvalue[i]+",";
			
		}
		var r=hracellvalue.lastIndexOf(",");
		hracellvalue=hracellvalue.slice(0, r);
		
		
		
		
			
		
		for( var i=0;i<items1.length;i++){

			hracode=hracode+items1[i]+",";
		
			hracode=hracode+emphra[i]+",";
			
		}
		var r=hracode.lastIndexOf(",");
		hracode=hracode.slice(0, r);
	   
		var ccacode=new Array();
		ccacode="";
		
		var ccacellvalue=new Array();
		ccacellvalue="";
		
		for( var i=0;i<items1.length;i++){

			ccacode=ccacode+items1[i]+",";
		
			ccacode=ccacode+empcca[i]+",";
			
		}
		var r=ccacode.lastIndexOf(",");
		ccacode=ccacode.slice(0, r);
		
		for( var i=0;i<items1.length;i++){

			ccacellvalue=ccacellvalue+items1[i]+",";
		
			ccacellvalue=ccacellvalue+ccaslabvalue[i]+",";
			
		}
		var r=ccacellvalue.lastIndexOf(",");
		ccacellvalue=ccacellvalue.slice(0, r);
		
		
		
		
		
		if(command=="Update")
		{				    
			var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=Update&hravalue="+hracode+"&ccavalue="+ccacode+"&breakup="+breakupno+"&account_unit_id="+cmbAcc_UnitCode+"&account_office_id="+cmbOffice_code+"&salary_year="+syear+"&salary_month="+smonth+"&hraslabvalue="+hracellvalue+"&ccaslabvalue="+ccacellvalue;	   

		}
		else if(command=="Validate")
		{
			    
			var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=Validate&hravalue="+hracode+"&ccavalue="+ccacode+"&breakup="+breakupno+"&account_unit_id="+cmbAcc_UnitCode+"&account_office_id="+cmbOffice_code+"&salary_year="+syear+"&salary_month="+smonth+"&hraslabvalue="+hracellvalue+"&ccaslabvalue="+ccacellvalue;	   

		}
		var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);

		
		
		}
		

}
function getBreakupdetails(){
	 

		 var cmbAcc_UnitCode= document.getElementById("cmbAcc_UnitCode").value;
		 var syear= document.getElementById("syear").value;
		 var smonth= document.getElementById("smonth").value;
		 
		 var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=breakupdetails&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&syear="+syear+"&smonth="+smonth;
			//alert(url);
			var req=getTransport();
			    req.open("POST",url,true);
			    req.onreadystatechange=function()
			    {
			        hraResponse(req);
			    };
			    req.send(null);
		 
		 
		 
	 
	  
}
function servicepopupSR()
{	var val=validation();
	if(val==true){
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
      // alert('test11111');     
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
	}
}
function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
//    document.getElementById("emp_name").value=name;
//    document.getElementById("desg_name").value=designation;
    employee_check();
    //met();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
function validation(){
	 if(document.getElementById("txtOffId").value=="" || 	document.getElementById("txtOffId").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
	 else if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
		 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbOffice_code").length==0){
				alert("Enter Accounting Office Code ");
				return false;
			}
		
	
		 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
				alert("Enter Salary year");
				return false;
			}
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").selectedIndex==0){
				alert("Select Salary Month  ");
				return false;
			}
		 else 
			 return true;
}
function employee_check(){
	
	var val=validation();
	//alert(val);
		if(val==true){
			

	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	
	var url="../../../../Hrm_Pay_Emp_HRA_CCA_Updation_Serv?command=getEmployee&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&emp_id="+emp_id+"&pay_group_id="+pay_group_id+"&pay_subgroup_id="+pay_subgroup_id+"&cmbOffice_code="+cmbOffice_code;
	
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        hraResponse(req);
	    };
	    req.send(null);
		 }
}
function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4){
		alert("Check it your Year ");
		return false;
	}
	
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
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    }
function loadsubgroup(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		//alert("Hai");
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