package f5;

import com.google.android.managementapi.commands.model.Command$CustomAppOperationStatus$OperationStatus;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Command$CustomAppOperationStatus$OperationStatus f8825b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8826e;

    public g(String str, Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus, String str2, String str3, String str4) {
        this.f8824a = str;
        this.f8825b = command$CustomAppOperationStatus$OperationStatus;
        this.c = str2;
        this.d = str3;
        this.f8826e = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f8824a.equals(((g) aVar).f8824a)) {
                g gVar = (g) aVar;
                if (this.f8825b.equals(gVar.f8825b) && this.c.equals(gVar.c) && this.d.equals(gVar.d) && this.f8826e.equals(gVar.f8826e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8826e.hashCode() ^ ((((((((this.f8824a.hashCode() ^ 1000003) * 1000003) ^ this.f8825b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.f8825b.toString();
        StringBuilder sb2 = new StringBuilder("CustomAppOperationStatus{packageName=");
        dc.a.s(sb2, this.f8824a, ", operationStatus=", string, ", statusMessage=");
        sb2.append(this.c);
        sb2.append(", otherPackageName=");
        sb2.append(this.d);
        sb2.append(", storagePath=");
        return androidx.view.e.p(sb2, this.f8826e, "}");
    }
}
