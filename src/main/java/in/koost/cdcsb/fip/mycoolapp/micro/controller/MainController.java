package in.koost.cdcsb.fip.mycoolapp.micro.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/micro")
public class MainController {


    @GetMapping("/getdemo")
    public ResponseEntity<String> getDemo(){
        return new ResponseEntity<>("Welcome to Demo Session", HttpStatus.OK);
    }
}
