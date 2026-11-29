package com.allawn.cryptography.teesdk;

import androidx.view.e;
import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ResultParser {
    public static final int CE_ERROR_CMD_ID_NOT_SUPPORT = 10045;
    public static final int INT_LEN = 4;
    private static final int RESULT_HEAD_LEN = 12;
    private static final int RESULT_PARAM_HEAD_LEN = 8;
    private static final String TAG = "ResultParser";

    public static class ResultParam {
        private CeMemType mCeMemType = null;
        private int mBufferLen = 0;
        private byte[] mBuffer = null;

        public byte[] getBuffer() {
            return this.mBuffer;
        }

        public int getBufferLen() {
            return this.mBufferLen;
        }

        public CeMemType getCeMemType() {
            return this.mCeMemType;
        }

        public void setBuffer(byte[] bArr) {
            this.mBuffer = bArr;
        }

        public void setBufferLen(int i9) {
            this.mBufferLen = i9;
        }

        public void setCeMemType(CeMemType ceMemType) {
            this.mCeMemType = ceMemType;
        }
    }

    public static class ResultSummary {
        private CryptoEngCmdType mMethodType = null;
        private boolean mIsExeSuccess = false;
        private int mParamsNum = 0;
        private final HashMap<CeMemType, ResultParam> mResultParamMap = new HashMap<>();
        private int mResultCode = -1;
        private String mErrorMsg = null;

        public void addResultParam(ResultParam resultParam) {
            if (resultParam == null || resultParam.getCeMemType() == null) {
                return;
            }
            this.mResultParamMap.put(resultParam.getCeMemType(), resultParam);
        }

        public String getErrorMsg() {
            return this.mErrorMsg;
        }

        public CryptoEngCmdType getMethodType() {
            return this.mMethodType;
        }

        public int getParamsNum() {
            return this.mParamsNum;
        }

        public int getResultCode() {
            return this.mResultCode;
        }

        public ResultParam getResultParam(CeMemType ceMemType) {
            if (ceMemType != null) {
                return this.mResultParamMap.get(ceMemType);
            }
            return null;
        }

        public HashMap<CeMemType, ResultParam> getResultParamMap() {
            return this.mResultParamMap;
        }

        public boolean isExeSuccess() {
            return this.mIsExeSuccess;
        }

        public void setErrorMsg(String str) {
            this.mErrorMsg = str;
        }

        public void setIsExeSuccess(boolean z10) {
            this.mIsExeSuccess = z10;
        }

        public void setMethodType(CryptoEngCmdType cryptoEngCmdType) {
            this.mMethodType = cryptoEngCmdType;
        }

        public void setParamsNum(int i9) {
            this.mParamsNum = i9;
        }

        public void setResultCode(int i9) {
            this.mResultCode = i9;
        }
    }

    public static ResultSummary parse(byte[] bArr) throws TAInterfaceException {
        if (bArr == null) {
            throw new TAInterfaceException("Unable to get data from cryptoeng");
        }
        ResultSummary resultSummary = new ResultSummary();
        int length = bArr.length;
        int i9 = 12;
        if (length < 12) {
            if (length == 4 && PackUtil.littleEndianToInt(bArr, 0) == 10045) {
                resultSummary.setErrorMsg("cryptoeng does not support function");
            } else {
                resultSummary.setErrorMsg("invalid output buffer, totalBufferLen=" + length);
            }
            return resultSummary;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 4);
        if (Util.isArrayEmpty(bArrCopyOfRange)) {
            resultSummary.setErrorMsg("methodTypeBytes is empty, totalBufferLen=" + length);
            return resultSummary;
        }
        int iByteArrayToInt = Util.byteArrayToInt(bArrCopyOfRange);
        if (iByteArrayToInt <= 0) {
            resultSummary.setErrorMsg("invalid methodTypeCode=" + iByteArrayToInt);
            return resultSummary;
        }
        CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.get(iByteArrayToInt);
        if (cryptoEngCmdType == null) {
            resultSummary.setErrorMsg("unknown methodType, methodTypeCode=" + iByteArrayToInt);
            return resultSummary;
        }
        resultSummary.setMethodType(cryptoEngCmdType);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 4, 8);
        if (Util.isArrayEmpty(bArrCopyOfRange2)) {
            resultSummary.setErrorMsg("isExeSuccessBytes is empty, totalBufferLen=" + length);
            return resultSummary;
        }
        int iByteArrayToInt2 = Util.byteArrayToInt(bArrCopyOfRange2);
        if (iByteArrayToInt2 != 0) {
            resultSummary.setResultCode(iByteArrayToInt2);
            return resultSummary;
        }
        resultSummary.setIsExeSuccess(true);
        byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr, 8, 12);
        if (Util.isArrayEmpty(bArrCopyOfRange3)) {
            resultSummary.setErrorMsg("paramsNumBytes is empty, totalBufferLen=" + length);
            return resultSummary;
        }
        int iByteArrayToInt3 = Util.byteArrayToInt(bArrCopyOfRange3);
        if (iByteArrayToInt3 > 0) {
            resultSummary.setParamsNum(iByteArrayToInt3);
            for (int i10 = 0; i10 < iByteArrayToInt3; i10++) {
                int i11 = i9 + 8;
                if (i11 >= length) {
                    resultSummary.setErrorMsg("invalid (hasParsedBytesNum+PARAM_HEAD_LEN)=" + i11 + ", totalBufferLen=" + length);
                    return resultSummary;
                }
                ResultParam resultParam = new ResultParam();
                int i12 = i9 + 4;
                byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr, i9, i12);
                if (Util.isArrayEmpty(bArrCopyOfRange4)) {
                    resultSummary.setErrorMsg("ceMemTypeBytes is empty, paramsNum=" + i10);
                    return resultSummary;
                }
                int iByteArrayToInt4 = Util.byteArrayToInt(bArrCopyOfRange4);
                CeMemType ceMemType = CeMemType.get(iByteArrayToInt4);
                if (ceMemType == null) {
                    resultSummary.setErrorMsg("unknown ceMemType, paramsNum=" + i10 + ", methodParamsTypeCode=" + iByteArrayToInt4);
                    return resultSummary;
                }
                resultParam.setCeMemType(ceMemType);
                int i13 = i9 + 8;
                byte[] bArrCopyOfRange5 = Arrays.copyOfRange(bArr, i12, i13);
                if (Util.isArrayEmpty(bArrCopyOfRange5)) {
                    resultSummary.setErrorMsg("bufferLenBytes is empty, paramsNum=" + i10);
                    return resultSummary;
                }
                int iByteArrayToInt5 = Util.byteArrayToInt(bArrCopyOfRange5);
                if (iByteArrayToInt5 > 0) {
                    resultParam.setBufferLen(iByteArrayToInt5);
                    int bufferLen = resultParam.getBufferLen();
                    int i14 = i13 + bufferLen;
                    if (i14 > length) {
                        StringBuilder sbT = e.t("bufferLenBytes is empty, paramsNum=", i10, ", hasParsedBytesNum=", i13, ", bufferLen=");
                        sbT.append(bufferLen);
                        sbT.append(", totalBufferLen=");
                        sbT.append(length);
                        resultSummary.setErrorMsg(sbT.toString());
                        return resultSummary;
                    }
                    byte[] bArrCopyOfRange6 = Arrays.copyOfRange(bArr, i13, i14);
                    if (Util.isArrayEmpty(bArrCopyOfRange6)) {
                        resultSummary.setErrorMsg("resultBuffer is empty, paramsNum=" + i10);
                        return resultSummary;
                    }
                    resultParam.setBuffer(bArrCopyOfRange6);
                    resultSummary.addResultParam(resultParam);
                    i9 = i14;
                } else {
                    LogUtil.w(TAG, "parse bufferLen is invalid, i = " + i10);
                    i9 = i12;
                }
            }
        } else {
            LogUtil.w(TAG, "parse invalid paramsNum = " + iByteArrayToInt3);
        }
        return resultSummary;
    }
}
