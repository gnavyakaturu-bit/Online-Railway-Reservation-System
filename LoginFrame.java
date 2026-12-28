package com.reservation;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
public class LoginFrame extends JFrame {
    private final JTextField username=new JTextField(18);
    private final JPasswordField password=new JPasswordField(18);
    private final AuthService auth=new AuthService();
    public LoginFrame() {
        setTitle("Online Reservation System - Login"); setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(430,290); setLocationRelativeTo(null); setResizable(false);
        JPanel p=new JPanel(new GridBagLayout()); p.setBorder(BorderFactory.createEmptyBorder(20,25,20,25)); GridBagConstraints c=new GridBagConstraints(); c.insets=new Insets(8,8,8,8); c.fill=GridBagConstraints.HORIZONTAL;
        JLabel title=new JLabel("ONLINE RESERVATION SYSTEM",SwingConstants.CENTER); title.setFont(new Font("SansSerif",Font.BOLD,18)); c.gridx=0;c.gridy=0;c.gridwidth=2;p.add(title,c);
        c.gridwidth=1;c.gridy=1;c.gridx=0;p.add(new JLabel("Username:"),c);c.gridx=1;p.add(username,c);
        c.gridy=2;c.gridx=0;p.add(new JLabel("Password:"),c);c.gridx=1;p.add(password,c);
        JButton login=new JButton("Login"), register=new JButton("Register"); JPanel buttons=new JPanel(); buttons.add(login);buttons.add(register);c.gridx=0;c.gridy=3;c.gridwidth=2;p.add(buttons,c);
        JLabel hint=new JLabel("Demo login: admin / admin123",SwingConstants.CENTER);c.gridy=4;p.add(hint,c);
        login.addActionListener(e->login());register.addActionListener(e->register());getRootPane().setDefaultButton(login);setContentPane(p);
    }
    private void login() {
        String u=username.getText().trim(), pw=new String(password.getPassword());
        if(u.isEmpty()||pw.isEmpty()){message("Enter username and password.");return;}
        try { if(auth.login(u,pw)){dispose();new ReservationFrame(u).setVisible(true);} else message("Invalid username or password."); }
        catch(SQLException ex){message("Login failed: "+ex.getMessage());}
    }
    private void register() {
        String u=username.getText().trim(), pw=new String(password.getPassword());
        if(u.isEmpty()||pw.length()<8||!pw.matches(".*\\d.*")){message("Password must be at least 8 characters and include a number.");return;}
        try {auth.register(u,pw);JOptionPane.showMessageDialog(this,"Registration successful. Please log in.");password.setText("");}
        catch(SQLException ex){message("Registration failed. Username may already exist.");}
    }
    private void message(String s){JOptionPane.showMessageDialog(this,s,"Notice",JOptionPane.WARNING_MESSAGE);}
}
