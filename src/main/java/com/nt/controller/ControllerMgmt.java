package com.nt.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/fev")
public class ControllerMgmt {
	     @GetMapping("/bikes")
          public ResponseEntity<String> getBikes(){
        	 return  new  ResponseEntity<String>("Hii everyone, my favourite bike is GT 650",HttpStatus.OK);
          }
}
