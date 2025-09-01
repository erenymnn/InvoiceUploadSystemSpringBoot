package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.IInvoicesController;
import com.erenyaman.Service.IInvoicesService;
import com.erenyaman.dto.DtoInvoices;
import com.erenyaman.dto.DtoInvoicesIU;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/invoice")
public class InvoicesControllerImpl implements IInvoicesController {

    @Autowired
    private IInvoicesService invoiceService;

    @PostMapping(path = "/save")
    @Override
    public DtoInvoices saveInvoices(@RequestBody @Valid DtoInvoicesIU dtoInvoicesIU) {

        return invoiceService.saveInvoice(dtoInvoicesIU);


    }

    @GetMapping("/list")
    @Override
    public List<DtoInvoices> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @GetMapping("/list/{id}")
    @Override
    public DtoInvoices getInvoiceById(@PathVariable(name = "id") Integer id) {
        return invoiceService.getInvoiceById(id);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteInvoice(@PathVariable(name = "id")Integer id) {
    invoiceService.deleteInvoice(id);
    }
    @PutMapping("/update/{id}")
    @Override
    public DtoInvoices updateInvoice(@PathVariable(name = "id")Integer id, @RequestBody DtoInvoicesIU dtoInvoicesIU) {
        return invoiceService.updateInvoice(id, dtoInvoicesIU);
    }


}
