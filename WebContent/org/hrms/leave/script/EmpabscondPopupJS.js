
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
        var type=document.HRM_EmpSearch.cmbsgroup.options[document.HRM_EmpSearch.cmbsgroup.selectedIndex].value;
        if(type!=0)
        {
            var din=document.getElementById("divdes");
            din.style.visibility="visible";
            document.HRM_EmpSearch.cmbdes.style.visibility="visible";
            loadOfficesByType(type);
        }
        else
        {
             var din=document.getElementById("divdes");
            din.style.visibility="hidden";
            document.HRM_EmpSearch.cmbdes.style.visibility="hidden";
        }
    }
    
  function getEmployee()  
  
  {
       var url="../../../../Create_Leave_Abscond.av?command=loadpopup";
      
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
        	 
               var response=req.responseXML.getElementsByTagName("response")[0];
                
                var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
             //   alert(flag);
                if(flag=="failure")
                {
                    alert("No Employee exists under this level");
                    document.HRM_EmpSearch.txtEmpName.value="";
                    document.HRM_EmpSearch.txtgpf.value="";
                    s=0;
                    var tbody=document.getElementById("tb");
                  tbody.innerText="";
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
                
                     var service=response.getElementsByTagName("emp");
                  //  alert( service.length);
                    if(service.length>0)
                    {
                    ///////////////////////////////
                       var i=0;
                  var tbody=document.getElementById("tb");
                  tbody.innerText="";
                  s=0;
                for(i=0;i<service.length;i++)
                {
                   
                        var items=new Array();
                     
                        items[0]=service[i].getElementsByTagName("ABSCOND_REPORT_ID")[0].firstChild.nodeValue;
                        items[1]=service[i].getElementsByTagName("emp_id")[0].firstChild.nodeValue;
                        items[2]=service[i].getElementsByTagName("emp_name")[0].firstChild.nodeValue;
                        items[3]=service[i].getElementsByTagName("designation")[0].firstChild.nodeValue;
                        items[4]=service[i].getElementsByTagName("ABSCOND_FROM_DATE")[0].firstChild.nodeValue;
                        
                        
                        
                        
                        var tbody=document.getElementById("tb");
                        var mycurrent_row=document.createElement("TR");
                      
                        
                        
                         var descell=document.createElement("TD");
                      
                         if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                         {
                            var sc=document.createElement("<INPUT type='radio' name='sel' id='sel" +i+"' >");
                         }
                         else
                         {
                         var sc=document.createElement("input");
                         sc.type="radio";
                         sc.name="sel";
                         sc.id='sel' +i;
                         }
                         sc.setAttribute("onclick","pick(this)");
                         sc.value=items[0];
                         descell.appendChild(sc);
                         mycurrent_row.appendChild(descell);
                         
                         
                          
                        for(j=0;j<5;j++)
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
                        tbody.appendChild(mycurrent_row);
                       
                }
            
                    
                    
                    
                    ///////////////////////////////
                    
                    }
                
                }
            }
        }
       

}   

function btnsubmit()
{
//alert('test');
var v=document.getElementsByName("sel");
if(v)
{
    for(i=0;i<v.length;i++)
    {
        if(v[i].checked==true)
        {
            //alert(v[i].value);
            opener.document.leave_absconding.Rep_id.value = (v[i].value);
           
            try{opener.callServer('Get');}catch(e){}
            
            
                
            self.close();
            return true;
        }
       
    }
}
else
{
           alert('Select an ABSCOND_REPORT_ID ');
           return false; 

}
    

}
function pick(t)
{

//alert(t.value);
    s=t.value;
}

function btncancel()
{

 self.close();
}