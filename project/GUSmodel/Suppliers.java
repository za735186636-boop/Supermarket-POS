package project.GUSmodel;

public class Suppliers extends Person {

    private String companyName;
    private String comRegNo;

    public Suppliers() {
    }

    public Suppliers(int personId, String name, String phoneNumber, String companyName, String comRegNo) {
        super(personId, name, phoneNumber);
        this.companyName = companyName;
        this.comRegNo = comRegNo;
    }

    public Suppliers(String companyName, String comRegNo) {
        this.companyName = companyName;
        this.comRegNo = comRegNo;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getComRegNo() {
        return comRegNo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Suppliers{");
        sb.append("companyName=").append(companyName);
        sb.append(", comRegNo=").append(comRegNo);
        sb.append('}');
        return sb.toString();
    }

}
