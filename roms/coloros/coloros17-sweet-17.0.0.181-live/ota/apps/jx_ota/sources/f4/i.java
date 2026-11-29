package f4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f8811b;

    public i(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f8811b = bArr;
    }

    @Override // f4.h
    public final byte[] a() {
        return this.f8811b;
    }
}
