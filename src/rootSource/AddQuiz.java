package rootSource;

import javax.swing.*;
import java.sql.*;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

public class AddQuiz extends javax.swing.JFrame {

    public AddQuiz() {
        initComponents();
        this.setLocationRelativeTo(null);
        update_table();
    }
    
    private void update_table(){
        try{
            i=0;
            DefaultTableModel d=(DefaultTableModel)jTable1.getModel();
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            stmt=con.createStatement();
            rs=stmt.executeQuery("select * from quiz1");
            while(rs.next()){
                i++;
                Vector<String> v=new Vector<String>();
                v.add(String.valueOf(i));
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                v.add(rs.getString(6));
                d.addRow(v);
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel4_CLOSE1 = new javax.swing.JLabel();
        jLabel3_MIN1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        goback = new javax.swing.JButton();
        leadboard = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        question = new javax.swing.JTextArea();
        option1 = new javax.swing.JTextField();
        option3 = new javax.swing.JTextField();
        option2 = new javax.swing.JTextField();
        option4 = new javax.swing.JTextField();
        answer = new javax.swing.JTextField();
        addbutton = new javax.swing.JButton();
        deletbutton = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        assign = new javax.swing.JButton();
        clear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 102, 102));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(0, 0, 51));
        jPanel2.setBorder(new javax.swing.border.MatteBorder(null));

        jLabel4_CLOSE1.setBackground(new java.awt.Color(255, 102, 0));
        jLabel4_CLOSE1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel4_CLOSE1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4_CLOSE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4_CLOSE1.setText("X");
        jLabel4_CLOSE1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4_CLOSE1MouseClicked(evt);
            }
        });

        jLabel3_MIN1.setBackground(new java.awt.Color(255, 102, 0));
        jLabel3_MIN1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel3_MIN1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3_MIN1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3_MIN1.setText("  -");
        jLabel3_MIN1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3_MIN1MouseClicked(evt);
            }
        });

        jLabel1.setBackground(new java.awt.Color(0, 0, 51));
        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Create Quizz");

        goback.setBackground(new java.awt.Color(204, 204, 204));
        goback.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        goback.setText("Logout");
        goback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gobackActionPerformed(evt);
            }
        });

        leadboard.setBackground(new java.awt.Color(204, 204, 204));
        leadboard.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        leadboard.setText("see leadboard?");
        leadboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                leadboardActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(168, 168, 168)
                .addComponent(leadboard, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 256, Short.MAX_VALUE)
                .addComponent(goback, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jLabel3_MIN1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4_CLOSE1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3_MIN1)
                    .addComponent(jLabel4_CLOSE1)
                    .addComponent(goback, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(leadboard, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 50));

        jScrollPane1.setBackground(new java.awt.Color(0, 102, 102));

        jTable1.setBackground(new java.awt.Color(204, 204, 204));
        jTable1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 0, 0)));
        jTable1.setFont(new java.awt.Font("Comic Sans MS", 1, 10)); // NOI18N
        jTable1.setForeground(new java.awt.Color(255, 255, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Q.N", "QUESTION", "OPTION 1", "OPTION 2", "OPTION 3", "OPTION 4", "ANSWER"
            }
        ));
        jTable1.setCellSelectionEnabled(true);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);
        jTable1.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(462, 60, 570, 520));

        question.setBackground(new java.awt.Color(0, 102, 102));
        question.setColumns(20);
        question.setForeground(new java.awt.Color(255, 255, 255));
        question.setRows(5);
        jScrollPane2.setViewportView(question);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 440, 170));

        option1.setBackground(new java.awt.Color(0, 102, 102));
        option1.setForeground(new java.awt.Color(255, 255, 255));
        option1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(option1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 110, 50));

        option3.setBackground(new java.awt.Color(0, 102, 102));
        option3.setForeground(new java.awt.Color(255, 255, 255));
        option3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(option3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, 110, 50));

        option2.setBackground(new java.awt.Color(0, 102, 102));
        option2.setForeground(new java.awt.Color(255, 255, 255));
        option2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(option2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 290, 110, 50));

        option4.setBackground(new java.awt.Color(0, 102, 102));
        option4.setForeground(new java.awt.Color(255, 255, 255));
        option4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(option4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 380, 110, 50));

        answer.setBackground(new java.awt.Color(0, 102, 102));
        answer.setForeground(new java.awt.Color(255, 255, 255));
        answer.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(answer, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 330, 110, 60));

        addbutton.setText("ADD");
        addbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbuttonActionPerformed(evt);
            }
        });
        getContentPane().add(addbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 490, 80, 40));

        deletbutton.setText("DELETE");
        deletbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletbuttonActionPerformed(evt);
            }
        });
        getContentPane().add(deletbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 490, 90, 40));

        jLabel2.setText("Question: ");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 80, 20));

        jLabel3.setText("option 1:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 80, 20));

        jLabel4.setText("option 2:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 260, 80, 20));

        jLabel5.setText("option 3:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 80, 20));

        jLabel6.setText("option 4:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 350, 80, 20));

        jLabel7.setText("answer:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 300, 80, 20));

        assign.setText("ASSIGN");
        assign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                assignActionPerformed(evt);
            }
        });
        getContentPane().add(assign, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 490, 90, 40));

        clear.setText("CLEAR");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        getContentPane().add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 540, 90, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel4_CLOSE1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4_CLOSE1MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel4_CLOSE1MouseClicked

    private void jLabel3_MIN1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3_MIN1MouseClicked
        this.setState(JFrame.ICONIFIED)  ;
    }//GEN-LAST:event_jLabel3_MIN1MouseClicked

    private void gobackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gobackActionPerformed
        login ln=new login();
        ln.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_gobackActionPerformed

    private void addbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbuttonActionPerformed
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            stmt=con.createStatement();
            pst = con.prepareStatement("INSERT INTO `quiz1` (`Quiz`, `option 1`, `option 2`, `option 3`, `option 4`, `correct`) VALUES (?, ?, ?, ?, ?, ?)");
            pst.setString(1,question.getText());
            pst.setString(2,option1.getText());
            pst.setString(3,option2.getText());
            pst.setString(4,option3.getText());
            pst.setString(5,option4.getText());
            pst.setString(6,answer.getText());
            pst.executeUpdate();
            DefaultTableModel d=(DefaultTableModel)jTable1.getModel();
            d.setRowCount(0);
            update_table();
            JOptionPane.showMessageDialog(null,"Question Added");
            question.setText(null);
            option1.setText(null);
            option2.setText(null);
            option3.setText(null);
            option4.setText(null);
            answer.setText(null);
            
        }
        catch(Exception e){
            System.out.println(e);
        }
    }//GEN-LAST:event_addbuttonActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        DefaultTableModel d1 = (DefaultTableModel)jTable1.getModel();
        int selectIndex = jTable1.getSelectedRow();
        
        question.setText(d1.getValueAt(selectIndex,1).toString());
        option1.setText(d1.getValueAt(selectIndex,2).toString());
        option2.setText(d1.getValueAt(selectIndex,3).toString());
        option3.setText(d1.getValueAt(selectIndex,4).toString());
        option4.setText(d1.getValueAt(selectIndex,5).toString());
        answer.setText(d1.getValueAt(selectIndex,6).toString());
        
    }//GEN-LAST:event_jTable1MouseClicked

    private void deletbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletbuttonActionPerformed
        DefaultTableModel d1 = (DefaultTableModel)jTable1.getModel();
        int selectIndex = jTable1.getSelectedRow();
        
        String s=d1.getValueAt(selectIndex,1).toString();
        
        int dialogResult = JOptionPane.showConfirmDialog(null, "Do you want to Delete the Question?","Warning",JOptionPane.YES_NO_OPTION);
        
        if(dialogResult == JOptionPane.YES_OPTION){
            try{
                pst = con.prepareStatement("delete from quiz1 where Quiz =?");
                pst.setString(1,s);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(null,"Qestion Deleted");
                d1.setRowCount(0);
                update_table();
                question.setText(null);
                option1.setText(null);
                option2.setText(null);
                option3.setText(null);
                option4.setText(null);
                answer.setText(null);
                
            }
            catch(Exception e){
                System.out.println(e);
            }
        }
    }//GEN-LAST:event_deletbuttonActionPerformed

    private void leadboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_leadboardActionPerformed
        LeadBoard lb=new LeadBoard();
        lb.setVisible(true);
    }//GEN-LAST:event_leadboardActionPerformed

    private void assignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignActionPerformed
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/users","root","");
            pst=con.prepareStatement("update usersdata set remainattempt=?,Score=?");
            pst.setInt(1,2);
            pst.setInt(2,0);
            pst.executeUpdate();
            pst=con.prepareStatement("update mentor set count='"+i+"'");
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null,"Quizz assigned successfully!!!!");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }//GEN-LAST:event_assignActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        question.setText(null);
        option1.setText(null);
        option2.setText(null);
        option3.setText(null);
        option4.setText(null);
        answer.setText(null);
    }//GEN-LAST:event_clearActionPerformed

   /* public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddQuiz().setVisible(true);
            }
        });
    }
   */
    
    int i=0,k=1;
    String myname;
    PreparedStatement pst;
    ResultSet rs;
    Statement stmt;
    Connection con;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addbutton;
    private javax.swing.JTextField answer;
    private javax.swing.JButton assign;
    private javax.swing.JButton clear;
    private javax.swing.JButton deletbutton;
    private javax.swing.JButton goback;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel3_MIN1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel4_CLOSE1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton leadboard;
    private javax.swing.JTextField option1;
    private javax.swing.JTextField option2;
    private javax.swing.JTextField option3;
    private javax.swing.JTextField option4;
    private javax.swing.JTextArea question;
    // End of variables declaration//GEN-END:variables
}
