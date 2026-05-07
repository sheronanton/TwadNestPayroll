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
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="sucess")
		{
	var pageno = document.getElementById("cmbpage").value;
	var ul = 0, ll = 0;
	ul = pageno * pagesize;
	ll = ul - pagesize;
	for ( var i = ll; i < ul; i++) {
		var CLASS_CODE = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
		var PAY_RANGE_CODE = response.getElementsByTagName("CATEGORY_TYPE_ID")[i].firstChild.nodeValue;
		var CELL_VALUE = response.getElementsByTagName("CATEGORY_NAME")[i].firstChild.nodeValue;
		var CLASS_DESC = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[i].firstChild.nodeValue;
		var CATEGORY_VALUE = response.getElementsByTagName("CATEGORY_VALUE")[i].firstChild.nodeValue;
		var RESTRICTION_DESC = response.getElementsByTagName("RESTRICTION_DESC")[i].firstChild.nodeValue;
		var RESTRICTION_VAL_VIEW = response.getElementsByTagName("RESTRICTION_VAL_VIEW")[i].firstChild.nodeValue;
		var MIN_SALARY_DAYS = response.getElementsByTagName("MIN_SALARY_DAYS")[i].firstChild.nodeValue;
		var MAX_INSTALMENTS = response.getElementsByTagName("MAX_INSTALMENTS")[i].firstChild.nodeValue;
		var MIN_AMOUNT = response.getElementsByTagName("MIN_AMOUNT")[i].firstChild.nodeValue;
		var MAX_AMOUNT = response.getElementsByTagName("MAX_AMOUNT")[i].firstChild.nodeValue;
		var REMARKS = response.getElementsByTagName("REMARKS")[i].firstChild.nodeValue;
		
		var MIN_AMOUNT = response.getElementsByTagName("MIN_AMOUNT")[i].firstChild.nodeValue;
		var MAX_AMOUNT = response.getElementsByTagName("MAX_AMOUNT")[i].firstChild.nodeValue;
		var APPLICABLE_AGENCY=response.getElementsByTagName("APPLICABLE_AGENCY")[i].firstChild.nodeValue;
 		var INSTN_CATGEORY_CODE=response.getElementsByTagName("INSTN_CATGEORY_CODE")[i].firstChild.nodeValue;
 		var IS_INSTALMENT_BASED=response.getElementsByTagName("IS_INSTALMENT_BASED")[i].firstChild.nodeValue;
 		if(APPLICABLE_AGENCY=='Other')
 			APPLICABLE_AGENCY=INSTN_CATGEORY_CODE;
		if(REMARKS=='null')
			REMARKS=" ";
		if(IS_INSTALMENT_BASED=='Y')
			IS_INSTALMENT_BASED="Yes";
		else
			IS_INSTALMENT_BASED="No";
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
	        sch_id.value="&txtPayCode="+CLASS_CODE;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}
		var td1 = document.createElement("TD");
		var tid = document.createTextNode(CLASS_DESC);
		td1.appendChild(tid);
		tr.appendChild(td1);
		var td2 = document.createElement("TD");
		var tdesc = document.createTextNode(CELL_VALUE);
		td2.appendChild(tdesc);
		tr.appendChild(td2);
		var td3 = document.createElement("TD");
		var grad = document.createTextNode(CATEGORY_VALUE);
		td3.appendChild(grad);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var tid1 = document.createTextNode(RESTRICTION_DESC);
		td4.appendChild(tid1);
		tr.appendChild(td4);
		/*	var td5 = document.createElement("TD");
		var tdesc1 = document.createTextNode(RESTRICTION_VAL_VIEW);
		td5.appendChild(tdesc1);
		tr.appendChild(td5);
		var td6 = document.createElement("TD");
		var grad6 = document.createTextNode(MIN_SALARY_DAYS);
		td6.appendChild(grad6);
		tr.appendChild(td6);
		var td7 = document.createElement("TD");
		var tid7 = document.createTextNode(MAX_INSTALMENTS);
		td7.appendChild(tid7);
		tr.appendChild(td7);
		var td8 = document.createElement("TD");
		var tdesc8 = document.createTextNode(MIN_AMOUNT);
		td8.appendChild(tdesc8);
		tr.appendChild(td8);
		var td9 = document.createElement("TD");
		var grad9 = document.createTextNode(MAX_AMOUNT);
		td9.appendChild(grad9);
		tr.appendChild(td9);*/
		
		var td119 = document.createElement("TD");
		var grad119 = document.createTextNode(APPLICABLE_AGENCY);
		td119.appendChild(grad119);
		tr.appendChild(td119);
		var td211 = document.createElement("TD");
		var tdesc112 = document.createTextNode(IS_INSTALMENT_BASED);
		td211.appendChild(tdesc112);
		tr.appendChild(td211);
	/*	var td21 = document.createElement("TD");
		var tdesc12 = document.createTextNode(REMARKS);
		td21.appendChild(tdesc12);
		tr.appendChild(td21);*/
		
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
	   document.CadreForm.CmdAdd.disabled=false;
	   document.CadreForm.CmdUpdate.disabled=true;
	   document.CadreForm.CmdDelete.disabled=true;
	   document.CadreForm.CmdValidate.disabled=true;

}
 function clearAll()
 {
   document.CadreForm.txtClassCode.value=0;
   document.CadreForm.txtPayCode.value=0;
   document.CadreForm.txtPayCode.length=1;
   document.CadreForm.txtPayEleSub.value=0;
   document.CadreForm.txtPayEleType.value=0;
   document.CadreForm.txtPayEleSub.length=1;
   document.CadreForm.txtCellValue.value="";
   document.CadreForm.restrictionifany[0].checked=true;
   loadGender();
   document.CadreForm.GENDER[0].checked=true;
  //  document.CadreForm.restrictionvalueset.value="";
    document.CadreForm.minsalaryday.value="";
    document.CadreForm.maxinstallments.value="";
    document.CadreForm.minamount.value="";
    document.CadreForm.maxamount.value="";
    document.CadreForm.remark.value="";
    document.CadreForm.APPLICABLE_AGENCY[0].checked=true;
    document.CadreForm.IS_INSTALMENT_BASED[1].checked=true;
    hidd();
    document.CadreForm.txtPayEleType.disabled=false;
	document.CadreForm.txtPayEleSub.disabled=false;
   document.CadreForm.txtClassCode.disabled=false;
   document.CadreForm.txtPayCode.disabled=false;
   document.CadreForm.CmdAdd.disabled=false;
   document.CadreForm.CmdUpdate.disabled=true;
   document.CadreForm.CmdDelete.disabled=true;
   document.CadreForm.CmdValidate.disabled=true;
 }
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	 if((document.CadreForm.txtPayCode.value==0))
     { 
          alert("Please Select Pay Element Id");
          document.CadreForm.txtPayCode.focus();
          return false;
     }
    else if(document.CadreForm.txtClassCode.value==0 )
     { 
          alert("Please Select Category Type");
          document.CadreForm.txtClassCode.focus();
          return false;
     }
     else if(document.CadreForm.txtCellValue.value=="")
    { 
         alert("Please Enter Category Value");
         document.CadreForm.txtCellValue.focus();
         return false;
    }
     else if(document.CadreForm.restrictionifany[0].checked==true)
     { var cc=0;
        if(document.CadreForm.GENDER[0].checked==true )
       { 
          cc++;
       }
        else if(document.CadreForm.GENDER[1].checked==true )
        { 
            cc++;
         }
        if(cc==0){
        	alert("Please Select Gender");
            document.CadreForm.GENDER.focus();
            return false;	
        }
     }
     else if(document.CadreForm.restrictionifany[1].checked==true)
     { 
    	 try
         {
               var cc=0;
               for(var i=0;i<document.CadreForm.DESIGNATION.length;i++)
               {
            	  if(document.CadreForm.DESIGNATION[i].checked)
            		  cc++;
               }
               if(cc==0)
               { 
                    alert("Please Select Designation");
                    document.CadreForm.DESG.focus();
                    return false;
               }
         }
         catch(err)
         {
      	   alert("Please Select Designation");
      	   document.CadreForm.DESG.focus();
      	 return false;
         }
     }
 /*    else if(document.CadreForm.restrictionvalueset.value=="")
     { 
          alert("Please Enter Restriction Value Set");
          document.CadreForm.restrictionvalueset.focus();
          return false;
     }  */
     else if(document.CadreForm.minsalaryday.value=="")
     { 
          alert("Please Enter Min. Salary Day");
          document.CadreForm.minsalaryday.focus();
          return false;
     }
     else if(document.CadreForm.maxinstallments.value=="")
     { 
          alert("Please Enter Max. Installments");
          document.CadreForm.maxinstallments.focus();
          return false;
     }
     else if(document.CadreForm.minamount.value=="")
     { 
          alert("Please Enter Min. Amount");
          document.CadreForm.minamount.focus();
          return false;
     }
     else if(document.CadreForm.maxamount.value=="")
     { 
          alert("Please Enter Max. Amount");
          document.CadreForm.maxamount.focus();
          return false;
     }
     else if(document.CadreForm.APPLICABLE_AGENCY[1].checked==true)
     { 
        if(document.CadreForm.INSTN_CATGEORY_CODE.value==0 )
       { 
          alert("Please Select Institution Catgery Code");
          document.CadreForm.INSTN_CATGEORY_CODE.focus();
          return false;
       }
     }
           var end=parseInt(document.CadreForm.maxamount.value);
        	var start=parseInt(document.CadreForm.minamount.value);
        	if(start>end)
             { 
                  alert("Max. Amount should be higher than Min. Amount");
                  document.CadreForm.maxamount.focus();
                  return false;
             }
           return true;
 } 
 function setClass(){
	 document.CadreForm.txtClassCode.value=0;
 }
 function nullCheck1()
 {
	 if((document.CadreForm.txtPayCode.value==0))
     { 
          alert("Please Select Pay Element Id");
          document.CadreForm.txtPayCode.focus();
          return false;
     }
    else if(document.CadreForm.txtClassCode.value==0 )
     { 
          alert("Please Select Category Type");
          document.CadreForm.txtClassCode.focus();
          return false;
     }
     else if(document.CadreForm.txtCellValue.value=="")
    { 
         alert("Please Enter Category Value");
         document.CadreForm.txtCellValue.focus();
         return false;
    }
     else if(document.CadreForm.restrictionifany[0].checked==true)
     { var cc=0;
        if(document.CadreForm.GENDER[0].checked==true )
       { 
          cc++;
       }
        else if(document.CadreForm.GENDER[1].checked==true )
        { 
            cc++;
         }
        if(cc==0){
        	alert("Please Select Gender");
            document.CadreForm.GENDER.focus();
            return false;	
        }
     }
     else if(document.CadreForm.restrictionifany[1].checked==true)
     { 
    	 try
         {
               var cc=0;
               for(var i=0;i<document.CadreForm.DESIGNATION.length;i++)
               {
            	  if(document.CadreForm.DESIGNATION[i].checked)
            		  cc++;
               }
               if(cc==0)
               { 
                    alert("Please Select Designation");
                    document.CadreForm.DESG.focus();
                    return false;
               }
         }
         catch(err)
         {
      	   alert("Please Select Designation");
      	   document.CadreForm.DESG.focus();
      	 return false;
         }
     }
 /*    else if(document.CadreForm.restrictionvalueset.value=="")
     { 
          alert("Please Enter Restriction Value Set");
          document.CadreForm.restrictionvalueset.focus();
          return false;
     }  */
     else if(document.CadreForm.minsalaryday.value=="")
     { 
          alert("Please Enter Min. Salary Day");
          document.CadreForm.minsalaryday.focus();
          return false;
     }
     else if(document.CadreForm.maxinstallments.value=="")
     { 
          alert("Please Enter Max. Installments");
          document.CadreForm.maxinstallments.focus();
          return false;
     }
     else if(document.CadreForm.minamount.value=="")
     { 
          alert("Please Enter Min. Amount");
          document.CadreForm.minamount.focus();
          return false;
     }
     else if(document.CadreForm.maxamount.value=="")
     { 
          alert("Please Enter Max. Amount");
          document.CadreForm.maxamount.focus();
          return false;
     }
     else if(document.CadreForm.APPLICABLE_AGENCY[1].checked==true)
     { 
        if(document.CadreForm.INSTN_CATGEORY_CODE.value==0 )
       { 
          alert("Please Select Institution Catgery Code");
          document.CadreForm.INSTN_CATGEORY_CODE.focus();
          return false;
       }
     }
           var end=parseInt(document.CadreForm.maxamount.value);
        	var start=parseInt(document.CadreForm.minamount.value);
        	if(start>end)
             { 
                  alert("Max. Amount should be higher than Min. Amount");
                  document.CadreForm.maxamount.focus();
                  return false;
             }
           else{
        	   callServer('Check','null');
           }
           return true;
     } 
 function callServer(command,param)
 {     var txtPayEleType=document.CadreForm.txtPayEleType.value;
       var txtClassCode=document.CadreForm.txtClassCode.value;
       var txtPayCode=document.CadreForm.txtPayCode.value;
       var txtCellValue=document.CadreForm.txtCellValue.value;  
       var restrictionifany="";
       for(var i=0;i<document.CadreForm.restrictionifany.length; i++){
    	   if(document.CadreForm.restrictionifany[i].checked==true)
    	   {   restrictionifany=document.CadreForm.restrictionifany[i].value;
    	   break;
    	   }
       }
       if(restrictionifany=="GENDER"){
    	   for(var i=0;i<document.CadreForm.GENDER.length; i++){
        	   if(document.CadreForm.GENDER[i].checked==true)
        		   restrictionvalueset=document.CadreForm.GENDER[i].value;
           }
       }
       else if(restrictionifany=="DESIGNATION")
       {
    	   restrictionvalueset="";
       try
       {
        for(var i=0;i<document.CadreForm.DESIGNATION.length;i++)
        {
    	  if(document.CadreForm.DESIGNATION[i].checked)
    		  restrictionvalueset+=document.CadreForm.DESIGNATION[i].value+",";
        }
       }
       catch(err)
       {
    	   
       }
       restrictionvalueset=restrictionvalueset.substring(0, restrictionvalueset.length-1);
       }
       else if(restrictionifany=="PHYSICALLYCHALLENGED"){
    	   for(var i=0;i<document.CadreForm.Phy.length;i++)
           {
       	  if(document.CadreForm.Phy[i].checked)
       		  restrictionvalueset=document.CadreForm.Phy[i].value;
           }
       }
      // var restrictionvalueset=document.CadreForm.restrictionvalueset.value;
       var minsalaryday=document.CadreForm.minsalaryday.value;
       var maxinstallments=document.CadreForm.maxinstallments.value;
       var minamount=document.CadreForm.minamount.value;
       var maxamount=document.CadreForm.maxamount.value;
       var APPLICABLE_AGENCY="";
       for(var i=0;i<document.CadreForm.APPLICABLE_AGENCY.length; i++){
    	   if(document.CadreForm.APPLICABLE_AGENCY[i].checked==true)
    		   APPLICABLE_AGENCY=document.CadreForm.APPLICABLE_AGENCY[i].value;
       }
       var INSTN_CATGEORY_CODE=document.CadreForm.INSTN_CATGEORY_CODE.value;
       if(INSTN_CATGEORY_CODE==0){
    	   INSTN_CATGEORY_CODE="";   
       }
       if(APPLICABLE_AGENCY=='TWAD')
    	   INSTN_CATGEORY_CODE="";   
       var IS_INSTALMENT_BASED="";
       for(var i=0;i<document.CadreForm.IS_INSTALMENT_BASED.length; i++){
    	   if(document.CadreForm.IS_INSTALMENT_BASED[i].checked==true)
    		   IS_INSTALMENT_BASED=document.CadreForm.IS_INSTALMENT_BASED[i].value;
       }
       var remark=document.CadreForm.remark.value;
       var url="";
       if(command=="Add")
       {
    	   var flag=nullCheck1();
                    if(flag==true)
                    {
                    url="../../../../HRM_Pay_Element_Config?command=Add&txtClassCode=" + txtClassCode+"&txtPayCode=" + txtPayCode+"&txtCellValue="+txtCellValue
                    +"&restrictionifany="+restrictionifany+"&restrictionvalueset="+restrictionvalueset+"&minsalaryday="+minsalaryday+"&maxinstallments="+maxinstallments+
                    "&minamount="+minamount+"&maxamount="+maxamount+"&remark="+remark+"&APPLICABLE_AGENCY="+APPLICABLE_AGENCY+"&INSTN_CATGEORY_CODE="+INSTN_CATGEORY_CODE+"&IS_INSTALMENT_BASED="+IS_INSTALMENT_BASED;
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
                    	 url="../../../../HRM_Pay_Element_Config?command=update&txtClassCode=" + txtClassCode+"&txtPayCode=" + txtPayCode+"&txtCellValue="+txtCellValue
                    	 +"&restrictionifany="+restrictionifany+"&restrictionvalueset="+restrictionvalueset+
                    	 "&minsalaryday="+minsalaryday+"&maxinstallments="+maxinstallments+"&minamount="+minamount+
                    	 "&maxamount="+maxamount+"&remark="+remark+"&APPLICABLE_AGENCY="+APPLICABLE_AGENCY+"&INSTN_CATGEORY_CODE="+INSTN_CATGEORY_CODE+"&IS_INSTALMENT_BASED="+IS_INSTALMENT_BASED;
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
        	 url="../../../../HRM_Pay_Element_Config?command=delete&txtClassCode=" + txtClassCode+"&txtPayCode=" + txtPayCode;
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
                    	 url="../../../../HRM_Pay_Element_Config?command=validate&txtClassCode=" + txtClassCode+"&txtPayCode=" + txtPayCode+"&txtCellValue="+txtCellValue
                    	 +"&restrictionifany="+restrictionifany+"&restrictionvalueset="+restrictionvalueset+"&minsalaryday="+minsalaryday+"&maxinstallments="+maxinstallments+"&minamount="+minamount+
                    	 "&maxamount="+maxamount+"&remark="+remark+"&APPLICABLE_AGENCY="+APPLICABLE_AGENCY+"&INSTN_CATGEORY_CODE="+INSTN_CATGEORY_CODE+"&IS_INSTALMENT_BASED="+IS_INSTALMENT_BASED;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    };   
                    req.send(null);
                    }
        }
        else if(command=="SubType")
        {
                    var flag=document.CadreForm.txtPayEleType.value;
                    if(flag!=0)
                    {
                    	 url="../../../../HRM_Pay_Element_Config?command=check&txtPayEleType=" + txtPayEleType;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function()
                    	 {
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    }
                    else { 
                    	 document.CadreForm.txtPayEleType.value=0;
                    	 alert("Please Select Pay Element Type");
                         document.CadreForm.txtPayEleType.focus();
                    }
        }
        else if(command=="Check")
        {
                    var flag=document.CadreForm.txtPayCode.value;
                    if(flag!=0)
                    {
                    	 url="../../../../HRM_Pay_Element_Config?command=check&txtPayCode=" + txtPayCode;
                    	 var req=getTransport();
                    	 req.open("GET",url,true);        
                    	 req.onreadystatechange=function()
                    	 {
                    		 processResponse(req);
                    	 };   
                    	 req.send(null);
                    }
                    else { 
                    	 document.CadreForm.txtClassCode.value=0;
                    	 alert("Please Select Pay Element ID");
                         document.CadreForm.txtPayCode.focus();
                    }
        }
        else if(command=="Get")
        {            
            url="../../../../HRM_Pay_Element_Config?command=Get";
            var req=getTransport();
            req.open("GET",url,true); 
            seq = 0;
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
        }
        else if(command=="Print")
        {        
        	  var output=document.CadreForm.output.value;  
                          url="../../../../HRM_Pay_Element_Config?command=report&output="+output;
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            };   
                    req.send(null);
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
 
 function Load_SubType(){
	 document.getElementById('txtPayEleSub').length = 1;
	 var Caty=document.CadreForm.txtPayEleType.value;
	 if(Caty!=0){
	  url="../../../../HRM_Pay_Element_Config?command=SubType&txtPayEleType=" + Caty;
      var req=getTransport();
      req.open("GET",url,true);   
      req.onreadystatechange=function()
      {
    	  if(req.readyState==4)
    	     { 
    	         if(req.status==200)
    	         {
         var response=req.responseXML.getElementsByTagName("response")[0];
         var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
      	if(res=="success")
      	{
      		    var len = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID").length;
      			document.getElementById('txtPayEleSub').length = 1;
      			for ( var i =0; i <len; i++) {
      				var INSTN_ID = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_ID")[i].firstChild.nodeValue;
      				var INSTN_NAME = response.getElementsByTagName("PAY_ELEMENT_SUBTYPE_DESC")[i].firstChild.nodeValue;
		    		 var opt = document.createElement("option");
	    			 opt.setAttribute('value',INSTN_ID);
	    			 opt.innerHTML =INSTN_NAME;
	    			 document.forms["CadreForm"].elements["txtPayEleSub"].appendChild(opt);
		    	  }
    	         }
    	     }
    	     }
      };   
      req.send(null);
	 }
 }
 
 function Load_Name(){
	 document.getElementById('txtPayCode').length = 1;
	 var Caty=document.CadreForm.txtPayEleSub.value;
	 if(Caty!=0)
	 {
	  url="../../../../HRM_Pay_Element_Config?command=EleName&txtPayEleType=" + Caty;
      var req=getTransport();
      req.open("GET",url,true);   
      req.onreadystatechange=function()
      {
    	  if(req.readyState==4)
    	     { 
    	         if(req.status==200)
    	         {  
         var response=req.responseXML.getElementsByTagName("response")[0];
         var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
      	if(res=="success")
      	{
      		    var len = response.getElementsByTagName("PAY_ELEMENT_ID").length;
      			document.getElementById('txtPayCode').length = 1;
      			for ( var i =0; i <len; i++) {
      				var INSTN_BRANCH_ID = response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
      				var INSTN_BRANCH_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
		    		 var opt = document.createElement("option");
	    			 opt.setAttribute('value',INSTN_BRANCH_ID);
	    			 opt.innerHTML =INSTN_BRANCH_NAME;
	    			 document.forms["CadreForm"].elements["txtPayCode"].appendChild(opt);
		    	  }
    	         }
    	     }
    	     }
      };   
      req.send(null);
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
 			alert("Records Added Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			alert("Data already added for the particular Pay Element ID & Category Type");
 			clearAll();
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Records Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Records Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Pay Element Name Already Exist");
 			var jid=document.getElementById("txtPayCode").value;
 			 url="../../../../HRM_Pay_Element_Config?command=edit&txtPayCode="+jid;
 		     var req=getTransport();
 		      req.open("GET",url,true);        
 		      req.onreadystatechange=function()
 		      {
 		         editview(req);
 		      };  
 		      req.send(null);
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 		alert("Records Deleted Successfully");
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
 function viewDetails(id)
 {
	 var jid=document.getElementById("id"+id).value;
	 url="../../../../HRM_Pay_Element_Config?command=edit&"+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      };  
      req.send(null);
 }
 function editview(req)
 {
	 if(req.readyState==4)
     { 
         if(req.status==200)
         {  
        	 var baseResponse=req.responseXML.getElementsByTagName("response")[0];
      	   editResponse(baseResponse);
         }
     } 
 }
 function editResponse(response)
 {
	 var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
	 	if(res=="success")
	 	{     
		var RESTRICTION_DESC = response.getElementsByTagName("RESTRICTION_DESC")[0].firstChild.nodeValue;
		var RESTRICTION_VAL_VIEW = response.getElementsByTagName("RESTRICTION_VAL_VIEW")[0].firstChild.nodeValue;
		var MIN_SALARY_DAYS = response.getElementsByTagName("MIN_SALARY_DAYS")[0].firstChild.nodeValue;
		var MAX_INSTALMENTS = response.getElementsByTagName("MAX_INSTALMENTS")[0].firstChild.nodeValue;
		var MIN_AMOUNT = response.getElementsByTagName("MIN_AMOUNT")[0].firstChild.nodeValue;
		var MAX_AMOUNT = response.getElementsByTagName("MAX_AMOUNT")[0].firstChild.nodeValue;
		var REMARKS = response.getElementsByTagName("REMARKS")[0].firstChild.nodeValue;
	 		var txtClassCode=response.getElementsByTagName("CATEGORY_TYPE_ID")[0].firstChild.nodeValue;
	 		var txtPayCode=response.getElementsByTagName("PAY_ELEMENT_ID")[0].firstChild.nodeValue;
	 		var txtCellValue=response.getElementsByTagName("CATEGORY_VALUE")[0].firstChild.nodeValue;
	 		var ApplicableElement=response.getElementsByTagName("PAY_ELEMENT_NAME")[0].firstChild.nodeValue;
	 		var ProcessFlow=response.getElementsByTagName("PROCESS_FLOW_STATUS_ID")[0].firstChild.nodeValue;
	 		 if(REMARKS=='null')
	 			REMARKS="";
	 		var APPLICABLE_AGENCY=response.getElementsByTagName("APPLICABLE_AGENCY")[0].firstChild.nodeValue;
	 		var INSTN_CATGEORY_CODE=response.getElementsByTagName("INSTN_CATGEORY_CODE")[0].firstChild.nodeValue;
	 		var IS_INSTALMENT_BASED=response.getElementsByTagName("IS_INSTALMENT_BASED")[0].firstChild.nodeValue;
	 		document.CadreForm.txtClassCode.value=txtClassCode;
	 		//document.CadreForm.txtPayCode.value=txtPayCode;
	 		document.CadreForm.txtCellValue.value=txtCellValue;
	 		
	 		for(var i=0;i<document.CadreForm.restrictionifany.length;i++){
	 		if(document.CadreForm.restrictionifany[i].value==RESTRICTION_DESC)	
	 		{
	 			document.CadreForm.restrictionifany[i].checked=true;
	 		}
	 		}
	 		if(RESTRICTION_DESC=="GENDER"){
	 			loadGender();
	 			for(var i=0;i<document.CadreForm.GENDER.length;i++){
	 		 		if(document.CadreForm.GENDER[i].value==RESTRICTION_VAL_VIEW)	
	 		 		{
	 		 			document.CadreForm.GENDER[i].checked=true;
	 		 		}
	 		 		}
 			}
	 		else if(RESTRICTION_DESC=="DESIGNATION"){
	 			 var si="",jk=0,j=0;
	 			loadDesg();
	 			loadDesignation();
	 			UnselectAll();
	 			for ( j = 0; j < RESTRICTION_VAL_VIEW.length; ++j ) {
		    		 for ( jk = j; jk < RESTRICTION_VAL_VIEW.length; ++jk ) {
		    			if(RESTRICTION_VAL_VIEW.substring(jk,jk+1)!=','){
		    				 si+=RESTRICTION_VAL_VIEW.substring(jk,jk+1);		        			 
		    		 }else break;
		    		 }
		    		 for(i=0;i<document.CadreForm.DESIGNATION.length;i++)
			         {
		    			 if(document.CadreForm.DESIGNATION[i].value==si)	
		    		 	 {
			                 document.CadreForm.DESIGNATION[i].checked=true;
		    		 	 }
			         }
		    		 si="";j=jk;
		    	 }
	 		}
	 		else if(RESTRICTION_DESC=="PHYSICALLYCHALLENGED"){
	 			loadNot();
	 			for(i=0;i<document.CadreForm.Phy.length;i++)
		         {
	    			 if(document.CadreForm.Phy[i].value==RESTRICTION_VAL_VIEW)	
	    		 	 {
		                 document.CadreForm.Phy[i].checked=true;
	    		 	 }
		         }
	 			
	 		}
	 	    //document.CadreForm.restrictionvalueset.value=RESTRICTION_VAL_VIEW;
	 	    document.CadreForm.minsalaryday.value=MIN_SALARY_DAYS;
	 	    document.CadreForm.maxinstallments.value=MAX_INSTALMENTS;
	 	    document.CadreForm.minamount.value=MIN_AMOUNT;
	 	    document.CadreForm.maxamount.value=MAX_AMOUNT;
	 	   for(var i=0;i<document.CadreForm.APPLICABLE_AGENCY.length;i++){
		 		if(document.CadreForm.APPLICABLE_AGENCY[i].value==APPLICABLE_AGENCY)	
		 		{
		 			document.CadreForm.APPLICABLE_AGENCY[i].checked=true;
		 		}
		 	}
	 	   if(APPLICABLE_AGENCY=='Other'){
	 		   viss();
	 		  document.CadreForm.INSTN_CATGEORY_CODE.value=INSTN_CATGEORY_CODE;
	 	   }
	 	   else{
	 		  hidd();
	 	   }
	 	  for(var i=0;i<document.CadreForm.IS_INSTALMENT_BASED.length;i++){
		 		if(document.CadreForm.IS_INSTALMENT_BASED[i].value==IS_INSTALMENT_BASED)	
		 		{
		 			document.CadreForm.IS_INSTALMENT_BASED[i].checked=true;
		 		}
		 	}
	 	 document.CadreForm.txtPayEleType.value=response.getElementsByTagName("Pay_Element_Type_Id")[0].firstChild.nodeValue;
	 	 
	 	 document.getElementById('txtPayEleSub').length = 1;
		 var Element_Sub_Type = response.getElementsByTagName("Element_Sub_Type")[0].firstChild.nodeValue;
		 var Pay_Element_Subtype_Desc = response.getElementsByTagName("Pay_Element_Subtype_Desc")[0].firstChild.nodeValue;
		 var opt = document.createElement("option");
 			 opt.setAttribute('value',Element_Sub_Type);
 			 opt.innerHTML =Pay_Element_Subtype_Desc;
 			 document.forms["CadreForm"].elements["txtPayEleSub"].appendChild(opt);
 			document.CadreForm.txtPayEleSub.value=Element_Sub_Type;
 			
	 	 document.getElementById('txtPayCode').length = 1;
		 var PAY_ELEMENT_NAME = response.getElementsByTagName("PAY_ELEMENT_NAME")[0].firstChild.nodeValue;
		 opt = document.createElement("option");
 			 opt.setAttribute('value',txtPayCode);
 			 opt.innerHTML =PAY_ELEMENT_NAME;
 			 document.forms["CadreForm"].elements["txtPayCode"].appendChild(opt);
 			document.CadreForm.txtPayCode.value=txtPayCode;
 			 document.CadreForm.remark.value=REMARKS;
 			document.CadreForm.txtPayEleType.disabled=true;
 			document.CadreForm.txtPayEleSub.disabled=true;
	 		document.CadreForm.txtPayCode.disabled=true;
	 		document.CadreForm.CmdAdd.disabled=true;
	 	   document.CadreForm.CmdUpdate.disabled=false;
	 	   document.CadreForm.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR'){
	 		  document.CadreForm.CmdValidate.disabled=true;
	 		 document.CadreForm.CmdUpdate.disabled=true;
		 	   document.CadreForm.CmdDelete.disabled=true;
	 	   }
	 	   else{
	 		  document.CadreForm.CmdValidate.disabled=false; 
	 		 document.CadreForm.CmdUpdate.disabled=false;
		 	   document.CadreForm.CmdDelete.disabled=false;
	 	   }
	 	}
	 	else
	 	{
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
                 return false 
         }
 }
function viss(){
	var iframe=document.getElementById("CatgeryCode");
//	iframe.style.display="block";
    iframe.style.visibility='visible';
    iframe.focus();
}
	  
function hidd(){
	var iframe=document.getElementById("CatgeryCode");
	// iframe.style.display="none";
    iframe.style.visibility='hidden';

}	  

function loadDesignation(){
	var iframe=document.getElementById("diviframestatus");
	// iframe.style.display="block";
    iframe.style.visibility='visible';
    iframe.focus();
}

function MonthselectAll()
{
   if(document.CadreForm.DESIGNATION)
      {
            for(i=0;i<document.CadreForm.DESIGNATION.length;i++)
            {
                    document.CadreForm.DESIGNATION[i].checked=true;
            }
           //  regiononchange();
        }
}

function UnselectAll()
{
   if(document.CadreForm.DESIGNATION)
      {
            for(i=0;i<document.CadreForm.DESIGNATION.length;i++)
            {
                    document.CadreForm.DESIGNATION[i].checked=false;
            }
           //  regiononchange();
        }
}

function Monthclose()
{
    var iframe=document.getElementById("diviframestatus");
    iframe.style.visibility='hidden';
}
function loadGender(){
	var iframe=document.getElementById("divGender");
    iframe.style.visibility='visible';
    iframe.focus();
    
    iframe=document.getElementById("divDesignation");
    iframe.style.visibility='hidden';
    Monthclose();
    
    iframe=document.getElementById("divPhy");
    iframe.style.visibility='hidden';
}

function loadDesg(){
	var iframe=document.getElementById("divDesignation");
    iframe.style.visibility='visible';
    iframe.focus();
    
    iframe=document.getElementById("divGender");
    iframe.style.visibility='hidden';
    
    iframe=document.getElementById("divPhy");
    iframe.style.visibility='hidden';
}

function loadNot(){
	 var iframe=document.getElementById("divDesignation");
	    iframe.style.visibility='hidden';
	    Monthclose();
	    iframe=document.getElementById("divGender");
	    iframe.style.visibility='hidden';
	    
	    iframe=document.getElementById("divPhy");
	    iframe.style.visibility='visible';
}
	  