package com.erenyaman.Service.impl;

import com.erenyaman.Exception.BusinessException;
import com.erenyaman.Exception.ErrorCode;
import com.erenyaman.Repository.ItemsRepository;
import com.erenyaman.Service.ItemsService;
import com.erenyaman.Dto.DtoItems;
import com.erenyaman.Dto.DtoItemsIU;
import com.erenyaman.Entites.Items;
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
        Optional<Items> existingItem = itemsRepository.findByName(Items.getName());
        if (existingItem.isPresent()) {
            throw new BusinessException(ErrorCode.ITEM_ALREADY_EXISTS);
        }

        DtoItems dtoItems = new DtoItems();
        Items items = new Items();
        BeanUtils.copyProperties(Items, items);
        Items dbItems = itemsRepository.save(items);
        BeanUtils.copyProperties(dbItems, dtoItems);
        return dtoItems;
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
    public DtoItems getItemByName(String name) {
        Optional<Items> optional = itemsRepository.findByName(name);
        if (optional.isEmpty()) {
            throw new BusinessException(ErrorCode.ITEM_NOT_FOUND);
        }

        Items dbItems = optional.get();
        DtoItems dtoItems = new DtoItems();
        BeanUtils.copyProperties(dbItems, dtoItems);
        return dtoItems;
    }

    @Override
    public void deleteItem(String name) {
        Optional<Items> dbItems = itemsRepository.findByName(name);
        if(dbItems.isEmpty()){
            throw new BusinessException(ErrorCode.ITEM_DELETE_NOT_FOUND);
        }
        itemsRepository.delete(dbItems.get());
    }

    @Override
    public DtoItems updateItem(String name, DtoItemsIU dtoItemsIU) {
        Optional<Items> optional = itemsRepository.findByName(name);
        if(optional.isEmpty()){
            throw new BusinessException(ErrorCode.ITEM_NOT_FOUND);
        }

        Items dbItems = optional.get();
        dbItems.setName(dtoItemsIU.getName());
        dbItems.setPrice(dtoItemsIU.getPrice());

        Items updatedItem = itemsRepository.save(dbItems);
        DtoItems dtoItems = new DtoItems();
        BeanUtils.copyProperties(updatedItem, dtoItems);
        return dtoItems;
    }
}
