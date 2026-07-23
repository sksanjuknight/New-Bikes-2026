package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelWriter {
    // filePath = where to save, sheetName = tab name, data = rows
    public static void writeData(String filePath, String sheetName, List<List<String>> data) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(sheetName);

        int rowCount = 0;
        for (List<String> rowData : data) {
            Row row = sheet.createRow(rowCount++);
            int colCount = 0;
            for (String cellData : rowData) {
                Cell cell = row.createCell(colCount++);
                cell.setCellValue(cellData);
            }
        }

        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        fos.close();
        workbook.close();
    }
}
