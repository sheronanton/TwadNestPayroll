var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;

var PAYELEMENT="";
var EMPNAME="",SANOFF_NAME="",DESIGNATIONS="";
var eid_arr=new Array();
var lta_code=new Array();
var san_pro_no=new Array();
var san_pro_date=new Array();
var san_office_id=new Array();
var pay_element_id_arr=new Array();
var san_amt_arr=new Array();
var design_arr=new Array();
var office_arr=new Array();
var ename_arr=new Array();
//var eid_arr=new Array();

var pagesizes;

var baseresponse=null;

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




function dateseparator(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
        //alert(unicode);
        //if(unicode !=8)
        
        if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
        {
            if(t.value.length==2 || t.value.length==5)
                t.value=t.value + '/';
             if (unicode<48||unicode>57 ) 
                return false ;
        }
       

}


var winjob;

function jobpopup()
{
    if (winjob && winjob.open && !winjob.closed) 
    {
       winjob.resizeTo(500,500);
       winjob.moveTo(250,250); 
       winjob.focus();
    }
    else
    {
        winjob=null
    }
        
    winjob= window.open("../../../../org/HR/HR1/OfficeMaster/jsps/JobPopupJSP.jsp","JobSearch","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    winjob.moveTo(250,250);  
    winjob.focus();
    
}

function doParentJob(jobid,deptid,name)
{
    //alert("name "+name +" jobid      "+jobid);
    document.getElementById('sanction_office_id').value=jobid;
    document.getElementById('sanction_office_name').value=name;
    doFunction_office('office',jobid,name);
    //document.audit_para_details.txtEmployeeid.disabled=true; 
    
}

function doFunction_office(Command,param)
{
//alert(Command + ' == ' +param );
	
	if(param.length<4)
	{
		
		alert("Wrong office id");
		return;
	}
	
	if(Command=="office")
	  {
		
	            var oid=param;
	            
	            var url="../../../../Create_Transfer_OrderServ?Command=office&oid="+oid;
	            //alert(url);
	            var req=getTransport();
	            req.open("GET",url,true); 
	            req.onreadystatechange=function()
	            {
	            	if(req.readyState==4)
	                {
	                  if(req.status==200)
	                  {
	            	
	            	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	            	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  
	            	  if(flag=="success")
	            	  {
	            		  document.getElementById("sanction_office_name").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
	            		  SANOFF_NAME=baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;
	            	  return true;
	            	  }
	            	  else
	            	  {
	            	    // alert("Office Id '"+oid+"' doesn't Exists");
	            	     
	            	                document.getElementById("sanction_office_id").value="";
	            	                document.getElementById("sanction_office_name").value="";
	            	                return false;

	            	  }
	            	  //var EMPNAME,SANOFF_NAME,DESIGNATIONS;
	            	  //document.getElementById("sanction_office_name").value=SANOFF_NAME;
	            }
	  }

	            } ;
	                   if(window.XMLHttpRequest)
	                        req.send(null);
	                else req.send();
	                    
	   }

}

function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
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
    for(i=month-1;i>month-7;i--)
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
    
   
   
}


function Load_pay_element(lta_type)
{

	var lta_type=document.getElementById("lta_type").value;

	
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	   var url="../../../../Hrm_LTA_Sanction_Mst?command=get_pay_element";
	   url=url+"&EMPLOYEE_ID="+EMPLOYEE_ID+"&lta_type="+lta_type;
//alert(url);
	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
}

function show_grid()
{
var acc_unit_for_Office_code=document.getElementById("cmbOffice_code").value;

	
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	   var url="../../../../Hrm_LTA_Sanction_Mst?command=load_grid";
	   url=url+"&acc_unit_for_Office_code="+acc_unit_for_Office_code;
//alert(url);
	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
}


function loadvalue(eid,lta_type,proceed_no,proceeding_date,sanction_office_id,pay_elementID,sanction_amt,desingation,officename,enames)
{
	
	document.getElementById("txtEmployeeid").value=eid;
	//document.getElementById("emp_name").value="";
	//document.getElementById("desg_name").value="";
	 document.getElementById("lta_type").value=lta_type;
	 
	 document.getElementById("proceeding_no").value=proceed_no;
	 
	 document.getElementById("proceeding_Date").value=proceeding_date;
	 document.getElementById("sanction_amt").value=sanction_amt;
	 document.getElementById("sanction_office_id").value=sanction_office_id;
	 Load_pay_element(lta_type);
	 //alert(pay_elementID);
	 PAYELEMENT=pay_elementID;
	 
	 //emp_check();
	 //var EMPNAME="",SANOFF_NAME="",DESIGNATIONS="";
	 //alert(EMPNAME+" ==  "+DESIGNATIONS);
	 document.getElementById("emp_name").value=enames;
	 document.getElementById("desg_name").value=desingation;
	 //EMPNAME=enames;
	 //DESIGNATIONS=desingation;
	 
	 
	 //doFunction_office('office',sanction_office_id);
	 document.getElementById("sanction_office_name").value=officename;
	 //alert(SANOFF_NAME+" ==  "+SANOFF_NAME);
	 //SANOFF_NAME=officename;
	 //check();
	 
	 disable();
	 
	
}

function disable()
{
	 document.getElementById("CmdAdd").disabled=true;
	 document.getElementById("CmdUpdate").disabled=false;
	 document.getElementById("CmdDelete").disabled=false;
	 document.getElementById("CmdValidate").disabled=false;
	 
	 document.getElementById("txtEmployeeid").readOnly=true;
	 document.getElementById("lta_type").disabled=true;
	 document.getElementById("pay_elements").disabled=true;
}

function  ExistDetails()
{

	var element=document.getElementById("earning_ele").value;

	var SALARY_YEAR=document.getElementById("syear").value;
	var SALARY_MONTH=document.getElementById("smonth").value;
	var slno_no=document.getElementById("slno_no").value;
	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
	   var url="../../../../Hrm_LTA_Sanction_Mst?command=details&SALARY_YEAR="+SALARY_YEAR+"&SALARY_MONTH="+SALARY_MONTH;
	   url=url+"&EMPLOYEE_ID="+EMPLOYEE_ID+"&PAY_ELEMENT_ID="+element+"&slno_no="+slno_no;

	   var req=getTransport();
 	    req.open("GET",url,true);
 	    req.onreadystatechange=function()
 	    {
 	        processResponse(req);
 	    };
 	    req.send(null);
	
	
}
function getpayelement(){
	var sub_type=document.getElementById("earning_sub_type").value;
	var earning_ele=document.getElementById("earning_ele");
    var child=earning_ele.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	earning_ele.removeChild(child[c]);
    }
    
	var url="../../../../Hrm_LTA_Sanction_Mst?command=getpayelement&sub_type="+sub_type;
	

	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
		 }

function process_id(){
	
	 if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Unit Code ");
			return false;
		}
	 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
			alert("Enter Accounting Office Code ");
			return false;
		}
		 else if(document.getElementById("pay_group_id").value=="" || 	document.getElementById("pay_group_id").length==0){
				alert("select Paybill group id");
				return false;
			}
		 else if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
				alert("Enter Year ");
				return false;
			}
		 else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
				alert("Select Month ");
				return false;
			}
		 else{
			
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;
	var pay_group_id=document.getElementById("pay_group_id").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var pay_process_id=document.getElementById("pay_process_id");
    var child=pay_process_id.childNodes;
    for(var c=child.length-1;c>1;c--)
    {
    	pay_process_id.removeChild(child[c]);
    }
	var url="../../../../Hrm_LTA_Sanction_Mst?command=process_id&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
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
var url="../../../../Hrm_LTA_Sanction_Mst?command=getsupgroup&unit_code="+unit_code+"&off_id="+off_id+"&group_id="+group_id;
//alert(url);
	 var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
}




function changepagesize() 
{
	
    pagesizes = document.getElementById("cmbpagination").value;
    var len = baseresponse.getElementsByTagName("count")[0].firstChild.nodeValue;
    //alert(len);
    var cmbpage = document.getElementById("cmbpage");
    try {
        cmbpage.innerHTML = "";
    } catch (e) {
        cmbpage.innerText = "";
    }

    var i = 1;
    for (i = 1; i <= ((len / pagesizes) + 1); i++) 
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
        //alert(document.getElementById("cmbpag").value);
    }
    changepage();

}

function changepage()
{

	
    var tlist = document.getElementById("grid");
    try {
        tlist.innerHTML = "";
    } catch (e) {
        tlist.innerText = "";
    }
    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  var len = baseresponse.getElementsByTagName("count")[0].firstChild.nodeValue;
	  if(flag=="success")
  {
		
    //var len = baseResponse.getElementsByTagName("count").length;

    var pageno = document.getElementById("cmbpage").value;

    var ul = 0, ll = 0;

    ul = pageno * pagesizes;
    ll = ul - pagesizes;


    for ( var i = ll; i < ul; i++) 
    {

		// var AUDIT_PARA_ID = baseResponse.getElementsByTagName("AUDIT_PARA_ID")[i].firstChild.nodeValue;
		 var EMPLOYEE_ID = baseresponse.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		 var ename=baseresponse.getElementsByTagName("ename")[i].firstChild.nodeValue;
		 var design=baseresponse.getElementsByTagName("designation")[i].firstChild.nodeValue;
		 var LTA_CODE = baseresponse.getElementsByTagName("LTA_CODE")[i].firstChild.nodeValue;
		 var lta_desc = baseresponse.getElementsByTagName("lta_desc")[i].firstChild.nodeValue;
		 var SANC_PROC_NO = baseresponse.getElementsByTagName("SANC_PROC_NO")[i].firstChild.nodeValue;
		 var SANC_PROC_DATE = baseresponse.getElementsByTagName("SANC_PROC_DATE")[i].firstChild.nodeValue;
		 var SANCTIONED_AMOUNT = baseresponse.getElementsByTagName("SANCTIONED_AMOUNT")[i].firstChild.nodeValue;
		 var SANCTION_OFFICE_ID = baseresponse.getElementsByTagName("SANCTION_OFFICE_ID")[i].firstChild.nodeValue;
		 var office_name = baseresponse.getElementsByTagName("office_name")[i].firstChild.nodeValue;
		 var PAY_ELEMENT_ID = baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
		 var PAY_ELEMENT_NAME = baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;	      	    		 
		var PROCESS_FLOW_ID = baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		if(SANC_PROC_NO=="null" || SANC_PROC_NO==" " || SANC_PROC_NO=="")
		{
			SANC_PROC_NO="";	
		}
		
		if(SANC_PROC_DATE=="null" || SANC_PROC_DATE==" " || SANC_PROC_DATE=="")
		{
			SANC_PROC_DATE="";	
		}
		
		
		if(SANCTION_OFFICE_ID=="null" || SANCTION_OFFICE_ID==" " || SANCTION_OFFICE_ID=="" || SANCTION_OFFICE_ID=="0" || SANCTION_OFFICE_ID==0)
		{
			SANCTION_OFFICE_ID="";	
		}
		
		
		if(office_name=="null" || office_name==" " || office_name=="")
		{
			office_name="";	
		}
		eid_arr[i]=EMPLOYEE_ID;
		lta_code[i]=LTA_CODE;
		san_pro_no[i]=SANC_PROC_NO;
		san_pro_date[i]=SANC_PROC_DATE;
		san_office_id[i]=SANCTION_OFFICE_ID;
		pay_element_id_arr[i]=PAY_ELEMENT_ID;
		san_amt_arr[i]=SANCTIONED_AMOUNT;
		design_arr[i]=design;
		office_arr[i]=office_name;
		ename_arr[i]=ename;
		 
		 
		 var tr = document.createElement("TR");
       tr.id = seq;
       var td = document.createElement("TD");
       var anc = document.createElement("A");

       if (PROCESS_FLOW_ID == "FR")
       {
           var am = document.createTextNode("Validated");
           td.appendChild(am);
           td.style.color ='green';
			td.align='center';
           tr.appendChild(td);
       }
       else 
       
       {
       
	        	document.getElementById("select").style.display="";
	            var url = "javascript:loadvalue('" + eid_arr[i] + "','"+lta_code[i]+"','" + san_pro_no[i] + "','" + san_pro_date[i] + "','" + san_office_id[i] + "','" + pay_element_id_arr[i] + "','" + san_amt_arr[i] + "','"+design_arr[i]+"','" + office_arr[i] + "','"+ename_arr[i]+"')";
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
       var ename = document.createTextNode(ename);
       td.appendChild(ename);
       td.setAttribute("colspan", "3");
       //td.setAttribute("style", "display:none");
       tr.appendChild(td);
       
       
       var td = document.createElement("TD");
       var lta_desc = document.createTextNode(lta_desc);
       td.appendChild(lta_desc);
       td.setAttribute("colspan", "3");
       tr.appendChild(td);
       
       var td = document.createElement("TD");
       var SANC_PROC_NO = document.createTextNode(SANC_PROC_NO);
       td.appendChild(SANC_PROC_NO);
       tr.appendChild(td);

       
       var td = document.createElement("TD");
       var SANC_PROC_DATE = document.createTextNode(SANC_PROC_DATE);
        td.appendChild(SANC_PROC_DATE);
        tr.appendChild(td);
        
       
       var td = document.createElement("TD");
       var SANCTIONED_AMOUNT = document.createTextNode(SANCTIONED_AMOUNT);
       //td.setAttribute("style", "display:none");
       td.appendChild(SANCTIONED_AMOUNT);
        tr.appendChild(td);

        
        
      
//        var td = document.createElement("TD");
//        var SANCTION_OFFICE_ID = document.createTextNode(SANCTION_OFFICE_ID);
//         td.appendChild(SANCTION_OFFICE_ID);
//         tr.appendChild(td);
         
         var td = document.createElement("TD");
         var office_name = document.createTextNode(office_name);
          td.appendChild(office_name);
          //td.setAttribute("style", "display:none");
          tr.appendChild(td);
        
          var td = document.createElement("TD");
          var PAY_ELEMENT_NAME = document.createTextNode(PAY_ELEMENT_NAME);
           td.appendChild(PAY_ELEMENT_NAME);
           //td.setAttribute("style", "display:none");
           tr.appendChild(td);
           
        
         
           
          
       tlist.appendChild(tr);

       seq++;
       //getdates();
   }
  }
}





function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			      baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	             
	              if(command=="add")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Added Successfully");	   
	            	    	show_grid();
	            	    	clear_detail();
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    	show_grid();
	            	    	clear_detail();
	            	    	//document.getElementById("earning_ele").selectedIndex=0;
	            	    	
	            	    }
	              }
	              else if(command=="update")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record Updated Successfully");
	            	    	show_grid();
	            	    	clear_detail();
	            
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	//	document.getElementById("earning_ele").selectedIndex=0;
	            	    		
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    	show_grid();
	            	    	clear_detail();
	            	    	//document.getElementById("earning_ele").selectedIndex=0;
	            	    	
	            	    }
	              }
	              else if(command=="delete")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  //  alert(flag);
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record deleted Successfully");	  
	            	    	show_grid();
	            	    	clear_detail();
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	//	document.getElementById("earning_ele").selectedIndex=0;
	            	    	
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    	show_grid();
	            	    	clear_detail();
	            	    	//document.getElementById("earning_ele").selectedIndex=0;
	            	    	
	            	    }
	              }
	              else if(command=="validate")
	              {

	            	    var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	 
	            	    if(flag=='success')
	            	    {
	            	    	alert("Record validated Successfully");
	            	    	show_grid();
	            	    	clear_detail();
	            	    	 document.getElementById("CmdAdd").disabled=false;
	            	    	 document.getElementById("CmdUpdate").disabled=true;
	            	    	 document.getElementById("CmdDelete").disabled=true;
	            	    	 document.getElementById("CmdValidate").disabled=true;
	            	    	//	document.getElementById("earning_ele").selectedIndex=0;
	            	    	 
	            	    	 
	            	    }
	            	    else
	            	    {
	            	    	alert("process failure");
	            	    }
	              }
	              
	              else if(command=="load_grid"){
	            	  
	            	  document.getElementById("grid").innerHTML="";
	            	  var tlist=document.getElementById("grid");	            	  
	            	  
	            	  changepage();
	        	      changepagesize();
	        	      
	        	      
	            	  	              }
	              
	              else if(command=="get_pay_element")
	              {
	            	  var payelement = document.getElementById("pay_elements");
//	            	  var length = payelement.options.length;
//	            	  for (i = 0; i < length; i++) {
//	            		  payelement.options[i] = null;
//	            	  }
	            	  document.getElementById('pay_elements').innerHTML = "";
	            	  
	            	  var option=document.createElement("OPTION");
	                  option.text="---select Pay Element--";
	                  option.value="";
	                  try
	                  {
	                	  payelement.add(option);
	                  }catch(errorObject)
	                  {
	                	  payelement.add(option,null);
	                  }
	            	  
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){
	            		  var count=baseresponse.getElementsByTagName("count")[0].firstChild.nodeValue;
	            		  for ( var i = 0; i < count; i++) 
	    	    	        {
	            			  var pay_element_id=baseresponse.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
	     	    	    	 var pay_element_name=baseresponse.getElementsByTagName("pay_element_name")[i].firstChild.nodeValue;
	     	    	    	 
	     	    	    	 var option=document.createElement("OPTION");
	                          option.text=pay_element_name;
	                          option.value=pay_element_id;
	                          //Making Browser Independent
	                          try
	                          {
	                        	  payelement.add(option);
	                          }
	                          catch(errorObject)
	                          {
	                        	  payelement.add(option,null);
	                          }
	    	    	        }
	            		  document.getElementById("pay_elements").value=PAYELEMENT;
	            	  }
	            	  else
	            	  {
	            		  //var ltatype=document.getElementById("lta_type").value;
	            		  alert("There is no payment element under this LTA Type ");
	            	  }
	              }
	          
	              else if(command=="empcheck"){	
	            	  document.getElementById("emp_name").value="";

	            	
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success"){	  
	            		 
	            		
	            		  document.getElementById("emp_name").value=baseresponse.getElementsByTagName("Emp_Name")[0].firstChild.nodeValue;
	            		  document.getElementById("desg_name").value=baseresponse.getElementsByTagName("Designation")[0].firstChild.nodeValue;
	            		 
	            		  EMPNAME=baseresponse.getElementsByTagName("Emp_Name")[0].firstChild.nodeValue;	            		  
	            		  DESIGNATIONS=baseresponse.getElementsByTagName("Designation")[0].firstChild.nodeValue;;
//	            		clear_detail();
//	            		  met();
	            	  }
	            	 
	            	  else{
	            		  
	            		  
	            		  	var emp_id=document.getElementById("txtEmployeeid").value;
	            			
	            			var acc_off_id=document.getElementById("cmbOffice_code").value;
//	            			
	            			document.getElementById("emp_name").value="";
	            			document.getElementById("desg_name").value="";
	            		  alert("Employee ID not belongs to this Accounting Unit Office");
//	            		  var pay_process_id=document.getElementById("slno_no");
//		            	    var child=pay_process_id.childNodes;
//		            	    for(var c=child.length-1;c>=1;c--)
//		            	    {
//		            	    	pay_process_id.removeChild(child[c]);
//		            	    }
//	            			document.getElementById("earning_sub_type").selectedIndex=0;
//		            		document.getElementById("earning_ele").selectedIndex=0;
//	            			document.getElementById("txtEmployeeid").value="";
//	            		  clear_all();
	            	  }
	            	  //var EMPNAME,SANOFF_NAME,DESIGNATIONS;
	            	  //document.getElementById("emp_name").value=EMPNAME;
	            	  //document.getElementById("desg_name").value=DESIGNATIONS;
	              }
	              else if(command=="details"){
	            	  loadDetails(baseresponse);
	              }
	            
	              else if(command=="getpayelement"){
	            	  loadelement(baseresponse);
	              }
	              else if(command=="getsubgroup"){
	            	  loadsubgroup(baseresponse);
	              }
		}
	}
}
function clear_subtype(){
document.getElementById("earning_sub_type").selectedIndex=0;
document.getElementById("earning_ele").selectedIndex=0;
clear_detail();

}
function loadelement(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
         var count=baseresponse.getElementsByTagName("count");
         var itemcombo=document.getElementById("earning_ele");
         for(var i=0;i<count.length;i++)
         {
            var PAY_ELEMENT_ID=baseresponse.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
            var PAY_ELEMENT_NAME=baseresponse.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
            var opt =document.createElement("option"); 
            var text=document.createTextNode(PAY_ELEMENT_NAME);
            opt.setAttribute("value",PAY_ELEMENT_ID);
            opt.appendChild(text);
            itemcombo.appendChild(opt);  
         }
     
    }
	document.getElementById("earning_ele").selectedIndex=0;
	clear_detail();
}
function loadProcess(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {		
		
			var itemcombo=document.getElementById("pay_process_id");       
           var PAY_PROCESS_ID=baseresponse.getElementsByTagName("PAY_PROCESS_ID")[0].firstChild.nodeValue;
           var PAY_PROCESS_DESC=baseresponse.getElementsByTagName("PAY_PROCESS_DESC")[0].firstChild.nodeValue;
           var opt =document.createElement("option"); 
           var text=document.createTextNode(PAY_PROCESS_DESC);
           opt.setAttribute("value",PAY_PROCESS_ID);
           opt.appendChild(text);
           itemcombo.appendChild(opt);  

           getsubgroup();
    }
	else{
		alert("Process flow not belongs to this accounting details");
		getsubgroup();
	}
}
function loadsubgroup(baseresponse){
	document.getElementById("pay_subgroup_id").selectedIndex==0;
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
	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("earning_ele").selectedIndex=0;
	clear_all();
}
function clear_det(){
//	document.getElementById("pay_process_id").value="";
//	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("earning_ele").selectedIndex=0;
	clear_all();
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
      // alert('test11111');     
    winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice_payacting.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}

function doParentEmp(emp,name,designation)
{
	// alert(name);
    //document.frmCurrentPosting.txtEmployeeid.value=emp;
    document.getElementById("txtEmployeeid").value=emp;
    document.getElementById("emp_name").value="";
    document.getElementById("desg_name").value="";
    document.getElementById("slno_no").value="";
    emp_check();
    closeWin();
   // checkforValidId();
    //doFunction('loadempedit','null');
}
function met()
{
  var  xmlhttp =getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    //alert("under method");
    empn=document.getElementById("txtEmployeeid").value;
    var offid=document.getElementById("txtOffId").value;
    if(empn=="")
    {
    }else
    {
    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
    // alert("add url is"+urlhh);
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
                    
                    if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                    {
                    document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                   
                    document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                 //  alert( document.Leave_surrender.formstat.value);                
                    //ExistDetails();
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
function emp_check(){
//	var month=document.getElementById("smonth").value;
	//alert("Hai");
//	if(month==0 || month.length==0){
//		document.getElementById("txtEmployeeid").value="";
//		alert("Select Month");
//	}
//	else{
//	 var pay_process_id=document.getElementById("slno_no");
//	    var child=pay_process_id.childNodes;
//	    for(var c=child.length-1;c>=1;c--)
//	    {
//	    	pay_process_id.removeChild(child[c]);
//	    }
//	if(document.getElementById("syear").value=="" || 	document.getElementById("syear").length==0){
//		alert("Enter year");
//	}
//	else if(document.getElementById("smonth").value=="" || 	document.getElementById("smonth").length==0){
//		alert("select Month");
//	}
//	else{
	var emp_id=document.getElementById("txtEmployeeid").value;
	var unit_code=document.getElementById("cmbAcc_UnitCode").value;
	var acc_off_id=document.getElementById("cmbOffice_code").value;
//	var pay_group_id=document.getElementById("pay_group_id").value;
//	var pay_subgroup_id=document.getElementById("pay_subgroup_id").value;
//	var syear=document.getElementById("syear").value;
//	var smonth=document.getElementById("smonth").value;
//	var smonth=document.getElementById("smonth").value;
	var url="../../../../Hrm_LTA_Sanction_Mst?command=empcheck&unit_code="+unit_code+"&acc_off_id="+acc_off_id+"&emp_id="+emp_id;
//	alert(url);
	var req=getTransport();
	    req.open("GET",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
//	}
//	}
}
function check(){

		servicepopupSR();
}
function   loadDetails(baseresponse){
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(flag=='success')
    {
		var amt_to_be_given=baseresponse.getElementsByTagName("PAY_ELEMENT_VALUE")[0].firstChild.nodeValue;
		var REMARKS=baseresponse.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
		document.getElementById("amt_to_given").value=amt_to_be_given;
		document.getElementById("remark").value=REMARKS;
		if(PROCESS_FLOW_ID=='FR'){
			 alert("Your Record Already validated");
			 document.getElementById("amt_to_given").disabled=true;
				document.getElementById("remark").disabled=true;
    		 document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=true;
	    	 document.getElementById("CmdDelete").disabled=true;
	    	 document.getElementById("CmdValidate").disabled=true;
		}else{
			 document.getElementById("amt_to_given").disabled=false;
				document.getElementById("remark").disabled=false;
			document.getElementById("CmdAdd").disabled=true;
	    	 document.getElementById("CmdUpdate").disabled=false;
	    	 document.getElementById("CmdDelete").disabled=false;
	    	 document.getElementById("CmdValidate").disabled=false;
		}
    }
	else if(flag=="NOT")
		{
			alert("Special Compensatory Allowance not applicable for this Employee");
			document.getElementById("earning_ele").selectedIndex=0;
			clear_detail();
		}
	else{
		clear_detail();
	}
}
function clear_detail(){
	
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	 document.getElementById("lta_type").value="";
	 document.getElementById("pay_elements").value="";
	 document.getElementById("proceeding_no").value="";
	 
	 document.getElementById("proceeding_Date").value="";
	 document.getElementById("sanction_amt").value="";
	 document.getElementById("sanction_office_id").value="";
	 document.getElementById("sanction_office_name").value="";
	 document.getElementById("txtEmployeeid").readOnly=false;
	 document.getElementById("lta_type").disabled=false;
	 document.getElementById("pay_elements").disabled=false;
	 
	 
	document.getElementById("CmdAdd").disabled=false;
	 document.getElementById("CmdUpdate").disabled=true;
	 document.getElementById("CmdDelete").disabled=true;
	 document.getElementById("CmdValidate").disabled=true;
	 //document.getElementById("amt_to_given").disabled=false;
     //document.getElementById("remark").disabled=false;
	
		
}
function clear_all(){


//	document.getElementById("smonth").selectedIndex=0;

	document.getElementById("emp_name").value="";
	document.getElementById("desg_name").value="";
	document.getElementById("amt_to_given").value="";
	 document.getElementById("slno_no").value="";
	 var pay_process_id=document.getElementById("slno_no");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
	clear_detail();
}
function clear_one(){
	document.getElementById("pay_process_id").value="";
	document.getElementById("pay_group_id").value="";
	document.getElementById("pay_subgroup_id").value="";
	document.getElementById("txtEmployeeid").value="";
	document.getElementById("earning_sub_type").selectedIndex=0;
	document.getElementById("earning_ele").selectedIndex=0;
	clear_all();
}
function checkvalidation(){
	if(document.getElementById("cmbAcc_UnitCode").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Unit Code ");
		return false;
	}
 else if(document.getElementById("cmbOffice_code").value=="" || 	document.getElementById("cmbAcc_UnitCode").length==0){
		alert("Enter Accounting Office Code ");
		return false;
	}
 else if(document.getElementById("txtEmployeeid").value=="" || 	document.getElementById("txtEmployeeid").length==0){
		alert("Enter Employee ID");
		return false;
	}
else if(document.getElementById("emp_name").value=="" || 	document.getElementById("emp_name").length==0){
		alert("Enter Employee Name");
		return false;
	}
else if(document.getElementById("desg_name").value=="" || 	document.getElementById("desg_name").length==0){
		alert("Enter Employee Designation");
		return false;
	}
	 else if(document.getElementById("lta_type").value=="" || 	document.getElementById("lta_type").length==0){
			alert("select LTA Type");
			return false;
		}
	 else if(document.getElementById("pay_elements").value=="" || 	document.getElementById("pay_elements").length==0){
			alert("Select Pay Element ");
			return false;
		}
	 else if(document.getElementById("proceeding_no").value=="" || 	document.getElementById("proceeding_no").length==0){
			alert("Enter Proceeding no  ");
			return false;
		}
	 else if(document.getElementById("proceeding_Date").value=="" || 	document.getElementById("proceeding_Date").length==0){
			alert("Enter Proceeding Date");
			return false;
		}
	 else if(document.getElementById("sanction_amt").value=="" || 	document.getElementById("sanction_amt").length==0){
			alert("Enter Sanction amount");
			return false;
		}
	 else if(document.getElementById("sanction_office_id").value=="" || 	document.getElementById("sanction_office_id").length==0){
			alert("Enter Sanction Office Id");
			return false;
		}
	

	 else if(document.getElementById("sanction_office_name").value=="" || 	document.getElementById("sanction_office_name").length==0){
		alert("Enter Sanction Office Name");
		return false;
	}
	 
	 else {			
			return true;
		}
}
function callserver_action(cmd){
	var val=checkvalidation();
	
	if(val==true){
	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var lta_type=document.getElementById("lta_type").value;
	
	var proceeding_no=document.getElementById("proceeding_no").value;
	var proceeding_Date=document.getElementById("proceeding_Date").value;
	var sanction_amt=document.getElementById("sanction_amt").value;
	var sanction_office_id=document.getElementById("sanction_office_id").value;
	var pay_elements=document.getElementById("pay_elements").value;
	
//	var PAY_BILL_GROUP_ID=document.getElementById("pay_group_id").value;
//	var PAY_BILL_SUBGROUP_ID=document.getElementById("pay_subgroup_id").value;
//	var EMPLOYEE_ID=document.getElementById("txtEmployeeid").value;
//	var amt_to_given=document.getElementById("amt_to_given").value;
//	var remarks=document.getElementById("remark").value;
//	var slno=document.getElementById("slno_no").value;
	var url="../../../../Hrm_LTA_Sanction_Mst?command="+cmd+"&txtEmployeeid="+txtEmployeeid;
	url=url+"&lta_type="+lta_type+"&proceeding_no="+proceeding_no;
	url=url+"&proceeding_Date="+proceeding_Date+"&sanction_amt="+sanction_amt;
	url=url+"&sanction_office_id="+sanction_office_id+"&pay_elements="+pay_elements;
	//alert(url);
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
    {
        processResponse(req);
    };
    req.send(null);
		
	}
}
	


function relieved_eployee(emp_details,brk_prd)
{

	if(emp_details[0]=="SUCCESS")
	{
		var j=0;
	var emp_name=emp_details[2];
	var DESIGNATION=emp_details[3];
	var Pay_Bill_Group_Id=emp_details[4];
	var PAY_BILL_GROUP_Desc=emp_details[5];
	var PAY_BILL_SUBGROUP_ID=emp_details[6];
	var Pay_Bill_Sub_Group_Desc=emp_details[7];
	var PAY_PROCESS_ID=emp_details[9];
	var PAY_PROCESS_DESC=emp_details[10];
	var PAY_PROCESS_STATUS_ID=emp_details[8];

		document.getElementById("emp_name").value="";

		var pay_process_id=document.getElementById("slno_no");
	    var child=pay_process_id.childNodes;
	    for(var c=child.length-1;c>=1;c--)
	    {
	    	pay_process_id.removeChild(child[c]);
	    }
	 
	    PAY_PROCESS_STATUS_ID=parseInt(PAY_PROCESS_STATUS_ID);

		if(PAY_PROCESS_STATUS_ID==7){
			alert("Pay Process Id "+ PAY_PROCESS_DESC +" Freezed for this Month");
			return false;
		}
		else if(PAY_PROCESS_ID==0)
		{
			alert("Pay Process Id didn't create for this Month");
			return false;
		}
		else{
			
	    document.getElementById("emp_name").value=emp_name;
		document.getElementById("pay_subgroup_id").value=PAY_BILL_SUBGROUP_ID+" - "+Pay_Bill_Sub_Group_Desc;
		document.getElementById("pay_group_id").value=Pay_Bill_Group_Id+" - "+PAY_BILL_GROUP_Desc;
		document.getElementById("desg_name").value=DESIGNATION;
		document.getElementById("pay_process_id").value=PAY_PROCESS_ID+" - "+PAY_PROCESS_DESC;
		  
		  
		 
		  var itemcombo=document.getElementById("slno_no");
		  try
		  {
		  for(var i=0;i<parseInt(brk_prd[0]);i++)
	         {
			  	j=j+1;
	            var slno=brk_prd[j];
	        	j=j+1;
	            var FROM_DATE=brk_prd[j];
	        	j=j+1;
	            var TO_DATE=brk_prd[j];
	            var opt =document.createElement("option"); 
	            var text=document.createTextNode(FROM_DATE +" - " + TO_DATE);
	            opt.setAttribute("value",slno);
	            opt.appendChild(text);
	            itemcombo.appendChild(opt);  
	        	j=j+1;
	        	j=j+1;
	        	j=j+1;
	         }
		  }
		  catch(e)
		  {
			  
		  }
		document.getElementById("earning_sub_type").selectedIndex=0;
		document.getElementById("earning_ele").selectedIndex=0;
		clear_detail();
//		  met();
	  }
	  if(brk_prd[0]=="FAIL"){
		  alert("Period Break up id Not found to this Employee id");
		  document.getElementById("txtEmployeeid").value="";
		  var pay_process_id=document.getElementById("slno_no");
  	    var child=pay_process_id.childNodes;
  	    for(var c=child.length-1;c>=1;c--)
  	    {
  	    	pay_process_id.removeChild(child[c]);
  	    }
			document.getElementById("earning_sub_type").selectedIndex=0;
  		document.getElementById("earning_ele").selectedIndex=0;
		  clear_all();
	  }
	  

	
	
	}
	else{
	  
	  alert("Employee ID not belongs to this paybill group");
	 javascript:location.reload(true);
  }
}
