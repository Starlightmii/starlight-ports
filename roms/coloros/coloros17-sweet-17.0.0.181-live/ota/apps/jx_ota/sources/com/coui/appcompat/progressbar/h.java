package com.coui.appcompat.progressbar;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4466f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4471k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4467g = Float.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4468h = Float.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4463a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4464b = 0.0f;
    public float c = 0.0f;
    public float d = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4469i = 0;

    public final float a() {
        return this.f4468h == Float.MIN_VALUE ? this.d : this.f4467g;
    }

    public final float b() {
        float f3 = this.f4468h;
        return f3 == Float.MIN_VALUE ? this.c : f3;
    }

    public final void c(float f3) {
        if (f3 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
        }
        this.f4466f = Math.max(0.0f, f3);
    }

    public final void d(float f3) {
        if (f3 < 0.0f) {
            Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
        }
        this.f4465e = Math.max(0.0f, f3);
    }
}
