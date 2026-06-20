package Testpkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import Basepkg.Basecls;
import Pagepkg.Datadrivenpg;

public class Datadriventst extends Basecls {
	
	@Test
	public void loginTest() throws IOException, InterruptedException
	{
		FileInputStream fi=new FileInputStream("C:\\Users\\NARESH\\Documents\\projectddn.xlsx");
		XSSFWorkbook wb= new XSSFWorkbook(fi);
		XSSFSheet sh= wb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		
		Datadrivenpg dp=new Datadrivenpg(driver);
		
		for(int i=1; i <= rowCount; i++)
		{
			String mail=sh.getRow(i).getCell(0).getStringCellValue();
			String paswd= sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("Email: "+ mail);
			System.out.println("Password: "+paswd);
			
			dp.login(mail,paswd);
			
			Thread.sleep(3000);
		}
		
		wb.close();
		
			
		}
		
		
	}
	
	
	
