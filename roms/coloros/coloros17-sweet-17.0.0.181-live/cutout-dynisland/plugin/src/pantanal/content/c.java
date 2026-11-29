package pantanal.content;

import android.os.Bundle;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.M7;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.O7;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements M7 {
    public final Nh a;
    public final Entrance b;
    public final InterfaceC0206ge c;
    public final InterfaceC0206ge d;
    public final Object e;
    public final Object f;

    public c(Nh contextProxy, Entrance entrance) {
        Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.a = contextProxy;
        this.b = entrance;
        this.c = kotlin.a.b(new Function0<pantanal.content.card.a>() { // from class: pantanal.content.ContentManagerImpl$mCardConfigProxy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final pantanal.content.card.a invoke() {
                c cVar = this.this$0;
                return new pantanal.content.card.a(cVar.a, cVar.b);
            }
        });
        this.d = kotlin.a.b(new Function0<a>() { // from class: pantanal.content.ContentManagerImpl$mCardConfigDirectClient$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final a invoke() {
                c cVar = this.this$0;
                return new a(cVar.a, cVar.b);
            }
        });
        kotlin.a.b(new Function0<O7>() { // from class: pantanal.content.ContentManagerImpl$cardConvertContentObserver$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final O7 invoke() {
                return new O7(this.this$0);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.b;
        this.e = kotlin.a.a(lazyThreadSafetyMode, new Function0<ConcurrentHashMap<Integer, Object>>() { // from class: pantanal.content.ContentManagerImpl$cardConvertObserverMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<Integer, Object> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.f = kotlin.a.a(lazyThreadSafetyMode, new Function0<ConcurrentHashMap<Integer, Bundle>>() { // from class: pantanal.content.ContentManagerImpl$cardConvertParamsMap$2
            @Override // kotlin.jvm.functions.Function0
            public final ConcurrentHashMap<Integer, Bundle> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
    }
}
