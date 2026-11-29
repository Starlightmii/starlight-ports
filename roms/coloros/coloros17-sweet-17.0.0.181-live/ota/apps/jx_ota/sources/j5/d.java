package j5;

import androidx.view.e;
import com.google.android.managementapi.dpcmigration.model.DpcMigrationAttempt$State;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Instant f10353b;
    public final DpcMigrationAttempt$State c;

    public d(String str, Instant instant, DpcMigrationAttempt$State dpcMigrationAttempt$State) {
        this.f10352a = str;
        this.f10353b = instant;
        this.c = dpcMigrationAttempt$State;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f10352a.equals(((d) aVar).f10352a)) {
                d dVar = (d) aVar;
                if (this.f10353b.equals(dVar.f10353b) && this.c.equals(dVar.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.f10352a.hashCode() ^ 1000003) * 1000003) ^ this.f10353b.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.f10353b.toString();
        String string2 = this.c.toString();
        StringBuilder sb2 = new StringBuilder("DpcMigrationAttempt{name=");
        dc.a.s(sb2, this.f10352a, ", createTime=", string, ", state=");
        return e.p(sb2, string2, "}");
    }
}
