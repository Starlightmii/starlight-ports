package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends c {
    public abstract Random getImpl();

    @Override // kotlin.random.c
    public int nextBits(int i9) {
        return (getImpl().nextInt() >>> (32 - i9)) & ((-i9) >> 31);
    }

    @Override // kotlin.random.c
    public boolean nextBoolean() {
        return getImpl().nextBoolean();
    }

    @Override // kotlin.random.c
    public byte[] nextBytes(byte[] array) {
        j.g(array, "array");
        getImpl().nextBytes(array);
        return array;
    }

    @Override // kotlin.random.c
    public double nextDouble() {
        return getImpl().nextDouble();
    }

    @Override // kotlin.random.c
    public float nextFloat() {
        return getImpl().nextFloat();
    }

    @Override // kotlin.random.c
    public int nextInt() {
        return getImpl().nextInt();
    }

    @Override // kotlin.random.c
    public long nextLong() {
        return getImpl().nextLong();
    }

    @Override // kotlin.random.c
    public int nextInt(int i9) {
        return getImpl().nextInt(i9);
    }
}
