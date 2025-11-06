
package com.example.demo.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.Date;
@Entity
@Table(name = "products")
public class Product {
  
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
  
   @NotBlank(message = "產品名稱不能為空")
   @Size(max = 100, message = "產品名稱長度不能超過100字")
   private String name;
  
   @Size(max = 500, message = "描述長度不能超過500字")
   private String description;
  
   @NotNull(message = "價格不能為空")
   @PositiveOrZero(message = "價格必須大於等於0")
   private Double price;
  
   @Temporal(TemporalType.TIMESTAMP)
   private Date createdAt = new Date();
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Date getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
}

