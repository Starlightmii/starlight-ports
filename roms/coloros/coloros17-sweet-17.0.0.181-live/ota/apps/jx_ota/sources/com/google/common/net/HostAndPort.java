package com.google.common.net;

import com.google.common.base.y;
import com.google.common.primitives.h;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class HostAndPort implements Serializable {
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;

    public HostAndPort(String str, int i9, boolean z10) {
        this.host = str;
        this.port = i9;
        this.hasBracketlessColons = z10;
    }

    public static HostAndPort fromHost(String str) {
        HostAndPort hostAndPortFromString = fromString(str);
        y.i(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return hostAndPortFromString;
    }

    public static HostAndPort fromParts(String str, int i9) {
        y.e("Port out of range: %s", i9, i9 >= 0 && i9 <= 65535);
        HostAndPort hostAndPortFromString = fromString(str);
        y.i(true ^ hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return new HostAndPort(hostAndPortFromString.host, i9, hostAndPortFromString.hasBracketlessColons);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x0148  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154  */
    /* JADX WARN: Code duplicated, block: B:93:0x015b  */
    public static HostAndPort fromString(String str) {
        String str2;
        boolean z10;
        String strSubstring;
        String strSubstring2;
        int i9;
        char cCharAt;
        byte b4;
        Long lValueOf;
        byte b6;
        Integer numValueOf;
        boolean z11;
        int iIntValue;
        boolean z12;
        Integer num;
        String[] strArr;
        str.getClass();
        if (!str.startsWith("[")) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                int i10 = iIndexOf + 1;
                if (str.indexOf(58, i10) == -1) {
                    strSubstring2 = str.substring(0, iIndexOf);
                    strSubstring = str.substring(i10);
                }
                if (y.C(strSubstring)) {
                    num = -1;
                } else {
                    strSubstring.getClass();
                    if (!strSubstring.isEmpty()) {
                        if (strSubstring.charAt(0) == '-') {
                            i9 = 1;
                        } else {
                            i9 = 0;
                        }
                        if (i9 != strSubstring.length()) {
                            int i11 = i9 + 1;
                            cCharAt = strSubstring.charAt(i9);
                            if (cCharAt < 128) {
                                b4 = h.f6681a[cCharAt];
                            } else {
                                byte[] bArr = h.f6681a;
                                b4 = -1;
                            }
                            if (b4 < 0 && b4 < 10) {
                                long j2 = -b4;
                                long j3 = 10;
                                long j4 = Long.MIN_VALUE / j3;
                                while (true) {
                                    if (i11 >= strSubstring.length()) {
                                        if (i9 == 0) {
                                            if (j2 != Long.MIN_VALUE) {
                                                lValueOf = Long.valueOf(-j2);
                                                break;
                                            }
                                            break;
                                        }
                                        lValueOf = Long.valueOf(j2);
                                        break;
                                    }
                                    int i12 = i11 + 1;
                                    char cCharAt2 = strSubstring.charAt(i11);
                                    if (cCharAt2 < 128) {
                                        b6 = h.f6681a[cCharAt2];
                                    } else {
                                        byte[] bArr2 = h.f6681a;
                                        b6 = -1;
                                    }
                                    if (b6 >= 0 && b6 < 10 && j2 >= j4) {
                                        long j10 = j2 * j3;
                                        String str3 = strSubstring;
                                        long j11 = b6;
                                        if (j10 >= j11 - Long.MIN_VALUE) {
                                            j2 = j10 - j11;
                                            i11 = i12;
                                            strSubstring = str3;
                                        }
                                    }
                                    lValueOf = null;
                                    break;
                                }
                            }
                            lValueOf = null;
                            break;
                        }
                        lValueOf = null;
                        break;
                    }
                    lValueOf = null;
                    break;
                    if (lValueOf == null && lValueOf.longValue() == lValueOf.intValue()) {
                        numValueOf = Integer.valueOf(lValueOf.intValue());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    y.i(z11, "Unparseable port number: %s", str);
                    iIntValue = numValueOf.intValue();
                    if (iIntValue >= 0 || iIntValue > 65535) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    y.i(z12, "Port number out of range: %s", str);
                    num = numValueOf;
                }
                return new HostAndPort(str2, num.intValue(), z10);
            }
            str2 = str;
            z10 = iIndexOf >= 0;
            strSubstring = null;
            if (y.C(strSubstring)) {
                num = -1;
            } else {
                strSubstring.getClass();
                if (!strSubstring.isEmpty()) {
                    lValueOf = null;
                    break;
                }
                if (strSubstring.charAt(0) == '-') {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                if (i9 != strSubstring.length()) {
                    int i13 = i9 + 1;
                    cCharAt = strSubstring.charAt(i9);
                    if (cCharAt < 128) {
                        b4 = h.f6681a[cCharAt];
                    } else {
                        byte[] bArr3 = h.f6681a;
                        b4 = -1;
                    }
                    if (b4 < 0) {
                        lValueOf = null;
                        break;
                    }
                    lValueOf = null;
                    break;
                }
                lValueOf = null;
                break;
                if (lValueOf == null) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                y.i(z11, "Unparseable port number: %s", str);
                iIntValue = numValueOf.intValue();
                if (iIntValue >= 0) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                y.i(z12, "Port number out of range: %s", str);
                num = numValueOf;
            }
            return new HostAndPort(str2, num.intValue(), z10);
        }
        y.i(str.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", str);
        int iIndexOf2 = str.indexOf(58);
        int iLastIndexOf = str.lastIndexOf(93);
        y.i(iIndexOf2 > -1 && iLastIndexOf > iIndexOf2, "Invalid bracketed host/port: %s", str);
        String strSubstring3 = str.substring(1, iLastIndexOf);
        int i14 = iLastIndexOf + 1;
        if (i14 == str.length()) {
            strArr = new String[]{strSubstring3, ""};
        } else {
            y.i(str.charAt(i14) == ':', "Only a colon may follow a close bracket: %s", str);
            int i15 = iLastIndexOf + 2;
            for (int i16 = i15; i16 < str.length(); i16++) {
                y.i(Character.isDigit(str.charAt(i16)), "Port must be numeric: %s", str);
            }
            strArr = new String[]{strSubstring3, str.substring(i15)};
        }
        strSubstring2 = strArr[0];
        strSubstring = strArr[1];
        str2 = strSubstring2;
        z10 = false;
        if (y.C(strSubstring)) {
            num = -1;
        } else {
            strSubstring.getClass();
            if (!strSubstring.isEmpty()) {
                lValueOf = null;
                break;
            }
            if (strSubstring.charAt(0) == '-') {
                i9 = 1;
            } else {
                i9 = 0;
            }
            if (i9 != strSubstring.length()) {
                int i17 = i9 + 1;
                cCharAt = strSubstring.charAt(i9);
                if (cCharAt < 128) {
                    b4 = h.f6681a[cCharAt];
                } else {
                    byte[] bArr4 = h.f6681a;
                    b4 = -1;
                }
                if (b4 < 0) {
                    lValueOf = null;
                    break;
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
            if (lValueOf == null) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            y.i(z11, "Unparseable port number: %s", str);
            iIntValue = numValueOf.intValue();
            if (iIntValue >= 0) {
                z12 = false;
            } else {
                z12 = false;
            }
            y.i(z12, "Port number out of range: %s", str);
            num = numValueOf;
        }
        return new HostAndPort(str2, num.intValue(), z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HostAndPort)) {
            return false;
        }
        HostAndPort hostAndPort = (HostAndPort) obj;
        return Objects.equals(this.host, hostAndPort.host) && this.port == hostAndPort.port;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        y.q(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int i9) {
        return hasPort() ? this.port : i9;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    public int hashCode() {
        return Objects.hash(this.host, Integer.valueOf(this.port));
    }

    public HostAndPort requireBracketsForIPv6() {
        y.i(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            sb2.append('[');
            sb2.append(this.host);
            sb2.append(']');
        } else {
            sb2.append(this.host);
        }
        if (hasPort()) {
            sb2.append(':');
            sb2.append(this.port);
        }
        return sb2.toString();
    }

    public HostAndPort withDefaultPort(int i9) {
        y.g(i9 >= 0 && i9 <= 65535);
        return hasPort() ? this : new HostAndPort(this.host, i9, this.hasBracketlessColons);
    }
}
