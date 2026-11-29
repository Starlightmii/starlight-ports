package ve;

import androidx.core.view.z;
import androidx.view.e;
import com.accountservice.v;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.app.AppEnv;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor$Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.OkHttpClient;
import retrofit2.m0;
import retrofit2.n0;
import se.d;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f13458b;
    public final v c;
    public n0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OkHttpClient f13459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AtomicInteger f13460f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f13461g;

    public b(a aVar) {
        this.f13457a = aVar.f13455a;
        this.f13458b = aVar.f13456b;
        this.c = aVar.c;
        this.f13461g = aVar.d;
    }

    public final n0 a() {
        if (this.d == null) {
            com.google.gson.b bVarA = new com.google.gson.c().a();
            m0 m0Var = new m0();
            m0Var.a(new bh.a(bVarA));
            m0Var.b(this.f13457a);
            if (this.f13459e == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builder.connectTimeout(5L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
                if (this.f13460f == null) {
                    this.f13460f = new AtomicInteger(0);
                }
                ArrayList arrayList = this.f13461g;
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    throw e.e(it);
                }
                LinkedList linkedList = this.f13458b;
                int andIncrement = this.f13460f.getAndIncrement();
                v vVar = this.c;
                linkedList.add(andIncrement, new d(ke.a.f10835a, vVar == null ? new te.a(25) : vVar, 1));
                linkedList.add(this.f13460f.getAndIncrement(), new se.b(0));
                linkedList.add(this.f13460f.getAndIncrement(), new se.b(1));
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw e.e(it2);
                }
                int andIncrement2 = this.f13460f.getAndIncrement();
                se.c cVar = new se.c(new z(15));
                AppConfig appConfig = ke.a.f10836b;
                if (appConfig == null || appConfig.getAppEnv() == AppEnv.RELEASE) {
                    CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level = CloudLoggingInterceptor$Level.BASIC;
                    if (cloudLoggingInterceptor$Level == null) {
                        throw new NullPointerException("level == null. Use Level.NONE instead.");
                    }
                    cVar.f13081b = cloudLoggingInterceptor$Level;
                } else {
                    CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level2 = CloudLoggingInterceptor$Level.BODY;
                    if (cloudLoggingInterceptor$Level2 == null) {
                        throw new NullPointerException("level == null. Use Level.NONE instead.");
                    }
                    cVar.f13081b = cloudLoggingInterceptor$Level2;
                }
                linkedList.add(andIncrement2, cVar);
                linkedList.add(this.f13460f.getAndIncrement(), new c(vVar));
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw e.e(it3);
                }
                if (!linkedList.isEmpty()) {
                    Iterator it4 = linkedList.iterator();
                    while (it4.hasNext()) {
                        builder.addInterceptor((okhttp3.z) it4.next());
                    }
                }
                this.f13459e = builder.build();
            }
            OkHttpClient okHttpClient = this.f13459e;
            Objects.requireNonNull(okHttpClient, "client == null");
            m0Var.f12883b = okHttpClient;
            this.d = m0Var.c();
        }
        return this.d;
    }
}
