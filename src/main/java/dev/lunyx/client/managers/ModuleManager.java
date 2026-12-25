package dev.lunyx.client.managers;

import dev.lunyx.client.module.Module;
import dev.lunyx.client.module.impl.combat.*;
import dev.lunyx.client.module.impl.kit.*;
import dev.lunyx.client.module.impl.misc.*;
import dev.lunyx.client.module.impl.movement.*;
import dev.lunyx.client.module.impl.visual.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    public void init() {
        modules.addAll(Arrays.asList(
                new KillAura(),
                new AimAssist(),
                new AutoClicker(),
                new Triggerbot(),
                new AutoMace(),
                new AutoCrystal(),
                new AutoAnchor(),
                new AnchorMacro(),
                new ShieldBreaker(),
                new BreachSwap(),
                new BowAimbot(),
                new Velocity(),
                new Reach(),
                new Criticals(),
                new AutoTotem(),
                new KitSword(),
                new KitMace(),
                new KitCrystal(),
                new KitElytra(),
                new KitSpearMace(),
                new KitAnchor(),
                new KitAxe(),
                new KitPot(),
                new Sprint(),
                new NoJumpDelay(),
                new VelocityMove(),
                new ClickGui(),
                new ConfigModule(),
                new MiddleClickFriend(),
                new SelfDestruct(),
                new ESP(),
                new NameTags(),
                new Hud()
        ));
    }

    public List<Module> getModules() { return modules; }

    public List<Module> getByCategory(dev.lunyx.client.module.Category category) {
        return modules.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public Module getByName(String name) {
        return modules.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public void onTick() {
        for (Module m : modules) if (m.isEnabled()) m.onTick();
    }
}
