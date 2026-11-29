package h1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f6141c;

    public k(List list, int i7) {
        switch (i7) {
            case 1:
                this.f6141c = list;
                this.f6139a = new ArrayList(list.size());
                this.f6140b = new ArrayList(list.size());
                for (int i10 = 0; i10 < list.size(); i10++) {
                    this.f6139a.add(new l7.l(((p7.f) list.get(i10)).f8243b.f6489b));
                    this.f6140b.add(((p7.f) list.get(i10)).f8244c.a());
                }
                break;
            default:
                this.f6141c = list;
                this.f6139a = new ArrayList(list.size());
                this.f6140b = new ArrayList(list.size());
                for (int i11 = 0; i11 < list.size(); i11++) {
                    this.f6139a.add(new n(((l1.f) list.get(i11)).f6901b.f6489b));
                    this.f6140b.add(((l1.f) list.get(i11)).f6902c.a());
                }
                break;
        }
    }
}
