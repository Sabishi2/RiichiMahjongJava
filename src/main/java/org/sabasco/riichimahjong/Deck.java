/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.sabasco.riichimahjong.Fragments.DeckFragment;
import org.sabasco.riichimahjong.Fragments.DeckFragment.FRAGMENT_TYPES;
import org.sabasco.riichimahjong.Fragments.DeckFragment.FRAGMENT_VALIDITY;
import org.sabasco.riichimahjong.Fragments.Pair;
import org.sabasco.riichimahjong.Fragments.factories.ChowCreator;
import org.sabasco.riichimahjong.Fragments.factories.KongCreator;
import org.sabasco.riichimahjong.Fragments.factories.PungCreator;
import org.sabasco.riichimahjong.Tile.SUITS;

/**
 *
 * @author veham
 */
public class Deck {

    private List<Tile> tiles;
    private Tile drawnTile;

    public Deck(List<Tile> tiles) {
        this.tiles = tiles;
    }

    private Map<SUITS, List<Tile>> getTilesMappedBySuit() {
        return this.tiles.stream().collect(Collectors.groupingBy(Tile::getSuit));
    }

    public void tenpai_update() {
        List<FRAGMENT_TYPES> quickList = Arrays.asList(FRAGMENT_TYPES.PAIR, FRAGMENT_TYPES.CHOW, FRAGMENT_TYPES.PUNG);
        List<DeckFragment> fragments = divideTilesIntoAllPossibleFragments(new ArrayList<>(), this.tiles, quickList);
        System.out.println(fragments);
    }

    private List<DeckFragment> divideTilesIntoAllPossibleFragments(List<Tile> selectedTiles, List<Tile> tiles, List<FRAGMENT_TYPES> typesToCheck) {

        List<DeckFragment> returnValue = new ArrayList<>();

        for (int i = 0; i < tiles.size(); i++) {
            List<Tile> tempList = new ArrayList<>();
            tempList.addAll(selectedTiles);
            tempList.add(tiles.get(i));

            Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> validityMap = DeckFragment.areTilesValidForFragmentTypesOf(typesToCheck, tempList);

            List<FRAGMENT_TYPES> nextTypesToCheck = new ArrayList<>();

            if (validityMap.entrySet().stream().noneMatch(entry -> entry.getValue() != FRAGMENT_VALIDITY.INVALID)) {
                continue;
            }

            for (Map.Entry<FRAGMENT_TYPES, FRAGMENT_VALIDITY> entry : validityMap.entrySet()) {
                if (entry.getValue() == FRAGMENT_VALIDITY.VALID) {
                    returnValue.add(generateFragmentOfType(tempList, entry.getKey(), false, false));
                }

                if (entry.getValue() == FRAGMENT_VALIDITY.UNFINISHED) {
                    nextTypesToCheck.add(entry.getKey());
                }

            }
            if (i + 1 != tiles.size()) {
                returnValue.addAll(divideTilesIntoAllPossibleFragments(tempList, tiles.subList(i + 1, tiles.size()), nextTypesToCheck));
            }

        }

        return returnValue;
    }

    private DeckFragment generateFragmentOfType(List<Tile> tiles, FRAGMENT_TYPES type, boolean locked, boolean open) {
        return switch (type) {
            case PAIR ->
                new Pair(tiles);
            case CHOW ->
                new ChowCreator().create(tiles, locked, open);
            case PUNG ->
                new PungCreator().create(tiles, locked, open);
            case KONG ->
                new KongCreator().create(tiles, locked, open);
        };
    }

}
