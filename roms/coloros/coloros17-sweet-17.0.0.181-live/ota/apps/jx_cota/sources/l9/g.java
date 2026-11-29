package l9;

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7075c;

    public void a(int i7) {
        if (i7 < 64) {
            this.f7075c &= ~(1 << i7);
            return;
        }
        g gVar = (g) this.f7074b;
        if (gVar != null) {
            gVar.a(i7 - 64);
        }
    }

    public int b(int i7) {
        g gVar = (g) this.f7074b;
        if (gVar == null) {
            if (i7 >= 64) {
                return Long.bitCount(this.f7075c);
            }
            return Long.bitCount(((1 << i7) - 1) & this.f7075c);
        }
        if (i7 < 64) {
            return Long.bitCount(((1 << i7) - 1) & this.f7075c);
        }
        return Long.bitCount(this.f7075c) + gVar.b(i7 - 64);
    }

    public void c() {
        if (((g) this.f7074b) == null) {
            this.f7074b = new g();
        }
    }

    public boolean d(int i7) {
        if (i7 < 64) {
            return ((1 << i7) & this.f7075c) != 0;
        }
        c();
        return ((g) this.f7074b).d(i7 - 64);
    }

    public void e(int i7, boolean z10) {
        if (i7 >= 64) {
            c();
            ((g) this.f7074b).e(i7 - 64, z10);
            return;
        }
        long j = this.f7075c;
        boolean z11 = (Long.MIN_VALUE & j) != 0;
        long j3 = (1 << i7) - 1;
        this.f7075c = ((j & (~j3)) << 1) | (j & j3);
        if (z10) {
            i(i7);
        } else {
            a(i7);
        }
        if (z11 || ((g) this.f7074b) != null) {
            c();
            ((g) this.f7074b).e(0, z11);
        }
    }

    public void f() {
        long j;
        if (this.f7075c == 0) {
            String str = (String) ((HashMap) m9.a.f7164a.f7222b).get("AppExitTime");
            if (TextUtils.isEmpty(str)) {
                j = 0;
            } else {
                try {
                    j = Long.parseLong(str);
                } catch (NumberFormatException e10) {
                    StringBuilder sbT = a0.c.t("getLong key=AppExitTime, value=", str, ", exception=");
                    sbT.append(e10.toString());
                    Log.w("OplusTrack-MemoryPreference", sbT.toString());
                    j = 0;
                }
            }
            this.f7075c = j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f7075c;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000) {
            String string = UUID.randomUUID().toString();
            this.f7074b = string;
            ((HashMap) m9.a.f7164a.f7222b).put("AppSessionId", string);
        } else {
            String str2 = (String) ((HashMap) m9.a.f7164a.f7222b).get("AppSessionId");
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.f7074b = str2;
        }
    }

    public boolean g(int i7) {
        if (i7 >= 64) {
            c();
            return ((g) this.f7074b).g(i7 - 64);
        }
        long j = 1 << i7;
        long j3 = this.f7075c;
        boolean z10 = (j3 & j) != 0;
        long j4 = j3 & (~j);
        this.f7075c = j4;
        long j6 = j - 1;
        this.f7075c = (j4 & j6) | Long.rotateRight((~j6) & j4, 1);
        g gVar = (g) this.f7074b;
        if (gVar != null) {
            if (gVar.d(0)) {
                i(63);
            }
            ((g) this.f7074b).g(0);
        }
        return z10;
    }

    public void h() {
        this.f7075c = 0L;
        g gVar = (g) this.f7074b;
        if (gVar != null) {
            gVar.h();
        }
    }

    public void i(int i7) {
        if (i7 < 64) {
            this.f7075c |= 1 << i7;
        } else {
            c();
            ((g) this.f7074b).i(i7 - 64);
        }
    }

    public String toString() {
        switch (this.f7073a) {
            case 2:
                if (((g) this.f7074b) == null) {
                    return Long.toBinaryString(this.f7075c);
                }
                return ((g) this.f7074b).toString() + "xx" + Long.toBinaryString(this.f7075c);
            default:
                return super.toString();
        }
    }

    public g() {
        this.f7073a = 2;
        this.f7075c = 0L;
    }
}
