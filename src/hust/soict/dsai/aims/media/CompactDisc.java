package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    // Constructor
    public CompactDisc(int id, String title, String category, float cost, int length, String director, String artist) {
        super(id, title, category, cost, length, director);
        this.artist = artist;
    }

    public String getArtist() { return artist; }

    // Thêm track (Kiểm tra trùng lặp - Mục 5.3)
    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("Track này đã tồn tại trong CD.");
        } else {
            tracks.add(track);
            System.out.println("Đã thêm track: " + track.getTitle());
        }
    }

    // Xóa track
    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Đã xóa track: " + track.getTitle());
        } else {
            System.out.println("Track không tồn tại trong CD.");
        }
    }

    // Tính tổng độ dài của CD (Yêu cầu mục 5.3)
    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    // Phát toàn bộ CD (Yêu cầu mục 6)
    @Override
    public void play() {
        System.out.println("CD Artist: " + this.artist);
        System.out.println("CD Title: " + this.getTitle());
        System.out.println("Total length: " + this.getLength());
        
        // Duyệt qua từng track và gọi hàm play của track đó
        for (Track track : tracks) {
            track.play();
        }
    }
}