package com.erenyaman.Service.impl;

import com.erenyaman.Repository.InvoiceItemsRepository;
import com.erenyaman.Repository.ItemsRepository;
import com.erenyaman.Service.IInvoiceItemsService;
import com.erenyaman.dto.DtoInvoiceItems;
import com.erenyaman.dto.DtoInvoiceItemsIU;
import com.erenyaman.dto.DtoItems;
import com.erenyaman.entites.InvoiceItems;
import com.erenyaman.entites.Items;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InvoiceItemsServiceImpl implements IInvoiceItemsService {


    @Autowired
    private InvoiceItemsRepository invoiceItemsRepository;
    @Autowired
    private ItemsRepository itemsRepository;

    @Override
    public DtoInvoiceItems saveInvoiceItems(DtoInvoiceItemsIU invoiceItemsIU) {
        DtoInvoiceItems dtoInvoiceItems = new DtoInvoiceItems();
        InvoiceItems invoiceItem = new InvoiceItems();

        // Basit alanları kopyala
        BeanUtils.copyProperties(invoiceItemsIU, invoiceItem);

        // Item ilişkisini ayarla
        if(invoiceItemsIU.getItemId() != null) {
            Items item = itemsRepository.findById(invoiceItemsIU.getItemId()).orElse(null);
            invoiceItem.setItem(item);
        }

        // Toplam fiyatı ayarla
        invoiceItem.setProductTotal(invoiceItem.getItem().getPrice() * invoiceItem.getProductQuantity());

        // Kaydet
        InvoiceItems savedInvoiceItem = invoiceItemsRepository.save(invoiceItem);
        dtoInvoiceItems.setProductTotalPrice(invoiceItem.getItem().getPrice() * invoiceItem.getProductQuantity());
        // DTO'ya kopyala
        BeanUtils.copyProperties(savedInvoiceItem, dtoInvoiceItems);

        // Item'ı manuel DTO'ya set et
        if(savedInvoiceItem.getItem() != null) {
            DtoItems dtoItem = new DtoItems();
            BeanUtils.copyProperties(savedInvoiceItem.getItem(), dtoItem);
            dtoInvoiceItems.setItem(dtoItem);
        }

        return dtoInvoiceItems;
    }


    @Override
    public List<DtoInvoiceItems> getAllInvoiceItems() {
       List<DtoInvoiceItems> dtoInvoiceItemsList = new ArrayList<>();
       List<InvoiceItems> invoiceItemsList = invoiceItemsRepository.findAll();


       for (InvoiceItems invoiceItem : invoiceItemsList) {
           DtoInvoiceItems dtoInvoiceItems = new DtoInvoiceItems();
           BeanUtils.copyProperties(invoiceItem,dtoInvoiceItems);

           if (invoiceItem.getItem() != null) {
               DtoItems dtoItem = new DtoItems();
               BeanUtils.copyProperties(invoiceItem.getItem(), dtoItem);
               dtoInvoiceItems.setItem(dtoItem);
           }

           dtoInvoiceItems.setProductTotalPrice(invoiceItem.getItem().getPrice() * invoiceItem.getProductQuantity());
           dtoInvoiceItemsList.add(dtoInvoiceItems);


       }
       return dtoInvoiceItemsList;
    }

    @Override
    public DtoInvoiceItems getInvoiceItemsById(Integer id) { //burada sorun var
        DtoInvoiceItems dtoInvoiceItems = new DtoInvoiceItems();
        DtoItems dtoItems = new DtoItems();

        Optional<InvoiceItems> optional = invoiceItemsRepository.findById(id);
        if(optional.isEmpty()) {
            return null;
        }
        InvoiceItems invoiceItems = optional.get();
        Items item = optional.get().getItem();
        dtoInvoiceItems.setProductTotalPrice( invoiceItems.getItem().getPrice() *invoiceItems.getProductQuantity());
        BeanUtils.copyProperties(invoiceItems, dtoInvoiceItems);
        BeanUtils.copyProperties(item,dtoItems);


        dtoInvoiceItems.setItem(dtoItems);

        return dtoInvoiceItems;


    }

    @Override
    @Transactional
    public void deleteInvoiceItems(Integer id) {
        Optional<InvoiceItems> optional = invoiceItemsRepository.findById(id);
        if (optional.isPresent()) {
            InvoiceItems invoiceItem = optional.get();
            invoiceItemsRepository.delete(invoiceItem);
        }
    }

    @Override
    public DtoInvoiceItems updateInvoiceItems(Integer id, DtoInvoiceItemsIU dtoInvoiceItemsIU) {
        Optional<InvoiceItems> optional = invoiceItemsRepository.findById(id);

        if (optional.isPresent()) {
            InvoiceItems dbInvoiceItems = optional.get();

            // Alanları güncelle
            dbInvoiceItems.setProductQuantity(dtoInvoiceItemsIU.getProductQuantity());

            // Item ilişkisini güncelle
            if (dtoInvoiceItemsIU.getItemId() != null) {
                Items item = itemsRepository.findById(dtoInvoiceItemsIU.getItemId())
                        .orElseThrow(() -> new RuntimeException("Item not found"));
                dbInvoiceItems.setItem(item);
            }

            // Total hesapla
            double total = dbInvoiceItems.getItem().getPrice() * dbInvoiceItems.getProductQuantity();
            dbInvoiceItems.setProductTotal(total);

            // Kaydet
            InvoiceItems updatedInvoiceItems = invoiceItemsRepository.save(dbInvoiceItems);

            // DTO'ya çevir
            DtoInvoiceItems dto = new DtoInvoiceItems();
            BeanUtils.copyProperties(updatedInvoiceItems, dto);

            // DTO içinde item set et
            if (updatedInvoiceItems.getItem() != null) {
                DtoItems dtoItem = new DtoItems();
                BeanUtils.copyProperties(updatedInvoiceItems.getItem(), dtoItem);
                dto.setItem(dtoItem);
            }

            // DTO içinde total set et
            dto.setProductTotalPrice(total);

            return dto;
        }

        return null;
    }


}
