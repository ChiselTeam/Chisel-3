package io.github.chiselteam.chisel.datagen.model.generator;

import io.github.chiselteam.chisel.api.family.Variant;
import io.github.chiselteam.chisel.client.model.FuturaModel;
import io.github.chiselteam.chisel.datagen.model.VariantModelGenerator;
import io.github.chiselteam.chisel.datagen.model.VariantTextures;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelDispatcher;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class FuturaModelGenerator extends VariantModelGenerator {
    @Override
    public TextureMapping getTextureMapping() {
        return new TextureMapping().put(TextureSlot.ALL, VariantTextures.get(variant));
    }

    @Override
    public void generate(Variant variant, BlockModelGenerators blockModels) {
        super.generate(variant, blockModels);
        Identifier base = ModelTemplates.CUBE_ALL.create(getBlock(), getTextureMapping(), blockModels.modelOutput);
        blockModels.registerSimpleItemModel(getBlock(), base);
        for (String suffix : new String[]{"horizontal", "vertical", "center"}) {
            ModelTemplates.CUBE_ALL.create(base.withSuffix("_" + suffix),
                    new TextureMapping().put(TextureSlot.ALL, VariantTextures.get(variant, suffix)), blockModels.modelOutput);
        }
        blockModels.blockStateOutput.accept(new DefinitionGenerator(getBlock(), base));
    }

    private record DefinitionGenerator(Block block, Identifier base) implements BlockModelDefinitionGenerator {
        @Override
        public BlockStateModelDispatcher create() {
            return new BlockStateModelDispatcher(new FuturaModel.Definition(base));
        }
    }
}
