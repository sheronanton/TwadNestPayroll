 alert("cadfadfadg");
var winemp;
var seq = 0;
var common = "";
var length = 0;
var flag, command, response="";
var pagesize = 10;
var emptype="";
var rec_len=0;
var knt_count =new Array();
var sal_year_month=new Array();
var sal_yr=new Array();
var sal_mth=new Array();
var prd_slno=new Array();
var rep_perd=new Array();
var no_days=new Array();
var re_basic=new Array();

var E01_due=new Array();
var E01_drawn=new Array();
var due_diff=new Array();
var drawn_diff=new Array();

var E02_due=new Array();
var E02_drawn=new Array();
var E02_diff=new Array();


var E05_due=new Array();
var E05_drawn=new Array();
var E05_diff=new Array();

var E06_due=new Array();
var E06_drawn=new Array();
var E06_diff=new Array();

var ded_totals=new Array();
var nettotal=new Array();
//var D06_diff=new Array();

var E07_due=new Array();
var E07_drawn=new Array();
var E07_diff=new Array();


var E09_due=new Array();
var E09_drawn=new Array();
var E09_diff=new Array();

var E14_due=new Array();
var E14_drawn=new Array();
var E14_diff=new Array();


var rowtype=new Array();

var monthly_pay_value=new Array();

var diff_total=new Array();

var Grand_total=0;



//*************************************** Request **********************************************************************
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
//********************************** Get Response From Servlet *****************************************************
function processResponse(req)
{
	if(req.readyState==4)
	{
		if(req.status==200)
		{		
		//alert(req.responseText);
			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	              var command=tagCommand.firstChild.nodeValue;
	              
	              
	              if(command=="save")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  if(flag=="success")
	            	  {
	            		 // alert("success");
	            		  alert("Record Updated Successfully");
	            		 
	            		  
	            	  }
	            	  javascript:location.reload(true);
	              }
	              else if(command=="existvalue")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
//	            	  alert(flag);
	            	  if(flag=="success")
	            	  {
	            		  var len = response.getElementsByTagName("count").length;
	            		  for(var i=0;i<len;i++)
	            		  {
	            		  var SALARY_YEAR=baseresponse.getElementsByTagName("SALARY_YEAR")[i].firstChild.nodeValue;
	            		  var SALARY_MONTH=baseresponse.getElementsByTagName("SALARY_MONTH")[i].firstChild.nodeValue;
	            		  var REP_PERD_SLNO=baseresponse.getElementsByTagName("REP_PERD_SLNO")[i].firstChild.nodeValue;
	            		  
	            		  var basic_drawn=baseresponse.getElementsByTagName("basic_drawn")[i].firstChild.nodeValue;
	            		  var basic_due=baseresponse.getElementsByTagName("basic_due")[i].firstChild.nodeValue;
	            		  var basic_diff=baseresponse.getElementsByTagName("basic_diff")[i].firstChild.nodeValue;
	            		  
	            		  var spl_drawn=baseresponse.getElementsByTagName("spl_drawn")[i].firstChild.nodeValue;
	            		  var spl_due=baseresponse.getElementsByTagName("spl_due")[i].firstChild.nodeValue;
	            		  var spl_diff=baseresponse.getElementsByTagName("spl_diff")[i].firstChild.nodeValue;
	            		
	            		  
	            		  var da_drawn=baseresponse.getElementsByTagName("da_drawn")[i].firstChild.nodeValue;
	            		  var da_due=baseresponse.getElementsByTagName("da_due")[i].firstChild.nodeValue;
	            		  var da_diff=baseresponse.getElementsByTagName("da_diff")[i].firstChild.nodeValue;
	            		  
	            		  var hra_drawn=baseresponse.getElementsByTagName("hra_drawn")[i].firstChild.nodeValue;
	            		  var hra_due=baseresponse.getElementsByTagName("hra_due")[i].firstChild.nodeValue;
	            		  var hra_diff=baseresponse.getElementsByTagName("hra_diff")[i].firstChild.nodeValue;
	            		  
	            		  var cca_drawn=baseresponse.getElementsByTagName("cca_drawn")[i].firstChild.nodeValue;
	            		  var cca_due=baseresponse.getElementsByTagName("cca_due")[i].firstChild.nodeValue;
	            		  var cca_diff=baseresponse.getElementsByTagName("cca_diff")[i].firstChild.nodeValue;
	            		  
	            		  
	            		  var ma_drawn=baseresponse.getElementsByTagName("ma_drawn")[i].firstChild.nodeValue;
	            		  var ma_Due=baseresponse.getElementsByTagName("ma_Due")[i].firstChild.nodeValue;
	            		  var ma_Diff=baseresponse.getElementsByTagName("ma_Diff")[i].firstChild.nodeValue;
	            		  
	            		  
	            		  
	            		  var comp_drawn=baseresponse.getElementsByTagName("comp_drawn")[i].firstChild.nodeValue;
	            		  var comp_due=baseresponse.getElementsByTagName("comp_due")[i].firstChild.nodeValue;
	            		  var comp_diff=baseresponse.getElementsByTagName("comp_diff")[i].firstChild.nodeValue;
	            		  
	            		  
	            		  var cpsamt=baseresponse.getElementsByTagName("cpsamt")[i].firstChild.nodeValue;
	            		  
	            		  
	            		  var MONTHLY_PAY=baseresponse.getElementsByTagName("MONTHLY_PAY")[i].firstChild.nodeValue;
//	            		  alert(basic_due);
	            		  
	            		  
	            		  for(var j=0;j<prd_slno.length;j++)
	            		  {
	            			  
	      					
	      					
	            			  if(SALARY_YEAR==sal_yr[j] && sal_mth[j]==SALARY_MONTH && prd_slno[j]==REP_PERD_SLNO)
	            			  {
	            				  
	            				 
	            				E01_due[j]=basic_due;
	  	      					E01_drawn[j]=basic_drawn;
	  	      					
	  	      					E02_due[j]=spl_due;
  	      						E02_drawn[j]=spl_drawn;
//	  	      					E01_diff[j]=basic_diff;
//	  	      				 alert(E01_due[j]);
	  	      					E05_due[j]=da_due;
	  	      					E05_drawn[j]=da_drawn;
//	  	      					E05_diff[j]=da_diff;
	  	      					
	  	      					E06_due[j]=hra_due;
	  	      					E06_drawn[j]=hra_drawn;
//	  	      					E06_diff[j]=hra_diff;
	  	      					
	  	      					E07_due[j]=cca_due;
	  	      					E07_drawn[j]=cca_drawn;
	  	      					
		  	      				E09_due[j]=ma_Due;
	  	      					E09_drawn[j]=ma_drawn;
	  	      					
	  	      					E14_due[j]=comp_due;
	  	      					E14_drawn[j]=comp_drawn;
  	      					
//	  	      					E07_diff[j]=cca_diff;
	  	      				    ded_totals[j]=cpsamt;
	  	      				    monthly_pay_value[j]=MONTHLY_PAY;
	  	      					
//	  	      					diff_total[j]=parseInt(E01_diff[j])+parseInt(E05_diff[j])+parseInt(E06_diff[j])+parseInt(E07_diff[j]);
//	  	      				 alert(E01_due[j]);
	            			  }
	            		  }
	            		  
	            		  
	            		  }
	            		 
	            		  total_values();
	            	  }
	              }
	              else if(command=="getEmployee_details")
	              {
	            	  var flag=baseresponse.getElementsByTagName("flag")[0].firstChild.nodeValue;
	            	  alert(flag);
	            	  if(flag=="success")
	            	  {
	            		  //alert("req---->"+req.responseText);
	            		  var emp_name=baseresponse.getElementsByTagName("emp_name")[0].firstChild.nodeValue;
	            		  var designation=baseresponse.getElementsByTagName("designation")[0].firstChild.nodeValue;
	            		  alert("emptype-------->"+emptype);
	            		  emptype=baseresponse.getElementsByTagName("emptype")[0].firstChild.nodeValue;
	            		  document.getElementById("emp_name").value=emp_name;
	            		  document.getElementById("designation").value=designation;
	            		  
	            		  var PAY_ARREAR_SANCTION_ID=baseresponse.getElementsByTagName("PAY_ARREAR_SANCTION_ID")[0].firstChild.nodeValue;
	            		  var SAN_PROCEEDING_NO=baseresponse.getElementsByTagName("SAN_PROCEEDING_NO")[0].firstChild.nodeValue;
	            		  var SAN_PROCEEDING_DATE=baseresponse.getElementsByTagName("SAN_PROCEEDING_DATE")[0].firstChild.nodeValue;	            		  
	            		  var ARREAR_EFFECT_FROM_DATE=baseresponse.getElementsByTagName("ARREAR_EFFECT_FROM_DATE")[0].firstChild.nodeValue;
	            		  var ARREAR_EFFECT_TO_DATE=baseresponse.getElementsByTagName("ARREAR_EFFECT_TO_DATE")[0].firstChild.nodeValue;
	            		  alert("PAY_ARREAR_SANCTION_ID----->"+PAY_ARREAR_SANCTION_ID);
	            		  document.getElementById("sanc_id").value=PAY_ARREAR_SANCTION_ID;
	            		  document.getElementById("sanc_proc_no").value=SAN_PROCEEDING_NO;
	            		  document.getElementById("sanc_proc_date").value=SAN_PROCEEDING_DATE;	            		
	            		  document.getElementById("eff_from").value=ARREAR_EFFECT_FROM_DATE;
	            		  document.getElementById("eff_to").value=ARREAR_EFFECT_TO_DATE;
	            		  
	            		  var dates=new Array();
	            		  var dates1=new Array();
	            		  
	            		  var dates=ARREAR_EFFECT_FROM_DATE.split("/");
	            		  var dates1=ARREAR_EFFECT_TO_DATE.split("/");
	            		  
	            		  var start_month=dates[1];
	            		  var start_year=dates[2];
	            		  var end_month=dates1[1];
	            		  var end_year=dates1[2];
	            		  var len=0;
	            		  
	            		  getPeriod();
	            	  }
	            	  else if(flag=="noteligible"){
	            		  alert("Employee Not Eligible");
	            	  }
	            	  else if(flag=="entry")
	            	  {
	            	  }
	            	  else
	            	  {
	            		  alert("Enter Valid Employee ID");
	            	  }
	              }
		}
	}
}
//******************************** Get Employee POP UP **************************************************************


function servicepopupSR()
{
	
    if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
      // alert('test11111');     
  // winemp= window.open("../../../../org/hrms/payroll/jsp/EmpSelectionPopupforOffice.jsp","Employeesearch","status=1,height=500,width=600,resizable=YES, scrollbars=yes"); 
    winemp= window.open("../../../../org/HR/HR1/EmployeeMaster/jsps/EmpRelievalPopup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
    winemp.moveTo(250,250);  
    winemp.focus();
    
}

function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
};

function doParentEmp(emp,name,designation)
{

    document.getElementById("emp_id").value=emp;

    
    getEmployee_details();
    closeWin();

}

//***************************************** GET Employee sanction Details *********************************************

function getEmployee_details()
{
	var emp_id=document.getElementById("emp_id").value;
	var url="../../../../hrm_pay_arrear_emp_earn_upd_7th?command=getEmployee_details&emp_id="+emp_id;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null);
	
}
//************************************************ GET EXISTING VALUES **********************************************************************
function getExist_value()
{
	

	var emp_id=document.getElementById("emp_id").value;
	var san_id=document.getElementById("sanc_id").value;
	var url="../../../../hrm_pay_arrear_emp_earn_upd_7th?command=existvalue&emp_id="+emp_id+"&san_id="+san_id;
//	alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	processResponse(req);
	    };
	    req.send(null);
	

}
//************************************************ get DA ************************************************************************************

function get_da(val)  
{
	// alert("get_da----");
	var ids=sal_yr[val]+"_"+sal_mth[val]+"_"+prd_slno[val];
	
	var emp_id=document.getElementById("emp_id").value;
	var eligible_pay=document.getElementById("month_pay_"+ids).value;
	monthly_pay_value[val]=eligible_pay;
	//alert("val----"+val+""+"monthly_pay_value---"+monthly_pay_value[val]);
	var san_id=document.getElementById("sanc_id").value;
	var syear=sal_yr[val];
	var smonth=sal_mth[val];
	var perd=prd_slno[val];
	var url="../../../../hrm_pay_arrear_emp_earn_upd_7th?command=get_da&emp_id="+emp_id+"&eligible_pay="+eligible_pay;
	url=url+"&syear="+syear+"&smonth="+smonth+"&perd="+perd+"&san_id="+san_id ;
	
	// alert("url-----"+url);
		var req=getTransport();
	    req.open("POST",url,false);
	    req.onreadystatechange=function()
	    {
	    	if(req.readyState==4)
	    	{

	    		if(req.status==200)
	    		{

    			//alert(req.responseText);
	    			      var baseresponse=req.responseXML.getElementsByTagName("response")[0];
	    	              var tagCommand=baseresponse.getElementsByTagName("command")[0];
	    	              var command=tagCommand.firstChild.nodeValue;
	    	              
	    	              
	    	              if(command=="get_da")
	    	              {
	    	            	  
	    	            	  getExist_value();
	    	              }
	    		}
	    	}
	    	
	    };
		
	    req.send(null);
	 

	
	

}
//*************************************************** GET PERIOD *****************************************************************************

function getPeriod()
{
	var emp_id=document.getElementById("emp_id").value;
	var san_id=document.getElementById("sanc_id").value;
	var url="../../../../hrm_pay_arrear_emp_earn_upd_7th?command=getPeriod&emp_id="+emp_id+"&san_id="+san_id;
	//alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	    	viewResponse(req);
	    };
	    req.send(null);
	
}
var id_value=0;
//*************************************** page Count ************************************************************************
function viewResponse(req)
{
	 if(req.readyState==4)
    { 
    	
        if(req.status==200)
        {   
        //	alert("alert----------"+req.responseText);
        	id_value=0;
        	response=req.responseXML.getElementsByTagName("response")[0];
          		changepagesize();
				
            
            statusflag=true;
          
        }
    }
}

function changepagesize()
{
	
	pagesize = document.getElementById("cmbpagination").value;
	var len = response.getElementsByTagName("count").length;
	 var cmbpage = document.getElementById("cmbpage");

	try {
		cmbpage.innerHTML = "";
	} catch (e) {
		cmbpage.innerText = "";
	}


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

	var tlist = document.getElementById("tbody");
	try {
		tlist.innerHTML = "";
	} catch (e) {
		tlist.innerText = "";
	}
	var san_emp=document.getElementById("tbody");
    var child=san_emp.childNodes;
    for(var c=child.length-1;c>=1;c--)
    {
    	san_emp.removeChild(child[c]);
    }
	var len = response.getElementsByTagName("count").length;
	var flag=response.getElementsByTagName("flag")[0].firstChild.nodeValue;
		if(flag=='success'){
			
			var pageno = document.getElementById("cmbpage").value;

			var ul = 0, ll = 0;

			ul = pageno * pagesize;
			ll = ul - pagesize;
			
			if(id_value==0)
			{
				//alert(len);
				for(var k=0;k<len;k++)
				{
					var knt=response.getElementsByTagName("knt")[k].firstChild.nodeValue;
					var sal_yr_month=response.getElementsByTagName("sal_yr_month")[k].firstChild.nodeValue;
					var NO_OF_DAYS=response.getElementsByTagName("NO_OF_DAYS")[k].firstChild.nodeValue;
					var rep_prds=response.getElementsByTagName("rep_prd")[k].firstChild.nodeValue;
					
					var syear=response.getElementsByTagName("sal_yr")[k].firstChild.nodeValue;
					var smonth=response.getElementsByTagName("sal_mnth")[k].firstChild.nodeValue;
					var sprd=response.getElementsByTagName("prd")[k].firstChild.nodeValue;
					
					var reBasic=response.getElementsByTagName("reBasic")[k].firstChild.nodeValue;
					var basic_value=response.getElementsByTagName("basic_value")[k].firstChild.nodeValue;
					var spl_value=response.getElementsByTagName("spl_value")[k].firstChild.nodeValue;
					
					var da_value=response.getElementsByTagName("da_value")[k].firstChild.nodeValue;
					var hra_value=response.getElementsByTagName("hra_value")[k].firstChild.nodeValue;
					var cca_value=response.getElementsByTagName("cca_value")[k].firstChild.nodeValue;
					var ma_Value=response.getElementsByTagName("ma_Value")[k].firstChild.nodeValue;
					var comp_value=response.getElementsByTagName("comp_value")[k].firstChild.nodeValue;
					var rtype=response.getElementsByTagName("PERIOD_TYPE")[k].firstChild.nodeValue;
					
					var revised_da_amt=response.getElementsByTagName("revised_da_amt")[k].firstChild.nodeValue;
					var revised_hra_amt=response.getElementsByTagName("revised_hra_amt")[k].firstChild.nodeValue;
					var revised_cca_amt=response.getElementsByTagName("revised_cca_amt")[k].firstChild.nodeValue;
					var revised_ma_amt=response.getElementsByTagName("revised_ma_amt")[k].firstChild.nodeValue;
					var revised_spl_amt=response.getElementsByTagName("revised_spl_amt")[k].firstChild.nodeValue;
					
					
					//alert("sal_yr_month-----"+sal_yr_month+" "+"NO_OF_DAYS--------"+NO_OF_DAYS+" "+"rep_prds----"+rep_prds+" "+"syear------"+syear+" "+"smonth----"+smonth+" "+"sprd----"+sprd);
					//alert("basic_value-----"+basic_value+" "+"spl_value----"+spl_value+" "+"da_value-----"+da_value+" "+"hra_value-----"+hra_value+" "+"cca_value-----"+cca_value+" "+"comp_value------"+comp_value+" "+"rtype----"+rtype);
				
					//alert(revised_hra_amt);
					//alert(hra_value)
					
					re_basic[k]=reBasic;
					knt_count[k]=knt;
					sal_year_month[k]=sal_yr_month;
					no_days[k]=NO_OF_DAYS;
					rep_perd[k]=rep_prds;
					
					sal_yr[k]=syear;
					sal_mth[k]=smonth;
					prd_slno[k]=sprd;
					
					E01_due[k]=reBasic;
					E01_drawn[k]=basic_value;
					
					E02_due[k]=revised_spl_amt;
					E02_drawn[k]=spl_value;
					
//					alert(E01_drawn[k]);
					
					E05_due[k]=revised_da_amt;
					E05_drawn[k]=da_value;
//					E05_diff[k]="";
					
					E06_due[k]=revised_hra_amt;
					E06_drawn[k]=hra_value;
//					E06_diff[k]="";
					
					E07_due[k]=revised_cca_amt;
					E07_drawn[k]=cca_value;
					
					E09_due[k]=revised_ma_amt;
					E09_drawn[k]=ma_Value;
					
//					E07_diff[k]="";
					
					E14_due[k]=revised_spl_amt;
					E14_drawn[k]=comp_value;
//					E14_diff[k]="";
					
					
					due_diff[k]="";
					drawn_diff[k]="";
					
					
					diff_total[k]="";
					ded_totals[k]="";
					nettotal[k]="";
//					var ded_totals=new Array();
//					var total=new Array();
					
					monthly_pay_value[k]="";
					if(rtype=="null" || rtype=="")
						rowtype[k]="REG";
						else
					rowtype[k]=rtype;
					
					//alert("E06_due[k]----->"+E06_due[k])
					
				}
				id_value=parseInt(id_value)+1;
			}
			
			for ( var i = ll; i < ul; i++) {
				
				if(i<knt_count.length)
				{
					//alert("row creation if loop----")
					//alert("------->"+re_basic[i]);
					var id=sal_yr[i]+"_"+sal_mth[i]+"_"+prd_slno[i];
				
					var row=document.createElement("tr");
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					td.innerHTML=sal_year_month[i];
					row.appendChild(td);
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					td.innerHTML=rep_perd[i];
					row.appendChild(td);
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					td.innerHTML=prd_slno[i];
					row.appendChild(td);
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					td.innerHTML=no_days[i];
					row.appendChild(td);
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "month_pay_"+id);
					input.setAttribute("id", "month_pay_"+id);
					//input.setAttribute("value", re_basic[i]);
//					input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
					input.setAttribute("onblur", "get_da('"+i+"')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					row.appendChild(td);
//****************************** E01 ****************************************************					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E01_due_"+id);
					input.setAttribute("id", "E01_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E01','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E01_drwan_"+id);
					input.setAttribute("id", "E01_drawn_"+id);	
//					input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E01','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);					
					row.appendChild(td);
//****************************** E02 ****************************************************					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E02_due_"+id);
					input.setAttribute("id", "E02_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E02','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E02_drwan_"+id);
					input.setAttribute("id", "E02_drawn_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E02','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);					
					row.appendChild(td);
//****************************** E05 ****************************************************						
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E05_due_"+id);
					input.setAttribute("id", "E05_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E05','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E05_drwan_"+id);
					input.setAttribute("id", "E05_drawn_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E05','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					row.appendChild(td);
//****************************** E06 ****************************************************						
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E06_due_"+id);
					input.setAttribute("id", "E06_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E06','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E06','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E06_drwan_"+id);
					input.setAttribute("id", "E06_drawn_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E06','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E06','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					row.appendChild(td);
//****************************** E07 ****************************************************						
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E07_due_"+id);
//					input.setAttribute("style", "background:#E0EAF1;color:#ff3333;");
					input.setAttribute("id", "E07_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E07','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E07_drwan_"+id);
					input.setAttribute("id", "E07_drawn_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E07','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					row.appendChild(td);
//****************************** E09 ****************************************************						
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E09_due_"+id);
//					input.setAttribute("style", "background:#E0EAF1;color:#ff3333;");
					input.setAttribute("id", "E09_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E09','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E09_drwan_"+id);
					input.setAttribute("id", "E09_drawn_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E09','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					row.appendChild(td);					
					
					
					
//****************************** E14 ****************************************************		
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E14_due_"+id);
//					input.setAttribute("style", "background:#E0EAF1;color:#ff3333;");
					input.setAttribute("id", "E14_due_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E14','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E14','due')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "E14_drwan_"+id);
					input.setAttribute("id", "E14_drawn_"+id);
//					input.setAttribute("onblur", "get_diff_amt('E14','"+id+"','"+i+"')");
					input.setAttribute("onchange", "fill_value('"+i+"','E14','drawn')");
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					td.appendChild(input);
					row.appendChild(td);
//****************************** Diff ****************************************************						
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "due_diff_"+id);
					input.setAttribute("id", "due_diff_"+id);
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					input.setAttribute("readonly", "readonly");
					td.appendChild(input);
					var br =document.createElement("br");
					td.appendChild(br);
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "drawn_diff_"+id);
					input.setAttribute("id", "drawn_diff_"+id);
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					input.setAttribute("readonly", "readonly");
					td.appendChild(input);
					row.appendChild(td);
				
					
//**********************************DUE END and DRAWN START*************************************************************					
					
//					var td=document.createElement("td");
//					td.setAttribute("align", "center");
//					var input=document.createElement("input");
//					input.setAttribute("type", "text");
//					input.setAttribute("name", "E01_drwan_"+id);
//					input.setAttribute("id", "E01_drawn_"+id);	
////					input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
//					input.setAttribute("onchange", "fill_value('"+i+"','E01','drawn')");
//					input.setAttribute("size", "3");
//					td.appendChild(input);
//					row.appendChild(td);
					
//					var td=document.createElement("td");
//					td.setAttribute("align", "center");
//					var input=document.createElement("input");
//					input.setAttribute("type", "text");
//					input.setAttribute("name", "E02_drwan_"+id);
//					input.setAttribute("id", "E02_drawn_"+id);
////					input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
//					input.setAttribute("onchange", "fill_value('"+i+"','E02','drawn')");
//					input.setAttribute("size", "3");
//					td.appendChild(input);
//					row.appendChild(td);
					
//					var td=document.createElement("td");
//					td.setAttribute("align", "center");
//					var input=document.createElement("input");
//					input.setAttribute("type", "text");
//					input.setAttribute("name", "E05_drwan_"+id);
//					input.setAttribute("id", "E05_drawn_"+id);
////					input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
//					input.setAttribute("onchange", "fill_value('"+i+"','E05','drawn')");
//					input.setAttribute("size", "3");
//					td.appendChild(input);
//					row.appendChild(td);
					
//					var td=document.createElement("td");
//					td.setAttribute("align", "center");
//					var input=document.createElement("input");
//					input.setAttribute("type", "text");
//					input.setAttribute("name", "E06_drwan_"+id);
//					input.setAttribute("id", "E06_drawn_"+id);
////					input.setAttribute("onblur", "get_diff_amt('E06','"+id+"','"+i+"')");
//					input.setAttribute("onchange", "fill_value('"+i+"','E06','drawn')");
//					input.setAttribute("size", "3");
//					td.appendChild(input);
//					row.appendChild(td);
					
//					var td=document.createElement("td");
//					td.setAttribute("align", "center");
//					var input=document.createElement("input");
//					input.setAttribute("type", "text");
//					input.setAttribute("name", "E07_drwan_"+id);
//					input.setAttribute("id", "E07_drawn_"+id);
////					input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
//					input.setAttribute("onchange", "fill_value('"+i+"','E07','drawn')");
//					input.setAttribute("size", "3");
//					td.appendChild(input);
//					row.appendChild(td);
					
//					var td=document.createElement("td");
//					td.setAttribute("align", "center");
//					var input=document.createElement("input");
//					input.setAttribute("type", "text");
//					input.setAttribute("name", "drawn_diff_"+id);
//					input.setAttribute("id", "drawn_diff_"+id);
//					input.setAttribute("size", "3");
//					input.setAttribute("readonly", "readonly");
//					td.appendChild(input);
//					row.appendChild(td);
					
//**********************************DRAWN END*************************************************************
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "diff_tot_"+id);
					input.setAttribute("id", "diff_tot_"+id);
					input.setAttribute("size", "3");
					input.setAttribute("readonly", "readonly");
					input.setAttribute("style", "text-align: right");					
					td.appendChild(input);
					row.appendChild(td);
					
//********************************* CPS START ***********************************************************
					
				
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "ded_total_"+id);
					input.setAttribute("id", "ded_total_"+id);
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
					if(emptype=="N")
					{
					input.setAttribute("readonly", "readonly");
					}
			
					td.appendChild(input);
					row.appendChild(td);
				
					
					var td=document.createElement("td");
					td.setAttribute("align", "center");
					var input=document.createElement("input");
					input.setAttribute("type", "text");
					input.setAttribute("name", "nettotal_"+id);
					input.setAttribute("id", "nettotal_"+id);
					input.setAttribute("size", "3");
					input.setAttribute("style", "text-align: right");
			//	alert("--------emptype--------"+emptype);
					
					td.appendChild(input);
					row.appendChild(td);
					
					
					san_emp.appendChild(row);
				

//					document.getElementById("diff_tot"+i).style.color="#ff3333";
				}
				
				
				
				
			}
			
			total_values();
			
		}
	else{
		 var iframe=document.getElementById("tbody");
         iframe.focus();
		 if(navigator.appName.indexOf('Microsoft')!=-1)
             iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
         else
             iframe.innerText="There is No Data to Display";
         iframe.innerHTML="<tr><td align=center colspan=4>There is No Data to Display</td></tr>";
	}

		if(id_value==1)
		{
			 getExist_value();
			id_value=id_value+1;
		}
		

}




function total_values()
{
//	alert("total values----");
	var grand_total=0;
	var grand_ded=0;
	var netamt=0;
	grand_ded=parseInt(grand_ded);
	netamt=parseInt(netamt);
	grand_total=parseInt(grand_total);
	
	//alert("prd_slno.length----"+prd_slno.length);
	for(var i=0;i<prd_slno.length;i++)
	{
		//alert("======="+E06_due[i])
		try
		{
			//alert("basic---------"+E01_due[i]);
			//alert("hra ----------"+E06_due[i]);
		var id=sal_yr[i]+"_"+sal_mth[i]+"_"+prd_slno[i];
		//alert("id===="+id);
		
		document.getElementById("E01_due_"+id).value=E01_due[i];
		document.getElementById("E01_drawn_"+id).value=E01_drawn[i];
		
		
		document.getElementById("E02_due_"+id).value=E02_due[i];
		document.getElementById("E02_drawn_"+id).value=E02_drawn[i];
		
		
		document.getElementById("E05_due_"+id).value=E05_due[i];
		document.getElementById("E05_drawn_"+id).value=E05_drawn[i];
		
		document.getElementById("E06_due_"+id).value=E06_due[i];
		document.getElementById("E06_drawn_"+id).value=E06_drawn[i];
		
		document.getElementById("E07_due_"+id).value=E07_due[i];
		document.getElementById("E07_drawn_"+id).value=E07_drawn[i];
		
		document.getElementById("E09_due_"+id).value=E09_due[i];
		document.getElementById("E09_drawn_"+id).value=E09_drawn[i];
		
		document.getElementById("E14_due_"+id).value=E14_due[i];
		document.getElementById("E14_drawn_"+id).value=E14_drawn[i];
		
//		document.getElementById("diff_tot_"+id).value=diff_total[i];
		document.getElementById("diff_tot_"+id).style.color="RED";
		
		if(monthly_pay_value[i]==null || monthly_pay_value[i]=="null" || monthly_pay_value[i]==""){
			document.getElementById("month_pay_"+id).value=re_basic[i];
			get_da(i);
		}
		else{
		document.getElementById("month_pay_"+id).value=monthly_pay_value[i];
		}
		document.getElementById("month_pay_"+id).style.color="#8C8220";
		
		
		
		if(E01_due[i]=="")
			E01_due[i]=0;
		if(E01_drawn[i]=="")
			E01_drawn[i]=0;
		
		if(E02_due[i]=="")
			E02_due[i]=0;
		if(E02_drawn[i]=="")
			E02_drawn[i]=0;
		
		if(E05_due[i]=="")
			E05_due[i]=0;
		if(E05_drawn[i]=="")
			E05_drawn[i]=0;
		
		if(E06_due[i]=="")
			E06_due[i]=0;
		if(E06_drawn[i]=="")
			E06_drawn[i]=0;
		
		if(E07_due[i]=="")
			E07_due[i]=0;
		if(E07_drawn[i]=="")
			E07_drawn[i]=0;
		
		if(E09_due[i]=="")
			E09_due[i]=0;
		if(E09_drawn[i]=="")
			E09_drawn[i]=0;
		
		if(E14_due[i]=="")
			E14_due[i]=0;
		if(E14_drawn[i]=="")
			E14_drawn[i]=0;
		if(ded_totals[i]=="")
			ded_totals[i]=0;
		
		if(nettotal[i]=="")
			nettotal[i]=0;
			
			if( E01_due[i] !=""  && E05_due[i] !="" &&  E01_drawn[i] !="" && E05_drawn[i] !="" && emptype!="N")
	
			
//			alert(E01_due[i] + " " + E05_due[i] + " "+ E01_drawn[i] +" "+ E05_drawn[i]  )
			{ 
			//alert("cpas------------------------->")
			var cps= parseInt(E01_due[i]) + parseInt(E05_due[i]);
			cps=parseInt(cps)-parseInt(E01_drawn[i]) - parseInt(E05_drawn[i]);
			
		//alert("cps---amount---"+cps);
			ded_totals[i]=Math.round(parseInt(cps)*0.1);
			}else
			{
			ded_totals[i]=0;
			}
		due_diff[i]=parseInt(E01_due[i])+parseInt(E02_due[i])+parseInt(E05_due[i])+parseInt(E06_due[i])+parseInt(E07_due[i])+parseInt(E09_due[i])+parseInt(E14_due[i]);
		drawn_diff[i]=parseInt(E01_drawn[i])+parseInt(E02_drawn[i])+parseInt(E05_drawn[i])+parseInt(E06_drawn[i])+parseInt(E07_drawn[i])+parseInt(E09_drawn[i])+parseInt(E14_drawn[i]);		
		diff_total[i]=parseInt(due_diff[i])-parseInt(drawn_diff[i]);
		
		nettotal[i]=parseInt(diff_total[i])-parseInt(ded_totals[i]);
		//alert("ded_totals[i]----"+ded_totals[i]);
		
		
		document.getElementById("due_diff_"+id).value=due_diff[i];
		document.getElementById("drawn_diff_"+id).value=drawn_diff[i];
		document.getElementById("diff_tot_"+id).value=diff_total[i];
		
		document.getElementById("ded_total_"+id).value=ded_totals[i];
		document.getElementById("nettotal_"+id).value=nettotal[i];
		
		document.getElementById("due_diff_"+id).style.color="BLUE";
		document.getElementById("drawn_diff_"+id).style.color="BLUE";
		
		document.getElementById("ded_total_"+id).style.color="#8C8220";
		document.getElementById("nettotal_"+id).style.color="BROWN";
		
		var newamt=diff_total[i];
		if(newamt=="")
			newamt=0;
		grand_total=grand_total+parseInt(newamt);
		
		grand_ded=grand_ded+parseInt(ded_totals[i]);
		netamt=netamt+parseInt(nettotal[i]);
		
//		grand_ded=parseInt(grand_ded);
//		netamt=parseInt(netamt);
		

		
		}
		catch(e)
		{

		}
		
		
	}
	document.getElementById("grand_total").value=grand_total;
	document.getElementById("ded_total").value=grand_ded;
	document.getElementById("diff_total").value=netamt;
	document.getElementById("net_total").value=netamt;
	document.getElementById("grand_total").style.color="RED";
	document.getElementById("ded_total").style.color="#8C8220";
	document.getElementById("diff_total").style.color="BROWN";
	document.getElementById("net_total").style.color="GREEN";
	
	
	
}
//********************************************* full Array Value ********************************************


function fill_value(incval,element,type)
{
//	alert("fill_value------");
	
	var ids=sal_yr[incval]+"_"+sal_mth[incval]+"_"+prd_slno[incval];
	
//alert(ids);
//	alert(incval);
//alert(element);
//alert(type);

	var value="0";
//	alert(element+"_"+type+"_"+ids);
	
	
	
	        if( element=="pay")
			{
	        	monthly_pay_value[incval]=document.getElementById("month_pay_"+ids).value;
				
			}
	        else
	        {
	        	value=document.getElementById(element+"_"+type+"_"+ids).value;
        	
	        	value=parseInt(value);
	        }
	       
		if( element=="E01" && type=="due")
		{
			E01_due[incval]=value;
			
		}
		else if( element=="E01" && type=="drawn")
		{
			E01_drawn[incval]=value;
		}
		
		else if(element=="E02" && type=="due")
		{
			E02_due[incval]=value;
		}
		else if( element=="E02" && type=="drawn")
		{
			E02_drawn[incval]=value;
		}
		
		else if(element=="E05" && type=="due")
		{
			E05_due[incval]=value;
		}
		else if( element=="E05" && type=="drawn")
		{
			E05_drawn[incval]=value;
		}
		
		else if(element=="E06" && type=="due")
		{
			E06_due[incval]=value;
		}
		else if(element=="E06" && type=="drawn")
		{
			E06_drawn[incval]=value;
		}
		
		else if(element=="E07" && type=="due")
		{
			E07_due[incval]=value;
		}
		else if( element=="E07" && type=="drawn")
		{
			E07_drawn[incval]=value;
		}
		else if(element=="E09" && type=="due")
		{
			
				E09_due[incval]=value;
		}
		else if( element=="E09" && type=="drawn")
		{
			E09_drawn[incval]=value;
		}
		else if(element=="E14" && type=="due")
		{
			E14_due[incval]=value;
		}
		else if( element=="E14" && type=="drawn")
		{
			E14_drawn[incval]=value;
			
		}
	
	if(rowtype[incval]!="SLS" && prd_slno[incval]>0 )
	{
		("if ----loop");
	for(var i=incval;i<prd_slno.length;i++)
	{
		if(rowtype[i]!="SLS")
		{
		var id=sal_yr[i]+"_"+sal_mth[i]+"_"+prd_slno[i];
		element_id=element+"_"+type+"_"+id;
		try
		{
	
			
			
			
			if(parseInt(E01_due[i])<=value && element=="E01" && type=="due")
			{
				E01_due[i]=value;
//				if(monthly_pay_value[i]>value)
//					monthly_pay_value[i]=monthly_pay_value[i];
//				else
//				    monthly_pay_value[i]=value;
			}
			else if(parseInt(E01_drawn[i])<=value && element=="E01" && type=="drawn")
			{
				E01_drawn[i]=value;
			}
			
			
			else if(parseInt(E02_due[i])<=value && element=="E02" && type=="due")
			{
				E02_due[i]=value;
			}
			else if(parseInt(E02_drawn[i])<=value && element=="E02" && type=="drawn")
			{
				E05_drawn[i]=value;
			}
			
			
			else if(parseInt(E05_due[i])<=value && element=="E05" && type=="due")
			{
				E05_due[i]=value;
			}
			else if(parseInt(E05_drawn[i])<=value && element=="E05" && type=="drawn")
			{
				E05_drawn[i]=value;
			}
			
			else if(parseInt(E06_due[i])<=value && element=="E06" && type=="due")
			{
				E06_due[i]=value;
			}
			else if(parseInt(E06_drawn[i])<=value && element=="E06" && type=="drawn")
			{
				E06_drawn[i]=value;
			}
			
			else if(parseInt(E07_due[i])<=value && element=="E07" && type=="due")
			{
				E07_due[i]=value;
			}
			else if(parseInt(E07_drawn[i])<=value && element=="E07" && type=="drawn")
			{
				E07_drawn[i]=value;
			}
			else if(parseInt(E09_due[i])<=value && element=="E09" && type=="due")
			{	
				
				E09_due[i]=value;
			}
			else if(parseInt(E09_drawn[i])<=value && element=="E09" && type=="drawn")
			{
				E09_drawn[i]=value;
			}
			else if(parseInt(E14_due[i])<=value && element=="E14" && type=="due")
			{
				E14_due[i]=value;
				
			}
			else if(parseInt(E14_drawn[i])<=value && element=="E14" && type=="drawn")
			{
				E14_drawn[i]=value;
			}
			
	}
		catch(e)
		{
			if(element=="E01" && type=="due")
			{
				E01_due[i]=value;
				monthly_pay_value[i]=value;
			}
			else if(element=="E01" && type=="drawn")
			{
				E01_drawn[i]=value;
			}
			
			else if(element=="E02" && type=="due")
			{
				E02_due[i]=value;
			}
			else if(element=="E02" && type=="drawn")
			{
				E02_drawn[i]=value;
			}
			
			else if(element=="E05" && type=="due")
			{
				E05_due[i]=value;
			}
			else if(element=="E05" && type=="drawn")
			{
				E05_drawn[i]=value;
			}
			
			else if(element=="E06" && type=="due")
			{
				E06_due[i]=value;
			}
			else if(element=="E06" && type=="drawn")
			{
				E06_drawn[i]=value;
			}
			
			else if(element=="E07" && type=="due")
			{
				E07_due[i]=value;
			}
			else if(element=="E07" && type=="drawn")
			{
				E07_drawn[i]=value;
			}
			else if(element=="E09" && type=="due")
			{
				E09_due[i]=value;
			}
			else if(element=="E09" && type=="drawn")
			{
				E09_drawn[i]=value;
			}
			
			else if(element=="E14" && type=="due")
			{
				E14_due[i]=value;
			}
			else if(element=="E14" && type=="drawn")
			{
				E14_drawn[i]=value;
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		}

		if( E01_due[i] !=""  && E05_due[i] !="" &&  E01_drawn[i] !="" && E05_drawn[i] !="" && emptype!="N")
	
			
//			alert(E01_due[i] + " " + E05_due[i] + " "+ E01_drawn[i] +" "+ E05_drawn[i]  )
			{ 
		//	alert("cpas------------------------->")
			var cps= parseInt(E01_due[i]) + parseInt(E05_due[i]);
			cps=parseInt(cps)-parseInt(E01_drawn[i]) - parseInt(E05_drawn[i]);
			
	//	alert("cps---amount---"+cps);
			ded_totals[i]=Math.round(parseInt(cps)*0.1);
			
			
			
		}
		else
			ded_totals[i]=0;
		
		
	}
	}
	else
	{
	//	alert("Hello");
		//alert(monthly_pay_value[incval]);
		//alert(parseInt(monthly_pay_value[incval])/2);
		var a= Math.round(parseInt(monthly_pay_value[incval])/2);
		E01_due[incval]=a;
		document.getElementById("E01_due_"+ids).value=a;
		E01_due[incval]=document.getElementById("E01_due_"+ids).value;
		var cpay="",cyr="",cmth="",cprd="";
		cpay=parseInt(monthly_pay_value[incval]);
		//alert("cpay"+cpay);
		cyr=parseInt(sal_yr[incval]);
		cmth=parseInt(sal_mth[incval]);
		cprd=parseInt("1");
		var i=0;
		var flg=false;
		
	while(i<prd_slno.length && flg==false)
	{
	//	alert("while-----loop")
		var spay="",syr="",smth="",sprd="";
		spay=parseInt(monthly_pay_value[i]);
		syr=parseInt(sal_yr[i]);
		smth=parseInt(sal_mth[i]);
		sprd=parseInt(prd_slno[i]);
		
		
		if(spay==cpay && syr==cyr && smth==cmth && sprd==cprd)
		{
	//		alert("hai");
			E01_due[incval]=Math.round(parseInt(E01_due[i])/2);
			E01_drawn[incval]=Math.round(parseInt(E01_drawn[i])/2);
			
			
	//		alert(E01_drawn[i]);
			
			E02_due[incval]=Math.round(parseInt(E02_due[i])/2);
			E02_drawn[incval]=Math.round(parseInt(E02_drawn[i])/2);
			
			
			E05_due[incval]=Math.round(parseInt(E05_due[i])/2);
			E05_drawn[incval]=Math.round(parseInt(E05_drawn[i])/2);
//			E05_diff[k]="";
			
			E06_due[incval]=Math.round(parseInt(E06_due[i])/2);
			E06_drawn[incval]=Math.round(parseInt(E06_drawn[i])/2);
//			E06_diff[k]="";
			
			E07_due[incval]=Math.round(parseInt(E07_due[i])/2);
			E07_drawn[incval]=Math.round(parseInt(E07_drawn[i])/2);
			
			//E09_due[incval]=Math.round(parseInt(E09_due[i])/2);
			//E09_drawn[incval]=Math.round(parseInt(E09_drawn[i])/2);
			
			E09_due[incval]=Math.round(parseInt(0));
			E09_drawn[incval]=Math.round(parseInt(0)/2);
			
			E14_due[incval]=Math.round(parseInt(E14_due[i])/2);
			E14_drawn[incval]=Math.round(parseInt(E14_drawn[i])/2);
			
			
//			alert("hai");
			i=prd_slno.length;
			
			ded_totals[incval]=0;
			flg=true;
			
			
			if( E01_due[incval] !="" && E05_due[incval] !="" &&  E01_drawn[incval] !="" && E05_drawn[incval] !="" && emptype!="N")
			{
				

				alert(E01_due[incval] + " " + E05_due[incval] + " "+ E01_drawn[incval] +" "+ E05_drawn[incval]  );
				var cps= parseInt(E01_due[incval]) + parseInt(E05_due[incval]);
		//	alert(cps);
				cps=parseInt(cps)-parseInt(E01_drawn[incval]) - parseInt(E05_drawn[incval]);
			//	alert(cps);

				ded_totals[incval]=Math.round(parseInt(cps)*0.1);
				ded_totals[incval]=0;
				
			}
			else
				ded_totals[incval]=0;
			
			
		}
		else
			{
			flg=false;
		ded_totals[incval]=0;
	}
			
			
		i++;
	}
	
	if(flg==false)
	{
		
		var spay="",syr="",smth="",sprd="";
		i=0;
		spay=parseInt(monthly_pay_value[i]);
		syr=parseInt(sal_yr[i]);
		smth=parseInt(sal_mth[i]);
		sprd=parseInt(prd_slno[i]);
		if(spay==cpay && syr==cyr && smth==cmth && sprd==cprd)
		{
		//	alert("hai");
			E01_due[incval]=Math.round(parseInt(E01_due[i])/2);
			E01_drawn[incval]=Math.round(parseInt(E01_drawn[i])/2);
			
			E02_due[incval]=Math.round(parseInt(E02_due[i])/2);
			E02_drawn[incval]=Math.round(parseInt(E02_drawn[i])/2);
			
			
//			alert(E01_drawn[k]);
			
			E05_due[incval]=Math.round(parseInt(E05_due[i])/2);
			E05_drawn[incval]=Math.round(parseInt(E05_drawn[i])/2);
//			E05_diff[k]="";
			
			E06_due[incval]=Math.round(parseInt(E06_due[i])/2);
			E06_drawn[incval]=Math.round(parseInt(E06_drawn[i])/2);
//			E06_diff[k]="";
			
			E07_due[incval]=Math.round(parseInt(E07_due[i])/2);
			E07_drawn[incval]=Math.round(parseInt(E07_drawn[i])/2);
			
			E09_due[incval]=Math.round(parseInt(E09_due[i])/2);
			E09_drawn[incval]=Math.round(parseInt(E09_drawn[i])/2);
			
			E14_due[incval]=Math.round(parseInt(E14_due[i])/2);
			E14_drawn[incval]=Math.round(parseInt(E14_drawn[i])/2);
			
			ded_totals[incval]=0;
		}
		
	}
		
	}
//	rowtype[k]="SLS";
	
	
	
	total_values();
}
//*********************************************** Save data ********************************
function data_update(cmd)
{
	
	
	
	var emp_id=document.getElementById("emp_id").value;
	var san_id=document.getElementById("sanc_id").value;
	var url="../../../../hrm_pay_arrear_emp_earn_upd_7th?command="+cmd+"&emp_id="+emp_id+"&san_id="+san_id;
	//alert(url)
	var surl="";
	
	for(var i=0;i<prd_slno.length;i++)
	{
	//	alert("inside for loop-----");
		
		for(var j=0 ; j<=7;j++)
		{
		
		if(j==0)
		{
			element_id="E01";
			pay_due=E01_due[i];
			pay_drawn=E01_drawn[i];
			monthly_pay=monthly_pay_value[i];
			pay_diff=0;
		}
		
		if(j==1)
		{
			element_id="E05";
			pay_due=E05_due[i];
			pay_drawn=E05_drawn[i];
			monthly_pay=0;
			pay_diff=0;
			
		}
		if(j==2)
		{
			element_id="E06";
			pay_due=E06_due[i];
			pay_drawn=E06_drawn[i];
			monthly_pay=0;
			pay_diff=0;
			
		}
		if(j==3)
		{
			element_id="E07";
			pay_due=E07_due[i];
			pay_drawn=E07_drawn[i];
			monthly_pay=0;
			pay_diff=0;
			
		}
		if(j==4)
		{
			element_id="D06";
			pay_due=ded_totals[i];
			pay_drawn=0;
			monthly_pay=0;
			pay_diff=0;
			
		}
		if(j==5)
		{
			element_id="E02";
			pay_due=E02_due[i];
			pay_drawn=E02_drawn[i];
			monthly_pay=0;
			pay_diff=0;
			
		}
		if(j==6)
		{
			element_id="E14";
			pay_due=E14_due[i];
			pay_drawn=E14_drawn[i];
			monthly_pay=0;
			pay_diff=0;
			
		}
		if(j==7)
		{
			element_id="E09";
			pay_due=E09_due[i];
			pay_drawn=E09_drawn[i];
			monthly_pay=0;
			pay_diff=0;
			
		}
		surl=surl+"&syear="+sal_yr[i]+"&smonth="+sal_mth[i]+"&rep_perd="+prd_slno[i]+"&type="+rowtype[i];
		
		surl=surl+"&pay_element_id="+element_id+"&pay_due="+pay_due+"&pay_drawn="+pay_drawn+"&pay_diff="+pay_diff+"&monthly_pay="+monthly_pay;
		
		//alert(surl);
		
		}
		
	}
	
	
		url=url+surl;
	
	//alert(url);
	var req=getTransport();
	    req.open("POST",url,true);
	    req.onreadystatechange=function()
	    {
	        processResponse(req);
	    };
	    req.send(null)
}


function getrows()
{
	if (winemp && winemp.open && !winemp.closed) 
    {
       winemp.resizeTo(500,600);
       winemp.moveTo(200,200); 
       winemp.focus();
       return ;
    }
winemp= window.open("hrm_pay_arrear_more_period_popup.jsp","mywindow1","status=1,height=500,width=500,resizable=YES, scrollbars=yes"); 
    
    
    winemp.moveTo(500,500);  
    winemp.focus();
}


function putValue(year,month){

	var montharray=new Array("JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC");
//	 var monthNames = new Array("January","February","March","April","May","June","July","August","September","October","November","December");
	
	var k=knt_count.length;
	k=parseInt(k);
	knt=parseInt(k)+1;

	

	
	knt_count[k]=knt;


	sal_year_month[k]=montharray[month-1] + " - "+ year;
	
	no_days[k]="15";
	
	rep_perd[k]="SLS Period";

	sal_yr[k]=year;
	sal_mth[k]=month;
	prd_slno[k]='0';
	
	E01_due[k]="";
	E01_drawn[k]="";
	
	E02_due[k]="";
	E02_drawn[k]="";
//	alert(E01_drawn[k]);
	
	E05_due[k]="";
	E05_drawn[k]="";
//	E05_diff[k]="";
	
	E06_due[k]="";
	E06_drawn[k]="";
//	E06_diff[k]="";
	
	E07_due[k]="";
	E07_drawn[k]="";
	
	E09_due[k]="";
	E09_drawn[k]="";
//	E07_diff[k]="";
	E14_due[k]="";
	E14_drawn[k]="";
//	E14_diff[k]="";
	
	due_diff[k]="";
	drawn_diff[k]="";
	
	
	diff_total[k]="";
	
	
	monthly_pay_value[k]="";
	rowtype[k]="SLS";
	ADDSLSROW(k);
	 closeWin();
}


function closeWin()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
}
window.onunload=function()
{
if (winemp && winemp.open && !winemp.closed) winemp.close();
};



function ADDSLSROW(i){
	var tbody=document.getElementById("SLS");

	var id=sal_yr[i]+"_"+sal_mth[i]+"_"+prd_slno[i];

	var row=document.createElement("tr");
	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	td.innerHTML=sal_year_month[i];
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	td.innerHTML=rep_perd[i];
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	td.innerHTML=rep_perd[i];
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	td.innerHTML=no_days[i];
	row.appendChild(td);
	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "month_pay_"+id);
	input.setAttribute("id", "month_pay_"+id);
	input.setAttribute("onchange", "fill_value('"+i+"','pay','due')");
//	input.setAttribute("onblur", "get_da('"+i+"')");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E01 ****************************************************					
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E01_due_"+id);
	input.setAttribute("id", "E01_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E01','due')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E01_drwan_"+id);
	input.setAttribute("id", "E01_drawn_"+id);	
//	input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E01','drawn')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E02 ****************************************************	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E02_due_"+id);
	input.setAttribute("id", "E02_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E02','due')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E02_drwan_"+id);
	input.setAttribute("id", "E02_drawn_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E02','drawn')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E05 ****************************************************		
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E05_due_"+id);
	input.setAttribute("id", "E05_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E05','due')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E05_drwan_"+id);
	input.setAttribute("id", "E05_drawn_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E05','drawn')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E06 ****************************************************	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E06_due_"+id);
	input.setAttribute("id", "E06_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E06','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E06','due')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E06_drwan_"+id);
	input.setAttribute("id", "E06_drawn_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E06','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E06','drawn')");
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E07 ****************************************************	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E07_due_"+id);
//	input.setAttribute("style", "background:#E0EAF1;color:#ff3333;");
	input.setAttribute("id", "E07_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E07','due')");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);	
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E07_drwan_"+id);
	input.setAttribute("id", "E07_drawn_"+id);
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("onchange", "fill_value('"+i+"','E07','drawn')");	
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E09 ****************************************************	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E09_due_"+id);
//	input.setAttribute("style", "background:#E0EAF1;color:#ff3333;");
	input.setAttribute("id", "E09_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E07','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E09','due')");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);	
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E09_drwan_"+id);
	input.setAttribute("id", "E09_drawn_"+id);
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("onchange", "fill_value('"+i+"','E09','drawn')");	
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** E14 ****************************************************	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E14_due_"+id);
//	input.setAttribute("style", "background:#E0EAF1;color:#ff3333;");
	input.setAttribute("id", "E14_due_"+id);
//	input.setAttribute("onblur", "get_diff_amt('E14','"+id+"','"+i+"')");
	input.setAttribute("onchange", "fill_value('"+i+"','E14','due')");
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "E14_drwan_"+id);
	input.setAttribute("id", "E14_drawn_"+id);
//	input.setAttribute("onblur", "total_values()");
	input.setAttribute("onchange", "fill_value('"+i+"','E14','drawn')");	
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	td.appendChild(input);
	row.appendChild(td);
//****************************** diff ****************************************************		
	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "due_diff_"+id);
	input.setAttribute("id", "due_diff_"+id);
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	input.setAttribute("readonly", "readonly");
	td.appendChild(input);
	var br=document.createElement("br");
	td.appendChild(br);	
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "drawn_diff_"+id);
	input.setAttribute("id", "drawn_diff_"+id);
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	input.setAttribute("readonly", "readonly");
	td.appendChild(input);
	row.appendChild(td);
	
//**********************************DUE END and DRAWN START*************************************************************					
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "E01_drwan_"+id);
//	input.setAttribute("id", "E01_drawn_"+id);	
////	input.setAttribute("onblur", "get_diff_amt('E01','"+id+"','"+i+"')");
//	input.setAttribute("onchange", "fill_value('"+i+"','E01','drawn')");
////	input.setAttribute("onblur", "total_values()");
//	input.setAttribute("size", "3");
//	td.appendChild(input);
//	row.appendChild(td);
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "E02_drwan_"+id);
//	input.setAttribute("id", "E02_drawn_"+id);
////	input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
//	input.setAttribute("onchange", "fill_value('"+i+"','E02','drawn')");
////	input.setAttribute("onblur", "total_values()");
//	input.setAttribute("size", "3");
//	td.appendChild(input);
//	row.appendChild(td);
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "E05_drwan_"+id);
//	input.setAttribute("id", "E05_drawn_"+id);
////	input.setAttribute("onblur", "get_diff_amt('E05','"+id+"','"+i+"')");
//	input.setAttribute("onchange", "fill_value('"+i+"','E05','drawn')");
////	input.setAttribute("onblur", "total_values()");
//	input.setAttribute("size", "3");
//	td.appendChild(input);
//	row.appendChild(td);
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "E06_drwan_"+id);
//	input.setAttribute("id", "E06_drawn_"+id);
////	input.setAttribute("onblur", "get_diff_amt('E06','"+id+"','"+i+"')");
//	input.setAttribute("onchange", "fill_value('"+i+"','E06','drawn')");
////	input.setAttribute("onblur", "total_values()");
//	input.setAttribute("size", "3");
//	td.appendChild(input);
//	row.appendChild(td);
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "E07_drwan_"+id);
//	input.setAttribute("id", "E07_drawn_"+id);
////	input.setAttribute("onblur", "total_values()");
//	input.setAttribute("onchange", "fill_value('"+i+"','E07','drawn')");	
//	input.setAttribute("size", "3");
//	td.appendChild(input);
//	row.appendChild(td);
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "E14_drwan_"+id);
//	input.setAttribute("id", "E14_drawn_"+id);
////	input.setAttribute("onblur", "total_values()");
//	input.setAttribute("onchange", "fill_value('"+i+"','E14','drawn')");	
//	input.setAttribute("size", "3");
//	td.appendChild(input);
//	row.appendChild(td);
	
	
//	var td=document.createElement("td");
//	td.setAttribute("align", "center");
//	var input=document.createElement("input");
//	input.setAttribute("type", "text");
//	input.setAttribute("name", "drawn_diff_"+id);
//	input.setAttribute("id", "drawn_diff_"+id);
//	input.setAttribute("size", "3");
//	input.setAttribute("readonly", "readonly");
//	td.appendChild(input);
//	row.appendChild(td);
	
//**********************************DRAWN END*************************************************************					
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "diff_tot_"+id);
	input.setAttribute("id", "diff_tot_"+id);
	input.setAttribute("size", "3");
	input.setAttribute("readonly", "readonly");
	input.setAttribute("style", "text-align: right");					
	td.appendChild(input);
	row.appendChild(td);
	
	
	//********************************* CPS START ***********************************************************
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "ded_total_"+id);
	input.setAttribute("id", "ded_total_"+id);
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
	if(emptype=="N"){
	input.setAttribute("readonly", "readonly");
	}

	td.appendChild(input);
	row.appendChild(td);

	
	var td=document.createElement("td");
	td.setAttribute("align", "center");
	var input=document.createElement("input");
	input.setAttribute("type", "text");
	input.setAttribute("name", "nettotal_"+id);
	input.setAttribute("id", "nettotal_"+id);
	input.setAttribute("size", "3");
	input.setAttribute("style", "text-align: right");
//	if(emptype=="N")
//	input.setAttribute("readonly", "readonly");
	td.appendChild(input);
	row.appendChild(td);
	
	tbody.appendChild(row);

//	total_values();
//	document.getElementById("diff_tot"+i).style.color="#ff3333";

	
}
