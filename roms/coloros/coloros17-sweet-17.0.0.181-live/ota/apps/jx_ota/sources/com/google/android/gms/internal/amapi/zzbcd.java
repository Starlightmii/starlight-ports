package com.google.android.gms.internal.amapi;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzbcd implements zzazs {
    private static final byte[] zza = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    private zzbcd() {
        throw null;
    }

    private static boolean zzc(byte b4) {
        return b4 < 32 || b4 >= 126 || b4 == 37;
    }

    @Override // com.google.android.gms.internal.amapi.zzazs
    public final /* bridge */ /* synthetic */ Object zza(byte[] bArr) {
        int i9 = 0;
        while (true) {
            int length = bArr.length;
            if (i9 >= length) {
                return new String(bArr, 0);
            }
            byte b4 = bArr[i9];
            if (b4 < 32 || b4 >= 126 || (b4 == 37 && i9 + 2 < length)) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
                int i10 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i10 >= length2) {
                        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
                    }
                    int i11 = i10 + 1;
                    if (bArr[i10] == 37 && i10 + 2 < length2) {
                        try {
                            byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i11, 2, StandardCharsets.US_ASCII), 16));
                            i10 += 3;
                        } catch (NumberFormatException unused) {
                            byteBufferAllocate.put(bArr[i10]);
                            i10 = i11;
                        }
                    }
                    byteBufferAllocate.put(bArr[i10]);
                    i10 = i11;
                }
            } else {
                i9++;
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzazs
    public final /* bridge */ /* synthetic */ byte[] zzb(Object obj) {
        byte[] bytes = ((String) obj).getBytes(StandardCharsets.UTF_8);
        int i9 = 0;
        while (true) {
            int length = bytes.length;
            if (i9 >= length) {
                return bytes;
            }
            if (zzc(bytes[i9])) {
                byte[] bArr = new byte[((length - i9) * 3) + i9];
                if (i9 != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i9);
                }
                int i10 = i9;
                while (i9 < bytes.length) {
                    int i11 = i10 + 1;
                    byte b4 = bytes[i9];
                    if (zzc(b4)) {
                        bArr[i10] = 37;
                        byte[] bArr2 = zza;
                        bArr[i11] = bArr2[(b4 >> 4) & 15];
                        bArr[i10 + 2] = bArr2[b4 & 15];
                        i10 += 3;
                    } else {
                        bArr[i10] = b4;
                        i10 = i11;
                    }
                    i9++;
                }
                return Arrays.copyOf(bArr, i10);
            }
            i9++;
        }
    }

    public /* synthetic */ zzbcd(zzbce zzbceVar) {
    }
}
