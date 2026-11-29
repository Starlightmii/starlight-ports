package o7;

import java.util.List;
import k1.f;
import l7.h;
import l7.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7587c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i7) {
        super(list, 1);
        this.f7587c = i7;
    }

    @Override // o7.e
    public final l7.c a() {
        switch (this.f7587c) {
            case 0:
                return new l7.d(this.f6489b, 0);
            case 1:
                return new h(this.f6489b, 0);
            case 2:
                return new l7.d(this.f6489b, 1);
            case 3:
                return new h(this.f6489b, 1);
            case 4:
                return new h(this.f6489b, 2);
            case 5:
                return new l(this.f6489b);
            default:
                return new l7.d(this.f6489b, 2);
        }
    }
}
