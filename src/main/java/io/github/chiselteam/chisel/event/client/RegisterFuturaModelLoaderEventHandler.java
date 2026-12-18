package io.github.chiselteam.chisel.event.client;

import io.github.chiselteam.chisel.Chisel;
import io.github.chiselteam.chisel.client.model.FuturaModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(modid = Chisel.MODID, value = Dist.CLIENT)
public final class RegisterFuturaModelLoaderEventHandler {
    private RegisterFuturaModelLoaderEventHandler() {
    }

    @SubscribeEvent
    public static void register(ModelEvent.RegisterGeometryLoaders event) {
        event.register(FuturaModel.ID, FuturaModel.LOADER);
    }
}
