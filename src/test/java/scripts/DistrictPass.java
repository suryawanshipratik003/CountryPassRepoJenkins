package scripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibraries.BaseClass;
import pom.EDistrictPage;

public class DistrictPass extends BaseClass{
	@Test
	public void pass() throws FileNotFoundException, IOException, InterruptedException {
	    EDistrictPage ed = new EDistrictPage(driver);
	    
	    ed.pass();
	    ed.nameText(propertyFile.getData("name"));
	    ed.emailText(propertyFile.getData("email"));
	    ed.mobileText1(propertyFile.getData("mobile1"));
	    ed.mobileText2(propertyFile.getData("mobile2"));
	    ed.mobileText3(propertyFile.getData("mobile3"));
	    utils.dropDown(ed.getDistrict(),propertyFile.getData("district"));
	    ed.genderText1();
        ed.aadharText1(propertyFile.getData("adhar"));
	    utils.dropDown(ed.getReason(),propertyFile.getData("reason"));
	    ed.submitBtn();
	    Thread.sleep(3000);
	}

}
