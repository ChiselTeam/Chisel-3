package com.periut.chisel.block;

import io.github.chiselteam.chisel.family.VariantFamilyLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Consumer;

/** Binary entry point used by Factory Blocks 1.4.0 during parallel common setup. */
public final class ChiselGroupLookup {
    private static final Map<String, Set<ResourceLocation>> MEMBERS = new ConcurrentHashMap<>();

    private ChiselGroupLookup() {}

    public static void addItemToGroup(String group, ResourceLocation item) {
        if (MEMBERS.computeIfAbsent(group, ignored -> new ConcurrentSkipListSet<>()).add(item)) {
            VariantFamilyLookup.clearCache();
        }
    }

    /** Resolve after registration, including for datapack families recreated on reload. */
    public static void forEachBlock(String group, Consumer<Block> consumer) {
        Set<ResourceLocation> ids = MEMBERS.get(group);
        if (ids == null) return;
        for (ResourceLocation id : ids) {
            if (BuiltInRegistries.ITEM.get(id) instanceof BlockItem item) {
                consumer.accept(item.getBlock());
            }
        }
    }
}
