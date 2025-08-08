package dev.example.HelloWorld.Models;

public class User {
   private String name;
   private Long age;
   private String email;
    public User(String name, Long age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }



    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
