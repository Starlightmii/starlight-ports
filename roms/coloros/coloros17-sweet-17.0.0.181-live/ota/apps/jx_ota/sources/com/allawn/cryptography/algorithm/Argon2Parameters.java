package com.allawn.cryptography.algorithm;

/* JADX INFO: loaded from: classes.dex */
public class Argon2Parameters {
    private static final int ARGON2_VERSION_13 = 19;
    private static final int DEFAULT_ITERATIONS = 3;
    private static final int DEFAULT_MEMORY_COST = 12;
    private static final int DEFAULT_PARALLELISM = 1;
    private static final int DEFAULT_VERSION = 19;
    private final byte[] associatedData;
    private final int iterations;
    private final int memorySizeKB;
    private final int parallelism;
    private final byte[] secret;
    private final Argon2.Argon2TypeEnum type;
    private final int version;

    public static class Builder {
        private byte[] associatedData;
        private byte[] secret;
        private final Argon2.Argon2TypeEnum type;
        private int parallelism = 1;
        private int memorySizeKB = 4096;
        private int iterations = 3;
        private int version = 19;

        public Builder(Argon2.Argon2TypeEnum argon2TypeEnum) {
            this.type = argon2TypeEnum;
        }

        private static byte[] cloneByteArray(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            return (byte[]) bArr.clone();
        }

        public Argon2Parameters build() {
            return new Argon2Parameters(this);
        }

        public Builder withAssociatedData(byte[] bArr) {
            this.associatedData = cloneByteArray(bArr);
            return this;
        }

        public Builder withIterations(int i9) {
            this.iterations = i9;
            return this;
        }

        public Builder withMemoryAsKB(int i9) {
            this.memorySizeKB = i9;
            return this;
        }

        public Builder withParallelism(int i9) {
            this.parallelism = i9;
            return this;
        }

        public Builder withSecret(byte[] bArr) {
            this.secret = cloneByteArray(bArr);
            return this;
        }
    }

    public byte[] getAssociatedData() {
        return this.associatedData;
    }

    public int getIterations() {
        return this.iterations;
    }

    public int getMemorySizeKB() {
        return this.memorySizeKB;
    }

    public int getParallelism() {
        return this.parallelism;
    }

    public byte[] getSecret() {
        return this.secret;
    }

    public Argon2.Argon2TypeEnum getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    private Argon2Parameters(Builder builder) {
        this.parallelism = builder.parallelism;
        this.memorySizeKB = builder.memorySizeKB;
        this.iterations = builder.iterations;
        this.version = builder.version;
        this.secret = builder.secret;
        this.associatedData = builder.associatedData;
        this.type = builder.type;
    }
}
