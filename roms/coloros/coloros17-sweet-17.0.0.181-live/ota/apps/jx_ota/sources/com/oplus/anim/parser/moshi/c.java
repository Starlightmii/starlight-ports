package com.oplus.anim.parser.moshi;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f7340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7341b;
    public int c;
    public int d;

    public final void a(g gVar) {
        gVar.c = null;
        gVar.f7347a = null;
        gVar.f7348b = null;
        gVar.f7353i = 1;
        int i9 = this.f7341b;
        if (i9 > 0) {
            int i10 = this.d;
            if ((i10 & 1) == 0) {
                this.d = i10 + 1;
                this.f7341b = i9 - 1;
                this.c++;
            }
        }
        gVar.f7347a = this.f7340a;
        this.f7340a = gVar;
        int i11 = this.d;
        int i12 = i11 + 1;
        this.d = i12;
        int i13 = this.f7341b;
        if (i13 > 0 && (i12 & 1) == 0) {
            this.d = i11 + 2;
            this.f7341b = i13 - 1;
            this.c++;
        }
        int i14 = 4;
        while (true) {
            int i15 = i14 - 1;
            if ((this.d & i15) != i15) {
                return;
            }
            int i16 = this.c;
            if (i16 == 0) {
                g gVar2 = this.f7340a;
                g gVar3 = gVar2.f7347a;
                g gVar4 = gVar3.f7347a;
                gVar3.f7347a = gVar4.f7347a;
                this.f7340a = gVar3;
                gVar3.f7348b = gVar4;
                gVar3.c = gVar2;
                gVar3.f7353i = gVar2.f7353i + 1;
                gVar4.f7347a = gVar3;
                gVar2.f7347a = gVar3;
            } else if (i16 == 1) {
                g gVar5 = this.f7340a;
                g gVar6 = gVar5.f7347a;
                this.f7340a = gVar6;
                gVar6.c = gVar5;
                gVar6.f7353i = gVar5.f7353i + 1;
                gVar5.f7347a = gVar6;
                this.c = 0;
            } else if (i16 == 2) {
                this.c = 0;
            }
            i14 *= 2;
        }
    }
}
