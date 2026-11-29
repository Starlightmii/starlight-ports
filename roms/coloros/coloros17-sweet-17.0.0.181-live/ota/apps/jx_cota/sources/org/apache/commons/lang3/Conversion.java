package org.apache.commons.lang3;

import java.util.UUID;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class Conversion {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean[] TTTT = {true, true, true, true};
    private static final boolean[] FTTT = {false, true, true, true};
    private static final boolean[] TFTT = {true, false, true, true};
    private static final boolean[] FFTT = {false, false, true, true};
    private static final boolean[] TTFT = {true, true, false, true};
    private static final boolean[] FTFT = {false, true, false, true};
    private static final boolean[] TFFT = {true, false, false, true};
    private static final boolean[] FFFT = {false, false, false, true};
    private static final boolean[] TTTF = {true, true, true, false};
    private static final boolean[] FTTF = {false, true, true, false};
    private static final boolean[] TFTF = {true, false, true, false};
    private static final boolean[] FFTF = {false, false, true, false};
    private static final boolean[] TTFF = {true, true, false, false};
    private static final boolean[] FTFF = {false, true, false, false};
    private static final boolean[] TFFF = {true, false, false, false};
    private static final boolean[] FFFF = {false, false, false, false};

    public static char binaryBeMsb0ToHexDigit(boolean[] zArr) {
        return binaryBeMsb0ToHexDigit(zArr, 0);
    }

    public static byte binaryToByte(boolean[] zArr, int i7, byte b10, int i10, int i11) {
        if ((zArr.length == 0 && i7 == 0) || i11 == 0) {
            return b10;
        }
        if ((i11 - 1) + i10 >= 8) {
            throw new IllegalArgumentException("nBools-1+dstPos is greater or equal to than 8");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 + i10;
            b10 = (byte) ((b10 & (~(1 << i13))) | ((zArr[i12 + i7] ? 1 : 0) << i13));
        }
        return b10;
    }

    public static char binaryToHexDigit(boolean[] zArr) {
        return binaryToHexDigit(zArr, 0);
    }

    public static char binaryToHexDigitMsb0_4bits(boolean[] zArr) {
        return binaryToHexDigitMsb0_4bits(zArr, 0);
    }

    public static int binaryToInt(boolean[] zArr, int i7, int i10, int i11, int i12) {
        if ((zArr.length == 0 && i7 == 0) || i12 == 0) {
            return i10;
        }
        if ((i12 - 1) + i11 >= 32) {
            throw new IllegalArgumentException("nBools-1+dstPos is greater or equal to than 32");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i13 + i11;
            i10 = (i10 & (~(1 << i14))) | ((zArr[i13 + i7] ? 1 : 0) << i14);
        }
        return i10;
    }

    public static long binaryToLong(boolean[] zArr, int i7, long j, int i10, int i11) {
        if ((zArr.length == 0 && i7 == 0) || i11 == 0) {
            return j;
        }
        if ((i11 - 1) + i10 >= 64) {
            throw new IllegalArgumentException("nBools-1+dstPos is greater or equal to than 64");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 + i10;
            j = (j & (~(1 << i13))) | ((zArr[i12 + i7] ? 1L : 0L) << i13);
        }
        return j;
    }

    public static short binaryToShort(boolean[] zArr, int i7, short s9, int i10, int i11) {
        if ((zArr.length == 0 && i7 == 0) || i11 == 0) {
            return s9;
        }
        if ((i11 - 1) + i10 >= 16) {
            throw new IllegalArgumentException("nBools-1+dstPos is greater or equal to than 16");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 + i10;
            s9 = (short) ((s9 & (~(1 << i13))) | ((zArr[i12 + i7] ? 1 : 0) << i13));
        }
        return s9;
    }

    public static int byteArrayToInt(byte[] bArr, int i7, int i10, int i11, int i12) {
        if ((bArr.length == 0 && i7 == 0) || i12 == 0) {
            return i10;
        }
        if (a0.c.h(i12, 1, 8, i11) >= 32) {
            throw new IllegalArgumentException("(nBytes-1)*8+dstPos is greater or equal to than 32");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = (i13 * 8) + i11;
            i10 = (i10 & (~(255 << i14))) | ((bArr[i13 + i7] & 255) << i14);
        }
        return i10;
    }

    public static long byteArrayToLong(byte[] bArr, int i7, long j, int i10, int i11) {
        if ((bArr.length == 0 && i7 == 0) || i11 == 0) {
            return j;
        }
        if (a0.c.h(i11, 1, 8, i10) >= 64) {
            throw new IllegalArgumentException("(nBytes-1)*8+dstPos is greater or equal to than 64");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 8) + i10;
            j = (j & (~(255 << i13))) | ((((long) bArr[i12 + i7]) & 255) << i13);
        }
        return j;
    }

    public static short byteArrayToShort(byte[] bArr, int i7, short s9, int i10, int i11) {
        if ((bArr.length == 0 && i7 == 0) || i11 == 0) {
            return s9;
        }
        if (a0.c.h(i11, 1, 8, i10) >= 16) {
            throw new IllegalArgumentException("(nBytes-1)*8+dstPos is greater or equal to than 16");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 8) + i10;
            s9 = (short) ((s9 & (~(255 << i13))) | ((bArr[i12 + i7] & 255) << i13));
        }
        return s9;
    }

    public static UUID byteArrayToUuid(byte[] bArr, int i7) {
        if (bArr.length - i7 >= 16) {
            return new UUID(byteArrayToLong(bArr, i7, 0L, 0, 8), byteArrayToLong(bArr, i7 + 8, 0L, 0, 8));
        }
        throw new IllegalArgumentException("Need at least 16 bytes for UUID");
    }

    public static boolean[] byteToBinary(byte b10, int i7, boolean[] zArr, int i10, int i11) {
        if (i11 != 0) {
            if ((i11 - 1) + i7 >= 8) {
                throw new IllegalArgumentException("nBools-1+srcPos is greater or equal to than 8");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i10 + i12;
                boolean z10 = true;
                if (((b10 >> (i12 + i7)) & 1) == 0) {
                    z10 = false;
                }
                zArr[i13] = z10;
            }
        }
        return zArr;
    }

    public static String byteToHex(byte b10, int i7, String str, int i10, int i11) {
        if (i11 == 0) {
            return str;
        }
        if (a0.c.h(i11, 1, 4, i7) >= 8) {
            throw new IllegalArgumentException("(nHexs-1)*4+srcPos is greater or equal to than 8");
        }
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (b10 >> ((i12 * 4) + i7)) & 15;
            int i14 = i10 + i12;
            if (i14 == length) {
                length++;
                sb.append(intToHexDigit(i13));
            } else {
                sb.setCharAt(i14, intToHexDigit(i13));
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    public static boolean[] hexDigitMsb0ToBinary(char c5) {
        switch (c5) {
            case '0':
                return (boolean[]) FFFF.clone();
            case '1':
                return (boolean[]) FFFT.clone();
            case '2':
                return (boolean[]) FFTF.clone();
            case '3':
                return (boolean[]) FFTT.clone();
            case '4':
                return (boolean[]) FTFF.clone();
            case '5':
                return (boolean[]) FTFT.clone();
            case '6':
                return (boolean[]) FTTF.clone();
            case '7':
                return (boolean[]) FTTT.clone();
            case '8':
                return (boolean[]) TFFF.clone();
            case '9':
                return (boolean[]) TFFT.clone();
            default:
                switch (c5) {
                    case 'A':
                        return (boolean[]) TFTF.clone();
                    case 'B':
                        return (boolean[]) TFTT.clone();
                    case 'C':
                        return (boolean[]) TTFF.clone();
                    case 'D':
                        return (boolean[]) TTFT.clone();
                    case 'E':
                        return (boolean[]) TTTF.clone();
                    case 'F':
                        return (boolean[]) TTTT.clone();
                    default:
                        switch (c5) {
                            case 'a':
                                return (boolean[]) TFTF.clone();
                            case 'b':
                                return (boolean[]) TFTT.clone();
                            case 'c':
                                return (boolean[]) TTFF.clone();
                            case 'd':
                                return (boolean[]) TTFT.clone();
                            case 'e':
                                return (boolean[]) TTTF.clone();
                            case 'f':
                                return (boolean[]) TTTT.clone();
                            default:
                                throw new IllegalArgumentException("Cannot interpret '" + c5 + "' as a hexadecimal digit");
                        }
                }
        }
    }

    public static int hexDigitMsb0ToInt(char c5) {
        switch (c5) {
            case '0':
                return 0;
            case '1':
                return 8;
            case '2':
                return 4;
            case '3':
                return 12;
            case '4':
                return 2;
            case '5':
                return 10;
            case '6':
                return 6;
            case '7':
                return 14;
            case '8':
                return 1;
            case '9':
                return 9;
            default:
                switch (c5) {
                    case 'A':
                        return 5;
                    case 'B':
                        return 13;
                    case 'C':
                        return 3;
                    case 'D':
                        return 11;
                    case 'E':
                        return 7;
                    case 'F':
                        return 15;
                    default:
                        switch (c5) {
                            case 'a':
                                return 5;
                            case 'b':
                                return 13;
                            case 'c':
                                return 3;
                            case 'd':
                                return 11;
                            case 'e':
                                return 7;
                            case 'f':
                                return 15;
                            default:
                                throw new IllegalArgumentException("Cannot interpret '" + c5 + "' as a hexadecimal digit");
                        }
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    public static boolean[] hexDigitToBinary(char c5) {
        switch (c5) {
            case '0':
                return (boolean[]) FFFF.clone();
            case '1':
                return (boolean[]) TFFF.clone();
            case '2':
                return (boolean[]) FTFF.clone();
            case '3':
                return (boolean[]) TTFF.clone();
            case '4':
                return (boolean[]) FFTF.clone();
            case '5':
                return (boolean[]) TFTF.clone();
            case '6':
                return (boolean[]) FTTF.clone();
            case '7':
                return (boolean[]) TTTF.clone();
            case '8':
                return (boolean[]) FFFT.clone();
            case '9':
                return (boolean[]) TFFT.clone();
            default:
                switch (c5) {
                    case 'A':
                        return (boolean[]) FTFT.clone();
                    case 'B':
                        return (boolean[]) TTFT.clone();
                    case 'C':
                        return (boolean[]) FFTT.clone();
                    case 'D':
                        return (boolean[]) TFTT.clone();
                    case 'E':
                        return (boolean[]) FTTT.clone();
                    case 'F':
                        return (boolean[]) TTTT.clone();
                    default:
                        switch (c5) {
                            case 'a':
                                return (boolean[]) FTFT.clone();
                            case 'b':
                                return (boolean[]) TTFT.clone();
                            case 'c':
                                return (boolean[]) FFTT.clone();
                            case 'd':
                                return (boolean[]) TFTT.clone();
                            case 'e':
                                return (boolean[]) FTTT.clone();
                            case 'f':
                                return (boolean[]) TTTT.clone();
                            default:
                                throw new IllegalArgumentException("Cannot interpret '" + c5 + "' as a hexadecimal digit");
                        }
                }
        }
    }

    public static int hexDigitToInt(char c5) {
        int iDigit = Character.digit(c5, 16);
        if (iDigit >= 0) {
            return iDigit;
        }
        throw new IllegalArgumentException("Cannot interpret '" + c5 + "' as a hexadecimal digit");
    }

    public static byte hexToByte(String str, int i7, byte b10, int i10, int i11) {
        if (i11 == 0) {
            return b10;
        }
        if (a0.c.h(i11, 1, 4, i10) >= 8) {
            throw new IllegalArgumentException("(nHexs-1)*4+dstPos is greater or equal to than 8");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 4) + i10;
            b10 = (byte) ((b10 & (~(15 << i13))) | ((hexDigitToInt(str.charAt(i12 + i7)) & 15) << i13));
        }
        return b10;
    }

    public static int hexToInt(String str, int i7, int i10, int i11, int i12) {
        if (i12 == 0) {
            return i10;
        }
        if (a0.c.h(i12, 1, 4, i11) >= 32) {
            throw new IllegalArgumentException("(nHexs-1)*4+dstPos is greater or equal to than 32");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = (i13 * 4) + i11;
            i10 = (i10 & (~(15 << i14))) | ((hexDigitToInt(str.charAt(i13 + i7)) & 15) << i14);
        }
        return i10;
    }

    public static long hexToLong(String str, int i7, long j, int i10, int i11) {
        if (i11 == 0) {
            return j;
        }
        if (a0.c.h(i11, 1, 4, i10) >= 64) {
            throw new IllegalArgumentException("(nHexs-1)*4+dstPos is greater or equal to than 64");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 4) + i10;
            j = (j & (~(15 << i13))) | ((((long) hexDigitToInt(str.charAt(i12 + i7))) & 15) << i13);
        }
        return j;
    }

    public static short hexToShort(String str, int i7, short s9, int i10, int i11) {
        if (i11 == 0) {
            return s9;
        }
        if (a0.c.h(i11, 1, 4, i10) >= 16) {
            throw new IllegalArgumentException("(nHexs-1)*4+dstPos is greater or equal to than 16");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 4) + i10;
            s9 = (short) ((s9 & (~(15 << i13))) | ((hexDigitToInt(str.charAt(i12 + i7)) & 15) << i13));
        }
        return s9;
    }

    public static long intArrayToLong(int[] iArr, int i7, long j, int i10, int i11) {
        if ((iArr.length == 0 && i7 == 0) || i11 == 0) {
            return j;
        }
        if (a0.c.h(i11, 1, 32, i10) >= 64) {
            throw new IllegalArgumentException("(nInts-1)*32+dstPos is greater or equal to than 64");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 32) + i10;
            j = (j & (~(4294967295 << i13))) | ((((long) iArr[i12 + i7]) & 4294967295L) << i13);
        }
        return j;
    }

    public static boolean[] intToBinary(int i7, int i10, boolean[] zArr, int i11, int i12) {
        if (i12 != 0) {
            if ((i12 - 1) + i10 >= 32) {
                throw new IllegalArgumentException("nBools-1+srcPos is greater or equal to than 32");
            }
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = i11 + i13;
                boolean z10 = true;
                if (((i7 >> (i13 + i10)) & 1) == 0) {
                    z10 = false;
                }
                zArr[i14] = z10;
            }
        }
        return zArr;
    }

    public static byte[] intToByteArray(int i7, int i10, byte[] bArr, int i11, int i12) {
        if (i12 != 0) {
            if (a0.c.h(i12, 1, 8, i10) >= 32) {
                throw new IllegalArgumentException("(nBytes-1)*8+srcPos is greater or equal to than 32");
            }
            for (int i13 = 0; i13 < i12; i13++) {
                bArr[i11 + i13] = (byte) ((i7 >> ((i13 * 8) + i10)) & 255);
            }
        }
        return bArr;
    }

    public static String intToHex(int i7, int i10, String str, int i11, int i12) {
        if (i12 == 0) {
            return str;
        }
        if (a0.c.h(i12, 1, 4, i10) >= 32) {
            throw new IllegalArgumentException("(nHexs-1)*4+srcPos is greater or equal to than 32");
        }
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = (i7 >> ((i13 * 4) + i10)) & 15;
            int i15 = i11 + i13;
            if (i15 == length) {
                length++;
                sb.append(intToHexDigit(i14));
            } else {
                sb.setCharAt(i15, intToHexDigit(i14));
            }
        }
        return sb.toString();
    }

    public static char intToHexDigit(int i7) {
        char cForDigit = Character.forDigit(i7, 16);
        if (cForDigit != 0) {
            return cForDigit;
        }
        throw new IllegalArgumentException(okio.a.f(i7, "nibble value not between 0 and 15: "));
    }

    public static char intToHexDigitMsb0(int i7) {
        switch (i7) {
            case 0:
                return '0';
            case 1:
                return '8';
            case 2:
                return '4';
            case 3:
                return 'c';
            case 4:
                return '2';
            case 5:
                return 'a';
            case 6:
                return '6';
            case 7:
                return 'e';
            case 8:
                return '1';
            case 9:
                return '9';
            case 10:
                return '5';
            case 11:
                return 'd';
            case 12:
                return '3';
            case 13:
                return 'b';
            case 14:
                return '7';
            case 15:
                return 'f';
            default:
                throw new IllegalArgumentException(okio.a.f(i7, "nibble value not between 0 and 15: "));
        }
    }

    public static short[] intToShortArray(int i7, int i10, short[] sArr, int i11, int i12) {
        if (i12 != 0) {
            if (a0.c.h(i12, 1, 16, i10) >= 32) {
                throw new IllegalArgumentException("(nShorts-1)*16+srcPos is greater or equal to than 32");
            }
            for (int i13 = 0; i13 < i12; i13++) {
                sArr[i11 + i13] = (short) ((i7 >> ((i13 * 16) + i10)) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            }
        }
        return sArr;
    }

    public static boolean[] longToBinary(long j, int i7, boolean[] zArr, int i10, int i11) {
        if (i11 != 0) {
            if ((i11 - 1) + i7 >= 64) {
                throw new IllegalArgumentException("nBools-1+srcPos is greater or equal to than 64");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                zArr[i10 + i12] = (1 & (j >> (i12 + i7))) != 0;
            }
        }
        return zArr;
    }

    public static byte[] longToByteArray(long j, int i7, byte[] bArr, int i10, int i11) {
        if (i11 != 0) {
            if (a0.c.h(i11, 1, 8, i7) >= 64) {
                throw new IllegalArgumentException("(nBytes-1)*8+srcPos is greater or equal to than 64");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i10 + i12] = (byte) (255 & (j >> ((i12 * 8) + i7)));
            }
        }
        return bArr;
    }

    public static String longToHex(long j, int i7, String str, int i10, int i11) {
        if (i11 == 0) {
            return str;
        }
        if (a0.c.h(i11, 1, 4, i7) >= 64) {
            throw new IllegalArgumentException("(nHexs-1)*4+srcPos is greater or equal to than 64");
        }
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (int) ((j >> ((i12 * 4) + i7)) & 15);
            int i14 = i10 + i12;
            if (i14 == length) {
                length++;
                sb.append(intToHexDigit(i13));
            } else {
                sb.setCharAt(i14, intToHexDigit(i13));
            }
        }
        return sb.toString();
    }

    public static int[] longToIntArray(long j, int i7, int[] iArr, int i10, int i11) {
        if (i11 != 0) {
            if (a0.c.h(i11, 1, 32, i7) >= 64) {
                throw new IllegalArgumentException("(nInts-1)*32+srcPos is greater or equal to than 64");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                iArr[i10 + i12] = (int) (j >> ((i12 * 32) + i7));
            }
        }
        return iArr;
    }

    public static short[] longToShortArray(long j, int i7, short[] sArr, int i10, int i11) {
        if (i11 != 0) {
            if (a0.c.h(i11, 1, 16, i7) >= 64) {
                throw new IllegalArgumentException("(nShorts-1)*16+srcPos is greater or equal to than 64");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                sArr[i10 + i12] = (short) (WebSocketProtocol.PAYLOAD_SHORT_MAX & (j >> ((i12 * 16) + i7)));
            }
        }
        return sArr;
    }

    public static int shortArrayToInt(short[] sArr, int i7, int i10, int i11, int i12) {
        if ((sArr.length == 0 && i7 == 0) || i12 == 0) {
            return i10;
        }
        if (a0.c.h(i12, 1, 16, i11) >= 32) {
            throw new IllegalArgumentException("(nShorts-1)*16+dstPos is greater or equal to than 32");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = (i13 * 16) + i11;
            i10 = (i10 & (~(Settings.DEFAULT_INITIAL_WINDOW_SIZE << i14))) | ((sArr[i13 + i7] & 65535) << i14);
        }
        return i10;
    }

    public static long shortArrayToLong(short[] sArr, int i7, long j, int i10, int i11) {
        if ((sArr.length == 0 && i7 == 0) || i11 == 0) {
            return j;
        }
        if (a0.c.h(i11, 1, 16, i10) >= 64) {
            throw new IllegalArgumentException("(nShorts-1)*16+dstPos is greater or equal to than 64");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 16) + i10;
            j = (j & (~(WebSocketProtocol.PAYLOAD_SHORT_MAX << i13))) | ((((long) sArr[i12 + i7]) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << i13);
        }
        return j;
    }

    public static boolean[] shortToBinary(short s9, int i7, boolean[] zArr, int i10, int i11) {
        if (i11 != 0) {
            if ((i11 - 1) + i7 >= 16) {
                throw new IllegalArgumentException("nBools-1+srcPos is greater or equal to than 16");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i10 + i12;
                boolean z10 = true;
                if (((s9 >> (i12 + i7)) & 1) == 0) {
                    z10 = false;
                }
                zArr[i13] = z10;
            }
        }
        return zArr;
    }

    public static byte[] shortToByteArray(short s9, int i7, byte[] bArr, int i10, int i11) {
        if (i11 != 0) {
            if (a0.c.h(i11, 1, 8, i7) >= 16) {
                throw new IllegalArgumentException("(nBytes-1)*8+srcPos is greater or equal to than 16");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i10 + i12] = (byte) ((s9 >> ((i12 * 8) + i7)) & 255);
            }
        }
        return bArr;
    }

    public static String shortToHex(short s9, int i7, String str, int i10, int i11) {
        if (i11 == 0) {
            return str;
        }
        if (a0.c.h(i11, 1, 4, i7) >= 16) {
            throw new IllegalArgumentException("(nHexs-1)*4+srcPos is greater or equal to than 16");
        }
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (s9 >> ((i12 * 4) + i7)) & 15;
            int i14 = i10 + i12;
            if (i14 == length) {
                length++;
                sb.append(intToHexDigit(i13));
            } else {
                sb.setCharAt(i14, intToHexDigit(i13));
            }
        }
        return sb.toString();
    }

    public static byte[] uuidToByteArray(UUID uuid, byte[] bArr, int i7, int i10) {
        if (i10 != 0) {
            if (i10 > 16) {
                throw new IllegalArgumentException("nBytes is greater than 16");
            }
            longToByteArray(uuid.getMostSignificantBits(), 0, bArr, i7, Math.min(i10, 8));
            if (i10 >= 8) {
                longToByteArray(uuid.getLeastSignificantBits(), 0, bArr, i7 + 8, i10 - 8);
            }
        }
        return bArr;
    }

    public static char binaryBeMsb0ToHexDigit(boolean[] zArr, int i7) {
        if (Integer.compareUnsigned(i7, zArr.length) >= 0) {
            if (zArr.length == 0) {
                throw new IllegalArgumentException("Cannot convert an empty array.");
            }
            throw new IndexOutOfBoundsException(i7 + " is not within array length " + zArr.length);
        }
        int length = (zArr.length - 1) - i7;
        if (3 <= length && zArr[length - 3]) {
            if (zArr[length - 2]) {
                if (zArr[length - 1]) {
                    return zArr[length] ? 'f' : 'e';
                }
                return zArr[length] ? 'd' : 'c';
            }
            if (zArr[length - 1]) {
                return zArr[length] ? 'b' : 'a';
            }
            return zArr[length] ? '9' : '8';
        }
        if (2 <= length && zArr[length - 2]) {
            if (zArr[length - 1]) {
                return zArr[length] ? '7' : '6';
            }
            return zArr[length] ? '5' : '4';
        }
        if (1 > length || !zArr[length - 1]) {
            return zArr[length] ? '1' : '0';
        }
        return zArr[length] ? '3' : '2';
    }

    public static char binaryToHexDigit(boolean[] zArr, int i7) {
        if (zArr.length == 0) {
            throw new IllegalArgumentException("Cannot convert an empty array.");
        }
        int i10 = i7 + 3;
        if (zArr.length > i10 && zArr[i10]) {
            if (zArr[i7 + 2]) {
                if (zArr[i7 + 1]) {
                    return zArr[i7] ? 'f' : 'e';
                }
                return zArr[i7] ? 'd' : 'c';
            }
            if (zArr[i7 + 1]) {
                return zArr[i7] ? 'b' : 'a';
            }
            return zArr[i7] ? '9' : '8';
        }
        int i11 = i7 + 2;
        if (zArr.length > i11 && zArr[i11]) {
            if (zArr[i7 + 1]) {
                return zArr[i7] ? '7' : '6';
            }
            return zArr[i7] ? '5' : '4';
        }
        int i12 = i7 + 1;
        if (zArr.length <= i12 || !zArr[i12]) {
            return zArr[i7] ? '1' : '0';
        }
        return zArr[i7] ? '3' : '2';
    }

    public static char binaryToHexDigitMsb0_4bits(boolean[] zArr, int i7) {
        if (zArr.length > 8) {
            throw new IllegalArgumentException("src.length>8: src.length=" + zArr.length);
        }
        if (zArr.length - i7 < 4) {
            throw new IllegalArgumentException("src.length-srcPos<4: src.length=" + zArr.length + ", srcPos=" + i7);
        }
        if (zArr[i7 + 3]) {
            if (zArr[i7 + 2]) {
                if (zArr[i7 + 1]) {
                    return zArr[i7] ? 'f' : '7';
                }
                return zArr[i7] ? 'b' : '3';
            }
            if (zArr[i7 + 1]) {
                return zArr[i7] ? 'd' : '5';
            }
            return zArr[i7] ? '9' : '1';
        }
        if (zArr[i7 + 2]) {
            if (zArr[i7 + 1]) {
                return zArr[i7] ? 'e' : '6';
            }
            return zArr[i7] ? 'a' : '2';
        }
        if (zArr[i7 + 1]) {
            return zArr[i7] ? 'c' : '4';
        }
        return zArr[i7] ? '8' : '0';
    }
}
