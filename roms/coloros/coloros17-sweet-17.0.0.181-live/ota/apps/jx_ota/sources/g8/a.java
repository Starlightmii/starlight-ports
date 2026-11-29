package g8;

import c7.g;
import d8.f;
import d8.j;
import d8.n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i9) {
        super(list, 3);
        this.c = i9;
    }

    @Override // g8.e
    public final d8.e c() {
        switch (this.c) {
            case 0:
                return new f((List) this.f2749b, 0);
            case 1:
                return new j((List) this.f2749b, 0);
            case 2:
                return new f((List) this.f2749b, 1);
            case 3:
                return new j((List) this.f2749b, 1);
            case 4:
                return new j((List) this.f2749b, 2);
            case 5:
                return new n((List) this.f2749b);
            default:
                return new f((List) this.f2749b, 2);
        }
    }
}
