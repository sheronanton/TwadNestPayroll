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
function getSlab_Master()
{
	 url="../../../../pay_institutionMaster?rnd="+new Date().getTime();
     
 	  
      
       var req=getTransport();
       req.open("GET",url,true);        
       req.onreadystatechange=function()
       {
    	   //alert('lop');
    	   
    		//   alert('lop');
    		   var type=document.getElementById("categoryName");   
    		   var baseResponse=req.responseXML.getElementsByTagName("response")[0];
               //alert(baseResponse);
              // var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
    			var len=baseResponse.getElementsByTagName("record").length;
    			var append="<option value='0'>--Select--</option>";
    	         //var   
    			for(var k=0;k<len;k++)
    	        {
    				//alert('hi before');
    				var id = baseResponse.getElementsByTagName("slabmstId")[k].firstChild.nodeValue;
    				var name = baseResponse.getElementsByTagName("slabFor")[k].firstChild.nodeValue;
    				append+="<option value='"+id+"'>"+name+"</option>";
    				 
    				 
    	        }
    		   type.innerHTML=append;
    			//type.innerText=append;
    		   
    		   
           
       }
       if(window.XMLHttpRequest)
                       req.send(null);
               else req.send();
	
	}

function refresh()   // NOT NEEDED - Instead use a reset button as "CLEAR"
{
	
	document.getElementById("instituteId").value ="";
	document.getElementById("instituteName").value ="";
	document.getElementById("categoryName").options[0].selected ="selected";
	
    document.forms[0].cmdAdd.disabled=false;
    document.forms[0].cmdUpdate.disabled=true;
    document.forms[0].cmdDelete.disabled=true;      
   
  //  var tbody=document.getElementById("tblList");
   // var t=0;
    
}
String.prototype.trim = function() {
	a = this.replace(/^\s+/, '');
	return a.replace(/\s+$/, '');
	};


function callServer(command)
{
  
	//alert('hiii');
      var instituteId=document.getElementById("instituteId").value;
      var instituteName=document.getElementById("instituteName").value;
     
      var categoryName=document.getElementById("categoryName").value;
      var url="";

      if(command=="Add")
       { 
    	  if(instituteId.trim().length==0)
    		  {
    		  	alert("Enter the InstituteId");
    		  }
    	  else if(instituteName.trim().length==0)
		  {
  		  	alert("Enter the InstitutionName");
  		  }
    	  else if(categoryName==0)
    		  {
    		  alert("Select the CategoryName");
    		  }
    	  else
    		  {
    	  
	            		 
	            		 url="../../../../pay_institutionMaster?command=Add&instituteId="+instituteId+"&instituteName="+instituteName+"&categoryName="+categoryName;
	                       req=getTransport();
	                      req.open("GET",url,true);        
	                      req.onreadystatechange=function()
	                      {
	                         processResponse(req);
	                      }   
	                      req.send(null);
	           	  
    	  
   	   			  // url="../../../../../pay_institutionMaster?cg.city_grade_id="+gradeId+"&cg.city_grade_name="+instituteName;
    		  }
       }
      
       else if(command=="Update")
       {		
    	   if(instituteId.trim().length==0)
 		  {
 		  	alert("Enter the InstituteId");
 		  }
 	  else if(instituteName.trim().length==0)
		  {
		  	alert("Enter the InstitutionName");
		  }
 	  else if(categoryName==0)
 		  {
 		  alert("Select the CategoryName");
 		  }
    	   else
 		  {
    	   //url="../../../../../editCCA.html?cg.city_grade_id="+gradeId+"&cg.city_grade_name="+gradeName+"&cg.updated_by="+updatedBy;
    	   url="../../../../pay_institutionMaster?command=update&instituteId="+instituteId+"&instituteName="+instituteName+"&categoryName="+categoryName;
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
    	   
    	   url="../../../../pay_institutionMaster?command=delete&instituteId="+instituteId;
       				var req=getTransport();
                   req.open("GET",url,true);        
                   req.onreadystatechange=function()
                   {
                      processResponse(req);
                   }   
                   req.send(null);
       }
       else if(command=="Validate")
       {  
    	   
    	   url="../../../../pay_institutionMaster?command=Validate&instituteId="+instituteId;
       				var req=getTransport();
                   req.open("GET",url,true);        
                   req.onreadystatechange=function()
                   {
                	   if(req.readyState==4)
                	   {
                	       if(req.status==200)
                	       {     
                	   validateRow(req);
                	       }
                	   }
                   }   
                   req.send(null);
       }
      
       else if(command=="Get")
       {            
    	  // url="http://localhost:9090/TWAD_PAY/getCCA.html";
    	  url="../../../../pay_institutionMaster?command=Get";
    	 
    	  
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
    	  url="../../../../pay_institutionMaster";
    	  if(instituteName.trim().length!=0)
    		  {
    		  url+="?instituteName="+instituteName;
    		  }
    	  if(categoryName!=0)
		  {
		  url+="&categoryName="+categoryName;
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

function validateRow(req)
{
	var baseResponse=req.responseXML.getElementsByTagName("response")[0];
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
     if(flag=="success")
   {   
    	// document.getElementById("empId").disabled=false;
       alert("Validated Successfully.");
       location.reload(true);
       var items=new Array();
       items[0]=baseResponse.getElementsByTagName("instituteId")[0].firstChild.nodeValue;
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
       location.reload(true);
   }                                  
}

function processResponse(req)
{   

  if(req.readyState==4)
  {
      if(req.status==200)
      {    
        
    	  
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
         var instituteId = baseResponse.getElementsByTagName("instituteId")[0].firstChild.nodeValue;
         var instituteName = baseResponse.getElementsByTagName("instituteName")[0].firstChild.nodeValue;
         var categoryName=baseResponse.getElementsByTagName("categoryName")[0].firstChild.nodeValue;
         
         
         var tbody=document.getElementById("tblList");
         var table=document.getElementById("Existing");
      
         var mycurrent_row=document.createElement("TR");
         mycurrent_row.id=instituteId+"r";
         var cell=document.createElement("TD");
         var anc=document.createElement("A");       
         var url="javascript:loadValuesFromTable('" +instituteId + "r')";              
         anc.href = url;
         var txtedit=document.createTextNode("Edit");
         anc.appendChild(txtedit);
         cell.appendChild(anc);
         mycurrent_row.appendChild(cell);
     
         var cell2 =document.createElement("TD");    
         var instituteId=document.createTextNode(instituteId);
         cell2.appendChild(instituteId);       
         mycurrent_row.appendChild(cell2);       

         var cell3 =document.createElement("TD");    
         var instituteName=document.createTextNode(instituteName);                         
         cell3.appendChild(instituteName);       
         mycurrent_row.appendChild(cell3);
         
         var cell4 =document.createElement("TD");    
         var categoryName=document.createTextNode(categoryName);                         
         cell4.appendChild(categoryName);       
         mycurrent_row.appendChild(cell4);
         
         tbody.appendChild(mycurrent_row);
        
         clearAll();
     	alert("Record Inserted Into Database successfully.");
     	 location.reload(true);
         document.forms[0].cmdAdd.disabled=false;
         document.forms[0].cmdUpdate.disabled=true;
         document.forms[0].cmdDelete.disabled=true;    
         
       }
	  else if(flag=="Alreadyadded")
	  {
		  alert("Records Already Added");
		  location.reload(true);
	  }
	   else
	   {
		   alert("Failed to Add values");
		   location.reload(true);
	   }

}

function clearAll()
{
document.getElementById("instituteId").value="";
document.getElementById("instituteName").value="";
document.getElementById("categoryName").options[0].selected='selected';
document.getElementById("instituteId").disabled=false;
document.forms[0].cmdAdd.disabled=false;
document.forms[0].cmdUpdate.disabled=true;
document.forms[0].cmdDelete.disabled=true;    
}
function getRow(baseResponse)
{   
      var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
      
      if(flag=="success")
      {     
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
             
				var instituteId = baseResponse.getElementsByTagName("instituteId")[k].firstChild.nodeValue;
		         var instituteName = baseResponse.getElementsByTagName("instituteName")[k].firstChild.nodeValue;
		         var categoryName=baseResponse.getElementsByTagName("categoryName")[k].firstChild.nodeValue;
		         var PROCESS_FLOW_STATUS_ID=baseResponse.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[k].firstChild.nodeValue;
		         var mycurrent_row=document.createElement("TR");
		         mycurrent_row.id=instituteId+"r";
		         var cell=document.createElement("TD");
		         if(PROCESS_FLOW_STATUS_ID=='FR')
		         {
		        	 var pro =document.createElement("TD");    
			         var instituteId=document.createTextNode('Validated');
			         pro.appendChild(instituteId);       
			         mycurrent_row.appendChild(pro);   
		         }
		         else
		         {
		         var anc=document.createElement("A");       
		         var url="javascript:loadValuesFromTable('" +instituteId + "r')";              
		         anc.href = url;
		         var txtedit=document.createTextNode("Edit");
		         anc.appendChild(txtedit);
		         cell.appendChild(anc);
		         mycurrent_row.appendChild(cell);
		         }
		         var cell2 =document.createElement("TD");    
		         var instituteId=document.createTextNode(instituteId);
		         cell2.appendChild(instituteId);       
		         mycurrent_row.appendChild(cell2);       

		         var cell3 =document.createElement("TD");    
		         var instituteName=document.createTextNode(instituteName);                         
		         cell3.appendChild(instituteName);       
		         mycurrent_row.appendChild(cell3);
		         
		         var cell4 =document.createElement("TD");    
		         var categoryName=document.createTextNode(categoryName);                         
		         cell4.appendChild(categoryName);       
		         mycurrent_row.appendChild(cell4);
		         
		         tbody.appendChild(mycurrent_row);
             
		         
             
            }
			refresh();
			
      }
      else
      {
        alert("Failed to Load Values");
        location.reload(true);
      }
}


function updateRow(baseResponse)
{
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
     if(flag=="success")
   {   
    	 document.getElementById("instituteId").disabled=false;
       alert("Record Updated Successfully.");
       location.reload(true);
       var items=new Array();
       items[0]=baseResponse.getElementsByTagName("instituteId")[0].firstChild.nodeValue;
       items[1]=baseResponse.getElementsByTagName("instituteName")[0].firstChild.nodeValue;
       items[2]=baseResponse.getElementsByTagName("categoryName")[0].firstChild.nodeValue;
       
       var r=document.getElementById(items[0]+"r");    
       var rcells=r.cells;
       
        rcells.item(1).firstChild.nodeValue=items[0];
        rcells.item(2).firstChild.nodeValue=items[1];
        rcells.item(3).firstChild.nodeValue=items[2];
      //  refresh();

        /*document.getElementById("city_grade_id.value ="";
    	document.getElementById("city_grade_name.value ="";
        
        document.forms[0].cmdAdd.disabled=false;
        document.forms[0].cmdUpdate.disabled=true;
        document.forms[0].cmdDelete.disabled=true;*/
        
                       
   }
   else
   {
       alert("Failed to update values");
       location.reload(true);
   }                                  
}


function deleteRow(baseResponse)
{		
	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	  
	  if(flag=="success")
	  {
		  var instituteId = baseResponse.getElementsByTagName("instituteId")[0].firstChild.nodeValue;
		  
		  var tbody=document.getElementById("Existing");
		  var r=document.getElementById(instituteId)+"r";
		  var ri=r.rowIndex;
		  tbody.deleteRow(ri);
		 // refresh();
		  
		  /*document.forms[0].classId.value="";
		  document.forms[0].classDesc.value="";
		  
		  document.forms[0].cmdAdd.disabled=false;
	      document.forms[0].cmdUpdate.disabled=true;
	      document.forms[0].cmdDelete.disabled=true;*/
		  
		  document.getElementById("instituteId").disabled=false;
		  alert("Deleted Successfully");
		  location.reload(true);
		                      
	  }
	  else
	  {
	      alert("Unable to Delete");
	      location.reload(true);
      }
}


 function loadValuesFromTable(rid)
{     
      var r=document.getElementById(rid); 
      var rcells=r.cells;
    
      var tbody=document.getElementById("tblList");
      var table=document.getElementById("Existing");
     
      document.getElementById("instituteId").value=rcells.item(1).firstChild.nodeValue;
      document.getElementById("instituteName").value=rcells.item(2).firstChild.nodeValue;
      var v=rcells.item(3).firstChild.nodeValue;
      
      var myselect=document.getElementById("categoryName");
      for (var i=0; i<myselect.options.length; i++){
       if (myselect.options[i].text==v){
    	myselect.options[i].selected=true;
    	
       }
        
      
       }
      
      document.getElementById("instituteId").disabled=true;
      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
    
    
}

//My pagination code

 
 
  
  function getCCa_city_grade()  
  
  {
  
       
      // var instituteName=document.getElementById("instituteName").value;
       var categoryName=document.getElementById("categoryName").value;
      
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
        
        url="../../../../pay_institutionMaster?command=Get&categoryName="+categoryName;
        
//  	  if(instituteName.trim().length!=0)
//  		  {
//  		  url+="&instituteName="+instituteName;
//  		  }
//  	if(categoryName.trim().length!=0)
//	  {
//	url+="&categoryName="+categoryName;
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
                        
                        items[0]=service[i].getElementsByTagName("instituteId")[0].firstChild.nodeValue;
                        items[1]=service[i].getElementsByTagName("instituteName")[0].firstChild.nodeValue;
                        
                        //items[2]=service[i].getElementsByTagName("INSTN_CATEGORY")[0].firstChild.nodeValue;
                        items[2]=service[i].getElementsByTagName("categoryName")[0].firstChild.nodeValue;
                        items[3]=service[i].getElementsByTagName("PROCESS_FLOW_STATUS_ID")[0].firstChild.nodeValue;
                        //items[4]=service[i].getElementsByTagName("INSTN_CATEGORY_CODE")[0].firstChild.nodeValue;
       		         
                        
                        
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
                         var instituteId=document.createTextNode(items[0]);
                         if(items[3]=='FR')
          		         {
          		        	 var pro =document.createElement("TD");    
          			         var val=document.createTextNode('Validated');
          			         pro.appendChild(val);       
          			         mycurrent_row.appendChild(pro);   
          		         }
          		         else
          		         {
          		        	 var anc=document.createElement("A");       
            		         var url="javascript:loadValuesFromTable('" +items[0] + "r')";              
            		         anc.href = url;
            		         var txtedit=document.createTextNode("Edit");
            		         anc.appendChild(txtedit);
            		         cell.appendChild(anc);
            		         mycurrent_row.appendChild(cell);
          		         }
        		        
                         
        		         var cell2 =document.createElement("TD");    
        		         
        		         cell2.appendChild(instituteId);       
        		         mycurrent_row.appendChild(cell2);       

        		         var cell3 =document.createElement("TD");    
        		         var instituteName=document.createTextNode(items[1]);                         
        		         cell3.appendChild(instituteName);       
        		         mycurrent_row.appendChild(cell3);
        		         
        		         var cell4 =document.createElement("TD");    
        		         var categoryName=document.createTextNode(items[2]);                         
        		         cell4.appendChild(categoryName);       
        		         mycurrent_row.appendChild(cell4);
        		         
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
           // alert("There is no records for this category");
            }
}

/* function loadValuesFromTable(rid)
{     
	//alert(rid);
      var r=document.getElementById(rid); 
      var rcells=r.cells;
    
      var tbody=document.getElementById("tblList");
      var table=document.getElementById("Existing");
     
      document.getElementById("instituteId").value=rcells.item(1).firstChild.nodeValue;
      document.getElementById("instituteName").value=rcells.item(2).firstChild.nodeValue;

      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
    
    
}*/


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



