package com.oplus.ota.shelf.query;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.service.i;
import ic.f;
import n8.g;
import n8.l;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f8185b;
    public final int c;
    public final Boolean d;

    public c(Context context, i iVar, int i9, boolean z10) {
        this.f8184a = context;
        this.f8185b = iVar;
        this.c = i9;
        this.d = Boolean.valueOf(z10);
    }

    public final void a(CheckShelfOtaDownRunnable$ShelfQueryDownResult checkShelfOtaDownRunnable$ShelfQueryDownResult) {
        Message messageObtainMessage;
        new Message();
        if (checkShelfOtaDownRunnable$ShelfQueryDownResult.ordinal() != 0) {
            l.g("CheckShelfOtaDownRunnable", "shelf version still exist");
            ed.a.j(this.f8184a, 1, 1);
            messageObtainMessage = this.f8185b.obtainMessage(10005);
        } else {
            l.g("CheckShelfOtaDownRunnable", "shelf version down");
            ed.a.j(this.f8184a, 0, 1);
            g.f(-1, this.f8184a);
            g.j(this.f8184a);
            g.z(this.f8184a, true);
            g.C(this.f8184a);
            f.f9938f.p("clearDown_clean_data", true);
            messageObtainMessage = this.f8185b.obtainMessage(12010);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("checkDownType", this.c);
        bundle.putBoolean("is_night_install", this.d.booleanValue());
        messageObtainMessage.setData(bundle);
        this.f8185b.sendMessage(messageObtainMessage);
    }

    public final void b(m0 m0Var) {
        boolean z10 = false;
        if (m0Var == null) {
            l.d("ResponseParser", "parseShelfOtaDownResponse, HttpResponse is null.");
        } else {
            try {
                String strE = m0Var.e();
                l.d("ResponseParser", "parseShelfOtaDownResponse checkDown str: " + strE);
                z10 = Boolean.parseBoolean(v6.a.p(new JSONObject(strE)));
            } catch (Exception e3) {
                l.c("ResponseParser", "error occur when parsing json");
                e3.printStackTrace();
            }
        }
        if (z10) {
            a(CheckShelfOtaDownRunnable$ShelfQueryDownResult.DOWN);
        } else {
            a(CheckShelfOtaDownRunnable$ShelfQueryDownResult.NO_DOWN);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (OTAApplication.f7926e) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8184a.getSystemService("power")).newWakeLock(1, "ota:CheckShelfOtaDownRunnable");
            wakeLockNewWakeLock.acquire(20000L);
            try {
                k0 k0VarF = Settings.Secure.getInt(this.f8184a.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(com.oplus.ota.query.i.e(this.f8184a))).f() : null;
                if (k0VarF == null) {
                    l.g("CheckShelfOtaDownRunnable", "HttpResponse response is null");
                    a(CheckShelfOtaDownRunnable$ShelfQueryDownResult.QUERY_ERROR);
                } else {
                    int iB = k0VarF.b();
                    l.g("CheckShelfOtaDownRunnable", "QueryOTAHttpTask response state is " + iB);
                    if (iB != 200) {
                        l.c("CheckShelfOtaDownRunnable", "Http response return error.");
                        a(CheckShelfOtaDownRunnable$ShelfQueryDownResult.QUERY_ERROR);
                    } else {
                        b(k0VarF.f12211g);
                    }
                }
                if (k0VarF != null) {
                    k0VarF.close();
                }
                if (wakeLockNewWakeLock.isHeld()) {
                    wakeLockNewWakeLock.release();
                }
            } catch (Exception e3) {
                l.d("CheckShelfOtaDownRunnable", "" + e3);
                if (wakeLockNewWakeLock.isHeld()) {
                    wakeLockNewWakeLock.release();
                }
                a(CheckShelfOtaDownRunnable$ShelfQueryDownResult.QUERY_ERROR);
            }
        }
    }
}
