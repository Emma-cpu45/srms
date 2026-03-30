package screens;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addStudents extends JFrame implements ActionListener {
    private JTabbedPane tabbedPane1;
    private JButton addStudentButton;
    private JButton enrollmentButton;
    private JButton examsButton;
    private int num=0;

    private void addStudent(){
        addStudentButton.doClick(num+=1);
    }


    private void enrollStudent(){
        enrollmentButton.doClick();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()=="addStudentButton"){
            System.out.println("Button Clicked") ;
        }
    }
}

