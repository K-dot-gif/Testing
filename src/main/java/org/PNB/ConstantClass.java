package org.PNB;

import ReadFromExcel.ReadFromExcel;

public class ConstantClass {

	static ReadFromExcel datareader = new ReadFromExcel("C:\\selenium automation 1\\PNBProject\\TestData\\Book1.xlsx");

	public static String browser = datareader.getCellData(0, 0, 1);
	public static String url = datareader.getCellData(0, 1, 1);
	public static String username = datareader.getCellData(0, 2, 1);
	public static String password = datareader.getCellData(0, 3, 1);
	public static String username1 = datareader.getCellData(0, 5, 1);
	public static String ScheduleUser = datareader.getCellData(0, 7, 1);
	public static String ScheduleAuthorizer = datareader.getCellData(0, 8, 1);
	public static String ResultDetailUser = datareader.getCellData(0, 4, 1);
	public static String Auditoruser = datareader.getCellData(1, 2, 1);
	public static String ZAOuser = datareader.getCellData(0, 9, 1);
	public static String Branchuser = datareader.getCellData(5, 0, 1);
}
