package f5;

import com.google.android.managementapi.commands.model.Command$State;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class q extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Instant f8838b;
    public final Instant c;
    public final Command$State d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f8839e;

    public q(String str, Instant instant, Instant instant2, Command$State command$State, p pVar) {
        this.f8837a = str;
        this.f8838b = instant;
        this.c = instant2;
        this.d = command$State;
        this.f8839e = pVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f8837a.equals(((q) bVar).f8837a)) {
                q qVar = (q) bVar;
                if (this.f8838b.equals(qVar.f8838b) && this.c.equals(qVar.c) && this.d.equals(qVar.d) && this.f8839e.equals(qVar.f8839e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8839e.hashCode() ^ ((((((((this.f8837a.hashCode() ^ 1000003) * 1000003) ^ this.f8838b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.f8838b.toString();
        String string2 = this.c.toString();
        String string3 = this.d.toString();
        String string4 = this.f8839e.toString();
        StringBuilder sb2 = new StringBuilder("Command{commandId=");
        dc.a.s(sb2, this.f8837a, ", createTime=", string, ", completeTime=");
        dc.a.s(sb2, string2, ", state=", string3, ", status=");
        return androidx.view.e.p(sb2, string4, "}");
    }
}
