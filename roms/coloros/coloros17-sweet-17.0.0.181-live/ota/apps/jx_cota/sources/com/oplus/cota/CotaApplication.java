package com.oplus.cota;

import a8.d;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.e;
import androidx.lifecycle.u;
import b8.c;
import com.bumptech.glide.manager.m;
import com.heytap.mcssdk.PushService;
import com.oplus.os.OplusBuild;
import j9.b;
import java.util.HashMap;
import ka.i;
import okhttp3.OkHttpClient;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;
import r8.g0;
import r8.h0;
import r8.m0;
import r8.n0;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public class CotaApplication extends Application {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Context f5245c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile OkHttpClient f5246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5247b = new a(this);

    public static Context a() {
        return f5245c;
    }

    public final OkHttpClient b() {
        if (this.f5246a == null) {
            synchronized (this) {
                try {
                    if (this.f5246a == null && ((UserManager) n0.f(f5245c).f8585a).isUserUnlocked()) {
                        this.f5246a = new OkHttpClient();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5246a;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g0.a("CotaApplication", "onConfigurationChanged");
        m0 m0VarC = m0.c();
        Context context = f5245c;
        if (context == null) {
            m0VarC.getClass();
            return;
        }
        m0VarC.getClass();
        int i7 = context.getResources().getConfiguration().uiMode & 48;
        int i10 = m0VarC.f8580a;
        if (i10 != -1 && i10 != i7) {
            g0.a("ThemeChangeHelper", "Theme changed from " + m0VarC.f8580a + " to " + i7);
            ((Handler) m0VarC.f8581b).post(new c(1));
        }
        m0VarC.f8580a = i7;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    @Override // android.app.Application
    public final void onCreate() {
        b bVar;
        PackageManager packageManager;
        PackageManager packageManager2;
        super.onCreate();
        f5245c = getApplicationContext();
        int i7 = 2;
        if (Process.myUid() / BZip2Constants.BASEBLOCKSIZE != 0) {
            g0.a("CotaApplication", "running not in primary user, stop: " + Process.myUid());
            Context context = f5245c;
            if (context == null || (packageManager2 = context.getPackageManager()) == null) {
                return;
            }
            g0.a("CommonUtil", "disable self");
            packageManager2.setApplicationEnabledSetting(context.getPackageName(), 2, 0);
            return;
        }
        if (TextUtils.isEmpty(r8.a.Z(f5245c)) && TextUtils.isEmpty(r8.a.W(f5245c))) {
            g0.a("CotaApplication", "no config cota or rsa url, return");
            Context context2 = f5245c;
            if (context2 == null || (packageManager = context2.getPackageManager()) == null) {
                return;
            }
            g0.a("CommonUtil", "disable self");
            packageManager.setApplicationEnabledSetting(context2.getPackageName(), 2, 0);
            return;
        }
        boolean z10 = g0.f8555a;
        t8.a aVarM = t8.a.m();
        aVarM.f9424b = this;
        ((ConnectivityManager) getSystemService("connectivity")).registerDefaultNetworkCallback((m) aVarM.d);
        if (f.d()) {
            f.e(this);
            androidx.lifecycle.g0.f1692h.f1697f.a(new e() { // from class: com.oplus.cota.CotaApplication.2
                @Override // androidx.lifecycle.e
                public final void onStart(u uVar) {
                    boolean z11 = f.f9588a;
                    f.e(CotaApplication.this);
                }

                @Override // androidx.lifecycle.e
                public final void onStop(u uVar) {
                    Context context3;
                    boolean z11 = f.f9588a;
                    Context context4 = f.f9596k;
                    if (context4 != null) {
                        context4.getContentResolver().unregisterContentObserver(f.f9593g);
                        context4.getContentResolver().unregisterContentObserver(f.f9592f);
                        f.f9598m &= -4;
                    }
                    int i10 = f.f9598m;
                    if ((i10 & 3) != 0 || (i10 & 768) == 0 || (context3 = f.f9596k) == null) {
                        return;
                    }
                    context3.getContentResolver().unregisterContentObserver(f.f9594h);
                    context3.getContentResolver().unregisterContentObserver(f.f9595i);
                    f.f9598m &= -769;
                    f.f9596k = null;
                }
            });
        }
        z7.e eVarK = z7.e.k();
        d dVar = new d(this, i7);
        eVarK.getClass();
        z7.e.a(dVar);
        g0.a("CotaApplication", "init ok,isUserUnlocked:" + ((UserManager) n0.f(f5245c).f8585a).isUserUnlocked());
        g0.a("CotaApplication", "SDK VERSION: " + OplusBuild.VERSION.SDK_VERSION + ";SDK SUB VERSION: " + OplusBuild.VERSION.SDK_SUB_VERSION);
        Context context3 = f5245c;
        n9.d dVar2 = j9.c.f6466a;
        String strA = o9.a.a(context3);
        Context applicationContext = context3.getApplicationContext();
        if (applicationContext != null) {
            l9.b bVar2 = l9.a.f7066a;
            Application application = (Application) applicationContext;
            synchronized (bVar2) {
                if (!bVar2.f7068b) {
                    application.registerActivityLifecycleCallbacks(bVar2);
                    bVar2.f7068b = true;
                }
            }
        }
        if (TextUtils.isEmpty(strA)) {
            Log.w("OplusTrack-OplusTrack", "AppCode is empty.");
        }
        o9.a.f7598a.put((Application) context3.getApplicationContext(), strA);
        HashMap map = b.f6463c;
        synchronized (b.class) {
            synchronized (b.class) {
                bVar = (b) b.f6463c.get(strA);
            }
            if (((UserManager) n0.f(f5245c).f8585a).isUserUnlocked()) {
                w6.e.A(f5245c);
                r8.a.b1(f5245c);
            } else {
                w6.e.A(f5245c.createDeviceProtectedStorageContext());
            }
            Context context4 = f5245c;
            h8.a aVar = h8.b.f6274a;
            i.e(context4, "context");
            PushService.getInstance().init(context4, false);
            if (h0.g() || r8.a.O0(f5245c)) {
            }
            r8.a.x1(f5245c, 1);
            return;
        }
        if (bVar == null) {
            b.f6463c.put(strA, new b(context3));
        }
        if (((UserManager) n0.f(f5245c).f8585a).isUserUnlocked()) {
            w6.e.A(f5245c);
            r8.a.b1(f5245c);
        } else {
            w6.e.A(f5245c.createDeviceProtectedStorageContext());
        }
        Context context5 = f5245c;
        h8.a aVar2 = h8.b.f6274a;
        i.e(context5, "context");
        PushService.getInstance().init(context5, false);
        if (h0.g()) {
        }
    }
}
