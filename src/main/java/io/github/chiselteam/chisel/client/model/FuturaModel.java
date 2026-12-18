package io.github.chiselteam.chisel.client.model;

import io.github.chiselteam.chisel.Chisel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.data.ModelProperty;
import net.neoforged.neoforge.client.model.geometry.IGeometryBakingContext;
import net.neoforged.neoforge.client.model.geometry.IGeometryLoader;
import net.neoforged.neoforge.client.model.geometry.IUnbakedGeometry;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public final class FuturaModel extends BakedModelWrapper<BakedModel> {
    public static final ResourceLocation ID = Chisel.prefix("futura");
    public static final IGeometryLoader<Geometry> LOADER = (json, context) ->
            new Geometry(ResourceLocation.parse(GsonHelper.getAsString(json, "model")));
    private static final ModelProperty<Faces> FACES = new ModelProperty<>();

    private final BakedModel horizontal;
    private final BakedModel vertical;
    private final BakedModel center;

    private FuturaModel(BakedModel single, BakedModel horizontal, BakedModel vertical, BakedModel center) {
        super(single);
        this.horizontal = horizontal;
        this.vertical = vertical;
        this.center = center;
    }

    @Override
    public ModelData getModelData(BlockAndTintGetter level, BlockPos pos, BlockState state, ModelData data) {
        Block block = state.getBlock();
        return super.getModelData(level, pos, state, data).derive()
                .with(FACES, selectFaces(pos, neighbor -> level.getBlockState(neighbor).is(block))).build();
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource random,
                                   ModelData data, @Nullable RenderType renderType) {
        Faces faces = data.get(FACES);
        if (side == null || faces == null) return super.getQuads(state, side, random, data, renderType);
        BakedModel model = switch (faces.get(side.getAxis())) {
            case SINGLE -> originalModel;
            case HORIZONTAL -> horizontal;
            case VERTICAL -> vertical;
            case CENTER -> center;
        };
        return model.getQuads(state, side, random, data, renderType);
    }

    static Faces selectFaces(BlockPos pos, Predicate<BlockPos> connects) {
        boolean x = pair(pos, Direction.EAST, connects);
        boolean y = pair(pos, Direction.UP, connects);
        boolean z = pair(pos, Direction.SOUTH, connects);
        // Opposite faces share a plane. Top/bottom texture up/down runs along Z.
        return new Faces(select(pos, z, y, Direction.SOUTH, Direction.UP, connects),
                select(pos, x, z, Direction.EAST, Direction.SOUTH, connects),
                select(pos, x, y, Direction.EAST, Direction.UP, connects));
    }

    private static boolean pair(BlockPos pos, Direction axis, Predicate<BlockPos> connects) {
        return connects.test(pos.relative(axis)) && connects.test(pos.relative(axis.getOpposite()));
    }

    private static Part select(BlockPos pos, boolean across, boolean along, Direction right, Direction up,
                               Predicate<BlockPos> connects) {
        if (across && along && pair(pos.relative(right), up, connects)
                && pair(pos.relative(right.getOpposite()), up, connects)) return Part.CENTER;
        if (along) return Part.VERTICAL;
        return across ? Part.HORIZONTAL : Part.SINGLE;
    }

    enum Part { SINGLE, HORIZONTAL, VERTICAL, CENTER }

    record Faces(Part x, Part y, Part z) {
        Part get(Direction.Axis axis) {
            return switch (axis) {
                case X -> x;
                case Y -> y;
                case Z -> z;
            };
        }
    }

    public record Geometry(ResourceLocation model) implements IUnbakedGeometry<Geometry> {
        @Override
        public void resolveParents(Function<ResourceLocation, UnbakedModel> getter, IGeometryBakingContext context) {
            for (String part : new String[]{"single", "horizontal", "vertical", "center"}) {
                getter.apply(part(part)).resolveParents(getter);
            }
        }

        @Override
        public BakedModel bake(IGeometryBakingContext context, ModelBaker baker, Function<Material, TextureAtlasSprite> sprites,
                               ModelState state, ItemOverrides overrides) {
            return new FuturaModel(bakePart(baker, state, sprites, "single"),
                    bakePart(baker, state, sprites, "horizontal"), bakePart(baker, state, sprites, "vertical"),
                    bakePart(baker, state, sprites, "center"));
        }

        private ResourceLocation part(String name) {
            return model.withPath(path -> path + "_" + name);
        }

        private BakedModel bakePart(ModelBaker baker, ModelState state, Function<Material, TextureAtlasSprite> sprites, String name) {
            return Objects.requireNonNull(baker.bake(part(name), state, sprites), () -> "Missing Futura submodel " + part(name));
        }
    }
}
