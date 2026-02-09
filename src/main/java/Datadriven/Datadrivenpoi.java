package Datadriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Datadrivenpoi {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		ArrayList<String> Datavalues=new ArrayList<String>();
		FileInputStream file = new FileInputStream("C:\\Users\\nivethitha\\Desktop\\selenium\\testdata.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		//get no of sheet
		int noofsheet =workbook.getNumberOfSheets();
		System.out.println( "hi1");
	int i=0;
		 for (i=0;i<noofsheet;i++)
		 {
			 	//get the sheet u want 
			 if( workbook.getSheetName(i).equalsIgnoreCase("Data"))
					 {
				 XSSFSheet sheet= workbook.getSheetAt(i);
				 //identify rows
				 Iterator <Row> rows= sheet.rowIterator();
				 System.out.println( rows);
				 
				 Row firstrow= rows.next();
				 System.out.println( firstrow);
				Iterator <Cell> ce = firstrow.cellIterator();
				
				 int k=0;
				 int colunm=0;
				 while (ce.hasNext())
				 {
					 Cell value= ce.next();
					 if(value.getStringCellValue().equalsIgnoreCase("Testcase"))

					 	{
						 colunm=k;
						 System.out.println("col value"+colunm);
						 
					 	}
					k++;
				 }
				 while(rows.hasNext())
				 { 
					 Row rowvalue = rows.next();
					 System.out.println("col value"+colunm);
					 Cell getvalue=rowvalue.getCell(colunm);
					String finalvalue=	getvalue.getStringCellValue();
					
					if( rowvalue.getCell(colunm).getStringCellValue().equalsIgnoreCase("Purchase"))
					{
						
						Iterator <Cell> data= rowvalue.cellIterator();
						while(data.hasNext())
						{
						Cell datavalue=	data.next();
						Datavalues.add(datavalue.getStringCellValue());
						
						}
						
					}
					}
				System.out.println( "Allvalues" +Datavalues );
							
				 }
				 
				 
					
					
				 }
					 }
				 
			}
				 
				 
		 
		 
		
		 
	 
	


