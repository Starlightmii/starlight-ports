package com.coui.appcompat.progressbar;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3646f;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3650k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3647g = Float.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3648h = Float.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3642a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3643b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3644c = 0.0f;
    public float d = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3649i = 0;

    public final float a() {
        return this.f3648h == Float.MIN_VALUE ? this.d : this.f3647g;
    }

    public final float b() {
        float f2 = this.f3648h;
        return f2 == Float.MIN_VALUE ? this.f3644c : f2;
    }

    public final void c(float f2) {
        if (f2 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        this.f3646f = Math.max(0.0f, f2);
    }

    public final void d(float f2) {
        if (f2 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        this.f3645e = Math.max(0.0f, f2);
    }
}
