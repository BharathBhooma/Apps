package jobsearch.apps;

import java.util.Arrays;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class getdata {
	
	@Test(dataProvider="driveTest")
	public void da(String greeting, String text, int id) {
	System.out.println(greeting);
		
	}

	
	@DataProvider(name ="driveTest")
	
	public Object[][] getData(){
		
		Object[][] data = {{"hello","text", 1},{"bye","message",143},{"solo","call",453}};

		//System.out.println(Arrays.deepToString(data));
		return data;
	}
	
	
}
