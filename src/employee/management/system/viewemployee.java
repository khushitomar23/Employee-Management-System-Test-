package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class viewemployee extends JFrame implements ActionListener {
    Choice choiceemp;
    JButton sea, print ,update, back;
    JTable table;


    viewemployee()
    {
        getContentPane().setBackground(new Color(202, 98, 34));
        JLabel search= new JLabel("Search by Employee id");
        search.setBounds(20,20,150,20);
        add(search);

        choiceemp= new Choice();
        choiceemp.setBounds(180,20,150,20);
        add(choiceemp);

        try{
            conn c = new conn();
            ResultSet resultSet =c.statement.executeQuery("select * from employee");
            while(resultSet.next()){
                choiceemp.add(resultSet.getString("empid"));
            }

        }catch(Exception E)
        {
            E.printStackTrace();
        }
        table = new JTable();
        try{
            conn c= new conn();
            ResultSet resultSet= c.statement.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e)
        {
            e.printStackTrace();
        }

        JScrollPane jp= new JScrollPane(table);
        jp.setBounds(0,100,900,600);
        add(jp);

        sea = new JButton("Search");
        sea.setBounds(20,70,80,20);
        sea.addActionListener(this);
        add(sea);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        update= new JButton("Update");
        update.setBounds(220,70,80,20);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(320,70,80,20);
        back.addActionListener(this);
        add(back);


        setSize(900,700);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sea){
            String query =" select * from employee where empid='"+choiceemp.getSelectedItem()+"'";
            try{
                conn c =new conn();
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource()==print) {
            try{
                table.print();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } else if (e.getSource()==update) {
            setVisible(false);
            new updateemployee(choiceemp.getSelectedItem());

        }else {
            setVisible(false);
            new  main_class();
        }

    }

    public static void main(String[] args)
    {
        new viewemployee();
    }
}
