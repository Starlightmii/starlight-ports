package com.coui.appcompat;

import android.content.Context;
import android.graphics.BlendMode;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlendMode f3182b;
    public final BlendMode c;

    public a(float f3, BlendMode blendModeLayer1, BlendMode blendModeLayer2) {
        kotlin.jvm.internal.j.g(blendModeLayer1, "blendModeLayer1");
        kotlin.jvm.internal.j.g(blendModeLayer2, "blendModeLayer2");
        this.f3181a = f3;
        this.f3182b = blendModeLayer1;
        this.c = blendModeLayer2;
    }

    public abstract int a(Context context);

    public abstract int b(Context context);
}
