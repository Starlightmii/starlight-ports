package r3;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x3.a f12756b;
    public final x3.a c;
    public final String d;

    public b(Context context, x3.a aVar, x3.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f12755a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f12756b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f12755a.equals(((b) cVar).f12755a)) {
            b bVar = (b) cVar;
            if (this.f12756b.equals(bVar.f12756b) && this.c.equals(bVar.c) && this.d.equals(bVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.f12755a.hashCode() ^ 1000003) * 1000003) ^ this.f12756b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f12755a);
        sb2.append(", wallClock=");
        sb2.append(this.f12756b);
        sb2.append(", monotonicClock=");
        sb2.append(this.c);
        sb2.append(", backendName=");
        return androidx.view.e.p(sb2, this.d, "}");
    }
}
