package o2;

import android.graphics.RuntimeShader;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge$CornerType;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RuntimeShader f11965b;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11975n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public IShadowEdgeEffect$ShadowStyle f11977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public IShadowEdgeEffect$EdgeStyle f11978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f11979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d f11980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f11981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f11982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float[] f11983v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ShadowEdge$CornerType f11964a = ShadowEdge$CornerType.NEW_G2;
    public boolean c = true;
    public final boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11966e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11967f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11968g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11969h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11970i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11971j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11972k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11973l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float[] f11974m = {1.0f, 1.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11976o = 3.0f;

    public g() {
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle = IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_0;
        this.f11977p = iShadowEdgeEffect$ShadowStyle;
        this.f11978q = IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_0;
        this.f11979r = c.e(iShadowEdgeEffect$ShadowStyle, this.f11975n);
        this.f11980s = c.d(this.f11978q, this.f11975n);
        this.f11981t = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 200.0f, 200.0f, 132.0f, 132.0f, 132.0f, 132.0f, 0.0f, 1.0f};
        this.f11982u = new float[16];
        this.f11983v = new float[16];
    }
}
