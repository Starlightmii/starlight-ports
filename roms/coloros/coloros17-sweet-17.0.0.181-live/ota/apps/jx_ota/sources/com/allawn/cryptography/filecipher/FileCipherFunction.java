package com.allawn.cryptography.filecipher;

import android.content.Context;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherFunction {
    private static final String AES_CTR_ALGORITHM = "AES/CTR/NoPadding";
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    static final int ENCRYPT_BLOCK_SIZE = 16;
    private static final int FILE_HEADER_TOTAL_LENGTH = 3;
    private static final int FORMAT_VERSION = 1;
    private static final String HEADER_ACCESS_ID = "accessId";
    private static final int IV_LENGTH = 16;
    private static final int MAX_ALLIS_LENGTH = 70;
    private static final String TAG = "FileCipherFunction";
    private static final String TAG_IV = "iv";
    private String mAccessId;
    protected final String mAlias;
    protected final Context mContext;
    private String mDekEnvelopeCipher;
    protected SecretKey mSecretKey;
    private int mStreamBufferSize = 1024;

    public FileCipherFunction(Context context, String str) {
        this.mContext = context;
        this.mAlias = str;
        init();
    }

    private void addCipherInfo(byte[] bArr, RandomAccessFile randomAccessFile) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject(this.mDekEnvelopeCipher);
        jSONObject.put(HEADER_ACCESS_ID, this.mAccessId);
        jSONObject.put("iv", Base64Utils.encodeToString(bArr));
        byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        randomAccessFile.write((byte) (length >>> 8));
        randomAccessFile.write((byte) length);
        randomAccessFile.write(bytes);
    }

    private void init() {
        if (this.mContext == null) {
            throw new NullPointerException("the context parameter must be non-null");
        }
        String str = this.mAlias;
        if (str == null) {
            throw new NullPointerException("the alias parameter must be non-null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("alias must cannot be empty");
        }
        if (this.mAlias.length() > 70) {
            throw new IllegalArgumentException("alias must be less than 70");
        }
    }

    private Cipher initCipher(SecretKey secretKey, byte[] bArr, int i9) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(i9, secretKey, new IvParameterSpec(bArr));
        return cipher;
    }

    private byte[] parseIV(byte[] bArr, RandomAccessFile randomAccessFile) throws JSONException, IOException {
        int i9 = ((bArr[1] & 255) << 8) + (bArr[2] & 255);
        byte[] bArr2 = new byte[i9];
        if (randomAccessFile.read(bArr2) == i9) {
            return Base64Utils.decodeFromString(new JSONObject(new String(bArr2, StandardCharsets.UTF_8)).getString("iv"));
        }
        throw new IOException("cipherInfo read failed!");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void decrypt(File file, File file2, int i9) throws IOException {
        if (file == null || file2 == null) {
            throw new IllegalArgumentException("the inFile and outFile must be non-null");
        }
        if (!file.exists() || !file.isFile()) {
            throw new FileNotFoundException(file.getName() + " not found or is not a regular file.");
        }
        InputStream cipherFileInputStream = getCipherFileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2, false);
            try {
                byte[] bArr = new byte[i9];
                while (true) {
                    int i10 = cipherFileInputStream.read(bArr);
                    if (-1 == i10) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        cipherFileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                    if (cipherFileInputStream != null) {
                        try {
                            cipherFileInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (cipherFileInputStream != null) {
                cipherFileInputStream.close();
            }
            throw th4;
        }
    }

    public void deleteDekData() {
        this.mSecretKey = null;
        this.mDekEnvelopeCipher = null;
        FileCipherKeyManager.deleteDekAllData(this.mContext, this.mAlias);
    }

    public void encrypt(File file, File file2, boolean z10, int i9) throws IOException {
        if (file == null || file2 == null) {
            throw new IllegalArgumentException("the inFile and outFile must be non-null");
        }
        if (!file.exists() || !file.isFile()) {
            throw new FileNotFoundException(file.getName() + " not found or is not a regular file.");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            OutputStream cipherFileOutputStream = getCipherFileOutputStream(file2, z10);
            try {
                byte[] bArr = new byte[i9];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (-1 == i10) {
                        cipherFileOutputStream.flush();
                        cipherFileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    cipherFileOutputStream.write(bArr, 0, i10);
                    try {
                        fileInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (cipherFileOutputStream != null) {
                    try {
                        cipherFileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            fileInputStream.close();
            throw th4;
        }
    }

    public void generateDek(PublicKey publicKey, long j2, boolean z10) throws EncryptException {
        if (publicKey == null) {
            throw new NullPointerException("the publicKey parameter must be non-null");
        }
        try {
            FileCipherDekResponse fileCipherDekResponseGenerateDek = FileCipherKeyManager.generateDek(this.mContext, this.mAlias, z10, publicKey, j2);
            this.mSecretKey = fileCipherDekResponseGenerateDek.getSecretKey();
            this.mDekEnvelopeCipher = fileCipherDekResponseGenerateDek.getDekEnvelope();
        } catch (EncryptException | InvalidKeyException | KeyStoreException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public InputStream getCipherFileInputStream(File file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("the file must be non-null");
        }
        RandomAccessFile randomAccessFile = null;
        try {
            if (!file.exists() || !file.isFile()) {
                throw new FileNotFoundException("File not found or is not a regular file.");
            }
            if (!isContainsDek()) {
                throw new InvalidKeyException("No dek available");
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            try {
                byte[] bArr = new byte[3];
                randomAccessFile2.seek(0L);
                if (randomAccessFile2.read(bArr) != 3) {
                    throw new IOException(file.getName() + " file header read failed!");
                }
                byte b4 = bArr[0];
                if (b4 == 1) {
                    return new FileCipherInputStream(randomAccessFile2, initCipher(this.mSecretKey, parseIV(bArr, randomAccessFile2), 2), this.mSecretKey, this.mStreamBufferSize);
                }
                throw new IOException("File header version " + ((int) b4) + " parse failed!");
            } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | JSONException e3) {
                e = e3;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused) {
                    }
                }
                throw new IOException(e);
            }
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | JSONException e10) {
            e = e10;
        }
    }

    public OutputStream getCipherFileOutputStream(File file, boolean z10) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("the file must be non-null");
        }
        RandomAccessFile randomAccessFile = null;
        try {
            if (!isContainsDek()) {
                throw new InvalidKeyException("No dek available");
            }
            if (!file.exists()) {
                z10 = false;
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            try {
                if (!z10) {
                    if (this.mAccessId != null) {
                        return getCipherFileOutputStream(randomAccessFile2);
                    }
                    throw new InvalidArgumentException("the device id must be non-null");
                }
                byte[] bArr = new byte[3];
                randomAccessFile2.seek(0L);
                if (randomAccessFile2.read(bArr) != 3) {
                    throw new IOException(file.getName() + " file header read failed!");
                }
                byte b4 = bArr[0];
                if (b4 == 1) {
                    try {
                        return getCipherFileOutputStream(randomAccessFile2, parseIV(bArr, randomAccessFile2));
                    } catch (JSONException unused) {
                        throw new IOException("File header cipher info parse failed!");
                    }
                }
                throw new IOException("File header version " + ((int) b4) + " parse failed!");
            } catch (InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
                e = e3;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw new IOException(e);
            }
        } catch (InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e10) {
            e = e10;
        }
    }

    public boolean isContainsDek() {
        if (this.mSecretKey == null || this.mDekEnvelopeCipher == null) {
            try {
                FileCipherDekResponse fileCipherDekResponseRestoreDek = FileCipherKeyManager.restoreDek(this.mContext, this.mAlias);
                if (fileCipherDekResponseRestoreDek != null) {
                    this.mSecretKey = fileCipherDekResponseRestoreDek.getSecretKey();
                    this.mDekEnvelopeCipher = fileCipherDekResponseRestoreDek.getDekEnvelope();
                }
            } catch (KeyStoreException | BadPaddingException | IllegalBlockSizeException | JSONException e3) {
                LogUtil.e(TAG, "isContainsDek restoreDek error. " + e3);
            }
        }
        return (this.mSecretKey == null || this.mDekEnvelopeCipher == null) ? false : true;
    }

    public void setAccessId(String str) {
        this.mAccessId = str;
    }

    public void setStreamBufferSize(int i9) {
        this.mStreamBufferSize = i9;
    }

    private OutputStream getCipherFileOutputStream(RandomAccessFile randomAccessFile) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        Cipher cipherInitCipher = initCipher(this.mSecretKey, bArr, 1);
        randomAccessFile.setLength(0L);
        randomAccessFile.seek(0L);
        randomAccessFile.write(1);
        addCipherInfo(bArr, randomAccessFile);
        return new FileCipherOutputStream(randomAccessFile, cipherInitCipher, this.mStreamBufferSize);
    }

    private OutputStream getCipherFileOutputStream(RandomAccessFile randomAccessFile, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDoFinal;
        long length = randomAccessFile.length();
        long filePointer = length - randomAccessFile.getFilePointer();
        FileCipherUtil.ivAdd(bArr, filePointer / 16);
        int i9 = (int) (filePointer % 16);
        if (i9 != 0) {
            randomAccessFile.seek(length - ((long) i9));
            byte[] bArr2 = new byte[i9];
            if (randomAccessFile.read(bArr2) == i9) {
                bArrDoFinal = initCipher(this.mSecretKey, bArr, 2).doFinal(bArr2);
            } else {
                throw new IOException("File cipher fetch last block bytes failed!");
            }
        } else {
            bArrDoFinal = null;
        }
        Cipher cipherInitCipher = initCipher(this.mSecretKey, bArr, 1);
        randomAccessFile.seek(length - ((long) i9));
        return new FileCipherOutputStream(randomAccessFile, cipherInitCipher, bArrDoFinal, this.mStreamBufferSize);
    }
}
