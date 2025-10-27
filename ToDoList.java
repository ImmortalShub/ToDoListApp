import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoList extends JFrame implements ActionListener {
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField taskField;
    private JButton addButton, removeButton, clearButton;

    public ToDoList() {
        setTitle("To-Do List App");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- TOP PANEL (Title + Buttons) ---
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel(" To-Do List", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(title, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new FlowLayout());
        removeButton = new JButton("Remove Selected");
        clearButton = new JButton("Clear All");
        removeButton.addActionListener(this);
        clearButton.addActionListener(this);
        btnPanel.add(removeButton);
        btnPanel.add(clearButton);

        topPanel.add(btnPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER (Task List) ---
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        // --- BOTTOM (Task Input) ---
        JPanel inputPanel = new JPanel(new FlowLayout());
        taskField = new JTextField(20);
        addButton = new JButton("Add Task");
        addButton.addActionListener(this);
        inputPanel.add(taskField);
        inputPanel.add(addButton);
        add(inputPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String task = taskField.getText().trim();
            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a task!");
            }
        } 
        else if (e.getSource() == removeButton) {
            int selected = taskList.getSelectedIndex();
            if (selected != -1) {
                listModel.remove(selected);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task to remove!");
            }
        } 
        else if (e.getSource() == clearButton) {
            listModel.clear();
        }
    }

    public static void main(String[] args) {
        new ToDoList();
    }
}
