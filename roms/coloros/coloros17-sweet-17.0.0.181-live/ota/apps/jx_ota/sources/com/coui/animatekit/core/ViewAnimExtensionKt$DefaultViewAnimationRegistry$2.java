package com.coui.animatekit.core;

import com.coui.animatekit.core.manager.c;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/coui/animatekit/core/manager/c;", "invoke", "()Lcom/coui/animatekit/core/manager/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ViewAnimExtensionKt$DefaultViewAnimationRegistry$2 extends Lambda implements sf.a {
    public static final ViewAnimExtensionKt$DefaultViewAnimationRegistry$2 INSTANCE = new ViewAnimExtensionKt$DefaultViewAnimationRegistry$2();

    public ViewAnimExtensionKt$DefaultViewAnimationRegistry$2() {
        super(0);
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final c mo43invoke() {
        Lazy lazy = c.f3173f;
        c registry = w.o();
        Set set = b.f3081a;
        j.g(registry, "registry");
        Set registeredRegistries = b.f3081a;
        j.f(registeredRegistries, "registeredRegistries");
        synchronized (registeredRegistries) {
            if (registeredRegistries.add(registry)) {
                registry.d.addIfAbsent(new a());
            }
        }
        return registry;
    }
}
