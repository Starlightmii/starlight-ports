package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.manager.o;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import z2.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile b f2894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f2895i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a3.b f2896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b3.e f2897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f2898c;
    public final a3.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.manager.h f2899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w6.e f2900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2901g = new ArrayList();

    public b(Context context, n nVar, b3.e eVar, a3.b bVar, a3.g gVar, com.bumptech.glide.manager.h hVar, w6.e eVar2, r2.b bVar2, l.b bVar3, List list, ArrayList arrayList, z7.d dVar, r7.b bVar4) {
        this.f2896a = bVar;
        this.d = gVar;
        this.f2897b = eVar;
        this.f2899e = hVar;
        this.f2900f = eVar2;
        this.f2898c = new e(context, gVar, new o(this, arrayList, dVar), new r2.b(22), bVar2, bVar3, list, nVar, bVar4);
    }

    public static b a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f2894h == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            } catch (InvocationTargetException e13) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e13);
            }
            synchronized (b.class) {
                if (f2894h == null) {
                    if (f2895i) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f2895i = true;
                    try {
                        b(context, generatedAppGlideModule);
                        f2895i = false;
                    } catch (Throwable th) {
                        f2895i = false;
                        throw th;
                    }
                }
            }
        }
        return f2894h;
    }

    public static void b(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        l.b bVar = new l.b();
        n1.d dVar = new n1.d(4);
        r2.b bVar2 = new r2.b(9);
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        androidx.appcompat.app.b.j(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
        } catch (PackageManager.NameNotFoundException e10) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e10);
            }
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            new HashSet();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            throw okio.a.e(it3);
        }
        c3.b bVar3 = new c3.b();
        if (c3.e.f2674c == 0) {
            c3.e.f2674c = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i7 = c3.e.f2674c;
        if (TextUtils.isEmpty("source")) {
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c3.e eVar = new c3.e(new ThreadPoolExecutor(i7, i7, 0L, timeUnit, new PriorityBlockingQueue(), new c3.c(bVar3, "source", false)));
        c3.b bVar4 = new c3.b();
        if (TextUtils.isEmpty("disk-cache")) {
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
        }
        c3.e eVar2 = new c3.e(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new c3.c(bVar4, "disk-cache", true)));
        if (c3.e.f2674c == 0) {
            c3.e.f2674c = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i10 = c3.e.f2674c >= 4 ? 2 : 1;
        c3.b bVar5 = new c3.b();
        if (TextUtils.isEmpty("animation")) {
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
        }
        c3.e eVar3 = new c3.e(new ThreadPoolExecutor(i10, i10, 0L, timeUnit, new PriorityBlockingQueue(), new c3.c(bVar5, "animation", true)));
        b3.g gVar = new b3.g(new b3.f(applicationContext));
        w6.e eVar4 = new w6.e(10);
        int i11 = gVar.f2534a;
        a3.b hVar = i11 > 0 ? new a3.h(i11) : new w6.e(1);
        a3.g gVar2 = new a3.g(gVar.f2536c);
        b3.e eVar5 = new b3.e(gVar.f2535b);
        n nVar = new n(eVar5, new r7.c(applicationContext), eVar2, eVar, new c3.e(new ThreadPoolExecutor(0, Integer.MAX_VALUE, c3.e.f2673b, timeUnit, new SynchronousQueue(), new c3.c(new c3.b(), "source-unlimited", false))), eVar3);
        List list2 = Collections.EMPTY_LIST;
        r7.b bVar6 = new r7.b();
        bVar6.f8510a = Collections.unmodifiableMap(new HashMap((HashMap) dVar.f7224b));
        b bVar7 = new b(applicationContext, nVar, eVar5, hVar, gVar2, new com.bumptech.glide.manager.h(), eVar4, bVar2, bVar, list2, arrayList, generatedAppGlideModule, bVar6);
        applicationContext.registerComponentCallbacks(bVar7);
        f2894h = bVar7;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        s3.o.a();
        this.f2897b.e(0L);
        this.f2896a.p();
        a3.g gVar = this.d;
        synchronized (gVar) {
            gVar.b(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        long j;
        s3.o.a();
        synchronized (this.f2901g) {
            try {
                ArrayList arrayList = this.f2901g;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((l) obj).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        b3.e eVar = this.f2897b;
        eVar.getClass();
        if (i7 >= 40) {
            eVar.e(0L);
        } else if (i7 >= 20 || i7 == 15) {
            synchronized (eVar) {
                j = eVar.f8872b;
            }
            eVar.e(j / 2);
        }
        this.f2896a.l(i7);
        a3.g gVar = this.d;
        synchronized (gVar) {
            try {
                if (i7 >= 40) {
                    synchronized (gVar) {
                        gVar.b(0);
                    }
                } else if (i7 >= 20 || i7 == 15) {
                    gVar.b(gVar.f35e / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
