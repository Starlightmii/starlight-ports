package kotlin.jvm.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends kotlin.collections.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f10917b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int[] array) {
        super(1);
        j.g(array, "array");
        this.f10917b = array;
    }

    @Override // kotlin.collections.m
    public final int c() {
        try {
            int[] iArr = this.f10917b;
            int i9 = this.c;
            this.c = i9 + 1;
            return iArr[i9];
        } catch (ArrayIndexOutOfBoundsException e3) {
            this.c--;
            throw new NoSuchElementException(e3.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.f10917b.length;
    }
}
