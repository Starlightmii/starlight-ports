package kf;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.Result;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10838a;

    static {
        StringBuilder sb2 = new StringBuilder("ro.build.version.");
        Charset UTF_8 = StandardCharsets.UTF_8;
        j.f(UTF_8, "UTF_8");
        sb2.append(new String("oppo".getBytes(), UTF_8));
        sb2.append("rom");
        f10838a = sb2.toString();
    }

    public static final String a(String str, String str2) {
        Object objM48constructorimpl;
        String str3;
        String str4 = null;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("get", (Class[]) Arrays.copyOf(new Class[]{String.class, String.class}, 2)).invoke(cls, Arrays.copyOf(new Object[]{str, str2}, 2));
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            str3 = (String) objInvoke;
            try {
                objM48constructorimpl = Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                th = th;
                str4 = str3;
                objM48constructorimpl = Result.m48constructorimpl(d.a(th));
                str3 = str4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return Result.m51exceptionOrNullimpl(objM48constructorimpl) != null ? str2 : str3;
    }

    public static final boolean b(Context context) {
        boolean zB;
        Object objM48constructorimpl;
        boolean z10 = false;
        if (context != null && Build.VERSION.SDK_INT >= 37) {
            try {
                zB = o8.d.b(context.getContentResolver(), "com.oplus.appcompat.texture_effect.Enable", false);
                try {
                    objM48constructorimpl = Result.m48constructorimpl(n.f10928a);
                } catch (Throwable th) {
                    th = th;
                    objM48constructorimpl = Result.m48constructorimpl(d.a(th));
                }
            } catch (Throwable th2) {
                th = th2;
                zB = false;
            }
            if (Result.m51exceptionOrNullimpl(objM48constructorimpl) == null) {
                z10 = zB;
            } else if (b.f10840b && b.f10839a <= 6) {
                Log.e("Questionnaire_CommonUtils", "getCOUIMaterialEnabled Failure!");
            }
            int i9 = b.f10839a;
            String str = "isCOUIMaterialEnabled: " + z10;
            if (b.f10840b && b.f10839a <= 3) {
                if (str == null || str.length() == 0) {
                    str = "null or empty";
                }
                Log.d("Questionnaire_CommonUtils", str);
            }
        }
        return z10;
    }
}
