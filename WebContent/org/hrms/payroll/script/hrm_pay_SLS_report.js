var xmlhttp;var seq=0;var common="",mn,yr,v;
function Exit()
{
    window.close();
}

var winemp;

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
function clearall()
{ 
	   document.salary_details.cmbAcc_UnitCode.selectedIndex = 0;
	   document.salary_details.cmbOffice_code.selectedIndex = 0;
      
       document.salary_details.eff_month.selectedIndex = 0;
       document.getElementById('pay_bill_subgroup_id').length = 1;
       document.getElementById("pro_id").selectedIndex=0;
       document.salary_details.pay_bill_subgroup_id.selectedIndex = 0;
       document.salary_details.pay_bill_group_id.selectedIndex= 0;
}
function changegroup()
{
	document.getElementById("pay_bill_group_id").selectedIndex = 0;
	document.getElementById("pro_id").selectedIndex = 0;
	document.getElementById("group").selectedIndex = 0;
}

function type_function(type){
	if(type=='all'){
		document.getElementById("sub").style.display='none';
	}
	else{
		document.getElementById("sub").style.display='';
	}
	
}


function call(command)
{
xmlhttp=getxmlhttpObject();
if(xmlhttp==null)
{
    alert("Your borwser doesnot support AJAX");
    return;
    }   
        var office_id;
        var url="";
        if(command=="print")
        { 
                if(nullCheck())
                {
                	txtOffId=document.getElementById("txtOffId").value;
                      eff_month=document.getElementById("eff_month").value;
                      eff_year=document.getElementById("eff_year").value;
                      url="../../../../../pay_bill_details?command=print&txtOffId="+txtOffId+"&eff_month="+eff_month+"&eff_year="+eff_year;
                      xmlhttp.open("GET",url,true);
                      xmlhttp.onreadystatechange=stateChanged;
                      xmlhttp.send(null);       
        }
    }
}
function nullCheck()
{
//	if (document.salary_details.cmbAcc_UnitCode.selectedIndex == 0) {
//		alert("Select Accounting Unit Code");
//		return false;
//	}
//	else if (document.salary_details.cmbOffice_code.selectedIndex == 0) {
//		alert("Enter Accounting For Office Code");
//		return false;
//	}
	 if (document.salary_details.eff_year.value.length!=4) {
		alert("Enter Valid Year");
		return false;
	}
	else if (document.salary_details.eff_month.selectedIndex == 0) {
		alert("Select the Month");
		return false;
	}
	else if (document.salary_details.pay_bill_group_id.selectedIndex == 0) {
		alert("Select the Paybill Group");
		return false;
	}
	else if(document.getElementById("group").checked==false){
	 if (document.salary_details.pay_bill_subgroup_id.selectedIndex == 0) {
		alert("Select the Paybill Sub Group");
		return false;
	}
	 else
	 return true;
	}
	else
	{
		   //ddocument.getElementById('pop1').style.display='block';
	return true;
	}
}
function getPay_sub(){
	getPayProcess();
	var pay_bill_group_id=document.salary_details.pay_bill_group_id.value;
	var txtOffId=document.salary_details.txtOffId.value;
	document.getElementById('pay_bill_subgroup_id').length = 1;
	var  url="../../../../pay_bill_details?command=Get&paygroup=" + pay_bill_group_id+"&txtOffId="+txtOffId;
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
	     	if(res=="sucess")
	     	{
	     		    var len = response.getElementsByTagName("Pay_Bill_Subgroups").length;
	     			for ( var i =0; i <len; i++) {
	     				var INSTN_ID = response.getElementsByTagName("Pay_Bill_Subgroup_Id")[i].firstChild.nodeValue;
	     				var INSTN_NAME = response.getElementsByTagName("Pay_Bill_Sub_Group_Desc")[i].firstChild.nodeValue;
			    		 var opt = document.createElement("option");
		    			 opt.setAttribute('value',INSTN_ID);
		    			 opt.innerHTML =INSTN_NAME;
		    			 document.forms["salary_details"].elements["pay_bill_subgroup_id"].appendChild(opt);
			    	  }
	   	         }
	   	     }
	   	     }
	     };   
	     req.send(null);
}

function employee()
{
	

   
    var pro_id=document.getElementById("pro_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../pay_bill_details?command=emp&pro_id="+pro_id;
	xmlhttp.open("GET", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("pro_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>1;c--)
		   {
			   bank.removeChild(child[c]);
		   }
		if (xmlhttp.readyState == 4) {
			if (xmlhttp.status == 200) {
				 var i=0;
	 	    var responsee="";
	 	  responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
				var bank_id = responsee.getElementsByTagName("pay").length;
				if (command1 == "PAY_PROCESS_ID") {
					if (flag1 == 'success') {
						var value=responsee.getElementsByTagName("pay").length;
	                  var option=document.createElement("OPTION");
	                 for(var i=0;i<value;i++)
	                  {
	                      var id=responsee.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	                      var name=responsee.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	                      var option=document.createElement("OPTION");
	                        option.text=id+"-"+name;
	                        option.value=id;
	                        try
	                        {
	                       	 bank.add(option);
	                        }
	                        catch(errorObject)
	                        {
	                       	 bank.add(option,null);
	                        }
	                  }
					}else if(flag1 == 'notexist'){
						alert("Data Not Found");
					} else {
						alert("Failure in loading values");
					}
				} 
			}
		}
	};
	xmlhttp.send(null);


}

function getPayProcess()
{
      var syear=document.getElementById("eff_year").value;
      var smonth=document.getElementById("eff_month").value;
      var acc_off_id=document.getElementById("cmbOffice_code").value;
      var unit_code=document.getElementById("cmbAcc_UnitCode").value;
      var pay_group_id=document.getElementById("pay_bill_group_id").value;  
	
	var xmlhttp=getTransport();
	
	
	
	
	
	url = "../../../../pay_bill_details?command=process&syear="+syear+"&smonth="+smonth+"&acc_off_id="+acc_off_id+"&unit_code="+unit_code+"&pay_group_id="+pay_group_id;
	xmlhttp.open("GET", url, true);
	xmlhttp.onreadystatechange=function()
	{
		 var bank=document.getElementById("pro_id");
		  var child=bank.childNodes;
		   for(var c=child.length-1;c>1;c--)
		   {
			   bank.removeChild(child[c]);
		   }
		if (xmlhttp.readyState == 4) {
			if (xmlhttp.status == 200) {
				 var i=0;
	 	    var responsee="";
	 	  responsee = xmlhttp.responseXML.getElementsByTagName("response")[0];
				command1 = responsee.getElementsByTagName("command")[0].firstChild.nodeValue;
				flag1 = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
				var bank_id = responsee.getElementsByTagName("pay").length;
				if (command1 == "PAY_PROCESS_ID") {
					if (flag1 == 'success') {
						var value=responsee.getElementsByTagName("pay").length;
	                  var option=document.createElement("OPTION");
	                 for(var i=0;i<value;i++)
	                  {
	                      var id=responsee.getElementsByTagName("PAY_PROCESS_ID")[i].firstChild.nodeValue;
	                      var name=responsee.getElementsByTagName("PAY_PROCESS_DESC")[i].firstChild.nodeValue;
	                      var option=document.createElement("OPTION");
	                        option.text=id+"-"+name;
	                        option.value=id;
	                        try
	                        {
	                       	 bank.add(option);
	                        }
	                        catch(errorObject)
	                        {
	                       	 bank.add(option,null);
	                        }
	                  }
					}else if(flag1 == 'notexist'){
						alert("Data Not Found");
					} else {
						alert("Failure in loading values");
					}
				} 
			}
		}
	};
	xmlhttp.send(null);

}









