package q3;

import android.util.Base64;
import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f12630b;
    public final Priority c;

    public b(String str, byte[] bArr, Priority priority) {
        this.f12629a = str;
        this.f12630b = bArr;
        this.c = priority;
    }

    public static ta.d a() {
        ta.d dVar = new ta.d(7);
        Priority priority = Priority.DEFAULT;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        dVar.d = priority;
        return dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f12629a.equals(bVar.f12629a) && Arrays.equals(this.f12630b, bVar.f12630b) && this.c.equals(bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.f12629a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12630b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.f12630b;
        return "TransportContext(" + this.f12629a + ", " + this.c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
