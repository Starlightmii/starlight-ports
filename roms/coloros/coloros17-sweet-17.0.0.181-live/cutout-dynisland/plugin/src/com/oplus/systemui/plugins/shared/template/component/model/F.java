package com.oplus.systemui.plugins.shared.template.component.model;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F implements v {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;
    public final PositionEnum e;
    public final boolean f;
    public final int g;
    public final String h;
    public final String i;
    public final float j;
    public final float k;

    public F(String desc, int i, int i2, Integer num, PositionEnum pos, boolean z, int i3, String coeConfig, String bindBtn, float f, float f2) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(coeConfig, "coeConfig");
        Intrinsics.checkNotNullParameter(bindBtn, "bindBtn");
        this.a = desc;
        this.b = i;
        this.c = i2;
        this.d = num;
        this.e = pos;
        this.f = z;
        this.g = i3;
        this.h = coeConfig;
        this.i = bindBtn;
        this.j = f;
        this.k = f2;
    }

    public static F b(F f, Integer num, boolean z, int i) {
        int i2 = (i & 4) != 0 ? f.c : -1;
        if ((i & 8) != 0) {
            num = f.d;
        }
        Integer num2 = num;
        if ((i & 32) != 0) {
            z = f.f;
        }
        String desc = f.a;
        Intrinsics.checkNotNullParameter(desc, "desc");
        PositionEnum pos = f.e;
        Intrinsics.checkNotNullParameter(pos, "pos");
        String coeConfig = f.h;
        Intrinsics.checkNotNullParameter(coeConfig, "coeConfig");
        String bindBtn = f.i;
        Intrinsics.checkNotNullParameter(bindBtn, "bindBtn");
        return new F(desc, f.b, i2, num2, pos, z, f.g, coeConfig, bindBtn, f.j, f.k);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f = (F) obj;
        return Intrinsics.areEqual(this.a, f.a) && this.b == f.b && this.c == f.c && Intrinsics.areEqual(this.d, f.d) && this.e == f.e && this.f == f.f && this.g == f.g && Intrinsics.areEqual(this.h, f.h) && Intrinsics.areEqual(this.i, f.i) && Float.compare(this.j, f.j) == 0 && Float.compare(this.k, f.k) == 0;
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.c, com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        return Float.hashCode(this.k) + com.heytap.log.a.b(this.j, AbstractC0517rj.b(AbstractC0517rj.b(com.heytap.log.a.c(this.g, com.heytap.log.a.d((this.e.hashCode() + ((iC + (num == null ? 0 : num.hashCode())) * 31)) * 31, 31, this.f), 31), 31, this.h), 31, this.i), 31);
    }

    public final String toString() {
        String str = String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(this.c)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%08X", Arrays.copyOf(new Object[]{this.d}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return "MultiLightModel(desc='" + this.a + "', type=" + this.b + ", color=#" + str + ", subColor=#" + str2 + ", pos=" + this.e + ", started=" + this.f + ", repeat=" + this.g + ", coeConfig='" + this.h + "', bindBtn='" + this.i + "', posX=" + this.j + ", posY=" + this.k + ")";
    }

    public /* synthetic */ F(String str, int i, int i2, Integer num, PositionEnum positionEnum, boolean z, int i3, String str2, String str3, float f, float f2, int i4) {
        this((i4 & 1) != 0 ? "" : str, i, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? null : num, (i4 & 16) != 0 ? PositionEnum.DEFAULT : positionEnum, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? "" : str2, (i4 & 256) != 0 ? "" : str3, (i4 & 512) != 0 ? 0.0f : f, (i4 & 1024) != 0 ? 0.0f : f2);
    }
}
