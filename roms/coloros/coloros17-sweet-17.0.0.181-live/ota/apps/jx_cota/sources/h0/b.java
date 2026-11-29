package h0;

import java.util.Objects;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6116b;

    public b(Object obj, Object obj2) {
        this.f6115a = obj;
        this.f6116b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f6115a, this.f6115a) && Objects.equals(bVar.f6116b, this.f6116b);
    }

    public final int hashCode() {
        Object obj = this.f6115a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f6116b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f6115a + StringUtils.SPACE + this.f6116b + "}";
    }
}
