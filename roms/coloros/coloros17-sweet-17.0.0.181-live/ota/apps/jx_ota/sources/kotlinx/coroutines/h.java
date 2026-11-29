package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements sf.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11141b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f11140a = i9;
        this.f11141b = obj;
    }

    @Override // sf.d
    public final Object invoke(Object obj, Object obj2, final Object obj3) {
        switch (this.f11140a) {
            case 0:
                ((kotlinx.coroutines.sync.b) this.f11141b).invoke((Throwable) obj);
                return kotlin.n.f10928a;
            case 1:
                final kotlinx.coroutines.selects.f fVar = (kotlinx.coroutines.selects.f) obj;
                final kotlinx.coroutines.channels.e eVar = (kotlinx.coroutines.channels.e) this.f11141b;
                return new sf.d() { // from class: kotlinx.coroutines.channels.c
                    @Override // sf.d
                    public final Object invoke(Object obj4, Object obj5, Object obj6) throws IllegalAccessException, InvocationTargetException {
                        com.google.gson.internal.b bVar = f.f11036l;
                        Object obj7 = obj3;
                        if (obj7 != bVar) {
                            kotlinx.coroutines.internal.a.a(eVar.f11026b, obj7, fVar.getContext());
                        }
                        return kotlin.n.f10928a;
                    }
                };
            default:
                ((kotlinx.coroutines.sync.h) this.f11141b).b();
                return kotlin.n.f10928a;
        }
    }
}
