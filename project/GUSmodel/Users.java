
package project.GUSmodel;


public class Users extends Person {

    protected String userName;
    protected String password;
    protected String jobType;

    public Users() {
    }

    public Users(int personId, String name, String phoneNumber, String userName, String password, String jobType) {
        super(personId, name, phoneNumber);
        this.userName = userName;
        this.password = password;
        this.jobType = jobType;
    }

    public Users(String userName, String password, String jobType) {
        this.userName = userName;
        this.password = password;
        this.jobType = jobType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getJobType() {
        return jobType;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Users{");
        sb.append("userName=").append(userName);
        sb.append(", jobType=").append(jobType);
        sb.append('}');
        return sb.toString();
    }

}
