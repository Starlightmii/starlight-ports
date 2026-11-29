package org.apache.commons.compress.archivers.sevenz;

import defpackage.k3;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.tukaani.xz.DeltaOptions;
import org.tukaani.xz.FinishableWrapperOutputStream;
import org.tukaani.xz.UnsupportedOptionsException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class f extends defpackage.k {
    public f() {
        super(Number.class);
    }

    private int getOptionsFromCoder(d dVar) {
        byte[] bArr = dVar.properties;
        if (bArr == null || bArr.length == 0) {
            return 1;
        }
        return (bArr[0] & 255) + 1;
    }

    @Override // defpackage.k
    public InputStream decode(String str, InputStream inputStream, long j, d dVar, byte[] bArr, int i) {
        return new DeltaOptions(getOptionsFromCoder(dVar)).getInputStream(inputStream);
    }

    @Override // defpackage.k
    public OutputStream encode(OutputStream outputStream, Object obj) throws IOException {
        try {
            return new DeltaOptions(defpackage.k.toInt(obj, 1)).getOutputStream(new FinishableWrapperOutputStream(outputStream));
        } catch (UnsupportedOptionsException e) {
            k3.y(e.getMessage());
            return null;
        }
    }

    @Override // defpackage.k
    public byte[] getOptionsAsProperties(Object obj) {
        return new byte[]{(byte) (defpackage.k.toInt(obj, 1) - 1)};
    }

    @Override // defpackage.k
    public Object getOptionsFromCoder(d dVar, InputStream inputStream) {
        return Integer.valueOf(getOptionsFromCoder(dVar));
    }
}
