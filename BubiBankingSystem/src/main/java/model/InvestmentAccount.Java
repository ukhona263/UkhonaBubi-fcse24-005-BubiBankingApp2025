package model;

public class InvestmentAccount extends Account {
    private double riskLevel; // 1.0 = low, 5.0 = high

    public InvestmentAccount(int id, double riskLevel) {
        super(id);
        this.riskLevel = riskLevel;
    }

    public double calculateProjectedReturn(double years) {
        double rate = 0.05 + (riskLevel * 0.02);
        return balance * Math.pow(1 + rate, years);
    }

    @Override
    public String getAccountType() {
        return "Investment";
    }
}
