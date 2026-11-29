package k8;

import android.graphics.Color;
import android.graphics.PointF;
import com.oplus.anim.parser.moshi.JsonReader$Token;

/* JADX INFO: loaded from: classes.dex */
public final class f implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f10712b = new f(0);
    public static final f c = new f(1);
    public static final f d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f10713e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f10714f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f10715g = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10716a;

    public /* synthetic */ f(int i9) {
        this.f10716a = i9;
    }

    @Override // k8.f0
    public final Object a(com.oplus.anim.parser.moshi.a aVar, float f3) {
        switch (this.f10716a) {
            case 0:
                boolean z10 = aVar.k() == JsonReader$Token.BEGIN_ARRAY;
                if (z10) {
                    aVar.a();
                }
                double dH = aVar.h();
                double dH2 = aVar.h();
                double dH3 = aVar.h();
                double dH4 = aVar.k() == JsonReader$Token.NUMBER ? aVar.h() : 1.0d;
                if (z10) {
                    aVar.c();
                }
                if (dH <= 1.0d && dH2 <= 1.0d && dH3 <= 1.0d) {
                    dH *= 255.0d;
                    dH2 *= 255.0d;
                    dH3 *= 255.0d;
                    if (dH4 <= 1.0d) {
                        dH4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dH4, (int) dH, (int) dH2, (int) dH3));
            case 1:
                return Float.valueOf(p.d(aVar) * f3);
            case 2:
                return Integer.valueOf(Math.round(p.d(aVar) * f3));
            case 3:
                return p.b(aVar, f3);
            case 4:
                JsonReader$Token jsonReader$TokenK = aVar.k();
                if (jsonReader$TokenK != JsonReader$Token.BEGIN_ARRAY && jsonReader$TokenK != JsonReader$Token.BEGIN_OBJECT) {
                    if (jsonReader$TokenK != JsonReader$Token.NUMBER) {
                        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + jsonReader$TokenK);
                    }
                    PointF pointF = new PointF(((float) aVar.h()) * f3, ((float) aVar.h()) * f3);
                    while (aVar.f()) {
                        aVar.o();
                    }
                    return pointF;
                }
                return p.b(aVar, f3);
            default:
                boolean z11 = aVar.k() == JsonReader$Token.BEGIN_ARRAY;
                if (z11) {
                    aVar.a();
                }
                float fH = (float) aVar.h();
                float fH2 = (float) aVar.h();
                while (aVar.f()) {
                    aVar.o();
                }
                if (z11) {
                    aVar.c();
                }
                return new m8.c((fH / 100.0f) * f3, (fH2 / 100.0f) * f3);
        }
    }
}
