package com.hidoni.transmog.data;

import com.hidoni.transmog.Constants;
import com.hidoni.transmog.data.client.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.RegistryDataBuilder;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Constants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    private DataGenerators() {

    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        generator.addProvider(true, new ModModelProvider(generator.getPackOutput()));
        generator.addProvider(true, new ModLanguageProvider(generator.getPackOutput(), Constants.MOD_ID));
        ModBlockTagsProvider modBlockTagsProvider = new ModBlockTagsProvider(generator.getPackOutput(), event.getLookupProvider(), Constants.MOD_ID, event.getExistingFileHelper());
        generator.addProvider(true, modBlockTagsProvider);
        generator.addProvider(true, new ModItemTagsProvider(generator.getPackOutput(), event.getLookupProvider(), Constants.MOD_ID, event.getExistingFileHelper()));
        generator.addProvider(true, RegistryDataBuilder.of()
                .name(Constants.MOD_ID)
                .modid(Constants.MOD_ID)
                .reloadable(builder -> builder
                        .add(ModRecipeProvider.create())
                        .add(Registries.LOOT_TABLE, new ModLootTableProvider()))
                .reloadableGenerator(generator.getPackOutput()));
    }
}

