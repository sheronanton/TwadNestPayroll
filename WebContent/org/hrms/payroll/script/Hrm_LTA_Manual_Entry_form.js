//alert("hai klarhik")
var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
var seq=0;
var desid;
var BranchId=new Array();
var BranchName=new Array();
var Addre=new Array();
var Addre2=new Array();
var Addre3=new Array();
var Dist=new Array();
var DistId=new Array();
var Pinco=new Array();
var Renm=new Array();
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

var winemp=null;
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

function doParentEmp(emp,name,designation)
{
 
    document.getElementById("emp_id").value=emp;
    document.getElementById("emp_name").value=name;
    document.getElementById("desig").value=designation;

    
   
}
function getemp()
{
	
	
	var empn=document.getElementById("emp_id").value;

	//alert(empn)
	  var url="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
	  
	// alert(url)
	 
	 var req=getTransport();
	 
	  req.open("GET", url, true);
	  req.onreadystatechange = function()
	  {
      if(req.readyState==4)
      {
        if(req.status==200)
        {
        	//alert(req.responseText)
             var responsee=req.responseXML.getElementsByTagName("response")[0];
             
              var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
              if(flag=="failure")
              {
              	   document.getElementById('emp_id').value="";
                     document.getElementById('emp_name').value="";
                     document.getElementById('desig').value="";
                     
                 
                  alert("Sorry! Employee ID Not Found");
                 
              }
              else if(flag=="Success")
              {
                  
                  if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                  {
                	 // alert(empn)
                  document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                  document.getElementById("desig").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
                  }
                  else
                  {
                      alert("Employee ID not belongs to this Office.");
                      document.getElementById('emp_id').value="";
                      document.getElementById('emp_name').value="";
                      document.getElementById('desig').value="";
                      
                  }
                   
              }
        }
      }
     
	  }
	  req.send(null);
}

function loadMonth()
{

	var sales_year=document.Emp_pay_slip.year.value;
	
	var length=sales_year.length;
	
	var sales_month=document.getElementById("eff_month");
	var child=sales_month.childNodes;
	   for(var c=child.length-1;c>1;c--)
	   {
	       sales_month.removeChild(child[c]);
	   }
	
	   
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;var Renm=new Array();
  
     
     
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
    if(sales_year>2011)
    {
       if(sales_year != 2012)
          {
	         for(i=month-1;i>=0;i--)
	           {
			        var opt =document.createElement("option"); 
			        var text=document.createTextNode(monthNames[i]);
			        
			        opt.setAttribute("value",i+1);
			        opt.appendChild(text);
			        sales_month.appendChild(opt);
	       
	            }
	 
           }
    else
       {
	     for(i=month-2;i>=0;i--)
	       {
			    if(month>8 && i>=8)
			     {
			         var opt =document.createElement("option"); 
			         var text=document.createTextNode(monthNames[i]);
			        
			         opt.setAttribute("value",i+1);
			         opt.appendChild(text);
			         sales_month.appendChild(opt);
		          }
	       
	         }
  
        }
    }
    document.getElementById("eff_month").value="";
}


function validation()
{
	if(document.getElementById("emp_id").value=="")
	{
		alert("Enter Employee ID ");
		document.getElementById("emp_id").focus();
		return false;
		
	}
	
	else if(document.getElementById("pay_ele_id").selectedIndex == 0)
	{
		alert("Select Pay Element Type Id");
		//document.getElementById("pay_ele_id").focus();
		return false;
	}
	else if(document.getElementById("amt_receive").value=="")
	{
		alert("Enter Amount ");
		document.getElementById("amt_receive").focus();
		return false;
	}
	

	return true;
	

}
function checkcode(e)
{
if ((parseInt(e) > 600000) && (parseInt(e) < 700000))
{
return true;
}
else
{
alert("Enter TAMILNADU PinCode");
document.getElementById('Pincode').focus();
document.getElementById('Pincode').value="";
return false;
}
}

function Add()
{
	
	var val=validation();
	    if(val==true)
	         {	
	                var txtOffId=document.getElementById("txtOffId").value;				
					var Acc_id=document.getElementById("Acc_id").value;
					var emp_id=document.getElementById("emp_id").value;
					var p_year=document.getElementById("p_year").value;
					var p_month=document.getElementById("p_month").value;
					var lta_cod=document.getElementById("lta_cod").value;
					var pay_ele_id=document.getElementById("pay_ele_id").value;
					var amt_receive=document.getElementById("amt_receive").value;
					var remarks=document.getElementById("remarks").value;
					url="../../../../Hrm_LTA_Manual_Entry_form?command=Add&txtOffId="+txtOffId+"&Acc_id="+Acc_id+"&emp_id="+emp_id+"&p_year="+p_year+"&p_month="+p_month+"&lta_cod="+lta_cod+"&pay_ele_id="+pay_ele_id+"&amt_receive="+amt_receive+"&remarks="+remarks;
					//alert(url);
					var req=getTransport();
				    req.open("POST",url,true);
				    req.onreadystatechange=function()
				        {
				  	  
				  	       newResponse(req);
				        };
				       req.send(null); 
	          }
}

function Update()
{
	var val=validation();
    if(val==true)
         {	
    	 var txtOffId=document.getElementById("txtOffId").value;				
			var Acc_id=document.getElementById("Acc_id").value;
			var emp_id=document.getElementById("emp_id").value;
			var p_year=document.getElementById("p_year").value;
			var p_month=document.getElementById("p_month").value;
			//alert(p_month)
			var lta_cod=document.getElementById("lta_cod").value;
			var pay_ele_id=document.getElementById("pay_ele_id").value;
			var amt_receive=document.getElementById("amt_receive").value;
			var remarks=document.getElementById("remarks").value;
			url="../../../../Hrm_LTA_Manual_Entry_form?command=Update&txtOffId="+txtOffId+"&Acc_id="+Acc_id+"&emp_id="+emp_id+"&p_year="+p_year+"&p_month="+p_month+"&lta_cod="+lta_cod+"&pay_ele_id="+pay_ele_id+"&amt_receive="+amt_receive+"&remarks="+remarks;
			//alert(url);
			var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		        {
		  	  
		  	       newResponse(req);
		        };
		       req.send(null); 
           }

}
function validate()
{
	var val=validation();
    if(val==true)
         {
	
    	 var txtOffId=document.getElementById("txtOffId").value;				
			var Acc_id=document.getElementById("Acc_id").value;
			var emp_id=document.getElementById("emp_id").value;
			var p_year=document.getElementById("p_year").value;
			var p_month=document.getElementById("p_month").value;
			//alert(p_month)
			var lta_cod=document.getElementById("lta_cod").value;
			var pay_ele_id=document.getElementById("pay_ele_id").value;
			var amt_receive=document.getElementById("amt_receive").value;
			var remarks=document.getElementById("remarks").value;
			url="../../../../Hrm_LTA_Manual_Entry_form?command=valid&txtOffId="+txtOffId+"&Acc_id="+Acc_id+"&emp_id="+emp_id+"&p_year="+p_year+"&p_month="+p_month+"&lta_cod="+lta_cod+"&pay_ele_id="+pay_ele_id+"&amt_receive="+amt_receive+"&remarks="+remarks;
			//alert(url);
			var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		        {
		  	  
		  	       newResponse(req);
		        };
		       req.send(null); 
           }

}
function Minimize() 
{
window.resizeTo(0,0);
window.screenX = screen.width;
window.screenY = screen.height;
opener.window.focus();
}
function newResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			//alert(req.responseText);
			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
		      
              var tagCommand=baseresponse.getElementsByTagName("command")[0];
              var command=tagCommand.firstChild.nodeValue;
             
              var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
          
              	if(command=="Add")
              	{
              		if(flag=="SUCCESS")
              		{
              			
              			alert("Record Added Successfully");
              			Minimize();
                        opener.showdetails();
              			//clearAll();
              		}
              		else if(flag=="failure_1")
              		{
              			alert("Insertion Error");
              		}
              	}
              	else if(command=="Update")
              	{
              		if(flag=="SUCCESS")
          		    {
              			
              		alert("Record Updated Successfully");
              		Minimize();
                    opener.showdetails();
                    //opener.focus();
            
//              		 window.close();  
              		//window.opener.location.reload(-1);
              		//if (window.opener && !window.opener.closed) {
                        
                       		//alert('here');
              			//getdetails();
                      		
                     
                       	// } 
              		
          			  //getvalue();
          			   //clearAll();
          			   
          			   //document.getElementById("add").disabled=false;
          			 //document.getElementById("update").style.display="none";
          			//document.getElementById("delete").style.display="none";
          		     }
              		else if(flag=="failure_1")
              		{
              			alert("Updation  Error");
              		}
              		
              	}
              	else if(command=="valid")
              	{
              		if(flag=="SUCCESS")
          		    {
          		 	
              		alert("Record validated Successfully");
              		Minimize();
                    opener.showdetails();
//              		 window.close();  
          			  //getvalue();
          			   //clearAll();
          			   
          			   //document.getElementById("add").disabled=false;
          			 //document.getElementById("update").style.display="none";
          			//document.getElementById("delete").style.display="none";
          		     }
              		else if(flag=="failure_1")
              		{
              			alert("Updation  Error");
              		}
              		
              	}
              	else if(command=="Delete")
              	{
              		if(flag=="SUCCESS")
          		    {
          		 	
              		alert("Record Deleted Successfully");
          			  getvalue();
          			   clearAll();
          			 document.getElementById("add").disabled=false;
          			 document.getElementById("update").style.display="none";
          			document.getElementById("delete").style.display="none";
          		     }
              	}

              	
		}
	}
}





function Delete()
{
	var branch_id=document.getElementById("branch_id").value;
	url="../../../../hrm_pay_lic_branch_master?command=Delete&branch_id="+branch_id;
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
        {
  	  
  	       newResponse(req);
        };
       req.send(null); 
}

/*function loadvalue(i)
{

	document.getElementById("Branch_name").value=BranchName[i];
	document.getElementById("Add_1").value=Addre[i];
	document.getElementById("Add_2").value=Addre2[i];
	document.getElementById("Add_3").value=Addre3[i];
	document.getElementById("branch_id").value=BranchId[i];
	document.getElementById("dist").value=DistId[i];
	document.getElementById("Pincode").value=Pinco[i];
	document.getElementById("Remarks").value=Renm[i];
	
	document.getElementById("add").disabled=true;
	document.getElementById("update").style.display="";
//	document.getElementById("delete").style.display="";
	
}

function clearAll()
{
	
	document.getElementById("branch_id").value="";
	document.getElementById("Branch_name").value="";
	document.getElementById("Add_1").value="";
	document.getElementById("Add_2").value="";
	document.getElementById("Add_3").value="";
	document.getElementById("dist").selectedIndex=0;
	document.getElementById("Pincode").value="";
	document.getElementById("Remarks").value="";
}*/