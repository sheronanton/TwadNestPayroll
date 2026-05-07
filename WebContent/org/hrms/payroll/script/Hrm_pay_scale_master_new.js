//////////////   FOR EMPLOYEE POPUP WINDOW //////////////////////
var group_id="";
var paybillsubgroup="";
var winemp=null;
var my_window;
var jobflag;
var desid;
var GWING=0;
var  GCHECK='no';
var seq=0;
var sgroup=new Array();
var design=new Array();
var pay_band=new Array();
var gradpay=new Array();
var gradeid=new Array();
var remarks=new Array();
var Designid="";
var Gradepay="";
var baseresponse="";
//alert('kkk');





//////////////   FOR JOB POPUP WINDOW //////////////////////
var winjob;







//////////////   FOR JOB POPUP WINDOW1 //////////////////////
var winjob1;





 /*function doParentJob(jobid,deptid)
{

    document.frmCurrentPosting.txtOffice_Id.value=jobid;
    document.frmCurrentPosting.txtDept_Id.value=deptid;
    doFunction('Load','null');
    return true

}*/

window.onunload=function()
{

if (winemp && winemp.open && !winemp.closed) winemp.close();
if (winjob && winjob.open && !winjob.closed) winjob.close();
if (winjob1 && winjob1.open && !winjob1.closed) winjob1.close();
if (my_window && my_window.open && !my_window.closed) my_window.close();

};

///////////////////////////////////////////////////////////////////////////////////


//************list all *************************


var req=false;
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



function getTransport()
{
 var req1 = false;
 try 
 {
       req1= new ActiveXObject("Msxml2.XMLHTTP");
 }
 catch (e) 
 {
       try 
       {
            req1 = new ActiveXObject("Microsoft.XMLHTTP");
       }
       catch (e2) 
       {
            req1 = false;
       }
 }
 if (!req1 && typeof XMLHttpRequest != 'undefined') 
 {
       req1 = new XMLHttpRequest();
 }   

 return req1;
}



function checkdate()
{

        var fromdt=document.frmCurrentPosting.txtDateFrom.value;
        var todt=document.frmCurrentPosting.txtDateTo.value;
        
        var frm=fromdt.split('/');
        var to=todt.split('/');
        
        var fday=frm[0];
        var fmon=frm[1];
        var fyear=frm[2];
        
        var tday=to[0];
        var tmon=to[1];
        var tyear=to[2];
        
        if(fyear>tyear)
        {
            alert('From Date should be less than To Date');
            //document.frmCurrentPosting.txtDateTo.focus();
            return false;
        }
        else if(fyear==tyear)
        {
                if(fmon>tmon)
                {
                    alert('From Date should be less than To Date');
                    //document.frmCurrentPosting.txtDateTo.focus();
                    return false;
                }
                else if(fmon==tmon)
                {
                        if(fday>tday)
                        {
                             alert('From Date should be less than To Date');
                           // document.frmCurrentPosting.txtDateTo.focus();
                            return false;
                        }
                        
                }
        }
        return true;

}







function offclr()
{
    
    document.frmCurrentPosting.txtOffice_Id.value='';
    document.frmCurrentPosting.txtOffice_Name.value='';
    document.frmCurrentPosting.txtOffice_Address1.value='';
  //  document.frmCurrentPosting.txtOffice_Address2.value='';
   // document.frmCurrentPosting.txtOffice_City.value='';
       
   

}

function checkdeptsel()
{
   
    document.frmCurrentPosting.txtOthOffice_Id.value='';
    document.frmCurrentPosting.txtOthOffice_Name.value='';
    document.frmCurrentPosting.txtOthOffice_Address1.value='';
    // alert('test');
    /* if((document.frmCurrentPosting.txtDept_Id.value==0)||(document.frmCurrentPosting.txtDept_Id.value.length==0))
        {
                offclr();
        }*/
}
function clr()
{
        /*document.frmCurrentPosting.txtEmployee.value="";
        document.frmCurrentPosting.txtGpf.value="";
        document.frmCurrentPosting.txtEmployeeid.value="";
        document.frmCurrentPosting.cmbsgroup.value="0";
        document.frmCurrentPosting.cmbstatus.value="";
        disableAll();
        document.frmCurrentPosting.txtEmployeeid.focus();*/
        
        document.frmCurrentPosting.reset();
        disableAll();
        document.frmCurrentPosting.txtEmployeeid.focus();

}





function numbersonly(e)
    {
        var unicode=e.charCode? e.charCode : e.keyCode;
       
        if (unicode!=8 && unicode !=9  )
        {
            if (unicode<48||unicode>57 ) 
                return false; 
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
     
     
function calins(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
        //alert(unicode);
        //if(unicode !=8)
        
        if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
        {
            if(t.value.length==2 || t.value.length==5)
                t.value=t.value + '/';
             if (unicode<48||unicode>57 ) 
                return false; 
        }
       

}


function trm(t)
{
   if(t!=null)
   {
        if(t.value.charAt(0)==String.fromCharCode(32))
        {
            if(t.value.length==1)
                t.value='';
        }
     
    }
}



function getCurrentYear() {
    var year = new Date().getYear();
    if(year < 1900) year += 1900;
    return year;
  }

  function getCurrentMonth() {
    return new Date().getMonth() + 1;
  } 

  function getCurrentDay() {
    return new Date().getDate();
  }









//*********************  sevice group  selection  ************************

    

    
    function getDesignation()
    {

    	var cmbsgroup=document.getElementById("cmbsgroup").value;
    	
    	url="../../../../Hrm_pay_scale_master_new?Command=SGroup&cmbsgroup="+cmbsgroup;
    	//alert(url);
    	var req1=getTransport();
    	req1.open("GET",url,true); 
        req1.onreadystatechange=function()
        {
        	if(req1.readyState==4)
        	{
        		if(req1.status==200)
        		{
        			//alert(req1.responseText);
        			 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
    	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
    	              
    	              if(command=="SGroup")
    	              {
    	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    	            	  var desig_id=document.getElementById("desig_id");
    	            	  if(flag=="success")
    	            	  {
    	            		
    	            		  var len=baseresponse.getElementsByTagName('id').length;
    	            		
    	            		 for ( var i =0; i <len; i++)
    	            		 {
    	            		  var id=baseresponse.getElementsByTagName("id")[i].firstChild.nodeValue;
    	            		  var name=baseresponse.getElementsByTagName("name")[i].firstChild.nodeValue;
    	            		
    	            			var opt=document.createElement("option");
    	            			var text=document.createTextNode(name);
    	            			opt.setAttribute("value", id);
    	            			opt.appendChild(text);
    	            			desig_id.appendChild(opt);
    	            		 }
    	            	  }
    	            	
    	            	  document.getElementById("desig_id").value=Designid;
    	              }
        		}
        	}
        };
        req1.send(null); 
    	


    }
    


function getCadreId()
{

	var cmbsgroup=document.getElementById("cmbsgroup").value;
	var desig_id=document.getElementById("desig_id").value;
	
	url="../../../../Hrm_pay_scale_master_new?Command=getCadreId&cmbsgroup="+cmbsgroup+"&desig_id="+desig_id;
	//alert(url);
	var req1=getTransport();
	req1.open("GET",url,true); 
    req1.onreadystatechange=function()
    {
    	if(req1.readyState==4)
    	{
    		if(req1.status==200)
    		{
    			 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	     
	              if(command=="getCadreId")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  
	            	  if(flag=="success")
	            	  {
	            		  var id=baseresponse.getElementsByTagName("id")[0].firstChild.nodeValue;
	            		
	            			document.getElementById("cadre_id").value=id;
	            			
	            		  
	            	  }
	              }
    		}
    	}
    };
    req1.send(null); 
}
    
  
    
    




//////////////////////////////////////////////New Code////////////////////////////////







///  FOR  Pay_bill_gropu  combo loading ///









function getgradepay()
{
	var new_payband=document.getElementById("new_payband").value;
	var des=document.getElementById("new_gpay");
    //   alert("des is ==>"+des);
       des.innerHTML="";
	url="../../../../Hrm_pay_scale_master_new?Command=grade&new_payband="+new_payband;
	//alert(url);
	var req1=getTransport();
	req1.open("GET",url,true); 
    req1.onreadystatechange=function()
    {
    	if(req1.readyState==4)
    	{
    		if(req1.status==200)
    		{
    			 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	           
	              if(command=="grade")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  var new_gpay=document.getElementById("new_gpay");
	            	  if(flag=="success")
	            	  {
	            		 var len=baseresponse.getElementsByTagName('GRADEPAY_CODE').length;
	            		 for ( var i =0; i <len; i++)
	            		 {
	            		  var GRADEPAY_CODE=baseresponse.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue;
	            		  var GRADEPAY=baseresponse.getElementsByTagName("GRADEPAY")[i].firstChild.nodeValue;
	            			
	            			var opt=document.createElement("option");
	            			var text=document.createTextNode(GRADEPAY);
	            			opt.setAttribute("value", GRADEPAY_CODE);
	            			opt.appendChild(text);
	            			new_gpay.appendChild(opt);
	            		 }
	            	  }
	            	
	            	  document.getElementById("new_gpay").value=Gradepay;
	              }
    		}
    	}
    };
    req1.send(null); 
	

}

function Add()
{
	var val=validation();
	if(val==true)
	{
		
	var cmbsgroup=document.getElementById("cmbsgroup").value;
	var desig_id=document.getElementById("desig_id").value;
	var cadre_id=document.getElementById("cadre_id").value;
	var new_payband=document.getElementById("new_payband").value;
	var new_gpay=document.getElementById("new_gpay").value;
	var Remarks=document.getElementById("Remarks").value;
	if(document.getElementById("Office_Grade1").checked==true)
		var grade="Normal";
	else if(document.getElementById("Office_Grade2").checked==true)
		var grade="Selection";
	else if(document.getElementById("Office_Grade3").checked==true)
		var grade="Special";
	else 
		var grade="Super Grade";

	url="../../../../Hrm_pay_scale_master_new?Command=Add&cmbsgroup="+cmbsgroup+"&desig_id="+desig_id+"&cadre_id="+cadre_id+"&new_payband="+new_payband+"&new_gpay="+new_gpay+"&Remarks="+Remarks+"&grade="+grade;
	
	//alert(url);
	var req1=getTransport();
	req1.open("GET",url,true); 
    req1.onreadystatechange=function()
    {
    	if(req1.readyState==4)
    	{
    		if(req1.status==200)
    		{
    			 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	       
	              if(command=="ADD")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	  if(flag=="SUCCESS")
	            	  {
	            		  alert("Inserted Successfully");
	            		  
	            		  document.getElementById("cmbsgroup").selectedIndex=0;
	            		  document.getElementById("desig_id").selectedIndex=0;
	            		  document.getElementById("new_payband").selectedIndex=0;
	            		  document.getElementById("new_gpay").selectedIndex=0;
	            		  document.getElementById("Remarks").value="";
	            		  GetDetails();
	            	  }
	              }
    		}
    	}
    };
    req1.send(null); 
	}
    
}
function GetDetails()
{
	var des=document.getElementById("tb").innerHTML="";

	url="../../../../Hrm_pay_scale_master_new?Command=GetDetails";
	
	//alert(url);
	var req1=getTransport();
	req1.open("GET",url,true); 
    req1.onreadystatechange=function()
    {
    	viewResponse(req1);
    };
    	
	          
    req1.send(null); 
}
function viewResponse(req1)
{
	if(req1.readyState==4)
{
	if(req1.status==200)
	{
		//alert(req1.responseText);
		 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
		
          var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
          changepagesize();
          changepage();
	}
}
}
function loadvalue(i)
{
//	comman=desid;
//	var des_id=document.getElementById(desid);
//	var rcells=des_id.cells;
//	document.Hrm_pay_scale_master.desig_id.value=rcells.item(1).firstChild.nodeValue;
//	///document.Hrm_pay_scale_master.desig_id.value=rcells.item(1).firstChild.nodeValue;
//	document.Hrm_pay_scale_master.new_payband.value=rcells.item(2).firstChild.nodeValue;
//	document.Hrm_pay_scale_master.new_gpay.value=rcells.item(3).firstChild.nodeValue;
	//alert("hi"+pay_band[i]);
	document.getElementById("cmbsgroup").value=sgroup[i];
	document.getElementById("Remarks").value=remarks[i];
	
	
	Designid=design[i];

	getDesignation();
	document.getElementById("new_payband").value=pay_band[i];
	Gradepay=gradpay[i];

	getgradepay();
	
    document.getElementById("add").disabled=true;
    
	if(gradeid[i]=="Normal")
	{
		document.getElementById("Office_Grade1").checked=true;
	}
	else if(gradeid[i]=="Selection")
		
	{
		 document.getElementById("Office_Grade2").checked=true;
	}
	else if(gradeid[i]=="Special")
	{
	  document.getElementById("Office_Grade3").checked=true;
	}
	else 
		 document.getElementById("Office_Grade4").checked=true;

	
}
function updation()
{
var val =validation();
if(val==true)
{
	var desig_id=document.getElementById("desig_id").value;
	var cadre_id=document.getElementById("cadre_id").value;
	var new_payband=document.getElementById("new_payband").value;
	var new_gpay=document.getElementById("new_gpay").value;
	var Remarks=document.getElementById("Remarks").value;
	if(document.getElementById("Office_Grade1").checked==true)
		var grade="Normal";
	else if(document.getElementById("Office_Grade2").checked==true)
		var grade="Selection";
	else if(document.getElementById("Office_Grade3").checked==true)
		var grade="Special";
	else 
		var grade="Super Grade";

	url="../../../../Hrm_pay_scale_master_new?Command=ADD&desig_id="+desig_id+"&new_payband="+new_payband+"&new_gpay="+new_gpay+"&Remarks="+Remarks+"&grade="+grade;
	
	
	//alert(url);
	var req1=getTransport();
	req1.open("GET",url,true); 
    req1.onreadystatechange=function()
    {
    	if(req1.readyState==4)
    	{
    		if(req1.status==200)
    		{
    			 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	       
	              if(command=="ADD")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	  if(flag=="SUCCESS")
	            	  {
	            		  alert("Updated Successfully");
	            		  document.getElementById("cmbsgroup").selectedIndex=0;
	            		  document.getElementById("desig_id").selectedIndex=0;
	            		  document.getElementById("new_payband").selectedIndex=0;
	            		  document.getElementById("new_gpay").selectedIndex=0;
	            		  document.getElementById("Remarks").value="";
	            		  document.getElementById("cadre_id").value="";
	            		  
	            		  GetDetails();
	            		  document.getElementById("add").disabled=false;
	            		  
	         
	            		  
	            	  }
	            	  else if(flag=="failure")
	            	  {
	            		  alert("updation failure");
	            	  }
	              }
    		}
    	}
    };
    req1.send(null); 
}
}
function validation()
{

	
	if(document.getElementById("cmbsgroup").value=="")
	{
		alert("Please Choose Service Group");
		document.getElementById('cmbsgroup').focus();
		return false;
	}
	/*if(document.getElementByName("regs").value=="")
	{
		alert("Please Choose Employee Category");
		document.getElementByName('regs').focus();
		return false;
	}*/
	
	else if(document.getElementById("desig_id").value=="")
	{
		alert("Please Choose Designation Id");
		document.getElementById('desig_id').focus();
		return false;
	}
	else if(document.getElementById("new_payband").value=="")
	{
		alert("Please Choose Pay Band");
		document.getElementById('new_payband').focus();
		return false;
	}
	else if(document.getElementById("new_gpay").value=="")
	{
		alert("Enter  Effective Grade Pay");
		document.getElementById('new_gpay').focus();
		return false;
	}
	
	else
	return true;

}
function deletion()
{
	var val=nullcheck();
	if(val==true)
	{
	var desig_id=document.getElementById("desig_id").value;
	if(document.getElementById("Office_Grade1").checked==true)
		var grade="Normal";
	else if(document.getElementById("Office_Grade2").checked==true)
		var grade="Selection";
	else if(document.getElementById("Office_Grade3").checked==true)
		var grade="Special";
	else 
		var grade="Super Grade";
	url="../../../../Hrm_pay_scale_master_new?Command=deletion&desig_id="+desig_id+"&grade="+grade;
	//alert(url);
	var req1=getTransport();
	req1.open("GET",url,true); 
    req1.onreadystatechange=function()
    {
    	if(req1.readyState==4)
    	{
    		if(req1.status==200)
    		{
    			 baseresponse=req1.responseXML.getElementsByTagName("response")[0];
	              var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
	          
	              if(command=="deletion")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	
	            	  if(flag=="SUCCESS")
	            	  {
	            		  
	            		  alert("deleted Successfully");
	            		  document.getElementById("cmbsgroup").selectedIndex=0;
	            		  document.getElementById("desig_id").selectedIndex=0;
	            		  document.getElementById("new_payband").selectedIndex=0;
	            		  document.getElementById("new_gpay").selectedIndex=0;
	            		  document.getElementById("Remarks").value="";
	            		  document.getElementById("cadre_id").value="";
	            		  GetDetails();
	            	  }
	            	  
	              }
    		}
    	}
    };
    req1.send(null); 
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

	var tlist = document.getElementById("tb");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	
	
	if(baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue=="SUCCESS")
		{
	
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) {
	
		
		PAY_BAND_ID=baseresponse.getElementsByTagName("PAY_BAND_ID")[i].firstChild.nodeValue;
			PAY=baseresponse.getElementsByTagName("PAY")[i].firstChild.nodeValue;
	  var DESIGNATION_ID=baseresponse.getElementsByTagName("DESIGNATION_ID")[i].firstChild.nodeValue;
	  var GRADE_PAY_ID=baseresponse.getElementsByTagName("GRADE_PAY_ID")[i].firstChild.nodeValue;
	  var REMARKS=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	  var GRADE_ID=baseresponse.getElementsByTagName("GRADE_ID")[i].firstChild.nodeValue;
	  var DESIGNATION=baseresponse.getElementsByTagName("DESIGNATION")[i].firstChild.nodeValue;
	   GRADEPAY_CODE=baseresponse.getElementsByTagName("GRADEPAY_CODE")[i].firstChild.nodeValue;
	  sgroup1=baseresponse.getElementsByTagName("SERVICE_GROUP_NAME")[i].firstChild.nodeValue;
	 
	 
	  sgroup[i]=sgroup1;
	  
	  design[i]=DESIGNATION_ID;
	  
	  gradpay[i]=GRADEPAY_CODE;
	  
	  pay_band[i]=PAY_BAND_ID;
	  
	  remarks[i]=REMARKS;
	  
	  gradeid[i]=GRADE_ID;
	  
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
     var DESIGNATION=document.createTextNode(DESIGNATION);
     td.appendChild(DESIGNATION);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          

     var td=document.createElement("td");
     var GRADE_ID=document.createTextNode(GRADE_ID);
     td.appendChild(GRADE_ID);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          

     var td=document.createElement("td");
     var PAY=document.createTextNode(PAY);
     td.appendChild(PAY);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          

     var td=document.createElement("td");
     var GRADE_PAY_ID=document.createTextNode(GRADE_PAY_ID);
     td.appendChild(GRADE_PAY_ID);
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

function reloadPage()
{
location.reload();
document.getElementById("Remarks").value="";
document.getElementById("cadre_id").value="";
document.getElementById("new_payband").selectedIndex=0;
}
function nullcheck()
{
	 if(document.getElementById("desig_id").value=="")
	{
		alert("Please Choose Designation Id");
		document.getElementById('desig_id').focus();
		return false;
	}
	 else
		 return true;
}