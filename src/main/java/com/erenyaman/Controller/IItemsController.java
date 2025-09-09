package com.erenyaman.Controller;

import com.erenyaman.Dto.DtoItems;
import com.erenyaman.Dto.DtoItemsIU;

import java.util.List;

public interface IItemsController {
    public DtoItems saveItem(DtoItemsIU DtoItemsIU);
    public List<DtoItems> getAllItems();
    public DtoItems getItemByName(String name);
    public void deleteItem(String name);
    public DtoItems updateItem(String name ,DtoItemsIU dtoItemsIU);
}
