package g0;

import android.os.Handler;
import android.os.Looper;
import z2.c0;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5852b;

    public g() {
        this.f5852b = new Handler(Looper.getMainLooper(), new c0());
    }

    public boolean a() {
        return this.f5851a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    public boolean b(CharSequence charSequence, int i7) {
        if (charSequence == null || i7 < 0 || charSequence.length() - i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (((f) this.f5852b) == null) {
            return a();
        }
        char c5 = 0;
        c5 = 2;
        for (int i10 = 0; i10 < i7 && c5 == 2; i10++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i10));
            g gVar = h.f5853a;
            if (directionality == 0) {
                c5 = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c5 = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c5 = 2;
                        continue;
                }
            }
        }
        if (c5 == 0) {
            return true;
        }
        if (c5 != 1) {
            return a();
        }
        return false;
    }

    public synchronized void c(z zVar, boolean z10) {
        try {
            if (this.f5851a || z10) {
                ((Handler) this.f5852b).obtainMessage(1, zVar).sendToTarget();
            } else {
                this.f5851a = true;
                zVar.d();
                this.f5851a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public g(f fVar, boolean z10) {
        this.f5852b = fVar;
        this.f5851a = z10;
    }
}
