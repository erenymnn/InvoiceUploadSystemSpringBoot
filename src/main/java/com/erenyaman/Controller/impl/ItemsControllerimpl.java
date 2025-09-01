package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.IItemsController;
import com.erenyaman.Service.ItemsService;
import com.erenyaman.dto.DtoItems;
import com.erenyaman.dto.DtoItemsIU;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/Items")
public class ItemsControllerimpl implements IItemsController {

    @Autowired
    private ItemsService itemsService;
 // @RequestBody @Valid bunlar  requestbody gelen jsonu otomatik olarak o nesneeye çevirir valid ise Eğer doğrulama başarısız olursa 400 Bad Request döner. DTO veya Entity üzerinde tanımlı validation anotasyonlarını kontrol eder (@NotNull, @NotEmpty, @Siz
    @PostMapping("/save")
    @Override
    public DtoItems saveItem(@RequestBody @Valid DtoItemsIU DtoItemsIU) {
        return itemsService.saveItem(DtoItemsIU);
    }
    @GetMapping("/list")
    @Override
    public List<DtoItems> getAllItems() {
        return itemsService.getAllItems();
    }

    @GetMapping("/list/{id}")
    @Override
    public DtoItems getItemById(@PathVariable(name = "id") Integer id) {
        return itemsService.getItemById(id);
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteItem(@PathVariable(name = "id")Integer id) {
   itemsService.deleteItem(id);
    }

    @PutMapping("/update/{id}")
    @Override
    public DtoItems updateItem(@PathVariable(name = "id")Integer id,@RequestBody  DtoItemsIU dtoItemsIU) {
        return itemsService.updateItem(id, dtoItemsIU);
    }
}
