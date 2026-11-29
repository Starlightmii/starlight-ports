package a7;

import com.google.common.base.d;
import com.google.common.base.y;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f159a = new d('.');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f160b = new d(':');

    static {
        a aVar = new a();
        byte[] bArrB = b("127.0.0.1", aVar);
        if (bArrB == null) {
            Locale locale = Locale.ROOT;
            throw new IllegalArgumentException("'127.0.0.1' is not an IP string literal.");
        }
        a aVar2 = new a();
        byte[] bArrB2 = b("0.0.0.0", aVar2);
        if (bArrB2 != null) {
        } else {
            Locale locale2 = Locale.ROOT;
            throw new IllegalArgumentException("'0.0.0.0' is not an IP string literal.");
        }
    }

    public static InetAddress a(String str, byte[] bArr) {
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            if (str == null) {
                return byAddress;
            }
            y.f("Unexpected state, scope should only appear for ipv6", byAddress instanceof Inet6Address);
            Inet6Address inet6Address = (Inet6Address) byAddress;
            int length = str.length();
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (i9 <= 214748364) {
                    int i11 = i9 * 10;
                    int iDigit = Character.digit(str.charAt(i10), 10);
                    if (iDigit >= 0) {
                        i9 = i11 + iDigit;
                    }
                }
                i9 = -1;
            }
            if (i9 != -1) {
                return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), i9);
            }
            try {
                NetworkInterface byName = NetworkInterface.getByName(str);
                if (byName != null) {
                    return Inet6Address.getByAddress(inet6Address.getHostAddress(), inet6Address.getAddress(), byName);
                }
                Locale locale = Locale.ROOT;
                throw new IllegalArgumentException("No such interface: '" + str + "'");
            } catch (SocketException | UnknownHostException e3) {
                throw new IllegalArgumentException("No such interface: " + str, e3);
            }
        } catch (UnknownHostException e10) {
            throw new AssertionError(e10);
        }
    }

    public static byte[] b(String str, a aVar) {
        int i9;
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            i9 = 1;
            if (i10 >= str.length()) {
                i10 = -1;
                break;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '.') {
                z10 = true;
            } else if (cCharAt == ':') {
                if (z10) {
                    return null;
                }
                z11 = true;
            } else {
                if (cCharAt == '%') {
                    break;
                }
                if (Character.digit(cCharAt, 16) == -1) {
                    return null;
                }
            }
            i10++;
        }
        if (!z11) {
            if (z10 && i10 == -1) {
                return d(str);
            }
            return null;
        }
        if (z10) {
            int iLastIndexOf = str.lastIndexOf(58) + 1;
            String strSubstring = str.substring(0, iLastIndexOf);
            byte[] bArrD = d(str.substring(iLastIndexOf));
            str = bArrD == null ? null : strSubstring + Integer.toHexString(((bArrD[0] & 255) << 8) | (bArrD[1] & 255)) + ":" + Integer.toHexString((bArrD[3] & 255) | ((bArrD[2] & 255) << 8));
            if (str == null) {
                return null;
            }
        }
        if (i10 != -1) {
            if (aVar != null) {
                aVar.f158b = str.substring(i10 + 1);
            }
            str = str.substring(0, i10);
        }
        int iB = f160b.b(str);
        if (iB < 2 || iB > 8) {
            return null;
        }
        int i11 = iB + 1;
        int i12 = 8 - i11;
        boolean z12 = false;
        for (int i13 = 0; i13 < str.length() - 1; i13++) {
            if (str.charAt(i13) == ':' && str.charAt(i13 + 1) == ':') {
                if (z12) {
                    return null;
                }
                int i14 = i12 + 1;
                if (i13 == 0) {
                    i14 = i12 + 2;
                }
                if (i13 == str.length() - 2) {
                    i14++;
                }
                i12 = i14;
                z12 = true;
            }
        }
        if (str.charAt(0) == ':' && str.charAt(1) != ':') {
            return null;
        }
        if (str.charAt(str.length() - 1) == ':' && str.charAt(str.length() - 2) != ':') {
            return null;
        }
        if (z12 && i12 <= 0) {
            return null;
        }
        if (!z12 && i11 != 8) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        try {
            if (str.charAt(0) != ':') {
                i9 = 0;
            }
            while (i9 < str.length()) {
                int iIndexOf = str.indexOf(58, i9);
                if (iIndexOf == -1) {
                    iIndexOf = str.length();
                }
                if (str.charAt(i9) == ':') {
                    for (int i15 = 0; i15 < i12; i15++) {
                        byteBufferAllocate.putShort((short) 0);
                    }
                } else {
                    int i16 = iIndexOf - i9;
                    if (i16 <= 0 || i16 > 4) {
                        throw new NumberFormatException();
                    }
                    int iDigit = 0;
                    while (i9 < iIndexOf) {
                        iDigit = (iDigit << 4) | Character.digit(str.charAt(i9), 16);
                        i9++;
                    }
                    byteBufferAllocate.putShort((short) iDigit);
                }
                i9 = iIndexOf + 1;
            }
            return byteBufferAllocate.array();
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static byte c(int i9, int i10, String str) {
        int i11 = i10 - i9;
        if (i11 <= 0 || i11 > 3) {
            throw new NumberFormatException();
        }
        if (i11 > 1 && str.charAt(i9) == '0') {
            throw new NumberFormatException();
        }
        int i12 = 0;
        while (i9 < i10) {
            int i13 = i12 * 10;
            int iDigit = Character.digit(str.charAt(i9), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i12 = i13 + iDigit;
            i9++;
        }
        if (i12 <= 255) {
            return (byte) i12;
        }
        throw new NumberFormatException();
    }

    public static byte[] d(String str) {
        if (f159a.b(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i9 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            int iIndexOf = str.indexOf(46, i9);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i10] = c(i9, iIndexOf, str);
                i9 = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }
}
