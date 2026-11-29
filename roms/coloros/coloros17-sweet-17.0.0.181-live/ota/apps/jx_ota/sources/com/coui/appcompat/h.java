package com.coui.appcompat;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3623b;
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3625f;

    public h(int i9, float f3, float f10, float f11, float f12, float f13) {
        this.f3622a = i9;
        this.f3623b = f3;
        this.c = f10;
        this.d = f11;
        this.f3624e = f12;
        this.f3625f = f13;
    }

    public final float a(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        return TypedValue.applyDimension(1, this.c, context.getResources().getDisplayMetrics());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3622a == hVar.f3622a && Float.compare(this.f3623b, hVar.f3623b) == 0 && Float.compare(this.c, hVar.c) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.d, hVar.d) == 0 && Float.compare(this.f3624e, hVar.f3624e) == 0 && Float.compare(this.f3625f, hVar.f3625f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3625f) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Integer.hashCode(this.f3622a) * 31, 31, this.f3623b), 31, this.c), 31, 0.0f), 31, this.d), 31, this.f3624e);
    }

    public final String toString() {
        return "StrokeEffectParams(strokeType=" + this.f3622a + ", edgeAlpha=" + this.f3623b + ", edgeWidthDp=" + this.c + ", edgeAngle=0.0, shadowFadeIn=" + this.d + ", shadowFadeOut=" + this.f3624e + ", shadowFadeScale=" + this.f3625f + ')';
    }
}
