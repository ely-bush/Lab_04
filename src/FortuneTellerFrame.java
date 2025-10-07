import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class FortuneTellerFrame extends JFrame{
    public FortuneTellerFrame(){
        super("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Random random = new Random();
        setSize(400,400);
        setLayout(new BorderLayout());
        String[] fortunes = {
                "Your lucky number is an avocado.",
                "You will find a single sock today. Do not question where its mate has gone.",
                "A flamingo is a chicken that believes in itself. You, too, should believe in yourself.",
                "You will soon have a strong desire to eat cereal for dinner. Give in to it.",
                "All signs point to napping.",
                "The person sitting to your left is a secret agent. They are not.",
                "The lint in your pocket is a masterpiece.",
                "A banana peel will bring you good luck, so long as you do not slip on it.",
                "You will be visited by a squirrel in a dream. It will ask for nuts.",
                "The next time you open your refrigerator, a light will turn on.",
                "A bird will sing your favorite song, but you'll have to translate it from \"bird.\"",
                "Your future holds a significant amount of cheese."
        };

        ImageIcon icon = new ImageIcon("Fortune_Teller.png");
        Image image = icon.getImage();
        Image newImage = image.getScaledInstance(500, 500, Image.SCALE_SMOOTH);
        icon = new ImageIcon(newImage);
        JLabel topLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        JPanel topPanel = new JPanel();
        topLabel.setHorizontalTextPosition(JLabel.CENTER);
        topLabel.setVerticalTextPosition(JLabel.TOP);
        add(topPanel, BorderLayout.NORTH);
        topPanel.add(topLabel);

        JPanel middlePanel = new JPanel();
        JTextArea middleTextArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(middleTextArea);
        scrollPane.setPreferredSize(new Dimension(460, 200));
        middlePanel.add(scrollPane);
        add(middlePanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton readButton = new JButton("Read My Fortune!");
        JButton quitButton = new JButton("Quit.");
        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);

        readButton.addActionListener(e -> {
            int index = random.nextInt(fortunes.length);
            middleTextArea.append(fortunes[index] + "\n");
        });

        quitButton.addActionListener(e -> System.exit(0));
        setVisible(true);

    }
}
