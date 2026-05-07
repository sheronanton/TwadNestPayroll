var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
var seq=0;
var desid;
var BranchId=new Array();
var BranchName=new Array();
var Addre=new Array();
var Addre2=new Array();
var Addre3=new Array();
var Dist=new Array();
var DistId=new Array();
var Pinco=new Array();
var Renm=new Array();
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


function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.frmCurrentPosting.txtSNo.focus();
      return true;
    
    }
    if (unicode!=8 && unicode !=9  )
    {
        if (unicode<48||unicode>57 ) 
            return false; 
    }
 }


function loadMonth()
{

	var sales_year=document.Emp_pay_slip.year.value;
	
	var length=sales_year.length;
	
	var sales_month=document.getElementById("eff_month");
	var child=sales_month.childNodes;
	   for(var c=child.length-1;c>1;c--)
	   {
	       sales_month.removeChild(child[c]);
	   }
	
	   
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;var Renm=new Array();
  
     
     
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
    if(sales_year>2011)
    {
       if(sales_year != 2012)
          {
	         for(i=month-1;i>=0;i--)
	           {
			        var opt =document.createElement("option"); 
			        var text=document.createTextNode(monthNames[i]);
			        
			        opt.setAttribute("value",i+1);
			        opt.appendChild(text);
			        sales_month.appendChild(opt);
	       
	            }
	 
           }
    else
       {
	     for(i=month-2;i>=0;i--)
	       {
			    if(month>8 && i>=8)
			     {
			         var opt =document.createElement("option"); 
			         var text=document.createTextNode(monthNames[i]);
			        
			         opt.setAttribute("value",i+1);
			         opt.appendChild(text);
			         sales_month.appendChild(opt);
		          }
	       
	         }
  
        }
    }
    document.getElementById("eff_month").value="";
}


function validation()
{
	if(document.getElementById("Branch_name").value=="")
	{
		alert("Enter Branch Name ");
		document.getElementById("Branch_name").focus();
		return false;
		
	}
	else if(document.getElementById("Add_1").value=="" && document.getElementById("Add_2").value=="" && document.getElementById("Add_3").value=="")
	{
		alert("Enter Address ");
		return false;
	}
	else if(document.getElementById("dist").selectedIndex == 0)
	{
		alert("Select dist");
		document.getElementById("dist").focus();
		return false;
	}
	if(document.getElementById("Pincode").value=="" || document.getElementById("Pincode").value.length!=6)
	{
		
		document.getElementById("Pincode").value=0;
		return true;
	}
	

	return true;
	

}
function checkcode(e)
{
if ((parseInt(e) > 600000) && (parseInt(e) < 700000))
{
return true;
}
else
{
alert("Enter TAMILNADU PinCode");
document.getElementById('Pincode').focus();
document.getElementById('Pincode').value="";
return false;
}
}

function Add()
{
	
	var val=validation();
	    if(val==true)
	         {	
	                var txtOffId=document.getElementById("txtOffId").value;				
					var branch_id=document.getElementById("branch_id").value;
					var Branch_name=document.getElementById("Branch_name").value;
					var Add_1=document.getElementById("Add_1").value;
					var Add_2=document.getElementById("Add_2").value;
					var Add_3=document.getElementById("Add_3").value;
					var dist=document.getElementById("dist").value;
					var Pincode=document.getElementById("Pincode").value;
					var Remarks=document.getElementById("Remarks").value;
					url="../../../../hrm_pay_lic_branch_master?command=Add&branch_id="+branch_id+"&Branch_name="+Branch_name+"&Add_1="+Add_1+"&Add_2="+Add_2+"&Add_3="+Add_3+"&dist="+dist+"&Pincode="+Pincode+"&txtOffId="+txtOffId+"&Remarks="+Remarks;
				//	alert(url);
					var req=getTransport();
				    req.open("POST",url,true);
				    req.onreadystatechange=function()
				        {
				  	  
				  	       newResponse(req);
				        };
				       req.send(null); 
	           }
}



function newResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
			//alert(req.responseText);
			var baseresponse=req.responseXML.getElementsByTagName("response")[0];
		      
              var tagCommand=baseresponse.getElementsByTagName("command")[0];
              var command=tagCommand.firstChild.nodeValue;
             
              var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
          
              	if(command=="Add")
              	{
              		if(flag=="SUCCESS")
              		{
              			
              			alert("Record Added Successfully");
              			getvalue();
              			clearAll();
              		}
              		else if(flag=="failure_1")
              		{
              			alert("Insertion Error");
              		}
              	}
              	else if(command=="Update")
              	{
              		if(flag=="SUCCESS")
          		    {
          		 	
              		alert("Record Updated Successfully");
          			  getvalue();
          			   clearAll();
          			   
          			   document.getElementById("add").disabled=false;
          			 document.getElementById("update").style.display="none";
          			document.getElementById("delete").style.display="none";
          		     }
              		else if(flag=="failure_1")
              		{
              			alert("Updation  Error");
              		}
              		
              	}
              	else if(command=="Delete")
              	{
              		if(flag=="SUCCESS")
          		    {
          		 	
              		alert("Record Deleted Successfully");
          			  getvalue();
          			   clearAll();
          			 document.getElementById("add").disabled=false;
          			 document.getElementById("update").style.display="none";
          			document.getElementById("delete").style.display="none";
          		     }
              	}

              	
		}
	}
}


function getvalue()
{
	url="../../../../hrm_pay_lic_branch_master?command=getvalue";
	//alert(url);
	var req=getTransport();
    req.open("POST",url,true);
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
		//alert(req.responseText);
		 baseresponse=req.responseXML.getElementsByTagName("response")[0];
		
          var command=baseresponse.getElementsByTagName("command")[0].firstChild.nodeValue;
          changepagesize();
          changepage();
	}
}
}
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	
	var len=baseresponse.getElementsByTagName("count").length;
	//alert("len-------->"+len);
	 var cmbpage = document.getElementById("cmbpage");
	//	alert("cmbpage-------->"+cmbpage);
	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}
	
	
	var i = 1;
	for (i = 1; i <= ((len / pagesize) + 1); i++) {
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
function changepage() {
	
	var tlist = document.getElementById("tb");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	
	
	if(baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue=="SUCCESS")
		{
	
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) {
	
	
		var LIC_BRANCH_ID=baseresponse.getElementsByTagName("LIC_BRANCH_ID")[i].firstChild.nodeValue;
		
		var	LIC_BRANCH_NAME=baseresponse.getElementsByTagName("LIC_BRANCH_NAME")[i].firstChild.nodeValue;
	  var LIC_BRANCH_ADDR1=baseresponse.getElementsByTagName("LIC_BRANCH_ADDR1")[i].firstChild.nodeValue;
	  var LIC_BRANCH_ADDR2=baseresponse.getElementsByTagName("LIC_BRANCH_ADDR2")[i].firstChild.nodeValue;
	  var LIC_BRANCH_ADDR3=baseresponse.getElementsByTagName("LIC_BRANCH_ADDR3")[i].firstChild.nodeValue;
	  var REMARKS=baseresponse.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
	  var LIC_BRANCH_PINCODE=baseresponse.getElementsByTagName("LIC_BRANCH_PINCODE")[i].firstChild.nodeValue;
	  var   DISTRICT_CODE=baseresponse.getElementsByTagName("DISTRICT_CODE")[i].firstChild.nodeValue;
	  var   DISTRICT_NAME=baseresponse.getElementsByTagName("DISTRICT_NAME")[i].firstChild.nodeValue;
	 
	 
	
	 
	 BranchName[i]=LIC_BRANCH_NAME;
	  
	 if(LIC_BRANCH_ADDR1=="null" || LIC_BRANCH_ADDR1==null)
		 LIC_BRANCH_ADDR1="";
	 if(LIC_BRANCH_ADDR2=="null" || LIC_BRANCH_ADDR2==null)
		 LIC_BRANCH_ADDR2="";
	 if(LIC_BRANCH_ADDR3=="null" || LIC_BRANCH_ADDR3==null)
		 LIC_BRANCH_ADDR3="";
	 if(REMARKS=="null" || REMARKS==null)
		 REMARKS="";
	 
	 Addre[i]=LIC_BRANCH_ADDR1;
	 Addre2[i]=LIC_BRANCH_ADDR2;
	 Addre3[i]=LIC_BRANCH_ADDR3;
	 BranchId[i]=LIC_BRANCH_ID;
	 Dist[i]=DISTRICT_NAME;
	 DistId[i]=DISTRICT_CODE;
	 Pinco[i]=LIC_BRANCH_PINCODE;
	 Renm[i]=REMARKS;
	 
	
	  
	 var tr=document.createElement("TR");
	 var td=document.createElement("TD");
	 tr.id=seq;
	 
	 var anc=document.createElement("A");
	 var url="javascript:loadvalue('"+ i + "')";
	 anc.href=url;
	 var edit=document.createTextNode("EDIT");
	 anc.appendChild(edit);
	 td.appendChild(anc);
	 tr.appendChild(td);
	
	 
	 var td=document.createElement("td");
     var LIC_BRANCH_ID=document.createTextNode(LIC_BRANCH_ID);
     td.appendChild(LIC_BRANCH_ID);
     td.setAttribute("align", "center");   
     td.setAttribute("style", "display:none"); 
     tr.appendChild(td);                                          

     var td=document.createElement("td");
     var LIC_BRANCH_NAME=document.createTextNode(LIC_BRANCH_NAME);
     td.appendChild(LIC_BRANCH_NAME);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          

     var td=document.createElement("td");
     var LIC_BRANCH_ADDR1=document.createTextNode(LIC_BRANCH_ADDR1);
     td.appendChild(LIC_BRANCH_ADDR1);
     td.setAttribute("align", "center");                
     tr.appendChild(td);                                          

     var td=document.createElement("td");
     var LIC_BRANCH_ADDR2=document.createTextNode(LIC_BRANCH_ADDR2);
     td.appendChild(LIC_BRANCH_ADDR2);
     td.setAttribute("align", "center");                
     tr.appendChild(td);
     
     var td=document.createElement("td");
     var LIC_BRANCH_ADDR3=document.createTextNode(LIC_BRANCH_ADDR3);
     td.appendChild(LIC_BRANCH_ADDR3);
     td.setAttribute("align", "center");                
     tr.appendChild(td);
     var td=document.createElement("td");
     var DISTRICT_NAME=document.createTextNode(DISTRICT_NAME);
     td.appendChild(DISTRICT_NAME);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 
                            

     var td=document.createElement("td");
     var LIC_BRANCH_PINCODE=document.createTextNode(LIC_BRANCH_PINCODE);
     td.appendChild(LIC_BRANCH_PINCODE);
     td.setAttribute("align", "center");                
     tr.appendChild(td); 

   
    
     var td=document.createElement("td");
     var REMARKS=document.createTextNode(REMARKS);
     td.appendChild(REMARKS);
     td.setAttribute("align", "center");                
     tr.appendChild(td);   

     tlist.appendChild(tr);


	 
	 
	 
  }
  }
	
}

function Update()
{
	var val=validation();
    if(val==true)
         {	
                var txtOffId=document.getElementById("txtOffId").value;				
				var branch_id=document.getElementById("branch_id").value;
				var Branch_name=document.getElementById("Branch_name").value;
				var Add_1=document.getElementById("Add_1").value;
				var Add_2=document.getElementById("Add_2").value;
				var Add_3=document.getElementById("Add_3").value;
				var dist=document.getElementById("dist").value;
				var Pincode=document.getElementById("Pincode").value;
				var Remarks=document.getElementById("Remarks").value;
				url="../../../../hrm_pay_lic_branch_master?command=Update&branch_id="+branch_id+"&Branch_name="+Branch_name+"&Add_1="+Add_1+"&Add_2="+Add_2+"&Add_3="+Add_3+"&dist="+dist+"&Pincode="+Pincode+"&txtOffId="+txtOffId+"&Remarks="+Remarks;
			//	alert(url);
				var req=getTransport();
			    req.open("POST",url,true);
			    req.onreadystatechange=function()
			        {
			  	  
			  	       newResponse(req);
			        };
			       req.send(null); 
           }

}
function Delete()
{
	var branch_id=document.getElementById("branch_id").value;
	url="../../../../hrm_pay_lic_branch_master?command=Delete&branch_id="+branch_id;
	var req=getTransport();
    req.open("POST",url,true);
    req.onreadystatechange=function()
        {
  	  
  	       newResponse(req);
        };
       req.send(null); 
}

function loadvalue(i)
{

	document.getElementById("Branch_name").value=BranchName[i];
	document.getElementById("Add_1").value=Addre[i];
	document.getElementById("Add_2").value=Addre2[i];
	document.getElementById("Add_3").value=Addre3[i];
	document.getElementById("branch_id").value=BranchId[i];
	document.getElementById("dist").value=DistId[i];
	document.getElementById("Pincode").value=Pinco[i];
	document.getElementById("Remarks").value=Renm[i];
	
	document.getElementById("add").disabled=true;
	document.getElementById("update").style.display="";
//	document.getElementById("delete").style.display="";
	
}

function clearAll()
{
	
	document.getElementById("branch_id").value="";
	document.getElementById("Branch_name").value="";
	document.getElementById("Add_1").value="";
	document.getElementById("Add_2").value="";
	document.getElementById("Add_3").value="";
	document.getElementById("dist").selectedIndex=0;
	document.getElementById("Pincode").value="";
	document.getElementById("Remarks").value="";
}