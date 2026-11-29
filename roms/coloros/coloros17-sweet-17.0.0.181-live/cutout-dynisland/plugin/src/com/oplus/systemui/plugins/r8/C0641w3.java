package com.oplus.systemui.plugins.r8;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0641w3 {
    public final HashMap a;
    public final C0667x1 b = new C0667x1(12);

    public C0641w3(HashMap map) {
        this.a = map;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                this.b.g((String) entry.getKey(), ((String[]) entry.getValue())[0]);
            }
        }
    }

    public final BigDecimal a(String expression, float f) {
        AbstractC0397na abstractC0397na;
        Intrinsics.checkNotNullParameter(expression, "expr");
        boolean zP = StringsKt.p(expression, "origin");
        C0667x1 c0667x1 = this.b;
        if (zP) {
            c0667x1.getClass();
            Intrinsics.checkNotNullParameter("origin", "name");
            c0667x1.g("origin", String.valueOf(f));
        }
        c0667x1.getClass();
        Intrinsics.checkNotNullParameter(expression, "expression");
        HashMap map = (HashMap) c0667x1.d;
        if (map.get(expression) != null) {
            Object obj = map.get(expression);
            Intrinsics.checkNotNull(obj);
            abstractC0397na = (AbstractC0397na) obj;
        } else {
            AbstractC0397na abstractC0397naY = c0667x1.y(expression);
            map.put(expression, abstractC0397naY);
            abstractC0397na = abstractC0397naY;
        }
        return ((C0222h2) c0667x1.c).d(abstractC0397na);
    }
}
