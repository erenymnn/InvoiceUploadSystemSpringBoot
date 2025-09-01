package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.IInvoiceItemsControlller;
import com.erenyaman.Service.IInvoiceItemsService;
import com.erenyaman.dto.DtoInvoiceItems;
import com.erenyaman.dto.DtoInvoiceItemsIU;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/InvoiceItems")
public class InvoicesItemsControllerImpl implements IInvoiceItemsControlller {

    @Autowired
    private IInvoiceItemsService invoiceItemsService;

    @PostMapping(path = "/save")
    @Override
    public DtoInvoiceItems saveInvoiceItems(@RequestBody @Valid DtoInvoiceItemsIU dtoInvoiceItemsIU) {
        return invoiceItemsService.saveInvoiceItems(dtoInvoiceItemsIU);
    }

    @GetMapping(path = "/list")
    @Override
    public List<DtoInvoiceItems> getAllInvoiceItems() {
        return invoiceItemsService.getAllInvoiceItems();
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoInvoiceItems getInvoiceItemsById(@PathVariable(name = "id") Integer id) {
        return invoiceItemsService.getInvoiceItemsById(id);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteInvoiceItems(@PathVariable (name = "id") Integer id) {
   invoiceItemsService.deleteInvoiceItems(id);
    }

    @PutMapping(path = "/update/{id}")
    @Override
    public DtoInvoiceItems updateInvoiceItems(@PathVariable(name = "id")Integer id, @RequestBody DtoInvoiceItemsIU dtoInvoiceItemsIU) {
        return invoiceItemsService.updateInvoiceItems(id, dtoInvoiceItemsIU);
    }
}
