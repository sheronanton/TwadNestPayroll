var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var httpp="";
var desc="";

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

function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode;
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {                
              return true;
          }
	else
	{
		alert("Enter Only Numbers");
          return false;
	}
}

function changepagesize() 
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
	 var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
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

function changepage() 
{

	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	try
	{
	var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
		{
		//alert("under loading");
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

try
{
	var PAY_ELEMENT_SHORT_NAME ="";
	var PAY_ELEMENT_OLD_CODE ="";
	var pay_element_type_id ="";
	var PAY_ELEMENT_TYPE_NAME ="";
	var PAY_ELEMENT_ID ="";
	var PAY_ELEMENT_NAME ="";
	var PAY_ELEMENT_SUBTYPE_ID ="";
	var PAY_ELEMENT_SUBTYPE_DESC ="";
	var Category_Type="";
	
	
	for ( var i = ll; i < ul; i++) 
	{
		
	
		//var PAY_ELE_ID = response.getElementsByTagName("PAY_ELE_ID")[i].firstChild.nodeValue;
		//var PAY_ELE_NAME = response.getElementsByTagName("PAY_ELE_NAME")[i].firstChild.nodeValue;
		 PAY_ELEMENT_SHORT_NAME = response.getElementsByTagName("PAY_ELEMENT_SHORT_NAME")[i].firstChild.nodeValue;
		
		 PAY_ELEMENT_OLD_CODE = response.getElementsByTagName("PAY_ELEMENT_OLD_CODE")[i].firstChild.nodeValue;
		
		 pay_element_type_id = response.getElementsByTagName("pay_element_type_id")[i].firstChild.nodeValue;
	
		 PAY_ELEMENT_TYPE_NAME=response.getElementsByTagName("PAY_ELEMENT_TYPE_NAME")[i].firstChild.nodeValue;
		
		 PAY_ELEMENT_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
		
		 PAY_ELEMENT_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;		
	
		 PAY_ELEMENT_SUBTYPE_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
		
		 PAY_ELEMENT_SUBTYPE_DESC = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
		 Category_Type=response.getElementsByTagName("Category_Type")[i].firstChild.nodeValue;
	      view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
            td.appendChild(vali);
            tr.appendChild(td);
		} else 
		{

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);			
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(PAY_ELEMENT_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(PAY_ELEMENT_NAME);
		td2.appendChild(tdesc);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var paysht = document.createTextNode(PAY_ELEMENT_SHORT_NAME);
		td3.appendChild(paysht);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var payold = document.createTextNode(PAY_ELEMENT_OLD_CODE);
		td4.appendChild(payold);
		tr.appendChild(td4);
		
		var td5=document.createElement("TD");
        var element_type_name=document.createTextNode(PAY_ELEMENT_TYPE_NAME);
        
        td5.appendChild(element_type_name);
        var idd=document.createElement("TEXT");
        idd.type="hidden";
        idd.name="pay_element_type_id"+seq;
        idd.id="pay_element_type_id"+seq;
        idd.value=pay_element_type_id;
        td5.appendChild(idd);
        tr.appendChild(td5); 
        
		var td6 = document.createElement("TD");
		var payeletype = document.createTextNode(PAY_ELEMENT_SUBTYPE_DESC);
		td6.appendChild(payeletype);
		tr.appendChild(td6);	
		var sch_id = document.createElement("TEXT");
		sch_id.type = "hidden";
		sch_id.name = "PAY_ELEMENT_SUBTYPE_ID"+seq;
		sch_id.id = "PAY_ELEMENT_SUBTYPE_ID"+seq;
		sch_id.value =PAY_ELEMENT_SUBTYPE_ID;		
		td6.appendChild(sch_id);
		tr.appendChild(td6);
		
		sch_id = document.createElement("TEXT");
		sch_id.type = "hidden";
		sch_id.name = "Category_Type"+seq;
		sch_id.id = "Category_Type"+seq;
		sch_id.value =Category_Type;		
		td6.appendChild(sch_id);
		tr.appendChild(td6);
		
		tlist.appendChild(tr);

		seq++;
	}
}
catch(Ex)
{
	//alert(Ex);
}
		
}
	

	
}
catch(e)
{
	//e
}
	   document.FrmPayElemaster.CmdAdd.disabled=false;
	   document.FrmPayElemaster.CmdUpdate.disabled=true;
	   document.FrmPayElemaster.CmdDelete.disabled=true;
	   document.FrmPayElemaster.CmdValidate.disabled=true;

}

 function clearAll()
 {
       document.FrmPayElemaster.txtPayeleid.value="";
       document.FrmPayElemaster.txtPayelename.value="";
       document.FrmPayElemaster.txtPayeleshortname.value="";
       document.FrmPayElemaster.txtPayeleoldcode.value="";
     //  document.FrmPayElemaster.payelement.selectedIndex=0;
       document.FrmPayElemaster.element_sub_type.selectedIndex=0;
     //  document.FrmPayElemaster.payelement.disabled=false;
       document.FrmPayElemaster.payelementtype.value="0";
       document.FrmPayElemaster.Category_Type.value="0";
       document.FrmPayElemaster.payelementtype.disabled=false;
       document.FrmPayElemaster.element_sub_type.disabled=false;
       
   document.FrmPayElemaster.CmdAdd.disabled=false;
   document.FrmPayElemaster.CmdUpdate.disabled=true;
   document.FrmPayElemaster.CmdDelete.disabled=true;
   document.FrmPayElemaster.CmdValidate.disabled=true;
 }
 
 function Exit()
 {
    self.close();
 }
 
 function nullCheck()
 {
	 
             if(document.FrmPayElemaster.txtPayeleid.value==null ||document.FrmPayElemaster.txtPayeleid.value=="")
             {
             alert("Must Type element Id Value ");
                       
             return 0;
             }
             else if(document.FrmPayElemaster.txtPayelename.value==null || document.FrmPayElemaster.txtPayelename.value=="" )
             {
             alert("Must Type element Name Value ");
                       
             return 0;
             }
             else if(document.FrmPayElemaster.txtPayeleshortname.value==null ||document.FrmPayElemaster.txtPayeleshortname.value=="" )
             {
             alert("Must Type element Shortname Value  ");
                       
             return 0;
             }
             else if(document.FrmPayElemaster.txtPayeleoldcode.value==null ||document.FrmPayElemaster.txtPayeleoldcode.value=="" )
             {
             alert("Must Choose element old code ");                       
             return 0;
             }
             else if((document.FrmPayElemaster.payelementtype.value==null||document.FrmPayElemaster.payelementtype.value=="" ))
             {
             alert("Must Choose element type ");                       
             return 0;
             }
             else if(document.FrmPayElemaster.element_sub_type.value==0 ||document.FrmPayElemaster.element_sub_type.value=="" )
             {
                 alert("Must Select element sub type");
                 return 0;
           }
             else if(document.FrmPayElemaster.Category_Type.value==0 ||document.FrmPayElemaster.Category_Type.value=="" )
             {
                 alert("Must Select Category Type");
                 return 0;
           }
     return 1;

 }
 
 function callServer(command)
 {
	 
       var txtPayeleid=document.FrmPayElemaster.txtPayeleid.value;
       var txtPayelename=document.FrmPayElemaster.txtPayelename.value;
       var txtPayeleshortname=document.FrmPayElemaster.txtPayeleshortname.value; 
       var txtPayeleoldcode=document.FrmPayElemaster.txtPayeleoldcode.value;
       var payelementtype=document.FrmPayElemaster.payelementtype.value;
       var element_sub_type=document.FrmPayElemaster.element_sub_type.value;
      // var payelement=document.FrmPayElemaster.payelement.value;
       var Category_Type=document.FrmPayElemaster.Category_Type.value;
      
       var url="";
       if(command=="Add")
    	  {
    	   var flag=nullCheck();
                    
    	   if(flag==true)
                    
    	   {
                    	
                    url="../../../../Hrm_Payelement_Master_serv?command=Add&txtPayeleid="+txtPayeleid+"&txtPayelename="+txtPayelename+"&txtPayeleshortname="+txtPayeleshortname+
                           "&txtPayeleoldcode="+txtPayeleoldcode+"&payelementtype="+payelementtype+"&element_sub_type="+element_sub_type+"&Category_Type="+Category_Type;
                  //  alert("add url"+url);
                    var req=getTransport();
                    req.open("GET",url,true);   
                    
                    req.onreadystatechange=function()
                    {
                    	
                       processResponse(req);
                    };  
                    req.send(null);
                    }
                   
                    
        }
      
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
             url="../../../../Hrm_Payelement_Master_serv?command=Update&txtPayeleid="+txtPayeleid+"&txtPayelename="+txtPayelename+"&txtPayeleshortname="+txtPayeleshortname+
                   "&txtPayeleoldcode="+txtPayeleoldcode+"&payelementtype="+payelementtype+"&element_sub_type="+element_sub_type+"&Category_Type="+Category_Type;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
        
        else if(command=="Delete")
        {  
        	       url="../../../../Hrm_Payelement_Master_serv?command=delete&txtPayeleid="+txtPayeleid;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                   url="../../../../Hrm_Payelement_Master_serv?command=validate&txtPayeleid="+txtPayeleid+"&txtPayelename="+txtPayelename+"&txtPayeleshortname="+txtPayeleshortname+
                         "&txtPayeleoldcode="+txtPayeleoldcode+"&payelementtype="+payelementtype+"&element_sub_type="+element_sub_type+"&Category_Type="+Category_Type;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
       
        else if(command=="Get")
        {            
            url="../../../../Hrm_Payelement_Master_serv?command=Get";
         
            var req=getTransport();
            req.open("GET",url,true); 
            seq = 0;
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
                    
        }
      
     else if (command == "loadtype") 
       {
    	   
    	     etype=document.FrmPayElemaster.payelementtype.value;
    	      httpp=getTransport();
    //  alert("elementtype is "+etype);
    	   url="";
    	   url="../../../../Hrm_Payelement_Master_serv?command=loadtype&etype="+etype;
    	        //alert("url is ::"+url11);
    	  // alert("url is"+url);
    	   httpp.open("GET", url, true);
    	   httpp.onreadystatechange =function()
            {
    		   stateChanged5();
            };   
    		   
    	   httpp.send(null);
    	       
       } 
       
     else if (command == "loadtype1") 
     {
  	   
  	     etype=document.FrmPayElemaster.element_sub_type.value;
  	      httpp=getTransport();
  //  alert("elementtype is "+etype);
  	   url="";
  	   url="../../../../Hrm_Payelement_Master_serv?command=loadtype1&etype="+etype;
  	        //alert("url is ::"+url11);
  	  // alert("url is"+url);
  	   httpp.open("GET", url, true);
  	 httpp.onreadystatechange =function()
     {
		   stateChanged6();
     }; 
  	   httpp.send(null);
  	       
     } 
     
}  
 
 function stateChanged5()
 {
	    //alert("stateChanged5");

	    if (httpp.readyState == 4) 
	    {
	        if (httpp.status == 200)
	        {
	           
	             //var i=0;
	           try
	           {
	            var payelename=document.getElementById("element_sub_type");
	            payelename.innerHTML='';
	            var responsee="";
	           // alert(httpp.responseText);
	           var  res = httpp.responseXML.getElementsByTagName("response")[0];
	           
	           //alert("response "+res);
	          
               var option="";
               option=document.createElement("OPTION");
               option.text="---Select Pay Element Sub type---";
               option.value="0";
               try
               {
            	   payelename.add(option);
               }
               catch(errorObject)
               {
            	   payelename.add(option,null);
               }
	            var fla1 = res.getElementsByTagName("status")[0].firstChild.nodeValue;
	            var bank_id = res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
	         if (fla1 == 'success') 
	                {	                	
	                  //  alert("success under");
	                    var value=res.getElementsByTagName("count").length;
	                      for(var i=0;i<value;i++)
	                       {
	                        //  alert("looping");
	                           var id=res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
	                           var name=res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
	                            option=document.createElement("OPTION");
	                             option.text=name;
	                             option.value=id;
	                          
	                             try
	                             {
	                            	 payelename.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 payelename.add(option,null);
	                             }
	                       }
	                //  alert("df"+cmb2);
	                      document.FrmPayElemaster.element_sub_type.value =cmb2;
	                      callServer('loadtype1');
	                     // cmb3=myCars[0];
	              		//document.FrmPayElemaster.element_sub_type.value = myCars[0];

	                } 
	                else
	                {
	                	alert("flag failure");
	                }

	        }catch(E)
	        {
	        	//alert(E);
	        }
	        }
	    }

	}
 
 function stateChanged6()
 {
	    if (httpp.readyState == 4) 
	    {
	        if (httpp.status == 200)
	        {
	           try
	           {
	            var payelename=document.getElementById("payelement");
	            payelename.innerHTML='';
	            var responsee="";
	           var  res = httpp.responseXML.getElementsByTagName("response")[0];
               var option="";
               option=document.createElement("OPTION");
               option.text="---Select Pay Element---";
               option.value="0";
               try
               {
            	   payelename.add(option);
               }
               catch(errorObject)
               {
            	   payelename.add(option,null);
               }
	            var fla1 = res.getElementsByTagName("status")[0].firstChild.nodeValue;
	            var bank_id = res.getElementsByTagName("PAY_ELEMENT_ID").length;
	         if (fla1 == 'success') 
	                {	                	
	                    var value=res.getElementsByTagName("count").length;
	                      for(var i=0;i<value;i++)
	                       {
	                           var id=res.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
	                           var name=res.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
	                            option=document.createElement("OPTION");
	                             option.text=name;
	                             option.value=id;
	                             try
	                             {
	                            	 payelename.add(option);
	                             }
	                             catch(errorObject)
	                             {
	                            	 payelename.add(option,null);
	                             }
	                       }
	                      document.FrmPayElemaster.payelement.value = cmb3;
	                } 
	                else
	                {
	                	alert("flag failure");
	                }

	        }catch(E)
	        {
	        	//alert(E);
	        }
	        }
	    }
	}

 function processResponse(req)
 {
	 if(req.readyState==4)
     { 
         if(req.status==200)
         {  
        	
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
        	
      	   updateResponse(baseResponse);
         }
     }
 }
var checkflag=false;
 function updateResponse(response)
 {
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			alert("Record Added Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="loaded")
 		{
 			var value=response.getElementsByTagName("desc")[0].firstChild.nodeValue;
 			document.getElementById("txtSaltypeDesc").value=value;
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notexisting")
 		{
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			alert("Pay Element Id  already Exist");
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Salary type code Pay element name Already Exist");
 			document.FrmPayElemaster.saltypecode.value=0;
 		    document.FrmPayElemaster.payelement.value=0;
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Record Deleted Successfully");
 		clearAll();
 		callServer('Get','null');
 		}
 	}
 	else
 	{
 		alert("Process failure");
 	}
 }
 function viewResponse(req)
 {
	 if(req.readyState==4)
     { 
         if(req.status==200)
         {   response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
         }
     }
 }
 var cmb2="";
 var cmb3="";
 function viewDetails(empid)
 {
	    common = empid;
		var emp_id = document.getElementById(empid);
		var nn="",etype="";
		var rcells = emp_id.cells;
		try
		{
  		document.FrmPayElemaster.txtPayeleid.value = rcells.item(1).firstChild.nodeValue;
  		document.FrmPayElemaster.txtPayelename.value = rcells.item(2).firstChild.nodeValue;
  		document.FrmPayElemaster.txtPayeleshortname.value = rcells.item(3).firstChild.nodeValue;
  		document.FrmPayElemaster.txtPayeleoldcode.value = rcells.item(4).firstChild.nodeValue;
  		nn="pay_element_type_id"+empid;
  		document.FrmPayElemaster.payelementtype.value = document.getElementById(nn).value;
  		 etype=document.FrmPayElemaster.payelementtype.value;
	      httpp=getTransport();
	   url="";
	   url="../../../../Hrm_Payelement_Master_serv?command=loadtype&etype="+etype;
	   httpp.open("GET", url, true);
	   httpp.onreadystatechange =function()
       {
		    if (httpp.readyState == 4) 
		    {
		        if (httpp.status == 200)
		        {
		           try
		           {
		            var payelename=document.getElementById("element_sub_type");
		            document.FrmPayElemaster.element_sub_type.length=1;
		            var responsee="";
		           var  res = httpp.responseXML.getElementsByTagName("response")[0];
	               var option="";
		            var fla1 = res.getElementsByTagName("status")[0].firstChild.nodeValue;
		            var bank_id = res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
		         if (fla1 == 'success') 
		                {	                	
		                    var value=res.getElementsByTagName("count").length;
		                      for(var i=0;i<value;i++)
		                       {
		                           var id=res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
		                           var name=res.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
		                            option=document.createElement("OPTION");
		                             option.text=name;
		                             option.value=id;
		                             try
		                             {
		                            	 payelename.add(option);
		                             }
		                             catch(errorObject)
		                             {
		                            	 payelename.add(option,null);
		                             }
		                       }
		                      nn="PAY_ELEMENT_SUBTYPE_ID"+empid;
		                      document.FrmPayElemaster.element_sub_type.value =document.getElementById(nn).value;
		                } 
		                else
		                {
		                	alert("flag failure");
		                }

		        }catch(E)
		        {
		        	//alert(E);
		        }
		        }
		    }
       };   
	   httpp.send(null);
	   nn="Category_Type"+empid;
	 var fd=document.getElementById(nn).value;
 		document.getElementById("Category_Type").value=fd;
  		document.FrmPayElemaster.CmdAdd.disabled = true;
		document.FrmPayElemaster.CmdUpdate.disabled = false;
		document.FrmPayElemaster.CmdDelete.disabled = false;
		document.FrmPayElemaster.CmdValidate.disabled = false;
		}
		catch(E)
		{
			alert(E);
		}
 }
 function calins(e,t)
 {
     var unicode=e.charCode? e.charCode : e.keyCode;
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
         {
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false;
         }
 }
