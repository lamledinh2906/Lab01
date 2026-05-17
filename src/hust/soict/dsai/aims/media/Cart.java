package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;

public class Cart {
    // 1. Đổi từ mảng sang ArrayList
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    // 2. Phương thức thêm Media vào giỏ (Dùng cho cả Book, CD, DVD)
    public void addMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            System.out.println("Sản phẩm " + media.getTitle() + " đã có trong giỏ hàng.");
        } else {
            itemsOrdered.add(media);
            System.out.println("Đã thêm " + media.getTitle() + " vào giỏ hàng.");
        }
    }

    // 3. Phương thức xóa Media khỏi giỏ
    public void removeMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("Đã xóa " + media.getTitle() + " khỏi giỏ hàng.");
        } else {
            System.out.println("Không tìm thấy sản phẩm trong giỏ hàng.");
        }
    }

    // 4. Tính tổng tiền
    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    // 5. In danh sách giỏ hàng (để debug hoặc dùng cho menu sau này)
    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (Media m : itemsOrdered) {
            System.out.println(m.toString()); // Chúng ta sẽ ghi đè toString sau
        }
        System.out.println("Total cost: " + totalCost());
        System.out.println("***************************************************");
    }
}