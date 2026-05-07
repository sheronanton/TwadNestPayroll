var service;
var seq=0;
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
	
	document.getElementById("e_id").value="";
	document.getElementById("element").value="";
	document.getElementById("full").value="";
	document.getElementById("date_from").value="";
	document.getElementById("date_to").value="";
	document.getElementById("seq_no").value="";
	
    document.getElementById("etype").options.length=1;
   // document.getElementById("etype").disabled=false
   
    document.forms[0].cmdAdd.disabled=false;
    document.forms[0].cmdUpdate.disabled=true;
    document.forms[0].cmdDelete.disabled=true;     
    //alert(document.getElementById("etype").value);
    callServer('Load');
   
    var tbody=document.getElementById("tblList");
    var t=0;
   
}
function checking()
{
	if(document.getElementById("etype").value==0)
		{alert("Choose Element Type"); return 0;}
	else if(document.getElementById("element").value=="")
		{alert("Enter the Element Name"); return 0;}
	else if(document.getElementById("full").value=="")
		{alert("Enter the Full description");return 0;}
	else if(document.getElementById("date_from").value=="")
		{alert("Choose the Effective from date");return 0;}
	else if(document.getElementById("date_to").value=="")
	{alert("Choose the Effective to date");return 0;}
	else if(document.getElementById("seq_no").value=="")
		{alert("Enter the Sequence No");return 0;}
	else
	{return 1;}
	
}

function callServer(command)
{
  
	
	    
      var etype=document.getElementById("etype").value;
      var e_id=document.getElementById("e_id").value;
      var element=document.getElementById("element").value;
      var full=document.getElementById("full").value;
      var date_from=document.getElementById("date_from").value;
      var date_to=document.getElementById("date_to").value;
      var seq_no=document.getElementById("seq_no").value;
      var url="";
      var browser=navigator.appName;
      //alert(browser);
      if(browser=="Netscape")
    	  {
    	  var dd1=date_from.split('/');
    	  date_from=dd1[1]+"/"+dd1[0]+"/"+dd1[2];
    	  var dd2=date_to.split('/');
    	  date_to=dd2[1]+"/"+dd2[0]+"/"+dd2[2];
    	   	  
    	  }
      var a = date_from.split('/');
      var b = date_to.split('/');
      var sDate = new Date(a[2],a[0]-1,a[1]);	
	  var eDate = new Date(b[2],b[0]-1,b[1]);
	  if (sDate >= eDate )	
	  {
		  alert("Effective to date must be greater than Effective from date");
		  return 0;
	  }
	  
      if(command=="Add")
       { 
    	  if(checking())
    	  {
	      	   			url="../../../../addElements.html?sme.element_type_id="+etype+"&sme.name="+element+"&sme.long_name="+full+"&sme.effective_from_date="+date_from+"&sme.effective_to_date="+date_to+"&sme.order_seq_no="+seq_no;
	                       req=getTransport();
	                      req.open("GET",url,true);        
	                      req.onreadystatechange=function()
	                      {
	                         processResponse(req);
	                      }   
	                      req.send(null);
    	  }
           }   
          	   			
    	
       else if(command=="Update")
       {		
    	  
    	   if(checking())
    		   {
    	   url="../../../../updateElements.html?sme.element_type_id="+etype+"&sme.name="+element+"&sme.long_name="+full+"&sme.effective_from_date="+date_from+"&sme.effective_to_date="+date_to+"&sme.order_seq_no="+seq_no+"&sme.element_id="+e_id;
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
   
    		url="../../../../deleteElements.html?&sme.element_id="+e_id;
    	   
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
    	  url="../../../../getCCA.html";
    	  if(gradeName.trim().length!=0)
    		  {
    		  url+="?cg.city_grade_name="+gradeName;
    		  }
    	  
		            var req=getTransport();
		            
		            req.open("GET",url,true); 
		            req.onreadystatechange=function()
		            {
		            
		               processResponse(req);
		            }   
		            req.send(null);
       }
       else if(command=="Load")
       {            
    	   
    	  
    	  url="../../../../loadElements.html";
    	  	  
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
    	  
    	  url="../../../../printElements.html";
    	  
		            var req=getTransport();
		            
		            req.open("GET",url,true);
		            
		            req.onreadystatechange=function()
		            {
		            	if(req.readyState==4)
		            		{
		       
		            		}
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
        
    	  
          var baseResponse=req.responseXML.getElementsByTagName("response")[0];
         
          var tagCommand=baseResponse.getElementsByTagName("command")[0];
          
          var command=tagCommand.firstChild.nodeValue;
          
          if(command=="Add")
          {
             //addRow(baseResponse); 
        	  alert("Added Successfully");
        	  refresh();
              
          }
          else if(command=="Delete")
          { 
        	// deleteRow(baseResponse);
        	alert("Deleted Successfully");
        	refresh();
          }
          
          else if(command=="Update")
          {
        	//updateRow(baseResponse);
        	alert("Updated Successfully");
        	refresh();
          }
           
           else if(command=="LoadType")
           { 
         	  
         	   getLoad(baseResponse);
           }
           else if(command=="LoadElement")
           { 
         	   
         	   LoadElement(baseResponse);
           }
          SlabElements();
          
      }
   }
}






function addRow(baseResponse)
{
	  var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue; 
	   
	  if(flag=="success")
	  {                       

                          
       
         var e_id = baseResponse.getElementsByTagName("e_id")[0].firstChild.nodeValue;
         var element = baseResponse.getElementsByTagName("element")[0].firstChild.nodeValue;
         
      
         
         
         var tbody=document.getElementById("tblList");
         var table=document.getElementById("Existing");
      
         var mycurrent_row=document.createElement("TR");
         mycurrent_row.id=e_id+"r";
         var cell=document.createElement("TD");
         var anc=document.createElement("A");       
         var url="javascript:loadValuesFromTable('" +e_id+"r" + "')";              
         anc.href = url;
         var txtedit=document.createTextNode("Edit");
         anc.appendChild(txtedit);
         cell.appendChild(anc);
         mycurrent_row.appendChild(cell);
     
         var cell2 =document.createElement("TD");    
         var category=document.createTextNode(e_id);
         cell2.appendChild(category);       
         mycurrent_row.appendChild(cell2);    

         var cell4 =document.createElement("TD");    
         var element=document.createTextNode(element);                         
         cell4.appendChild(element);       
         mycurrent_row.appendChild(cell4);
         
            
         tbody.appendChild(mycurrent_row);
        
         
         
     	alert("Record Inserted Into Database successfully.");
     	document.getElementById("etype").options.length=1;
  refresh();
         
       }
	   else
	   {
		   alert("Failed to Add values");
	   }

}


function getLoad(baseResponse)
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
		var type=document.getElementById("etype");                     
		var len=baseResponse.getElementsByTagName("record").length;
            
		for(var k=0;k<len;k++)
        {
         
			var id = baseResponse.getElementsByTagName("id")[k].firstChild.nodeValue;
			var name = baseResponse.getElementsByTagName("name")[k].firstChild.nodeValue;   

			if (window.navigator.appName.toLocaleLowerCase().indexOf("netscape")==-1)
			{
			 var option=document.createElement("OPTION");
			 option.value=id;
			 option.id=name;
			 option.name=name;
			 option.text=name;
			
			 type.options.add(option);
			}
			else
			{
			 var option=document.createElement("OPTION");
			 option.value=id;
			 option.text=name;
			 type.appendChild(option);
			}
        }
   }
   else
   {
       alert("Failed to load values");
   }                                  
}
function LoadElement(baseResponse)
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
		var type=document.getElementById("element");                     
		var len=baseResponse.getElementsByTagName("record").length;
		
		for(var k=0;k<len;k++)
        {
         
			var id = baseResponse.getElementsByTagName("id")[k].firstChild.nodeValue;
			var name = baseResponse.getElementsByTagName("name")[k].firstChild.nodeValue;   
			
			
			if (window.navigator.appName.toLocaleLowerCase().indexOf("netscape")==-1)
			{
			 var option=document.createElement("OPTION");
			 option.value=id;
			 option.id=name;
			 option.name=name;
			 option.text=name;
			 
			 type.options.add(option);
			}
			else
			{
				 var option=document.createElement("OPTION");
				 option.value=id;
				 option.id=name;
				 option.name=name;
				 option.text=name;
				
				 type.appendChild(option);
			}
			
			

        }
   }
   else
   {
       alert("Failed to load values");
   }                                  
}

function updateRow(baseResponse)
{
	var flag=baseResponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
     if(flag=="success")
   {   
      
       var items=new Array();
       items[0]=baseResponse.getElementsByTagName("e_id")[0].firstChild.nodeValue;
       items[1]=baseResponse.getElementsByTagName("element")[0].firstChild.nodeValue;
       
       var r=document.getElementById(items[0]+"r");    
       var rcells=r.cells;
     
        rcells.item(1).firstChild.nodeValue=items[1];
        rcells.item(2).firstChild.nodeValue=items[2];
     
        alert("Record Updated Successfully.");
  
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
		  var e_id = baseResponse.getElementsByTagName("e_id")[0].firstChild.nodeValue;
		   var tbody=document.getElementById("Existing");
		 
		  var r=document.getElementById(e_id+"r");
		  var ri=r.rowIndex;
		  tbody.deleteRow(ri);
		 
		 
			 
		  alert("Deleted Successfully");
		  
		  refresh();                  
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
      

      for(var i=0;i<document.getElementById("etype").length;i++)
      {	  
    	  if(document.getElementById("etype").options[i].text==rcells.item(1).firstChild.nodeValue)
    	  {
    		  document.getElementById("etype").options[i].selected='selected';
    	  }
     }
      
    /*   for(var i=0;i<document.getElementById("element").length;i++)
      {	  
    	  if(document.getElementById("element").options[i].text==rcells.item(3).firstChild.nodeValue)
    	  {
    		  document.getElementById("element").options[i].selected='selected';
    	  }
     }
      
      //var va=;
      //alert(va);   
       */

   
      document.getElementById("e_id").value=rcells.item(2).firstChild.nodeValue;
      document.getElementById("element").value=rcells.item(3).firstChild.nodeValue;
      document.getElementById("full").value=rcells.item(4).firstChild.nodeValue;
      document.getElementById("date_from").value=rcells.item(5).firstChild.nodeValue;
      document.getElementById("date_to").value=rcells.item(6).firstChild.nodeValue;
      document.getElementById("seq_no").value=rcells.item(7).firstChild.nodeValue;
     
      //document.getElementById("etype").options[ document.getElementById("etype").selectedIndex].selected='selected';
     // document.getElementById("etype").disabled=true;
      
      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
    
   
}   


 // My Pagination starts here:
 
  
  function SlabElements()  
  
  {
  
	
	      
      var url="";

      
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
        
        url="../../../../getElements.html?rnd="+new Date().getTime();
        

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
              //  stopwaiting(document.HRM_EmpSearch);
               var response=req.responseXML.getElementsByTagName("response")[0];
                
                var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="failure")
                {
                  /*    try
                    {
                    
                    var flag1=response.getElementsByTagName("flag")[1].firstChild.nodeValue;
                   if(flag1!=null)
                    {
                        alert(flag1);
                        self.opener.window.close();
                        self.close();
                            return;
                    }
                    }catch(e){} 
                     
                    alert("No Employee exists under this criterial");
                    document.HRM_EmpSearch.txtEmpName.value="";
                    document.HRM_EmpSearch.txtgpf.value="";
                     document.HRM_EmpSearch.cmbsgroup.value="0";
                    document.HRM_EmpSearch.cmbdes.value="0";
                    s=0;
                    var tbody=document.getElementById("tb");
                      try{tbody.innerHTML="";}
                  catch(e) {tbody.innerText="";} */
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
               
                  
                    /* Getting the employee tag from the xml framed in servlet
                            
                     If the employee tag exists
                     grid tbody id is stored in a variable.
                      Making the grid clear by assigning null value to variable tbody.
                    */  
                   service=response.getElementsByTagName("record");
                     if(service)
                     {
                     ///////////////////////////////
                        var i=0;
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
// alert('test');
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
                   
                   
                  s=0;seq=0;
                for(i=p;i<service.length&& c<__pagination;i++)
                {
                     c++;
                     
                        //var items=new Array();  
                     	var etype=service[i].getElementsByTagName("etype")[0].firstChild.nodeValue;
                        var e_id=service[i].getElementsByTagName("e_id")[0].firstChild.nodeValue;
                        var element=service[i].getElementsByTagName("element")[0].firstChild.nodeValue;
                        var full=service[i].getElementsByTagName("full")[0].firstChild.nodeValue;
                        var date_from=service[i].getElementsByTagName("date_from")[0].firstChild.nodeValue;
                        var date_to=service[i].getElementsByTagName("date_to")[0].firstChild.nodeValue;
                        var seq_no=service[i].getElementsByTagName("seq_no")[0].firstChild.nodeValue;
                     
                   
                        var tbody=document.getElementById("tblList");
                        var mycurrent_row=document.createElement("TR");
                        mycurrent_row.id=e_id+"r";
                       
                                                
                         var cell=document.createElement("TD");
                         var anc=document.createElement("A");       
        		         var url="javascript:loadValuesFromTable('" +e_id+"r" + "')";              
        		         anc.href = url;
        		         var txtedit=document.createTextNode("Edit");
        		         anc.appendChild(txtedit);
        		         cell.appendChild(anc);
        		         mycurrent_row.appendChild(cell);
        		         
        		         var cell4 =document.createElement("TD");  
        		         var etype=document.createTextNode(etype);
        		         cell4.appendChild(etype);       
        		         mycurrent_row.appendChild(cell4);
                         
        		         var cell2 =document.createElement("TD");    
        		         var category=document.createTextNode(e_id);
        		         cell2.appendChild(category);       
        		         mycurrent_row.appendChild(cell2);          

        		         var cell3 =document.createElement("TD"); 
        		         var element=document.createTextNode(element);
        		         cell3.appendChild(element);       
        		         mycurrent_row.appendChild(cell3);
        		         
        		         var cell5 =document.createElement("TD"); 
        		         var full=document.createTextNode(full);
        		         cell5.appendChild(full);       
        		         mycurrent_row.appendChild(cell5);
        		         
        		         var cell6 =document.createElement("TD");    
        		         var date_from=document.createTextNode(date_from);
        		         cell6.appendChild(date_from);       
        		         mycurrent_row.appendChild(cell6);       

        		         var cell7 =document.createElement("TD");  
        		         var date_to=document.createTextNode(date_to);
        		         cell7.appendChild(date_to);       
        		         mycurrent_row.appendChild(cell7);
        		         
        		         var cell8 =document.createElement("TD");  
        		         var seq_no=document.createTextNode(seq_no);
        		         cell8.appendChild(seq_no);       
        		         mycurrent_row.appendChild(cell8);
        		                 		         
        		        
        		      
        		         tbody.appendChild(mycurrent_row);
        		         seq++;
                       
                }
            
                    
                    
                    
                    ///////////////////////////////
                    
                    }          
                       
                       
            //  alert(page);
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

function selectElements()
{
	var etype=document.getElementById("etype").value;
	document.getElementById("element").options.length=1;
	
	url="../../../../loadElementSlab.html?smet.element_type_id="+etype+"&rnd="+new Date().getTime();


      var req=getTransport();
      
      req.open("GET",url,true);
      
      req.onreadystatechange=function()
      {
      	if(req.readyState==4)
      		{
      		
      		 processResponse(req);
      		}
        
      }   
      req.send(null);
	
}





