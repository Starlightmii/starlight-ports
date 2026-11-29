package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0859o implements r {
    public final CharSequence a;
    public final int b;
    public final float c;
    public final int d;
    public final FontWeight e;
    public final int f;
    public final int g;
    public final int h;
    public final Intent i;
    public final PendingIntent j;
    public final int k;
    public final int l;
    public final InterfaceC0206ge m;

    public /* synthetic */ C0859o(int i, float f, int i2, FontWeight fontWeight, int i3) {
        this("", i, f, i2, fontWeight, 1, i3, 0, null, null, 0, -1);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final int a() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Intent c() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final PendingIntent d() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        Object value = this.m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((CharSequence) value).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0859o)) {
            return false;
        }
        C0859o c0859o = (C0859o) obj;
        return Intrinsics.areEqual(this.a, c0859o.a) && this.b == c0859o.b && Float.compare(this.c, c0859o.c) == 0 && this.d == c0859o.d && this.e == c0859o.e && this.f == c0859o.f && this.g == c0859o.g && this.h == c0859o.h && Intrinsics.areEqual(this.i, c0859o.i) && Intrinsics.areEqual(this.j, c0859o.j) && this.k == c0859o.k && this.l == c0859o.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Integer h() {
        return Integer.valueOf(this.d);
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.h, com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, (this.e.hashCode() + com.heytap.log.a.c(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31), 31)) * 31, 31), 31), 31);
        Intent intent = this.i;
        int iHashCode = (iC + (intent == null ? 0 : intent.hashCode())) * 31;
        PendingIntent pendingIntent = this.j;
        return Integer.hashCode(this.l) + com.heytap.log.a.c(this.k, (iHashCode + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31, 31);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Float i() {
        return Float.valueOf(this.c);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final FontWeight j() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Integer k() {
        return Integer.valueOf(this.b);
    }

    public final String toString() {
        Integer numValueOf = Integer.valueOf(this.b);
        Float fValueOf = Float.valueOf(this.c);
        Integer numValueOf2 = Integer.valueOf(this.d);
        Integer numValueOf3 = Integer.valueOf(this.f);
        Integer numValueOf4 = Integer.valueOf(this.g);
        StringBuilder sb = new StringBuilder("DefaultModel(textColor=");
        sb.append(numValueOf);
        sb.append(", textSize=");
        sb.append(fValueOf);
        sb.append(", textStyle=");
        sb.append(numValueOf2);
        sb.append(", textWeight=");
        sb.append(this.e);
        sb.append(", maxLines=");
        sb.append(numValueOf3);
        sb.append(", repeat=");
        sb.append(numValueOf4);
        sb.append(", bgColor=");
        return com.heytap.log.a.i(sb, this.h, ")");
    }

    public C0859o(CharSequence rawText, int i, float f, int i2, FontWeight textWeight, int i3, int i4, int i5, Intent intent, PendingIntent pendingIntent, int i6, int i7) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(textWeight, "textWeight");
        this.a = rawText;
        this.b = i;
        this.c = f;
        this.d = i2;
        this.e = textWeight;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = intent;
        this.j = pendingIntent;
        this.k = i6;
        this.l = i7;
        this.m = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(5, this));
    }
}
