package o2;

import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11942a = new d(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.2f, 0.4f, 0.15f, 0.35f});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f11943b = new d(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.06f, 0.4f, 0.01f, 0.28f});
    public static final d c = new d(new float[]{600.0f, 200.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 8.0f}, new float[]{2.0f, 2.0f}, new float[]{0.7f, 0.6f}, new float[]{0.18f, 0.35f, 0.25f, 0.25f});
    public static final d d = new d(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.2f, 0.4f, 0.15f, 0.35f});

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f11944e = new d(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 6.0f}, new float[]{2.0f, 3.0f}, new float[]{0.7f, 1.0f}, new float[]{0.06f, 0.4f, 0.01f, 0.28f});

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f11945f = new d(new float[]{600.0f, 200.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{2.0f, 8.0f}, new float[]{2.0f, 2.0f}, new float[]{0.7f, 0.6f}, new float[]{0.18f, 0.35f, 0.25f, 0.25f});

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f11946g = new f(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.3f, 1.15f}, 120.0f, 0.9f, 20.0f, 4.0f, 0.7f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f11947h = new f(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.4f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.4f, 1.35f}, 140.0f, 0.9f, 20.0f, 4.0f, 0.7f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f11948i = new f(new float[]{600.0f, 600.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.6f, 0.0f, 0.0f}, new float[]{0.0f, 10.0f}, new float[]{1.1f, 1.07f}, 86.0f, 0.7f, 1.0f, 1.0f, 0.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f11949j = new f(new float[]{400.0f, 100.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.3f, 1.15f}, 120.0f, 0.9f, 20.0f, 4.0f, 0.7f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f11950k = new f(new float[]{160.0f, 160.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.4f, 0.0f, 0.0f}, new float[]{0.0f, 20.0f}, new float[]{1.4f, 1.35f}, 140.0f, 0.9f, 20.0f, 4.0f, 0.7f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f11951l = new f(new float[]{600.0f, 600.0f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.6f, 0.0f, 0.0f}, new float[]{0.0f, 10.0f}, new float[]{1.1f, 1.07f}, 86.0f, 0.7f, 1.0f, 1.0f, 0.0f);

    public static final float a(float[] fArr, int i9, float f3) {
        return (i9 < 0 || i9 >= fArr.length) ? f3 : fArr[i9];
    }

    public static final float b(float[] fArr, int i9, float f3) {
        return (i9 < 0 || i9 >= fArr.length) ? f3 : fArr[i9];
    }

    public static final void c(float f3, float f10, float f11, float f12, float f13, float f14, float[] fArr, int i9, int i10) {
        float f15 = (f12 + f11) * 2.0f;
        float f16 = (f14 + f13) * 2.0f;
        float f17 = f3 + f10;
        float f18 = f17 * f15;
        if (f18 > f11) {
            float f19 = f10 * f15;
            fArr[i9] = (((f18 - f11) + f13) - f19) / f16;
            fArr[i10] = f19 / f16;
            return;
        }
        float f20 = f11 - f18;
        if (f17 <= 0.0f) {
            fArr[i9] = f3;
            fArr[i10] = f10;
        } else {
            float f21 = (f13 - f20) / f16;
            fArr[i9] = (f3 * f21) / f17;
            fArr[i10] = (f21 * f10) / f17;
        }
    }

    public static d d(IShadowEdgeEffect$EdgeStyle style, boolean z10) {
        j.g(style, "style");
        int i9 = b.$EnumSwitchMapping$0[style.ordinal()];
        if (i9 == 1) {
            return z10 ? d : f11942a;
        }
        if (i9 == 2) {
            return z10 ? f11944e : f11943b;
        }
        if (i9 == 3) {
            return z10 ? f11945f : c;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static f e(IShadowEdgeEffect$ShadowStyle style, boolean z10) {
        j.g(style, "style");
        int i9 = e.$EnumSwitchMapping$0[style.ordinal()];
        if (i9 == 1) {
            return z10 ? f11949j : f11946g;
        }
        if (i9 == 2) {
            return z10 ? f11950k : f11947h;
        }
        if (i9 == 3) {
            return z10 ? f11951l : f11948i;
        }
        throw new NoWhenBranchMatchedException();
    }
}
