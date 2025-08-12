package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EDistrictPage {
	
	@FindBy(id ="districtPass")
	private WebElement distpass;
	
	@FindBy(id = "name")
	private WebElement name;
	
	@FindBy(id="email")
	private WebElement email;
	
	@FindBy(id ="mobile1")
	private WebElement m1;
	
	@FindBy(id ="mobile2")
	private WebElement m2;
	
	@FindBy(id ="mobile3")
	private WebElement m3;
	
	@FindBy(id ="district")
	private WebElement district;
	
	@FindBy(id ="Gender_0")
	private WebElement male;
	
	@FindBy(id ="Gender_1")
	private WebElement female;
	
	@FindBy(id ="Gender_2")
	private WebElement others;
	
	@FindBy(id ="aadhaar")
	private WebElement aadharNo;
	
	@FindBy(id ="reason")
	private WebElement reason;
	
	@FindBy(id="submitDistrict")
	private WebElement submit;
	
	public EDistrictPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	
	public void pass() {
		distpass.click();
	}
	
	public void nameText(String nameBox) {
		name.sendKeys(nameBox);
	}
	
	public void emailText(String emailBox) {
		email.sendKeys(emailBox);
	}
	
	public void mobileText1(String mob1) {
		m1.sendKeys(mob1);
	}
	public void mobileText2(String mob2) {
		m2.sendKeys(mob2);
	}
	public void mobileText3(String mob3) {
		m3.sendKeys(mob3);
	}

	public WebElement getDistrict() {
		return district;
	}
	
	public void genderText1() {
		male.click();
	}
	public void genderText2() {
		female.click();
	}
	public void genderText3() {
		others.click();
	}
	
	public void aadharText1(String aadhar) {
		aadharNo.sendKeys(aadhar);
	}

	public WebElement getReason() {
		return reason;
	}
	
	public void submitBtn() {
		submit.click();
	}

}
