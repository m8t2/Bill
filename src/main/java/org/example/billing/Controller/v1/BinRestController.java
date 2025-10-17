package org.example.billing.Controller.v1;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.BinDTO;
import org.example.billing.Service.BinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bin")
@RequiredArgsConstructor
public class BinRestController {

    @Autowired
    private final BinService binService;


    @PostMapping()
    public ResponseEntity AddToBin(@RequestBody BinDTO binDTO) {
        return null;
    }

    @PostMapping
    public ResponseEntity UpdateBin(@RequestBody BinDTO binDTO) {
        return null;
    }

    @GetMapping
    public ResponseEntity GetBin() {
        return null;
    }

}
