package com.erenyaman.Controller.impl;

import com.erenyaman.Controller.IItemsController;
import com.erenyaman.Service.ItemsService;
import com.erenyaman.Dto.DtoItems;
import com.erenyaman.Dto.DtoItemsIU;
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

    @GetMapping("/detail/{name}")
    @Override
    public DtoItems getItemByName(@PathVariable(name = "name") String name) {
        return itemsService.getItemByName(name);
    }

    @DeleteMapping("/delete/{name}")
    @Override
    public void deleteItem(@PathVariable(name = "name")String name) {
      itemsService.deleteItem(name);
    }

    @PutMapping("/update/{name}")
    @Override
    public DtoItems updateItem(@PathVariable(name = "name")String name,@RequestBody  DtoItemsIU dtoItemsIU) {
        return itemsService.updateItem(name, dtoItemsIU);
    }
}
