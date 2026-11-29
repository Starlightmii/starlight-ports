package com.oplus.channel.server.utils;

import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.InterfaceC0679xd;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
public final class ServerDI {
    public static final String TAG = "ServerDI";
    public static final ServerDI INSTANCE = new ServerDI();
    private static final ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> factoryInstanceMap = new ConcurrentHashMap<>();

    private ServerDI() {
    }

    public final void destroy() {
        factoryInstanceMap.clear();
        singleInstanceMap.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> void factory(Function1<? super List<? extends Object>, ? extends T> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> factoryInstanceMap2 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        if (factoryInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) != null) {
            throw new IllegalStateException("Factory of the same class type are injected");
        }
        ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> factoryInstanceMap3 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        factoryInstanceMap3.put(Reflection.getOrCreateKotlinClass(Object.class), provider);
    }

    public final ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> getFactoryInstanceMap() {
        return factoryInstanceMap;
    }

    public final ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> getSingleInstanceMap() {
        return singleInstanceMap;
    }

    public final /* synthetic */ <T> DIValue<T> injectFactory(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> factoryInstanceMap2 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        if (factoryInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) == null) {
            throw new IllegalStateException("the class are not injected");
        }
        ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> factoryInstanceMap3 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        Function1<List<? extends Object>, ?> function1 = factoryInstanceMap3.get(Reflection.getOrCreateKotlinClass(Object.class));
        if (function1 != null) {
            return new DIValue<>(function1.invoke(F2.W(args)));
        }
        throw new IllegalStateException("the factory are not injected");
    }

    public final <T> T injectNullable() {
        try {
            ServerDI serverDI = INSTANCE;
            ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap2 = serverDI.getSingleInstanceMap();
            Intrinsics.reifiedOperationMarker(4, "T");
            if (singleInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) == null) {
                throw new IllegalStateException("the class are not injected");
            }
            ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap3 = serverDI.getSingleInstanceMap();
            Intrinsics.reifiedOperationMarker(4, "T");
            InterfaceC0206ge interfaceC0206ge = singleInstanceMap3.get(Reflection.getOrCreateKotlinClass(Object.class));
            if (interfaceC0206ge != null) {
                return (T) interfaceC0206ge.getValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.server.utils.ServerDI.injectSingle>");
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA != null) {
                LogUtil.d(TAG, Intrinsics.stringPlus("injectNullable：iUserContext exception ", thA.getMessage()));
            }
            return null;
        }
    }

    public final /* synthetic */ <T> InterfaceC0206ge injectSingle() {
        ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap2 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        if (singleInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) == null) {
            throw new IllegalStateException("the class are not injected");
        }
        ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap3 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        InterfaceC0206ge interfaceC0206ge = singleInstanceMap3.get(Reflection.getOrCreateKotlinClass(Object.class));
        if (interfaceC0206ge != null) {
            return interfaceC0206ge;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.server.utils.ServerDI.injectSingle>");
    }

    public final /* synthetic */ <T> T params(List<? extends Object> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        T t = (T) list.get(i);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t;
    }

    public final /* synthetic */ <T> void single(final Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap2 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        if (singleInstanceMap2.get(Reflection.getOrCreateKotlinClass(Object.class)) != null) {
            throw new IllegalStateException("Object of the same class type are injected");
        }
        ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap3 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        InterfaceC0679xd orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.needClassReification();
        singleInstanceMap3.put(orCreateKotlinClass, a.b(new Function0<T>() { // from class: com.oplus.channel.server.utils.ServerDI.single.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                return provider.invoke();
            }
        }));
    }

    public final /* synthetic */ <T> void unLoadFactory() {
        ConcurrentHashMap<InterfaceC0679xd, Function1<List<? extends Object>, ?>> factoryInstanceMap2 = getFactoryInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        factoryInstanceMap2.remove(Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> void unLoadSingle() {
        ConcurrentHashMap<InterfaceC0679xd, InterfaceC0206ge> singleInstanceMap2 = getSingleInstanceMap();
        Intrinsics.reifiedOperationMarker(4, "T");
        singleInstanceMap2.remove(Reflection.getOrCreateKotlinClass(Object.class));
    }
}
