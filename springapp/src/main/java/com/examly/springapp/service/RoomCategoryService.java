package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import java.util.List;

public interface RoomCategoryService {
    RoomCategory addRoomCategory(RoomCategory category);
    List<RoomCategory> getAllRoomCategories();
    RoomCategory getRoomCategoryById(int id);
    RoomCategory updateRoomCategory(int id, RoomCategory category);
    Page<RoomCategory> getRoomCategoriesByPage(int pageNo, int pageSize);
}