package demo.utils;

import java.io.File;

import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

    @DataProvider(name = "excelData")
    public static Object[][] excelData() {
        String fileLocation = System.getProperty("user.dir")+"/src/test/resources/data.xlsx";
        System.out.println("Fetching excel file from "+fileLocation);

        if (!new File(fileLocation).exists()) {
            System.out.println("Excel file not found. Using default search data.");
            return new Object[][] { { "Movies" }, { "Music" }, { "Games" } };
        }

        return ExcelReaderUtil.readExcelData(fileLocation);
    }
    public static void main(String args[]){
        excelData();
    }
}
