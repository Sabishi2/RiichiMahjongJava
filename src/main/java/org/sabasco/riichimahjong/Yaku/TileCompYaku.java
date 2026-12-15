package org.sabasco.riichimahjong.Yaku;

import java.util.List;

import org.sabasco.riichimahjong.Tile;
import org.sabasco.riichimahjong.Fragments.DeckFragment;

public abstract class TileCompYaku extends Yaku {
    
    YakuType yakuType = YakuType.NOT_BASED_ON_TILE_COMP;

    abstract public boolean validityCheck(List<DeckFragment> fragments, Tile waitTile);     
}
