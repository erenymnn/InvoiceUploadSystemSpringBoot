package com.erenyaman.Controller;

import  java.util.List;

import com.erenyaman.dto.DtoInvoices;
import com.erenyaman.dto.DtoInvoicesIU;

import java.util.List;

public interface IInvoicesController {

    public DtoInvoices saveInvoices(DtoInvoicesIU dtoInvoicesIU);

    public List<DtoInvoices> getAllInvoices();

    public DtoInvoices getInvoiceById(Integer id);

    public void deleteInvoice(Integer id);

    public DtoInvoices updateInvoice(Integer id,DtoInvoicesIU dtoInvoicesIU);
}
