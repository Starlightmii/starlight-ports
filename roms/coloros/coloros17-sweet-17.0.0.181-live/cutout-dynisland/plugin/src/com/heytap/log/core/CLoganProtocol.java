package com.heytap.log.core;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class CLoganProtocol implements g {
    private static final String LIBRARY_NAME = "heytaplog";
    private static final String TAG = "CLoganProtocol";
    private static boolean sIsCloganOk;
    private boolean mIsLoganInit;
    private boolean mIsLoganOpen;
    private j mLoganProtocolStatus;
    private Set<Integer> mArraySet = Collections.synchronizedSet(new HashSet());
    private long nativeConfigPointer = 0;
    private final Object object = new Object();

    static {
        try {
            if (!k.a()) {
                System.loadLibrary(LIBRARY_NAME);
            }
            sIsCloganOk = true;
        } catch (Throwable unused) {
            sIsCloganOk = false;
        }
    }

    private native void clogan_clean();

    private static native void clogan_debug(boolean z);

    private native void clogan_flush();

    private native int clogan_init(String str, String str2, int i, String str3, String str4, int i2);

    private native int clogan_open(String str);

    private native int clogan_write(int i, String str, long j, String str2, long j2);

    public static boolean isCloganSuccess() {
        return sIsCloganOk;
    }

    private void loganStatusCode(String str, int i) {
        if (i < 0) {
            if ("clogan_write".endsWith(str) && i != -4060) {
                if (this.mArraySet.contains(Integer.valueOf(i))) {
                    return;
                } else {
                    this.mArraySet.add(Integer.valueOf(i));
                }
            }
            j jVar = this.mLoganProtocolStatus;
            if (jVar != null) {
                jVar.a(i, str);
            }
        }
    }

    @Override // com.heytap.log.core.g
    public void logan_clean() {
        Object obj;
        synchronized (this.object) {
            try {
                try {
                    clogan_clean();
                    obj = this.object;
                } catch (UnsatisfiedLinkError unused) {
                    Log.e(TAG, "quit exception !");
                    obj = this.object;
                }
                obj.notify();
            } catch (Throwable th) {
                this.object.notify();
                throw th;
            }
        }
    }

    @Override // com.heytap.log.core.g
    public void logan_debug(boolean z) {
        if (this.mIsLoganInit && sIsCloganOk) {
            try {
                clogan_debug(z);
            } catch (UnsatisfiedLinkError e) {
                Log.e(TAG, "static : " + e.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.log.core.g
    public void logan_flush() {
        if (this.mIsLoganOpen && sIsCloganOk) {
            synchronized (this.object) {
                try {
                    try {
                        clogan_flush();
                        this = this.object;
                    } catch (UnsatisfiedLinkError unused) {
                        Log.e(TAG, "flush exception !");
                        this = this.object;
                    }
                    this.notify();
                } catch (Throwable th) {
                    this.object.notify();
                    throw th;
                }
            }
        }
    }

    @Override // com.heytap.log.core.g
    public void logan_init(String str, String str2, int i, String str3, String str4, int i2) {
        if (this.mIsLoganInit) {
            return;
        }
        if (!sIsCloganOk) {
            loganStatusCode("logan_loadso", -5020);
            return;
        }
        try {
            int iClogan_init = clogan_init(str, str2, i, str3, str4, i2);
            this.mIsLoganInit = true;
            loganStatusCode("clogan_init", iClogan_init);
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "logan_init : " + e.toString());
            loganStatusCode("clogan_init", -1060);
        }
    }

    @Override // com.heytap.log.core.g
    public synchronized void logan_open(String str) {
        if (this.mIsLoganInit && sIsCloganOk) {
            try {
                int iClogan_open = clogan_open(str);
                this.mIsLoganOpen = true;
                loganStatusCode("clogan_open", iClogan_open);
            } catch (UnsatisfiedLinkError e) {
                Log.e(TAG, "logan_open : " + e.toString());
                loganStatusCode("clogan_open", -2070);
            }
        }
    }

    @Override // com.heytap.log.core.g
    public void logan_write(int i, String str, long j, String str2, long j2) {
        Object obj;
        if (this.mIsLoganOpen && sIsCloganOk) {
            synchronized (this.object) {
                try {
                    try {
                        int iClogan_write = clogan_write(i, str, j, str2, j2);
                        if (iClogan_write != -4010 || h.c) {
                            loganStatusCode("clogan_write", iClogan_write);
                        }
                        obj = this.object;
                    } catch (UnsatisfiedLinkError unused) {
                        loganStatusCode("clogan_write", -4060);
                        obj = this.object;
                    }
                    obj.notify();
                } catch (Throwable th) {
                    this.object.notify();
                    throw th;
                }
            }
        }
    }

    @Override // com.heytap.log.core.g
    public void setOnLoganProtocolStatus(j jVar) {
        this.mLoganProtocolStatus = jVar;
    }
}
