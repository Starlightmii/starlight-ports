package c5;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ComponentName f2738b;
    public final ComponentName c;
    public final g d;

    public h(String str, ComponentName componentName, ComponentName componentName2, g gVar) {
        this.f2737a = str;
        this.f2738b = componentName;
        this.c = componentName2;
        this.d = gVar;
    }

    public final boolean equals(Object obj) {
        ComponentName componentName;
        ComponentName componentName2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f2737a.equals(((h) aVar).f2737a) && ((componentName = this.f2738b) != null ? componentName.equals(((h) aVar).f2738b) : ((h) aVar).f2738b == null) && ((componentName2 = this.c) != null ? componentName2.equals(((h) aVar).c) : ((h) aVar).c == null) && this.d.equals(((h) aVar).d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f2737a.hashCode() ^ 1000003;
        ComponentName componentName = this.f2738b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (componentName == null ? 0 : componentName.hashCode())) * 1000003;
        ComponentName componentName2 = this.c;
        return this.d.hashCode() ^ ((iHashCode2 ^ (componentName2 != null ? componentName2.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f2738b);
        String strValueOf2 = String.valueOf(this.c);
        String string = this.d.toString();
        StringBuilder sb2 = new StringBuilder("AccountSetupAttempt{name=");
        dc.a.s(sb2, this.f2737a, ", internalNotificationReceiverServiceComponentName=", strValueOf, ", internalAdminComponentName=");
        return dc.a.i(sb2, strValueOf2, ", state=", string, "}");
    }
}
