package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements sf.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11012b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(int i9, Object obj, Object obj2) {
        this.f11011a = i9;
        this.f11012b = obj;
        this.c = obj2;
    }

    @Override // sf.d
    public final Object invoke(Object obj, Object obj2, Object obj3) throws IllegalAccessException, InvocationTargetException {
        switch (this.f11011a) {
            case 0:
                kotlinx.coroutines.internal.a.a((sf.b) this.f11012b, this.c, (kotlin.coroutines.i) obj3);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.sync.e.f11240g;
                ((kotlinx.coroutines.sync.c) this.c).getClass();
                kotlinx.coroutines.sync.e eVar = (kotlinx.coroutines.sync.e) this.f11012b;
                atomicReferenceFieldUpdater.set(eVar, null);
                eVar.d(null);
                break;
        }
        return kotlin.n.f10928a;
    }
}
