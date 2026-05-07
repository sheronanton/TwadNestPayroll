var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var _Service_Period_Beg_Year=1971;
self.moveTo(0,0);self.resizeTo(screen.availWidth,screen.availHeight);
function stateChanged()
{
    var flag,command,response;
    var month=new Array('JAN','FEB','MAR','APR','MAY','JUN','JUL','AUG','SEP','OCT','NOV','DEC');
  
    if(xmlhttp.readyState==4)
    {
    	
       if(xmlhttp.status==200)
       {
    	   
            response=xmlhttp.responseXML.getElementsByTagName("response")[0];
            command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
            flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
            
           
       }
    }
}

/*function date_compare()
{
	
	var office_cutoff = document.Leave_cutoff_other_details_Frm.txtOffId.value;
	
	try
	
	{

		var urrl="../../../../Leave_cutoff_other_details_serv?command=getofficedate&office_cutoff="+office_cutoff;

		var reqnew=getTransport();
		reqnew.open("GET",urrl,true);        
		reqnew.onreadystatechange=function()
		{
			if(reqnew.readyState==4)
			{ 		
				if(reqnew.status==200)
				{  

					var baseResponse=reqnew.responseXML.getElementsByTagName("response")[0];
					var cmd=baseResponse.getElementsByTagName("command")[0].firstChild.nodeValue;
					var flg=baseResponse.getElementsByTagName("status")[0].firstChild.nodeValue;
					if(flg=="success")
					{
						//alert("flag success");
						if(cmd=="getavail")
	
}*/

					
					
function numbersonly1(e,t)
{
    var unicode=e.charCode? e.charCode : e.keyCode;
   if(unicode==13)
    {
      try{t.blur();}catch(e){}
      //document.HRE_EmployeeServiceDetails.txtSNo.focus();
      return true;
    
    }
    if ( unicode!=8 && unicode !=9  )
    {
        if ((unicode<48||unicode>57 ) && (unicode<35||unicode>40 ) && unicode!=46 )
            return false ;
    }
 }


function compareDates (value1, value2) 
{
	var date1, date2;
	var month1, month2;
	var year1, year2;

	month1 = value1.substring (0, value1.indexOf ("-"));
	date1 = value1.substring (value1.indexOf ("-")+1, value1.lastIndexOf ("-"));
	year1 = value1.substring (value1.lastIndexOf ("-")+1, value1.length);

	month2 = value2.substring (0, value2.indexOf ("-"));
	date2 = value2.substring (value2.indexOf ("-")+1, value2.lastIndexOf ("-"));
	year2 = value2.substring (value2.lastIndexOf ("-")+1, value2.length);

	if (year1 > year2) return 1;
	else if (year1 < year2) return -1;
	else if (month1 > month2) return 1;
	else if (month1 < month2) return -1;
	else if (date1 > date2) return 1;
	else if (date1 < date2) return -1;
	else return 0;
	} 


String.prototype.trim = function() 
{
	a = this.replace(/^\s+/, '');
	return a.replace(/\s+$/, '');
	};
function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed)
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200);
		winemp.focus();
		return ;
	}
	//   alert('test');    
	window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpServicePopup_leave.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes");
	winemp.moveTo(250,250); 
	winemp.focus();

}


function doParentEmp(emp,name,designation)
{

	document.getElementById("txtEmployeeid").value=emp; 
	met();
	closeWin();
	

}
var empn=0;
/*function met()
{
	xmlhttp = getTransport();
	if (xmlhttp == null)
	{
		alert("Your borwser doesnot support AJAX");
		return;
	}

	empn=document.getElementById("txtEmployeeid").value;
	var offid=document.getElementById("txtOffId").value;
	if(empn=="")
	{
	}else
	{
		var urlhh="../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn;

		xmlhttp.open("GET", urlhh, true);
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
					
						alert("Sorry! Employee ID Not belongs to this Status");
						document.Leave_cutoff_other_details_Frm.txtEmployeeid.value="";
						document.Leave_cutoff_other_details_Frm.txtEmployeeid.focus();

					}
					else if(flag=="Success")
					{


						//if((document.getElementById("txtOffId").value=responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue))
						//{
							document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
							document.getElementById("desg_name").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;
						//}
						//callServer('Check','null');

					}

				}
			}

		};
		xmlhttp.send(null);
	}

}*/


function met() 
{

    xmlhttp = getTransport();
    if (xmlhttp == null) {
        alert("Your borwser doesnot support AJAX");
        return;
    }

    empn = document.getElementById("txtEmployeeid").value;   
    var offid = document.getElementById("txtOffId").value;
    if (empn == "") {
    } else {
        var urlhh = "../../../../EmpSelectionPopupforOffice1?Command=loadempedit&txtEmployeeid="+empn+"&offid="+offid;

        xmlhttp.onreadystatechange = function()
        {
            if (xmlhttp.readyState == 4)
            {
                if (xmlhttp.status == 200) 
                {
                    var responsee = xmlhttp.responseXML
                    .getElementsByTagName("response")[0];
                    var emp_status1=    responsee
                    .getElementsByTagName("emp_status")[0].firstChild.nodeValue;
                   
                    var flag = responsee.getElementsByTagName("status")[0].firstChild.nodeValue;
                    if ((flag == "sameoff") || (flag == ("sr")) )
                    {
                       
                        document.getElementById("emp_name").value = responsee
                        .getElementsByTagName("name")[0].firstChild.nodeValue;
                        document.getElementById("desg_name").value = responsee
                        .getElementsByTagName("desg")[0].firstChild.nodeValue;
                   
                    }
                    else if(flag == "not_sr")
                    {
                       
                        if((emp_status1=="DTH")||(emp_status1=="RES")||(emp_status1=="DIS")||(emp_status1=="SAN"))
                        {
                           
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("This Employee Retired!");
                        }
                        else
                        {
                            document.getElementById('txtEmployeeid').value = "";
                            document.getElementById('emp_name').value = "";
                            document.getElementById('desg_name').value = "";
                            alert("Employee ID not belonging SR Control Office!");
                        }
                    }
                    else if((flag == "wrong") ||(emp_status1=="nostatusid")){
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("Employee ID Doesn't Exist!");
                    }
                    else
                        {
                        document.getElementById('txtEmployeeid').value = "";
                        document.getElementById('emp_name').value = "";
                        document.getElementById('desg_name').value = "";
                        alert("loading failure");
                        }
                   

                }
            }

        };
        xmlhttp.open("GET", urlhh, true);
        xmlhttp.send(null);
    }

   

}

function closeWin()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
	if (winemp && winemp.open && !winemp.closed) winemp.close();
}
function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("EMPLOYEE_ID").length;
	 var cmbpage = document.getElementById("cmbpage");

	try 
	{
		cmbpage.innerHTML = "";
	} catch (e) 
	{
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
	try 
	{
		tlist.innerHTML = "";
	} 
	catch (e) 
	{
		tlist.innerText = "";
	}
	try{

	var len = response.getElementsByTagName("EMPLOYEE_ID").length;
	if(response.getElementsByTagName("status")[0].firstChild.nodeValue=="success")
		{
	var pageno = document.getElementById("cmbpage").value;

	var ul = 0, ll = 0;

	ul = pageno * pagesize;
	ll = ul - pagesize;

	for ( var i = ll; i < ul; i++)
	{

		var EMPLOYEE_ID = response.getElementsByTagName("EMPLOYEE_ID")[i].firstChild.nodeValue;
		var CUTOFF_DATE = response.getElementsByTagName("CUTOFF_DATE")[i].firstChild.nodeValue;
		var LAST_SURRENDER_DATE = response.getElementsByTagName("LAST_SURRENDER_DATE")[i].firstChild.nodeValue;
		var LAST_EL_CREDITED_DATE = response.getElementsByTagName("LAST_EL_CREDITED_DATE")[i].firstChild.nodeValue;
		var LAST_SR_VERIFIED_DATE = response.getElementsByTagName("LAST_SR_VERIFIED_DATE")[i].firstChild.nodeValue;
		var view = response.getElementsByTagName("PROCESS_FLOW_ID")[i].firstChild.nodeValue;
		
		
		var tr = document.createElement("TR");
		tr.id = seq;
		var td = document.createElement("TD");
		var anc = document.createElement("A");

		if (view == "FR") 
		{
			var vali = document.createTextNode("Validated");
			td.appendChild(vali);
			tr.appendChild(td);
		} 
		else 
		{

			var url = "javascript:viewDetails('" + seq + "')";
			anc.href = url;
			var edit = document.createTextNode("Edit");
			anc.appendChild(edit);
			td.appendChild(anc);
			var sch_id=document.createElement("TEXT");
	        sch_id.type="hidden";
	        sch_id.name="name"+seq;
	        sch_id.id="id"+seq;
	        sch_id.value="txtEmployeeid="+EMPLOYEE_ID;
	        td.appendChild(sch_id);
			tr.appendChild(td);
		}

		var td1 = document.createElement("TD");
		var tid = document.createTextNode(EMPLOYEE_ID);
		td1.appendChild(tid);
		tr.appendChild(td1);

		var td2 = document.createElement("TD");
		var cutoff = document.createTextNode(CUTOFF_DATE);
		td2.appendChild(cutoff);
		tr.appendChild(td2);

		var td3 = document.createElement("TD");
		var surr = document.createTextNode(LAST_SURRENDER_DATE);
		td3.appendChild(surr);
		tr.appendChild(td3);
		
		var td4 = document.createElement("TD");
		var lstcr = document.createTextNode(LAST_EL_CREDITED_DATE);
		td4.appendChild(lstcr);
		tr.appendChild(td4);
		
		var td5 = document.createElement("TD");
		var vrfdt = document.createTextNode(LAST_SR_VERIFIED_DATE);
		td5.appendChild(vrfdt);
		tr.appendChild(td5);
		
	
		tlist.appendChild(tr);

		seq++;
	}
	}
	
	else
	{
		 var iframe=document.getElementById("tblList");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Date to Display</td></tr>";
         else
             iframe.innerText="There is No Date to Display";
         iframe.innerHTML="<tr><td align=center colspan=6>There is No Date to Display</td></tr>";
	}}
	catch(s)
	{
		//alert(s);
	}
	
	   document.Leave_cutoff_other_details_Frm.CmdAdd.disabled=false;
	   document.Leave_cutoff_other_details_Frm.CmdUpdate.disabled=true;
	   document.Leave_cutoff_other_details_Frm.CmdDelete.disabled=true;
	   document.Leave_cutoff_other_details_Frm.CmdValidate.disabled=true;

}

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


function dt_cmr1()
{
	var cuoffdt = document.Leave_cutoff_other_details_Frm.cod.value;
	if(cuoffdt=="")
		{
		alert("Please Enter Cut-Off Date!");
		
		}else
			{
	
	var str=cuoffdt.toString();
	var fr_arr=str.split("/");
	var frm_dte=parseInt(str.substring(0, 2),10);
	var frm_mte=parseInt(str.substring(3, 5),10);
	var frm_yre=parseInt(str.substring(6, 10),10);	
	var my_arr=new Array();
	my_arr.push("last_surrender_dt");
	my_arr.push("last_date_of_el_credit");
	my_arr.push("last_service_verified_dt");
	var local=0;

	var prob="yet_to";
	var retu=false;	


	pastureLoop:
		if(prob=="yet_to")
		{
			//alert("local  "+local);
			for (var i=0;i<3;i++)
			{	
				//alert("inder for loop of "+i);
				//proc="exce";
				local++;
				var new_val=document.getElementById(my_arr[i]).value;		
				var new_val_str=new_val.toString();	
				var to_dt=parseInt(new_val_str.substring(0, 2),10);
				var to_mt=parseInt(new_val_str.substring(3, 5),10);
				var to_yr=parseInt(new_val_str.substring(6, 10),10);
				
				if (frm_yre >= to_yr) 
				{


					if (frm_yre > to_yr) 
					{
//						alert(frm_yre + ">" + to_yr);
//						alert(" year no problem");
						retu = true;
						//break pastureLoop;
					} else if(frm_yre == to_yr)
					{
						//alert(frm_yre + "==" + to_yr);
						if (frm_mte >= to_mt) {


							if (frm_mte > to_mt) {
								//alert(frm_mte + ">" + to_mt);
								//alert(" month no problem");
								retu = true;
								//break pastureLoop;
							} else if
								(frm_mte == to_mt)
								{
								//alert(frm_mte + "==" + to_mt);

								if (frm_dte > to_dt) {
									//alert(frm_dte + ">" + to_dt);
									retu = true;
									//break pastureLoop;
								} else {
									//alert("else   " + frm_dte + ">" + to_dt);
									retu = false;
									prob="prob";
									break pastureLoop;
								}

								}
						}
						else
						{
							//alert("else   " + frm_mte + ">" + to_mt);
							retu = false;
							prob="prob";
							break pastureLoop;
						}

					}

				} else {
					//proc="exce";
					// alert("else "+frm_yre+">="+to_yr);
					retu = false;
					prob="prob";
					break pastureLoop;
				}

			}	
		}
	if(retu==false)
	{
		var newvals="";
		if(local==1)
		{
			newvals="Last Surrender Date";
		}
		else if(local==2)
		{
			newvals="Last Date of EL Credit";
		}
		else if(local==3)
		{
			newvals="Last Service Verified Date";
		}

		alert("Your Entry Of ("+newvals+") Should be Lesser than Cutoff Date!");	
		document.getElementById(my_arr[local-1]).value="";
		document.getElementById(my_arr[local-1]).focus();
	}
	return retu;
			}
}

function new_dt_cmpr()
{

	//alert("office and cutoff compare");
	var rs=dt_cmr1_blur22('cod','of_date','>');
	//alert(rs);
	if (rs==false)
	{
		alert("Cutoff Date should be greater than Office cutoff");
		document.Leave_cutoff_other_details_Frm.cod.value="";
	}
	
}

function dt_cmr1_blur(idss) 
{

	var cuoffdt = document.Leave_cutoff_other_details_Frm.cod.value;
	if(cuoffdt=="")
		{
		alert("Please Enter Cut-Off Date");
		idss.value="";
		document.Leave_cutoff_other_details_Frm.cod.focus();
		
		}
	else
		{
	var str = cuoffdt.toString();
	var fr_arr = str.split("/");
	var frm_dte = parseInt(str.substring(0, 2), 10);
	var frm_mte = parseInt(str.substring(3, 5), 10);
	var frm_yre = parseInt(str.substring(6, 10), 10);
	var ids = idss.id;
	var new_val = document.getElementById(ids).value;
	if(new_val!="")
	{
		var new_val_str = new_val.toString();
		var to_dt = parseInt(new_val_str.substring(0, 2), 10);
		var to_mt = parseInt(new_val_str.substring(3, 5), 10);
		var to_yr = parseInt(new_val_str.substring(6, 10), 10);
		var retu = false;
		var proc="yet_to";

		pastureLoop1:
			if(proc=="yet_to"){
				if (frm_yre >= to_yr) {
					proc="exce";

					if (frm_yre > to_yr) {
//						alert(frm_yre + ">" + to_yr);
//						alert(" year no problem");
						retu = true;
						break pastureLoop1;
					} else if(frm_yre == to_yr)
					{
						//alert(frm_yre + "==" + to_yr);
						if (frm_mte >= to_mt) {


							if (frm_mte > to_mt) {
								//alert(frm_mte + ">" + to_mt);
								//alert(" month no problem");
								retu = true;
								break pastureLoop1;
							} else if
							(frm_mte == to_mt)
							{
								//alert(frm_mte + "==" + to_mt);

								if (frm_dte > to_dt) {
									//alert(frm_dte + ">" + to_dt);
									retu = true;
									break pastureLoop1;
								} else {
									//alert("else   " + frm_dte + ">" + to_dt);
									retu = false;
									break pastureLoop1;
								}

							}
						}
						else
						{
							//alert("else   " + frm_mte + ">" + to_mt);
							retu = false;
							break pastureLoop1;
						}

					}

				} else {
					proc="exce";
					// alert("else "+frm_yre+">="+to_yr);
					retu = false;
				}
			}

	
		if (retu == false) {
		alert("Your Date Entry Should be Lesser than Cutoff Date!");
		document.getElementById(ids).value = "";
		document.getElementById(ids).focus();
		}
	}
		}
}
//function chk_date() 
//{
//	var cuoffdt = document.Leave_cutoff_other_details_Frm.cod.value;
//	
//	alert("cuoffdt        "+cuoffdt);
//	//var fr_arr;
//	var str=cuoffdt.toString();
//	alert("str      "+str);
//	var fr_arr=str.split("/");
//	alert("fr_arr    "+fr_arr);
//	//alert(fr_arr.length);
//	var frm_dte=fr_arr[0];
//	var frm_mte=fr_arr[1];
//	var frm_yre=fr_arr[2];
//	alert("empty");
//	alert(frm_dte+" frm_dt  "+"  frm_mt  "+frm_mte  +"  frm_yr  "+frm_yre);
//	var to_dt=0;
//	var to_mt=0;
//	var to_yr=0;
//	
//	
//	//alert(cuoffdt);
//	var last_surrender_dt = new Date(document.Leave_cutoff_other_details_Frm.last_surrender_dt.value);
//	//alert(last_surrender_dt);
//	var last_date_of_el_credit = new Date(document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.value);
//	//alert(last_date_of_el_credit);
//	var last_service_verified_dt = new Date(document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value);
//
//	if (cuoffdt<last_surrender_dt) 
//	{
//		alert("Last Surrender Date should be lesser than Cutoff Date");
//		document.Leave_cutoff_other_details_Frm.last_surrender_dt.value="";
//		document.Leave_cutoff_other_details_Frm.last_surrender_dt.focus();
//	}
//	else if (cuoffdt<last_date_of_el_credit)
//	{
//		alert("Last Date of EL Credit should be lesser than Cutoff Date");
//		document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.value="";
//		document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.focus();
//	}
//	else if(cuoffdt<last_service_verified_dt)
//	{
//		alert("Last Service Verified Date should be lesser than Cuoff Date");
//		document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value="";
//		document.Leave_cutoff_other_details_Frm.last_service_verified_dt.focus();
//		
//	}
//}
// 
 function clearAll()
 {
	 location.reload(true);
//   document.Leave_cutoff_other_details_Frm.txtEmployeeid.value="";
//   document.Leave_cutoff_other_details_Frm.emp_name.value="";
//   document.Leave_cutoff_other_details_Frm.desg_name.value="";  
//   document.Leave_cutoff_other_details_Frm.cod.value="";
//   document.Leave_cutoff_other_details_Frm.last_surrender_dt.value=""; 
//   document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.value=""; 
//   document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value=""; 
//   document.getElementById("offimg").style.display="block";
//  
//   
//   document.Leave_cutoff_other_details_Frm.txtEmployeeid.disabled=false;
//   
//   document.Leave_cutoff_other_details_Frm.CmdAdd.disabled=false;
//   document.Leave_cutoff_other_details_Frm.CmdUpdate.disabled=true;
//   document.Leave_cutoff_other_details_Frm.CmdDelete.disabled=true;
//   document.Leave_cutoff_other_details_Frm.CmdValidate.disabled=true;
//   document.Leave_cutoff_other_details_Frm.CmdClear.disabled=false;
    
 }
 
 function Exit()
 {
    self.close();
 }
 function nullCheck()
 {
	
           if((document.Leave_cutoff_other_details_Frm.txtEmployeeid.value==""))
           { 
                alert("Please Enter Employee ID");
                document.Leave_cutoff_other_details_Frm.txtEmployeeid.focus();
                return false;
           }
           else if(document.Leave_cutoff_other_details_Frm.cod.value=="" )
           { 
                alert("Please Enter the Cutoff Date");
                document.Leave_cutoff_other_details_Frm.cod.focus();
                return false;
           }
           else if(document.Leave_cutoff_other_details_Frm.last_surrender_dt.value=="" )
          { 
               alert("Please Enter the Last surrender Date");
               document.Leave_cutoff_other_details_Frm.last_surrender_dt.focus();
               return false;
          }
            
          	 else if(document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.value=="" )
             { 
                  alert("Please Enter the Last date of EL Credit");
                  document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.focus();
                  return false;
             }
           
          	 else if(document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value=="" )
             { 
                  alert("Please Enter the Last Service verified Date");
                  document.Leave_cutoff_other_details_Frm.last_service_verified_dt.focus();
                  return false;
             }
            
              return true;
  } 
 
 function nullChecknew()
 {
	 if((document.Leave_cutoff_other_details_Frm.txtEmployeeid.value==""))
       { 
          alert("Please Enter Employee ID");
          document.Leave_cutoff_other_details_Frm.txtEmployeeid.focus();
          return false;
       }
    else if(document.Leave_cutoff_other_details_Frm.cod.value=="" )
       { 
          alert("Please Enter the Cutoff Date");
          document.Leave_cutoff_other_details_Frm.cod.focus();
          return false;
       }
     else if(document.Leave_cutoff_other_details_Frm.last_surrender_dt.value=="" )
      { 
         alert("Please Enter the Last surrender Date");
         document.Leave_cutoff_other_details_Frm.last_surrender_dt.focus();
         return false;
      }
      
    	 else if(document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value=="" )
          { 
            alert("Please Enter the Last date of EL Credit");
            document.Leave_cutoff_other_details_Frm.last_service_verified_dt.focus();
            return false;
          }
    else
           {
            	   callServer('Check','null');
           }
                   
            return true;      
      
     } 
 
 function callServer(command,param)
 {
	 
        var txtEmployeeid=document.Leave_cutoff_other_details_Frm.txtEmployeeid.value;
        var cod=document.Leave_cutoff_other_details_Frm.cod.value;
        var last_surrender_dt=document.Leave_cutoff_other_details_Frm.last_surrender_dt.value;
        var last_date_of_el_credit=document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.value;
        var last_service_verified_dt=document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value;
        
      
        var url="";
        if(command=="Add")

        {

        	var flag=nullCheck();
        	if(flag==true)
        	{

        		var dt_chk=dt_cmr1();
        		if(dt_chk==true)
        		{
        			url="../../../../Leave_cutoff_other_details_serv?command=Add&txtEmployeeid="+txtEmployeeid+"&cod=" + cod+"&last_surrender_dt="+last_surrender_dt+"&last_date_of_el_credit="+last_date_of_el_credit
        			+"&last_service_verified_dt="+last_service_verified_dt;

        			var req=getTransport();
        			req.open("GET",url,true);   

        			req.onreadystatechange=function()
        			{

        				processResponse(req);
        			};   
        			req.send(null);
        		} 
        		}

        }
        else if(command=="Update")
        {
        	
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	var dt_chk=dt_cmr1();
                    	if(dt_chk==true)
                    	{

                    		url="../../../../Leave_cutoff_other_details_serv?command=update&txtEmployeeid="+txtEmployeeid+"&cod=" + cod+"&last_surrender_dt="+last_surrender_dt+"&last_date_of_el_credit="+last_date_of_el_credit
                    		+"&last_service_verified_dt="+last_service_verified_dt;
                    		var req=getTransport();
                    		req.open("GET",url,true);        
                    		req.onreadystatechange=function()
                    		{
                    			processResponse(req);
                    		};   
                    		req.send(null);
                    	}
                    }

        }
        
        else if(command=="Delete")
        {  
        	       url="../../../../Leave_cutoff_other_details_serv?command=delete&txtEmployeeid=" + txtEmployeeid;
                   var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
        }
        else if(command=="Validate")
        {
                    var flag=nullCheck();
                    if(flag==true)
                    {
                    	
                     url="../../../../Leave_cutoff_other_details_serv?command=validate&txtEmployeeid=" + txtEmployeeid+"&cod=" + cod+"&last_surrender_dt="+last_surrender_dt+"&last_date_of_el_credit="+last_date_of_el_credit
                             +"&last_service_verified_dt="+last_service_verified_dt;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
                    req.send(null);
                    }

        }
        else if(command=="Get")
        {            
        	
        	
            url="../../../../Leave_cutoff_other_details_serv?command=Get";
            seq=0;         
            var req=getTransport();
            req.open("GET",url,true); 
            req.onreadystatechange=function()
            {
               viewResponse(req);
            }   
                    req.send(null);
        }
        else if(command=="Check")
        {
                    var flag=document.Leave_cutoff_other_details_Frm.txtEmployeeid.value;
                    if(flag.length>0)
                    {
                    	 url="../../../../Leave_cutoff_other_details_serv?command=check&txtEmployeeid="+txtEmployeeid;
                    var req=getTransport();
                    req.open("GET",url,true);        
                    req.onreadystatechange=function()
                    {
                       processResponse(req);
                    }   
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
 function updateResponse(response)
 {
	 
 	var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
 	if(res=="success")
 	{
 		if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="added")
 		{
 			
 			alert("Record Added Successfully");			
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="Notadded")
 		{
 			
 			alert("Data already added for the particular Employee ID");			
 			clearAll();
 			
 		}
 		
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="update")
 		{
 			alert("Record Updated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="validate")
 		{
 			alert("Record Validated Successfully");
 			clearAll();
 			callServer('Get','null');
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="existing")
 		{
 			alert("Employee ID Already Exist");
 			clearAll();	
 			document.Leave_cutoff_other_details_Frm.txtEmployeeid.focus();		
 		}
 		else if(response.getElementsByTagName("value")[0].firstChild.nodeValue=="delete")
 		{
 	 		
 	 		alert("Record Deleted Successfully");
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
         {  
        	 response=req.responseXML.getElementsByTagName("response")[0];
           		changepagesize();
				changepage();
             
             statusflag=true;
           
         }
     }
 }
 function viewDetails(id)
 {
	
	 var jid=document.getElementById("id"+id).value;
	
	 url="../../../../Leave_cutoff_other_details_serv?command=edit&"+jid;
     var req=getTransport();
      req.open("GET",url,true);        
      req.onreadystatechange=function()
      {
         editview(req);
      }   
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
	 		var txtEmployeeid=response.getElementsByTagName("txtEmployeeid")[0].firstChild.nodeValue;
	 		var cod=response.getElementsByTagName("cod")[0].firstChild.nodeValue;
	 		var last_surrender_dt=response.getElementsByTagName("last_surrender_dt")[0].firstChild.nodeValue;
	 		var last_date_of_el_credit=response.getElementsByTagName("last_date_of_el_credit")[0].firstChild.nodeValue;
	 		var last_service_verified_dt=response.getElementsByTagName("last_service_verified_dt")[0].firstChild.nodeValue; 	
	 		var ProcessFlow=response.getElementsByTagName("ProcessFlow")[0].firstChild.nodeValue;
	 		
	 		
	 		
	 		document.Leave_cutoff_other_details_Frm.txtEmployeeid.value=txtEmployeeid;
	 		met();
	 		document.Leave_cutoff_other_details_Frm.cod.value=cod;
	 		document.Leave_cutoff_other_details_Frm.last_surrender_dt.value=last_surrender_dt;
	 		document.Leave_cutoff_other_details_Frm.last_date_of_el_credit.value=last_date_of_el_credit;
	 		document.Leave_cutoff_other_details_Frm.last_service_verified_dt.value=last_service_verified_dt;
	 	    document.getElementById("offimg").style.display="none";
	 		
	 	
	 		
	 	   document.Leave_cutoff_other_details_Frm.txtEmployeeid.disabled=true;
	 	   document.Leave_cutoff_other_details_Frm.CmdAdd.disabled=true;
	 	   document.Leave_cutoff_other_details_Frm.CmdUpdate.disabled=false;
	 	   document.Leave_cutoff_other_details_Frm.CmdDelete.disabled=false;
	 	   if(ProcessFlow=='FR')
	 	   {
	 		   document.Leave_cutoff_other_details_Frm.CmdValidate.disabled=true;
	 		   document.Leave_cutoff_other_details_Frm.CmdUpdate.disabled=true;
		 	   document.Leave_cutoff_other_details_Frm.CmdDelete.disabled=true;
		 	   
		 	  document.Leave_cutoff_other_details_Frm.txtEmployeeid.disabled=false;
	 	   }
	 	   else
	 	   {
	 		  document.Leave_cutoff_other_details_Frm.CmdValidate.disabled=false;
	 		 document.Leave_cutoff_other_details_Frm.CmdUpdate.disabled=false;   
	 		 document.Leave_cutoff_other_details_Frm.CmdDelete.disabled=false;   
	 		 
	 	   }
	 	}
	 	else
	 	{
	 		alert("Process Failure");
	 	}
	 		
 }

 
 function checkdt(t)
 {
   
     if(t.value.length==0)
     return false;
     if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
     {
       
        
         // var c=t.value.replace(/-/g,'/');
          var c=t.value;
         try{
         var f=DateFormat(t,c,event,true,'3');
         }catch(e){
         //exception  start
         
          t.value=c;
             var sc=t.value.split('/');
             var currenDay =sc[0];
             var currentMonth=sc[1];
             var currentYear=sc[2];
             
             //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
             if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
             {
             
                     alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
                     t.value="";
                     t.focus();
                     return false;
            } 
            else if(currentYear == getCurrentYear())
             {
                     if( currentMonth > getCurrentMonth())
                     {
                    	 alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
                         t.value="";
                         t.focus();
                         return false;
                     }
                     else if( currentMonth == getCurrentMonth())
                     {
                         if(currenDay > getCurrentDay() )
                         {
                        	     alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);                       
                        	     t.value="";
                                 t.focus();
                                 return false;
                         }
                     }
                     
             }
             
             t.value=c;
              if(err!=0)
                 {
                     t.value="";
                     return false;
                 }
             return true;
         
         
         //exception end
         
         }
         if( f==true)
         {
             //alert(f);
             //t.value=c.replace(/\//g,'-');
             t.value=c;
             var sc=t.value.split('/');
             var currenDay =sc[0];
             var currentMonth=sc[1];
             var currentYear=sc[2];
             //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
          
             if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
             {
             
            	     alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
                     t.value="";
                     t.focus();
                     return false;
            } 
            else if(currentYear == getCurrentYear())
             {
                     if( currentMonth > getCurrentMonth())
                     {
                    	 alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
                         t.value="";
                         t.focus();
                         return false;
                     }
                     else if( currentMonth == getCurrentMonth())
                     {
                         if(currenDay > getCurrentDay() )
                         {
                        	     
                        	     alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
                                 t.value="";
                                 t.focus();
                                 return false;
                         }
                     }
                     
             }
             
             t.value=c;
            
             return true;
             
         }
         else
         {
                 if(err!=0)
                 {
                     t.value="";
                     return false;
                 }
         }
             
     }
     else
     {
             alert('Date format  should be (dd/mm/yyyy)');
             t.value="";
             //t.focus();
             return false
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
                 return false ;
         }
        

 }
 function getCurrentYear() {
 	    var year = new Date().getYear();
 	    if(year < 1900) year += 1900;
 	    return year;
 	  }

 	  function getCurrentMonth() {
 	    return new Date().getMonth() + 1;
 	  } 

 	  function getCurrentDay() {
 	    return new Date().getDate();
 	  }
 	  
 	  
 	  function checkcurdt(t)
 	  {
 	    
 	      if(t.value.length==0)
 	          return false;
 	      if(t.value.length==10  && t.value.indexOf('/',0)==2 && t.value.indexOf('/',3)==5)
 	      {
 	        
 	         
 	          // var c=t.value.replace(/-/g,'/');
 	           var c=t.value;
 	          try{
 	          var f=DateFormat(t,c,event,true,'3');
 	          }catch(e){
 	          //exception  start
 	          
 	           t.value=c;
 	              var sc=t.value.split('/');
 	              var currenDay =sc[0];
 	              var currentMonth=sc[1];
 	              var currentYear=sc[2];
 	       
 	              //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
 	              if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
 	              {
 	              
 	            	 alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
 	                      t.value="";
 	                      t.focus();
 	                      return false;
 	             } 
 	             else if(currentYear == getCurrentYear())
 	              {
 	                      if( currentMonth > getCurrentMonth())
 	                      {
 	                    	  alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
 	                          t.value="";
 	                          t.focus();
 	                          return false;
 	                      }
 	                      else if( currentMonth == getCurrentMonth())
 	                      {
 	                          if(currenDay > getCurrentDay() )
 	                          {
 	                        	      
 	                        	      alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
 	                                  t.value="";
 	                                  t.focus();
 	                                  return false;
 	                          }
 	                      }
 	                      
 	              }
 	              
 	              t.value=c;
 	               if(err!=0)
 	                  {
 	                      t.value="";
 	                      return false;
 	                  }
 	              return true;
 	          
 	          
 	          //exception end
 	          
 	          }
 	          if( f==true)
 	          {
 	              //alert(f);
 	              //t.value=c.replace(/\//g,'-');
 	              t.value=c;
 	              var sc=t.value.split('/');
 	              var currenDay =sc[0];
 	              var currentMonth=sc[1];
 	              var currentYear=sc[2];
 	              //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
 	           
 	              if(currentYear > getCurrentYear()  || currentYear<_Service_Period_Beg_Year)
 	              {
 	              
 	            	      alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
 	                      t.value="";
 	                      t.focus();
 	                      return false;
 	             } 
 	             else if(currentYear == getCurrentYear())
 	              {
 	                      if( currentMonth > getCurrentMonth())
 	                      {
 	                    	  alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
 	                          t.value="";
 	                          t.focus();
 	                          return false;
 	                      }
 	                      else if( currentMonth == getCurrentMonth())
 	                      {
 	                          if(currenDay > getCurrentDay() )
 	                          {
 	                        	  
 	                        	      alert('Entered date should be less than current date and \n year should be greater than'+_Service_Period_Beg_Year);
 	                                  t.value="";
 	                                  t.focus();
 	                                  return false;
 	                          }
 	                      }
 	                      
 	              }
 	              
 	              t.value=c;
 	             
 	              return true;
 	              
 	          }
 	          else
 	          {
 	                  if(err!=0)
 	                  {
 	                      t.value="";
 	                      return false;
 	                  }
 	          }
 	              
 	      }
 	      else
 	      {
 	              alert('Date format  should be (dd-mm-yyyy)');
 	              t.value="";
 	              //t.focus();
 	              return false;
 	      }
 	      return true;
 	      
 	  }
 	  function noEnter(e)
 	  {
 	     
 	     isIE=document.all? 1:0
 	         
 	     keyEntry = !isIE? e.which:event.keyCode;
 	                    
 	     if(keyEntry=='38')
 	     {
 	       return false;
 	     }
 	  }


function dt_cmr1_blur22(dt1_id,dt2_id,proc)
{
 		//alert("cuoffdt");
 			var str;
 			var process=proc;
 			//try{
 			 //str=path.split('>');
 			 //process='>';
 			//}
 			//catch(e)
 			//{
 			//alert("catch exec");
 			//str=path.split('<');
 			//process='<';
 			//}
 			
 			
 			//dt1_id,dt2_id
 			if(process=='>')
 			{
 				var cuoffdt = document.getElementById(dt1_id).value;
 				
 				//var ids = idss.id;
 				var new_val = document.getElementById(dt2_id).value;
 				if(new_val!="" && cuoffdt!="")
 				{
 				var str = cuoffdt.toString();
 				//var fr_arr = str.split("/");
 				var frm_dte = parseInt(str.substring(0, 2), 10);
 				var frm_mte = parseInt(str.substring(3, 5), 10);
 				var frm_yre = parseInt(str.substring(6, 10), 10);
 					var new_val_str = new_val.toString();
 					var to_dt = parseInt(new_val_str.substring(0, 2), 10);
 					var to_mt = parseInt(new_val_str.substring(3, 5), 10);
 					var to_yr = parseInt(new_val_str.substring(6, 10), 10);
 					var retu = false;
 					var proc="yet_to";
 			
 					pastureLoop1:
 						if(proc=="yet_to")
 						{
 							if (frm_yre >= to_yr) 
 							{
 								proc="exce";
 			
 								if (frm_yre > to_yr) 
 								{
 									//alert(frm_yre + ">" + to_yr);
 									//alert(" year no problem");
 									retu = true;
 									break pastureLoop1;
 								} else if(frm_yre == to_yr)
 								{
 									//alert(frm_yre + "==" + to_yr);
 									if (frm_mte >= to_mt) 
 									{
 			
 			
 										if (frm_mte > to_mt) 
 										{
 											//alert(frm_mte + ">" + to_mt);
 											//alert(" month no problem");
 											retu = true;
 											break pastureLoop1;
 										} else if
 										(frm_mte == to_mt)
 										{
 											//alert(frm_mte + "==" + to_mt);
 			
 											if (frm_dte > to_dt) 
 											{
 												//alert(frm_dte + ">" + to_dt);
 												retu = true;
 												break pastureLoop1;
 											} else 
 											{
 												//alert("else   " + frm_dte + ">" + to_dt);
 												retu = false;
 												break pastureLoop1;
 											}
 			
 										}
 									}
 									else
 									{
 										//alert("else   " + frm_mte + ">" + to_mt);
 										retu = false;
 										break pastureLoop1;
 									}
 			
 								}
 			
 							} else {
 								proc="exce";
 								 //alert("else "+frm_yre+">="+to_yr);
 								retu = false;
 							}
 						}
 			
 				
 					/*if (retu == false) 
 					{
 					alert("dt1 lesser < then dt2");
 					//document.getElementById(ids).value = "";
 					//document.getElementById(ids).focus();
 					}
 					else
 					{
 					alert(" dt1 >greater then dt2");
 					} */
 					
 				}
 				return retu;
 			}
 			else if(process=='<')
 			{
 			//alert("less then");
 			var cuoffdt = document.getElementById(dt1_id).value;
 				
 				//var ids = idss.id;
 				var new_val = document.getElementById(dt2_id).value;
 				if(new_val!="" && cuoffdt!="")
 				{
 				var str = cuoffdt.toString();
 				//var fr_arr = str.split("/");
 				var frm_dte = parseInt(str.substring(0, 2), 10);
 				var frm_mte = parseInt(str.substring(3, 5), 10);
 				var frm_yre = parseInt(str.substring(6, 10), 10);
 					var new_val_str = new_val.toString();
 					var to_dt = parseInt(new_val_str.substring(0, 2), 10);
 					var to_mt = parseInt(new_val_str.substring(3, 5), 10);
 					var to_yr = parseInt(new_val_str.substring(6, 10), 10);
 					var retu = false;
 					var proc="yet_to";
 			
 					pastureLoop1:
 						if(proc=="yet_to")
 						{
 							if (frm_yre <= to_yr) 
 							{
 								proc="exce";
 			
 								if (frm_yre < to_yr) 
 								{
 									//alert(frm_yre + ">" + to_yr);
 									//alert(" year no problem");
 									retu = true;
 									break pastureLoop1;
 								} else if(frm_yre == to_yr)
 								{
 									//alert(frm_yre + "==" + to_yr);
 									if (frm_mte <= to_mt) 
 									{
 			
 			
 										if (frm_mte < to_mt) 
 										{
 											//alert(frm_mte + ">" + to_mt);
 											//alert(" month no problem");
 											retu = true;
 											break pastureLoop1;
 										} else if
 										(frm_mte == to_mt)
 										{
 											//alert(frm_mte + "==" + to_mt);
 			
 											if (frm_dte < to_dt) 
 											{
 												//alert(frm_dte + ">" + to_dt);
 												retu = true;
 												break pastureLoop1;
 											} else 
 											{
 												//alert("else   " + frm_dte + ">" + to_dt);
 												retu = false;
 												break pastureLoop1;
 											}
 			
 										}
 									}
 									else
 									{
 										//alert("else   " + frm_mte + ">" + to_mt);
 										retu = false;
 										break pastureLoop1;
 									}
 			
 								}
 			
 							} else {
 								proc="exce";
 								 //alert("else "+frm_yre+">="+to_yr);
 								retu = false;
 							}
 						}
 			
 				
 					//if (retu == false) 
 					//{
 					//alert("dt1 greater  then dt2");
 					//document.getElementById(ids).value = "";
 					//document.getElementById(ids).focus();
 					//}
 					//else
 					//{
 					//alert(" dt1 < then dt2");
 					//}
 					
 				}
 				return retu;
 			}
 		}

 		

     
	  
	  