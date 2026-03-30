import com.mysql.cj.protocol.Resultset;
import com.mysql.jdbc.Driver;
import srms.src.Student;

import javax.swing.*;
import javax.swing.border.Border;
import javax.xml.transform.Result;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.time.LocalDate;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

public class Main extends JFrame implements ActionListener {


    private static String USERNAME="root";

    private static String connectionURl="jdbc:mysql://localhost:3306/abbielibms";
    private static String password="1234";

    public static void main(String[] args) {
        // Creating instance of JFrame

        JPanel topBar=new JPanel();
        topBar.setBackground(Color.red);
        topBar.setVisible(true);
        topBar.setLayout(null);

        JPanel leftBar=new JPanel();
        leftBar.setBackground(Color.blue);
        leftBar.setVisible(true);


        JPanel rightBar=new JPanel();
        rightBar.setBackground(Color.green);
        rightBar.setVisible(true);
        rightBar.setLayout(null);

        JPanel bottomBar=new JPanel();
        bottomBar.setBackground(Color.yellow);
        bottomBar.setVisible(true);
        bottomBar.setLayout(null);

        JPanel centerBar=new JPanel();
        centerBar.setBackground(Color.orange);
        centerBar.setVisible(true);
        centerBar.setLayout(null);

        topBar.setPreferredSize(new Dimension(100,100));
        leftBar.setPreferredSize(new Dimension(100,100));
        rightBar.setPreferredSize(new Dimension(100,100));
        centerBar.setPreferredSize(new Dimension(100,100));
        bottomBar.setPreferredSize(new Dimension(100,100));

        JButton button = new JButton(" GFG WebSite Click");

        JButton studentbtn= new JButton("Add Student");
        studentbtn.addActionListener(e -> {
            new Student("","","", LocalDate.now(),"",2,2,"");

        });
        JButton enrollmentbtn= new JButton("Enroll");


        // x axis, y axis, width, height
        //button.setBounds(150, 200, 220, 50);


        //studentbtn.setBounds(180,20,200,60);

        //enrollmentbtn.setBounds(20,150,150,60);

        // adding button in JFrame
        leftBar.add(button);

        leftBar.add(studentbtn);

        leftBar.add(enrollmentbtn);

        JFrame frame = new JFrame();
        frame.setLayout(new BorderLayout());
        // 400 width and 500 height
        frame.setSize(500, 600);
        frame.add(topBar,BorderLayout.NORTH);
        frame.add(leftBar,BorderLayout.WEST);
        frame.add(rightBar,BorderLayout.EAST);
        frame.add(bottomBar,BorderLayout.SOUTH);
        frame.add(bottomBar,BorderLayout.CENTER);


        // using no layout managers
        //frame.setLayout(null);

        // making the frame visible
        frame.setVisible(true);



       try {

            //load the driver here
            Class.forName("com.mysql.cj.jdbc.Driver");
            //create a connection
            Connection conn=DriverManager.getConnection(connectionURl,USERNAME,password);

            //create a statement for the query
            Statement sc=conn.createStatement();


            ResultSet rs=sc.executeQuery("SELECT * FROM books");

            while(rs.next()){
                String bookID=rs.getString("bookID");
                String bookName=rs.getString("title");
                int year=rs.getInt("yearPurchased");

                System.out.println(bookID+"\t"+bookName+"\t"+year+"\t");

            }
        }catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()=="studentbtn"){
            new Student("","","", LocalDate.now(),"",2,2,"");
        }
    }
}