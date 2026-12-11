package model;

public class Instructor {
    private final String instructorName;
    private double hourlyRate;

    public Instructor(String instructorName, double hourlyRate) {
        this.instructorName = instructorName;
        setHourlyRate(hourlyRate);
    }

    public String getInstructorName() {
        return instructorName;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) {
            System.out.println("[Предупреждение] Ставка инструктора не может быть отрицательной. Установлено 0.0 руб.");
            this.hourlyRate = 0.0;
        } else {
            this.hourlyRate = hourlyRate;
        }
    }

    @Override
    public String toString() {
        return instructorName + " (" + String.format("%.2f", hourlyRate) + " руб./ч)";
    }
}