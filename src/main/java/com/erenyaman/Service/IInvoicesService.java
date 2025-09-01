package com.erenyaman.Service;

import com.erenyaman.dto.DtoInvoices;
import com.erenyaman.dto.DtoInvoicesIU;

import java.util.List;

public interface IInvoicesService {

    public DtoInvoices saveInvoice(DtoInvoicesIU invoice);

   public List<DtoInvoices> getAllInvoices();

   public DtoInvoices getInvoiceById(Integer id);

   public void deleteInvoice(Integer id);

   public DtoInvoices updateInvoice(Integer id,DtoInvoicesIU dtoInvoicesIU);
}
