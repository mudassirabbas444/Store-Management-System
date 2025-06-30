
package Backend;
public class User {
    private long cnic;
    private String fullName;
    private String username;
    private String password;
    private String email;
    private String dob;
    private String country;

    // Constructor
    public User() {
        // Empty constructor
    }

    // Parameterized constructor
    public User(long cnic, String fullName, String username, String password, String email, String dob, String country) {
        this.cnic = cnic;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.dob = dob;
        this.country = country;
    }

    // Getter and Setter methods for each field
    public long getCnic() {
        return cnic;
    }

    public void setCnic(long cnic) {
        this.cnic = cnic;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}

