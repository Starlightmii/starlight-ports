package androidx.lifecycle;

import com.oplus.systemui.plugins.r8.C0317ke;
import com.oplus.systemui.plugins.r8.C0512re;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Um;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final C0317ke a(InterfaceC0457pe interfaceC0457pe) {
        C0317ke c0317ke;
        kotlinx.coroutines.android.a aVar;
        Intrinsics.checkNotNullParameter(interfaceC0457pe, "<this>");
        C0512re c0512reA = interfaceC0457pe.a();
        Intrinsics.checkNotNullParameter(c0512reA, "<this>");
        do {
            C0317ke c0317ke2 = (C0317ke) c0512reA.a.get();
            if (c0317ke2 != null) {
                return c0317ke2;
            }
            Um um = new Um();
            R8 r8 = R8.a;
            aVar = Nf.a;
            c0317ke = new C0317ke(c0512reA, CoroutineContext.Element.DefaultImpls.plus(um, aVar.e));
        } while (!c0512reA.a.compareAndSet(null, c0317ke));
        kotlinx.coroutines.a.d(c0317ke, aVar.e, new LifecycleCoroutineScopeImpl$register$1(c0317ke, null), 2);
        return c0317ke;
    }
}
