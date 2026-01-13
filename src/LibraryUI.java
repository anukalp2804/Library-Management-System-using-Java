package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LibraryUI extends JFrame {

    public LibraryUI() {
        setTitle("📚 Library Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center screen

        try {
            // Use Nimbus LookAndFeel for better appearance
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(26, 188, 156));
        JLabel titleLabel = new JLabel("Welcome to Library Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        headerPanel.add(titleLabel);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Custom Colors
        Color addBookColor = new Color(52, 152, 219); // Blue
        Color addMemberColor = new Color(255, 165, 0); // Orange
        Color issueBookColor = new Color(70, 191, 74); // Green
        Color returnBookColor = new Color(135, 206, 235); // Light Blue
        Color viewBooksColor = new Color(255, 69, 0); // Red
        Color viewMembersColor = new Color(255, 192, 203); // Pink
        Color searchBookColor = new Color(255, 255, 0); // Yellow
        Color deleteBookColor = new Color(139, 0, 0); // Dark Red
        Color deleteMemberColor = new Color(139, 0, 139); // Dark Purple

        // Create Buttons with Icons and Colors
        JButton addBookBtn = createStyledButton("Add Book", "resources/book.png", addBookColor, new Color(41, 128, 185)); // Hover color darker blue
        JButton addMemberBtn = createStyledButton("Add Member", "resources/member.png", addMemberColor, new Color(255, 140, 0)); // Hover color darker orange
        JButton issueBookBtn = createStyledButton("Issue Book", "resources/issue.png", issueBookColor, new Color(50, 150, 50)); // Hover color darker green
        JButton returnBookBtn = createStyledButton("Return Book", "resources/return.png", returnBookColor, new Color(100, 181, 246)); // Hover color darker light blue
        JButton viewBooksBtn = createStyledButton("View Books", "resources/view.png", viewBooksColor, new Color(205, 38, 0)); // Hover color darker red
        JButton viewMembersBtn = createStyledButton("View Members", "resources/member.png", viewMembersColor, new Color(230, 126, 34)); // Hover color darker pink
        JButton searchBookBtn = createStyledButton("Search Book", "resources/search.png", searchBookColor, new Color(255, 215, 0)); // Hover color gold
        JButton deleteBookBtn = createStyledButton("Delete Book", "resources/delete.png", deleteBookColor, new Color(128, 0, 0)); // Hover color darker dark red
        JButton deleteMemberBtn = createStyledButton("Delete Member", "resources/delete.png", deleteMemberColor, new Color(128, 0, 128)); // Hover color darker dark purple

        // Add Action Listeners
        addBookBtn.addActionListener(e -> addBook());
        addMemberBtn.addActionListener(e -> addMember());
        issueBookBtn.addActionListener(e -> issueBook());
        returnBookBtn.addActionListener(e -> returnBook());
        viewBooksBtn.addActionListener(e -> viewBooks());
        viewMembersBtn.addActionListener(e -> viewMembers());
        searchBookBtn.addActionListener(e -> searchBook());
        deleteBookBtn.addActionListener(e -> deleteBook());
        deleteMemberBtn.addActionListener(e -> deleteMember());

        // Footer
        JLabel footerLabel = new JLabel("© 2025 LibraryMS | Made with A️nukalp Pandey", SwingConstants.CENTER);
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setOpaque(true);
        footerLabel.setBackground(new Color(236, 240, 241));

        // Add buttons to panel
        buttonPanel.add(addBookBtn);
        buttonPanel.add(addMemberBtn);
        buttonPanel.add(issueBookBtn);
        buttonPanel.add(returnBookBtn);
        buttonPanel.add(viewBooksBtn);
        buttonPanel.add(viewMembersBtn);
        buttonPanel.add(searchBookBtn);
        buttonPanel.add(deleteBookBtn);
        buttonPanel.add(deleteMemberBtn);

        // Add components to frame
        add(headerPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(footerLabel, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text, String iconPath, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text);
        ImageIcon icon = new ImageIcon(iconPath);
        Image img = icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(img));
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        button.setIconTextGap(15);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2, true));
        button.setPreferredSize(new Dimension(200, 60));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent me) {
                button.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent me) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void addBook() {
        String title = JOptionPane.showInputDialog(this, "Enter Book Title:");
        String author = JOptionPane.showInputDialog(this, "Enter Author Name:");

        if (title != null && !title.isEmpty() && author != null && !author.isEmpty()) {
            try {
                Connection conn = LibraryDB.getConnection();
                if (conn == null) {
                    JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, title);
                stmt.setString(2, author);
                stmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Book Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "❌ Failed to add book:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "❗ Please fill both fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void addMember() {
        String name = JOptionPane.showInputDialog(this, "Enter Member Name:");
        String email = JOptionPane.showInputDialog(this, "Enter Member Email:");

        if (name != null && !name.isEmpty() && email != null && !email.isEmpty()) {
            try {
                Connection conn = LibraryDB.getConnection();
                if (conn == null) {
                    JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String sql = "INSERT INTO members (name, email) VALUES (?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setString(2, email);
                stmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Member Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "❌ Failed to add member:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "❗ Please fill both fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void issueBook() {
        String bookIdStr = JOptionPane.showInputDialog(this, "Enter Book ID:");
        String memberIdStr = JOptionPane.showInputDialog(this, "Enter Member ID:");

        try {
            int bookId = Integer.parseInt(bookIdStr);
            int memberId = Integer.parseInt(memberIdStr);

            Connection conn = LibraryDB.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String checkAvailability = "SELECT available FROM books WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(checkAvailability);
            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();

            if (rs.next() && rs.getBoolean("available")) {
                String issueSql = "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, CURDATE())";
                PreparedStatement stmt = conn.prepareStatement(issueSql);
                stmt.setInt(1, bookId);
                stmt.setInt(2, memberId);
                stmt.executeUpdate();

                String updateSql = "UPDATE books SET available = FALSE WHERE id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "✅ Book Issued Successfully!", "Issued", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "❌ This book is not available.", "Not Available", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❗ Please enter valid numbers for IDs.", "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Database error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void returnBook() {
        String bookIdStr = JOptionPane.showInputDialog(this, "Enter Book ID to Return:");

        try {
            int bookId = Integer.parseInt(bookIdStr);

            Connection conn = LibraryDB.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String updateSql = "UPDATE books SET available = TRUE WHERE id = ?";
            String deleteSql = "DELETE FROM issued_books WHERE book_id = ? AND return_date IS NULL";

            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            PreparedStatement deleteStmt = conn.prepareStatement(deleteSql);

            updateStmt.setInt(1, bookId);
            deleteStmt.setInt(1, bookId);

            updateStmt.executeUpdate();
            deleteStmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ Book Returned Successfully!", "Returned", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❗ Invalid Book ID. Please enter a number.", "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Database error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewBooks() {
        try {
            Connection conn = LibraryDB.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");

            StringBuilder sb = new StringBuilder("<html><h3>📚 Books in Library:</h3><ul>");
            while (rs.next()) {
                sb.append("<li>")
                        .append(rs.getInt("id")).append(". ")
                        .append("<b>").append(rs.getString("title")).append("</b> by ")
                        .append(rs.getString("author"))
                        .append(" [").append(rs.getBoolean("available") ? "Available" : "Issued").append("]")
                        .append("</li>");
            }
            sb.append("</ul></html>");

            JOptionPane.showMessageDialog(this, sb.toString(), "All Books", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Error fetching books:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewMembers() {
        try {
            Connection conn = LibraryDB.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM members");

            StringBuilder sb = new StringBuilder("<html><h3>👥 Registered Members:</h3><ul>");
            while (rs.next()) {
                sb.append("<li>")
                        .append(rs.getInt("member_id")).append(". ")
                        .append("<b>").append(rs.getString("name")).append("</b> - ")
                        .append(rs.getString("email"))
                        .append("</li>");
            }
            sb.append("</ul></html>");

            JOptionPane.showMessageDialog(this, sb.toString(), "All Members", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Error fetching members:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchBook() {
        String keyword = JOptionPane.showInputDialog(this, "Enter Book Title or Author to Search:");

        if (keyword == null || keyword.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "❗ Please enter a search term.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Connection conn = LibraryDB.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();

            StringBuilder sb = new StringBuilder("<html><h3>🔍 Search Results for '" + keyword + "':</h3><ul>");
            boolean found = false;

            while (rs.next()) {
                found = true;
                sb.append("<li>")
                        .append(rs.getInt("id")).append(". ")
                        .append("<b>").append(rs.getString("title")).append("</b> by ")
                        .append(rs.getString("author"))
                        .append(" [").append(rs.getBoolean("available") ? "Available" : "Issued").append("]")
                        .append("</li>");
            }
            sb.append("</ul></html>");

            if (!found) {
                sb = new StringBuilder("<html><h3>🔍 No results found for '" + keyword + "'</h3></html>");
            }

            JOptionPane.showMessageDialog(this, sb.toString(), "Search Results", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Database error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBook() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Book ID to Delete:");

        if (idStr == null || idStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "❗ Please enter a valid Book ID.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int bookId = Integer.parseInt(idStr);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete book with ID " + bookId + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) return;

            Connection conn = LibraryDB.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // First delete issued_books entry if any
            String deleteIssuedSql = "DELETE FROM issued_books WHERE book_id = ?";
            PreparedStatement deleteIssuedStmt = conn.prepareStatement(deleteIssuedSql);
            deleteIssuedStmt.setInt(1, bookId);
            deleteIssuedStmt.executeUpdate();

            // Then delete the book
            String deleteBookSql = "DELETE FROM books WHERE id = ?";
            PreparedStatement deleteBookStmt = conn.prepareStatement(deleteBookSql);
            deleteBookStmt.setInt(1, bookId);
            int rowsAffected = deleteBookStmt.executeUpdate();

            if (rowsAffected > 0) {
                // Reset auto-increment for books table
                Statement stmt = conn.createStatement();
                stmt.executeUpdate("ALTER TABLE books AUTO_INCREMENT = 1");

                JOptionPane.showMessageDialog(this, "✅ Book deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "❌ No book found with that ID.", "Not Found", JOptionPane.WARNING_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❗ Invalid Book ID. Please enter a number.", "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Database error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void deleteMember() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Member ID to Delete:");

        if (idStr == null || idStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "❗ Please enter a valid Member ID.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int memberId = Integer.parseInt(idStr);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete member with ID " + memberId + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) return;

            Connection conn = LibraryDB.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "❌ Failed to connect to database.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Delete member (issued_books entries are deleted automatically due to ON DELETE CASCADE)
            String deleteMemberSql = "DELETE FROM members WHERE member_id = ?";
            PreparedStatement deleteMemberStmt = conn.prepareStatement(deleteMemberSql);
            deleteMemberStmt.setInt(1, memberId);
            int rowsAffected = deleteMemberStmt.executeUpdate();

            if (rowsAffected > 0) {
                // Reset auto-increment for members table
                Statement stmt = conn.createStatement();
                stmt.executeUpdate("ALTER TABLE members AUTO_INCREMENT = 1");

                JOptionPane.showMessageDialog(this, "✅ Member deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "❌ No member found with that ID.", "Not Found", JOptionPane.WARNING_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❗ Invalid Member ID. Please enter a number.", "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Database error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LibraryUI ui = new LibraryUI();
            ui.setVisible(true);
        });
    }
}