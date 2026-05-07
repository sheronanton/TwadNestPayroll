//alert('specific report');
//alert( __pagination);
var __pagination=10,_Service_Period_Beg_Year=1966;
  var items1;
    var items2;
    var items3;
    var items4;
    var items5;
    var items6;
    
    var items7;
    var items8;
    var items9;
    var items10;
    var items11;
    var items12;
    var totalblock=0;
    
    var checkbox=new Array();
    var empid=new Array();
    var empname=new Array();
    var desig=new Array();
    var noEL=new Array();
    var remark=new Array();
    var VERIFIED_DATE=new Array();
    var UPTO_240=new Array();
    var OVER_240=new Array();
    var NET_UPTO_240=new Array();
    var NET_OVER_240=new Array();
    var REASON=new Array();
    var flag, command, response = "";
    var winemp = null;
    var winemp1 = null;
    var xmlHttp1 = null, xmlHttpobj = null, xmlHttpreq = null, xmlHttp = null;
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

function loadTable(emp,empnames,desg,status)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
   
                          i=0;
                          var tbody=document.getElementById("tb");
                          try{tbody.innerHTML="";}
                          catch(e) {tbody.innerText="";}
                          s=0;
                          items1=new Array();
                           items2=new Array();
                           items3=new Array();
                          items4=new Array();
                          items5=new Array();
                           i=checkbox.length;
                                    var items=new Array();
                                    items1[i]=emp;
                                    items2[i]=empnames;
                                    items3[i]=desg;
                                    items4[i]=status;
                                    items5[i]=false;
                                    // For adding values to existing array
                                    checkbox.splice(checkbox.length,0,false);
                                    empid.splice(checkbox.length,0,emp);
                                    empname.splice(checkbox.length,0,empnames);
                                    desig.splice(checkbox.length,0,desg);
                                    noEL.splice(checkbox.length,0,status);
                            totalblock=0;
                            document.getElementById('newno').value=0;
                            //alert(parseInt(items1.length/__pagination));
                            if(checkbox.length>0)
                            {
                                    totalblock=parseInt(checkbox.length/__pagination);
                                    if(checkbox.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                                    var cmbpage=document.getElementById("cmbpage");
                                  try{ cmbpage.innerHTML="";
                                  }catch(e){
                                    cmbpage.innerText="";
                                  }
                                    for(i=1;i<=totalblock;i++)
                                    {
                                            var option=document.createElement("OPTION");
                                            option.text=i;
                                            option.value=i;
                                            try
                                            {
                                                cmbpage.add(option);
                                            }catch(errorObject)
                                            {
                                            cmbpage.add(option,null);
                                            }
                                    }                                  
                                    loadPage(1);
                            }
}   
function getarray()
{
	try
	{
		var currRow = document.getElementById("dataTable").rows.length;	
		var tlist = document.getElementById("dataTable");
		if(currRow>2)
		{
			var currRow=lev_ty.length;
			for(var n=0;n<currRow;n++)
			{
				var tmval=document.getElementById(frm_dt[n]).value;			
				from_date_ar.push(tmval);			
				var to_tmval=document.getElementById(to_dt[n]).value;		
				to_date_ar.push(to_tmval);					
				var nofdays_val=document.getElementById(noofdy[n]).value;		
				nod_ar.push(nofdays_val);		
				var leave_tye_val=document.getElementById(lev_ty[n]).value;		
				leavetype_ar.push(leave_tye_val);			
				var frm_ar=document.getElementById(frm_sess_ar[n]).value;			
				frm_session_ar.push(frm_ar);			
				var to_ar=document.getElementById(to_sess_ar[n]).value;		
				to_session_ar.push(to_ar);			
			}
		}
	}
	catch(kk)
	{
		//alert("get array prob    "+kk);
	}	
}
function loadPage(page)
{
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
   
            var c=0;
            var p=__pagination*(page-1);
          //  document.getElementById('oldno').value=p;
            var tbody=document.getElementById("tb");
           alert("p "+p+" page "+__pagination);
            document.OfficeSpecificReport.cmbpage.selectedIndex=page-1;alert("che leng "+checkbox.length);
            for(i=p;i<checkbox.length && c<__pagination;i++)
            {
                        c++;
                        var tbody=document.getElementById("tb");
                        var mycurrent_row=document.createElement("TR");
                        var descell=document.createElement("TD");
                        descell.setAttribute('align','center');
                        var sc="";
                         if(checkbox[i]==true)
                         {
                                 if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                 {
                                    sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' checked  onclick='setTrue(this,"+i+")'>");
                                 }
                                 else
                                 {
                                 sc=document.createElement("input");
                                 sc.type="checkbox";
                                 sc.name="sel";
                                 sc.id='sel' +i;
                                 sc.checked=true;
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                  //alert('setTrue(this,'+i+')');
                                 }
                        }
                        else
                        {
                                if (window.navigator.appName.toLowerCase().indexOf("netscape") == -1)
                                 {
                                  sc=document.createElement("<INPUT type='checkbox' name='sel' id='sel" +i+"' onclick='setTrue(this,"+i+")' >");
                                 }
                                 else
                                 {
                                 sc=document.createElement("input");
                                 sc.type="checkbox";
                                 sc.name="sel";
                                 sc.id='sel' +i;
                                 sc.checked=false;
                                 sc.setAttribute('onclick','setTrue(this,'+i+')');
                                 //alert('setTrue(this,'+i+')');
                         }
                        
                        }
                         descell.appendChild(sc);
                         mycurrent_row.appendChild(descell);
//                         var cbox=document.getElementById('sel'+i);
//                         alert(cbox.value);

                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(empid[i]!="null")
                            {
                                var currentText=document.createTextNode(empid[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                             cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(empname[i]!="null")
                            {
                                var currentText=document.createTextNode(empname[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(desig[i]!="null")
                            {
                                var currentText=document.createTextNode(desig[i]);
                            }
                            else
                            {
                                var currentText=document.createTextNode('');
                            }
                            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            
                            cell2=document.createElement("TD");
                            cell2.setAttribute('align','left');
                            //alert(items[j]); 
                            if(noEL[i]!="null")
                            {
                            		var currentText=document.createTextNode(noEL[i]);      
                            		}
                                else
                                {
                                	var currentText=document.createTextNode('');
                            }
                            }
            cell2.appendChild(currentText);
                            mycurrent_row.appendChild(cell2);
                            
                        tbody.appendChild(mycurrent_row);
                        document.getElementById('newno').value=i+1;
           var cell=document.getElementById("divcmbpage");
                cell.style.display="block";
           var cell=document.getElementById("divpage");
                cell.style.display="block";
                cell.innerText= ' / ' +totalblock;
            if(page<totalblock)
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadPage("+(page+1)+")";
                anc.href=url;
                //anc.setAttribute('style','text-decoratin:none');
                var txtedit=document.createTextNode("<<Next>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divnext");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            }
             if(page>1)
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
                //cell.innerText='';
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
                 var anc=document.createElement("A");
                var url="javascript:loadPage("+(page-1)+")";
                anc.href=url;
                var txtedit=document.createTextNode("<<Previous>>");
                anc.appendChild(txtedit);
                cell.appendChild(anc);
            }
            else
            {
                var cell=document.getElementById("divpre");
                cell.style.display="block";
                try{cell.innerHTML="";}
                  catch(e) {cell.innerText="";}
            }
}
var setShempfn=function(){
	try{var tmp_id=this.id;
	//var fd=("VERIFIED_DATE"+tmp_id);
	//alert(tmp_id);
	var onj=document.getElementById("VERIFIED_DATE"+tmp_id);
	var dates=showCalendarControl(onj);
	if(dates.length==10)
	{
		onj.value=dates;
	VERIFIED_DATE[tmp_id]=dates;
	}
	}catch(e){}
	return true;
};
function setTrue(t,index)
{
    if(t.checked==true)
    	checkbox[index]=true;
    else
    	checkbox[index]=false;
    
}
function setNoEl(t,index)
{
	if((t.value).length>0){
	if(parseInt(t.value)>15)
	{
		alert("No. of Days EL Accrual should not be exceed 15 days");
		document.getElementById("noEL"+index).value='';
		document.getElementById("noEL"+index).focus();
	}
	else{
	noEL[index]=t.value;
	calcu(index);
	}
	}
	
}
function setVERIFIED_DATE(t,index)
{
	if((t.value).length>0){
		if(t.value=='undefined'){
			document.getElementById("VERIFIED_DATE"+index).value='';
		}
		else
		VERIFIED_DATE[index]=t.value;//alert(index+" val"+VERIFIED_DATE[index]);
	}
	
}
function setUPTO_240(t,index)
{
	if((t.value).length>0){
	if(parseInt(t.value)>240)
	{
		alert("EL Credit Upto 240 should not exceed 240 days");
		document.getElementById("UPTO_240"+index).value='';
		document.getElementById("UPTO_240"+index).focus();
	}
	else
	{
		UPTO_240[index]=t.value;
		calcu(index);
	}
	}
}
function setOVER_240(t,index)
{
	if((t.value).length>0){
	if(parseInt(t.value)>15)
	{
		alert("EL Credit Over 240 should not exceed 15 days");
		document.getElementById("OVER_240"+index).value='';
		document.getElementById("OVER_240"+index).focus();
	}
	else{
		OVER_240[index]=t.value;
		calcu(index);
	}
	}
	
}
function calcu(index){
	var up240=0;
	try{
		up240=document.getElementById("UPTO_240"+index).value;
	}catch(e){up240=0;}
	up240=parseInt(up240);
	var over240=0;
	try{
		over240=document.getElementById("OVER_240"+index).value;
	}catch(e){over240=0;}
	over240=parseInt(over240);
	var noels=0;
	try{
		noels=document.getElementById("noEL"+index).value;
	}catch(e){noels=0;}
	noels=parseInt(noels);
	var di=0,ad=0;
	if(up240<240)
	{
		document.getElementById("OVER_240"+index).disabled=true;
		document.getElementById("OVER_240"+index).value=0;
		OVER_240[index]='0';
		di=240-up240;//alert("di "+di);
		if(di>noels){
			document.getElementById("NET_OVER_240"+index).value=0;
			document.getElementById("NET_UPTO_240"+index).value=(up240+noels);
			NET_OVER_240[index]='0';
			NET_UPTO_240[index]=(up240+noels);
		}
		else{
			document.getElementById("NET_OVER_240"+index).value=(noels-di);
			document.getElementById("NET_UPTO_240"+index).value=(up240+di);
			NET_OVER_240[index]=(noels-di);
			NET_UPTO_240[index]=(up240+di);
		}
		
	}
	else if(up240==240)
	{
		document.getElementById("OVER_240"+index).disabled=false;
		ad=over240+noels;//alert("ad "+ad);
		if(ad<noels){
			document.getElementById("NET_OVER_240"+index).value=ad;
			NET_OVER_240[index]=ad;
		}
		else{
			document.getElementById("NET_OVER_240"+index).value=noels;
			NET_OVER_240[index]=noels;
		}
		document.getElementById("NET_UPTO_240"+index).value=up240;
		NET_OVER_240[index]=up240;
	}
}
function setREASON(t,index)
{
	if((t.value).length>0){
		REASON[index]=t.value;
	}
	
}
//var NET_UPTO_240=new Array();
//var NET_OVER_240=new Array();
function setRemark(t,index)
{
	remark[index]=t.value;
}
function DeleteEmp(){
	var i=0,kk=0,mm=0;
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
    if(checkbox[j]==false){
       try{var fd=("VERIFIED_DATE"+j).toString();
   		var onj=document.getElementById(fd);
   	VERIFIED_DATE[j]=onj.value;
       }catch(e){
    	   
       }
    }
    }
	for(var jjk=0;jjk<checkbox.length;jjk++){
		if(checkbox[jjk]==true)
			kk++;
	}
	if(kk>0){
		for(j=0;j<kk;j++){
	for(var n=0;n<checkbox.length;n++){
		if(checkbox[n]==true)
		{
		checkbox.splice(n, 1);
		empid.splice(n,1);
		empname.splice(n,1);
        desig.splice(n,1);
        noEL.splice(n,1);
        
        i=0;
		}
	}
    i=0;
    mm++;
   // alert("MM "+mm+" KK "+kk);
    if(mm==kk){
    var tbody=document.getElementById("tb");
    //alert(tbody.innerHTML);
    try{tbody.innerHTML="";}
    catch(e) {tbody.innerText="";}
  //  alert(tbody.innerHTML);
    s=0;
    items1=new Array();
    items2=new Array();
    items3=new Array();
    items4=new Array();
    items5=new Array();
    
      for(i=0;i<empid.length;i++)
      {
              var items=new Array();
              items1[i]=empid[i];
              items2[i]=empname[i];
              items3[i]=desig[i];
              items5[i]=false;
              
      }                            
	totalblock=0;
    if(checkbox.length>0)
    {
            totalblock=parseInt(checkbox.length/__pagination);
            if(checkbox.length%__pagination!=0)
            {
                    totalblock=totalblock+1;
            }
            var cmbpage=document.getElementById("cmbpage");
           try{ cmbpage.innerHTML="";
           }catch(e){
            cmbpage.innerText="";
           }
            for(i=1;i<=totalblock;i++)
            {
                    var option=document.createElement("OPTION");
                    option.text=i;
                    option.value=i;
                    try
                    {
                        cmbpage.add(option);
                    }catch(errorObject)
                    {
                    cmbpage.add(option,null);
                    }
            }                                  
            loadPage(1);
    }
	}
    }
}
	else{
	alert("Select Employes(s)");	
	}
}
function btncancel()
{
 //document.OfficeSpecificReport.cmbControllingLevel.selectedIndex=0;
 var tbody=document.getElementById("tb");
 try{tbody.innerHTML="";}
 catch(e) {tbody.innerText="";}
}

/*function btnsubmit()
{
var v=document.getElementsByName("sel");
var s='';
if(v && items5)
{
	items4=null;
	items4=new Array();
	var cc=0;
	Minimize();
        for(i=0;i<items5.length;i++)
        {
                if(items5[i]==true)
                {
                	items4[cc]=items1[i];
                }
                cc++;
        }
        opener.doParentLoanID(items4);
        return true;
}
else
{
           alert('Select the Employee(s) ');
           return false; 
}
}
  */
function changepage()
{
//alert('hai');
var page=document.OfficeSpecificReport.cmbpage.value;
loadPage(parseInt(page));
}

function changepagesize()
{
           __pagination=document.OfficeSpecificReport.cmbpagination.value;
            var v=document.getElementsByName("sel");
            //alert(v);
        if(v && checkbox)
        {
                            totalblock=0;
                            //alert(parseInt(items1.length/__pagination));
                            if(checkbox.length>0)
                            {
                                    totalblock=parseInt(checkbox.length/__pagination);
                                    if(checkbox.length%__pagination!=0)
                                    {
                                            totalblock=totalblock+1;
                                    }
                                    var cmbpage=document.getElementById("cmbpage");
                                   try{ cmbpage.innerHTML="";
                                   }catch(e){
                                    cmbpage.innerText="";
                                   }
                                    for(i=1;i<=totalblock;i++)
                                    {
                                            var option=document.createElement("OPTION");
                                            option.text=i;
                                            option.value=i;
                                            try
                                            {
                                                cmbpage.add(option);
                                            }catch(errorObject)
                                            {
                                            cmbpage.add(option,null);
                                            }
                                    } 
                            }
                             loadPage(1);
        }
}
function sellectall()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
            if(document.OfficeSpecificReport.chkall.checked==true)
            {
                for(i=0;i<checkbox.length;i++)
                {
                	checkbox[i]=true;
                }
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=true;
                }
            }
            else
            {
            
                for(i=0;i<checkbox.length;i++)
                {
                	checkbox[i]=false;
                }
                for(i=0;i<v.length;i++)
                {
                        v[i].checked=false;
                }
            }
        }
}


function inverseselect()
{
        var v=document.getElementsByName("sel");
        if(v && checkbox)
        {
                for(i=0;i<checkbox.length;i++)
                {
                        if(checkbox[i]==true)
                        {
                        	checkbox[i]=false;
                        }
                        else
                        {
                        	checkbox[i]=true;
                        }
                }
                for(i=0;i<v.length;i++)
                {
                        if(v[i].checked==true)
                        {
                            v[i].checked=false;
                        }
                        else
                        {
                            v[i].checked=true;
                        }
                        
                }
           
        }

}
function numbersonly1(e, t) {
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
function noEnter(e)
{
	var unicode = e.charCode ? e.charCode : e.keyCode;
		if (unicode==38 || unicode==63)
			return false;
		else return true;
//   isIE=document.all? 1:0;
//      alert(e.value);
//   keyEntry = !isIE? e.which:event.keyCode;
//   alert(keyEntry);        
//   if(keyEntry=='38')
//   {
//     return false;
//   }else return true;
}
function newLoad() {
	//clearAll();
	var emp=document.getElementById("Employeeid").value ;
	if(emp.length>1){
	var name=document.getElementById("ename").value;
	var designation=document.getElementById("edesg").value;
	var sts="";
	if(document.OfficeSpecificReport.status_para[0].checked==true)
	sts=document.OfficeSpecificReport.status_para[0].value;
	else
		sts=document.OfficeSpecificReport.status_para[1].value;
	loadTable(emp,name,designation,sts);
	document.getElementById("Employeeid").value="";
	document.getElementById("ename").value="";
	document.getElementById("edesg").value="";
	}else alert("Enter Employee Id");document.OfficeSpecificReport.Employeeid.focus();
}
function met()
{
	//alert("on blur");

	   var  xmlhttp = getTransport();
	    if (xmlhttp == null) {
	        alert("Your borwser doesnot support AJAX");
	        return;
	    }
	    //alert("under method");
	    empn=document.getElementById("Employeeid").value;
	    var offid=document.getElementById("offid").value;
	    if(empn=="")
	    {
	    }else
	    {
	    var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
	
	    xmlhttp.onreadystatechange = function()
	    {
	        if(xmlhttp.readyState==4)
	        {
	          if(xmlhttp.status==200)
	          {
	               var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];
	               
	                var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
	                if(flag=="failure")
	                {
	                	   document.getElementById('Employeeid').value="";
	                       document.getElementById('ename').value="";
	                       document.getElementById('edesg').value="";
	                       
	                   
	                    alert("Sorry! Employee ID Not Found");
	                   
	                }
	                else if(flag=="Success")
	                {
	                    //alert("success");
	             
	                	// getLoan();
	                    if(document.getElementById("offid").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
	                    {
	                    document.getElementById("ename").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
	                    document.getElementById("edesg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
	                    }
	                    else
	                    {
	                        alert("Employee ID not belongs to this Office.");
	                        document.getElementById('Employeeid').value="";
	                        document.getElementById('ename').value="";
	                        document.getElementById('edesg').value="";
	                        
	                    }
	                     
	                }
	          }
	        }
	       
	    };
	    xmlhttp.open("GET", urlhh, true);
	    xmlhttp.send(null);
	    }
	  
	 
	   
}
function servicepopupSR() {

	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}
	// alert('test');
	winemp = window.open(
			"../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp",
			"Employeesearch",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();

}

function doParentEmp(emp, name, designation) {
	//clearAll();
	document.getElementById("Employeeid").value = emp;
	document.getElementById("ename").value = name;
	document.getElementById("edesg").value = designation;

}
function servicepopupLoanID() {
	//if(winemp && winemp.open && !winemp.closed) winemp.close();
	if (winemp1 && winemp1.open && !winemp1.closed) {
		winemp1.resizeTo(500, 600);
		winemp1.moveTo(200, 200);
		winemp1.focus();
		return;
	}
	winemp1 = window.open("../../../../org/hrms/leave/jsp/Leave_Accrual_Popup.jsp",
			"Accrual Sanction Id",
			"status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp1.moveTo(250, 250);
	winemp1.focus();
}

function doParentLoanID(loan_ids, emp, name) {
	document.getElementById("eid").value = loan_ids;
	callServer('Get', 'null');
}

function servicepopup() {
	//if(winemp && winemp.open && !winemp.closed) winemp.close();
	if(document.getElementById("month").value!=0){
		var yy=document.getElementById("year").value;
		if(yy.length>=4){
	if (winemp && winemp.open && !winemp.closed) {
		winemp.resizeTo(500, 600);
		winemp.moveTo(200, 200);
		winemp.focus();
		return;
	}
	var emps="";
	for(var i=0;i<empid.length;i++){
		emps+=empid[i]+",";
	}
	emps=emps.substring(0,emps.length-1);
	if(emps.length<1){
		emps='0';	
	}
	
	winemp = window.open("../../../../org/hrms/leave/jsp/Leave_Accrual_Emp_Popup.jsp?offid="+document.getElementById("offids").value+
			"&empids="+emps+"&year="+yy+"&month="+document.getElementById("month").value,
			"Employees","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250, 250);
	winemp.focus();
	}
		else{
			alert("Enter Valid Year");
			document.getElementById("year").focus();
		}	
	}
	else{
		alert("Select Valid Month");
		document.getElementById("month").focus();
	}
}
function doParent(emp,empname,desg) {
	loadTable(emp,empname,desg);
//	document.getElementById("eid").value = loan_ids;
//	callServer('Get', 'null');
}

function clearAll() {
	document.getElementById('year').value = "";
	document.getElementById('prono').value = "";
	document.getElementById('prodate').value = "";
	document.OfficeSpecificReport.AuthName.value = "";
	document.OfficeSpecificReport.AuthDesg.value = "";
	document.OfficeSpecificReport.month.selectedIndex = 0;
	 var cmbpage = document.getElementById("cmbpage");

		try {
			cmbpage.innerHTML = "";
		} catch (e) {
			cmbpage.innerText = "";
		}
		 var tbody=document.getElementById("tb");
		 try{tbody.innerHTML="";}
		 catch(e) {tbody.innerText="";}
		 checkbox=null;
		 empid=null;
		 empname=null;
		 desig=null;
		 noEL=null;
		 remark=null;
		 checkbox=new Array();
		 empid=new Array();
		 empname=new Array();
		 desig=new Array();
		 noEL=new Array();
		 remark=new Array();
		VERIFIED_DATE=new Array();
		UPTO_240=new Array();
		OVER_240=new Array();
		NET_UPTO_240=new Array();
		NET_OVER_240=new Array();
		REASON=new Array();
	document.OfficeSpecificReport.CmdUpdate.disabled = true;
	document.OfficeSpecificReport.CmdDelete.disabled = true;
	document.OfficeSpecificReport.CmdValidate.disabled = true;
	document.OfficeSpecificReport.CmdAdd.disabled = false;
	document.OfficeSpecificReport.eid.value = "";
}
function clearUpdate(){
	
	document.getElementById('year').value = "";
	document.getElementById('prono').value = "";
	document.getElementById('prodate').value = "";
	document.OfficeSpecificReport.eid.value = "";
	document.OfficeSpecificReport.AuthName.value = "";
	document.OfficeSpecificReport.eid.value = "";
	document.OfficeSpecificReport.AuthDesg.value = "";
	document.OfficeSpecificReport.month.selectedIndex = 0;
	document.OfficeSpecificReport.CmdUpdate.disabled = false;
	document.OfficeSpecificReport.CmdDelete.disabled = true;
	document.OfficeSpecificReport.CmdValidate.disabled = true;
	 var cmbpage = document.getElementById("cmbpage");

		try {
			cmbpage.innerHTML = "";
		} catch (e) {
			cmbpage.innerText = "";
		}
		 var tbody=document.getElementById("tb");
		 try{tbody.innerHTML="";}
		 catch(e) {tbody.innerText="";}
	 checkbox=null;
	 empid=null;
	 empname=null;
	 desig=null;
	 noEL=null;
	 remark=null;
	 checkbox=new Array();
	 empid=new Array();
	 empname=new Array();
	 desig=new Array();
	 noEL=new Array();
	 remark=new Array();
	 VERIFIED_DATE=new Array();
		UPTO_240=new Array();
		OVER_240=new Array();
		NET_UPTO_240=new Array();
		NET_OVER_240=new Array();
		REASON=new Array();
	var tlist = document.getElementById("tblList");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
}
function showyear() {
	var date_value = document.OfficeSpecificReport.appldate.value;
	var dateParts = date_value.split("/");
	selectedDay = parseInt(dateParts[0], 10);
	selectedMonth = parseInt(dateParts[1], 10);
	selectedYear = parseInt(dateParts[2], 10);
	return selectedYear;
}
function year_val(ee){
	document.OfficeSpecificReport.month.selectedIndex = 0;
	var yy=document.OfficeSpecificReport.impdate.value;
	var dat=yy.split("/");
	var years=parseInt(dat[2], 10);
	if(parseInt(ee.value)<years){
		alert("Entered Year is not perior to Implementation Date");
		ee.value="";
	}
}
function mon_val(ee){
	var yy=document.OfficeSpecificReport.sysdates.value;
	var dat=yy.split("/");
	var mon=parseInt(dat[1], 10);
	if(mon<parseInt(ee.value)){
		alert("Selected Month is not perior to Implementation Date");
		document.OfficeSpecificReport.month.selectedIndex = 0;
		ee.focus();
	}
}
function checkNull() {
	if (document.OfficeSpecificReport.year.value == "") {
		alert("Enter Year & Month of Accrual");
		return false;
	}
	else if (document.OfficeSpecificReport.prono.value == "") {
		alert("Enter Sanction Proceedings No.");
		return false;
	}
	else if (document.OfficeSpecificReport.prodate.value == "") {
		alert("Enter Sanction Proceedings Date");
		return false;
	}
	else if(document.OfficeSpecificReport.prodate.value.length<10){
		alert("Enter Valid Proceedings Date");
		return false;
	}
	else if (document.OfficeSpecificReport.AuthName.value == 0) {
		alert("Enter Sanction Authority Name");
		return false;
	}
	else if (document.OfficeSpecificReport.AuthDesg.value == 0) {
		alert("Enter Sanction Authority Designation");
		return false;
	}
	else if(checkbox.length==0){
		alert("Select Employee(s)");
		return false;
	}
	else{
	for(var i=0;i<checkbox.length;i++){
		if(noEL[i]==''){
			alert("Enter No. of Days EL Accrual for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		} 
		else if(VERIFIED_DATE[i]==''){
			alert("Enter Last SR Verified Date for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		}
		else if(UPTO_240[i]==''){
			alert("Enter EL Credit Upto 240 for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		}
		else if(OVER_240[i]==''){
			alert("Enter EL Credit Over 240 for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		}
		else if(REASON[i]==''){
			alert("Enter Reason For Credit for Employee ID :"+empid[i]+"  Name: "+empname[i]);
			return false;
		}
	}
	}
	return true;
}

function callServer(command, param) {
	var year=document.getElementById('year').value;
	var prono=document.getElementById('prono').value;
	var prodate=document.getElementById('prodate').value;
	var AuthName=document.OfficeSpecificReport.AuthName.value;
	var AuthDesg=document.OfficeSpecificReport.AuthDesg.value;
	var month=document.OfficeSpecificReport.month.value;
	var offid=document.OfficeSpecificReport.offid.value;
//	var Remarks1 = document.OfficeSpecificReport.Remarks.value;
//if(Remarks1=="null")
//		Remarks1="";
	var oldno=document.getElementById('oldno').value;
	var newno=document.getElementById('newno').value;
	//if(newno==0)oldno+__pagination;
	var i=0,j=0,k=0;
    for(j=oldno;(j<checkbox.length && k<newno);j++)
    {k++;
    if(checkbox[j]==false){
       try{var fd=("VERIFIED_DATE"+j).toString();
   		var onj=document.getElementById(fd);
   	VERIFIED_DATE[j]=onj.value;
       }catch(e){
    	   
       }
    }
    }
	var surl='';
	if (command == "Add") {
		var flag = checkNull();
		if (flag) {
			for(i=0;i<checkbox.length;i++){
					surl=surl+'&empids='+empid[i];
				}
//			surl=surl.substring(0, surl.length-1);
//			surl+="&noEL=";
			for(i=0;i<checkbox.length;i++){
					surl=surl+'&noEL='+noEL[i];
				}
			for(i=0;i<checkbox.length;i++){
					surl=surl+'&remarks='+remark[i]+'&VERIFIED_DATE='+VERIFIED_DATE[i]+
					'&UPTO_240='+UPTO_240[i]+'&OVER_240='+OVER_240[i]+'&REASON='+REASON[i]+'&NET_UPTO_240='+NET_UPTO_240[i]+'&NET_OVER_240='+NET_OVER_240[i];
				}
			//surl=surl.substring(0, surl.length-1);
			url = "../../../../hrm_leave_el_accrual_sanc?command=Add" + "&year="
					+ year + "&prono=" + prono + "&prodate=" + prodate +"&AuthName=" + AuthName
					+ "&AuthDesg=" + AuthDesg + "&month=" + month+"&offid="+offid+surl;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
	} else if (command == "Update") {
		var flag = checkNull();
		if (flag) {
			if (document.getElementById('eid').value == "") {
				alert("Enter Accrual Sanction ID");
			}
			else{
				var sa_id = document.getElementById('eid').value;
				for(i=0;i<checkbox.length;i++){
						surl=surl+'&empids='+empid[i]+'&noEL='+noEL[i]+'&remarks='+remark[i]+'&VERIFIED_DATE='+VERIFIED_DATE[i]+
						'&UPTO_240='+UPTO_240[i]+'&OVER_240='+OVER_240[i]+'&REASON='+REASON[i]+'&NET_UPTO_240='+NET_UPTO_240[i]+'&NET_OVER_240='+NET_OVER_240[i];
					}
				if(surl.length<1)surl=surl+'&empids=&noEL=&remarks=';
			url = "../../../../hrm_leave_el_accrual_sanc?command=Update&sa_id="+sa_id
					+ "&year="+ year + "&prono=" + prono + "&prodate=" + prodate +"&AuthName=" + AuthName
					+ "&AuthDesg=" + AuthDesg + "&month=" + month+"&offid="+offid+surl;
			var req1 = getTransport();
			req1.onreadystatechange = function() {
				processResponse(req1);
			};
			req1.open("GET", url, true);
			req1.send(null);
		}
		}
	}

	else if (command == "Delete") {
		if (document.getElementById('eid').value == "") {
			alert("Enter Accrual Sanction ID");
		}
		else{
			var sa_id = document.getElementById('eid').value;
		url = "../../../../hrm_leave_el_accrual_sanc?command=Delete&sa_id="+sa_id;
		var req = getTransport();
		req.open("GET", url, true);
		req.onreadystatechange = function() {
			processResponse(req);
		};
		req.send(null);
	}
	}
	else if (command == "Get") {
		var sa_id = document.getElementById('eid').value;
		var offid = document.getElementById('offid').value;
		var prelaid1 ;
		//= document.OfficeSpecificReport.loan_id.value;
		if(sa_id.length>0){
		url = "../../../../hrm_leave_el_accrual_sanc?command=Get&sa_id="+sa_id+"&offid="+offid;
		var req1 = getTransport();
		req1.onreadystatechange = function() {
			if (req1.readyState == 4) {
				if (req1.status == 200) {
					response = req1.responseXML
							.getElementsByTagName("response")[0];
					var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
					if (res == "success") {
						document.OfficeSpecificReport.year.value = response.getElementsByTagName("Year_Of_Accrual")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.month.value = response.getElementsByTagName("Month_Of_Accrual")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.prono.value = response.getElementsByTagName("Sanc_Proc_No")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.AuthName.value = response.getElementsByTagName("Sanc_Authority_Name")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.AuthDesg.value = response.getElementsByTagName("Sanc_Authority_Desig")[0].firstChild.nodeValue;
						document.OfficeSpecificReport.prodate.value = response.getElementsByTagName("Sanc_Proc_Date")[0].firstChild.nodeValue;
						var len = response.getElementsByTagName("Employee_Id").length;

								var Employee_Id;
								var Employee_Name;
								var Designation;
								checkbox=null;
								 empid=null;
								 empname=null;
								 desig=null;
								 noEL=null;
								 remark=null;
								 checkbox=new Array();
								 empid=new Array();
								 empname=new Array();
								 desig=new Array();
								 noEL=new Array();
								 remark=new Array();
								 VERIFIED_DATE=new Array();
								 UPTO_240=new Array();
								 OVER_240=new Array();
								 NET_UPTO_240=new Array();
								 NET_OVER_240=new Array();
								 REASON=new Array();
								 var mm=0;
							for ( var i = 0; i < len; i++) {
								mm++;
								Employee_Id = response.getElementsByTagName("Employee_Id")[i].firstChild.nodeValue;
								Employee_Name = response.getElementsByTagName("Employee_Name")[i].firstChild.nodeValue;
								Designation = response.getElementsByTagName("Designation")[i].firstChild.nodeValue;
								checkbox[i]=false;empid[i]=Employee_Id;empname[i]=Employee_Name;desig[i]=Designation;
								noEL[i]=response.getElementsByTagName("No_Of_El_Credited")[i].firstChild.nodeValue;
								remark[i]=response.getElementsByTagName("Remarks")[i].firstChild.nodeValue;
								if(remark[i]=='null')remark[i]='';
								VERIFIED_DATE[i]=response.getElementsByTagName("Last_Sr_Verified_Date")[i].firstChild.nodeValue;
								UPTO_240[i]=response.getElementsByTagName("Pre_El_Credit_Upto_Limit")[i].firstChild.nodeValue;
								OVER_240[i]=response.getElementsByTagName("Pre_El_Credit_Over_Limit")[i].firstChild.nodeValue;
								NET_UPTO_240[i]=response.getElementsByTagName("Net_El_Credit_Upto_Limit")[i].firstChild.nodeValue;
								NET_OVER_240[i]=response.getElementsByTagName("Net_El_Credit_Over_Limit")[i].firstChild.nodeValue;
								REASON[i]=response.getElementsByTagName("Reason_For_Credit")[i].firstChild.nodeValue;
								if(mm==len){
								changepagesize();
								}
							}
						pfid = response.getElementsByTagName("Process_Flow_Id")[0].firstChild.nodeValue;
						if (pfid == 'FR') {
							alert("Accrual Sanction ID Already Validated");
							//document.OfficeSpecificReport.CmdAdd.disabled = true;
							document.OfficeSpecificReport.CmdUpdate.disabled = true;
							document.OfficeSpecificReport.CmdDelete.disabled = true;
							document.OfficeSpecificReport.CmdValidate.disabled = true;
						} else {
							//document.OfficeSpecificReport.CmdAdd.disabled = true;
							document.OfficeSpecificReport.CmdUpdate.disabled = false;
							document.OfficeSpecificReport.CmdDelete.disabled = false;
							document.OfficeSpecificReport.CmdValidate.disabled = false;
						}
					}
					else {
						alert("Details Not Found for the Specified Accrual Sanction ID");
						clearUpdate();
						document.OfficeSpecificReport.laid.focus();
						return;
					}
				} 
			}

		};
		req1.open("GET", url, true);
		req1.send(null);
		}
	}

	else if (command == "Validate") {
		var flag = checkNull();
		if (flag) {
			if (document.getElementById('eid').value== "") {
				alert("Enter Accrual Sanction ID");
			}
			else{
				var sa_id = document.getElementById('eid').value;
				for(i=0;i<checkbox.length;i++){
						surl=surl+'&empids='+empid[i]+'&noEL='+noEL[i]+'&remarks='+remark[i]+
						'&VERIFIED_DATE='+VERIFIED_DATE[i]+'&UPTO_240='+UPTO_240[i]+'&OVER_240='+OVER_240[i]+'&REASON='+REASON[i]+'&NET_UPTO_240='+NET_UPTO_240[i]+'&NET_OVER_240='+NET_OVER_240[i];
					}
				if(surl.length<1)surl=surl+'&empids='+'&noEL='+'&remarks=';
			url = "../../../../hrm_leave_el_accrual_sanc?command=Validate&sa_id="+sa_id
				+"&year="+ year + "&prono=" + prono + "&prodate=" + prodate +"&AuthName=" + AuthName
				+ "&AuthDesg=" + AuthDesg + "&month=" + month+"&offid="+offid+surl;
			var req = getTransport();
			req.open("GET", url, true);
			req.onreadystatechange = function() {
				processResponse(req);
			};
			req.send(null);
		}
		}
	}
	 else if(command=="Get_emp_config")
     {
		 var off=document.OfficeSpecificReport.offid.value;
         url="../../../../hrm_leave_el_accrual_sanc?command=Get_emp_config&offid="+off;
         seq=0;
         var req=getTransport();
         req.open("GET",url,true); 
         req.onreadystatechange=function()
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
         };   
                 req.send(null);
     }
}
function Exit() {
	self.close();
}
function processResponse(req) {
	if (req.readyState == 4) {
		if (req.status == 200) {
			// alert("in added");
			var baseResponse = req.responseXML.getElementsByTagName("response")[0];
			updateResponse(baseResponse);
		}
	}
}
var checkflag = false;
function updateResponse(response) {
	var res = response.getElementsByTagName("status")[0].firstChild.nodeValue;
	// alert(response.getElementsByTagName("command")[0].firstChild.nodeValue);
	if (res == "success") {
		if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Add") {
			alert("Records Added Successfully");
			clearAll();
			return;
		}
		else if (res == "Notadded") {
			alert("Data already added");
			clearAll();
			return;
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Update") {
			alert("Records Updated Successfully");
			//clearAll();
		//	callServer('Get', 'null');
		} else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "Validated") {
			alert("Records Validated Successfully");
			document.OfficeSpecificReport.CmdValidate.disabled = true;
			//clearAll();
			//callServer('Get', 'null');
		}
		else if (response.getElementsByTagName("command")[0].firstChild.nodeValue == "delete") {
			alert("Records Deleted Successfully");
			clearAll();
			var tlist = document.getElementById("tblList");
			try {
				tlist.innerHTML = "";
			} catch (e) {
				tlist.innerText = "";
			}
		}
	} else {
		alert("Process failure");
	}
}

function validateDate(dtControl)
{
    var input = document.getElementById(dtControl);
    var validformat=/^\d{1,2}\/\d{1,2}\/\d{4}$/; //Basic check for format validity
    var returnval=false;
    if (!validformat.test(input.value))
    alert('Invalid Date Format. Please correct.');
    else{ //Detailed check for valid date ranges
    var dayfield=input.value.split("/")[0];
    var monthfield=input.value.split("/")[1];
    var yearfield=input.value.split("/")[2];
  
    var dayobj = new Date(yearfield, monthfield-1, dayfield);
    if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
    { alert('Invalid Date');
    input.value='';
    }
    else
    {
        returnval=true;
    }
    }
    if (returnval==false) return false;
    return returnval;
} 

