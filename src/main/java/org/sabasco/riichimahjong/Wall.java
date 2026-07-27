/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.List;

import org.sabasco.riichimahjong.Tile.SUITS;

/**
 *
 * @author veham
 */
public class Wall {

    private List<Tile> liveWallTiles;
    private List<Tile> deadWallTiles;
    private List<Tile> doraTiles;
    private List<Tile> uraDoraTiles;
    private List<Tile> kanDrawTiles;

    public Wall(boolean sanma) {
        this.liveWallTiles = generateRoundTiles(sanma);

        this.deadWallTiles = popSublistFromEnd(liveWallTiles, 14);
        this.kanDrawTiles = popSublistFromEnd(deadWallTiles, sanma ? 8 : 4);
        this.doraTiles = new ArrayList<>();
        this.uraDoraTiles = new ArrayList<>();

        this.flipDora();

    }

    public Tile drawTile() {
        return this.liveWallTiles.removeFirst();
    }

    // Used for Kita in sanma as well
    public Tile drawKanTile() {

        deadWallTiles.addFirst(this.liveWallTiles.removeLast());
        return this.kanDrawTiles.removeLast();

    }

    public final void flipDora() {
        this.doraTiles.add(this.deadWallTiles.removeLast());
        this.uraDoraTiles.add(this.deadWallTiles.removeLast());
    }

    public List<Tile> drawRoundStartTiles() {
        return popSublistFromStart(this.liveWallTiles, 13);
    }

    public List<Tile> drawAmount(int amount) {
        return popSublistFromStart(this.liveWallTiles, amount);

    }

    private List<Tile> generateRoundTiles(boolean sanma) {

        List<Tile> tiles = new ArrayList<>();

        int curId = 0;
        for (SUITS suit : SUITS.values()) {
            List<TileValueType> enumValues = Tile.getEnumValuesBySuit(suit, sanma);
            for (TileValueType value : enumValues) {
                for (int j = 0; j < 4; j++) {
                    Tile newTile = new Tile(suit, value, curId);
                    curId++;
                    tiles.add(newTile);
                }
            }
        }

        //Collections.shuffle(tiles);
        return tiles;
    }

    private <T> List<T> popSublistFromStart(List<T> list, int amount) {
        return popSublist(list, 0, amount);
    }

    private <T> List<T> popSublistFromEnd(List<T> list, int amount) {
        return popSublist(list, list.size() - amount, list.size());
    }

    private <T> List<T> popSublist(List<T> list, int fromIndex, int toIndex) {
        List<T> newList = new ArrayList<>(list.subList(fromIndex, toIndex));
        list.removeAll(newList);
        return newList;
    }

    @Override
    public String toString() {

        return "Live Wall: " + this.liveWallTiles.toString() + " - Length: " + this.liveWallTiles.size()
                + "\nDead Wall: " + this.deadWallTiles.toString() + " - Length: " + this.deadWallTiles.size()
                + "\nDora Tiles: " + this.doraTiles.toString() + " - Length: " + this.doraTiles.size()
                + "\nUradora Tiles: " + this.uraDoraTiles.toString() + " - Length: " + this.uraDoraTiles.size()
                + "\nKan Draw Tiles: " + this.kanDrawTiles.toString() + " - Length: " + this.kanDrawTiles.size();
    }
}
