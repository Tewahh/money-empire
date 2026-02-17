package com.tewahh.moneyempire.managers;

import com.tewahh.moneyempire.models.NFT;
import java.util.ArrayList;
import java.util.List;

public class NFTManager {

    public static List<NFT> nfts = new ArrayList<>();

    public static void init() {
        nfts.add(new NFT("Pixel Ape", 500));
        nfts.add(new NFT("Cyber Cat", 1200));
        nfts.add(new NFT("Golden Skull", 5000));
    }
}
