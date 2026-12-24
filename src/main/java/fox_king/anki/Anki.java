    package fox_king.anki;

    import com.mojang.logging.LogUtils;
    import net.minecraft.client.Minecraft;
    import net.minecraft.core.registries.Registries;
    import net.minecraft.world.item.CreativeModeTab;
    import net.minecraft.world.item.CreativeModeTabs;
    import net.minecraft.world.level.block.Blocks;
    import net.minecraftforge.api.distmarker.Dist;
    import net.minecraftforge.common.MinecraftForge;
    import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
    import net.minecraftforge.event.server.ServerStartingEvent;
    import net.minecraftforge.eventbus.api.IEventBus;
    import net.minecraftforge.eventbus.api.SubscribeEvent;
    import net.minecraftforge.fml.ModLoadingContext;
    import net.minecraftforge.fml.common.Mod;
    import net.minecraftforge.fml.config.ModConfig;
    import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
    import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
    import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
    import net.minecraftforge.registries.DeferredRegister;
    import net.minecraftforge.registries.ForgeRegistries;
    import net.minecraftforge.registries.RegistryObject;
    import org.slf4j.Logger;

    import fox_king.anki.blocks.Modblocks;
    import fox_king.anki.item.Moditems;
    import static fox_king.anki.item.Moditems.SMILES;
    import static fox_king.anki.item.Moditems.ITEMS;
    import static fox_king.anki.blocks.Modblocks.BLOCKS;
    import static fox_king.anki.creative.CreativeTab.CREATIVE_MODE_TABS;
    // import static fox_king.anki.creative.CreativeTab.

    @Mod(Anki.MODID)
    public class Anki {

        public static final String MODID = "anki";
        private static final Logger LOGGER = LogUtils.getLogger();

        // BUS
        public Anki () {
            IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

            // Register commonSetup for modloading
            modEventBus.addListener(this::commonSetup);

            BLOCKS.register(modEventBus);
            ITEMS.register(modEventBus);

            // Register for server and other game events
            MinecraftForge.EVENT_BUS.register(this);

            // Register ForgeConfigSpec
            ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        }

        private void commonSetup(final FMLCommonSetupEvent event) {
            LOGGER.info("HELLO FROM COMMON SETUP");
            LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

            if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

            LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

            Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
        }
        // CREATIVE TAB HERE

        // You can use SubscribeEvent and let the Event Bus discover methods to call
        @SubscribeEvent
        public void onServerStarting(ServerStartingEvent event) {
            LOGGER.info("HELLO from server starting");
        }

        // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
        @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
        public static class ClientModEvents {

            @SubscribeEvent
            public static void onClientSetup(FMLClientSetupEvent event) {
                LOGGER.info("HELLO FROM CLIENT SETUP");
                LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
            }
        }
    }
