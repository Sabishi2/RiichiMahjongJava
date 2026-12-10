/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.sabasco.riichimahjong.Fragments.DeckFragment.FragmentTypes;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        boolean sanma = false;
        Game game = new Game(sanma, 25000);
        List<FragmentTypes> types = Arrays.asList(FragmentTypes.values());
        Wall lolWall = new Wall(sanma);
        List<Tile> tiles = lolWall.drawAmount(100);
        List<Tile> tempTiles = new ArrayList<>();

        
        List<Integer> waitTiles = new ArrayList<Integer>(getThreeSetsAndPair());
        //waitTiles.addAll(getNoten());
        //waitTiles.addAll(getRyanmenWait());
        waitTiles.addAll(getShanponWait());
        //waitTiles.addAll(getKanchanWait());
        //waitTiles.addAll(getPenchanWait());
        //waitTiles.addAll(getTankiWait());

        for(int tile : waitTiles) {
            tempTiles.add(tiles.get(tile));
        }

        Deck deck = new Deck(tempTiles);

        System.out.println(deck.getWaits());

        // 

        // Yaku check for all waits
        // Get waits first somehow


    }

    private static List<Integer> getNoten() {
        return List.of(80, 99);
    }

    private static List<Integer> getThreeSetsAndPair() {
        return List.of(0,1,2,12,13,14,24,25,26,36,37);
    }

    private static List<Integer> getRyanmenWait() {
        return List.of(80, 84);
    }


    private static List<Integer> getShanponWait() {
        return List.of(80, 81);
    }

    private static List<Integer> getKanchanWait() {
        return List.of(80, 88);
    }
    
    private static List<Integer> getPenchanWait() {
        return List.of(64,68);
    }

    private static List<Integer> getTankiWait() {
        return List.of(38, 90);
    }
}
