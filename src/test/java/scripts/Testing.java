package scripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibraries.BaseClass;
import pom.TestVirusPage;


public class Testing extends BaseClass{
	
	@Test
	public void test() throws InterruptedException, FileNotFoundException, IOException{

	  TestVirusPage tv = new TestVirusPage(driver);
	  tv.testvirus();
	  tv.ageAbove();
	  tv.ageBelow();
	  utils.dropDown(tv.getLiving(),propertyFile.getData("living"));
	  tv.contactCheck();
	  tv.symptom1();
	  tv.symptom2();
	  Thread.sleep(2000);
	  tv.submit();
	}

}
