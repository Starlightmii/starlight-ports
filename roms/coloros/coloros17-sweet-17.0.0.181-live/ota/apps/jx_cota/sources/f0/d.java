package f0;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f5644c;
    public final /* synthetic */ c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5645e;

    public /* synthetic */ d(String str, Context context, c cVar, int i7, int i10) {
        this.f5642a = i10;
        this.f5643b = str;
        this.f5644c = context;
        this.d = cVar;
        this.f5645e = i7;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5642a) {
            case 0:
                return g.a(this.f5643b, this.f5644c, this.d, this.f5645e);
            default:
                try {
                    return g.a(this.f5643b, this.f5644c, this.d, this.f5645e);
                } catch (Throwable unused) {
                    return new f(-3);
                }
        }
    }
}
