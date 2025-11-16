package rootSource;

import java.util.*;
import java.sql.*;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;

public class LeadBoard extends javax.swing.JFrame {
    public LeadBoard(String myname) {
        this.myname=myname;
        initComponents();
        this.setLocationRelativeTo(null);
        update_lead();
        
    }
    public LeadBoard(){
        initComponents();
        this.setLocationRelativeTo(null);
        goback.hide();
        update_lead();
    }
    private void update_lead(){
        int i=0;
        DefaultTableModel d=(DefaultTableModel)jTable1.getModel();
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/users","root","");
            stmt=con.createStatement();
            rs=stmt.executeQuery("select Firstname,Lastname,Score from usersdata order by Score desc");
            while(rs.next()){
                i++;
                Vector<String> v=new Vector<String>();
                v.add(String.valueOf(i));
                v.add(rs.getString(1)+" "+rs.getString(2));
                v.add(rs.getString(3));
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
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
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

        jLabel1.setBackground(new java.awt.Color(255, 153, 0));
        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("RANKLIST");

        goback.setBackground(new java.awt.Color(255, 204, 0));
        goback.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        goback.setText("Go Back");
        goback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gobackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 344, Short.MAX_VALUE)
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
                    .addComponent(goback, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 16, Short.MAX_VALUE))
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 50));

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));

        jTable1.setBackground(new java.awt.Color(102, 0, 0));
        jTable1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 0, 0)));
        jTable1.setFont(new java.awt.Font("Comic Sans MS", 1, 10)); // NOI18N
        jTable1.setForeground(new java.awt.Color(255, 255, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "RANK", "NAME", "SCORE"
            }
        ));
        jTable1.setCellSelectionEnabled(true);
        jScrollPane1.setViewportView(jTable1);
        jTable1.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 575, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(89, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 46, 750, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel4_CLOSE1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4_CLOSE1MouseClicked
        this.dispose();
    }//GEN-LAST:event_jLabel4_CLOSE1MouseClicked

    private void jLabel3_MIN1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3_MIN1MouseClicked
        this.setState(JFrame.ICONIFIED)  ;
    }//GEN-LAST:event_jLabel3_MIN1MouseClicked

    private void gobackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gobackActionPerformed
        Optionpage op=new Optionpage(myname);
        op.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_gobackActionPerformed
    /*
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LeadBoard().setVisible(true);
            }
        });
    }
    */
    String myname;
    Statement stmt;
    Connection con;
    ResultSet rs;
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton goback;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3_MIN1;
    private javax.swing.JLabel jLabel4_CLOSE1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
