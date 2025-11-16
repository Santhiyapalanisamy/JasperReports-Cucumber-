package com.Reports.Steps;

import java.io.IOException;
import java.util.Set;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import com.Reports.Baseclass.UtilityClass;
import com.Reports.Pageactions.HomePage;
import com.Reports.Pageactions.LoginPage;
import com.Reports.Pageactions.RoomPage;
import com.screenRecorder.BaseClassRec;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AdhocDesignerClass extends UtilityClass {
	public LoginPage lp;
	public HomePage hp;
	public static RoomPage rp;
//	public static final ExtentReports extent = new ExtentReports();;
//	public static ExtentTest test;

	@Before
	public void browserlaunch() throws Exception {
//		BaseClassRec.startRecord("Test1");
//		ReportClass.startReport();

		WebDriverManager.chromedriver().clearDriverCache().setup();
		driver = new ChromeDriver();
		lp = new LoginPage(driver);
		driver.get("https://sqa-stage.trialinteractive.com/Origami/tix/");
		maximize();
		time();
		lp = new LoginPage(driver);
		inputText(lp.getUser(), "qa+azoya@ecisys.com");
		buttonClick(lp.getLoginUser());
		inputText(lp.getPass(), "Spring@27");
		buttonClick(lp.getLogin());
		insleep();
		title();
		hp = new HomePage(driver);
		buttonClick(hp.getRoomName());
		insleep();
		time();
		title();
		rp = new RoomPage(driver);
		buttonClick(rp.getWaffleMenu());
		buttonClick(rp.getReports());
		lowsleep();
		title();
		driver.navigate().to("https://sqa-stage-jr.trialinteractive.com/Origami/2041/-/ti10home.html");
		minisleep();
		title();

		System.out.println("Successfully Launched Trial Interactive application in the Chrome brower");
//		BaseClassRec.stopRecord();
	}

	@After
	public void tearDown() {
//		closeBrowser();
		System.out.println("Close the brower");
	}
	/*
	 * //Scenario: 1 //[AER] Default view of Ad Hoc Designer
	 * 
	 * @Given("Go to Ad Hoc Designer page") public void go_to_ad_hoc_designer_page()
	 * { // ExtentTest test = extent.createTest("Testcase Steps"); //
	 * test.info("Starting test case_ID_C1494646"); //
	 * test.pass("Ad Hoc Designer page is displayed in new tab."); }
	 * 
	 * @When("Check blocks are displayed on the left side") public void
	 * check_blocks_are_displayed_on_the_left_side() throws Exception { //
	 * ReportClass.startReport();
	 * 
	 * buttonClick(rp.getCreateBtn()); String parentWindowId1 =
	 * driver.getWindowHandle(); System.out.println(parentWindowId1); Set<String>
	 * allWindowsId1 = driver.getWindowHandles(); System.out.println(allWindowsId1);
	 * 
	 * for (String allWindows1 : allWindowsId1) { if
	 * (!allWindows1.equals(parentWindowId1)) {
	 * driver.switchTo().window(allWindows1);
	 * 
	 * // BaseClassRec.startRecord("Test2"); // extent.setSystemInfo("Test case ID",
	 * "C1494646"); // extent.setSystemInfo("Test case Title",
	 * "[AER] Default view of Ad Hoc Designer"); // ExtentTest test =
	 * extent.createTest("Testcase Details"); // test.createNode("C1494646",
	 * "[AER] Default view of Ad Hoc Designer"); //
	 * test.createNode("[AER] Default view of Ad Hoc Designer"); // // test =
	 * extent.createTest("[AER] Default view of Ad Hoc Designer",
	 * "JR 1.3_Full Regression Testing for_10.6 testcase validation"); //
	 * test.assignCategory("Regression Testing"); // test.assignDevice("Chrome"); //
	 * test.assignAuthor("AssignedBY:  Karthikeyan"); insleep(); title(); Actions
	 * act1 = new Actions(driver); act1.doubleClick(rp.getAuditDomain()).perform();
	 * minisleep(); act1.doubleClick(rp.getAuditDomain2()).perform(); minisleep();
	 * act1.moveToElement(rp.getCreateField()).perform();
	 * act1.click(rp.getCreateField()).perform();
	 * act1.moveToElement(rp.getCreateMeasure()).perform();
	 * act1.click(rp.getCreateMeasure()).perform();
	 * act1.moveToElement(rp.getPreviewReport()).perform();
	 * act1.click(rp.getPreviewReport()).perform(); lowsleep();
	 * driver.navigate().back(); minisleep();
	 * act1.moveToElement(rp.getSave()).perform();
	 * act1.click(rp.getSave()).perform(); minisleep();
	 * act1.moveToElement(rp.getExport()).perform();
	 * act1.click(rp.getExport()).perform(); minisleep();
	 * takeScreenShot("Export.png"); act1.moveToElement(rp.getUndo()).perform();
	 * act1.click(rp.getUndo()).perform();
	 * act1.moveToElement(rp.getRedo()).perform();
	 * act1.click(rp.getRedo()).perform();
	 * act1.moveToElement(rp.getUndoAll()).perform();
	 * act1.click(rp.getUndoAll()).perform();
	 * act1.moveToElement(rp.getPivot()).perform();
	 * act1.click(rp.getPivot()).perform();
	 * act1.moveToElement(rp.getSort()).perform();
	 * act1.moveToElement(rp.getControls()).perform();
	 * act1.click(rp.getControls()).perform();
	 * act1.moveToElement(rp.getOptions()).perform();
	 * act1.click(rp.getOptions()).perform();
	 * act1.moveToElement(rp.getQuery()).perform();
	 * act1.click(rp.getQuery()).perform();
	 * act1.click(rp.getDataModeSelector()).perform();
	 * act1.click(rp.getDataSizeSelector()).perform();
	 * act1.click(rp.getFiltersbtn()).perform(); minisleep();
	 * act1.moveToElement(rp.getFilterPanel()).perform();
	 * act1.click(rp.getFilterPanel()).perform(); minisleep();
	 * act1.click(rp.getCustomFilter()).perform(); minisleep();
	 * act1.moveToElement(rp.getTableOptions()).perform();
	 * act1.click(rp.getTableOptions()).perform(); minisleep();
	 * act1.doubleClick(rp.getTitle1()).perform(); minisleep();
	 * rp.getTitle2().clear(); inputText(rp.getTitle2(), "Table style");
	 * minisleep(); takeScreenShot("Adhoc Designer.png"); closeBrowser(); } }
	 * driver.switchTo().window(parentWindowId1); // BaseClassRec.stopRecord(); //
	 * test.info("test completed"); // extent.flush(); // driver.quit(); //
	 * Desktop.getDesktop().browse(new File("TestCaseReport.html").toURI()); }
	 * 
	 * @When("Check block with button set at the top of the page") public void
	 * check_block_with_button_set_at_the_top_of_the_page() {
	 * 
	 * }
	 * 
	 * @When("Check block of managing Columns and Groups") public void
	 * check_block_of_managing_columns_and_groups() {
	 * System.out.println("User sees 2 strings: ‘Columns’ and ‘Groups’ (by default)"
	 * ); }
	 * 
	 * @When("Click to the button above Filters on the right side") public void
	 * click_to_the_button_above_filters_on_the_right_side() {
	 * 
	 * }
	 * 
	 * @Then("Click to Custom Filter Expression") public void
	 * click_to_custom_filter_expression() {
	 * 
	 * }
	 * 
	 * @Then("Check block of Ad Hoc is preview when view is Table") public void
	 * check_block_of_ad_hoc_is_preview_when_view_is_table() {
	 * 
	 * }
	 */

//Scenario:2
//[AER] Manage Ad Hoc Designer

	/*
	 * @Given("Open Ad Hoc Designer page") public void open_ad_hoc_designer_page() {
	 * buttonClick(rp.getCreateBtn()); }
	 * 
	 * @When("Add data from Fields to Column header\\(context menu)") public void
	 * add_data_from_fields_to_column_header_context_menu() throws
	 * InterruptedException { String parentWindowId2 = driver.getWindowHandle();
	 * System.out.println(parentWindowId2); Set<String> allWindowsId2 =
	 * driver.getWindowHandles(); System.out.println(allWindowsId2);
	 * 
	 * for (String allWindows2 : allWindowsId2) { if
	 * (!allWindows2.equals(parentWindowId2)) {
	 * driver.switchTo().window(allWindows2); insleep(); title(); Actions act2 = new
	 * Actions(driver); act2.doubleClick(rp.getAuditDomain()).perform();
	 * minisleep(); act2.contextClick(rp.getColumn1()).perform();
	 * act2.click(rp.getContextmenu1()).perform(); minisleep();
	 * act2.doubleClick(rp.getColumn2()).perform(); minisleep();
	 * act2.dragAndDrop(rp.getColumn3(), rp.getTargetRows()).perform(); minisleep();
	 * act2.contextClick(rp.getColumn4()).perform();
	 * act2.click(rp.getContextmenu2()).perform(); minisleep();
	 * act2.dragAndDrop(rp.getColumn1(), rp.getTargetRows()).perform();
	 * 
	 * //swap fields in columns act2.click(rp.getDataModeSelector()).perform(); //
	 * Select s=new Select();
	 * 
	 * 
	 * 
	 * 
	 * // minisleep(); // act2.moveToElement(rp.getCreateField()).perform(); //
	 * act2.click(rp.getCreateField()).perform(); //
	 * act2.moveToElement(rp.getCreateMeasure()).perform(); //
	 * act2.click(rp.getCreateMeasure()).perform();
	 * 
	 * } } driver.switchTo().window(parentWindowId2); }
	 * 
	 * @When("Add data from Fields to Column header\\(double tap)") public void
	 * add_data_from_fields_to_column_header_double_tap() {
	 * 
	 * }
	 * 
	 * @When("Add data from Fields to Column header\\(drag and drop)") public void
	 * add_data_from_fields_to_column_header_drag_and_drop() {
	 * 
	 * }
	 * 
	 * @When("Add data from Fields to Groups header\\(context menu)") public void
	 * add_data_from_fields_to_groups_header_context_menu() {
	 * 
	 * }
	 * 
	 * @When("Add data from Fields to Groups header\\(drag and drop)") public void
	 * add_data_from_fields_to_groups_header_drag_and_drop() {
	 * 
	 * }
	 * 
	 * @When("Swap Fields in Columns") public void swap_fields_in_columns() {
	 * 
	 * }
	 * 
	 * @When("Swap Fields in Groups \\(if there are more than one)") public void
	 * swap_fields_in_groups_if_there_are_more_than_one() {
	 * 
	 * }
	 * 
	 * @When("Set Chart in drop-down menu instead of Table") public void
	 * set_chart_in_drop_down_menu_instead_of_table() {
	 * 
	 * }
	 * 
	 * @When("Set Table in drop-down menu instead of Chart") public void
	 * set_table_in_drop_down_menu_instead_of_chart() {
	 * 
	 * }
	 * 
	 * @When("Click dropdown menu with default option Preview & Set No data") public
	 * void click_dropdown_menu_with_default_option_preview_set_no_data() {
	 * 
	 * }
	 * 
	 * @When("Click dropdown menu with default option Preview & Set Full data")
	 * public void click_dropdown_menu_with_default_option_preview_set_full_data() {
	 * 
	 * }
	 * 
	 * @When("Click button \\(view as gear wheel) with drop-down menu in block of Ad Hocs preview"
	 * ) public void
	 * click_button_view_as_gear_wheel_with_drop_down_menu_in_block_of_ad_hocs_preview
	 * () {
	 * 
	 * }
	 * 
	 * @When("Set Totals Data in gear wheel drop-down menu in block of Ad Hocs preview"
	 * ) public void
	 * set_totals_data_in_gear_wheel_drop_down_menu_in_block_of_ad_hocs_preview() {
	 * 
	 * }
	 * 
	 * @When("Set Details and Totals in gear wheel drop-down menu in block of Ad Hocs preview"
	 * ) public void
	 * set_details_and_totals_in_gear_wheel_drop_down_menu_in_block_of_ad_hocs_preview
	 * () {
	 * 
	 * }
	 * 
	 * @When("Click on button Create Calculated Field nearby Fields1") public void
	 * click_on_button_create_calculated_field_nearby_fields1() {
	 * 
	 * }
	 * 
	 * @When("Click to button Create Field") public void
	 * click_to_button_create_field() {
	 * 
	 * }
	 * 
	 * @When("Click to button Cancel") public void click_to_button_cancel() {
	 * 
	 * }
	 * 
	 * @Then("Click on button Create Calculated Field nearby Fields2") public void
	 * click_on_button_create_calculated_field_nearby_fields2() {
	 * 
	 * }
	 * 
	 * @Then("Add some function to Formula area & Click to button Validate") public
	 * void add_some_function_to_formula_area_click_to_button_validate() {
	 * 
	 * }
	 * 
	 * @Then("Clear Formula area from added function & Add some Field or Measure to area Formula by double-click"
	 * ) public void
	 * clear_formula_area_from_added_function_add_some_field_or_measure_to_area_formula_by_double_click
	 * () {
	 * 
	 * }
	 * 
	 * @Then("Click to SUMMARY CALCULATION tab") public void
	 * click_to_summary_calculation_tab() {
	 * 
	 * }
	 * 
	 * @Then("Go back to tab FORMULA BUILDER & Enter name of new Field") public void
	 * go_back_to_tab_formula_builder_enter_name_of_new_field() {
	 * 
	 * }
	 * 
	 * @Then("Clear Formula area & Choose some function from the list and write the expression"
	 * ) public void
	 * clear_formula_area_choose_some_function_from_the_list_and_write_the_expression
	 * () {
	 * 
	 * }
	 * 
	 * @Then("Click to button Validate") public void click_to_button_validate() {
	 * 
	 * }
	 * 
	 * @Then("Click button Create Field") public void click_button_create_field() {
	 * 
	 * }
	 * 
	 * @Then("Double-click to created new field") public void
	 * double_click_to_created_new_field() {
	 * 
	 * }
	 * 
	 * @Then("Click on button Create Calculated Measure nearby Calculations") public
	 * void click_on_button_create_calculated_measure_nearby_calculations() {
	 * 
	 * }
	 * 
	 * @Then("Click to button Create Measure") public void
	 * click_to_button_create_measure() {
	 * 
	 * }
	 * 
	 * @Then("Click Cancel button") public void Click_Cancel_button() {
	 * 
	 * }
	 * 
	 * @Then("Click on button Create Calculated Measure nearby Calculations2")
	 * public void click_on_button_create_calculated_measure_nearby_calculations2()
	 * {
	 * 
	 * }
	 * 
	 * @Then("Add some function to Formula area & Click to button Validate2") public
	 * void add_some_function_to_formula_area_click_to_button_validate2() {
	 * 
	 * }
	 * 
	 * @Then("Clear Formula area from added function & Add some Field or Measure to area Formula by double-click2"
	 * ) public void
	 * clear_formula_area_from_added_function_add_some_field_or_measure_to_area_formula_by_double_click2
	 * () {
	 * 
	 * }
	 * 
	 * @Then("Click to SUMMARY CALCULATION tab2") public void
	 * click_to_summary_calculation_tab2() {
	 * 
	 * }
	 * 
	 * @Then("Go back to tab FORMULA BUILDER & Enter name of new Measure") public
	 * void go_back_to_tab_formula_builder_enter_name_of_new_measure() {
	 * 
	 * }
	 * 
	 * @Then("Clear Formula area from added function & Choose some function from the list and write the expression"
	 * ) public void
	 * clear_formula_area_from_added_function_choose_some_function_from_the_list_and_write_the_expression
	 * () {
	 * 
	 * }
	 * 
	 * @Then("Click to button Validate2") public void click_to_button_validate2() {
	 * 
	 * }
	 * 
	 * @Then("Click button Create Measure") public void
	 * click_button_create_measure() {
	 * 
	 * }
	 * 
	 * @Then("Double-click to created new measure") public void
	 * double_click_to_created_new_measure() {
	 * 
	 * }
	 */

//Scenario: 3	
// [AER] Managing fields using context menu in Ad Hoc Designer
/*	@Given("Open MyReports tab & Edit any adhoc report")
	public void open_my_reports_tab_edit_any_adhoc_report() {
		buttonClick(rp.getMyReports());
		buttonClick(rp.getEditAdhoc2());
	}

	@When("Click + button against name of Domain Source in block Fields")
	public void click_button_against_name_of_domain_source_in_block_fields() throws Exception {
		BaseClassRec.startRecord("Test3");
		String parentWindowId3 = driver.getWindowHandle();
		System.out.println(parentWindowId3);
		Set<String> allWindowsId3 = driver.getWindowHandles();
		System.out.println(allWindowsId3);

		for (String allWindows3 : allWindowsId3) {
			if (!allWindows3.equals(parentWindowId3)) {
				driver.switchTo().window(allWindows3);
				insleep();
				title();
				Actions act3 = new Actions(driver);
				act3.doubleClick(rp.getAuditDomain()).perform();
				minisleep();
				act3.contextClick(rp.getColumn3()).perform();
				act3.click(rp.getContextmenu1()).perform();
				minisleep();
				act3.contextClick(rp.getColumn2()).perform();
				act3.click(rp.getContextmenu2()).perform();
				minisleep();
				act3.contextClick(rp.getColumn1()).perform();
				minisleep();
				takeScreenShot("contextmenu1.png");
				act3.click(rp.getContextmenu1()).perform();
				minisleep();
				act3.click(rp.getRemoveField4()).perform();
				minisleep();
				act3.contextClick(rp.getColumn1()).perform();
				act3.click(rp.getContextmenu2()).perform();
				act3.click(rp.getRemoveField3()).perform();
				act3.contextClick(rp.getColumn1()).perform();
				act3.click(rp.getContextmenu3()).perform();
				minisleep();
				System.out.println("Filter[Name of filed] is appeared at right side in the Ad Hoc Designer");
				takeScreenShot("Filter Appears.png");
				act3.contextClick(rp.getColumn1()).perform();
				act3.click(rp.getContextmenu4()).perform();
				minisleep();
				System.out.println("Sorting window is appeared in the Ad Hoc Designer");
				act3.doubleClick(rp.getCancel()).perform();
				insleep();
				act3.contextClick(rp.getC2()).perform();
				act3.click(rp.getContextmenu1()).perform();
				act3.click(rp.getRemoveField4()).perform();
				act3.contextClick(rp.getC2()).perform();
				act3.click(rp.getContextmenu2()).perform();

				act3.contextClick(rp.getC3()).perform();
				act3.click(rp.getContextmenu1()).perform();
				act3.contextClick(rp.getC2()).perform();
				act3.click(rp.getContextmenu3()).perform();
				minisleep();
				System.out.println("Filter[Name of filed] is appeared at right side in the Ad Hoc Designer");
				act3.contextClick(rp.getC4()).perform();
				act3.click(rp.getContextmenu5()).perform();
				minisleep();
				act3.doubleClick(rp.getAuditDomain2()).perform();
				minisleep();
				System.out.println("Selected field was moved from \"Fields\" block to \"Calculations\" block");
				takeScreenShot("Calculations block.png");
				driver.close();
			}
		}
		driver.switchTo().window(parentWindowId3);
		BaseClassRec.stopRecord();

	}

	@When("Check one of fields is not added to Columns and Groups so, Add field to Columns")
	public void check_one_of_fields_is_not_added_to_columns_and_groups_so_add_field_to_columns() {

	}

	@When("Check one of fields is not added to Columns and Groups so, Add field to Groups")
	public void check_one_of_fields_is_not_added_to_columns_and_groups_so_add_field_to_groups() {

	}

	@When("Move mouse on any field from list of Fields block and run the context menu")
	public void move_mouse_on_any_field_from_list_of_fields_block_and_run_the_context_menu() {

	}

	@Then("Click Add as Column on context menu1")
	public void click_add_as_column_on_context_menu1() {

	}

	@Then("Delete Field \\(previousStep) from Columns Move mouse on any field from list of fields block and run the context menu, Click Add as Group in context menu")
	public void delete_field_previous_step_from_columns_move_mouse_on_any_field_from_list_of_fields_block_and_run_the_context_menu_click_add_as_group_in_context_menu() {

	}

	@Then("Delete Field \\(previousStep) from Groups Move mouse on any field from list of Fields block and run the context menu, Click Create Filter in context menu")
	public void delete_field_previous_step_from_groups_move_mouse_on_any_field_from_list_of_fields_block_and_run_the_context_menu_click_create_filter_in_context_menu() {

	}

	@Then("Move mouse on any field from list of Fields block and run the context menu Click Use for sorting")
	public void move_mouse_on_any_field_from_list_of_fields_block_and_run_the_context_menu_click_use_for_sorting() {

	}

	@Then("Click Cancel & Move mouse on any field from list and run the context menu")
	public void click_cancel_move_mouse_on_any_field_from_list_and_run_the_context_menu() {

	}

	@Then("Click Add as Column on context menu2")
	public void click_add_as_column_on_context_menu2() {

	}

	@Then("Delete Field \\(previousStep) from Columns -> Move mouse on any field \\(that field is in Groups) from list of {string} block and run the context menu, e.g. Room Name -> Click {string} in context menu")
	public void delete_field_previous_step_from_columns_move_mouse_on_any_field_that_field_is_in_groups_from_list_of_block_and_run_the_context_menu_e_g_room_name_click_in_context_menu(
			String string, String string2) {

	}

	@Then("Click Cancel Move mouse on any field \\(that field isnt on Columns or Groups) from list and run the context menu")
	public void click_cancel_move_mouse_on_any_field_that_field_isnt_on_columns_or_groups_from_list_and_run_the_context_menu() {

	}

	@Then("Click Add as Column on context menu")
	public void click_add_as_column_on_context_menu() {

	}

	@Then("Move mouse on any field \\(Field is in Groups) from list of Fields block and run the context menu & Click Create Filter in context menu")
	public void move_mouse_on_any_field_field_is_in_groups_from_list_of_fields_block_and_run_the_context_menu_click_create_filter_in_context_menu() {

	}

	@Then("Move mouse on any field \\(field is not in Columns) from list of Fields block and run the context menu, e.g. Title Click Use as measure in context menu")
	public void move_mouse_on_any_field_field_is_not_in_columns_from_list_of_fields_block_and_run_the_context_menu_e_g_title_click_use_as_measure_in_context_menu() {

	}
	
	
//Scenario: 4
//Managing calculations using context menu in Ad Hoc Designer
	@Given("Open MyReports tab & Edit any adhoc report2")
	public void open_my_reports_tab_edit_any_adhoc_report2() {
		buttonClick(rp.getMyReports());
		buttonClick(rp.getEditAdhoc2());
	}
	@When("Click + button against name of Domain Source in block calculations")
	public void click_button_against_name_of_domain_source_in_block_calculations() throws Exception {
		BaseClassRec.startRecord("Test4");
		String parentWindowId4 = driver.getWindowHandle();
		System.out.println(parentWindowId4);
		Set<String> allWindowsId4 = driver.getWindowHandles();
		System.out.println(allWindowsId4);

		for (String allWindows4 : allWindowsId4) {
			if (!allWindows4.equals(parentWindowId4)) {
				driver.switchTo().window(allWindows4);
				insleep();
				title();
				Actions act4 = new Actions(driver);
				act4.doubleClick(rp.getAuditDomain2()).perform();
				act4.doubleClick(rp.getCalculation1()).perform();
				minisleep();
				act4.contextClick(rp.getCal1()).perform();
				minisleep();
				buttonClick(rp.getContextmenu1());
				minisleep();
				buttonClick(rp.getRemoveField4());
				minisleep();
				act4.contextClick(rp.getCalculation4()).perform();
				buttonClick(rp.getContextmenu3());
				minisleep();
				act4.contextClick(rp.getCalculation4()).perform();
				buttonClick(rp.getContextmenu4());
				minisleep();
				act4.click(rp.getCancel()).perform();
                insleep();
                act4.contextClick(rp.getCalculation2()).perform();
				buttonClick(rp.getContextmenu1());
				minisleep();
				act4.contextClick(rp.getCalculation3()).perform();
				buttonClick(rp.getContextmenu6());
				minisleep();
				act4.doubleClick(rp.getAuditDomain()).perform();
				lowsleep();
				takeScreenShot("Fields block.png");
                driver.close();
			}}
		driver.switchTo().window(parentWindowId4);
		BaseClassRec.stopRecord();
	}
	@When("Check one of Calculations is not added to Columns and Groups so, Add Calculations to Columns")
	public void check_one_of_calculations_is_not_added_to_columns_and_groups_so_add_calculations_to_columns() {
	   
	}
	@When("Move mouse on any Calculations from list of Calculations block and run the context menu")
	public void move_mouse_on_any_calculations_from_list_of_calculations_block_and_run_the_context_menu() {
	    
	}
	@When("Click Add as Column on context menu4")
	public void click_add_as_column_on_context_menu4() {
	   
	}
	@When("Delete Calculations \\(previous step) from Columns Move mouse on any Calculations \\(that Calculations is in Columns) from list of Calculations block and run the context menu, Click Create Filter on context menu")
	public void delete_calculations_previous_step_from_columns_move_mouse_on_any_calculations_that_calculations_is_in_columns_from_list_of_calculations_block_and_run_the_context_menu_click_create_filter_on_context_menu() {
	    
	}
	@When("Move mouse on any Calculations \\(that Calculations is in Columns) from list of Calculations block and run the context menu,Click Use for sorting")
	public void move_mouse_on_any_calculations_that_calculations_is_in_columns_from_list_of_calculations_block_and_run_the_context_menu_click_use_for_sorting() {
	    
	}
	@When("Click Cancel Move mouse on any Calculations \\(that Calculations is not in Columns) from list and run the context menu")
	public void click_cancel_move_mouse_on_any_calculations_that_calculations_is_not_in_columns_from_list_and_run_the_context_menu() {
	    
	}
	@When("Click Add as Column in context menu5")
	public void click_add_as_column_in_context_menu5() {
	    
	}
	@Then("Move mouse on any Calculations \\(that Calculations is not in Columns) from list of Calculations block and run the context menu, Click Use as field in context menu")
	public void move_mouse_on_any_calculations_that_calculations_is_not_in_columns_from_list_of_calculations_block_and_run_the_context_menu_click_use_as_field_in_context_menu() {
	   
	}	*/

//Scenario: 5
//Manage table's data using context menu in Ad Hoc Designer	
	@Given("Open MyReports tab & Edit any adhoc report3")
	public void open_my_reports_tab_edit_any_adhoc_report3() {
		buttonClick(rp.getMyReports());
		buttonClick(rp.getEditAdhoc2());
	}
	@When("Move mouse to the first of column and run the context menu")
	public void move_mouse_to_the_first_of_column_and_run_the_context_menu() throws InterruptedException, IOException {
//		BaseClassRec.startRecord("Test5");
		String parentWindowId5 = driver.getWindowHandle();
		System.out.println(parentWindowId5);
		Set<String> allWindowsId5 = driver.getWindowHandles();
		System.out.println(allWindowsId5);

		for (String allWindows5 : allWindowsId5) {
			if (!allWindows5.equals(parentWindowId5)) {
				driver.switchTo().window(allWindows5);
				insleep();
				title();
				Actions act5 = new Actions(driver);
				act5.doubleClick(rp.getAuditDomain()).perform();
				act5.doubleClick(rp.getColumn3()).perform();
				insleep();
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				lowsleep();
				takeScreenShot("table's data_context menu options.png");
				buttonClick(rp.getContextmenu4());
				minisleep();
				takeScreenShot("table's data_SortingWindow.png");
				buttonClick(rp.getCancel());
				insleep();
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				minisleep();
				buttonClick(rp.getAddSummary());
				lowsleep();
				takeScreenShot("table's data_AddSummary.png");
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				minisleep();
				buttonClick(rp.getChangeSummaryCalculation());
				minisleep();
				takeScreenShot("table's data_SummaryOptions.png");
				buttonClick(rp.getMode());
				minisleep();
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getRemoveSummary());
				minisleep();
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getChangeDataFormat());
				buttonClick(rp.getDataFormat1());
				lowsleep();
				takeScreenShot("table's data_ChangeDate format.png");
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getEditLabel());
				minisleep();
				takeScreenShot("table's data_EditLabelWindow.png");
				rp.getLabelName().clear();
			    inputText(rp.getLabelName(), "Audit Data UPD"); 
			    buttonClick(rp.getSubmit());
			    lowsleep();
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getDeleteLabel());
				minisleep();
				takeScreenShot("table's data_DeleteLabel.png");
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getAddLabel());
				minisleep();
				rp.getLabelName().clear();
			    inputText(rp.getLabelName(), "Audit Data New"); 
			    buttonClick(rp.getSubmit());
			    lowsleep();
			    act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getContextmenu3());
				minisleep();
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getMoveLeft());
				lowsleep();
				takeScreenShot("table's data_MoveLeft.png");
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getMoveRight());
				lowsleep();
				takeScreenShot("table's data_MoveRight.png");
				act5.contextClick(rp.getColumn1Contextmenu()).perform();
				buttonClick(rp.getRemovefromTable());
				lowsleep();
				takeScreenShot("table's data_RemovefromTable.png");	

			}}
	}
	@When("Click Use for sorting or Change for sorting \\(It depends on if the sorting was set early or no)")
	public void click_use_for_sorting_or_change_for_sorting_it_depends_on_if_the_sorting_was_set_early_or_no() {
	   
	}
	@When("Click Cancel Move mouse to the first of column and run the context menu, Click Add Summary in context menu")
	public void click_cancel_move_mouse_to_the_first_of_column_and_run_the_context_menu_click_add_summary_in_context_menu() {
	    
	}
	@When("Move mouse to column from previous step and run the context menu")
	public void move_mouse_to_column_from_previous_step_and_run_the_context_menu() {
	    
	}
	@When("Click Change Summary Calculation")
	public void click_change_summary_calculation() {
	    
	}
	@When("Change type Summary Calculation, e.g. Mode")
	public void change_type_summary_calculation_e_g_mode() {
	   
	}
	@When("Move mouse to column from previous step and run the context menu, Click Remove Summary in context menu")
	public void move_mouse_to_column_from_previous_step_and_run_the_context_menu_click_remove_summary_in_context_menu() {
	    
	}
	@When("Move mouse to first of column and run the context menu Click Change Data Format Change one of the format")
	public void move_mouse_to_first_of_column_and_run_the_context_menu_click_change_data_format_change_one_of_the_format() {
	    
	}
	@When("Move mouse to the first of column and run the context menu, Click Edit Label in context menu")
	public void move_mouse_to_the_first_of_column_and_run_the_context_menu_click_edit_label_in_context_menu() {
	    
	}
	@When("Change name of label, e.g from Audit Date to Audit Data UPD and click Submit")
	public void change_name_of_label_e_g_from_audit_date_to_audit_data_upd_and_click_submit() {
	    
	}
	@When("Move mouse to the first of column and run the context menu, Click Delete Label in context menu")
	public void move_mouse_to_the_first_of_column_and_run_the_context_menu_click_delete_label_in_context_menu() {
	    
	}
	@When("Move mouse to the first of column and run the context menu, Audit Date Click Add Label in context menu enter new Name, e.g. Audit date New click Submit")
	public void move_mouse_to_the_first_of_column_and_run_the_context_menu_audit_date_click_add_label_in_context_menu_enter_new_name_e_g_audit_date_new_click_submit() {
	    
	}
	@When("Move mouse to the first of column and run the context menu, Click Create Filter in context menu")
	public void move_mouse_to_the_first_of_column_and_run_the_context_menu_click_create_filter_in_context_menu() {
	    
	}
	@When("Move mouse to first of column and run the context menu, Click Move Right on context menu")
	public void move_mouse_to_first_of_column_and_run_the_context_menu_click_move_right_on_context_menu() {
	    
	}
	@When("Move mouse to column from previous step and run the context menu, Click Move left in context menu")
	public void move_mouse_to_column_from_previous_step_and_run_the_context_menu_click_move_left_in_context_menu() {
	   
	}
	@Then("Move mouse to the first of column and run the context menu, Click Remove From Table in context menu")
	public void move_mouse_to_the_first_of_column_and_run_the_context_menu_click_remove_from_table_in_context_menu() {
	   
	}

}
