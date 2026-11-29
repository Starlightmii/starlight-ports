package com.oplus.ota.downloader.util.attestation;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
class AttestationApplicationId$ByteArrayComparator implements Comparator<byte[]>, Serializable {
    private static final long serialVersionUID = 1;

    private AttestationApplicationId$ByteArrayComparator() {
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iCompare = Integer.compare(bArr.length, bArr2.length);
        if (iCompare != 0) {
            return iCompare;
        }
        for (int i9 = 0; i9 < bArr.length; i9++) {
            iCompare = Byte.compare(bArr[i9], bArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return iCompare;
    }
}
