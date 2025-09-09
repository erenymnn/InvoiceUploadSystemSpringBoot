package com.erenyaman.Service;

import com.erenyaman.Dto.DtoInvoices;
import com.erenyaman.Dto.DtoInvoicesIU;

import java.util.List;

public interface IInvoicesService {

    DtoInvoices saveInvoice(DtoInvoicesIU invoice);

    List<DtoInvoices> getAllInvoices();

    DtoInvoices updateInvoice(String series, DtoInvoicesIU dtoInvoicesIU);

    // Series ile fatura silme
    void deleteInvoice(String series);

    // İsteğe bağlı: Series ile faturayı getirme
   List<DtoInvoices> getInvoicesByCustomerTckn(String tckn);
}
