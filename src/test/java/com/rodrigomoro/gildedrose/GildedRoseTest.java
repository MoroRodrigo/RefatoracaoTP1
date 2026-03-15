package com.rodrigomoro.gildedrose;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GildedRoseTest {

    @Test
    void agedBrieShouldIncreaseQuality() {

        Item[] items = { new Item("Aged Brie", 2, 10) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertTrue(items[0].quality > 10);
    }

    @Test
    void sulfurasShouldNotChange() {

        Item[] items = { new Item("Sulfuras, Hand of Ragnaros", 0, 80) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(80, items[0].quality);
    }

    @Test
    void backstagePassShouldDropToZeroAfterConcert() {

        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(0, items[0].quality);
    }

    @Test
    void conjuredItemShouldDegradeTwiceAsFast() {

        Item[] items = { new Item("Conjured", 5, 10) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(8, items[0].quality);
    }
}