package pl.blackmc.harvester;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.BlockState;
import net.minecraft.block.NetherWartBlock;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.lwjgl.glfw.GLFW;

public class BlackMCHarvesterClient implements ClientModInitializer {
    private static final double MAX_REACH_SQUARED = 4.5 * 4.5;
    private static KeyBinding toggleKey;
    private static boolean enabled = false;
    private static BlockPos breakingTarget = null;
    private static int scanCooldown = 0;
    private static int messageCooldown = 0;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.blackmc_harvester.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                breakingTarget = null;
                if (client.player != null) {
                    client.player.sendMessage(Text.literal(enabled
                            ? "BlackMC Harvester: AUTOMATYCZNE ZBIERANIE WŁĄCZONE"
                            : "BlackMC Harvester: WYŁĄCZONE"), true);
                }
            }

            if (!enabled || client.player == null || client.world == null
                    || client.interactionManager == null) {
                return;
            }

            if (breakingTarget != null) {
                BlockState state = client.world.getBlockState(breakingTarget);
                if (isMatureWart(state)
                        && client.player.squaredDistanceTo(Vec3d.ofCenter(breakingTarget)) <= MAX_REACH_SQUARED) {
                    client.interactionManager.updateBlockBreakingProgress(breakingTarget, Direction.UP);
                    return;
                }
                breakingTarget = null;
            }

            if (++scanCooldown < 5) {
                return;
            }
            scanCooldown = 0;

            BlockPos target = findNearestMatureWart(client.world, client.player.getBlockPos(),client.player.getEntityPos());
            if (target != null) {
                breakingTarget = target;
                client.interactionManager.attackBlock(target, Direction.UP);
            } else if (++messageCooldown >= 40) {
                messageCooldown = 0;
                client.player.sendMessage(Text.literal("BlackMC Harvester: brak dojrzałego Nether Wart w zasięgu"), true);
            }
        });
    }

    private static BlockPos findNearestMatureWart(World world, BlockPos center, Vec3d playerPos) {
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;

        for (int x = -4; x <= 4; x++) {
            for (int y = -2; y <= 2; y++) {
                for (int z = -4; z <= 4; z++) {
                    BlockPos pos = center.add(x, y, z);
                    if (!isMatureWart(world.getBlockState(pos))) {
                        continue;
                    }
                    double distance = playerPos.squaredDistanceTo(Vec3d.ofCenter(pos));
                    if (distance <= MAX_REACH_SQUARED && distance < bestDistance) {
                        best = pos.toImmutable();
                        bestDistance = distance;
                    }
                }
            }
        }
        return best;
    }

    private static boolean isMatureWart(BlockState state) {
        return state.getBlock() instanceof NetherWartBlock
                && state.get(NetherWartBlock.AGE) == NetherWartBlock.MAX_AGE;
    }
}


