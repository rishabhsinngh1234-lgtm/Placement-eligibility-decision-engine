public class Job {
    private String company;
    private String role;
    private double minimumPercentage;
    private double maximumBacklock;
    private int requiredGraduationYear;

    public Job(String company, String role, double minPercentage, double maxBacklock, int requiredGraduationYear) {
        this.company = company;
        this.role = role;
        this.minimumPercentage = minPercentage;
        this.maximumBacklock = maxBacklock;
        this.requiredGraduationYear = requiredGraduationYear;
    }

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public double getMinimumPercentage() {
        return minimumPercentage;
    }

    public double getMaximumBacklock() {
        return maximumBacklock;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }

    
    
}
