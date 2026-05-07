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
			var dayobj = new Date(currentYear, currentMonth-1, currenDay);
			//alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
			if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert("Entered date should be less than or equal to current date");
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert("Entered date should be less than or equal to current date");
						t.value="";
						t.focus();
						return false;
					}
				}

			}
			else if(dayobj.getMonth()+1!=currentMonth){
				alert("Enter Valid Month");
				t.value="";
				return false;   
			}else
			{

				t.value=c;
				if(err!=0)
				{
					t.value="";
					return false;
				}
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

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} 
			else if(currentYear == getCurrentYear())
			{
				if( currentMonth > getCurrentMonth())
				{
					alert("Entered date should be less than or equal to current date");
					t.value="";
					t.focus();
					return false;
				}
				else if( currentMonth == getCurrentMonth())
				{
					if(currenDay > getCurrentDay() )
					{
						alert("Entered date should be less than or equal to current date");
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
		return false;
	}
	//date_compare();
	return true;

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
			if(currentYear<1970)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
			} else
				{

//			t.value=c;
//			if(err!=0)
//			{
//				t.value="";
//				return false;
//			}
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

			if(currentYear<_Service_Period_Beg_Year)
			{

				alert("Entered date should be less than or equal to current date");
				t.value="";
				t.focus();
				return false;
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
		return false;
	}

}

//var retu="";
function cond(th)
{
	
	var tt="";

		if(checkcurdt(th)==true)

			tt=checkdt(th);
	
	

	//alert(tt);
	if(tt==true)
		{
	
	//alert("calling");
	var from=document.frmlist_service.from_date.value;
	var to=	document.frmlist_service.to_date.value;
	if(from!="" && to!="")
	{
		
		var compar= getTransport();
		if (compar == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var urlhh="";
		//if(global_date_picker="to_be"){
		urlhh = "../../../../../hrm_leave_appl?command=compare&cut_off_dt="+from +"&appl_date="+ to;
		//}
		//else
		//{
		//urlhh = "../../../../hrm_leave_appl?command=compare&cut_off_dt="+new_val +"&appl_date="+appl_date;
		//}
//alert(urlhh);
		compar.onreadystatechange = function() {
			if (compar.readyState == 4) {
			
				if (compar.status == 200) {
					
					var re = compar.responseXML.getElementsByTagName("response")[0];
					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") 
					{
						
					} else if (flag == "Success") 
					{
						if(cmd=="compare")
						{
							var state=re.getElementsByTagName("state")[0].firstChild.nodeValue;
							if(state=="ok")
							{
								//retu= true;
							}else
								{
								alert("Please Enter valid Date Period");
							document.frmlist_service.from_date.value="";
								document.frmlist_service.to_date.value="";
								//retu= false;
								}

						}
					}
				}

			}

		};
		compar.open("GET", urlhh, true);
		compar.send(null);	
	}
		}
	//alert("retu   "+retu);
	//return retu;
}



//start
function checkboxVal(){
	if(document.frmlist_service.selectShedule.options[0].selected){
		alert('Please Select Schedule');
		document.frmlist_service.selectShedule.focus();
		return false;
	}
	return true;
}
function checkMonth(){
	if(document.frmlist_service.cmbMonth.options[0].selected){
		alert('Please Select Month');
		document.frmlist_service.cmbMonth.focus();
		return false;
	}
	return true;
}
function checkYear(){
	if(document.frmlist_service.txtYear.options[0].selected){
		alert('Please Select Year');
		document.frmlist_service.txtYear.focus();
		return false;
	}
	return true;
}
function validateAll(){
	if(checkMonth() && checkYear() && checkboxVal() ){
		return true;
	}
	return false;

}
function frmrolesubmit1()
{
	var from=document.frmlist_service.from_date.value;
	var to=	document.frmlist_service.to_date.value;
	if(from!="" && to!="")
	{

		var compar= getTransport();
		if (compar == null) {
			alert("Your borwser doesnot support AJAX");
			return;
		}
		var urlhh="";
		// if(global_date_picker="to_be"){
		urlhh = "../../../../../hrm_leave_appl?command=compare&cut_off_dt="+from +"&appl_date="+ to;
		// }
		// else
		// {
		// urlhh =
		// "../../../../hrm_leave_appl?command=compare&cut_off_dt="+new_val
		// +"&appl_date="+appl_date;
		// }
// alert(urlhh);
		compar.onreadystatechange = function() {
			if (compar.readyState == 4) {

				if (compar.status == 200) {

					var re = compar.responseXML.getElementsByTagName("response")[0];
					var flag = re.getElementsByTagName("flag")[0].firstChild.nodeValue;
					var cmd = re.getElementsByTagName("command")[0].firstChild.nodeValue;
					if (flag == "failure") 
					{

					} else if (flag == "Success") 
					{
						if(cmd=="compare")
						{
							var state=re.getElementsByTagName("state")[0].firstChild.nodeValue;
							if(state=="ok")
							{
								// retu= true;



								var desigval=0;
								var optselect="";
								var forquery="";

								var offi=0;
								var url=""; 
								if(document.frmlist_service.OffType[1].checked==true)
								{


									if(document.frmlist_service.OffType[1].checked==true)
									{
										if(document.frmlist_service.rad_off[0].checked) 
										{
											url=url+5000; 
											document.frmlist_service.officeselected.value=5000;
											document.frmlist_service.allofficeid.value="All";
											forquery="All";
										}
										else 
										{

											var region="";
											// alert(document.frmlist_service.chkregion);
											/*
											 * 
											 * var circle="";
											 * if(document.frmlist_service.rad_off[2].checked){ //
											 * alert("Circle"); var
											 * check0=document.frmlist_service.chkcircle;
											 * if(check0!=null) {
											 */
											if(document.frmlist_service.rad_off[1].checked){    
												var check2=document.frmlist_service.chkregion; 
												// alert(check2);
												if(check2!=null)
												{
													// alert('here'+document.frmlist_service.chkregion.length);

													if(document.frmlist_service.chkregion.length)
													{
														for(i=0;i<document.frmlist_service.chkregion.length;i++)
														{
															if(document.frmlist_service.chkregion[i].checked==true)
																region= region+"'"+document.frmlist_service.chkregion[i].value +"'"+",";


														}
														if(region!="")
														{
															region=region.substring(0,region.length-1);
															url=url+region;
															// alert(url);
															// alert("Region
															// "+region);
															document.frmlist_service.officeselected.value=region;
															forquery="region_office_id in ("+region+")";
															// alert(forquery);
															// alert(document.frmlist_service.officeselected.value);
														}
														else
														{
															alert('Select the Region.');
															document.frmlist_service.cmbregion[0].focus(); 
															return false;
														}

													}
													else{

														if(document.frmlist_service.chkregion.checked==true)
														{
															region= "'"+document.frmlist_service.chkregion.value +"'";
															document.frmlist_service.officeselected.value=region;
															offi=region;
															forquery=forquery+"region_office_id in ("+region+")";
															// alert(forquery);
														}
														else
														{
															alert('Select the Region..');
															document.frmlist_service.cmbregion.focus(); 
															return false;
														}
														// alert(region);

													}
												}
												else
												{
													alert('Select the Region...');
													document.frmlist_service.cmbregion.focus(); 
													return false;
												}   
											} 
											// //



											// //////
											var circle="";
											if(document.frmlist_service.rad_off[2].checked){    
												// alert("Circle");
												var check0=document.frmlist_service.chkcircle;
												if(check0!=null)
												{

													if(document.frmlist_service.chkcircle.length )
													{

														for(i=0;i<document.frmlist_service.chkcircle.length;i++)
														{
															if(document.frmlist_service.chkcircle[i].checked==true)
																circle= circle+"'"+document.frmlist_service.chkcircle[i].value +"'"+",";
															// alert(circle);
														}
														if(circle!="")
														{
															circle=circle.substring(0,circle.length-1);
															url=url+circle;
															document.frmlist_service.officeselected.value=circle;
															forquery=forquery+" and circle_office_id in("+circle+")";
															// alert(forquery);
														}
														else
														{
															alert('Select the Circle.');
															document.frmlist_service.cmbcircle.focus(); 
															return false;
														}
													}
													else{

														if(document.frmlist_service.chkcircle.checked==true)
														{
															circle= "'"+document.frmlist_service.chkcircle.value+"'" ;
															document.frmlist_service.officeselected.value=circle;
															offi=circle;
															forquery=forquery+" and circle_office_id in("+circle+")";
															// alert(forquery);
															// alert(circle);
														}
														else
														{
															alert('Select the Circle..');
															document.frmlist_service.cmbcircle.focus(); 
															return false;
														}
														// alert(region);

													}
												}
												else
												{
													alert('Select the Circle...');
													try{
														document.frmlist_service.cmbcircle.focus(); 
													}
													catch(e){
														document.frmlist_service.cmbregion.focus(); 
													}
													return false;
												}
											}
											// //



											// //////
											var division="";
											// alert("i am
											// here"+document.frmlist_service.chkdivision);
											if(document.frmlist_service.rad_off[3].checked){     
												var check1=document.frmlist_service.chkdivision;
												if(check1!=null)
												{

													if(document.frmlist_service.chkdivision.length )
													{


														for(i=0;i<document.frmlist_service.chkdivision.length;i++)
														{
															if(document.frmlist_service.chkdivision[i].checked==true)
																division= division+"'"+document.frmlist_service.chkdivision[i].value +"'"+",";

														}

														if(division!="")
														{
															division=division.substring(0,division.length-1);
															url=url+division;
															document.frmlist_service.officeselected.value=division;
															offi=division;
															forquery=forquery+" and division_office_id in ("+division+")";
															// alert(forquery);

														}
														else
														{
															alert('Select the Division.');
															document.frmlist_service.cmbdivision.focus(); 
															return false;
														}
													}
													else
													{
														if(document.frmlist_service.chkdivision.checked==true)
														{
															division= "'"+document.frmlist_service.chkdivision.value+"'";
															// division=division.substring(0,division.length-1);
															url=url+division;
															document.frmlist_service.officeselected.value=division;
															offi=division;
															forquery=forquery+" and division_office_id in ("+division+")";
															// alert(forquery);
														}
														else
														{
															alert('Select the Division..');
															document.frmlist_service.cmbdivision.focus(); 
															return false;
														}


													}
												}
												else
												{
													alert('Select the Division...');
													try{
														document.frmlist_service.cmbdivision.focus(); 
													}catch(e)
													{
														try{
															document.frmlist_service.cmbcircle.focus(); 
														}
														catch(e){
															document.frmlist_service.cmbregion.focus(); 
														}
													}
													return false;
												}
											}   

										}     

									}

// alert("1 "+url);
// alert(document.frmlist_service.officeselected.value);
// document.getElementById("officeselected").value=offi;
// alert(forquery);
									document.frmlist_service.allofficeid.value=forquery;
// alert("Final "+document.frmlist_service.allofficeid.value);
									if(document.frmlist_service.allofficeid.value==""){
										alert('Please Select Office');
										return false;
									} // alert("2"+url);

								} else
									url=url+"alloffice";


// alert("3"+url);

								document.frmlist_service.allofficeid.value=url;

								document.frmlist_service.action ="../../../../../list_of_Appl_received_status" ;

								document.frmlist_service.method = "POST";
								document.frmlist_service.submit();
								return true;

							}else
							{
								alert("Please Enter valid Date Period");
								document.frmlist_service.from_date.value="";
								document.frmlist_service.to_date.value="";
								return false;
							}

						}
					}
				}

			}

		};
		compar.open("GET", urlhh, true);
		compar.send(null);	
	}else
	{
		alert("Please Enter Date Period");

		return false;
	}


}
//end


function positionInfo(object) {

	var p_elm = object;

	this.getElementLeft = getElementLeft;
	function getElementLeft() {
		var x = 0;
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		while (elm != null) {
			x+= elm.offsetLeft;
			elm = elm.offsetParent;
		}
		return parseInt(x);
	}

	this.getElementWidth = getElementWidth;
	function getElementWidth(){
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		return parseInt(elm.offsetWidth);
	}

	this.getElementRight = getElementRight;
	function getElementRight(){
		return getElementLeft(p_elm) + getElementWidth(p_elm);
	}

	this.getElementTop = getElementTop;
	function getElementTop() {
		var y = 0;
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		while (elm != null) {
			y+= elm.offsetTop;
			elm = elm.offsetParent;
		}
		return parseInt(y);
	}

	this.getElementHeight = getElementHeight;
	function getElementHeight(){
		var elm;
		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		return parseInt(elm.offsetHeight);
	}

	this.getElementBottom = getElementBottom;
	function getElementBottom(){
		return getElementTop(p_elm) + getElementHeight(p_elm);
	}
}

function CalendarControl() {

	var calendarId = 'CalendarControl';
	var currentYear = 0;
	var currentMonth = 0;
	var currentDay = 0;

	var selectedYear = 0;
	var selectedMonth = 0;
	var selectedDay = 0;

	var months = ['January','February','March','April','May','June','July','August','September','October','November','December'];
	var dateField = null;

	function getProperty(p_property){
		var p_elm = calendarId;
		var elm = null;

		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		if (elm != null){
			if(elm.style){
				elm = elm.style;
				if(elm[p_property]){
					return elm[p_property];
				} else {
					return null;
				}
			} else {
				return null;
			}
		}
	}

	function setElementProperty(p_property, p_value, p_elmId){
		var p_elm = p_elmId;
		var elm = null;

		if(typeof(p_elm) == "object"){
			elm = p_elm;
		} else {
			elm = document.getElementById(p_elm);
		}
		if((elm != null) && (elm.style != null)){
			elm = elm.style;
			elm[ p_property ] = p_value;
		}
	}

	function setProperty(p_property, p_value) {
		setElementProperty(p_property, p_value, calendarId);
	}

	function getDaysInMonth(year, month) {
		return [31,((!(year % 4 ) && ( (year % 100 ) || !( year % 400 ) ))?29:28),31,30,31,30,31,31,30,31,30,31][month-1];
	}

	function getDayOfWeek(year, month, day) {
		var date = new Date(year,month-1,day);
		return date.getDay();
	}

	this.clearDate = clearDate;
	function clearDate() {
		dateField.value = '';
		hide();
	}

	this.setDate = setDate;
	function setDate(year, month, day) {
		if (dateField) {
			if (month < 10) {month = "0" + month;}
			if (day < 10) {day = "0" + day;}

			//var dateString = month+"-"+day+"-"+year;
			var dateString =day+"/"+ month+"/"+year;
			dateField.value = dateString;
			//dateField.blur();
			hide();
		}
		return;
	}

	this.changeMonth = changeMonth;
	function changeMonth(change)
	{
		//change here check arrow month ; if change=0 means calender will not allow
		if(change == -1)
		{
			if(currentYear == (getCurrentYear()-39)  )
			{
				if(currentMonth == 1 )
				{

					change=0;
				}
			}
		}
		else if(change == 1)
		{
			//alert(currentYear+"-curryear"+getCurrentYear()+"-"+getCurrentMonth() );
			if(currentYear == getCurrentYear()  )
			{
				if(currentMonth >= getCurrentMonth() )
				{

					change=0;
				}
			}
		}
		currentMonth += change;
		currentDay = 0;
		if(currentMonth > 12) {
			currentMonth = 1;
			currentYear++;
		} else if(currentMonth < 1) {
			currentMonth = 12;
			currentYear--;
		}

		calendar = document.getElementById(calendarId);
		calendar.innerHTML = calendarDrawTable();
	}

	this.changeYear = changeYear;
	function changeYear(change)
	{
		//change here check arrow year ; if change=0 means calender will not allow
		if(change == 1)
		{

			if(currentYear >= getCurrentYear() )
			{
				change=0;

			}

		}
		if(change == -1)
		{

			if(currentYear <= (getCurrentYear()-39)  )
			{
				change=0;
			}


		}


		currentYear += change;
		if(currentYear == getCurrentYear()  )
		{
			if(currentMonth > getCurrentMonth())
				currentMonth=getCurrentMonth();
		}
		currentDay = 0;
		calendar = document.getElementById(calendarId);
		calendar.innerHTML = calendarDrawTable();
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

	function calendarDrawTable() {

		var dayOfMonth = 1;
		var validDay = 0;
		var startDayOfWeek = getDayOfWeek(currentYear, currentMonth, dayOfMonth);
		var daysInMonth = getDaysInMonth(currentYear, currentMonth);
		var css_class = null; //CSS class for each day

		var table = "<table cellspacing='0' cellpadding='0' border='0'>";
		table = table + "<tr class='header'>";
		table = table + "  <td colspan='2' class='previous'><a href='javascript:changeCalendarControlMonth(-1);'>&lt;</a> <a href='javascript:changeCalendarControlYear(-1);'>&laquo;</a></td>";
		table = table + "  <td colspan='3' class='title'>" + months[currentMonth-1] + "<br>" + currentYear + "</td>";

		table = table + "  <td colspan='2' class='next'><a href='javascript:changeCalendarControlYear(1);'>&raquo;</a> <a href='javascript:changeCalendarControlMonth(1);'>&gt;</a></td>";
		table = table + "</tr>";
		table = table + "<tr><th>S</th><th>M</th><th>T</th><th>W</th><th>T</th><th>F</th><th>S</th></tr>";

		for(var week=0; week < 6; week++) {
			table = table + "<tr>";
			for(var dayOfWeek=0; dayOfWeek < 7; dayOfWeek++)
			{
				if(week == 0 && startDayOfWeek == dayOfWeek) 
				{
					validDay = 1;
				} else if (validDay == 1 && dayOfMonth > daysInMonth) 
				{
					validDay = 0;
				}

				if(validDay) 
				{
					if (dayOfMonth == selectedDay && currentYear == selectedYear && currentMonth == selectedMonth)
					{
						css_class = 'current';
					} else if (dayOfWeek == 0 || dayOfWeek == 6) 
					{
						css_class = 'weekend';
					} else 
					{
						css_class = 'weekday';
					}
					//chage in == getCurrentMonth() to <= getCurrentMonth()  and == getCurrentYear() to <= getCurrentYear()
					if(currentYear == getCurrentYear()  && currentMonth <= getCurrentMonth() && dayOfMonth <= getCurrentDay() )
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					}
					else if(currentYear == getCurrentYear()  && currentMonth < getCurrentMonth() )
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					}
					else  if(currentYear < getCurrentYear()   && currentYear >= (parseInt(getCurrentYear())-10))
					{

						table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					}


					else
					{
						table = table + "<td><a class='"+css_class+"'>"+dayOfMonth+"</a></td>";
					}

					//table = table + "<td><a class='"+css_class+"' href=\"javascript:setCalendarControlDate("+currentYear+","+currentMonth+","+dayOfMonth+")\">"+dayOfMonth+"</a></td>";
					dayOfMonth++;
				} else {
					table = table + "<td class='empty'>&nbsp;</td>";
				}
			}
			table = table + "</tr>";
		}

		table = table + "<tr class='header'><th colspan='7' style='padding: 3px;'><a href='javascript:clearCalendarControl();'>Clear</a> | <a href='javascript:hideCalendarControl();'>Close</a></td></tr>";
		table = table + "</table>";

		return table;
	}

	this.show = show;
	function show(field) {
		can_hide = 0;

		// If the calendar is visible and associated with
		// this field do not do anything.
		if (dateField == field) {
			return;
		} else {
			dateField = field;
		}
		if(dateField) {
			try {
				var dateString = new String(dateField.value);
				var dateParts = dateString.split("/");

				selectedDay = parseInt(dateParts[0],10);
				selectedMonth = parseInt(dateParts[1],10);
				selectedYear = parseInt(dateParts[2],10);
			} catch(e) {}


		}

		if (!(selectedYear && selectedMonth && selectedDay)) {
			selectedMonth = getCurrentMonth();
			selectedDay = getCurrentDay();
			selectedYear = getCurrentYear();
		}

		currentMonth = selectedMonth;
		currentDay = selectedDay;
		currentYear = selectedYear;

		if(document.getElementById){

			calendar = document.getElementById(calendarId);
			calendar.innerHTML = calendarDrawTable(currentYear, currentMonth);

			setProperty('display', 'block');


			var fieldPos = new positionInfo(dateField);
			var calendarPos = new positionInfo(calendarId);

			var x = fieldPos.getElementLeft();
			var y = fieldPos.getElementBottom();

			setProperty('left', x + "px");
			setProperty('top', y + "px");

			if (document.all) {
				if(navigator.userAgent.indexOf('Opera')==-1)
					setElementProperty('display', 'block', 'CalendarControlIFrame');

				setElementProperty('left', x + "px", 'CalendarControlIFrame');
				setElementProperty('top', y + "px", 'CalendarControlIFrame');
				setElementProperty('width', calendarPos.getElementWidth() + "px", 'CalendarControlIFrame');
				setElementProperty('height', calendarPos.getElementHeight() + "px", 'CalendarControlIFrame');
			}

			/**/
		}

	}

	this.hide = hide;
	function hide() {
		if(dateField) {
			setProperty('display', 'none');
			setElementProperty('display', 'none', 'CalendarControlIFrame');
			dateField = null;
		}
	}

	this.visible = visible;
	function visible() {
		return dateField;
	}

	this.can_hide = can_hide;
	var can_hide = 0;
}

var calendarControl = new CalendarControl();

function showCalendarControl(textField) {
	// textField.onblur = hideCalendarControl;
	calendarControl.show(textField);
}

function clearCalendarControl() {
	calendarControl.clearDate();
}

function hideCalendarControl() {
	if (calendarControl.visible()) {
		calendarControl.hide();
	}
}

function setCalendarControlDate(year, month, day) {
	calendarControl.setDate(year, month, day);
}

function changeCalendarControlYear(change) {
	calendarControl.changeYear(change);
}

function changeCalendarControlMonth(change) {
	calendarControl.changeMonth(change);
}



document.write("<iframe id='CalendarControlIFrame' src='javascript:false;' frameBorder='0' scrolling='no'></iframe>");
document.write("<div id='CalendarControl' ></div>");
 function getxmlhttpObject()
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

function selectoption1()
{
  
  if(document.frmlist_service.optselect[0].checked)
  {
    var id=document.getElementById("divdest");
    id.style.display='inline';
    var id=document.getElementById("divcadre");
    id.style.display='none';
  }
  else
  {
    var id1=document.getElementById("divdest");
    id1.style.display='none';
    var id1=document.getElementById("divcadre");
    id1.style.display='inline';
  }
  //frmrolesubmit();
}

function getDesignation()
{
	
  var type=document.frmlist_service.cmbsgroup.options[document.frmlist_service.cmbsgroup.selectedIndex].value;
  
  if(type!=0)
  {
     loadDesigByType(type);
  }
  else
  {
    var des=document.getElementById("cmbDesignation");
    des.innerHTML='';
  }
  
}

function loadDesigByType(type)
{
  var type=document.frmlist_service.cmbsgroup.options[document.frmlist_service.cmbsgroup.selectedIndex].value;
  startwaiting(document.frmlist_service);
  
  var url="../../../../../ListofEmp_YearExp_Serv?command=Desig&cmbsgroup="+type;
 // alert(url);
   //req=getTransport();
   
   xmlhttp=getxmlhttpObject();
   
  //req.open("GET",url,true);
  //req.onreadyStateChange=loadDesignation;
 //alert(req);
 // req.send(null);
  xmlhttp.open("GET",url,true);
  xmlhttp.onreadystatechange=loadDesignation;
  xmlhttp.send(null);  
}

function loadDesignation()
{
	
  if(xmlhttp.readyState==4)
  {
    if(xmlhttp.status==200)
    {
     
      var des=document.getElementById("cmbDesignation");
      var i=0;
      var response=xmlhttp.responseXML.getElementsByTagName("response")[0];
      var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
      des.innerHTML="";
      
      stopwaiting(document.frmlist_service);
      
      if(flag=="failure")
      {
        alert('No Designation exists under this level');
      }
      else
      {
         var value=response.getElementsByTagName("option");
         var option=document.createElement("OPTION");
         option.text="--Select Designation--";
         option.value="0";
         
         try
         {
          des.add(option);
         }
         catch(errorObject)
         {
           des.add(option,null);
         }
         
         for(var i=0;i<value.length;i++)
         {
           var tmpoption=value.item(i);
           var id=tmpoption.getElementsByTagName("id")[0].firstChild.nodeValue;
           var name=tmpoption.getElementsByTagName("name")[0].firstChild.nodeValue;
           
           var option=document.createElement("OPTION");
             option.text=name;
             option.value=id;
             
             try
             {
               des.add(option);
             }
             catch(errorObject)
             {
               des.add(option,null);
             }
         }
         
      }
      
    }
  }
}

function checkgroup1()
{
  var type=document.frmlist_service.cmbsgroup.options[document.frmlist_service.cmbsgroup.selectedIndex].value;
  
  if(type==0)
  {
    alert('Select Service Group');
    document.frmlist_service.cmbsgroup.focus();
    return false;
  }
 
   return true;
}


function getCadre()
{
   var type=document.frmlist_service.cmbsgroup1.options[document.frmlist_service.cmbsgroup1.selectedIndex].value;
   //alert(type);
   if(type!=0)
   {
     loadCadre(type);
   }
   else
   {
     var des=document.getElementById("cmbCadre");
     des.innerHTML="";
   }
 
}

function loadCadre(type)
{
  var type=document.frmlist_service.cmbsgroup1.options[document.frmlist_service.cmbsgroup1.selectedIndex].value;
  startwaiting(document.frmlist_service);
  var url="../../../../../ListofEmp_YearExp_Serv?command=Cadre&cmbsgroup="+type;
  
  
  
  xmlhttp=getxmlhttpObject();
    
  xmlhttp.open("GET",url,true);
  xmlhttp.onreadystatechange=servCadre;
  xmlhttp.send(null);  
  
    
  

}

function servCadre()
{
  if(xmlhttp.readyState==4)
  {
    if(xmlhttp.status==200)
    {
    
      var cad=document.getElementById("cmbCadre");
      var i=0;
      var response=xmlhttp.responseXML.getElementsByTagName("response")[0];
      var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
      stopwaiting(document.frmlist_service);
      try
      {
      cad.innerHTML="";
      }
      catch(e)
      {}
      
      if(flag=="failure")
      {
        alert('No Cadre exists under this level');
      }
      else
      {
        var value=response.getElementsByTagName("option");
        var option=document.createElement("OPTION");
        option.text="--Select Cadre--";
        option.value="0";
        
        try
        {
          cad.add(option);
        }
        catch(errorObject)
        {
          cad.add(option,null);
        }
        
        for(var i=0;i<value.length;i++)
        {
          var tmpoption=value.item(i);
          var id=tmpoption.getElementsByTagName("id")[0].firstChild.nodeValue;
          var name=tmpoption.getElementsByTagName("name")[0].firstChild.nodeValue;
          
          
          var option=document.createElement("OPTION");
           option.text=name;
           option.value=id;
           
           try
           {
             cad.add(option);
           }
           catch(errorObject)
           {
             cad.add(option,null);
           }
        }
        
      }
      
    }
  }
}

function checkgroup2()
{
  var type=document.frmlist_service.cmbsgroup1.options[document.frmlist_service.cmbsgroup1.selectedIndex].value;
  
  if(type==0)
  {
   alert('Select Service Group');
   document.frmlist_service.cmbsgroup1.focus();
   return false;
  }
 return true;
}
var rcount=0;
var ccount=0;
var dcount=0;
function selectoption2()
{
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
//    document.getElementById("divallhier").style.display='block';
    var offlevel1=document.getElementById("trofficeselection1");
    offlevel1.style.display="block";
    
    if(document.frmlist_service.rad_off[0].checked==true)
    {
       var offlevel=document.getElementById("trofficeselection");
       offlevel.style.display="none";
       var offlevel1=document.getElementById("trofficeselection1");
       offlevel1.style.display="none";
    }

  if(document.frmlist_service.rad_off[1].checked==true)
  {
 //  alert('document.frmlist_service.rad_off[1].checked');
    var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    var offlevel1=document.getElementById("trofficeselection1");
    offlevel1.style.display="block";
    //document.getElementById("divallhier").style.display='block';
    
     officevisible('block','none','none','none');
    // getRegion();
     if( rcount>0){
    		//  alert(document.frmlist_service.chkregion.length);
    		     var i;
    		     for(i=0;i<document.frmlist_service.chkregion.length;i++){
    		    	if(document.frmlist_service.chkregion[i].checked==true)
    		    	{	//alert(i);
    		    		document.frmlist_service.chkregion[i].checked=false;
    		    	}
    		     }
    		     rcount=0;
    	  }
  }
  
  else if(document.frmlist_service.rad_off[2].checked==true)
  {
   // alert(document.frmlist_service.rad_off[2].checked);
     var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    var offlevel1=document.getElementById("trofficeselection1");
    offlevel1.style.display="block";
    //document.getElementById("divallhier").style.display='block';
  
     officevisible('block','block','none','none');
     if( ccount>0){
 		//  alert(document.frmlist_service.chkregion.length);
 		     var i;
 		     for(i=0;i<document.frmlist_service.chkcircle.length;i++){
 		    	if(document.frmlist_service.chkcircle[i].checked==true)
 		    	{	//alert(i);
 		    		document.frmlist_service.chkcircle[i].checked=false;
 		    	}
 		     }
 		     ccount=0;
 	  }
  }
  
  else if(document.frmlist_service.rad_off[3].checked==true)
  {
     var offlevel=document.getElementById("trofficeselection");
    offlevel.style.display="block";
    var offlevel1=document.getElementById("trofficeselection1");
    offlevel1.style.display="block";
    //document.getElementById("divallhier").style.display='block';
  
    officevisible('block','block','block','block','block');
    if( dcount>0){
		//  alert(document.frmlist_service.chkregion.length);
		     var i;
		     for(i=0;i<document.frmlist_service.chkdivision.length;i++){
		    	if(document.frmlist_service.chkdivision[i].checked==true)
		    	{	//alert(i);
		    		document.frmlist_service.chkdivision[i].checked=false;
		    	}
		     }
		     dcount=0;
	  }
  }
  
  
  document.frmlist_service.cmbcircle.disabled=true;
   // document.frmlist_service.cmbofftype.disabled=true;
    document.frmlist_service.cmbdivision.disabled=true;
    
    var iframe=document.getElementById("diviframeregion");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframecircle");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframeofftype");
    iframe.style.visibility='hidden';
    var iframe=document.getElementById("diviframedivision");
    iframe.style.visibility='hidden';
    
    
    regionflag=true;
    circleflag=true;
    offtypeflag=true;
    divisionflag=true;
   

}
function officevisible(r,c,d,o)
{
   //alert("inside officevisible");
    
    var rn=document.getElementById("divregion");
    rn.style.display=r;
    var cl=document.getElementById("divcircle");
    cl.style.display=c;
    var dn=document.getElementById("divdivision");
    dn.style.display=d;
    var ot=document.getElementById("divofftype");
    ot.style.display=o;
    
    var rn=document.getElementById("cmbregion");
    rn.style.display=r;
    var cl=document.getElementById("cmbcircle");
    cl.style.display=c;
    var dn=document.getElementById("cmbdivision");
    dn.style.display=d;
    var ot=document.getElementById("cmbofftype");
    ot.style.display=o;
}

function getRegion()
{
  //alert(regionflag);
          
    
    if(regionflag==true)
    {
           
             var iframe=document.getElementById("diviframeregion");
             iframe.style.visibility='visible';
             iframe.focus();
           // return;
    }
   

     
     var url="../../../../../GPF_Schedule_Report?OLevel=region" ;
    //alert(url);
            
    document.frmlist_service.cmbregion.focus();
  var req=getTransport();
    req.open("GET",url,true);        
    req.onreadystatechange=function()
    {
    	
        //requesthandle(req);
        if(req.readyState==4)
        { 
              if(req.status==200)
              {  
               
            	  //alert(req.responseText);
                        
              
                var iframe=document.getElementById("diviframeregion");
                iframe.style.visibility='visible';
                iframe.focus();
               // alert(navigator.appName);
               // alert(navigator.appName.indexOf('Microsoft'));
               
              
                if(navigator.appName.indexOf('Microsoft')!=-1)
                    iframe.innerHTML=req.responseText;
                else
                    iframe.innerText=req.responseText;
                iframe.innerHTML=req.responseText;
               
              document.frmlist_service.cmbcircle.disabled=false;
               var iframe=document.getElementById("diviframecircle");
                        iframe.style.visibility='hidden';
               var iframe=document.getElementById("diviframedivision");
                        iframe.style.visibility='hidden';
               
               regionflag=true;
               rcount+=1;
              }
        }
    }
    req.send(null);
}


function getCircle(cir)
{
 // alert("inside getcircle");
    
   var region="";
 //   var type=document.frmlist_service.cmbolevel.options[document.frmlist_service.cmbolevel.selectedIndex].value;
 
  

 // if(document.frmlist_service.chkregion)
  //{
  
     // alert(document.frmlist_service.chkregion);
       
           if(document.frmlist_service.chkregion.length > 0)
          {
          
            // alert(document.frmlist_service.chkregion.length);
         
                        for(i=0;i<document.frmlist_service.chkregion.length;i++)
                        {
                          //  alert("document.frmlist_service.chkregion[i].checked..."+document.frmlist_service.chkregion[i].checked);
                                if(document.frmlist_service.chkregion[i].checked==true)
                                        region= region+document.frmlist_service.chkregion[i].value +",";
                                        
                                     //   alert("region..."+region);
                                
                        }
                                                   
                        if(region!="")
                        {
                          // alert("inside 1");
                             if(circleflag==true && cir=='null')
                            {
                              //     alert("inside 2");
                                     var iframe=document.getElementById("diviframecircle");
                                        iframe.style.visibility='visible';
                                      iframe.focus();
                                       document.frmlist_service.cmbdivision.disabled=false;
                                  //  return;
                            }
                            region=region.substring(0,region.length-1);
                           // alert("region1..."+region);
                            //var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                           
                           
                           // alert(document.getElementById("txtmonth").selectedIndex.text);
                          
                            var url="../../../../../GPF_Schedule_Report?OLevel=circle&regions="+region;
                         //   alert(url);
                          // document.frmlist_service.cmbregion.focus();
                             req=getTransport();
                            req.open("GET",url,true);        
                            req.onreadystatechange=function()
                            {
                                //requesthandle(req);
                                if(req.readyState==4)
                                { 
                                      if(req.status==200)
                                      {  
                                     // alert("success");
                                     //  var iframe=document.getElementById("diviframecircle");
                                        // if((type=='CL' || type=='DN') && cir=='null' )
                                        if(circleflag==true && cir=='null')
                                        {
                                     //   alert("see these");
                                        var iframe=document.getElementById("diviframecircle");
                                        iframe.style.visibility='visible';
                                        iframe.focus();
                                        
                                        if(navigator.appName.indexOf('Microsoft')!=-1)
                                          iframe.innerHTML=req.responseText;
                                          else
                                          iframe.innerText=req.responseText;
                                        iframe.innerHTML=req.responseText;
                                        document.frmlist_service.cmbdivision.disabled=false;
                                          var iframe=document.getElementById("diviframedivision");
                                         iframe.style.visibility='hidden';
                                        
                                        
                                        }
                                         iframe.innerHTML=req.responseText;
                                         
                                     //    alert(iframe.innerHTML);
                                         /*
                                         if(navigator.appName.indexOf('Microsoft')!=-1)
                                          iframe.innerHTML=req.responseText;
                                          else
                                          iframe.innerText=req.responseText;
                                          */
                                         circleflag=true;
                                         ccount+=1;
                                      }
                                }
                            }
                            req.send(null);
                        }
                        else
                        {
                            var iframe=document.getElementById("diviframecircle");
                            iframe.style.visibility='hidden';
                            document.frmlist_service.cmbdivision.disabled=false;
                            document.frmlist_service.cmbcircle.focus();
                            alert('Please Select a Region');
                        }
        }
        else
        {
        
                         if(document.frmlist_service.chkregion.checked==true)
                         {
                                        region= document.frmlist_service.chkregion.value ;
                               
                                
                                     if(circleflag==true && cir=='null')
                                    {
                                           
                                             var iframe=document.getElementById("diviframecircle");
                                                iframe.style.visibility='visible';
                                              iframe.focus();
                                               document.frmlist_service.cmbdivision.disabled=false;
                                           // return;
                                    }
                                   // region=region.substring(0,region.length-1);
                                   // var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=circle&regions="+region;
                                   
                           
                                    var url="../../../../../GPF_Schedule_Report?OLevel=circle&regions="+region;
                                    
                                  // document.frmlist_service.cmbregion.focus();
                                    // req=getTransport();
                                    req.open("GET",url,true);        
                                    req.onreadystatechange=function()
                                    {
                                     alert("success");
                                    	//requesthandle(req);
                                        if(req.readyState==4)
                                        { 
                                              if(req.status==200)
                                              {  
                                               var iframe=document.getElementById("diviframecircle");
                                                // if((type=='CL' || type=='DN') && cir=='null' )
                                                if(navigator.appName.indexOf('Microsoft')!=-1)
                                                   iframe.innerHTML=req.responseText;
                                                     else
                                                   iframe.innerText=req.responseText;
                                                iframe.innerHTML=req.responseText;
                                                if(cir=='null')
                                                {
                                                
                                                iframe.style.visibility='visible';
                                                iframe.focus();
                                                
                                                document.frmlist_service.cmbdivision.disabled=false;
                                                  var iframe=document.getElementById("diviframedivision");
                                                 iframe.style.visibility='hidden';
                                                
                                                
                                                }
                                                 iframe.innerHTML=req.responseText;
                                                 
                                        //         alert(iframe.innerHTML);
                                                 /*
                                                 if(navigator.appName.indexOf('Microsoft')!=-1)
                                                   iframe.innerHTML=req.responseText;
                                                     else
                                                   iframe.innerText=req.responseText;
                                                   */
                                                 circleflag=true;
                                                 ccount+=1;
                                              }
                                        }
                                    }
                                    req.send(null);
                        }
                        else
                        {
                           
                        
                            var iframe=document.getElementById("diviframecircle");
                            iframe.style.visibility='hidden';
                            document.frmlist_service.cmbdivision.disabled=false;
                            document.frmlist_service.cmbcircle.focus();
                            alert('Please Select a Region');
                        }

        
        
        
        
        }
        
  //}
  

}


function getDivision(div)
{
    
   // alert('division');
   var region="";
   var circle="";
   var offtype="";
   
   
 // if(document.frmlist_service.chkregion)
 // {
  
     
       
           if(document.frmlist_service.chkregion.length)
          {
          
            
         
                        for(i=0;i<document.frmlist_service.chkregion.length;i++)
                        {
                         
                                if(document.frmlist_service.chkregion[i].checked==true)
                                        region= region+document.frmlist_service.chkregion[i].value +",";
                                        //alert('region...'+region);
                                     
                                
                        }
             }
   // }
   
   if(document.frmlist_service.chkofftype)
   {
           
     if(document.frmlist_service.chkofftype.length)
     {
                
      for(i=0;i<document.frmlist_service.chkofftype.length;i++)
      {
        if(document.frmlist_service.chkofftype[i].checked==true)
         offtype= offtype+"'"+document.frmlist_service.chkofftype[i].value+"'"+",";            
                          
      }
       
                  
     
     }
   }
   
  if(document.frmlist_service.chkcircle)
  {
  
        if(document.frmlist_service.chkcircle.length)
        {
        
                        for(i=0;i<document.frmlist_service.chkcircle.length;i++)
                        {
                                if(document.frmlist_service.chkcircle[i].checked==true)
                                        circle= circle+document.frmlist_service.chkcircle[i].value +",";
                              
                        }
                        if(circle!="")
                        {
                           
                           
                             if(divisionflag==true && div=='null')
                            {
                               
                                   
                                     var iframe=document.getElementById("diviframedivision");
                                        iframe.style.visibility='visible';
                                        iframe.focus();
                                   // return;
                            }
                            circle=circle.substring(0,circle.length-1);
                            offtype=offtype.substring(0,offtype.length-1);
                            region=region.substring(0,region.length-1);
                           // var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=division&circles="+circle;
                          
                          var url="../../../../../GPF_Schedule_Report?OLevel=division&circles="+circle+"&offtype="+offtype+"&regions="+region;
                         //alert(url);
                          
                          // document.frmlist_service.cmbregion.focus();
                            var req=getTransport();
                            req.open("GET",url,true);        
                            req.onreadystatechange=function()
                            {
                                //requesthandle(req);
                                if(req.readyState==4)
                                { 
                                      if(req.status==200)
                                      { 
                                       // alert("success");
                                        var iframe=document.getElementById("diviframedivision");
                                        
                                        //var type=document.frmlist_service.cmbolevel.options[document.frmlist_service.cmbolevel.selectedIndex].value;
                                        if(div=='null')
                                        {
                                        //alert("visible");
                                        iframe.style.visibility='visible';
                                        iframe.focus();
                                        }
                                        if(navigator.appName.indexOf('Microsoft')!=-1)
                                          iframe.innerHTML=req.responseText;
                                          else
                                          iframe.innerText=req.responseText;
                                        iframe.innerHTML=req.responseText;
                                         // alert(req.responseText);
                                        // iframe.innerHTML=req.responseText;
                                         
                                       divisionflag=true;  
                                       dcount+=1;
                                      }
                                }
                            }
                            req.send(null);
                        }
                        else
                        {
                            var iframe=document.getElementById("diviframedivision");
                            iframe.style.visibility='hidden';
                            document.frmlist_service.cmbdivision.focus();
                            alert('Please Select a Circle');
                        }
                       // alert("circles:"+circle);
            }
            else
            {
            
                         if(document.frmlist_service.chkcircle.checked==true)
                         {
                                        circle= document.frmlist_service.chkcircle.value ;
                                
                       
                                     if(divisionflag==true && div=='null')
                                    {
                                           
                                             var iframe=document.getElementById("diviframedivision");
                                                iframe.style.visibility='visible';
                                                iframe.focus();
                                          //  return;
                                    }
                                   // circle=circle.substring(0,circle.length-1);
                                  //  var url="../../../../../../ListofEmpValidationSummaryServ.rep?OLevel=division&circles="+circle;
                                  offtype=offtype.substring(0,offtype.length-1);
                                  region=region.substring(0,region.length-1);
                                  //alert(region);
                                 
                           
                                  var url="../../../../../GPF_Schedule_Report?OLevel=division&circles="+circle+"&offtype="+offtype;
                                  //alert(url);
                                  // document.frmlist_service.cmbregion.focus();
                                    var req=getTransport();
                                    req.open("GET",url,false);        
                                    req.onreadystatechange=function()
                                    {
                                        //requesthandle(req);
                                        if(req.readyState==4)
                                        { 
                                              if(req.status==200)
                                              { 
                                                var iframe=document.getElementById("diviframedivision");
                                                //var type=document.frmlist_service.cmbolevel.options[document.frmlist_service.cmbolevel.selectedIndex].value;
                                                if(div=='null')
                                                {
                                                
                                                iframe.style.visibility='visible';
                                                iframe.focus();
                                                }
                                                if(navigator.appName.indexOf('Microsoft')!=-1)
                                          iframe.innerHTML=req.responseText;
                                          else
                                          iframe.innerText=req.responseText;
                                                iframe.innerHTML=req.responseText;     
                                                 //iframe.innerHTML=req.responseText;
                                                 
                                               divisionflag=true; 
                                               dcount+=1;
                                              }
                                        }
                                    }
                                    req.send(null);
                        }
                        else
                        {
                            var iframe=document.getElementById("diviframedivision");
                            iframe.style.visibility='hidden';
                            document.frmlist_service.cmbdivision.focus();
                            alert('Please Select a Circle');
                        }
                       // alert("circles:"+circle);
            
            }
        
  }

}

function regionclose()
{

var iframe=document.getElementById("diviframeregion");
iframe.style.visibility='hidden';

}

function offtypeclose()
{

var iframe=document.getElementById("diviframeofftype");
iframe.style.visibility='hidden';

}


function regionselectAll()
{

if(document.frmlist_service.chkregion)
  {
  
        
        for(i=0;i<document.frmlist_service.chkregion.length;i++)
        {
                document.frmlist_service.chkregion[i].checked=true;
                
        }
        // regiononchange();
    }
}


function offtypeselectAll()
{

if(document.frmlist_service.chkofftype)
  {
  
        
        for(i=0;i<document.frmlist_service.chkofftype.length;i++)
        {
                document.frmlist_service.chkofftype[i].checked=true;
                
        }
         oftypeonchange();
    }
}


function circleclose()
{

var iframe=document.getElementById("diviframecircle");
iframe.style.visibility='hidden';

}


function circleselectAll()
{
if(document.frmlist_service.chkcircle)
  {
  
        for(i=0;i<document.frmlist_service.chkcircle.length;i++)
        {
                document.frmlist_service.chkcircle[i].checked=true;
                
        }
       // circleonchange();
    }
}

function divisionclose()
{

var iframe=document.getElementById("diviframedivision");
iframe.style.visibility='hidden';

}


function divisionselectAll()
{
if(document.frmlist_service.chkdivision)
  {
  
        for(i=0;i<document.frmlist_service.chkdivision.length;i++)
        {
                document.frmlist_service.chkdivision[i].checked=true;
                
        }
    }
}

function oftypeonchange()
{

 if(document.frmlist_service.rad_off[3].checked)
 {
   getDivision('division');
 }
 
}

function fnoption()
{
var din=document.getElementById("option");
    din.style.display="block";
}
function getofftype()
{
// alert('inside office');
  //  alert(regionflag);
       //alert("inside office type");   
    
    if(offtypeflag==true)
    {
           
             var iframe=document.getElementById("diviframeofftype");
             iframe.style.visibility="visible";
            // iframe.focus();
           // return;
    }
  
     var url="../../../../../ListAllCategory_Vacancy_Position?OLevel=offtype" ;
    
    var req=getTransport();
    req.open("GET",url,false);        
    req.send(null);
    
                var iframe=document.getElementById("diviframeofftype");
                iframe.style.visibility="visible";
              
                if(navigator.appName.indexOf("Microsoft")!=-1)
                    iframe.innerHTML=req.responseText;
                else
                    iframe.innerText=req.responseText;
                iframe.innerHTML=req.responseText;
              
               offtypeflag=true;
             /* }
        }
    }
    req.send(null);*/
}


function nullcheck_roles()
{
	/*if(document.frmlist_service.cmbsgroup.value==0)
	{
		alert('Please Select the Service Group');
		return false;
	}*/
	
	return true;
}
function VisibleOfficeType()
{
var iframe=document.getElementById("SpecificOffType");
iframe.style.display='inline';
iframe.style.visibility='visible';
}
function HideOfficeType()
{
var iframe=document.getElementById("SpecificOffType");
iframe.style.display='none';
iframe.style.visibility='hidden';
}

function frmsubmit()
{
   
        var url="../../../../../ListOfEmp_YearExp_Office?OLevel=submit" ;
        
        //office validation
        if(document.frmlist_service.OffType[0].checked==true)
        {
                url=url+"&offlevel=all";
                document.frmlist_service.offlevel.value='all';
        }
        else
        {
                url=url+"&offlevel=specific";
                 document.frmlist_service.offlevel.value='specific';
                
                // select the office 
                  var type=document.frmlist_service.cmbolevel.options[document.frmlist_service.cmbolevel.selectedIndex].value;
                 if(type=="")
                 {
                    alert('Select the Office Level');
                    document.frmlist_service.cmbolevel.focus();
                    return;
                }
                else
                {
                    url=url+"&office="+type;
                    document.frmlist_service.office.value=type;
                    
                    if(document.frmlist_service.optoffice[0].checked==true)
                    {
                            url=url+"&officetype=all";
                             document.frmlist_service.officetype.value='all';
                    }
                    else
                    {
                            url=url+"&officetype=specific";
                             document.frmlist_service.officetype.value='specific';
                            if(type=='RN')
                            {
                            ////////
                            var region="";
                            if(document.frmlist_service.chkregion)
                              {
                              
                                        if(document.frmlist_service.chkregion.length)
                                        {
                                                  for(i=0;i<document.frmlist_service.chkregion.length;i++)
                                                    {
                                                            if(document.frmlist_service.chkregion[i].checked==true)
                                                                    region= region+document.frmlist_service.chkregion[i].value +",";
                                                            alert("HI Reg "+region);
                                                    }
                                                    if(region!="")
                                                    {
                                                        region=region.substring(0,region.length-1);
                                                         url=url+"&officeselected="+region;
                                                         document.frmlist_service.officeselected.value=region;
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Region.');
                                                            document.frmlist_service.cmbregion[0].focus(); 
                                                            return;
                                                    }
                                            
                                        }
                                        else{
                                           
                                                if(document.frmlist_service.chkregion.checked==true)
                                                {
                                                            region= document.frmlist_service.chkregion.value ;
                                                            document.frmlist_service.officeselected.value=region;
                                                }
                                                 else
                                                    {
                                                           alert('Select the Region..');
                                                            document.frmlist_service.cmbregion.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                 else
                                {
                                       alert('Select the Region...');
                                        document.frmlist_service.cmbregion.focus(); 
                                        return ;
                                }    
                            ////
                            
                            }
                            
                            else if(type=='CL')
                            {
                            
                            ////////
                            var circle="";
                            if(document.frmlist_service.chkcircle)
                              {
                              
                                       if(document.frmlist_service.chkcircle.length )
                                        {
                                                
                                                    for(i=0;i<document.frmlist_service.chkcircle.length;i++)
                                                    {
                                                            if(document.frmlist_service.chkcircle[i].checked==true)
                                                                    circle= circle+document.frmlist_service.chkcircle[i].value +",";
                                                            
                                                    }
                                                    if(circle!="")
                                                    {
                                                        circle=circle.substring(0,circle.length-1);
                                                         url=url+"&officeselected="+circle;
                                                         document.frmlist_service.officeselected.value=circle;
                                                    }
                                                    else
                                                    {
                                                           alert('Select the Circle.');
                                                            document.frmlist_service.cmbcircle.focus(); 
                                                             return;
                                                    }
                                        }
                                        else{
                                          
                                                if(document.frmlist_service.chkcircle.checked==true)
                                                {
                                                            circle= document.frmlist_service.chkcircle.value ;
                                                            document.frmlist_service.officeselected.value=circle;
                                                           // alert(circle);
                                                }
                                                 else
                                                    {
                                                           alert('Select the Circle..');
                                                            document.frmlist_service.cmbcircle.focus(); 
                                                            return;
                                                    }
                                                     //alert(region);
                                                            
                                        }
                                }
                                else
                                {
                                       alert('Select the Circle...');
                                       try{
                                        document.frmlist_service.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.frmlist_service.cmbregion.focus(); 
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                            else  if(type=='DN')
                            {
                           
                            ////////
                            var division="";
                            if(document.frmlist_service.chkdivision)
                              {
                             //alert(document.frmlist_service.chkregion.length);
                                     if(document.frmlist_service.chkdivision.length )
                                        {
                                        
                                        
                                                for(i=0;i<document.frmlist_service.chkdivision.length;i++)
                                                {
                                                        if(document.frmlist_service.chkdivision[i].checked==true)
                                                                division= division+document.frmlist_service.chkdivision[i].value +",";
                                                        
                                                }
                                                
                                                if(division!="")
                                                {
                                                    division=division.substring(0,division.length-1);
                                                     url=url+"&officeselected="+division;
                                                     document.frmlist_service.officeselected.value=division;
                                                     
                                                }
                                                else
                                                {
                                                       alert('Select the Division.');
                                                        document.frmlist_service.cmbdivision.focus(); 
                                                         return;
                                                }
                                        }
                                        else
                                        {
                                                if(document.frmlist_service.chkdivision.checked==true)
                                                {
                                                                division= document.frmlist_service.chkdivision.value;
                                                                    //division=division.substring(0,division.length-1);
                                                                 url=url+"&officeselected="+division;
                                                                 document.frmlist_service.officeselected.value=division;
                                                                 
                                                }
                                                else
                                                {
                                                       alert('Select the Division..');
                                                        document.frmlist_service.cmbdivision.focus(); 
                                                         return;
                                                }
                                        
                                        
                                        }
                                }
                                 else
                                {
                                       alert('Select the Division...');
                                       try{
                                        document.frmlist_service.cmbdivision.focus(); 
                                        }catch(e)
                                        {
                                        try{
                                        document.frmlist_service.cmbcircle.focus(); 
                                        }
                                        catch(e){
                                        document.frmlist_service.cmbregion.focus(); 
                                        }
                                        }
                                         return;
                                }
                                    
                            ////
                            
                            }
                        
                    }
                        
                    
                }
        }
       
        alert(url);   
        //select the output type
        if(document.frmlist_service.optoutputtype[0].checked==true)
        {
                url=url+"&outputtype=pdf";
                document.frmlist_service.outputtype.value='pdf';
        }
        else if(document.frmlist_service.optoutputtype[1].checked==true)
        {
                url=url+"&outputtype=excel";
                document.frmlist_service.outputtype.value='excel';
        }
        else if(document.frmlist_service.optoutputtype[2].checked==true)
        {
                url=url+"&outputtype=html";
                 document.frmlist_service.outputtype.value='html';
        }
        
      
    
  //  document.frmlist_service.action="../../../../../ListOfEmp_YearExp_Office";
   // document.frmlist_service.submit();
   /* var req=getTransport();
    req.open("POST",url,false);  
    req.send(null);*/

}
    

function clearall()
{
	location.reload(true);
//	document.frmlist_service.rad_off[0].checked='checked';
//	document.getElementById("trofficeselection").style.display='none';
//	document.getElementById("divregion").style.display='none';
//	document.getElementById("divcircle").style.display='none';
//	document.getElementById("divofftype").style.display='none';
//	document.getElementById("divdivision").style.display='none';
//	for(i=0;i<document.frmlist_service.selectShedule.length;i++){
//	      if(document.frmlist_service.selectShedule[i].checked){
//	    	  document.frmlist_service.selectShedule[i].checked=false;
//	      }
//	}
//	document.frmlist_service.cmbMonth.options[0].selected='selected';
//	document.frmlist_service.txtYear.options[0].selected='selected';
//	document.frmlist_service.selectShedule.options[0].selected='selected';
//	document.frmlist_service.cmbReportType.options[0].selected='selected';
//	document.frmlist_service.cmbsgroup.options[0].selected='selected';	
//	document.frmlist_service.cmbsgroup1.options[0].selected='selected';	
//	document.frmlist_service.cmbDesignation.options[0].selected='selected';	
//	document.frmlist_service.cmbCadre.options[0].selected='selected';
	
}


//alert('hai com js');
var __pagination=5;
//********************  Year Constant Range *****************************
var _Service_Period_Beg_Year=1966;

/*function mouseclick()
{
   if(event.button==2)
   {
     alert('Premission denied to right click');
        return false;
    }
}
window.onmousedown=mouseclick;
window.onmouseclick=mouseclick;
document.onmousedown=mouseclick;
document.onmouseclick=mouseclick;
*/

//***********************disable the right mouse click*****************************

//for temporary purpose it has been commented

var message="Permission denied to right click";

function clickIE4(){
if (event.button==2){
alert(message);
return false;
}
}

function clickNS4(e){
if (document.layers||document.getElementById&&!document.all){
if (e.which==2||e.which==3){
alert(message);
return false;
}
}
}


//upto these

if (document.layers){
document.captureEvents(Event.MOUSEDOWN);
document.onmousedown=clickNS4;
}
else if (document.all&&!document.getElementById){
document.onmousedown=clickIE4;
}

document.oncontextmenu=new Function("alert(message);return false")
//***********************************************************************************

//****************************disable the content copy**********************
/*function onKeyDown(event) {
  // current pressed key
  var unicode=event.charCode? event.charCode : event.keyCode;
  var pressedKey = String.fromCharCode(unicode).toLowerCase();

  if (event.ctrlKey && (unicode == 67 || unicode == 99)) 
  {
    
    // disable key press porcessing
    alert("Permission denied to copy the content");
    typeof event.which == 'undefined' ? event.keyCode == 0 : event.which == 0;

    event.returnValue = false;
    
    //return false;
  }

} 

*/
//********************************************************************************
//*********************  change the cursor *************************************8
function mousewait()
{

    alert('please wait......');
    return false;
    //status="please wait...";
}
function mousewait1()
{

    status= 'please wait......';
    return false;
    //status="please wait...";
}

function startwaiting(frm)
{
    //alert(frm.elements);
    // if( frm.elements!=null)
     {
        
        for(i=0;i<frm.elements.length;i++)
       {
            if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
                frm.elements[i].style.cursor='wait';
                //document.HRE_EmployeeServiceDetails.elements[i].onmousedown=function(){return false;}
        }
    }
    document.body.style.cursor='wait';
    
    //document.onmousedown=mousewait;
    //document.onclick=mousewait;
}

function statuswaiting(frm)
{
    //if(frm.elements!='undefined' && frm.elements!=null)
             for(i=0;i<frm.elements.length;i++)
           {
                    if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
                        frm.elements[i].style.cursor='wait';
                    //document.HRE_EmployeeServiceDetails.elements[i].onmousedown=function(){return false;}
            }
    document.body.style.cursor='wait';
    
    //document.onmousedown=mousewait1;
    //document.onclick=mousewait1;
}


function stopwaiting(frm)
{
    //if( frm.elements!=null)
        for(i=0;i<frm.elements.length;i++)
        {
                if(frm.elements[i]!='undefined' && frm.elements[i]!=null)
                    frm.elements[i].style.cursor='default';
        }
    document.body.style.cursor='default';
    
    document.onmousedown=null;
    document.onclick=null;
    status= '';

}

//********************************************************************************

//This Coding for Date Validation and Checking     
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
                return false; 
        }
       

}

function mycheckcurdt(t)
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
            var dayobj = new Date(currentYear, currentMonth-1, currenDay);
            //alert(currentYear == getCurrentYear()  && currentMonth == getCurrentMonth() && currenDay > getCurrentDay());
            if(parseInt(currentYear) > parseInt(getCurrentYear())  || currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                        alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+ _Service_Period_Beg_Year);
                                t.value="";
                                t.focus();
                                return false;
                        }
                    }
                    
            }
           else if(dayobj.getMonth()+1!=currentMonth){
        	   alert("Enter Valid Month");
        	   t.value="";
        	return false;   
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
            
                    alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
           } 
           else if(currentYear == getCurrentYear())
            {
                    if( currentMonth > getCurrentMonth())
                    {
                         alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
                        t.value="";
                        t.focus();
                        return false;
                    }
                    else if( currentMonth == getCurrentMonth())
                    {
                        if(currenDay > getCurrentDay() )
                        {
                                alert('Entered date should be less than or equal to current date and \n year should be greater than or equal to '+_Service_Period_Beg_Year);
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
            return false;
    }
    return true;
    
}

function mycheckdt(t)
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
            if(currentYear<1970)
            {
            
                    alert('Entered date should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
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
         
            if(currentYear<_Service_Period_Beg_Year)
            {
            
                    alert('Entered date should be greater than or equal to '+_Service_Period_Beg_Year);
                    t.value="";
                    t.focus();
                    return false;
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

function numonly(e)
    {
        var unicode=e.charCode? e.charCode : e.keyCode
        if (unicode!=8)
        {
            if (unicode<48||unicode>57) 
                return false 
        }
    }
 
 
 
 function nonanum(e)
{
    var unicode=e.charCode? e.charCode : e.keyCode
    //alert(unicode);
    if (unicode!=8)
    {
        if (unicode==32 || (unicode>=65 && unicode<=90) || (unicode>=97 && unicode<=122) || unicode==45 || unicode==95 ||unicode==46 || unicode==9)
            return true;
        else
            return false;
    }
}

/*
body.onkeypress()= function ()
{
    var unicode=event.charCode? event.charCode : event.keyCode
    alert(unicode);
    if (unicode!=8)
    {
        if (unicode==32 || (unicode>=65 && unicode<=90) || (unicode>=97 && unicode<=122) || unicode==45 || unicode==95 ||unicode==46 || unicode==9)
            return true;
        else
            return false;
    }
}*/
