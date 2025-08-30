package entity;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Show {
    private int showId;
    private int movieId;
    private int screenId;
    private LocalDateTime showTime;
    private BigDecimal price;


    public Show() {}


    public Show(int movieId, int screenId, LocalDateTime showTime, BigDecimal price) {
        this.movieId = movieId;
        this.screenId = screenId;
        this.showTime = showTime;
        this.price = price;
    }

    public Show(int showId, int movieId, int screenId, LocalDateTime showTime, BigDecimal price) {
        this.showId = showId;
        this.movieId = movieId;
        this.screenId = screenId;
        this.showTime = showTime;
        this.price = price;
    }


    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public int getScreenId() { return screenId; }
    public void setScreenId(int screenId) { this.screenId = screenId; }

    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    @Override
    public String toString() {
        return "Show{" +
                "showId=" + showId +
                ", movieId=" + movieId +
                ", screenId=" + screenId +
                ", showTime=" + showTime +
                ", price=" + price +
                '}';
    }
}