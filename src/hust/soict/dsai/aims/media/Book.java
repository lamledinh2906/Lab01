package hust.soict.dsai.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private List<String> authors = new ArrayList<String>();

    public Book() {
        super(); // Gọi constructor của lớp Media
    }

    // Phương thức thêm tác giả
    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        } else {
            System.out.println("Tác giả " + authorName + " đã có trong danh sách.");
        }
    }

    // Phương thức xóa tác giả
    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
        } else {
            System.out.println("Không tìm thấy tác giả " + authorName);
        }
    }
    
    // Bạn có thể thêm Getter cho authors nếu cần
}