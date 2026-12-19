package net.nezerit6.industrialage.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.gui.handlers.IGuiClickableArea;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.client.ProcessingScreen;
import net.nezerit6.industrialage.machine.ElectricFurnaceMenu;
import net.nezerit6.industrialage.machine.ExtractorMenu;
import net.nezerit6.industrialage.machine.MetalFormerMenu;
import net.nezerit6.industrialage.machine.CompressorMenu;
import net.nezerit6.industrialage.machine.MaceratorMenu;
import net.nezerit6.industrialage.recipe.CrushingRecipe;
import net.nezerit6.industrialage.recipe.ExtractingRecipe;
import net.nezerit6.industrialage.recipe.MetalFormingRecipe;
import net.nezerit6.industrialage.recipe.CompressingRecipe;
import net.nezerit6.industrialage.registry.ModItems;
import net.nezerit6.industrialage.registry.ModRecipes;

import java.util.Collection;
import java.util.List;

@JeiPlugin
public class IndustrialAgeJeiPlugin implements IModPlugin {
    public static final RecipeType<RecipeHolder<CrushingRecipe>> CRUSHING = RecipeType.createRecipeHolderType(IndustrialAge.id("crushing"));
    public static final RecipeType<RecipeHolder<ExtractingRecipe>> EXTRACTING = RecipeType.createRecipeHolderType(IndustrialAge.id("extracting"));
    public static final RecipeType<RecipeHolder<MetalFormingRecipe>> METAL_FORMING = RecipeType.createRecipeHolderType(IndustrialAge.id("metal_forming"));
    public static final RecipeType<RecipeHolder<CompressingRecipe>> COMPRESSING = RecipeType.createRecipeHolderType(IndustrialAge.id("compressing"));

    @Override
    public ResourceLocation getPluginUid() {
        return IndustrialAge.id("jei");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new CrushingCategory(registration.getJeiHelpers().getGuiHelper(), CRUSHING, ModItems.MACERATOR.get(), Config.MACERATOR_TIME.getDefault()));
        registration.addRecipeCategories(new ExtractingCategory(registration.getJeiHelpers().getGuiHelper(), EXTRACTING, ModItems.EXTRACTOR.get(), Config.EXTRACTOR_TIME.getDefault()));
        registration.addRecipeCategories(new MetalFormingCategory(registration.getJeiHelpers().getGuiHelper(), METAL_FORMING, ModItems.METAL_FORMER.get(), Config.METAL_FORMER_TIME.getDefault()));
        registration.addRecipeCategories(new CompressingCategory(registration.getJeiHelpers().getGuiHelper(), COMPRESSING, ModItems.COMPRESSOR.get(), Config.COMPRESSOR_TIME.getDefault()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(CRUSHING, Minecraft.getInstance().level.getRecipeManager().getAllRecipesFor(ModRecipes.CRUSHING.get()));
        registration.addRecipes(EXTRACTING, Minecraft.getInstance().level.getRecipeManager().getAllRecipesFor(ModRecipes.EXTRACTING.get()));
        registration.addRecipes(METAL_FORMING, Minecraft.getInstance().level.getRecipeManager().getAllRecipesFor(ModRecipes.METAL_FORMING.get()));
        registration.addRecipes(COMPRESSING, Minecraft.getInstance().level.getRecipeManager().getAllRecipesFor(ModRecipes.COMPRESSING.get()));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(ModItems.MACERATOR.get(), CRUSHING);
        registration.addRecipeCatalyst(ModItems.EXTRACTOR.get(), EXTRACTING);
        registration.addRecipeCatalyst(ModItems.METAL_FORMER.get(), METAL_FORMING);
        registration.addRecipeCatalyst(ModItems.COMPRESSOR.get(), COMPRESSING);
        registration.addRecipeCatalyst(ModItems.ELECTRIC_FURNACE.get(), RecipeTypes.SMELTING);
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGuiContainerHandler((Class) ProcessingScreen.class, new IGuiContainerHandler<ProcessingScreen<?>>() {
            @Override
            public Collection<IGuiClickableArea> getGuiClickableAreas(ProcessingScreen<?> screen, double mouseX, double mouseY) {
                RecipeType<?> type = screen.getMenu() instanceof MaceratorMenu ? CRUSHING
                        : screen.getMenu() instanceof ExtractorMenu ? EXTRACTING
                        : screen.getMenu() instanceof MetalFormerMenu ? METAL_FORMING
                        : screen.getMenu() instanceof CompressorMenu ? COMPRESSING
                        : screen.getMenu() instanceof ElectricFurnaceMenu ? RecipeTypes.SMELTING : null;
                return type == null ? List.of() : List.of(IGuiClickableArea.createBasic(79, 34, 24, 16, type));
            }
        });
    }
}