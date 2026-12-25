package com.example.montazer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class MyCar implements ModInitializer {

	public static final String MOD_ID = "montazer";
	public static Item MYCAR_EGG;

	@Override
	public void onInitialize() {
		ResourceKey<EntityType<?>> typeKey = ResourceKey.create(Registries.ENTITY_TYPE, id("my_car"));
		MyCarEntity.TYPE = Registry.register(BuiltInRegistries.ENTITY_TYPE, typeKey,
			EntityType.Builder.of(MyCarEntity::new, MobCategory.CREATURE)
				.sized(1.40F, 1.10F).clientTrackingRange(10).build(typeKey));
		FabricDefaultAttributeRegistry.register(MyCarEntity.TYPE, MyCarEntity.createAttributes());
		ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, id("my_car_spawn_egg"));
		MYCAR_EGG = Registry.register(BuiltInRegistries.ITEM, eggKey,
			new SpawnEggItem(new Item.Properties().setId(eggKey).spawns(MyCarEntity.TYPE)));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
			.register(output -> output.accept(MYCAR_EGG));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
