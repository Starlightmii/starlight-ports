package com.oplus.systemui.plugins.r8;

import android.graphics.RuntimeShader;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.shadowedge.agsl.ShadowEdge$CornerType;

/* JADX INFO: loaded from: classes.dex */
public final class Bl {
    public RuntimeShader b;
    public IShadowEdgeEffect$ShadowStyle o;
    public IShadowEdgeEffect$EdgeStyle p;
    public Jc q;
    public Ob r;
    public final float[] s;
    public final float[] t;
    public final float[] u;
    public ShadowEdge$CornerType a = ShadowEdge$CornerType.b;
    public boolean c = true;
    public final boolean d = true;
    public boolean e = true;
    public final boolean f = true;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;
    public float j = 1.0f;
    public float k = 1.0f;
    public float l = 1.0f;
    public final float[] m = {1.0f, 1.0f};
    public float n = 3.0f;

    public Bl() {
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle = IShadowEdgeEffect$ShadowStyle.b;
        this.o = iShadowEdgeEffect$ShadowStyle;
        this.p = IShadowEdgeEffect$EdgeStyle.b;
        this.q = Ic.a(iShadowEdgeEffect$ShadowStyle);
        Ob ob = Nb.a;
        this.r = Nb.a(this.p);
        this.s = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 200.0f, 200.0f, 132.0f, 132.0f, 132.0f, 132.0f, 0.0f, 1.0f};
        this.t = new float[16];
        this.u = new float[16];
    }
}
