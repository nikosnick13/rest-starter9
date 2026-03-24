package gr.aueb.cf.reststarter9.api;

import gr.aueb.cf.reststarter9.dto.HelloReadOnlyDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HelloRestController {

    @RequestMapping("/hello")

    public ResponseEntity<String> hello(){
        return new ResponseEntity<>("Hello world!", HttpStatus.OK);
    }

    @RequestMapping("/hello-coding")
    public ResponseEntity<HelloReadOnlyDTO> helloCoding(){

        HelloReadOnlyDTO dto = new HelloReadOnlyDTO("Hello from dtos");
       // return new ResponseEntity<>(dto,HttpStatus.OK);
        return ResponseEntity.ok(dto);

    }
}
