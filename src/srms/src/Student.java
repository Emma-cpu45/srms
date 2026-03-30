package srms.src;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.file.OpenOption;
import java.sql.*;
import java.time.LocalDate;
import java.util.Objects;

public class Student extends JFrame implements ActionListener {

    private static String USERNAME="root";

    private static String connectionURl="jdbc:mysql://localhost:3306/abbielibms";
    private static String password="1234";
    JTextField txtAdmNo= new JTextField();
    JButton addStudent= new JButton("Save Data");
    JTextField txtName= new JTextField();
    private String studentId;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String major;
    private int currentSemester;
    private int currentYear;
    private String academicStatus;

    public Student(String studentId, String firstName, String lastName,
                   LocalDate dateOfBirth, String major, int currentSemester, int currentYear,
                   String academicStatus) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.major = major;
        this.currentSemester = currentSemester;
        this.currentYear = currentYear;
        this.academicStatus = academicStatus;

        JLabel lblAdmno=new JLabel("Admission Number: ");
        lblAdmno.setVisible(true);

        JPanel centerContent= new JPanel();
        centerContent.setLayout(new GridLayout(5,1));


        txtAdmNo.setVisible(true);

        JLabel lblName=new JLabel("Name: ");
        lblName.setVisible(true);

        txtName.setVisible(true);

        addStudent.addActionListener(this);

        centerContent.add(lblAdmno);
        centerContent.add(txtAdmNo);
        centerContent.add(lblName);
        centerContent.add(txtName);
        centerContent.add(addStudent);
        centerContent.setVisible(true);


        JFrame frm= new JFrame();
        frm.setTitle("Add Students");
        frm.setLayout(new FlowLayout());


        frm.add(centerContent);
        frm.setSize(500,400);
        frm.setVisible(true);

    }



    // Getters and Setters for all attributes
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId;
    }
    // ... other getters/setters
    public String getFirstName(){return firstName;}
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {return lastName;}
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {return dateOfBirth;}
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getMajor() {return major;}
    public void setMajor(String major) {
        this.major = major;
    }

    public int getCurrentSemester() {return currentSemester;}
    public void setCurrentSemester(int currentSemester) {
        this.currentSemester = currentSemester;
    }

    public int getCurrentYear() {return currentYear;}
    public void setCurrentYear(int currentYear) {
        this.currentYear = currentYear;
    }

    public String getAcademicStatus() {return academicStatus;}
    public void setAcademicStatus(String academicStatus) {
        this.academicStatus = academicStatus;
    }

    //methods e.g addStudent
    @Override
    public String toString() {
        return String.join(",", studentId, firstName, lastName,
                dateOfBirth.toString(), major, String.valueOf(currentSemester),
                String.valueOf(currentYear), academicStatus);
    }
    public static Student fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 8) {
            return new Student(parts[0], parts[1], parts[2],
                    LocalDate.parse(parts[3]), parts[4], Integer.parseInt(parts[5]),
                    Integer.parseInt(parts[6]), parts[7]);
        }
        throw new IllegalArgumentException("Invalid Student data format: " +
                line);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String sql="INSERT INTO students (admissionNo,studentName) VALUES(?,?)";
        if(e.getSource()==addStudent){
            System.out.println("Added Student");
            try (Connection conn = DriverManager.getConnection(connectionURl, USERNAME, password);
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                int admno=Integer.parseInt(txtAdmNo.getText());

                String name= txtName.getText();

                pstmt.setInt(1,admno);
                pstmt.setString(2,name);

                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this,"Successfully added Student");

            }catch (Exception ex){
                throw new RuntimeException(ex);
            }

        }
    }
}