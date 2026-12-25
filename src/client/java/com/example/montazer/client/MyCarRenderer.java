package com.example.montazer.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import com.example.montazer.MyCarEntity;

public class MyCarRenderer extends MobRenderer<MyCarEntity, LivingEntityRenderState, MyCarModel> {

	private static final Identifier TEX = Identifier.fromNamespaceAndPath("montazer", "textures/entity/my_car.png");

	public MyCarRenderer(EntityRendererProvider.Context ctx) {
		super(ctx, new MyCarModel(ctx.bakeLayer(MyCarClient.LAYER)), 0.5F);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return TEX;
	}
}
