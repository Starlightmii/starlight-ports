package gh;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import s_a.s_c;
import s_a.s_f;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public aa.e f9347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HandlerThread f9348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f9349h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9352k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile IInterface f9344a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9345b = null;
    public String c = null;
    public final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ServiceConnection f9346e = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9350i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final eh.a f9351j = new eh.a(this, 0);

    public e(int i9) {
        this.f9352k = i9;
    }

    public static boolean e(ProviderInfo[] providerInfoArr) {
        if (providerInfoArr == null || providerInfoArr.length == 0) {
            Log.e("IDHelper", "1089");
            return false;
        }
        for (ProviderInfo providerInfo : providerInfoArr) {
            if (providerInfo.authority.equals("com.oplus.omes.oaid_status_provider")) {
                return true;
            }
        }
        return false;
    }

    public final Intent a() {
        switch (this.f9352k) {
            case 0:
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(a.d("Y29tLmhleXRhcC5vcGVuaWQ="), a.d("Y29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl")));
                intent.setAction(a.d("YWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ=="));
                return intent;
            case 1:
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(a.d("Y29tLmNvbG9yb3MubWNz"), "com.oplus.stdid.IdentifyService"));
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
        boolean zD;
        try {
            if (this.f9347f == null) {
                HandlerThread handlerThread = new HandlerThread("GetIDWorkThread");
                this.f9348g = handlerThread;
                handlerThread.start();
                this.f9347f = new aa.e(this, this.f9348g.getLooper(), 7);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (z10) {
                    switch (this.f9352k) {
                        case 0:
                            zD = b.f9341a.k(str);
                            break;
                        case 1:
                            zD = b.f9341a.k(str);
                            break;
                        default:
                            zD = xd.a.f13615a.k(str);
                            break;
                    }
                } else {
                    zD = d(str);
                }
                if (!zD) {
                    arrayList2.add(str);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (TextUtils.isEmpty(this.f9345b)) {
                this.f9345b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.c)) {
                this.c = a.g(context, this.f9345b);
            }
            c(arrayList2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(ArrayList arrayList) {
        if (this.f9344a == null) {
            try {
                if (!this.f9349h.bindService(a(), this.f9346e, 1)) {
                    Log.e("IDHelper", "1007");
                } else if (this.f9344a == null) {
                    synchronized (this.d) {
                        try {
                            try {
                                if (this.f9344a == null) {
                                    this.d.wait(10000L);
                                }
                            } catch (Exception e3) {
                                s4.a.N("1057", e3);
                            }
                        } catch (InterruptedException e10) {
                            s4.a.N("1006", e10);
                        }
                    }
                }
            } catch (Exception e11) {
                s4.a.N("1008", e11);
            }
        }
        if (this.f9344a == null) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_IPC);
            return;
        }
        aa.e eVar = this.f9347f;
        if (eVar != null) {
            eVar.removeMessages(2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            synchronized (this.d) {
                try {
                    aa.e eVar2 = this.f9347f;
                    if (eVar2 != null) {
                        Message messageObtainMessage = eVar2.obtainMessage();
                        if (str.equals("RESET_OUID")) {
                            messageObtainMessage.what = 3;
                        } else {
                            messageObtainMessage.what = 1;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("IdType", str);
                        messageObtainMessage.setData(bundle);
                        this.f9347f.sendMessage(messageObtainMessage);
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    int i9 = str.equals(OpenIDHelper.DUID) ? 5000 : 2000;
                    try {
                        this.d.wait(i9);
                    } catch (InterruptedException e12) {
                        s4.a.N("1022", e12);
                    } catch (Exception e13) {
                        s4.a.N("1058", e13);
                    }
                    if (SystemClock.uptimeMillis() - jUptimeMillis > i9) {
                        Log.e("IDHelper", "1023");
                    }
                    str.concat(" 2024");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        aa.e eVar3 = this.f9347f;
        if (eVar3 == null) {
            return;
        }
        Message messageObtainMessage2 = eVar3.obtainMessage();
        messageObtainMessage2.what = 2;
        this.f9347f.sendMessageDelayed(messageObtainMessage2, 300000L);
    }

    public final boolean d(String str) {
        switch (this.f9352k) {
            case 0:
                c cVar = b.f9341a;
                return !((ConcurrentHashMap) cVar.f376a).isEmpty() && ((ConcurrentHashMap) cVar.f376a).containsKey(str);
            case 1:
                c cVar2 = b.f9341a;
                return !((ConcurrentHashMap) cVar2.f376a).isEmpty() && ((ConcurrentHashMap) cVar2.f376a).containsKey(str);
            default:
                c cVar3 = xd.a.f13615a;
                return !((ConcurrentHashMap) cVar3.f376a).isEmpty() && ((ConcurrentHashMap) cVar3.f376a).containsKey(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x002a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0052 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[ORIG_RETURN, RETURN] */
    public final String f(String str) {
        switch (this.f9352k) {
            case 0:
                try {
                    return ((dh.a) ((s_c) this.f9344a)).a(this.f9345b, this.c, str);
                } catch (NullPointerException e3) {
                    s4.a.N("1027", e3);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                } catch (Exception e10) {
                    s4.a.N("1070", e10);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                }
            case 1:
                try {
                    return ((dh.b) ((s_f) this.f9344a)).a(this.f9345b, this.c, str);
                } catch (NullPointerException e11) {
                    s4.a.N("1074", e11);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                } catch (Exception e12) {
                    s4.a.N("1075", e12);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                }
            default:
                try {
                    return ((dh.b) ((s_f) this.f9344a)).a(this.f9345b, this.c, str);
                } catch (NullPointerException e13) {
                    s4.a.N("1080", e13);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                } catch (Exception e14) {
                    s4.a.N("1081", e14);
                    if (str == "OUID_STATUS") {
                        return "FALSE";
                    }
                    return "";
                }
        }
    }
}
