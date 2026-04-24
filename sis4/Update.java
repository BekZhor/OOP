package sis4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;


public class Update extends JFrame {
    private JPanel Main;
    private JTable table1;
    private JTextField item;
    private JTextField count;
    private JTextField price;
    private JTextField id;
    private JButton updateButton;
    private JButton loadButton;
    private JButton addButton;
    private JButton deleteButton;

    public Update() {
        setContentPane(Main);
        load();
        setTitle("Update");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setVisible(true);
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (id.getText().equals("")) {
                    JOptionPane.showMessageDialog(Main, "Please enter the ID");
                }else{
                    if (!price.getText().isBlank()) {
                        Integer priceStr = Integer.valueOf(price.getText().trim());
                    }
                    if (!item.getText().isBlank()) {
                        String itemStr = item.getText().trim();
                    }
                    if (!count.getText().isBlank()) {
                        Integer countStr = Integer.valueOf(count.getText().trim());
                    }

                    try(Connection con = DBConnection.getConnection()){
                        PreparedStatement ps1 = con.prepareStatement("update demo set price = ? where id = ?");
                        PreparedStatement ps2 = con.prepareStatement("update demo set item = ? where id = ?");
                        PreparedStatement ps3 = con.prepareStatement("update demo set count = ? where id = ?");
                        int c =0;
                        Integer id1 = Integer.parseInt(id.getText().trim());
                        if (!price.getText().isBlank()) {
                            Integer priceStr = Integer.valueOf(price.getText().trim());
                            ps1.setInt(1, priceStr);
                            ps1.setInt(2, id1);
                            ps1.executeUpdate();
                            c++;
                        }
                        if (!item.getText().isBlank()) {
                            String itemStr = item.getText().trim();
                            ps2.setString(1, itemStr);
                            ps2.setInt(2, id1);
                            ps2.executeUpdate();
                            c++;
                        }
                        if (!count.getText().isBlank()) {
                            Integer countStr = Integer.valueOf(count.getText().trim());
                            ps3.setInt(1, countStr);
                            ps3.setInt(2, id1);
                            ps3.executeUpdate();
                            c++;
                        }
                        if(c>0) {
                            JOptionPane.showMessageDialog(Main, "Update Success");
                        }
                    }catch (SQLException ex){
                        JOptionPane.showMessageDialog(Main, ex.getMessage());
                    }
                }
            }
        });
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                load();
            }
        });
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(item.getText().isBlank()){
                    JOptionPane.showMessageDialog(Main, "Please enter the item");
                }else if(count.getText().isBlank()){
                    JOptionPane.showMessageDialog(Main, "Please enter the count");
                }else if(price.getText().isBlank()){
                    JOptionPane.showMessageDialog(Main, "Please enter the price");
                }else{
                    Integer priceStr = Integer.valueOf(price.getText().trim());
                    Integer countStr = Integer.valueOf(count.getText().trim());
                    String itemStr = item.getText().trim();
                    try(Connection con = DBConnection.getConnection()){
                        PreparedStatement ps1 = con.prepareStatement("insert into demo(id,item,count,price) values(?,?,?,?)");
                        PreparedStatement ps2 = con.prepareStatement("insert into demo(item,count,price) values(?,?,?)");
                        if(id.getText().equals("")){
                            ps2.setString(1, itemStr);
                            ps2.setInt(2, countStr);
                            ps2.setInt(3, priceStr);
                            ps2.executeUpdate();
                            JOptionPane.showMessageDialog(Main, "Item added");
                        }else{
                            Integer id1 = Integer.parseInt(id.getText().trim());
                            ps1.setInt(1, id1);
                            ps1.setString(2, itemStr);
                            ps1.setInt(3, countStr);
                            ps1.setInt(4, priceStr);
                            ps1.executeUpdate();
                            JOptionPane.showMessageDialog(Main, "Item added");
                        }
                    }catch (SQLException ex){
                        JOptionPane.showMessageDialog(Main, ex.getMessage());
                    }
                }
            }
        });
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try(Connection con=DBConnection.getConnection()){
                    PreparedStatement ps1 = con.prepareStatement("delete from demo where id = ?");
                    if(id.getText().equals("")){
                        JOptionPane.showMessageDialog(Main, "Please enter the id");
                    }else{
                        Integer id1 = Integer.parseInt(id.getText().trim());
                        ps1.setInt(1, id1);
                        ps1.executeUpdate();
                        JOptionPane.showMessageDialog(Main, "Item deleted");
                    }

                }catch (SQLException ex){
                    JOptionPane.showMessageDialog(Main, ex.getMessage());
                }
            }
        });
    }
    public static void main(String[] args) {
        new Update();
    }

    public void load(){
        try(Connection con = DBConnection.getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM demo");

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(metaData.getColumnName(i));
            }

            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

            table1.setModel(new DefaultTableModel(data, columnNames));

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(Main, ex.getMessage());
        }

    }
}
