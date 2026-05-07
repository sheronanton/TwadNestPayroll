var RET_YEAR="";
var httpp="";var my_Arr=new Array();
///////////////////////////////////////////////////////AJAX FUNCTION//////////////////////////////////////////////////////////////////////////////
function AjaxFunction()
    {
        var xmlrequest=false;
        try
            {
               xmlrequest=new ActiveXObject("Msxml2.XMLHTTP"); //mozilla
            }
         catch(e1)
          {
                 try
                 {
                     xmlrequest=new ActiveXObject("Microsoft.XMLHTTP"); //IE
                 }
                 catch(e2)
                 {     
                     xmlrequest=false;
                 }
          }
          if (!xmlrequest && typeof XMLHttpRequest != 'undefined') 
                {
                     xmlrequest=new XMLHttpRequest();
                }
        return xmlrequest;
    } 
////////////////////////////////pay bill id check/////////////////////////

function emp_check1()
{ 
	//alert("emp_check");
    var xmlrequest= AjaxFunction();
   // alert("xmlrequest"+xmlrequest);
    emp_id=document.updation_lic_validate.txtEmployeeid.value;
   // alert("emp_id"+emp_id);
    var pay_group_id=document.getElementById("pay_group_id").value;
   // alert("pay_group_id"+pay_group_id);
    if(emp_id=="")
        {
            alert("enter EMPID ID in the field");
            document.updation_lic.txtEmployeeid.focus();
          
        }
    else
        {
            var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=empcheck&emp_id="+emp_id+"&pay_group_id="+pay_group_id;

            //alert(url);
            xmlrequest.open("POST",url,true);    
            xmlrequest.onreadystatechange=function()
                {
            		//alert("hi");
                    manipulate(xmlrequest);
                };
            xmlrequest.send(null);
        }
}
function empcheckload(baseResponse)
{
	//alert("into response");
  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
  //alert("flag:"+flag);
  if(flag=="success")
  {            
	  var ids5=baseResponse.getElementsByTagName("emp_id")[0].firstChild.nodeValue;  
	  //alert("res"+ids5);
       try{
    	   
    	   document.getElementById("txtEmployeeid").value = ids5;
    	   load3();
 
             }
             catch(s)
             {
            	// alert(s);
             }
            
  }
  else if(flag=="failure")
  {
	  alert("Employee ID not belongs to this pay bill group  ");
	  document.getElementById("txtEmployeeid").value="";
	  document.getElementById("emp_name").value="";
	  document.getElementById("desg_name").value="";
  }
}


/////////////////////////////////////////////Function to Load Reterirement from view////////////////////////////////////////////////////////////////

function load3()
{ 
	//alert("load function starts");
document.updation_lic_validate.Accounts_id1.disabled=false;
var xmlrequest= AjaxFunction();
//alert("load function starts");
txtEmployeeid=document.updation_lic_validate.txtEmployeeid.value;

/*
 document.getElementById("Accounts_id").length=1;
	document.getElementById("Accounts_id").selected=0;
 */


if(txtEmployeeid=="")
{
alert("enter EMPID ID in the field");
document.updation_lic_validate.txtEmployeeid.focus();

}
else
{
var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=load3&txtEmployeeid="+txtEmployeeid;
//alert(url);
xmlrequest.open("POST",url,true);    
xmlrequest.onreadystatechange=function()
{
//alert("hi");
manipulate(xmlrequest);
};
xmlrequest.send(null);
}
}

function loadRow3(baseResponse)
{
	//alert("into load row");
var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 

var Accounts_id2=document.updation_lic_validate.Accounts_id1.value;

if(flag=="success")
{    
	
var ids2=baseResponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;  

var ids3=baseResponse.getElementsByTagName("desg_name")[0].firstChild.nodeValue;

var Accounts_id1=baseResponse.getElementsByTagName("Accounts_id");

var selectdiv= document.getElementById('Accounts_id1');
var listOpt=document.createElement("option");
selectdiv.length=0;
selectdiv.appendChild(listOpt);
listOpt.text="select";
listOpt.value="select";
for(var i=0; i<Accounts_id1.length; i++){       
	listOpt=document.createElement("option");
	selectdiv.appendChild(listOpt);
	listOpt.text=baseResponse.getElementsByTagName("Accounts_id")[i].firstChild.nodeValue;
	listOpt.value=baseResponse.getElementsByTagName("Accounts_id")[i].firstChild.nodeValue;          
}  


try{
document.getElementById("emp_name").value = ids2;
document.getElementById("desg_name").value = ids3;

document.getElementById("Accounts_id").value = Accounts_id;


}
catch(s)
{
//alert(s);
}

}
}
///////////////////////////////////////////////FUNCTION TO CHECK WHETHER THE EMP ID ALREADY EXIST IN THE DB///////////////////////////////////////
function idcheck()
{
    var xmlrequest= AjaxFunction();
    //alert("load function starts");
    txtEmployeeid=document.updation_lic_validate.txtEmployeeid.value;
    if(txtEmployeeid=="")
        {
            alert("enter EMPID ID in the field");
            document.updation_lic_validate.txtEmployeeid.value="";
          
        }
    else
        {
            var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=idcheck&txtEmployeeid="+txtEmployeeid;
            //alert(url);
            xmlrequest.open("POST",url,true);    
            xmlrequest.onreadystatechange=function()
                {
            		//alert("hi");
                    manipulate(xmlrequest);
                };
            xmlrequest.send(null);
        }
}

function checkingid(baseResponse)
{
      var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
      if(flag=="failure")  
        {
            alert("tis empid dosenot exist  , you cannot enter this id again");  
            document.updation_lic_validate.txtEmployeeid.value="";
            document.updation_lic_validate.emp_name.value="";
            document.updation_lic_validate.desg_name.value="";
            document.updation_lic_validate.txtEmployeeid.value="";
        }
}



/////////////////////////////////////////////Function to Load the values through account id////////////////////////////////////////////////////////////////

function loaddetails()
{
	//alert("into load details");
	var xmlrequest= AjaxFunction();
	var txtEmployeeid=document.updation_lic_validate.txtEmployeeid.value;
    var Accounts_id1=document.updation_lic_validate.Accounts_id1.value;
    var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=loaddetails&txtEmployeeid="+txtEmployeeid+"&Accounts_id1="+Accounts_id1;
    //var url="../../../../lic_delete?command=load3&txtEmployeeid="+txtEmployeeid;
    
    
   // alert(url);
    xmlrequest.open("POST",url,true);              
    xmlrequest.onreadystatechange=function()
        {
            manipulate(xmlrequest);
        }
    xmlrequest.send(null);    
	
}


function loadRow4(baseResponse)
{
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	if(flag=="success")
	{   
		//alert("flag"+flag);
	var ids5=baseResponse.getElementsByTagName("yr_recovery_effect1")[0].firstChild.nodeValue;  
	var policy_no=baseResponse.getElementsByTagName("policy_no")[0].firstChild.nodeValue;
	var amt_recovery=baseResponse.getElementsByTagName("amt_recovery")[0].firstChild.nodeValue;
	var yr_recovery_effect=baseResponse.getElementsByTagName("yr_recovery_effect")[0].firstChild.nodeValue;
	var RECOVERY_UPTO_MONTH=baseResponse.getElementsByTagName("RECOVERY_UPTO_MONTH")[0].firstChild.nodeValue;
	var Remarks=baseResponse.getElementsByTagName("Remarks")[0].firstChild.nodeValue;
	var institution=baseResponse.getElementsByTagName("institution")[0].firstChild.nodeValue;
	var institution_branch=baseResponse.getElementsByTagName("institution_branch")[0].firstChild.nodeValue;
	var monthss=baseResponse.getElementsByTagName("monthss")[0].firstChild.nodeValue;
	
	if(Remarks=='null')
	{
	document.getElementById("Remarks").value = "";
	}
	else
	{
		document.getElementById("Remarks").value = Remarks;
	}
	
	
	try{
	
	document.getElementById("yr_recovery_effect1").value = ids5;
	RET_YEAR=ids5;
	document.getElementById("policy_no").value = policy_no;
	document.getElementById("amt_recovery").value = amt_recovery;
	document.getElementById("yr_recovery_effect").value = yr_recovery_effect;
	document.getElementById("Remarks").value = Remarks;
	document.getElementById("institution").value = institution;
	document.getElementById("eff_month").value = RECOVERY_UPTO_MONTH;
	if (document.updation_lic_validate.institution.value=='LIC')
	{
		var leva = document.getElementById("mc_need");
		leva.style.display = 'block';	
		document.getElementById("soc").style.display = '';
	}
	else if (document.updation_lic_validate.institution.value=='SOCIETY')
	{
		var leva = document.getElementById("mc_need");
		leva.style.display = 'none';	
		document.getElementById("soc").style.display = 'none';
	}
	else
	{
	
		document.getElementById("mc_need").style.display = '';
		document.getElementById("soc").style.display = '';
	}
	document.getElementById("institution_branch").value = institution_branch;
	//document.getElementById("cmbsgroup").value = monthss;
	var my_mnt_arr=new Array();
	my_mnt_arr= monthss.split(',');
	//alert(my_mnt_arr.length);
	for(var j=0;j<my_mnt_arr.length;j++)
	{
	//  alert("j loop");
	for(var i=0;i<12;i++)
	{

	if(document.updation_lic_validate.APPLICABLE_MONTHS[i].value==my_mnt_arr[j])
	{
	document.updation_lic_validate.APPLICABLE_MONTHS[i].checked=true;
	}
	}
	}
	}
	catch(s)
	{
	//alert(s);
	}

	}
}

////////////////////////////////////////////Function to Update///////////////////////////////////////////////////////////////////////////////////////////////////
function update()
{
    var xmlrequest= AjaxFunction();
    //alert("update function starts");
    var Accounts_id=document.updation_lic_validate.Accounts_id.value;
    var txtEmployeeid=document.updation_lic_validate.txtEmployeeid.value;
    var institution=document.updation_lic_validate.institution.value;
    var institution_id=document.updation_lic_validate.institution_branch.value;
    var policy_no=document.updation_lic_validate.policy_no.value;
    var amt_recovery=document.updation_lic_validate.amt_recovery.value;
    var yr_recovery_effect=document.updation_lic_validate.yr_recovery_effect.value;
    var Remarks=document.updation_lic_validate.Remarks.value;
    var cmbAcc_UnitCode=document.updation_lic_validate.cmbAcc_UnitCode.value;
    var cmbOffice_code=document.updation_lic_validate.cmbOffice_code.value;
    
    try{
    	var ln=my_Arr.length;
    
        for(var i=0;i<ln;i++)
        {
        	try{
        		
        		my_Arr.pop();

        	}
        	catch(a)
        	{

        	}
        }
    for(var i=0;i<12;i++)
    {

    	if (document.updation_lic_validate.APPLICABLE_MONTHS[i].checked == true) {
    		var loc=document.updation_lic_validate.APPLICABLE_MONTHS[i].value;
    		my_Arr.push(loc);


    	}
    }
    //alert(my_Arr);
}catch(ggg)
{
	//alert(ggg);
}

    if(txtEmployeeid=="")
    {
    	alert("your cannot leave this feild empty");
    	document.updation_lic_validate.txtEmployeeid.focus();
    }
    else
        {
    	var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=update&Accounts_id="+Accounts_id+"&txtEmployeeid="+txtEmployeeid+"&institution="+institution+"&institution_id="+institution_id+"&policy_no="+policy_no+"&amt_recovery="+amt_recovery+"&yr_recovery_effect="+yr_recovery_effect+"&Remarks="+Remarks+"&my_Arr="+my_Arr;
          // alert(url);
           xmlrequest.open("POST",url,true);
           xmlrequest.onreadystatechange=function()
                {
                    manipulate(xmlrequest);
                }
            xmlrequest.send(null);   
        }       
}
///////////////////////////////////////Response Function of Update//////////////////////////////////////////////////////////////////////////////
function updateRow(baseResponse)
{
  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
   if(flag=="success")
       {   
           alert("Record Updated Successfully.");
           clearall();
           
       }
   else
       {
           alert("Failed to update values");
       }                                  
}
function  manipulate(xmlrequest)
{
if(xmlrequest.readyState==4)
  {
      if(xmlrequest.status==200)
      {
           
            baseResponse=xmlrequest.responseXML.getElementsByTagName("response")[0];  
           var tagCommand=baseResponse.getElementsByTagName("command")[0]; 
           var command=tagCommand.firstChild.nodeValue; 
           //alert(command);
            if(command=="add")
              {
                  addRow(baseResponse);                 
              }
            else if(command=="empcheck")
            {
            	empcheckload(baseResponse); 
            }
            else if(command=="deleted")
            { 
                     
                deleteRow(baseResponse);
            }
            else if(command=="update")
            {
                updateRow(baseResponse);
            }
          
            else if(command=="load3")
            {
            	loadRow3(baseResponse); 
            }
            if(command=="loaddetails")
            {
            	loadRow4(baseResponse); 
            }
            else if(command=="idcheck")
            {
            	checkingid(baseResponse); 
            }
            else if(command=="inschecking")
            {
            inschecking(baseResponse);
            }
          else if(command=="branchchk")
            {
        	  branchchk(baseResponse);
            }
          else if(command=="branchchk2")
          {
      	  branchchk2(baseResponse);
          }
          else if(command=="validate1")
          {
          validateRow1(baseResponse); 
          }
            
      }
  }
}

////////////////////////////////////////////Function to validate////////////////////////////////////////////////////////////////////////////////
function validate1()
{
    var xmlrequest= AjaxFunction();
    //alert("Validate function starts");
    var txtEmployeeid=document.updation_lic_validate.txtEmployeeid.value;
    var Accounts_id1=document.updation_lic_validate.Accounts_id1.value;
    if(txtEmployeeid=="")
    {
    	alert("Enter Employee Id");
    	document.updation_lic_validate.txtEmployeeid.focus();
    }
    else
        {
    	var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=validate1&txtEmployeeid="+txtEmployeeid+"&Accounts_id1="+Accounts_id1;
          // alert(url);
           xmlrequest.open("POST",url,true);
           xmlrequest.onreadystatechange=function()
                {
                    manipulate(xmlrequest);
                }
            xmlrequest.send(null);   
        }       
}
///////////////////////////////////////Response Function of Validate//////////////////////////////////////////////////////////////////////////////
function validateRow1(baseResponse)
{
  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
   if(flag=="success")
       {   
           alert("Record Validate Successfully.");
           clearall();
           document.updation_lic_validate.Accounts_id1.disabled=true;
           
       }
   else
       {
           alert("Failed to Validate values");
       }                                  
}


////////////////////////////////////////////Function to check box inside the combo box/////////////////////////////////////////////////////////////////

function loadMon1(){
	 html="<table cellpadding=0 cellspacing=0 border=0  width='100%' >";
      //html=html+"<tr ><td colspan='2'><a name='monthlink' id='monthlink' href='javascript:MonthselectAll()' >Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:Monthclose()'>Close</a></td></tr>";

      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jan' disabled='disabled' ></td>";
      html=html+"<td >January</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Feb' disabled='disabled'></td>";
      html=html+"<td >February</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Mar'  disabled='disabled'></td>";
      html=html+"<td >March</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Apr' disabled='disabled' ></td>";
      html=html+"<td >April</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='May' disabled='disabled' ></td>";
      html=html+"<td >May</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jun' disabled='disabled'></td>";
      html=html+"<td >June</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jul' disabled='disabled' ></td>";
      html=html+"<td >July</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Aug' disabled='disabled' ></td>";
      html=html+"<td >August</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Sep' disabled='disabled' ></td>";
      html=html+"<td >September</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Oct' disabled='disabled'></td>";
      html=html+"<td >October</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Nov' disabled='disabled'></td>";
      html=html+"<td >November</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Dec' disabled='disabled'></td>";
      html=html+"<td >December</td></tr>";

  html=html+"</table>";
  var iframe=document.getElementById("diviframestatus");
  iframe.style.visibility='visible';
  iframe.focus();

  if(navigator.appName.indexOf('Microsoft')!=-1)
  {
	 // alert("this is IE");
	  try{
		  iframe.innerHTML=html;
	  }catch(s){
		  iframe.innerText=html;
	  }
  }
  else
  {
	  iframe.innerHTML=html;
  }
}

function MonthselectAll()
{
	
  if(document.updation_lic_validate.APPLICABLE_MONTHS)
     {
           for(i=0;i<document.updation_lic_validate.APPLICABLE_MONTHS.length;i++)
           {
                   document.updation_lic_validate.APPLICABLE_MONTHS[i].checked=true;
           }
          //  regiononchange();
       }
}

function Monthclose()
{
   var iframe=document.getElementById("diviframestatus");
   iframe.style.visibility='hidden';
}

/////////////////////////////////////////Function for branch combo box////////////////////////////////////////////////////////////////////
function callDis2()
{
        var xmlrequest= AjaxFunction();
        var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=branchchk2";
        //alert(url);
        xmlrequest.open("POST",url,true);              
        xmlrequest.onreadystatechange=function()
            {
                manipulate(xmlrequest);
            };
        xmlrequest.send(null);
}

function branchchk2(baseResponse)
{	//alert("into branck check");
	try{
		//alert("into branck check try");
		 var institution_branch1 = document.updation_lic_validate.institution_branch;
		 document.updation_lic_validate.institution_branch.length=1;
          var institution_id = baseResponse.getElementsByTagName("institution_id"); 
          //alert("ins_id1"+institution_id);
          var institution_branch = baseResponse.getElementsByTagName("institution_branch"); 
         // alert("institution_branch1"+institution_branch);
          for(var i=0; i<institution_id.length; i++)
               {
                     var opt1 = document.createElement('option');
                     opt1.value = institution_id[i].firstChild.nodeValue;
                     opt1.innerHTML = institution_branch[i].firstChild.nodeValue; 
                     institution_branch1.appendChild(opt1);
               }  
          
}
catch(dd)
{
	//alert(dd);
}
}
///////////////////////////////////////Function for Dependent Combo Box/////////////////////////////////////////////////////////////////////////////////
function callinst()
{
        var xmlrequest= AjaxFunction();
        var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=inschk1";
        xmlrequest.open("POST",url,true);              
        xmlrequest.onreadystatechange=function()
            {
                manipulate(xmlrequest);
            };
        xmlrequest.send(null);
}


function callDis1()
{
        var xmlrequest= AjaxFunction();
        var institution=document.updation_lic_validate.institution.value;
        var url="../../../../Updation_of_lic_pci_accountDetails_validate?command=branchchk&institution="+institution;
        xmlrequest.open("POST",url,true);              
        xmlrequest.onreadystatechange=function()
            {
                manipulate(xmlrequest);
            }
        xmlrequest.send(null);      
}

function inschecking(baseResponse)
{	
	try{
	document.updation_lic_validate.institution.length=1;
         var institution1 = document.updation_lic_validate.institution;
         var institution = baseResponse.getElementsByTagName("institution"); 
         var institution_name = baseResponse.getElementsByTagName("institution_name"); 
         for(var i=0; i<institution.length; i++)
             {
                 var opt = document.createElement('option');
                 opt.value = institution[i].firstChild.nodeValue;
                 opt.innerHTML = institution_name[i].firstChild.nodeValue; //instead of using textnode ,we use innerhtml
                 institution1.appendChild(opt);
             }
}
catch(dd)
{
	//alert(dd);
}
}

function branchchk(baseResponse)
{		

          var institution_branch1 = document.updation_lic_validate.institution_branch;
        
          document.updation_lic_validate.institution_branch.length=1;
//          var opt1 = document.createElement('option');
//          opt1.value = 0;
//          opt1.innerHTML = "--Select Institution Branch--" ;
//          institution_branch1.appendChild(opt1);
          var institution_id = baseResponse.getElementsByTagName("institution_id"); 
          var institution_branch = baseResponse.getElementsByTagName("institution_branch"); 
          for(var i=0; i<institution_id.length; i++)
               {
                     var opt1 = document.createElement('option');
                     opt1.value = institution_id[i].firstChild.nodeValue;
                     opt1.innerHTML = institution_branch[i].firstChild.nodeValue; 
                     institution_branch1.appendChild(opt1);
               }  
}
//////////////////////////////////////////////////////function validate///////////////////////////////////////////////////////////////////////////////

function validate()
{
	   var id6=document.getElementById("yr_recovery_effect1").value ;
	   var yr_recovery_effect=document.updation_lic_validate.yr_recovery_effect.value;
	if(yr_recovery_effect>id6)
    {
    	alert("you cannot enter the year more than your reterirement yr");
    	document.updation_lic_validate.yr_recovery_effect.value="";
    	document.updation_lic_validate.yr_recovery_effect.value=RET_YEAR;
    	yr_recovery_effect=document.updation_lic_validate.yr_recovery_effect.value;
    	document.updation_lic_validate.yr_recovery_effect.focus();
    }

}

function check_year()
{
	var nwyr=document.getElementById("yr_recovery_effect1").value;
	nwyr=parseInt(nwyr);
	RET_YEAR=parseInt(RET_YEAR);
	if(RET_YEAR<nwyr)
	{
		alert("Retirement Year should be equal or less than "+RET_YEAR);
		document.getElementById("yr_recovery_effect1").value=RET_YEAR;
	}
	else
	{
		validate();
	}
}
//////////////////////////////////////////Function to Clear/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
function clearall()
{
   
    
    document.updation_lic_validate.txtEmployeeid.value="";
    document.updation_lic_validate.emp_name.value="";
    document.updation_lic_validate.desg_name.value="";
    document.updation_lic_validate.Accounts_id1.selectedIndex=0;
    document.updation_lic_validate.Accounts_id1.length=1;
    document.updation_lic_validate.institution.value="";
    document.updation_lic_validate.institution_branch.selectedIndex=0;
   // document.updation_lic_validate.institution_branch.length=1;
    document.updation_lic_validate.policy_no.value="";
    document.updation_lic_validate.amt_recovery.value="";
    document.updation_lic_validate.yr_recovery_effect1.value="";
    document.updation_lic_validate.yr_recovery_effect.value="";
    document.updation_lic_validate.Remarks.value="";
    document.getElementById("eff_month").selectedIndex=0;
    document.updation_lic_validate.Accounts_id1.disabled=true;
    RET_YEAR="";
   // document.updation_lic_validate.APPLICABLE_MONTHS[i].checked = false;
    var ln=my_Arr.length;
    for(var i=0;i<ln;i++)
    {
    	try{
    		my_Arr.pop();
    		

    	}
    	catch(a)
    	{

    	}
    }
    
    loadMon1();

    //Monthclose();
}

/*
//////////////////////////////////////////Function to Clear/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
function clearall()
{
document.updation_lic_validate.Accounts_id.value="";
document.updation_lic_validate.txtEmployeeid.value="";
document.updation_lic_validate.emp_name.value="";
document.updation_lic_validate.desg_name.value="";
document.updation_lic_validate.institution.value="";
document.updation_lic_validate.institution_branch.selectedIndex=1;
document.updation_lic_validate.institution_branch.length=1;
document.updation_lic_validate.policy_no.value="";
document.updation_lic_validate.amt_recovery.value="";
document.updation_lic_validate.yr_recovery_effect1.value="";
document.updation_lic_validate.yr_recovery_effect.value="";
document.updation_lic_validate.Remarks.value="";
//document.updation_lic_validate.cmbsgroup.length=1;

// document.updation_lic_delete.APPLICABLE_MONTHS[i].checked = false;
var ln=my_Arr.length;
for(var i=0;i<ln;i++)
{
try{
my_Arr.pop();


}
catch(a)
{

}
}
loadMon1();

//Monthclose();
}
*/


////////////////////////////////////POPUP TO FECTH EMPLOYEE DETAILS//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


//Ajax Function2 for popup and dates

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


function Exit()
{
  window.close();
}


//POPUP TO FECTH EMPLOYEE DETAILS
var winemp1=null;
function servicepopupSR_2()
{

	if (winemp1 && winemp1.open && !winemp1.closed)
	{
		winemp1.resizeTo(500,600);
		winemp1.moveTo(200,200);
		winemp1.focus();
		return ;
	}
	     
	winemp1= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp1.moveTo(250,250); 
	winemp1.focus();

}

function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	document.getElementById("emp_name").value=name; 
	document.getElementById("desg_name").value=designation; 
	//closeWin();
	//document.audit_para_details.txtEmployeeid.disabled=true;
	met();
	//idcheck();

}

//popup to fetch employeeid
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
  document.getElementById('office_id_audited').value=jobid;
  document.getElementById('office_name_level').value=name;
  doFunction('office',jobid,name);
  //document.audit_para_details.txtEmployeeid.disabled=true; 
  
}

function doFunction(Command,param)
{
	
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
	            		  document.getElementById("office_name_level").value= baseResponse.getElementsByTagName("oname")[0].firstChild.nodeValue;

	            	  return true;
	            	  }
	            	  else
	            	  {
	            	     alert("Office Id '"+oid+"' doesn't Exists");
	            	     
	            	                document.getElementById("sanofficeid").value="";
	            	                document.getElementById("sanofficename").value="";
	            	                return false;

	            	  }
	            }
	  }

	            } ;
	                   if(window.XMLHttpRequest)
	                        req.send(null);
	                else req.send();
	                    
	   }
}



function officedesig()
{
	  var office_id=document.getElementById("Office_Id_Audited").value;
	  
	  var url="../../../../auditparadetails_serv?command=Office&office_id="+office_id;
		//alert(url);
		 var req=getTransport();
	     req.open("GET",url,true); 
	     //alert("valate");
	     req.onreadystatechange=function()
	     {
	        processResponse(req);
	     };   
	     req.send(null);
	  
	  
}



function chk_date() 
{
	var from_dt = new Date(document.audit_para_details.Audit_Period_cover_frm.value);
	var to_dt = new Date(document.audit_para_details.Audit_Period_Cover_To.value);

	if (from_dt > to_dt) {
		alert("To Date should not be greater than From Date");
	}

}




function met()
{
	//alert("by pop-up");
	xmlhttp = getTransport();
	if (xmlhttp == null)
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}

	empn=document.getElementById("txtEmployeeid").value;
	var offid=document.getElementById("txtOffId").value;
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

					var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];

					var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
					if(flag=="failure")
					{
						
						alert("Sorry! Employee ID Not Found");
						document.updation_lic_validate.txtEmployeeid.value="";
						

					}
					else if(flag=="Success")
					{


						if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
							emp_check1();
							//load3();
						}
						else
						{
							alert("Employee ID not belongs to this Office.");
							
						}
						
						//callServer('cutoffupdate','null');
						//callServer('Get', 'null');
						
						//loadRow3(baseResponse);
						
					}

				}
			}

		};
		xmlhttp.send(null);
	}

}

function callServer(command)
{
	 
	var   url="";
  
    if (command == "loadempid") 
    {
 	   
 	      ltype=document.Leave_cutoff_details_Frm_popup.leavetypeid.value;
 	    
       //alert("elementtype is "+ltype);  	 
 	      
 	   url="../../../../auditparadetails_serv?command=loadempid&ltype="+ltype;
 	       
 	  // alert("url is"+url);
 	     httpp=getTransport();
 	     httpp.open("GET", url, true);
 	     httpp.onreadystatechange =function()
        {
 	    	 if(httpp.readyState==4)
 	      { 
 	 		
 	      	
 	          if(httpp.status==200)
 	          {  
           	 var baseResponse=httpp.responseXML.getElementsByTagName("response")[0];
          	 loadid(baseResponse);
 	          }
 	      }
 		   
         };   
 		   
 	   httpp.send(null);
 	       
    } 
    
    
} 

function loadid(response)
{
	   var flag=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	   // alert(flag);
	     if(flag=='success')
	     {
	    	
	          var count=response.getElementsByTagName("count");
	        //  alert(count.length);
	          var itemcombo=document.getElementById("txtEmployeeid");
	          for(var i=0;i<count.length;i++)
	          {
	             var txtEmp=response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
	           //  (txtEmp);
	             var opt =document.createElement("option"); 
	             var text=document.createTextNode(txtEmp);
	             opt.setAttribute("value",txtEmp);
	             opt.appendChild(text);
	             itemcombo.appendChild(opt);  
	             
	                         
	              		             
	          }
	     }
	     else{}		
}


function viewResponse(req) {
	if (req.readyState == 4) {

		if (req.status == 200) {
			response = req.responseXML.getElementsByTagName("response")[0];
			changepagesize();
			changepage();

			statusflag = true;

		}
	}
}

