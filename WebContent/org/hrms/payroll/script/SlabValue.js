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
function add()
{
	
	var slab_mast_id=document.getElementById("slabMastId").value;
	var updatedby=document.getElementById("updatedBy").value;
	
	var cols=document.getElementById("cols").value;
	var rows=document.getElementById("rows").value;
	
	if(cols!=0)
		{
	for(var r=0;r<rows;r++)
		{
			for(var c=0;c<cols;c++)
				{
					
						//Ur insert script here
						var gradeId=document.getElementById("gr"+r+c).value;
						var slabId=document.getElementById("sid"+r+c).value;
						var allowance=document.getElementById("txt"+r+c).value;
						url="../../../../addSlabValue.html?rnd="+new Date().getTime()+"&slv.slab_mast_id="+slab_mast_id+"&slv.updated_by="+updatedby;
						url+="&slv.city_grade_id="+gradeId+"&slv.slab_id="+slabId+"&slv.allowance="+allowance;
						  var req=getTransport();
					    req.open("GET",url,true);        
					    req.onreadystatechange=function()
					    {
					    	if(req.readyState==4)
					    	  {
					    	      if(req.status==200)
					    	      {    
					    	       
					    	    	  
					    	      }
					    	  }
					    }
					    if(window.XMLHttpRequest)
					        req.send(null);
					else req.send();
				
				
				}
		}
		}
	else
		{
		alert("There is no records to insert!");
		}
	
    
	
    
  
	
	}

function LoadDynaTable()
{
	var slab_mast_id=document.getElementById("slabMastId").value;
	url="../../../../dynaTableSlabValue.html?rnd="+new Date().getTime()+"&slv.slab_mast_id="+slab_mast_id;
    
	var type=document.getElementById("dynaTable");
    
    var req=getTransport();
    req.open("GET",url,true);        
    req.onreadystatechange=function()
    {
    	if(req.readyState==4)
    	  {
    	      if(req.status==200)
    	      {    
    	       
    	type.innerHTML=req.responseText;
    	      }
    	  }
    }
    if(window.XMLHttpRequest)
        req.send(null);
else req.send();
}