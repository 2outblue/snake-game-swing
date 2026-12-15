package app.event_listeners.menu_events;

import app.GameManager;
import app.ScoreManager;
import app.SoundManager;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BackToMenuListener implements ActionListener {


    @Override
    public void actionPerformed(ActionEvent e) {
        ScoreManager.getInstance().saveScore();
        SoundManager.getInstance().playButtonClick();
        GameManager.getInstance().restart();
    }
}
