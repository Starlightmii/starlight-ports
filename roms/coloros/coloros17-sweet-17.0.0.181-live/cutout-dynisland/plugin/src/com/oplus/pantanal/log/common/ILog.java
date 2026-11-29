package com.oplus.pantanal.log.common;

/* JADX INFO: loaded from: classes.dex */
public interface ILog {

    public static final class DefaultImpls {
        public static /* synthetic */ void d$default(ILog iLog, String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            if ((i2 & 16) != 0) {
                z2 = false;
            }
            if ((i2 & 32) != 0) {
                i = 1;
            }
            if ((i2 & 64) != 0) {
                z3 = false;
            }
            if ((i2 & 128) != 0) {
                th = null;
            }
            iLog.d(str, str2, z, str3, z2, i, z3, th);
        }

        public static /* synthetic */ void e$default(ILog iLog, String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            if ((i2 & 16) != 0) {
                z2 = false;
            }
            if ((i2 & 32) != 0) {
                i = 1;
            }
            if ((i2 & 64) != 0) {
                z3 = false;
            }
            if ((i2 & 128) != 0) {
                th = null;
            }
            iLog.e(str, str2, z, str3, z2, i, z3, th);
        }

        public static /* synthetic */ void i$default(ILog iLog, String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            if ((i2 & 16) != 0) {
                z2 = false;
            }
            if ((i2 & 32) != 0) {
                i = 1;
            }
            if ((i2 & 64) != 0) {
                z3 = false;
            }
            if ((i2 & 128) != 0) {
                th = null;
            }
            iLog.i(str, str2, z, str3, z2, i, z3, th);
        }

        public static /* synthetic */ void v$default(ILog iLog, String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: v");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            if ((i2 & 16) != 0) {
                z2 = false;
            }
            if ((i2 & 32) != 0) {
                i = 1;
            }
            if ((i2 & 64) != 0) {
                z3 = false;
            }
            if ((i2 & 128) != 0) {
                th = null;
            }
            iLog.v(str, str2, z, str3, z2, i, z3, th);
        }

        public static /* synthetic */ void w$default(ILog iLog, String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            if ((i2 & 16) != 0) {
                z2 = false;
            }
            if ((i2 & 32) != 0) {
                i = 1;
            }
            if ((i2 & 64) != 0) {
                z3 = false;
            }
            if ((i2 & 128) != 0) {
                th = null;
            }
            iLog.w(str, str2, z, str3, z2, i, z3, th);
        }
    }

    void d(String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th);

    void e(String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th);

    void i(String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th);

    void v(String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th);

    void w(String str, String str2, boolean z, String str3, boolean z2, int i, boolean z3, Throwable th);
}
