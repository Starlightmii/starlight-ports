package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class nb {
    public static boolean a = j5.b;

    public static void a(String str, String str2) {
        if (a) {
            Log.d("RUSApplication", str + ":" + str2);
        }
    }

    public static void b(String str, String str2) {
        if (a) {
            Log.e("RUSApplication", str + ":" + str2);
        }
    }

    public static void c(String str, String str2) {
        if (a) {
            Log.i("RUSApplication", str + ":" + str2);
        }
    }

    public static void d(String str, String str2) {
        if (a) {
            Log.w("RUSApplication", str + ":" + str2);
        }
    }
}
