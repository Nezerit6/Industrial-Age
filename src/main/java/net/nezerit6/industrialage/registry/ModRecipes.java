package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.recipe.CrushingRecipe;
import net.nezerit6.industrialage.recipe.ExtractingRecipe;
import net.nezerit6.industrialage.recipe.MetalFormingRecipe;
import net.nezerit6.industrialage.recipe.CompressingRecipe;

public final class ModRecipes {
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, IndustrialAge.MODID);
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, IndustrialAge.MODID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CrushingRecipe>> CRUSHING = TYPES.register("crushing",
            () -> RecipeType.simple(IndustrialAge.id("crushing")));
    public static final DeferredHolder<RecipeSerializer<?>, CrushingRecipe.Serializer> CRUSHING_SERIALIZER =
            SERIALIZERS.register("crushing", CrushingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<ExtractingRecipe>> EXTRACTING = TYPES.register("extracting",
            () -> RecipeType.simple(IndustrialAge.id("extracting")));
    public static final DeferredHolder<RecipeSerializer<?>, ExtractingRecipe.Serializer> EXTRACTING_SERIALIZER =
            SERIALIZERS.register("extracting", ExtractingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<MetalFormingRecipe>> METAL_FORMING = TYPES.register("metal_forming",
            () -> RecipeType.simple(IndustrialAge.id("metal_forming")));
    public static final DeferredHolder<RecipeSerializer<?>, MetalFormingRecipe.Serializer> METAL_FORMING_SERIALIZER =
            SERIALIZERS.register("metal_forming", MetalFormingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<CompressingRecipe>> COMPRESSING = TYPES.register("compressing",
            () -> RecipeType.simple(IndustrialAge.id("compressing")));
    public static final DeferredHolder<RecipeSerializer<?>, CompressingRecipe.Serializer> COMPRESSING_SERIALIZER =
            SERIALIZERS.register("compressing", CompressingRecipe.Serializer::new);

    private ModRecipes() {
    }
}