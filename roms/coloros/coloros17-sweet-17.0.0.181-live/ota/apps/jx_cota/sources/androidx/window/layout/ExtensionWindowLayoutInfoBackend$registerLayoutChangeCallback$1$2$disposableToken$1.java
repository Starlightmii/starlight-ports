package androidx.window.layout;

import ja.l;
import ka.i;
import ka.j;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
final class ExtensionWindowLayoutInfoBackend$registerLayoutChangeCallback$1$2$disposableToken$1 extends j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExtensionWindowLayoutInfoBackend.MulticastConsumer f2370a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionWindowLayoutInfoBackend$registerLayoutChangeCallback$1$2$disposableToken$1(ExtensionWindowLayoutInfoBackend.MulticastConsumer multicastConsumer) {
        super(1);
        this.f2370a = multicastConsumer;
    }

    @Override // ja.l
    public final Object invoke(Object obj) {
        androidx.window.extensions.layout.WindowLayoutInfo windowLayoutInfo = (androidx.window.extensions.layout.WindowLayoutInfo) obj;
        i.e(windowLayoutInfo, "value");
        this.f2370a.accept(windowLayoutInfo);
        return k.f10214a;
    }
}
