package net.mrqx.truepower.event.handler;

import com.mojang.datafixers.util.Pair;
import mods.flammpfeil.slashblade.capability.slashblade.BladeStateAccess;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.event.BladeMotionEvent;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.truepower.event.PressAndHoldCheckerRegistryEvent;
import net.mrqx.truepower.util.TruePowerComboHelper;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForge;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber
public final class PressAndHoldCheckHandler {
    public static final Set<Pair<ResourceLocation, ResourceLocation>> CHECKERS = new HashSet<>();
    
    public static void tryInit() {
        if (CHECKERS.isEmpty()) {
            PressAndHoldCheckerRegistryEvent event = new PressAndHoldCheckerRegistryEvent();
            NeoForge.EVENT_BUS.post(event);
            CHECKERS.addAll(event.checkers);
        }
    }
    
    @SubscribeEvent
    public static void onBladeMotionEvent(BladeMotionEvent event) {
        ResourceLocation combo = event.getCombo();
        LivingEntity entity = event.getEntity();
        ISlashBladeState state = BladeStateAccess.of(entity.getMainHandItem()).orElse(null);
        if (state == null) {
            return;
        }
        tryInit();
        if (CHECKERS.contains(Pair.of(combo, state.getComboSeq()))) {
            if (!TruePowerComboHelper.checkPressAndHold(entity)) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onPressAndHoldCheckerRegisterEvent(PressAndHoldCheckerRegistryEvent event) {
        event.registerChecker(ComboStateRegistry.UPPERSLASH.getId(), ComboStateRegistry.UPPERSLASH_JUMP.getId());
        event.registerChecker(ComboStateRegistry.RAPID_SLASH.getId(), ComboStateRegistry.RISING_STAR.getId());
    }
}
