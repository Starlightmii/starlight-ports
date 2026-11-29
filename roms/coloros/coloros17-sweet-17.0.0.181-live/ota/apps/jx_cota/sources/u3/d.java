package u3;

import android.animation.ArgbEvaluator;
import android.graphics.BlendMode;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArgbEvaluator f9576a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f9577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f9578c;
    public static final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f9580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f9581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f9582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f9583i;
    public static final b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f9584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f9585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f9586m;

    static {
        BlendMode blendMode = BlendMode.SRC_OVER;
        f9577b = new b(0.0f, "#00000000", blendMode, "#00000000", blendMode);
        BlendMode blendMode2 = BlendMode.COLOR_DODGE;
        BlendMode blendMode3 = BlendMode.LUMINOSITY;
        f9578c = new b(30.0f, "#4D333333", blendMode2, "#66F5F5F5", blendMode3);
        d = new b(30.0f, "#80333333", blendMode2, "#66F5F5F5", blendMode3);
        f9579e = new b(30.0f, "#CCFFFFFF", blendMode, "#00FFFFFF", blendMode);
        BlendMode blendMode4 = BlendMode.OVERLAY;
        f9580f = new b(30.0f, "#19333333", blendMode4, "#19FFFFFF", blendMode3);
        f9581g = new b(20.0f, "#80333333", blendMode2, "#80EFEFEF", blendMode3);
        f9582h = new b(30.0f, "#00000000", blendMode2, "#00000000", blendMode3);
        f9583i = new b(30.0f, "#66808080", blendMode4, "#804d4d4d", blendMode3);
        j = new b(30.0f, "#80808080", blendMode2, "#99333333", blendMode3);
        f9584k = new b(30.0f, "#33FFFFFF", blendMode, "#00FFFFFF", blendMode);
        f9585l = new b(30.0f, "#19333333", blendMode4, "#19FFFFFF", blendMode3);
        f9586m = new b(30.0f, "#80808080", blendMode4, "#99333333", blendMode3);
    }
}
