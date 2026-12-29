package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Dialog.ModalityType;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

import hust.soict.computerscience.aims.exception.PlayerException;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(new PlayButtonListener());
            container.add(playButton);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private void showPlayDialog() {
        Window owner = SwingUtilities.getWindowAncestor(this);
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException e) {
                System.err.println(e.getMessage());
                System.err.println(e.toString());
                e.printStackTrace();
                JOptionPane.showMessageDialog(owner, e.getMessage(), "Illegal Media Length", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        JDialog playDialog = new JDialog(owner, "Playing Media", ModalityType.APPLICATION_MODAL);
        playDialog.setLayout(new BorderLayout(10, 10));

        JTextArea infoArea = new JTextArea(buildPlayInfo());
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        infoArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        playDialog.add(new JScrollPane(infoArea), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> playDialog.dispose());
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(closeButton);
        playDialog.add(bottomPanel, BorderLayout.SOUTH);

        playDialog.setSize(400, 240);
        playDialog.setLocationRelativeTo(owner);
        playDialog.setVisible(true);
    }

    private String buildPlayInfo() {
        StringBuilder sb = new StringBuilder();
        if (media instanceof DigitalVideoDisc) {
            DigitalVideoDisc dvd = (DigitalVideoDisc) media;
            if (dvd.getLength() > 0) {
                sb.append("Playing DVD: ").append(dvd.getTitle()).append("\n");
                if (dvd.getDirector() != null && !dvd.getDirector().isEmpty()) {
                    sb.append("Director: ").append(dvd.getDirector()).append("\n");
                }
                sb.append("DVD length: ").append(dvd.getLength()).append(" minutes");
            } else {
                sb.append("ERROR: DVD \"").append(dvd.getTitle())
                  .append("\" cannot be played because its length is 0 or less.");
            }
        } else if (media instanceof CompactDisc) {
            CompactDisc cd = (CompactDisc) media;
            if (cd.getLength() > 0) {
                sb.append("Playing CD: ").append(cd.getTitle()).append("\n");
                if (cd.getArtist() != null && !cd.getArtist().isEmpty()) {
                    sb.append("Artist: ").append(cd.getArtist()).append("\n");
                }
                sb.append("CD length: ").append(cd.getLength()).append(" minutes\n\n");
                sb.append("Tracks:\n");
                for (Track track : cd.getTracks()) {
                    if (track.getLength() > 0) {
                        sb.append("- ").append(track.getTitle())
                          .append(" (").append(track.getLength()).append(" min)\n");
                    } else {
                        sb.append("- ERROR: Track \"").append(track.getTitle())
                          .append("\" cannot be played (length <= 0)\n");
                    }
                }
            } else {
                sb.append("ERROR: CD \"").append(cd.getTitle())
                  .append("\" cannot be played because its length is 0 or less.");
            }
        } else {
            sb.append("Playing: ").append(media.getTitle());
        }
        return sb.toString();
    }

    private class PlayButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showPlayDialog();
        }
    }
}
