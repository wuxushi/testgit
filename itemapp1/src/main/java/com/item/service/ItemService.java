package com.item.service;

import com.item.dao.ItemDao;
import com.item.entity.Item;
import java.util.List;

public class ItemService {
    private final ItemDao itemDao = new ItemDao();

    public List<Item> getAllItems() {
        return itemDao.findAll();
    }

    public Item addItem(Item item) {
        if (item.getName() == null || item.getName().trim().isEmpty()) {
            return null;
        }
        int id = itemDao.insert(item);
        if (id > 0) {
            item.setId(id);
            return item;
        }
        return null;
    }

    public boolean updateItem(Item item) {
        if (item.getId() <= 0) {
            return false;
        }
        return itemDao.update(item);
    }

    public boolean deleteItem(int id) {
        if (id <= 0) {
            return false;
        }
        return itemDao.delete(id);
    }
}
