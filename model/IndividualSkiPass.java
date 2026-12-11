package model;

public class IndividualSkiPass extends SkiPass {
    public IndividualSkiPass(String holderName, double basePrice, String tariffType) {
        super(holderName, basePrice, tariffType);
    }

    public IndividualSkiPass(String holderName, double basePrice) {
        super(holderName, basePrice);
    }

    @Override
    public double calculateBillingPrice() {
        return getBasePrice() * getTariffMultiplier();
    }
}