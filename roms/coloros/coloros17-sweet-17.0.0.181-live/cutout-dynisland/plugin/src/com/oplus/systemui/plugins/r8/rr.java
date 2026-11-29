package com.oplus.systemui.plugins.r8;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.utrace.lib.SdkConfigData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class rr {
    public final HandlerC0526s0 f;
    public final HandlerThread g;
    public Context h;
    public final /* synthetic */ int j;
    public volatile IInterface a = null;
    public String b = null;
    public String c = null;
    public final Object d = new Object();
    public ServiceConnection e = null;
    public final sr i = new sr(this);

    public rr(int i) {
        this.j = i;
        HandlerThread handlerThread = new HandlerThread("GetIDWorkThread");
        this.g = handlerThread;
        handlerThread.start();
        this.f = new HandlerC0526s0(this, this.g.getLooper());
    }

    public final Intent a() {
        switch (this.j) {
            case 0:
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.oplus.stdid", "com.oplus.stdid.IdentifyService"));
                intent.setAction("action.com.oplus.stdid.ID_SERVICE");
                return intent;
            case 1:
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(jr.b("Y29tLmhleXRhcC5vcGVuaWQ="), jr.b("Y29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl")));
                intent2.setAction(jr.b("YWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ=="));
                return intent2;
            default:
                Intent intent3 = new Intent();
                intent3.setComponent(new ComponentName(jr.b("Y29tLmNvbG9yb3MubWNz"), "com.oplus.stdid.IdentifyService"));
                intent3.setAction("action.com.oplus.stdid.ID_SERVICE");
                return intent3;
        }
    }

    public final synchronized void b(Context context, ArrayList arrayList, boolean z) {
        boolean zN;
        try {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str = (String) obj;
                if (!z) {
                    switch (this.j) {
                        case 0:
                            zN = kr.q().n(str);
                            break;
                        case 1:
                            zN = qr.q().n(str);
                            break;
                        default:
                            zN = qr.q().n(str);
                            break;
                    }
                } else {
                    switch (this.j) {
                        case 0:
                            zN = kr.q().o(str);
                            break;
                        case 1:
                            zN = qr.q().o(str);
                            break;
                        default:
                            zN = qr.q().o(str);
                            break;
                    }
                }
                if (!zN) {
                    arrayList2.add(str);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (this.a == null) {
                try {
                    if (!context.bindService(a(), this.e, 1)) {
                        Log.e("IDHelper", "1007");
                    } else if (this.a == null) {
                        synchronized (this.d) {
                            try {
                                if (this.a == null) {
                                    this.d.wait(10000L);
                                }
                            } catch (InterruptedException unused) {
                                Log.e("IDHelper", "1006");
                            }
                        }
                    }
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("1008 ");
                    sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
                    Log.e("IDHelper", sb.toString());
                }
            }
            if (this.a == null) {
                Log.e("IDHelper", "1004");
                return;
            }
            if (TextUtils.isEmpty(this.b)) {
                this.b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.c)) {
                this.c = jr.a(context, this.b);
            }
            this.f.removeMessages(2);
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                String str2 = (String) obj2;
                synchronized (this.d) {
                    try {
                        Message messageObtainMessage = this.f.obtainMessage();
                        if (str2.equals("RESET_OUID")) {
                            messageObtainMessage.what = 3;
                        } else {
                            messageObtainMessage.what = 1;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("IdType", str2);
                        messageObtainMessage.setData(bundle);
                        this.f.sendMessage(messageObtainMessage);
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        int i3 = str2.equals("DUID") ? 5000 : VibrateUtils.STRENGTH_MAX_STEP;
                        try {
                            this.d.wait(i3);
                        } catch (InterruptedException unused2) {
                            Log.e("IDHelper", "1022");
                        }
                        if (SystemClock.uptimeMillis() - jUptimeMillis > i3) {
                            Log.e("IDHelper", "1023");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Message messageObtainMessage2 = this.f.obtainMessage();
            messageObtainMessage2.what = 2;
            this.f.sendMessageDelayed(messageObtainMessage2, SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final String c(String str) {
        switch (this.j) {
            case 0:
                try {
                    return ((lr) ((pr) this.a)).b(this.b, this.c, str);
                } catch (NullPointerException unused) {
                    String str2 = str == "OUID_STATUS" ? "FALSE" : "";
                    Log.e("IDHelper", "1027");
                    return str2;
                }
            case 1:
                try {
                    return ((gr) ((ir) this.a)).b(this.b, this.c, str);
                } catch (NullPointerException unused2) {
                    String str3 = str == "OUID_STATUS" ? "FALSE" : "";
                    Log.e("IDHelper", "1027");
                    return str3;
                }
            default:
                try {
                    return ((lr) ((pr) this.a)).b(this.b, this.c, str);
                } catch (NullPointerException unused3) {
                    String str4 = str == "OUID_STATUS" ? "FALSE" : "";
                    Log.e("IDHelper", "1027");
                    return str4;
                }
        }
    }
}
