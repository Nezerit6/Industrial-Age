package net.nezerit6.industrialage;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue GENERATOR_OUTPUT;
    public static final ModConfigSpec.IntValue GENERATOR_CAPACITY;
    public static final ModConfigSpec.DoubleValue GENERATOR_FUEL_MULTIPLIER;
    public static final ModConfigSpec.IntValue ENERGY_CELL_CAPACITY;
    public static final ModConfigSpec.IntValue FURNACE_CAPACITY;
    public static final ModConfigSpec.IntValue FURNACE_CONSUMPTION;
    public static final ModConfigSpec.IntValue FURNACE_TIME;
    public static final ModConfigSpec.IntValue MACERATOR_CAPACITY;
    public static final ModConfigSpec.IntValue MACERATOR_CONSUMPTION;
    public static final ModConfigSpec.IntValue MACERATOR_TIME;
    public static final ModConfigSpec.IntValue EXTRACTOR_CAPACITY;
    public static final ModConfigSpec.IntValue EXTRACTOR_CONSUMPTION;
    public static final ModConfigSpec.IntValue EXTRACTOR_TIME;
    public static final ModConfigSpec.IntValue METAL_FORMER_CAPACITY;
    public static final ModConfigSpec.IntValue METAL_FORMER_CONSUMPTION;
    public static final ModConfigSpec.IntValue METAL_FORMER_TIME;
    public static final ModConfigSpec.IntValue COMPRESSOR_CAPACITY;
    public static final ModConfigSpec.IntValue COMPRESSOR_CONSUMPTION;
    public static final ModConfigSpec.IntValue COMPRESSOR_TIME;

    static {
        BUILDER.push("solid_fuel_generator");
        GENERATOR_OUTPUT = BUILDER.comment("FE produced per tick while burning.")
                .defineInRange("output", 12, 1, 1_000_000);
        GENERATOR_CAPACITY = BUILDER.comment("Internal buffer, FE.")
                .defineInRange("capacity", 6000, 1, Integer.MAX_VALUE);
        GENERATOR_FUEL_MULTIPLIER = BUILDER.comment("Burn time relative to a vanilla furnace.")
                .defineInRange("fuelMultiplier", 0.5, 0.01, 100.0);
        BUILDER.pop();
        BUILDER.push("lv_energy_cell");
        ENERGY_CELL_CAPACITY = BUILDER.comment("Storage, FE.")
                .defineInRange("capacity", 40_000, 1, Integer.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("electric_furnace");
        FURNACE_CAPACITY = BUILDER.comment("Internal buffer, FE.")
                .defineInRange("capacity", 2000, 1, Integer.MAX_VALUE);
        FURNACE_CONSUMPTION = BUILDER.comment("FE per tick while smelting.")
                .defineInRange("consumption", 3, 0, 1_000_000);
        FURNACE_TIME = BUILDER.comment("Ticks per item.")
                .defineInRange("time", 100, 1, 100_000);
        BUILDER.pop();
        BUILDER.push("macerator");
        MACERATOR_CAPACITY = BUILDER.comment("Internal buffer, FE.")
                .defineInRange("capacity", 2000, 1, Integer.MAX_VALUE);
        MACERATOR_CONSUMPTION = BUILDER.comment("FE per tick while crushing.")
                .defineInRange("consumption", 2, 0, 1_000_000);
        MACERATOR_TIME = BUILDER.comment("Ticks per operation.")
                .defineInRange("time", 300, 1, 100_000);
        BUILDER.pop();
        BUILDER.push("extractor");
        EXTRACTOR_CAPACITY = BUILDER.comment("Internal buffer, FE.")
                .defineInRange("capacity", 2000, 1, Integer.MAX_VALUE);
        EXTRACTOR_CONSUMPTION = BUILDER.comment("FE per tick while extracting.")
                .defineInRange("consumption", 2, 0, 1_000_000);
        EXTRACTOR_TIME = BUILDER.comment("Ticks per operation.")
                .defineInRange("time", 400, 1, 100_000);
        BUILDER.pop();
        BUILDER.push("metal_former");
        METAL_FORMER_CAPACITY = BUILDER.comment("Internal buffer, FE.")
                .defineInRange("capacity", 2000, 1, Integer.MAX_VALUE);
        METAL_FORMER_CONSUMPTION = BUILDER.comment("FE per tick while metal_forming.")
                .defineInRange("consumption", 10, 0, 1_000_000);
        METAL_FORMER_TIME = BUILDER.comment("Ticks per operation.")
                .defineInRange("time", 200, 1, 100_000);
        BUILDER.pop();
        BUILDER.push("compressor");
        COMPRESSOR_CAPACITY = BUILDER.comment("Internal buffer, FE.")
                .defineInRange("capacity", 2000, 1, Integer.MAX_VALUE);
        COMPRESSOR_CONSUMPTION = BUILDER.comment("FE per tick while compressing.")
                .defineInRange("consumption", 2, 0, 1_000_000);
        COMPRESSOR_TIME = BUILDER.comment("Ticks per operation.")
                .defineInRange("time", 400, 1, 100_000);
        BUILDER.pop();
    }

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {
    }
}