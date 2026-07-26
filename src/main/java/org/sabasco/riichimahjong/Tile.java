/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import java.util.Arrays;
import java.util.List;

import lombok.Getter;

public class Tile implements Comparable<Tile> {

    @Getter
    private final int id;

    @Getter
    private final SUITS suit;

    @Getter
    private final TileValueType value;

    public Tile(SUITS suit, TileValueType value, int id) {
        this.suit = suit;
        this.value = value;
        this.id = id;
    }

    public enum SUITS {
        MAN("Man"),
        PIN("Pin"),
        SOU("Sou"),
        WIND("Wind"),
        DRAGON("Dragon");

        @Getter
        public final String label;

        private SUITS(String label) {
            this.label = label;
        }

    }

    public static List<TileValueType> getEnumValuesBySuit(SUITS suit) {
        return Arrays.asList(
                switch (suit) {
            case WIND ->
                WINDS.values();
            case DRAGON ->
                DRAGONS.values();
            default ->
                NUMBERS.values();
        }
        );
    }

    public static List<TileValueType> getEnumValuesBySuit(SUITS suit, boolean sanma) {
        if (!sanma) {
            return getEnumValuesBySuit(suit);
        }

        TileValueType manArray[] = {NUMBERS.ONE, NUMBERS.NINE};
        return Arrays.asList(
                switch (suit) {
            case WIND ->
                WINDS.values();
            case DRAGON ->
                DRAGONS.values();
            case MAN ->
                manArray;
            default ->
                NUMBERS.values();
        }
        );

    }

    @Override
    public int compareTo(Tile other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare with null");
        }

        return Integer.compare(this.getValue().getNumberValue(), other.getValue().getNumberValue());
    }

    @Override
    public String toString() {
        return "ID: " + this.getId() + " Suit: " + this.suit.getLabel() + " - Value: " + this.value.getLabel();
    }

}
