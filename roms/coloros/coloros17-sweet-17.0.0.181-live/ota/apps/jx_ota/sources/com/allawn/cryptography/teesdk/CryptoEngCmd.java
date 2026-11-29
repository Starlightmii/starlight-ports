package com.allawn.cryptography.teesdk;

import androidx.view.e;
import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CertType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.allawn.cryptography.teesdk.type.HmacAlg;
import com.allawn.cryptography.teesdk.type.PrivKeyLabelType;
import com.allawn.cryptography.util.HexStringUtils;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import com.oplus.os.OplusBuild;
import com.oplus.os.OplusLockPatternUtils;
import com.oplusx.sysapi.cryptoeng.CryptoengNative;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class CryptoEngCmd {
    private static final int OS_11_0 = 19;
    private static final int OS_11_3 = 22;
    private static final int OS_15_0_0 = 34;
    private static final String TAG = "CryptoEngCmd";
    private static boolean sIsSysApiSupport = true;

    private static ResultParser.ResultSummary exportCertificates(CertType certType) throws TAInterfaceException {
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.CE_CMD_RUN_PKI_EXPORT_CERT;
        MethodBuffer methodBuffer = new MethodBuffer(cryptoEngCmdType);
        methodBuffer.appendIntParam(CeMemType.PKI_CERT_TYPE_T, certType.getCode());
        ResultParser.ResultSummary resultSummary = ResultParser.parse(processCmdV2(methodBuffer.buildBuffer()));
        if (Util.isMethodExecuteSuccessV2(resultSummary, cryptoEngCmdType)) {
            return resultSummary;
        }
        throw new TAInterfaceException(toExceptionStatement(cryptoEngCmdType, resultSummary));
    }

    public static int getPKICertStatus() throws TAInterfaceException {
        return runCryptoCmd(CryptoEngCmdType.CE_CMD_PKI_VERIFY);
    }

    public static int getPKIGroupCertStatus() throws TAInterfaceException {
        return runCryptoCmd(CryptoEngCmdType.CE_CMD_GROUP_PKI_VERIFY);
    }

    private static boolean isOs15() {
        return OplusBuild.VERSION.SDK_VERSION >= 34;
    }

    public static boolean pkiCertVerify(X509Certificate x509Certificate) throws TAInterfaceException, CertificateEncodingException {
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.CE_CMD_RUN_PKI_CERT_VERIFY;
        MethodBuffer methodBuffer = new MethodBuffer(cryptoEngCmdType);
        methodBuffer.appendBytesParam(CeMemType.PKI_CAL_TYPE_T, x509Certificate.getEncoded());
        byte[] bArrBuildBuffer = methodBuffer.buildBuffer();
        byte[] bArrProcessCmdV2 = processCmdV2(bArrBuildBuffer);
        Util.checkSupportedOnMTK(bArrBuildBuffer, bArrProcessCmdV2);
        ResultParser.ResultSummary resultSummary = ResultParser.parse(bArrProcessCmdV2);
        if (Util.isParseSuccess(resultSummary, cryptoEngCmdType)) {
            return resultSummary.isExeSuccess();
        }
        throw new TAInterfaceException(toExceptionStatement(cryptoEngCmdType, resultSummary));
    }

    public static byte[] pkiCommonAsk(String str, CryptoEngCmdType cryptoEngCmdType) throws TAInterfaceException {
        MethodBuffer methodBuffer = new MethodBuffer(cryptoEngCmdType);
        methodBuffer.appendStringParam(CeMemType.PKI_CAL_TYPE_T, str);
        ResultParser.ResultSummary resultSummary = ResultParser.parse(processCmdV2(methodBuffer.buildBuffer()));
        if (Util.isMethodExecuteSuccessV2(resultSummary, cryptoEngCmdType)) {
            ResultParser.ResultParam resultParam = resultSummary.getResultParam(CeMemType.PKI_RSP_TYPE_T);
            if (resultParam != null) {
                byte[] buffer = resultParam.getBuffer();
                if (!Util.isArrayEmpty(buffer)) {
                    return buffer;
                }
                resultSummary.setErrorMsg("resultParamBuffer is empty");
            } else {
                resultSummary.setErrorMsg("resultData is missing param PKI_RSP_TYPE_T");
            }
        }
        throw new TAInterfaceException(toExceptionStatement(cryptoEngCmdType, resultSummary));
    }

    public static byte[] pkiEcies(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws TAInterfaceException, JSONException {
        return pkiCommonAsk(Util.jsonStringForEcies(PrivKeyLabelType.GROUP_DEVICE_EE_PRIV_KEY_LABEL.getCode(), bArr, bArr2, bArr3, i9), CryptoEngCmdType.CE_CMD_RUN_PKI_ECIES);
    }

    public static List<X509Certificate> pkiExportCert(CertType certType) throws TAInterfaceException, IOException, CertificateException {
        return Util.getCertificate(exportCertificates(certType), certType);
    }

    public static X509Certificate pkiExportGroupDeviceCert() throws TAInterfaceException, IOException, CertificateException {
        List<X509Certificate> listPkiExportCert = pkiExportCert(CertType.GROUP_DEVICE_EE_CERT_LABEL);
        if (listPkiExportCert.size() == 1) {
            return listPkiExportCert.get(0);
        }
        throw new TAInterfaceException("pkiExportGroupDeviceCert list dimensions are not as expected: " + listPkiExportCert.size());
    }

    private static String pkiHkdf(String str) throws TAInterfaceException {
        return new String(pkiCommonAsk(str, CryptoEngCmdType.CE_CMD_RUN_PKI_HKDF), StandardCharsets.UTF_8);
    }

    public static String pkiHkdf0(String str, byte[] bArr, byte[] bArr2, int i9, HmacAlg hmacAlg) throws TAInterfaceException, JSONException {
        return pkiHkdf(Util.jsonStringForHkdf0(str, bArr, bArr2, i9, hmacAlg.getCode()));
    }

    public static String pkiHkdf1(String str) throws TAInterfaceException, JSONException {
        return pkiHkdf(Util.jsonStringForHkdf1(str));
    }

    private static byte[] processCmdV2(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrProcessCmdV2 = SystemChannel.getInstance().processCmdV2(bArr);
        if (bArrProcessCmdV2 == null && sIsSysApiSupport) {
            try {
                if (isOs15()) {
                    bArrProcessCmdV2 = new OplusLockPatternUtils().cryptoEngCommand(bArr);
                } else if (OplusBuild.getOplusOSVERSION() >= 22) {
                    bArrProcessCmdV2 = CryptoengNative.processCmdV2(bArr);
                } else if (OplusBuild.getOplusOSVERSION() >= 19) {
                    bArrProcessCmdV2 = com.oplus.compat.cryptoeng.CryptoengNative.processCmdV2(bArr);
                } else {
                    LogUtil.d(TAG, "The api only supports os version 11.0 and above");
                }
            } catch (Exception e3) {
                LogUtil.e(TAG, "processCmdV2 error. " + e3);
                sIsSysApiSupport = false;
            } catch (NoClassDefFoundError unused) {
                LogUtil.d(TAG, "processCmdV2 error, NoClassDefFound.");
                sIsSysApiSupport = false;
            }
        }
        return bArrProcessCmdV2;
    }

    private static int runCryptoCmd(CryptoEngCmdType cryptoEngCmdType) throws TAInterfaceException {
        byte[] bArrProcessCmdV2 = processCmdV2(new MethodBuffer(cryptoEngCmdType).buildBuffer());
        if (bArrProcessCmdV2 == null) {
            throw new TAInterfaceException("Unable to get data from cryptoeng");
        }
        if (bArrProcessCmdV2.length < 4) {
            throw new TAInterfaceException("Cryptoeng output error: cmdId=" + cryptoEngCmdType.getCode() + ",buffer=" + HexStringUtils.bytesToHexString(bArrProcessCmdV2));
        }
        int iLittleEndianToInt = PackUtil.littleEndianToInt(bArrProcessCmdV2, 0);
        if (iLittleEndianToInt == 10045) {
            LogUtil.e(TAG, "Cryptoeng does not support function: cmdId=" + cryptoEngCmdType.getCode());
        }
        return iLittleEndianToInt;
    }

    private static String toExceptionStatement(CryptoEngCmdType cryptoEngCmdType, ResultParser.ResultSummary resultSummary) {
        String string = "Cryptoeng function(cmd=" + cryptoEngCmdType.getCode() + ") abnormal";
        if (resultSummary != null) {
            if (resultSummary.getResultCode() != -1) {
                StringBuilder sbU = e.u(string, ", ret(");
                sbU.append(resultSummary.getResultCode());
                sbU.append(")");
                string = sbU.toString();
            }
            if (resultSummary.getErrorMsg() != null) {
                StringBuilder sbU2 = e.u(string, ", error(");
                sbU2.append(resultSummary.getErrorMsg());
                sbU2.append(")");
                string = sbU2.toString();
            }
        }
        LogUtil.e(TAG, string);
        return string;
    }
}
