package com.example.vitoraguiarcalculadora;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private List<Double> stack;
    private String currentInput;
    private boolean isNewInput;


    private Double n;
    private Double i;
    private Double pv;
    private Double fv;

    public Calculator() {
        stack = new ArrayList<>();
        currentInput = "0";
        isNewInput = true;
        n = null;
        i = null;
        pv = null;
        fv = null;
    }

    public void appendDigit(String digit) {
        if (isNewInput) {
            currentInput = digit;
            isNewInput = false;
        } else {
            currentInput += digit;
        }
    }

    public void addDecimalPoint() {
        if (isNewInput) {
            currentInput = "0.";
            isNewInput = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
    }

    public void enter() {
        try {
            double value = Double.parseDouble(currentInput);
            stack.add(0, value);
            if (stack.size() > 4) {
                stack.remove(stack.size() - 1);
            }
            isNewInput = true;
        } catch (NumberFormatException e) {

        }
    }

    public Double performOperation(String operation) {
        if (stack.size() < 2) {
            return null;
        }

        double b = stack.remove(0);
        double a = stack.remove(0);
        double result = 0.0;

        switch (operation) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                if (b != 0) {
                    result = a / b;
                } else {
                    return null;
                }
                break;
            default:
                return null;
        }

        stack.add(0, result);
        currentInput = String.valueOf(result);
        isNewInput = true;
        return result;
    }

    public void changeSign() {
        try {
            if (currentInput.equals("0")) {
                // Se for zero, não faz nada
                return;
            }

            if (currentInput.startsWith("-")) {
                // Se já é negativo, remove o sinal
                currentInput = currentInput.substring(1);
            } else {
                // Se é positivo, adiciona o sinal negativo
                currentInput = "-" + currentInput;
            }
        } catch (NumberFormatException e) {

        }
    }

    public void clear() {
        currentInput = "0";
        stack.clear();
        n = null;
        i = null;
        pv = null;
        fv = null;
        isNewInput = true;
    }

    public String getDisplay() {
        return currentInput;
    }

    public List<Double> getStack() {
        return stack;
    }


    public void setN() {
        try {
            n = Double.parseDouble(currentInput);
            enter(); // Push to stack
        } catch (NumberFormatException e) {
            // Handle error
        }
    }

    public void setI() {
        try {
            i = Double.parseDouble(currentInput) / 100.0;
            enter();
        } catch (NumberFormatException e) {

        }
    }

    public void setPV() {
        try {
            pv = Double.parseDouble(currentInput);
            enter();
        } catch (NumberFormatException e) {

        }
    }

    public void setFV() {
        try {
            fv = Double.parseDouble(currentInput);
            enter();
        } catch (NumberFormatException e) {

        }
    }

    public Double calculateFV() {
        if (pv != null && i != null && n != null) {
            // FV = -PV × (1 + i)^n (convenção financeira: PV negativo para investimento)
            fv = -pv * Math.pow(1 + i, n);
            currentInput = String.valueOf(fv);
            isNewInput = true;
            return fv;
        }
        return null;
    }

    public Double calculateN() {
        if (pv != null && i != null && fv != null) {
            // n = log(FV / -PV) / log(1 + i) (convenção financeira)
            n = Math.log(fv / -pv) / Math.log(1 + i);
            currentInput = String.valueOf(n);
            isNewInput = true;
            return n;
        }
        return null;
    }

    public Double calculateI() {
        if (pv != null && n != null && fv != null) {
            // i = (FV / -PV)^(1/n) - 1 (convenção financeira)
            i = (Math.pow(fv / -pv, 1.0 / n) - 1) * 100;
            currentInput = String.valueOf(i);
            isNewInput = true;
            return i;
        }
        return null;
    }

    public Double calculatePV() {
        if (i != null && n != null && fv != null) {
            // PV = -FV / (1 + i)^n (convenção financeira)
            pv = -fv / Math.pow(1 + i, n);
            currentInput = String.valueOf(pv);
            isNewInput = true;
            return pv;
        }
        return null;
    }


    public Double getN() {
        return n;
    }

    public Double getI() {
        return i;
    }

    public Double getPV() {
        return pv;
    }

    public Double getFV() {
        return fv;
    }
}