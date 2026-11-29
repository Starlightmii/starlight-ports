package com.allawn.cryptography.entity;

import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.nio.charset.StandardCharsets;
import java.security.Key;

/* JADX INFO: loaded from: classes.dex */
public class CryptoParameters {
    private final byte[] IV;
    private final byte[] aad;
    private final AlgorithmEnum algorithm;
    private final int authTagLen;
    private final byte[] cryptoText;
    private final String info;
    private final Key key;

    public enum AlgorithmEnum {
        AES_GCM_NOPADDING { // from class: com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum.1
            @Override // com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum
            public String getName() {
                return "AES/GCM/NoPadding";
            }
        },
        AES_CTR_NOPADDING { // from class: com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum.2
            @Override // com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum
            public String getName() {
                return AesUtil.TRANSFORMATION;
            }
        },
        AES_CBC_PKCS5PADDING { // from class: com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum.3
            @Override // com.allawn.cryptography.entity.CryptoParameters.AlgorithmEnum
            public String getName() {
                return "AES/CBC/PKCS5Padding";
            }
        };

        public static AlgorithmEnum getAlgorithm(String str) {
            if (str.equals("AES/GCM/NoPadding")) {
                return AES_GCM_NOPADDING;
            }
            if (str.equals(AesUtil.TRANSFORMATION)) {
                return AES_CTR_NOPADDING;
            }
            if (str.equals("AES/CBC/PKCS5Padding")) {
                return AES_CBC_PKCS5PADDING;
            }
            return null;
        }

        public abstract String getName();
    }

    public static class Builder {
        private byte[] cryptoText = null;
        private Key key = null;
        private AlgorithmEnum algorithm = null;
        private byte[] IV = null;
        private byte[] aad = null;
        private int authTagLen = 128;
        private String info = null;

        public CryptoParameters build() throws InvalidArgumentException {
            CryptoParameters cryptoParameters = new CryptoParameters(this);
            if (cryptoParameters.key == null) {
                throw new InvalidArgumentException("The key has not been set");
            }
            if (cryptoParameters.cryptoText != null) {
                return cryptoParameters;
            }
            throw new InvalidArgumentException("The cryptoText has not been set");
        }

        @Deprecated
        public Builder setAad(String str) {
            if (str != null) {
                this.aad = str.getBytes(StandardCharsets.UTF_8);
            }
            return this;
        }

        public Builder setAlgorithm(AlgorithmEnum algorithmEnum) {
            this.algorithm = algorithmEnum;
            return this;
        }

        public Builder setAuthTagLen(int i9) {
            this.authTagLen = i9;
            return this;
        }

        public Builder setCryptoText(byte[] bArr) {
            this.cryptoText = bArr;
            return this;
        }

        public Builder setIV(byte[] bArr) {
            this.IV = bArr;
            return this;
        }

        public Builder setInfo(String str) {
            this.info = str;
            return this;
        }

        public Builder setKey(Key key) {
            this.key = key;
            return this;
        }

        public Builder setAad(byte[] bArr) {
            this.aad = bArr;
            return this;
        }
    }

    public byte[] getAad() {
        return this.aad;
    }

    public AlgorithmEnum getAlgorithm() {
        return this.algorithm;
    }

    public int getAuthTagLen() {
        return this.authTagLen;
    }

    public byte[] getCryptoText() {
        return this.cryptoText;
    }

    public byte[] getIV() {
        return this.IV;
    }

    public String getInfo() {
        return this.info;
    }

    public Key getKey() {
        return this.key;
    }

    private CryptoParameters(Builder builder) {
        this.algorithm = builder.algorithm;
        this.key = builder.key;
        this.IV = builder.IV;
        this.aad = builder.aad;
        this.cryptoText = builder.cryptoText;
        this.authTagLen = builder.authTagLen;
        this.info = builder.info;
    }
}
