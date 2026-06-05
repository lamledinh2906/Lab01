package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

public class DigitalVideoDisc extends Media implements Playable {
    private String director;
    private int length; // in minutes

    public DigitalVideoDisc(String title) {
        super(title, "DVD", 0f);
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        super(title, category, cost);
    }

    public DigitalVideoDisc(String title, String category, String director, float cost) {
        super(title, category, cost);
        this.director = director;
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, cost);
        this.director = director;
        this.length = length;
    }

    public String getDirector() { return director; }
    public int getLength() { return length; }

    public void setDirector(String director) { this.director = director; }
    public void setLength(int length) { this.length = length; }

    @Override
    public void play() throws PlayerException {
        if (this.length > 0) {
            System.out.println("Playing DVD: " + getTitle());
            System.out.println("DVD length: " + this.length);
        } else {
            System.err.println("ERROR: DVD \"" + getTitle() + "\" length is non-positive!");
            throw new PlayerException("ERROR: DVD length is non-positive!");
        }
    }

    @Override
    public String toString() {
        return "DigitalVideoDisc [title=" + getTitle() + ", category=" + getCategory()
                + ", director=" + director + ", length=" + length + ", cost=" + getCost() + "]";
    }
}
