package com.exoticmoss.megabreakertools;

import com.mojang.logging.LogUtils;
import com.exoticmoss.megabreakertools.client.DropClusterItemRenderer;
import net.minecraft.resources.ResourceLocation;
import com.exoticmoss.megabreakertools.component.ModDataComponents;
import com.exoticmoss.megabreakertools.item.ModCreativeModTabs;
import com.exoticmoss.megabreakertools.item.ModItems;
import com.exoticmoss.megabreakertools.network.ToggleMiningModePacket;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.slf4j.Logger;


@Mod(MegaBreakerTools.MODID)
public class MegaBreakerTools {
    public static final String MODID = "megabreakertools";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MegaBreakerTools(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);


        ModItems.Register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModCreativeModTabs.register(modEventBus);

        modEventBus.addListener(this::registerPackets);

        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }


    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }

        // The key that opens the tool settings screen (G by default, can be changed in Controls)
        @SubscribeEvent
        public static void registerKeys(net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent event) {
            event.register(com.exoticmoss.megabreakertools.client.ToolSettingsKey.KEY);
        }

        // 3D item of the Drop Cluster (its item model is "builtin/entity": this draws it)
        @SubscribeEvent
        public static void registerItemRenderers(net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent event) {
            event.registerItem(new net.neoforged.neoforge.client.extensions.common.IClientItemExtensions() {
                private DropClusterItemRenderer renderer;

                @Override
                public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                    if (renderer == null) renderer = new DropClusterItemRenderer();
                    return renderer;
                }
            }, com.exoticmoss.megabreakertools.item.ModItems.DROP_CLUSTER.get());
        }

    }

    private void registerPackets(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(MODID);

        registrar.playToServer(
                ToggleMiningModePacket.TYPE,
                ToggleMiningModePacket.STREAM_CODEC,
                ToggleMiningModePacket::handle
        );

        // Tool settings screen: mode and area size
        registrar.playToServer(
                com.exoticmoss.megabreakertools.network.ToolSettingsPacket.TYPE,
                com.exoticmoss.megabreakertools.network.ToolSettingsPacket.STREAM_CODEC,
                com.exoticmoss.megabreakertools.network.ToolSettingsPacket::handle
        );

        // Cluster screen: take everything out / delete items
        registrar.playToServer(
                com.exoticmoss.megabreakertools.network.ClusterActionPacket.TYPE,
                com.exoticmoss.megabreakertools.network.ClusterActionPacket.STREAM_CODEC,
                com.exoticmoss.megabreakertools.network.ClusterActionPacket::handle
        );
    }

}
