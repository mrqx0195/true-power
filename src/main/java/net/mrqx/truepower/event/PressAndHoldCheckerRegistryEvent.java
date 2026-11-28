package net.mrqx.truepower.event;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;

import java.util.HashSet;
import java.util.Set;

public class PressAndHoldCheckerRegistryEvent extends Event {
    public final Set<Pair<ResourceLocation, ResourceLocation>> checkers = new HashSet<>();
    
    public PressAndHoldCheckerRegistryEvent() {
    }
    
    public void registerChecker(ResourceLocation nowCombo, ResourceLocation nextCombo) {
        checkers.add(Pair.of(nowCombo, nextCombo));
    }
}
