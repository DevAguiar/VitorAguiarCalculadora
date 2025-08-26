package com.example.vitoraguiarcalculadora;

public class FinancialCalculator {
    public static double calculateFV(double pv, double i, double n) {
        return pv * Math.pow(1 + i, n);
    }

    public static double calculatePV(double fv, double i, double n) {
        return fv / Math.pow(1 + i, n);
    }

    public static double calculateN(double pv, double fv, double i) {
        return Math.log(fv / pv) / Math.log(1 + i);
    }

    public static double calculateI(double pv, double fv, double n) {
        return Math.pow(fv / pv, 1.0 / n) - 1;
    }
}