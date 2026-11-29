package androidx.slidingpanelayout.widget;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ca.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f2132c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, aa.f fVar) {
        super(fVar);
        this.f2132c = cVar;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) {
        this.f2130a = obj;
        this.f2131b |= Integer.MIN_VALUE;
        return this.f2132c.emit(null, this);
    }
}
