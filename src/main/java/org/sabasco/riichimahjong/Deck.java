/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.sabasco.riichimahjong.Fragments.DeckFragment;
import org.sabasco.riichimahjong.Fragments.DeckFragment.FragmentTypes;
import org.sabasco.riichimahjong.Fragments.DeckFragment.FragmentValidity;
import org.sabasco.riichimahjong.Fragments.Pair;
import org.sabasco.riichimahjong.Fragments.factories.ChowCreator;
import org.sabasco.riichimahjong.Fragments.factories.KongCreator;
import org.sabasco.riichimahjong.Fragments.factories.PungCreator;
import org.sabasco.riichimahjong.Tile.Suits;

/**
 *
 * @author veham
 */
public class Deck {

    private List<Tile> tiles;
    private Tile drawnTile;
    private boolean inTenpai; // May be useless, holding onto it for now but remove later if useless. Just risks 


    public Deck(List<Tile> tiles) {
        this.tiles = tiles;
    }

    public Map<Suits, List<Tile>> getTilesMappedBySuit() {
        return this.tiles.stream().collect(Collectors.groupingBy(Tile::getSuit));
    }

    public List<Tile> getWaits() {

        List<Tile> tempTiles = this.tiles;
        List<FragmentTypes> quickList = Arrays.asList(FragmentTypes.PAIR, FragmentTypes.CHOW, FragmentTypes.PUNG);
        List<FragmentValidity> validities = Arrays.asList(FragmentValidity.VALID);
        List<DeckFragment> fragments = divideTilesIntoAllPossibleFragments(new ArrayList<>(),
                tempTiles, quickList, validities);

        List<List<DeckFragment>> fragmentCombinations = getAllFragmentCombinations(fragments, tempTiles); 
        fragmentCombinations = getFragmentCombinationsInTenpai(fragmentCombinations, tempTiles);

        this.inTenpai = fragmentCombinations.size() > 0; // maybe replace

        List<Tile> waitTiles = new ArrayList<>();

        // Remember unfinishedfragments is just a flat list of all the unfinished deck fragments.
        // They're not ordered with any of the hands/fragmentcombinations that they come from
        List<DeckFragment> unfinishedFragments = new ArrayList<>();
        unfinishedFragments.addAll( 
            fragmentCombinations.stream().flatMap(list -> list.stream()).filter(fragment -> fragment.getUnfinished()).toList()
        );
        
        System.out.println(fragmentCombinations);
        

        // Check if there are any shanpon waits 
        // (since the fragments are listed as pairs and thus not unfinished they have to be checked for seperately)
        for(List<DeckFragment> combination : fragmentCombinations) {
            List<DeckFragment> pairs = combination.stream().filter(fragment -> fragment.getFragmentType() == FragmentTypes.PAIR).toList();
            if(pairs.size() == 2) {
                waitTiles.addAll( pairs.stream().map(pair -> pair.getTiles().getFirst()).toList() );
            }
        }

        // Get wait tiles for all the unfinished fragments 
        waitTiles.addAll(
            unfinishedFragments.stream()
            .map(fragment -> DeckFragment.getFinishingTilesForSetUnfinishedByOne(fragment, false))
            .flatMap(tileList -> tileList.stream()).toList()
        );

        // Filter duplicates
        waitTiles = waitTiles.stream().filter(distinctByKeys(Tile::getSuit, Tile::getValue)).toList();
        if(waitIsValid(waitTiles)) {
            return waitTiles;
        }

        return new ArrayList<>();
    }

    @SafeVarargs
    public static <T> Predicate<T> distinctByKeys(Function<? super T, ?>... keyExtractors) {
        List<Function<? super T, ?>> extractors = List.of(keyExtractors);
        Set<List<?>> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(extractors.stream().map(ke -> ke.apply(t)).toList());
    }

    private boolean waitIsValid(List<Tile> waitTiles) {
        // This method's name is a bit weird, but it checks that the wait tiles given by getWaits() are actually feasible to get
        // This essentially means ensuring that the player isn't holding all 4 copies of the wait tiles, as that is not a valid tenpai
        // If other things that need to be checked at the end they should also be added to this method
    
        Set<Entry<Suits, Map<TileValueType, Long>>> tileAmountsMappedBySuitAndValue = this.tiles.stream().collect(
            Collectors.groupingBy(Tile::getSuit, Collectors.groupingBy(Tile::getValue, Collectors.counting()))
        ).entrySet();

        List<Tile> tilesWithFourCopiesInDeck = new ArrayList<>();
        for(Entry<Suits,Map<TileValueType, Long>> tileAmountsOfSuit : tileAmountsMappedBySuitAndValue) {
            for(Entry<TileValueType, Long> tileAmount : tileAmountsOfSuit.getValue().entrySet()) {
                if(tileAmount.getValue() == 4) {
                    tilesWithFourCopiesInDeck.add(new Tile(tileAmountsOfSuit.getKey(), tileAmount.getKey(), -1));
                }
            }
        }

        int waitTileCounter = waitTiles.size();
        for(Tile tile : tilesWithFourCopiesInDeck) {

            if(waitTiles.contains(tile)) {
                waitTileCounter-=1;
            }
        }

       return waitTileCounter>0;
    }

    private List<DeckFragment> divideTilesIntoAllPossibleFragments(List<Tile> selectedTiles, List<Tile> tiles,
            List<FragmentTypes> typesToCheck, List<FragmentValidity> validitiesToReturn) {
        // Recursive function so on first call selectedTiles should likely be an empty list
        // Just don't ever include INVALID in validitiesToReturn, or you can but it
        // won't be useful for anything since the fragments will be useless

        List<DeckFragment> returnValue = new ArrayList<>();

        for (int i = 0; i < tiles.size(); i++) {
            List<Tile> tempList = new ArrayList<>();
            tempList.addAll(selectedTiles);
            tempList.add(tiles.get(i));

            Map<FragmentTypes, FragmentValidity> validityMap = DeckFragment
                    .areTilesValidForFragmentTypesOf(typesToCheck, tempList);

            List<FragmentTypes> nextTypesToCheck = new ArrayList<>();

            if (validityMap.entrySet().stream().noneMatch(entry -> entry.getValue() != FragmentValidity.INVALID)) {
                continue;
            }

            for (Map.Entry<FragmentTypes, FragmentValidity> entry : validityMap.entrySet()) {
                if (validitiesToReturn.contains(entry.getValue())) {
                    returnValue.add(generateFragmentOfType(tempList, entry.getKey(), false, false, false));
                }

                if (entry.getValue() == FragmentValidity.UNFINISHED) {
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
            Map<FragmentTypes, Integer> fragmentTypeCount = getFragmentTypeCount(fragmentCombination);

            if(unusedTiles.size() == 0 && fragmentTypeCount.get(FragmentTypes.PAIR) == 2) {
                // Shanpon wait
                tenpaiCombinations.add(fragmentCombination);
            }
            if(unusedTiles.size() == 1 && fragmentTypeCount.get(FragmentTypes.PAIR) == 0) {
                // Tanki wait
                fragmentCombination.add( generateFragmentOfType(unusedTiles, FragmentTypes.PAIR, false, false, true) );
                tenpaiCombinations.add(fragmentCombination);
            }
            if(unusedTiles.size() == 2) {
                List<DeckFragment> unfinishedFragments = divideTilesIntoAllPossibleFragments(
                    new ArrayList<>(), unusedTiles, Arrays.asList(FragmentTypes.CHOW), Arrays.asList(FragmentValidity.UNFINISHED)
                );
                for(DeckFragment unfinishedFragment : unfinishedFragments) {

                    // i.e. if there is any one fragment that takes up both the unused tiles
                    if(unfinishedFragment.getTiles().size() == 2) {
                        fragmentCombination.add( generateFragmentOfType(unusedTiles, FragmentTypes.CHOW, false, false, true) );
                        tenpaiCombinations.add(fragmentCombination);
                    }
                }
            }
            if(unusedTiles.size() == 1 && fragmentTypeCount.get(FragmentTypes.PAIR) == 6) {
                // Seven pairs, has to check that all pairs are unique
                
                ArrayList<Tile> tilesToEnsureAreUnique = new ArrayList<>();
                tilesToEnsureAreUnique.addAll(fragmentCombination.stream().map(combination -> combination.getTiles().getFirst()).toList());
                tilesToEnsureAreUnique.addAll(unusedTiles);
                boolean allAreUnique = tilesToEnsureAreUnique.stream().collect(Collectors.groupingBy(Tile::getSuit, Collectors.groupingBy(Tile::getValue, Collectors.counting()))).values().stream().map(thing -> thing.values()).flatMap(coll -> coll.stream()).allMatch(num -> num == 1);
                
                if(allAreUnique) {
                    fragmentCombination.add(generateFragmentOfType(unusedTiles, FragmentTypes.PAIR, false, false, true));
                    tenpaiCombinations.add(fragmentCombination);
                }
            } 

        }

        return tenpaiCombinations;
    }

    private Map<FragmentTypes, Integer> getFragmentTypeCount(List<DeckFragment> fragmentCombination) {
        Map<FragmentTypes, Integer> map = fragmentCombination.stream().collect(
            Collectors.groupingBy(DeckFragment::getFragmentType, Collectors.collectingAndThen(Collectors.counting(), Long::intValue))
        );
        for(FragmentTypes type : FragmentTypes.values()) {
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

    private DeckFragment generateFragmentOfType(List<Tile> tiles, FragmentTypes type, boolean locked, boolean open, boolean unfinished) {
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

    @Override
    public String toString() {
        String tilesString = this.tiles.stream().map(tile -> tile.toString()).reduce((str1, str2) -> str1 + "\n" + str2).orElse("");
        return "In tenpai: "+this.inTenpai+"\nTiles: "+tilesString;
    }

}
