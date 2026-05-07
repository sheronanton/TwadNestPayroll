var service;
var __pagination=10;
// alert('test');
var totalblock=0;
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

var s=0;
 function getDesignation()
    {
        var type=document.Desigsearch.cmbsgroup.options[document.Desigsearch.cmbsgroup.selectedIndex].value;
        //alert(type)
        if(type!=0)
        {
            var din=document.getElementById("divdes");
            din.style.visibility="visible";
            document.Desigsearch.cmbdes.style.visibility="visible";
            loadOfficesByType(type);
        }
        else
        {
            document.Desigsearch.cmbdes.value="0";
             var din=document.getElementById("divdes");
            din.style.visibility="hidden";
            document.Desigsearch.cmbdes.style.visibility="hidden";
        }
    }
    
  
  
  
    
    
     function loadOfficesByType(type)
    {
        //alert(type);
        var type=document.Desigsearch.cmbsgroup.options[document.Desigsearch.cmbsgroup.selectedIndex].value;
        startwaiting(document.Desigsearch) ;
         service=null;
      
      
        
       var url="../../../../../EmpJoinigPopupServ.view?Command=SGroup&cmbsgroup=" + type ;
        var req=getTransport();
        req.open("GET",url,true);        
        req.onreadystatechange=function()
        {
             loadDesignation(req);
        }
         if(window.XMLHttpRequest)
                        req.send(null);
                else req.send();
    }
    
function  loadDesignation(req)
{
     if(req.readyState==4)
        {
          if(req.status==200)
          { 
               // alert(req);
                var des=document.getElementById("cmbdes");
                var i=0;
                var response=req.responseXML.getElementsByTagName("response")[0];
                var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                des.innerHTML="";
                
                 stopwaiting(document.Desigsearch);
                if(flag=="failure")
                {
                    alert("No Designation exists under this level");
                    
                    document.Desigsearch.txtEmpName.value="";
                    document.Desigsearch.txtgpf.value="";
                     document.Desigsearch.cmbsgroup.value="0";
                    document.Desigsearch.cmbdes.value="0";
                    s=0;
                    var tbody=document.getElementById("tb");
                      try{tbody.innerHTML="";}
                  catch(e) {tbody.innerText="";}
                    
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
                
                    var value=response.getElementsByTagName("option");
                    var option=document.createElement("OPTION");
                    option.text="--Select Designation--";
                    option.value="0";
                    try
                    {
                        des.add(option);
                    }catch(errorObject)
                    {
                        des.add(option,null);
                    }
                    for(var i=0;i<value.length;i++)
                    {
                        var tmpoption=value.item(i);
                        var id=tmpoption.getElementsByTagName("id")[0].firstChild.nodeValue;
                        var name=tmpoption.getElementsByTagName("name")[0].firstChild.nodeValue;
                        var option=document.createElement("OPTION");
                          option.text=name;
                          option.value=id+"-"+name;
                          //Making Browser Independent
                          try
                          {
                              des.add(option);
                          }
                          catch(errorObject)
                          {
                              des.add(option,null);
                          }
                    }
                
                }
        
        }
        
    }
    

}





/////////////////////////////////////////////////////////////////////////////

function getdesig(){
	var v=document.getElementsByName("cmbdes");
	if(v){

           for(i=0;i<v.length;i++){    

        	   var des=v[i].value;
        	   Minimize();
            opener.doDesig(des);
            //opener.focus();
            return true;
        
       
    }
}
}



function pick(t)
{
   /*
     the selected employee id is stored in a variable.
   */
//alert(t.value);
    s=t.value;
}

function btncancel()
{

 self.close();
} 

function Minimize() 
{
window.resizeTo(0,0);
window.screenX = screen.width;
window.screenY = screen.height;
opener.window.focus();
}


function numbersonly(e)
    {
        var unicode=e.charCode? e.charCode : e.keyCode;
       
       if ( unicode!=8 && unicode !=9  )
        {
            if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
                return false 
        }
     }
