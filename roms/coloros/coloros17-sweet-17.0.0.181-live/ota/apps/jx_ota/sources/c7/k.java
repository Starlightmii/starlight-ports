package c7;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2754b;
    public final KeyStatusType c;
    public final OutputPrefixType d;

    public k(Object obj, byte[] bArr, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType) {
        this.f2753a = obj;
        this.f2754b = Arrays.copyOf(bArr, bArr.length);
        this.c = keyStatusType;
        this.d = outputPrefixType;
    }

    public final byte[] a() {
        byte[] bArr = this.f2754b;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }
}
