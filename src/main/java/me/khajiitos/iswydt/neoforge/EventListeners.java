package me.khajiitos.iswydt.neoforge;

import me.khajiitos.iswydt.common.ISeeWhatYouDidThere;
import me.khajiitos.iswydt.common.action.PlaceAnvilRecord;
import me.khajiitos.iswydt.common.action.StartFireActionRecord;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BaseFireBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public class EventListeners {

    @SubscribeEvent
    public void onTick(ServerTickEvent.Pre e) {
        ISeeWhatYouDidThere.tick();
    }

    @SubscribeEvent
    public void onPlace(BlockEvent.EntityPlaceEvent e) {
        if (e.getEntity() instanceof LivingEntity living) {
            if (e.getPlacedBlock().getBlock() instanceof BaseFireBlock) {
                ISeeWhatYouDidThere.addHazardousActionServer(new StartFireActionRecord(living, living.level(), e.getPos()));
            } else if (e.getPlacedBlock().getBlock() instanceof AnvilBlock) {
                ISeeWhatYouDidThere.addHazardousActionServer(new PlaceAnvilRecord(living, living.level(), e.getPos()));
            }
        }
    }

    @SubscribeEvent
    public void onServerStopped(ServerStoppedEvent e) {
        ISeeWhatYouDidThere.hazardousActions.clear();
    }
}
