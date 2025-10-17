package org.example.billing.Service;

import org.example.billing.DTO.BinDTO;

public interface BinService {

    BinDTO createBin(BinDTO binDTO);

    BinDTO updateBin(BinDTO binDTO);

    BinDTO deleteBin(BinDTO binDTO);

    Long getBin(Long binId);
}
