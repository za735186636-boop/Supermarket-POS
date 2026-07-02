package project.GUSmodel;

public class Manager extends Users {

    private String authorityLevel;

    public Manager() {
    }

    public Manager(int personId, String name, String phoneNumber, String userName, String password, String jobType,
            String authorityLevel) {
        super(personId, name, phoneNumber, userName, password, jobType);
        this.authorityLevel = authorityLevel;
    }

    public Manager(String authorityLevel) {
        this.authorityLevel = authorityLevel;
    }

    public String getAuthorityLevel() {
        return authorityLevel;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Manager{");
        sb.append("authorityLevel=").append(authorityLevel);
        sb.append('}');
        return sb.toString();
    }

    
}
