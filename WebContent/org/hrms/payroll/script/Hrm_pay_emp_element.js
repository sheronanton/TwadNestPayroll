
var com_id=0;
seq=0;
var checkkval=new Array();  
var newarray1= new Array();


function getTransport()
{
var req=false;
try
{
req=new ActiveXObject("Msxml2.XMLHTTP");
}catch(e1)
 {
    try{
    req=new ActiveXObject("Microsoft.XMLHTTP");
    }
    catch(e2)
    {
    req=false;
    }
 }
    if(!req && typeof XMLHttpRequest!='undefined')
        {
        req=new XMLHttpRequest();
        }
   return req;
}    


function getArrData()
{
	
	
	
	for(var ii=0;ii<newarray1.length;ii++)
	{
		var tempid=document.getElementById(newarray1[ii]);
		//alert(tempid.checked);
		
				
		if(tempid.checked==true)
		{
			tempche=tempche+1;

			var tre=(newarray1[ii])+"cgy";
			var payval=(newarray1[ii])+"value";
            
			var ele=document.getElementsByName(tre);
		    var payval=document.getElementsByName(payval);
           
			for(var n=0;n<ele.length;n++)
			{
				
					tempradi=tempradi+1;
					var sele_val=ele[n].value;
					var val_pay=payval[n].value;
					if(val_pay=="")
						val_pay=0;
					
					
					var strval=tre+'-'+sele_val+'-'+val_pay;
					checkkval.push(strval);
				

			}

		}

	}


}




function getBreakup()
{
	
	
	 document.getElementById("pay_breakup").options[0].selected='---Select Reporting Breakup---';
	   	  document.getElementById("pay_breakup").length=1;
	   	  document.getElementById("txtPayEleType").selectedIndex=0;
	   	 document.getElementById("txtPayEleSub").selectedIndex=0;
	   	  
	
	var txtEmployeeid=document.getElementById("txtEmployeeid").value;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	   var url="../../../../Hrm_pay_emp_element?command=Breakup&employee="+txtEmployeeid+"&syear="+syear+"&smonth="+smonth;
       var req=getTransport();
       req.open("POST",url,true);
       req.onreadystatechange=function()
       { 
           GettingData(req);
       }
       req.send(null);
	
	
}
function GettingData(req)
{
    if(req.readyState==4)
    {
      if(req.status==200)
       {   
    	  
           
           var baseResponse=req.responseXML.getElementsByTagName("response")[0];
           var tagCommand=baseResponse.getElementsByTagName("command")[0];
           var command=tagCommand.firstChild.nodeValue;
           
           if(command=="Breakupno")
           {
        	   var breaklength=baseResponse.getElementsByTagName("breakup").length;
        	  
               var itemcombo=document.getElementById("pay_breakup");
               for(var i=0;i<=breaklength;i++)
               {
                  var breakupno=baseResponse.getElementsByTagName("breakup")[i].firstChild.nodeValue;
                  var period=baseResponse.getElementsByTagName("period")[i].firstChild.nodeValue;
                  var opt =document.createElement("option"); 
                  var text=document.createTextNode(breakupno+"-"+period);
                  opt.setAttribute("value",breakupno);
                  opt.appendChild(text);
                  itemcombo.appendChild(opt);  
               }
        	   
        	   
           }
           
           
           
       }
    }
	
}


function gettingpayElement()
{
	var txtPayEleType=document.getElementById("txtPayEleType").value;

	var Caty=document.func_as_pay_ele_form.txtPayEleSub.value;
	if(Caty!=0)
	{
		url="../../../../HRM_Pay_Element_Config?command=EleName&txtPayEleType=" + Caty;
		
		var req=getxmlhttpObject();
		req.open("GET",url,true);   
		 req.onreadystatechange=function()
	       { 
			 processed(req);
	       }
	       req.send(null);
	}
}




function processed(req)
{
	

		if(req.readyState==4)
		{ 
			if(req.status==200)
			{  
				var response=req.responseXML.getElementsByTagName("response")[0];
				var res=response.getElementsByTagName("status")[0].firstChild.nodeValue;
				if(res=="success")
				{
					
					var arrlen=newarray1.length;
					
					for(var lm=0;lm<arrlen;lm++)
					{
						newarray1.pop();
					}
					
					var leva = document.getElementById("tablevalues");
					leva.style.display = 'block';

					var tlssist = document.getElementById("tblload");
					try {
						tlssist.innerHTML = "";
					} catch (e) {
						tlssist.innerText = "";
					}
					
					idlen = response.getElementsByTagName("PAY_ELEMENT_ID").length;
					
					for (var i = 0; i <= idlen; i++) {
						var tr = document.createElement("TR");

						

						var anc = document.createElement("A");
						try
						{
							
							var disp=response.getElementsByTagName("PAY_ELEMENT_NAME")[i].firstChild.nodeValue;
							var ids=response.getElementsByTagName("PAY_ELEMENT_ID")[i].firstChild.nodeValue;
							newarray1.push(ids);
							
							
							if( brow=="nets")
							{
								tr.setAttribute("id",ids+"_tr");
								
							}else if(brow=="iex")
							{
								tr.setAttribute("id",ids+"_tr");
							}
							
							var td = document.createElement("TD");
							var newRadioButton = document.createElement("INPUT");
							newRadioButton.type="CHECKBOX";
							newRadioButton.name=ids;
							newRadioButton.id=ids;
							
							newRadioButton.onclick=CheckingDisable;
							td.appendChild(newRadioButton);
							
							var disp = document.createTextNode(disp);
							td.appendChild(disp);

							if(i%2==0)
							{
								
								if( brow=="nets")
								{
									tr.setAttribute("class","light");
								}else if(brow=="iex")
								{
									tr.setAttribute("className","light");
								}
								
							}
							else
							{
								
							}
							td.setAttribute("align", "left");
							tr.appendChild(td);
						

							  var rollcatcell =document.createElement("TD");   
							  rollcatcell.align="left";
				              var select=document.createElement("select"); 
                                
				                 select.setAttribute("name", ids+"cgy");
				                 select.setAttribute("id",  ids+"cgy");
				                 select.setAttribute("onchange", "newfun('"+ids+"')");
				                 sele=select.getAttribute("id");
				                 select.disabled=true;
				                  
				                 select.options[0] = new Option("DIRECT","DIRECT");
				                 select.options[1] = new Option("FIXED","FIXED");
				                 select.options[2] = new Option("FUNCTION","FUNCTION");
				                 rollcatcell.appendChild(select); 
				                 
				                 rollcatcell.align="left";
				                 tr.appendChild(rollcatcell);          
						
				               var descell =document.createElement("TD");   
				               var text=document.createElement("input");
	                           text.setAttribute("type", "text");
	                           text.setAttribute("name", ids+"value");
	                           text.setAttribute("id", ids+"value");
	                           sele=text.getAttribute("id");
	                           text.disabled=true;
	                         
	                           descell.appendChild(text);
	                           tr.appendChild(descell);
							
	                          
							tlssist.appendChild(tr);
							 document.getElementById(sele).style.display='';
							
							 



						}
						catch(Ex)
						{

						}
					}

					Load_Previous();
				}
			}
		}
	
	
}
function Load_Previous()
{


	var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
	var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.selectedIndex;
	var syear=document.getElementById("syear").value;
	var smonth=document.getElementById("smonth").value;
	var breakup=document.getElementById("pay_breakup").value;
	if(txtPayEleType==0)
	{
		alert("Please select Pay Element Type");
		document.func_as_pay_ele_form.txtPayEleType.focus();
		return false;
	}


	var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.selectedIndex;
	
	if(txtPayEleSub==0)
	{
		alert("Please select Pay Element Sub Type");
		document.func_as_pay_ele_form.txtPayEleSub.focus();
		return false;
	}
	
	var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.value;
	var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.value;
	url = "../../../../Hrm_pay_emp_element?command=Delete&txtEmployeeid=" + empid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub+"&syear="+syear+"&smonth="+smonth+"&breakup="+breakup;
	
	var req=getxmlhttpObject();
	req.open("POST",url,true);   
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
							var pay_element_value=response.getElementsByTagName("pay_element_value")[i].firstChild.nodeValue;
						
						
							
							var vali=response.getElementsByTagName("vali")[i].firstChild.nodeValue;
							var docheck=document.getElementById(pay_element_id);
							docheck.checked=true;
							var radiosel=pay_element_id+"cgy";
							var payval=pay_element_id+"value";
							document.getElementById(radiosel).value=element_value_type;
							document.getElementById(payval).value=pay_element_value;
							var radiosel_obj=document.getElementsByName(radiosel);
							 var payval_obj=document.getElementsByName(payval);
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
									if(element_value_type=='FUNCTION')
									document.getElementById(payval).style.display='none';
									else
										document.getElementById(payval).style.display='';
									
									
									}
							}
							if(vali=='DISABLE')
							{
								docheck.disabled=true;
								for(var k=0;k<ln;k++)
								{
									radiosel_obj[k].disabled=true;
									payval_obj[k].disabled=true;
								}
							}
							else
							{
								for(var k=0;k<ln;k++)
								{
									radiosel_obj[k].disabled=false;
									payval_obj[k].disabled=false;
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





function newfun(ids)
{
	var id=ids+"cgy";
	
	var value=document.getElementById(id).value;
	
	var idval=ids+"value";
	if(value=="FUNCTION")
	document.getElementById(idval).style.display='none';
	else 
		document.getElementById(idval).style.display='';
	
	
}




var CheckingDisable=function()
{


	var dis=this.id;
	var dis_new= document.getElementById(dis);
	tempstr=(this.id)+"cgy";
	payval=(this.id)+"value";
	if (dis_new.checked==true)
	{
		
			var radio_box= document.getElementsByName(tempstr);
			var payvalue=document.getElementsByName(payval);
		
		
			for(var it=0;it<radio_box.length;it++)
			{
				
	          
	           
				radio_box[it].disabled=false;
				payvalue[it].disabled=false;
			}
			//call_chek(dis);
			check_selected=check_selected+1;
		
	}
	if(dis_new.checked==false)
	{
		
		check_selected=0;
		var radio_box= document.getElementsByName(tempstr);
		var payvalue=document.getElementsByName(payval);
		for(var it=0;it<radio_box.length;it++)
		{
			radio_box[it].disabled=true;
			payvalue[it].disabled=true;
			//radio_box[it].checked=false;
		}
	}


};


function AddPayElement(command)
{
     

	xmlhttp = getxmlhttpObject();
	if (xmlhttp == null) {
		alert("Your borwser doesnot support AJAX");
		return;
	}
	var code, pay_element_id,desc,sh_desc,percent,remark;
	var url = "";
	if (command == "Add") {
		getArrData();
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
			var pay_breakup=document.getElementById("pay_breakup").value;
			var syear=document.getElementById("syear").value;
			var smonth=document.getElementById("smonth").value;
			var acc_unit_id=document.getElementById("cmbAcc_UnitCode").value;
			var acc_office_id=document.getElementById("cmbOffice_code").value;

			url = "../../../../Hrm_pay_emp_element?command=Add&txtEmployeeid=" + txtEmployeeid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub+"&Strtotal="+ Strtotal +"&syear="+syear+"&smonth="+smonth+"&pay_breakup="+pay_breakup+"&office_id="+acc_office_id+"&acc_unit_id="+acc_unit_id;    
			 //alert(url);
			xmlhttp.open("POST", url, true);
			xmlhttp.onreadystatechange = ViewDef;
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
		getArrData();
		
		var empid=document.func_as_pay_ele_form.txtEmployeeid.value;
		var txtPayEleType=document.func_as_pay_ele_form.txtPayEleType.selectedIndex;
		
		if(txtPayEleType==0)
		{
			alert("Please select Pay Element Type");
			document.func_as_pay_ele_form.txtPayEleType.focus();
			return false;
		}


		var txtPayEleSub=document.func_as_pay_ele_form.txtPayEleSub.selectedIndex;
		
		
		
		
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
			var syear=document.getElementById("syear").value;
			var smonth=document.getElementById("smonth").value;
			var breakup=document.getElementById("pay_breakup").value;

			url = "../../../../Hrm_pay_emp_element?command=validate&txtEmployeeid=" + txtEmployeeid+ "&txtPayEleType=" + txtPayEleType+ "&txtPayEleSub=" + txtPayEleSub+"&Strtotal="+ Strtotal+"&breakup="+breakup+"&syear="+syear+"&smonth="+smonth;

          // alert(url);
			xmlhttp.open("POST", url, true);

			xmlhttp.onreadystatechange = ViewDef;
			xmlhttp.send(null);
			// max();

		} 
	}


}
function ViewDef()
{
	if (xmlhttp.status == 200) {

		response = xmlhttp.responseXML.getElementsByTagName("response")[0]; 
		command =response.getElementsByTagName("command")[0].firstChild.nodeValue;
		
		flag =  response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		
		if (command == "Add") 
		{
			if (flag == 'success')
			{ 
				alert("Added Successfully");
		
				//document.getElementById("txtPayEleType").selectedIndex=0;
				document.getElementById("txtPayEleSub").selectedIndex=0;
				var tlssist = document.getElementById("tblload");
				try {
					tlssist.innerHTML = "";
				} catch (e) {
					tlssist.innerText = "";
				}
				
				var arrlen2=newarray1.length;
				
				for(var lm=0;lm<arrlen2;lm++)
				{
					checkkval.pop();
				}
				

				
				
				
				
				//clear1();
			} 
			else
			{
				alert("Added Failure");
				clear1();
			}
		}
		else if (command == "validate") {

			if (flag == 'success') {

				document.func_as_pay_ele_form.validate.disabled = true;

				alert("validated Successfully");

				clear1(); 
				document.func_as_pay_ele_form.add.disabled = false;
			} else { alert("Validation Failure"); }
		}
		
		
	}
}















