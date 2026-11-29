package com.allawn.cryptography.noiseprotocol;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.PackEnum;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.noiseprotocol.entity.CipherInfo;
import com.allawn.cryptography.noiseprotocol.entity.CipherStatePair;
import com.allawn.cryptography.noiseprotocol.entity.NoiseMessage;
import com.allawn.cryptography.noiseprotocol.entity.NoiseModeEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import com.allawn.cryptography.util.cbor.CborException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class Noise {
    private static final String TAG = "Noise";
    private HandshakeState mHandshakeState;
    private int mNegotiationStage;
    private PackEnum mPackFormat;
    private CipherState mReceiver;
    private CipherState mSender;
    private boolean split;

    public Noise(NoiseModeEnum noiseModeEnum, int i9) throws EncryptException {
        this(noiseModeEnum, i9, NonceModeEnum.DEFAULT);
    }

    private Object pack(NoiseMessage noiseMessage) throws EncryptException, JSONException, CborException {
        if (noiseMessage != null) {
            return this.mPackFormat == PackEnum.CBOR ? noiseMessage.toCborByteArray() : noiseMessage.toJsonString();
        }
        throw new EncryptException("missing message");
    }

    private void split() {
        if (this.mHandshakeState.hasCipherStatePair()) {
            CipherStatePair cipherStatePair = this.mHandshakeState.getCipherStatePair();
            this.mSender = cipherStatePair.getSender().copy();
            this.mReceiver = cipherStatePair.getReceiver().copy();
            this.split = true;
            this.mNegotiationStage = this.mHandshakeState.getNegotiationStage();
            this.mHandshakeState.destroy();
            this.mHandshakeState = null;
        }
    }

    public byte[] decrypt(byte[] bArr) throws EncryptException {
        return decrypt((byte[]) null, bArr);
    }

    public void destroy() {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.destroy();
            this.mHandshakeState = null;
        }
        CipherState cipherState = this.mSender;
        if (cipherState != null) {
            cipherState.destroy();
            this.mSender = null;
        }
        CipherState cipherState2 = this.mReceiver;
        if (cipherState2 != null) {
            cipherState2.destroy();
            this.mReceiver = null;
        }
    }

    public Object encrypt(byte[] bArr) throws EncryptException {
        return encrypt(null, bArr);
    }

    public int getNegotiationStage() {
        HandshakeState handshakeState = this.mHandshakeState;
        return handshakeState == null ? this.mNegotiationStage : handshakeState.getNegotiationStage();
    }

    public CipherState getReceiver() {
        return this.mReceiver;
    }

    public CipherState getSender() {
        return this.mSender;
    }

    public void initialize() throws EncryptException {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.initialize();
        }
    }

    public boolean isShouldWrite() {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState == null) {
            return false;
        }
        return handshakeState.isShouldWrite();
    }

    public boolean isSplit() {
        return this.split;
    }

    public void reKey() throws EncryptException {
        if (this.split) {
            try {
                this.mSender.reKey();
                this.mReceiver.reKey();
            } catch (EncryptException | InvalidArgumentException e3) {
                throw new EncryptException(e3);
            }
        }
    }

    public byte[] readMessage(String str) throws EncryptException {
        try {
            if (this.split) {
                throw new EncryptException("The handshake process has been completed, the negotiation function is invalid.");
            }
            HandshakeState handshakeState = this.mHandshakeState;
            if (handshakeState == null) {
                throw new EncryptException("The Noise has been destroyed.");
            }
            if (str == null) {
                throw new InvalidArgumentException("Missing handshake message");
            }
            byte[] message = handshakeState.readMessage(Message.createFromJsonString(str));
            split();
            return message;
        } catch (InvalidArgumentException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public void setCalculateFormat(int i9) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setCalculateFormat(i9);
        }
    }

    public void setLocalStaticKeyPair(KeyPair keyPair) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setS(keyPair);
        }
    }

    public void setLocalStaticPrivateKey(PrivateKey privateKey) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setLocalStaticPrivateKey(privateKey);
        }
    }

    public void setLocalStaticPublicKey(PublicKey publicKey) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setLocalStaticPublicKey(publicKey);
        }
    }

    public void setPackFormat(PackEnum packEnum) {
        this.mPackFormat = packEnum;
    }

    public void setPrologue(byte[] bArr) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setPrologue(bArr);
        }
    }

    public void setPsk(byte[] bArr) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setPsk(bArr);
        }
    }

    public void setPublicKeyFormatForTransmission(int i9, int i10) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setPublicKeyFormatForTransmission(i9, i10);
        }
    }

    public void setRSChecker(RSChecker rSChecker) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setRSChecker(rSChecker);
        }
    }

    public void setRemoteStaticPublicKey(PublicKey publicKey) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setRs(publicKey);
        }
    }

    public Object writeMessage() throws EncryptException {
        return writeMessage(null);
    }

    public Noise(NoiseModeEnum noiseModeEnum, int i9, NonceModeEnum nonceModeEnum) throws EncryptException {
        this.mNegotiationStage = -1;
        this.mHandshakeState = new HandshakeState(noiseModeEnum, nonceModeEnum, i9);
        this.split = false;
        this.mPackFormat = PackEnum.JSON;
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2) throws EncryptException {
        try {
            if (!this.split) {
                throw new EncryptException("The handshake process has not been completed, resulting in invalid decryption functions");
            }
            CipherState cipherState = this.mReceiver;
            if (cipherState == null) {
                throw new EncryptException("The Noise has been destroyed.");
            }
            if (bArr2 != null) {
                return cipherState.decryptWithAd(bArr, CipherInfo.createFromCborByteArray(bArr2));
            }
            throw new InvalidArgumentException("Cipher text is null");
        } catch (EncryptException | InvalidArgumentException | CborException e3) {
            throw new EncryptException(e3);
        }
    }

    public Object encrypt(byte[] bArr, byte[] bArr2) throws EncryptException {
        try {
            if (!this.split) {
                throw new EncryptException("The handshake process has not been completed, resulting in invalid encryption functions");
            }
            CipherState cipherState = this.mSender;
            if (cipherState != null) {
                return pack(cipherState.encryptWithAd(bArr, bArr2));
            }
            throw new EncryptException("The Noise has been destroyed.");
        } catch (CborException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public Object writeMessage(byte[] bArr) throws EncryptException {
        try {
            if (this.split) {
                throw new EncryptException("The handshake process has been completed, the negotiation function is invalid.");
            }
            HandshakeState handshakeState = this.mHandshakeState;
            if (handshakeState == null) {
                throw new EncryptException("The Noise has been destroyed.");
            }
            Object objPack = pack(handshakeState.writeMessage(bArr));
            split();
            return objPack;
        } catch (CborException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public void setLocalStaticPublicKey(PublicKey publicKey, byte[] bArr) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setLocalStaticPublicKey(publicKey, bArr);
        }
    }

    public void setLocalStaticPublicKey(X509Certificate x509Certificate) {
        HandshakeState handshakeState = this.mHandshakeState;
        if (handshakeState != null) {
            handshakeState.setLocalStaticPublicKey(x509Certificate);
        }
    }

    public byte[] decrypt(String str) throws EncryptException {
        return decrypt((byte[]) null, str);
    }

    public byte[] readMessage(byte[] bArr) throws EncryptException {
        try {
            if (!this.split) {
                HandshakeState handshakeState = this.mHandshakeState;
                if (handshakeState == null) {
                    throw new EncryptException("The Noise has been destroyed.");
                }
                if (bArr != null) {
                    byte[] message = handshakeState.readMessage(Message.createFromCborByteArray(bArr));
                    split();
                    return message;
                }
                throw new InvalidArgumentException("Missing handshake message");
            }
            throw new EncryptException("The handshake process has been completed, the negotiation function is invalid.");
        } catch (InvalidArgumentException | CborException e3) {
            throw new EncryptException(e3);
        }
    }

    public byte[] decrypt(byte[] bArr, String str) throws EncryptException {
        try {
            if (this.split) {
                CipherState cipherState = this.mReceiver;
                if (cipherState == null) {
                    throw new EncryptException("The Noise has been destroyed.");
                }
                if (str != null) {
                    return cipherState.decryptWithAd(bArr, CipherInfo.createFromJsonString(str));
                }
                throw new InvalidArgumentException("Cipher text is null");
            }
            throw new EncryptException("The handshake process has not been completed, resulting in invalid encryption and decryption functions");
        } catch (InvalidArgumentException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }
}
