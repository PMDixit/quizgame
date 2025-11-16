package rootSource;

import javax.swing.JFrame;
import java.sql.*;
import javax.swing.JOptionPane;

public class Quizpage extends javax.swing.JFrame {

    public Quizpage(String myname) {
        this.myname=myname;
        initComponents();
        this.setLocationRelativeTo(null);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            con2=DriverManager.getConnection("jdbc:mysql://localhost:3306/users","root","");
            //for total number of questions
            stmt=con2.createStatement();
            rs=stmt.executeQuery("select * from mentor");
            rs.next();
            ct=rs.getInt(3);
            left=ct-1;
            //end of fectching number of questions
	    stmt=con.createStatement();
            rs=stmt.executeQuery("select * from quiz1");
            rs.next();
            panel.setText(count+"."+rs.getString(1));
            option1.setText(rs.getString(2));
            option1.setActionCommand(rs.getString(2));
            option2.setText(rs.getString(3));
            option2.setActionCommand(rs.getString(3));
            option3.setText(rs.getString(4));
            option3.setActionCommand(rs.getString(4));
            option4.setText(rs.getString(5));
            option4.setActionCommand(rs.getString(5));
            score.setText("SCORE: "+(sc));
            remain.setText("Remaining Questions: "+left);
            //this is for score updation while score is lessser than current attempt
            stmt2=con2.createStatement();
            rs2=stmt2.executeQuery("select score from usersdata where username='"+myname.trim()+"'");
            rs2.next();
        }
        catch(Exception e){
            System.out.println(e);
        }
        
    }
    public Quizpage(){
        
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        panel = new javax.swing.JLabel();
        option1 = new javax.swing.JRadioButton();
        option2 = new javax.swing.JRadioButton();
        option3 = new javax.swing.JRadioButton();
        option4 = new javax.swing.JRadioButton();
        submit = new javax.swing.JButton();
        next = new javax.swing.JButton();
        quit = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        score = new javax.swing.JLabel();
        remain = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4_CLOSE1 = new javax.swing.JLabel();
        jLabel3_MIN1 = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));

        panel.setBackground(new java.awt.Color(0, 102, 102));
        panel.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        panel.setForeground(new java.awt.Color(255, 255, 255));
        panel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panel.setText("Welcome to Quiz!!!");

        option1.setBackground(new java.awt.Color(0, 0, 51));
        buttonGroup1.add(option1);
        option1.setFont(new java.awt.Font("Comic Sans MS", 0, 12)); // NOI18N
        option1.setForeground(new java.awt.Color(255, 255, 255));

        option2.setBackground(new java.awt.Color(102, 0, 0));
        buttonGroup1.add(option2);
        option2.setFont(new java.awt.Font("Comic Sans MS", 0, 12)); // NOI18N
        option2.setForeground(new java.awt.Color(255, 255, 255));

        option3.setBackground(new java.awt.Color(102, 0, 0));
        buttonGroup1.add(option3);
        option3.setFont(new java.awt.Font("Comic Sans MS", 0, 12)); // NOI18N
        option3.setForeground(new java.awt.Color(255, 255, 255));

        option4.setBackground(new java.awt.Color(0, 0, 51));
        buttonGroup1.add(option4);
        option4.setFont(new java.awt.Font("Comic Sans MS", 0, 12)); // NOI18N
        option4.setForeground(new java.awt.Color(255, 255, 255));

        submit.setBackground(new java.awt.Color(0, 255, 0));
        submit.setText("submit");
        submit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitActionPerformed(evt);
            }
        });

        next.setBackground(new java.awt.Color(102, 0, 0));
        next.setForeground(new java.awt.Color(255, 255, 255));
        next.setText("next");
        next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextActionPerformed(evt);
            }
        });

        quit.setBackground(new java.awt.Color(255, 153, 0));
        quit.setText("quit");
        quit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quitActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 0, 0));
        jButton4.setText("exit");
        jButton4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton4MouseClicked(evt);
            }
        });

        score.setBackground(new java.awt.Color(255, 153, 0));
        score.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        score.setForeground(new java.awt.Color(255, 204, 51));
        score.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        score.setText("score:");

        remain.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        remain.setForeground(new java.awt.Color(255, 204, 0));
        remain.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        remain.setText("Remaining Questions:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(remain, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(score, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, 766, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(option1, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(option2, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(173, 173, 173)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(option3, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)
                            .addComponent(option4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(submit, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(91, 91, 91)
                        .addComponent(next, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(92, 92, 92)
                        .addComponent(quit, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(80, 80, 80)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(score, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(remain, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(option1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(option3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(option4, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                    .addComponent(option2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 100, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(submit)
                    .addComponent(next)
                    .addComponent(quit)
                    .addComponent(jButton4))
                .addGap(58, 58, 58))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 780, 520));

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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(641, Short.MAX_VALUE)
                .addComponent(jLabel3_MIN1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4_CLOSE1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel3_MIN1))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4_CLOSE1)
                .addContainerGap())
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 780, 50));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel4_CLOSE1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4_CLOSE1MouseClicked
        System.exit(0);
    }//GEN-LAST:event_jLabel4_CLOSE1MouseClicked

    private void jLabel3_MIN1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3_MIN1MouseClicked
        this.setState(JFrame.ICONIFIED)  ;
    }//GEN-LAST:event_jLabel3_MIN1MouseClicked

    private void quitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quitActionPerformed
        try{  
            if(sc>rs2.getInt(1)){
                pst=con2.prepareStatement("update usersdata set Score=? where Username='"+myname.trim()+"'");
                //System.out.println(pst.toString());
                pst.setInt(1,sc);
                pst.executeUpdate();
            }

            }
            catch(Exception e){
                System.out.println(e);
            }
            Optionpage op=new Optionpage(myname);
            op.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_quitActionPerformed

    private void submitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitActionPerformed
        if(buttonGroup1.getSelection()==null)
            JOptionPane.showMessageDialog(null, "Must select One Option");
        else{
            answer=buttonGroup1.getSelection().getActionCommand();
            try{
            if(answer.equals(rs.getString(6))){
                JOptionPane.showMessageDialog(null, "YEAH!!! Its correct answer");
                score.setText("SCORE: "+(++sc)+"/"+(ct-left));
            }
            else{
                JOptionPane.showMessageDialog(null, "Wrong answer");
                score.setText("SCORE: "+(sc)+"/"+(ct-left));
            }
            }
            catch(Exception e){
                JOptionPane.showMessageDialog(null,e);
            }
            submit.setVisible(false);
        }
    }//GEN-LAST:event_submitActionPerformed

    private void jButton4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseClicked
        this.dispose();
    }//GEN-LAST:event_jButton4MouseClicked

    private void nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextActionPerformed
                submit.setVisible(true);
        buttonGroup1.clearSelection();
        try{
            if(rs.next()==false){
                JOptionPane.showMessageDialog(null, "You Have Completed Your Quiz\n"+"Your Totle "+score.getText());
                try{
                    //System.out.println("rs2.getInt(1)="+rs2.getInt(1));
                    if(sc>rs2.getInt(1)){
                        pst=con2.prepareStatement("update usersdata set Score=? where Username='"+myname.trim()+"'");
                        //System.out.println(pst.toString());
                        pst.setInt(1,sc);
                        pst.executeUpdate();
                    }
                }
                catch(Exception e){
                    System.out.println(e);
                }

                    submit.setVisible(false);
                    next.setVisible(false);
            }
            else{
            panel.setText(++count+"."+rs.getString(1));
            option1.setText(rs.getString(2));
            option1.setActionCommand(rs.getString(2));
            option2.setText(rs.getString(3));
            option2.setActionCommand(rs.getString(3));
            option3.setText(rs.getString(4));
            option3.setActionCommand(rs.getString(4));
            option4.setText(rs.getString(5));
            option4.setActionCommand(rs.getString(5));
            
            remain.setText("Remaining Questions: "+(--left));
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_nextActionPerformed
    /*
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Quizpage("pmdixit").setVisible(true);
            }
        });
    }
    */
    int left;
    String myname;
    int count=1;
    int ct;
    int sc=0;
    String answer;
    Statement stmt,stmt2;
    Connection con;
    Connection con2;
    ResultSet rs,rs2;
    PreparedStatement pst;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel3_MIN1;
    private javax.swing.JLabel jLabel4_CLOSE1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JButton next;
    private javax.swing.JRadioButton option1;
    private javax.swing.JRadioButton option2;
    private javax.swing.JRadioButton option3;
    private javax.swing.JRadioButton option4;
    private javax.swing.JLabel panel;
    private javax.swing.JButton quit;
    private javax.swing.JLabel remain;
    private javax.swing.JLabel score;
    private javax.swing.JButton submit;
    // End of variables declaration//GEN-END:variables
}
