package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.ICustomerController;
import com.erenyaman.Repository.CustomersRepository;
import com.erenyaman.Service.ICustomerService;
import com.erenyaman.dto.DtoCustomer;
import com.erenyaman.dto.DtoCustomerIU;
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

    @PostMapping("/save")
    @Override
    public DtoCustomer saveCustomer(@RequestBody @Valid DtoCustomerIU dtoCustomerIU) {
        return customerService.saveCustomer(dtoCustomerIU);
    }

    @GetMapping("/list/{id}")
    @Override
    public DtoCustomer getCustomerById(@PathVariable(name = "id") Integer id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/update/{id}")
    @Override
    public DtoCustomer updateCustomer(@PathVariable(name = "id") Integer id,@RequestBody DtoCustomerIU dtoCustomerIU) {
        return customerService.updateCustomer(id,dtoCustomerIU);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteCustomer(@PathVariable(name = "id") Integer id) {
      customerService.deleteCustomer(id);
    }
}
