import java.util.Objects;

public abstract class MembershipPlan implements Billable {
    private String planCode;
    private String clientName;
    private int months;
    private double baseMonthlyFee;
    private boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    public abstract String getPlanType();

    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * 1.23;
    }

    public double calculateTotalNetPrice() {
        return calculateMonthlyNetPrice() * months;
    }

    public final void printSummary() {
        System.out.println("[" + getPlanType() + "] Code: " + planCode + " | Client: " + clientName);
        System.out.println("Monthly Net: " + calculateMonthlyNetPrice() + " | Gross: " + calculateMonthlyGrossPrice());
        System.out.println("Full Contract Value: " + calculateTotalNetPrice());
    }

    @Override
    public String toString() {
        return "Plan: " + planCode + " (" + clientName + "), Duration: " + months + " months";
    }

    public double getBaseMonthlyFee() {
        return baseMonthlyFee;
    }

    public boolean isAutoRenew() {
        return autoRenew;
    }

    public int getMonths() {
        return months;
    }

    public String getPlanCode() {
        return planCode;
    }

    public String getClientName() {
        return clientName;
    }
}