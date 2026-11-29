package com.oplus.ota.enterprise.download;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Base64;
import android.view.View;
import f8.i;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.j;
import n8.l;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.v;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile b f8016g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8018b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8020f;

    public void a(String name, String value) {
        j.g(name, "name");
        j.g(value, "value");
        ((sc.c) this.d).b(name, value);
    }

    public f0 b() {
        Map mapUnmodifiableMap;
        x xVar = (x) this.f8018b;
        if (xVar == null) {
            throw new IllegalStateException("url == null");
        }
        String str = (String) this.c;
        v vVarE = ((sc.c) this.d).e();
        i0 i0Var = (i0) this.f8019e;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8020f;
        byte[] bArr = cg.b.f2947a;
        j.g(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = kotlin.collections.x.n0();
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            j.f(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new f0(xVar, str, vVarE, i0Var, mapUnmodifiableMap);
    }

    public void c(String name, String value) {
        j.g(name, "name");
        j.g(value, "value");
        ((sc.c) this.d).y(name, value);
    }

    public void d(String method, i0 i0Var) {
        j.g(method, "method");
        if (method.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (i0Var == null) {
            if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                throw new IllegalArgumentException(dc.a.u("method ", method, " must have a request body.").toString());
            }
        } else if (!re.c.O(method)) {
            throw new IllegalArgumentException(dc.a.u("method ", method, " must not have a request body.").toString());
        }
        this.c = method;
        this.f8019e = i0Var;
    }

    public void e(i0 body) {
        j.g(body, "body");
        d("POST", body);
    }

    public void f() {
        aa.e eVar = (aa.e) this.f8019e;
        if (eVar != null) {
            eVar.removeCallbacksAndMessages(null);
            this.f8019e = null;
        }
        View view = (View) this.f8018b;
        if (view != null) {
            view.setOnTouchListener(null);
            ((View) this.f8018b).removeCallbacks((Runnable) this.c);
            this.f8018b = null;
        }
        this.c = null;
        this.f8020f = null;
    }

    public void g(String name) {
        j.g(name, "name");
        ((sc.c) this.d).x(name);
    }

    public void h(EnterpriseDownloadInfo enterpriseDownloadInfo) {
        if (((IEnterpriseDownloadStub) this.c) == null) {
            this.f8019e = enterpriseDownloadInfo;
            l.c("EnterpriseDownloadManager", "Download Service is not connected! please waited!");
            return;
        }
        try {
            l.c("EnterpriseDownloadManager", "manual download start!");
            ((IEnterpriseDownloadStub) this.c).start(enterpriseDownloadInfo);
        } catch (RemoteException e3) {
            l.d("EnterpriseDownloadManager", "" + e3);
        }
    }

    public void i(Class type, Object obj) {
        j.g(type, "type");
        if (obj == null) {
            ((LinkedHashMap) this.f8020f).remove(type);
            return;
        }
        if (((LinkedHashMap) this.f8020f).isEmpty()) {
            this.f8020f = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8020f;
        Object objCast = type.cast(obj);
        j.d(objCast);
        linkedHashMap.put(type, objCast);
    }

    public void j(String url) {
        j.g(url, "url");
        if (kotlin.text.v.U(url, "ws:", true)) {
            String strSubstring = url.substring(3);
            j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            url = "http:".concat(strSubstring);
        } else if (kotlin.text.v.U(url, "wss:", true)) {
            String strSubstring2 = url.substring(4);
            j.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
            url = "https:".concat(strSubstring2);
        }
        j.g(url, "<this>");
        w wVar = new w();
        wVar.e(null, url);
        this.f8018b = wVar.a();
    }

    public String toString() {
        switch (this.f8017a) {
            case 6:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("FontRequest {mProviderAuthority: " + ((String) this.f8018b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.d) + ", mCertificates:");
                int i9 = 0;
                while (true) {
                    List list = (List) this.f8019e;
                    if (i9 >= list.size()) {
                        sb2.append("}mCertificatesArray: 0");
                        return sb2.toString();
                    }
                    sb2.append(" [");
                    List list2 = (List) list.get(i9);
                    for (int i10 = 0; i10 < list2.size(); i10++) {
                        sb2.append(" \"");
                        sb2.append(Base64.encodeToString((byte[]) list2.get(i10), 0));
                        sb2.append("\"");
                    }
                    sb2.append(" ]");
                    i9++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b(boolean z10) {
        this.f8017a = 3;
    }

    public b(String str, String str2, String str3, String str4, String str5) {
        this.f8017a = 5;
        this.f8018b = str;
        this.c = str2;
        this.d = str3;
        this.f8019e = str4;
        this.f8020f = str5;
    }

    public b(View view, Runnable runnable) {
        this.f8017a = 4;
        this.f8018b = view;
        this.c = runnable;
        this.f8019e = new aa.e(this, Looper.getMainLooper(), 13);
        this.d = new w9.a(((View) this.f8018b).getContext(), new u2.b(this));
        ((View) this.f8018b).setOnTouchListener(new c2.c(this, 3));
    }

    public b(Drawable.Callback callback) {
        this.f8017a = 2;
        this.f8018b = new i(0);
        this.c = new HashMap();
        this.d = new HashMap();
        this.f8020f = ".ttf";
        if (!(callback instanceof View)) {
            l8.c.b("EffectiveAnimationDrawable must be inside of a view for images to work.");
            this.f8019e = null;
        } else {
            this.f8019e = ((View) callback).getContext().getAssets();
        }
    }

    public b(String str, String str2, String str3, List list) {
        this.f8017a = 6;
        str.getClass();
        this.f8018b = str;
        str2.getClass();
        this.c = str2;
        this.d = str3;
        list.getClass();
        this.f8019e = list;
        this.f8020f = androidx.view.e.m(str, "-", str2, "-", str3);
    }

    public b() {
        this.f8017a = 3;
        this.f8020f = new LinkedHashMap();
        this.c = "GET";
        this.d = new sc.c();
    }
}
