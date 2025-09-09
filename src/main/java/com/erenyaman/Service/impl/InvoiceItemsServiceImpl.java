package com.erenyaman.Service.impl;

import com.erenyaman.Exception.BusinessException;
import com.erenyaman.Exception.ErrorCode;
import com.erenyaman.Repository.InvoiceItemsRepository;
import com.erenyaman.Repository.InvoicesRepository;
import com.erenyaman.Repository.ItemsRepository;
import com.erenyaman.Service.IInvoiceItemsService;
import com.erenyaman.Dto.DtoInvoiceItems;
import com.erenyaman.Dto.DtoInvoiceItemsIU;
import com.erenyaman.Dto.DtoItems;
import com.erenyaman.Entites.InvoiceItems;
import com.erenyaman.Entites.Invoices;
import com.erenyaman.Entites.Items;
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

    @Autowired
    private InvoicesRepository invoicesRepository;

    @Override
    public DtoInvoiceItems saveInvoiceItems(DtoInvoiceItemsIU dtoInvoiceItemsIU, String series) {
        Optional<Invoices> invoiceOpt = invoicesRepository.findBySeries(series);
        if (invoiceOpt.isEmpty()) {
            throw new BusinessException(ErrorCode.INVOICE_ITEM_INVOICE_NOT_FOUND);
        }
        Invoices invoice = invoiceOpt.get();

        InvoiceItems invoiceItem = new InvoiceItems();
        invoiceItem.setInvoice(invoice);
        invoiceItem.setProductQuantity(dtoInvoiceItemsIU.getProductQuantity());

        if (dtoInvoiceItemsIU.getItemId() != null) {
            Optional<Items> itemOpt = itemsRepository.findById(dtoInvoiceItemsIU.getItemId());
            if (itemOpt.isEmpty()) {
                throw new BusinessException(ErrorCode.ITEM_NOT_FOUND);
            }
            Items item = itemOpt.get();
            invoiceItem.setItem(item);
            invoiceItem.setProductTotalPrice(item.getPrice() * dtoInvoiceItemsIU.getProductQuantity());
        }

        InvoiceItems saved = invoiceItemsRepository.save(invoiceItem);
        return mapToDto(saved);
    }

    @Override
    public List<DtoInvoiceItems> getAllInvoiceItems() {
        List<InvoiceItems> invoiceItemsList = invoiceItemsRepository.findAll();
        List<DtoInvoiceItems> dtoList = new ArrayList<>();
        for (InvoiceItems item : invoiceItemsList) {
            dtoList.add(mapToDto(item));
        }
        return dtoList;
    }

    @Override
    public DtoInvoiceItems getInvoiceItemsBySeries(String series) {
        List<InvoiceItems> itemsList = invoiceItemsRepository.findAll();
        for (InvoiceItems item : itemsList) {
            if (item.getInvoice() != null && series.equals(item.getInvoice().getSeries())) {
                return mapToDto(item);
            }
        }
        throw new BusinessException(ErrorCode.INVOICE_ITEM_NOT_FOUND);
    }

    @Override
    @Transactional
    public void deleteInvoiceItems(String series) {
        List<InvoiceItems> itemsList = invoiceItemsRepository.findAll();
        boolean deleted = false;
        for (InvoiceItems item : itemsList) {
            if (item.getInvoice() != null && series.equals(item.getInvoice().getSeries())) {
                invoiceItemsRepository.delete(item);
                deleted = true;
            }
        }
        if (!deleted) {
            throw new BusinessException(ErrorCode.INVOICE_ITEM_DELETE_NOT_FOUND);
        }
    }

    @Override
    @Transactional
    public DtoInvoiceItems updateInvoiceItems(String series, DtoInvoiceItemsIU dtoInvoiceItemsIU) {
        List<InvoiceItems> itemsList = invoiceItemsRepository.findAll();
        InvoiceItems dbItem = null;
        for (InvoiceItems item : itemsList) {
            if (item.getInvoice() != null && series.equals(item.getInvoice().getSeries())) {
                dbItem = item;
                break;
            }
        }

        if (dbItem == null) {
            throw new BusinessException(ErrorCode.INVOICE_ITEM_NOT_FOUND);
        }

        dbItem.setProductQuantity(dtoInvoiceItemsIU.getProductQuantity());

        if (dtoInvoiceItemsIU.getItemId() != null) {
            Optional<Items> itemOpt = itemsRepository.findById(dtoInvoiceItemsIU.getItemId());
            if (itemOpt.isEmpty()) {
                throw new BusinessException(ErrorCode.ITEM_NOT_FOUND);
            }
            Items item = itemOpt.get();
            dbItem.setItem(item);
            dbItem.setProductTotalPrice(item.getPrice() * dtoInvoiceItemsIU.getProductQuantity());
        }

        InvoiceItems saved = invoiceItemsRepository.save(dbItem);
        return mapToDto(saved);
    }

    private DtoInvoiceItems mapToDto(InvoiceItems item) {
        DtoInvoiceItems dto = new DtoInvoiceItems();
        BeanUtils.copyProperties(item, dto);

        if (item.getItem() != null) {
            DtoItems dtoItem = new DtoItems();
            BeanUtils.copyProperties(item.getItem(), dtoItem);
            dto.setItem(List.of(dtoItem));
        } else {
            dto.setItem(new ArrayList<>());
        }
        return dto;
    }
}
