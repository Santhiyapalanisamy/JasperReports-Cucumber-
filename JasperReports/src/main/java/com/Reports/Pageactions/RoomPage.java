package com.Reports.Pageactions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RoomPage {
public static WebDriver driver;

public RoomPage(WebDriver driver) {
	try {
    RoomPage.driver = driver;
    PageFactory.initElements(driver, this);
	}
	catch(Exception e) {
		e.printStackTrace();
    }
}

@FindBy(xpath="//*[@id='mainMenuContextsButton']")
private WebElement WaffleMenu;

@FindBy(xpath="//*[text() ='Reports']")
private WebElement Reports;

@FindBy(xpath="//a[@id='nav-Main_Reports-tab']")
private WebElement MainReports;

@FindBy(xpath="//a[@class='user-guide-button']")
private WebElement UserGuide;

@FindBy(xpath="(//*[text()=' Create'])[1]")
private WebElement CreateBtn;

@FindBy(xpath="(//*[text()='AuditDomain'])[1]")
private WebElement AuditDomain;

@FindBy(xpath="(//*[text()='AuditDomain'])[2]")
private WebElement AuditDomain2;

@FindBy(xpath="(//*[text()='Auditor'])[2]")
private WebElement column1;

@FindBy(xpath="//*[text()=' Response User Name']")
private WebElement column2;		

@FindBy(xpath="//*[text()='Audit Date']")
private WebElement column3;		

@FindBy(xpath="(//*[text()='Audit Profile'])[2]")
private WebElement column4;		

@FindBy(xpath="//*[@class='icon remove']/parent::li[@data-name='AuditDomain.Auditor']")
private WebElement removeField1;		

@FindBy(xpath="//*[text()='Remove from Table ']")
private WebElement removeField2;		

@FindBy(xpath="(//*[@class='icon remove'])[7]")
private WebElement removeField3;		

@FindBy(xpath="(//*[text()='Cancel'])[12]")
private WebElement Cancel;		

@FindBy(xpath="(//*[@class='icon remove'])[6]")
private WebElement removeField4;		

@FindBy(xpath="(//*[text()=' Response User Name'])[2]")
private WebElement c2;		

@FindBy(xpath="//*[text()='Document Date']")
private WebElement c3;		

@FindBy(xpath="//*[text()='Auditor Comments']")
private WebElement c4;		

@FindBy(xpath="//*[text()='Claimed In Audit']")
private WebElement calculation1;	

@FindBy(xpath="(//*[text()='Claimed In Audit'])[2]")
private WebElement cal1;		

@FindBy(xpath="//*[text()='Document Audit Number']")
private WebElement calculation2;		

@FindBy(xpath="//*[text()='Document Id']")
private WebElement calculation3;		

@FindBy(xpath="(//*[text()='Room Number'])[2]")
private WebElement calculation4;		

@FindBy(xpath="(//*[text()=' Create'])[2]")
private WebElement CreateBtn2;

@FindBy(xpath="(//*[text()='DocumentDomain'])[1]")
private WebElement DocumentDomain;

@FindBy(xpath="(//*[text()=' Current Workflow'])[1]")
private WebElement Dcolumn1;

@FindBy(xpath="//*[@id='olap_columns']")
private WebElement TargetColumns;

@FindBy(xpath="//*[@id='olap_rows']")
private WebElement TargetRows;

@FindBy(xpath="//div[text()='Click to add a title']")
private WebElement title1;

@FindBy(xpath="//*[@value='Click to add a title']")
private WebElement title2;

@FindBy(xpath="//*[@id='save']")
private WebElement save;

@FindBy(xpath="//div[@id='menu']")
private WebElement SaveReport;

@FindBy(xpath="(//input[@type='text'])[10]")
private WebElement ReportName;

@FindBy(xpath="//*[@class='forSimpleUserDescription resourceDescriptionInput']")
private WebElement Description;

@FindBy(xpath="//*[@class='forSimpleUserDescription resourceDescriptionInput superfocus subfocus']")
private WebElement Description1;

@FindBy(xpath="(//*[text()='Save'])[3]")
private WebElement savebtn;

@FindBy(xpath="//*[@class='refreshWidget']")
private WebElement refresh;

@FindBy(xpath="//*[@id='nav-MyReports-tab']")
private WebElement MyReports;

@FindBy(xpath="(//a[@href='flow.html?_flowId=viewReportFlow&_report=/_protected_reports__1/ZTable_style_Report_qa_azoya_ecisys.com&reportUnit=/_protected_reports__1/ZTable_style_Report_qa_azoya_ecisys.com'])[2]")
private WebElement RunAdhoc;

@FindBy(xpath="(//*[@data-icon='circle-play'])[60]/parent::a[@class='link-to-open-card']")
private WebElement RunAdhoc2;

@FindBy(xpath="(//*[@data-icon='pencil'])[38]")	
private WebElement EditAdhoc;

@FindBy(xpath="(//*[@data-icon='pencil'])[11]")	
private WebElement EditAdhoc2;

@FindBy(xpath="(//*[@data-icon='share'])[36]")
private WebElement ShareAdhoc;

@FindBy(xpath="(//*[@data-icon='trash-can'])[36]")
private WebElement DeleteAdhoc;

@FindBy(xpath="//*[text()='Templates']")
private WebElement templates;

@FindBy(xpath="//*[@class='fieldsFilter']")
private WebElement SearchFields;

@FindBy(xpath="//*[@class='fieldsFilter superfocus subfocus']")
private WebElement SearchFields1;

@FindBy(xpath="//*[@class='measuresFilter']")
private WebElement CalculationsFields;
	
@FindBy(xpath="//*[@class='measuresFilter superfocus subfocus']")
private WebElement CalculationsFields1;

@FindBy(xpath="(//*[text()='Document Id'])[2]")
private WebElement DocumentId;

@FindBy(xpath="//*[@id='availableFieldsMutton']")
private WebElement createField;

@FindBy(xpath="//*[@id='availableMeasuresMutton']")
private WebElement createMeasure;

@FindBy(xpath="//button[@id='presentation']")
private WebElement previewReport;

@FindBy(xpath="//button[@id='export']")
private WebElement export;

@FindBy(xpath="//button[@id='undo']")
private WebElement undo;

@FindBy(xpath="//button[@id='redo']")
private WebElement Redo;

@FindBy(xpath="//button[@id='undoAll']")
private WebElement undoAll;

@FindBy(xpath="//button[@id='pivot']")
private WebElement pivot;

@FindBy(xpath="//button[@id='sort']")
private WebElement sort;

@FindBy(xpath="//button[@id='controls']")
private WebElement controls;

@FindBy(xpath="//button[@id='options']")
private WebElement options;

@FindBy(xpath="//button[@id='query']")
private WebElement query;

@FindBy(xpath="//*[@id='dataModeSelector']")
private WebElement dataModeSelector;

@FindBy(xpath="//*[@id='dataSizeSelector']")
private WebElement dataSizeSelector;

@FindBy(xpath="//*[text()='Filters']")
private WebElement Filters;

@FindBy(xpath="(//*[@class='button minimize'])[2]")
private WebElement Filtersbtn;

@FindBy(xpath="//*[@id='filterPanelMutton']")
private WebElement filterPanel;

@FindBy(xpath="//*[@class='button disclosure noBubble']")
private WebElement customFilter;

@FindBy(xpath="//*[@id='tableOptions']")
private WebElement tableOptions;

@FindBy(xpath="//*[text()='Add as Column']")
private WebElement contextmenu1;

@FindBy(xpath="//*[text()='Add as Group']")
private WebElement contextmenu2;

@FindBy(xpath="//*[text()='Create Filter']")
private WebElement contextmenu3;

@FindBy(xpath="//p[text()='Use for Sorting...']")
private WebElement contextmenu4;

@FindBy(xpath="//*[text()='Use as Measure']")
private WebElement contextmenu5;

@FindBy(xpath="//*[text()='Use as Field']")
private WebElement contextmenu6;

@FindBy(xpath="//*[@id='columnOverlay_3']")
private WebElement Column1Contextmenu;

@FindBy(xpath="//*[text()='Add Summary']")
private WebElement AddSummary;

@FindBy(xpath="//*[text()='Change Summary Calculation']")
private WebElement ChangeSummaryCalculation;

@FindBy(xpath="//*[text()='Mode']")
private WebElement Mode;

@FindBy(xpath="//*[text()='Remove Summary']")
private WebElement RemoveSummary;

@FindBy(xpath="//*[text()='Change Data Format']")
private WebElement ChangeDataFormat;

@FindBy(xpath="(//*[@class='wrap toggle button'])[1]")
private WebElement DataFormat1;

@FindBy(xpath="(//*[text()='Edit Label'])[2]")
private WebElement EditLabel;

@FindBy(xpath="//*[@id='editLabelInput']")
private WebElement LabelName;

@FindBy(xpath="//*[@id='editLabelBtn']")
private WebElement Submit;

@FindBy(xpath="//*[text()='Delete Label']")
private WebElement DeleteLabel;

@FindBy(xpath="(//*[text()='Add Label'])[1]")
private WebElement AddLabel;

@FindBy(xpath="//*[text()='Remove from Table ']")
private WebElement RemovefromTable ;

@FindBy(xpath="(//*[text()='Move Left'])[2]")
private WebElement MoveLeft;

@FindBy(xpath="(//*[text()='Move Right'])[2]")
private WebElement MoveRight;








public WebElement getWaffleMenu() {
	return WaffleMenu;
}

public WebElement getReports() {
	return Reports;
}

public WebElement getUserGuide() {
	return UserGuide;
}

public WebElement getCreateBtn() {
	return CreateBtn;
}

public WebElement getMainReports() {
	return MainReports;
}

public WebElement getAuditDomain() {
	return AuditDomain;
}

public WebElement getAuditDomain2() {
	return AuditDomain2;
}

public WebElement getColumn1() {
	return column1;
}

public WebElement getColumn2() {
	return column2;
}


public WebElement getColumn3() {
	return column3;
}

public WebElement getColumn4() {
	return column4;
}

public WebElement getRemoveField1() {
	return removeField1;
}

public WebElement getRemoveField2() {
	return removeField2;
}

public WebElement getRemoveField3() {
	return removeField3;
}

public WebElement getCancel() {
	return Cancel;
}

public WebElement getRemoveField4() {
	return removeField4;
}

public WebElement getC2() {
	return c2;
}

public WebElement getC3() {
	return c3;
}

public WebElement getC4() {
	return c4;
}

public WebElement getCalculation1() {
	return calculation1;
}

public WebElement getCal1() {
	return cal1;
}

public WebElement getCalculation2() {
	return calculation2;
}

public WebElement getCalculation3() {
	return calculation3;
}

public WebElement getCalculation4() {
	return calculation4;
}

public WebElement getTargetColumns() {
	return TargetColumns;
}

public WebElement getCreateBtn2() {
	return CreateBtn2;
}

public WebElement getDocumentDomain() {
	return DocumentDomain;
}

public WebElement getDcolumn1() {
	return Dcolumn1;
}

public WebElement getTargetRows() {
	return TargetRows;
}

public WebElement getTitle1() {
	return title1;
}

public WebElement getTitle2() {
	return title2;
}

public WebElement getSave() {
	return save;
}

public WebElement getSaveReport() {
	return SaveReport;
}

public WebElement getReportName() {
	return ReportName;
}


public WebElement getDescription() {
	return Description;
}

public WebElement getDescription1() {
	return Description1;
}

public WebElement getSavebtn() {
	return savebtn;
}

public WebElement getRefresh() {
	return refresh;
}

public WebElement getMyReports() {
	return MyReports;
}

public WebElement getRunAdhoc() {
	return RunAdhoc;
}

public WebElement getSearchFields() {
	return SearchFields;
}

public WebElement getSearchFields1() {
	return SearchFields1;
}

public WebElement getCalculationsFields() {
	return CalculationsFields;
}

public WebElement getCalculationsFields1() {
	return CalculationsFields1;
}

public WebElement getTemplates() {
	return templates;
}

public WebElement getEditAdhoc() {
	return EditAdhoc;
	
}
public WebElement getEditAdhoc2() {
	return EditAdhoc2;
}

public WebElement getShareAdhoc() {
	return ShareAdhoc;
}

public WebElement getDeleteAdhoc() {
	return DeleteAdhoc;
}

public WebElement getDocumentId() {
	return DocumentId;
}

public WebElement getRunAdhoc2() {
	return RunAdhoc2;
}

public WebElement getCreateField() {
	return createField;
}

public WebElement getCreateMeasure() {
	return createMeasure;
}

public WebElement getPreviewReport() {
	return previewReport;
}

public WebElement getExport() {
	return export;
}

public WebElement getUndo() {
	return undo;
}

public WebElement getRedo() {
	return Redo;
}

public WebElement getUndoAll() {
	return undoAll;
}

public WebElement getPivot() {
	return pivot;
}

public WebElement getSort() {
	return sort;
}

public WebElement getControls() {
	return controls;
}

public WebElement getOptions() {
	return options;
}

public WebElement getQuery() {
	return query;
}

public WebElement getDataModeSelector() {
	return dataModeSelector;
}

public WebElement getDataSizeSelector() {
	return dataSizeSelector;
}

public WebElement getFilters() {
	return Filters;
}

public WebElement getFiltersbtn() {
	return Filtersbtn;
}

public WebElement getFilterPanel() {
	return filterPanel;
}

public WebElement getCustomFilter() {
	return customFilter;
}

public WebElement getTableOptions() {
	return tableOptions;
}

public WebElement getContextmenu1() {
	return contextmenu1;
}

public WebElement getContextmenu2() {
	return contextmenu2;
}

public WebElement getContextmenu3() {
	return contextmenu3;
}

public WebElement getContextmenu4() {
	return contextmenu4;
}
public WebElement getContextmenu5() {
	return contextmenu5;
}
public WebElement getContextmenu6() {
	return contextmenu6;
}

public WebElement getColumn1Contextmenu() {
	return Column1Contextmenu;
}

public WebElement getAddSummary() {
	return AddSummary;
}

public WebElement getChangeSummaryCalculation() {
	return ChangeSummaryCalculation;
}

public WebElement getMode() {
	return Mode;
}

public WebElement getRemoveSummary() {
	return RemoveSummary;
}

public WebElement getChangeDataFormat() {
	return ChangeDataFormat;
}

public WebElement getDataFormat1() {
	return DataFormat1;
}

public WebElement getEditLabel() {
	return EditLabel;
}

public WebElement getLabelName() {
	return LabelName;
}

public WebElement getSubmit() {
	return Submit;
}

public WebElement getDeleteLabel() {
	return DeleteLabel;
}

public WebElement getAddLabel() {
	return AddLabel;
}

public WebElement getRemovefromTable() {
	return RemovefromTable;
}

public WebElement getMoveLeft() {
	return MoveLeft;
}

public WebElement getMoveRight() {
	return MoveRight;
}



}
