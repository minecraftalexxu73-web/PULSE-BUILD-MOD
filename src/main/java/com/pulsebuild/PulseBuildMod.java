
package com.pulsebuild;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ResourceLocation;

@Mod(modid = PulseBuildMod.MODID, name = "PULSE BUILD MOD", version = "1.0")
@Mod.EventBusSubscriber
public class PulseBuildMod {

    public static final String MODID = "pulsebuild";

    public static final Block PULSE_BLOCK = create("pulse_block", 5F, 10F, 0F);
    public static final Block PULSE_BLACK = create("pulse_black", 5F, 10F, 0F);
    public static final Block PULSE_GLOW = create("pulse_glow", 3F, 5F, 1F);
    public static final Block PULSE_BRICKS = create("pulse_bricks", 6F, 15F, 0F);

    private static Block create(String name, float hardness, float resistance, float light) {
        return new Block(Material.ROCK)
            .setRegistryName(new ResourceLocation(MODID, name))
            .setUnlocalizedName(name)
            .setHardness(hardness)
            .setResistance(resistance)
            .setLightLevel(light)
            .setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(
            PULSE_BLOCK, PULSE_BLACK, PULSE_GLOW, PULSE_BRICKS
        );
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            new ItemBlock(PULSE_BLOCK).setRegistryName(PULSE_BLOCK.getRegistryName()),
            new ItemBlock(PULSE_BLACK).setRegistryName(PULSE_BLACK.getRegistryName()),
            new ItemBlock(PULSE_GLOW).setRegistryName(PULSE_GLOW.getRegistryName()),
            new ItemBlock(PULSE_BRICKS).setRegistryName(PULSE_BRICKS.getRegistryName())
        );
    }
}
