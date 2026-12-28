package com.wintercogs.appliedpneumatics.client.gui.widgets;

import appeng.client.gui.widgets.AE2Button;
import appeng.core.AppEng;
import com.wintercogs.appliedpneumatics.AppliedPneumatics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;

/**
 * 完成美工大人的任务罢了
 */
public class AE2TinyButton extends AE2Button
{
    protected static final WidgetSprites SPRITES = new WidgetSprites(
            Identifier.fromNamespaceAndPath(AppliedPneumatics.MODID, "ae_tiny_button"),
            AppEng.makeId("button_disabled"),
            Identifier.fromNamespaceAndPath(AppliedPneumatics.MODID, "ae_tiny_button_highlighted"));

    public AE2TinyButton(int pX, int pY, int pWidth, int pHeight, Component component, OnPress onPress)
    {
        super(pX, pY, pWidth, pHeight, component, onPress);
    }

    public AE2TinyButton(Component component, OnPress onPress)
    {
        super(component, onPress);
    }


    @Override
    protected void extractContents(GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick)
    {
        Minecraft minecraft = Minecraft.getInstance();
        pGuiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, SPRITES.get(this.active, this.isHovered()),
                this.getX(), this.getY(), this.getWidth(), this.getHeight(), ARGB.white(this.alpha));
        if (!this.active)
        {
            this.renderButtonText(pGuiGraphics, minecraft.font, 2, 0x413f54 | Mth.ceil(this.alpha * 255.0F) << 24, -1);
        }
        else if (this.isHovered())
        {
            this.renderButtonText(pGuiGraphics, minecraft.font, 2, 0x517497 | Mth.ceil(this.alpha * 255.0F) << 24, 0);
        }
        else
        {
            this.renderButtonText(pGuiGraphics, minecraft.font, 2, 0xf2f2f2 | Mth.ceil(this.alpha * 255.0F) << 24, 1);
        }
    }
}
