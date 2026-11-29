package fd;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.query.i;
import n8.l;
import okhttp3.f0;
import okhttp3.k0;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PowerManager.WakeLock f8917b;
    public final Context c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8918e;

    public a(Context context, String str, String str2, int i9) {
        this.f8916a = i9;
        switch (i9) {
            case 1:
                this.c = context;
                this.d = str;
                this.f8918e = str2;
                break;
            default:
                this.f8917b = null;
                this.c = context;
                this.d = str;
                this.f8918e = str2;
                break;
        }
    }

    public void a() {
        PowerManager.WakeLock wakeLock = this.f8917b;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        this.f8917b.release();
        this.f8917b = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0VarF;
        switch (this.f8916a) {
            case 0:
                synchronized (OTAApplication.f7926e) {
                    if (this.f8917b == null) {
                        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.c.getSystemService("power")).newWakeLock(536870913, "ota:DescriptionErrFeedbackRunnable");
                        this.f8917b = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.acquire(20000L);
                    }
                    try {
                        f0 f0VarG = i.g(this.c, this.d, this.f8918e);
                        if (f0VarG == null) {
                            l.d("DescriptionErrFeedbackRunnable", " request is null");
                            if (this.f8917b.isHeld()) {
                                this.f8917b.release();
                            }
                            return;
                        }
                        k0VarF = Settings.Secure.getInt(this.c.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarG)).f() : null;
                        try {
                            if (k0VarF == null) {
                                l.g("DescriptionErrFeedbackRunnable", " HttpResponse Response is null");
                            } else {
                                int iB = k0VarF.b();
                                l.g("DescriptionErrFeedbackRunnable", " response state is " + iB);
                                if (iB == 200) {
                                    l.g("DescriptionErrFeedbackRunnable", "feedback success!");
                                    v6.a.H(k0VarF.f12211g);
                                } else {
                                    l.d("DescriptionErrFeedbackRunnable", "response return error.");
                                }
                            }
                            break;
                        } catch (Exception e3) {
                            e = e3;
                            l.d("DescriptionErrFeedbackRunnable", " Exception:" + e);
                        }
                        if (k0VarF != null) {
                            k0VarF.close();
                        }
                        PowerManager.WakeLock wakeLock = this.f8917b;
                        if (wakeLock != null && wakeLock.isHeld()) {
                            this.f8917b.release();
                            this.f8917b = null;
                        }
                        return;
                    } catch (Exception e10) {
                        e = e10;
                        k0VarF = null;
                    }
                }
                break;
            default:
                if (TextUtils.isEmpty(this.d)) {
                    l.d("TasteRecordFeedbackRunnable", "eventId is empty, skip taste record report");
                    return;
                }
                synchronized (OTAApplication.f7926e) {
                    if (this.f8917b == null) {
                        PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) this.c.getSystemService("power")).newWakeLock(536870913, "ota:TasteRecordFeedbackRunnable");
                        this.f8917b = wakeLockNewWakeLock2;
                        wakeLockNewWakeLock2.acquire(20000L);
                    }
                    k0 k0VarF2 = null;
                    try {
                        try {
                            f0 f0VarG2 = i.G(this.c, this.d, this.f8918e);
                            if (f0VarG2 == null) {
                                l.d("TasteRecordFeedbackRunnable", "request is null");
                                a();
                                a();
                                return;
                            }
                            k0VarF2 = Settings.Secure.getInt(this.c.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarG2)).f() : null;
                            if (k0VarF2 == null) {
                                l.g("TasteRecordFeedbackRunnable", "HttpResponse is null");
                            } else {
                                int iB2 = k0VarF2.b();
                                l.g("TasteRecordFeedbackRunnable", "response state is " + iB2 + ", eventId=" + this.d);
                                if (iB2 == 200) {
                                    l.g("TasteRecordFeedbackRunnable", "taste record report success, eventId=" + this.d);
                                    v6.a.S(k0VarF2.f12211g);
                                } else {
                                    l.d("TasteRecordFeedbackRunnable", "taste record report failed, code=" + iB2);
                                }
                            }
                            if (k0VarF2 != null) {
                                k0VarF2.close();
                            }
                            a();
                            return;
                        } catch (Throwable th) {
                            if (0 != 0) {
                                k0VarF2.close();
                            }
                            a();
                            throw th;
                        }
                    } catch (Exception e11) {
                        l.d("TasteRecordFeedbackRunnable", "Exception: " + e11);
                        if (0 != 0) {
                            k0VarF2.close();
                        }
                    }
                }
                break;
        }
    }
}
