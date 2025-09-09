package com.erenyaman.Controller;

import com.erenyaman.Dto.DtoInvoiceItems;
import com.erenyaman.Dto.DtoInvoiceItemsIU;

import java.util.List;

public interface IInvoiceItemsControlller {

    // Yeni InvoiceItems ekleme, hangi fatura(series) ile ilişkili olduğu belirtiliyor
    DtoInvoiceItems saveInvoiceItems(DtoInvoiceItemsIU invoiceItemsIU, String series);

    // Tüm invoiceItems listesi, item boş gelecek
    List<DtoInvoiceItems> getAllInvoiceItems();

    // Belirli bir series için invoiceItems, item dolu gelecek
    DtoInvoiceItems getInvoiceItemsBySeries(String series);

    // Series üzerinden silme
    void deleteInvoiceItems(String series);

    // Series üzerinden güncelleme
    DtoInvoiceItems updateInvoiceItems(String series, DtoInvoiceItemsIU dtoInvoiceItemsIU);
}
