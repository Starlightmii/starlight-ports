package com.oplus.systemui.plugins.seedling.data.config;

import android.util.SparseArray;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.seedling.state.q;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {
    public static final List g = H6.S(1, 2, 3, 4, 5);
    public static final List h = H6.S(1, 2);
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final SparseArray e;
    public final SparseArray f;

    public a(long j, long j2, String thermalRule, String modeRule) {
        Intrinsics.checkNotNullParameter(thermalRule, "thermalRule");
        Intrinsics.checkNotNullParameter(modeRule, "modeRule");
        this.a = j;
        this.b = j2;
        this.c = thermalRule;
        this.d = modeRule;
        this.e = b(thermalRule, new com.oplus.systemui.livealert.classic.origin.m(13));
        this.f = b(modeRule, new com.oplus.systemui.livealert.classic.origin.m(14));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008c  */
    public static SparseArray b(String str, Function1 function1) {
        Pair pair;
        SparseArray sparseArray = new SparseArray();
        Iterator it = StringsKt.D(str, new String[]{";"}, 0, 6).iterator();
        while (it.hasNext()) {
            List listD = StringsKt.D((String) it.next(), new String[]{":"}, 0, 6);
            if (listD.size() == 2) {
                try {
                    int i = Integer.parseInt((String) listD.get(0));
                    long j = Long.parseLong((String) listD.get(1));
                    if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                        pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
                    } else {
                        pair = null;
                    }
                } catch (NumberFormatException unused) {
                    o.j("Base", "BubbleConfigData", "error: " + listD.get(0) + ", " + listD.get(1), 8);
                }
            } else {
                pair = null;
            }
            if (pair == null) {
                return new SparseArray();
            }
            sparseArray.put(((Number) pair.c()).intValue(), pair.d());
        }
        return sparseArray;
    }

    public final long a() {
        int i;
        SparseArray sparseArray = this.f;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = q.i;
        com.oplus.systemui.plugins.seedling.state.n nVar = eVar.D().b;
        if (nVar.a) {
            i = 2;
        } else {
            i = nVar.b ? 1 : 0;
        }
        Long l = (Long) sparseArray.get(i);
        long j = this.a;
        long jLongValue = l != null ? l.longValue() : j;
        Long l2 = (Long) this.e.get(eVar.D().b.j);
        long jLongValue2 = l2 != null ? l2.longValue() : j;
        if (j > jLongValue) {
            j = jLongValue;
        }
        return j > jLongValue2 ? jLongValue2 : j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleConfigData(capsuleDuration=");
        sb.append(this.a);
        sb.append(", hintDuration=");
        sb.append(this.b);
        sb.append(", thermalRule=");
        sb.append(this.c);
        sb.append(", modeRule=");
        return com.heytap.log.a.j(sb, this.d, ")");
    }
}
