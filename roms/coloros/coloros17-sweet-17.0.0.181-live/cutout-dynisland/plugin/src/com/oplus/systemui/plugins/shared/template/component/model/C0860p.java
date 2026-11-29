package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0860p implements r {
    public final CharSequence a;
    public final Integer b;
    public final Float c;
    public final Integer d;
    public final FontWeight e;
    public final Integer f;
    public final Integer g;
    public final int h;
    public final Intent i;
    public final PendingIntent j;
    public final int k;
    public final int l;
    public final InterfaceC0206ge m;

    public C0860p(CharSequence rawText, Integer num, Float f, Integer num2, FontWeight fontWeight, Integer num3, Integer num4, int i, Intent intent, PendingIntent pendingIntent, int i2, int i3) {
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        this.a = rawText;
        this.b = num;
        this.c = f;
        this.d = num2;
        this.e = fontWeight;
        this.f = num3;
        this.g = num4;
        this.h = i;
        this.i = intent;
        this.j = pendingIntent;
        this.k = i2;
        this.l = i3;
        this.m = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(6, this));
    }

    public static C0860p b(C0860p c0860p, Integer num, Float f, Integer num2, FontWeight fontWeight, Integer num3, Integer num4, int i, int i2, int i3, int i4) {
        Integer num5 = (i4 & 2) != 0 ? c0860p.b : num;
        Integer num6 = (i4 & 8) != 0 ? c0860p.d : num2;
        FontWeight fontWeight2 = (i4 & 16) != 0 ? c0860p.e : fontWeight;
        Integer num7 = (i4 & 32) != 0 ? c0860p.f : num3;
        Integer num8 = (i4 & 64) != 0 ? c0860p.g : num4;
        int i5 = (i4 & 128) != 0 ? c0860p.h : i;
        int i6 = (i4 & 1024) != 0 ? c0860p.k : i2;
        int i7 = (i4 & 2048) != 0 ? c0860p.l : i3;
        CharSequence rawText = c0860p.a;
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        return new C0860p(rawText, num5, f, num6, fontWeight2, num7, num8, i5, c0860p.i, c0860p.j, i6, i7);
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
        return g().toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0860p)) {
            return false;
        }
        C0860p c0860p = (C0860p) obj;
        return Intrinsics.areEqual(this.a, c0860p.a) && Intrinsics.areEqual(this.b, c0860p.b) && Intrinsics.areEqual((Object) this.c, (Object) c0860p.c) && Intrinsics.areEqual(this.d, c0860p.d) && this.e == c0860p.e && Intrinsics.areEqual(this.f, c0860p.f) && Intrinsics.areEqual(this.g, c0860p.g) && this.h == c0860p.h && Intrinsics.areEqual(this.i, c0860p.i) && Intrinsics.areEqual(this.j, c0860p.j) && this.k == c0860p.k && this.l == c0860p.l;
    }

    public final CharSequence g() {
        Object value = this.m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CharSequence) value;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Integer h() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.c;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        FontWeight fontWeight = this.e;
        int iHashCode5 = (iHashCode4 + (fontWeight == null ? 0 : fontWeight.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iC = com.heytap.log.a.c(this.h, (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31, 31);
        Intent intent = this.i;
        int iHashCode7 = (iC + (intent == null ? 0 : intent.hashCode())) * 31;
        PendingIntent pendingIntent = this.j;
        return Integer.hashCode(this.l) + com.heytap.log.a.c(this.k, (iHashCode7 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31, 31);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Float i() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final FontWeight j() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Integer k() {
        return this.b;
    }

    public final String toString() {
        return "TextModel(bgColor=" + this.h + ", repeat=" + this.g + ", maxLines=" + this.f + ", textWeight=" + this.e + ", textStyle=" + this.d + ", textSize=" + this.c + ", textColor=" + this.b + ")";
    }

    public /* synthetic */ C0860p(CharSequence charSequence, Integer num, Float f, FontWeight fontWeight, Integer num2, Integer num3, int i) {
        this(charSequence, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, null, (i & 16) != 0 ? null : fontWeight, num2, (i & 64) != 0 ? 1 : num3, 0, null, null, 0, -1);
    }
}
