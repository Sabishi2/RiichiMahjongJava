package org.sabasco.riichimahjong.Yaku;

import lombok.Getter;

public abstract class Yaku {
    public enum YakuType {
        // Yaku is split into two categories. 
        // One is based on tile compositions (such as sanshoku or pinfu)  
        // one is based on outside factors (such as riichi or menzen tsumo)
        BASED_ON_TILE_COMP,
        NOT_BASED_ON_TILE_COMP;
    }  

    @Getter
    String name;

    @Getter
    String nameEng;

    @Getter
    int menzenHan;

    @Getter
    int openHan;

    @Getter
    String description;

    @Getter
    YakuType yakuType;

}
