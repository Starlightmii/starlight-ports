package nb;

import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f11902b;

    public b(String str, JSONObject jSONObject) {
        this.f11901a = str;
        this.f11902b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.b(this.f11901a, bVar.f11901a) && j.b(this.f11902b, bVar.f11902b);
    }

    public final int hashCode() {
        return this.f11902b.hashCode() + (this.f11901a.hashCode() * 31);
    }

    public final String toString() {
        return "PresetEvent(eventId=" + this.f11901a + ", properties=" + this.f11902b + ')';
    }
}
