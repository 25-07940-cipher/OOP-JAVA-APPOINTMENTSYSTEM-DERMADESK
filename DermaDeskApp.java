import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DermaDeskApp extends JFrame {
    private final Color NAVY = new Color(35, 48, 68);
    private final Color TEAL = new Color(65, 145, 140);
    private final ServiceCatalog serviceCatalog = new ServiceCatalog();
    private final BookingManager bookingManager = new BookingManager();
    private final UserAccount staffAccount = new UserAccount(1, "Clinic Staff", "staff", "DermaDesk12", "Staff");
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    private JTextField customerNameField, dateField, timeField, customerSearchField;
    private JComboBox<String> serviceCombo;
    private DefaultTableModel customerModel, staffModel, serviceModel;
    private JTable customerTable, staffTable, serviceTable;
    private boolean staffAuthenticated = false;

    public DermaDeskApp() {
        setTitle("DermaDesk | Dermatology Clinic Appointment System");
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        mainPanel.add(createWelcomePanel(), "welcome");
        mainPanel.add(displayCustomerMenu(), "customer");
        mainPanel.add(displayStaffMenu(), "staff");
        add(mainPanel);
        cardLayout.show(mainPanel, "welcome");
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(242, 247, 247));

        JPanel content = new JPanel();
        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createEmptyBorder(35, 55, 35, 55));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setPreferredSize(new Dimension(410, 313));

        JLabel title = new JLabel("DermaDesk");
        title.setFont(new Font("SansSerif", Font.BOLD, 38));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Dermatology Clinic Appointment System");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        subtitle.setForeground(Color.DARK_GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton customerButton = makeButton("Continue as Customer");
        JButton staffButton = makeButton("Continue as Clinic Staff");
        customerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        staffButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        customerButton.addActionListener(e -> {
            refreshServiceChoices();
            cardLayout.show(mainPanel, "customer");
        });

        staffButton.addActionListener(e -> {
            refreshStaffTable();
            refreshServiceTable();
            cardLayout.show(mainPanel, "staff");
        });

        content.add(title);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(35));
        content.add(customerButton);
        content.add(Box.createVerticalStrut(12));
        content.add(staffButton);
        content.add(Box.createVerticalStrut(15));

        JLabel note = new JLabel("Demo version | Sample services and appointments");
        note.setFont(new Font("SansSerif", Font.ITALIC, 11));
        note.setForeground(Color.GRAY);
        note.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(note);

        ImagePanel topImage = new ImagePanel("images/top.jpg");
        ImagePanel leftImage = new ImagePanel("images/left.jpg");
        ImagePanel rightImage = new ImagePanel("images/right.jpg");
        ImagePanel bottomImage = new ImagePanel("images/bottom.jpg");

        topImage.setPreferredSize(new Dimension(520, 130));
        leftImage.setPreferredSize(new Dimension(160, 330));
        rightImage.setPreferredSize(new Dimension(150, 350));
        bottomImage.setPreferredSize(new Dimension(500, 110));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.BOTH;

        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 3;
        g.gridheight = 1;
        g.weightx = 1;
        g.weighty = 0.35;
        panel.add(topImage, g);

        g.gridx = 0;
        g.gridy = 1;
        g.gridwidth = 1;
        g.weightx = 0.3;
        g.weighty = 1;
        panel.add(leftImage, g);

        g.gridx = 1;
        g.gridy = 1;
        g.weightx = 0.8;
        g.weighty = 1;
        panel.add(content, g);

        g.gridx = 2;
        g.gridy = 1;
        g.weightx = 0.3;
        g.weighty = 1;
        panel.add(rightImage, g);

        g.gridx = 0;
        g.gridy = 2;
        g.gridwidth = 3;
        g.weightx = 1;
        g.weighty = 0.3;
        panel.add(bottomImage, g);

        return panel;
    }

    private JPanel displayCustomerMenu() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        panel.setBackground(new Color(247, 249, 249));
        panel.add(header("Customer Portal", "Browse services and request an appointment"), BorderLayout.NORTH);
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setOpaque(false);
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Book an Appointment"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        customerNameField = new JTextField(18);
        serviceCombo = new JComboBox<>();
        dateField = new JTextField("2026-12-01", 12);
        timeField = new JTextField("09:00", 12);
        addFormRow(form, g, 0, "Customer name:", customerNameField);
        addFormRow(form, g, 1, "Service:", serviceCombo);
        addFormRow(form, g, 2, "Date (YYYY-MM-DD):", dateField);
        addFormRow(form, g, 3, "Time (HH:mm):", timeField);
        JButton bookButton = makeButton("Book Appointment");
        g.gridx = 1; g.gridy = 4; g.gridwidth = 1;
        form.add(bookButton, g);
        bookButton.addActionListener(e -> bookAppointment());
        customerModel = new DefaultTableModel(new String[]{"ID", "Service", "Date", "Time", "Duration", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        customerTable = new JTable(customerModel);
        styleTable(customerTable);
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Your Appointment History"));
        tablePanel.add(new JScrollPane(customerTable), BorderLayout.CENTER);
        center.add(form, BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);
        JButton refresh = makeButton("Refresh My Bookings");
        JButton back = makeButton("Back to Home");
        refresh.addActionListener(e -> refreshCustomerTable());
        back.addActionListener(e -> cardLayout.show(mainPanel, "welcome"));
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(refresh); bottom.add(back);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel displayStaffMenu() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        panel.setBackground(new Color(247, 249, 249));
        panel.add(header("Clinic Staff Dashboard", "Review bookings and maintain the service list"), BorderLayout.NORTH);
        staffModel = new DefaultTableModel(new String[]{"ID", "Customer", "Service", "Date", "Time", "Duration", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        staffTable = new JTable(staffModel);
        styleTable(staffTable);
        JPanel bookingPanel = new JPanel(new BorderLayout(5, 5));
        bookingPanel.setBackground(Color.WHITE);
        bookingPanel.setBorder(BorderFactory.createTitledBorder("Appointment Requests"));
        bookingPanel.add(new JScrollPane(staffTable), BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.setBackground(Color.WHITE);
        JButton confirm = makeButton("Confirm");
        JButton reschedule = makeButton("Reschedule");
        JButton reject = makeButton("Reject");
        JButton cancel = makeButton("Cancel Booking");
        JButton refresh = makeButton("Refresh");
        actions.add(confirm); actions.add(reschedule); actions.add(reject); actions.add(cancel); actions.add(refresh);
        confirm.addActionListener(e -> updateSelectedStatus("Confirmed"));
        reject.addActionListener(e -> updateSelectedStatus("Rejected"));
        cancel.addActionListener(e -> updateSelectedStatus("Cancelled"));
        reschedule.addActionListener(e -> rescheduleSelected());
        refresh.addActionListener(e -> refreshStaffTable());
        bookingPanel.add(actions, BorderLayout.SOUTH);
        serviceModel = new DefaultTableModel(new String[]{"Service", "Description", "Price (PHP)", "Duration (min)", "Available"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        serviceTable = new JTable(serviceModel);
        styleTable(serviceTable);
        JPanel servicePanel = new JPanel(new BorderLayout(5, 5));
        servicePanel.setBackground(Color.WHITE);
        servicePanel.setBorder(BorderFactory.createTitledBorder("Service Catalog"));
        servicePanel.add(new JScrollPane(serviceTable), BorderLayout.CENTER);
        JButton addService = makeButton("Add Service");
        JButton toggleService = makeButton("Change Availability");
        JPanel serviceActions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        serviceActions.setBackground(Color.WHITE);
        serviceActions.add(addService); serviceActions.add(toggleService);
        servicePanel.add(serviceActions, BorderLayout.SOUTH);
        addService.addActionListener(e -> addService());
        toggleService.addActionListener(e -> toggleSelectedService());
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, bookingPanel, servicePanel);
        split.setResizeWeight(0.68);
        panel.add(split, BorderLayout.CENTER);
        JButton back = makeButton("Back to Home");
        back.addActionListener(e -> {
            cardLayout.show(mainPanel, "welcome");
            staffAuthenticated = false;
            staffAccount.logout();
        });
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false); bottom.add(back);
        panel.add(bottom, BorderLayout.SOUTH);
        panel.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override public void componentShown(java.awt.event.ComponentEvent e) {
                if (!staffAuthenticated && !displayLogin()) cardLayout.show(mainPanel, "welcome");
            }
        });
        return panel;
    }

    private boolean displayLogin() {
        JPasswordField passwordField = new JPasswordField(15);
        int option = JOptionPane.showConfirmDialog(this, passwordField, "Clinic Staff Login",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option == JOptionPane.OK_OPTION
                && staffAccount.login("staff", new String(passwordField.getPassword()))) {
            staffAuthenticated = true;
            return true;
        }
        JOptionPane.showMessageDialog(this, "Incorrect login details. Access denied.",
                "Login Failed", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    private JPanel header(String titleText, String subtitleText) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel title = new JLabel(titleText);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(NAVY);
        JLabel subtitle = new JLabel(subtitleText);
        subtitle.setForeground(Color.GRAY);
        JPanel labels = new JPanel(new GridLayout(2, 1, 0, 4));
        labels.setOpaque(false); labels.add(title); labels.add(subtitle);
        p.add(labels, BorderLayout.CENTER);
        return p;
    }

    private void addFormRow(JPanel panel, GridBagConstraints g, int row, String label, Component field) {
        g.gridy = row; g.gridx = 0; g.weightx = 0;
        panel.add(new JLabel(label), g);
        g.gridx = 1; g.weightx = 1;
        panel.add(field, g);
    }

    private JButton makeButton(String text) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setBackground(TEAL);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBorder(BorderFactory.createEmptyBorder(9, 14, 9, 14));
        return b;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
    }

    private void refreshServiceChoices() {
        serviceCombo.removeAllItems();
        for (Service service : serviceCatalog.displayServices())
            if (service.isAvailable()) serviceCombo.addItem(service.getName());
    }

    private void bookAppointment() {
        try {
            String customer = customerNameField.getText().trim();
            String serviceName = (String) serviceCombo.getSelectedItem();
            if (serviceName == null) throw new IllegalArgumentException("There are no available services.");
            LocalDate date = LocalDate.parse(dateField.getText().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            LocalTime time = LocalTime.parse(timeField.getText().trim(), DateTimeFormatter.ofPattern("HH:mm"));
            Service service = serviceCatalog.findService(serviceName);
            Appointment appointment = bookingManager.bookAppointment(customer, service, date, time);
            JOptionPane.showMessageDialog(this, "Appointment request submitted!\nBooking ID: "
                    + appointment.getId() + "\nStatus: Pending");
            refreshCustomerTable();
            refreshStaffTable();
        } catch (DateTimeParseException ex) {
            showError("Please enter the date as YYYY-MM-DD and time as HH:mm (24-hour format).");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void refreshCustomerTable() {
        if (customerModel == null) return;
        customerModel.setRowCount(0);
        String name = customerNameField.getText().trim();
        for (Appointment a : bookingManager.getAppointments()) {
            if (name.isEmpty() || a.getCustomer().equalsIgnoreCase(name))
                customerModel.addRow(new Object[]{a.getId(), a.getService().getName(), a.getDate(),
                        a.getTime(), a.getService().getDuration() + " min", a.getStatus()});
        }
    }

    private void refreshStaffTable() {
        if (staffModel == null) return;
        staffModel.setRowCount(0);
        for (Appointment a : bookingManager.getAppointments())
            staffModel.addRow(new Object[]{a.getId(), a.getCustomer(), a.getService().getName(),
                    a.getDate(), a.getTime(), a.getService().getDuration() + " min", a.getStatus()});
    }

    private void refreshServiceTable() {
        if (serviceModel == null) return;
        serviceModel.setRowCount(0);
        for (Service s : serviceCatalog.displayServices())
            serviceModel.addRow(new Object[]{s.getName(), s.getDescription(),
                    String.format("₱%.2f", s.getPrice()), s.getDuration(), s.isAvailable() ? "Yes" : "No"});
    }

    private Appointment getSelectedAppointment() {
        int row = staffTable.getSelectedRow();
        if (row < 0) { showError("Please select an appointment first."); return null; }
        int id = Integer.parseInt(staffModel.getValueAt(row, 0).toString());
        try { return bookingManager.findAppointment(id); }
        catch (IllegalArgumentException ex) { showError(ex.getMessage()); return null; }
    }

    private void updateSelectedStatus(String status) {
        Appointment appointment = getSelectedAppointment();
        if (appointment == null) return;
        bookingManager.updateStatus(appointment.getId(), status);
        refreshStaffTable();
        refreshCustomerTable();
    }

    private void rescheduleSelected() {
        Appointment appointment = getSelectedAppointment();
        if (appointment == null) return;
        JTextField date = new JTextField(appointment.getDate().toString());
        JTextField time = new JTextField(appointment.getTime().format(DateTimeFormatter.ofPattern("HH:mm")));
        JPanel p = new JPanel(new GridLayout(2, 2, 6, 6));
        p.add(new JLabel("New date (YYYY-MM-DD):")); p.add(date);
        p.add(new JLabel("New time (HH:mm):")); p.add(time);
        if (JOptionPane.showConfirmDialog(this, p, "Reschedule Appointment", JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;
        try {
            LocalDate newDate = LocalDate.parse(date.getText().trim());
            LocalTime newTime = LocalTime.parse(time.getText().trim(), DateTimeFormatter.ofPattern("HH:mm"));
            bookingManager.rescheduleAppointment(appointment.getId(), newDate, newTime);
            refreshStaffTable(); refreshCustomerTable();
            JOptionPane.showMessageDialog(this, "Appointment rescheduled successfully.");
        } catch (DateTimeParseException ex) {
            showError("Invalid date or time format.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void addService() {
        JTextField name = new JTextField();
        JTextField description = new JTextField();
        JTextField price = new JTextField();
        JTextField duration = new JTextField();
        JPanel p = new JPanel(new GridLayout(4, 2, 6, 6));
        p.add(new JLabel("Service name:")); p.add(name);
        p.add(new JLabel("Description:")); p.add(description);
        p.add(new JLabel("Price (PHP):")); p.add(price);
        p.add(new JLabel("Duration (minutes):")); p.add(duration);
        if (JOptionPane.showConfirmDialog(this, p, "Add Service", JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;
        try {
            double cost = Double.parseDouble(price.getText().trim());
            int mins = Integer.parseInt(duration.getText().trim());
            serviceCatalog.addService(name.getText(), description.getText(), cost, mins, true);
            refreshServiceTable(); refreshServiceChoices();
        } catch (NumberFormatException ex) {
            showError("Enter a valid number for price and duration.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void toggleSelectedService() {
        int row = serviceTable.getSelectedRow();
        if (row < 0) { showError("Please select a service first."); return; }
        String name = serviceModel.getValueAt(row, 0).toString();
        Service service = serviceCatalog.findService(name);
        service.setAvailable(!service.isAvailable());
        refreshServiceTable(); refreshServiceChoices();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "DermaDesk", JOptionPane.WARNING_MESSAGE);
    }

    private class ImagePanel extends JPanel {

        private Image image;

        public ImagePanel(String imagePath) {
            image = new ImageIcon(imagePath).getImage();
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (image != null && image.getWidth(this) > 0 && image.getHeight(this) > 0) {
                int panelWidth = getWidth();
                int panelHeight = getHeight();

                double scale = Math.max(
                    (double) panelWidth / image.getWidth(this),
                    (double) panelHeight / image.getHeight(this)
                );

                int imageWidth = (int) (image.getWidth(this) * scale);
                int imageHeight = (int) (image.getHeight(this) * scale);

                int x = (panelWidth - imageWidth) / 2;
                int y = (panelHeight - imageHeight) / 2;

                g.drawImage(image, x, y, imageWidth, imageHeight, this);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DermaDeskApp().setVisible(true));
    }
}
