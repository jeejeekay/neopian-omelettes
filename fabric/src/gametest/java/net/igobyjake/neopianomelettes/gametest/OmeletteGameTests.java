package net.igobyjake.neopianomelettes.gametest;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

// Fabric runs every @GameTest method listed through the "fabric-gametest" entrypoint
// (src/gametest/resources/fabric.mod.json). The checks themselves are in OmeletteChecks.
public class OmeletteGameTests implements FabricGameTest {
    @GameTest(template = EMPTY_STRUCTURE)
    public void eating(GameTestHelper helper) { OmeletteChecks.eating(helper); }
}
