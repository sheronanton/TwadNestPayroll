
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

/////////////////////////////////////////////////////FUNCTION TO LOAD EMPLOYEE DETAILS////////////////////////////////////////////////////////////
function load2()
{ //alert("hai");
    var xmlrequest= AjaxFunction();
    
    txtEmployeeid=document.updation_lic.txtEmployeeid.value;
    if(txtEmployeeid=="")
        {
            alert("enter EMPID ID in the field");
            document.updation_lic.txtEmployeeid.focus();
          
        }
    else
        {
            var url="../../../../Updation_of_lic_pci_accountDetails?command=load2&txtEmployeeid="+txtEmployeeid;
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

function loadRow2(baseResponse)
{
  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
  if(flag=="success")
  {            var ids2=baseResponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;  
  				var ids3=baseResponse.getElementsByTagName("desg_name")[0].firstChild.nodeValue; 
  				//var ids4=baseResponse.getElementsByTagName("desg_name1")[0].firstChild.nodeValue; 
  
             //alert("The value is successfully retrived from the database.");
             try{
        document.getElementById("emp_name").value = ids2;
        document.getElementById("desg_name").value = ids3;
        //document.getElementById("desg_name1").value = ids4;
        //document.audit_para_details.desg_name1.disabled=true;  
             }
             catch(s)
             {
            	// alert(s);
             }
            
  }
}

////////////////////////////////pay bill id check//////////////////////////////////////////////////////////////////

function emp_check1()
{ 
	//alert("emp_check");
    var xmlrequest= AjaxFunction();

    emp_id=document.updation_lic.txtEmployeeid.value;
    var pay_group_id=document.getElementById("pay_group_id").value;
    if(emp_id=="")
        {
            alert("enter EMPID ID in the field");
            document.updation_lic.txtEmployeeid.focus();
          
        }
    else
        {
            var url="../../../../Updation_of_lic_pci_accountDetails?command=empcheck&emp_id="+emp_id+"&pay_group_id="+pay_group_id;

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
	  document.updation_lic.pay_group_id.disabled=true;
	  //alert("res"+ids5);
       try{
    	   
    	   document.getElementById("txtEmployeeid").value = ids5;
 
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
	  document.getElementById("yr_recovery_effect1").value="";
	  
  }
}

/////////////////////////////////////////////Function to Load Reterirement from view////////////////////////////////////////////////////////////////

function load3()
{ 
	//alert("into load3");
    var xmlrequest= AjaxFunction();
    //alert("load function starts");
    txtEmployeeid=document.updation_lic.txtEmployeeid.value;
    if(txtEmployeeid=="")
        {
            alert("enter EMPID ID in the field");
            document.updation_lic.txtEmployeeid.focus();
          
        }
    else
        {
            var url="../../../../Updation_of_lic_pci_accountDetails?command=load3&txtEmployeeid="+txtEmployeeid;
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
  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
  if(flag=="success")
  {            
	  var ids5=baseResponse.getElementsByTagName("yr_recovery_effect")[0].firstChild.nodeValue;  

       try{
    	   
    	   document.getElementById("yr_recovery_effect1").value = ids5;
 
             }
             catch(s)
             {
            	// alert(s);
             }
            
  }
}

///////////////////////////////////////////////FUNCTION TO CHECK WHETHER THE Policy ID ALREADY EXIST IN THE DB///////////////////////////////////////
function checkpolicy()
{
	
    var xmlrequest= AjaxFunction();
    
    txtEmployeeid=document.updation_lic.txtEmployeeid.value;
    policy_no=document.updation_lic.policy_no.value;
    var institution=document.updation_lic.institution.value;
    var institution_id=document.updation_lic.institution_branch.value;
    
    if(txtEmployeeid=="")
    {
    	alert("your cannot leave this feild empty");
    	document.updation_lic.txtEmployeeid.focus();
    }
    else if(document.getElementById("institution").selectedIndex==0)
    {
    	alert("select the value from the combo box");
    	document.updation_lic.institution.focus();
    }
    else if(document.getElementById("institution_branch").selectedIndex==0)
    {
    	alert("select the value from the combo box");
    	document.updation_lic.institution_branch.focus();
    } 
    else if(policy_no=="")
    {
    	alert("u cant leave this feild empty");
    	document.updation_lic.policy_no.focus();	
    }

    else
        {
            
            var url="../../../../Updation_of_lic_pci_accountDetails?command=checkpolicy&txtEmployeeid="+txtEmployeeid+"&institution="+institution+"&institution_id="+institution_id+"&policy_no="+policy_no;
           // alert(url);
            xmlrequest.open("POST",url,true);    
            xmlrequest.onreadystatechange=function()
                {
            		
                    manipulate(xmlrequest);
                };
            xmlrequest.send(null);
        }
}

function policychecking(baseResponse)
{
	//alert("into response");
      var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
      if(flag=="failure")  
        {
            alert("THIS POLICY NUMBER ALREADY EXIT , TRY TO CREATE YOUR ACCOUNT ON ANOTHER POLICY NUMBER");  
            
            document.getElementById("policy_no").value="";
            document.updation_lic.institution.selectedIndex=0;
            document.updation_lic.institution_branch.selectedIndex=0;
            document.updation_lic.policy_no.focus();
            
        }
}
//////////////////////////////////////////////////FUNCTION TO CHECK WHETHER ACCOUNT ALREADY EXIST IN THE SOCIETY/////////////////////////////////////////////

function societycheck()
{
	 var xmlrequest= AjaxFunction();
	    
	    txtEmployeeid=document.updation_lic.txtEmployeeid.value;
	    var institution=document.updation_lic.institution.value;
	    var institution_id=document.updation_lic.institution_branch.value;
	    
	    if(txtEmployeeid=="")
	    {
	    	alert("your cannot leave this feild empty");
	    	document.updation_lic.txtEmployeeid.focus();
	    }
	    else if(document.getElementById("institution").selectedIndex==0)
	    {
	    	alert("select the value from the combo box");
	    	document.updation_lic.institution.focus();
	    }
	    else if(document.getElementById("institution_branch").selectedIndex==0)
	    {
	    	alert("select the value from the combo box");
	    	document.updation_lic.institution_branch.focus();
	    } 
	    else
        {
            
            var url="../../../../Updation_of_lic_pci_accountDetails?command=societycheck&txtEmployeeid="+txtEmployeeid+"&institution="+institution+"&institution_id="+institution_id;
           // alert(url);
            xmlrequest.open("POST",url,true);    
            xmlrequest.onreadystatechange=function()
                {
            		
                    manipulate(xmlrequest);
                };
            xmlrequest.send(null);
        }
	    
	    
	    
}
function societychecking(baseResponse)
{
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
    if(flag=="failure")  
      {
          alert("YOUR ACCOUNT ALREADY EXIST IN THIS BRANCH");  
          
          
          document.updation_lic.institution.selectedIndex=0;
          document.updation_lic.institution_branch.selectedIndex=0;
          //document.updation_lic.policy_no.focus();
         // document.getElementById("policy_no").value="";
          
      }
}





////////////////////////////////////////////AJAX FUNCTION TO GET THE RESPONSE FROM SERVLET////////////////////////////////////////////////////////////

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
            else if(command=="load2")
            {
                loadRow2(baseResponse);                 
            }
           
            else if(command=="load3")
            {
            	loadRow3(baseResponse); 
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
            else if(command=="checkpolicy")
            {
            	policychecking(baseResponse);
            }
            else if(command=="societycheck")
            {
            	societychecking(baseResponse);
            }
         
            
      }
  }
}

////////////////////////////////////////////Function to check box inside the combo box/////////////////////////////////////////////////////////////////

function loadMon1(){
	 html="<table cellpadding=0 cellspacing=0 border=0  width='100%' >";
      html=html+"<tr ><td colspan='2'><a name='monthlink' id='monthlink' href='javascript:MonthselectAll()'>Select All</a>&nbsp;&nbsp;&nbsp;<a href='javascript:Monthclose()'>Close</a></td></tr>";

      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jan'  ></td>";
      html=html+"<td >January</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Feb' ></td>";
      html=html+"<td >February</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Mar'  ></td>";
      html=html+"<td >March</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Apr' ></td>";
      html=html+"<td >April</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='May'  ></td>";
      html=html+"<td >May</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jun' ></td>";
      html=html+"<td >June</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Jul'  ></td>";
      html=html+"<td >July</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Aug' ></td>";
      html=html+"<td >August</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Sep'  ></td>";
      html=html+"<td >September</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Oct' ></td>";
      html=html+"<td >October</td></tr>";
      html=html+"<tr bgcolor=\"pink\" ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Nov'  ></td>";
      html=html+"<td >November</td></tr>";

      html=html+"<tr ><td ><input type='checkbox' name='APPLICABLE_MONTHS' value='Dec' ></td>";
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
	
  if(document.updation_lic.APPLICABLE_MONTHS)
     {
           for(i=0;i<document.updation_lic.APPLICABLE_MONTHS.length;i++)
           {
                   document.updation_lic.APPLICABLE_MONTHS[i].checked=true;
           }
          //  regiononchange();
       }
}

function Monthclose()
{
   var iframe=document.getElementById("diviframestatus");
   iframe.style.visibility='hidden';
}
///////////////////////////////////////Function for Dependent Combo Box/////////////////////////////////////////////////////////////////////////////////
function callinst()
{
        var xmlrequest= AjaxFunction();
        var url="../../../../Updation_of_lic_pci_accountDetails?command=inschk1";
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
        var institution=document.updation_lic.institution.value;
        var url="../../../../Updation_of_lic_pci_accountDetails?command=branchchk&institution="+institution;
        //alert(url);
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
	document.updation_lic.institution.length=1;
         var institution1 = document.updation_lic.institution;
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

          var institution_branch1 = document.updation_lic.institution_branch;
        
          document.updation_lic.institution_branch.length=1;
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
	   var yr_recovery_effect=document.updation_lic.yr_recovery_effect.value;
	   if((yr_recovery_effect>id6)||(yr_recovery_effect<1970))
    {
	    	alert("your Deduction year cannot be more than your Retirement yr or less than 1970");
    	document.updation_lic.yr_recovery_effect.value="";
    	yr_recovery_effect=document.updation_lic.yr_recovery_effect.value;
    	document.updation_lic.yr_recovery_effect.focus();
    }
	/*if(document.updation_lic.yr_recovery_effect.value="")
	{
		alert("you cannot leave this feild empty");
		document.updation_lic.yr_recovery_effect.focus();
	}*/
}


////////////////////////////////////FUNCTION TO INSERT THE VALUES INTO DB/////////////////////////////////////////////////////////////////////////////

function add()
{
    var xmlrequest= AjaxFunction();
   // alert("add function starts");
    var Accounts_id=document.updation_lic.Accounts_id.value;
    var txtEmployeeid=document.updation_lic.txtEmployeeid.value;
    var institution=document.updation_lic.institution.value;
    var institution_id=document.updation_lic.institution_branch.value;
    var policy_no=document.updation_lic.policy_no.value;
    var amt_recovery=document.updation_lic.amt_recovery.value;
    var yr_recovery_effect=document.updation_lic.yr_recovery_effect.value;
    var Remarks=document.updation_lic.Remarks.value;
    var cmbAcc_UnitCode=document.updation_lic.cmbAcc_UnitCode.value;
    var cmbOffice_code=document.updation_lic.cmbOffice_code.value;
    var APPLICABLE_MONTHS="";
    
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

    	if (document.updation_lic.APPLICABLE_MONTHS[i].checked == true) {
    		var loc=document.updation_lic.APPLICABLE_MONTHS[i].value;
    		my_Arr.push(loc);


    	}
    }
    //alert(my_Arr);
}catch(ggg)
{
	//alert(ggg);
}
var l1=my_Arr.length;

if(txtEmployeeid=="")
{
	alert("your cannot leave this feild empty");
	document.updation_lic.txtEmployeeid.focus();
}
else if(document.getElementById("institution").selectedIndex==0)
{
	alert("select the value from the combo box");
	document.updation_lic.institution.focus();
}
else if(document.getElementById("institution_branch").selectedIndex==0)
{
	alert("select the value from the combo box");
	document.updation_lic.institution_branch.focus();
} 
else if(policy_no=="")
{
	alert("u cant leave this feild empty");
	document.updation_lic.policy_no.focus();	
}
else if(amt_recovery=="")
{
	alert("u cant leave this feild empty");
	document.updation_lic.amt_recovery.focus();	
}
else if((l1==0))
{
	alert("Choose Atleast One Month");

}
else if(yr_recovery_effect=="")
{
	alert("u cant leave this feild empty");
	document.updation_lic.yr_recovery_effect.focus();
}

    
    else
        {
            var url="../../../../Updation_of_lic_pci_accountDetails?command=add&Accounts_id="+Accounts_id+"&txtEmployeeid="+txtEmployeeid+"&institution="+institution+"&institution_id="+institution_id+"&policy_no="+policy_no+"&amt_recovery="+amt_recovery+"&yr_recovery_effect="+yr_recovery_effect+"&Remarks="+Remarks+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code+"&my_Arr="+my_Arr;
            //alert(url);
            xmlrequest.open("POST",url,true);              
            xmlrequest.onreadystatechange=function()
                {
                    manipulate(xmlrequest);
                }
            xmlrequest.send(null);
        }
}

function addRow(baseResponse)
{
  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	//alert("flag:"+flag);
  if(flag=="success")
  {          
	  		//alert("flag:"+flag);
             alert("Record Inserted Into Database successfully.");
             clearall();
  }
}
//////////////////////////////////////////Function to Clear/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
function clearall()
{
	document.updation_lic.pay_group_id.disabled=false;
    document.updation_lic.Accounts_id.value="";
    document.updation_lic.txtEmployeeid.value="";
    document.updation_lic.emp_name.value="";
    document.updation_lic.desg_name.value=""; 
    document.updation_lic.institution.value="";
    document.updation_lic.institution_branch.selectedIndex=1;
    document.updation_lic.institution_branch.length=1;
    document.updation_lic.policy_no.value="";
    document.updation_lic.amt_recovery.value="";
    document.updation_lic.yr_recovery_effect.value="";
    document.updation_lic.yr_recovery_effect1.value="";
    document.updation_lic.Remarks.value="";
    document.updation_lic.cmbsgroup.length=1;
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
    Monthclose();
    
}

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
/*
//This Coding for Date Validation and Checking 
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
              return false 
      }
     

}

function checkdt(t)
{

  if(t.value.length==0)
      return false;
  if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
  {
    
     
      // var c=t.value.replace(/-/g,'/');
       var c=t.value;
      try{
      var f=DateFormat(t,c,event,true,'3');
      }catch(e){
      //exception  start
      
       t.value=c;
          var sc=t.value.split('/');
          var currenDay =sc[0];
          var currentMonth=sc[1];
          var currentYear=sc[2];
          //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
          if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
          {
          
                  alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                  t.value="";
                  t.focus();
                  return false;
         } 
         else if(currentYear == getCurrentYear())
          {
                  if( currentMonth > getCurrentMonth())
                  {
                      alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                      t.value="";
                      t.focus();
                      return false;
                  }
                  else if( currentMonth == getCurrentMonth())
                  {
                      if(currenDay > getCurrentDay() )
                      {
                              alert('Entered date should be less than current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
                              t.value="";
                              t.focus();
                              return false;
                      }
                  }
                  
          }
          
          t.value=c;
           if(err!=0)
              {
                  t.value="";
                  return false;
              }
          return true;
      
      
      //exception end
      
      }
      if( f==true)
      {
          //alert(f);
          //t.value=c.replace(/\//g,'-');
          t.value=c;
          var sc=t.value.split('/');
          var currenDay =sc[0];
          var currentMonth=sc[1];
          var currentYear=sc[2];
          //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
       
          if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
          {
          
                  alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                  t.value="";
                  t.focus();
                  return false;
         } 
         else if(currentYear == getCurrentYear())
          {
                  if( currentMonth > getCurrentMonth())
                  {
                       alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                      t.value="";
                      t.focus();
                      return false;
                  }
                  else if( currentMonth == getCurrentMonth())
                  {
                      if(currenDay > getCurrentDay() )
                      {
                              alert('Entered date should be less than current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                              t.value="";
                              t.focus();
                              return false;
                      }
                  }
                  
          }
          
          t.value=c;
         
          return true;
          
      }
      else
      {
              if(err!=0)
              {
                  t.value="";
                  return false;
              }
      }
          
  }
  else
  {
          alert('Date format  should be (dd/mm/yyyy)');
          t.value="";
          //t.focus();
          return false
  }
  
}*/ 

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
						document.getElementById("txtEmployeeid").value="";
						

					}
					else if(flag=="Success")
					{


						if(document.getElementById("txtOffId").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
						{
							document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
							emp_check1();
							load3();
							
							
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
	           //  alert(txtEmp);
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

//New Function 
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

function reqResponse(req){
	
		if(req.readyState==4)
		{
			if(req.status==200)
				
			{		
				//alert(req.responseText);
				      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
		              var tagCommand=baseresponse.getElementsByTagName("command")[0];
		              var command=tagCommand.firstChild.nodeValue;

		              if(command=="getbranch"){
		            	
		            	  loadbranch(baseresponse);
		              }
		              else if(command=="getdetails"){
		            	//alert("Hello");
		            	  changepagesize();
		              }
			}
		}
	}
var baseresponse=null;
function viewResponse(req){
	
	if(req.readyState==4)
	{
		if(req.status==200)
			
		{		
			//alert(req.responseText);
			baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              
	             
	            	//alert(response);
	            	  changepagesize();
	             
		}
	}
}

function getDetails(){
	var cmbAcc_UnitCode=document.getElementById("cmbAcc_UnitCode").value;	
	var cmbOffice_code=document.getElementById("cmbOffice_code").value;	
	var pay_group_id=document.getElementById("pay_group_id").value;	
	var institution=document.getElementById("institution").value;	
	var institution_branch=document.getElementById("institution_branch").value;	
	
	
		
		
	var url="../../../../Updation_of_lic_pci_accountDetails_List?command=getdetails&pay_group_id="+pay_group_id+"&institution="+institution+"&institution_branch="+institution_branch;
	url=url+"&cmbAcc_UnitCode="+cmbAcc_UnitCode+"&cmbOffice_code="+cmbOffice_code;
	
//alert(url);
		 var req=getTransport();
		    req.open("POST",url,true);
		    req.onreadystatechange=function()
		    {
		    	viewResponse(req);
		    };
		    req.send(null);
	
}

function changepagesize()
{
	//alert(response);
	// var response=req.responseXML.getElementsByTagName("response")[0];
	pagesize = document.getElementById("cmbpagination").value;
	var len = baseresponse.getElementsByTagName("count").length;
	 var cmbpage = document.getElementById("cmbpage");
//alert(len);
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
	 //var response=req.responseXML.getElementsByTagName("response")[0];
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
	var len = baseresponse.getElementsByTagName("count").length;
	var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success'){
			
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;
	for ( var i = ll; i < ul; i++) {

		
		try{
			
			 var Account_Id=baseresponse.getElementsByTagName("Account_Id")[i].firstChild.nodeValue;
	         var Employee_Id=baseresponse.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
	         var Emp_Name=baseresponse.getElementsByTagName("Emp_Name")[i].firstChild.nodeValue;
	         var Designation=baseresponse.getElementsByTagName("Designation")[i].firstChild.nodeValue;
	         var Policy_Ac_No=baseresponse.getElementsByTagName("Policy_Ac_No")[i].firstChild.nodeValue;
	         var Amount_Of_Recovery=baseresponse.getElementsByTagName("Amount_Of_Recovery")[i].firstChild.nodeValue;
	         var Recovery_Upto_Year=baseresponse.getElementsByTagName("Recovery_Upto_Year")[i].firstChild.nodeValue;
	         var Months_Of_Recovery=baseresponse.getElementsByTagName("Months_Of_Recovery")[i].firstChild.nodeValue;
	         var Remarks=baseresponse.getElementsByTagName("Remarks")[i].firstChild.nodeValue;
		     
	         var itemcombo=document.getElementById("san_emp");
	         var row=document.createElement("tr");
	         
	           var td1=document.createElement("td");
	           var emp_id=document.createTextNode(Account_Id);
	           td1.appendChild(emp_id);
	           td1.setAttribute("align", "center");	       
	           row.appendChild(td1);
	      	
	           var td2=document.createElement("td");
	           var emp_na=document.createTextNode(Employee_Id);
	           td2.appendChild(emp_na);
	           td2.setAttribute("align", "left");
	           row.appendChild(td2);
	         
	           var td3=document.createElement("td");
	           var design=document.createTextNode(Emp_Name);
	           td3.appendChild(design);
	           td3.setAttribute("align", "left");
	           row.appendChild(td3);
	           
	           var td4=document.createElement("td");
	           var design=document.createTextNode(Designation);
	           td4.appendChild(design);
	           td4.setAttribute("align", "left");
	           row.appendChild(td4);
	           
	           
	           var td5=document.createElement("td");
	           var design=document.createTextNode(Policy_Ac_No);
	           td5.appendChild(design);
	           td5.setAttribute("align", "left");
	           row.appendChild(td5);
	           
	           
	           var td6=document.createElement("td");
	           var design=document.createTextNode(Amount_Of_Recovery);
	           td6.appendChild(design);
	           td6.setAttribute("align", "left");
	           row.appendChild(td6);
	           
	           var td7=document.createElement("td");
	           var design=document.createTextNode(Recovery_Upto_Year);
	           td7.appendChild(design);
	           td7.setAttribute("align", "left");
	           row.appendChild(td7);
			
	           
//	           
//	           var td3=document.createElement("td");
//	           var design=document.createTextNode(Months_Of_Recovery);
//	           td3.appendChild(design);
//	           td3.setAttribute("align", "left");
//	           row.appendChild(td3);

	           var td3=document.createElement("td");
	           var design=document.createTextNode(Remarks);
	           td3.appendChild(design);
	           td3.setAttribute("align", "left");
	           row.appendChild(td3);
	           itemcombo.appendChild(row);
		}
		catch(e){
			
		}
	}
	
		}
}














