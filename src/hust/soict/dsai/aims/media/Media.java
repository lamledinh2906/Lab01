package hust.soict.dsai.aims.media;

import java.util.Comparator;

import java.util.Comparator;
import hust.soict.dsai.aims.media.MediaComparatorByCostTitle;
import hust.soict.dsai.aims.media.MediaComparatorByTitleCost;

public abstract class Media {
    private int id;
    private String title;
    private String category;
    private float cost;
    
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    // Constructor không tham số (để các lớp con kế thừa dễ dàng)
    public Media() {
    }

    // Constructor đầy đủ tham số
    public Media(int id, String title, String category, float cost) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    // Getter và Setter (Dùng Eclipse tự tạo cho nhanh hoặc copy dưới đây)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public float getCost() { return cost; }
    public void setCost(float cost) { this.cost = cost; }

    // Ghi đè equals để so sánh 2 Media theo tiêu đề (Yêu cầu mục 10)
    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Media)) {
            return false;
        }
        Media other = (Media) obj;
        return this.title.equalsIgnoreCase(other.title);
    }
}