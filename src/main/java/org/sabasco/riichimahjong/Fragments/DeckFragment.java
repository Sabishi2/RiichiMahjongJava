/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.sabasco.riichimahjong.Fragments;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.sabasco.riichimahjong.Tile;

/**
 *
 * @author veham
 */
public interface DeckFragment {

    public enum FRAGMENT_TYPES {
        PAIR,
        CHOW,
        PUNG,
        KONG
    }

    public enum FRAGMENT_VALIDITY {
        VALID,
        UNFINISHED,
        INVALID
    }

    public boolean getUnfinished();

    public boolean isASet();

    public FRAGMENT_TYPES getFragmentType();

    public List<Tile> getTiles();

    public static FRAGMENT_VALIDITY tilesMatch(List<Tile> tiles, int max) {
        if (!tiles.stream().allMatch(tile -> tile.getSuit().equals(tiles.get(0).getSuit()))) {
            return FRAGMENT_VALIDITY.INVALID;
        }
        if (tiles.size() > max) {
            return FRAGMENT_VALIDITY.INVALID;
        }
        if (tiles.size() < 1) {
            return FRAGMENT_VALIDITY.UNFINISHED;
        }

        boolean allMatch = tiles.stream().allMatch(tile -> tiles.get(0).getValue().equals(tile.getValue()));

        if (!allMatch) {
            return FRAGMENT_VALIDITY.INVALID;
        }

        if (tiles.size() == max) {
            return FRAGMENT_VALIDITY.VALID;
        }

        return FRAGMENT_VALIDITY.UNFINISHED;

    }

    public static Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> areTilesValidForFragmentTypesOf(List<FRAGMENT_TYPES> types, List<Tile> tiles) {
        Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> map = new HashMap<>();

        for (FRAGMENT_TYPES type : types) {
            switch (type) {
                case PAIR ->
                    map.put(FRAGMENT_TYPES.PAIR, Pair.tilesAreValid(tiles));
                case CHOW ->
                    map.put(FRAGMENT_TYPES.CHOW, Chow.tilesAreValid(tiles));
                case PUNG ->
                    map.put(FRAGMENT_TYPES.PUNG, Pung.tilesAreValid(tiles));
                case KONG ->
                    map.put(FRAGMENT_TYPES.KONG, Kong.tilesAreValid(tiles));
            }
        }

        return map;
    }

}
