package q3;

import androidx.appcompat.widget.c0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12626b;
    public final d c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f12628f;

    public a(String str, Integer num, d dVar, long j2, long j3, HashMap map) {
        this.f12625a = str;
        this.f12626b = num;
        this.c = dVar;
        this.d = j2;
        this.f12627e = j3;
        this.f12628f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f12628f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f12628f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final c0 c() {
        c0 c0Var = new c0();
        String str = this.f12625a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        c0Var.f716a = str;
        c0Var.f717b = this.f12626b;
        d dVar = this.c;
        if (dVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        c0Var.c = dVar;
        c0Var.d = Long.valueOf(this.d);
        c0Var.f718e = Long.valueOf(this.f12627e);
        c0Var.f719f = new HashMap(this.f12628f);
        return c0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f12625a.equals(aVar.f12625a)) {
            Integer num = aVar.f12626b;
            Integer num2 = this.f12626b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.c.equals(aVar.c) && this.d == aVar.d && this.f12627e == aVar.f12627e && this.f12628f.equals(aVar.f12628f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f12625a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f12626b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j2 = this.d;
        int i9 = (iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f12627e;
        return this.f12628f.hashCode() ^ ((i9 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f12625a + ", code=" + this.f12626b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.f12627e + ", autoMetadata=" + this.f12628f + "}";
    }
}
