var service;
var __pagination=10;
// alert('test');
var totalblock=0;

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


function refresh()   // NOT NEEDED - Instead use a reset button as "CLEAR"
{
	/*document.getElementById("gradeId").value ="";
	document.getElementById("gradeName").value ="";*/
	document.forms[0].reset();
    
    document.forms[0].cmdAdd.disabled=false;
    document.forms[0].cmdUpdate.disabled=true;
    document.forms[0].cmdDelete.disabled=true;      
   
    var tbody=document.getElementById("tblList");
    var t=0;
    
}
String.prototype.trim = function() {
	a = this.replace(/^\s+/, '');
	return a.replace(/\s+$/, '');
	};

function canInsert()
{
	var slabMastId=document.getElementById("slabMastId");
    var updatedBy=document.getElementById("updatedBy");
    var payFrom=document.getElementById("payFrom");
    var payTo=document.getElementById("payTo");
    var i=0;
    var msg="";
	var flag=true;
	
	if(slabMastId.value==0)
		{
		i++;
		msg=i+".Please select a Valid Pay Element!\n";
		flag=false;
		}
	if(payFrom.value.trim()=='')
		{
		i++;
		msg+=i+".Pay From field not empty!\n";
		flag=false;
		}
	else if(! (payFrom.value >= 0))
		{
		i++;
		msg+=i+".Please enter valid amount in Pay From field !\n";
		flag=false;
		}
	else if(! (payTo.value > payFrom.value))
		{
		i++;
		msg+=i+".Pay to value must be greater than Pay from value !\n";
		flag=false;
		}
		
	if(payTo.value.trim()=='')
	{
		i++;
	msg+=i+".Pay To field not empty!\n";
	flag=false;
	}
	else if(! (payTo.value >= 0))
	{
		i++;
	msg+=i+".Please enter valid amount in Pay To field !\n";
	flag=false;
	}
	
	if(!flag)
		{
		alert(msg);
		}
	return flag;
	}
	
function callServer(command)
{
  
	
      var slabId=document.getElementById("slabId").value;
      var slabMastId=document.getElementById("slabMastId").value;
      var updatedBy=document.getElementById("updatedBy").value;
      var payFrom=document.getElementById("payFrom").value;
      var payTo=document.getElementById("payTo").value;
      var userSetMaxVal=document.getElementById("userSetMaxVal").value;
      var url="";

      if(command=="Add" && canInsert())
       { 
    	  url="../../../../checkSlab.html?s.slab_id="+slabId+"&s.slab_mast_id="+slabMastId+"&s.updated_by="+updatedBy+"&s.user_set_max_val="+userSetMaxVal+"&s.pay_from="+payFrom+"&s.pay_to="+payTo;
          req=getTransport();
         req.open("GET",url,true);        
         req.onreadystatechange=function()
         {
            if(req.readyState==4)
            	{
            	var out=req.responseXML.getElementsByTagName("ck")[0].firstChild.nodeValue;
           	 //alert(out); 
            if(out!="true")
           	 {
            	 url="../../../../addSlab.html?s.slab_id="+slabId+"&s.slab_mast_id="+slabMastId+"&s.updated_by="+updatedBy+"&s.user_set_max_val="+userSetMaxVal+"&s.pay_from="+payFrom+"&s.pay_to="+payTo;
                 req=getTransport();
                req.open("GET",url,true);        
                req.onreadystatechange=function()
                {
                   processResponse(req);
                }   
                req.send(null);
            	}
            else
            	{
            	alert("You can't insert!This Pay from Pay to range already exists for this slab!");
            	}
           	}
         }   
         req.send(null); 
    	 
       }
      
       else if(command=="Update" && canInsert())
       {		
    	  
    	  
    	   url="../../../../editSlab.html?s.slab_id="+slabId+"&s.slab_mast_id="+slabMastId+"&s.updated_by="+updatedBy+"&s.user_set_max_val="+userSetMaxVal+"&s.pay_from="+payFrom+"&s.pay_to="+payTo;
                   var req=getTransport();
                   req.open("GET",url,true);
                   req.onreadystatechange=function()
                   {
                	 processResponse(req);
                   }   
                   req.send(null);
 		  
          }
    
       else if(command=="Delete")
       {  
    	   
    	   url="../../../../deleteSlab.html?s.slab_id="+slabId;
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
    	  
    	  url="../../../../getSlab.html";
    	  /*if(gradeName.trim().length!=0)
    		  {
    		  url+="?cg.city_grade_name="+gradeName;
    		  }*/
    	  
		            var req=getTransport();
		            
		            req.open("GET",url,true); 
		            req.onreadystatechange=function()
		            {
		            
		               processResponse(req);
		            }   
		            req.send(null);
       }
      /* else if(command=="Print")
       {            
    	  // 
    	  url="../../../../printCCA.html";
    	  if(gradeName.trim().length!=0)
    		  {
    		  url+="?cg.city_grade_name="+gradeName;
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
       }*/
       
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
          getSlab_Model();
          
      }
   }
}






function addRow(baseResponse)
{
	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	   
	  if(flag=="success")
	  {                       

         
         var items=new Array();                                     
         /*var gradeId = baseResponse.getElementsByTagName("gradeId")[0].firstChild.nodeValue;
         var gradeName = baseResponse.getElementsByTagName("gradeName")[0].firstChild.nodeValue;*/
         				items[0]=baseResponse.getElementsByTagName("slabId")[0].firstChild.nodeValue;
                        items[1]=baseResponse.getElementsByTagName("slabMastId")[0].firstChild.nodeValue;
                        items[2]=baseResponse.getElementsByTagName("payFrom")[0].firstChild.nodeValue;
                        items[3]=baseResponse.getElementsByTagName("payTo")[0].firstChild.nodeValue;
                        items[4]=baseResponse.getElementsByTagName("userSetMaxVal")[0].firstChild.nodeValue;
      
         
         
         var tbody=document.getElementById("tblList");
         var table=document.getElementById("Existing");
      
         var mycurrent_row=document.createElement("TR");
          mycurrent_row.id=items[0]+"r";
         var cell=document.createElement("TD");
         
         var anc=document.createElement("A");       
         var url="javascript:loadValuesFromTable('" +items[0]+"r" + "')";              
         anc.href = url;
         var txtedit=document.createTextNode("Edit");
         anc.appendChild(txtedit);
         cell.appendChild(anc);
         mycurrent_row.appendChild(cell);
         
         var cell2 =document.createElement("TD");    
         var slabId=document.createTextNode(items[0]);
         cell2.appendChild(slabId);       
         mycurrent_row.appendChild(cell2);       

         var cell3 =document.createElement("TD");    
         var slabMastId=document.createTextNode(items[1]);                         
         cell3.appendChild(slabMastId);       
         mycurrent_row.appendChild(cell3);
         
         var cell4 =document.createElement("TD");    
         var payFrom=document.createTextNode(items[2]);                         
         cell4.appendChild(payFrom);       
         mycurrent_row.appendChild(cell4);
         
         var cell5 =document.createElement("TD");    
         var payTo=document.createTextNode(items[3]);                         
         cell5.appendChild(payTo);       
         mycurrent_row.appendChild(cell5);
         
         var cell6 =document.createElement("TD");    
         var userSetMaxVal=document.createTextNode(items[4]);                         
         cell6.appendChild(userSetMaxVal);       
         mycurrent_row.appendChild(cell6);
         
         tbody.appendChild(mycurrent_row);
        
         document.getElementById("slabId").value ="";
     	 document.getElementById("slabMastId").value ="";
     	document.getElementById("payFrom").value ="";
     	document.getElementById("payTo").value ="";
     	document.getElementById("userSetMaxVal").value ="";
         
     	alert("Record Inserted Into Database successfully.");
     	 
         document.forms[0].cmdAdd.disabled=false;
         document.forms[0].cmdUpdate.disabled=true;
         document.forms[0].cmdDelete.disabled=true;    
         
       }
	   else
	   {
		   alert("Failed to Add values");
	   }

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
             
				  var items=new Array();                                     
			         /*var gradeId = baseResponse.getElementsByTagName("gradeId")[0].firstChild.nodeValue;
			         var gradeName = baseResponse.getElementsByTagName("gradeName")[0].firstChild.nodeValue;*/
			         				items[0]=baseResponse.getElementsByTagName("slabId")[0].firstChild.nodeValue;
			                        items[1]=baseResponse.getElementsByTagName("slabMastId")[0].firstChild.nodeValue;
			                        items[2]=baseResponse.getElementsByTagName("payFrom")[0].firstChild.nodeValue;
			                        items[3]=baseResponse.getElementsByTagName("payTo")[0].firstChild.nodeValue;
			                        items[4]=baseResponse.getElementsByTagName("userSetMaxVal")[0].firstChild.nodeValue;
			      
			         
			         
			         var tbody=document.getElementById("tblList");
			         var table=document.getElementById("Existing");
			      
			         var mycurrent_row=document.createElement("TR");
			          mycurrent_row.id=items[0]+"r";
			         var cell=document.createElement("TD");
			         
			         var anc=document.createElement("A");       
			         var url="javascript:loadValuesFromTable('" +items[0]+"r" + "')";              
			         anc.href = url;
			         var txtedit=document.createTextNode("Edit");
			         anc.appendChild(txtedit);
			         cell.appendChild(anc);
			         mycurrent_row.appendChild(cell);
			         
			         var cell2 =document.createElement("TD");    
			         var slabId=document.createTextNode(items[0]);
			         cell2.appendChild(slabId);       
			         mycurrent_row.appendChild(cell2);       

			         var cell3 =document.createElement("TD");    
			         var slabMastId=document.createTextNode(items[1]);                         
			         cell3.appendChild(slabMastId);       
			         mycurrent_row.appendChild(cell3);
			         
			         var cell4 =document.createElement("TD");    
			         var payFrom=document.createTextNode(items[2]);                         
			         cell4.appendChild(payFrom);       
			         mycurrent_row.appendChild(cell4);
			         
			         var cell5 =document.createElement("TD");    
			         var payTo=document.createTextNode(items[3]);                         
			         cell5.appendChild(payTo);       
			         mycurrent_row.appendChild(cell5);
			         
			         var cell6 =document.createElement("TD");    
			         var userSetMaxVal=document.createTextNode(items[4]);                         
			         cell6.appendChild(userSetMaxVal);       
			         mycurrent_row.appendChild(cell6);
			         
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
       alert("Record Updated Successfully.");
       var items=new Array();
       items[0]=baseResponse.getElementsByTagName("slabId")[0].firstChild.nodeValue;
       items[1]=baseResponse.getElementsByTagName("slabMastId")[0].firstChild.nodeValue;
       items[2]=baseResponse.getElementsByTagName("payFrom")[0].firstChild.nodeValue;
       items[3]=baseResponse.getElementsByTagName("payTo")[0].firstChild.nodeValue;
       items[4]=baseResponse.getElementsByTagName("userSetMaxVal")[0].firstChild.nodeValue;

       var r=document.getElementById(items[0]+"r");    
       var rcells=r.cells;
       
        rcells.item(1).firstChild.nodeValue=items[0];
        rcells.item(2).firstChild.nodeValue=items[1];
        rcells.item(3).firstChild.nodeValue=items[2];
        rcells.item(4).firstChild.nodeValue=items[3];
        
        refresh();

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
		  var slabId = baseResponse.getElementsByTagName("slabId")[0].firstChild.nodeValue+"r";
		  
		  var tbody=document.getElementById("Existing");
		  //check
		  var r=document.getElementById(slabId);
		  var ri=r.rowIndex;
		  tbody.deleteRow(ri);
		  refresh();
		  
		  /*document.forms[0].classId.value="";
		  document.forms[0].classDesc.value="";
		  
		  document.forms[0].cmdAdd.disabled=false;
	      document.forms[0].cmdUpdate.disabled=true;
	      document.forms[0].cmdDelete.disabled=true;*/
		  
		   
		  alert("Deleted Successfully");
		                      
	  }
	  else
	  {
	      alert("Unable to Delete");
      }
}


 function loadValuesFromTable(rid)
{   
	
      var r=document.getElementById(rid); 
      var rcells=r.cells;
    
      var tbody=document.getElementById("tblList");
      var table=document.getElementById("Existing");
      
      document.getElementById("slabId").value=rcells.item(1).firstChild.nodeValue;
      //Here we go for combo settings
      //document.getElementById("slabMastId").options[document.getElementById("slabMastId").selectedIndex].value=rcells.item(2).firstChild.nodeValue;
      var v=rcells.item(2).firstChild.nodeValue;
      
      var myselect=document.getElementById("slabMastId");
      for (var i=0; i<myselect.options.length; i++){
       if (myselect.options[i].text==v){
    	myselect.options[i].selected=true;
    	
       }
        
      
       }
      document.getElementById("payFrom").value=rcells.item(3).firstChild.nodeValue;
      document.getElementById("payTo").value=rcells.item(4).firstChild.nodeValue;
      document.getElementById("userSetMaxVal").value=rcells.item(5).firstChild.nodeValue;
      
      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
    
    
}

//My pagination code

 
 function getSlab_Master()
{
	 url="../../../../getSlabMstSlab.html?rnd="+new Date().getTime();
     
 	  
      
       var req=getTransport();
       req.open("GET",url,true);        
       req.onreadystatechange=function()
       {
    	   //alert('lop');
    	   
    		//   alert('lop');
    		   var type=document.getElementById("slabMastId");   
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
  
  function getSlab_Model()  
  
  {
  
       
      // 
     var slabId=document.getElementById("slabId").value;
      var slabMastId=document.getElementById("slabMastId").value;
      var updatedBy=document.getElementById("updatedBy").value;
      var payFrom=document.getElementById("payFrom").value;
      var payTo=document.getElementById("payTo").value;
      var userSetMaxVal=document.getElementById("userSetMaxVal").value;
      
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
        
        url="../../../../getSlab.html?s.rnd="+new Date().getTime();
        
        //s.slab_id="+slabId+"&s.slab_mast_id="+slabMastId+"&s.pay_from="+payFrom+"&s.pay_to="+payTo+"&
        if(slabId.trim().length!=0)
        	{
        	url+="&s.slab_id="+slabId;
        	}
  	  if(slabMastId.trim().length!=0)
  		  {
  		url+="&s.slab_mast_id="+slabMastId;
  		  }
  	  if(payFrom.trim().length!=0)
  		  {
  		url+="&s.pay_from="+payFrom;
  		  }
  	if(payTo.trim().length!=0)
	  {
	url+="&s.pay_to="+payTo;
	  }
  	if(userSetMaxVal.trim().length!=0)
	  {
	url+="&s.user_set_max_val="+userSetMaxVal;
	  }
  	
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {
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
              // stopwaiting(document.HRM_EmpSearch);
               var response=req.responseXML.getElementsByTagName("response")[0];
                
                var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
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
                
                }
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
                        items[0]=service[i].getElementsByTagName("slabId")[0].firstChild.nodeValue;
                        items[1]=service[i].getElementsByTagName("slabMastId")[0].firstChild.nodeValue;
                        items[2]=service[i].getElementsByTagName("payFrom")[0].firstChild.nodeValue;
                        items[3]=service[i].getElementsByTagName("payTo")[0].firstChild.nodeValue;
                        items[4]=service[i].getElementsByTagName("userSetMaxVal")[0].firstChild.nodeValue;
                        
                        //alert(items[0]+":"+items[1]+":"+items[2]+":"+items[3]+":");
                        var tbody=document.getElementById("tblList");
                        var mycurrent_row=document.createElement("TR");
                        mycurrent_row.id=items[0]+"r";
                      
                                                
                         var cell=document.createElement("TD");
                       
                         var slabId=document.createTextNode(items[0]);
                         
        		         var anc=document.createElement("A");       
        		         var url="javascript:loadValuesFromTable('" +items[0]+"r" + "')";              
        		         anc.href = url;
        		         var txtedit=document.createTextNode("Edit");
        		         anc.appendChild(txtedit);
        		         cell.appendChild(anc);
        		         mycurrent_row.appendChild(cell);
                         
        		         var cell2 =document.createElement("TD");    
        		         
        		         cell2.appendChild(slabId);       
        		         mycurrent_row.appendChild(cell2);       

        		         var cell3 =document.createElement("TD");    
        		         var slabMastId=document.createTextNode(items[1]);                         
        		         cell3.appendChild(slabMastId);       
        		         mycurrent_row.appendChild(cell3);
        		         
        		         var cell4 =document.createElement("TD");    
        		         var payFrom=document.createTextNode(items[2]);
        		         cell4.align="right";
        		         cell4.appendChild(payFrom);       
        		         mycurrent_row.appendChild(cell4);
        		         
        		         var cell5 =document.createElement("TD");    
        		         var payTo=document.createTextNode(items[3]); 
        		         cell5.align="right"
        		         cell5.appendChild(payTo);       
        		         mycurrent_row.appendChild(cell5);
        		         
        		         var cell6 =document.createElement("TD");    
        		         var userSetMaxVal=document.createTextNode(items[4]);                         
        		         cell6.appendChild(userSetMaxVal);       
        		         mycurrent_row.appendChild(cell6);
        		         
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



function changepagesize()
{

           __pagination=document.getElementById("cmbpagination").value;
            var v=document.getElementsByName("sel");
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



