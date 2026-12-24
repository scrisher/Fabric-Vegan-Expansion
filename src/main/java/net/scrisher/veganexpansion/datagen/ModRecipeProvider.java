package net.scrisher.veganexpansion.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;
import net.scrisher.veganexpansion.item.ModItems;
import org.lwjgl.system.windows.RECT;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeProvider.getHasName;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    // Helper Method to use Item Lists for ".unlockedBy()"
    private static <T extends net.minecraft.data.recipes.RecipeBuilder> void unlockByAny(
            RecipeProvider provider,
            T builder,
            List<ItemLike> items
    ) {
        for (ItemLike item : items) {
            builder.unlockedBy("has_" + getHasName(item), provider.has(item));
        }
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {


        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                //// LEATHER
                // Seaweed Leather
                shaped(RecipeCategory.MISC, ModItems.SEAWEED_LEATHER, 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', Items.KELP)
                        .unlockedBy(getHasName(Items.KELP), has(Items.KELP))
                        .group("synthetic_leather")
                        .save(output);
                // Cactus Leather
                shaped(RecipeCategory.MISC, ModItems.CACTUS_LEATHER, 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', Items.CACTUS)
                        .unlockedBy(getHasName(Items.CACTUS), has(Items.CACTUS))
                        .group("synthetic_leather")
                        .save(output);
                // Apple Leather
                shaped(RecipeCategory.MISC, ModItems.APPLE_LEATHER, 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', Items.APPLE)
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .group("synthetic_leather")
                        .save(output);
                // Mushroom Leather
                List<ItemLike> mushrooms = List.of(
                        Items.BROWN_MUSHROOM,
                        Items.RED_MUSHROOM,
                        Items.SHELF_MUSHROOM
                );
                Ingredient leatherMushrooms = Ingredient.of(mushrooms.toArray(ItemLike[]::new));
                var mushroomLeatherRecipe = shaped(RecipeCategory.MISC, ModItems.MUSHROOM_LEATHER, 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', leatherMushrooms);
                for (ItemLike i : mushrooms) {
                    mushroomLeatherRecipe.unlockedBy("has_" + getHasName(i), has(i));
                }
                mushroomLeatherRecipe
                        .group("synthetic_leather")
                        .save(output);
                // Leather Shapeless - 1 of each
                shapeless(RecipeCategory.MISC, Items.LEATHER, 1)
                        .requires(ModItems.CACTUS_LEATHER)
                        .requires(ModItems.SEAWEED_LEATHER)
                        .requires(ModItems.MUSHROOM_LEATHER)
                        .requires(ModItems.APPLE_LEATHER)
                        .unlockedBy(getHasName(ModItems.CACTUS_LEATHER), has(ModItems.CACTUS_LEATHER))
                        .unlockedBy(getHasName(ModItems.SEAWEED_LEATHER), has(ModItems.SEAWEED_LEATHER))
                        .unlockedBy(getHasName(ModItems.MUSHROOM_LEATHER), has(ModItems.MUSHROOM_LEATHER))
                        .unlockedBy(getHasName(ModItems.APPLE_LEATHER), has(ModItems.APPLE_LEATHER))
                        .group("synthetic_leather")
                        .save(output);


                //// HONEY / SOY OIL
                // Honey
                List<ItemLike> flowers = List.of(
                        Items.DANDELION,
                        Items.POPPY,
                        Items.BLUE_ORCHID,
                        Items.ALLIUM,
                        Items.AZURE_BLUET,
                        Items.RED_TULIP,
                        Items.ORANGE_TULIP,
                        Items.WHITE_TULIP,
                        Items.PINK_TULIP,
                        Items.OXEYE_DAISY,
                        Items.CORNFLOWER,
                        Items.LILY_OF_THE_VALLEY,
                        Items.SUNFLOWER,
                        Items.LILAC,
                        Items.ROSE_BUSH,
                        Items.PEONY,
                        Items.PEONY
                );
                Ingredient honeyFlowers = Ingredient.of(flowers.toArray(ItemLike[]::new));
                var honeyRecipe = shapeless(RecipeCategory.MISC, Items.HONEY_BOTTLE, 1)
                        .requires(Items.GLASS_BOTTLE) // maybe update to WATER_BOTTLE aka POTION at some point, but only the non-effect POTION
                        .requires(Items.SUGAR)
                        .requires(honeyFlowers)
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(Items.GLASS_BOTTLE), has(Items.GLASS_BOTTLE));
                for (ItemLike i : flowers) {
                    honeyRecipe.unlockedBy("has_" + getHasName(i), has(i));
                }
                honeyRecipe
                        .group("vegan_honey")
                        .save(output);
                // Soy Oil
                shapeless(RecipeCategory.FOOD, ModItems.SOY_OIL, 1)
                        .requires(ModItems.SOY_SEEDS)
                        .requires(ModItems.SOY_SEEDS)
                        .requires(ModItems.SOY_SEEDS)
                        .requires(Items.GLASS_BOTTLE) // maybe update to WATER_BOTTLE aka POTION at some point, but only the non-effect POTION
                        .unlockedBy(getHasName(ModItems.SOY_SEEDS), has(ModItems.SOY_SEEDS))
                        .unlockedBy(getHasName(Items.GLASS_BOTTLE), has(Items.GLASS_BOTTLE))
                        .group("oil")
                        .save(output);

                //// BREAD
                // Oat Bread
                shaped(RecipeCategory.FOOD, Items.BREAD, 1)
                        .pattern("OOO")
                        .define('O', ModItems.OATS)
                        .unlockedBy(getHasName(ModItems.OATS), has(ModItems.OATS))
                        .group("bread")
                        .save(output);
//                List<ItemLike> grainList = List.of(
//                        Items.WHEAT,
//                        ModItems.OATS
//                        );
//                Ingredient grain = Ingredient.of(grainList.toArray(ItemLike[]::new));
//                var customBreadRecipe = shaped(RecipeCategory.FOOD, Items.BREAD, 1)
//                        .pattern("GGG")
//                        .define('G', grain)
//                        .unlockedBy(getHasName(Items.WHEAT), has(Items.WHEAT))
//                        .unlockedBy(getHasName(ModItems.OATS), has(ModItems.OATS));
//                for (ItemLike i : grainList) {
//                    customBreadRecipe.unlockedBy("has_" + getHasName(i), has(i));
//                }
//                customBreadRecipe
//                        .group("bread")
//                        .save(output);


                //// PLANT MILK
                // Oat Milk
                shaped(RecipeCategory.MISC, ModItems.OAT_MILK, 1)
                        .pattern("OOO")
                        .pattern("OBO")
                        .pattern("OOO")
                        .define('O', ModItems.OATS)
                        .define('B', Items.BUCKET)
                        .unlockedBy(getHasName(ModItems.OATS), has(ModItems.OATS))
                        .unlockedBy(getHasName(Items.BUCKET), has(Items.BUCKET))
                        .group("plant_milk")
                        .save(output);
                // Soy Milk
                shaped(RecipeCategory.MISC, ModItems.SOY_MILK, 1)
                        .pattern("SSS")
                        .pattern("SBS")
                        .pattern("SSS")
                        .define('S', ModItems.SOY)
                        .define('B', Items.BUCKET)
                        .unlockedBy(getHasName(ModItems.SOY), has(ModItems.SOY))
                        .unlockedBy(getHasName(Items.BUCKET), has(Items.BUCKET))
                        .group("plant_milk")
                        .save(output);


                //// PLANT BASED VANILLA ALTERNATIVES
                // Cake
                List<ItemLike> plantMilk = List.of(
                        ModItems.OAT_MILK,
                        ModItems.SOY_MILK
                );
                Ingredient cakeMilk = Ingredient.of(plantMilk.toArray(ItemLike[]::new));
                var plantBasedCakeRecipe = shaped(RecipeCategory.FOOD, Items.CAKE, 1)
                        .pattern("VVV")
                        .pattern("EGE")
                        .pattern("AAA")
                        .define('V', cakeMilk)
                        .define('E', Items.SUGAR)
                        .define('G', ModItems.SOY_OIL)
                        .define('A', Items.WHEAT)
                        .unlockedBy(getHasName(Items.WHEAT), has(Items.WHEAT))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(ModItems.SOY_OIL), has(ModItems.SOY_OIL));
                for (ItemLike i : plantMilk) {
                    plantBasedCakeRecipe.unlockedBy("has_" + getHasName(i), has(i));
                }
                plantBasedCakeRecipe
                        .group("cake")
                        .save(output);
                // Pumpkin Pie
                shapeless(RecipeCategory.FOOD, Items.PUMPKIN_PIE, 1)
                        .requires(ModItems.SOY_OIL)
                        .requires(Items.PUMPKIN)
                        .requires(Items.SUGAR)
                        .unlockedBy(getHasName(ModItems.SOY_OIL), has(ModItems.SOY_OIL))
                        .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                        .unlockedBy(getHasName(Items.PUMPKIN), has(Items.PUMPKIN))
                        .group("cake")
                        .save(output);
                // Rabbit Stew
                List<ItemLike> plantBasedMeat = List.of(
                        ModItems.SEITAN,
                        ModItems.TOFU,
                        ModItems.SMOKED_TOFU
                );
                Ingredient rabbitStewPlantMeat = Ingredient.of(plantBasedMeat.toArray(ItemLike[]::new));
                var plantBasedRabbitStewRecipe = shaped(RecipeCategory.FOOD, Items.RABBIT_STEW, 1)
                        .pattern(" V ")
                        .pattern("EGA")
                        .pattern(" N ")
                        .define('V', rabbitStewPlantMeat)
                        .define('E', Items.CARROT)
                        .define('G', Items.BAKED_POTATO)
                        .define('A', leatherMushrooms)
                        .define('N', Items.BOWL)
                        .unlockedBy(getHasName(Items.CARROT), has(Items.CARROT))
                        .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO))
                        .unlockedBy(getHasName(Items.BOWL), has(Items.BOWL));
                for (ItemLike i : mushrooms) {
                    mushroomLeatherRecipe.unlockedBy("has_" + getHasName(i), has(i));
                }
                for (ItemLike i : plantBasedMeat) {
                    mushroomLeatherRecipe.unlockedBy("has_" + getHasName(i), has(i));
                }
                plantBasedRabbitStewRecipe
                        .group("stew")
                        .save(output);


                //// WOOL
                // Wool
                shaped(RecipeCategory.DECORATIONS, Items.WOOL.white(), 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', ModItems.COTTON)
                        .unlockedBy(getHasName(ModItems.COTTON), has(ModItems.COTTON))
                        .group("cotton")
                        .save(output);
                // Feather
                shaped(RecipeCategory.MISC, Items.FEATHER, 1)
                        .pattern("  F")
                        .pattern(" F ")
                        .pattern("F  ")
                        .define('F', ModItems.COTTON)
                        .unlockedBy(getHasName(ModItems.COTTON), has(ModItems.COTTON))
                        .group("cotton")
                        .save(output);


                //// PLANT BASED MEAT
                // Seitan
                shaped(RecipeCategory.FOOD, ModItems.SEITAN, 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', Items.WHEAT)
                        .unlockedBy(getHasName(Items.WHEAT), has(Items.WHEAT))
                        .group("plant_meat")
                        .save(output);
                // Tofu
                shaped(RecipeCategory.FOOD, ModItems.TOFU, 1)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R', ModItems.SOY)
                        .unlockedBy(getHasName(ModItems.SOY), has(ModItems.SOY))
                        .group("plant_meat")
                        .save(output);
                // Smoked Tofu (Furnace)
                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ModItems.TOFU),
                        RecipeCategory.FOOD,
                        CookingBookCategory.FOOD,
                        ModItems.SMOKED_TOFU,
                        0.35F,
                        200
                        )
                        .unlockedBy(getHasName(ModItems.TOFU), has(ModItems.TOFU))
                        .save(output, "smoked_tofu_from_smelting");;
                // Smoked Tofu (Smoker)
                SimpleCookingRecipeBuilder.smoking(
                        Ingredient.of(ModItems.TOFU),
                        RecipeCategory.FOOD,
                        ModItems.SMOKED_TOFU,
                        0.35f,
                        100
                        )
                        .unlockedBy(getHasName(ModItems.TOFU), has(ModItems.TOFU))
                        .save(output, "smoked_tofu_from_smoking");
                // Smoked Tofu (Campfire)
                SimpleCookingRecipeBuilder.campfireCooking(
                        Ingredient.of(ModItems.TOFU),
                        RecipeCategory.FOOD,
                        ModItems.SMOKED_TOFU,
                        0.35f,
                        600
                        )
                        .unlockedBy(getHasName(ModItems.TOFU), has(ModItems.TOFU))
                        .save(output, "smoked_tofu_from_campfire_cooking");
            }
        };
    }

    @Override
    public String getName() {
        return "Vegan Expansion Recipe";
    }
}