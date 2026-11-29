package fd;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.query.i;
import java.util.ArrayList;
import n8.l;
import okhttp3.f0;
import okhttp3.k0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f8919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8920b;
    public final int c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8922f;

    public b(int i9, Context context, ArrayList arrayList) {
        this.f8919a = null;
        this.f8920b = context;
        this.c = i9;
        this.d = arrayList;
        this.f8922f = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0VarF;
        f0 f0VarS;
        synchronized (OTAApplication.f7926e) {
            if (this.f8919a == null) {
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8920b.getSystemService("power")).newWakeLock(536870913, "ota:DownloadResultFeedbackRunnable");
                this.f8919a = wakeLockNewWakeLock;
                wakeLockNewWakeLock.acquire(20000L);
            }
            try {
                if (TextUtils.isEmpty(this.f8921e)) {
                    String strValueOf = "";
                    try {
                        strValueOf = String.valueOf(this.d);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    int i9 = this.c;
                    f0VarS = i.s(this.f8920b, i9 == 1, i9, strValueOf, this.f8922f);
                } else {
                    f0VarS = i.t(new JSONObject(this.f8921e), this.f8920b);
                }
                if (f0VarS == null) {
                    l.d("DownloadResultFeedbackRunnable", "DownloadResultFeedbackRunnable request is null");
                    if (this.f8919a.isHeld()) {
                        this.f8919a.release();
                    }
                    return;
                }
                k0VarF = Settings.Secure.getInt(this.f8920b.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarS)).f() : null;
                try {
                    if (k0VarF == null) {
                        l.g("DownloadResultFeedbackRunnable", "DownloadResultFeedbackRunnable HttpResponse Response is null");
                    } else {
                        int iB = k0VarF.b();
                        l.g("DownloadResultFeedbackRunnable", "DownloadResultFeedbackRunnable response state is " + iB);
                        if (iB == 200) {
                            try {
                                l.g("DownloadResultFeedbackRunnable", "download result feedback success!");
                                ic.i.f9941f.m("download_result_feedback");
                                v6.a.L(k0VarF.f12211g);
                            } catch (Exception unused) {
                                l.c("DownloadResultFeedbackRunnable", "error occur while parsing download result response");
                            }
                        } else {
                            l.d("DownloadResultFeedbackRunnable", "response return error.");
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    e.printStackTrace();
                }
                if (k0VarF != null) {
                    k0VarF.close();
                }
                PowerManager.WakeLock wakeLock = this.f8919a;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.f8919a.release();
                    this.f8919a = null;
                }
            } catch (Exception e11) {
                e = e11;
                k0VarF = null;
            }
        }
    }

    public b(Context context, int i9) {
        this.f8919a = null;
        this.f8920b = context;
        this.c = i9;
        this.d = null;
        this.f8922f = true;
    }

    public b(Context context, String str) {
        this.f8919a = null;
        this.f8920b = context;
        this.f8921e = str;
    }
}
