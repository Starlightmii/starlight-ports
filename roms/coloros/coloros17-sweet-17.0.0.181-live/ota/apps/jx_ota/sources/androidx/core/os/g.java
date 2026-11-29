package androidx.core.os;

import android.os.LocaleList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f1373a;

    public g(LocaleList localeList) {
        this.f1373a = localeList;
    }

    public final boolean equals(Object obj) {
        return this.f1373a.equals(((g) obj).f1373a);
    }

    public final int hashCode() {
        return this.f1373a.hashCode();
    }

    public final String toString() {
        return this.f1373a.toString();
    }
}
