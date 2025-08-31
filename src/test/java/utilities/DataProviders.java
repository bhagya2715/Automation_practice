package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name = "logindata")
	public String[][] getdata() throws IOException
	{
		String path = ".//src//test//resources//TestData.xlsx";
		ExcelUtilities util = new ExcelUtilities(path);
		int rowcount = util.getRowCount("Sheet1");
		int cellcount = util.getCellCount("Sheet1",1);
		String logindata[][] = new String[rowcount][cellcount];
		for(int i =1;i<=rowcount;i++)
		{
			for(int j=0;j<cellcount;j++)
			{
				logindata[i-1][j] = util.getCellData("Sheet1", i, j);
			}
		}
		return logindata;
	}
	

}
