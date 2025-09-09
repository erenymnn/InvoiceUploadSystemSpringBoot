package com.erenyaman.Exception;

public enum ErrorCode {
    // Customer Hataları
    CUSTOMER_ALREADY_EXISTS(100, "Bu Tc Kimlik numarasına ait zaten bir müşteri kayıtlı!"),
    CUSTOMER_NOT_FOUND(101, "Bu Tc Kimlik numarasına ait müşteri bulunamadı"),
    CUSTOMER_UPDATE_NOT_FOUND(102, "Güncellenecek müşteri bulunamadı"),
    CUSTOMER_DELETE_NOT_FOUND(103, "Silinecek müşteri bulunamadı"),

    // Invoice Hataları
    INVOICE_CUSTOMER_NOT_FOUND(201, "Bu Tc Kimlik numarasına ait müşteri bulunamadı (fatura kaydı için)"),
    INVOICE_NOT_FOUND(202, "Güncellenecek fatura bulunamadı"),
    INVOICE_DELETE_NOT_FOUND(203, "Silinecek fatura bulunamadı"),

    // InvoiceItems Hataları
    INVOICE_ITEM_NOT_FOUND(301, "Fatura kalemi bulunamadı"),
    INVOICE_ITEM_DELETE_NOT_FOUND(302, "Silinecek fatura kalemi bulunamadı"),
    INVOICE_ITEM_INVOICE_NOT_FOUND(303, "Bu fatura numarasına ait fatura bulunamadı (kalem kaydı için)"),

    // Items Hataları
    ITEM_NOT_FOUND(401, "Belirtilen ürün bulunamadı"),
    ITEM_DELETE_NOT_FOUND(402, "Silinecek ürün bulunamadı"),
    ITEM_ALREADY_EXISTS(403, "Bu isimde ürün zaten kayıtlı");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
