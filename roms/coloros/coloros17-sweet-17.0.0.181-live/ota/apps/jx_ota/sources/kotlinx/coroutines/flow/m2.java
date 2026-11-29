package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes2.dex */
public final class m2 implements k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11121a;

    @Override // kotlinx.coroutines.flow.k2
    public final f a(kotlinx.coroutines.flow.internal.w wVar) {
        switch (this.f11121a) {
            case 0:
                return new e2(new StartedLazily$command$1(wVar, null));
            default:
                return new s(SharingCommand.START, 0);
        }
    }

    public final String toString() {
        switch (this.f11121a) {
            case 0:
                return "SharingStarted.Lazily";
            default:
                return "SharingStarted.Eagerly";
        }
    }
}
