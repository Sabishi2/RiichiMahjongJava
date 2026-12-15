package org.sabasco.riichimahjong.Yaku;

import java.util.List;

import org.sabasco.riichimahjong.Tile;
import org.sabasco.riichimahjong.Fragments.DeckFragment;

public class Pinfu extends TileCompYaku {
    String name = "Pinfu";
    String nameEng = "Pinfu";
    int menzenHan = 1;
    int openHan = 0;
    String description = "Closed hand that scores no minipoints (fu).";

    public boolean validityCheck(List<DeckFragment> deckFragments, Tile waitTile) {
        
    }
}
