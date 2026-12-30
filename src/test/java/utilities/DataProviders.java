package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider
	public String[][] loginData() throws IOException {
		String path = "./testData/test_credentials.xlsx";

		ExcelUtility excelUtility = new ExcelUtility(path);

		int rowNum = excelUtility.getRowCount("Test Credentials");
		int colNum = excelUtility.getCellCount("Test Credentials", 1);

		String loginData[][] = new String[rowNum][colNum];

		for (int i = 1; i <= rowNum; i++) {
			for (int j = 0; j < colNum; j++) {
				loginData[i - 1][j] = excelUtility.getCellData("Test Credentials", i, j);
				System.out.println(i + "  " + j);
			}
		}
		return loginData;
	}

}
