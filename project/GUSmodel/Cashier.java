package project.GUSmodel;

public class Cashier extends Users {

    private String registerNo;

    public Cashier() {
    }

    public Cashier(int personId, String name, String phoneNumber, String userName, String password, String jobType,
            String registerNo) {
        super(personId, name, phoneNumber, userName, password, jobType);
        this.registerNo = registerNo;
    }

    public Cashier(String registerNo) {
        this.registerNo = registerNo;
    }

    public String getRegisterNo() {
        return registerNo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Cashier{");
        sb.append("registerNo=").append(registerNo);
        sb.append('}');
        return sb.toString();
    }

    

}


