package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G implements L, J {
    public final Bitmap a;
    public final Icon b;
    public final Drawable c;
    public final String d;
    public final Integer e;
    public final InterfaceC0852h f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final Intent l;
    public final PendingIntent m;
    public final String n;
    public final I o;

    public G(Bitmap src, Icon icon, Drawable drawable, String str, Integer num, InterfaceC0852h interfaceC0852h, int i, int i2, int i3, int i4, float f, Intent intent, PendingIntent pendingIntent, String desc, I i5) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = src;
        this.b = icon;
        this.c = drawable;
        this.d = str;
        this.e = num;
        this.f = interfaceC0852h;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = f;
        this.l = intent;
        this.m = pendingIntent;
        this.n = desc;
        this.o = i5;
    }

    public static G p(G g, int i, int i2, String str, int i3) {
        Bitmap src = g.a;
        Icon icon = g.b;
        Drawable drawable = g.c;
        String str2 = g.d;
        Integer num = g.e;
        InterfaceC0852h interfaceC0852h = g.f;
        int i4 = g.g;
        int i5 = g.h;
        int i6 = (i3 & 256) != 0 ? g.i : i;
        int i7 = (i3 & 512) != 0 ? g.j : i2;
        float f = g.k;
        int i8 = i6;
        int i9 = i7;
        Intent intent = g.l;
        PendingIntent pendingIntent = g.m;
        String desc = (i3 & 8192) != 0 ? g.n : str;
        I i10 = g.o;
        g.getClass();
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new G(src, icon, drawable, str2, num, interfaceC0852h, i4, i5, i8, i9, f, intent, pendingIntent, desc, i10);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int a() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.J
    public final Bitmap b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final Intent c() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final PendingIntent d() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g = (G) obj;
        return Intrinsics.areEqual(this.e, g.e) && Intrinsics.areEqual(this.f, g.f) && this.g == g.g && this.h == g.h && this.i == g.i && this.j == g.j && this.k == g.k && Intrinsics.areEqual(this.l, g.l) && Intrinsics.areEqual(this.m, g.m) && Intrinsics.areEqual(this.n, g.n) && com.heytap.log.strategy.f.k(this.a, g.a);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int f() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.J
    public final String g() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.J
    public final Icon getIcon() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        InterfaceC0852h interfaceC0852h = this.f;
        int iB = com.heytap.log.a.b(this.k, (((((((((iHashCode2 + (interfaceC0852h != null ? interfaceC0852h.hashCode() : 0)) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31, 31);
        Intent intent = this.l;
        int iHashCode3 = (iB + (intent != null ? intent.hashCode() : 0)) * 31;
        PendingIntent pendingIntent = this.m;
        return this.n.hashCode() + ((iHashCode3 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int l() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final float m() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int n() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final InterfaceC0852h o() {
        return this.f;
    }

    public final String toString() {
        return "BitmapModel(src=" + this.a + ", icon=" + this.b + ", drawable=" + this.c + ", resKey=" + this.d + ", iconColor=" + this.e + ", anim=" + this.f + ", bgColor=" + this.g + ", shape=" + this.h + ", width=" + this.i + ", height=" + this.j + ", radius=" + this.k + ", actionIntent=" + this.l + ", pi=" + this.m + ", desc=" + this.n + ", picCacheKey=" + this.o + ")";
    }

    public /* synthetic */ G(Bitmap bitmap, Icon icon, Drawable drawable, String str, Integer num, InterfaceC0852h interfaceC0852h, int i, int i2, int i3, int i4, float f, Intent intent, PendingIntent pendingIntent, String str2, I i5, int i6) {
        this(bitmap, (i6 & 2) != 0 ? null : icon, (i6 & 4) != 0 ? null : drawable, (i6 & 8) != 0 ? null : str, (i6 & 16) != 0 ? null : num, (i6 & 32) != 0 ? null : interfaceC0852h, (i6 & 64) != 0 ? 0 : i, i2, i3, i4, f, (i6 & 2048) != 0 ? null : intent, (i6 & 4096) != 0 ? null : pendingIntent, (i6 & 8192) != 0 ? "" : str2, (i6 & 16384) != 0 ? null : i5);
    }
}
