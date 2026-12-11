package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DDTExcel_MultipleRow {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		String ExpectedData = "tc_022";
		String data1 = "";
		String data2 = "";
		String data3 = "";
		Boolean flag=false;
		
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\Malleshwari\\OneDrive\\Desktop\\Automatin Testing\\DDTExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		for (int i = 0; i <= rowCount; i++) {
			String data = "";
			try {
				data = sh.getRow(i).getCell(0).toString();

				if (data.equals(ExpectedData)) {
					flag=true;
					data1 = sh.getRow(i).getCell(1).toString();
					data2 = sh.getRow(i).getCell(2).toString();
					data3 = sh.getRow(i).getCell(3).toString();
				}

			} catch (Exception e) {}			
//		Row row =sh.getRow(i);
//		String Columndata=row.getCell(0).toString();
//		String ColumnData=row.getCell(1).toString();
//		System.out.println(Columndata +" " +ColumnData);
		}
		if(flag==true) {
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		}
		else {
			System.out.println("Data is not available");
		}
		wb.close();

	}

}
