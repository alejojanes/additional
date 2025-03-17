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

    @GetMapping(value = "/get/{prefijo}/{invoice}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAdditional(@PathVariable("prefijo") String prefijo, @PathVariable("invoice") String numinvoice){
        return new ResponseEntity<>(additionalService.findAdditional(prefijo,numinvoice), HttpStatus.ACCEPTED);
    }

}
