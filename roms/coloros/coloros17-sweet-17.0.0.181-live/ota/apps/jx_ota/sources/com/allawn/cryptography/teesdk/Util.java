package com.allawn.cryptography.teesdk;

import com.allawn.cryptography.digitalenvelope.EciesDigitalEnvelopeUtil;
import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CertType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Util {
    private static final String TAG = "Util";

    private Util() {
    }

    public static byte[] booleanToByteArray(boolean z10) {
        byte[] byteArray = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeBoolean(z10);
                    byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        dataOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e3) {
            LogUtil.e(TAG, "booleanToByteArray e = " + e3);
        }
        return byteArray;
    }

    public static int byteArrayToInt(byte[] bArr) {
        int i9 = -1;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    i9 = dataInputStream.readInt();
                    dataInputStream.close();
                    byteArrayInputStream.close();
                } catch (Throwable th) {
                    try {
                        dataInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e3) {
            LogUtil.e(TAG, "byteArrayToInt: e = " + e3);
        }
        return i9;
    }

    public static void checkSupportedOnMTK(byte[] bArr, byte[] bArr2) throws TAInterfaceException {
        if (bArr2 != null && Arrays.equals(bArr, bArr2)) {
            throw new TAInterfaceException("Cryptoeng does not support function.");
        }
    }

    private static List<CeMemType> getCertCeMemType(CertType certType) {
        ArrayList arrayList = new ArrayList();
        if (certType == CertType.ROOT_CA_CERT_LABEL) {
            arrayList.add(CeMemType.PKI_ROOT_CA_CERT_TYPE_T);
        } else if (certType == CertType.SERVICE_CA_CERT_LABEL) {
            arrayList.add(CeMemType.PKI_SERVICE_CA_CERT_TYPE_T);
        } else if (certType == CertType.DEVICE_CA_CERT_LABEL) {
            arrayList.add(CeMemType.PKI_DEVICE_CA_CERT_TYPE_T);
        } else if (certType == CertType.GROUP_DEVICE_EE_CERT_LABEL) {
            arrayList.add(CeMemType.PKI_GROUP_DEVICE_EE_CERT_TYPE_T);
        } else if (certType == CertType.ALL_CA_CERT_LABEL) {
            arrayList.add(0, CeMemType.PKI_ROOT_CA_CERT_TYPE_T);
            arrayList.add(1, CeMemType.PKI_DEVICE_CA_CERT_TYPE_T);
            arrayList.add(2, CeMemType.PKI_SERVICE_CA_CERT_TYPE_T);
        } else if (certType == CertType.DEVICE_EE_CERT_LABEL) {
            arrayList.add(CeMemType.PKI_DEVICE_EE_CERT_TYPE_T);
        }
        return arrayList;
    }

    public static List<X509Certificate> getCertificate(ResultParser.ResultSummary resultSummary, CertType certType) throws IOException, CertificateException {
        ArrayList arrayList = new ArrayList();
        Iterator<CeMemType> it = getCertCeMemType(certType).iterator();
        while (it.hasNext()) {
            ResultParser.ResultParam resultParam = resultSummary.getResultParam(it.next());
            if (resultParam != null) {
                byte[] buffer = resultParam.getBuffer();
                if (!isArrayEmpty(buffer)) {
                    arrayList.add(readCertificate(buffer));
                }
            }
        }
        return arrayList;
    }

    public static byte[] getUTF8Bytes(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e3) {
            LogUtil.w(TAG, "getUTF8Bytes UnsupportedEncodingException ue = " + e3);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeUTF(str);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        int length = byteArray.length - 2;
                        byte[] bArr = new byte[length];
                        System.arraycopy(byteArray, 2, bArr, 0, length);
                        dataOutputStream.close();
                        byteArrayOutputStream.close();
                        return bArr;
                    } catch (Throwable th) {
                        try {
                            dataOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Exception unused) {
                return new byte[0];
            }
        }
    }

    public static byte[] intToByteArray(int i9) {
        byte[] byteArray = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeInt(i9);
                    byteArray = byteArrayOutputStream.toByteArray();
                    dataOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        dataOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e3) {
            LogUtil.e(TAG, "intToByteArray e = " + e3);
        }
        return byteArray;
    }

    public static boolean isArrayEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    public static boolean isMethodExecuteSuccessV2(ResultParser.ResultSummary resultSummary, CryptoEngCmdType cryptoEngCmdType) {
        if (isParseSuccess(resultSummary, cryptoEngCmdType)) {
            return resultSummary.isExeSuccess();
        }
        return false;
    }

    public static boolean isParseSuccess(ResultParser.ResultSummary resultSummary, CryptoEngCmdType cryptoEngCmdType) {
        if (resultSummary.getErrorMsg() != null) {
            return false;
        }
        CryptoEngCmdType methodType = resultSummary.getMethodType();
        if (methodType == null) {
            resultSummary.setErrorMsg("resultMethodType is null");
            return false;
        }
        if (methodType.getCode() == cryptoEngCmdType.getCode()) {
            return true;
        }
        resultSummary.setErrorMsg("resultMethodType was unexpected, resultMethodType=" + methodType + ", methodType=" + cryptoEngCmdType);
        return false;
    }

    public static String jsonStringForEcies(int i9, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) throws JSONException {
        String strPublicKeyToPem = KeyUtil.publicKeyToPem(Base64Utils.encodeToString(bArr));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key_label", String.valueOf(i9));
        if (bArr2 != null) {
            jSONObject.put(EciesDigitalEnvelopeUtil.SALT_TAG, Base64Utils.encodeToString(bArr2));
        }
        if (bArr3 != null) {
            jSONObject.put(EciesDigitalEnvelopeUtil.INFO_TAG, Base64Utils.encodeToString(bArr3));
        }
        jSONObject.put("pub_key", strPublicKeyToPem);
        jSONObject.put("okm_len", String.valueOf(i10));
        return jSONObject.toString();
    }

    public static String jsonStringForHkdf0(String str, byte[] bArr, byte[] bArr2, int i9, int i10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("only_key_label", "0");
        jSONObject.put("key_label", str);
        jSONObject.put(EciesDigitalEnvelopeUtil.INFO_TAG, Base64Utils.encodeToString(bArr2));
        jSONObject.put(EciesDigitalEnvelopeUtil.SALT_TAG, Base64Utils.encodeToString(bArr));
        jSONObject.put("okm_len", String.valueOf(i9));
        jSONObject.put("hash", String.valueOf(i10));
        return jSONObject.toString();
    }

    public static String jsonStringForHkdf1(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("only_key_label", "1");
        jSONObject.put("key_label", str);
        return jSONObject.toString();
    }

    public static X509Certificate readCertificate(byte[] bArr) throws IOException, CertificateException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
        byteArrayInputStream.close();
        return x509Certificate;
    }
}
