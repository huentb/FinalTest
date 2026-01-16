package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

import java.io.*;

public class ExcelUtils {

    private String filePath;
    private FileInputStream fis;
    private FileOutputStream fos;
    private Workbook workbook;

    public ExcelUtils(String filePath) {
        this.filePath = filePath;
        try {
            fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Lấy dữ liệu từ cell
    public String getCellData(String sheetName, int row, int col) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row r = sheet.getRow(row);
        Cell c = r.getCell(col);
        return c.getStringCellValue();
    }

    // Ghi dữ liệu vào cell
    public void setCellData(String sheetName, int row, int col, String value) {
        try {
            Sheet sheet = workbook.getSheet(sheetName);
            Row r = sheet.getRow(row);
            if (r == null) r = sheet.createRow(row);

            Cell c = r.getCell(col);
            if (c == null) c = r.createCell(col);

            c.setCellValue(value);

            fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Lấy số dòng
    public int getRowCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        return sheet.getLastRowNum() + 1;
    }

    // Close file
    public void close() {
        try {
            workbook.close();
            fis.close();
            if (fos != null) fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
