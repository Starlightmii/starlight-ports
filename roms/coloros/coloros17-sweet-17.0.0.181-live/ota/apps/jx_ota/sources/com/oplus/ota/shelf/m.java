package com.oplus.ota.shelf;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile m f8152j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8154b;
    public PowerManager.WakeLock c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f8156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IShelfCtrl f8157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f8158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f8159i;

    public m(Context context) {
        HandlerThread handlerThread = new HandlerThread("SotaRusUpdateManager", 10);
        this.c = null;
        this.f8157g = null;
        this.f8158h = new h(this, 0);
        this.f8159i = new l(this);
        n8.l.c("SotaRusUpdateManager", "SotaRusUpdateManager");
        this.f8154b = context;
        this.d = new HashMap();
        handlerThread.start();
        this.f8153a = new k(this, handlerThread.getLooper());
    }

    public static void a(m mVar) {
        mVar.getClass();
        n8.l.c("SotaRusUpdateManager", "unbindRUSService");
        mVar.f8157g = null;
        h hVar = mVar.f8158h;
        Context context = mVar.f8154b;
        com.oplus.ota.service.a aVarA = com.oplus.ota.service.a.a(hVar);
        if (aVarA != null) {
            context.unbindService(aVarA);
        }
        if (mVar.c != null) {
            try {
                n8.l.c("SotaRusUpdateManager", "releaseWakeLock");
                mVar.c.release();
                mVar.c = null;
            } catch (Exception e3) {
                n8.l.c("SotaRusUpdateManager", "releaseWakeLock Exception " + e3.getMessage());
            }
        }
    }

    public static m b(Context context) {
        if (f8152j == null) {
            synchronized (m.class) {
                try {
                    if (f8152j == null) {
                        f8152j = new m(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8152j;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        File file = new File(hd.e.l(this.f8154b), "rus_record.xml");
        if (!file.exists()) {
            return arrayList;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                n8.l.g("SotaRusUpdateManager", "read file length = " + fileInputStream.read(bArr) + ", size = " + file.length());
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArr, 0, length);
                parcelObtain.setDataPosition(0);
                int i9 = parcelObtain.readInt();
                for (int i10 = 0; i10 < i9; i10++) {
                    arrayList.add(RUSShelfInfo.CREATOR.createFromParcel(parcelObtain));
                }
                parcelObtain.recycle();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            n8.l.d("SotaRusUpdateManager", "FileNotFoundException " + e3.getMessage());
        } catch (IOException e10) {
            n8.l.d("SotaRusUpdateManager", "IOException " + e10.getMessage());
        }
        return arrayList;
    }

    public final void d(String str, com.oplus.ota.service.g gVar) {
        synchronized (this.f8159i) {
            if (gVar != null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        n8.l.c("SotaRusUpdateManager", "registerSotaUpdateStateListener");
                        this.d.put(str, gVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e(com.oplus.ota.service.g gVar) {
        d("sotaQueryRUSInfos", gVar);
        k kVar = this.f8153a;
        Message messageObtainMessage = kVar.obtainMessage();
        messageObtainMessage.what = 12025;
        kVar.sendMessage(messageObtainMessage);
    }

    public final void f(String str, com.oplus.ota.service.g gVar) {
        synchronized (this.f8159i) {
            if (gVar != null) {
                try {
                    if (this.d.containsKey(str)) {
                        n8.l.c("SotaRusUpdateManager", "unRegisterUpdateStateListener");
                        this.d.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
