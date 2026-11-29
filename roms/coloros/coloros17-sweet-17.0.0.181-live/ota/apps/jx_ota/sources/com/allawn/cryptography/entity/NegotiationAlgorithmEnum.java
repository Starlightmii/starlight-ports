package com.allawn.cryptography.entity;

import com.allawn.cryptography.exception.InvalidArgumentException;

/* JADX INFO: loaded from: classes.dex */
public enum NegotiationAlgorithmEnum {
    RSA,
    EC,
    NOISE_NN,
    NOISE_NK,
    NOISE_KK,
    NOISE_IK,
    NOISE_IX,
    CPACE,
    SIGMA;

    public static NegotiationAlgorithmEnum getType(String str) throws InvalidArgumentException {
        str.getClass();
        switch (str) {
            case "EC":
                return EC;
            case "RSA":
                return RSA;
            case "CPACE":
                return CPACE;
            case "SIGMA":
                return SIGMA;
            case "NOISE_IK":
                return NOISE_IK;
            case "NOISE_IX":
                return NOISE_IX;
            case "NOISE_KK":
                return NOISE_KK;
            case "NOISE_NK":
                return NOISE_NK;
            case "NOISE_NN":
                return NOISE_NN;
            default:
                throw new InvalidArgumentException("Unexpected value: ".concat(str));
        }
    }
}
