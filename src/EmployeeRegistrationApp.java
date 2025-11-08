import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.tree.DefaultMutableTreeNode;

// IMPORTANT: Uncomment this if you have JCalendar.jar added
// import com.toedter.calendar.JDateChooser;

// TEMP fallback if JCalendar is missing:
class JDateChooser extends JPanel {
    private final JSpinner spinner;
    public JDateChooser() {
        spinner = new JSpinner(new SpinnerDateModel());
        add(spinner);
    }
    public Date getDate() {
        return (Date) spinner.getValue();
    }
    public void setDate(Date date) {
        spinner.setValue(date);
    }
    public void setDateFormatString(String s) { /* ignored */ }
}

public class EmployeeRegistrationApp extends JFrame {

    private JTextField fullNameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> departmentCombo;
    private JDateChooser dobChooser;
    private JTree organizationTree;
    private JButton submitButton;
    private JButton clearButton;

    public EmployeeRegistrationApp() {
        setTitle("Employee Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // HEADER
        JLabel titleLabel = new JLabel("Employee Registration Form", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        add(titleLabel, BorderLayout.NORTH);

        // MAIN FORM - use 5 rows x 2 cols for the five fields
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        formPanel.add(new JLabel("Full Name:"));
        fullNameField = new JTextField();
        formPanel.add(fullNameField);

        formPanel.add(new JLabel("Email Address:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        formPanel.add(new JLabel("Department:"));
        departmentCombo = new JComboBox<>(new String[] {
                "Select Department", "IT", "Finance", "HR", "Marketing"
        });
        formPanel.add(departmentCombo);

        formPanel.add(new JLabel("Date of Birth:"));
        dobChooser = new JDateChooser();
        dobChooser.setDateFormatString("dd-MM-yyyy");
        formPanel.add(dobChooser);

        add(formPanel, BorderLayout.CENTER);

        // ORGANIZATION TREE on the right
        organizationTree = createOrganizationTree();
        JScrollPane treeScroll = new JScrollPane(organizationTree);
        treeScroll.setPreferredSize(new Dimension(240, 360));
        add(treeScroll, BorderLayout.EAST);

        // BUTTONS at bottom
        JPanel buttonPanel = new JPanel();
        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // ACTIONS
        submitButton.addActionListener(e -> handleSubmit());
        clearButton.addActionListener(e -> clearForm());
    }

    private JTree createOrganizationTree() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Company");

        DefaultMutableTreeNode itDept = new DefaultMutableTreeNode("IT Department");
        itDept.add(new DefaultMutableTreeNode("Software Team"));
        itDept.add(new DefaultMutableTreeNode("Network Team"));

        DefaultMutableTreeNode financeDept = new DefaultMutableTreeNode("Finance Department");
        financeDept.add(new DefaultMutableTreeNode("Accounts"));
        financeDept.add(new DefaultMutableTreeNode("Payroll"));

        DefaultMutableTreeNode hrDept = new DefaultMutableTreeNode("HR Department");
        hrDept.add(new DefaultMutableTreeNode("Recruitment"));
        hrDept.add(new DefaultMutableTreeNode("Training"));

        DefaultMutableTreeNode marketingDept = new DefaultMutableTreeNode("Marketing Department");
        marketingDept.add(new DefaultMutableTreeNode("Digital Marketing"));
        marketingDept.add(new DefaultMutableTreeNode("Sales"));

        root.add(itDept);
        root.add(financeDept);
        root.add(hrDept);
        root.add(marketingDept);

        return new JTree(root);
    }

    private void handleSubmit() {
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String department = (String) departmentCombo.getSelectedItem();
        Date dob = dobChooser.getDate();

        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() ||
                dob == null || "Select Department".equals(department)) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields and select a department.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String dobStr = sdf.format(dob);

        String summary = String.format(
                "Registration Successful!\n\nFull Name: %s\nEmail: %s\nPassword: ******\nDepartment: %s\nDate of Birth: %s",
                fullName, email, department, dobStr
        );

        JOptionPane.showMessageDialog(this, summary,
                "Employee Summary", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() {
        fullNameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        departmentCombo.setSelectedIndex(0);
        dobChooser.setDate(null);
    }

}
