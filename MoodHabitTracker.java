import javax.swing.*;
import java.awt.*;

public class MoodHabitTracker extends JFrame {
    JComboBox<String> moodCombo;
    JCheckBox cbExercise, cbReading;
    JTextArea logArea;

    public MoodHabitTracker() {
        setTitle("Daily Mood & Habit Tracker");
        setLayout(new FlowLayout());

        moodCombo = new JComboBox<>(new String[] { "Happy", "Sad", "Neutral" });
        cbExercise = new JCheckBox("Exercised");
        cbReading = new JCheckBox("Read Today");
        JButton btnLog = new JButton("Log Today");
        logArea = new JTextArea(10, 30);

        add(new JLabel("Mood:"));
        add(moodCombo);
        add(cbExercise);
        add(cbReading);
        add(btnLog);
        add(new JScrollPane(logArea));

        btnLog.addActionListener(e -> {
            String log = "Mood: " + moodCombo.getSelectedItem() +
                    ", Exercised: " + cbExercise.isSelected() +
                    ", Read: " + cbReading.isSelected() + "\n";
            logArea.append(log);
        });

        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MoodHabitTracker();
    }
}
