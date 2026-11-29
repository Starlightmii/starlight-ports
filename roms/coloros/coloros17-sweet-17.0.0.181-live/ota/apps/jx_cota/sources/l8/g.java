package l8;

import android.content.Context;
import android.os.Bundle;
import android.os.OplusUsageManager;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.querysn.QuerySnService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import ka.i;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import r8.g0;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuerySnService f7064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f7065b;

    public g(QuerySnService querySnService, Bundle bundle) {
        this.f7064a = querySnService;
        this.f7065b = bundle;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String strString;
        int i7;
        Request requestBuild;
        Response responseExecute;
        QuerySnService querySnService = this.f7064a;
        Context applicationContext = querySnService.getApplicationContext();
        i.d(applicationContext, "getApplicationContext(...)");
        String strConcat = r8.a.Z(querySnService.getApplicationContext()).concat("/deviceDetection/verifyComponent");
        i.d(strConcat, "getQuerySnUrl(...)");
        Bundle bundle = this.f7065b;
        c cVar = new c();
        cVar.f7056a = applicationContext;
        cVar.f7057b = bundle;
        cVar.f7058c = strConcat;
        g0.a("QuerySerialNumber", "QuerySerialNumber.startQuerySn()");
        cVar.d = System.currentTimeMillis();
        g0.a("QuerySerialNumber", "QuerySerialNumber.buildRequest()");
        g0.a("QuerySerialNumber", "QuerySerialNumber.buildRequestBody()");
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = bundle.keySet();
        int size = setKeySet.size();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            int i10 = 1;
            strString = null;
            i7 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            i.b(str);
            if (sa.e.L(str, "screen")) {
                i10 = 0;
            } else if (!sa.e.L(str, "battery")) {
                if (sa.e.L(str, "camera")) {
                    i10 = 2;
                } else {
                    size--;
                }
            }
            String string = bundle.getString(str);
            arrayList.add(new m8.a(Integer.valueOf(i10), string, str));
            if (string != null) {
                Pattern patternCompile = Pattern.compile(".");
                i.d(patternCompile, "compile(...)");
                strString = patternCompile.matcher(string).replaceAll("*");
                i.d(strString, "replaceAll(...)");
            }
            g0.a("QuerySerialNumber", "type:" + i10 + ";sn:" + strString + ";desc:" + str);
        }
        g0.a("QuerySerialNumber", "componentNum:" + size);
        Object objValueOf = Integer.valueOf(size);
        s1.e eVar = new s1.e();
        eVar.put("componentNum", objValueOf);
        s1.b bVar = new s1.b();
        int size2 = arrayList.size();
        while (i7 < size2) {
            Object obj = arrayList.get(i7);
            i7++;
            m8.a aVar = (m8.a) obj;
            s1.e eVar2 = new s1.e();
            eVar2.put(com.heytap.mcssdk.constant.b.f5034b, aVar.f7161a);
            eVar2.put("sn", aVar.f7162b);
            eVar2.put("desc", aVar.f7163c);
            bVar.add(eVar2);
        }
        eVar.put("components", bVar);
        try {
            MediaType mediaType = MediaType.Companion.get("application/json; charset=utf-8");
            y yVarG = y.g(applicationContext);
            String strA = eVar.a();
            yVarG.getClass();
            String strB = y.b(strA);
            g0.a("QuerySerialNumber", "encrypted QuerySnBody:" + strB);
            RequestBody.Companion companion = RequestBody.Companion;
            i.b(strB);
            RequestBody requestBodyCreate = companion.create(mediaType, strB);
            Request.Builder builder = new Request.Builder();
            for (Map.Entry entry : cVar.a().entrySet()) {
                Object key = entry.getKey();
                i.d(key, "<get-key>(...)");
                Object value = entry.getValue();
                i.d(value, "<get-value>(...)");
                builder.addHeader((String) key, (String) value);
                g0.a("QuerySerialNumber", ((String) entry.getKey()) + ':' + ((String) entry.getValue()));
            }
            requestBuild = builder.url(cVar.f7058c).post(requestBodyCreate).build();
        } catch (Exception e10) {
            z2.i.a(e10, new StringBuilder(" buildRequest Exception:"), "QuerySerialNumber");
            requestBuild = null;
        }
        if (requestBuild == null) {
            g0.b("QuerySerialNumber", "request is null");
            ra.i.f8717f = true;
            return;
        }
        try {
            Context applicationContext2 = applicationContext.getApplicationContext();
            i.c(applicationContext2, "null cannot be cast to non-null type com.oplus.cota.CotaApplication");
            OkHttpClient okHttpClientB = ((CotaApplication) applicationContext2).b();
            if (okHttpClientB == null) {
                g0.b("QuerySerialNumber", "okHttpClient is null");
                ra.i.f8717f = true;
                return;
            }
            responseExecute = okHttpClientB.newCall(requestBuild).execute();
            if (responseExecute == null) {
                g0.b("QuerySerialNumber", " response is null");
                c.b();
                return;
            }
            int iCode = responseExecute.code();
            g0.d("QuerySerialNumber", "https response code is:" + iCode);
            if (iCode == 200) {
                g0.a("QuerySerialNumber", "QuerySerialNumber.acquireSnQueryResult()");
                try {
                    ResponseBody responseBodyBody = responseExecute.body();
                    strString = responseBodyBody != null ? responseBodyBody.string() : null;
                    g0.a("QuerySerialNumber", "dataFromServer:" + strString);
                    s1.e eVarF = s1.a.f(strString);
                    int iK = eVarF.k(com.heytap.mcssdk.constant.b.f5054x);
                    if (iK == -1) {
                        c.b();
                    } else if (iK == 0) {
                        s1.e eVarM = eVarF.m("data");
                        String strN = eVarM.n("cipher");
                        String strN2 = eVarM.n("iv");
                        n8.b bVar2 = new n8.b();
                        bVar2.f7344a = strN;
                        bVar2.f7345b = strN2;
                        Integer numValueOf = Integer.valueOf(iK);
                        String strN3 = eVarF.n(com.heytap.mcssdk.constant.b.f5033a);
                        String strN4 = eVarF.n("traceId");
                        n8.c cVar2 = new n8.c();
                        cVar2.f7346a = numValueOf;
                        cVar2.f7347b = strN3;
                        cVar2.f7348c = bVar2;
                        cVar2.d = strN4;
                        cVar.c(cVar2);
                    } else if (iK != 1000) {
                        g0.b("QuerySerialNumber", "code invalid");
                        c.b();
                    } else {
                        g0.a("QuerySerialNumber", "QuerySerialNumber.handleUnsupportedProjectResult()");
                        if (!ra.i.f8717f) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("result", -4);
                            OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle2);
                            ra.i.f8717f = true;
                        }
                    }
                } catch (Exception e11) {
                    ra.i.f8717f = true;
                    z2.i.a(e11, new StringBuilder("acquireSnQueryResult Exception:"), "QuerySerialNumber");
                }
                g0.a("QuerySerialNumber", "totalQueryTime:" + (System.currentTimeMillis() - cVar.d) + "ms");
            } else {
                c.b();
            }
            try {
                responseExecute.close();
            } catch (Exception e12) {
                z2.i.a(e12, new StringBuilder("response close exception:"), "QuerySerialNumber");
            }
            g0.a("QuerySerialNumber", "---------- end of QuerySerialNumber ----------");
        } catch (IOException e13) {
            g0.b("QuerySerialNumber", "get response exception：" + e13.getMessage());
            ra.i.f8717f = true;
            responseExecute = null;
        }
    }
}
