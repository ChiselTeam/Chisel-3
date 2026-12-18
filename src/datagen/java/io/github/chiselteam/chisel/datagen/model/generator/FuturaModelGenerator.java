package io.github.chiselteam.chisel.datagen.model.generator;

import com.google.gson.JsonObject;
import io.github.chiselteam.chisel.api.family.Variant;
import io.github.chiselteam.chisel.client.model.FuturaModel;
import io.github.chiselteam.chisel.datagen.model.BlockModels;
import io.github.chiselteam.chisel.datagen.model.VariantModelGenerator;
import io.github.chiselteam.chisel.datagen.model.VariantTextures;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;

public final class FuturaModelGenerator extends VariantModelGenerator {
    @Override
    public TextureMapping getTextureMapping() {
        return new TextureMapping().put(TextureSlot.ALL, VariantTextures.get(variant));
    }

    @Override
    public void generate(Variant variant, BlockModels blockModels) {
        super.generate(variant, blockModels);
        var base = ModelLocationUtils.getModelLocation(getBlock());
        var single = ModelTemplates.CUBE_ALL.createWithSuffix(getBlock(), "_single", getTextureMapping(), blockModels.modelOutput);
        for (String part : new String[]{"horizontal", "vertical", "center"}) {
            ModelTemplates.CUBE_ALL.createWithSuffix(getBlock(), "_" + part,
                    new TextureMapping().put(TextureSlot.ALL, VariantTextures.get(variant, part)), blockModels.modelOutput);
        }
        blockModels.modelOutput.accept(base, () -> {
            var json = new JsonObject();
            json.addProperty("loader", FuturaModel.ID.toString());
            json.addProperty("model", base.toString());
            return json;
        });
        blockModels.registerSimpleItemModel(getBlock(), single);
        generateSimpleBlockState(BlockModels.plainVariant(base));
    }
}
