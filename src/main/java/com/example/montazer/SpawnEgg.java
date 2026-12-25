package com.example.montazer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public class SpawnEgg implements ModInitializer {

	public static final String MOD_ID = "montazer";

	public static final int HATCH_TICKS = 600;
	public static final int HATCH_COUNT = 1;
	public static Block EGG;
	public static Item EGG_ITEM;

	public static class EggBlock extends Block {
		public EggBlock(BlockBehaviour.Properties properties) {
			super(properties);
		}

		@Override
		protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
			super.onPlace(state, level, pos, oldState, moved);
			if (!level.isClientSide()) level.scheduleTick(pos, this, HATCH_TICKS);
		}

		@Override
		protected void tick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random) {
			super.tick(state, level, pos, random);
			for (int i = 0; i < HATCH_COUNT; i++) {
			net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getOptional(Identifier.parse("minecraft:wolf")).ifPresent(t -> {
				var spawned = t.create(level, EntitySpawnReason.COMMAND);
				if (spawned != null) {
					spawned.snapTo(pos, 0.0F, 0.0F);
					level.addFreshEntity(spawned);
				}
			});
			}
			level.levelEvent(1032, pos, 0);
			level.removeBlock(pos, false);
		}
	}

	@Override
	public void onInitialize() {
		ResourceKey<Block> bk = ResourceKey.create(Registries.BLOCK, id("spawn_egg"));
		ResourceKey<Item> ik = ResourceKey.create(Registries.ITEM, id("spawn_egg"));
		EGG = Registry.register(BuiltInRegistries.BLOCK, bk,
				new EggBlock(BlockBehaviour.Properties.of().strength(0.8F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.STONE).setId(bk)));
		EGG_ITEM = Registry.register(BuiltInRegistries.ITEM, ik, new BlockItem(EGG, new Item.Properties().setId(ik).useBlockDescriptionPrefix()));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS)
				.register(output -> output.accept(EGG_ITEM));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
