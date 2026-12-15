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
    private final Suits suit;

    @Getter
    private final TileValueType value;

    public Tile(Suits suit, TileValueType value, int id) {
        this.suit = suit;
        this.value = value;
        this.id = id;
    }

    public enum Suits {
        MAN("Man"),
        PIN("Pin"),
        SOU("Sou"),
        WIND("Wind"),
        DRAGON("Dragon");

        @Getter
        public final String label;

        private Suits(String label) {
            this.label = label;
        }

    }

    public static List<TileValueType> getEnumValuesBySuit(Suits suit) {
        return Arrays.asList(
                switch (suit) {
            case WIND ->
                Winds.values();
            case DRAGON ->
                Dragons.values();
            default ->
                Numbers.values();
        }
        );
    }

    public static List<TileValueType> getEnumValuesBySuit(Suits suit, boolean sanma) {
        if (!sanma) {
            return getEnumValuesBySuit(suit);
        }

        TileValueType manArray[] = {Numbers.ONE, Numbers.NINE};
        return Arrays.asList(
                switch (suit) {
            case WIND ->
                Winds.values();
            case DRAGON ->
                Dragons.values();
            case MAN ->
                manArray;
            default ->
                Numbers.values();
        }
        );

    }

    public boolean isACopyOf(Tile other) {
        return this.getSuit() == other.getSuit() && this.getValue() == other.getValue();
    }

    @Override 
    public boolean equals(Object o) {
        if(o == this) {
            return true;
        }

        if (!(o instanceof Tile)) {
            return false;
        }

        Tile tile = (Tile) o;
        return this.getSuit() == tile.getSuit() && this.getValue() == tile.getValue() && this.getId() == tile.getId();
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
