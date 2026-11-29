package androidx.window.layout;

import kotlinx.coroutines.channels.i;
import kotlinx.coroutines.channels.s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f2535b;

    public /* synthetic */ a(s sVar, int i9) {
        this.f2534a = i9;
        this.f2535b = sVar;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        switch (this.f2534a) {
            case 0:
                ((i) this.f2535b).u(windowLayoutInfo);
                break;
            default:
                ((i) this.f2535b).u(windowLayoutInfo);
                break;
        }
    }
}
