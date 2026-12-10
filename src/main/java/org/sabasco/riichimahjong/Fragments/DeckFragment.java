/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.sabasco.riichimahjong.Fragments;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.sabasco.riichimahjong.Tile;
import org.sabasco.riichimahjong.TileValueType;
import org.sabasco.riichimahjong.Tile.Suits;

/**
 *
 * @author veham
 */
public interface DeckFragment {

    public enum FragmentTypes {
        PAIR,
        CHOW,
        PUNG,
        KONG
    }

    public enum FragmentValidity {
        VALID,
        UNFINISHED,
        INVALID
    }

    public boolean getUnfinished();

    public boolean isASet();

    public FragmentTypes getFragmentType();

    public List<Tile> getTiles();

    public static FragmentValidity tilesMatch(List<Tile> tiles, int max) {
        if (!tiles.stream().allMatch(tile -> tile.getSuit().equals(tiles.get(0).getSuit()))) {
            return FragmentValidity.INVALID;
        }
        if (tiles.size() > max) {
            return FragmentValidity.INVALID;
        }
        if (tiles.size() < 1) {
            return FragmentValidity.UNFINISHED;
        }

        boolean allMatch = tiles.stream().allMatch(tile -> tiles.get(0).getValue().equals(tile.getValue()));

        if (!allMatch) {
            return FragmentValidity.INVALID;
        }

        if (tiles.size() == max) {
            return FragmentValidity.VALID;
        }

        return FragmentValidity.UNFINISHED;

    }

    public static Map<FragmentTypes, FragmentValidity> areTilesValidForFragmentTypesOf(List<FragmentTypes> types, List<Tile> tiles) {
        Map<FragmentTypes, FragmentValidity> map = new HashMap<>();

        for (FragmentTypes type : types) {
            switch (type) {
                case PAIR ->
                    map.put(FragmentTypes.PAIR, Pair.tilesAreValid(tiles));
                case CHOW ->
                    map.put(FragmentTypes.CHOW, Chow.tilesAreValid(tiles));
                case PUNG ->
                    map.put(FragmentTypes.PUNG, Pung.tilesAreValid(tiles));
                case KONG ->
                    map.put(FragmentTypes.KONG, Kong.tilesAreValid(tiles));
            }
        }

        return map;

    }

    public static List<Tile> getFinishingTilesForSetUnfinishedByOne(DeckFragment fragment, boolean sanma) {
        // For sets/fragments that require one tile to finish
        List<Tile> fragmentTiles = fragment.getTiles();
        Suits potentialTileSuit = fragmentTiles.getFirst().getSuit();
        List<TileValueType> potentialTileValues = Tile.getEnumValuesBySuit(potentialTileSuit, sanma);

        List<Tile> potentialTiles = potentialTileValues.stream().map(singleTileValue -> new Tile(potentialTileSuit, singleTileValue,-1)).toList();

        List<Tile> returnList = new ArrayList<>();
        for(Tile potentialTile : potentialTiles) {
            List<Tile> tempList = new ArrayList<>(fragmentTiles);
            tempList.add(potentialTile);
            Map<FragmentTypes, FragmentValidity> mappedValidities = areTilesValidForFragmentTypesOf(List.of(fragment.getFragmentType()), tempList);
            if(mappedValidities.containsValue(FragmentValidity.VALID)) {
                returnList.add(potentialTile);
            }
        }
        
        return returnList;
        //return returnList.stream().distinct().toList();
    }
}
