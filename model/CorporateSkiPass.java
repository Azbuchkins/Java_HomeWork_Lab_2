package model;

public class CorporateSkiPass extends SkiPass {
    private final int activePassesCount;

    public CorporateSkiPass(String holderName, double basePrice, String tariffType, int activePassesCount) {
        super(holderName, basePrice, tariffType);
        if (activePassesCount < 1) {
            System.out.println("[Предупреждение] Количество корпоративных ски-пассов не может быть меньше 1. Установлено 1.");
            this.activePassesCount = 1;
        } else {
            this.activePassesCount = activePassesCount;
        }
    }

    public int getActivePassesCount() {
        return activePassesCount;
    }

    @Override
    public double calculateBillingPrice() {
        return (getBasePrice() * getTariffMultiplier()) * activePassesCount;
    }

    @Override
    public double calculateBillingPrice(Instructor instructor) {
        System.out.println("[Предупреждение] Для корпоративного тарифа (" + getHolderName()
                + ") индивидуальный инструктор не применяется. Возвращена стандартная стоимость.");
        return calculateBillingPrice();
    }

    @Override
    public double calculateBillingPrice(Instructor instructor, int hours) {
        System.out.println("[Предупреждение] Для корпоративного тарифа (" + getHolderName()
                + ") индивидуальный инструктор не применяется. Возвращена стандартная стоимость.");
        return calculateBillingPrice();
    }
}