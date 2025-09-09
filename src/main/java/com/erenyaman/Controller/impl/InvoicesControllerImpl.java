package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.IInvoicesController;
import com.erenyaman.Service.IInvoicesService;
import com.erenyaman.Dto.DtoInvoices;
import com.erenyaman.Dto.DtoInvoicesIU;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//restcontroller otomatik json formatında veri dondurur.
@RestController
@RequestMapping("/rest/api/invoice")
public class InvoicesControllerImpl implements IInvoicesController {

    @Autowired
    private IInvoicesService invoiceService;

    // Yeni fatura kaydet
    @PostMapping("/save")
    @Override
    public DtoInvoices saveInvoice(@RequestBody @Valid DtoInvoicesIU invoiceIU) {
        return invoiceService.saveInvoice(invoiceIU);
    }

    // Tüm faturaları listele
    @GetMapping("/list")
    @Override
    public List<DtoInvoices> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    // Fatura güncelle
    @PutMapping("/update/{series}")
    @Override
    public DtoInvoices updateInvoice(@PathVariable("series") String series,
                                     @RequestBody DtoInvoicesIU dtoInvoicesIU) {
        return invoiceService.updateInvoice(series, dtoInvoicesIU);
    }

    // TCKN ile faturaları getir
    @GetMapping("/detail/{tckn}")
    @Override
    public List<DtoInvoices> getInvoicesByCustomerTckn(@PathVariable("tckn") String tckn) {
        return invoiceService.getInvoicesByCustomerTckn(tckn);
    }

    // Series ile fatura sil
    @DeleteMapping("/delete/{series}")
    @Override
    public void deleteInvoice(@PathVariable("series") String series) {
        try {
            invoiceService.deleteInvoice(series);
        } catch (IllegalArgumentException e) {
            // Burada basitçe exception fırlatıyoruz
            throw new RuntimeException("Silme işlemi başarısız: " + e.getMessage());
        }
    }
}
