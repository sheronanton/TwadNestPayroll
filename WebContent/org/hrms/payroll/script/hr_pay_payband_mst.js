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
	
	document.getElementById("band_id").value="";
	document.getElementById("band").value="";
	document.getElementById("start").value="";
	document.getElementById("end").value="";
	document.getElementById("min").value="";
	//document.getElementById("max").value="";
	
    //document.getElementById("band").options.length=1;
   // document.getElementById("etype").disabled=false
   
    document.forms[0].cmdAdd.disabled=false;
    document.forms[0].cmdUpdate.disabled=true;
    document.forms[0].cmdDelete.disabled=true;     
    //alert(document.getElementById("etype").value);
    //callServer('Load');
   
    var tbody=document.getElementById("tblList");
    var t=0;
   
}
function checking()
{
	
	if(document.getElementById("band").value=="")
		{alert("Enter the Band"); return 0;}
	else if(document.getElementById("start").value=="")
		{alert("Enter the basic start");return 0;}
	else if(document.getElementById("end").value=="")
		{alert("Enter the basic end");return 0;}
	else if(document.getElementById("min").value=="")
	{alert("Enter the Incr %");return 0;}
	
	else
	{return 1;}
	
}

function callServer(command)
{
  
	
	    
      var band_id=document.getElementById("band_id").value;
      var band=document.getElementById("band").value;
      var start=document.getElementById("start").value;
      var end=document.getElementById("end").value;
      var min=document.getElementById("min").value;
     // var max=document.getElementById("max").value;
     
      var url="";
     
      if(command=="Add")
       { 
    	  if(checking())
    	  {
	      	   			url="../../../../addPaybandMst.html?pmm.payband="+band+"&pmm.basic_start="+start+"&pmm.basic_end="+end+"&pmm.incr_percentage="+min;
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
    		   url="../../../../updatePaybandMst.html?pmm.payband="+band+"&pmm.basic_start="+start+"&pmm.basic_end="+end+"&pmm.incr_percentage="+min+"&pmm.payband_id="+band_id;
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
   
    	   url="../../../../deletePaybandMst.html?pmm.payband_id="+band_id;
    	   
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
    	  
    	   url="../../../../loadPaybandMst.html";
    	  	  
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
             // addRow(baseResponse); 
        	  alert("Added Successfully");
        	  refresh();
              
          }
          else if(command=="Delete")
          { 
        	//  deleteRow(baseResponse);
        	alert("Deleted Successfully");
        	refresh();
          }
          
          else if(command=="Update")
          {
        	// updateRow(baseResponse);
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
          PayBandMst();
          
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
		var band=document.getElementById("band");                     
		var len=baseResponse.getElementsByTagName("record").length;
            
		for(var k=0;k<len;k++)
        {
         
			var id = baseResponse.getElementsByTagName("band")[k].firstChild.nodeValue;
			//var name = baseResponse.getElementsByTagName("name")[k].firstChild.nodeValue;   
			 
			 var option=document.createElement("OPTION");
			 option.value=id;
			 option.text=id;
			 band.appendChild(option);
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
			 
			 var option=document.createElement("OPTION");
			 option.value=id;
			 option.id=name;
			 option.name=name;
			 option.text=name;
			 type.appendChild(option);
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
      

     /* for(var i=0;i<document.getElementById("etype").length;i++)
      {	  
    	  if(document.getElementById("etype").options[i].text==rcells.item(1).firstChild.nodeValue)
    	  {
    		  document.getElementById("etype").options[i].selected='selected';
    	  }
     }
      
   for(var i=0;i<document.getElementById("element").length;i++)
      {	  
    	  if(document.getElementById("element").options[i].text==rcells.item(3).firstChild.nodeValue)
    	  {
    		  document.getElementById("element").options[i].selected='selected';
    	  }
     }
      
      //var va=;
      //alert(va);   
       */

   
      document.getElementById("band_id").value=rcells.item(1).firstChild.nodeValue;
      document.getElementById("band").value=rcells.item(2).firstChild.nodeValue;
      document.getElementById("start").value=rcells.item(3).firstChild.nodeValue;
      document.getElementById("end").value=rcells.item(4).firstChild.nodeValue;
      document.getElementById("min").value=rcells.item(5).firstChild.nodeValue;
      //document.getElementById("max").value=rcells.item(6).firstChild.nodeValue;
     
      //document.getElementById("etype").options[ document.getElementById("etype").selectedIndex].selected='selected';
     // document.getElementById("etype").disabled=true;
      
      document.forms[0].cmdAdd.disabled=true;
      document.forms[0].cmdUpdate.disabled=false;
      document.forms[0].cmdDelete.disabled=false;
    
   
}   


 // My Pagination starts here:
 
  
  function PayBandMst()  
  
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
        
        url="../../../../getPaybandMst.html?rnd="+new Date().getTime();
        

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
                     	var band_id=service[i].getElementsByTagName("band_id")[0].firstChild.nodeValue;
                        var band=service[i].getElementsByTagName("band")[0].firstChild.nodeValue;
                        var start=service[i].getElementsByTagName("start")[0].firstChild.nodeValue;
                        var end=service[i].getElementsByTagName("end")[0].firstChild.nodeValue;
                        var min=service[i].getElementsByTagName("min")[0].firstChild.nodeValue;
                        //var max=service[i].getElementsByTagName("max")[0].firstChild.nodeValue;
                                             
                   
                        var tbody=document.getElementById("tblList");
                        var mycurrent_row=document.createElement("TR");
                        mycurrent_row.id=band_id+"r";
                       
                                                
                         var cell=document.createElement("TD");
                         var anc=document.createElement("A");       
        		         var url="javascript:loadValuesFromTable('" +band_id+"r" + "')";              
        		         anc.href = url;
        		         var txtedit=document.createTextNode("Edit");
        		         anc.appendChild(txtedit);
        		         cell.appendChild(anc);
        		         mycurrent_row.appendChild(cell);
        		         
        		         var cell4 =document.createElement("TD");  
        		         var band_id=document.createTextNode(band_id);
        		         cell4.appendChild(band_id);       
        		         mycurrent_row.appendChild(cell4);
                         
        		         var cell2 =document.createElement("TD");    
        		         var band=document.createTextNode(band);
        		         cell2.appendChild(band);       
        		         mycurrent_row.appendChild(cell2);          

        		         var cell3 =document.createElement("TD"); 
        		         var start=document.createTextNode(start);
        		         cell3.appendChild(start);       
        		         mycurrent_row.appendChild(cell3);
        		         
        		         var cell5 =document.createElement("TD"); 
        		         var end=document.createTextNode(end);
        		         cell5.appendChild(end);       
        		         mycurrent_row.appendChild(cell5);
        		         
        		         var cell6 =document.createElement("TD");    
        		         var min=document.createTextNode(min);
        		         cell6.appendChild(min);       
        		         mycurrent_row.appendChild(cell6);       

        		              		        
        		      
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





