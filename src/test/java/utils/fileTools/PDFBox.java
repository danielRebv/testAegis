package utils.fileTools;


import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions;

import java.io.File;

public class PDFBox {

    public static boolean validarTextoPDF(String rutaPDF, String textoEsperado) {
        try (PDDocument document = Loader.loadPDF(new File(rutaPDF))) {

            PDFTextStripper stripper = new PDFTextStripper();
            String texto = stripper.getText(document);

            return texto.contains(textoEsperado);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static File rutaUltimoArchivoDescargado(String rutaDescargas) {

        File carpeta = new File(rutaDescargas);

        File[] archivos = carpeta.listFiles();
        if (archivos == null || archivos.length == 0) {
            return null;
        }

        File ultimoArchivo = archivos[0];

        for (File archivo : archivos) {
            if (archivo.lastModified() > ultimoArchivo.lastModified()) {
                ultimoArchivo = archivo;
            }
        }

        return ultimoArchivo;
    }

    public static File esperarUltimoArchivoPDF(String rutaDescargas) {

        File carpeta = new File(rutaDescargas);

        long timeoutMs = 30_000;
        long pollingMs = 500;
        long inicio = System.currentTimeMillis();

        File ultimoPdf = null;

        while (System.currentTimeMillis() - inicio < timeoutMs) {

            File[] archivos = carpeta.listFiles();

            if (archivos != null && archivos.length > 0) {

                for (File archivo : archivos) {
                    String nombre = archivo.getName();

                    if (nombre.endsWith(".pdf")
                            && !nombre.endsWith(".crdownload")
                            && archivo.length() > 0) {

                        if (ultimoPdf == null
                                || archivo.lastModified() > ultimoPdf.lastModified()) {

                            ultimoPdf = archivo;
                        }
                    }
                }

                if (ultimoPdf != null) {
                    return ultimoPdf;
                }
            }

            try {
                Thread.sleep(pollingMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                Assertions.fail("La espera del archivo PDF fue interrumpida.");
            }
        }

        Assertions.fail("No se encontró un PDF descargado en " + timeoutMs + " ms");
        return null;
    }




}
