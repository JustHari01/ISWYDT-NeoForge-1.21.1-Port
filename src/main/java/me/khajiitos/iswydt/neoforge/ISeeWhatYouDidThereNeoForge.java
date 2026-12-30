package me.khajiitos.iswydt.neoforge;

import me.khajiitos.iswydt.common.ISeeWhatYouDidThere;

import me.khajiitos.iswydt.common.config.ClothConfigScreenMaker;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(ISeeWhatYouDidThere.MOD_ID)
public class ISeeWhatYouDidThereNeoForge {
    public ISeeWhatYouDidThereNeoForge(ModContainer modContainer) {
        ISeeWhatYouDidThere.init();
        NeoForge.EVENT_BUS.register(new EventListeners());

        if (FMLLoader.getDist() == Dist.CLIENT && net.neoforged.fml.ModList.get().isLoaded("cloth_config")) {
            modContainer.registerExtensionPoint(IConfigScreenFactory.class, (container, parent) -> ClothConfigScreenMaker.create(parent));
        }
    }
}
