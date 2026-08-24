package com.neimressu.ragdollRevive.Mixins;

import com.neimressu.ragdollRevive.DamageHandler;
import dev.leo.sableplayerragdoll.api.RagdollAPI;
import dev.leo.sableplayerragdoll.api.RagdollLaunchOptions;
import dev.leo.sableplayerragdoll.api.RagdollPoseSnapshot;
import dev.leo.sableplayerragdoll.api.RagdollSession;
import net.minecraft.server.level.ServerPlayer;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RagdollAPI.class)
public class RagdollAPIMixin {

    @Inject(
            method = "finishLaunch",
            at = @At("RETURN")
    )
    private static void ragdollRevive$finishLaunch(
            ServerPlayer player,
            RagdollLaunchOptions resolvedOptions,
            Vector3d linear,
            Vector3d angular,
            RagdollPoseSnapshot pose,
            CallbackInfoReturnable<RagdollSession> cir
    ) {
        RagdollSession session = cir.getReturnValue();

        if (session == null) {
            return;
        }

        DamageHandler.onRagdollSessionCreated(player, session);
    }
}