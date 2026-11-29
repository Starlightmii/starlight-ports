package kotlinx.coroutines.sync;

import ja.l;
import java.lang.ref.WeakReference;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ka.j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6827b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i7, Object obj) {
        super(1);
        this.f6826a = i7;
        this.f6827b = obj;
    }

    @Override // ja.l
    public final Object invoke(Object obj) {
        switch (this.f6826a) {
            case 0:
                ((i) this.f6827b).b();
                return k.f10214a;
            case 1:
                pa.h hVar = (pa.h) obj;
                ka.i.e(hVar, "it");
                return sa.e.a0((String) this.f6827b, hVar);
            case 2:
                WeakReference weakReference = (WeakReference) obj;
                ka.i.e(weakReference, "it");
                return Boolean.valueOf(weakReference.get() == null || weakReference.get() == ((u3.l) this.f6827b));
            default:
                return obj == ((x9.a) this.f6827b) ? "(this Collection)" : String.valueOf(obj);
        }
    }
}
