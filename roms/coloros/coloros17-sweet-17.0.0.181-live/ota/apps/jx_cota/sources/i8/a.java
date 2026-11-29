package i8;

import android.content.Context;
import android.os.Process;
import ka.i;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;
import r8.g0;
import s1.e;
import w9.h;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final e a(Context context, String str, String str2) {
        e eVar = new e();
        eVar.put("guidSha256", r8.a.J(context));
        eVar.put("registerId", str);
        eVar.put("status", str2);
        eVar.put("userId", Integer.valueOf(Process.myUid() / BZip2Constants.BASEBLOCKSIZE));
        eVar.put("createTime", Long.valueOf(System.currentTimeMillis()));
        g0.a("PushRequestBuilder", "body=" + eVar);
        return eVar;
    }

    public static final Request b(Context context, String str, String str2, String str3) {
        Object objA;
        i.e(str2, "registerId");
        Request requestBuild = null;
        try {
            requestBuild = new Request.Builder().url(str).post(RequestBody.Companion.create(a(context, str2, str3).a(), MediaType.Companion.parse("application/json; charset=utf-8"))).build();
            objA = k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = h.a(objA);
        if (thA != null) {
            g0.a("PushRequestBuilder", "build error: " + thA.getMessage());
        }
        return requestBuild;
    }
}
