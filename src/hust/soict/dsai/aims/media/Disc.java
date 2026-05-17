package hust.soict.dsai.aims.media;

public class DigitalVideoDisc extends Disc {
    
    // Constructor đơn giản nhất
    public DigitalVideoDisc(String title) {
        this.setTitle(title);
    }

    // Constructor đầy đủ (Ví dụ)
    public DigitalVideoDisc(int id, String title, String category, float cost, int length, String director) {
        super(id, title, category, cost, length, director);
    }
}