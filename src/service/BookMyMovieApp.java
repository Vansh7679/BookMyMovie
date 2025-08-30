package service;
import java.util.Scanner;

public class BookMyMovieApp {
    private static Scanner sc = new Scanner(System.in);
    private static BookMyMovieSys movieSystem = new BookMyMovieSys();

    public static void main(String[] args) {
        System.out.println("🎬 Welcome to BookMyMovie System! 🎬");
        System.out.println("═══════════════════════════════════════");

        while (true) {
            if (!movieSystem.isLoggedIn()) {
                showGuestMenu();
            } else {
                showUserMenu();
            }
        }
    }

    private static void showGuestMenu() {
        System.out.println("\n🎭 GUEST MENU 🎭");
        System.out.println("═══════════════════");
        System.out.println("1. 👤 Register New Account");
        System.out.println("2. 🔐 Login");
        System.out.println("3. 🎬 View Movies");
        System.out.println("4. 🏢 View Theatres");
        System.out.println("5. 🎪 View Shows");
        System.out.println("6. 🔍 Search Movies by Genre");
        System.out.println("7. 📍 Search Theatres by City");
        System.out.println("8. ❌ Exit");
        System.out.print("\n👉 Enter your choice (1-8): ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                movieSystem.registerUser();
                break;
            case 2:
                movieSystem.loginUser();
                break;
            case 3:
                movieSystem.displayMovies();
                break;
            case 4:
                movieSystem.displayTheatres();
                break;
            case 5:
                movieSystem.displayShows();
                break;
            case 6:
                movieSystem.searchMoviesByGenre();
                break;
            case 7:
                movieSystem.searchTheatresByCity();
                break;
            case 8:
                System.out.println("👋 Thank you for using BookMyMovie!");
                System.exit(0);
                break;
            default:
                System.out.println("❌ Invalid choice! Please try again.");
        }

        pauseForUser();
    }


    private static void showUserMenu() {
        System.out.println("\n🎪 USER DASHBOARD 🎪");
        System.out.println("═════════════════════");
        System.out.println("1. 🎬 View All Movies");
        System.out.println("2. 🏢 View All Theatres");
        System.out.println("3. 🎪 View All Shows");
        System.out.println("4. 🎫 Book Tickets");
        System.out.println("5. 📋 My Bookings");
        System.out.println("6. ❌ Cancel Booking");
        System.out.println("7. 🔍 Advanced Search");
        System.out.println("8. 🚪 Logout");
        System.out.print("\n👉 Enter your choice (1-8): ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                movieSystem.displayMovies();
                showMovieSubMenu();
                break;
            case 2:
                movieSystem.displayTheatres();
                showTheatreSubMenu();
                break;
            case 3:
                movieSystem.displayShows();
                break;
            case 4:
                bookTicketsFlow();
                break;
            case 5:
                movieSystem.displayMyBookings();
                break;
            case 6:
                movieSystem.cancelBooking();
                break;
            case 7:
                showSearchMenu();
                break;
            case 8:
                movieSystem.logout();
                break;
            default:
                System.out.println("❌ Invalid choice! Please try again.");
        }

        pauseForUser();
    }


    private static void showMovieSubMenu() {
        System.out.println("\n🎬 MOVIE OPTIONS");
        System.out.println("═══════════════════");
        System.out.println("1. 📅 View shows for a specific movie");
        System.out.println("2. 🔙 Back to main menu");
        System.out.print("👉 Enter choice: ");

        int choice = getIntInput();
        if (choice == 1) {
            System.out.print("Enter Movie ID: ");
            int movieId = getIntInput();
            movieSystem.displayShowsByMovie(movieId);
        }
    }

    private static void showTheatreSubMenu() {
        System.out.println("\n🏢 THEATRE OPTIONS");
        System.out.println("════════════════════");
        System.out.println("1. 🎭 View screens for a specific theatre");
        System.out.println("2. 🔙 Back to main menu");
        System.out.print("👉 Enter choice: ");

        int choice = getIntInput();
        if (choice == 1) {
            System.out.print("Enter Theatre ID: ");
            int theatreId = getIntInput();
            movieSystem.displayScreensByTheatre(theatreId);
        }
    }

    private static void showSearchMenu() {
        System.out.println("\n🔍 SEARCH OPTIONS");
        System.out.println("═══════════════════");
        System.out.println("1. 🎭 Search Movies by Genre");
        System.out.println("2. 📍 Search Theatres by City");
        System.out.println("3. 🔙 Back to main menu");
        System.out.print("👉 Enter choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                movieSystem.searchMoviesByGenre();
                break;
            case 2:
                movieSystem.searchTheatresByCity();
                break;
        }
    }



    private static void bookTicketsFlow() {
        System.out.println("\n🎫 TICKET BOOKING PROCESS");
        System.out.println("═════════════════════════");
        System.out.println("Choose how you want to book:");
        System.out.println("1. 📋 View all shows and book");
        System.out.println("2. 🎬 Select movie first, then show");
        System.out.println("3. 🔙 Back to main menu");
        System.out.print("👉 Enter choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:

                movieSystem.bookTickets();
                break;
            case 2:

                movieBasedBooking();
                break;
        }
    }

    private static void movieBasedBooking() {
        System.out.println("\n🎬 SELECT MOVIE FOR BOOKING");
        movieSystem.displayMovies();
        System.out.print("\n👉 Enter Movie ID to see shows: ");
        int movieId = getIntInput();

        movieSystem.displayShowsByMovie(movieId);
        System.out.println("\nNow you can book from the shows above:");
        movieSystem.bookTickets();
    }



    private static int getIntInput() {
        try {
            int input = sc.nextInt();
            sc.nextLine(); // Consume newline
            return input;
        } catch (Exception e) {
            sc.nextLine(); // Clear invalid input
            System.out.println("❌ Please enter a valid number!");
            return -1;
        }
    }

    private static void pauseForUser() {
        System.out.println("\n📱 Press Enter to continue...");
        sc.nextLine();
        clearScreen();
    }

    private static void clearScreen() {
        // Clear screen for better user experience
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
        System.out.println("🎬 BookMyMovie System 🎬");
        System.out.println("═══════════════════════");
    }



    public static void insertSampleData() {
        System.out.println("\n🔧 SAMPLE DATA SETUP");
        System.out.println("═══════════════════════");
        System.out.println("This method can be used to insert sample data for testing.");
        System.out.println("You can add sample movies, theatres, screens, and shows here.");


        System.out.println("\n📝 Sample SQL Commands to run in your database:");
        System.out.println("INSERT INTO Movies (title, genre, language, duration, release_date, rating) VALUES");
        System.out.println("('Avengers: Endgame', 'Action', 'English', 181, '2025-08-01', 8.4),");
        System.out.println("('RRR', 'Action', 'Hindi', 187, '2025-07-15', 8.8),");
        System.out.println("('KGF Chapter 2', 'Action', 'Kannada', 168, '2025-08-10', 8.3);");

        System.out.println("\nINSERT INTO Theatres (name, city, address) VALUES");
        System.out.println("('PVR Phoenix Mall', 'Mumbai', 'Lower Parel, Mumbai'),");
        System.out.println("('INOX Forum Mall', 'Bangalore', 'Koramangala, Bangalore'),");
        System.out.println("('Cinepolis DLF Mall', 'Delhi', 'Saket, New Delhi');");

        System.out.println("\n💡 Run these commands in your MySQL database first!");
    }
}