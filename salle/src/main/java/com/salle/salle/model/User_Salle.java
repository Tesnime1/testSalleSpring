package com.salle.salle.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "user_salle")
public class User_Salle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="name",nullable=false)
     private String name;
    @Column(name="username", nullable=false)
    private String username;
   
    private String password;
    private String email;
   @Enumerated(EnumType.STRING)   // très important !
    private Role role;

 @OneToMany(mappedBy="user_Salle",cascade=CascadeType.ALL)
    private List<Reservation> reservations;

   public enum Role{
    ADMIN,
    CLIENT,
}
  public User_Salle() {}

    public User_Salle(String name,String username, String email , String password,Role role) {
        this.name=name;
        this.username=username;
        this.email=email;
        this.password= password;
        this.role = role;
    }


     public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
        public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

}
