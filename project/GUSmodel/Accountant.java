package project.GUSmodel;

public class Accountant extends Users {

    private String profLicense;

    public Accountant() {
    }

    public Accountant(int personId, String name, String phoneNumber, String userName, String password, String jobType,
            String profLicense) {
        super(personId, name, phoneNumber, userName, password, jobType);
        this.profLicense = profLicense;
    }

    public Accountant(String profLicense) {
        this.profLicense = profLicense;
    }

    public String getProfLicense() {
        return profLicense;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Accountant{");
        sb.append("profLicense=").append(profLicense);
        sb.append('}');
        return sb.toString();
    }

    

}
