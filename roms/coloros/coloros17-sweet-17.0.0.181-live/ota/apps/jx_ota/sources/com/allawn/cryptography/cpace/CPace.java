package com.allawn.cryptography.cpace;

import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.ec.HashingSuites;
import java.io.IOException;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CPace {
    private static final String DSI_HEADER = "OPlus-Mobile-Security-CPace";
    private boolean isOrderOrNot;
    private ADChecker mADChecker;
    private byte[] mAd;
    private byte[] mCI;
    private final HashingSuites mHashingSuites;
    private byte[] mISK;
    private byte[] mLocalMsg;
    private byte[] mPri;
    private byte[] mPrs;
    private byte[] mSid;
    private final SuitesEnum mSuites;

    public interface ADChecker {
        void check(byte[] bArr, CPace cPace) throws EncryptException;
    }

    public CPace() {
        SuitesEnum suitesEnum = SuitesEnum.P256XMD_SHA256_SSWU_NU;
        this.mSuites = suitesEnum;
        this.mHashingSuites = HashingSuites.create(suitesEnum.getValue());
        this.isOrderOrNot = true;
        this.mAd = new byte[0];
        this.mCI = new byte[0];
        this.mSid = new byte[0];
    }

    private void checkMsgLength(byte[] bArr, int i9, int[] iArr) throws EncryptException {
        String str;
        if (bArr == null || bArr.length < i9 + 2) {
            StringBuilder sb2 = new StringBuilder("Message length error: ");
            if (bArr == null) {
                str = "message is null";
            } else {
                str = "length is " + bArr.length;
            }
            sb2.append(str);
            throw new EncryptException(sb2.toString());
        }
        int i10 = bArr[0];
        if ((i10 & 128) != 0) {
            throw new EncryptException(e.f(i10, "Point length error: "));
        }
        if ((i10 & 127) != i9) {
            throw new EncryptException(e.f(i10, "Point length error: "));
        }
        int i11 = i9 + 1;
        leb128Decode(bArr, i11, iArr);
        int i12 = iArr[0];
        int i13 = iArr[1];
        if (bArr.length != i11 + i12 + i13) {
            throw new EncryptException(e.f(i13, "AD length error: length is "));
        }
    }

    private byte[] createMSG(byte[] bArr) throws EncryptException {
        try {
            if (bArr == null) {
                throw new IllegalArgumentException("the prs parameter must be non-null");
            }
            if (bArr.length == 0) {
                throw new IllegalArgumentException("the prs parameter must not be empty");
            }
            byte[] bArrCalculateGenerator = CPaceUtil.calculateGenerator(DSI_HEADER + this.mHashingSuites.getSuitesName(), bArr, this.mCI, this.mSid, this.mSuites, false);
            this.mPri = CPaceUtil.sampleScalar(this.mHashingSuites.getEllipticCurveName());
            return CPaceUtil.prefixFreeCat(CPaceUtil.scalarMult(this.mHashingSuites.getEllipticCurveName(), bArrCalculateGenerator, this.mPri), this.mAd);
        } catch (EncryptException | IOException | NoSuchAlgorithmException | InvalidKeySpecException | InvalidParameterSpecException e3) {
            throw new EncryptException(e3);
        }
    }

    private byte[] dismantlingMsg(byte[] bArr, byte[] bArr2) throws EncryptException {
        int length = bArr2.length;
        int[] iArr = new int[2];
        checkMsgLength(bArr, length, iArr);
        int i9 = iArr[0];
        int i10 = iArr[1];
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr, length + 1 + i9, bArr3, 0, i10);
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return bArr3;
    }

    private byte[] generateKey(byte[] bArr, boolean z10) throws EncryptException {
        byte[] bArr2 = new byte[(this.mHashingSuites.getKeyLength() * 2) + 1];
        byte[] bArrDismantlingMsg = dismantlingMsg(bArr, bArr2);
        ADChecker aDChecker = this.mADChecker;
        if (aDChecker != null) {
            aDChecker.check(bArrDismantlingMsg, this);
        }
        return generateKey(bArr, bArr2, z10);
    }

    private static void leb128Decode(byte[] bArr, int i9, int[] iArr) {
        int i10 = 0;
        int iPow = 0;
        while (i10 < bArr.length) {
            byte b4 = bArr[i9 + i10];
            iPow = (int) ((Math.pow(128.0d, i10) * ((double) (b4 & 127))) + ((double) iPow));
            if ((b4 & 128) == 0) {
                break;
            } else {
                i10++;
            }
        }
        iArr[0] = i10 + 1;
        iArr[1] = iPow;
    }

    public void clear() {
        byte[] bArr = this.mPri;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            this.mPri = null;
        }
        byte[] bArr2 = this.mLocalMsg;
        if (bArr2 != null) {
            Arrays.fill(bArr2, (byte) 0);
            this.mLocalMsg = null;
        }
        byte[] bArr3 = this.mISK;
        if (bArr3 != null) {
            Arrays.fill(bArr3, (byte) 0);
            this.mISK = null;
        }
    }

    public byte[] deriveISK(byte[] bArr, boolean z10) throws EncryptException {
        return generateKey(bArr, z10);
    }

    public byte[] generateMsg() throws EncryptException {
        byte[] bArrCreateMSG = createMSG(this.mPrs);
        this.mLocalMsg = bArrCreateMSG;
        return bArrCreateMSG;
    }

    public byte[] getISK() {
        return this.mISK;
    }

    public byte[] getMsg1() throws EncryptException {
        byte[] bArrCreateMSG = createMSG(this.mPrs);
        this.mLocalMsg = bArrCreateMSG;
        return bArrCreateMSG;
    }

    public byte[] readMsg1AndGetMsg2(byte[] bArr) throws EncryptException {
        byte[] bArr2 = new byte[(this.mHashingSuites.getKeyLength() * 2) + 1];
        byte[] bArrDismantlingMsg = dismantlingMsg(bArr, bArr2);
        ADChecker aDChecker = this.mADChecker;
        if (aDChecker != null) {
            aDChecker.check(bArrDismantlingMsg, this);
        }
        this.mLocalMsg = createMSG(this.mPrs);
        generateKey(bArr, bArr2, false);
        return this.mLocalMsg;
    }

    public byte[] readMsg2(byte[] bArr) throws EncryptException {
        return generateKey(bArr, true);
    }

    public void setADChecker(ADChecker aDChecker) {
        this.mADChecker = aDChecker;
    }

    public void setAd(byte[] bArr) {
        if (bArr == null) {
            this.mAd = new byte[0];
        } else {
            this.mAd = (byte[]) bArr.clone();
        }
    }

    public void setCI(byte[] bArr) {
        if (bArr == null) {
            this.mCI = new byte[0];
        } else {
            this.mCI = (byte[]) bArr.clone();
        }
    }

    public void setOrderOrNot(boolean z10) {
        this.isOrderOrNot = z10;
    }

    public void setPrs(byte[] bArr) {
        if (bArr == null) {
            this.mPrs = null;
        } else {
            this.mPrs = (byte[]) bArr.clone();
        }
    }

    public void setSid(byte[] bArr) {
        if (bArr == null) {
            this.mSid = new byte[0];
        } else {
            this.mSid = (byte[]) bArr.clone();
        }
    }

    private byte[] generateKey(byte[] bArr, byte[] bArr2, boolean z10) throws EncryptException {
        byte[] bArr3;
        byte[] bArr4;
        try {
            byte[] bArrScalarMultVfy = CPaceUtil.scalarMultVfy(this.mHashingSuites.getEllipticCurveName(), bArr2, this.mPri);
            if (bArrScalarMultVfy.length != 0 && new BigInteger(bArrScalarMultVfy).signum() != 0) {
                String str = DSI_HEADER + this.mHashingSuites.getSuitesName();
                byte[] bArr5 = this.mLocalMsg;
                if (z10) {
                    bArr3 = bArr;
                    bArr4 = bArr5;
                } else {
                    bArr4 = bArr;
                    bArr3 = bArr5;
                }
                byte[] bArrPrepareISK = CPaceUtil.prepareISK(str, this.mSid, bArrScalarMultVfy, bArr4, bArr3, this.mHashingSuites.getHashName(), this.isOrderOrNot);
                this.mISK = bArrPrepareISK;
                return bArrPrepareISK;
            }
            throw new EncryptException("ScalarMultVfy results is empty or zero value");
        } catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException | InvalidParameterSpecException e3) {
            throw new EncryptException(e3);
        }
    }
}
