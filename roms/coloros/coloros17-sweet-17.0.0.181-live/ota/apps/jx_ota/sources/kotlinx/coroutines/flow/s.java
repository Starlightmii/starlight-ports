package kotlinx.coroutines.flow;

import com.google.android.gms.internal.amapi.zzwf;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11129b;

    public /* synthetic */ s(Object obj, int i9) {
        this.f11128a = i9;
        this.f11129b = obj;
    }

    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, kotlin.coroutines.c cVar) {
        switch (this.f11128a) {
            case 0:
                Object objEmit = gVar.emit((SharingCommand) this.f11129b, cVar);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : kotlin.n.f10928a;
            default:
                Object objCollect = ((zzwf) this.f11129b).collect(new n1(gVar), cVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : kotlin.n.f10928a;
        }
    }
}
