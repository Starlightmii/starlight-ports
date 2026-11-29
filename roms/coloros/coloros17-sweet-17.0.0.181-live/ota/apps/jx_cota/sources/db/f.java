package db;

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
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bb.c f5520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HandlerThread f5521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f5522h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5524k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile IInterface f5516a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5517b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5518c = null;
    public final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ServiceConnection f5519e = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5523i = false;
    public final bb.b j = new bb.b(this);

    public f(int i7) {
        this.f5524k = i7;
    }

    public final Intent a() {
        switch (this.f5524k) {
            case 0:
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(a.b("Y29tLmhleXRhcC5vcGVuaWQ="), a.b("Y29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl")));
                intent.setAction(a.b("YWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ=="));
                return intent;
            case 1:
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(a.b("Y29tLmNvbG9yb3MubWNz"), "com.oplus.stdid.IdentifyService"));
                intent2.setAction("action.com.oplus.stdid.ID_SERVICE");
                return intent2;
            default:
                Intent intent3 = new Intent();
                intent3.setComponent(new ComponentName("com.oplus.stdid", "com.oplus.stdid.IdentifyService"));
                intent3.setAction("action.com.oplus.stdid.ID_SERVICE");
                return intent3;
        }
    }

    public final synchronized void b(Context context, ArrayList arrayList, boolean z10) {
        boolean zJ;
        try {
            if (this.f5520f == null) {
                HandlerThread handlerThread = new HandlerThread("GetIDWorkThread");
                this.f5521g = handlerThread;
                handlerThread.start();
                this.f5520f = new bb.c(this, this.f5521g.getLooper(), 0);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                String str = (String) obj;
                if (!z10) {
                    switch (this.f5524k) {
                        case 0:
                            zJ = b.f5511a.j(str);
                            break;
                        case 1:
                            zJ = b.f5511a.j(str);
                            break;
                        default:
                            zJ = q9.a.f8475a.j(str);
                            break;
                    }
                } else {
                    switch (this.f5524k) {
                        case 0:
                            zJ = b.f5511a.l(str);
                            break;
                        case 1:
                            zJ = b.f5511a.l(str);
                            break;
                        default:
                            zJ = q9.a.f8475a.l(str);
                            break;
                    }
                }
                if (!zJ) {
                    arrayList2.add(str);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (TextUtils.isEmpty(this.f5517b)) {
                this.f5517b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.f5518c)) {
                this.f5518c = a.a(context, this.f5517b);
            }
            c(arrayList2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(ArrayList arrayList) {
        if (this.f5516a == null) {
            try {
                if (!this.f5522h.bindService(a(), this.f5519e, 1)) {
                    Log.e("IDHelper", "1007");
                } else if (this.f5516a == null) {
                    synchronized (this.d) {
                        try {
                            try {
                                if (this.f5516a == null) {
                                    this.d.wait(com.heytap.mcssdk.constant.a.f5014q);
                                }
                            } catch (Exception e10) {
                                com.bumptech.glide.d.t("1057", e10);
                            }
                        } catch (InterruptedException e11) {
                            com.bumptech.glide.d.t("1006", e11);
                        }
                    }
                }
            } catch (Exception e12) {
                com.bumptech.glide.d.t("1008", e12);
            }
        }
        if (this.f5516a == null) {
            Log.e("IDHelper", "1004");
            return;
        }
        bb.c cVar = this.f5520f;
        if (cVar != null) {
            cVar.removeMessages(2);
        }
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            String str = (String) obj;
            synchronized (this.d) {
                try {
                    bb.c cVar2 = this.f5520f;
                    if (cVar2 != null) {
                        Message messageObtainMessage = cVar2.obtainMessage();
                        if (str.equals("RESET_OUID")) {
                            messageObtainMessage.what = 3;
                        } else {
                            messageObtainMessage.what = 1;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("IdType", str);
                        messageObtainMessage.setData(bundle);
                        this.f5520f.sendMessage(messageObtainMessage);
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    int i10 = str.equals("DUID") ? 5000 : 2000;
                    try {
                        this.d.wait(i10);
                    } catch (InterruptedException e13) {
                        com.bumptech.glide.d.t("1022", e13);
                    } catch (Exception e14) {
                        com.bumptech.glide.d.t("1058", e14);
                    }
                    if (SystemClock.uptimeMillis() - jUptimeMillis > i10) {
                        Log.e("IDHelper", "1023");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bb.c cVar3 = this.f5520f;
        if (cVar3 == null) {
            return;
        }
        Message messageObtainMessage2 = cVar3.obtainMessage();
        messageObtainMessage2.what = 2;
        this.f5520f.sendMessageDelayed(messageObtainMessage2, 300000L);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0052 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[ORIG_RETURN, RETURN] */
    public final String d(String str) {
        switch (this.f5524k) {
            case 0:
                try {
                    return ((ab.a) ((ab.c) this.f5516a)).c(this.f5517b, this.f5518c, str);
                } catch (NullPointerException e10) {
                    com.bumptech.glide.d.t("1027", e10);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                } catch (Exception e11) {
                    com.bumptech.glide.d.t("1070", e11);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                }
            case 1:
                try {
                    return ((ab.d) ((ab.f) this.f5516a)).c(this.f5517b, this.f5518c, str);
                } catch (NullPointerException e12) {
                    com.bumptech.glide.d.t("1074", e12);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                } catch (Exception e13) {
                    com.bumptech.glide.d.t("1075", e13);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                }
            default:
                try {
                    return ((ab.d) ((ab.f) this.f5516a)).c(this.f5517b, this.f5518c, str);
                } catch (NullPointerException e14) {
                    com.bumptech.glide.d.t("1080", e14);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                } catch (Exception e15) {
                    com.bumptech.glide.d.t("1081", e15);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                }
        }
    }
}
