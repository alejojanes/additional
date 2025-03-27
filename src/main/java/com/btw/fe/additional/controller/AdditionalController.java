package com.btw.fe.additional.controller;

import com.btw.fe.additional.service.AdditionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/additional")
@CrossOrigin(origins = "*")
public class AdditionalController {

    @Autowired
    private AdditionalService additionalService;

    @GetMapping(value = "/get/{pre}/{invoice}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAdditional(@PathVariable("pre") String pre, @PathVariable("invoice") String numinvoice){
        return new ResponseEntity<>(additionalService.findAdditional(pre,numinvoice), HttpStatus.ACCEPTED);
    }

}
