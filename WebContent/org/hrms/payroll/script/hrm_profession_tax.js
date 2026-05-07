var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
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
var browserName=navigator.appName;
var brow="";
if (browserName=="Netscape")
{ 	brow="nets";}
else if (browserName=="Microsoft Internet Explorer")
{ 	brow="iex";} 
function changepagesize() {	
	pagesize = document.getElementById("cmbpagination").value;		
	if(document.getElementById("accountUnit").value=="select"||document.getElementById("accountingOffice").value=="select"){
		alert("Existing Details doesn't exist");
	}else{
		var len = response.getElementsByTagName("PAY_RANGE_SLNO").length;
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
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("PAY_RANGE_SLNO").length;	
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	try{
		document.getElementById("dateEffectiveFrom").value=response.getElementsByTagName("EFFECTIVE_FROM")[0].firstChild.nodeValue;
		var remarks=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
		//remarks=remarks.trim();
		if(remarks==null ||remarks=='null')
			remarks='';
		document.getElementById("remarks").value=remarks;
		var start=parseInt(response.getElementsByTagName("ENDING_PAY")[len-1].firstChild.nodeValue);
		document.getElementById("startPay").value=start+1;
	for ( var i = ll; i < ul; i++) {
		var pay_range = response.getElementsByTagName("PAY_RANGE_SLNO")[i].firstChild.nodeValue;
		var start_pay = response.getElementsByTagName("STARTING_PAY")[i].firstChild.nodeValue;
		var end_pay=response.getElementsByTagName("ENDING_PAY")[i].firstChild.nodeValue;
		var tax=response.getElementsByTagName("APPLICABLE_TAX")[i].firstChild.nodeValue;
		var officeId=response.getElementsByTagName("ACCOUNTING_FOR_OFFICE_ID")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");
		if (view == "FR") {
			//var tid = document.createTextNode("Validated");			
			var priceSpan = document.createElement("span");
			priceSpan.setAttribute('style','font-weight:bold; color:green; font-family:Verdana');
			priceSpan.appendChild(document.createTextNode("Validated"));			
			td.appendChild(priceSpan);
			tr.appendChild(td);
		}else{
			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="&officeId="+officeId+"&pay_range="+pay_range;	       
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(pay_range);
		td1.appendChild(tid);
		tr.appendChild(td1);
		var td2 = document.createElement("TD");
		var tides = document.createTextNode(start_pay);
		td2.appendChild(tides);
		tr.appendChild(td2);
		var td3 = document.createElement("TD");
		var tides = document.createTextNode(end_pay);
		td3.appendChild(tides);
		tr.appendChild(td3);
		var td4 = document.createElement("TD");
		var tides = document.createTextNode(tax);
		td4.appendChild(tides);
		tr.appendChild(td4);
		if(brow=="iex"){
			var vartab = tlist.insertRow(-1);
			vartab.appendChild(td);
			vartab.appendChild(td1);
			vartab.appendChild(td2);
			vartab.appendChild(td3);
			vartab.appendChild(td4);
		}else
		{
			tlist.appendChild(tr);
		}		
		seq++;
	}
	}catch(err){
	}
	}
	else{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1){
             iframe.innerHTML="<tr><td align=center colspan=5>There is No Data to Display</td></tr>";
             document.professionTax.dateEffectiveFrom.value="";
        	 document.professionTax.startPay.value="";
		 } else{
			 iframe.innerText="There is No Data to Display";
	         iframe.innerHTML="<tr><td align=center colspan=5>There is No Data to Display</td></tr>";
			 document.professionTax.dateEffectiveFrom.value="";
			 document.professionTax.startPay.value="";
		 }
             
	}				
		document.professionTax.CmdAdd.disabled=false;
		document.professionTax.CmdUpdate.disabled=true;
		document.professionTax.CmdDelete.disabled=true;
		document.professionTax.CmdValidate.disabled=true;

}
 function clearAll(){
	 /*location.reload(true);*/
	 document.professionTax.accountUnit.selectedIndex=0;
	 document.professionTax.accountingOffice.selectedIndex=0;
	 document.professionTax.accountingOffice.length=1;
	 document.professionTax.dateEffectiveFrom.value="";
	 document.professionTax.startPay.value="";
	 clear();
	 var tlist=document.getElementById('tblList');
	 try {	
		 tlist.innerHTML = "";
		} catch (e) {
		tlist.innerText = "";
	 }
	 document.professionTax.CmdAdd.disabled=false;
	 document.professionTax.CmdUpdate.disabled=true;
	 document.professionTax.CmdDelete.disabled=true;
	 document.professionTax.CmdValidate.disabled=true;
 }
clear=function(){
	document.professionTax.endPay.value="";
	document.professionTax.professionTaxAvail.value="";
};
 function Exit(){
    self.close();
 }
 function nullCheck(){	 
	 if(document.professionTax.accountUnit.value=="select"){ 
          alert("Please select the account unit");          
          return false;
     }
	 if(document.professionTax.accountingOffice.value=="select"){ 
          alert("Please select the accounting office");          
          return false;
     }
	 if(document.professionTax.dateEffectiveFrom.value==""){ 
         alert("Please select effective date");          
         return false;
    }
	 if(document.professionTax.startPay.value==""){ 
         alert("Please enter starting pay");          
         return false;
    }
	 if(document.professionTax.endPay.value==""){ 
         alert("Please enter ending pay");          
         return false;
    }
	 if(document.professionTax.professionTaxAvail.value==""){ 
         alert("Please enter profession tax amount");          
         return false;
    }
    return true;
 }
 function callServer(command) {
	 var officeId=document.getElementById('offid').value;
	 var accountUnit=document.getElementById('accountUnit').value;
	 var accountingOffice=document.getElementById('accountingOffice').value;
	 var dateEffectiveFrom=document.getElementById('dateEffectiveFrom').value;
	 var startPay=document.getElementById('startPay').value;
	 var endPay=document.getElementById('endPay').value;
	 var professionTaxAvail=document.getElementById('professionTaxAvail').value;
	 var remarks=document.getElementById('remarks').value;
     var url="";
       if(command=="Add"){
    	   	var flag=nullCheck();    	   	
            if(flag==true){            	
            	url="../../../../HRM_Pay_Profession_Tax_Mst?command=Add&officeId="+officeId+"&accountUnit="+accountUnit
            	+"&accountingOffice="+accountingOffice+"&dateEffectiveFrom="+dateEffectiveFrom+"&startPay="+startPay
            	+"&endPay="+endPay+"&professionTaxAvail="+professionTaxAvail+"&remarks="+remarks;
                var req=getTransport();
                req.open("POST",url,true);   
                req.onreadystatechange=function(){
                       processResponse(req);
                 };   
                 req.send(null);
                }
        }else if(command=="Update"){
                    var flag=nullCheck();
                    if(flag==true){
                    	var payNo=document.getElementById('payNo').value;
        				//alert("previous "+document.getElementById('previous_lid').value+" lrid "+document.getElementById('previous_lrid').value);
                    	url="../../../../HRM_Pay_Profession_Tax_Mst?command=Update&officeId="+officeId+"&accountUnit="+accountUnit
                    	+"&accountingOffice="+accountingOffice+"&dateEffectiveFrom="+dateEffectiveFrom+"&startPay="+startPay
                    	+"&endPay="+endPay+"&professionTaxAvail="+professionTaxAvail+"&payNo="+payNo+"&check=update"+"&remarks="+remarks;
                    	 var req=getTransport();
                    	 req.open("POST",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                   }
        }else if(command=="Delete"){ 
        		var payNo=document.getElementById('payNo').value;
        		url="../../../../HRM_Pay_Profession_Tax_Mst?command=delete&accountingOffice="+accountingOffice+"&payNo="+payNo;
                var req=getTransport();
                req.open("POST",url,true);        
                req.onreadystatechange=function(){
                    processResponse(req);
                };   
                    req.send(null);
        }else if(command=="Validate"){
                    var flag=nullCheck();
                    if(flag==true){
                    	var payNo=document.getElementById('payNo').value;
                    	url="../../../../HRM_Pay_Profession_Tax_Mst?command=Update&officeId="+officeId+"&accountUnit="+accountUnit
                    	+"&accountingOffice="+accountingOffice+"&dateEffectiveFrom="+dateEffectiveFrom+"&startPay="+startPay
                    	+"&endPay="+endPay+"&professionTaxAvail="+professionTaxAvail+"&payNo="+payNo+"&check=valid"+"&remarks="+remarks;
                    	 var req=getTransport();
                    	 req.open("POST",url,true);        
                    	 req.onreadystatechange=function(){
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    }
        }else if(command=="Get"){
        	var accountId=document.getElementById('accountUnit').value;
        	var accountOffice=document.getElementById('accountingOffice').value;        	
        	if(accountOffice=="select"){
        		alert("Select accounting for office Id");
        		clearAll();
        	}else{
        		url="../../../../HRM_Pay_Profession_Tax_Mst?command=Get&accountId="+accountId+"&accountOffice="+accountOffice;
                var req=getTransport();
                req.open("POST",url,true); 
                seq = 0;
                req.onreadystatechange=function(){
                	viewResponse(req);
                };
                req.send(null);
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
 function updateResponse(response){
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success"){
 		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="added"){
 			var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 			if(flag=='success'){
 				alert("Records Added Successfully");
 			}else if(flag=='failure1'){
 				alert("Start pay is overlaped.\nRecords are not saved");
 			}else if(flag=='failure2'){
 				alert("End pay is overlaped.\nRecords are not saved");
 			}else if(flag=='failure3'){
 				alert("Existing pay are overlaped.\nRecords are not saved");
 			}else{
 				alert("Records are not saved");
 			}
 			clear();
 			callServer('Get');
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Notadded"){
 			alert("Data already added for the particular Leave code & Leave name");
 			clear();
 			callServer('Get');
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="update"){
 			var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 			if(flag=='success'){
 				alert("Records Updated Successfully");
 			}else if(flag=='failure1'){
 				alert("Start pay is overlaped.\nRecords are not saved");
 			}else if(flag=='failure2'){
 				alert("End pay is overlaped.\nRecords are not saved");
 			}else if(flag=='failure3'){
 				alert("Existing pay are overlaped.\nRecords are not saved");
 			}else{
 				alert("Records are not updated");
 			} 			
 			clear();
 			callServer('Get');
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="validate"){
 			var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
 			if(flag=='success'){
 				alert("Records Validated Successfully");
 			}else if(flag=='failure1'){
 				alert("Start pay is overlaped.\nRecords are not saved");
 			}else if(flag=='failure2'){
 				alert("End pay is overlaped.\nRecords are not saved");
 			}else if(flag=='failure3'){
 				alert("Existing pay are overlaped.\nRecords are not saved");
 			}else{
 				alert("Records are not validated");
 			} 			
 			clear();
 			callServer('Get');
 		}else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="delete"){
 		alert("Records Deleted Successfully");
 		clear();
 		callServer('Get');
 		}
 	}else{
 		alert("Process failure");
 	}
 }
 function viewResponse(req){
	 if(req.readyState==4){ 
         if(req.status==200){
        	response=req.responseXML.getElementsByTagName("response")[0];        	
           	changepagesize();			
            statusflag=true;
         }
     }
 }
 function viewDetails(id){
	 var jid=document.getElementById("id"+id).value;	 
	 //document.getElementById('previous_lid').value=lid;	 
	 url="../../../../HRM_Pay_Profession_Tax_Mst?command=edit"+jid;
     var req=getTransport();
      req.open("POST",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      };  
      req.send(null);
 }
 function editview(req){
	 if(req.readyState==4){ 
         if(req.status==200){        	 
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   	 editResponse(baseResponse);
         }
     } 
 }
 function editResponse(response){
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success"){
	 		var remarks=response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
			//remarks=remarks.trim();
			if(remarks==null ||remarks=='null')
				remarks='';
			document.getElementById("remarks").value=remarks;
	 		document.professionTax.payNo.value=response.getElementsByTagName("PAY_RANGE_SLNO")[0].firstChild.nodeValue;
 			document.professionTax.startPay.value=response.getElementsByTagName("STARTING_PAY")[0].firstChild.nodeValue;
 			document.professionTax.endPay.value=response.getElementsByTagName("ENDING_PAY")[0].firstChild.nodeValue;
 			document.professionTax.professionTaxAvail.value=response.getElementsByTagName("APPLICABLE_TAX")[0].firstChild.nodeValue;
 			var processFlow=response.getElementsByTagName("PROCESS_FLOW_ID")[0].firstChild.nodeValue; 			
 			document.professionTax.CmdAdd.disabled=true;
 			document.professionTax.CmdUpdate.disabled=false;
 			document.professionTax.CmdDelete.disabled=false;
 			if(processFlow=='FR'){
 				document.professionTax.CmdAdd.disabled=true;
 				document.professionTax.CmdValidate.disabled=true;
 				document.professionTax.CmdUpdate.disabled=true;
 				document.professionTax.CmdDelete.disabled=true;
 			}else{
 				document.professionTax.CmdAdd.disabled=true;
 				document.professionTax.CmdValidate.disabled=false; 
 				document.professionTax.CmdUpdate.disabled=false;
 				document.professionTax.CmdDelete.disabled=false;
	 	   }
	 	}else{
	 		alert("Process Failure");
	 	}
	 		
 }

 function calins(e,t)
 {
     var unicode=e.charCode? e.charCode : e.keyCode;
         //alert(unicode);
         //if(unicode !=8)
          
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 )
         {
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false; 
         }
 }
 //Account for office Id
 getAccountingOffice = function() {	
		document.getElementById('accountingOffice').selectedIndex=0;
		document.getElementById('accountingOffice').length=1;
		xmlhttp = getTransport();
		if (xmlhttp == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var offid = document.getElementById("offid").value;
		var accountId= document.getElementById("accountUnit").value;		
		if ((offid == "")||(accountId=="select")) {
			alert("please select office id and account unit");
			clearAll();
		}else{		
			var req=getTransport();
			var urlhh = "../../../../HRM_Pay_Profession_Tax_Mst?command=accoffid&accountId="+accountId;
			req.open("POST", urlhh, true);
			req.onreadystatechange = function() {
				getReqId(req);
			};		
			req.send(null);
		}

};
function getReqId(req){
	if (req.readyState == 4) {
		if (req.status == 200) {
			var responsee = req.responseXML.getElementsByTagName("response")[0];
			var command=responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
			var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;			
				if(command=="account"){
					var selectdiv=document.getElementById('accountingOffice');
					var listOpt=document.createElement("option");
					selectdiv.length=0;
					selectdiv.appendChild(listOpt);
					listOpt.text="select";
					listOpt.value="select";
					if (flag == "nodata"){
						alert("Sorry! Accounting office is Not Found for this Accounting unit ");
						selectdiv.selectedIndex=0;
						selectdiv.length=1;
					}else if(flag == "success"){
						var len=responsee.getElementsByTagName("ACCOUNTING_OFFICE_ID").length;						
						for(var i=0; i<len; i++){
							listOpt=document.createElement("option");
							selectdiv.appendChild(listOpt);
							listOpt.text=responsee.getElementsByTagName("OFFICE_NAME")[i].firstChild.nodeValue;
							listOpt.value=responsee.getElementsByTagName("ACCOUNTING_OFFICE_ID")[i].firstChild.nodeValue;
						}
					}
				}			
			}
		}
}
function numbersonly1(e, t) {
	//alert("t.length "+t.value.length);
	var unicode = e.charCode ? e.charCode : e.keyCode;
	if (unicode == 13) {
		try {			
			t.blur();
		} catch (e) {
		}
		return true;

	}
	if (unicode != 8 && unicode != 9) {
		if (unicode < 48 || unicode > 57)
			return false;
	}	
}