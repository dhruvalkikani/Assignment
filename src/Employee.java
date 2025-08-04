public class Employee {
    private String employeeName;
    private int age ;
    private float joiningPercentage;
    private String city;
    private char performanceGrade;

    public Employee (String employeeName, int age,String city ,float joiningPercentage){
        this.employeeName = employeeName;
        this.age = age;
        this.city = city;
        this.joiningPercentage = joiningPercentage;
    }


    public void printEmployeeDetails (String companyName)
    {
        System.out.println("Welcome to " + companyName + "!");
        System.out.println("Employee: " + employeeName + " | Age: " + age + " | City: " + city);
        System.out.println("Joining Percentage: " + joiningPercentage);
        System.out.println("Performance Grade: " + ratingSystem(86.7f));
        System.out.println("HR Feedback: Strong Start\n");
    }

    public static char ratingSystem (float joiningPercentage)
    {
        if (joiningPercentage > 90) return 'A';
        else if (joiningPercentage >= 75) return 'B';
        else if (joiningPercentage >= 60) return 'C';
        else return 'D';
    }

}


