package com.hallsymphony.model;

import com.hallsymphony.controller.BookingController;
import com.hallsymphony.model.Booking;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Manager extends User {
    private BookingController bookingController;

    public Manager(String username, String password) {
        super(username, password, "Manager");
        bookingController = new BookingController();
    }

    @Override
    public void showDashboard() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Manager Dashboard");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabbedPane = new JTabbedPane();

            // Sales Dashboard Panel
            JPanel salesDashboardPanel = new JPanel(new BorderLayout());
            List<Booking> bookings = bookingController.getAllBookings();
            String[] columnNames = {"Booking ID", "Customer", "Hall", "Date", "Status"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0);
            bookings.forEach(b -> model.addRow(new Object[]{b.getBookingId(), b.getCustomer().getUsername(), b.getHall().getHallName(), b.getBookingDate(), b.getStatus()}));

            JTable bookingTable = new JTable(model);
            salesDashboardPanel.add(new JScrollPane(bookingTable), BorderLayout.CENTER);

            tabbedPane.addTab("Sales Dashboard", salesDashboardPanel);
            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }
}