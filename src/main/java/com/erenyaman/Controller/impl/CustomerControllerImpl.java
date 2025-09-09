package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.ICustomerController;
import com.erenyaman.Service.ICustomerService;
import com.erenyaman.Dto.DtoCustomer;
import com.erenyaman.Dto.DtoCustomerIU;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/customer")
public class CustomerControllerImpl implements ICustomerController {

    @Autowired
    private ICustomerService customerService;

    @GetMapping("/list")
    @Override
    public List<DtoCustomer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
//Mantık: Entity’yi direkt dönmüyoruz, DTO ile client’a sadece gerekli alanları veriyoruz.
    //@RequestBody: Gelen JSON verisini DTO’ya map eder (DtoCustomerIU).
    //@valid (örneğin TCKN uzunluğu, boş isim kontrolü). yapar. kısıtlamalrı kontrol eder.→ DTO üzerinde doğrulama yapılır, yanlış veri girilirse Spring otomatik hata döner.
    @PostMapping("/save")
    @Override
    public DtoCustomer saveCustomer(@RequestBody @Valid DtoCustomerIU dtoCustomerIU) {
        return customerService.saveCustomer(dtoCustomerIU);
    }

    // TCKN ile çağırma
    @GetMapping("/detail/{tckn}")
    @Override
    public DtoCustomer getCustomerByTckn(@PathVariable("tckn") String tckn) {
        return customerService.getCustomerByTckn(tckn);
    }

    // TCKN ile güncelleme
    @PutMapping("/update/{tckn}")
    @Override
    public DtoCustomer updateCustomerByTckn(@PathVariable("tckn") String tckn,
                                            @RequestBody DtoCustomerIU dtoCustomerIU) {
        return customerService.updateCustomerByTckn(tckn, dtoCustomerIU);
    }

    // TCKN ile silme
    @DeleteMapping("/delete/{tckn}")
    @Override
    public void deleteCustomerByTckn(@PathVariable("tckn") String tckn) {
        customerService.deleteCustomerByTckn(tckn);
    }
}
