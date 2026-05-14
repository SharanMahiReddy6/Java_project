package model;
import java.util.regex.Pattern;
public class Customer {
    private String fname;
    private String lname;
    private String emailid;


    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final Pattern pattern = Pattern.compile(EMAIL_REGEX);

    public Customer(String fname, String lname, String emailid) {
        if (!pattern.matcher(emailid).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + emailid);
        }
        this.fname = fname;
        this.lname = lname;
        this.emailid = emailid;
        System.out.println("New customer created: " + fname + " " + lname);
    }
    public String getFirstName() {
        return fname;
    }

    public String getLastName() {
        return lname;
    }

    public String getEmail() {
        return emailid;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Customer)) return false;
        Customer other = (Customer) obj;
        return emailid.equalsIgnoreCase(other.emailid);
    }

    @Override
    public int hashCode() {
        return emailid.toLowerCase().hashCode();
    }
    @Override
    public String toString() {
        return "Customer{" +
                "Name='" + fname + " " + lname + '\'' +
                ", Email='" + emailid + '\'' +
                '}';
    }
}
