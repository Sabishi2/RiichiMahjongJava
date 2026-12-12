/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.sabasco.riichimahjong.Fragments.DeckFragment.FragmentTypes;
import org.sabasco.riichimahjong.Tile.Suits;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        boolean sanma = false;
        Game game = new Game(sanma, 25000);
        
        
        List<Tile> tempTiles = new ArrayList<>();
        //tempTiles.addAll(getThreeSetsAndPair());
        //tempTiles.addAll(getNoten());
        //tempTiles.addAll(getRyanmenWait());
        //tempTiles.addAll(getShanponWait());
        //tempTiles.addAll(getKanchanWait());
        //tempTiles.addAll(getPenchanWait());
        //tempTiles.addAll(getTankiWait());
        //tempTiles.addAll(getChiitoitsuTenpai());
        tempTiles.addAll(useParserAndHandleErrors("S4 S4 S5 S5 S6 S6 S7 S7 M3 M4 M5 SW SW"));

        /* 
        for(int tile : waitTiles) {
            tempTiles.add(tiles.get(tile));
        }
        */

        Deck deck = new Deck(tempTiles);

        System.out.println(deck);
        System.out.println(deck.getWaits());

        // After discarding tile the pipeline
        // Call deck.getWaits() -> getWaits checks tenpai ->  

        // Yaku check for all waits
        // Get waits first somehow

        // Yaku interface
        // Contains: Requires menzen(bool) Han amount in menzen(int), Han amount with open hand(int), Description for Yaku(String), 
        // Maybe an example hand(would have to be a custom class), Method that takes deck and an 

    }

    private static List<Tile> useParserAndHandleErrors(String stringToParse) {
        try {
            return parseTilesFromString(stringToParse);
        } 
        catch(IOException e) {
            System.out.println(e.getMessage());
            return List.of();
        }
        
    }
    private static List<Tile> getNoten() {
        return useParserAndHandleErrors("S3 S7");
    }

    private static List<Tile> getThreeSetsAndPair() {
        return useParserAndHandleErrors("M1 M1 M1 M4 M4 M4 M7 M7 M7 P1 P1");
    }

    private static List<Tile> getRyanmenWait() {
        return useParserAndHandleErrors("S3 S4");
    }


    private static List<Tile> getShanponWait() {
        return useParserAndHandleErrors("S3 S3");
    }

    private static List<Tile> getKanchanWait() {
        return useParserAndHandleErrors("S3 S5");
    }
    
    private static List<Tile> getPenchanWait() {
        return useParserAndHandleErrors("P8 P9");
    }

    private static List<Tile> getTankiWait() {
        // only works with getThreeSetsAndPair method since it completes the set there
        return useParserAndHandleErrors("P1 M1");
    }

    private static List<Tile> getChiitoitsuTenpai() {
        return useParserAndHandleErrors("S1 S1 M1 M1 P1 P1 P2 P2 SW SW GD GD RD");
    }

    private static List<Tile> parseTilesFromString(String stringToParse) throws IOException{
        /*
            S1-9,M1-9,P1-9,EW,SW,NW,WW,GD,RD,WD
            Returns tiles with ids spanning from -2 to -2-n
            Write all the tiles you want in a string with a space in between
            Watch out for leading and trailing spaces, they'll break the method
        */
        String[] stringList = stringToParse.split(" ");
        ArrayList<Tile> tileList = new ArrayList<>();
        int id = -2;
        for(String curString : stringList) {
            char curSuit = curString.charAt(0);
            int numberValue = curString.charAt(1) - '0'; // Used only if the tile is a number tile
            Tile newTile;
            switch (curSuit) {
                case 'S':
                    if(curString.charAt(1) == 'W') {
                        newTile = new Tile(Suits.WIND, WINDS.SOUTH, id);
                    } else {
                        newTile = new Tile(Suits.SOU, NUMBERS.getEnumByNumberValue(numberValue), id);
                    }
                    break;
                case 'M':
                    newTile = new Tile(Suits.MAN, NUMBERS.getEnumByNumberValue(numberValue), id);
                    break;
                case 'P':
                    newTile = new Tile(Suits.PIN, NUMBERS.getEnumByNumberValue(numberValue), id);
                    break;
                case 'E':
                    newTile = new Tile(Suits.WIND, WINDS.EAST, id);
                    break;
                case 'N':
                    newTile = new Tile(Suits.WIND, WINDS.NORTH, id);
                    break;
                case 'W':
                    if(curString.charAt(1) == 'W') {
                        newTile = new Tile(Suits.WIND, WINDS.WEST, id);
                    } else {
                        newTile = new Tile(Suits.DRAGON, DRAGONS.WHITE, id);
                    }
                    break;
                case 'G':
                    newTile = new Tile(Suits.DRAGON, DRAGONS.GREEN, id);
                    break;
                case 'R':
                    newTile = new Tile(Suits.DRAGON, DRAGONS.RED, id);
                    break;
                default:
                    throw new IOException("Invalid input " + curString);
            }
            tileList.add(newTile);
            id -= 1;
        }
        return tileList;
    }

}
