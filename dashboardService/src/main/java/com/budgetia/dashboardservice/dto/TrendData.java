package com.budgetia.dashboardservice.dto;



public class TrendData {

    private String periodLabel;
    private Double income;
    private Double expense;
	public String getPeriodLabel() {
		return periodLabel;
	}
	public void setPeriodLabel(String periodLabel) {
		this.periodLabel = periodLabel;
	}
	public Double getIncome() {
		return income;
	}
	public void setIncome(Double income) {
		this.income = income;
	}
	public Double getExpense() {
		return expense;
	}
	public void setExpense(Double expense) {
		this.expense = expense;
	}

    // getters & setters
}

