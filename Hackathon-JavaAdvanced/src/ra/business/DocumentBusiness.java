package ra.business;

import ra.entity.Document;

import java.util.*;
import java.util.stream.Collectors;

public class DocumentBusiness {
    private static DocumentBusiness instance;
    private List<Document> documents;

    private DocumentBusiness() {
        documents = new ArrayList<>();
    }

    public static DocumentBusiness getInstance() {
        if (instance == null) {
            instance = new DocumentBusiness();
        }
        return instance;
    }

    // 1. Hiển thị
    public void displayList() {
        if (documents.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.println("===============================================================");
        System.out.printf("| %-10s | %-20s | %-10s | %-10s |\n",
                "Mã", "Tên", "Dung lượng", "Lượt tải");
        System.out.println("===============================================================");

        documents.forEach(Document::displayData);
    }

    // 2. Thêm
    public void addDocument(Document doc) {
        boolean exists = documents.stream()
                .anyMatch(d -> d.getDocumentId().equals(doc.getDocumentId()));
        if (exists) {
            System.out.println("Mã tài liệu đã tồn tại!");
            return;
        }
        documents.add(doc);
        System.out.println("Thêm thành công!");
    }

    // 3. Sửa
    public void updateDocument(String id, Scanner sc) {
        Optional<Document> opt = documents.stream()
                .filter(d -> d.getDocumentId().equals(id))
                .findFirst();
        if (!opt.isPresent()) {
            System.out.println("Mã tài liệu không tồn tại");
            return;
        }
        Document doc = opt.get();
        System.out.println("1. Sửa tên");
        System.out.println("2. Sửa dung lượng");
        System.out.println("3. Sửa lượt tải");
        int choice = Integer.parseInt(sc.nextLine());
        switch (choice) {
            case 1:
                System.out.print("Tên mới: ");
                doc.setDocumentName(sc.nextLine());
                break;
            case 2:
                System.out.print("Dung lượng mới: ");
                doc.setFileSize(Double.parseDouble(sc.nextLine()));
                break;
            case 3:
                System.out.print("Lượt tải mới: ");
                doc.setDownloads(Integer.parseInt(sc.nextLine()));
                break;
        }
        System.out.println("Cập nhật thành công!");
    }

    // 4. Xóa
    public void deleteDocument(String id) {
        int before = documents.size();
        documents.removeIf(d -> d.getDocumentId().equals(id));
        if (before == documents.size()) {
            System.out.println("Mã tài liệu không tồn tại");
        } else {
            System.out.println("Xóa thành công!");
        }
    }

    // 5. Tìm kiếm
    public void searchByName(String keyword) {
        List<Document> result = documents.stream()
                .filter(d -> d.getDocumentName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy!");
            return;
        }
        result.forEach(Document::displayData);
    }

    // 6. Lọc
    public void filterByDownloads() {
        List<Document> result = documents.stream()
                .filter(d -> d.getDownloads() >= 1000)
                .collect(Collectors.toList());

        result.forEach(Document::displayData);
    }

    // 7. Sắp xếp
    public void sortByDownloads() {
        documents.stream()
                .sorted((a, b) -> b.getDownloads() - a.getDownloads())
                .forEach(Document::displayData);
    }
}
