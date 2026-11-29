package bd;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.ota.OTAApplication;
import n8.l;
import okhttp3.internal.connection.i;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2647b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONArray f2648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2650g;

    public a(Context context, String str, String str2, String str3, JSONArray jSONArray) {
        this.f2646a = context;
        this.f2647b = str;
        this.c = str2;
        this.d = str3;
        this.f2648e = jSONArray;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (OTAApplication.f7926e) {
            try {
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f2646a.getSystemService("power")).newWakeLock(1, "ota:ShelfFeedbackToServerRunnable");
                wakeLockNewWakeLock.acquire(20000L);
                try {
                    k0 k0VarF = Settings.Secure.getInt(this.f2646a.getContentResolver(), "user_setup_complete", 0) == 1 ? ((i) OTAApplication.d().newCall(TextUtils.isEmpty(this.f2649f) ? com.oplus.ota.query.i.F(this.f2646a, this.f2647b, this.c, this.d, this.f2648e, this.f2650g) : com.oplus.ota.query.i.E(this.f2646a, this.f2649f))).f() : null;
                    if (k0VarF == null) {
                        l.g("ShelfFeedbackToServerRunnable", "HttpResponse response is null");
                    } else {
                        int iB = k0VarF.b();
                        l.g("ShelfFeedbackToServerRunnable", "QueryOTAHttpTask response state is " + iB);
                        if (iB != 200) {
                            l.c("ShelfFeedbackToServerRunnable", "Http response return error.");
                        } else {
                            m0 m0Var = k0VarF.f12211g;
                            l.g("ShelfFeedbackToServerRunnable", "feedback success!");
                            v6.a.L(m0Var);
                            ic.i.f9941f.m("shelf_result_feedback");
                        }
                    }
                    if (k0VarF != null) {
                        k0VarF.close();
                    }
                    if (wakeLockNewWakeLock.isHeld()) {
                        wakeLockNewWakeLock.release();
                    }
                } catch (Exception e3) {
                    l.d("ShelfFeedbackToServerRunnable", "" + e3);
                    if (wakeLockNewWakeLock.isHeld()) {
                        wakeLockNewWakeLock.release();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public a(Context context, String str) {
        this.f2646a = context;
        this.f2649f = str;
    }
}
