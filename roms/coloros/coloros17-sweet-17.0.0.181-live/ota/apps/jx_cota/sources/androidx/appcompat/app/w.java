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
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f427a = new u(new v());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f428b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f429c = null;
    public static boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l.c f430e = new l.c(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f431f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f432g = null;

    public static boolean b(Context context) {
        if (f429c == null) {
            try {
                int i7 = AppLocalesMetadataHolderService.f283a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), r0.a() | 128).metaData;
                if (bundle != null) {
                    f429c = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f429c = Boolean.FALSE;
            }
        }
        return f429c.booleanValue();
    }

    public static void e(l0 l0Var) {
        synchronized (f431f) {
            try {
                Iterator it = f430e.iterator();
                while (true) {
                    l.g gVar = (l.g) it;
                    if (gVar.hasNext()) {
                        w wVar = (w) ((WeakReference) gVar.next()).get();
                        if (wVar == l0Var || wVar == null) {
                            gVar.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void c();

    public abstract void d();

    public abstract boolean f(int i7);

    public abstract void g(int i7);

    public abstract void h(View view);

    public abstract void i(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void j(CharSequence charSequence);
}
