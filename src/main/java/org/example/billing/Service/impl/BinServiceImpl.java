package org.example.billing.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.BinDTO;
import org.example.billing.Service.BinService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BinServiceImpl implements BinService {

    @Override
    public BinDTO createBin(BinDTO binDTO) {
        return null;
    }

    @Override
    public BinDTO updateBin(BinDTO binDTO) {
        return null;
    }

    @Override
    public BinDTO deleteBin(BinDTO binDTO) {
        return null;
    }

    @Override
    public Long getBin(Long binId) {
        return 0L;
    }
}
