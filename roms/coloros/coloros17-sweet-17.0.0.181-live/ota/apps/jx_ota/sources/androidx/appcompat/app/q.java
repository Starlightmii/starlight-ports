package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f493a = new m0(new n0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f494b = -100;
    public static Boolean c = null;
    public static boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k.c f495e = new k.c(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f496f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f497g = null;

    public static boolean c(Context context) {
        if (c == null) {
            try {
                int i9 = AppLocalesMetadataHolderService.f375a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), k0.a() | 128).metaData;
                if (bundle != null) {
                    c = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                c = Boolean.FALSE;
            }
        }
        return c.booleanValue();
    }

    public static void f(f0 f0Var) {
        synchronized (f496f) {
            try {
                Iterator it = f495e.iterator();
                while (true) {
                    k.f fVar = (k.f) it;
                    if (fVar.hasNext()) {
                        q qVar = (q) ((WeakReference) fVar.next()).get();
                        if (qVar == f0Var || qVar == null) {
                            fVar.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i9);

    public abstract void h(int i9);

    public abstract void i(View view);

    public abstract void j(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void k(CharSequence charSequence);
}
