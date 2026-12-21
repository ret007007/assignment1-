package library;

public class Librarian {
    private String name;
    private int shiftHours;
    private double hourlyRate;

    public Librarian() {
        this.name = "Unknown";
        this.shiftHours = 8;
        this.hourlyRate = 10.0;
    }

    public Librarian(String name, int shiftHours, double hourlyRate) {
        this.name = name;
        setShiftHours(shiftHours);
        setHourlyRate(hourlyRate);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getShiftHours() {
        return shiftHours;
    }

    public void setShiftHours(int shiftHours) {
        if (shiftHours > 0 && shiftHours <= 12) {
            this.shiftHours = shiftHours;
        } else {
            System.out.println("Invalid shift hours. Must be between 1 and 12.");
            this.shiftHours = 8;
        }
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate > 0) {
            this.hourlyRate = hourlyRate;
        } else {
            System.out.println("Invalid hourly rate. Must be greater than 0.");
            this.hourlyRate = 10.0;
        }
    }


    public double calculateDailyPay() {
        return shiftHours * hourlyRate;
    }


    public void giveRaise(double amount) {
        if (amount > 0) {
            this.hourlyRate += amount;
            System.out.println(name + " received a raise of $" + amount + "/hr.");
        } else {
            System.out.println("Raise amount must be positive.");
        }
    }
}