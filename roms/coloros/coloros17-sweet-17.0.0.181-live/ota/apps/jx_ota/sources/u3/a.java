package u3;

import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x3.a f13234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13235b;

    public a(x3.a aVar, HashMap map) {
        this.f13234a = aVar;
        this.f13235b = map;
    }

    public final long a(Priority priority, long j2, int i9) {
        long jA = j2 - this.f13234a.a();
        b bVar = (b) this.f13235b.get(priority);
        long j3 = bVar.f13236a;
        int i10 = i9 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i10) * j3 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j3 > 1 ? j3 : 2L) * ((long) i10)))), jA), bVar.f13237b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13234a.equals(aVar.f13234a) && this.f13235b.equals(aVar.f13235b);
    }

    public final int hashCode() {
        return this.f13235b.hashCode() ^ ((this.f13234a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f13234a + ", values=" + this.f13235b + "}";
    }
}
