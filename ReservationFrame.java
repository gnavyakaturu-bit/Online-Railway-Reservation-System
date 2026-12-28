package com.reservation;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
public class ReservationFrame extends JFrame {
    private final String username; private final ReservationDAO dao=new ReservationDAO();
    private final JTextField passenger=new JTextField(20), trainNo=new JTextField(20), trainName=new JTextField(20), date=new JTextField(20), source=new JTextField(20), destination=new JTextField(20), pnr=new JTextField(18);
    private final JComboBox<String> classType=new JComboBox<>(new String[]{"Sleeper","AC 3 Tier","AC 2 Tier","AC First Class"});
    private final JTextArea details=new JTextArea(9,35);
    public ReservationFrame(String username) {
        this.username=username;setTitle("Online Reservation System - "+username);setDefaultCloseOperation(EXIT_ON_CLOSE);setSize(760,630);setLocationRelativeTo(null);
        JPanel root=new JPanel(new BorderLayout(10,10));root.setBorder(new EmptyBorder(12,16,12,16));JLabel title=new JLabel("Railway Reservation Dashboard",SwingConstants.CENTER);title.setFont(new Font("SansSerif",Font.BOLD,22));root.add(title,BorderLayout.NORTH);
        JTabbedPane tabs=new JTabbedPane();tabs.addTab("Book Ticket",bookingPanel());tabs.addTab("Find / Cancel Ticket",cancelPanel());root.add(tabs,BorderLayout.CENTER);
        JButton logout=new JButton("Logout");logout.addActionListener(e->{dispose();new LoginFrame().setVisible(true);});JPanel bottom=new JPanel(new FlowLayout(FlowLayout.RIGHT));bottom.add(new JLabel("Logged in as: "+username));bottom.add(logout);root.add(bottom,BorderLayout.SOUTH);setContentPane(root);
    }
    private JPanel bookingPanel() {
        JPanel p=new JPanel(new GridBagLayout());p.setBorder(new EmptyBorder(18,35,18,35));GridBagConstraints c=new GridBagConstraints();c.insets=new Insets(7,7,7,7);c.fill=GridBagConstraints.HORIZONTAL;
        row(p,c,0,"Passenger name:",passenger);row(p,c,1,"Train number:",trainNo);row(p,c,2,"Train name:",trainName);row(p,c,3,"Class:",classType);row(p,c,4,"Journey date (YYYY-MM-DD):",date);row(p,c,5,"Source station:",source);row(p,c,6,"Destination station:",destination);
        JButton book=new JButton("Book Ticket");book.addActionListener(e->book());c.gridx=0;c.gridy=7;c.gridwidth=2;p.add(book,c);c.gridy=8;p.add(new JLabel("Example date: 2027-01-15"),c);return p;
    }
    private void row(JPanel p,GridBagConstraints c,int y,String label,Component field){c.gridwidth=1;c.gridx=0;c.gridy=y;p.add(new JLabel(label),c);c.gridx=1;p.add(field,c);}
    private JPanel cancelPanel() {
        JPanel p=new JPanel(new BorderLayout(8,8));p.setBorder(new EmptyBorder(20,25,20,25));JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT));top.add(new JLabel("Enter PNR:"));top.add(pnr);JButton fetch=new JButton("Fetch"),cancel=new JButton("Cancel Ticket");top.add(fetch);top.add(cancel);
        details.setEditable(false);details.setLineWrap(true);details.setText("Enter PNR and click Fetch.");fetch.addActionListener(e->fetch());cancel.addActionListener(e->cancel());p.add(top,BorderLayout.NORTH);p.add(new JScrollPane(details),BorderLayout.CENTER);return p;
    }
    private void book() {
        String passengerName=passenger.getText().trim(),number=trainNo.getText().trim(),name=trainName.getText().trim(),journey=date.getText().trim(),from=source.getText().trim(),to=destination.getText().trim();
        if(passengerName.isEmpty()||number.isEmpty()||name.isEmpty()||journey.isEmpty()||from.isEmpty()||to.isEmpty()){message("Fill in all fields.");return;}
        if(!number.matches("\\d+")){message("Train number must contain digits only.");return;}
        if(from.equalsIgnoreCase(to)){message("Source and destination must be different.");return;}
        try{LocalDate.parse(journey);}catch(DateTimeParseException ex){message("Use date format YYYY-MM-DD.");return;}
        Reservation draft=new Reservation("",passengerName,number,name,(String)classType.getSelectedItem(),journey,from,to,username,"BOOKED");
        try{String id=dao.book(draft);JOptionPane.showMessageDialog(this,"Ticket booked!\nPNR: "+id+"\nPassenger: "+passengerName+"\nTrain: "+number+" - "+name+"\nRoute: "+from+" to "+to+"\nDate: "+journey,"Booking Confirmation",JOptionPane.INFORMATION_MESSAGE);passenger.setText("");trainNo.setText("");trainName.setText("");date.setText("");source.setText("");destination.setText("");classType.setSelectedIndex(0);}
        catch(SQLException ex){message("Booking failed: "+ex.getMessage());}
    }
    private void fetch() {
        if(pnr.getText().trim().isEmpty()){message("Enter a PNR.");return;}
        try{Reservation r=dao.findByPnr(pnr.getText());if(r==null||!r.getBookedBy().equals(username)){details.setText("No booking found for this PNR under your account.");return;}details.setText(format(r));}
        catch(SQLException ex){message("Fetch failed: "+ex.getMessage());}
    }
    private void cancel() {
        String id=pnr.getText().trim();if(id.isEmpty()){message("Enter a PNR first.");return;}
        if(JOptionPane.showConfirmDialog(this,"Are you sure you want to cancel this ticket?","Confirm",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try{if(dao.cancel(id,username)){details.setText("Booking "+id.toUpperCase()+" is CANCELLED.");JOptionPane.showMessageDialog(this,"Ticket cancelled.");}else message("Not found, already cancelled, or not your booking.");}
        catch(SQLException ex){message("Cancellation failed: "+ex.getMessage());}
    }
    private String format(Reservation r){return "BOOKING DETAILS\n------------------------------\nPNR: "+r.getPnr()+"\nPassenger: "+r.getPassengerName()+"\nTrain: "+r.getTrainNumber()+" - "+r.getTrainName()+"\nClass: "+r.getClassType()+"\nJourney date: "+r.getJourneyDate()+"\nFrom: "+r.getSourceStation()+"\nTo: "+r.getDestinationStation()+"\nStatus: "+r.getStatus();}
    private void message(String s){JOptionPane.showMessageDialog(this,s,"Notice",JOptionPane.WARNING_MESSAGE);}
}
