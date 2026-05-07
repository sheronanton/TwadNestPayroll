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

function changepagesize() {
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("PAY_RANGE_CODE").length;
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
function changepage() {
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var len = response.getElementsByTagName("PAY_RANGE_CODE").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++) {
		var PAY_RANGE_CODE = response.getElementsByTagName("PAY_RANGE_CODE")[i].firstChild.nodeValue;
		var PAY_RANGE_START = response.getElementsByTagName("PAY_RANGE_START")[i].firstChild.nodeValue;
		var PAY_RANGE_END = response.getElementsByTagName("PAY_RANGE_END")[i].firstChild.nodeValue;
		var elementName = response.getElementsByTagName("elementName")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
        var ordersq=response.getElementsByTagName("orderSeq")[i].firstChild.nodeValue;
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") {
			var tid = document.createTextNode("Validated");
			td.appendChild(tid);
			td.style.color ='green';
			td.align='center';
			tr.appendChild(td);
		} else {

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="txtClassCode="+PAY_RANGE_CODE;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
			var td4 = document.createElement("TD");
			var grad1 = document.createTextNode(elementName);
			td4.appendChild(grad1);
			tr.appendChild(td4);
			
			var td1 = document.createElement("TD");
			var tid = document.createTextNode(PAY_RANGE_CODE);
			td1.appendChild(tid);
			tr.appendChild(td1);
	
			var td2 = document.createElement("TD");
			var tdesc = document.createTextNode(PAY_RANGE_START);
			td2.appendChild(tdesc);
			tr.appendChild(td2);
	
			var td3 = document.createElement("TD");
			var grad = document.createTextNode(PAY_RANGE_END);
			td3.appendChild(grad);
			tr.appendChild(td3);
			
			var td4 = document.createElement("TD");
			var order = document.createTextNode(ordersq);
			td4.appendChild(order);
			tr.appendChild(td4);
			
		
		/*
		 * 
		 * var sch_id=document.createElement("input");
                      sch_id.type="text";
                      sch_id.name="adjyear";
                      sch_id.value=adjyear;
		 */
		//var td4 = document.createElement("TD");
		
	
			tlist.appendChild(tr);
	
			seq++;
	  }
   }
	else{
		 var iframe=document.getElementById("tblList");
             iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=5>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
             iframe.innerHTML="<tr><td align=center colspan=5>There is No Data to Display</td></tr>";
	}
	   document.HRM_Pay_Range_Rows_7th.CmdAdd.disabled=false;
	   document.HRM_Pay_Range_Rows_7th.CmdUpdate.disabled=true;
	   document.HRM_Pay_Range_Rows_7th.CmdDelete.disabled=true;
	   document.HRM_Pay_Range_Rows_7th.CmdValidate.disabled=true;

}
 function clearAll()
 {
   document.HRM_Pay_Range_Rows_7th.txtClassCode.value="";
   document.HRM_Pay_Range_Rows_7th.txtPayEleType.value=0;
   document.HRM_Pay_Range_Rows_7th.txtPayEleSub.value=0;
   document.HRM_Pay_Range_Rows_7th.orderSeqNo.value="";
   document.HRM_Pay_Range_Rows_7th.txtPayEleSub.length=1;
   document.HRM_Pay_Range_Rows_7th.ApplicableElement.length=1;
   document.HRM_Pay_Range_Rows_7th.ApplicableElement.value=0;
   document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value="";
   document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value="";
   document.HRM_Pay_Range_Rows_7th.txtClassCode.disabled=false;
   document.HRM_Pay_Range_Rows_7th.CmdAdd.disabled=false;
   document.HRM_Pay_Range_Rows_7th.CmdUpdate.disabled=true;
   document.HRM_Pay_Range_Rows_7th.CmdDelete.disabled=true;
   document.HRM_Pay_Range_Rows_7th.CmdValidate.disabled=true;
 }
 
 function Exit(){
    self.close();
 }
 function nullCheck(){
           if((document.HRM_Pay_Range_Rows_7th.txtClassCode.value=="")){ 
                alert("Please Enter the Pay Range Code");
                document.HRM_Pay_Range_Rows_7th.txtClassCode.focus();
                return false;
           }
          else if(document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value=="" ){ 
                alert("Please Enter the Pay Rage Start");
                document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.focus();
                return false;
           }
           else if(document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value=="" ){ 
               alert("Please Enter Pay Range End");
               document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.focus();
               return false;
          }
          else if(document.HRM_Pay_Range_Rows_7th.ApplicableElement.value==0 ){ 
               alert("Please Select Applicable Element Name");
               document.HRM_Pay_Range_Rows_7th.ApplicableElement.focus();
               return false;
          }
           var end=parseInt(document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value);
       	   var start=parseInt(document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value);
       	 if(start>end){ 
                 alert("Pay Range End Amount should be higher than Pay Range Start Amount");
                 document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.focus();
                 return false;
            }
         
           return true;
     } 
 function amountCheck(){
	
 }
 function nullCheck1()
  {
	if (document.HRM_Pay_Range_Rows_7th.txtPayEleType.value == 0) {
		alert("Please Select Pay Element Type");
		document.HRM_Pay_Range_Rows_7th.txtPayEleType.focus();
		return false;
	} else if (document.HRM_Pay_Range_Rows_7th.txtPayEleSub.value == 0) {
		alert("Please Select Pay Element Sub Type");
		document.HRM_Pay_Range_Rows_7th.txtPayEleSub.focus();
		return false;
	} else if (document.HRM_Pay_Range_Rows_7th.ApplicableElement.value == 0) {
		alert("Please Select Applicable Element Name");
		document.HRM_Pay_Range_Rows_7th.ApplicableElement.focus();
		return false;
	} else if ((document.HRM_Pay_Range_Rows_7th.txtClassCode.value == "")) {
		alert("Please Enter the Pay Range Code");
		document.HRM_Pay_Range_Rows_7th.txtClassCode.focus();
		return false;
	} else if (document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value == "") {
		alert("Please Enter the Pay Rage Start");
		document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.focus();
		return false;
	}
	else if (document.HRM_Pay_Range_Rows_7th.orderSeqNo.value == 0) {
		alert("Please Enter Order Sequence No");
		document.HRM_Pay_Range_Rows_7th.orderSeqNo.focus();
		return false;
	}
	if (document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value == "") {
		alert("Please Enter Pay Range End");
		document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.focus();
		return false;
	}

	var end = parseInt(document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value);
	var start = parseInt(document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value);
	if (start > end) {
		alert("Pay Range End Amount should be higher than Pay Range Start Amount");
		document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.focus();
		return false;
	} else {
		callServer('Check', 'null');
	}
	return true;
} 
 function Load_SubType(){
	 document.getElementById('txtPayEleSub').length = 1;
	 var Caty=document.HRM_Pay_Range_Rows_7th.txtPayEleType.value;
	 if(Caty!=0){
	  url="../../../../HRM_Pay_Range_Rows_7th?command=SubType&txtPayEleType=" + Caty;
	 // alert(url)
     var req=getTransport();
     req.open("GET",url,true);   
     req.onreadystatechange=function(){
   	  if(req.readyState==4){ 
   	         if(req.status==200){
   	        	// alert(req.responseText)
        var response=req.responseXML.getElementsByTagName("response")[0];
        var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
     	if(res=="success"){
     		    var len = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
     			document.getElementById('txtPayEleSub').length = 1;
     			for ( var i =0; i <len; i++) {
     				var INSTN_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
     				var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
		    	//	alert(INSTN_NAME)
     				var opt = document.createElement("option");
     				 opt.setAttribute('selected','selectedt');
	    			 opt.setAttribute('value',INSTN_ID);
	    			 opt.innerHTML =INSTN_NAME;
	    			 document.forms["HRM_Pay_Range_Rows_7th"].elements["txtPayEleSub"].appendChild(opt);
		    	  }
     			Load_Name();
   	         }
   	     }
   	     }
     };   
     req.send(null);
	 }
}

function Load_Name(){
	 document.getElementById('ApplicableElement').length = 1;
	 var Caty=document.HRM_Pay_Range_Rows_7th.txtPayEleSub.value;
	 if(Caty!=0){
	  url="../../../../HRM_Pay_Range_Rows_7th?command=EleName&txtPayEleType=" + Caty;
	// alert(url)
     var req=getTransport();
     req.open("GET",url,true);   
     req.onreadystatechange=function(){
   	  if(req.readyState==4){ 
   	         if(req.status==200) {  
        var response=req.responseXML.getElementsByTagName("response")[0];
        var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
     	if(res=="success"){
     		    var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
     			document.getElementById('ApplicableElement').length = 1;
     			for ( var i =0; i <len; i++) {
     				var INSTN_BRANCH_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
     				var INSTN_BRANCH_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
		    		 var opt = document.createElement("option");
	    			 opt.setAttribute('value',INSTN_BRANCH_ID);
	    			 opt.innerHTML =INSTN_BRANCH_NAME;
	    			 document.forms["HRM_Pay_Range_Rows_7th"].elements["ApplicableElement"].appendChild(opt);
		    	  }
   	         }
   	     }
   	     }
     };   
     req.send(null);
	 }
}
 function callServer(command,param)
 {
	 Load_SubType();
       var txtClassCode=document.HRM_Pay_Range_Rows_7th.txtClassCode.value;
        var txtPayRangeStart=document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value;
       var txtPayRangeEnd=document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value;
       var ApplicableElement=document.HRM_Pay_Range_Rows_7th.ApplicableElement.value; 
       var orderSeqNo=document.HRM_Pay_Range_Rows_7th.orderSeqNo.value; 
        var url="";
       if(command=="Add"){
    	   var flag=nullCheck1();
              if(flag==true) {
                    	
                    url="../../../../HRM_Pay_Range_Rows_7th?command=Add&txtClassCode=" + txtClassCode+"&txtPayRangeStart=" + txtPayRangeStart+"&txtPayRangeEnd="+txtPayRangeEnd+"&ApplicableElement="+ApplicableElement+"&orderSeqNo="+orderSeqNo;
                    var req=getTransport();
                    req.open("GET",url,true);                    
                    req.onreadystatechange=function(){
                    	
                       processResponse(req);
                    };   
                    req.send(null);
                    }
                   
                    
        }
        else if(command=="Update"){
                var flag=nullCheck();
                    if(flag==true){
                    	 url="../../../../HRM_Pay_Range_Rows_7th?command=update&txtClassCode=" + txtClassCode+"&txtPayRangeStart=" + txtPayRangeStart+"&txtPayRangeEnd="+txtPayRangeEnd+"&ApplicableElement="+ApplicableElement+"&orderSeqNo="+orderSeqNo;
                 // alert(url)
                    	 var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function(){
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
        else if(command=="Delete"){  
        	 url="../../../../HRM_Pay_Range_Rows_7th?command=delete&txtClassCode=" + txtClassCode;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function(){
                       processResponse(req);
                    };   
                    req.send(null);
        }
        else if(command=="Validate"){
                    var flag=nullCheck();
                    if(flag==true){
                    	 url="../../../../HRM_Pay_Range_Rows_7th?command=validate&txtClassCode=" + txtClassCode+"&txtPayRangeStart=" + txtPayRangeStart+"&txtPayRangeEnd="+txtPayRangeEnd+"&ApplicableElement="+ApplicableElement+"&orderSeqNo="+orderSeqNo;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function(){
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
        else if(command=="Check")
        {
                    var flag=document.HRM_Pay_Range_Rows_7th.txtClassCode.value;
                    if(flag.length>0){
                    	 url="../../../../HRM_Pay_Range_Rows_7th?command=check&txtClassCode=" + txtClassCode;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function(){
                       processResponse(req);
                    };   
                    req.send(null);
                    }

        }
        else if(command=="Get"){            
        	
            url="../../../../HRM_Pay_Range_Rows_7th?command=Get";
            seq=0;
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }
        else if(command=="Print"){        
        	var output=document.HRM_Pay_Range_Rows_7th.output.value;  
            url="../../../../HRM_Pay_Range_Rows_7th?command=report&output="+output;                     
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }
        
}  
 function processResponse(req){
	 if(req.readyState==4){ 
         if(req.status==200){  
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	     updateResponse(baseResponse);
         }
     }
	 
 }
var checkflag=false;
function updateResponse(response){
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success"){
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added"){
 			alert("Records Added Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded"){
 			alert("Data already added for the particular Class Code");
 			clearAll();
 			
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update"){
 			alert("Records Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate"){
 			alert("Records Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing"){
 			alert("Pay Range Code Already Exist");
 			document.HRM_Pay_Range_Rows_7th.txtClassCode.value="";
 			document.HRM_Pay_Range_Rows_7th.txtClassCode.focus();
 			//callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete"){
 		alert("Records Deleted Successfully");
 		clearAll();
 		callServer('Get','null');
 		}
 	}
 	else{
 		
 		alert("Process failure");
 	}
 		
 }
 function viewResponse(req){
	 if(req.readyState==4){ 
      if(req.status==200){   
    	 // alert(req.responseText)
    	        response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails(id){
	 var jid=document.getElementById("id"+id).value;
	 url="../../../../HRM_Pay_Range_Rows_7th?command=edit&"+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function(){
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
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	if (res == "success") {
		var txtClassCode = response.getElementsByTagName("txtClassCode")[0].firstChild.nodeValue;
		var txtPayRangeStart = response
				.getElementsByTagName("txtPayRangeStart")[0].firstChild.nodeValue;
		var txtPayRangeEnd = response.getElementsByTagName("txtPayRangeEnd")[0].firstChild.nodeValue;
		var Pay_Element_Type_Id = response
				.getElementsByTagName("Pay_Element_Type_Id")[0].firstChild.nodeValue;
		var Pay_Element_Id = response.getElementsByTagName("Pay_Element_Id")[0].firstChild.nodeValue;
		document.HRM_Pay_Range_Rows_7th.txtPayEleType.value = Pay_Element_Type_Id;
		document.getElementById('txtPayEleSub').length = 1;
		var Caty = document.HRM_Pay_Range_Rows_7th.txtPayEleType.value;
		if (Caty != 0) {
			url = "../../../../HRM_Pay_Element_Config?command=SubType&txtPayEleType="
					+ Caty;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				if (req.readyState == 4) {
					if (req.status == 200) {
						var response = req.responseXML
								.getElementsByTagName("response")[0];
						var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
						if (res == "success") {
							var len = response
									.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
							document.getElementById('txtPayEleSub').length = 1;
							for ( var i = 0; i < len; i++) {
								var INSTN_ID = response
										.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
								var INSTN_NAME = response
										.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
								var opt = document.createElement("option");
								opt.setAttribute('value', INSTN_ID);
								opt.innerHTML = INSTN_NAME;
								document.forms["HRM_Pay_Range_Rows_7th"].elements["txtPayEleSub"]
										.appendChild(opt);
							}
							document.HRM_Pay_Range_Rows_7th.txtPayEleSub.value = Pay_Element_Id;
							document.getElementById('ApplicableElement').length = 1;
							Caty = document.HRM_Pay_Range_Rows_7th.txtPayEleSub.value;
							if (Caty != 0) {
								url = "../../../../HRM_Pay_Range_Columns_7th?command=EleName&txtPayEleType="
										+ Caty;
								req = getTransport();
								req.open("GET", url, true);
								req.onreadystatechange = function() {
									if (req.readyState == 4) {
										if (req.status == 200) {
											var response = req.responseXML
													.getElementsByTagName("response")[0];
											var res = response
													.getElementsByTagName("status")[0].firstChild.nodeValue;
											if (res == "success") {
												var len = response
														.getElementsByTagName("PAY_ELEMENT_ID").length;
												document
														.getElementById('ApplicableElement').length = 1;
												for ( var i = 0; i < len; i++) {
													var INSTN_BRANCH_ID = response
															.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
													var INSTN_BRANCH_NAME = response
															.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
													var opt = document
															.createElement("option");
													opt.setAttribute('value',
															INSTN_BRANCH_ID);
													opt.innerHTML = INSTN_BRANCH_NAME;
													document.forms["HRM_Pay_Range_Rows_7th"].elements["ApplicableElement"]
															.appendChild(opt);
												}
												document.HRM_Pay_Range_Rows_7th.ApplicableElement.value = ApplicableElement;
											}
										}
									}
								};
								req.send(null);
							}
						}
					}
				}
			};
			req.send(null);
		}
		var orderSeqNo=response.getElementsByTagName("ordseq")[0].firstChild.nodeValue;
		var ApplicableElement = response.getElementsByTagName("ApplicableElement")[0].firstChild.nodeValue;
		var ProcessFlow = response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
		document.HRM_Pay_Range_Rows_7th.txtClassCode.value = txtClassCode;
		document.HRM_Pay_Range_Rows_7th.orderSeqNo.value = orderSeqNo;
		document.HRM_Pay_Range_Rows_7th.txtPayRangeStart.value = txtPayRangeStart;
		document.HRM_Pay_Range_Rows_7th.txtPayRangeEnd.value = txtPayRangeEnd;
		document.HRM_Pay_Range_Rows_7th.ApplicableElement.value = ApplicableElement;
		document.HRM_Pay_Range_Rows_7th.txtClassCode.disabled = true;
		document.HRM_Pay_Range_Rows_7th.CmdAdd.disabled = true;
		document.HRM_Pay_Range_Rows_7th.CmdUpdate.disabled = false;
		document.HRM_Pay_Range_Rows_7th.CmdDelete.disabled = false;
		if (ProcessFlow == 'FR') {
			document.HRM_Pay_Range_Rows_7th.CmdValidate.disabled = true;
			document.HRM_Pay_Range_Rows_7th.CmdUpdate.disabled = true;
			document.HRM_Pay_Range_Rows_7th.CmdDelete.disabled = true;
		} else {
			document.HRM_Pay_Range_Rows_7th.CmdValidate.disabled = false;
			document.HRM_Pay_Range_Rows_7th.CmdUpdate.disabled = false;
			document.HRM_Pay_Range_Rows_7th.CmdDelete.disabled = false;
		}
	} else {
		alert("Process Failure");
	}

}

 function calins(e,t){
     var unicode=e.charCode? e.charCode : e.keyCode;
         if (unicode!=8 && unicode !=9 && unicode!=37 && unicode !=39 && unicode !=46  && unicode !=35 && unicode !=36 ){
             if(t.value.length==2 || t.value.length==5)
                 t.value=t.value + '/';
              if (unicode<48||unicode>57 ) 
                 return false; 
         }
 }

	  
	  
	  