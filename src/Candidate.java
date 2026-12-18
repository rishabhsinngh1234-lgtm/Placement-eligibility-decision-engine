public class Candidate {
    private String name;
    private double percentage;
    private int backlock;
    private int graduationYear;

    public Candidate(String name, double percentage, int backlock, int graduationYear) {
        this.name = name;
        this.percentage = percentage;
        this.backlock = backlock;
        this.graduationYear = graduationYear;
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public int getBacklock() {
        return backlock;
    }

    public int getGraduationYear() {
        return graduationYear;
    }
    
}
