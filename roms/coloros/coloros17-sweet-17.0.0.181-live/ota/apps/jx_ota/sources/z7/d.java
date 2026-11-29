package z7;

import android.content.Context;
import androidx.emoji2.text.p;
import com.oplus.account.netrequest.intercepter.AcNetLoggingInterceptor$Level;
import com.oplus.account.netrequest.intercepter.AcNetLoggingInterceptor$LevelBody;
import com.oplus.account.netrequest.intercepter.h;
import com.oplus.account.netrequest.intercepter.i;
import com.oplus.account.netrequest.intercepter.j;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.z;
import retrofit2.m0;
import retrofit2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f13793b;
    public ArrayList c;
    public volatile n0 d;

    public final n0 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.c;
        if (arrayList2 != null && arrayList2.size() > 0) {
            arrayList.addAll(this.c);
        }
        Context context = this.f13792a;
        com.oplus.account.netrequest.intercepter.d dVar = new com.oplus.account.netrequest.intercepter.d(1);
        dVar.f7205b = context;
        j jVar = new j(4);
        new com.oplus.account.netrequest.intercepter.b().f7202a = this.f13792a;
        j jVar2 = new j(6);
        new j(1);
        new com.google.gson.b();
        new j(5);
        j jVar3 = new j(0);
        j jVar4 = new j(2);
        h hVar = new h();
        hVar.f7208a = AcNetLoggingInterceptor$Level.NONE;
        hVar.f7209b = AcNetLoggingInterceptor$LevelBody.ALL;
        AcNetLoggingInterceptor$Level acNetLoggingInterceptor$Level = AcNetLoggingInterceptor$Level.BODY;
        if (acNetLoggingInterceptor$Level == null) {
            throw new NullPointerException("level == null. Use Level.NONE instead.");
        }
        hVar.f7208a = acNetLoggingInterceptor$Level;
        Context context2 = this.f13792a;
        com.oplus.account.netrequest.intercepter.d dVar2 = new com.oplus.account.netrequest.intercepter.d(0);
        dVar2.f7205b = context2;
        Context context3 = this.f13792a;
        com.oplus.account.netrequest.intercepter.d dVar3 = new com.oplus.account.netrequest.intercepter.d(2);
        dVar3.f7205b = context3;
        i iVar = new i();
        j jVar5 = new j(3);
        arrayList.add(dVar);
        arrayList.add(jVar);
        arrayList.add(jVar2);
        arrayList.add(jVar3);
        arrayList.add(jVar4);
        arrayList.add(hVar);
        arrayList.add(dVar2);
        arrayList.add(dVar3);
        arrayList.add(iVar);
        arrayList.add(jVar5);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        p pVar = this.f13793b;
        int i9 = pVar != null ? pVar.f1572a : 20;
        int i10 = pVar != null ? pVar.f1573b : 20;
        int i11 = pVar != null ? pVar.c : 20;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(i9, timeUnit);
        builder.writeTimeout(i10, timeUnit);
        builder.readTimeout(i11, timeUnit);
        try {
            TrustManager[] trustManagerArr = {new b()};
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            builder.sslSocketFactory(sSLContext.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                builder.addInterceptor((z) it.next());
            }
            OkHttpClient okHttpClientBuild = builder.build();
            m0 m0Var = new m0();
            com.google.gson.c cVar = new com.google.gson.c();
            cVar.f6951j = false;
            com.google.gson.b bVarA = cVar.a();
            bh.a aVar = new bh.a();
            aVar.f2689b = bVarA;
            m0Var.a(aVar);
            m0Var.b((String) this.f13793b.f1575f);
            Objects.requireNonNull(okHttpClientBuild, "client == null");
            m0Var.f12883b = okHttpClientBuild;
            return m0Var.c();
        } catch (KeyManagementException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }
}
