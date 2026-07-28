/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.sabasco.riichimahjong.Fragments.DeckFragment.FRAGMENT_TYPES;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        Game game = new Game(true, 25000);
        List<FRAGMENT_TYPES> types = Arrays.asList(FRAGMENT_TYPES.values());
        Wall lolWall = new Wall(false);
        List<Tile> tiles = lolWall.drawAmount(100);
        List<Tile> tempTiles = new ArrayList<>();

        tempTiles.add(tiles.get(0));
        tempTiles.add(tiles.get(1));
        tempTiles.add(tiles.get(2));

        tempTiles.add(tiles.get(12));
        tempTiles.add(tiles.get(13));
        tempTiles.add(tiles.get(14));

        tempTiles.add(tiles.get(24));
        tempTiles.add(tiles.get(25));
        tempTiles.add(tiles.get(26));
        
        tempTiles.add(tiles.get(36));
        tempTiles.add(tiles.get(37));
        
        //int[] waitTiles = {};
        //int[] waitTiles = getRyanmenWait();
        //int[] waitTiles = getShanponWait();
        //int[] waitTiles = getKanchanWait();
        //int[] waitTiles = getPenchanWait();
        int[] waitTiles = getTankiWait();

        for(int tile : waitTiles) {
            tempTiles.add(tiles.get(tile));
        }

        Deck deck = new Deck(tempTiles);
        System.out.println(deck.getTilesMappedBySuit());

        deck.tenpai_update();

    }

    private static int[] getRyanmenWait() {
        int[] arr = {80, 84}; 
        return arr;
    }

    private static int[] getShanponWait() {
        int[] arr = {80, 81}; 
        return arr;
    }

    
    private static int[] getKanchanWait() {
        int[] arr = {80, 88}; 
        return arr;
    }
    
    private static int[] getPenchanWait() {
        int[] arr = {64, 68}; 
        return arr;
    }

    private static int[] getTankiWait() {
        int[] arr = {38, 90};
        return arr;
    }
}
