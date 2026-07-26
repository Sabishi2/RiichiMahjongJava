/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.sabasco.riichimahjong.Fragments.DeckFragment;
import org.sabasco.riichimahjong.Fragments.DeckFragment.FRAGMENT_TYPES;
import org.sabasco.riichimahjong.Fragments.DeckFragment.FRAGMENT_VALIDITY;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        Game game = new Game(true, 25000);
        List<FRAGMENT_TYPES> types = Arrays.asList(FRAGMENT_TYPES.values());
        Wall lolWall = new Wall(false);
        List<Tile> deck = lolWall.drawRoundStartTiles();
        List<Tile> tiles = new ArrayList<>();

        Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> map = DeckFragment.areTilesValidForFragmentTypesOf(types, tiles);
        System.out.println(map);
    }
}
