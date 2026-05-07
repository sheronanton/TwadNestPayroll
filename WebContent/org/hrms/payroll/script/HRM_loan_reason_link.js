//alert('detail');
var role_value='';
var desigval='';
var acc=0,bnk=0,dist=0;

function getxmlhttpObject() {
	var req = false;
	try {
		req = new ActiveXObject("Msxml2.XMLHTTP");
	} catch (e) {
		try {
			req = new ActiveXObject("Microsoft.XMLHTTP");
		} catch (e2) {
			req = false;
		}
	}
	if (!req && typeof XMLHttpRequest != 'undefined') {
		req = new XMLHttpRequest();
	}
	return req;

}
var request = new getxmlhttpObject();

getLoanCode=function(cmd){	
	if(request){
		if(cmd=="list"){
			var loanId=document.getElementById('cmbsgroup1').value;
			request.open("POST","../../../../HRM_Loan_Reason?from=list&id="+loanId,true);
			request.onreadystatechange=getfromservlet;
			request.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
			request.send("");
		}else if(cmd=="getfirst"){				
				request.open("POST","../../../../HRM_Loan_Reason?from=first",true);
				request.onreadystatechange=loanResponse;
				request.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
				request.send("");			
		}
	}
	
};
getfromservlet=function(){			
	if (request.readyState==4){				
		if(request.status==200){
			var response1="";
			response1 = request.responseXML.getElementsByTagName("root");
			stickresponse(response1);
			//res = response1.getElementsByTagName("response")[0];			
			//command1=res.getElementsByTagName("command")[0].firstChild.nodeValue;
			//alert("flag1 "+command1);
			//var flg=res.getElementsByTagName("flag")[0].firstChild.nodeValue;
			//alert("flag is"+flg);			
			
		}
	}
};
function stickresponse(res){	
	var res1 = res[0];
	var resp = res1.getElementsByTagName("response")[0];
	var len = resp.getElementsByTagName("LOAN_REASON_CODE_ID").length;
	//alert("len "+len);	
	var des1=document.getElementById("sel_bnk");
	des1.innerHTML='';
	if(resp.getElementsByTagName("flag")[0].firstChild.nodeValue=="success"){		
		var processflow="";
		var proceddflow=0;
		var cr=0;
		for(var i=0; i<len; i++){						
            var option=document.createElement("OPTION");        
            var id=resp.getElementsByTagName("LOAN_REASON_CODE_ID")[i].firstChild.nodeValue;
            var name=resp.getElementsByTagName("LOAN_REASON_VALUE")[i].firstChild.nodeValue;
            processflow=resp.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
            var option=document.createElement("OPTION");
            option.text=name;
            option.value=id;
            if( processflow=='FR'){
           	 proceddflow=proceddflow+1;          	
           	 try{           		 
           		 option.style.color = "green";
           		 option.style.backgroundColor = "#fafafa";
                 des1.add(option);
                }catch(errorObject){
               	 option.style.color = "green";
               	 option.style.backgroundColor = "#fafafa";
                 des1.add(option,null);
                }
            }else{           	 
           	 cr=cr+1;
           	 try{
                des1.add(option);
             }catch(errorObject){
                  des1.add(option,null);
             } 
           	 
            }
            
		}
		if( proceddflow==len && len!=0){	  
			document.frmValidationSummaryRep.Submit3.disabled=true;
			document.frmValidationSummaryRep.Submit4.disabled=true;
			document.frmValidationSummaryRep.validate.disabled=true;
        }else if(cr==0){
       	 	document.frmValidationSummaryRep.validate.disabled=true;
        }else{
       	 	document.frmValidationSummaryRep.Submit3.disabled=false;
       	 	document.frmValidationSummaryRep.Submit4.disabled=false;
       	 	document.frmValidationSummaryRep.validate.disabled=false; 
        }
	}
	var root=res[0];
	var res2 = root.getElementsByTagName("response")[1];
	var len1 = res2.getElementsByTagName("LOAN_REASON_CODE_ID").length;
	var des=document.getElementById("glo_bnk");
    des.innerHTML='';
	if(res2.getElementsByTagName("flag")[0].firstChild.nodeValue=="success"){		
		for(var i=0; i<len1; i++){						
			if(res2.getElementsByTagName("LOAN_REASON_CODE_ID")[i].firstChild.nodeValue !=" "){
				//alert("value "+res2.getElementsByTagName("LOAN_REASON_CODE_ID")[i].firstChild.nodeValue);
				var option=document.createElement("OPTION");        
	            var id=res2.getElementsByTagName("LOAN_REASON_CODE_ID")[i].firstChild.nodeValue;
	            var name=res2.getElementsByTagName("LOAN_REASON_VALUE")[i].firstChild.nodeValue;
	            var option=document.createElement("OPTION");
	            option.text=name;
	            option.value=id;                
	            try{
	               des.add(option);
	            }catch(errorObject){
	                  des.add(option,null);
	            }
			}            
            
		}
	}
}
loanResponse=function(){
	if (request.readyState==4){				
		if(request.status==200){
			var loan="";
			loan=request.responseXML.getElementsByTagName("response")[0];
			loanResponseHandle(loan);
		}
	}
};
function loanResponseHandle(loan){
	var select=document.getElementById('cmbsgroup1');
	var res = request.responseXML.getElementsByTagName("response")[0];
	var len=res.getElementsByTagName("LOAN_CODE_ID").length;
	listOpt=document.createElement("option");
	select.length=0;
	select.appendChild(listOpt);
	listOpt.text="select";
	listOpt.value="select";
	//alert("Len "+len);
	for(var i=0; i<len; i++){
		listOpt=document.createElement("option");
		select.appendChild(listOpt);
		listOpt.text=res.getElementsByTagName("LOAN_CODE_DESC")[i].firstChild.nodeValue;
		listOpt.value=res.getElementsByTagName("LOAN_CODE_ID")[i].firstChild.nodeValue;
	}
}
getReasonCode=function(){
	if(request){			
			request.open("POST","../../../../HRM_Loan_Reason?from=responsecode",true);
			request.onreadystatechange=getReasonCodefromservlet;
			request.setRequestHeader('Content-Type', 'application/x-www-form-urlencoded');
			request.send("");		
	}
};
getReasonCodefromservlet=function(){
	if (request.readyState==4){				
		if(request.status==200){
			var loan="";
			loan=request.responseXML.getElementsByTagName("responsetag");
			handleReasponseCode(loan);
		}
	}
};
function handleReasponseCode(res){
	var res1 = res;
	var resp = res1.getElementsByTagName("responsetag")[0];
	var len = resp.getElementsByTagName("LOAN_REASON_CODE_ID").length;		
	var des1=document.getElementById("sel_bnk");
	des1.innerHTML='';
	if(resp.getElementsByTagName("flag")[0].firstChild.nodeValue=="success"){		
		for(var i=0; i<len; i++){			            
            var option=document.createElement("OPTION");        
            var id=resp.getElementsByTagName("LOAN_REASON_CODE_ID")[i].firstChild.nodeValue;
            var name=resp.getElementsByTagName("LOAN_REASON_VALUE")[i].firstChild.nodeValue;
            var option=document.createElement("OPTION");
            option.text=name;
            option.value=id;                
            try{
               des1.add(option);
            }catch(errorObject){
                des1.add(option,null);
            }
            
		}
	}
}
function frmrolevalidate(){
var sele_bnk="";  
if(document.frmValidationSummaryRep.sel_bnk.length){
    for(i=0;i<document.frmValidationSummaryRep.sel_bnk.length;i++){                      
           	sele_bnk= sele_bnk+document.frmValidationSummaryRep.sel_bnk[i].value +",";                      
    }              
}
        xmlhttp3 = getxmlhttpObject();
        if (xmlhttp3 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}
    	
        var url3=null;
        if(sele_bnk==""){        	
        	alert("Empty Selected bank List");
        	document.frmValidationSummaryRep.sel_bnk.focus();
        	return false;
        }else{        
        	acc=document.frmValidationSummaryRep.cmbsgroup1.value;
        	 url3 = "../../../../HRM_Loan_Reason?from=validate&acc="+acc+"&sele_bnk="+sele_bnk; 
        xmlhttp3.open("POST", url3, true);
        xmlhttp3.onreadystatechange = stateChanged3;
        xmlhttp3.send(null);
        }
      
}



function frmrolesubmit(){ 
       var sele_bnk="";              
        if(document.frmValidationSummaryRep.sel_bnk.length){
                  for(i=0;i<document.frmValidationSummaryRep.sel_bnk.length;i++){                            
                            	sele_bnk= sele_bnk+document.frmValidationSummaryRep.sel_bnk[i].value +",";                               
                            
                    }                    
        }
        xmlhttp2 = getxmlhttpObject();
        if (xmlhttp2 == null) {
    		alert("Your borwser doesnot support AJAX");
    		return;
    	}    	
        var url2=null;
        if(sele_bnk==""){
        	sele_bnk=0;
        }     
        acc=document.frmValidationSummaryRep.cmbsgroup1.value;
        //alert("new "+document.frmValidationSummaryRep.cmbsgroup1.value+" "+document.frmValidationSummaryRep.sel_bnk.length);
        if((document.frmValidationSummaryRep.cmbsgroup1.value=="select")||(document.frmValidationSummaryRep.sel_bnk.length==0)){
        	alert("Please select loan code and Reason code");
        }else{
        	url2 = "../../../../HRM_Loan_Reason?from=submitt&acc="+acc+"&sele_bnk="+sele_bnk; 
        	xmlhttp2.open("POST", url2, true);
        	xmlhttp2.onreadystatechange = stateChanged2;
        	xmlhttp2.send(null);
        }
}

    



var s=0;
var hier=true;
var level=true;
var city=true;
var  other=true;
    
var change=0;
function testFunction(val){	
	if(document.frmValidationSummaryRep.sel_bnk[val].style.color == "green"){		
		 document.frmValidationSummaryRep.Submit3.disabled=true;
		 document.frmValidationSummaryRep.Submit4.disabled=true;		
	}else{
		document.frmValidationSummaryRep.Submit3.disabled=false;
		document.frmValidationSummaryRep.Submit4.disabled=true;
	}
	
}

function testFunction1(val){	
	if(document.frmValidationSummaryRep.glo_bnk[val].style.color != "green"){		
		 document.frmValidationSummaryRep.Button.disabled=false;
		 document.frmValidationSummaryRep.Submit2.disabled=false;		
		
	}
	
}



function moveSelected(fromBox, toBox) {
    
    if(fromBox.length < 1) {
        alert('There is no item(s) in Source Box');
        return false;
    }

    if(fromBox.options.selectedIndex == -1) {
        alert('Please Select an Item in to move');
        return false;
    }
    change=0;
    while (fromBox.options.selectedIndex >= 0 ) { 
            var text = fromBox.options[fromBox.options.selectedIndex].text;
            var value = fromBox.options[fromBox.options.selectedIndex].value;
            toBox.options[toBox.length] = new Option(text, value);
            fromBox.remove(fromBox.options.selectedIndex);
            change=change+1;
    }
    
    if(change!=0)
    {
    	document.frmValidationSummaryRep.Submit3.disabled=false;
  	  //document.frmValidationSummaryRep.Submit4.disabled=false;
  	  //document.frmValidationSummaryRep.validate.disabled=true;
    }
    /*
     * 
     *  document.frmValidationSummaryRep.Submit3.disabled=true;
                    	  document.frmValidationSummaryRep.Submit4.disabled=true;
                    	  document.frmValidationSummaryRep.validate.disabled=true;
     */
}    
function moveAll(fromBox, toBox) {
    
	 if(fromBox.length < 1) {
	        alert('There is no item(s) in Source Box');
	        return false;
	    }
	   change=0;
	    var length = fromBox.options.length;
	    for(i = 0; i < length; i++) {
	        var text = fromBox.options[0].text;
	        var value = fromBox.options[0].value;
	        toBox.options[toBox.length] = new Option(text, value);
	        fromBox.remove(0);
	        change=change+1;
	    }
	    if(change!=0){
	    	document.frmValidationSummaryRep.Submit3.disabled=false;
	  	  	//document.frmValidationSummaryRep.Submit4.disabled=false;
	  	  //document.frmValidationSummaryRep.validate.disabled=true;
	    }
}

var acc=0;
function clearall(){
	document.frmValidationSummaryRep.cmbsgroup1.selectedIndex = 0;	
	var selectcode=document.getElementById("sel_bnk");
		selectcode.innerHTML=''; 
    var reasoncode=document.getElementById("glo_bnk");
    	reasoncode.innerHTML='';	      
    	document.frmValidationSummaryRep.validate.disabled=false;    	  	
}

function stateChanged2() {
	if (xmlhttp2.readyState == 4) {
		if (xmlhttp2.status == 200) {			 
      	    var response3="";
			response3 = xmlhttp2.responseXML.getElementsByTagName("response")[0];
			command = response3.getElementsByTagName("command2")[0].firstChild.nodeValue;
			flag = response3.getElementsByTagName("flag2")[0].firstChild.nodeValue;			
			if (command == "submit") {			
				if (flag == 'success') {
				alert("Insert Successfully");
				clearall();
				} else {					
					alert("Insertion Failure");
					clearall();
				}

			} 

			

		}
	}
	
}

function stateChanged3() {

	if (xmlhttp3.readyState == 4) {
		if (xmlhttp3.status == 200) {
			
			// alert("under statechage3 for validate");
      	     var response4="";
			response4 = xmlhttp3.responseXML.getElementsByTagName("response")[0];
			command = response4.getElementsByTagName("command3")[0].firstChild.nodeValue;
			flag = response4.getElementsByTagName("flag3")[0].firstChild.nodeValue;
			
			if (command == "validate") {			
				if (flag == 'success') {
				alert("Validate Successfully");
				clearall();
				} else {					
					alert("Validation Failure please check");
					clearall();
				}

			} 

			

		}
	}

}

     