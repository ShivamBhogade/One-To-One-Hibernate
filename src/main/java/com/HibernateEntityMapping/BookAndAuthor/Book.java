package com.HibernateEntityMapping.BookAndAuthor;

import jakarta.persistence.*;
import jakarta.persistence.Table;

@Entity
@Table

public class Book {
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
    @Column
	String name;
    @Column
	int price;
    @Column
	int pages;
    //one to one mapping with Author
    @OneToOne(cascade = CascadeType.ALL)
    	@JoinColumn(name = "author_id", referencedColumnName = "id")
	Author author;
	public Book() {
		super();
	}
	public Book(int id, String name, int price, int pages, Author author) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.pages = pages;
		this.author = author;
	}
	public Book(String name, int price, int pages, Author author) {
		super();
		this.name = name;
		this.price = price;
		this.pages = pages;
		this.author = author;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getPages() {
		return pages;
	}
	public void setPages(int pages) {
		this.pages = pages;
	}
	public Author getAuthor() {
		return author;
	}
	public void setAuthor(Author author) {
		this.author = author;
	}
	
	//hashcode and equals methods
	@Override	
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((author == null) ? 0 : author.hashCode());
		result = prime * result + id;
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + pages;
		result = prime * result + price;
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		if (author == null) {
			if (other.author != null)
				return false;
		} else if (!author.equals(other.author))
			return false;
		if (id != other.id)
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (pages != other.pages)
			return false;
		if (price != other.price)
			return false;
		return true;
	}
	// toString method
	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", price=" + price + ", pages=" + pages + ", author=" + author
				+ "]";
		
}
}
	
