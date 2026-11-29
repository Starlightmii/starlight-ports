package k1;

import h1.i;
import h1.n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6477c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i7) {
        super(list, 0);
        this.f6477c = i7;
    }

    @Override // k1.e
    public final h1.d a() {
        switch (this.f6477c) {
            case 0:
                return new h1.e(this.f6489b, 0);
            case 1:
                return new i(this.f6489b, 0);
            case 2:
                return new h1.e(this.f6489b, 1);
            case 3:
                return new i(this.f6489b, 1);
            case 4:
                return new i(this.f6489b, 2);
            case 5:
                return new n(this.f6489b);
            default:
                return new h1.e(this.f6489b, 2);
        }
    }
}
