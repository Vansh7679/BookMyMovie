package service;

import config.DataBaseConfig;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class BookMyMovieSys {
    Scanner sc = new Scanner(System.in);
    private int currentUserId = -1; // Store logged-in user ID



    public boolean registerUser() {
        try {
            System.out.println("\n========== USER REGISTRATION ==========");
            System.out.print("Enter your name: ");
            String name = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            System.out.print("Enter phone number: ");
            String phone = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            Connection con = DataBaseConfig.getConnection();
            String query = "INSERT INTO Users (name, email, phone, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, password);

            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Registration successful!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("❌ Registration failed: " + e.getMessage());
        }
        return false;
    }

    public boolean loginUser() {
        try {
            System.out.println("\n========== USER LOGIN ==========");
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT user_id, name FROM Users WHERE email = ? AND password = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, email);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                currentUserId = rs.getInt("user_id");
                System.out.println("✅ Welcome, " + rs.getString("name") + "!");
                return true;
            } else {
                System.out.println("❌ Invalid credentials!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Login failed: " + e.getMessage());
        }
        return false;
    }

    public void displayMovies() {
        try {
            Connection con = DataBaseConfig.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Movies");

            System.out.println("\n========== AVAILABLE MOVIES ==========");
            System.out.printf("%-5s %-25s %-15s %-10s %-10s %-12s %-8s%n",
                    "ID", "Title", "Genre", "Language", "Duration", "Release Date", "Rating");
            System.out.println("─".repeat(95));

            while (rs.next()) {
                System.out.printf("%-5d %-25s %-15s %-10s %-10d %-12s %-8.1f%n",
                        rs.getInt("movie_id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("language"),
                        rs.getInt("duration"),
                        rs.getDate("release_date"),
                        rs.getDouble("rating"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error displaying movies: " + e.getMessage());
        }
    }



    public void displayTheatres() {
        try {
            Connection con = DataBaseConfig.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Theatres");

            System.out.println("\n========== AVAILABLE THEATRES ==========");
            System.out.printf("%-5s %-25s %-15s %-30s%n", "ID", "Theatre Name", "City", "Address");
            System.out.println("─".repeat(80));

            while (rs.next()) {
                System.out.printf("%-5d %-25s %-15s %-30s%n",
                        rs.getInt("theatre_id"),
                        rs.getString("name"),
                        rs.getString("city"),
                        rs.getString("address"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error displaying theatres: " + e.getMessage());
        }
    }

    public void displayScreensByTheatre(int theatreId) {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT s.*, t.name as theatre_name FROM Screens s " +
                    "JOIN Theatres t ON s.theatre_id = t.theatre_id WHERE s.theatre_id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, theatreId);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n========== SCREENS ==========");
            boolean hasScreens = false;
            while (rs.next()) {
                if (!hasScreens) {
                    System.out.println("Theatre: " + rs.getString("theatre_name"));
                    System.out.printf("%-5s %-15s %-10s%n", "ID", "Screen Name", "Total Seats");
                    System.out.println("─".repeat(35));
                    hasScreens = true;
                }
                System.out.printf("%-5d %-15s %-10d%n",
                        rs.getInt("screen_id"),
                        rs.getString("screen_name"),
                        rs.getInt("total_seats"));
            }

            if (!hasScreens) {
                System.out.println("No screens found for this theatre.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error displaying screens: " + e.getMessage());
        }
    }



    public void displayShows() {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT s.*, m.title, t.name as theatre_name, sc.screen_name " +
                    "FROM Shows s " +
                    "JOIN Movies m ON s.movie_id = m.movie_id " +
                    "JOIN Screens sc ON s.screen_id = sc.screen_id " +
                    "JOIN Theatres t ON sc.theatre_id = t.theatre_id " +
                    "WHERE s.show_time > NOW() ORDER BY s.show_time";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n========== AVAILABLE SHOWS ==========");
            System.out.printf("%-5s %-20s %-20s %-15s %-20s %-10s%n",
                    "ID", "Movie", "Theatre", "Screen", "Show Time", "Price");
            System.out.println("─".repeat(100));

            while (rs.next()) {
                System.out.printf("%-5d %-20s %-20s %-15s %-20s ₹%-10.2f%n",
                        rs.getInt("show_id"),
                        rs.getString("title"),
                        rs.getString("theatre_name"),
                        rs.getString("screen_name"),
                        rs.getTimestamp("show_time").toLocalDateTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")),
                        rs.getDouble("price"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error displaying shows: " + e.getMessage());
        }
    }

    public void displayShowsByMovie(int movieId) {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT s.*, m.title, t.name as theatre_name, sc.screen_name " +
                    "FROM Shows s " +
                    "JOIN Movies m ON s.movie_id = m.movie_id " +
                    "JOIN Screens sc ON s.screen_id = sc.screen_id " +
                    "JOIN Theatres t ON sc.theatre_id = t.theatre_id " +
                    "WHERE s.movie_id = ? AND s.show_time > NOW() ORDER BY s.show_time";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, movieId);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n========== SHOWS FOR SELECTED MOVIE ==========");
            System.out.printf("%-5s %-20s %-15s %-20s %-10s%n",
                    "ID", "Theatre", "Screen", "Show Time", "Price");
            System.out.println("─".repeat(80));

            boolean hasShows = false;
            while (rs.next()) {
                if (!hasShows) {
                    System.out.println("Movie: " + rs.getString("title"));
                    System.out.println("─".repeat(40));
                    hasShows = true;
                }
                System.out.printf("%-5d %-20s %-15s %-20s ₹%-10.2f%n",
                        rs.getInt("show_id"),
                        rs.getString("theatre_name"),
                        rs.getString("screen_name"),
                        rs.getTimestamp("show_time").toLocalDateTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")),
                        rs.getDouble("price"));
            }

            if (!hasShows) {
                System.out.println("No shows available for this movie.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error displaying shows: " + e.getMessage());
        }
    }



    public boolean bookTickets() {
        if (currentUserId == -1) {
            System.out.println("❌ Please login first to book tickets!");
            return false;
        }

        try {
            System.out.println("\n========== BOOK TICKETS ==========");
            displayShows();

            System.out.print("Enter Show ID to book: ");
            int showId = sc.nextInt();

            System.out.print("Enter number of seats: ");
            int seats = sc.nextInt();


            Connection con = DataBaseConfig.getConnection();
            String checkQuery = "SELECT price, sc.total_seats FROM Shows s " +
                    "JOIN Screens sc ON s.screen_id = sc.screen_id WHERE s.show_id = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, showId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Invalid show ID!");
                return false;
            }

            double price = rs.getDouble("price");
            int totalSeats = rs.getInt("total_seats");


            String seatQuery = "SELECT COALESCE(SUM(seats_booked), 0) as booked_seats FROM Bookings " +
                    "WHERE show_id = ? AND status = 'Booked'";
            PreparedStatement seatStmt = con.prepareStatement(seatQuery);
            seatStmt.setInt(1, showId);
            ResultSet seatRs = seatStmt.executeQuery();
            seatRs.next();

            int bookedSeats = seatRs.getInt("booked_seats");
            int availableSeats = totalSeats - bookedSeats;

            if (seats > availableSeats) {
                System.out.println("❌ Only " + availableSeats + " seats available!");
                return false;
            }

            String bookingQuery = "INSERT INTO Bookings (user_id, show_id, seats_booked) VALUES (?, ?, ?)";
            PreparedStatement bookingStmt = con.prepareStatement(bookingQuery, Statement.RETURN_GENERATED_KEYS);
            bookingStmt.setInt(1, currentUserId);
            bookingStmt.setInt(2, showId);
            bookingStmt.setInt(3, seats);

            int result = bookingStmt.executeUpdate();
            if (result > 0) {
                ResultSet generatedKeys = bookingStmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int bookingId = generatedKeys.getInt(1);
                    double totalAmount = price * seats;

                    System.out.println("✅ Booking successful!");
                    System.out.println("Booking ID: " + bookingId);
                    System.out.println("Total Amount: ₹" + totalAmount);


                    return processPayment(bookingId, totalAmount);
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Booking failed: " + e.getMessage());
        }
        return false;
    }

    public boolean processPayment(int bookingId, double amount) {
        try {
            System.out.println("\n========== PAYMENT ==========");
            System.out.println("Total Amount: ₹" + amount);
            System.out.println("Choose Payment Method:");
            System.out.println("1. UPI");
            System.out.println("2. Card");
            System.out.println("3. Net Banking");
            System.out.println("4. Wallet");
            System.out.println("5. Cash");
            System.out.print("Enter choice (1-5): ");

            int choice = sc.nextInt();
            String[] methods = {"", "UPI", "Card", "NetBanking", "Wallet", "Cash"};

            if (choice < 1 || choice > 5) {
                System.out.println("❌ Invalid payment method!");
                return false;
            }

            String paymentMethod = methods[choice];

            Connection con = DataBaseConfig.getConnection();
            String paymentQuery = "INSERT INTO Payments (booking_id, amount, payment_method, payment_status) " +
                    "VALUES (?, ?, ?, 'Success')";
            PreparedStatement paymentStmt = con.prepareStatement(paymentQuery);
            paymentStmt.setInt(1, bookingId);
            paymentStmt.setDouble(2, amount);
            paymentStmt.setString(3, paymentMethod);

            int result = paymentStmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Payment successful via " + paymentMethod + "!");
                System.out.println("📧 Confirmation sent to your registered email.");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("❌ Payment failed: " + e.getMessage());
        }
        return false;
    }



    public void displayMyBookings() {
        if (currentUserId == -1) {
            System.out.println("❌ Please login first!");
            return;
        }

        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT b.*, m.title, t.name as theatre_name, sc.screen_name, " +
                    "s.show_time, p.amount, p.payment_method, p.payment_status " +
                    "FROM Bookings b " +
                    "JOIN Shows s ON b.show_id = s.show_id " +
                    "JOIN Movies m ON s.movie_id = m.movie_id " +
                    "JOIN Screens sc ON s.screen_id = sc.screen_id " +
                    "JOIN Theatres t ON sc.theatre_id = t.theatre_id " +
                    "LEFT JOIN Payments p ON b.booking_id = p.booking_id " +
                    "WHERE b.user_id = ? ORDER BY b.booking_time DESC";

            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, currentUserId);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n========== MY BOOKINGS ==========");
            System.out.printf("%-5s %-20s %-15s %-12s %-20s %-5s %-10s %-10s%n",
                    "ID", "Movie", "Theatre", "Screen", "Show Time", "Seats", "Amount", "Status");
            System.out.println("─".repeat(110));

            boolean hasBookings = false;
            while (rs.next()) {
                hasBookings = true;
                System.out.printf("%-5d %-20s %-15s %-12s %-20s %-5d ₹%-10.2f %-10s%n",
                        rs.getInt("booking_id"),
                        rs.getString("title"),
                        rs.getString("theatre_name"),
                        rs.getString("screen_name"),
                        rs.getTimestamp("show_time").toLocalDateTime().format(DateTimeFormatter.ofPattern("dd-MM HH:mm")),
                        rs.getInt("seats_booked"),
                        rs.getDouble("amount"),
                        rs.getString("status"));
            }

            if (!hasBookings) {
                System.out.println("No bookings found.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error displaying bookings: " + e.getMessage());
        }
    }

    public boolean cancelBooking() {
        if (currentUserId == -1) {
            System.out.println("❌ Please login first!");
            return false;
        }

        try {
            displayMyBookings();
            System.out.print("\nEnter Booking ID to cancel: ");
            int bookingId = sc.nextInt();

            Connection con = DataBaseConfig.getConnection();
            String query = "UPDATE Bookings SET status = 'Cancelled' " +
                    "WHERE booking_id = ? AND user_id = ? AND status = 'Booked'";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, bookingId);
            pstmt.setInt(2, currentUserId);

            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Booking cancelled successfully!");
                return true;
            } else {
                System.out.println("❌ Booking not found or already cancelled!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Cancellation failed: " + e.getMessage());
        }
        return false;
    }



    public void searchMoviesByGenre() {
        try {
            System.out.print("Enter genre to search: ");
            String genre = sc.nextLine();

            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT * FROM Movies WHERE genre LIKE ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, "%" + genre + "%");
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n========== MOVIES BY GENRE: " + genre.toUpperCase() + " ==========");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("ID: %d | %s (%s) | %d mins | Rating: %.1f%n",
                        rs.getInt("movie_id"),
                        rs.getString("title"),
                        rs.getString("language"),
                        rs.getInt("duration"),
                        rs.getDouble("rating"));
            }

            if (!found) {
                System.out.println("No movies found for genre: " + genre);
            }
        } catch (SQLException e) {
            System.out.println("❌ Search failed: " + e.getMessage());
        }
    }

    public void searchTheatresByCity() {
        try {
            System.out.print("Enter city name: ");
            String city = sc.nextLine();

            Connection con = DataBaseConfig.getConnection();
            String query = "SELECT * FROM Theatres WHERE city LIKE ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, "%" + city + "%");
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n========== THEATRES IN: " + city.toUpperCase() + " ==========");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("ID: %d | %s | %s%n",
                        rs.getInt("theatre_id"),
                        rs.getString("name"),
                        rs.getString("address"));
            }

            if (!found) {
                System.out.println("No theatres found in: " + city);
            }
        } catch (SQLException e) {
            System.out.println("❌ Search failed: " + e.getMessage());
        }
    }



    public void logout() {
        currentUserId = -1;
        System.out.println("✅ Logged out successfully!");
    }

    public boolean isLoggedIn() {
        return currentUserId != -1;
    }

    public int getCurrentUserId() {
        return currentUserId;
    }
}
