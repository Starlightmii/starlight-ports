package com.oplus.systemui.plugins.r8;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.gson.internal.LinkedTreeMap;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class P3 implements InterfaceC0747zp, Qa, InterfaceC0570tg, InterfaceC0427oc, InterfaceC0622vc, S2, InterfaceC0348lh {
    public static volatile P3 c;
    public static P3 l;
    public final /* synthetic */ int b;
    public static final char[] d = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '.'};
    public static final int[] e = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 8, 13, 13, 4, 17, 52, 21, 8, 4, 22, 52, 47, 8, 4, 22, 48, 17, 0, 15, 15, 4, 17};
    public static final int[] f = {2, 14, 12, 52, 2, 14, 11, 14, 17, 52, 14, 18, 52, 28, 14, 11, 14, 17, 27, 20, 8, 11, 3};
    public static final int[] g = {6, 4, 19, 28, 14, 11, 14, 17, 40, 44, 47, 30, 43, 44, 34, 40, 39};
    public static final P3 h = new P3(1);
    public static final P3 i = new P3(2);
    public static final P3 j = new P3(3);
    public static final P3 k = new P3(4);
    public static final P3 m = new P3(6);
    public static final P3 n = new P3(7);
    public static final P3 o = new P3(8);
    public static final P3 p = new P3(9);
    public static final P3 q = new P3(10);

    public /* synthetic */ P3(int i2) {
        this.b = i2;
    }

    public static P3 p() {
        if (c == null) {
            synchronized (P3.class) {
                try {
                    if (c == null) {
                        c = new P3(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public void a(MenuC0069bg menuC0069bg, boolean z) {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0747zp
    public Object b(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        switch (this.b) {
            case 1:
                boolean z = aVar.G() == JsonReader$Token.b;
                if (z) {
                    aVar.a();
                }
                double D = aVar.D();
                double D2 = aVar.D();
                double D3 = aVar.D();
                double D4 = aVar.G() == JsonReader$Token.h ? aVar.D() : 1.0d;
                if (z) {
                    aVar.m();
                }
                if (D <= 1.0d && D2 <= 1.0d && D3 <= 1.0d) {
                    D *= 255.0d;
                    D2 *= 255.0d;
                    D3 *= 255.0d;
                    if (D4 <= 1.0d) {
                        D4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) D4, (int) D, (int) D2, (int) D3));
            case 2:
            case 5:
            case 6:
            default:
                boolean z2 = aVar.G() == JsonReader$Token.b;
                if (z2) {
                    aVar.a();
                }
                float fD = (float) aVar.D();
                float fD2 = (float) aVar.D();
                while (aVar.B()) {
                    aVar.K();
                }
                if (z2) {
                    aVar.m();
                }
                return new C0407nk((fD / 100.0f) * f2, (fD2 / 100.0f) * f2);
            case 3:
                return Float.valueOf(AbstractC0539sd.d(aVar) * f2);
            case 4:
                return Integer.valueOf(Math.round(AbstractC0539sd.d(aVar) * f2));
            case 7:
                return AbstractC0539sd.b(aVar, f2);
            case 8:
                JsonReader$Token jsonReader$TokenG = aVar.G();
                if (jsonReader$TokenG != JsonReader$Token.b && jsonReader$TokenG != JsonReader$Token.d) {
                    if (jsonReader$TokenG != JsonReader$Token.h) {
                        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + jsonReader$TokenG);
                    }
                    PointF pointF = new PointF(((float) aVar.D()) * f2, ((float) aVar.D()) * f2);
                    while (aVar.B()) {
                        aVar.K();
                    }
                    return pointF;
                }
                return AbstractC0539sd.b(aVar, f2);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void c(C0142e6 c0142e6, String key, Float value, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (c0142e6 == null) {
            return;
        }
        c0142e6.a(i2, value);
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public float d() {
        return 1.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public boolean e(MenuC0069bg menuC0069bg) {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void f(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public boolean g(float f2) {
        throw new IllegalStateException("not implemented");
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public float h() {
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public Xd i() {
        throw new IllegalStateException("not implemented");
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public boolean isEmpty() {
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public boolean j(float f2) {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0427oc
    public Object k(C0142e6 c0142e6, String key, int i2) {
        Object objC;
        Object objC2;
        switch (this.b) {
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(key, "key");
                return (c0142e6 == null || (objC = c0142e6.c(i2)) == null) ? new Object() : objC;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                return (c0142e6 == null || (objC2 = c0142e6.c(i2)) == null) ? new Object() : objC2;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public Object l(Ra ra, Continuation continuation) {
        return Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0348lh
    public Object m() {
        switch (this.b) {
            case 21:
                return new TreeSet();
            case 22:
                return new LinkedHashSet();
            case 23:
                return new ArrayDeque();
            case 24:
                return new ArrayList();
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                return new ConcurrentSkipListMap();
            case 26:
                return new ConcurrentHashMap();
            case 27:
                return new TreeMap();
            case 28:
                return new LinkedHashMap();
            default:
                return new LinkedTreeMap();
        }
    }
}
