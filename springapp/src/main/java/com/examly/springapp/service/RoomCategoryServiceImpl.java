package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {
    @Autowired private RoomCategoryRepo repo;

    @Override
    public RoomCategory addRoomCategory(RoomCategory category) {
        return repo.save(category);
    }

    @Override
    public List<RoomCategory> getAllRoomCategories() {
        return repo.findAll();
    }

    @Override
    public RoomCategory getRoomCategoryById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public RoomCategory updateRoomCategory(int id, RoomCategory category) {
        RoomCategory existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            return repo.save(existing);
        }
        return null;
    }
    
    @Override
    public Page<RoomCategory> getRoomCategoriesByPage(int pageNo, int pageSize) {
        return repo.findAll(PageRequest.of(pageNo, pageSize));
    }
}