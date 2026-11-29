package o9;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f7598a = new HashMap();

    public static String a(Context context) {
        Application application = (Application) context.getApplicationContext();
        HashMap map = f7598a;
        String str = (String) map.get(application);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            String strValueOf = String.valueOf(context.getPackageManager().getApplicationInfo(b(context), 128).metaData.get("AppCode"));
            if (TextUtils.isEmpty(strValueOf)) {
                Log.e("OplusTrack-ApkInfoUtil", "AppCode not set. please read the document of OplusTrack SDK.");
                return strValueOf;
            }
            map.put(application, strValueOf);
            return strValueOf;
        } catch (Exception e10) {
            Log.e("OplusTrack-ApkInfoUtil", e10.toString());
            e10.printStackTrace();
            return null;
        }
    }

    public static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e10) {
            Log.e(okio.a.k("OplusTrack-", "ApkInfoUtil"), e10.toString());
            return "0";
        }
    }
}
