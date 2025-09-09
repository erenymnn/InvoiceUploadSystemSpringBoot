package com.erenyaman.Service;

import com.erenyaman.Dto.DtoInvoiceItems;
import com.erenyaman.Dto.DtoInvoiceItemsIU;

import java.util.List;

public interface IInvoiceItemsService {

    DtoInvoiceItems saveInvoiceItems(DtoInvoiceItemsIU invoiceItemsIU, String series);

    List<DtoInvoiceItems> getAllInvoiceItems();

    DtoInvoiceItems getInvoiceItemsBySeries(String series);

    void deleteInvoiceItems(String series);

    DtoInvoiceItems updateInvoiceItems(String series, DtoInvoiceItemsIU dtoInvoiceItemsIU);
}
