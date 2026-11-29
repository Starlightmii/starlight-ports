package com.oplus.systemui.plugins.r8;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0549sn extends C0667x1 {
    public final /* synthetic */ Af g;
    public final /* synthetic */ C0667x1 h;
    public final /* synthetic */ Y8 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0549sn(Af af, C0667x1 c0667x1, Y8 y8) {
        super(16);
        this.g = af;
        this.h = c0667x1;
        this.i = y8;
    }

    @Override // com.oplus.systemui.plugins.r8.C0667x1
    public final Object k(Af af) {
        float f = af.a;
        float f2 = af.b;
        String str = ((Y8) af.c).a;
        String str2 = ((Y8) af.d).a;
        float f3 = af.e;
        float f4 = af.f;
        float f5 = af.g;
        Af af2 = this.g;
        af2.a = f;
        af2.b = f2;
        af2.c = str;
        af2.d = str2;
        af2.e = f3;
        af2.f = f4;
        af2.g = f5;
        String str3 = (String) ((Yl) this.h.d);
        Y8 y8 = (Y8) (af.f == 1.0f ? af.d : af.c);
        String str4 = y8.b;
        float f6 = y8.c;
        DocumentData$Justification documentData$Justification = y8.d;
        int i = y8.e;
        float f7 = y8.f;
        float f8 = y8.g;
        int i2 = y8.h;
        int i3 = y8.i;
        float f9 = y8.j;
        boolean z = y8.k;
        PointF pointF = y8.l;
        PointF pointF2 = y8.m;
        Y8 y9 = this.i;
        y9.a = str3;
        y9.b = str4;
        y9.c = f6;
        y9.d = documentData$Justification;
        y9.e = i;
        y9.f = f7;
        y9.g = f8;
        y9.h = i2;
        y9.i = i3;
        y9.j = f9;
        y9.k = z;
        y9.l = pointF;
        y9.m = pointF2;
        return y9;
    }
}
