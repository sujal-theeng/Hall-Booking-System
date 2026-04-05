package com.hallsymphony.model;

import com.hallsymphony.controller.BookingController;
import com.hallsymphony.controller.HallController;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class Customer extends User {
    private HallController hallController;
    private BookingController bookingController;

    public Customer(String username, String password) {
        super(username, password, "Customer");
        hallController = new HallController();
        bookingController = new BookingController();
    }

    @Override
    public void showDashboard() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Customer Dashboard");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabbedPane = new JTabbedPane();

            // Available Halls Panel
            JPanel availableHallsPanel = new JPanel(new BorderLayout());
            List<Hall> halls = hallController.getAllHalls();
            String[] hallColumns = {"Hall Name", "Capacity", "Price"};
            Object[][] hallData = halls.stream()
                    .map(h -> new Object[]{h.getHallName(), h.getCapacity(), h.getPrice()})
                    .toArray(Object[][]::new);
            JTable hallTable = new JTable(hallData, hallColumns);
            availableHallsPanel.add(new JScrollPane(hallTable), BorderLayout.CENTER);

            JPanel bookingPanel = new JPanel(new FlowLayout());
            bookingPanel.add(new JLabel("Select Date (yyyy-mm-dd):"));
            JTextField dateField = new JTextField(10);
            bookingPanel.add(dateField);
            JButton bookButton = new JButton("Book Selected Hall");
            bookingPanel.add(bookButton);
            availableHallsPanel.add(bookingPanel, BorderLayout.SOUTH);

            bookButton.addActionListener(e -> {
                int selectedRow = hallTable.getSelectedRow();
                if (selectedRow >= 0) {
                    String hallName = (String) hallTable.getValueAt(selectedRow, 0);
                    Hall selectedHall = halls.stream().filter(h -> h.getHallName().equals(hallName)).findFirst().orElse(null);
                    if (selectedHall != null) {
                        String dateString = dateField.getText();
                        try {
                            java.util.Date bookingDate = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dateString);
                            String bookingId = "B" + (bookingController.getAllBookings().size() + 1);
                            Booking newBooking = new Booking(bookingId, this, selectedHall, bookingDate, "Confirmed");
                            bookingController.createBooking(newBooking);
                            JOptionPane.showMessageDialog(frame, "Booking successful!");
                            // Refresh the bookings tab
                            frame.dispose();
                            showDashboard();
                        } catch (java.text.ParseException ex) {
                            JOptionPane.showMessageDialog(frame, "Invalid date format. Please use yyyy-mm-dd.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a hall to book.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            tabbedPane.addTab("Available Halls", availableHallsPanel);

            // My Bookings Panel
            JPanel myBookingsPanel = new JPanel(new BorderLayout());
            List<Booking> allBookings = bookingController.getAllBookings();
            List<Booking> myBookings = allBookings.stream()
                    .filter(b -> b.getCustomer().getUsername().equals(getUsername()))
                    .collect(Collectors.toList());
            String[] bookingColumns = {"Booking ID", "Hall Name", "Date", "Status"};
            Object[][] bookingData = myBookings.stream()
                    .map(b -> new Object[]{b.getBookingId(), b.getHall().getHallName(), b.getBookingDate(), b.getStatus()})
                    .toArray(Object[][]::new);
            JTable bookingTable = new JTable(bookingData, bookingColumns);
            myBookingsPanel.add(new JScrollPane(bookingTable), BorderLayout.CENTER);
            tabbedPane.addTab("My Bookings", myBookingsPanel);

            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }
}