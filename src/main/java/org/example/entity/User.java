package org.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "user")
public class User extends BaseModel{
@NotNull(message = "name is requiered")
    @Size(min = 4,max = 50,message = "name must contain min 3 and max 50 char")
    @Pattern(regexp = "^[a-zA-Z0-9 ]*$",message = "NO SPECIAL CHAR ALLOWD")
    private String userName;
   @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@mail\\.com$",
            message = "Email must end with @mail.com")
    private String userEmail;
   @NotBlank
   @Size(min = 4,max = 15,message = "PASSWORD MUST CONTAIN MIN 4 AND MX 15 CHAR")
    private String  userPassword;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }
}
