package com.erenyaman.Service.impl;

import com.erenyaman.Repository.ItemsRepository;
import com.erenyaman.Service.ItemsService;
import com.erenyaman.dto.DtoItems;
import com.erenyaman.dto.DtoItemsIU;
import com.erenyaman.entites.Items;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ItemsServiceImpl implements ItemsService {

    @Autowired
    private ItemsRepository itemsRepository;

    @Override
    public DtoItems saveItem(DtoItemsIU Items) {
       DtoItems dtoItems = new DtoItems();
        Items items = new Items();
        BeanUtils.copyProperties(Items, items);
          Items  dbItems  = itemsRepository.save(items);
          BeanUtils.copyProperties(dbItems,dtoItems);
          return  dtoItems;
    }

    @Override
    public List<DtoItems> getAllItems() {
        List<DtoItems> dtoItemsList = new ArrayList<>();

        List<Items> dbItems = itemsRepository.findAll();
        for (Items items: dbItems) {
            DtoItems dtoItem = new DtoItems();
            BeanUtils.copyProperties(items, dtoItem);
            dtoItemsList.add(dtoItem);
        }
        return dtoItemsList;

    }

    @Override
    public DtoItems getItemById(Integer id) {
        Optional<Items> optional = itemsRepository.findById(id);
        if (optional.isEmpty()) {
            return null;
        }

        Items dbItems = optional.get();
        DtoItems dtoItems = new DtoItems();
        BeanUtils.copyProperties(dbItems, dtoItems);

        // Eğer ekstra dönüştürme veya kontrol yapacaksan buraya ekleyebilirsin

        return dtoItems;
    }


    @Override
    public void deleteItem(Integer id) {
        Optional<Items> dbItems = itemsRepository.findById(id);
        if(dbItems.isPresent()){
            itemsRepository.delete(dbItems.get());
        }
    }

    @Override
    public DtoItems updateItem(Integer id, DtoItemsIU dtoItemsIU) {
        DtoItems dtoItems = new DtoItems();
       Optional<Items> optional = itemsRepository.findById(id);
       if(optional.isPresent()){
           Items dbItems = optional.get();

           dbItems.setName(dtoItemsIU.getName());
           dbItems.setPrice(dtoItemsIU.getPrice());

           Items updatedItem = itemsRepository.save(dbItems);
           BeanUtils.copyProperties(updatedItem,dtoItems);
           return dtoItems;

       }
       return null;
    }
}
