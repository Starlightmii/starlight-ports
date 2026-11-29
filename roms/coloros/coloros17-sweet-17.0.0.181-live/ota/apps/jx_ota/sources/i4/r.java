package i4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9772b;
    public final boolean c;

    public r(String str, boolean z10) {
        l.c(str);
        this.f9771a = str;
        l.c("com.google.android.gms");
        this.f9772b = "com.google.android.gms";
        this.c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return l.g(this.f9771a, rVar.f9771a) && l.g(this.f9772b, rVar.f9772b) && l.g(null, null) && this.c == rVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9771a, this.f9772b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.f9771a;
        if (str != null) {
            return str;
        }
        l.d(null);
        throw null;
    }
}
