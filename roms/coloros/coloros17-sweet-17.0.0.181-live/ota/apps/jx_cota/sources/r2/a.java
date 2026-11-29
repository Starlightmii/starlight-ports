package r2;

import com.coui.appcompat.progressbar.q;
import com.oplus.compat.cryptoeng.CryptoengNative;
import com.oplus.hardware.cryptoeng.CryptoEngManager;
import com.oplus.os.OplusBuild;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashMap;
import n.f;
import x1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8499a = true;

    public static boolean a(X509Certificate x509Certificate) throws Throwable {
        int i7;
        int i10;
        String str;
        int i11;
        s2.a aVar;
        s2.a aVar2 = s2.a.PKI_CAL_TYPE_T;
        byte[] encoded = x509Certificate.getEncoded();
        byte[] bArrG = null;
        try {
            if (d.t(encoded)) {
                StringBuilder sb = new StringBuilder("getParamBuffer methodParamType = ");
                sb.append(aVar2);
                sb.append(", paramBuffer = ");
                sb.append(encoded == null ? null : new String(encoded, StandardCharsets.UTF_8));
                t2.b.d("MethodBuffer", sb.toString());
            } else {
                byte[] bArrS = d.s(aVar2.f8854a);
                byte[] bArrS2 = d.s(encoded.length);
                if (d.t(bArrS) || d.t(encoded) || d.t(bArrS2)) {
                    t2.b.d("MethodBuffer", "getParamBuffer at least one array is empty");
                } else {
                    bArrG = t2.d.g(t2.d.g(bArrS, bArrS2), encoded);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (d.t(bArrG)) {
            t2.b.d("MethodBuffer", "appendBytes bytes is empty");
            i7 = 0;
            bArrG = null;
        } else {
            i7 = 1;
        }
        int i12 = 10;
        byte[] bArrG2 = t2.d.g(t2.d.g(t2.d.g(d.s(okio.a.a(10)), d.s(10000)), d.s(i7)), bArrG);
        byte[] bArrB = b(bArrG2);
        String str2 = "pkiCertVerify";
        if (d.t(bArrB)) {
            t2.b.a("Util", "parse buffer is empty");
        } else {
            if (!Arrays.equals(bArrG2, bArrB)) {
                androidx.appcompat.widget.a aVar3 = null;
                if (d.t(bArrB)) {
                    t2.b.a("ResultParser", "parse buffer is empty");
                    i10 = 10;
                    str = "pkiCertVerify";
                } else {
                    androidx.appcompat.widget.a aVar4 = new androidx.appcompat.widget.a();
                    int length = bArrB.length;
                    int i13 = 12;
                    if (length >= 12) {
                        int i14 = 0;
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrB, 0, 4);
                        if (d.t(bArrCopyOfRange)) {
                            i10 = 10;
                            str = "pkiCertVerify";
                            t2.b.d("ResultParser", "parse methodTypeBytes is empty");
                        } else {
                            int iB = d.b(bArrCopyOfRange);
                            if (iB > 0) {
                                int[] iArrD = f.d(13);
                                int length2 = iArrD.length;
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= length2) {
                                        i10 = i12;
                                        i11 = 0;
                                        break;
                                    }
                                    i11 = iArrD[i15];
                                    i10 = i12;
                                    if (okio.a.a(i11) == iB) {
                                        break;
                                    }
                                    i15++;
                                    i12 = i10;
                                }
                                if (i11 != 0) {
                                    aVar4.f641b = i11;
                                    byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrB, 4, 8);
                                    if (d.t(bArrCopyOfRange2)) {
                                        str = "pkiCertVerify";
                                        t2.b.d("ResultParser", "parse isExeSuccessBytes is empty");
                                    } else {
                                        int iB2 = d.b(bArrCopyOfRange2);
                                        if (iB2 == 0) {
                                            aVar4.f640a = true;
                                            byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArrB, 8, 12);
                                            if (d.t(bArrCopyOfRange3)) {
                                                str = "pkiCertVerify";
                                                t2.b.d("ResultParser", "parse paramsNumBytes is empty");
                                            } else {
                                                int iB3 = d.b(bArrCopyOfRange3);
                                                if (iB3 > 0) {
                                                    int i16 = 0;
                                                    while (true) {
                                                        if (i16 >= iB3) {
                                                            str = str2;
                                                        } else {
                                                            int i17 = i13 + 8;
                                                            if (i17 < length) {
                                                                q qVar = new q(14, false);
                                                                qVar.f3684b = aVar3;
                                                                int i18 = i13 + 4;
                                                                byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArrB, i13, i18);
                                                                if (d.t(bArrCopyOfRange4)) {
                                                                    str = str2;
                                                                    t2.b.d("ResultParser", "parse CeMemTypeBytes is empty i = " + i16);
                                                                } else {
                                                                    int iB4 = d.b(bArrCopyOfRange4);
                                                                    s2.a[] aVarArrValues = s2.a.values();
                                                                    int length3 = aVarArrValues.length;
                                                                    while (true) {
                                                                        if (i14 >= length3) {
                                                                            str = str2;
                                                                            aVar = null;
                                                                            break;
                                                                        }
                                                                        int i19 = length3;
                                                                        aVar = aVarArrValues[i14];
                                                                        str = str2;
                                                                        if (aVar.f8854a == iB4) {
                                                                            break;
                                                                        }
                                                                        i14++;
                                                                        length3 = i19;
                                                                        str2 = str;
                                                                    }
                                                                    if (aVar != null) {
                                                                        qVar.f3684b = aVar;
                                                                        byte[] bArrCopyOfRange5 = Arrays.copyOfRange(bArrB, i18, i17);
                                                                        if (d.t(bArrCopyOfRange5)) {
                                                                            t2.b.d("ResultParser", "parse bufferLenBytes is empty i = " + i16);
                                                                        } else {
                                                                            int iB5 = d.b(bArrCopyOfRange5);
                                                                            if (iB5 > 0) {
                                                                                int i20 = i17 + iB5;
                                                                                if (i20 > length) {
                                                                                    StringBuilder sbR = a0.c.r("parse bufferLenBytes is empty i = ", i16, i17, ", hasParsedBytesNum = ", ", bufferlen = ");
                                                                                    sbR.append(iB5);
                                                                                    sbR.append(", totalBufferNum = ");
                                                                                    sbR.append(length);
                                                                                    t2.b.d("ResultParser", sbR.toString());
                                                                                } else if (d.t(Arrays.copyOfRange(bArrB, i17, i20))) {
                                                                                    t2.b.d("ResultParser", "parse resultBuffer is empty i = " + i16);
                                                                                } else {
                                                                                    s2.a aVar5 = (s2.a) qVar.f3684b;
                                                                                    if (aVar5 != null) {
                                                                                        ((HashMap) aVar4.f642c).put(aVar5, qVar);
                                                                                    }
                                                                                    i13 = i20;
                                                                                }
                                                                            } else {
                                                                                t2.b.d("ResultParser", "parse bufferLen is invalid, i = " + i16);
                                                                                i13 = i18;
                                                                            }
                                                                            i16++;
                                                                            str2 = str;
                                                                            aVar3 = null;
                                                                            i14 = 0;
                                                                        }
                                                                    } else {
                                                                        t2.b.d("ResultParser", "parse ceMemType is null, i = " + i16);
                                                                    }
                                                                }
                                                            } else {
                                                                str = str2;
                                                                t2.b.d("ResultParser", "parse invalid (hasParsedBytesNum + RESULT_PARAM_HEAD_LEN) = " + i17 + ", totalBufferNum = " + length);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    str = "pkiCertVerify";
                                                    t2.b.d("ResultParser", "parse invalid paramsNum = " + iB3);
                                                }
                                            }
                                        } else {
                                            str = "pkiCertVerify";
                                            t2.b.b("ResultParser", "parse exeResultCode = " + iB2);
                                        }
                                    }
                                } else {
                                    str = "pkiCertVerify";
                                    t2.b.d("ResultParser", "parse invalid methodType is null");
                                }
                            } else {
                                i10 = 10;
                                str = "pkiCertVerify";
                                t2.b.d("ResultParser", "parse invalid methodTypeCode = " + iB);
                            }
                        }
                        aVar3 = null;
                    } else {
                        i10 = 10;
                        str = "pkiCertVerify";
                        t2.b.a("ResultParser", "parse totalBufferNum = " + length);
                    }
                    aVar3 = aVar4;
                }
                if (aVar3 != null) {
                    int i21 = aVar3.f641b;
                    if (i21 == 0) {
                        t2.b.d("Util", "isMethodExecuteSuccess resultMethodType is null");
                    } else {
                        if (okio.a.a(i21) == 10009) {
                            return aVar3.f640a;
                        }
                        t2.b.d("Util", "isMethodExecuteSuccess resultMethodType = " + okio.a.w(i21) + ", methodType = " + okio.a.w(i10));
                    }
                }
                throw new c(c(str));
            }
            t2.b.a("Util", "ta unsupported");
        }
        throw new c(c("pkiCertVerify"));
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArrT;
        int i7;
        if (bArr == null) {
            return null;
        }
        if (b.f8500b == null) {
            synchronized (b.class) {
                try {
                    if (b.f8500b == null) {
                        b.f8500b = new b(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b.f8500b.getClass();
        try {
            bArrT = (OplusBuild.getOplusOSVERSION() < 26 || ((i7 = OplusBuild.VERSION.SDK_VERSION) <= 29 && (i7 != 29 || OplusBuild.VERSION.SDK_SUB_VERSION < 31))) ? b.t(bArr) : CryptoEngManager.getInstance().cryptoEngCommand(bArr);
        } catch (NoClassDefFoundError e10) {
            t2.b.b("SystemChannel", "processCmdV2 error. " + e10);
            bArrT = b.t(bArr);
        }
        if (bArrT == null && f8499a) {
            try {
                if (OplusBuild.getOplusOSVERSION() >= 22) {
                    bArrT = com.bumptech.glide.c.p(bArr);
                } else if (OplusBuild.getOplusOSVERSION() >= 19) {
                    bArrT = CryptoengNative.processCmdV2(bArr);
                } else {
                    t2.b.a("CryptoEngCmd", "The api only supports os version 11.0 and above");
                }
            } catch (Exception e11) {
                a0.c.x("processCmdV2 error. ", e11, "CryptoEngCmd");
                f8499a = false;
            } catch (NoClassDefFoundError unused) {
                t2.b.a("CryptoEngCmd", "processCmdV2 error, NoClassDefFound.");
                f8499a = false;
            }
        }
        return bArrT;
    }

    public static String c(String str) {
        return a0.c.o("Failed to call the ", str, " function of the ta program and returned an abnormal result.");
    }
}
