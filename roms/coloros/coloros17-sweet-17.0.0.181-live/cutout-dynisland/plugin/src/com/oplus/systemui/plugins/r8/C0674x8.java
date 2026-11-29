package com.oplus.systemui.plugins.r8;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.Lifecycle$Event;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0674x8 implements InterfaceC0401ne {
    public final /* synthetic */ int b = 1;
    public final InterfaceC0429oe c;
    public final Object d;

    public C0674x8(C0703y9 defaultLifecycleObserver, InterfaceC0401ne interfaceC0401ne) {
        Intrinsics.checkNotNullParameter(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.c = defaultLifecycleObserver;
        this.d = interfaceC0401ne;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0401ne
    public final void a(InterfaceC0457pe owner, Lifecycle$Event event) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(owner, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                int i = AbstractC0646w8.a[event.ordinal()];
                C0703y9 observer = (C0703y9) this.c;
                switch (i) {
                    case 1:
                        observer.getClass();
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        break;
                    case 2:
                        observer.getClass();
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        break;
                    case 3:
                        EmojiCompatInitializer emojiCompatInitializer = observer.c;
                        AbstractC0116d7.a(Looper.getMainLooper()).postDelayed(new A9(), 500L);
                        C0512re c0512re = observer.b;
                        c0512re.getClass();
                        Intrinsics.checkNotNullParameter(observer, "observer");
                        c0512re.c("removeObserver");
                        c0512re.c.b(observer);
                        break;
                    case 4:
                        observer.getClass();
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        break;
                    case 5:
                        observer.getClass();
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        break;
                    case 6:
                        observer.getClass();
                        Intrinsics.checkNotNullParameter(owner, "owner");
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC0401ne interfaceC0401ne = (InterfaceC0401ne) this.d;
                if (interfaceC0401ne != null) {
                    interfaceC0401ne.a(owner, event);
                    return;
                }
                return;
            default:
                HashMap map = ((C0672x6) this.d).a;
                List list = (List) map.get(event);
                InterfaceC0429oe interfaceC0429oe = this.c;
                C0672x6.a(list, owner, event, interfaceC0429oe);
                C0672x6.a((List) map.get(Lifecycle$Event.ON_ANY), owner, event, interfaceC0429oe);
                return;
        }
    }

    public C0674x8(InterfaceC0429oe interfaceC0429oe) {
        this.c = interfaceC0429oe;
        this.d = C0728z6.c.b(interfaceC0429oe.getClass());
    }
}
