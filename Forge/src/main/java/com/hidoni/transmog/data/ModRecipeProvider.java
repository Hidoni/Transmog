package com.hidoni.transmog.data;

import com.hidoni.transmog.registry.ModBlocks;
import com.hidoni.transmog.registry.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        super(recipes, advancements);
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public @NotNull Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(@NotNull BootstrapGetter getter) {
                new ModRecipeProvider(getter.get(Registries.RECIPE), getter.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }

    @Override
    protected void buildRecipes() {
        this.shaped(RecipeCategory.MISC, ModBlocks.TRANSMOGRIFICATION_TABLE.get())
                .pattern(" X ")
                .pattern("YZY")
                .pattern("ZZZ")
                .define('X', ModItems.VOID_FRAGMENT.get())
                .define('Y', Items.GLASS)
                .define('Z', Items.AMETHYST_BLOCK)
                .unlockedBy("has_item", has(Items.ENDER_PEARL))
                .save(output);
        this.shaped(RecipeCategory.MISC, ModItems.VOID_FRAGMENT.get())
                .pattern(" Z ")
                .pattern("XYX")
                .pattern(" X ")
                .define('X', Items.OBSIDIAN)
                .define('Y', Items.AMETHYST_SHARD)
                .define('Z', Items.ENDER_PEARL)
                .unlockedBy("has_item", has(Items.ENDER_PEARL))
                .save(output);
    }
}
