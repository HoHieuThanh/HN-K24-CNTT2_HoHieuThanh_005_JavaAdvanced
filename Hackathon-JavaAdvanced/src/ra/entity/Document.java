package ra.entity;

import java.util.Scanner;

public class Document {
    private String documentId;
    private String documentName;
    private double fileSize;
    private int downloads;

    public Document() {}

    public Document(String documentId, String documentName, double fileSize, int downloads) {
        this.documentId = documentId;
        this.documentName = documentName;
        this.fileSize = fileSize;
        this.downloads = downloads;
    }

    public String getDocumentId() {
        return documentId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public double getFileSize() {
        return fileSize;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    public void inputData(Scanner sc) {
        System.out.print("Nhập mã tài liệu: ");
        this.documentId = sc.nextLine();

        System.out.print("Nhập tên tài liệu: ");
        this.documentName = sc.nextLine();

        while (true) {
            try {
                System.out.print("Nhập dung lượng (>0): ");
                this.fileSize = Double.parseDouble(sc.nextLine());
                if (fileSize > 0) break;
            } catch (Exception ignored) {}
            System.out.println("Dung lượng không hợp lệ!");
        }

        while (true) {
            try {
                System.out.print("Nhập lượt tải (>=0): ");
                this.downloads = Integer.parseInt(sc.nextLine());
                if (downloads >= 0) break;
            } catch (Exception ignored) {}
            System.out.println("Lượt tải không hợp lệ!");
        }
    }

    public void displayData() {
        System.out.printf("| %-10s | %-20s | %-10.2f | %-10d |\n",
                documentId, documentName, fileSize, downloads);
        System.out.println("===============================================================");
    }
}
