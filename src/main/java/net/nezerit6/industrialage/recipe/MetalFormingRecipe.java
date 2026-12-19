package net.nezerit6.industrialage.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.nezerit6.industrialage.registry.ModRecipes;

import java.util.Locale;

public record MetalFormingRecipe(Mode mode, SizedIngredient ingredient, ItemStack result) implements Recipe<MetalFormingRecipe.Input> {
    public enum Mode implements StringRepresentable {
        EXTRUDING, ROLLING, CUTTING;

        public static final Codec<Mode> CODEC = StringRepresentable.fromEnum(Mode::values);
        public static final StreamCodec<ByteBuf, Mode> STREAM_CODEC = ByteBufCodecs.VAR_INT.map(index -> values()[index], Mode::ordinal);

        public Mode next() {
            return values()[(ordinal() + 1) % values().length];
        }

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public record Input(ItemStack item, Mode mode) implements RecipeInput {
        @Override
        public ItemStack getItem(int index) {
            return item;
        }

        @Override
        public int size() {
            return 1;
        }
    }

    @Override
    public boolean matches(Input input, Level level) {
        return input.mode() == mode && ingredient.ingredient().test(input.item());
    }

    @Override
    public ItemStack assemble(Input input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, ingredient.ingredient());
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.METAL_FORMING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipes.METAL_FORMING.get();
    }

    public static final class Serializer implements RecipeSerializer<MetalFormingRecipe> {
        private static final MapCodec<MetalFormingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Mode.CODEC.fieldOf("mode").forGetter(MetalFormingRecipe::mode),
                SizedIngredient.FLAT_CODEC.fieldOf("ingredient").forGetter(MetalFormingRecipe::ingredient),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(MetalFormingRecipe::result)
        ).apply(instance, MetalFormingRecipe::new));
        private static final StreamCodec<RegistryFriendlyByteBuf, MetalFormingRecipe> STREAM_CODEC = StreamCodec.composite(
                Mode.STREAM_CODEC, MetalFormingRecipe::mode,
                SizedIngredient.STREAM_CODEC, MetalFormingRecipe::ingredient,
                ItemStack.STREAM_CODEC, MetalFormingRecipe::result,
                MetalFormingRecipe::new);

        @Override
        public MapCodec<MetalFormingRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, MetalFormingRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}