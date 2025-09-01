package com.erenyaman.Service;

import com.erenyaman.dto.DtoItems;
import com.erenyaman.dto.DtoItemsIU;

import java.util.List;

public interface ItemsService {

    public DtoItems saveItem(DtoItemsIU Items);
    public List<DtoItems> getAllItems();
    public DtoItems getItemById(Integer id);
    public void deleteItem(Integer id);
    public DtoItems updateItem(Integer id ,DtoItemsIU dtoItemsIU);



}
