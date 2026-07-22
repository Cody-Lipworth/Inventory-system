package pat;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// TODO: Auto-generated Javadoc
/**
 * The Class AdminMainScreen.
 */
public class AdminMainScreen extends JFrame {
    
    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The lbl clock. */
    private JLabel lblClock;

    /** The button labels. */
    private String[] buttonLabels = {
        "Customers", "Products", "Orders", "Change Password", "Exit"
    };

    /** The hover colors. */
    private Color[] hoverColors = {
        new Color(173, 216, 230), 
        new Color(144, 238, 144), 
        new Color(255, 182, 193), 
        new Color(255, 255, 153), 
        new Color(255, 160, 122)  
    };

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AdminMainScreen frame = new AdminMainScreen();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Instantiates a new admin main screen.
     */
    public AdminMainScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 450);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);

        JLabel lblHeading = new JLabel("Admin Dashboard");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(new Font("Arial", Font.BOLD, 18));
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setBounds(150, 20, 200, 30);
        contentPane.add(lblHeading);

        JButton[] buttons = new JButton[buttonLabels.length];

        int y = 70;
        for (int i = 0; i < buttonLabels.length; i++) {
            JButton btn = new JButton(buttonLabels[i]);
            btn.setFont(new Font("Arial", Font.PLAIN, 14));
            // widened button: 200px wide, centered better
            btn.setBounds(150, y, 200, 30);
            btn.setOpaque(true);
            btn.setBackground(Color.LIGHT_GRAY);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);

            Color originalColor = btn.getBackground();
            Color hoverColor = hoverColors[i];

            final int index = i;

            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(hoverColor);
                }

                public void mouseExited(MouseEvent e) {
                    btn.setBackground(originalColor);
                }
            });

            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    switch (buttonLabels[index]) {
                        case "Customers":
                            new AdminCustomerScreen().setVisible(true);
                            dispose();
                            break;
                        case "Products":
                            new ProductScreen().setVisible(true);
                            dispose();
                            break;
                        case "Orders":
                            new AdminSaleScreen().setVisible(true);
                            dispose();
                            break;
                        case "Change Password":
                            new ChangePasswordScreen().setVisible(true);
                            dispose();
                            break;
                        case "Exit":
                            System.exit(0);
                            break;
                    }
                }
            });

            contentPane.add(btn);
            y += 50;
        }

        // Add live clock at bottom
        lblClock = new JLabel();
        lblClock.setForeground(Color.WHITE);
        lblClock.setFont(new Font("Arial", Font.PLAIN, 14));
        lblClock.setBounds(20, 370, 300, 30);
        contentPane.add(lblClock);
        startClock();
    }

    /**
     * Start clock.
     */
    private void startClock() {
        Thread clockThread = new Thread(new Runnable() {
            public void run() {
                SimpleDateFormat sdf = new SimpleDateFormat("EEEE, yyyy-MM-dd HH:mm:ss");
                while (true) {
                    String time = sdf.format(new Date());
                    lblClock.setText("Current Time: " + time);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        System.out.println("Clock interrupted");
                    }
                }
            }
        });
        clockThread.start();
    }
}