package Abstracción;

import java.util.ArrayList;

public class AbstractaDocument {
    public static void main(String[] args) {

        // 9. Crea una clase abstracta Document con el método print().
        //  Luego crea PDFDocument y WordDocument, cada una con su forma de imprimir.

        ArrayList<Document> documento = new ArrayList<>();
        documento.add(new PDFDocument());
        documento.add(new WordDocument());

        documento.forEach(documentos -> documentos.print());

    }

    public abstract static class Document {
        public abstract void print();
    }

    public static class PDFDocument extends Document {
        public void print() {
            System.out.println("Imprimiendo un archivo pdf ");
        }
    }

    public static class WordDocument extends Document {
        public void print() {
            System.out.println("Imprimiendo un archivo word ");
        }
    }

}
