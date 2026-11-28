package dev.tr7zw.notenoughanimations.mixins;

import net.minecraft.client.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.tr7zw.notenoughanimations.NEAnimationsLoader;
import net.minecraft.client.renderer.LevelRenderer;

//? if < 1.21.6 {

/*import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
*///? }

//? if >= 1.21.0 {

//? if >= 1.21.2 {

import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
//? }
//? }
//? if <= 1.20.4 {

/*import com.mojang.blaze3d.vertex.PoseStack;
*///? }
   //? if >= 1.19.3 {

import org.joml.*;
//? } else {

/*import com.mojang.math.Matrix4f;
*///? }

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {

    @Inject(method = /*? >= 26.2 {*/ "render" /*?} else {*/ /*"renderLevel" *//*?}*/, at = @At("HEAD"))
    //? if >= 26.4 {

    public void render(final GraphicsResourceAllocator resourceAllocator, final boolean renderOutline,
            final net.minecraft.client.renderer.state.level.CameraRenderState cameraState,
            final com.mojang.renderpearl.api.buffers.GpuBufferSlice fogBuffer, final boolean consistentDepthRequired,
            CallbackInfo ci) {
        float tickDelta = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        //? } else if >= 26.3 {
        /*
        public void render(final GraphicsResourceAllocator resourceAllocator, final boolean renderOutline,
            final net.minecraft.client.renderer.state.level.CameraRenderState cameraState,
            final com.mojang.renderpearl.api.buffers.GpuBufferSlice terrainFog, final Vector4f fogColor,
            final boolean shouldRenderSky, final boolean consistentDepthRequired, CallbackInfo ci) {
        float tickDelta = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
         */
        //? } else  if >= 26.2 {

        /*public void render(final GraphicsResourceAllocator resourceAllocator, final DeltaTracker deltaTracker,
            final boolean renderOutline, final net.minecraft.client.renderer.state.level.CameraRenderState cameraState,
            final Matrix4fc modelViewMatrix, final com.mojang.blaze3d.buffers.GpuBufferSlice terrainFog,
            final Vector4f fogColor, final boolean shouldRenderSky, CallbackInfo ci) {
        float tickDelta = deltaTracker.getGameTimeDeltaPartialTick(false);
         
        *///? } else if >= 26.0 {

        /*public void renderLevel(final GraphicsResourceAllocator resourceAllocator, final DeltaTracker deltaTracker,
            final boolean renderOutline, final net.minecraft.client.renderer.state.level.CameraRenderState cameraState,
            final Matrix4fc modelViewMatrix, final com.mojang.blaze3d.buffers.GpuBufferSlice terrainFog,
            final Vector4f fogColor, final boolean shouldRenderSky,
            final net.minecraft.client.renderer.chunk.ChunkSectionsToRender chunkSectionsToRender, CallbackInfo ci) {
        float tickDelta = deltaTracker.getGameTimeDeltaPartialTick(false);
        *///? } else if >= 1.21.9 {

        /*public void renderLevel(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker, boolean bl,
            Camera camera, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3,
            com.mojang.blaze3d.buffers.GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo ci) {
        float tickDelta = deltaTracker.getGameTimeDeltaPartialTick(false);
        *///? } else if <= 1.20.4 {

        /*private void beforeRender(PoseStack matrices, float tickDelta, long limitTime, boolean renderBlockOutline,
                Camera camera, GameRenderer gameRenderer, LightTexture lightmapTextureManager, Matrix4f matrix4f, CallbackInfo ci) {
        *///? } else if < 1.21.0 {

        /*private void beforeRender(float tickDelta, long l, boolean bl, Camera camera, GameRenderer gameRenderer,
                LightTexture lightTexture, Matrix4f matrix4f, Matrix4f matrix4f2, CallbackInfo ci) {
        *///? } else if < 1.21.2 {

        /*private void beforeRender(DeltaTracker deltaTracker, boolean bl, Camera camera, GameRenderer gameRenderer,
               LightTexture lightTexture, Matrix4f matrix4f, Matrix4f matrix4f2, CallbackInfo ci) {
           float tickDelta = deltaTracker.getGameTimeDeltaPartialTick(false);
        *///? } else if < 1.21.6 {

        /*private void beforeRender(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker,
               boolean bl, Camera camera, GameRenderer gameRenderer,
        //? if <= 1.21.3 {
        
         /^LightTexture lightTexture, 
        ^///? }
               Matrix4f matrix4f, Matrix4f matrix4f2, CallbackInfo ci) {
            float tickDelta = deltaTracker.getGameTimeDeltaPartialTick(false);
        *///? } else {

        /*public void renderLevel(GraphicsResourceAllocator graphicsResourceAllocator, DeltaTracker deltaTracker, boolean bl,
               Camera camera, Matrix4f matrix4f, Matrix4f matrix4f2,
               com.mojang.blaze3d.buffers.GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean bl2, CallbackInfo ci) {
           float tickDelta = deltaTracker.getGameTimeDeltaPartialTick(false);
        *///? }
        NEAnimationsLoader.INSTANCE.playerTransformer.setDeltaTick(tickDelta);
        //        NEAnimationsLoader.INSTANCE.playerTransformer.nextFrame();
    }

}
