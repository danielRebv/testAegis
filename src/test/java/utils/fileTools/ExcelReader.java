package utils.fileTools;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExcelReader {

    public static String getCellAsString(Cell cell, FormulaEvaluator evaluator, DataFormatter formatter) {
        if (cell == null) return null;

        CellType type = cell.getCellType();
        if (type == CellType.FORMULA) {
            type = evaluator.evaluateFormulaCell(cell);
        }

        return formatter.formatCellValue(cell, evaluator);
    }

    public static String readCell(Path xlsxPath, String sheetName, int rowIndex, int colIndex) throws Exception {
        try (FileInputStream fis = new FileInputStream(xlsxPath.toFile());
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) throw new IllegalArgumentException("No existe la hoja: " + sheetName);

            Row row = sheet.getRow(rowIndex);
            if (row == null) return null;

            Cell cell = row.getCell(colIndex);
            if (cell == null) return null;

            FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();
            DataFormatter formatter = new DataFormatter();

            return getCellAsString(cell, evaluator, formatter);
        }
    }


    public static String readMergedCell(Path filePath, String sheetName, int rowIndex, int colIndex) {
        try (Workbook workbook = WorkbookFactory.create(filePath.toFile())) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) return "[ERROR: hoja no encontrada]";

            int r = rowIndex - 1;
            int c = colIndex - 1;

            for (int i = 0; i < sheet.getNumMergedRegions(); i++) {
                CellRangeAddress region = sheet.getMergedRegion(i);

                if (region.isInRange(r, c)) {
                    Row topRow = sheet.getRow(region.getFirstRow());
                    Cell topCell = topRow.getCell(region.getFirstColumn());

                    return extractCellValue(workbook, topCell);
                }
            }

            Row row = sheet.getRow(r);
            if (row == null) return "";

            Cell cell = row.getCell(c);
            if (cell == null) return "";

            return extractCellValue(workbook, cell);

        } catch (Exception e) {
            throw new RuntimeException("Error"+ e.getMessage());
        }
    }


    private static String extractCellValue(Workbook workbook, Cell cell) {
        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                DataFormatter formatter = new DataFormatter();
                return formatter.formatCellValue(cell);

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            case FORMULA:
                FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
                CellValue value = evaluator.evaluate(cell);

                switch (value.getCellType()) {
                    case STRING:
                        return value.getStringValue();
                    case NUMERIC:
                        return String.valueOf(value.getNumberValue());
                    case BOOLEAN:
                        return String.valueOf(value.getBooleanValue());
                    default:
                        return "";
                }

            case BLANK:
            default:
                return "";
        }
    }

    public static List<String> listSheets(Path filePath) {
        List<String> sheetNames = new ArrayList<>();

        try (Workbook workbook = WorkbookFactory.create(filePath.toFile())) {
            int numberOfSheets = workbook.getNumberOfSheets();

            for (int i = 0; i < numberOfSheets; i++) {
                String name = workbook.getSheetName(i);
                sheetNames.add(name);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error leyendo el archivo Excel: " + e.getMessage());
        }

        return sheetNames;
    }

    public static List<String> getMultiContentMergedCellExcel(String pathDirectory, String sheetName, int initialRowNumberRange, int finalRowNumberRange, int numberCol){
        List<String> multiContentList = new ArrayList<>();
        int row = initialRowNumberRange;
        while (row <= finalRowNumberRange){
            String cellContent = ExcelReader.readMergedCell(
                    Path.of(pathDirectory), sheetName, row, numberCol);
            multiContentList.add(cellContent);
            row++;
        }
        return multiContentList;
    }

    public static List<String> getMultiContentMergedCellExcel(ExcelObject excelObject){
        List<String> multiContentList = new ArrayList<>();
        int row = excelObject.initialRowNumberRange;
        while (row <= excelObject.finalRowNumberRange){
            String cellContent = ExcelReader.readMergedCell(
                    Path.of(excelObject.pathDirectory), excelObject.sheetName, row, excelObject.numberCol);
            multiContentList.add(cellContent);
            row++;
        }
        return multiContentList;
    }

    public static void validateContentInExcel(ExcelObject excelObject, String text){
        List<String> excelContent = ExcelReader.getMultiContentMergedCellExcel(excelObject);
        boolean hasText = false;
        for (int i = 0; i < excelContent.size(); i++){
            if(excelContent.get(i).equalsIgnoreCase(text)) {
                hasText = true;
                break;
            }
        }
        assertTrue(hasText, "No se visualiza contenido en excel");
    }

    public static File esperarUltimoArchivoCsv(String rutaDescargas) throws Exception {

        File carpeta = new File(rutaDescargas);

        long timeoutMs = 30_000;
        long pollingMs = 500;
        long inicio = System.currentTimeMillis();

        File ultimoCsv = null;

        while (System.currentTimeMillis() - inicio < timeoutMs) {

            File[] archivos = carpeta.listFiles();

            if (archivos != null && archivos.length > 0) {

                // Buscar el CSV más reciente y válido
                for (File archivo : archivos) {
                    String nombre = archivo.getName();

                    if (nombre.endsWith(".csv")
                            && !nombre.endsWith(".crdownload")
                            && archivo.length() > 0) {

                        if (ultimoCsv == null
                                || archivo.lastModified() > ultimoCsv.lastModified()) {
                            ultimoCsv = archivo;
                        }
                    }
                }

                if (ultimoCsv != null) {
                    return ultimoCsv;
                }
            }
            Thread.sleep(pollingMs);
        }

        throw new Exception("No se encontró un CSV descargado en " + timeoutMs + " ms");
    }

}
