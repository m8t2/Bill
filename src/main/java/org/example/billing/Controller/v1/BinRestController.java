package org.example.billing.Controller.v1;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.BinDTO;
import org.example.billing.Service.BinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bin")
public class BinRestController {


    private final BinService binService;

    @Autowired
    public BinRestController(BinService binService) {
        this.binService = binService;
    }

    @PostMapping
    public ResponseEntity AddToBin(@RequestBody BinDTO binDTO) {
        return null;
    }

    @PutMapping
    public ResponseEntity UpdateBin(@RequestBody BinDTO binDTO) {
        return null;
    }

    @GetMapping
    public ResponseEntity GetBin() {
        return null;
    }

}
