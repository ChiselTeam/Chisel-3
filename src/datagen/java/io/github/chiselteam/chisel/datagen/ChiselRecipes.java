package io.github.chiselteam.chisel.datagen;

import io.github.chiselteam.chisel.content.ChiselFamilies;
import io.github.chiselteam.chisel.registry.ChiselBlocks;
import io.github.chiselteam.chisel.registry.ChiselItems;
import io.github.chiselteam.chisel.registry.ChiselTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.common.conditions.NotCondition;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ChiselRecipes extends RecipeProvider {

    private RecipeOutput output;
    public ChiselRecipes(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(packOutput, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput output) {
        this.output=output;
        // MARK: Blocks
        smeltingResultFromBase(output, ChiselFamilies.C_CONCRETE.getVariant("concrete_raw").get(), Blocks.GRAVEL);

        stoneAround("has_glowstone", Tags.Items.DUSTS_GLOWSTONE, ChiselFamilies.ANTIBLOCK.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_redstone", Tags.Items.DUSTS_REDSTONE, ChiselFamilies.FUTURA.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_quartz", Tags.Items.GEMS_QUARTZ, ChiselFamilies.LABORATORY.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_iron_ingot", Tags.Items.INGOTS_IRON, ChiselFamilies.TYRIAN.getFamily().getVariants().getFirst().getBlock(), 32);
        stoneAround("has_pink_dye", Tags.Items.DYES_PINK, ChiselFamilies.VALENTINES.getFamily().getVariants().getFirst().getBlock(), 4);
        stoneAround("has_coal", ItemTags.COALS, ChiselFamilies.GRIMSTONE.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_coal_block", Tags.Items.STORAGE_BLOCKS_COAL, ChiselFamilies.HEX_PLATING.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_feather", Tags.Items.FEATHERS, ChiselFamilies.HOLYSTONE.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_lava_bucket", Tags.Items.BUCKETS_LAVA, ChiselFamilies.LAVASTONE.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_water_bucket", Tags.Items.BUCKETS_WATER, ChiselFamilies.WATERSTONE.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_blue_dye", Tags.Items.DYES_BLUE, ChiselFamilies.TEMPLE.getFamily().getVariants().getFirst().getBlock(), 8);
        stoneAround("has_sign", ItemTags.SIGNS, ChiselFamilies.WARNING.getFamily().getVariants().getFirst().getBlock(), 4);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.REDSTONE_SEA_LAMP.getFamily().getVariants().getFirst().getBlock().asItem(), 1))
                .pattern(" R ")
                .pattern("RSR")
                .pattern(" R ")
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .define('S', Items.SEA_LANTERN)
                .unlockedBy("has_sea_lantern", has(Items.SEA_LANTERN))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.FANTASY.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GLG")
                .pattern("L L")
                .pattern("GLG")
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('L', ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone")))
                .unlockedBy("has_limestone", has(ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone"))))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.FANTASY_PURPLE.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GLG")
                .pattern("LDL")
                .pattern("GLG")
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('L', ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone")))
                .define('D', Tags.Items.DYES_PURPLE)
                .unlockedBy("has_limestone", has(ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone"))))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.FANTASY_GREEN.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GLG")
                .pattern("LDL")
                .pattern("GLG")
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('L', ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone")))
                .define('D', Tags.Items.DYES_GREEN)
                .unlockedBy("has_limestone", has(ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone"))))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.FANTASY_BLUE.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GLG")
                .pattern("LDL")
                .pattern("GLG")
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('L', ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone")))
                .define('D', Tags.Items.DYES_BLUE)
                .unlockedBy("has_limestone", has(ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone"))))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.FANTASY_RED.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GLG")
                .pattern("LDL")
                .pattern("GLG")
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('L', ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone")))
                .define('D', Tags.Items.DYES_RED)
                .unlockedBy("has_limestone", has(ItemTags.create(ResourceLocation.fromNamespaceAndPath("chisel", "limestone"))))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.MOSSY_TEMPLE.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("SSS")
                .pattern("SDS")
                .pattern("SSS")
                .define('S', Tags.Items.COBBLESTONES_MOSSY)
                .define('D', Tags.Items.DYES_BLUE)
                .unlockedBy("has_blue_dye", has(Tags.Items.DYES_BLUE))
                .save(output);

        shapeless(RecipeCategory.MISC, new ItemStack(ChiselFamilies.MOSSY_STONE.getFamily().getVariants().getFirst().getBlock().asItem(), 1))
                .requires(Items.STONE)
                .requires(Ingredient.of(Items.VINE, Items.MOSS_BLOCK))
                .unlockedBy("has_stone", has(Items.STONE))
                .save(output);

        shapeless(RecipeCategory.MISC, new ItemStack(ChiselFamilies.MOSSY_DEEPSLATE.getFamily().getVariants().getFirst().getBlock().asItem(), 1))
                .requires(Items.DEEPSLATE)
                .requires(Ingredient.of(Items.VINE, Items.MOSS_BLOCK))
                .unlockedBy("has_deepslate", has(Items.DEEPSLATE))
                .save(output);
        
        shapeless(RecipeCategory.MISC, new ItemStack(ChiselFamilies.MOSSY_BLACKSTONE.getFamily().getVariants().getFirst().getBlock().asItem(), 1))
                .requires(Items.BLACKSTONE)
                .requires(Ingredient.of(Items.VINE, Items.MOSS_BLOCK))
                .unlockedBy("has_blackstone", has(Items.BLACKSTONE))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.LIMINAL.getFamily().getVariants().getFirst().getBlock().asItem(), 16))
                .pattern(" O ")
                .pattern("ODO")
                .pattern(" O ")
                .define('O', ItemTags.PLANKS)
                .define('D', ItemTags.WOODEN_DOORS)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.KITCHEN.getFamily().getVariants().getFirst().getBlock().asItem(), 16))
                .pattern("WB")
                .pattern("BW")
                .define('W', Items.WHITE_CONCRETE)
                .define('B', Items.BLACK_CONCRETE)
                .unlockedBy("has_white_concrete", has(Items.WHITE_CONCRETE))
                .save(output);

        for (var color : DyeColor.values()) {
            shapeless(RecipeCategory.MISC, new ItemStack(ChiselFamilies.LIGHT.get(color.getId()).getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .requires(Items.SEA_LANTERN)
                .requires(color.getTag())
                .unlockedBy("has_" + color.getName() + "_dye", has(color.getTag()))
                .save(output);
        }

        for (var color : DyeColor.values()) {
            shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.OAK_FRAMED_STAINED_GLASS.get(color.getId()).getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GGG")
                .pattern("GIG")
                .pattern("GGG")
                .define('I', Items.OAK_PLANKS)
                    .define('G', ChiselFamilies.STAINED_GLASS.get(color.getId()).getFamily().getVariants().getFirst().getBlock())
                    .unlockedBy("has_" + color.getName() + "_stained_glass", has(ChiselFamilies.STAINED_GLASS.get(color.getId()).getFamily().getVariants().getFirst().getBlock()))
                .save(output);
        }

        for (var color : DyeColor.values()) {
            shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.STEEL_FRAMED_STAINED_GLASS.get(color.getId()).getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GGG")
                .pattern("GIG")
                .pattern("GGG")
                .define('I', Tags.Items.INGOTS_IRON)
                    .define('G', ChiselFamilies.STAINED_GLASS.get(color.getId()).getFamily().getVariants().getFirst().getBlock())
                    .unlockedBy("has_" + color.getName() + "_stained_glass", has(ChiselFamilies.STAINED_GLASS.get(color.getId()).getFamily().getVariants().getFirst().getBlock()))
                .save(output);
        }

        shapeless(RecipeCategory.MISC, new ItemStack(ChiselFamilies.NEXUS.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .requires(Items.SEA_LANTERN)
                .requires(Items.WHITE_CONCRETE)
                .unlockedBy("has_white_concrete", has(Items.WHITE_CONCRETE))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.STEEL_FRAMED_GLASS.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GGG")
                .pattern("GIG")
                .pattern("GGG")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('G', Tags.Items.GLASS_BLOCKS_COLORLESS)
                .unlockedBy("has_glass", has(Tags.Items.GLASS_BLOCKS))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.OAK_FRAMED_GLASS.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("GGG")
                .pattern("GIG")
                .pattern("GGG")
                .define('I', Items.OAK_PLANKS)
                .define('G', Tags.Items.GLASS_BLOCKS_COLORLESS)
                .unlockedBy("has_glass", has(Tags.Items.GLASS_BLOCKS))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.BRIGHT_GLASS.getFamily().getVariants().getFirst().getBlock().asItem(), 1))
                .pattern(" D ")
                .pattern("DGD")
                .pattern(" D ")
                .define('D', Tags.Items.DUSTS_GLOWSTONE)
                .define('G', Tags.Items.GLASS_BLOCKS_COLORLESS)
                .unlockedBy("has_glowstone", has(Tags.Items.DUSTS_GLOWSTONE))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.FACTORY.getFamily().getVariants().getFirst().getBlock().asItem(), 32))
                .pattern("SIS")
                .pattern("I I")
                .pattern("SIS")
                .define('S', Tags.Items.STONES)
                .define('I', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_iron_ingots", has(Tags.Items.INGOTS_IRON))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.STEAMPUNK.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("SCS")
                .pattern("C C")
                .pattern("SCS")
                .define('S', Tags.Items.STONES)
                .define('C', Tags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper_ingot", has(Tags.Items.INGOTS_COPPER))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.PAPERWALL.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("PPP")
                .pattern("PSP")
                .pattern("PPP")
                .define('P', Items.PAPER)
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_paper", has(Items.PAPER))
                .save(output);


        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.ROAD_LINE.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("WRW")
                .pattern("WRW")
                .pattern("WRW")
                .define('W', Tags.Items.DYES_WHITE)
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .unlockedBy("has_white_dye", has(Tags.Items.DYES_WHITE))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.TECHNICAL.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("SIS")
                .pattern("ISI")
                .pattern("SIS")
                .define('S', Tags.Items.STONES)
                .define('I', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.VOIDSTONE.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("OSO")
                .pattern("SES")
                .pattern("OSO")
                .define('S', Tags.Items.STONES)
                .define('E', Items.ENDER_PEARL)
                .define('O', Tags.Items.OBSIDIANS)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(output);

        shaped(RecipeCategory.MISC, new ItemStack(ChiselFamilies.ENERGIZED_VOIDSTONE.getFamily().getVariants().getFirst().getBlock().asItem(), 8))
                .pattern("OSO")
                .pattern("SES")
                .pattern("OSO")
                .define('S', Tags.Items.STONES)
                .define('E', Items.ENDER_EYE)
                .define('O', Tags.Items.OBSIDIANS)
                .unlockedBy("has_ender_eye", has(Items.ENDER_EYE))
                .save(output);

        shaped(RecipeCategory.MISC, ChiselFamilies.MILITARY.getVariant("military_imperial_camo").get())
                .pattern("SIS")
                .pattern("IGI")
                .pattern("SIS")
                .define('S', Tags.Items.STONES)
                .define('I', Tags.Items.INGOTS_IRON)
                .define('G', Tags.Items.NUGGETS_GOLD)
                .unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
                .save(output);

        shaped(RecipeCategory.MISC, ChiselFamilies.SHINGLE.getFamily().getVariants().getFirst().getBlock().asItem())
                .pattern(" B")
                .pattern("BC")
                .define('B', Tags.Items.BRICKS)
                .define('C', Items.CLAY_BALL)
                .unlockedBy("has_bricks", has(Tags.Items.BRICKS))
                .save(output);

        shaped(RecipeCategory.TOOLS, ChiselBlocks.AUTO_CHISEL)
                .pattern("SSS")
                .pattern(" I ")
                .pattern("SSS")
                .define('S', Blocks.STONE_SLAB)
                .define('I', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
                .save(output);

        shaped(RecipeCategory.TOOLS, ChiselBlocks.BUILDERS_GUIDE)
                .pattern("III")
                .pattern("ITI")
                .pattern("III")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('T', Items.TORCH)
                .unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
                .save(output);

        // MARK: Items
        shaped(RecipeCategory.TOOLS, ChiselItems.MEASURING_TAPE)
                .pattern(" WW")
                .pattern("SSW")
                .define('S', Tags.Items.STRINGS)
                .define('W', ItemTags.PLANKS)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(output);

        shaped(RecipeCategory.TOOLS, ChiselItems.CLOUD_IN_A_BOTTLE)
                .pattern("G G")
                .pattern("GQG")
                .pattern(" G ")
                .define('G', Blocks.GLASS)
                .define('Q', Tags.Items.GEMS_QUARTZ)
                .unlockedBy("has_glass", has(Blocks.GLASS))
                .save(output);

        shaped(RecipeCategory.TOOLS, ChiselItems.BALL_O_MOSS)
                .pattern("VSV")
                .pattern("SVS")
                .pattern("VSV")
                .define('V', Ingredient.of(Items.VINE, Items.MOSS_BLOCK))
                .define('S', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_vine", has(Blocks.VINE))
                .save(output);

        // Continuum 2 removes both stone tools from progression.
        var continuum = new ModLoadedCondition("ftbcontinuum2companion");
        shapeless(RecipeCategory.MISC, ChiselItems.SMASHING_ROCK, 16)
                .requires(Items.STONE_PICKAXE)
                .requires(Items.GLASS_BOTTLE)
                .requires(Items.STONE_SHOVEL)
                .unlockedBy("has_stone_pickaxe", has(Items.STONE_PICKAXE))
                .save(output.withConditions(new NotCondition(continuum)));

        shapeless(RecipeCategory.MISC, ChiselItems.SMASHING_ROCK, 16)
                .requires(Items.IRON_PICKAXE)
                .requires(Items.GLASS_BOTTLE)
                .requires(Items.IRON_SHOVEL)
                .unlockedBy("has_iron_pickaxe", has(Items.IRON_PICKAXE))
                .save(output.withConditions(continuum), ResourceLocation.parse("chisel:smashingrock_continuum"));

        shapeless(RecipeCategory.MISC, ChiselItems.BUILDERS_HANDBOOK, 1)
                .requires(ChiselTags.CHISEL)
                .requires(Items.BOOK)
                .unlockedBy("has_chisel", has(ChiselTags.CHISEL))
                .save(output);

        shaped(RecipeCategory.TOOLS, ChiselItems.TROWEL, 1)
                .pattern(" S ")
                .pattern("III")
                .define('S', Tags.Items.RODS_WOODEN)
                .define('I', Tags.Items.INGOTS_IRON)
                .unlockedBy("has_iron_ingot", has(Tags.Items.INGOTS_IRON))
                .save(output);

        upgradeRecipe("has_sugar", Items.SUGAR, ChiselItems.UPGRADE_SPEED);
        upgradeRecipe("has_hopper", Blocks.HOPPER, ChiselItems.UPGRADE_AUTOMATION);
        upgradeRecipe("has_chest", Blocks.CHEST, ChiselItems.UPGRADE_STACK);
        upgradeRecipe("has_anvil", Blocks.ANVIL, ChiselItems.UPGRADE_REVERSION);

        chiselRecipe("has_iron", Tags.Items.INGOTS_IRON, ChiselItems.CHISEL_IRON);
        chiselRecipe("has_diamond", Tags.Items.GEMS_DIAMOND, ChiselItems.CHISEL_DIAMOND);
        chiselRecipe("has_obsidian", Tags.Items.OBSIDIANS, ChiselItems.CHISEL_OBSIDIAN);
        chiselRecipe("has_ender_pearl", Tags.Items.ENDER_PEARLS, ChiselItems.OFFSET_TOOL);
        chiselRecipe("has_wool", ItemTags.WOOL, ChiselItems.PALETTE_BUILDER);
    }

    private void stoneAround(String unlockedBy, TagKey<Item> recipeItem, ItemLike outputItem, int count) {
        shaped(RecipeCategory.MISC, new ItemStack(outputItem.asItem(), count))
                .pattern("SSS")
                .pattern("SRS")
                .pattern("SSS")
                .define('S', Tags.Items.STONES)
                .define('R', recipeItem)
                .unlockedBy(unlockedBy, has(recipeItem))
                .save(output);
    }

    private void upgradeRecipe(String unlockedBy, ItemLike recipeItem, ItemLike upgradeItem) {
        shaped(RecipeCategory.MISC, upgradeItem)
                .pattern("IEI")
                .pattern("EUE")
                .pattern("RRR")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('E', Tags.Items.GEMS_EMERALD)
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .define('U', recipeItem)
                .unlockedBy(unlockedBy, has(recipeItem))
                .save(output);
    }

    private void chiselRecipe(String unlockedBy, TagKey<Item> recipeItem, ItemLike upgradeItem) {
        shaped(RecipeCategory.TOOLS, upgradeItem)
                .pattern(" Y")
                .pattern("X ")
                .define('X', Tags.Items.RODS_WOODEN)
                .define('Y', recipeItem)
                .unlockedBy(unlockedBy, has(recipeItem))
                .save(output);
    }

    private static net.minecraft.data.recipes.ShapedRecipeBuilder shaped(RecipeCategory category, ItemStack stack) { return net.minecraft.data.recipes.ShapedRecipeBuilder.shaped(category,stack); }
    private static net.minecraft.data.recipes.ShapedRecipeBuilder shaped(RecipeCategory category, net.minecraft.world.level.ItemLike item) { return net.minecraft.data.recipes.ShapedRecipeBuilder.shaped(category,item); }
    private static net.minecraft.data.recipes.ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemStack stack) { return net.minecraft.data.recipes.ShapelessRecipeBuilder.shapeless(category,stack); }
    private static net.minecraft.data.recipes.ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike item, int count) { return net.minecraft.data.recipes.ShapedRecipeBuilder.shaped(category,item,count); }
    private static net.minecraft.data.recipes.ShapelessRecipeBuilder shapeless(RecipeCategory category, ItemLike item, int count) { return net.minecraft.data.recipes.ShapelessRecipeBuilder.shapeless(category,item,count); }
}
