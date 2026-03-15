package com.rodrigomoro.gildedrose.factory;

import com.rodrigomoro.gildedrose.updater.*;

public class ItemUpdaterFactory {

    public static ItemUpdater getUpdater(String itemName) {

        if (itemName.equals("Aged Brie")) {
            return new AgedBrieUpdater();
        }

        if (itemName.equals("Sulfuras, Hand of Ragnaros")) {
            return new SulfurasUpdater();
        }

        if (itemName.equals("Backstage passes to a TAFKAL80ETC concert")) {
            return new BackstagePassUpdater();
        }

        if (itemName.equals("Conjured")) {
            return new ConjuredItemUpdater();
        }

        return new DefaultUpdater();
    }
}