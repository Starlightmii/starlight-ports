package kotlin.jvm.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends kotlin.collections.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f10918b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long[] array) {
        super(2);
        j.g(array, "array");
        this.f10918b = array;
    }

    @Override // kotlin.collections.m
    public final long d() {
        try {
            long[] jArr = this.f10918b;
            int i9 = this.c;
            this.c = i9 + 1;
            return jArr[i9];
        } catch (ArrayIndexOutOfBoundsException e3) {
            this.c--;
            throw new NoSuchElementException(e3.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.f10918b.length;
    }
}
