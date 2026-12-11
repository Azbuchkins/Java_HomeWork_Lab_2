package model;

public abstract class SkiPass {
    private static final double MIN_BASE_PRICE = 100.0;
    private static final double DEFAULT_MULTIPLIER = 1.0;
    private static final double THREE_DAYS_MULTIPLIER = 2.4;
    private static final double MORNING_MULTIPLIER = 0.8;

    private final String holderName;
    private final double basePrice;
    private String tariffType;
    private Instructor appliedInstructor = null;

    public SkiPass(String holderName, double basePrice, String tariffType) {
        this.holderName = holderName;
        if (basePrice <= 0) {
            System.out.println("[Предупреждение] Базовая цена ски-пасса не может быть <= 0. Принудительно установлено " + MIN_BASE_PRICE + " руб.");
            this.basePrice = MIN_BASE_PRICE;
        } else {
            this.basePrice = basePrice;
        }
        this.tariffType = tariffType;
    }

    public SkiPass(String holderName, double basePrice) {
        this(holderName, basePrice, "1 день");
    }

    protected double getTariffMultiplier() {
        return switch (tariffType) {
            case "1 день" -> DEFAULT_MULTIPLIER;
            case "3 дня" -> THREE_DAYS_MULTIPLIER;
            case "Утренний тариф" -> MORNING_MULTIPLIER;
            default -> {
                System.out.println("[Лог администратора] Передан неизвестный тариф '" + tariffType
                        + "' для клиента " + holderName + ". Применен базовый коэффициент 1.0.");
                yield DEFAULT_MULTIPLIER;
            }
        };
    }

    // Абстрактный метод базового расчета стоимости
    public abstract double calculateBillingPrice();

    // Перегрузки с инструктором (по умолчанию доступны для физ. лиц)
    public double calculateBillingPrice(Instructor instructor) {
        if (instructor == null) {
            return calculateBillingPrice();
        }
        this.appliedInstructor = instructor;
        return calculateBillingPrice() + instructor.getHourlyRate();
    }

    public double calculateBillingPrice(Instructor instructor, int hours) {
        if (instructor == null) {
            return calculateBillingPrice();
        }
        int validHours = hours;
        if (hours <= 0) {
            System.out.println("[Предупреждение] Некорректное число часов (" + hours + "). Установлен 1 час.");
            validHours = 1;
        }
        this.appliedInstructor = instructor;
        return calculateBillingPrice() + instructor.getHourlyRate() * validHours;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTariffType() {
        return tariffType;
    }

    public void setTariffType(String tariffType) {
        this.tariffType = tariffType;
    }

    public Instructor getAppliedInstructor() {
        return appliedInstructor;
    }
}