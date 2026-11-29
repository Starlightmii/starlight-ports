package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import com.oplus.systemui.plugins.shared.data.parse.LiveAreaType;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w implements v {
    public final r a;
    public final L b;
    public final InterfaceC0856l c;
    public final int d;
    public final LabelType e;
    public final boolean f;
    public final float g;
    public final IconLabelView.IconPosition h;
    public final IconLabelView.Shape i;
    public final Integer j;
    public final Pair k;
    public final int l;
    public final Intent m;
    public final PendingIntent n;
    public final String o;

    public w(r rVar, L l, InterfaceC0856l interfaceC0856l, int i, LabelType type, boolean z, float f, IconLabelView.IconPosition iconPosition, IconLabelView.Shape shape, Integer num, Pair dataType, int i2, Intent intent, PendingIntent pendingIntent, String desc) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = rVar;
        this.b = l;
        this.c = interfaceC0856l;
        this.d = i;
        this.e = type;
        this.f = z;
        this.g = f;
        this.h = iconPosition;
        this.i = shape;
        this.j = num;
        this.k = dataType;
        this.l = i2;
        this.m = intent;
        this.n = pendingIntent;
        this.o = desc;
    }

    public static w b(w wVar, r rVar, L l, Integer num, int i) {
        r rVar2 = (i & 1) != 0 ? wVar.a : rVar;
        L l2 = (i & 2) != 0 ? wVar.b : l;
        InterfaceC0856l interfaceC0856l = wVar.c;
        int i2 = wVar.d;
        LabelType type = wVar.e;
        boolean z = wVar.f;
        float f = wVar.g;
        IconLabelView.IconPosition iconPosition = wVar.h;
        IconLabelView.Shape shape = wVar.i;
        Pair dataType = wVar.k;
        int i3 = wVar.l;
        Intent intent = wVar.m;
        PendingIntent pendingIntent = wVar.n;
        String desc = wVar.o;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new w(rVar2, l2, interfaceC0856l, i2, type, z, f, iconPosition, shape, num, dataType, i3, intent, pendingIntent, desc);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.a, wVar.a) && Intrinsics.areEqual(this.b, wVar.b) && Intrinsics.areEqual(this.c, wVar.c) && this.d == wVar.d && this.e == wVar.e && this.f == wVar.f && Float.compare(this.g, wVar.g) == 0 && this.h == wVar.h && this.i == wVar.i && Intrinsics.areEqual(this.j, wVar.j) && Intrinsics.areEqual(this.k, wVar.k) && this.l == wVar.l && Intrinsics.areEqual(this.m, wVar.m) && Intrinsics.areEqual(this.n, wVar.n) && Intrinsics.areEqual(this.o, wVar.o);
    }

    public final int hashCode() {
        r rVar = this.a;
        int iHashCode = (rVar == null ? 0 : rVar.hashCode()) * 31;
        L l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        InterfaceC0856l interfaceC0856l = this.c;
        int iHashCode3 = (this.i.hashCode() + ((this.h.hashCode() + com.heytap.log.a.b(this.g, com.heytap.log.a.d((this.e.hashCode() + com.heytap.log.a.c(this.d, (iHashCode2 + (interfaceC0856l == null ? 0 : interfaceC0856l.hashCode())) * 31, 31)) * 31, 31, this.f), 31)) * 31)) * 31;
        Integer num = this.j;
        int iC = com.heytap.log.a.c(this.l, (this.k.hashCode() + ((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31)) * 31, 31);
        Intent intent = this.m;
        int iHashCode4 = (iC + (intent == null ? 0 : intent.hashCode())) * 31;
        PendingIntent pendingIntent = this.n;
        return this.o.hashCode() + ((iHashCode4 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelModel(text=");
        sb.append(this.a);
        sb.append(", pic=");
        sb.append(this.b);
        sb.append(", bgColor=");
        sb.append(this.c);
        sb.append(", strokeColor=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", isButton=");
        sb.append(this.f);
        sb.append(", cornerRadius=");
        sb.append(this.g);
        sb.append(", iconPosition=");
        sb.append(this.h);
        sb.append(", shape=");
        sb.append(this.i);
        sb.append(", size=");
        sb.append(this.j);
        sb.append(", dataType=");
        sb.append(this.k);
        sb.append(", denseMode=");
        sb.append(this.l);
        sb.append(", actionIntent=");
        sb.append(this.m);
        sb.append(", pi=");
        sb.append(this.n);
        sb.append(", desc=");
        return com.heytap.log.a.j(sb, this.o, ")");
    }

    public /* synthetic */ w(r rVar, L l, InterfaceC0856l interfaceC0856l, LabelType labelType, boolean z, float f, IconLabelView.IconPosition iconPosition, IconLabelView.Shape shape, Integer num, Pair pair, int i, Intent intent, PendingIntent pendingIntent, String str, int i2) {
        this(rVar, (i2 & 2) != 0 ? null : l, (i2 & 4) != 0 ? null : interfaceC0856l, 0, (i2 & 16) != 0 ? LabelType.b : labelType, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? 0.0f : f, (i2 & 128) != 0 ? IconLabelView.IconPosition.b : iconPosition, (i2 & 256) != 0 ? IconLabelView.Shape.b : shape, (i2 & 512) != 0 ? null : num, (i2 & 1024) != 0 ? new Pair(SizeType.d, LiveAreaType.d) : pair, (i2 & 2048) != 0 ? 0 : i, (i2 & 4096) != 0 ? null : intent, (i2 & 8192) != 0 ? null : pendingIntent, (i2 & 16384) != 0 ? "" : str);
    }
}
