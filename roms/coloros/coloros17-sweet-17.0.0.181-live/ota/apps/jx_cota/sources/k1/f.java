package k1;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements e, o7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6489b;

    public /* synthetic */ f(List list, int i7) {
        this.f6488a = i7;
        this.f6489b = list;
    }

    @Override // k1.e
    public final List b() {
        switch (this.f6488a) {
            case 0:
                break;
        }
        return this.f6489b;
    }

    @Override // k1.e
    public final boolean c() {
        switch (this.f6488a) {
            case 0:
                List list = this.f6489b;
                if (list.isEmpty()) {
                    return true;
                }
                return list.size() == 1 && ((r1.a) list.get(0)).c();
            default:
                List list2 = this.f6489b;
                if (list2.isEmpty()) {
                    return true;
                }
                return list2.size() == 1 && ((v7.a) list2.get(0)).c();
        }
    }

    public final String toString() {
        switch (this.f6488a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                List list = this.f6489b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder();
                List list2 = this.f6489b;
                if (!list2.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list2.toArray()));
                }
                return sb2.toString();
        }
    }
}
