package g3;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class l implements x2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6019a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6020b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(k kVar, a3.g gVar) {
        try {
            int iC = kVar.c();
            if ((iC & 65496) == 65496 || iC == 19789 || iC == 18761) {
                int iG = g(kVar);
                if (iG != -1) {
                    byte[] bArr = (byte[]) gVar.c(iG, byte[].class);
                    try {
                        return h(kVar, bArr, iG);
                    } finally {
                        gVar.g(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iC);
                return -1;
            }
        } catch (j unused) {
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType f(k kVar) {
        try {
            int iC = kVar.c();
            if (iC == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iB = (iC << 8) | kVar.b();
            if (iB == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iB2 = (iB << 8) | kVar.b();
            if (iB2 == -1991225785) {
                kVar.skip(21L);
                try {
                    return kVar.b() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (j unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iB2 == 1380533830) {
                kVar.skip(4L);
                if (((kVar.c() << 16) | kVar.c()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int iC2 = (kVar.c() << 16) | kVar.c();
                if ((iC2 & (-256)) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i7 = iC2 & 255;
                if (i7 != 88) {
                    if (i7 != 76) {
                        return ImageHeaderParser$ImageType.WEBP;
                    }
                    kVar.skip(4L);
                    return (kVar.b() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                kVar.skip(4L);
                short sB = kVar.b();
                if ((sB & 2) != 0) {
                    return ImageHeaderParser$ImageType.ANIMATED_WEBP;
                }
                return (sB & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((kVar.c() << 16) | kVar.c()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iC3 = (kVar.c() << 16) | kVar.c();
            if (iC3 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i10 = 0;
            boolean z10 = iC3 == 1635150182;
            kVar.skip(4L);
            int i11 = iB2 - 16;
            if (i11 % 4 == 0) {
                while (i10 < 5 && i11 > 0) {
                    int iC4 = (kVar.c() << 16) | kVar.c();
                    if (iC4 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (iC4 == 1635150182) {
                        z10 = true;
                    }
                    i10++;
                    i11 -= 4;
                }
            }
            return z10 ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (j unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(k kVar) {
        short sB;
        int iC;
        long j;
        long jSkip;
        do {
            short sB2 = kVar.b();
            if (sB2 == 255) {
                sB = kVar.b();
                if (sB != 218) {
                    if (sB != 217) {
                        iC = kVar.c() - 2;
                        if (sB == 225) {
                            return iC;
                        }
                        j = iC;
                        jSkip = kVar.skip(j);
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                        return -1;
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sB2));
                return -1;
            }
            return -1;
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbR = a0.c.r("Unable to skip enough data, type: ", sB, iC, ", wanted to skip: ", ", but actually skipped: ");
            sbR.append(jSkip);
            Log.d("DfltImageHeaderParser", sbR.toString());
        }
        return -1;
    }

    public static int h(k kVar, byte[] bArr, int i7) {
        ByteOrder byteOrder;
        int iA = kVar.a(bArr, i7);
        if (iA == i7) {
            short s9 = 1;
            int i10 = 0;
            byte[] bArr2 = f6019a;
            boolean z10 = bArr != null && i7 > bArr2.length;
            if (z10) {
                for (int i11 = 0; i11 < bArr2.length; i11++) {
                    if (bArr[i11] != bArr2[i11]) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10) {
                ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i7);
                short s10 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
                if (s10 != 18761) {
                    if (s10 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) s10));
                    }
                    byteOrder = ByteOrder.BIG_ENDIAN;
                } else {
                    byteOrder = ByteOrder.LITTLE_ENDIAN;
                }
                byteBuffer.order(byteOrder);
                int i12 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
                int i13 = i12 + 6;
                short s11 = byteBuffer.remaining() - i13 >= 2 ? byteBuffer.getShort(i13) : (short) -1;
                while (i10 < s11) {
                    int i14 = (i10 * 12) + i12 + 8;
                    short s12 = byteBuffer.remaining() - i14 >= 2 ? byteBuffer.getShort(i14) : (short) -1;
                    if (s12 == 274) {
                        int i15 = i14 + 2;
                        short s13 = byteBuffer.remaining() - i15 >= 2 ? byteBuffer.getShort(i15) : (short) -1;
                        if (s13 >= s9 && s13 <= 12) {
                            int i16 = i14 + 4;
                            int i17 = byteBuffer.remaining() - i16 >= 4 ? byteBuffer.getInt(i16) : -1;
                            if (i17 >= 0) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    StringBuilder sbR = a0.c.r("Got tagIndex=", i10, s12, " tagType=", " formatCode=");
                                    sbR.append((int) s13);
                                    sbR.append(" componentCount=");
                                    sbR.append(i17);
                                    Log.d("DfltImageHeaderParser", sbR.toString());
                                }
                                int i18 = i17 + f6020b[s13];
                                if (i18 <= 4) {
                                    int i19 = i14 + 8;
                                    if (i19 >= 0 && i19 <= byteBuffer.remaining()) {
                                        if (i18 >= 0 && i18 + i19 <= byteBuffer.remaining()) {
                                            if (byteBuffer.remaining() - i19 >= 2) {
                                                return byteBuffer.getShort(i19);
                                            }
                                            return -1;
                                        }
                                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                            Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) s12));
                                        }
                                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i19 + " tagType=" + ((int) s12));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) s13));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Negative tiff component count");
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) s13));
                        }
                    }
                    i10++;
                    s9 = 1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i7 + ", actually read: " + iA);
            return -1;
        }
        return -1;
    }

    @Override // x2.e
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        s3.g.c(byteBuffer, "Argument must not be null");
        return f(new r7.b(byteBuffer));
    }

    @Override // x2.e
    public final int b(ByteBuffer byteBuffer, a3.g gVar) {
        r7.b bVar = new r7.b(byteBuffer);
        s3.g.c(gVar, "Argument must not be null");
        return e(bVar, gVar);
    }

    @Override // x2.e
    public final int c(InputStream inputStream, a3.g gVar) {
        r7.c cVar = new r7.c(inputStream);
        s3.g.c(gVar, "Argument must not be null");
        return e(cVar, gVar);
    }

    @Override // x2.e
    public final ImageHeaderParser$ImageType d(InputStream inputStream) {
        return f(new r7.c(inputStream));
    }
}
