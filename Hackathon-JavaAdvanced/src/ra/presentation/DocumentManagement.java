
package ra.presentation;

import ra.business.DocumentBusiness;
import ra.entity.Document;

import java.util.Scanner;

public class DocumentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DocumentBusiness db = DocumentBusiness.getInstance();

        while (true) {
            System.out.println("""
                    \n================= QUẢN LÝ TÀI LIỆU SỐ =================
                    1. Hiển thị danh sách toàn bộ tài liệu
                    2. Thêm mới tài liệu
                    3. Cập nhật thông tin tài liệu theo mã tài liệu
                    4. Xoá tài liệu theo mã tài liệu
                    5. Tìm kiếm tài liệu theo tên
                    6. Lọc danh sách tài liệu phổ biến (Lượt tải >= 1000)
                    7. Sắp xếp danh sách tài liệu giảm dần theo lượt tải
                    8. Thoát
                    Lựa chọn của bạn: 
                    """);

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    db.displayList();
                    break;
                case 2:
                    while (true) {
                        Document doc = new Document();
                        doc.inputData(sc);
                        db.addDocument(doc);

                        System.out.print("Tiếp tục? (y/n): ");
                        if (!sc.nextLine().equalsIgnoreCase("y")) break;
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID: ");
                    db.updateDocument(sc.nextLine(), sc);
                    break;
                case 4:
                    System.out.print("Nhập ID: ");
                    db.deleteDocument(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nhập tên: ");
                    db.searchByName(sc.nextLine());
                    break;
                case 6:
                    db.filterByDownloads();
                    break;
                case 7:
                    db.sortByDownloads();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Lựa chọn khong hợp lệ!");
            }
        }
    }
}
