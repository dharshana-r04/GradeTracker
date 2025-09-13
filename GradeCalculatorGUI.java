import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GradeCalculatorGUI extends JFrame {

    private List<Student> students = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable studentTable;
    private JPanel statsPanel = new JPanel();
    private JTextField nameField = new JTextField(10);
    private JTextField scoreField = new JTextField(5);

    public GradeCalculatorGUI() {
        setTitle("Grade Tracker - Colorful List View");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top Panel → Add Student
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Name:"));
        topPanel.add(nameField);
        topPanel.add(new JLabel("Score:"));
        topPanel.add(scoreField);
        JButton addButton = new JButton("Add Student");
        topPanel.add(addButton);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel → JTable for students
        String[] columns = {"Name", "Score", "Grade"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only
            }
        };
        studentTable = new JTable(tableModel);

        // Renderer for row coloring
        studentTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table,
                                                           Object value, boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                int score = (int) table.getValueAt(row, 1);
                if (score < 60) { // failing row
                    c.setBackground(new Color(255, 102, 102)); // light red
                } else { // pastel background
                    c.setBackground(new Color(204, 229, 255)); // pastel blue
                }
                return c;
            }
        });

        JScrollPane tableScroll = new JScrollPane(studentTable);
        add(tableScroll, BorderLayout.CENTER);

        // Right Panel → Statistics
        statsPanel.setLayout(new GridLayout(3, 1, 10, 10));
        statsPanel.setPreferredSize(new Dimension(200, 0));
        add(statsPanel, BorderLayout.EAST);

        // Add student action
        addButton.addActionListener(_ignored -> {
            String name = nameField.getText().trim();
            String scoreText = scoreField.getText().trim();
            if (name.isEmpty() || scoreText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter both name and score!");
                return;
            }
            try {
                int score = Integer.parseInt(scoreText);
                if (score < 0 || score > 100) throw new NumberFormatException();
                Student s = new Student(name, score);
                students.add(s);
                tableModel.addRow(new Object[]{s.getName(), s.getScore(), s.getGrade()});
                nameField.setText("");
                scoreField.setText("");
                updateStats();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Score must be 0-100!");
            }
        });

        setVisible(true);
    }

    private void updateStats() {
        statsPanel.removeAll();
        if (!students.isEmpty()) {
            int sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
            for (Student s : students) {
                int sc = s.getScore();
                sum += sc;
                max = Math.max(max, sc);
                min = Math.min(min, sc);
            }
            double average = (double) sum / students.size();

            statsPanel.add(createStatLabel("Average: " + String.format("%.2f", average), new Color(255, 204, 153))); // pastel orange
            statsPanel.add(createStatLabel("Highest: " + max, new Color(153, 255, 204))); // pastel green
            statsPanel.add(createStatLabel("Lowest: " + min, new Color(255, 153, 204))); // pastel pink
        }
        statsPanel.revalidate();
        statsPanel.repaint();
    }

    private JLabel createStatLabel(String text, Color bg) {
        JLabel label = new JLabel(text);
        label.setOpaque(true);
        label.setBackground(bg);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(Color.BLACK);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return label;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GradeCalculatorGUI::new);
    }
}
