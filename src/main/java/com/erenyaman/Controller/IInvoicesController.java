package com.erenyaman.Controller;

import com.erenyaman.Dto.DtoInvoices;
import com.erenyaman.Dto.DtoInvoicesIU;
import java.util.List;

public interface IInvoicesController {

    //IU demek ınsert update demek. kaydet güncelle kullanıcıdan gelen veri
    DtoInvoices saveInvoice(DtoInvoicesIU invoice);

    List<DtoInvoices> getAllInvoices();

    DtoInvoices updateInvoice(String series, DtoInvoicesIU dtoInvoicesIU);

    // Series ile fatura silme
    void deleteInvoice(String series);

    // İsteğe bağlı: Series ile faturayı getirme
   List<DtoInvoices> getInvoicesByCustomerTckn(String tckn);
}
