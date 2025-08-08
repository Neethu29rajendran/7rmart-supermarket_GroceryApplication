package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.math3.analysis.function.Constant;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constants;

public class ExcelUtility {

	public static FileInputStream f; // excel file
	public static XSSFWorkbook w; // Book1
	public static XSSFSheet s;// sheets

	public static String getStringData(int a, int b, String sheet) throws IOException {
		f = new FileInputStream(Constants.TESTDATAFILE);
		w = new XSSFWorkbook(f);
		s = w.getSheet(sheet);
		XSSFRow r = s.getRow(a);
		XSSFCell c = r.getCell(b);
		return c.getStringCellValue();

	}

	public static String getIntegerData(int a, int b, String sheet) throws IOException {

		f = new FileInputStream(Constants.TESTDATAFILE);
		w = new XSSFWorkbook(f);
		s = w.getSheet(sheet);
		XSSFRow r = s.getRow(a);
		XSSFCell c = r.getCell(b);
		int y = (int) c.getNumericCellValue();// string - integer = typecasting
		return String.valueOf(y);

	}
}
