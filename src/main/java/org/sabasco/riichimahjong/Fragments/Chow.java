/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong.Fragments;

import java.util.Comparator;
import java.util.List;

import org.sabasco.riichimahjong.Tile;

import lombok.Getter;

/**
 *
 * @author veham
 */
public class Chow extends Set {

    @Override
    public FragmentTypes getFragmentType() {
        return FragmentTypes.CHOW;
    }

    @Override
    public int calculateFu() {
        return 0;
    }

    public Chow(List<Tile> tiles, boolean locked, boolean open, boolean unfinished) {
        super(tiles, locked, open, unfinished);
    }

    public static FragmentValidity tilesAreValid(List<Tile> tiles) {
        if (!tiles.stream().allMatch(tile -> tile.getValue().isNumber())) {
            return FragmentValidity.INVALID;
        }
        if (!tiles.stream().allMatch(tile -> tile.getSuit().equals(tiles.get(0).getSuit()))) {
            return FragmentValidity.INVALID;
        }
        if (tiles.size() > 3) {
            return FragmentValidity.INVALID;
        }
        if (tiles.size() < 1) {
            return FragmentValidity.UNFINISHED;
        }

        List<Tile> sortedTiles = tiles.stream().sorted(Comparator.reverseOrder()).toList();
        for (int i = 1; i < sortedTiles.size(); i++) {
            Tile previousTile = sortedTiles.get(i - 1);
            Tile currentTile = sortedTiles.get(i);
            int difference = previousTile.getValue().getNumberValue() - currentTile.getValue().getNumberValue();
            if (sortedTiles.size() == 2 && difference != 1 && difference != 2) {
                return FragmentValidity.INVALID;
            }
            if (sortedTiles.size() == 3 && difference != 1) {
                return FragmentValidity.INVALID;
            }
        }

        if (sortedTiles.size() == 3) {
            return FragmentValidity.VALID;
        }

        return FragmentValidity.UNFINISHED;
    }
}
