package com.allawn.cryptography.cpace;

import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.ec.EllipticCurveOverFpHelper;
import com.allawn.cryptography.ec.EllipticCurvePoint;
import com.allawn.cryptography.ec.HashingToEllipticCurves;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.SceneUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.AlgorithmParameters;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class CPaceUtil {
    private static final Object CPACE_SCENE_DATA_LOCK = new Object();
    private static final int DEFAULT_KEY_LEN = 32;
    private static final String TAG = "CPaceUtil";

    public static byte[] calculateGenerator(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, SuitesEnum suitesEnum, boolean z10) throws EncryptException, NoSuchAlgorithmException, IOException {
        HashingToEllipticCurves hashingToEllipticCurves = new HashingToEllipticCurves(suitesEnum.getValue());
        return hashingToEllipticCurves.encode(generatorString(str, bArr, bArr2, bArr3, MessageDigest.getInstance(hashingToEllipticCurves.getHashName()).getDigestLength()), str.getBytes(StandardCharsets.UTF_8), z10, false);
    }

    public static SceneData createAndSaveSceneData(CryptoCore cryptoCore, String str, String str2, NegotiationParam negotiationParam) throws ExecutionException, EncryptException, JSONException, InterruptedException, SceneNotFoundException, TimeoutException, InvalidArgumentException, IOException {
        String device = cryptoCore.getDevice();
        if (device == null) {
            throw new InvalidArgumentException("DeviceId is null");
        }
        SceneConfig sceneConfig = cryptoCore.getSceneConfig(str2);
        CPaceSceneData cPaceSceneData = new CPaceSceneData(sceneConfig.getNegotiationAlgorithm());
        SceneUtil.setSceneData(sceneConfig, cPaceSceneData);
        CPaceSession cPaceSession = new CPaceSession();
        cPaceSession.setBiz(str);
        cPaceSession.setHostname(cryptoCore.getBizHostname(str));
        cPaceSession.setDevice(device);
        cPaceSession.setScene(str2);
        cPaceSession.setNegotiationVersion(cPaceSceneData.getVersion());
        if (negotiationParam instanceof CPaceNegotiationParam) {
            CPaceNegotiationParam cPaceNegotiationParam = (CPaceNegotiationParam) negotiationParam;
            if (cPaceNegotiationParam.getCI() != null) {
                cPaceSession.setCI(cPaceNegotiationParam.getCI());
            }
            if (cPaceNegotiationParam.getSid() != null) {
                cPaceSession.setSid(cPaceNegotiationParam.getSid());
            }
            if (cPaceNegotiationParam.getAd() != null) {
                cPaceSession.setAd(cPaceNegotiationParam.getAd());
            }
        }
        int keyLength = sceneConfig.getEncryptAlgorithm() != null ? sceneConfig.getEncryptAlgorithm().getKeyLength() / 8 : 32;
        if (sceneConfig.isNeedReuse()) {
            synchronized (CPACE_SCENE_DATA_LOCK) {
                try {
                    SceneData sceneData = cryptoCore.getSceneData(str, sceneConfig.getScene());
                    if (sceneData == null || sceneData.isExpired() || !(sceneData instanceof CPaceSceneData)) {
                        LogUtil.d(TAG, "createAndSaveSceneData send a cpace message to pki server, biz is " + str);
                        cPaceSession.handshake();
                        cPaceSceneData.setEncryptKey(cPaceSession.generateEncryptSecretKey(keyLength));
                        cPaceSceneData.setMacKey(cPaceSession.generateMacSecretKey(32));
                        cryptoCore.saveSceneData(str, cPaceSceneData);
                        LogUtil.d(TAG, "createAndSaveSceneData adopt and save to cryptoCore");
                    } else {
                        cPaceSceneData = (CPaceSceneData) sceneData;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            LogUtil.d(TAG, "createAndSaveSceneData send a cpace message to pki server, biz is " + str);
            cPaceSession.handshake();
            cPaceSceneData.setEncryptKey(cPaceSession.generateEncryptSecretKey(keyLength));
            cPaceSceneData.setMacKey(cPaceSession.generateMacSecretKey(32));
        }
        return cPaceSceneData;
    }

    public static byte[] generatorString(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws IOException {
        int length = (i9 - 1) - prependLen(bArr).length;
        Charset charset = StandardCharsets.UTF_8;
        return prefixFreeCat(str.getBytes(charset), bArr, new byte[Math.max(0, length - prependLen(str.getBytes(charset)).length)], bArr2, bArr3);
    }

    private static ECParameterSpec getECParameterSpec(String str) throws InvalidParameterSpecException {
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
            algorithmParameters.init(new ECGenParameterSpec(str));
            return (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
        } catch (NoSuchAlgorithmException | InvalidParameterSpecException e3) {
            throw new InvalidParameterSpecException(e3.toString());
        }
    }

    private static BigInteger getGroupOrder(String str) throws InvalidParameterSpecException {
        try {
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(KeyUtil.EC);
            algorithmParameters.init(new ECGenParameterSpec(str));
            return ((ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class)).getOrder();
        } catch (NoSuchAlgorithmException e3) {
            throw new InvalidParameterSpecException(e3.toString());
        }
    }

    private static boolean isValid(EllipticCurve ellipticCurve, byte[] bArr) throws InvalidKeySpecException {
        byte b4 = bArr[0];
        if (b4 == 2 || b4 == 3 || b4 == 4) {
            return EllipticCurveOverFpHelper.isOnCurve(ellipticCurve, EllipticCurveOverFpHelper.decodePoint(ellipticCurve, bArr));
        }
        return false;
    }

    public static boolean lexiographicallyLarger(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int unsignedInt = Byte.toUnsignedInt(bArr[i9]);
            int unsignedInt2 = Byte.toUnsignedInt(bArr2[i9]);
            if (unsignedInt > unsignedInt2) {
                return true;
            }
            if (unsignedInt < unsignedInt2) {
                return false;
            }
        }
        return bArr.length > bArr2.length;
    }

    public static byte[] ocat(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        if (!lexiographicallyLarger(bArr, bArr2)) {
            bArr2 = bArr;
            bArr = bArr2;
        }
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] prefixFreeCat(byte[]... bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        prefixFreeCat(byteArrayOutputStream, bArr);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] prepareISK(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str2, boolean z10) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        prefixFreeCat(byteArrayOutputStream, e.l(str, "_ISK").getBytes(StandardCharsets.UTF_8), bArr, bArr2);
        if (z10) {
            ocat(bArr3, bArr4, byteArrayOutputStream);
        } else {
            byteArrayOutputStream.write(bArr3);
            byteArrayOutputStream.write(bArr4);
        }
        return messageDigest.digest(byteArrayOutputStream.toByteArray());
    }

    public static byte[] prependLen(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + 5);
        prependLen(bArr, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] sampleScalar(String str) throws InvalidParameterSpecException {
        return sampleScalar(getGroupOrder(str));
    }

    public static byte[] scalarMult(String str, byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, InvalidParameterSpecException {
        return EllipticCurvePoint.createFromEncodedPoint(getECParameterSpec(str), bArr).multiply(new BigInteger(1, bArr2)).getEncoded(false);
    }

    public static byte[] scalarMultVfy(String str, byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, InvalidParameterSpecException {
        ECParameterSpec eCParameterSpec = getECParameterSpec(str);
        if (!isValid(eCParameterSpec.getCurve(), bArr)) {
            throw new InvalidKeySpecException("point is not on curve");
        }
        EllipticCurvePoint ellipticCurvePointMultiply = EllipticCurvePoint.createFromEncodedPoint(eCParameterSpec, bArr).multiply(new BigInteger(1, bArr2));
        if (ellipticCurvePointMultiply.isGenerator()) {
            throw new InvalidKeySpecException("The new point is equal to the base point");
        }
        return ellipticCurvePointMultiply.getAffineX();
    }

    public static byte[] sampleScalar(BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 7) / 8;
        byte[] bArr = new byte[iBitLength];
        new SecureRandom().nextBytes(bArr);
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        BigInteger bigInteger3 = BigInteger.ONE;
        if (bigInteger2.compareTo(bigInteger3) >= 0 && bigInteger2.compareTo(bigInteger.subtract(bigInteger3)) < 0) {
            return bArr;
        }
        byte[] byteArray = bigInteger2.mod(bigInteger).toByteArray();
        byte[] bArr2 = new byte[iBitLength];
        int length = byteArray.length - iBitLength;
        System.arraycopy(byteArray, Math.max(length, 0), bArr2, length <= 0 ? -length : 0, Math.min(byteArray.length, iBitLength));
        return bArr2;
    }

    public static void prefixFreeCat(ByteArrayOutputStream byteArrayOutputStream, byte[]... bArr) throws IOException {
        for (byte[] bArr2 : bArr) {
            prependLen(bArr2, byteArrayOutputStream);
        }
    }

    public static void prependLen(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        int length = bArr.length;
        do {
            if (length < 128) {
                byteArrayOutputStream.write(length);
            } else {
                byteArrayOutputStream.write((length & 127) + 128);
            }
            length >>= 7;
        } while (length != 0);
        byteArrayOutputStream.write(bArr);
    }

    public static void ocat(byte[] bArr, byte[] bArr2, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (lexiographicallyLarger(bArr, bArr2)) {
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr2);
        } else {
            byteArrayOutputStream.write(bArr2);
            byteArrayOutputStream.write(bArr);
        }
    }
}
