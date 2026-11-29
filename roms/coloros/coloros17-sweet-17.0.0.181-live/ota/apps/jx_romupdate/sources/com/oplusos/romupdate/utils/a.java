package com.oplusos.romupdate.utils;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.oplusos.romupdate.UpdateApplication;
import defpackage.eg;
import defpackage.g0;
import defpackage.g8;
import defpackage.ic;
import defpackage.l1;
import defpackage.n2;
import defpackage.nb;
import defpackage.sd;
import defpackage.u1;
import defpackage.ub;
import defpackage.v5;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static Response a(Context context, String str, ArrayList arrayList, String str2) {
        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
        try {
            int i = 0;
            if (Settings.Secure.getInt(context.getContentResolver(), "user_setup_complete", 0) != 1) {
                return null;
            }
            Request.Builder builderPost = new Request.Builder().url(str).post(RequestBody.create(mediaType, str2));
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Pair pair = (Pair) obj;
                    if (!TextUtils.isEmpty((CharSequence) pair.first) && !TextUtils.isEmpty((CharSequence) pair.second)) {
                        builderPost.addHeader((String) pair.first, (String) pair.second);
                    }
                }
            }
            return UpdateApplication.b.newCall(builderPost.build()).execute();
        } catch (Exception unused) {
            nb.b("HttpUtils", "net post error: " + str + ", " + str2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0217  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r6v8, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static String b(Context context, String str, String str2, String str3) {
        Object obj;
        String strC;
        String str4;
        ?? A;
        String str5;
        ic icVar;
        ?? r7 = 0;
        if (str2 == null) {
            nb.a("HttpUtils", "request string is null");
            return null;
        }
        u1 u1Var = v5.a().a;
        ub ubVar = (ub) u1Var.b;
        synchronized (ubVar.c) {
            int i = ubVar.b;
            if (i > 0) {
                int i2 = i - 1;
                Object[] objArr = ubVar.a;
                obj = objArr[i2];
                objArr[i2] = null;
                ubVar.b = i2;
            } else {
                obj = null;
            }
        }
        sd sdVar = (sd) obj;
        if (sdVar == null) {
            int i3 = u1Var.a;
            sdVar = new sd();
            sdVar.g = 60;
            sdVar.a = u1Var;
            g0 g0Var = new g0(6);
            g0Var.b = new n2();
            VarHandle.storeStoreFence();
            sdVar.b = g0Var;
            sdVar.c = new HashMap();
            sdVar.g = i3;
            VarHandle.storeStoreFence();
        }
        sdVar.f = false;
        Handler handler = sdVar.d;
        if (handler != null && (icVar = sdVar.e) != null) {
            handler.removeCallbacks(icVar);
        }
        if (sdVar.d == null) {
            sdVar.d = new Handler(Looper.getMainLooper());
        }
        if (sdVar.e == null) {
            ic icVar2 = new ic(2);
            icVar2.b = sdVar;
            VarHandle.storeStoreFence();
            sdVar.e = icVar2;
        }
        sdVar.d.postDelayed(sdVar.e, sdVar.g * TarArchiveEntry.MILLIS_PER_SECOND);
        try {
            strC = sdVar.c(str2);
        } catch (Exception e) {
            e.printStackTrace();
            strC = null;
        }
        String[] strArr = l1.a;
        String strJ = eg.j(new AesEncryptUtils$JsonRequest(strC, "4"));
        if (strJ == null) {
            nb.a("HttpUtils", " json request is null after encrypt");
            return null;
        }
        eg.f(strJ);
        nb.a("HttpUtils", "link: ".concat(str));
        try {
            try {
                ArrayList arrayList = new ArrayList();
                String str6 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                String strS = g8.s(context);
                StringBuilder sb = new StringBuilder();
                str4 = null;
                try {
                    sb.append(g8.x());
                    sb.append("/");
                    sb.append(Build.VERSION.RELEASE);
                    sb.append("/");
                    sb.append(strS);
                    sb.append("/");
                    sb.append(str6);
                    arrayList.add(Pair.create("user-agent", sb.toString()));
                    arrayList.add(Pair.create("mode", str3));
                    arrayList.add(Pair.create("protectedKey", sdVar.d("TEST_SCENE_1")));
                    nb.a("HttpUtils", "postServer: headers" + arrayList.toString());
                    arrayList.add(Pair.create("deviceId", eg.c(g8.l(context))));
                    A = a(context, str, arrayList, strJ);
                    try {
                        if (A == 0) {
                            nb.a("HttpUtils", "net response is null");
                            if (A != 0) {
                                A.close();
                            }
                            v5.b(sdVar);
                            return null;
                        }
                        nb.a("HttpUtils", "server response code " + A.code());
                        byte[] bArrBytes = A.body().bytes();
                        if (bArrBytes == null || bArrBytes.length == 0) {
                            str5 = null;
                        } else {
                            String str7 = new String(bArrBytes, StandardCharsets.UTF_8);
                            nb.a("HttpUtils", "respon str is: ".concat(str7));
                            String string = new JSONObject(str7).getJSONObject("resps").toString();
                            nb.a("HttpUtils", "respon cipherStr is: " + string);
                            String strB = sdVar.b(string);
                            if (TextUtils.isEmpty(strB)) {
                                nb.a("HttpUtils", "decryptJsonFromServer reslut is null");
                            }
                            str5 = strB;
                        }
                        A.close();
                        v5.b(sdVar);
                        return str5;
                    } catch (Exception e2) {
                        e = e2;
                        nb.b("HttpUtils", "post to server occur, " + str + " and reason:" + e);
                        if (A != 0) {
                            A.close();
                        }
                        v5.b(sdVar);
                        return str4;
                    }
                } catch (Exception e3) {
                    e = e3;
                    A = str4;
                    nb.b("HttpUtils", "post to server occur, " + str + " and reason:" + e);
                    if (A != 0) {
                        A.close();
                    }
                    v5.b(sdVar);
                    return str4;
                } catch (Throwable th) {
                    th = th;
                    r7 = 0;
                    if (r7 != 0) {
                        r7.close();
                    }
                    v5.b(sdVar);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r7 = "postServer: headers";
            }
        } catch (Exception e4) {
            e = e4;
            str4 = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
