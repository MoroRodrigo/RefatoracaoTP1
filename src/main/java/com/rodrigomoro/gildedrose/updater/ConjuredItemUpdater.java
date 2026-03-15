package com.rodrigomoro.gildedrose.updater;

import com.rodrigomoro.gildedrose.Item;

public class ConjuredItemUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {

        decreaseQuality(item);
        decreaseQuality(item);

        item.sellIn--;

        if (item.sellIn < 0) {
            decreaseQuality(item);
            decreaseQuality(item);
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality--;
        }
    }
}