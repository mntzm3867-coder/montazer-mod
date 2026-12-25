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
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

public class CreatureJar implements ModInitializer {

	public static final String MOD_ID = "montazer";

	public static class CreatureJarBlock extends Block {
		public CreatureJarBlock(BlockBehaviour.Properties properties) { super(properties); }
		@Override
		protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
				Player player, BlockHitResult hit) {
			if (!level.isClientSide()) {
				net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getOptional(Identifier.parse("minecraft:bat")).ifPresent(t -> { var e = t.create(level, EntitySpawnReason.COMMAND); if (e != null) { e.snapTo(pos, 0.0F, 0.0F); level.addFreshEntity(e); } });
				level.setBlock(pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 2);
			}
			return InteractionResult.SUCCESS_SERVER;
		}
	}

	public static Block CREATUREJAR_BLOCK;
	public static Item CREATUREJAR_ITEM;
	@Override
	public void onInitialize() {
		ResourceKey<Block> bk = ResourceKey.create(Registries.BLOCK, id("creature_jar"));
		ResourceKey<Item> ik = ResourceKey.create(Registries.ITEM, id("creature_jar"));
		CREATUREJAR_BLOCK = Registry.register(BuiltInRegistries.BLOCK, bk,
				new CreatureJarBlock(BlockBehaviour.Properties.of().strength(0.5F, 1.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD).setId(bk)));
		CREATUREJAR_ITEM = Registry.register(BuiltInRegistries.ITEM, ik, new BlockItem(CREATUREJAR_BLOCK, new Item.Properties().setId(ik).useBlockDescriptionPrefix()));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
				.register(output -> output.accept(CREATUREJAR_ITEM));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
