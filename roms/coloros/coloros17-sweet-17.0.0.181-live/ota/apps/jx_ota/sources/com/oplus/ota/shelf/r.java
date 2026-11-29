package com.oplus.ota.shelf;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8187b;

    public r(z.f fVar, boolean z10) {
        this.f8187b = fVar;
        this.f8186a = z10;
    }

    public boolean a() {
        return this.f8186a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    public boolean b(int i9, CharSequence charSequence) {
        if (charSequence == null || i9 < 0 || charSequence.length() - i9 < 0) {
            throw new IllegalArgumentException();
        }
        if (((z.f) this.f8187b) == null) {
            return a();
        }
        char c = 0;
        c = 2;
        for (int i10 = 0; i10 < i9 && c == 2; i10++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i10));
            r rVar = z.g.f13700a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return a();
        }
        return false;
    }
}
