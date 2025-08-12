package scripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibraries.BaseClass;
import pom.HomePage;


public class AddingValues extends BaseClass{
  @Test
  public void  entertheData() throws FileNotFoundException, IOException, InterruptedException {
	  HomePage hp = new HomePage(driver);
	  hp.ageAbove();
	  hp.ageBelow();
	  utils.dropDown(hp.getLiving(),propertyFile.getData("living"));
	  hp.contactCheck();
	  hp.symptom1();
	  hp.symptom2();
	  Thread.sleep(2000);
	  hp.submit();
	  Thread.sleep(2000);
	  
  }
}
