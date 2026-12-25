    package fox_king.anki;

    import com.mojang.logging.LogUtils;
    import net.minecraft.client.Minecraft;
    import net.minecraft.core.registries.Registries;
    import net.minecraft.network.chat.Component;
    import net.minecraft.world.item.CreativeModeTab;
    import net.minecraft.world.item.CreativeModeTabs;
    import net.minecraft.world.item.ItemStack;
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

    import static fox_king.anki.item.Moditems.*;
    import static fox_king.anki.blocks.Modblocks.*;

    @Mod(Anki.MODID)
    public class Anki {

        public static final String MODID = "anki";
        private static final Logger LOGGER = LogUtils.getLogger();

        public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
                DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

        public static final RegistryObject<CreativeModeTab> ANKI_TAB = CREATIVE_MODE_TABS.register("anki_tab", () -> CreativeModeTab.builder()
                .title(Component.translatable("item_group." + MODID + ".anki"))
                .icon(() -> new ItemStack(SMILES.get()))
                .displayItems((params, output) -> {
                    output.accept(CUSTOM_ORE.get());
                    output.accept(SMILES.get());
                    output.accept(CORNER_SLOPE.get());
                })
                .build()
        );


        // BUS
        public Anki () {
            IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

            // Register commonSetup for modloading
            modEventBus.addListener(this::commonSetup);
            modEventBus.addListener(this::addCreative);

            BLOCKS.register(modEventBus);
            ITEMS.register(modEventBus);
            CREATIVE_MODE_TABS.register(modEventBus);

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

        public void addCreative(BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                event.accept(CORNER_SLOPE.get());
            }

        }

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
