package com.google.android.gms.common.stats;

import androidx.view.e;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    public abstract long k();

    public abstract int l();

    public abstract String m();

    public final String toString() {
        long jK = k();
        int iL = l();
        String strM = m();
        int length = String.valueOf(jK).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(iL).length() + 3 + strM.length());
        sb2.append(jK);
        sb2.append("\t");
        sb2.append(iL);
        return e.p(sb2, "\t-1", strM);
    }
}
