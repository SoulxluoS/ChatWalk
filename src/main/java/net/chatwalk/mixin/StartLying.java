package net.chatwalk.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.chatwalk.LiterallyJustOneBoolean.LieAboutMovingForward;

@Mixin(value = Gui.class, priority = 1500)
public abstract class StartLying {
    @Inject(
        method = "handleKeybinds",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;openChatScreen(Lnet/minecraft/client/gui/components/ChatComponent$ChatMethod;)V")
    )
    void moveChatBoi(CallbackInfo ci) {
        // if the player is holding W
        if (Minecraft.getInstance().options.keyUp.isDown()) {
            // lie and tell the server that we are still moving forward despite having chat open
            LieAboutMovingForward = true;
        }
    }
}
