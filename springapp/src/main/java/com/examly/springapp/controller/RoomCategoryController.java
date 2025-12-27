package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired private RoomCategoryService service;

    @PostMapping
    public ResponseEntity<RoomCategory> addCategory(@RequestBody RoomCategory category) {
        return new ResponseEntity<>(service.addRoomCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories() {
        List<RoomCategory> list = service.getAllRoomCategories();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable int id) {
        RoomCategory category = service.getRoomCategoryById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room category not found");
        }
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateCategory(@PathVariable int id, @RequestBody RoomCategory category) {
        return new ResponseEntity<>(service.updateRoomCategory(id, category), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable int id) {
        
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<RoomCategory>> getPaginated(@PathVariable int pageNo, @PathVariable int pageSize) {
        return new ResponseEntity<>(service.getRoomCategoriesByPage(pageNo, pageSize), HttpStatus.OK);
    }
}