package com.oplus.account.netrequest.intercepter;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import com.oplus.account.netrequest.service.AcInnerRequestService;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.y;
import retrofit2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArrayList f7201b = new CopyOnWriteArrayList();
    public static volatile AtomicBoolean c = new AtomicBoolean(false);
    public static volatile AtomicBoolean d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f7202a;

    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        long jElapsedRealtime;
        eg.f fVar = (eg.f) yVar;
        f0 f0Var = fVar.f8760e;
        if (isIgnoreIntercept(f0Var)) {
            e9.a.G("AcIntercept.Init", "ignore intercept!");
            return fVar.b(f0Var);
        }
        boolean z10 = true;
        if (!c.compareAndSet(false, true)) {
            try {
                e9.a.G("AcIntercept.Init", Thread.currentThread() + " prepare to wait");
                CountDownLatch countDownLatch = new CountDownLatch(1);
                f7201b.add(new a(countDownLatch));
                countDownLatch.await(20L, TimeUnit.SECONDS);
            } catch (InterruptedException e3) {
                e9.a.k("AcIntercept.Init", Thread.currentThread() + "get interrupted exception: " + e3.getMessage());
                e3.printStackTrace();
                Thread.currentThread().interrupt();
            }
            e9.a.G("AcIntercept.Init", Thread.currentThread() + " other request, after await, wait size:" + f7201b.size() + ", isGetHostConfigSuccess:" + d.get());
            if (d.get()) {
                e9.a.G("AcIntercept.Init", Thread.currentThread() + ", other request retry same request");
            } else {
                e9.a.G("AcIntercept.Init", Thread.currentThread() + ", other request get host config failed, not retry");
            }
            return fVar.b(f0Var);
        }
        e9.a.G("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigRequesting:" + c.get());
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(f0Var.d().f12252a);
        sb2.append(f0Var.f12102a.d);
        String string = sb2.toString();
        n9.b bVar = z7.a.f13790a;
        Context context = this.f7202a;
        if (!((ConcurrentHashMap) bVar.f11894a).containsKey(string)) {
            long j2 = ((SharedPreferences) a8.d.p(context).f167b).getLong("key_last_fetch_config_time", 0L);
            long j3 = ((SharedPreferences) a8.d.p(context).f167b).getLong("key_refresh_config_interval", 0L);
            synchronized (j.class) {
                if (j.f7213e) {
                    jElapsedRealtime = j.c + SystemClock.elapsedRealtime();
                } else {
                    e9.a.G("AcIntercept.TimeSync", "CloudTimeSyncInterceptor return localTime");
                    jElapsedRealtime = System.currentTimeMillis();
                }
            }
            long j4 = jElapsedRealtime - j2;
            if (j4 <= 0 || j4 > j3) {
                z7.d dVar = z7.c.f13791a;
                n0 n0VarA = dVar.d;
                if (n0VarA == null) {
                    synchronized (dVar) {
                        if (n0VarA == null) {
                            try {
                                n0VarA = dVar.a();
                                dVar.d = n0VarA;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                try {
                    retrofit2.k0 k0VarExecute = ((AcInnerRequestService) n0VarA.b(AcInnerRequestService.class)).requestInitHostConfig().execute();
                    if (200 == k0VarExecute.f12874a.b() && k0VarExecute.f12875b != null) {
                        throw new ClassCastException();
                    }
                } catch (Exception e10) {
                    Log.e("AcHostConfigMgr", e10.getMessage());
                }
                z10 = false;
            } else {
                a8.d dVarP = a8.d.p(context);
                dVarP.getClass();
                ((ConcurrentHashMap) bVar.f11894a).put(string, x7.c.a(((SharedPreferences) dVarP.f167b).getString("key_host_config" + string, "")));
                bVar.c = ((SharedPreferences) a8.d.p(context).f167b).getString("key_user_region", "");
            }
        }
        c.set(false);
        d.set(z10);
        e9.a.G("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigSuccess:" + d.get());
        boolean z11 = d.get();
        try {
            Iterator it = f7201b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(z11);
            }
        } catch (Throwable th2) {
            e9.a.k("AcIntercept.Init", Thread.currentThread() + " triggerRefreshListener exception " + th2.getMessage());
        }
        return fVar.b(f0Var);
    }
}
