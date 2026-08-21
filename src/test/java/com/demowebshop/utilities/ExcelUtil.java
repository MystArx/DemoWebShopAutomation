package com.demowebshop.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static final String FILE_PATH =
            "src/test/resources/testdata/DemoWebShop_TestData.xlsx";

    public static Map<String, String> getTestData(
            String sheetName,
            String testCaseId) {

        Map<String, String> data = new HashMap<>();

        try (FileInputStream fis =
                     new FileInputStream(FILE_PATH);
             Workbook workbook =
                     new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException(
                        "Sheet not found: " + sheetName
                );
            }

            Row headerRow = sheet.getRow(0);

            DataFormatter formatter =
                    new DataFormatter();

            int testCaseColumn = -1;

            for (Cell cell : headerRow) {

                String header =
                        formatter.formatCellValue(cell);

                if (header.equalsIgnoreCase("TestCaseID")) {
                    testCaseColumn = cell.getColumnIndex();
                    break;
                }
            }

            if (testCaseColumn == -1) {
                throw new RuntimeException(
                        "TestCaseID column not found in "
                        + sheetName
                );
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String currentTestCaseId =
                        formatter.formatCellValue(
                                row.getCell(testCaseColumn)
                        );

                if (currentTestCaseId.equalsIgnoreCase(
                        testCaseId)) {

                    for (Cell cell : headerRow) {

                        String header =
                                formatter.formatCellValue(cell);

                        String value =
                                formatter.formatCellValue(
                                        row.getCell(
                                                cell.getColumnIndex()
                                        )
                                );

                        data.put(header, value);
                    }

                    return data;
                }
            }

            throw new RuntimeException(
                    "Test case not found: " + testCaseId
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to read Excel file",
                    e
            );
        }
    }
}
