package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
enum LittleEndianByteArray$JavaLittleEndianBytes {
    INSTANCE { // from class: com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes.1
        @Override // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
        public long getLongLittleEndian(byte[] bArr, int i9) {
            return hg.c.o(bArr[i9 + 7], bArr[i9 + 6], bArr[i9 + 5], bArr[i9 + 4], bArr[i9 + 3], bArr[i9 + 2], bArr[i9 + 1], bArr[i9]);
        }

        @Override // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
        public void putLongLittleEndian(byte[] bArr, int i9, long j2) {
            long j3 = 255;
            for (int i10 = 0; i10 < 8; i10++) {
                bArr[i9 + i10] = (byte) ((j2 & j3) >> (i10 * 8));
                j3 <<= 8;
            }
        }

        @Override // com.google.common.hash.LittleEndianByteArray$JavaLittleEndianBytes
        public boolean usesFastPath() {
            return false;
        }
    };

    LittleEndianByteArray$JavaLittleEndianBytes(q qVar) {
    }

    public abstract /* synthetic */ long getLongLittleEndian(byte[] bArr, int i9);

    public abstract /* synthetic */ void putLongLittleEndian(byte[] bArr, int i9, long j2);

    public abstract /* synthetic */ boolean usesFastPath();
}
