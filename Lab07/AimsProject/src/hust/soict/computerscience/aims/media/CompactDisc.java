package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.Iterator;

import hust.soict.computerscience.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc() {
        super();
    }

    public CompactDisc(String title, String category, String artist, float cost) {
        super(category, title, cost);
        this.artist = artist;
    }

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(director, category, title, cost);
        this.artist = artist;
    }

    public CompactDisc(int id, String title, String category, String artist, String director, float cost) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
            System.out.println("Track \"" + track.getTitle() + "\" has been added to CD.");
        } else {
            System.out.println("Track \"" + track.getTitle() + "\" is already in the CD.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track \"" + track.getTitle() + "\" has been removed from CD.");
        } else {
            System.out.println("Track \"" + track.getTitle() + "\" does not exist in the CD.");
        }
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }
    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing CD: " + this.getTitle());
            System.out.println("CD length: " + this.getLength());
            Iterator<Track> iter = tracks.iterator();
            Track nextTrack;
            while (iter.hasNext()) {
                nextTrack = iter.next();
                try {
                    nextTrack.play();
                } catch (PlayerException e) {
                    System.err.println(e.getMessage());
                    throw e;
                }
            }
        } else {
            String message = "ERROR: CD length is non-positive! (" + this.getTitle() + ")";
            System.err.println(message);
            throw new PlayerException(message);
        }
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CD - ").append(this.getTitle())
          .append(" - ").append(this.getCategory())
          .append(" - ").append(this.getArtist())
          .append(" - ").append(this.getDirector())
          .append(" - ").append(this.getLength())
          .append(": ").append(this.getCost()).append(" $");
        if (!tracks.isEmpty()) {
            sb.append("\n\tTracks:");
            for (Track track : tracks) {
                sb.append("\n\t\t- ").append(track.getTitle()).append(" (").append(track.getLength()).append(")");
            }
        }
        return sb.toString();
    }
}