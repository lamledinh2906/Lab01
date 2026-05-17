package hust.soict.dsai.aims.store;
import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    // Thêm sản phẩm vào cửa hàng
    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("Đã thêm " + media.getTitle() + " vào kho.");
        } else {
            System.out.println("Sản phẩm đã tồn tại trong kho.");
        }
    }

    // Xóa sản phẩm khỏi cửa hàng
    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("Đã xóa " + media.getTitle() + " khỏi kho.");
        } else {
            System.out.println("Sản phẩm không có trong kho.");
        }
    }
    
    // Getter để Menu có thể lấy danh sách sản phẩm in ra màn hình
    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }
}