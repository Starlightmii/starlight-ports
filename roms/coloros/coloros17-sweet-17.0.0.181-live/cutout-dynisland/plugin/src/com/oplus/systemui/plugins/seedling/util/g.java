package com.oplus.systemui.plugins.seedling.util;

import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final LinearInterpolator a = new LinearInterpolator();
    public static final PathInterpolator b = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator c = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator d = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator e = new PathInterpolator(0.6f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator f;
    public static final PathInterpolator g;
    public static final PathInterpolator h;
    public static final PathInterpolator i;

    static {
        new PathInterpolator(0.17f, 0.0f, 0.83f, 1.0f);
        new PathInterpolator(0.3f, 0.0f, 0.83f, 0.91f);
        new PathInterpolator(0.17f, 0.04f, 0.1f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 0.84f, 0.73f);
        f = new PathInterpolator(0.17f, 0.23f, 0.83f, 0.95f);
        g = new PathInterpolator(0.17f, 0.56f, 0.1f, 1.0f);
        h = new PathInterpolator(0.3f, 0.0f, 0.83f, 0.88f);
        i = new PathInterpolator(0.17f, 0.12f, 0.67f, 1.0f);
    }
}
