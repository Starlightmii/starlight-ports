package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class H implements L {
    public final Drawable a;
    public final Integer b;
    public final InterfaceC0852h c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final float h;
    public final Intent i;
    public final PendingIntent j;
    public final String k;

    public H(Drawable drawable, Integer num, InterfaceC0852h interfaceC0852h, int i, int i2, int i3, int i4, float f, Intent intent, PendingIntent pendingIntent, String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = drawable;
        this.b = num;
        this.c = interfaceC0852h;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = f;
        this.i = intent;
        this.j = pendingIntent;
        this.k = desc;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int a() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final Intent c() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final PendingIntent d() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h = (H) obj;
        return Intrinsics.areEqual(this.a, h.a) && Intrinsics.areEqual(this.b, h.b) && Intrinsics.areEqual(this.c, h.c) && this.d == h.d && this.e == h.e && this.f == h.f && this.g == h.g && Float.compare(this.h, h.h) == 0 && Intrinsics.areEqual(this.i, h.i) && Intrinsics.areEqual(this.j, h.j) && Intrinsics.areEqual(this.k, h.k);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int f() {
        return this.g;
    }

    public final int hashCode() {
        Drawable drawable = this.a;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        InterfaceC0852h interfaceC0852h = this.c;
        int iB = com.heytap.log.a.b(this.h, com.heytap.log.a.c(this.g, com.heytap.log.a.c(this.f, com.heytap.log.a.c(this.e, com.heytap.log.a.c(this.d, (iHashCode2 + (interfaceC0852h == null ? 0 : interfaceC0852h.hashCode())) * 31, 31), 31), 31), 31), 31);
        Intent intent = this.i;
        int iHashCode3 = (iB + (intent == null ? 0 : intent.hashCode())) * 31;
        PendingIntent pendingIntent = this.j;
        return this.k.hashCode() + ((iHashCode3 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int l() {
        return this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final float m() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int n() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final InterfaceC0852h o() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DrawableModel(src=");
        sb.append(this.a);
        sb.append(", iconColor=");
        sb.append(this.b);
        sb.append(", anim=");
        sb.append(this.c);
        sb.append(", bgColor=");
        sb.append(this.d);
        sb.append(", shape=");
        sb.append(this.e);
        sb.append(", width=");
        sb.append(this.f);
        sb.append(", height=");
        sb.append(this.g);
        sb.append(", radius=");
        sb.append(this.h);
        sb.append(", actionIntent=");
        sb.append(this.i);
        sb.append(", pi=");
        sb.append(this.j);
        sb.append(", desc=");
        return com.heytap.log.a.j(sb, this.k, ")");
    }

    public /* synthetic */ H(Drawable drawable, InterfaceC0852h interfaceC0852h, int i, int i2, int i3, float f, Intent intent, PendingIntent pendingIntent, String str, int i4) {
        this(drawable, null, interfaceC0852h, 0, (i4 & 16) != 0 ? 0 : i, i2, i3, f, (i4 & 256) != 0 ? null : intent, (i4 & 512) != 0 ? null : pendingIntent, (i4 & 1024) != 0 ? "" : str);
    }
}
