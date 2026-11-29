package com.oplus.systemui.plugins.seedling.engine.animatorengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class AnimatorSceneException extends RuntimeException {
    private final h scene;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatorSceneException(h scene, String str) {
        super(str == null ? null : str, null);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.scene = scene;
    }
}
