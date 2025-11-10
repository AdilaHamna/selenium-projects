package SeleniumPrograms;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import zmq.ZError.IOException;

public class writeExcel {

	public static void main(String[] args) throws FileNotFoundException, java.io.IOException  {
		// TODO Auto-generated method stub
		String filepath = "C:\\Users\\DELL\\Documents\\writeExcel.xlsx";
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Sheet1");
		
		String[][] data = {
				{"Username", "password", "message"},
				{"user1", "pass1", "mess1"},
				{"user2", "pass2","mess2"},
				{"user3", "pass3", "mess3"}
		};
		
		for (int i = 0; i < data.length; i++) {

			XSSFRow row = sheet.createRow(i);

			for (int j = 0; j < data[i].length; j++) {

			XSSFCell cell = row.createCell(j);

			cell.setCellValue(data[i][j]); // Set cell value

			}

			}
			
		try (FileOutputStream fileOut = new FileOutputStream(new File(filepath))) {

			workbook.write(fileOut);

			System.out.println("Excel file written successfully: " + filepath);

			} catch (IOException e) {

			e.printStackTrace();

			}
		
		try {
			workbook.close();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		
	}

}
