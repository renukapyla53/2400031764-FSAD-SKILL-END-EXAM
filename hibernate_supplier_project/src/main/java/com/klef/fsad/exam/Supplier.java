package com.klef.fsad.exam;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "supplier")
public class Supplier {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;

 private String name;
 private String description;

 @Temporal(TemporalType.DATE)
 private Date date;

 private String status;
 private String email;
 private String phone;

 public Supplier() {}

 public Supplier(String name, String description, Date date,
                 String status, String email, String phone) {
     this.name = name;
     this.description = description;
     this.date = date;
     this.status = status;
     this.email = email;
     this.phone = phone;
 }

 public int getId() { return id; }

 public String getName() { return name; }
 public void setName(String name) { this.name = name; }

 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }

 public Date getDate() { return date; }
 public void setDate(Date date) { this.date = date; }

 public String getStatus() { return status; }
 public void setStatus(String status) { this.status = status; }

 public String getEmail() { return email; }
 public void setEmail(String email) { this.email = email; }

 public String getPhone() { return phone; }
 public void setPhone(String phone) { this.phone = phone; }
}
