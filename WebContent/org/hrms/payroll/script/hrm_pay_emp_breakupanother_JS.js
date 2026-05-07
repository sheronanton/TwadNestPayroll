var xmlhttp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response;
var pagesize = 10;
var maxlen=0;


var browserName=navigator.appName; 
var brow="";
//alert("my browser name is "+ browserName);
if (browserName=="Netscape")
{ 
 //alert("Hi Netscape User!");
 brow="nets";
}
else if (browserName=="Microsoft Internet Explorer")
{ 
 
	 brow="iex";
 // alert("Hi, Explorer User!");
 }
 

var winemp=null;

//pop-up menu creation
function servicepopupSR()
{

	if (winemp && winemp.open && !winemp.closed) 
	{
		winemp.resizeTo(500,600);
		winemp.moveTo(200,200); 
		winemp.focus();
		return ;
	}
	// alert('test');
	winemp= window.open("../../../../org/hrms/payroll/jsp/pay_fix_emps_only.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
	winemp.moveTo(250,250);  
	winemp.focus();

}

//load emp name and designation
function doParentEmp(emp,name,designation)
{
	// document.frmCurrentPosting.txtEmployeeid.value=emp;
	document.getElementById("txtEmployeeid").value=emp;
	document.getElementById("emp_name").value=name;
	document.getElementById("desg").value=designation;
	if(document.getElementById("txtEmployeeid").value!="")
	{
		// alert("not null in empid");
		// document.func_as_pay_ele_form.pay_type.focus();
		met();



	}
	return true;
	// payband();
	// doFunction('loadempedit','null');
}
var empn=0;

//onblur emp id for load designation
function met()
{

//var cc=call("Check");
//var cond=false;
var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
var url="../../../../pay_fix_emps_only?Command=loadempedit&txtEmployeeid="+empid;
   var req=getxmlhttpObject();
  
   req.open("GET",url,true);        
   req.onreadystatechange=function()
   {
   	 if(req.readyState==4)
        {
          if(req.status==200)
          { 
               
               var response=req.responseXML.getElementsByTagName("response")[0];
                
                var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
                if(flag=="Success")
                {
                	//cond= true;
                	


                	// alert("met fn onblur calling");
                	// document.func_as_pay_ele_form.pay_type.focus();
                	xmlhttp = getxmlhttpObject();
                	if (xmlhttp == null) {
                		alert("Your borwser doesnot support AJAX");
                		return;
                	}
                	// alert("under method");
                	empn=document.getElementById("txtEmployeeid").value;
                	var offid=document.getElementById("off_id").value;
                	if(empn=="")
                	{
                	}else
                	{
                		var urlhh="../../../../EmpSelectionPopupforOffice?Command=loadempedit&txtEmployeeid="+empn;
                		
                		xmlhttp.open("GET", urlhh, true);
                		xmlhttp.onreadystatechange = function()
                		{
                			if(xmlhttp.readyState==4)
                			{
                				if(xmlhttp.status==200)
                				{ 
                					// stopwaiting(document.HRM_EmpSearch);
                					var responsee=xmlhttp.responseXML.getElementsByTagName("response")[0];

                					var flag=responsee.getElementsByTagName("flag")[0].firstChild.nodeValue;
                					if(flag=="failure")
                					{
                						clear1();
                						alert("Sorry! Employee ID Not Found");

                					}
                					else if(flag=="Success")
                					{
                						
                						if(document.getElementById("off_id").value==responsee.getElementsByTagName("Office_Id")[0].firstChild.nodeValue)
                						{
                							document.getElementById("emp_name").value=responsee.getElementsByTagName("empn")[0].firstChild.nodeValue;
                							document.getElementById("desg").value=responsee.getElementsByTagName("Designation")[0].firstChild.nodeValue;

                							payband();
                						}
                						else
                						{
                							alert("Employee ID not belongs to this Office.");
                							clear1();
                						}

                					}
                				}
                			}

                		};
                		xmlhttp.send(null);


                	}

                	return true;

                }
                else
                {
               	 alert("This Employee ID has Not in PayFixation record.");
               	 document.func_as_pay_ele_form.txtEmployeeid.value="";
               //	cond= false;
                }
          }
        }
   };
   req.send(null);
 //if(cond==true)
//{}
 //else{
	// alert("cc false from call check");
// }

}
//load payband details
function payband()
{


	// alert("payband calling");
	xmlhtt = getxmlhttpObject();
	if (xmlhtt == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	// alert("under method");
	empn=document.getElementById("txtEmployeeid").value;
	// var offid=document.getElementById("off_id").value;
	// alert(empn);
	if(empn=="")
	{
	}else
	{
		var ulhh = "../../../../emp_app_pay_ele_mst?command=payband&txtEmployeeid=" + empn;
		// alert("add url is"+ulhh);
		xmlhtt.open("GET", ulhh, true);
		xmlhtt.onreadystatechange = function()
		{
			// alert(xmlhtt.readyState);
			if(xmlhtt.readyState==4)
			{

				if(xmlhtt.status==200)
				{ 
					// alert("status ok");
					// stopwaiting(document.HRM_EmpSearch);
					var respoee=xmlhtt.responseXML.getElementsByTagName("response1")[0];
					var cond=respoee.getElementsByTagName("command1")[0].firstChild.nodeValue;
					var fg=respoee.getElementsByTagName("flag1")[0].firstChild.nodeValue;
					if(cond=="payband")
					{
						if(fg=="failure")
						{
							clear1();
							alert("Sorry! Employee ID Not Found");

						}
						else if(fg=="Success")
						{

							document.getElementById("pay_band").value=respoee.getElementsByTagName("pay_band_id")[0].firstChild.nodeValue;
							document.getElementById("grade_pay").value=respoee.getElementsByTagName("gradepay")[0].firstChild.nodeValue;
							// call('geting');
							// alert("under paypand calling getting");

						}
					}
				}

				// alert(xmlhtt.status);
			}

		};
		xmlhtt.send(null);
	}
	return true;
}

function loadMonth3()
{

	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   document.getElementById("smonth").value=document.getElementById("mon").value;
   getBreakup();

}
function loadMonth()
{
	
	var sales_year=document.getElementById("syear").value;
	var length=sales_year.length;
	//alert(length);
	if(length!=4)
		alert("Check it your Year ")
	
	
    var dt=new Date();
    var year=dt.getFullYear();
    var month=dt.getMonth();
    month=month+1;
    var sales_year=document.getElementById("syear").value;
    var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
    var sales_month=document.getElementById("smonth");
    if(sales_year!=year){
    	       month=12;
    	    
    }
       
    
   var child=sales_month.childNodes;
   for(var c=child.length-1;c>1;c--)
   {
       sales_month.removeChild(child[c]);
   }
    for(i=0;i<month;i++)
    {
        var opt =document.createElement("option"); 
        var text=document.createTextNode(monthNames[i]);
        
        opt.setAttribute("value",i+1);
        opt.appendChild(text);
        sales_month.appendChild(opt);
       
    }
    
   
   
}



//press only numbers
function isNumberKey(evt)
{
	var charCode = (evt.which) ? evt.which : evt.keyCode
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

//xml ajax object creation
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

//xml ajax responce method
function stateChanged() {

//	alert(xmlhttp.readyState+ " "+xmlhttp.status); if (xmlhttp.readyState == 4) {
	if (xmlhttp.status == 200) {

		response = xmlhttp.responseXML.getElementsByTagName("response")[0]; 
		command =response.getElementsByTagName("command")[0].firstChild.nodeValue;
		// alert(command);
		flag =  response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if (command =="get22") 
		{
			if (flag == 'success')
			{

				// changepagesize(); // changepage();
			} else 
			{ 
				clear1();

				alert("Failure in loading values"); }



		}else if (command == "Add") 
		{
			if (flag == 'success')
			{ 
				alert("Added Successfully");
				clear1();
			} 
			else
			{
				alert("Added Failure");
				clear1();
			}
		}
		else if (command == "Update") 
		{ 
			if (flag == 'success') 
			{ 
				changepage();
				alert("Update Successfully");
				document.func_as_pay_ele_form.update.disabled =	true;
				document.func_as_pay_ele_form.delete1.disabled = true;

			// document.func_as_pay_ele_form.code.disabled = false;
			document.func_as_pay_ele_form.validate.disabled = true; 
			clear1();

		} else alert("Failure in Update");
			} 
		else if (command == "Delete")
		{ 
			if(flag == 'success')
			{

			changepage();

			// document.func_as_pay_ele_form.code.disabled = false;
			document.func_as_pay_ele_form.validate.disabled = true; alert("Deleted    Successfully"); clear1();

			document.func_as_pay_ele_form.update.disabled = true;
			document.func_as_pay_ele_form.delete1.disabled = true;
			//document.func_as_pay_ele_form.add.disabled = false;
		} else { alert("Not success in Delete"); }
		} else if (command == "validate") {

			if (flag == 'success') {

				// changepage();

				// document.func_as_pay_ele_form.code.disabled = false;
				document.func_as_pay_ele_form.validate.disabled = true;

				alert("validated Successfully");


				clear1(); 
				// document.func_as_pay_ele_form.update.disabled = true;
				// document.func_as_pay_ele_form.delete1.disabled = true;
				//document.func_as_pay_ele_form.add.disabled = false;
			} else { alert("Validation Failure"); }
		}
	} }
//}
//clear drop down
function clear1() {
	
	var arrlen=checkkval.length;
	for(var lm=0;lm<arrlen;lm++)
	{
		checkkval.pop();
	}
	// newarray=null;
	var arrlenn=newarray.length;
	for(var lm=0;lm<arrlenn;lm++)
	{
		newarray.pop();
	}
	check_selected=0;
	tempche=0;
	tempradi=0;
	document.func_as_pay_ele_form.txtEmployeeid.disabled = false;
	document.func_as_pay_ele_form.txtPayEleType.disabled = false;
	document.func_as_pay_ele_form.txtPayEleSub.disabled = false;
	
	var tlssist = document.getElementById("tblload");
	try {
		tlssist.innerHTML = "";
	} catch (e) {
		tlssist.innerText = "";
	}
	var leva = document.getElementById("tablevalues");
	leva.style.display = 'none';
	document.func_as_pay_ele_form.txtPayEleType.selectedIndex = 0;
	document.func_as_pay_ele_form.txtPayEleSub.selectedIndex = 0;
	
	document.getElementById("smonth").value="";
	
	
	 document.getElementById("pay_breakup").options[0].selected='---Select Report Breakup ---';
	   	  document.getElementById("pay_breakup").length=1;
	
	
	// document.func_as_pay_ele_form.v_type[0].checked=true;
	document.func_as_pay_ele_form.txtPayEleSub.length=1;
	//document.func_as_pay_ele_form.add.disabled = false;
	// document.func_as_pay_ele_form.update.disabled = true;
	// document.func_as_pay_ele_form.delete1.disabled = true;
	//document.func_as_pay_ele_form.validate.disabled = false;


}
var idlen=0;

//
function Load_SubType(){
	if(document.getElementById('txtEmployeeid').value=="")
	{
		alert("Please Enter Employee ID");
		document.getElementById('txtEmployeeid').focus();
		return false;
	}
	var Caty=document.getElementById('txtPayEleType').value;
	if(Caty!=0){
		url="../../../../HRM_Pay_Element_Config?command=SubType&txtPayEleType=" + Caty;
		var req=getxmlhttpObject();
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
							//required
							if( brow=="nets")
							{
								opt.setAttribute('value',INSTN_ID);
								//tr_freze.setAttribute("class","freeze");
								//tr.setAttribute("class","light");
							}else if(brow=="iex")
							{
								opt.value=INSTN_ID;
								//tr.setAttribute("className","light");
								//tr_freze.setAttribute("className","freeze");
							}
							//opt.setAttribute('value',INSTN_ID);
							opt.innerHTML =INSTN_NAME;
							document.forms["func_as_pay_ele_form"].elements["txtPayEleSub"].appendChild(opt);
						}
					}
				}
			}
		};   
		req.send(null);
	}
}

var newarray=new Array();
//load value type 
function Load_Name(){
	
	document.getElementById("txtPayEleType").selectedIndex=0;
	document.getElementById("txtPayEleSub").selectedIndex=0;
	var tlssist = document.getElementById("tblload");
	try {
		tlssist.innerHTML = "";
	} catch (e) {
		tlssist.innerText = "";
	}
	
	
	radio_selected=0;
	check_selected=0;

	// document.getElementById('txtPayCode').length = 1;
	var Caty=document.func_as_pay_ele_form.txtPayEleSub.value;
	if(Caty!=0)
	{
		url="../../../../HRM_Pay_Element_Config?command=EleName&txtPayEleType=" + Caty;
		var req=getxmlhttpObject();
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
						// newarray=null;
						var arrlen=newarray.length;
						for(var lm=0;lm<arrlen;lm++)
						{
							newarray.pop();
						}
						// alert(newarray.length);

						var leva = document.getElementById("tablevalues");
						leva.style.display = 'block';

						var tlssist = document.getElementById("tblload");
						try {
							tlssist.innerHTML = "";
						} catch (e) {
							tlssist.innerText = "";
						}


						idlen = response.getElementsByTagName("PAY_ELEMENT_ID").length;
						// alert("length is "+idlen);
						for (var i = 1; i <= idlen; i++) {
							var tr = document.createElement("TR");



							var anc = document.createElement("A");
							try
							{
								// alert("under loop");
								var disp=response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
								var ids=response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
								newarray.push(ids);
								
								if( brow=="nets")
								{
									tr.setAttribute("id",ids+"_tr");
									//opt.setAttribute('value',INSTN_ID);
									//tr_freze.setAttribute("class","freeze");
									//tr.setAttribute("class","light");
								}else if(brow=="iex")
								{
									tr.setAttribute("id",ids+"_tr");
								}
								//tr.setAttribute("id",ids+"_tr");
								var td = document.createElement("TD");
								var newRadioButton = document.createElement("INPUT");
								newRadioButton.type="CHECKBOX";
								newRadioButton.name=ids;
								newRadioButton.id=ids;
								//newRadioButton.value=0;
								newRadioButton.onclick=checkfn;
								td.appendChild(newRadioButton);
								// tr.appendChild(td);
								// var td1=document.createElement("TD");
								// var td2 = document.createElement("TD");
								var disp = document.createTextNode(disp);
								td.appendChild(disp);

								if(i%2==0)
								{
									//required
									if( brow=="nets")
									{
										tr.setAttribute("class","light");
									}else if(brow=="iex")
									{
										tr.setAttribute("className","light");
									}
									//panel.setAttribute("className", "iWindow");
									//tr.setAttribute("class","light");
									//alert("i is even");
								}
								else
								{
									//tr.setAttribute("class","disab");
									//alert("i is odd");
								}
								tr.appendChild(td);
								// alert("loaded tr");

								var td21 = document.createElement("TD");

								var td22 = document.createElement("TD");
								var td23 = document.createElement("TD");

								/*if(i%2==0)
								{
									//td.setAttribute("class","light");
									//alert("i is even");
									td21.setAttribute("class","light");
									td23.setAttribute("class","light");
								}
								else
								{
									td22.setAttribute("class","light");
									//tr.setAttribute("class","disab");
									//alert("i is odd");
								}*/

								//td23.setAttribute("class","disab");
								//td22.setAttribute("class","disab");
								//td22.class= 'tdH';
								var radioinput = document.createElement("INPUT");

								radioinput.type="RADIO";
								radioinput.name=ids+"rad";
								radioinput.id=ids+"rad";
								radioinput.value="CFG";
								radioinput.disabled="true";
								// radioinput.setAttribute('disabled',false);
								radioinput.onclick=setShempfn;
								td21.appendChild(radioinput);


								var disp_CFG = document.createTextNode("CONFIGURATION     ");

								td21.appendChild(disp_CFG);
								// td22.appendChild(&nbps;&nbps;);
								tr.appendChild(td21);


								var radioinput2 = document.createElement("INPUT");
								radioinput2.type="RADIO";
								radioinput2.name=ids+"rad";
								radioinput2.id=ids+"rad";
								radioinput2.value="DIR";
								radioinput2.disabled="true";
								// radioinput2.setAttribute('disabled',false);
								// radioinput2.selected="selected";
								radioinput2.onclick=setShempfn;
								td22.appendChild(radioinput2);
								tr.appendChild(td22);

								var disp_DIR = document.createTextNode("DIRECT     ");


								td22.appendChild(disp_DIR);

								tr.appendChild(td22);


								var radioinput3 = document.createElement("INPUT");
								radioinput3.type="RADIO";
								radioinput3.name=ids+"rad";
								radioinput3.id=ids+"rad";
								radioinput3.value="LAN";
								radioinput3.disabled="true";

								radioinput3.onclick=setShempfn;
								td23.appendChild(radioinput3);
								tr.appendChild(td23);

								var disp_DIR = document.createTextNode("LOAN");
								td23.appendChild(disp_DIR);
								tr.appendChild(td23);

								tlssist.appendChild(tr);




							}
							catch(Ex)
							{

							}
						}

						Load_selected();
					}
				}
			}
		};   
		req.send(null);

	}

}

function Load_selected(){

	var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
	var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.selectedIndex;
	// alert(txtPayEleType);
	if(txtPayEleType==0)
	{
		alert("Please select Pay Element Type");
		document.func_as_pay_ele_form.txtPayEleType.focus();
		return false;
	}


	var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.selectedIndex;
	// alert(txtPayEleSub);
	if(txtPayEleSub==0)
	{
		alert("Please select Pay Element Sub Type");
		document.func_as_pay_ele_form.txtPayEleSub.focus();
		return false;
	}
	// txtEmployeeid = document.getElementById("txtEmployeeid").value;
	var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.value;
	var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.value;
	url = "../../../../emp_app_pay_ele_mst?command=Delete&txtEmployeeid=" + empid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub;
	// alert(url);
	var req=getxmlhttpObject();
	req.open("GET",url,true);   
	req.onreadystatechange=function()
	{
		if(req.readyState==4)
		{ 
			if(req.status==200)
			{
				var response=req.responseXML.getElementsByTagName("response")[0];
				var command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
				var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
				if(command=="selected")
				{
					if(res=="success")
					{
						var len = response.getElementsByTagName("pay_element_id").length;
						for(var i=0;i<len;i++)
						{
							var pay_element_id=response.getElementsByTagName("pay_element_id")[i].firstChild.nodeValue;
							
							var element_value_type=response.getElementsByTagName("element_value_type")[i].firstChild.nodeValue;
							var vali=response.getElementsByTagName("vali")[i].firstChild.nodeValue;
							var docheck=document.getElementById(pay_element_id);
							docheck.checked=true;
							var radiosel=pay_element_id+"rad";
							var radiosel_obj=document.getElementsByName(radiosel);
							var ln= radiosel_obj.length;

							for(var m=0;m<ln;m++)
							{

								if(radiosel_obj[m].value==element_value_type)
								{
								
									var nm=pay_element_id+"_tr";

									var tr_freze=document.getElementById(nm);
								
									
									if( brow=="nets")
									{
										tr_freze.setAttribute("class","freeze");
										
									}else if(brow=="iex")
									{
										
										tr_freze.setAttribute("className","freeze");
									}
									
									
									radiosel_obj[m].checked=true;
									
									
									}
							}
							if(vali=='DISABLE')
							{
								docheck.disabled=true;
							}
							else
							{
								for(var k=0;k<ln;k++)
								{
									radiosel_obj[k].disabled=false;
								}
								call_chek(pay_element_id);

							}

						}


					}
				}
			}
		}
	};   
	req.send(null);

}

var check_selected=-1;
var checkfn=function()
{


	var dis=this.id;
	var dis_new= document.getElementById(dis);
	tempstr=(this.id)+"rad";
	if (dis_new.checked==true)
	{
		
			var radio_box= document.getElementsByName(tempstr);

			for(var it=0;it<radio_box.length;it++)
				radio_box[it].disabled=false;
			call_chek(dis);
			check_selected=check_selected+1;
		
	}
	if(dis_new.checked==false)
	{
		
		check_selected=0;
		var radio_box= document.getElementsByName(tempstr);
		for(var it=0;it<radio_box.length;it++)
		{
			radio_box[it].disabled=true;
			radio_box[it].checked=false;
		}
	}


};

var setShempfn=function()
{
	//alert("radio button clicked");
	var selected_radio=this.id;
	var vals=this.value;
	//alert(vals);
	// alert("selectd radio"+selected_radio);
	var nm=document.getElementsByName(selected_radio);
	 //alert("nm length"+nm.length);
	for(var n=0;n<nm.length;n++)
	{
		//nm[n].checked=true;
		if(nm[n].value==vals)
		{
			//alert("radio enabled");
			nm[n].checked=true;
			check_selected=check_selected-1;
		}else if(nm[n].value!=vals)
		{
			nm[n].checked=false;
		}

	}


};

//radioval.length=30;

function call_chek(nn)
{
//alert("call_chek"+nn);

	url = "../../../../emp_app_pay_ele_mst?command=Check&typein=" + nn;
	//alert("url us"+url);
	var riieq=getxmlhttpObject();
	riieq.open("GET",url,true);        
	riieq.onreadystatechange=function()
	{
		if(riieq.readyState==4)
		{ 
			if(riieq.status==200)
			{
				var response=riieq.responseXML.getElementsByTagName("response")[0];
				//alert(response);
				// var
				// command=response.getElementsByTagName("command")[0].firstChild.nodeValue;
				var res=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
				if(res=="avail")
				{

				}
				else if(res=="no")
				{
					//alert("no also avail");
					var kk=nn+"rad";
					var radiox= document.getElementsByName(kk);

					for(var it=0;it<radiox.length;it++)
					{

						if(radiox[it].value=="CFG")
						{
							radiox[it].disabled=true;

						}
					}

				}
			}
		}

	};   
	riieq.send(null);
}

var checkkval=new Array();  
var tempche=0;
var tempradi=0;
function getarray()
{
	// newarray
	// checkkval=null;
	// alert(newarray.length);
	for(var ii=0;ii<newarray.length;ii++)
	{

		var tempid=document.getElementById(newarray[ii]);
		// alert("tempid"+tempid.checked);
		if(tempid.checked==true)
		{
			tempche=tempche+1;

			var tre=(newarray[ii])+"rad";
           
			var ele=document.getElementsByName(tre);
		  
           
			for(var n=0;n<ele.length;n++)
			{
				if(ele[n].checked==true)
				{
					tempradi=tempradi+1;
					var sele_val=ele[n].value;
					
					var strval=tre+'-'+sele_val;
					
					checkkval.push(strval);
				}

			}



		}

	}

}


function call(command) {

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var code, pay_element_id,desc,sh_desc,percent,remark;
	var url = "";
	if (command == "Add") {
		getarray();
		if(tempradi!=tempche)
		{
			alert("Please Choose Value Type");
			tempche=0;
			tempradi=0;
			return false;
		}


		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.selectedIndex;
		// alert(txtPayEleType);
		if(txtPayEleType==0)
		{
			alert("Please select Pay Element Type");
			document.func_as_pay_ele_form.txtPayEleType.focus();
			return false;
		}


		var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.selectedIndex;
		// alert(txtPayEleSub);
		if(txtPayEleSub==0)
		{
			alert("Please select Pay Element Sub Type");
			document.func_as_pay_ele_form.txtPayEleSub.focus();
			return false;
		}


		// alert("sub value"+txtPayEleSub);
		var Strtotal="";
		if(checkkval.length!=0)
		{
			Strtotal=checkkval.join();
		}
		else
		{
			Strtotal="dataempty";
		}
		// radioval=null;
		// alert("my string is "+Strtotal);




		if(empid=="")
		{
			alert("Enter Employee ID");
			document.func_as_pay_ele_form.pay_type.txtEmployeeid.focus();
			return false;
		}

		else {
		

			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.value;
			var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.value;

			url = "../../../../emp_app_pay_ele_mst?command=Add&txtEmployeeid=" + txtEmployeeid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub+"&Strtotal="+ Strtotal;
			alert(url);
			xmlhttp.open("GET", url, true);
			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			
		}
	} 

	else if (command == "geting") {


		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var typee=document.func_as_pay_ele_form.pay_type.selectedIndex;
		var vals=document.func_as_pay_ele_form.pay_type.value;

		if(empid=="")
		{
			alert("Enter Employee ID");
			document.func_as_pay_ele_form.pay_type.selectedIndex=0;
			return false;
		}
		else
			if (typee==0)
			{
				alert("Choose Pay Element Type");
				document.func_as_pay_ele_form.pay_type.selectedIndex=0;
				return false;
			}

		url = "../../../../emp_app_pay_ele_mst?command=geting&empid="+ empid+"&typee="+ vals;

		xmlhttp.open("GET", url, true);
		xmlhttp.onreadystatechange = stateChanged;
		xmlhttp.send(null);

	}
	else if(command=="SubType")
	{
		var flag=document.func_as_pay_ele_form.txtPayEleType.value;
		if(flag!=0)
		{
			url="../../../../HRM_Pay_Element_Config?command=check&txtPayEleType=" + txtPayEleType;
			var req=getxmlhttpObject();
			req.open("GET",url,true);        
			req.onreadystatechange=function()
			{
				processResponse(req);
			};   
			req.send(null);
		}
		else { 
			document.func_as_pay_ele_form.txtPayEleType.value=0;
			alert("Please Select Pay Element Type");
			document.func_as_pay_ele_form.txtPayEleType.focus();
		}
	}
	else if(command=="Check")
	{

	

	}
	else if (command == "validate") {
		getarray();
		if(tempradi!=tempche)
		{
			alert("Please Choose Value Type");
			tempche=0;
			tempradi=0;
			return false;
		}
		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.selectedIndex;
		// alert(txtPayEleType);
		if(txtPayEleType==0)
		{
			alert("Please select Pay Element Type");
			document.func_as_pay_ele_form.txtPayEleType.focus();
			return false;
		}


		var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.selectedIndex;
		// alert(txtPayEleSub);
		if(txtPayEleSub==0)
		{
			alert("Please select Pay Element Sub Type");
			document.func_as_pay_ele_form.txtPayEleSub.focus();
			return false;
		}


		// alert("sub value"+txtPayEleSub);

		var Strtotal="";
		if(checkkval.length!=0)
		{
			Strtotal=checkkval.join();
		}
		else
		{
			alert("Sorry! Not Possible To Validated.");
			Strtotal="dataempty";
			return false;
		}

		// alert("my string is "+Strtotal);


		if(empid=="")
		{
			alert("Enter Employee ID");
			document.func_as_pay_ele_form.pay_type.txtEmployeeid.focus();
			return false;
		}

		else {
			// check();

			txtEmployeeid = document.getElementById("txtEmployeeid").value;
			var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.value;
			var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.value;

			url = "../../../../emp_app_pay_ele_mst?command=validate&txtEmployeeid=" + txtEmployeeid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub+"&Strtotal="+ Strtotal;


			xmlhttp.open("GET", url, true);

			xmlhttp.onreadystatechange = stateChanged;
			xmlhttp.send(null);
			// max();

		} 
	}

}
