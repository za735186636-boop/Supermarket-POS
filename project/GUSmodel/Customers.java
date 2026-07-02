package project.GUSmodel;

import java.util.Date;

public class Customers extends Person {

    private String address;
    private Date creditDate;

    public Customers() {
    }

    public Customers(int personId, String name, String phoneNumber, String address, Date creditDate) {
        super(personId, name, phoneNumber);
        this.address = address;
        this.creditDate = creditDate;
    }

    public Customers(String address, Date creditDate) {
        this.address = address;
        this.creditDate = creditDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getCreditDate() {
        return creditDate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Customers{");
        sb.append("address=").append(address);
        sb.append(", creditDate=").append(creditDate);
        sb.append('}');
        return sb.toString();
    }

}
