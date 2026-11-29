package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.util.Base64Utils;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class AesUtil {
    private static final CryptoParameters.AlgorithmEnum CRYPTO_ALGORITHM = CryptoParameters.AlgorithmEnum.AES_CTR_NOPADDING;
    public static final int IV_SIZE = 16;
    public static final String TRANSFORMATION = "AES/CTR/NoPadding";

    /* JADX INFO: renamed from: com.allawn.cryptography.algorithm.AesUtil$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$allawn$cryptography$entity$CryptoParameters$AlgorithmEnum;

        static {
            int[] iArr = new int[CryptoParameters.AlgorithmEnum.values().length];
            $SwitchMap$com$allawn$cryptography$entity$CryptoParameters$AlgorithmEnum = iArr;
            try {
                iArr[CryptoParameters.AlgorithmEnum.AES_CTR_NOPADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$CryptoParameters$AlgorithmEnum[CryptoParameters.AlgorithmEnum.AES_CBC_PKCS5PADDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$CryptoParameters$AlgorithmEnum[CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Deprecated
    public static String decrypt(String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, new SecretKeySpec(Base64Utils.decodeFromString(str2), EncryptEnum.AES.name()), new IvParameterSpec(Base64Utils.decodeFromString(str3)));
        return new String(cipher.doFinal(Base64Utils.decodeFromString(str)), StandardCharsets.UTF_8);
    }

    @Deprecated
    public static String encrypt(String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, new SecretKeySpec(Base64Utils.decodeFromString(str2), EncryptEnum.AES.name()), new IvParameterSpec(Base64Utils.decodeFromString(str3)));
        return Base64Utils.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)));
    }

    public static String generateIv() {
        return generateIv(16);
    }

    public static String generateIv(int i9) {
        byte[] bArr = new byte[i9];
        new SecureRandom().nextBytes(bArr);
        return Base64Utils.encodeToString(bArr);
    }

    public static byte[] decrypt(CryptoParameters cryptoParameters) throws EncryptException {
        try {
            if (cryptoParameters != null) {
                if (cryptoParameters.getIV() != null) {
                    if (!(cryptoParameters.getKey() instanceof SecretKey)) {
                        throw new InvalidKeyException("Only supports 'SecretKey' type, not '" + cryptoParameters.getKey().getClass().getName() + "'. Please reset a SecretKey.");
                    }
                    SecretKey secretKey = (SecretKey) cryptoParameters.getKey();
                    CryptoParameters.AlgorithmEnum algorithm = CRYPTO_ALGORITHM;
                    if (cryptoParameters.getAlgorithm() != null) {
                        algorithm = cryptoParameters.getAlgorithm();
                    }
                    Cipher cipher = Cipher.getInstance(algorithm.getName());
                    int i9 = AnonymousClass1.$SwitchMap$com$allawn$cryptography$entity$CryptoParameters$AlgorithmEnum[algorithm.ordinal()];
                    if (i9 == 1 || i9 == 2) {
                        cipher.init(2, secretKey, new IvParameterSpec(cryptoParameters.getIV()));
                    } else if (i9 == 3) {
                        cipher.init(2, secretKey, new GCMParameterSpec(cryptoParameters.getAuthTagLen(), cryptoParameters.getIV()));
                        if (cryptoParameters.getAad() != null) {
                            cipher.updateAAD(cryptoParameters.getAad());
                        }
                    } else {
                        throw new InvalidAlgorithmException(algorithm.name());
                    }
                    return cipher.doFinal(cryptoParameters.getCryptoText());
                }
                throw new InvalidArgumentException("iv is null");
            }
            throw new InvalidArgumentException("cryptoParameters is null");
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e3) {
            throw new EncryptException(e3);
        }
    }

    public static CipherContainer encrypt(CryptoParameters cryptoParameters) throws EncryptException {
        try {
            if (cryptoParameters != null) {
                if (!(cryptoParameters.getKey() instanceof SecretKey)) {
                    throw new InvalidKeyException("Only supports 'SecretKey' type, not '" + cryptoParameters.getKey().getClass().getName() + "'. Please reset a SecretKey.");
                }
                SecretKey secretKey = (SecretKey) cryptoParameters.getKey();
                CryptoParameters.AlgorithmEnum algorithm = CRYPTO_ALGORITHM;
                if (cryptoParameters.getAlgorithm() != null) {
                    algorithm = cryptoParameters.getAlgorithm();
                }
                CryptoParameters.AlgorithmEnum algorithmEnum = CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING;
                if (algorithm == algorithmEnum) {
                    if (cryptoParameters.getAuthTagLen() != 128 && cryptoParameters.getIV() == null) {
                        throw new InvalidArgumentException("authentication tag bit-length must be set at the same time as IV, currently iv is not set");
                    }
                    if (cryptoParameters.getAuthTagLen() <= 0 || cryptoParameters.getAuthTagLen() % 8 != 0) {
                        throw new InvalidArgumentException("authentication tag bit-length must be a multiple of 8 and not zero or negative");
                    }
                }
                Cipher cipher = Cipher.getInstance(algorithm.getName());
                if (cryptoParameters.getIV() != null) {
                    int i9 = AnonymousClass1.$SwitchMap$com$allawn$cryptography$entity$CryptoParameters$AlgorithmEnum[algorithm.ordinal()];
                    if (i9 == 1 || i9 == 2) {
                        cipher.init(1, secretKey, new IvParameterSpec(cryptoParameters.getIV()));
                    } else if (i9 == 3) {
                        cipher.init(1, secretKey, new GCMParameterSpec(cryptoParameters.getAuthTagLen(), cryptoParameters.getIV()));
                    } else {
                        throw new InvalidAlgorithmException(algorithm.name());
                    }
                } else {
                    cipher.init(1, secretKey);
                }
                if (algorithm == algorithmEnum && cryptoParameters.getAad() != null) {
                    cipher.updateAAD(cryptoParameters.getAad());
                }
                return new CipherContainer(cipher.doFinal(cryptoParameters.getCryptoText()), cipher.getIV());
            }
            throw new InvalidArgumentException("cryptoParameters is null");
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e3) {
            throw new EncryptException(e3);
        }
    }
}
