package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;

    /**
     * Constructor to load Excel file and sheet
     * @param filePath path to Excel file
     * @param sheetName name of sheet
     */
    public ExcelUtils(String filePath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' does not exist in " + filePath);
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load Excel file: " + filePath);
        }
    }

    /**
     * Get number of rows in sheet
     */
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    /**
     * Get number of columns in sheet (based on first row)
     */
    public int getColumnCount() {
        return sheet.getRow(0).getPhysicalNumberOfCells();
    }

    /**
     * Get cell data as String
     * @param rowNum zero-based row index
     * @param colNum zero-based column index
     */
    public String getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        if (row == null) return "";
        Cell cell = row.getCell(colNum);
        if (cell == null) return "";

        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    /**
     * Get data by column name (first row should be headers)
     */
    public String getCellData(int rowNum, String colName) {
        Row headerRow = sheet.getRow(0);
        int colNum = -1;
        for (Cell cell : headerRow) {
            if (cell.getStringCellValue().trim().equalsIgnoreCase(colName.trim())) {
                colNum = cell.getColumnIndex();
                break;
            }
        }
        if (colNum == -1) {
            throw new RuntimeException("Column '" + colName + "' not found");
        }
        return getCellData(rowNum, colNum);
    }

    /**
     * Close workbook
     */
    public void closeWorkbook() {
        try {
            if (workbook != null) workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Example: iterate through all rows and columns
     */
    public void printAllData() {
        Iterator<Row> rowIterator = sheet.iterator();
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            for (Cell cell : row) {
                DataFormatter formatter = new DataFormatter();
                System.out.print(formatter.formatCellValue(cell) + "\t");
            }
            System.out.println();
        }
    }
}


