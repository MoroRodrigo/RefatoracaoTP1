package com.rodrigomoro.gildedrose;

import com.rodrigomoro.gildedrose.factory.ItemUpdaterFactory;
import com.rodrigomoro.gildedrose.updater.ItemUpdater;

/*
Avaliação de Design

Princípio Aberto-Fechado (OCP):
A estrutura permite adicionar novos tipos de item criando novos Updaters,
sem modificar as classes existentes.

Princípio da Responsabilidade Única (SRP):
Cada classe updater possui apenas uma responsabilidade: atualizar um tipo específico de item.

Princípio de Substituição de Liskov (LSP):
Qualquer implementação de ItemUpdater pode substituir outra sem quebrar o sistema,
pois todas respeitam o mesmo contrato.
*/

public class GildedRose {

    private Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {

        for (Item item : items) {

            ItemUpdater updater = ItemUpdaterFactory.getUpdater(item.name);

            updateItem(item, updater);
        }
    }

    private void updateItem(Item item, ItemUpdater updater) {
        updater.update(item);
    }
}