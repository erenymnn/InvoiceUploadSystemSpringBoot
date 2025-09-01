package com.erenyaman.Controller;

import com.erenyaman.dto.DtoItems;
import com.erenyaman.dto.DtoItemsIU;

import java.util.List;

public interface IItemsController {
    public DtoItems saveItem(DtoItemsIU DtoItemsIU);
    public List<DtoItems> getAllItems();
    public DtoItems getItemById(Integer id);
    public void deleteItem(Integer id);
    public DtoItems updateItem(Integer id ,DtoItemsIU dtoItemsIU);
}
