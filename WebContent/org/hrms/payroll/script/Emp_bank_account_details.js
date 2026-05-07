var service;
var __pagination=10;
// alert('test');
var totalblock=0;
var response="";
var s=0;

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
var winemp;
function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
function doParentEmp(emp)
{
	
document.getElementById("empId").value=emp;
closeWin();
//call('get','s');
//alert("1");
getgpf();
}
function servicepopup1(path)
{
	
	 if (winemp && winemp.open && !winemp.closed) 
	    {
	       winemp.resizeTo(500,600);
	       winemp.moveTo(200,200); 
	       winemp.focus();
	       return ;
	    }
	    else
	    {
	        winemp=null;
	    }
	   // alert(path);    
	    winemp= window.open(path+"/org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup.jsp","mywindow_ESP1","status=1,height=400,width=500,resizable=YES, scrollbars=yes"); 
	    winemp.moveTo(250,250);  
	    winemp.focus();
  
}
function getgpf(){
	xmlhttp=getTransport();
	   var gpf_no=document.getElementById("empId").value;
	   
	   if(gpf_no==""){
		 alert('Enter GPF No');  
	   }else{
	   
       url="../../../../GPF_Subscription.view?command=get&gpf_no="+gpf_no;
       url=url+"&sid="+Math.random();
       xmlhttp.open("GET",url,true);
      xmlhttp.onreadystatechange=stateChanged;
       xmlhttp.send(null); 
	   }
}
//var gpfcheckstatus;
function stateChanged()
{
    var flag,command,response;
    var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
  
    if(xmlhttp.readyState==4)
    {
    	
       if(xmlhttp.status==200)
       {
            response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;

            if(command=="get")
            {
            	
                if(flag=='success')
                {
                  
                    var empname=response.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
                      var d_id=response.getElementsByTagName("designation")[0].firstChild.nodeValue;
                       var dob=response.getElementsByTagName("date_of_birth")[0].firstChild.nodeValue;
                        var gpfno=response.getElementsByTagName("gpf_no")[0].firstChild.nodeValue;
                        var emp_id=response.getElementsByTagName("emp_id")[0].firstChild.nodeValue;
                    document.getElementById("emp_name").value=empname;
                  //  document.getElementById("txtDOB").value=dob;
                   // document.getElementById("txtGpfNo").value=gpfno;
                  //  document.getElementById("designation").value=d_id;
                   // document.getElementById("txtEmpId").value=emp_id;
 
                   // checkgpf();   
                }
                else
                    {
                	alert('Employee ID Does not Exist');
                	document.getElementById("empId").value="";
                    }
            }
       }
    }
}
function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }
function getSlab_Master()
{
	var id=document.getElementById("bankName").value;
	if(id.length==0)
	{
		return false;
	}
	 url="../../../../pay_emp_bankDetails?command=branchName&bankName="+id ;
     
 	 // alert(url);
      
       var req=getTransport();
       req.open("GET",url,true);        
       req.onreadystatechange=function()
       {
    	   //alert('lop');
    	   
    		//   alert('lop');
    	   if(req.readyState==4)
    	   {
    	       if(req.status==200)
    	       {    
    	         
    		   var type=document.getElementById("branchName");   
    		   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
               //alert(baseResponse);
              // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    			var len=0;
    			try{
    			len=baseResponse.getElementsByTagName("record").length;
    			//alert("gg"+len);
    			}
    			catch (e) {
    				//alert("gg");
    				var append="<option value='0'>--Select--</option>";
    				  type.innerHTML=append;
					// TODO: handle exception
				}
    			var append="<option value='0'>--Select--</option>";
    	         //var   
    			for(var k=0;k<len;k++)
    	        {
    				//alert('hi before');
    				var id = baseResponse.getElementsByTagName("branchId")[k].firstChild.nodeValue;
    				var name = baseResponse.getElementsByTagName("BANK_BRANCH_NAME")[k].firstChild.nodeValue;
    				append+="<option value='"+id+"'>"+name+"</option>";
    				 
    				 
    	        }
    			//alert(append);
    		   type.innerHTML=append;
    			//type.innerText=append;
    		   
    	       }
    	       }	   
           
       }
      
                       req.send(null);
              
	
	}

function refresh()   // NOT NEEDED - Instead use a reset button as "CLEAR"
{
	
	document.getElementById("empId").value ="";
	document.getElementById("accountNo").value ="";
	document.getElementById("dateofreq").value ="";
	
	document.getElementById("bankName").options[0].selected ="selected";
	document.getElementById("categoryName").options[0].selected ="selected";
	
    document.forms[0].cmdAdd.disabled=false;
    document.forms[0].cmdUpdate.disabled=true;
    document.forms[0].cmdDelete.disabled=true;      
    document.forms[0].validate.disabled=true;  
    var tbody=document.getElementById("tblList");
    var t=0;
    
}
String.prototype.trim = function() {
	a = this.replace(/^\s+/, '');
	return a.replace(/\s+$/, '');
	};


function callServer(command)
{
  
	//alert('hiii');
      var empId=document.getElementById("empId").value;
      var bankName=document.getElementById("bankName").value;
     
      var branchName=document.getElementById("branchName").value;
      var accType="";
      for(i=0;i<document.Emp_bank_details.accType.length;i++)
      {
    	  if(document.Emp_bank_details.accType[i].checked)
    	  {
    		  accType=document.Emp_bank_details.accType[i].value;
    	  }
      }
      var accountNo=document.getElementById("accountNo").value;
    var  payMode="";
    for(i=0;i<document.Emp_bank_details.payMode.length;i++)
    {
  	  if(document.Emp_bank_details.payMode[i].checked)
  	  {
  		payMode=document.Emp_bank_details.payMode[i].value;
  	  }
    }
    var dateofreq=document.getElementById("dateofreq").value;
      var url="";

      if(command=="Add")
       { 
    	  if(empId.trim().length==0)
    		  {
    		  	alert("Enter the empId");
    		  }
    	  else if(bankName==0)
		  {
  		  	alert("Select Bank Name");
  		  }
    	  else if(branchName==0)
    		  {
    		  alert("Select the branchName");
    		  }
    	  else if(accountNo.trim().length==0)
		  {
  		  	alert("Enter the empId");
  		  }
    	  else if(dateofreq.trim().length==0)
		  {
  		  	alert("Enter the empId");
  		  }
    	  else
    		  {
    	  
	            		 
	            		 url="../../../../pay_emp_bankDetails?command=Add&empId="+empId+"&bankName="+bankName+"&branchName="+branchName;
	            		 url=url+"&accType="+accType+"&accountNo="+accountNo+"&payMode="+payMode+"&dateofreq="+dateofreq;
	                       req=getTransport();
	                      req.open("GET",url,true);        
	                      req.onreadystatechange=function()
	                      {
	                         processResponse(req);
	                      }   
	                      req.send(null);
	           	  
    	  
   	   			  // url="../../../../../pay_emp_bankDetails?cg.city_grade_id="+gradeId+"&cg.city_grade_name="+bankName;
    		  }
       }
      
       else if(command=="Update")
       {		
    	   if(empId.trim().length==0)
 		  {
 		  	alert("Enter the empId");
 		  }
    	   else if(bankName==0)
 		  {
   		  	alert("Select Bank Name");
   		  }
     	  else if(branchName==0)
     		  {
     		  alert("Select the branchName");
     		  }
     	  else if(accountNo.trim().length==0)
 		  {
   		  	alert("Enter the empId");
   		  }
     	  else if(dateofreq.trim().length==0)
 		  {
   		  	alert("Enter the empId");
   		  }
     	  else
     		  {
    	   //url="../../../../../editCCA.html?cg.city_grade_id="+gradeId+"&cg.city_grade_name="+gradeName+"&cg.updated_by="+updatedBy;
    	   url="../../../../pay_emp_bankDetails?command=update&empId="+empId+"&bankName="+bankName+"&branchName="+branchName;
    	   url=url+"&accType="+accType+"&accountNo="+accountNo+"&payMode="+payMode+"&dateofreq="+dateofreq;
                    var req=getTransport();
                   req.open("GET",url,true);
                   req.onreadystatechange=function()
                   {
                	 processResponse(req);
                   }   
                   req.send(null);
 		  }
          }
    
       else if(command=="Delete")
       {  
    	   
    	   url="../../../../pay_emp_bankDetails?command=delete&empId="+empId;
       				var req=getTransport();
                   req.open("GET",url,true);        
                   req.onreadystatechange=function()
                   {
                      processResponse(req);
                   }   
                   req.send(null);
       }
       else if(command=="validate")
       {  
    	   
    	   url="../../../../pay_emp_bankDetails?command=Validate&empId="+empId;
    	  // alert(url);
       				var req=getTransport();
                   req.open("GET",url,true);        
                   req.onreadystatechange=function()
                   {
                      processResponse(req);
                   }   
                   req.send(null);
       }
      
       else if(command=="Get")
       {            
    	  // url="http://localhost:9090/TWAD_PAY/getCCA.html";
    	  url="../../../../pay_emp_bankDetails?command=Get";
    	 
    	 // alert(url);
		            var req=getTransport();
		            
		            req.open("GET",url,true); 
		            req.onreadystatechange=function()
		            {
		            
		               processResponse(req);
		            }   
		            req.send(null);
       }
       else if(command=="Print")
       {            
    	  // 
    	  url="../../../../pay_emp_bankDetails";
    	  if(bankName.trim().length!=0)
    		  {
    		  url+="?bankName="+bankName;
    		  }
    	  if(branchName!=0)
		  {
		  url+="&branchName="+branchName;
		  }
    	  
		            var req=getTransport();
		            
		            req.open("GET",url,true);
		            
		            req.onreadystatechange=function()
		            {
		            	if(req.readyState==4)
		            		{
		            	//	alert(req.getResponseHeader("Content-Type"));
		            //alert(req.responseText);
		            	//var r=window.open("pages/HR/PAY/index.jsp");
		            	
		                  //	r.document.write(req.responseText);
		            		}
		               // processResponse(req);
		            }   
		            req.send(null);
       }
       
}  



function processResponse(req)
{   

  if(req.readyState==4)
  {
      if(req.status==200)
      {    
        //alert("process");
    	  
          var baseResponse=req.responseXML.getElementsByTagName("response")[0];
         
          var tagCommand=baseResponse.getElementsByTagName("command")[0];
          
          var command=tagCommand.firstChild.nodeValue;
          
          if(command=="Add")
          {
              addRow(baseResponse);  
              
          }
          else if(command=="Delete")
          { 
        	  deleteRow(baseResponse);
          }
          
          else if(command=="Update")
          {
        	  updateRow(baseResponse);
          }
          else if(command=="validate")
          {
        	  validateRow(baseResponse);
          }
           else if(command=="Get")
          { 
        	   
        	   getRow(baseResponse);
          }
          getCCa_city_grade();
          
      }
   }
}






function addRow(baseResponse)
{
	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	   
	  if(flag=="success")
	  {                       

         
         var items=new Array();                                     
         var empId = baseResponse.getElementsByTagName("empId")[0].firstChild.nodeValue;
         var bankName = baseResponse.getElementsByTagName("bankName")[0].firstChild.nodeValue;
         var branchName=baseResponse.getElementsByTagName("branchName")[0].firstChild.nodeValue;
         var accType=baseResponse.getElementsByTagName("accType")[0].firstChild.nodeValue;
         var accountNo=baseResponse.getElementsByTagName("accountNo")[0].firstChild.nodeValue;
         var payMode=baseResponse.getElementsByTagName("payMode")[0].firstChild.nodeValue;
         var dateofreq=baseResponse.getElementsByTagName("dateofreq")[0].firstChild.nodeValue;
         
         var tbody=document.getElementById("tblList");
         var table=document.getElementById("Existing");
      
         var mycurrent_row=document.createElement("TR");
         mycurrent_row.id=empId+"r";
         var cell=document.createElement("TD");
         var anc=document.createElement("A");       
         var url="javascript:loadValuesFromTable('" +empId + "r')";              
         anc.href = url;
         var txtedit=document.createTextNode("Edit");
         anc.appendChild(txtedit);
         cell.appendChild(anc);
         mycurrent_row.appendChild(cell);
     
         var cell2 =document.createElement("TD");    
         var empId=document.createTextNode(empId);
         cell2.appendChild(empId);       
         mycurrent_row.appendChild(cell2);       

         var cell3 =document.createElement("TD");    
         var bankName=document.createTextNode(bankName);                         
         cell3.appendChild(bankName);       
         mycurrent_row.appendChild(cell3);
         
         var cell4 =document.createElement("TD");    
         var branchName=document.createTextNode(branchName);                         
         cell4.appendChild(branchName);       
         mycurrent_row.appendChild(cell4);
         
         var cell5 =document.createElement("TD");    
         var accType=document.createTextNode(accType);                         
         cell5.appendChild(accType);       
         mycurrent_row.appendChild(cell5);
         var cell6 =document.createElement("TD");    
         var accountNo=document.createTextNode(accountNo);                         
         cell6.appendChild(accountNo);       
         mycurrent_row.appendChild(cell6);
         var cell7 =document.createElement("TD");    
         var payMode=document.createTextNode(payMode);                         
         cell7.appendChild(payMode);       
         mycurrent_row.appendChild(cell7);
         var cell8 =document.createElement("TD");    
         var dateofreq=document.createTextNode(dateofreq);                         
         cell8.appendChild(dateofreq);       
         mycurrent_row.appendChild(cell8);
         
         tbody.appendChild(mycurrent_row);
        
         clearAll();
     	alert("Record Inserted Into Database successfully.");
     	 
         document.forms[0].cmdAdd.disabled=false;
         document.forms[0].cmdUpdate.disabled=true;
         document.forms[0].cmdDelete.disabled=true;    
         document.forms[0].validate.disabled=true; 
       }
	  else if(flag=="Alreadyadded")
	  {
		  alert("Records Already Added");
			clearAll();	
	  }
	   else
	   {
		   alert("Failed to Add values");
	   }

}

function clearAll()
{
document.getElementById("empId").value="";
document.getElementById("bankName").options[0].selected='selected';
document.getElementById("branchName").options[0].selected='selected';
document.getElementById("empId").value="";
document.getElementById("accountNo").value="";
document.getElementById("dateofreq").value="";


document.getElementById("emp_name").value="";
document.getElementById("empId").disabled=false;
document.forms[0].cmdAdd.disabled=false;
document.forms[0].cmdUpdate.disabled=true;
document.forms[0].cmdDelete.disabled=true;  
document.forms[0].validate.disabled=true;  
  
}
function getRow(baseResponse)
{   
      var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
      
      if(flag=="success")
      {     
    	 // alert(success);
    	  	var tbody = document.getElementById("tblList");
			var table = document.getElementById("Existing");
			var t=0;
			for(t=tbody.rows.length-1;t>=0;t--)
			{
			   tbody.deleteRow(0);
			}   
			                     
			var len=baseResponse.getElementsByTagName("record").length;
                
			for(var k=0;k<len;k++)
            {
             
				var empId = baseResponse.getElementsByTagName("empId")[k].firstChild.nodeValue;
		         var bankName = baseResponse.getElementsByTagName("bankName")[k].firstChild.nodeValue;
		         var branchName=baseResponse.getElementsByTagName("branchName")[k].firstChild.nodeValue;
		         var accType=baseResponse.getElementsByTagName("accType")[k].firstChild.nodeValue;
		         var accountNo=baseResponse.getElementsByTagName("accountNo")[k].firstChild.nodeValue;
		         var payMode=baseResponse.getElementsByTagName("payMode")[k].firstChild.nodeValue;
		         var dateofreq=baseResponse.getElementsByTagName("dateofreq")[k].firstChild.nodeValue;
		         var flowid=baseResponse.getElementsByTagName("PROCESS_FLOW_ID")[k].firstChild.nodeValue;
		         var mycurrent_row=document.createElement("TR");
		         mycurrent_row.id=empId+"r";
		         var cell=document.createElement("TD");
		         var anc=document.createElement("A");       
		         var url="javascript:loadValuesFromTable('" +empId + "r')";              
		         anc.href = url;
		         var txtedit=document.createTextNode("Edit");
		         anc.appendChild(txtedit);
		         cell.appendChild(anc);
		         mycurrent_row.appendChild(cell);
		     
		         var cell2 =document.createElement("TD");    
		         var empId=document.createTextNode(empId);
		         cell2.appendChild(empId);       
		         mycurrent_row.appendChild(cell2);       

		         var cell3 =document.createElement("TD");    
		         var bankName=document.createTextNode(bankName);                         
		         cell3.appendChild(bankName);       
		         mycurrent_row.appendChild(cell3);
		         
		         var cell4 =document.createElement("TD");    
		         var branchName=document.createTextNode(branchName);                         
		         cell4.appendChild(branchName);       
		         mycurrent_row.appendChild(cell4);
		         var cell5 =document.createElement("TD");    
		         var accType=document.createTextNode(accType);                         
		         cell5.appendChild(accType);       
		         mycurrent_row.appendChild(cell5);
		         var cell6 =document.createElement("TD");    
		         var accountNo=document.createTextNode(accountNo);                         
		         cell6.appendChild(accountNo);       
		         mycurrent_row.appendChild(cell6);
		         var cell7 =document.createElement("TD");    
		         var payMode=document.createTextNode(payMode);                         
		         cell7.appendChild(payMode);       
		         mycurrent_row.appendChild(cell7);
		         var cell8 =document.createElement("TD");    
		         var dateofreq=document.createTextNode(dateofreq);                         
		         cell8.appendChild(dateofreq);       
		         mycurrent_row.appendChild(cell8);
		         tbody.appendChild(mycurrent_row);
             
		         
             
            }
			refresh();
			
      }
      else
      {
        alert("Failed to Load Values");
      }
}


function updateRow(baseResponse)
{
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
     if(flag=="success")
   {   
    	 document.getElementById("empId").disabled=false;
       alert("Record Updated Successfully.");
       var items=new Array();
       items[0]=baseResponse.getElementsByTagName("empId")[0].firstChild.nodeValue;
       items[1]=baseResponse.getElementsByTagName("bankName")[0].firstChild.nodeValue;
       items[2]=baseResponse.getElementsByTagName("branchName")[0].firstChild.nodeValue;
       items[3]=baseResponse.getElementsByTagName("accType")[0].firstChild.nodeValue;
       items[4]=baseResponse.getElementsByTagName("accountNo")[0].firstChild.nodeValue;
       items[5]=baseResponse.getElementsByTagName("payMode")[0].firstChild.nodeValue;
       items[6]=baseResponse.getElementsByTagName("dateofreq")[0].firstChild.nodeValue;
       var r=document.getElementById(items[0]+"r");    
       var rcells=r.cells;
       
        rcells.item(1).firstChild.nodeValue=items[0];
        rcells.item(2).firstChild.nodeValue=items[1];
        rcells.item(3).firstChild.nodeValue=items[2];
        rcells.item(4).firstChild.nodeValue=items[3];
        rcells.item(5).firstChild.nodeValue=items[4];
        rcells.item(6).firstChild.nodeValue=items[5];
        rcells.item(7).firstChild.nodeValue=items[6];
      
        //refresh();
        clearAll();

        /*document.getElementById("city_grade_id.value ="";
    	document.getElementById("city_grade_name.value ="";
        
        document.forms[0].cmdAdd.disabled=false;
        document.forms[0].cmdUpdate.disabled=true;
        document.forms[0].cmdDelete.disabled=true;*/
        
                       
   }
   else
   {
       alert("Failed to update values");
   }                                  
}

function validateRow(baseResponse)
{
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
     if(flag=="success")
   {   
    	 document.getElementById("empId").disabled=false;
       alert("Validated Successfully.");
       var items=new Array();
       items[0]=baseResponse.getElementsByTagName("empId")[0].firstChild.nodeValue;
//       items[1]=baseResponse.getElementsByTagName("bankName")[0].firstChild.nodeValue;
//       items[2]=baseResponse.getElementsByTagName("branchName")[0].firstChild.nodeValue;
//       items[3]=baseResponse.getElementsByTagName("accType")[0].firstChild.nodeValue;
//       items[4]=baseResponse.getElementsByTagName("accountNo")[0].firstChild.nodeValue;
//       items[5]=baseResponse.getElementsByTagName("payMode")[0].firstChild.nodeValue;
//       items[6]=baseResponse.getElementsByTagName("dateofreq")[0].firstChild.nodeValue;
       var r=document.getElementById(items[0]+"r");    
       var rcells=r.cells;
       
       rcells.item(0).firstChild.nodeValue='Validated';
//        rcells.item(1).firstChild.nodeValue=items[0];
//        rcells.item(2).firstChild.nodeValue=items[1];
//        rcells.item(3).firstChild.nodeValue=items[2];
//        rcells.item(4).firstChild.nodeValue=items[3];
//        rcells.item(5).firstChild.nodeValue=items[4];
//        rcells.item(6).firstChild.nodeValue=items[5];
//        rcells.item(7).firstChild.nodeValue=items[6];
      
        //refresh();
        clearAll();

        /*document.getElementById("city_grade_id.value ="";
    	document.getElementById("city_grade_name.value ="";
        
        document.forms[0].cmdAdd.disabled=false;
        document.forms[0].cmdUpdate.disabled=true;
        document.forms[0].cmdDelete.disabled=true;*/
        
                       
   }
   else
   {
       alert("Failed to update values");
   }                                  
}





function deleteRow(baseResponse)
{		
	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  
	  if(flag=="success")
	  {
		  var empId = baseResponse.getElementsByTagName("empId")[0].firstChild.nodeValue;
		  
		  var tbody=document.getElementById("Existing");
		  var r=document.getElementById(empId)+"r";
		  var ri=r.rowIndex;
		  tbody.deleteRow(ri);
		   clearAll();
		  
		  /*document.forms[0].classId.value="";
		  document.forms[0].classDesc.value="";
		  
		  document.forms[0].cmdAdd.disabled=false;
	      document.forms[0].cmdUpdate.disabled=true;
	      document.forms[0].cmdDelete.disabled=true;*/
		  
		  document.getElementById("empId").disabled=false;
		  alert("Deleted Successfully");
		                      
	  }
	  else
	  {
	      alert("Unable to Delete");
      }
}

var sub="";
 function loadValuesFromTable(rid)
{     
      var r=document.getElementById(rid); 
      var rcells=r.cells;
    
      var tbody=document.getElementById("tblList");
      var table=document.getElementById("Existing");
     
      document.getElementById("empId").value=rcells.item(1).firstChild.nodeValue;
      getgpf();
      var s=rcells.item(2).firstChild.nodeValue;
     // document.getElementById("bankName").value
      
      var myselect=document.getElementById("bankName");
      for (var i=0; i<myselect.options.length; i++){
       if (myselect.options[i].text==s){
    	myselect.options[i].selected=true;
    	
       }
        
      
       }
      //getSlab_Master();
      var v=rcells.item(3).firstChild.nodeValue;
      sub=v;
      url="../../../../pay_emp_bankDetails?command=branchName&bankName="+document.getElementById("bankName").value ;
      
  	 // alert(url);
       
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {
     	   //alert('lop');
     	   
     		//   alert('lop');
     	   if(req.readyState==4)
     	   {
     	       if(req.status==200)
     	       {    
     	         
     		   var type=document.getElementById("branchName");   
     		   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
                //alert(baseResponse);
               // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
     			var len=baseResponse.getElementsByTagName("record").length;
     			var append="<option value='0'>--Select--</option>";
     	         //var   
     			for(var k=0;k<len;k++)
     	        {
     				//alert('hi before');
     				var id = baseResponse.getElementsByTagName("branchId")[k].firstChild.nodeValue;
     				var name = baseResponse.getElementsByTagName("BANK_BRANCH_NAME")[k].firstChild.nodeValue;
     				if(name==v)
     				{
     					append+="<option value='"+id+"' selected >"+name+"</option>";
     				}
     				else
     				{
     				append+="<option value='"+id+"'>"+name+"</option>";
     				} 
     				 
     	        }
     		   type.innerHTML=append;
     			//type.innerText=append;
     		   
     	       }
     	       }	   
            
        }
       
                        req.send(null);
      
      
     // alert("jgfdj");
      document.getElementById("accountNo").value=rcells.item(5).firstChild.nodeValue;
      
      document.getElementById("dateofreq").value=rcells.item(7).firstChild.nodeValue;
     
      for(i=0;i<document.Emp_bank_details.accType.length;i++)
      {
    	 // alert("dfg");
    	  if(document.Emp_bank_details.accType[i].value==rcells.item(4).firstChild.nodeValue)
    	  {
    		  document.Emp_bank_details.accType[i].checked=true;
    	  }
      }
      for(i=0;i<document.Emp_bank_details.payMode.length;i++)
      {
    	  if(document.Emp_bank_details.payMode[i].value==rcells.item(6).firstChild.nodeValue)
    	  {
    		  document.Emp_bank_details.payMode[i].checked=true;
    	  }
      }
     
     //alert("gdfhdf");
      
     
     // alert(v);
//      var myselect1=document.getElementById("branchName");
//      for (var i=0; i<myselect1.options.length; i++){
//       if (myselect1.options[i].text==v){
//    	myselect1.options[i].selected=true;
//    	
//       }
//        
//      
//       }
      document.getElementById("empId").disabled=true;
      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
      document.forms[0].validate.disabled=false;
    
}

//My pagination code

 
 
  
  function getCCa_city_grade()  
  
  {
  
       
      // var bankName=document.getElementById("bankName").value;
      // var branchName=document.getElementById("branchName").value;
      
      // startwaiting(document.HRM_EmpSearch);
        service=null;
       var cell=document.getElementById("divpre");
        cell.style.display="none";
        cell.innerText='';
         var cell=document.getElementById("divcmbpage");
        cell.style.display="none";
        var cell=document.getElementById("divpage");
        cell.style.display="none";
        cell.innerText='';
        var cell=document.getElementById("divnext");
        cell.style.display="none";
        cell.innerText='';
      // var url="../../../../GPF_Impound.view?command=Get&&emp_id="+emp_id;
        
        url="../../../../pay_emp_bankDetails?command=Get";
        
//  	  if(bankName.trim().length!=0)
//  		  {
//  		  url+="&bankName="+bankName;
//  		  }
//  	if(branchName.trim().length!=0)
//	  {
//	url+="&branchName="+branchName;
//	  }
        var req=getTransport();
        //alert(url);
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {
        	//alert(req);
            loadTable(req);
        }
        if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();
  
  }
 
function loadTable(req)
{
	

        if(req.readyState==4)
        {
          if(req.status==200)
          { 
        	  //alert(req.status+req.responseXML);
              // stopwaiting(document.HRM_EmpSearch);
        	  response= req.responseXML.getElementsByTagName("response")[0];
              // alert("response"+response);
                var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
               // alert(flag);
                if(flag=="failure")
                {
                  /*  try
                    {
                    
                    var flag1=response.getElementsByTagName("flag")[1].firstChild.nodeValue;
                   if(flag1!=null)
                    {
                        alert(flag1);
                        self.opener.window.close();
                        self.close();
                            return;
                    }
                    }catch(e){}*/
                     
                    /*alert("No Employee exists under this criterial");
                    document.HRM_EmpSearch.txtEmpName.value="";
                    document.HRM_EmpSearch.txtgpf.value="";
                     document.HRM_EmpSearch.cmbsgroup.value="0";
                    document.HRM_EmpSearch.cmbdes.value="0";
                    s=0;
                    var tbody=document.getElementById("tb");
                      try{tbody.innerHTML="";}
                  catch(e) {tbody.innerText="";}*/
                }
                else if(flag=="sessionout")
            {
                alert('Session is closed');
                //opener.document.write("<br><br><br><br><b>You need to Sign in for accessing this page,<br>please follow this link to <a href=\"index.jsp\" target='_parent'>Sign In</a></b>");
                self.close();
                return;
            }
                else
                {   
               
                   /*
                     Getting the employee tag from the xml framed in servlet
                   */
               
                    service=response.getElementsByTagName("record");
                    // alert(service);
                   /*
                     If the employee tag exists
                   */  
                     
                    if(service)
                    {
                    ///////////////////////////////
                       var i=0;
                      
                    /*
                      grid tbody id is stored in a variable.
                      Making the grid clear by assigning null value to variable tbody.
                    */  
                      
                   var tbody=document.getElementById("tblList");
                      try{tbody.innerHTML="";}
                  catch(e) {tbody.innerText="";}
                   //alert(service);
                  s=0;
                  
                  totalblock=0;
                            //alert(parseInt(items1.length/__pagination));
                            
                 /*checking the length of the employee tag
                   If it is true the length is divided by default value and if the value is not 0
                   then total block variable is incremented
                 */           
                            if(service.length>0)
                            {
                                    totalblock=parseInt(service.length/__pagination);
                                    if(service.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                                    
                                    /*
                                     getting the page combo box id and stored in a variable and making the
                                     combo box null.
                                    
                                    */
                                    var cmbpage=document.getElementById("cmbpage");
                                   
                                   try{ cmbpage.innerHTML="";
                                   }catch(e){
                                    cmbpage.innerText="";
                                   }
                                     
                                  /*
                                    creating the element option and adding the calculated value to this
                                    combo box.
                                  */  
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
                  
                  
                    ///////////////////////////////
                    
                    }
                
                }changepagesize();
            }
        }
       

}   

function changepage()
{
//alert('test');
var page=document.getElementById("cmbpage").value;
loadPage(parseInt(page));

}



function loadPage(page)
{
//alert("alert");
          /*
            The page is passed as an argument to this function.
          
            This function is used to load the employee details in the grid.    
            
            If employee id is selected by clicking radio button the corresponding value is passed as an
            argument to pick function.
          */
            var i=0;
            var c=0;
            var p=__pagination*(page-1);
            
            document.getElementById("cmbpage").selectedIndex=page-1;
                var tbody=document.getElementById("tblList");
                 
                  try{tbody.innerHTML="";}
                  catch(e) {tbody.innerText="";}       
             if(service)
                    {
                    ///////////////////////////////
                   
                   
                  s=0;
                for(i=p;i<service.length&& c<__pagination;i++)
                {
                     c++;
                        var items=new Array();
                        items[0]=service[i].getElementsByTagName("empId")[0].firstChild.nodeValue;
                        items[1]=service[i].getElementsByTagName("bankName")[0].firstChild.nodeValue;
                        items[2]=service[i].getElementsByTagName("branchName")[0].firstChild.nodeValue;
                        items[3]=service[i].getElementsByTagName("accType")[0].firstChild.nodeValue;
                        items[4]=service[i].getElementsByTagName("accountNo")[0].firstChild.nodeValue;
                        items[5]=service[i].getElementsByTagName("payMode")[0].firstChild.nodeValue;
                        items[6]=service[i].getElementsByTagName("dateofreq")[0].firstChild.nodeValue;
                        items[7]=service[i].getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue;
                        //alert(items[7]);
                        var tbody=document.getElementById("tblList");
                        var mycurrent_row=document.createElement("TR");
                        mycurrent_row.id=items[0]+"r";
                      
                                                
                         var cell=document.createElement("TD");
                       /*  var sc=document.createElement("<INPUT type='radio' name='sel' id='sel" +i+"' >");
                         //sc.type="radio";
                         //sc.name="sel";
                         
                         sc.setAttribute("onclick","pick(this)");
                         //sc.text=items[0];
                        // sc.id='rad'+i;
                         sc.value=items[0];
                         descell.appendChild(sc);
                         mycurrent_row.appendChild(descell);*/
                        // alert(window.navigator.appName.toLowerCase().indexOf("netscape") == -1);
                       
                         //My js code copied
                     
        		         
                         
                         //My js end
                         var empId=document.createTextNode(items[0]);
                         
        		         
        		         if(items[7]=='FR')
        		         {
        		        	 cell.appendChild(document.createTextNode('validated'));  
        		         }
        		         else
        		         {
        		        	 var anc=document.createElement("A");       
            		         var url="javascript:loadValuesFromTable('" +items[0] + "r')";              
            		         anc.href = url;
            		         var txtedit=document.createTextNode("Edit");
            		         anc.appendChild(txtedit);
            		         cell.appendChild(anc);
        		         }
        		         mycurrent_row.appendChild(cell);
                         
        		         var cell2 =document.createElement("TD");    
        		         
        		         cell2.appendChild(empId);       
        		         mycurrent_row.appendChild(cell2);       

        		         var cell3 =document.createElement("TD");    
        		         var bankName=document.createTextNode(items[1]);                         
        		         cell3.appendChild(bankName);       
        		         mycurrent_row.appendChild(cell3);
        		         
        		         var cell4 =document.createElement("TD");    
        		         var branchName=document.createTextNode(items[2]);                         
        		         cell4.appendChild(branchName);       
        		         mycurrent_row.appendChild(cell4);
        		         
        		         var cell5 =document.createElement("TD");    
        		         var accType=document.createTextNode(items[3]);                         
        		         cell5.appendChild(accType);       
        		         mycurrent_row.appendChild(cell5);
        		         var cell6 =document.createElement("TD");    
        		         var accountNo=document.createTextNode(items[4]);                         
        		         cell6.appendChild(accountNo);       
        		         mycurrent_row.appendChild(cell6);
        		         var cell7 =document.createElement("TD");    
        		         var payMode=document.createTextNode(items[5]);                         
        		         cell7.appendChild(payMode);       
        		         mycurrent_row.appendChild(cell7);
        		         var cell8 =document.createElement("TD");    
        		         var dateofreq=document.createTextNode(items[6]);                         
        		         cell8.appendChild(dateofreq);       
        		         mycurrent_row.appendChild(cell8);
        		         
        		         tbody.appendChild(mycurrent_row);
                         
                          
                 /*       for(j=0;j<6;j++)
                        {
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(items[j]!="null")
                            {
                                var currentText=document.createTextNode(items[j]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                        }                
                         // alert('ok');        
                        tbody.appendChild(mycurrent_row);*/
                       
                }
            
                    
                    
                    
                    ///////////////////////////////
                    
                    }          
                       
                       
            // alert(page);
           // alert(page<totalblock);
           var cell=document.getElementById("divcmbpage");
                cell.style.display="block";
           var cell=document.getElementById("divpage");
                cell.style.display="block";
                //alert(navigator.appName);
                if(navigator.appName.indexOf("Microsoft")!=-1)
                    cell.innerText= ' / ' +totalblock;
                else
                    cell.innerHTML= ' / ' +totalblock;
            if(page<totalblock)
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadPage("+(page+1)+")";
                anc.href=url;
                //anc.setAttribute('style','text-decoratin:none');
                var txtedit=document.createTextNode("<<Next>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            
            }
             if(page>1)
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
                //cell.innerText='';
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
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            
            }
}

/* function loadValuesFromTable(rid)
{     
	//alert(rid);
      var r=document.getElementById(rid); 
      var rcells=r.cells;
    
      var tbody=document.getElementById("tblList");
      var table=document.getElementById("Existing");
     
      document.getElementById("empId").value=rcells.item(1).firstChild.nodeValue;
      document.getElementById("bankName").value=rcells.item(2).firstChild.nodeValue;

      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
    
    
}*/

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
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                        alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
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
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                         alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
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
            alert('Date format  should be (dd-mm-yyyy)');
            t.value="";
            //t.focus();
            return false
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
                return false 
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
	  
	  
	  
function changepagesize()
{

           __pagination=document.getElementById("cmbpagination").value;
           // var v=document.getElementsByName("sel");
            //alert(v);
        if(service)
        {
           
                            totalblock=0;
                            //alert(parseInt(items1.length/__pagination));
                            if(service.length>0)
                            {
                                    totalblock=parseInt(service.length/__pagination);
                                    if(service.length%__pagination!=0)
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
                            }
                             loadPage(1);
            
            
            
        }
           
}

/////////////////////////////////////////////////////////////////////////////



