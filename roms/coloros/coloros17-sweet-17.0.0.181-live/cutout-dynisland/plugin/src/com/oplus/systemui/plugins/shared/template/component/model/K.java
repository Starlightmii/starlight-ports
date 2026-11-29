package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class K implements L, J {
    public final Bitmap a;
    public final Icon b;
    public final Drawable c;
    public final String d;
    public final int e;
    public final boolean f;
    public final int g;
    public final SizeType h;
    public final List i;
    public final u j;
    public final InterfaceC0852h k;
    public final int l;
    public final Intent m;
    public final PendingIntent n;
    public final String o;
    public final I p;
    public final int q;
    public final int r;

    public K(Bitmap bitmap, Icon icon, Drawable drawable, String str, int i, boolean z, int i2, SizeType sizeType, List progressColor, u uVar, InterfaceC0852h interfaceC0852h, int i3, Intent intent, PendingIntent pendingIntent, String desc, I i4) {
        Intrinsics.checkNotNullParameter(sizeType, "sizeType");
        Intrinsics.checkNotNullParameter(progressColor, "progressColor");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = bitmap;
        this.b = icon;
        this.c = drawable;
        this.d = str;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = sizeType;
        this.i = progressColor;
        this.j = uVar;
        this.k = interfaceC0852h;
        this.l = i3;
        this.m = intent;
        this.n = pendingIntent;
        this.o = desc;
        this.p = i4;
        this.q = i2;
        this.r = i2;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int a() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.J
    public final Bitmap b() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final Intent c() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final PendingIntent d() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return Intrinsics.areEqual(this.a, k.a) && Intrinsics.areEqual(this.b, k.b) && Intrinsics.areEqual(this.c, k.c) && Intrinsics.areEqual(this.d, k.d) && this.e == k.e && this.f == k.f && this.g == k.g && this.h == k.h && Intrinsics.areEqual(this.i, k.i) && Intrinsics.areEqual(this.j, k.j) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.k, k.k) && this.l == k.l && Intrinsics.areEqual(this.m, k.m) && Intrinsics.areEqual(this.n, k.n) && Intrinsics.areEqual(this.o, k.o) && Intrinsics.areEqual(this.p, k.p);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int f() {
        return this.r;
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
        Bitmap bitmap = this.a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Icon icon = this.b;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Drawable drawable = this.c;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (this.i.hashCode() + ((this.h.hashCode() + com.heytap.log.a.c(this.g, com.heytap.log.a.d(com.heytap.log.a.c(this.e, (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f), 31)) * 31)) * 31;
        u uVar = this.j;
        int iHashCode5 = (iHashCode4 + (uVar == null ? 0 : uVar.hashCode())) * 961;
        InterfaceC0852h interfaceC0852h = this.k;
        int iC = com.heytap.log.a.c(this.l, (iHashCode5 + (interfaceC0852h == null ? 0 : interfaceC0852h.hashCode())) * 31, 31);
        Intent intent = this.m;
        int iHashCode6 = (iC + (intent == null ? 0 : intent.hashCode())) * 31;
        PendingIntent pendingIntent = this.n;
        int iB = AbstractC0517rj.b((iHashCode6 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31, 31, this.o);
        I i = this.p;
        return iB + (i != null ? i.a.hashCode() : 0);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int l() {
        return this.q;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final float m() {
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final int n() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.L
    public final InterfaceC0852h o() {
        return this.k;
    }

    public final String toString() {
        return "ProgressWidgetModel(src=" + this.a + ", icon=" + this.b + ", drawable=" + this.c + ", resKey=" + this.d + ", progress=" + this.e + ", showProgress=" + this.f + ", size=" + this.g + ", sizeType=" + this.h + ", progressColor=" + this.i + ", ring=" + this.j + ", iconColor=null, anim=" + this.k + ", bgColor=" + this.l + ", actionIntent=" + this.m + ", pi=" + this.n + ", desc=" + this.o + ", picCacheKey=" + this.p + ")";
    }
}
