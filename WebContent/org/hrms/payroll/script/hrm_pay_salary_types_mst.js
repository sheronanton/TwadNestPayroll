
var seq=0;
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
 
 function clearAll()
 {
	
   document.SalaryForm.SALARY_TYPE_CODE.value="";
   document.SalaryForm.SALARY_TYPE_DESC.value="";
   document.SalaryForm.SALARY_TYPE_SHORT_DESC.value="";
  

   document.SalaryForm.CmdAdd.disabled=false;
   document.SalaryForm.CmdUpdate.disabled=true;
   document.SalaryForm.CmdDelete.disabled=true;
   document.SalaryForm.CmdValidate.disabled=true;
   
  
 }
 
 function Exit()
 {
    self.close();
 }
 function changepagesize() {
		
		pagesize = document.getElementById("cmbpagination").value;
		var len = response.getElementsByTagName("SALARY_TYPE_CODE").length;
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

		var len = response.getElementsByTagName("SALARY_TYPE_CODE").length;
	//	alert(response.getElementsByTagName("flag")[0].firstChild.nodeValue);
		if(response.getElementsByTagName("flag")[0].firstChild.nodeValue=="success")
			{
		var pageno = document.getElementById("cmbpage").value;
	//alert("pageno");
		var ul = 0, ll = 0;

		ul = pageno * pagesize;
		ll = ul - pagesize;
//alert("ll"+ll+"ul"+ul);
		for ( var i = ll; i < ul; i++) {
			
			var SALARY_TYPE_CODE = response.getElementsByTagName("salarycode")[i].firstChild.nodeValue;
			var SALARY_TYPE_DESC = response.getElementsByTagName("salarydesc")[i].firstChild.nodeValue;
			var SALARY_TYPE_SHORT_DESC = response.getElementsByTagName("salary_shortdesc")[i].firstChild.nodeValue;
			var view = response.getElementsByTagName("process_flow_id")[i].firstChild.nodeValue;

			var tr = document.createElement("TR");
			tr.id = seq;
			var td = document.createElement("TD");
			var anc = document.createElement("A");
			
			if (view == "FR") {
				var edit = document.createTextNode("Validated");
				td.appendChild(edit);
				td.style.color ='green';
				td.align='center';
				tr.appendChild(td);
			} else {
             
				var url = "javascript:loadValuesFromTable('" + seq + "')";
				anc.href = url;
				var edit = document.createTextNode("Edit");
				anc.appendChild(edit);
				td.appendChild(anc);
				var sch_id=document.createElement("TEXT");
		        sch_id.type="hidden";
		        sch_id.name="name"+seq;
		        sch_id.id="id"+seq;
		        sch_id.value="SALARY_TYPE_CODE="+SALARY_TYPE_CODE;
		        td.appendChild(sch_id);
				tr.appendChild(td);
			}

			var td1 = document.createElement("TD");
			var tid = document.createTextNode(SALARY_TYPE_CODE);
			td1.appendChild(tid);
			tr.appendChild(td1);

			var td2 = document.createElement("TD");
			var tdesc = document.createTextNode(SALARY_TYPE_DESC);
			td2.appendChild(tdesc);
			tr.appendChild(td2);

			var td3 = document.createElement("TD");
			var grad = document.createTextNode(SALARY_TYPE_SHORT_DESC);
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
	             iframe.innerText="There is No Date to Display";
	         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
		}
		   document.SalaryForm.CmdAdd.disabled=false;
		   document.SalaryForm.CmdUpdate.disabled=true;
		   document.SalaryForm.CmdDelete.disabled=true;
		   document.SalaryForm.CmdValidate.disabled=true;

	}

  function loadValuesFromTable(rid)
    {      
          var r=document.getElementById(rid); 
          var rcells=r.cells;
          var tbody=document.getElementById("tblList");
          var table=document.getElementById("Existing");
          
          document.SalaryForm.SALARY_TYPE_CODE.value=rcells.item(1).firstChild.nodeValue;
          document.SalaryForm.SALARY_TYPE_DESC.value=rcells.item(2).firstChild.nodeValue;
          document.SalaryForm.SALARY_TYPE_SHORT_DESC.value=rcells.item(3).firstChild.nodeValue;
    
         
          document.SalaryForm.CmdAdd.disabled=true;
        document.SalaryForm.CmdUpdate.disabled=false;
        document.SalaryForm.CmdDelete.disabled=false;
        document.SalaryForm.CmdValidate.disabled=false;
          document.SalaryForm.CmdDelete.focus();
      
    }
    
    
     function nullCheck()
        {     
    	  
         if((document.SalaryForm.SALARY_TYPE_CODE.value=="") || (document.SalaryForm.SALARY_TYPE_CODE.value<=0))
         { 
              alert("Please Enter the Salary type code");
              document.SalaryForm.SALARY_TYPE_CODE.focus();
              return false;
         }
                  
                  if((document.SalaryForm.SALARY_TYPE_DESC.value=="") || (document.SalaryForm.SALARY_TYPE_DESC.value<=0))
                  { 
                       alert("Please Enter the Salary type desc");
                       document.SalaryForm.SALARY_TYPE_DESC.focus();
                       return false;
                  }
                 else if((document.SalaryForm.SALARY_TYPE_SHORT_DESC.value=="") || (document.SalaryForm.SALARY_TYPE_SHORT_DESC.value<=0))
                  { 
                       alert("Please Enter the salary type short desc");
                       document.SalaryForm.SALARY_TYPE_SHORT_DESC.focus();
                       return false;
                  }
               
                  return true;
            } 
            
            
            
            
            
            
            
            
 function callServer(command,param)
 {
	  
       var salarycode=document.SalaryForm.SALARY_TYPE_CODE.value;
      
       var salarydesc=document.SalaryForm.SALARY_TYPE_DESC.value;
       var salary_shortdesc=document.SalaryForm.SALARY_TYPE_SHORT_DESC.value;
      
       
        var url="";
        
       
       if(command=="Add")
        {      
    	   //alert("add");
    	   var flag=nullCheck();
                    if(flag==true)
                    {
                    url="../../../../hrm_pay_salary_mst.av?command=Add&salarydesc=" + salarydesc+"&salary_shortdesc=" + salary_shortdesc+"&salarycode="+salarycode;
                  //  alert(url);
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    } ;  
                    req.send(null);
                    }
                   
                    
        }
        else if(command=="Update")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    url="../../../../hrm_pay_salary_mst.av?command=Update&salarycode="+salarycode+"&salarydesc="+salarydesc+"&salary_shortdesc=" + salary_shortdesc;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    } ;  
                    req.send(null);
                    }

        }
        
        else if(command=="Delete")
        {  
                    url="../../../../hrm_pay_salary_mst.av?command=Delete&salarycode="+salarycode;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }  ; 
                    req.send(null);
        }
        else if(command=="Get")
        {               
                          url="../../../../hrm_pay_salary_mst.av?command=Get";
                         var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
            	viewResponse(req);
            };   
                    req.send(null);
        }
        else if(command=="Validate")
        {               
            url="../../../../hrm_pay_salary_mst.av?command=Validate&salarycode="+salarycode;
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               processResponse(req);
            };   
                    req.send(null);
        }else if (command == "print") {
   
    		var cmbReportType = document.getElementById("cmbReportType").value;
    		

    		document.SalaryForm.action = "../../../../salary_master_report?type="+cmbReportType;
    		document.SalaryForm.method = "POST";
    		document.SalaryForm.submit();
    		return true;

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
	 
	var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
	if(res=="success")
	{
		if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Add")
		{
			
			alert("Records Added Successfully");
			
			clearAll();
			callServer('Get','null');
		}
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Notadded")
		{
			
			alert("Data already added ");
			
			clearAll();
			
		}
		
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Update")
		{
			alert("Records Updated Successfully");
			clearAll();
			callServer('Get','null');
		}
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Validate")
		{
			alert("Records Validated Successfully");
			clearAll();
			callServer('Get','null');
		}
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="existing")
		{
			alert("Data already added ");
			document.CadreForm.txtClassCode.value=0;
			document.CadreForm.txtPayCode.value=0;
			//callServer('Get','null');
		}
		else if(response.getElementsByTagName("command")[0].firstChild.nodeValue=="Delete")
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

