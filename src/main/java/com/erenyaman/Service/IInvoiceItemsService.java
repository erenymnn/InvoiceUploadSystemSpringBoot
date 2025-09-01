package com.erenyaman.Service;

import com.erenyaman.dto.DtoInvoiceItems;
import com.erenyaman.dto.DtoInvoiceItemsIU;

import java.util.List;

public interface IInvoiceItemsService {

    public DtoInvoiceItems saveInvoiceItems(DtoInvoiceItemsIU invoiceItems);

    public List<DtoInvoiceItems> getAllInvoiceItems();

    public DtoInvoiceItems getInvoiceItemsById(Integer id);

    public void deleteInvoiceItems(Integer id);

    public DtoInvoiceItems updateInvoiceItems(Integer id,DtoInvoiceItemsIU dtoStudentIU);

}
