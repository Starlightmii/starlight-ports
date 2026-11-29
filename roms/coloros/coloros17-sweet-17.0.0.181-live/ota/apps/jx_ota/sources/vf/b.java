package vf;

import java.util.NoSuchElementException;
import kotlin.collections.m;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13466b;
    public final int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13467e;

    public b(int i9, int i10, int i11) {
        super(1);
        this.f13466b = i11;
        this.c = i10;
        boolean z10 = false;
        if (i11 <= 0 ? i9 >= i10 : i9 <= i10) {
            z10 = true;
        }
        this.d = z10;
        this.f13467e = z10 ? i9 : i10;
    }

    @Override // kotlin.collections.m
    public final int c() {
        int i9 = this.f13467e;
        if (i9 != this.c) {
            this.f13467e = this.f13466b + i9;
        } else {
            if (!this.d) {
                throw new NoSuchElementException();
            }
            this.d = false;
        }
        return i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d;
    }
}
