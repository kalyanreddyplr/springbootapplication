package com.sap.dto;

import java.util.List;

public class CasePackingRequestDTO {

    private int planId;
    private String locCode;
    private String lineNo;
    private String caseBarcode;
    private String batchNo;
    private String prodCode;
    private String prodName;
    private String prodSize;
    private String packType;
    private String mrpBatchNo;
    private String applyCoupon;
    private String couponSize;
    private List<PackDetail> packDetails;

    // Getters and Setters

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getLocCode() {
        return locCode;
    }

    public void setLocCode(String locCode) {
        this.locCode = locCode;
    }

    public String getLineNo() {
        return lineNo;
    }

    public void setLineNo(String lineNo) {
        this.lineNo = lineNo;
    }

    public String getCaseBarcode() {
        return caseBarcode;
    }

    public void setCaseBarcode(String caseBarcode) {
        this.caseBarcode = caseBarcode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getProdCode() {
        return prodCode;
    }

    public void setProdCode(String prodCode) {
        this.prodCode = prodCode;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public String getProdSize() {
        return prodSize;
    }

    public void setProdSize(String prodSize) {
        this.prodSize = prodSize;
    }

    public String getPackType() {
        return packType;
    }

    public void setPackType(String packType) {
        this.packType = packType;
    }

    public String getMrpBatchNo() {
        return mrpBatchNo;
    }

    public void setMrpBatchNo(String mrpBatchNo) {
        this.mrpBatchNo = mrpBatchNo;
    }

    public String getApplyCoupon() {
        return applyCoupon;
    }

    public void setApplyCoupon(String applyCoupon) {
        this.applyCoupon = applyCoupon;
    }

    public String getCouponSize() {
        return couponSize;
    }

    public void setCouponSize(String couponSize) {
        this.couponSize = couponSize;
    }

    public List<PackDetail> getPackDetails() {
        return packDetails;
    }

    public void setPackDetails(List<PackDetail> packDetails) {
        this.packDetails = packDetails;
    }

    // Nested static class for PackDetail
    public static class PackDetail {
        private String couponNo;
        private String labelCode;

        public String getCouponNo() {
            return couponNo;
        }

        public void setCouponNo(String couponNo) {
            this.couponNo = couponNo;
        }

        public String getLabelCode() {
            return labelCode;
        }

        public void setLabelCode(String labelCode) {
            this.labelCode = labelCode;
        }
    }
}

