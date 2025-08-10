package org.example.bookscrudrestapi.Entity;

import jakarta.persistence.*;
import jdk.jfr.Name;

import java.util.Date;


@Entity
@Table(name = "books")
public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private  int id;
    @Column(name = "bookname")
    private String bookName;
    @Column(name = "author")
    private String authorName;
    @Column(name = "countity")
    private int countity;
    @Column(name = "price")
    private double price;
    @Column(name = "in_date")
    private Date inDate;

    // Default constructor
    public Books() {

    }
    public Books(String bookName, String authorName, int countity, double price, Date inDate) {
        this.bookName = bookName;
        this.authorName = authorName;
        this.countity = countity;
        this.price = price;
        this.inDate = inDate;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public int getCountity() {
        return countity;
    }

    public void setCountity(int countity) {
        this.countity = countity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Date getInDate() {
        return inDate;
    }

    public void setInDate(Date inDate) {
        this.inDate = inDate;
    }
}
