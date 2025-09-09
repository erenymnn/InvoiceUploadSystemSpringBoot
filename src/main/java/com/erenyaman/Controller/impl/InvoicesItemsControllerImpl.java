package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.IInvoiceItemsControlller;
import com.erenyaman.Service.IInvoiceItemsService;
import com.erenyaman.Dto.DtoInvoiceItems;
import com.erenyaman.Dto.DtoInvoiceItemsIU;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/InvoiceItems")
public class InvoicesItemsControllerImpl implements IInvoiceItemsControlller {

    @Autowired
    private IInvoiceItemsService invoiceItemsService;

    // Yeni invoiceItems ekle (series ile ilişkilendir)
    @PostMapping(path = "/save/{series}")
    @Override
    public DtoInvoiceItems saveInvoiceItems(@RequestBody @Valid DtoInvoiceItemsIU dtoInvoiceItemsIU,
                                            @PathVariable("series") String series) {
        return invoiceItemsService.saveInvoiceItems(dtoInvoiceItemsIU, series);
    }

    // Tüm invoiceItems listesi, item boş
    @GetMapping(path = "/list")
    @Override
    public List<DtoInvoiceItems> getAllInvoiceItems() {
        return invoiceItemsService.getAllInvoiceItems();
    }

    // Belirli series için invoiceItems, item dolu
    @GetMapping(path = "/detail/{series}")
    @Override
    public DtoInvoiceItems getInvoiceItemsBySeries(@PathVariable("series") String series) {
        return invoiceItemsService.getInvoiceItemsBySeries(series);
    }

    // Series ile silme
    @DeleteMapping("/delete/{series}")
    @Override
    public void deleteInvoiceItems(@PathVariable("series") String series) {
        invoiceItemsService.deleteInvoiceItems(series);
    }

    // Series ile güncelleme
    @PutMapping(path = "/update/{series}")
    @Override
    public DtoInvoiceItems updateInvoiceItems(@PathVariable("series") String series,
                                              @RequestBody DtoInvoiceItemsIU dtoInvoiceItemsIU) {
        return invoiceItemsService.updateInvoiceItems(series, dtoInvoiceItemsIU);
    }
}
