package com.google.common.base;

import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes.dex */
public final class z extends a {
    public final String c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6036e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6037f = CborTagType.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f6038g;

    public z(b0 b0Var, String str, d dVar) {
        this.f6038g = dVar;
        this.d = b0Var.f6016a;
        this.c = str;
    }

    @Override // com.google.common.base.a
    public final Object a() {
        e eVar;
        int i9 = this.f6036e;
        while (true) {
            int i10 = this.f6036e;
            if (i10 == -1) {
                this.f6012a = AbstractIterator$State.DONE;
                return null;
            }
            d dVar = this.f6038g;
            String str = this.c;
            int iC = dVar.c(i10, str);
            if (iC == -1) {
                iC = str.length();
                this.f6036e = -1;
            } else {
                this.f6036e = iC + 1;
            }
            int i11 = this.f6036e;
            if (i11 != i9) {
                while (true) {
                    eVar = this.d;
                    if (i9 >= iC || !eVar.d(str.charAt(i9))) {
                        break;
                    }
                    i9++;
                }
                while (iC > i9 && eVar.d(str.charAt(iC - 1))) {
                    iC--;
                }
                int i12 = this.f6037f;
                if (i12 == 1) {
                    iC = str.length();
                    this.f6036e = -1;
                    while (iC > i9 && eVar.d(str.charAt(iC - 1))) {
                        iC--;
                    }
                } else {
                    this.f6037f = i12 - 1;
                }
                return str.subSequence(i9, iC).toString();
            }
            int i13 = i11 + 1;
            this.f6036e = i13;
            if (i13 > str.length()) {
                this.f6036e = -1;
            }
        }
    }
}
