package com.pokemon_backend.domain;

import com.pokemon_backend.OperationNotSupported;

public class Operation {
    private String id;
    private String sign;
    private double left_operator;
    private double right_operator;

    private double result;

    public Operation(String id, String sign, double left_operator, double right_operator, double result) {
        this.id = id;
        this.sign = sign;
        this.left_operator = left_operator;
        this.right_operator = right_operator;
        this.result = result;
    }

    public Operation(String sign, double left_operator, double right_operator) {
        this.id = "1";
        this.sign = sign;
        this.left_operator = left_operator;
        this.right_operator = right_operator;
        this.calculate();
    }

    public String getId() {
        return id;
    }

    public String getSign() {
        return sign;
    }

    public double getLeft_operator() {
        return left_operator;
    }

    public double getRight_operator() {
        return right_operator;
    }

    public double getResult() {
        return result;
    }


    public void calculate() throws OperationNotSupported {
        switch (sign) {
            case "sum":
                result = left_operator + right_operator;
                break;
            case "substract":
                result = left_operator - right_operator;
                break;
            case "mult":
                result = left_operator * right_operator;
                break;
            case "div":
                result = left_operator / right_operator;
                break;
            default:
                throw new OperationNotSupported(sign);
        }
    }
}
