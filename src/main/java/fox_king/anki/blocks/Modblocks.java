package fox_king.anki.blocks;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import fox_king.anki.blocks.CornerSlopeBlock;

import static fox_king.anki.Anki.MODID;
import static fox_king.anki.item.Moditems.ITEMS;

public class Modblocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);

    public static final RegistryObject<Block> CORNER_SLOPE =
            BLOCKS.register("corner_slope",
                    () -> new CornerSlopeBlock(BlockBehaviour.Properties.copy(Blocks.STONE)
                            .noOcclusion()
                    ));

    public static final RegistryObject<Block> CUSTOM_ORE =
            BLOCKS.register("orium", () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)
            ));

    public static final RegistryObject<Item> CORNER_SLOPE_ITEM =
            ITEMS.register("corner_slope",
                    () -> new BlockItem(Modblocks.CORNER_SLOPE.get(), new Item.Properties()));

    public static final RegistryObject<Item> CUSTOM_ORE_ITEM =
            ITEMS.register("orium",
                    () -> new BlockItem(Modblocks.CUSTOM_ORE.get(), new Item.Properties()));
}
