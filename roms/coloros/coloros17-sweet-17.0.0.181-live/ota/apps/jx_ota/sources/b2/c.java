package b2;

import android.graphics.BlendMode;
import android.graphics.Color;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2586b;
    public static final a c;
    public static final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f2590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f2591i;

    static {
        BlendMode blendMode = BlendMode.SRC_OVER;
        f2585a = new a(0.0f, 0, false, blendMode, 0, blendMode, 0);
        int i9 = R$attr.couiColorContainerTheme;
        int color = Color.parseColor("#3FFFFFFF");
        BlendMode blendMode2 = BlendMode.OVERLAY;
        f2586b = new a(10.0f, i9, true, blendMode, color, blendMode2, 229);
        c = new a(10.0f, i9, true, blendMode, Color.parseColor("#19FFFFFF"), blendMode2, 77);
        d = new a(10.0f, i9, true, blendMode, Color.parseColor("#3FFFFFFF"), blendMode2, 229);
        f2587e = new a(10.0f, i9, true, blendMode, Color.parseColor("#19FFFFFF"), blendMode2, 77);
        f2588f = new a(10.0f, i9, true, blendMode, Color.parseColor("#19FFFFFF"), blendMode2, 230);
        f2589g = new a(10.0f, i9, true, blendMode, Color.parseColor("#19FFFFFF"), blendMode2, 77);
        f2590h = new a(10.0f, i9, true, blendMode, Color.parseColor("#19FFFFFF"), blendMode2, 230);
        f2591i = new a(10.0f, i9, true, blendMode, Color.parseColor("#19FFFFFF"), blendMode2, 77);
    }
}
