var pagesize = 10;
var seq1 = 0;
var xmlhttp,response=""; 
function nullCheck()
 {
	 
             if(document.Hrm_Pay_elemnts.element_id.value==null ||document.Hrm_Pay_elemnts.element_id.value=="")
             {
             alert("Must Type element Id Value ");
                       
             return 0;
             }
             else if(document.Hrm_Pay_elemnts.element_name.value==null || document.Hrm_Pay_elemnts.element_name.value=="" )
             {
             alert("Must Type element Name Value ");
                       
             return 0;
             }
             else if(document.Hrm_Pay_elemnts.element_short_name.value==null ||document.Hrm_Pay_elemnts.element_short_name.value=="" )
             {
             alert("Must Type element Shortname Value  ");
                       
             return 0;
             }
            
             else if((document.Hrm_Pay_elemnts.element_type.value==null||document.Hrm_Pay_elemnts.element_type.value=="" ))
             {
             alert("Must Choose element type ");                       
             return 0;
             }
             else if(document.Hrm_Pay_elemnts.element_sub_type.value==0 ||document.Hrm_Pay_elemnts.element_sub_type.value=="" )
             {
                 alert("Must Select element sub type");
                 return 0;
           }
     return 1;

 }

function getxmlhttpObject()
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

function clearAll(){
	 document.getElementById("element_id").value="";
	 document.getElementById("element_id").disabled=false;
	 document.getElementById("element_name").value="";
	 document.getElementById("element_short_name").value="";
	 document.getElementById("element_old_code").value="";
	 //document.getElementById("element_type").value=0;
	 document.getElementById("printOrder").value="";
	 document.Hrm_Pay_elemnts.element_status[0].checked=true;
	 document.Hrm_Pay_elemnts.applicability[0].checked=true;
	 document.Hrm_Pay_elemnts.payapplicability[0].checked=true;
	 //document.getElementById("element_sub_type").value=0;
	 try{
			document.getElementById("tlist").innerHTML="";
		}catch(e){
			document.getElementById("tlist").innerText="";
		}
	 
}
function clearlist(){
	document.getElementById('element_type').selectedIndex=0;
	document.getElementById("element_sub_type").selectedIndex=0;
	document.getElementById("element_sub_type").length=1;
	clearAll();
}
var printorderseq=0;
var status="";
var applicable="";
var pay="";
function call(command){
//	alert("command"+command);
	xmlhttp=getxmlhttpObject();
	if(xmlhttp==null){
	    alert("Your browser doesnot support AJAX");
	    return;
	}
	var status="";
	for (var i=0; i < document.Hrm_Pay_elemnts.element_status.length; i++){
		   if (document.Hrm_Pay_elemnts.element_status[i].checked){
			  status = document.Hrm_Pay_elemnts.element_status[i].value;
		      }
		   }
	var applicable="";
	for (var i=0; i < document.Hrm_Pay_elemnts.applicability.length; i++){
		   if (document.Hrm_Pay_elemnts.applicability[i].checked){
			   applicable=document.Hrm_Pay_elemnts.applicability[i].value;
		      }
		   }
	var payapplicability="";
	for (var i=0; i < document.Hrm_Pay_elemnts.payapplicability.length; i++){
		   if (document.Hrm_Pay_elemnts.payapplicability[i].checked){
			   payapplicability=document.Hrm_Pay_elemnts.payapplicability[i].value;
		      }
		   }
    if(command=="Add"){ 
    	if(nullCheck()){
    	var element_id=document.getElementById("element_id").value;
    	var element_name=document.getElementById("element_name").value;
    	var element_short_name=document.getElementById("element_short_name").value;
    	var element_old_code=document.getElementById("element_old_code").value;
    	var element_type=document.getElementById("element_type").value;
    	var element_sub_type=document.getElementById("element_sub_type").value;
    	var printOrder=document.getElementById("printOrder").value;    	

    	if(printOrder=="")
    		printOrder=0;

        url="../../../../Hrm_Pay_Elements_MST?command=Add&element_id="+element_id+"&element_name="+element_name;
        url=url+"&element_short_name="+element_short_name+"&element_old_code="+element_old_code;
        url=url+"&element_type="+element_type+"&element_sub_type="+element_sub_type+"&printOrder="+printOrder;
        url=url+"&status="+status+"&applicable="+applicable+"&payapplicability="+payapplicability;
        
        url=url+"&sid="+Math.random();
    	xmlhttp.open("POST",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	};
    	xmlhttp.send(null); 
    	}
    }
    if(command=="get")
    { 
    	var element_type=document.getElementById("element_type").value;
    	var element_sub_type=document.getElementById("element_sub_type").value;
    	document.getElementById("add").disabled=false;
    	document.getElementById("update").disabled=true;
    	clearAll();    	
    	url="../../../../Hrm_Pay_Elements_MST?command=get&elementType="+element_type+"&elementSubType="+element_sub_type;
        url=url+"&sid="+Math.random();
    	xmlhttp.open("POST",url,true);
    	//alert("url");
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	};
    	xmlhttp.send(null);  
    }
    if(command=="getpay"){
    	var elementType=document.getElementById('element_type').value;
    	var elementSubType=document.getElementById('element_sub_type').value; 
    	//alert("Element type "+document.getElementById('element_type').value);
    	//alert("Element sub type "+document.getElementById('element_sub_type').value);
    	document.getElementById("add").disabled=false;
    	document.getElementById("update").disabled=true;
    	clearAll();    	
    	url="../../../../Hrm_Pay_Elements_MST?command=get&elementType="+elementType+"&elementSubType="+elementSubType;
        url=url+"&sid="+Math.random();
    	xmlhttp.open("POST",url,true);
    	//alert("url");
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	};
    	xmlhttp.send(null);
    }

    if(command=="Update")
    {      
    	if(nullCheck()){
    	var old_element_id=document.getElementById("old_element_id").value;
    	var element_id=document.getElementById("element_id").value;
    	var element_name=document.getElementById("element_name").value;
    	var element_short_name=document.getElementById("element_short_name").value;
    	var element_old_code=document.getElementById("element_old_code").value;
    	var element_type=document.getElementById("element_type").value;
    	var element_sub_type=document.getElementById("element_sub_type").value;
    	var printOrder=document.getElementById("printOrder").value;

    	if(printOrder=="")
    		printOrder=0;

    	  url="../../../../Hrm_Pay_Elements_MST?command=Update&element_id="+element_id+"&element_name="+element_name;
          url=url+"&element_short_name="+element_short_name+"&element_old_code="+element_old_code+"&printOrder="+printOrder;
          url=url+"&element_type="+element_type+"&element_sub_type="+element_sub_type+"&old_element_id="+old_element_id;
          url=url+"&status="+status+"&applicable="+applicable+"&payapplicability="+payapplicability;
        
        url=url+"&sid="+Math.random();
    	xmlhttp.open("POST",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	};
    	xmlhttp.send(null);
    	}
    }
    
    if(command=="Validate")
    {      
    	var old_element_id=document.getElementById("old_element_id").value;
    	var element_id=document.getElementById("element_id").value;
    	var element_name=document.getElementById("element_name").value;
    	var element_short_name=document.getElementById("element_short_name").value;
    	var element_old_code=document.getElementById("element_old_code").value;
    	var element_type=document.getElementById("element_type").value;
    	var element_sub_type=document.getElementById("element_sub_type").value;
    	var printOrder=document.getElementById("printOrder").value;

       	if(printOrder="")
    		printOrder==0;

    	  url="../../../../Hrm_Pay_Elements_MST?command=Validate&element_id="+element_id+"&element_name="+element_name;
          url=url+"&element_short_name="+element_short_name+"&element_old_code="+element_old_code+"&printOrder="+printOrder;
          url=url+"&element_type="+element_type+"&element_sub_type="+element_sub_type+"&old_element_id="+old_element_id;
          url=url+"&status="+status+"&applicable="+applicable+"&payapplicability="+payapplicability;
        
        url=url+"&sid="+Math.random();
    	xmlhttp.open("POST",url,true);
    	xmlhttp.onreadystatechange=function()
    	{
    		stateChanged(xmlhttp);
    	};
    	xmlhttp.send(null);  
    }
    
    if(command=="Delete")
    { 
    	var element_id=document.getElementById("element_id").value;
    	url="../../../../Hrm_Pay_Elements_MST?command=Delete&element_id="+element_id;
    	url=url+"&sid="+Math.random();
     	xmlhttp.open("POST",url,true);
     	xmlhttp.onreadystatechange=function()
     	{
     		stateChanged(xmlhttp);
     	};
     	xmlhttp.send(null);  
    }
    if (command == "print") {

        var cmbReportType = document.getElementById("cmbReportType").value;
        var payType = document.getElementById("element_type").value;
        var paySubType= document.getElementById("element_sub_type").value;
        if(payType=='0'||paySubType=='0'){
        	alert("select pay element type and pay element sub type");
        }else{
        	document.Hrm_Pay_elemnts.action = "../../../../HRM_Element_Report?output="+ cmbReportType+"&payType="+payType+"&paySubType="+paySubType;
            document.Hrm_Pay_elemnts.method = "POST";
            document.Hrm_Pay_elemnts.submit();
        }        
        return true;

    }
}


function stateChanged(xmlhttp)
{
    var flag,command;
  
   
    if(xmlhttp.readyState==4)
    {
       if(xmlhttp.status==200)
       {
    	    response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
           
            if(command=="Add")
            {
                if(flag=='success')
                {
                	//call('get');
                	clearAll();
                	document.getElementById('element_type').selectedIndex=0;
                	document.getElementById("element_sub_type").selectedIndex=0;
         		   	document.getElementById("element_sub_type").length=1;
                    alert("Added Successfully");                   
                }
            }
            else if(command=="get"){
            	if(flag=='success')
                {            		
            		changepagesize();	
                }else{
           		 var iframe=document.getElementById("tlist");
                 iframe.focus();
        		 if(navigator.appName.indexOf('Microsoft')!=-1)
                     iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
                 else
                     iframe.innerText="There is No Data to Display";
                 iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
        	}
         }
    

       else if(command=="update"){           
    	   if(flag=='success')
           {
    		   alert("Update Successfully");
    		   //call('get');
    		   document.getElementById('element_type').selectedIndex=0;
    		   document.getElementById("element_sub_type").selectedIndex=0;
    		   document.getElementById("element_sub_type").length=1;
    		   clearAll();
           }
       }
       else if(command=="validate"){           
    	   if(flag=='success')
           {
    		   alert("Successfully Validate");
    		   //call('get');
    		   document.getElementById('element_type').selectedIndex=0;
    		   document.getElementById("element_sub_type").selectedIndex=0;
    		   document.getElementById("element_sub_type").length=1;
    		   clearAll();
           }
       }
       else if(command=="delete"){
    	   if(flag=='success')
           {
    		   alert("Deleted Successfully");
    		   //call('get');
    		   document.getElementById('element_type').selectedIndex=0;
    		   document.getElementById("element_sub_type").selectedIndex=0;
    		   document.getElementById("element_sub_type").length=1;
    		   clearAll();
           }
       }
    }
  } 
}
function pick(i,printorderseq,st,app,pa){
	//alert(st);
	  	var element_id=document.getElementById(i); 
	  	var rcells=element_id.cells;
   		var element_id=rcells.item(1).firstChild.nodeValue;
   		var element_name=rcells.item(2).firstChild.nodeValue;
   		var element_short_name=rcells.item(3).firstChild.nodeValue;
   		var element_old_code=rcells.item(4).firstChild.nodeValue;
  		var element_type_id=rcells.item(5).lastChild.value;
  		var element_sub_typee=rcells.item(6).lastChild.value;
  		if(printorderseq=="null")
  			printorderseq="";
  		if(element_old_code=="null")
  			element_old_code="";
   		document.getElementById("element_id").disabled=true;
   		document.getElementById("element_id").value=element_id;
	    document.getElementById("element_name").value=element_name;
	    document.getElementById("element_short_name").value=element_short_name;
	    document.getElementById("element_old_code").value=element_old_code;
	    document.getElementById("element_type").value=element_type_id;
	    document.getElementById("printOrder").value=printorderseq;
	    if(st=="Y"){
				document.Hrm_Pay_elemnts.element_status[0].checked=true;
			}else{
				document.Hrm_Pay_elemnts.element_status[1].checked=true;
			}
	    if(app=="a"){
				document.Hrm_Pay_elemnts.applicability[0].checked=true;
			}else{
				document.Hrm_Pay_elemnts.applicability[1].checked=true;
			}
	    if(pa=="6pay"){
				document.Hrm_Pay_elemnts.payapplicability[0].checked=true;
			}else if(pa=="5pay"){
				document.Hrm_Pay_elemnts.payapplicability[1].checked=true;
			}else{
				document.Hrm_Pay_elemnts.payapplicability[2].checked=true;
			}
	    if(element_type_id!=null){
	    url="../../../../Hrm_Pay_Elements_Get_Details?command=getSubType&element_type_id="+element_type_id;
		url=url+"&sid="+Math.random();
	 	xmlhttp.open("POST",url,true);
	 	xmlhttp.onreadystatechange=function()
	 	{
	 		 if(xmlhttp.readyState==4)
		     { 
		         if(xmlhttp.status==200)
		         {
				     response=xmlhttp.responseXML.getElementsByTagName("response")[0];
				     res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
				  	if(res=="success")
				  	{
				  		    var len = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
				  			document.getElementById("element_sub_type").length = 1;
				  			for ( var i =0; i <len; i++) {
				  				var INSTN_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
				  				var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_NAME")[i].firstChild.nodeValue;
					    		 var opt = document.createElement("option");
				    			 opt.setAttribute('value',INSTN_ID);
				    			 opt.innerHTML =INSTN_NAME;
				    			 document.forms["Hrm_Pay_elemnts"].elements["element_sub_type"].appendChild(opt);
					    	  }
				  		  document.getElementById("element_sub_type").value=element_sub_typee;
					 }
		         }
		     }
	 	};
	 	xmlhttp.send(null);
	    }
	    document.getElementById("old_element_id").value=element_id;	    
	    document.getElementById("add").disabled=true;
	    document.getElementById("update").disabled=false;
	    document.getElementById("delete").disabled=false;
	    document.getElementById("validate").disabled=false;
}
var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";}
function changepagesize() {	
	pagesize = document.getElementById("cmbpagination").value;		
	if(document.getElementById("element_type").value=="0"){
		alert("Existing Details doesn't exist");
	}else{
		var len = response.getElementsByTagName("element_id").length;	
		var cmbpage = document.getElementById("cmbpage");		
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

}
function changepage() {
	var tlist = document.getElementById("tlist");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len=response.getElementsByTagName("element_id").length;
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;	
	try{
		for ( var i = ll; i < ul; i++) {
			var element_id=response.getElementsByTagName("element_id")[i].firstChild.nodeValue;
            var element_name=response.getElementsByTagName("element_name")[i].firstChild.nodeValue;
            var element_short_name=response.getElementsByTagName("element_short_name")[i].firstChild.nodeValue;
            var element_old_code=response.getElementsByTagName("element_old_code")[i].firstChild.nodeValue;
 			var element_type_id=response.getElementsByTagName("element_type_id")[i].firstChild.nodeValue;
 			var element_type_name=response.getElementsByTagName("element_type_name")[i].firstChild.nodeValue;
 			var element_sub_type=response.getElementsByTagName("element_sub_type")[i].firstChild.nodeValue;
 			var element_sub_type_desc=response.getElementsByTagName("element_sub_type_desc")[i].firstChild.nodeValue;
 			printorderseq=response.getElementsByTagName("PRINT_ORDER_SEQ")[i].firstChild.nodeValue;
 			status=response.getElementsByTagName("ACTIVE_STATUS")[i].firstChild.nodeValue;
 			applicable=response.getElementsByTagName("APPLICABLE_ONLY_TO_DEPTN")[i].firstChild.nodeValue;
 			pay=response.getElementsByTagName("PAY_COM_APPLICABILITY")[i].firstChild.nodeValue;
 			var process_flow_id=response.getElementsByTagName("process_flow_id")[i].firstChild.nodeValue;
 			var tr=document.createElement("TR");
 			tr.id=seq1;

        var td=document.createElement("TD");
        var anc=document.createElement("A");
        var url="javascript:pick('"+seq1+"','"+printorderseq+"','"+status+"','"+applicable+"','"+pay+"')";
        anc.href=url;
        if(process_flow_id=='FR'){
        	var edit=document.createTextNode("Validated");
        	td.style.color ='green';
			td.align='center';
           	td.appendChild(edit);
        }
        else{
        	var edit=document.createTextNode("Edit");
           	anc.appendChild(edit);
           	td.appendChild(anc);
        }
        
        tr.appendChild(td);
   
        var td1=document.createElement("TD");
        var element_id=document.createTextNode(element_id);
        td1.appendChild(element_id);
        tr.appendChild(td1); 

        var hab=document.createElement("TEXT");
        hab.type="hidden";
        hab.name="old_element_id";
        hab.value=element_id;
        td1.appendChild(hab);
                         
        tr.appendChild(td1); 
        
        var td2=document.createElement("TD");
        var element_name=document.createTextNode(element_name);
        td2.appendChild(element_name);
        tr.appendChild(td2); 
        
        var td3=document.createElement("TD");
        var element_short_name=document.createTextNode(element_short_name);
        td3.appendChild(element_short_name);
        tr.appendChild(td3); 
        
      /*  var td4=document.createElement("TD");
        var order_no=document.createTextNode(order_no);
        td4.appendChild(order_no);
        tr.appendChild(td4); */

        var td5=document.createElement("TD");
        var element_old_code=document.createTextNode(element_old_code);
        td5.appendChild(element_old_code);
        tr.appendChild(td5); 

        var td6=document.createElement("TD");
        var element_type_name=document.createTextNode(element_type_name);
        td6.appendChild(element_type_name);
        //tr.appendChild(td6); 
        
        var idd=document.createElement("TEXT");
        idd.type="hidden";
        idd.name="element_type_id";
        idd.value=element_type_id;
        td6.appendChild(idd);
        tr.appendChild(td6); 
      
    /*    var td7=document.createElement("TD");
        var element_value_type=document.createTextNode(element_value_type);
        td7.appendChild(element_value_type);
        tr.appendChild(td7);*/
        
        var td8=document.createElement("TD");
        var element_sub_type_desc=document.createTextNode(element_sub_type_desc);
        td8.appendChild(element_sub_type_desc);
        
        var sub_type_id=document.createElement("TEXT");
        sub_type_id.type="hidden";
        sub_type_id.name="element_sub_type";
        sub_type_id.value=element_sub_type;
        td8.appendChild(sub_type_id);         
        tr.appendChild(td8); 
        if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td);
			vartab.appendChild(td1);
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			vartab.appendChild(td5);
			vartab.appendChild(td6);
			vartab.appendChild(td8);

		}else
		{
			tlist.appendChild(tr);
		}
			                     
        seq1++;
		}
	}catch(err){		
	}
}
