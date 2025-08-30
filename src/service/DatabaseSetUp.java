package service;



import config.DataBaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class DatabaseSetUp {

    public static void main(String[] args) {
        System.out.println("🔧 Setting up sample data for BookMyMovie database...");

        insertSampleMovies();
        insertSampleTheatres();
        insertSampleScreens();
        insertSampleShows();

        System.out.println("✅ Sample data setup complete!");
        System.out.println("You can now run BookMyMovieApp to test the system.");
    }

    private static void insertSampleMovies() {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "INSERT INTO Movies (title, genre, language, duration, release_date, rating) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);

            // Sample Movies
            Object[][] movies = {
                    {"Avengers: Endgame", "Action", "English", 181, "2025-08-01", 8.4},
                    {"RRR", "Action", "Hindi", 187, "2025-07-15", 8.8},
                    {"KGF Chapter 2", "Action", "Kannada", 168, "2025-08-10", 8.3},
                    {"Inception", "Sci-Fi", "English", 148, "2025-07-20", 8.8},
                    {"Dangal", "Drama", "Hindi", 161, "2025-08-05", 8.4},
                    {"Baahubali 2", "Action", "Telugu", 167, "2025-07-25", 8.7},
                    {"3 Idiots", "Comedy", "Hindi", 170, "2025-08-12", 8.4},
                    {"Joker", "Drama", "English", 122, "2025-08-08", 8.5}
            };

            for (Object[] movie : movies) {
                pstmt.setString(1, (String) movie[0]);
                pstmt.setString(2, (String) movie[1]);
                pstmt.setString(3, (String) movie[2]);
                pstmt.setInt(4, (Integer) movie[3]);
                pstmt.setString(5, (String) movie[4]);
                pstmt.setDouble(6, (Double) movie[5]);
                pstmt.addBatch();
            }

            pstmt.executeBatch();
            System.out.println("✅ Sample movies inserted successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error inserting movies: " + e.getMessage());
        }
    }

    private static void insertSampleTheatres() {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "INSERT INTO Theatres (name, city, address) VALUES (?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);

            // Sample Theatres
            String[][] theatres = {
                    {"PVR Phoenix Mall", "Mumbai", "Lower Parel, Mumbai 400013"},
                    {"INOX Forum Mall", "Bangalore", "Koramangala, Bangalore 560095"},
                    {"Cinepolis DLF Mall", "Delhi", "Saket, New Delhi 110017"},
                    {"PVR Select City Walk", "Delhi", "Saket, New Delhi 110017"},
                    {"INOX Garuda Mall", "Bangalore", "Magrath Road, Bangalore 560025"},
                    {"PVR Palladium", "Mumbai", "Lower Parel, Mumbai 400013"},
                    {"BookMyShow IMAX", "Mumbai", "Wadala, Mumbai 400037"},
                    {"Cineplex Nexus Mall", "Pune", "Koregaon Park, Pune 411001"}
            };

            for (String[] theatre : theatres) {
                pstmt.setString(1, theatre[0]);
                pstmt.setString(2, theatre[1]);
                pstmt.setString(3, theatre[2]);
                pstmt.addBatch();
            }

            pstmt.executeBatch();
            System.out.println("✅ Sample theatres inserted successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error inserting theatres: " + e.getMessage());
        }
    }

    private static void insertSampleScreens() {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "INSERT INTO Screens (theatre_id, screen_name, total_seats) VALUES (?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);

            // Sample Screens (assuming theatre_ids 1-8 exist)
            int[][] screens = {
                    // Theatre 1 - PVR Phoenix Mall
                    {1, 1, 150}, {1, 2, 120}, {1, 3, 180},
                    // Theatre 2 - INOX Forum Mall
                    {2, 1, 160}, {2, 2, 140},
                    // Theatre 3 - Cinepolis DLF Mall
                    {3, 1, 200}, {3, 2, 175}, {3, 3, 150},
                    // Theatre 4 - PVR Select City Walk
                    {4, 1, 180}, {4, 2, 160},
                    // Theatre 5 - INOX Garuda Mall
                    {5, 1, 170}, {5, 2, 140},
                    // Theatre 6 - PVR Palladium
                    {6, 1, 190}, {6, 2, 160}, {6, 3, 140},
                    // Theatre 7 - BookMyShow IMAX
                    {7, 1, 300}, // IMAX Screen
                    // Theatre 8 - Cineplex Nexus Mall
                    {8, 1, 150}, {8, 2, 130}
            };

            for (int[] screen : screens) {
                pstmt.setInt(1, screen[0]); // theatre_id
                pstmt.setString(2, "Screen " + screen[1]); // screen_name
                pstmt.setInt(3, screen[2]); // total_seats
                pstmt.addBatch();
            }

            pstmt.executeBatch();
            System.out.println("✅ Sample screens inserted successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error inserting screens: " + e.getMessage());
        }
    }

    private static void insertSampleShows() {
        try {
            Connection con = DataBaseConfig.getConnection();
            String query = "INSERT INTO Shows (movie_id, screen_id, show_time, price) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);

            // Sample Shows for the next few days
            LocalDateTime baseTime = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0);

            // Generate shows for different movies, screens, and times
            Object[][] showsData = {
                    // movie_id, screen_id, hours_offset, price
                    {1, 1, 0, 250.00}, {1, 1, 3, 250.00}, {1, 1, 6, 280.00}, {1, 1, 9, 320.00},
                    {2, 2, 0, 200.00}, {2, 2, 3, 200.00}, {2, 2, 6, 230.00}, {2, 2, 9, 270.00},
                    {3, 3, 1, 220.00}, {3, 3, 4, 220.00}, {3, 3, 7, 250.00}, {3, 3, 10, 300.00},
                    {4, 4, 2, 300.00}, {4, 4, 5, 300.00}, {4, 4, 8, 330.00},
                    {5, 5, 1, 180.00}, {5, 5, 4, 180.00}, {5, 5, 7, 210.00},
                    {6, 6, 0, 240.00}, {6, 6, 3, 240.00}, {6, 6, 6, 270.00},
                    {7, 7, 2, 160.00}, {7, 7, 5, 160.00}, {7, 7, 8, 190.00},
                    {8, 8, 1, 280.00}, {8, 8, 4, 280.00}, {8, 8, 7, 310.00},
                    // Additional shows for variety
                    {1, 9, 1, 260.00}, {2, 10, 2, 210.00}, {3, 11, 3, 230.00},
                    {4, 12, 0, 310.00}, {5, 13, 4, 190.00}, {6, 14, 5, 250.00}
            };

            for (Object[] show : showsData) {
                int movieId = (Integer) show[0];
                int screenId = (Integer) show[1];
                int hoursOffset = (Integer) show[2];
                double price = (Double) show[3];

                LocalDateTime showTime = baseTime.plusHours(hoursOffset);

                pstmt.setInt(1, movieId);
                pstmt.setInt(2, screenId);
                pstmt.setObject(3, showTime);
                pstmt.setDouble(4, price);
                pstmt.addBatch();

                // Also add shows for tomorrow
                pstmt.setInt(1, movieId);
                pstmt.setInt(2, screenId);
                pstmt.setObject(3, showTime.plusDays(1));
                pstmt.setDouble(4, price);
                pstmt.addBatch();
            }

            pstmt.executeBatch();
            System.out.println("✅ Sample shows inserted successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error inserting shows: " + e.getMessage());
        }
    }
}