package com.example.montazer.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import com.example.montazer.MyCarEntity;

public class MyCarClient implements ClientModInitializer {

	public static final ModelLayerLocation LAYER = new ModelLayerLocation(Identifier.fromNamespaceAndPath("montazer", "my_car"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(LAYER, MyCarModel::createBodyLayer);
		Registry.register(BuiltInClientRegistries.ENTITY_RENDERER,
			ResourceKey.create(ClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath("montazer", "renderer/my_car")),
			(EntityRendererProvider<MyCarEntity>) MyCarRenderer::new);
	}
}
