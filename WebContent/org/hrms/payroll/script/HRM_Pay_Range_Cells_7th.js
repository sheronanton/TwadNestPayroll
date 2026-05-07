var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
function getTransport(){
	 var req = false;
	 try {
	       req= new ActiveXObject("Msxml2.XMLHTTP");
	 }
	 catch (e) {
	       try {
	            req = new ActiveXObject("Microsoft.XMLHTTP");
	       }
	       catch (e2) {
	            req = false;
	       }
	 }
	 if (!req && typeof XMLHttpRequest != 'undefined') {
	       req = new XMLHttpRequest();
	 }   
	 return req;
} 
 
function changepagesize() {
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("CLASS_CODE").length;
	var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}

	// alert("page size(cmbpagination)"+pagesize);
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

		var len = response.getElementsByTagName("CLASS_CODE").length;
		if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess"){
			var pageno = document.getElementById("cmbpage").value;
			var ul = 0, ll = 0;
			ul = pageno * pagesize;
			ll = ul - pagesize;

	       for ( var i = ll; i < ul; i++) {
				var CLASS_CODE = response.getElementsByTagName("CLASS_CODE")[i].firstChild.nodeValue;
				var PAY_RANGE_CODE = response.getElementsByTagName("PAY_RANGE_CODE")[i].firstChild.nodeValue;
				var CELL_VALUE = response.getElementsByTagName("CELL_VALUE")[i].firstChild.nodeValue;
				var CLASS_DESC = response.getElementsByTagName("CLASS_DESC")[i].firstChild.nodeValue;
				var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
				var tr = document.createElement("TR");
				tr.id = seq;
				var td = document.createElement("TD");
				var anc = document.createElement("A");
				if (view == "FR") {
					var tid = document.createTextNode("Validated");
					td.appendChild(tid);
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
			        sch_id.value="txtClassCode="+CLASS_CODE+"&txtPayCode="+PAY_RANGE_CODE;
			        td.appendChild(sch_id);
					tr.appendChild(td);
				}
				var td1 = document.createElement("TD");
				var tid = document.createTextNode(PAY_RANGE_CODE);
				td1.appendChild(tid);
				tr.appendChild(td1);

				var td2 = document.createElement("TD");
				var tdesc = document.createTextNode(CLASS_DESC);
				td2.appendChild(tdesc);
				tr.appendChild(td2);

				var td3 = document.createElement("TD");
				var grad = document.createTextNode(CELL_VALUE);
				td3.appendChild(grad);
				tr.appendChild(td3);
		
				tlist.appendChild(tr);
				seq++;
	  }
	}
	else{
		 var iframe=document.getElementById("tblList");
             iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}
	   document.HRM_Pay_Range_Cells_7th.CmdAdd.disabled=false;
	   document.HRM_Pay_Range_Cells_7th.CmdUpdate.disabled=true;
	   document.HRM_Pay_Range_Cells_7th.CmdDelete.disabled=true;
	   document.HRM_Pay_Range_Cells_7th.CmdValidate.disabled=true;
}
 function clearAll(){
	 var iframe=document.getElementById("tblList");
	 	iframe.innerHTML="";
     iframe.focus();
     iframe.style.visibility='hidden';
     document.getElementById("ApplicableElement").value=0;
 }
 
 function Exit(){
    self.close();
 }
 function nullCheck(){
           if((document.HRM_Pay_Range_Cells_7th.txtPayCode.value==0)){ 
                alert("Please Select Pay Range Code");
                document.HRM_Pay_Range_Cells_7th.txtPayCode.focus();
                return false;
           }
          else if(document.HRM_Pay_Range_Cells_7th.txtClassCode.value==0 ){ 
                alert("Please Select Class");
                document.HRM_Pay_Range_Cells_7th.txtClassCode.focus();
                return false;
           }
           else if(document.HRM_Pay_Range_Cells_7th.txtCellValue.value=="" ){ 
               alert("Please Enter Cell Value");
               document.HRM_Pay_Range_Cells_7th.txtCellValue.focus();
               return false;
          }
           return true;
     } 
 function setClass(){
	 document.HRM_Pay_Range_Cells_7th.txtClassCode.value=0;
 }
 function callServer(command,param)
 {
        var url="";
        var ApplicableElement=document.HRM_Pay_Range_Cells_7th.ApplicableElement.value;   
        if(command=="Get"){        
        	if(ApplicableElement!=0){   
		            url="../../../../HRM_Pay_Range_Cells_7th?command=Get&ApplicableElement="+ApplicableElement;
		            var req=getTransport();
		            req.open("GET",url,true); 
		            seq = 0;
		            req.onreadystatechange=function(){
		               viewResponse(req);
		            };   
                    req.send(null);
           }
        } 
        if(command=="Update"){        
        	var ApplicableElement=document.HRM_Pay_Range_Cells_7th.ApplicableElement.value; 
        	if(ApplicableElement!=0){
	        	var currRow = document.getElementById("tList").rows.length; 
	        	var currColumns=document.getElementById("tList").getElementsByTagName("td").length;
	        	var curhead=document.getElementById("tList").getElementsByTagName("th").length;
	        	//alert("currRow "+currRow);alert("currColumns "+currColumns);alert("curhead "+curhead);
	        	var RowName,ColumnsName,CellValue,RowValue,ColumnsValue,StartValue=0,StartValue1="",
	        	EndValue=0,EndValue1="",urlValues="&";
	        	var si="",jk=0,j=0,k=0,i=0,count=0,check=0;
        	      for(i=1;i<currRow;i++){
			        	if(check==0){
			        		RowName=document.getElementById("td"+i).value;
			        		RowValue=document.getElementById("tList").rows[i].cells.item(0).firstChild.nodeValue;
			        	   	  for ( k = 0; k < RowValue.length; k++ ) {
			        	    	if(RowValue.substring(k,k+1)!='-'){
			        	    		StartValue1+=RowValue.substring(k,k+1);
			        	    	}else{
			        	    		EndValue1=RowValue.substring(k+1,RowValue.length);
			        	    	 break;
			        	    	}
        	               }StartValue=parseInt(StartValue1);EndValue=parseInt(EndValue1);
		        		for(j=1;j<curhead;j++){
		        		try{
		        			ColumnsValue=document.getElementById("tList").rows[0].cells.item(j).firstChild.nodeValue;
		        			ColumnsName=document.getElementById("th"+j).value;
		        			CellValue=document.getElementById(RowName+ColumnsName).value;
		        			urlValues+=RowName+ColumnsName+"="+CellValue+"&";
		        			CellValue=parseInt(CellValue);
		        			if(CellValue>EndValue)
		        			{
		        			count++;check++;
		        			    alert("Pay Range Value should not Exceed "+EndValue+" for "+ColumnsValue);	
		        			    document.getElementById(RowName+ColumnsName).focus();	    
		        			    break;
		        			}
		        			else{
		        			check=0;
		        			}
        		}
        		catch(Exception){
        			
        		}
        		}StartValue1="";
        		}
        	}
        	urlValues=urlValues.substring(0, urlValues.length-1);
        	      if(count==0){
        			
        				 url="../../../../HRM_Pay_Range_Cells_7th?command=updates&ApplicableElement="+ApplicableElement+urlValues;
        				    var req=getTransport();
        		            req.open("GET",url,true); 
        		            seq = 0;
        		            req.onreadystatechange=function()
        		            {
        		            if(req.readyState==4)
        		            { 
        		               if(req.status==200)
        		               {  
        		                    var baseResponse=req.responseXML.getElementsByTagName("response")[0];
        		                    var res=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
        		                    if(res=="success")
        		                    {
        		                    	 	alert("Records Updated Successfully");
        		                    	 	//clearAll();
        		                     }
        		                    else{
        		                    	alert("Process Failed");
        		                    }
        		                 }
        		                 }
        		            };   
        		        req.send(null);
        				
        	    	}
        	    }else{
            		alert("Select Pay Element");
            		document.getElementById("ApplicableElement").focus();
            	}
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

function viewResponse(req){
	 if(req.readyState==4){ 
         if(req.status==200){ 
        	 try{        		      	
		         var iframe=document.getElementById("tblList");
			         iframe.style.visibility='visible';
			         iframe.focus();
				 if(navigator.appName.indexOf('Microsoft')!=-1)
		             iframe.innerHTML=req.responseText;
		         else
		             iframe.innerText=req.responseText;
		             iframe.innerHTML=req.responseText;
                     statusflag=true;
                     document.getElementById("CmdAdd1").disabled=false;
                
        	 }
        	 catch(err)
        	 {
        	   alert(err); 
        	 }
         }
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
