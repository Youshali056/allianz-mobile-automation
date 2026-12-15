package utils;

import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;

public class ExcelUtility {

    public static Object[][] getExcelData(
            String filePath,
            String sheetName) {

        File excelFile = new File(filePath);

        if (!excelFile.exists()) {
            throw new RuntimeException(
                    "Excel file not found: "
                            + excelFile.getAbsolutePath()
            );
        }

        try (FileInputStream file =
                     new FileInputStream(excelFile);
             Workbook workbook =
                     WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException(
                        "Sheet not found: " + sheetName
                );
            }

            int headerRowIndex = 0;
            Row headerRow = sheet.getRow(headerRowIndex);

            if (headerRow == null) {
                throw new RuntimeException(
                        "Excel header row is empty."
                );
            }

            int columns = headerRow.getLastCellNum();

            if (columns <= 0) {
                throw new RuntimeException(
                        "No columns found in Excel."
                );
            }

            int lastRow = sheet.getLastRowNum();

            if (lastRow < 1) {
                throw new RuntimeException(
                        "No test data rows found in Excel."
                );
            }

            DataFormatter formatter = new DataFormatter();

            Object[][] data = new Object[lastRow][columns];

            for (int i = 1; i <= lastRow; i++) {

                Row row = sheet.getRow(i);

                for (int j = 0; j < columns; j++) {

                    if (row == null) {
                        data[i - 1][j] = "";
                        continue;
                    }

                    Cell cell = row.getCell(
                            j,
                            Row.MissingCellPolicy.RETURN_BLANK_AS_NULL
                    );

                    data[i - 1][j] =
                            cell == null
                                    ? ""
                                    : formatter.formatCellValue(cell).trim();
                }
            }

            System.out.println(
                    "Excel file loaded successfully: "
                            + excelFile.getAbsolutePath()
            );

            System.out.println("Sheet: " + sheetName);
            System.out.println("Data rows: " + data.length);
            System.out.println("Columns: " + columns);

            return data;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read Excel data: "
                            + excelFile.getAbsolutePath()
                            + ", Sheet: " + sheetName
                            + ". Reason: " + e.getMessage(),
                    e
            );
        }
    }
}