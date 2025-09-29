package demo;
import org.testng.annotations.DataProvider;

public class DataProvidersForTests {
	
	@DataProvider(name = "DataForPost")
	public Object [][] dataForPost() {
		//		Object [][] data = new Object [2][4];
		//		
		//		data[0][0] = "Rocky";
		//		data[0][1] = "Karen";
		//		data[0][2] = "Recruiter";
		//		data[0][3] = 2;
		//		
		//		data[1][0] = "Jane";
		//		data[1][1] = "Karlos";
		//		data[1][2] = "Sr Tech Lead";
		//		data[1][3] = 1;
		//		
		//		return data;

		return new Object[][] {
			{"Graham[Copy]", "Bell", "Engineer", 1},
			{"Harry[Copy]", "Potter", "Actor", 2}
		};
	}
	
	@DataProvider(name="DeleteData")
	public Object[][] dataForDelete() {
		return new Object[][]{
				 {"ac91"}, 
				 {"8b30"}, 
				 {"9c3b"}
		};
	}

}
