package com.pantanal.server.content.decision.cardsupport.shelf;

import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Ul;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.r8.Ze;
import com.pantanal.server.content.recommendlist.ListObserver;
import com.pantanal.server.content.utils.c;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0172f8 {
    public static ListObserver d;
    public static Cm e;
    public final /* synthetic */ W7 b = AbstractC0200g8.b();
    public static final b c = new b();
    public static final InterfaceC0206ge f = kotlin.a.b(new Function0<Ul>() { // from class: com.pantanal.server.content.decision.cardsupport.shelf.ShelfDecisionCenter$shelfDecisionDao$2
        @Override // kotlin.jvm.functions.Function0
        public final Ul invoke() {
            return new Ul();
        }
    });
    public static final a g = new a(null);

    public static void b() {
        ((Ul) f.getValue()).getClass();
        a observer = g;
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC0206ge interfaceC0206ge = c.a;
        Intrinsics.checkNotNullParameter(R8.a, "<this>");
        Ul.b = kotlinx.coroutines.a.d(AbstractC0200g8.a(c.a()), null, new ShelfDecisionDao$unregisterContentObserver$1(observer, null), 3);
    }

    public final void a(ListObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        d = observer;
        ((Ul) f.getValue()).getClass();
        a observer2 = g;
        Intrinsics.checkNotNullParameter(observer2, "observer");
        Ze.e("ShelfDecisionDao", "registerContentObserver");
        InterfaceC0206ge interfaceC0206ge = c.a;
        Intrinsics.checkNotNullParameter(R8.a, "<this>");
        Ul.b = kotlinx.coroutines.a.d(AbstractC0200g8.a(c.a()), null, new ShelfDecisionDao$registerContentObserver$1(observer2, null), 3);
        e = kotlinx.coroutines.a.d(this, null, new ShelfDecisionCenter$query$1(2, null), 3);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0172f8
    public final CoroutineContext d() {
        return this.b.b;
    }
}
