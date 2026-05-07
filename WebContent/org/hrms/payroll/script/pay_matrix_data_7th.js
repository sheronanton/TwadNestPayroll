 var seq=0;

 var pay_lvl_ids=new Array();
 var list_srl_nos=new Array();
 var pay_fix_amts=new Array();
 var old_grd_pays=new Array();
 var old_pay_bnd_ids=new Array();

 var PROCESS_FLOW_IDs=new Array(); 

 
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




function Insertion()
{

	var val=nullcheck();
	if(val==true)
	{


		
	var pay_lvl_id=document.getElementById("pay_lvl_id").value;
	var list_srl_no=document.getElementById("list_srl_no").value;
	var pay_fix_amt=document.getElementById("pay_fix_amt").value;
	var old_grd_pay=document.getElementById("old_grd_pay").value;
	var old_pay_bnd_id=document.getElementById("old_pay_bnd_id").value;



	var url="../../../../pay_matrix_data_7th?command=Add&pay_lvl_id="+pay_lvl_id+"&list_srl_no="+list_srl_no+"&pay_fix_amt="+pay_fix_amt+"&old_grd_pay="+old_grd_pay+"&old_pay_bnd_id="+old_pay_bnd_id;


	
	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
      handleResponse(req);
    };
    
    if(window.XMLHttpRequest)
      req.send(null);
    else req.send();
	}
}
function Updation()
{

//	debugger;
	var val=nullcheck();
	if(val==true)
	{
		var pay_lvl_id=document.getElementById("pay_lvl_id").value;
		var list_srl_no=document.getElementById("list_srl_no").value;
		var pay_fix_amt=document.getElementById("pay_fix_amt").value;
		var old_grd_pay=document.getElementById("old_grd_pay").value;
		var old_pay_bnd_id=document.getElementById("old_pay_bnd_id").value;
		
	var url="../../../../pay_matrix_data_7th?command=Updation&pay_lvl_id="+pay_lvl_id+"&list_srl_no="+list_srl_no+"&pay_fix_amt="+pay_fix_amt+"&old_grd_pay="+old_grd_pay+"&old_pay_bnd_id="+old_pay_bnd_id;

	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
      handleResponse(req);
    };
    
    if(window.XMLHttpRequest)
      req.send(null);
    else req.send();
	}
}

function Validation()
{
	var val=nullcheck();
	if(val==true)
	{
		var pay_lvl_id=document.getElementById("pay_lvl_id").value;
		var list_srl_no=document.getElementById("list_srl_no").value;
		var pay_fix_amt=document.getElementById("pay_fix_amt").value;
		var old_grd_pay=document.getElementById("old_grd_pay").value;
		var old_pay_bnd_id=document.getElementById("old_pay_bnd_id").value;
		
	var url="../../../../pay_matrix_data_7th?command=Validation&pay_lvl_id="+pay_lvl_id+"&list_srl_no="+list_srl_no+"&pay_fix_amt="+pay_fix_amt+"&old_grd_pay="+old_grd_pay+"&old_pay_bnd_id="+old_pay_bnd_id;

	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
      handleResponse(req);
    };
    
    if(window.XMLHttpRequest)
      req.send(null);
    else req.send();
	}
}


function Deletion()
{
	
	var pay_lvl_id=document.getElementById("pay_lvl_id").value;
	var list_srl_no=document.getElementById("list_srl_no").value;
	var pay_fix_amt=document.getElementById("pay_fix_amt").value;
	var old_grd_pay=document.getElementById("old_grd_pay").value;
	var old_pay_bnd_id=document.getElementById("old_pay_bnd_id").value;
	
	var url="../../../../pay_matrix_data_7th?command=Deletion&pay_lvl_id="+pay_lvl_id+"&list_srl_no="+list_srl_no+"&pay_fix_amt="+pay_fix_amt+"&old_grd_pay="+old_grd_pay+"&old_pay_bnd_id="+old_pay_bnd_id;

	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
      handleResponse(req);
    };
    
    if(window.XMLHttpRequest)
      req.send(null);
    else req.send();
	
}

function handleResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		

			  var baseresp=req.responseXML.getElementsByTagName("response")[0];
              var tagCommand=baseresp.getElementsByTagName("command")[0];
              var command=tagCommand.firstChild.nodeValue;     
              var flag=baseresp.getElementsByTagName("flag")[0].firstChild.nodeValue;
          
              
               if(command=="Add")
              	{
              		if(flag=="Success")
          		    {
              		      alert("Record Inserted Successfully");
              		    getvalue()
              		    clearAll();
          		     }
              		else if(flag=="lengthcheck")
              		{
              			alert("Please Check Record Length");
              			clearAll();
              		}
              		else if(flag=="failure")
              		{
              			alert("Record not Updated");
              		}
              		
              	}
              	else if(command=="Updation")
              	{
              		if(flag=="Success")
          		    {
              		      alert("Record Updated Successfully");
              	
						  document.getElementById("Addbtn").disabled=false;
						  document.getElementById("Upbtn").style.display="none";
						  document.getElementById("valbtn").style.display="none";
						 document.getElementById("delbtn").style.display="none";

						    getvalue();
          			 clearAll();
          		     }
              		else if(flag=="lengthcheck")
              		{
              			alert("Please Check Record Length");
              			clearAll();
              		}
              		else if(flag=="failure")
              		{
              			alert("Record not Updated");
              		}
              		
              	}
              	else if(command=="Validation")
              	{
              		if(flag=="Success")
          		    {
          		 	
              		   alert("Record Validated Successfully");
          			
          			 document.getElementById("Addbtn").disabled=false;
         			  document.getElementById("Upbtn").style.display="none";
         			  document.getElementById("valbtn").style.display="none";
         			 document.getElementById("delbtn").style.display="none";

         			getvalue();
         			 clearAll();

         			   
          		     }
              	}
              	else if(command=="Deletion")
              	{
              		if(flag=="Success")
          		    {
          		 	
              		   alert("Record Deleted Successfully");
          			   getvalue();
          			   
          			  document.getElementById("Addbtn").disabled=false;
          			  document.getElementById("Upbtn").style.display="none";
          			  document.getElementById("valbtn").style.display="none";
          			 document.getElementById("delbtn").style.display="none";
          			 clearAll();
          		     }
              		else if(flag=="lengthcheck")
              		{
              			alert("Please Check Record Length");
              			clearAll();
              		}
              	}
              	else if(command=="getAvailable")
              	{
              		if(flag=="Already")
          		    {
              	
              			
     var process_flow_id=baseresp.getElementsByTagName("process_flow_id")[0].firstChild.nodeValue;
      if(process_flow_id!='FR')
	    {

    	  
    	  
//  		    			document.getElementById("pay_lvl_id").value=baseresp.getElementsByTagName("pay_range_start")[0].firstChild.nodeValue;
//  		    			document.getElementById("list_srl_no").value=baseresp.getElementsByTagName("pay_range_end")[0].firstChild.nodeValue;
             			document.getElementById("pay_fix_amt").value=baseresp.getElementsByTagName("pay_fixation_amt")[0].firstChild.nodeValue;
             			document.getElementById("old_grd_pay").value=baseresp.getElementsByTagName("old_grade_pay")[0].firstChild.nodeValue;
             			document.getElementById("old_pay_bnd_id").value=baseresp.getElementsByTagName("old_pay_band_id")[0].firstChild.nodeValue;
             			
            		
            			  
                         document.getElementById("Addbtn").disabled=true;
                     	document.getElementById("Upbtn").style.display='';
                    	document.getElementById("delbtn").style.display='';
                    	document.getElementById("valbtn").style.display='';

                        document.getElementById("pay_lvl_id").readOnly =true;
                        document.getElementById("list_srl_no").readOnly =true;
          		    }
              		else
              			{
              			alert("record already entered and validated");
              			clearAll();
              			}
              
          		    }
              		
              	}
              	
		}
	}
}
function getAvailable()
{
	var pay_lvl_id=document.getElementById("pay_lvl_id").value;
	var list_srl_no=document.getElementById("list_srl_no").value;
	var pay_fix_amt=document.getElementById("pay_fix_amt").value;
	var old_grd_pay=document.getElementById("old_grd_pay").value;
	var old_pay_bnd_id=document.getElementById("old_pay_bnd_id").value;
	
	var url="../../../../pay_matrix_data_7th?command=getAvailable&pay_lvl_id="+pay_lvl_id+"&list_srl_no="+list_srl_no+"&pay_fix_amt="+pay_fix_amt+"&old_grd_pay="+old_grd_pay+"&old_pay_bnd_id="+old_pay_bnd_id;

	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
    {
      handleResponse(req);
    };
    
    if(window.XMLHttpRequest)
      req.send(null);
    else req.send();
	
}
function getvalue()
{

//	var url="../../../GPF_cps_Master_updation?command=getvalue";
	var url="../../../../pay_matrix_data_7th?command=getvalue";

	var req=getTransport();
    req.open("GET",url,true);
    req.onreadystatechange=function()
        {
  	       viewResponse(req);
        };
    req.send(null); 
}
function viewResponse(req)
{
	
	if(req.readyState==4)
    {
	  if(req.status==200)
	   {
		  baseresponse=req.responseXML.getElementsByTagName("response")[0];
          var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
          changepagesize();
	   }
    }
}
function changepagesize() 
{

	pagesize = document.getElementById("cmbpagination").value;
	var len=baseresponse.getElementsByTagName("count").length;
	var cmbpage = document.getElementById("cmbpage");
	try 
	{
		cmbpage.innerHTML = "";
	} 
	catch (e) 
	{
		cmbpage.innerText = "";
	}
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) 
	{
		var option = document.createElement("OPTION");
		option.text = i;
		option.value = i;
		try 
		{
			cmbpage.add(option);
		} catch (errorObject) 
		{
			cmbpage.add(option, null);
		}
	}
	changepage();

}
function changepage()
{

	
	var tlist = document.getElementById("grid");
	try 
	{
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}

	if(baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue=="success")
	{

	  var pageno = document.getElementById("cmbpage").value;
	  var ul = 0, ll = 0;

	  ul = pageno * pagesize;
	  ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{
		
  	  

		
		
     var pay_lvl_id=baseresponse.getElementsByTagName("pay_level_id")[i].firstChild.nodeValue;
     var list_srl_no=baseresponse.getElementsByTagName("list_slno")[i].firstChild.nodeValue;
	 var pay_fix_amt=baseresponse.getElementsByTagName("pay_fixation_amt")[i].firstChild.nodeValue;	
     var old_grd_pay=baseresponse.getElementsByTagName("old_grade_pay")[i].firstChild.nodeValue;	
	 var old_pay_bnd_id=baseresponse.getElementsByTagName("old_pay_band_id")[i].firstChild.nodeValue;
    
     var PROCESS_FLOW_ID=baseresponse.getElementsByTagName("process_flow_id")[i].firstChild.nodeValue;


     
     pay_lvl_ids[i]=pay_lvl_id;  
     list_srl_nos[i]=list_srl_no;
     pay_fix_amts[i]=pay_fix_amt;
     old_grd_pays[i]=old_grd_pay;
     old_pay_bnd_ids[i]=old_pay_bnd_id;
 
	 PROCESS_FLOW_IDs[i]=PROCESS_FLOW_ID;
	 

	  
	 var tr=document.createElement("TR");
	 var td=document.createElement("td");
	 tr.id=seq;

	 if(PROCESS_FLOW_ID!='FR')
	 {

	 var anc=document.createElement("A");
	 var url="javascript:loadvalue('"+ i + "')";
	 anc.href=url;
	 var edit=document.createTextNode("EDIT");
	 anc.appendChild(edit);
	 td.appendChild(anc);
	 tr.appendChild(td);
	 }
	 else
	 {
	 var currentText=document.createTextNode("Validated");
	 td.appendChild(currentText);
     tr.appendChild(td);
	 }
	 

	 var td=document.createElement("td");
     var pay_lvl_id=document.createTextNode(pay_lvl_id);
     td.appendChild(pay_lvl_id);
     td.setAttribute("align", "center");   
     tr.appendChild(td);    
     

	 var td=document.createElement("td");
     var list_srl_no=document.createTextNode(list_srl_no);
     td.appendChild(list_srl_no);
     td.setAttribute("align", "center");   
     tr.appendChild(td);                                          


     var td=document.createElement("td");
     var pay_fix_amt=document.createTextNode(pay_fix_amt);
     td.appendChild(pay_fix_amt);
     td.setAttribute("align", "center");                
     tr.appendChild(td);       
     
     var td=document.createElement("td");
     var old_grd_pay=document.createTextNode(old_grd_pay);
     td.appendChild(old_grd_pay);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 
     
     var td=document.createElement("td");
     var old_pay_bnd_id=document.createTextNode(old_pay_bnd_id);
     td.appendChild(old_pay_bnd_id);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 


     
     tlist.appendChild(tr);

  }
  }
	else if(flag=="failure")
	{
		alert("error");
	}
	
}



function nullcheck()
{


	
	if(document.getElementById("pay_lvl_id").value=="")
	{
		alert("Please Enter pay range code");
		document.getElementById("pay_lvl_id").focus();
		return false;
	}
	else if(document.getElementById("list_srl_no").value=="")
	{
		alert("Please Enter pay range start value");
		document.getElementById("list_srl_no").focus();
		return false;
	}
	else if(document.getElementById("pay_fix_amt").value=="")
	{
		alert("Please Enter pay range end value");
		document.getElementById("pay_fix_amt").focus();
		return false;
	}
	else if(document.getElementById("old_grd_pay").value=="")
	{
		alert("Please Enter order sequence number");
		document.getElementById("old_grd_pay").focus();
		return false;
	}
	else if(document.getElementById("old_pay_bnd_id").value=="")
	{
		alert("Please Enter application element id value");
		document.getElementById("old_pay_bnd_id").focus();
		return false;
	}


	return true;
}

function loadvalue(i)
{	

	
	document.getElementById("pay_lvl_id").value=pay_lvl_ids[i];
	document.getElementById("list_srl_no").value=list_srl_nos[i];
	document.getElementById("pay_fix_amt").value=pay_fix_amts[i];
	document.getElementById("old_grd_pay").value=old_grd_pays[i];
	document.getElementById("old_pay_bnd_id").value=old_pay_bnd_ids[i];


	document.getElementById("Addbtn").disabled=true;
	
	document.getElementById("Upbtn").style.display='';
	document.getElementById("delbtn").style.display='';
	document.getElementById("valbtn").style.display='';
	document.getElementById("pay_lvl_id").readOnly =true;
	document.getElementById("list_srl_no").readOnly =true;

}
function clearAll()
{


	
	document.getElementById("pay_lvl_id").value="";
	document.getElementById("list_srl_no").value="";
    document.getElementById("pay_fix_amt").value="";
    document.getElementById("old_grd_pay").value="";
    document.getElementById("old_pay_bnd_id").value="";

    
	document.getElementById("Addbtn").disabled=false;
	document.getElementById("Upbtn").style.display="none";
	document.getElementById("delbtn").style.display="none";
	document.getElementById("valbtn").style.display="none";
	document.getElementById("pay_lvl_id").readOnly =false;
	document.getElementById("list_srl_no").readOnly =false;
   
}