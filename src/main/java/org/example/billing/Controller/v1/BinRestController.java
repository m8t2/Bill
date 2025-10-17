package org.example.billing.Controller.v1;

import org.example.billing.Entity.BinEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BinRestController {

    @PostMapping()
    public ResponseEntity AddToBin(@RequestBody BinEntity bindao) {
        return ResponseEntity.ok().build();
    }
}
