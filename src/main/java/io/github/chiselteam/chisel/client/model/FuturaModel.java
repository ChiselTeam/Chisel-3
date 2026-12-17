package io.github.chiselteam.chisel.client.model;

import com.mojang.serialization.MapCodec;
import io.github.chiselteam.chisel.Chisel;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ResolvableModel;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.neoforged.neoforge.client.model.block.CustomBlockModelDefinition;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public record FuturaModel(BlockStateModelPart single, BlockStateModelPart horizontal,
                          BlockStateModelPart vertical, BlockStateModelPart center) implements BlockStateModel {
    private static boolean pair(BlockAndTintGetter level, BlockPos pos, Block block, Direction axis) {
        return level.getBlockState(pos.relative(axis)).is(block)
                && level.getBlockState(pos.relative(axis.getOpposite())).is(block);
    }

    @Override
    public void collectParts(RandomSource random, List<BlockStateModelPart> output) {
        output.add(single);
    }

    @Override
    public void collectParts(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random,
                             List<BlockStateModelPart> output) {
        // Opposite faces share a plane. On the top and bottom, texture up/down runs along Z.
        Block block = state.getBlock();
        boolean x = pair(level, pos, block, Direction.EAST);
        boolean y = pair(level, pos, block, Direction.UP);
        boolean z = pair(level, pos, block, Direction.SOUTH);
        output.add(new Faces(select(level, pos, block, z, y, Direction.SOUTH, Direction.UP),
                select(level, pos, block, x, z, Direction.EAST, Direction.SOUTH),
                select(level, pos, block, x, y, Direction.EAST, Direction.UP)));
    }

    private BlockStateModelPart select(BlockAndTintGetter level, BlockPos pos, Block block, boolean across,
                                       boolean along, Direction right, Direction up) {
        // 1.7.10 SubmapManagerFakeController checks all eight before giving vertical lines priority.
        if (across && along && pair(level, pos.relative(right), block, up)
                && pair(level, pos.relative(right.getOpposite()), block, up)) {
            return center;
        }
        if (along) return vertical;
        return across ? horizontal : single;
    }

    @Override
    public Material.Baked particleMaterial() {
        return single.particleMaterial();
    }

    @Override
    public int materialFlags() {
        return single.materialFlags() | horizontal.materialFlags() | vertical.materialFlags() | center.materialFlags();
    }

    public record Definition(Identifier model) implements CustomBlockModelDefinition, BlockStateModel.UnbakedRoot {
        public static final Identifier ID = Chisel.prefix("futura");
        public static final MapCodec<Definition> CODEC = Identifier.CODEC.fieldOf("model").xmap(Definition::new, Definition::model);

        @Override
        public MapCodec<Definition> codec() {
            return CODEC;
        }

        @Override
        public Map<BlockState, UnbakedRoot> instantiate(StateDefinition<Block, BlockState> states, Supplier<String> source) {
            Map<BlockState, UnbakedRoot> result = new HashMap<>();
            states.getPossibleStates().forEach(state -> result.put(state, this));
            return result;
        }

        @Override
        public void resolveDependencies(ResolvableModel.Resolver resolver) {
            resolver.markDependency(model);
            resolver.markDependency(model.withSuffix("_horizontal"));
            resolver.markDependency(model.withSuffix("_vertical"));
            resolver.markDependency(model.withSuffix("_center"));
        }

        @Override
        public BlockStateModel bake(BlockState state, ModelBaker baker) {
            return new FuturaModel(new Variant(model).bake(baker),
                    new Variant(model.withSuffix("_horizontal")).bake(baker),
                    new Variant(model.withSuffix("_vertical")).bake(baker),
                    new Variant(model.withSuffix("_center")).bake(baker));
        }

        @Override
        public Object visualEqualityGroup(BlockState state) {
            return this;
        }
    }

    private record Faces(BlockStateModelPart x, BlockStateModelPart y, BlockStateModelPart z) implements BlockStateModelPart {
        @Override
        public List<BakedQuad> getQuads(@Nullable Direction side) {
            if (side == null) return List.of();
            return switch (side.getAxis()) {
                case X -> x.getQuads(side);
                case Y -> y.getQuads(side);
                case Z -> z.getQuads(side);
            };
        }

        @Override
        public boolean useAmbientOcclusion() {
            return true;
        }

        @Override
        public Material.Baked particleMaterial() {
            return x.particleMaterial();
        }

        @Override
        public int materialFlags() {
            return x.materialFlags() | y.materialFlags() | z.materialFlags();
        }
    }
}
