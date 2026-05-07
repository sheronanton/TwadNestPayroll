var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;

function loadvalue(empid) 
{
    common = empid;
    var emp_id = document.getElementById(empid);
    var rcells = emp_id.cells;
   
    document.FrmPaybillsubgroup.paybillgroupid.value = rcells.item(1).firstChild.nodeValue;
    document.FrmPaybillsubgroup.txtsubgrpid.value = rcells.item(2).firstChild.nodeValue;
  
     document.FrmPaybillsubgroup.txtsubgrpdesc.value = rcells.item(3).firstChild.nodeValue;
     document.FrmPaybillsubgroup.txtsubgrpshortdesc.value = rcells.item(4).firstChild.nodeValue;
     document.FrmPaybillsubgroup.order_seq_no.value = rcells.item(5).firstChild.nodeValue;
     
     document.FrmPaybillsubgroup.txtsubgrpid.disabled=true;
    document.FrmPaybillsubgroup.add.disabled = true;
    document.FrmPaybillsubgroup.update.disabled = false;
    document.FrmPaybillsubgroup.delete1.disabled = false;
    document.FrmPaybillsubgroup.validate.disabled = false;

}
function isNumberKey(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode
   if ((charCode > 47 && charCode < 58)||(charCode ==45)||(charCode ==8))
          {               
              return true;
          }
    else
    {
          alert("Enter Only Numbers");
          return false;
    }
}
function getxmlhttpObject() 
{
    var req = false;
    try 
    {
        req = new ActiveXObject("Msxml2.XMLHTTP");
    } catch (e) 
    {
        try 
        {
            req = new ActiveXObject("Microsoft.XMLHTTP");
        } catch (e2) 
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

function changepagesize() 
{
    pagesize = document.getElementById("cmbpagination").value;
    var len = response.getElementsByTagName("PAY_BILL_GROUP_ID").length;
    // alert("length"+len);
    var cmbpage = document.getElementById("cmbpage");

    try {
        cmbpage.innerHTML = "";
    } catch (e) {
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

    var tlist = document.getElementById("tblList");
    try {
        tlist.innerHTML = "";
    } catch (e) {
        tlist.innerText = "";
    }

    var len = response.getElementsByTagName("PAY_BILL_GROUP_ID").length;

    var pageno = document.getElementById("cmbpage").value;

    var ul = 0, ll = 0;

    ul = pageno * pagesize;
    ll = ul - pagesize;
try
{
    for ( var i = ll; i < ul; i++) 
    {

    	
         var PAY_BILL_GROUP_ID = response.getElementsByTagName("PAY_BILL_GROUP_ID")[i].firstChild.nodeValue;
         var txtsubgrpid = response.getElementsByTagName("txtsubgrpid")[i].firstChild.nodeValue;
         var txtsubgrpdesc = response.getElementsByTagName("txtsubgrpdesc")[i].firstChild.nodeValue;
         var txtsubgrpshortdesc = response.getElementsByTagName("txtsubgrpshortdesc")[i].firstChild.nodeValue;
         var ORDER_SEQ_NO = response.getElementsByTagName("ORDER_SEQ_NO")[i].firstChild.nodeValue;
         var view = response.getElementsByTagName("vali")[i].firstChild.nodeValue;

        var tr = document.createElement("TR");
        tr.id = seq;
        var td = document.createElement("TD");
        var anc = document.createElement("A");

        if (view == "DISABLE")
        {
            var am = document.createTextNode("Validated");
            td.appendChild(am);
            td.style.color ='green';
			td.align='center';
            tr.appendChild(td);
        } else if (view == "ENABLE")
        {

            var url = "javascript:loadvalue('" + seq + "')";
            anc.href = url;
            var edit = document.createTextNode("Edit");
            anc.appendChild(edit);
            td.appendChild(anc);
            tr.appendChild(td);
        }

        var td1 = document.createElement("TD");
        var tid = document.createTextNode(PAY_BILL_GROUP_ID);
        td1.appendChild(tid);
        tr.appendChild(td1);
       
        

        var td3 = document.createElement("TD");
        var txtsubgrpid = document.createTextNode(txtsubgrpid);
        td3.appendChild(txtsubgrpid);
         tr.appendChild(td3);

       
         var td4 = document.createElement("TD");
         var txtsubgrpdesc = document.createTextNode(txtsubgrpdesc);
          td4.appendChild(txtsubgrpdesc);
          tr.appendChild(td4);
          
          var td5 = document.createElement("TD");
          var txtsubgrpshortdesc = document.createTextNode(txtsubgrpshortdesc);
          td5.appendChild(txtsubgrpshortdesc);
           tr.appendChild(td5);
           var td5 = document.createElement("TD");
           var txtsubgrpshortdesc = document.createTextNode(ORDER_SEQ_NO);
           td5.appendChild(txtsubgrpshortdesc);
            tr.appendChild(td5);
           
           
        tlist.appendChild(tr);

        seq++;
    }
}
catch(err)
{
    // err
}

    document.FrmPaybillsubgroup.txtsubgrpid.focus();
    document.FrmPaybillsubgroup.update.disabled = true;
    document.FrmPaybillsubgroup.delete1.disabled = true;
    document.FrmPaybillsubgroup.validate.disabled = true;

}
function stateChanged() 
{
 
	
    if (xmlhttp.readyState == 4) 
    {
        if (xmlhttp.status == 200) 
        {
            response = xmlhttp.responseXML.getElementsByTagName("response")[0];
            command = response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag = response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            if (command == "get") 
            {
                if (flag == 'success')
                {
                	
                    changepagesize();
                   
                    changepage();

                } 
              
            }
       
            else if (command == "Add") 
            {
                if (flag == 'success')
                {
                	
                	
                    
                    document.FrmPaybillsubgroup.update.disabled = true;
                    document.FrmPaybillsubgroup.delete1.disabled = true;
                    alert("Record Added Successfully");                                     
                    call('get');
                    //changepage();
                    clear1();

                } 
              
                else
                {
                    alert("Record not Saved");
                    clear1();
                }

            } 
            else if (command == "Update") 
            {
                if (flag == 'success') 
                {
                   
                    alert("Record Updated  Successfully");
                    call('get');
                    //changepage();
                    clear1();
                    document.FrmPaybillsubgroup.update.disabled = true;
                    document.FrmPaybillsubgroup.delete1.disabled = true;
                    document.FrmPaybillsubgroup.validate.disabled = true;
                    

                } 
                else
                    alert("Failure in Update");
            } 
            else if (command == "Delete") 
            {
                if (flag == 'success') 
                {

                    
                    alert("Record Deleted Successfully");  
                    call('get');
                    //changepage();
                    clear1();
                    document.FrmPaybillsubgroup.validate.disabled = true;                   
                    document.FrmPaybillsubgroup.update.disabled = true;
                    document.FrmPaybillsubgroup.delete1.disabled = true;
                    document.FrmPaybillsubgroup.add.disabled = false;

                } 
                else 
                {
                    alert("Not success in Delete");
                }

            } 
            else if (command == "validate") 
            {

                if (flag == 'success') 
                {

                 
                    document.FrmPaybillsubgroup.validate.disabled = true;
                    alert("Record validated Successfully");
                    call('get');
                    //changepage();
                    clear1();
                    
                    document.FrmPaybillsubgroup.update.disabled = true;
                    document.FrmPaybillsubgroup.delete1.disabled = true;
                    document.FrmPaybillsubgroup.add.disabled = false;

                } 
                else 
                {
                    alert("Validation Failure");
                }

            } 
          

        }
    }

}
function clear1() 
{   
	

    
    document.getElementById("paybillgroupid").options[0].selected='---Select Pay Bill---';
    document.FrmPaybillsubgroup.txtsubgrpid.value = "";
    document.FrmPaybillsubgroup.txtsubgrpdesc.value = "";
    document.FrmPaybillsubgroup.txtsubgrpshortdesc.value = "";
    document.FrmPaybillsubgroup.order_seq_no.value="";
    document.FrmPaybillsubgroup.txtsubgrpid.disabled=false;
    document.FrmPaybillsubgroup.add.disabled = false;
    document.FrmPaybillsubgroup.update.disabled = true;
    document.FrmPaybillsubgroup.delete1.disabled = true;
    document.FrmPaybillsubgroup.validate.disabled = true;
   
}

function clearall() 
{   
	

    
    document.getElementById("paybillgroupid").options[0].selected='---Select Pay Bill---';
    document.FrmPaybillsubgroup.txtsubgrpid.value = "";
    document.FrmPaybillsubgroup.txtsubgrpdesc.value = "";
    document.FrmPaybillsubgroup.txtsubgrpshortdesc.value = "";
    
    var tlist = document.getElementById("tblList");
    try 
    {
        tlist.innerHTML = "";
    } 
    catch (e) 
    {
        tlist.innerText = "";
    }
 
  
    document.FrmPaybillsubgroup.add.disabled = false;
    document.FrmPaybillsubgroup.update.disabled = true;
    document.FrmPaybillsubgroup.delete1.disabled = true;
    document.FrmPaybillsubgroup.validate.disabled = true;
   
}



function call(command) 
{

    xmlhttp = getxmlhttpObject();
    if (xmlhttp == null) 
    {
        alert("Your borwser doesnot support AJAX");
        return;
    }
    var txtOffice_Id = 0;
    var url = "";
    if (command == "Add") 
    {
    	
        	
    		txtOffice_Id = document.getElementById("txtOffice_Id").value;
            //alert("office_id="+office_Id);
        	ac_unit=document.getElementById("ac_unit").value;
            paybillgroupid = document.getElementById("paybillgroupid").value;
            txtsubgrpid= document.getElementById("txtsubgrpid").value;
            txtsubgrpdesc= document.getElementById("txtsubgrpdesc").value;
            txtsubgrpshortdesc= document.getElementById("txtsubgrpshortdesc").value;
            order_seq_no=document.getElementById("order_seq_no").value;
            if(order_seq_no=="")
            	order_seq_no=0;
            if(nullCheck())
        	{
            url = "../../../../Hrm_PayBill_SubGroup_serv?command=Add&txtOffice_Id="+txtOffice_Id+"&ac_unit="+ac_unit+"&paybillgroupid="+paybillgroupid+"&txtsubgrpid="+txtsubgrpid+"&txtsubgrpdesc="+txtsubgrpdesc+"&txtsubgrpshortdesc="+txtsubgrpshortdesc+"&order_seq_no="+order_seq_no;
      
           // alert("add url is"+url);
     
            xmlhttp.open("GET", url, true);
            xmlhttp.onreadystatechange = stateChanged;
            xmlhttp.send(null);
            }
    } 
    else if (command == "Update") 
    {
    	
    	
    	txtOffice_Id = document.getElementById("txtOffice_Id").value;
    	ac_unit=document.getElementById("ac_unit").value;
        paybillgroupid = document.getElementById("paybillgroupid").value;
        txtsubgrpid= document.getElementById("txtsubgrpid").value;
        txtsubgrpdesc= document.getElementById("txtsubgrpdesc").value;
        txtsubgrpshortdesc= document.getElementById("txtsubgrpshortdesc").value;
        order_seq_no=document.getElementById("order_seq_no").value;
        if(order_seq_no=="")
        	order_seq_no=0;
        if(nullCheck())
    	{

        
            url = "../../../../Hrm_PayBill_SubGroup_serv?command=Update&txtOffice_Id="+txtOffice_Id+"&ac_unit="+ac_unit+"&paybillgroupid="+paybillgroupid+"&txtsubgrpid="+txtsubgrpid+"&txtsubgrpdesc="+txtsubgrpdesc+"&txtsubgrpshortdesc="+txtsubgrpshortdesc+"&order_seq_no="+order_seq_no;
   
            xmlhttp.open("GET", url, true);           
            xmlhttp.onreadystatechange = stateChanged;
            xmlhttp.send(null);
    	}

    }

    else if (command == "Delete") 
    {
    	ac_unit=document.getElementById("ac_unit").value;
    	 paybillgroupid = document.getElementById("paybillgroupid").value;
    	 txtsubgrpid= document.getElementById("txtsubgrpid").value;
    	 
        url = "../../../../Hrm_PayBill_SubGroup_serv?command=Delete&paybillgroupid="+ paybillgroupid+"&txtsubgrpid="+txtsubgrpid+"&ac_unit="+ac_unit;
        //alert("url="+url);
        

        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    }

    else if (command == "get") 
    {
    	var txtOffice_Id=document.getElementById("txtOffice_Id").value;
    	paybillgroupid = document.getElementById("paybillgroupid").value;
        url = "../../../../Hrm_PayBill_SubGroup_serv?command=get&paybillgroupid="+paybillgroupid+"&txtOffice_Id="+txtOffice_Id;
       // alert(url);
        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    } 
    else if (command == "validate") 
    {
    
        txtOffice_Id = document.getElementById("txtOffice_Id").value;
        ac_unit=document.getElementById("ac_unit").value;
        paybillgroupid = document.getElementById("paybillgroupid").value;
        txtsubgrpid= document.getElementById("txtsubgrpid").value;
        txtsubgrpdesc= document.getElementById("txtsubgrpdesc").value;
        txtsubgrpshortdesc= document.getElementById("txtsubgrpshortdesc").value;

        url = "../../../../Hrm_PayBill_SubGroup_serv?command=validate&txtOffice_Id="+txtOffice_Id+"&ac_unit="+ac_unit+"&paybillgroupid="+paybillgroupid+"&txtsubgrpid="+txtsubgrpid+"&txtsubgrpdesc="+txtsubgrpdesc+"&txtsubgrpshortdesc="+txtsubgrpshortdesc;

        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);

    } 
    
    else if (command == "print") 
    {

        var cmbReportType = document.getElementById("cmbReportType").value;

        document.FrmPaybillsubgroup.action = "../../../../Paybill_subgroup_details_report?type="+ cmbReportType;
        document.FrmPaybillsubgroup.method = "POST";
        document.FrmPaybillsubgroup.submit();
        return true;

    }
}


function nullCheck()
{
	
          if((document.FrmPaybillsubgroup.paybillgroupid.value==0))
          { 
               alert("Please Select the Pay bill Main group ID");
               document.FrmPaybillsubgroup.paybillgroupid.focus();
               return false;
          }
         else if(document.FrmPaybillsubgroup.txtsubgrpid.value=="" )
          { 
               alert("Please Enter the Pay Bill sub group ID");
               document.FrmPaybillsubgroup.txtsubgrpid.focus();
               return false;
          }
          else if(document.FrmPaybillsubgroup.txtsubgrpdesc.value=="" )
         { 
              alert("Please Enter the Pay Bill sub group Description");
              document.FrmPaybillsubgroup.txtsubgrpdesc.focus();
              return false;
         }
  
         else if(document.FrmPaybillsubgroup.txtsubgrpshortdesc.value=="" )
            { 
                 alert("Please Enter the Pay Bill short sub group Description");
                 document.FrmPaybillsubgroup.txtsubgrpshortdesc.focus();
                 return false;
            }
           
             return true;
 } 


