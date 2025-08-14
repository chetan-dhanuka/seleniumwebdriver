package AutomationScripts;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		
	//	Excel--> Workbook---> Sheet---> Rows---> Cell
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\Book1.xlsx");
		 
		XSSFWorkbook workbook= new XSSFWorkbook(file);
		
		XSSFSheet sheet= workbook.getSheet("Sheet1"); // workbook.getSheetAt(0)
		
		int totalrows= sheet.getLastRowNum();
		
		int totalcells=sheet.getRow(1).getLastCellNum();
		
		System.out.println("Total number of row:"+ totalrows);
		System.out.println("Total number of cell:"+ totalcells);
		
		//reading all the data
		
		for(int r=0;r<=totalrows;r++)
		{
			XSSFRow currentrow= sheet.getRow(r);
			
			for(int c=0;c<totalcells;c++)
			{
				XSSFCell cell=currentrow.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
       workbook.close();
       file.close();
	}

}
