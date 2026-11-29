package androidx.preference;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1960b;
    public final String c;

    public t(Preference preference) {
        this.c = preference.getClass().getName();
        this.f1959a = preference.K;
        this.f1960b = preference.L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f1959a == tVar.f1959a && this.f1960b == tVar.f1960b && TextUtils.equals(this.c, tVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((527 + this.f1959a) * 31) + this.f1960b) * 31);
    }
}
