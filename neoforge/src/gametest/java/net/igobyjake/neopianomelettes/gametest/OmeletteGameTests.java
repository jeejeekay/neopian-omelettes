package net.igobyjake.neopianomelettes.gametest;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

// NeoForge finds this class through @GameTestHolder. Each test runs in an empty 1x1x1 structure
// (src/gametest/resources/data/neopianomelettes/structures/empty.nbt). Run with ./gradlew runGameTestServer.
// The checks themselves are in OmeletteChecks.
@GameTestHolder("neopianomelettes")
@PrefixGameTestTemplate(false)
public class OmeletteGameTests {
    @GameTest(template = "empty")
    public static void eating(GameTestHelper helper) { OmeletteChecks.eating(helper); }
}
