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
    document.FrmPaybillgroup.txtOffice_Id.disabled = true;
    document.FrmPaybillgroup.txtOffice_Id.value = rcells.item(1).firstChild.nodeValue;
    document.FrmPaybillgroup.txtOffice_name.value = rcells.item(2).firstChild.nodeValue;
  
     document.FrmPaybillgroup.txtgroupid.value = rcells.item(3).firstChild.nodeValue;
     document.FrmPaybillgroup.txtgrpdesc.value = rcells.item(4).firstChild.nodeValue;
     document.FrmPaybillgroup.txtgrpshortdesc.value = rcells.item(5).firstChild.nodeValue;
     //document.getElementById('offimg').style.display='none'; 
  
    // alert("4 value "+rcells.item(4).lastChild.value);
    document.FrmPaybillgroup.add.disabled = true;
    document.FrmPaybillgroup.update.disabled = false;
    document.FrmPaybillgroup.delete1.disabled = false;
    document.FrmPaybillgroup.validate.disabled = false;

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

function changepagesize() 
{
    pagesize = document.getElementById("cmbpagination").value;
    var len = response.getElementsByTagName("office_id").length;
    // alert("length"+len);
    var cmbpage = document.getElementById("cmbpage");

    try {
        cmbpage.innerHTML = "";
    } catch (e) {
        cmbpage.innerText = "";
    }

    // alert("page size(cmbpagination)"+pagesize);
    var i = 1;
    for (i = 1; i <= ((len / pagesize) + 1); i++) 
    {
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
function changepage()
{

    var tlist = document.getElementById("tblList");
    try {
        tlist.innerHTML = "";
    } catch (e) {
        tlist.innerText = "";
    }

    var len = response.getElementsByTagName("office_id").length;

    var pageno = document.getElementById("cmbpage").value;

    var ul = 0, ll = 0;

    ul = pageno * pagesize;
    ll = ul - pagesize;
try
{
    for ( var i = ll; i < ul; i++) 
    {

    	
        var office_id = response.getElementsByTagName("office_id")[i].firstChild.nodeValue;
        var group_id = response.getElementsByTagName("group_id")[i].firstChild.nodeValue;
         var group_desc = response.getElementsByTagName("group_desc")[i].firstChild.nodeValue;
         var group_short_desc = response.getElementsByTagName("group_short_desc")[i].firstChild.nodeValue;
        var office_name = response.getElementsByTagName("office_name")[i].firstChild.nodeValue;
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
        var tid = document.createTextNode(office_id);
        td1.appendChild(tid);
        tr.appendChild(td1);
       
         var td2 = document.createElement("TD");
         var office_name = document.createTextNode(office_name);
         td2.appendChild(office_name);
         tr.appendChild(td2);

        var td3 = document.createElement("TD");
        var tgrpid = document.createTextNode(group_id);
        td3.appendChild(tgrpid);
         tr.appendChild(td3);

       
         var td4 = document.createElement("TD");
         var groupdes = document.createTextNode(group_desc);
         td4.appendChild(groupdes);
          tr.appendChild(td4);
          
          var td5 = document.createElement("TD");
          var groupshortdes = document.createTextNode(group_short_desc);
          td5.appendChild(groupshortdes);
           tr.appendChild(td5);
         
           
        tlist.appendChild(tr);

        seq++;
    }
}
catch(err)
{
    // err
}

   // document.FrmPaybillgroup.txtgrpdesc.focus();
    document.FrmPaybillgroup.update.disabled = true;
    document.FrmPaybillgroup.delete1.disabled = true;
    document.FrmPaybillgroup.validate.disabled = true;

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
                /*else 
                {

                    document.getElementById("txtOffice_Id").value = "";
                    document.getElementById("txtOffice_name").value = "";
                    alert("Failure in loading values");
                }*/

            }
            else if (command == "loadname") 
            {
            	 
                if (flag == 'success') 
                {
                	
                    var office_n = response.getElementsByTagName("office_name")[0].firstChild.nodeValue;
                    document.getElementById("txtOffice_name").value = office_n;

                }

            }
            else if (command == "Add") 
            {
                if (flag == 'success')
                {
                    
                    changepage();

                    document.FrmPaybillgroup.update.disabled = true;
                    document.FrmPaybillgroup.delete1.disabled = true;
                    alert("Added Successfully");
                    window.location.reload(true);
                    clear1();

                } 
                /*else if (flag == 'same')
                {
                    alert("Record Already Exists");
                    clear1();
                }*/
               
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
                    changepage();
                    alert("Update Successfully");
                    window.location.reload(true);
                    document.FrmPaybillgroup.update.disabled = true;
                    document.FrmPaybillgroup.delete1.disabled = true;

                    document.FrmPaybillgroup.txtOffice_Id.disabled = false;
                    document.FrmPaybillgroup.validate.disabled = true;
                    clear1();

                } else
                    alert("Failure in Update");
            } 
            else if (command == "Delete") 
            {
                if (flag == 'success') 
                {

                    changepage();

                    document.FrmPaybillgroup.txtOffice_Id.disabled = false;
                    document.FrmPaybillgroup.validate.disabled = true;
                    alert("Deleted Successfully");
                    window.location.reload(true);
                    clear1();
                    document.FrmPaybillgroup.update.disabled = true;
                    document.FrmPaybillgroup.delete1.disabled = true;
                    document.FrmPaybillgroup.add.disabled = false;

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

                    changepage();

                    document.FrmPaybillgroup.txtOffice_Id.disabled = false;
                    document.FrmPaybillgroup.validate.disabled = true;

                    alert("validated Successfully");
                    window.location.reload(true);

                    clear1();
                    document.FrmPaybillgroup.update.disabled = true;
                    document.FrmPaybillgroup.delete1.disabled = true;
                    document.FrmPaybillgroup.add.disabled = false;

                } 
                else 
                {
                    alert("Validation Failure");
                }

            } 
            else if (command == "print") 
            {

                if (flag == 'success') 
                {

                    alert("Report  Successfully Generated");

                } else 
                {
                    alert("Sorry! Report Generation Failure ");
                }

            }

        }
    }

}
function clear1() 
{
   
       
    //document.FrmPaybillgroup.txtgroupid.value = "";
    document.FrmPaybillgroup.txtgrpdesc.value = "";
    document.FrmPaybillgroup.txtgrpshortdesc.value = "";
    
 
    document.FrmPaybillgroup.add.disabled = false;
    document.FrmPaybillgroup.update.disabled = true;
    document.FrmPaybillgroup.delete1.disabled = true;
    document.FrmPaybillgroup.validate.disabled = true;
  
    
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
        
        
            office_Id = document.getElementById("txtOffice_Id").value;
            //alert("office_id="+office_Id);
            groupid = document.getElementById("txtgroupid").value;
            group_desc= document.getElementById("txtgrpdesc").value;
            group_short_desc= document.getElementById("txtgrpshortdesc").value;
            ac_unit =document.getElementById("ac_unit").value;
            if(nullCheck())
            {
            	
            url = "../../../../Paybill_group_details_serv?command=Add&office_Id="+office_Id+"&group_desc="+group_desc+"&group_short_desc="+group_short_desc+"&group_id="+groupid+"&ac_unit="+ac_unit;
             
            xmlhttp.open("GET", url, true);
            xmlhttp.onreadystatechange = stateChanged;
            xmlhttp.send(null);
            
            }
    } 
    else if (command == "Update") 
    {

    	office_Id = document.getElementById("txtOffice_Id").value;
        groupid = document.getElementById("txtgroupid").value;
        group_desc= document.getElementById("txtgrpdesc").value;
        group_short_desc= document.getElementById("txtgrpshortdesc").value;    
        if(nullCheck())
        {
        url = "../../../../Paybill_group_details_serv?command=Update&office_Id="+office_Id+"&groupid="+groupid+"&group_desc="+group_desc+"&group_short_desc="+group_short_desc;
            xmlhttp.open("GET", url, true);
            xmlhttp.onreadystatechange = stateChanged;
            xmlhttp.send(null);
        }

    }
    else if (command == "loadname") 
    {
         
    	//alert("under here");
         txtOffice_Id = document.getElementById("txtOffice_Id").value;       
         url = "../../../../Paybill_group_details_serv?command=loadname&txtOffice_Id="+ txtOffice_Id;
            //alert(url);
            xmlhttp.open("GET", url, true);
            xmlhttp.onreadystatechange = stateChanged;
            xmlhttp.send(null);
       

    }
    else if (command == "Delete") 
    {
        txtOffice_Id = document.getElementById("txtOffice_Id").value;
        groupid = document.getElementById("txtgroupid").value;
        url = "../../../../Paybill_group_details_serv?command=Delete&groupid="+ groupid+"&office_Id="+txtOffice_Id;

        xmlhttp.open("GET", url, true);

        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    }

    else if (command == "get") 
    {
     // alert("get inside");
    	var txtOffice_Id=document.getElementById("txtOffice_Id").value;
        document.FrmPaybillgroup.txtgroupid.focus();
        url = "../../../../Paybill_group_details_serv?command=get&txtOffice_Id="+txtOffice_Id;
      //alert("url="+url); 
        xmlhttp.open("GET", url, true);
        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);
    } 
    else if (command == "validate") 
    {
        txtOffice_Id = document.getElementById("txtOffice_Id").value;
        //office_Id = document.getElementById("txtOffice_Id").value;
        groupid = document.getElementById("txtgroupid").value;
        group_desc= document.getElementById("txtgrpdesc").value;
        group_short_desc= document.getElementById("txtgrpshortdesc").value;

        url = "../../../../Paybill_group_details_serv?command=validate&groupid="
                + groupid+"&office_Id="+txtOffice_Id;

        xmlhttp.open("GET", url, true);

        xmlhttp.onreadystatechange = stateChanged;
        xmlhttp.send(null);

    } 
    
    else if (command == "print") 
    {

        var cmbReportType = document.getElementById("cmbReportType").value;
        
        document.FrmPaybillgroup.action = "../../../../Paybill_group_details_report?type="+ cmbReportType;
        document.FrmPaybillgroup.method = "POST";
        document.FrmPaybillgroup.submit();
        return true;

    }

}


function nullCheck()
{
	
        
         /* if(document.FrmPaybillgroup.txtgroupid.value=="" )
          { 
               alert("Please Enter the Pay Bill Main group ID");
               document.FrmPaybillsubgroup.txtgroupid.focus();
               return false;
          }*/
           if(document.FrmPaybillgroup.txtgrpdesc.value=="" )
         { 
              alert("Please Enter the Pay Bill Main group Description");
              document.FrmPaybillsubgroup.txtgrpdesc.focus();
              return false;
         }
  
         else if(document.FrmPaybillgroup.txtgrpshortdesc.value=="" )
            { 
                 alert("Please Enter the Pay Bill group Short Description");
                 document.FrmPaybillsubgroup.txtgrpshortdesc.focus();
                 return false;
            }
           
             return true;
 } 