package com.oplus.drs.core.upload.upload;

import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f7672a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static PowerManager.WakeLock f7673b;
    public static int c;

    public static void a() {
        synchronized (f7672a) {
            try {
                int i9 = c;
                if (i9 <= 0) {
                    v8.d.k("UploadWakeLock", "release called but refCount already 0");
                    return;
                }
                int i10 = i9 - 1;
                c = i10;
                if (i10 == 0) {
                    b();
                } else {
                    v8.d.e("UploadWakeLock", "WakeLock release, remaining refCount=" + c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        try {
            PowerManager.WakeLock wakeLock = f7673b;
            if (wakeLock != null && wakeLock.isHeld()) {
                f7673b.release();
                v8.d.j("UploadWakeLock", "WakeLock released");
            }
        } catch (Throwable th) {
            v8.d.k("UploadWakeLock", "release failed: " + th.getMessage());
        }
        f7673b = null;
    }
}
