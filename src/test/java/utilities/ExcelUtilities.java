package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook wb;
	public XSSFSheet sh;
	public XSSFRow row;
	public XSSFCell cell;
	public String path;
	
	public ExcelUtilities(String path)
	{
		this.path = path;
	}
	
	public int getRowCount(String sheetname) throws IOException
	{
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sh = wb.getSheet(sheetname);
		int rowcount = sh.getLastRowNum();
		wb.close();
		fi.close();
		return rowcount;
	}
	
	public int getCellCount(String sheetname ,int rownum) throws IOException
	{
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sh = wb.getSheet(sheetname);
		int cellcount = sh.getRow(rownum).getLastCellNum();
		wb.close();
		fi.close();
		return cellcount;
	}
	
	public String getCellData(String sheetname ,int rownum,int cellnum) throws IOException
	{
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		sh = wb.getSheet(sheetname);
		String data = sh.getRow(rownum).getCell(cellnum).toString();
		wb.close();
		fi.close();
		return data;
	}
	public void setCellData(String sheetname,int rownum,int cellnum,String data) throws IOException
	{
		File file = new File(path);
		if(!file.exists())
		{
			wb = new XSSFWorkbook();
			fo = new FileOutputStream(path);
			wb.write(fo);
		}
		fi = new FileInputStream(path);
		wb = new XSSFWorkbook(fi);
		
		if(wb.getSheetIndex(sheetname)== -1)
			wb.createSheet(sheetname);
		
		sh = wb.getSheet(sheetname);
		if(sh.getRow(rownum)== null)
		sh.createRow(rownum);
		
		XSSFRow row = sh.getRow(rownum);
		row.createCell(cellnum).setCellValue(data);
		fo = new FileOutputStream(path);
		wb.write(fo);
		wb.close();
		fo.close();
		fi.close();
		
	}

}
