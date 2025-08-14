package AutomationScripts;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataIntoExcel {

	public static void main(String[] args) throws IOException {
		
		
		XSSFWorkbook workbook= new XSSFWorkbook();
		
		XSSFSheet sheet =workbook.createSheet("Data");
		
		XSSFRow row=sheet.createRow(0);
		   row.createCell(0).setCellValue("Java");
		   row.createCell(1).setCellValue(123);
		   row.createCell(3).setCellValue("Python");
		   
		XSSFRow row1=sheet.createRow(1);
		   row.createCell(0).setCellValue("Automation");
		   row.createCell(1).setCellValue(535);
		   row.createCell(3).setCellValue("Jmeter");   
		   
		XSSFRow row2=sheet.createRow(2);
		   row.createCell(0).setCellValue("C#");
		   row.createCell(1).setCellValue(663);
		   row.createCell(3).setCellValue("Cypress");   
		   
		   FileOutputStream file= new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\Myexcel.xlsx");
		   
		   workbook.write(file);
		   workbook.close();
		   file.close();
		   
		   System.out.println("File is created");
	}
	

}
