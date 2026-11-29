package com.platform.usercenter.tools.algorithm;

import androidx.view.e;
import com.platform.usercenter.tools.datastructure.ByteString;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class MD5Util {
    private static final String TAG = "MD5Util";

    private static String convertHashToString(byte[] bArr) {
        String string = "";
        if (bArr == null) {
            return "";
        }
        for (byte b4 : bArr) {
            StringBuilder sbS = e.s(string);
            sbS.append(Integer.toString((b4 & 255) + 256, 16).substring(1));
            string = sbS.toString();
        }
        return string.toLowerCase();
    }

    public static String generateMD5(String str) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                int i9 = 0;
                while (i9 != -1) {
                    i9 = fileInputStream2.read(bArr);
                    if (i9 > 0) {
                        messageDigest.update(bArr, 0, i9);
                    }
                }
                String strConvertHashToString = convertHashToString(messageDigest.digest());
                try {
                    fileInputStream2.close();
                } catch (Exception unused) {
                }
                return strConvertHashToString;
            } catch (Exception unused2) {
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                return "";
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String getMD5(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b4 : bArrDigest) {
                int i9 = b4 & 255;
                if (i9 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i9));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e3) {
            UCLogUtil.e(e3);
            return "";
        }
    }

    public static String md5Hex(String str) {
        if (str == null) {
            UCLogUtil.e(TAG, "md5Hex s is null");
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            if (bArrDigest != null && bArrDigest.length > 0) {
                return ByteString.of(bArrDigest).hex();
            }
            return null;
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }
}
