package com.Reports.Steps;


import java.io.IOException;
import java.util.Set;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.Reports.Baseclass.UtilityClass;
import com.Reports.Pageactions.HomePage;
import com.Reports.Pageactions.LoginPage;
import com.Reports.Pageactions.RoomPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;


public class StepDefinitionsClass extends UtilityClass {
	public LoginPage lp;
	public HomePage hp;
	public static RoomPage rp;

//scenario:1
	@Given("User Launch chrome browser")
	public void user_launch_chrome_browser() {
		WebDriverManager.chromedriver().clearDriverCache().setup();// initializing driver variable using EdgeDriver
		driver = new ChromeDriver();// created method for Browser
		lp = new LoginPage(driver);
	}
	@When("User opens URL {string}")
	public void user_opens_url(String url) {
		driver.get(url);
		maximize();
	    time();
	}
	@When("User enters Email {string}")
	public void user_enters_email(String email) {
		lp= new LoginPage(driver);
		inputText(lp.getUser(), email);
	}
	@When("Click on Login user")
	public void click_on_login_user() {
		buttonClick(lp.getLoginUser());
	}
	
	@When("User enters Password {string}")
	public void user_enters_password(String password) {
		inputText(lp.getPass(),password);

	}
	
	@When("Click on Login")
	public void click_on_login() throws InterruptedException {
		buttonClick(lp.getLogin());
	    insleep();

	}
	
	@When("User gets the title of the page1")
	public void user_gets_the_title_of_the_page1() {
		
	}
	@Then("Page title should be {string}")
	public void page_title_should_be(String string) {
		title();
	}
	
//scenario:2
//Go to Reports		
	@Given("User click on room name")
	public void user_click_on_room_name() throws InterruptedException {
		hp = new HomePage(driver);
		buttonClick(hp.getRoomName());
	    insleep();
	    time();
	}
	
	@When("User gets the title of the page2")
    public void user_gets_the_title_of_the_page2() {
    	title();			  
}
	@When("Go to Reports page")
	public void go_to_reports_page() throws InterruptedException {
		rp = new RoomPage(driver);	
		buttonClick(rp.getWaffleMenu());
		buttonClick(rp.getReports());
	    lowsleep();
	    title();
		driver.navigate().to("https://sqa-stage-jr.trialinteractive.com/Origami/2041/-/ti10home.html");
	    minisleep();
	    title();
	}
	
	@Then("Select main reports page")
		public void select_main_reports_page() throws InterruptedException {		
		 try {
			 rp = new RoomPage(driver);
			 buttonClick(rp.getMainReports());
		     minisleep();
			} 
		 catch (Exception e) {
				e.printStackTrace();
			}
			}

//scenario:3
//Create Ad-hoc report
 @Given("User Create Ad Hoc report1")
public void user_create_ad_hoc_report1(){
   String parentWindowId1 = driver.getWindowHandle();
   System.out.println(parentWindowId1);
   buttonClick(rp.getCreateBtn());	
	try{
 		Set <String> allWindowsId1 = driver.getWindowHandles();
	System.out.println(allWindowsId1);
	
	for(String allWindows1: allWindowsId1) {
		if(!allWindows1.equals(parentWindowId1)) {
			driver.switchTo().window(allWindows1);
			insleep();
			title();
			Actions act1 = new Actions(driver);
			act1.doubleClick(rp.getAuditDomain()).perform();
//add some columns
			act1.doubleClick(rp.getColumn1()).perform();
		    act1.doubleClick(rp.getColumn2()).perform();
		    insleep();  
			act1.doubleClick(rp.getTitle1()).perform();
			minisleep();
			rp.getTitle2().clear();
			inputText(rp.getTitle2(), "Table style");
			minisleep();   		    
			buttonClick(rp.getSave());
			
			
//			try {
			buttonClick(rp.getSaveReport());
//				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//				//wait.until(ExpectedConditions.visibilityOf((WebElement) By.id("saveDataViewAndReport")));
//				wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("*[id*='saveDataViewAndReport']"))).click();
//			}catch(Exception e) {        
//								}
			minisleep();
			buttonClick(rp.getReportName());
			minisleep();
			rp.getReportName().clear();
			minisleep();
			inputText(rp.getReportName(), "ZTable style");
			buttonClick(rp.getSavebtn());
			lowsleep();
            takeScreenShot("Save Adhoc Report.png");
			closeBrowser();
		}
	}   
		driver.switchTo().window(parentWindowId1);
 	} 
 	catch (Exception e) {
 	    // generic exception handling
 	    e.printStackTrace();
 	}
 }
@When("Click to Create nearby AdHoc Template1")
public void click_to_create_nearby_ad_hoc_template1() {

}
@When("Do some changes in Ad Hoc")
public void do_some_changes_in_ad_hoc() throws InterruptedException, IOException {
 
}
@When("Click to add a title")
public void click_to_add_a_title() {
 
}
@When("Click icon Save the Ad Hoc View and Save Report")
public void click_icon_save_the_ad_hoc_view_and_save_report() {
 
}
@When("Go to the first tab and Open MyReports tab1")
public void go_to_the_first_tab_and_open_my_reports_tab1() {
				buttonClick(rp.getRefresh());
				buttonClick(rp.getMyReports());   
}
@Then("Run created Ad Hoc Report")
public void run_created_ad_hoc_report()throws InterruptedException, IOException {
				String parentWindowId2 = driver.getWindowHandle();
				System.out.println(parentWindowId2);
				minisleep();
				JavascriptExecutor js = (JavascriptExecutor) driver; 
				js.executeScript("arguments[0].scrollIntoView(true)",rp.getRunAdhoc());
				minisleep();
				buttonClick(rp.getRunAdhoc());
				
				Set <String> allWindowsId2 = driver.getWindowHandles();
				System.out.println(allWindowsId2);
				
				for(String allWindows2: allWindowsId2) {
					if(!allWindows2.equals(parentWindowId2)) {
						driver.switchTo().window(allWindows2);
						insleep(); 
						insleep(); 
					    title();
						takeScreenShot("Created AdHoc Report page.png");
						closeBrowser();

		}   
		}
				driver.switchTo().window(parentWindowId2);    
}

//scenario:4
//[AER] Searching data in "Fields" in Ad-Hoc Designer

@Given("User Create Ad Hoc report2")
public static void user_create_ad_hoc_report2() throws InterruptedException{
				
}
@When("Click to Create nearby AdHoc Template2")
public void click_to_create_nearby_ad_hoc_template2() {
}

@When("Click + button against name of Source on Fields block")
public static void click_button_against_name_of_source_on_fields_block() throws InterruptedException, IOException {
	String parentWindowId3 = driver.getWindowHandle();
	System.out.println(parentWindowId3);
	minisleep();
	buttonClick(rp.getTemplates());
	minisleep();
	buttonClick(rp.getCreateBtn());

	try {
		Set<String> allWindowsId3 = driver.getWindowHandles();
		System.out.println(allWindowsId3);

		for (String allWindows3 : allWindowsId3) {
			if (!allWindows3.equals(parentWindowId3)) {
				driver.switchTo().window(allWindows3);
				insleep();
				Actions act2 = new Actions(driver);
				act2.doubleClick(rp.getAuditDomain()).perform();
//3. Enter exist name of data Fields in "Search" field, e.g. "Date"
				inputText(rp.getSearchFields(), "Date");
				minisleep();
				takeScreenShot("Searching data in Fields.png");
//4. Clear search field and Enter some exist names of data Fields using only lower case, e.g. "room name"				
				rp.getSearchFields1().clear();
				inputText(rp.getSearchFields1(), "room name");
//5. Clear search field and enter 1 exist symbol of data Fields, e.g. "p"
				rp.getSearchFields1().clear();
				inputText(rp.getSearchFields1(), "p");
//6. Clear search field and enter non-exist name of data Fields  e.g. "Cat"
				rp.getSearchFields1().clear();
				inputText(rp.getSearchFields1(), "Cat");
//7. Clear search field and enter some exist names with space of data Fields, e.g. "er n"
				rp.getSearchFields1().clear();
				inputText(rp.getSearchFields1(), "er n");
//8. Clear search field and enter some exist names of data Fields using only Upper case, e.g. "ROOM NAME"
				rp.getSearchFields1().clear();
				inputText(rp.getSearchFields1(), "ROOM NAME");
				closeBrowser();
			}
		}
		driver.switchTo().window(parentWindowId3);
	} catch (Exception e) {
		// generic exception handling
		e.printStackTrace();
	}
}
@When("Enter exist name of data Fields in Search field")
public void enter_exist_name_of_data_fields_in_search_field() {
    
}
@When("Clear search field and enter some exist names of data Fields using only lower case")
public void clear_search_field_and_enter_some_exist_names_of_data_fields_using_only_lower_case() {
    
}
@When("Clear search field and enter one exist symbol of data Fields")
public void clear_search_field_and_enter_one_exist_symbol_of_data_fields() {
   
}
@When("Clear search field and enter non-exist name of data Fields")
public void clear_search_field_and_enter_non_exist_name_of_data_fields() {
    
}
@When("Clear search field and enter some exist names with space of data Fields")
public void clear_search_field_and_enter_some_exist_names_with_space_of_data_fields() {
    
}
@When("Clear search field and enter some exist names of data Fields using only Upper case")
public void clear_search_field_and_enter_some_exist_names_of_data_fields_using_only_upper_case() {
    
}
@When("Go to the first tab and Open MyReports tab2")
public void go_to_the_first_tab_and_open_my_reports_tab2() {
				buttonClick(rp.getRefresh());
				buttonClick(rp.getMyReports());    
}
@When("Click to Edit nearby report created by user1")
public void click_to_edit_nearby_report_created_by_user1()throws InterruptedException {
				String parentWindowId4 = driver.getWindowHandle();
				System.out.println(parentWindowId4);
				minisleep();
				JavascriptExecutor js2 = (JavascriptExecutor) driver; 
				js2.executeScript("arguments[0].scrollIntoView(true)",rp.getEditAdhoc());
				minisleep();
				buttonClick(rp.getEditAdhoc());  
				try{ Set <String> allWindowsId4 = driver.getWindowHandles();
				System.out.println(allWindowsId4);
				
				for(String allWindows4: allWindowsId4) {
					if(!allWindows4.equals(parentWindowId4)) {
						driver.switchTo().window(allWindows4);
						insleep(); 
						insleep(); 
					    title();
						takeScreenShot("Edit AdHoc Report page.png");
						Actions act3 = new Actions(driver);
						act3.doubleClick(rp.getAuditDomain()).perform();
                        inputText(rp.getSearchFields(), "Date");
                        lowsleep();
						takeScreenShot("Searching data in Fields (Edit).png");
						closeBrowser();

		}   
		}  
                driver.switchTo().window(parentWindowId4); 
				}catch (Exception e) {
				    // generic exception handling
				    e.printStackTrace();
				}
}
@Then("Repeat search functionality steps")
public void repeat_search_functionality_steps() throws InterruptedException, IOException{
				
}

//scenario:5
//[AER] Searching data in "Calculations" in Ad Hoc Designer
@Given("User Create Ad Hoc report3")
public void user_create_ad_hoc_report3() {
    
}
@When("Click to Create nearby AdHoc Template3")
public void click_to_create_nearby_ad_hoc_template3() throws InterruptedException {
	String parentWindowId5 = driver.getWindowHandle();
	System.out.println(parentWindowId5);
	minisleep();
	buttonClick(rp.getTemplates());
	minisleep();
	buttonClick(rp.getCreateBtn());

	try {
		Set<String> allWindowsId5 = driver.getWindowHandles();
		System.out.println(allWindowsId5);

		for (String allWindows5 : allWindowsId5) {
			if (!allWindows5.equals(parentWindowId5)) {
				driver.switchTo().window(allWindows5);
				insleep();
				Actions act4 = new Actions(driver);
				act4.doubleClick(rp.getAuditDomain()).perform();
				inputText(rp.getCalculationsFields(), "Id");
				minisleep();
				takeScreenShot("Searching data in calculations.png");
				rp.getCalculationsFields1().clear();
				inputText(rp.getCalculationsFields1(), "room number");
//5. Clear search field and enter 1 exist symbol of data Fields, e.g. "p"
				rp.getCalculationsFields1().clear();
				inputText(rp.getCalculationsFields1(), "b");
//6. Clear search field and enter non-exist name of data Fields  e.g. "Cat"
				rp.getCalculationsFields1().clear();
				inputText(rp.getCalculationsFields1(), "Cat");
//7. Clear search field and enter some exist names with space of data Fields, e.g. "er n"
				rp.getCalculationsFields1().clear();
				inputText(rp.getCalculationsFields1(), "ent a");
//8. Clear search field and enter some exist names of data Fields using only Upper case, e.g. "ROOM NAME"
				rp.getCalculationsFields1().clear();
				inputText(rp.getCalculationsFields1(), "ROOM NUMBER");
				closeBrowser();
			}
		}
		driver.switchTo().window(parentWindowId5);
	} catch (Exception e) {
		// generic exception handling
		e.printStackTrace();
	}  
}
@When("Click + button against name of Source on Calculations block")
public void click_button_against_name_of_source_on_calculations_block() {
    
}
@When("Enter exist name of data Calculations in Search fields")
public void enter_exist_name_of_data_calculations_in_search_fields() {
  
}
@When("Clear search field and enter some exist names of data Calculations using only lower case")
public void clear_search_field_and_enter_some_exist_names_of_data_calculations_using_only_lower_case() {
    
}
@When("Clear search field and enter one exist symbol of data Calculations")
public void clear_search_field_and_enter_one_exist_symbol_of_data_calculations() {
    
}
@When("Clear search field and enter non-exist name of data Calculations")
public void clear_search_field_and_enter_non_exist_name_of_data_calculations() {
   
}
@When("Clear search field and enter some exist names with space of data Calculations")
public void clear_search_field_and_enter_some_exist_names_with_space_of_data_calculations() {
  
}
@When("Clear search field and enter some exist names of data Calculations using only Upper case")
public void clear_search_field_and_enter_some_exist_names_of_data_calculations_using_only_upper_case() {
    
}
@When("Go to the first tab and Open MyReports tab3")
public void go_to_the_first_tab_and_open_my_reports_tab3() {
	buttonClick(rp.getRefresh());
	buttonClick(rp.getMyReports());  
}
@When("Click to Edit nearby report created by user2")
public void click_to_edit_nearby_report_created_by_user2() throws InterruptedException {
	String parentWindowId6 = driver.getWindowHandle();
	System.out.println(parentWindowId6);
	minisleep();
	JavascriptExecutor js3 = (JavascriptExecutor) driver; 
	js3.executeScript("arguments[0].scrollIntoView(true)",rp.getEditAdhoc());
	minisleep();
	buttonClick(rp.getEditAdhoc());  
	try{ Set <String> allWindowsId6 = driver.getWindowHandles();
	System.out.println(allWindowsId6);
	
	for(String allWindows6: allWindowsId6) {
		if(!allWindows6.equals(parentWindowId6)) {
			driver.switchTo().window(allWindows6);
			insleep(); 
			insleep(); 
		    title();
			takeScreenShot("Edit AdHoc Report page2.png");
			Actions act5 = new Actions(driver);
			act5.doubleClick(rp.getAuditDomain()).perform();
            inputText(rp.getCalculationsFields(), "Id");
            lowsleep();
			takeScreenShot("Searching data in Calculations(Edit).png");
			act5.doubleClick(rp.getDocumentId()).perform();
			insleep();
			takeScreenShot("Measures weren’t added.png");
			closeBrowser();

}   
}  
    driver.switchTo().window(parentWindowId6); 
	}catch (Exception e) {
	    e.printStackTrace();
	}  
}
@Then("Repeat search functionality step")
public void repeat_search_functionality_step() {
    
}
				
//Scenario: 6
//[SAER] Unable to add 'Calculations' to string 'Groups'
	@Given("User go to reports page")
	public void user_go_to_reports_page() {
	    
	}
	@When("Click to Create\\/Edit against any Template")
	public void click_to_create_edit_against_any_template() {
	    
	}
	@Then("Add measures from field Calculations to string Groups")
	public void add_measures_from_field_calculations_to_string_groups() {
	    
	}

//Scenario:7
//[AER] Saving report with any symbols in the name
	@Given("User go to reports")
	public void user_go_to_reports() {
	   
	}
	@When("Click to Create against any Template4")
	public void click_to_create_against_any_template4() {
	
	}
	@When("Do some changes on the page")
	public void do_some_changes_on_the_page() throws InterruptedException, IOException {
		String parentWindowId7 = driver.getWindowHandle();
		System.out.println(parentWindowId7);
		minisleep();
		buttonClick(rp.getTemplates());
		minisleep();
		buttonClick(rp.getCreateBtn2());

//		try {
			Set<String> allWindowsId7 = driver.getWindowHandles();
			System.out.println(allWindowsId7);

			for (String allWindows7 : allWindowsId7) {
				if (!allWindows7.equals(parentWindowId7)) {
					driver.switchTo().window(allWindows7);
				    lowsleep();  
					Actions act6 = new Actions(driver);
					act6.doubleClick(rp.getDocumentDomain()).perform(); 
					act6.doubleClick(rp.getDcolumn1()).perform();
					insleep();
					act6.doubleClick(rp.getTitle1()).perform();
					minisleep();
					rp.getTitle2().clear();
					inputText(rp.getTitle2(), "style report");
					minisleep();   		    
					buttonClick(rp.getSave());
					
					buttonClick(rp.getSaveReport());
					minisleep();
					buttonClick(rp.getReportName());
					minisleep();
					rp.getReportName().clear();
					minisleep();
					inputText(rp.getReportName(), "!@#$%^&*<>?,.;'' hallo |\\/)([]{}1234567890");
					buttonClick(rp.getDescription());
					minisleep();
					rp.getDescription1().clear();
					minisleep();
					inputText(rp.getDescription1(), "Symbols name Adhoc report");
					buttonClick(rp.getSavebtn());
					insleep();
					lowsleep();
		            takeScreenShot("Save symbols name Adhoc Report.png");
					closeBrowser();
				}
			}   
				driver.switchTo().window(parentWindowId7);
//		 	} 
//		 	catch (Exception e) {
//		 	    e.printStackTrace();
//		 	}			
	}
	@When("Click to save report on save button")
	public void click_to_save_report_on_save_button() {
	   
	}
	@When("Write a new name using any symbol")
	public void write_a_new_name_using_any_symbol() {
	   
	}
	@When("Click to save")
	public void click_to_save() {
	   
	}
	@When("Return to first tab & Refresh Adhoc and Open myreports tab")
	public void return_to_first_tab_refresh_adhoc_and_open_myreports_tab() {
		buttonClick(rp.getRefresh());
		buttonClick(rp.getMyReports());  
	}
	@Then("Open new created report")
	public void open_new_created_report() throws InterruptedException, IOException {
		String parentWindowId8 = driver.getWindowHandle();
		System.out.println(parentWindowId8);
		minisleep();
//		JavascriptExecutor js4 = (JavascriptExecutor) driver; 
//		js4.executeScript("arguments[0].scrollIntoView(true)",rp.getRunAdhoc2());
//		minisleep();
		buttonClick(rp.getRunAdhoc2());
		
		Set <String> allWindowsId8 = driver.getWindowHandles();
		System.out.println(allWindowsId8);
		
		for(String allWindows8: allWindowsId8) {
			if(!allWindows8.equals(parentWindowId8)) {
				driver.switchTo().window(allWindows8);
				insleep(); 
				minisleep(); 
			    title();
				takeScreenShot("Created symbols adhoc Report.png");
				closeBrowser();

}   
}
		driver.switchTo().window(parentWindowId8);  
	}	
				

//Scenario:8
//Creating Ad Hoc with long Title	
	
	@Given("User go to reports page1")
	public void user_go_to_reports_page1() {
	    
	}
	@When("Click to Create against any AdHoc Template on DashBoard")
	public void click_to_create_against_any_ad_hoc_template_on_dash_board() {
	   
	}
	@When("Do some changes in Ad Hoc report")
	public void do_some_changes_in_ad_hoc_report() throws InterruptedException, IOException {
		String parentWindowId9 = driver.getWindowHandle();
		System.out.println(parentWindowId9);
		minisleep();
		buttonClick(rp.getTemplates());
		minisleep();
		buttonClick(rp.getCreateBtn2());

//		try {
			Set<String> allWindowsId9 = driver.getWindowHandles();
			System.out.println(allWindowsId9);

			for (String allWindows9 : allWindowsId9) {
				if (!allWindows9.equals(parentWindowId9)) {
					driver.switchTo().window(allWindows9);
				    lowsleep();  
					Actions act6 = new Actions(driver);
					act6.doubleClick(rp.getDocumentDomain()).perform(); 
					act6.doubleClick(rp.getDcolumn1()).perform();
					insleep();
					act6.doubleClick(rp.getTitle1()).perform();
					minisleep();
					rp.getTitle2().clear();
					inputText(rp.getTitle2(), "Long title report");
					minisleep();   		    
					buttonClick(rp.getSave());
					
					buttonClick(rp.getSaveReport());
					minisleep();
					buttonClick(rp.getReportName());
					minisleep();
					rp.getReportName().clear();
					minisleep();
					inputText(rp.getReportName(), "!!@#$%|\\\\/)([]{}1234567890abcasdfghjkl;'zxcvbnm/qwertyuiop['],.!@#$%^&*()_+1234567890-=");
					buttonClick(rp.getDescription());
					minisleep();
					rp.getDescription1().clear();
					minisleep();
					inputText(rp.getDescription1(), "Long title report");
					buttonClick(rp.getSavebtn());
					insleep();
					minisleep();
		            takeScreenShot("create Adhoc Report with long title.png");
					closeBrowser();
				}
			}   
				driver.switchTo().window(parentWindowId9);
//		 	} 
//		 	catch (Exception e) {
//		 	    e.printStackTrace();
//		 	}			
	}
	@When("Click icon Save the Ad Hoc View & Save Report")
	public void click_icon_save_the_ad_hoc_view_save_report() {
	   
	}
	@When("Enter the Data View Name More than Eighty characters")
	public void enter_the_data_view_name_more_than_eighty_characters() {
	    
	}
	@When("Click to save button")
	public void click_to_save_button() {
	    
	}
	@Then("Go to Home page for Jasper Reports & Open MyReports tab")
	public void go_to_home_page_for_jasper_reports_open_my_reports_tab() throws InterruptedException, IOException {
		buttonClick(rp.getRefresh());
		buttonClick(rp.getMyReports());  
		insleep();
        takeScreenShot("createed long title Adhoc Report.png");
	}
				

	
	
}

