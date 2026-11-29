package vf;

import java.util.NoSuchElementException;
import kotlin.collections.m;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13468b;
    public final long c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13469e;

    public d(long j2, long j3, long j4) {
        super(2);
        this.f13468b = j4;
        this.c = j3;
        boolean z10 = false;
        if (j4 <= 0 ? j2 >= j3 : j2 <= j3) {
            z10 = true;
        }
        this.d = z10;
        this.f13469e = z10 ? j2 : j3;
    }

    @Override // kotlin.collections.m
    public final long d() {
        long j2 = this.f13469e;
        if (j2 != this.c) {
            this.f13469e = this.f13468b + j2;
        } else {
            if (!this.d) {
                throw new NoSuchElementException();
            }
            this.d = false;
        }
        return j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d;
    }
}
