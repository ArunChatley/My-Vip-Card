package com.appzilla.myvipcard.Admin.Coupons;

public class CouponModel {
    private String code,Discount,type,uses,status,action;

    public CouponModel() {
    }

    public CouponModel(String code, String discount, String type, String uses, String status, String action) {
        this.code = code;
        Discount = discount;
        this.type = type;
        this.uses = uses;
        this.status = status;
        this.action = action;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDiscount() {
        return Discount;
    }

    public void setDiscount(String discount) {
        Discount = discount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUses() {
        return uses;
    }

    public void setUses(String uses) {
        this.uses = uses;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
