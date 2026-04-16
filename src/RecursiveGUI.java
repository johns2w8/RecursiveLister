import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RecursiveGUI extends JFrame
{
    JButton startBtn, quitBtn;
    JPanel titlePanel, textPanel, buttonPanel;
    JLabel titleLbl;
    JFileChooser chooser;
    JTextArea fileTA;
    JScrollPane fileScroll;

    public RecursiveGUI()
    {
        setTitle("Recursive Lister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,600);
        setLayout(new BorderLayout());

        titlePanel = new JPanel();
        titleLbl = new JLabel("Recursive Lister");
        titleLbl.setHorizontalAlignment(JLabel.CENTER);
        titleLbl.setFont(new Font("Time New Romans", Font.BOLD, 24));
        titlePanel.add(titleLbl);
        add(titlePanel, BorderLayout.NORTH);

        textPanel = new JPanel();
        fileTA = new JTextArea(30,40);
        fileTA.setEditable(false);
        fileScroll = new JScrollPane(fileTA);
        textPanel.add(fileScroll);
        add(textPanel, BorderLayout.CENTER);

        buttonPanel = new JPanel();
        startBtn = new JButton("Start");
        quitBtn = new JButton("Quit");
        buttonPanel.add(startBtn);
        buttonPanel.add(quitBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        quitBtn.addActionListener((ActionEvent ae) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        startBtn.addActionListener((ActionEvent ae) -> {chooseDirectory();
        });

        setVisible(true);
    }

    private void chooseDirectory()
    {
        chooser = new JFileChooser();

        // restrict to directories only
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            fileTA.setText(""); // clear old results

            // get selected folder
            java.io.File selectedDir = chooser.getSelectedFile();

            // start recursion
            listFiles(selectedDir);
        }
    }

    private void listFiles(java.io.File dir)
    {
        // safety check
        if (dir == null || !dir.exists())
            return;

        java.io.File[] files = dir.listFiles();

        // IMPORTANT: listFiles can return null
        if (files == null)
            return;

        for (java.io.File file : files)
        {
            if (file.isDirectory())
            {
                fileTA.append("Directory Found: " + file.getAbsolutePath() + "\n");

                // recursive call
                listFiles(file);
            }
            else
            {
                // show file
                fileTA.append("File Found: " + file.getAbsolutePath() + "\n");
            }
        }
    }
}

public void main(String[] args)
{
    RecursiveGUI gui = new RecursiveGUI();
}