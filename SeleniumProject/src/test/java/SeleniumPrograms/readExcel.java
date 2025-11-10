package SeleniumPrograms;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream file = new FileInputStream(new File("C:\\Users\\DELL\\Documents\\readExcel.xlsx"));
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheetAt(0);
		for(int i=1;i<=sheet.getLastRowNum();i++) {
			String username = sheet.getRow(i).getCell(0).getStringCellValue();
			String password = sheet.getRow(i).getCell(1).getStringCellValue();
			String message = sheet.getRow(i).getCell(2).getStringCellValue();
			
			System.out.println("Username "+username);
			System.out.println("Password "+password);
			System.out.println("Message "+message);
		}
		workbook.close();
		file.close();
	}

}
