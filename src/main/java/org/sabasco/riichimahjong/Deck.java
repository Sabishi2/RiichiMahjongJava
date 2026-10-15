/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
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

    public Map<SUITS, List<Tile>> getTilesMappedBySuit() {
        return this.tiles.stream().collect(Collectors.groupingBy(Tile::getSuit));
    }

    public void tenpai_update() {
        List<Tile> tempTiles = this.tiles;
        List<FRAGMENT_TYPES> quickList = Arrays.asList(FRAGMENT_TYPES.PAIR, FRAGMENT_TYPES.CHOW, FRAGMENT_TYPES.PUNG);
        List<FRAGMENT_VALIDITY> validities = Arrays.asList(FRAGMENT_VALIDITY.VALID);
        List<DeckFragment> fragments = divideTilesIntoAllPossibleFragments(new ArrayList<>(),
                tempTiles, quickList, validities);

        List<List<DeckFragment>> fragmentCombinations = getAllFragmentCombinations(fragments, tempTiles); 
        fragmentCombinations = getFragmentCombinationsInTenpai(fragmentCombinations, tempTiles);


        fragmentCombinations.forEach(e -> {
            System.out.println(e);
            System.out.println("---");
        });

    }

    private List<DeckFragment> divideTilesIntoAllPossibleFragments(List<Tile> selectedTiles, List<Tile> tiles,
            List<FRAGMENT_TYPES> typesToCheck, List<FRAGMENT_VALIDITY> validitiesToReturn) {

        // Just don't ever include INVALID in validitiesToReturn, or you can but it
        // won't be useful for anything since the fragments will be useless

        List<DeckFragment> returnValue = new ArrayList<>();

        for (int i = 0; i < tiles.size(); i++) {
            List<Tile> tempList = new ArrayList<>();
            tempList.addAll(selectedTiles);
            tempList.add(tiles.get(i));

            Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> validityMap = DeckFragment
                    .areTilesValidForFragmentTypesOf(typesToCheck, tempList);

            List<FRAGMENT_TYPES> nextTypesToCheck = new ArrayList<>();

            if (validityMap.entrySet().stream().noneMatch(entry -> entry.getValue() != FRAGMENT_VALIDITY.INVALID)) {
                continue;
            }

            for (Map.Entry<FRAGMENT_TYPES, FRAGMENT_VALIDITY> entry : validityMap.entrySet()) {
                if (validitiesToReturn.contains(entry.getValue())) {
                    returnValue.add(generateFragmentOfType(tempList, entry.getKey(), false, false, false));
                }

                if (entry.getValue() == FRAGMENT_VALIDITY.UNFINISHED) {
                    nextTypesToCheck.add(entry.getKey());
                }

            }
            if (i + 1 != tiles.size()) {
                returnValue.addAll(divideTilesIntoAllPossibleFragments(tempList, tiles.subList(i + 1, tiles.size()),
                        nextTypesToCheck, validitiesToReturn));
            }

        }

        return returnValue;
    }

    private List<List<DeckFragment>> getAllFragmentCombinations(List<DeckFragment> fragments, List<Tile> tiles) {
        List<List<DeckFragment>> fragmentCombinations = initialFragmentCombinationMatching(new ArrayList<>(), fragments);
        return filterObsoleteCombinations(fragments, fragmentCombinations, tiles);
    }

    private List<List<DeckFragment>> initialFragmentCombinationMatching(List<DeckFragment> selectedFragments,
            List<DeckFragment> fragments) {

        List<List<DeckFragment>> returnValue = new ArrayList<>();
        boolean atFullDepth = true;

        for (int i = 0; i < fragments.size(); i++) {

            List<DeckFragment> tempList = new ArrayList<>();
            tempList.addAll(selectedFragments);
            tempList.add(fragments.get(i));

            // If fragments have overlap
            if (deckFragmentsContainOverlappingTiles(tempList)) {
                continue;
            }

            atFullDepth = false;

            if (i + 1 != tiles.size()) {
                returnValue.addAll(initialFragmentCombinationMatching(tempList, fragments.subList(i + 1, fragments.size())));
            } else {
                returnValue.add(tempList);
            }

        }
        if (atFullDepth) {
            returnValue.add(selectedFragments);
        }

        return returnValue;
    }

    private List<List<DeckFragment>> filterObsoleteCombinations(List<DeckFragment> fragments, List<List<DeckFragment>> fragmentCombinations, List<Tile> tiles) {

        List<List<DeckFragment>> filteredList = new ArrayList<>();
        for (List<DeckFragment> fragmentCombination : fragmentCombinations) {
            
            List<Tile> unusedTiles = getUnusedTiles(fragmentCombination, tiles);
            List<DeckFragment> unusedFragments = fragments.stream().filter(Predicate.not(fragmentCombination::contains)).toList();

            if(!anyFragmentFullyComposedOfTilesInList(unusedFragments, unusedTiles)) {
                filteredList.add(fragmentCombination);
            }
        }

        return filteredList;

    }

    private List<List<DeckFragment>> getFragmentCombinationsInTenpai(List<List<DeckFragment>> fragmentCombinations, List<Tile> tiles) {
       
        List<List<DeckFragment>> tenpaiCombinations = new ArrayList<>();

        for(List<DeckFragment> fragmentCombination : fragmentCombinations) {
            List<Tile> unusedTiles = getUnusedTiles(fragmentCombination, tiles);
            Map<FRAGMENT_TYPES, Integer> fragmentTypeCount = getFragmentTypeCount(fragmentCombination);

            if(unusedTiles.size() == 0 && fragmentTypeCount.get(FRAGMENT_TYPES.PAIR) == 2) {
                // Shanpon wait
                tenpaiCombinations.add(fragmentCombination);
            }
            if(unusedTiles.size() == 1 && fragmentTypeCount.get(FRAGMENT_TYPES.PAIR) == 0) {
                // Tanki wait
                fragmentCombination.add( generateFragmentOfType(unusedTiles, FRAGMENT_TYPES.PAIR, false, false, true) );
                tenpaiCombinations.add(fragmentCombination);
            }
            if(unusedTiles.size() == 2) {
                List<DeckFragment> unfinishedFragments = divideTilesIntoAllPossibleFragments(
                    new ArrayList<>(), unusedTiles, Arrays.asList(FRAGMENT_TYPES.CHOW), Arrays.asList(FRAGMENT_VALIDITY.UNFINISHED)
                );
                for(DeckFragment unfinishedFragment : unfinishedFragments) {

                    // i.e. if there is any one fragment that takes up both the unused tiles
                    if(unfinishedFragment.getTiles().size() == 2) {
                        fragmentCombination.add( generateFragmentOfType(unusedTiles, FRAGMENT_TYPES.CHOW, false, false, true) );
                        tenpaiCombinations.add(fragmentCombination);
                    }
                }
            }

        }

        return tenpaiCombinations;
    }

    private Map<FRAGMENT_TYPES, Integer> getFragmentTypeCount(List<DeckFragment> fragmentCombination) {
        Map<FRAGMENT_TYPES, Integer> map = fragmentCombination.stream().collect(
            Collectors.groupingBy(DeckFragment::getFragmentType, Collectors.collectingAndThen(Collectors.counting(), Long::intValue))
        );
        for(FRAGMENT_TYPES type : FRAGMENT_TYPES.values()) {
            if(!map.containsKey(type)) {
                map.put(type, 0);
            }
        }
        return map;
    }

    private List<Tile> getUnusedTiles(List<DeckFragment> fragmentCombination, List<Tile> tiles) {
        return tiles.stream().filter(Predicate.not(
            fragmentCombination.stream().map(combo -> combo.getTiles()).flatMap(List::stream).collect(Collectors.toList())::contains 
        )).toList();
    }

    private boolean deckFragmentsContainOverlappingTiles(List<DeckFragment> fragments) {
        List<Tile> blackList = new ArrayList<>();
        for (DeckFragment fragment : fragments) {
            for (Tile tile : fragment.getTiles()) {
                if (blackList.contains(tile)) {
                    return true;
                }
                blackList.add(tile);
            }
        }
        return false;
    }

    private boolean anyFragmentFullyComposedOfTilesInList(List<DeckFragment> fragments, List<Tile> tiles) {
        for (DeckFragment fragment : fragments) {
            if (tiles.containsAll(fragment.getTiles())) {
                return true;
            }
        }
        return false;
    }

    private DeckFragment generateFragmentOfType(List<Tile> tiles, FRAGMENT_TYPES type, boolean locked, boolean open, boolean unfinished) {
        return switch (type) {
            case PAIR ->
                new Pair(tiles, unfinished);
            case CHOW ->
                new ChowCreator().create(tiles, locked, open, unfinished);
            case PUNG ->
                new PungCreator().create(tiles, locked, open, unfinished);
            case KONG ->
                new KongCreator().create(tiles, locked, open, unfinished);
        };
    }

}
