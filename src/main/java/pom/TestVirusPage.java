package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestVirusPage {
	@FindBy(id ="test")
	private WebElement test;
	
	@FindBy(id="aboveno")
	private WebElement ageabove;
	
	@FindBy(id="belowno")
	private WebElement agebelow;
	
	@FindBy(id = "livingwith")
	private WebElement living;
	
	@FindBy(id="contactyes")
	private WebElement contact;
	
	@FindBy(id="symptom1")
	private WebElement s1;
	
	@FindBy(id="symptom3")
	private WebElement s3;
	
	@FindBy(id ="VirusTest")
	private WebElement submit;
	
	public TestVirusPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
    public void testvirus() {
    	test.click();
    }
	public void ageAbove() {
		ageabove.click();
	}
	public void ageBelow() {
		agebelow.click();
	}

	public WebElement getLiving() {
		return living;
	}
	public void contactCheck() {
		contact.click();
	}
	public void symptom1() {
		s1.click();
	}
	public void symptom2() {
		s3.click();
	}
	public void submit() {
		contact.click();
	}

}
