package com.sap.dto;
import java.util.List;

public class PramaryPackDTO {

    private int planId;
    private int locCode;
    private String lineNo;
    private String batchNo;
    private String prodCode;
    private String prodName;
    private double prodSize;
    private String packType;
    private String mrpBatchNo;
    private String couponSize;
    private String lineType;
    private List<PackDetail> packDetails;

    // Getters and Setters
    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public int getLocCode() {
        return locCode;
    }

    public void setLocCode(int locCode) {
        this.locCode = locCode;
    }

    public String getLineNo() {
        return lineNo;
    }

    public void setLineNo(String lineNo) {
        this.lineNo = lineNo;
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

    public double getProdSize() {
        return prodSize;
    }

    public void setProdSize(double prodSize) {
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

    public String getCouponSize() {
        return couponSize;
    }

    public void setCouponSize(String couponSize) {
        this.couponSize = couponSize;
    }

    public String getLineType() {
        return lineType;
    }

    public void setLineType(String lineType) {
        this.lineType = lineType;
    }

    public List<PackDetail> getPackDetails() {
        return packDetails;
    }

    public void setPackDetails(List<PackDetail> packDetails) {
        this.packDetails = packDetails;
    }

    // Inner DTO class for packDetails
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
