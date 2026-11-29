package com.oplus.epona;

import android.app.Application;
import android.content.Context;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static a f5313n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t8.a f5319f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Application f5321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f5322i;
    public Context j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final r7.b f5310k = new r7.b(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final w6.e f5311l = new w6.e(13);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f5312m = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicBoolean f5314o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f5315a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5316b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r7.b f5317c = f5310k;
    public final w6.e d = f5311l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x8.a f5318e = new x8.a(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q8.b f5320g = new q8.b(15);

    public a() {
        ThreadPoolExecutor threadPoolExecutor;
        t8.a aVar = new t8.a(6);
        synchronized (aVar) {
            try {
                if (((ThreadPoolExecutor) aVar.f9424b) == null) {
                    aVar.f9424b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new h(0));
                }
                threadPoolExecutor = (ThreadPoolExecutor) aVar.f9424b;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f9424b = threadPoolExecutor;
        aVar.f9425c = new ArrayDeque();
        aVar.d = new ArrayDeque();
        this.f5319f = aVar;
        this.f5322i = new i(14);
    }

    public static a a() {
        synchronized (f5312m) {
            try {
                if (f5313n == null) {
                    f5313n = new a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f5313n;
    }
}
