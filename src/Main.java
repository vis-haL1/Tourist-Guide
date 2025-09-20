import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import States.*;

public class Main {

    private static JFrame frame;
    private static JPanel currentPanel;

    public static void main(String[] args) {
        frame = new JFrame("Tourism Info");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1550, 890);
        frame.setLayout(new BorderLayout());

        currentPanel = createMainPanel();
        frame.add(currentPanel, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    public static JPanel createMainPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 245)); // light gray background

        JLabel titleLabel = new JLabel("Tourism Info");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 96));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBounds(0, 0, 1500, 150);
        titleLabel.setForeground(new Color(30, 144, 255)); // blue
        panel.add(titleLabel);

        JLabel dropdownLabel = new JLabel("Select State:");
        dropdownLabel.setFont(new Font("Arial", Font.BOLD, 46));
        dropdownLabel.setHorizontalAlignment(JLabel.CENTER);
        dropdownLabel.setBounds(0, 300, 1500, 60);
        panel.add(dropdownLabel);

        JComboBox<String> destinationComboBox = new JComboBox<>(getStates().toArray(new String[0]));
        destinationComboBox.setBounds(600, 400, 300, 60);
        destinationComboBox.setBackground(Color.WHITE);
        destinationComboBox.setFont(new Font("Arial", Font.PLAIN, 28));
        panel.add(destinationComboBox);

        JButton submitButton = new JButton("NEXT");
        submitButton.setBounds(690, 500, 100, 50);
        submitButton.setBackground(new Color(30, 144, 255));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(submitButton);

        submitButton.addActionListener(e -> {
            String selectedState = (String) destinationComboBox.getSelectedItem();
            if (selectedState.equals("--Select State--")) {
                JOptionPane.showMessageDialog(frame, "Please select a state.", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                showStatePanel(selectedState);
            }
        });

        return panel;
    }

    public static List<String> getStates() {
        List<String> destinations = new ArrayList<>();
        destinations.add("--Select State--");
        destinations.add("Maharashtra");
        destinations.add("Goa");
        destinations.add("Andaman Nicobar Island");
        destinations.add("Gujarat");
        destinations.add("Jammu and Kashmir");
        destinations.add("Himachal Pradesh");
        destinations.add("Karnataka");
        return destinations;
    }

    public static void showStatePanel(String selectedState) {
        frame.remove(currentPanel);
        JPanel newStatePanel = createStatePanel(selectedState);
        frame.add(newStatePanel, BorderLayout.CENTER);
        currentPanel = newStatePanel;
        frame.repaint();
        frame.revalidate();
    }

    public static JPanel createStatePanel(String selectedState) {
        JPanel statePanel = new JPanel(null);
        statePanel.setBackground(new Color(245, 245, 245)); // light gray

        JLabel stateLabel = new JLabel(selectedState);
        stateLabel.setFont(new Font("Arial", Font.BOLD, 96));
        stateLabel.setBounds(0, 0, 1500, 150);
        stateLabel.setHorizontalAlignment(JLabel.CENTER);
        stateLabel.setForeground(new Color(255, 69, 0)); // orange-red
        statePanel.add(stateLabel);

        // Select City label
        JLabel districtLabel = new JLabel("Select City:");
        districtLabel.setFont(new Font("Arial", Font.BOLD, 35));
        districtLabel.setBounds(0, 200, 1500, 50);
        districtLabel.setHorizontalAlignment(JLabel.CENTER);
        statePanel.add(districtLabel);

        // District options
        String[] districtOptions = {"Select District"};
        if (selectedState.equals("Maharashtra")) districtOptions = prependDefault(new Maharashtra().district);
        else if (selectedState.equals("Andaman Nicobar Island")) districtOptions = prependDefault(new Andaman_Nicobar_island().district);
        else if (selectedState.equals("Goa")) districtOptions = prependDefault(new Goa().district);
        else if (selectedState.equals("Gujarat")) districtOptions = prependDefault(new Gujarat().district);
        else if (selectedState.equals("Himachal Pradesh")) districtOptions = prependDefault(new Himachal_Pradesh().district);
        else if (selectedState.equals("Jammu and Kashmir")) districtOptions = prependDefault(new Jammu_and_Kashmir().district);
        else if (selectedState.equals("Karnataka")) districtOptions = prependDefault(new Karnataka().district);

        JComboBox<String> districtDropdown = new JComboBox<>(districtOptions);
        districtDropdown.setBounds(650, 270, 200, 35);
        districtDropdown.setBackground(Color.WHITE);
        districtDropdown.setFont(new Font("Arial", Font.PLAIN, 20));
        statePanel.add(districtDropdown);

        // Buttons centered
        JButton nextButton = new JButton("Next");
        nextButton.setBounds(600, 330, 100, 35);
        nextButton.setBackground(new Color(50, 205, 50));
        nextButton.setForeground(Color.WHITE);
        statePanel.add(nextButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(710, 330, 100, 35);
        backButton.setBackground(new Color(220, 20, 60));
        backButton.setForeground(Color.WHITE);
        statePanel.add(backButton);

        // Panel for database info
        JTextArea infoArea = new JTextArea();
        infoArea.setBounds(400, 400, 700, 300);
        infoArea.setBackground(new Color(224, 255, 255)); // light cyan for info
        infoArea.setFont(new Font("Arial", Font.BOLD, 24)); // larger font
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setEditable(false);
        statePanel.add(infoArea);

        nextButton.addActionListener(e -> {
            String selectedDistrict = (String) districtDropdown.getSelectedItem();
            if (selectedDistrict.equals("Select District")) {
                JOptionPane.showMessageDialog(frame, "Please select a district!", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                if (selectedState.equals("Goa")) new Goa(frame, districtDropdown).actionPerformed(null);
                else if (selectedState.equals("Maharashtra")) new Maharashtra(frame, districtDropdown).actionPerformed(null);
                else if (selectedState.equals("Andaman Nicobar Island")) new Andaman_Nicobar_island(frame, districtDropdown).actionPerformed(null);
                else if (selectedState.equals("Karnataka")) new Karnataka(frame, districtDropdown).actionPerformed(null);
                else if (selectedState.equals("Himachal Pradesh")) new Himachal_Pradesh(frame, districtDropdown).actionPerformed(null);
                else if (selectedState.equals("Jammu and Kashmir")) new Jammu_and_Kashmir(frame, districtDropdown).actionPerformed(null);
                else if (selectedState.equals("Gujarat")) new Gujarat(frame, districtDropdown).actionPerformed(null);
            }
        });

        backButton.addActionListener(e -> showMainPanel());

        return statePanel;
    }

    private static String[] prependDefault(String[] arr) {
        String[] result = new String[arr.length + 1];
        result[0] = "Select District";
        System.arraycopy(arr, 0, result, 1, arr.length);
        return result;
    }

    public static void showMainPanel() {
        frame.remove(currentPanel);
        JPanel mainPanel = createMainPanel();
        frame.add(mainPanel, BorderLayout.CENTER);
        currentPanel = mainPanel;
        frame.repaint();
        frame.revalidate();
    }
}
