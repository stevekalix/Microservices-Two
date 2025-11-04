package com.stevecode.collage_services.controller;


import com.netflix.discovery.converters.Auto;
import com.stevecode.collage_services.model.CollageModel;
import com.stevecode.collage_services.repository.CollageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/collage")
public class CollageController {

    @Autowired
    private CollageRepo collageRepo;

    @PostMapping()
    public String insert( @RequestBody  CollageModel collageModel) {
        collageRepo.save(collageModel);
        return "success";
    }

    @GetMapping()
    public List<CollageModel> findAll() {
      return   collageRepo.findAll();
    }

}
