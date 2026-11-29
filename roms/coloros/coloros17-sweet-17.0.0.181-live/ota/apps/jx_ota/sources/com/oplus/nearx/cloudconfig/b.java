package com.oplus.nearx.cloudconfig;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f7887a = LazyKt.lazy(new sf.a() { // from class: com.oplus.nearx.cloudconfig.CloudConfigCtrl$Companion$ccMap$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ConcurrentHashMap<Object, WeakReference<b>> mo43invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f7888b = new AtomicBoolean(false);
}
