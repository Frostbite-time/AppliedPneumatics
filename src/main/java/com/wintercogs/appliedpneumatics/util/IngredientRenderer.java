package com.wintercogs.appliedpneumatics.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;


/**
 * 在UI中绘制水面纹理的辅助类
 */
public class IngredientRenderer
{
    private static final int TEXTURE_SIZE = 16;
    private static final int MIN_FLUID_HEIGHT = 1;

    /**
     * 为传入的液体画一个标准的16x16的贴图
     */
    public static void darwFluidAs16WHTiledSprite(@NotNull GuiGraphicsExtractor guiGraphics, @NotNull Fluid fluid, int posX, int posY)
    {
        FluidModel model = Minecraft.getInstance().getModelManager().getFluidStateModelSet().get(fluid.defaultFluidState());
        TextureAtlasSprite sprite = model.stillMaterial().sprite();
        FluidTintSource tintSource = model.fluidTintSource();
        int tint = tintSource != null ? tintSource.colorAsStack(new FluidStack(fluid, 1)) : -1;
        drawTiledSprite(guiGraphics, 16, 16, tint, 16, sprite, posX, posY);
    }

    /**
     * 为传入的液体画一个标准的16x16的贴图
     */
    public static void darwFluidAs16WHTiledSprite(@NotNull GuiGraphicsExtractor guiGraphics, @NotNull FluidStack fluidStack, int posX, int posY)
    {
        if (!fluidStack.isEmpty())
        {
            Fluid fluid = fluidStack.getFluid();
            FluidModel model = Minecraft.getInstance().getModelManager().getFluidStateModelSet().get(fluid.defaultFluidState());
            TextureAtlasSprite sprite = model.stillMaterial().sprite();
            FluidTintSource tintSource = model.fluidTintSource();
            int tint = tintSource != null ? tintSource.colorAsStack(fluidStack) : -1;
            drawTiledSprite(guiGraphics, 16, 16, tint, 16, sprite, posX, posY);
        }
    }

    public static void drawTiledSprite(GuiGraphicsExtractor guiGraphics, final int tiledWidth, final int tiledHeight, int color, long scaledAmount, TextureAtlasSprite sprite, int posX, int posY)
    {
        int argb = ARGB.opaque(color);

        final int xTileCount = tiledWidth / TEXTURE_SIZE;
        final int xRemainder = tiledWidth - (xTileCount * TEXTURE_SIZE);
        final long yTileCount = scaledAmount / TEXTURE_SIZE;
        final long yRemainder = scaledAmount - (yTileCount * TEXTURE_SIZE);

        final int yStart = tiledHeight + posY;

        for (int xTile = 0; xTile <= xTileCount; xTile++)
        {
            for (int yTile = 0; yTile <= yTileCount; yTile++)
            {
                int width = (xTile == xTileCount) ? xRemainder : TEXTURE_SIZE;
                long height = (yTile == yTileCount) ? yRemainder : TEXTURE_SIZE;
                int x = posX + (xTile * TEXTURE_SIZE);
                int y = yStart - ((yTile + 1) * TEXTURE_SIZE);
                if (width > 0 && height > 0)
                {
                    int maskTop = (int) (TEXTURE_SIZE - height);
                    int maskRight = TEXTURE_SIZE - width;
                    if (maskTop > 0 || maskRight > 0)
                    {
                        guiGraphics.enableScissor(x, y + maskTop, x + width, y + TEXTURE_SIZE);
                        guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, TEXTURE_SIZE, TEXTURE_SIZE, argb);
                        guiGraphics.disableScissor();
                    }
                    else
                    {
                        guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, TEXTURE_SIZE, TEXTURE_SIZE, argb);
                    }
                }
            }
        }
    }
}
