package utils.fileTools;

public class ExcelObject {
    String pathDirectory;
    String sheetName;
    Integer initialRowNumberRange;
    Integer finalRowNumberRange;
    Integer numberCol;


    public ExcelObject(String pathDirectory, String sheetName, Integer initialRowNumberRange, Integer finalRowNumberRange, Integer numberCol) {
        this.pathDirectory = pathDirectory;
        this.sheetName = sheetName;
        this.initialRowNumberRange = initialRowNumberRange;
        this.finalRowNumberRange = finalRowNumberRange;
        this.numberCol = numberCol;
    }

}
