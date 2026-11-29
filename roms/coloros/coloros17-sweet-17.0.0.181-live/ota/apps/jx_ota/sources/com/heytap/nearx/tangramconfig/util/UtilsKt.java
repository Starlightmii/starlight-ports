package com.heytap.nearx.tangramconfig.util;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import androidx.view.e;
import com.allawn.cryptography.util.KeyUtil;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.Env;
import com.heytap.nearx.tangramconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.tangramconfig.stat.TaskStat;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.c;
import kotlin.text.v;
import okio.BufferedSink;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001c\u001a5\u0010\u001d\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001e\u001a?\u0010\u001d\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001f\u001a\u001d\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020!¢\u0006\u0004\b\"\u0010#\u001a\u001d\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020!¢\u0006\u0004\b$\u0010#\u001a%\u0010)\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*\u001a/\u00100\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b0\u00101\u001a/\u00103\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020+2\u0006\u00102\u001a\u00020+2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b3\u00101\u001a=\u00106\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u00104\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00132\u0006\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u00107\u001a\u0015\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0013¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010=\u001a\u00020+2\u0006\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020+H\u0002¢\u0006\u0004\b=\u0010>\u001a\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010@\u001a\u0011\u00109\u001a\u00020\u0013*\u00020A¢\u0006\u0004\b9\u0010B\u001a#\u0010F\u001a\u00020\n*\u00020A2\u0006\u0010C\u001a\u00020A2\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010G\u001a\u0015\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010L\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bL\u0010M¨\u0006N"}, d2 = {"T", "Ljava/lang/Class;", "service", "Lkotlin/n;", "validateServiceInterface", "(Ljava/lang/Class;)V", "Ljava/lang/reflect/Type;", Message.TYPE, "getRawType", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "", "hasUnresolvableType", "(Ljava/lang/reflect/Type;)Z", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "", "cause", "", "p", "", Message.MESSAGE, "", "", Constants.MessagerConstants.ARGS_KEY, "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "parameterError", "(Ljava/lang/reflect/Method;Ljava/lang/Throwable;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "methodError", "(Ljava/lang/reflect/Method;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "index", "Ljava/lang/reflect/ParameterizedType;", "getParameterUpperBound", "(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;", "getParameterLowerBound", "Lcom/heytap/nearx/tangramconfig/Env;", "env", "Lcom/heytap/common/Logger;", "logger", "configError", "(Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/Env;Lcom/heytap/common/Logger;)V", "", ClientDataEntity.COL_DATA, "publicKey", "keySize", "transformation", "encryptRSA", "([B[BILjava/lang/String;)[B", "privateKey", "decryptRSA", "key", "isEncrypt", "rsaTemplate", "([B[BILjava/lang/String;Z)[B", "text", "md5", "(Ljava/lang/String;)Ljava/lang/String;", "prefix", "suffix", "joins", "([B[B)[B", "isMainThread", "()Z", "Ljava/io/File;", "(Ljava/io/File;)Ljava/lang/String;", "unZipDir", "Lcom/heytap/nearx/tangramconfig/stat/TaskStat;", "stat", "unzip", "(Ljava/io/File;Ljava/io/File;Lcom/heytap/nearx/tangramconfig/stat/TaskStat;)Z", "Landroid/content/Context;", "context", "isConnectNet", "(Landroid/content/Context;)Z", "getStorageContext", "(Landroid/content/Context;)Landroid/content/Context;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class UtilsKt {
    public static final void configError(String message, Env env, Logger logger) {
        j.g(message, "message");
        j.g(env, "env");
        j.g(logger, "logger");
        if (env == Env.TEST) {
            throw new IllegalArgumentException(message);
        }
        if (env == Env.RELEASE) {
            Logger.e$default(logger, "ConfigError", message, null, null, 12, null);
        }
    }

    public static final byte[] decryptRSA(byte[] data, byte[] privateKey, int i9, String transformation) {
        j.g(data, "data");
        j.g(privateKey, "privateKey");
        j.g(transformation, "transformation");
        return rsaTemplate(data, privateKey, i9, transformation, false);
    }

    public static final byte[] encryptRSA(byte[] data, byte[] publicKey, int i9, String transformation) {
        j.g(data, "data");
        j.g(publicKey, "publicKey");
        j.g(transformation, "transformation");
        return rsaTemplate(data, publicKey, i9, transformation, true);
    }

    public static final Type getParameterLowerBound(int i9, ParameterizedType type) {
        j.g(type, "type");
        Type paramType = type.getActualTypeArguments()[i9];
        if (!(paramType instanceof WildcardType)) {
            j.f(paramType, "paramType");
            return paramType;
        }
        Type type2 = ((WildcardType) paramType).getLowerBounds()[0];
        j.f(type2, "{\n        paramType.lowerBounds[0]\n    }");
        return type2;
    }

    public static final Type getParameterUpperBound(int i9, ParameterizedType type) {
        j.g(type, "type");
        Type[] actualTypeArguments = type.getActualTypeArguments();
        if (i9 < 0 || i9 >= actualTypeArguments.length) {
            StringBuilder sbR = e.r(i9, "Index ", " not in range [0,");
            sbR.append(actualTypeArguments.length);
            sbR.append(") for ");
            sbR.append(type);
            throw new IllegalArgumentException(sbR.toString());
        }
        Type paramType = actualTypeArguments[i9];
        if (!(paramType instanceof WildcardType)) {
            j.f(paramType, "paramType");
            return paramType;
        }
        Type type2 = ((WildcardType) paramType).getUpperBounds()[0];
        j.f(type2, "{\n        paramType.upperBounds[0]\n    }");
        return type2;
    }

    public static final Class<?> getRawType(Type type) {
        j.g(type, "type");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Class<?> cls = rawType instanceof Class ? (Class) rawType : null;
            if (cls != null) {
                return cls;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            Type componentType = ((GenericArrayType) type).getGenericComponentType();
            j.f(componentType, "componentType");
            return Array.newInstance(getRawType(componentType), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            Type type2 = ((WildcardType) type).getUpperBounds()[0];
            j.f(type2, "type.upperBounds[0]");
            return getRawType(type2);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    public static final Context getStorageContext(Context context) {
        j.g(context, "context");
        if (AppInfoUtil.INSTANCE.isFBEVersion()) {
            return context.createDeviceProtectedStorageContext();
        }
        return context instanceof Application ? context : context.getApplicationContext();
    }

    public static final boolean hasUnresolvableType(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            j.d(parameterizedType);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            j.f(actualTypeArguments, "parameterizedType!!.actualTypeArguments");
            for (Type type2 : actualTypeArguments) {
                if (hasUnresolvableType(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return hasUnresolvableType(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static final boolean isConnectNet(Context context) {
        j.g(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            j.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable() || activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e3) {
            LogUtils.INSTANCE.w("Utils", "isConnectNet", e3, new Object[0]);
            return false;
        }
    }

    public static final boolean isMainThread() {
        return j.b(Looper.getMainLooper(), Looper.myLooper());
    }

    private static final byte[] joins(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static final String md5(String text) {
        j.g(text, "text");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            j.f(messageDigest, "getInstance(\"MD5\")");
            byte[] bytes = text.getBytes(c.f10965a);
            j.f(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            j.f(bArrDigest, "instance.digest(text.toByteArray())");
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b4 : bArrDigest) {
                String hexString = Integer.toHexString(b4 & 255);
                if (hexString.length() < 2) {
                    hexString = '0' + hexString;
                }
                stringBuffer.append(hexString);
            }
            String string = stringBuffer.toString();
            j.f(string, "sb.toString()");
            return string;
        } catch (NoSuchAlgorithmException e3) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e3.getMessage();
            if (message == null) {
                message = "MD5Error";
            }
            logUtils.w("Utils", message, e3, new Object[0]);
            return "";
        }
    }

    public static final RuntimeException methodError(Method method, String message, Object... args) {
        j.g(method, "method");
        j.g(message, "message");
        j.g(args, "args");
        return methodError(method, null, message, args);
    }

    public static final RuntimeException parameterError(Method method, Throwable cause, int i9, String message, Object... args) {
        j.g(method, "method");
        j.g(cause, "cause");
        j.g(message, "message");
        j.g(args, "args");
        return methodError(method, cause, message + " (parameter #" + (i9 + 1) + ')', args);
    }

    private static final byte[] rsaTemplate(byte[] bArr, byte[] bArr2, int i9, String str, boolean z10) {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0) {
            try {
                Key keyGeneratePublic = z10 ? KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(bArr2)) : KeyFactory.getInstance(KeyUtil.RSA).generatePrivate(new PKCS8EncodedKeySpec(bArr2));
                if (keyGeneratePublic == null) {
                    return null;
                }
                Cipher cipher = Cipher.getInstance(str);
                cipher.init(z10 ? 1 : 2, keyGeneratePublic);
                int length = bArr.length;
                int i10 = i9 / 8;
                if (z10) {
                    String lowerCase = str.toLowerCase();
                    j.f(lowerCase, "this as java.lang.String).toLowerCase()");
                    if (v.N(lowerCase, "pkcs1padding", false)) {
                        i10 -= 11;
                    }
                }
                int i11 = length / i10;
                if (i11 <= 0) {
                    return cipher.doFinal(bArr);
                }
                byte[] bArrJoins = new byte[0];
                byte[] bArr3 = new byte[i10];
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    System.arraycopy(bArr, i12, bArr3, 0, i10);
                    byte[] bArrDoFinal = cipher.doFinal(bArr3);
                    j.f(bArrDoFinal, "cipher.doFinal(buff)");
                    bArrJoins = joins(bArrJoins, bArrDoFinal);
                    i12 += i10;
                }
                if (i12 == length) {
                    return bArrJoins;
                }
                int i14 = length - i12;
                byte[] bArr4 = new byte[i14];
                System.arraycopy(bArr, i12, bArr4, 0, i14);
                byte[] bArrDoFinal2 = cipher.doFinal(bArr4);
                j.f(bArrDoFinal2, "cipher.doFinal(buff)");
                return joins(bArrJoins, bArrDoFinal2);
            } catch (InvalidKeyException e3) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = e3.getMessage();
                logUtils.w("Utils", message != null ? message : "rsaTemplateError", e3, new Object[0]);
            } catch (NoSuchAlgorithmException e10) {
                LogUtils logUtils2 = LogUtils.INSTANCE;
                String message2 = e10.getMessage();
                logUtils2.w("Utils", message2 != null ? message2 : "rsaTemplateError", e10, new Object[0]);
            } catch (InvalidKeySpecException e11) {
                LogUtils logUtils3 = LogUtils.INSTANCE;
                String message3 = e11.getMessage();
                logUtils3.w("Utils", message3 != null ? message3 : "rsaTemplateError", e11, new Object[0]);
            } catch (BadPaddingException e12) {
                LogUtils logUtils4 = LogUtils.INSTANCE;
                String message4 = e12.getMessage();
                logUtils4.w("Utils", message4 != null ? message4 : "rsaTemplateError", e12, new Object[0]);
            } catch (IllegalBlockSizeException e13) {
                LogUtils logUtils5 = LogUtils.INSTANCE;
                String message5 = e13.getMessage();
                logUtils5.w("Utils", message5 != null ? message5 : "rsaTemplateError", e13, new Object[0]);
            } catch (NoSuchPaddingException e14) {
                LogUtils logUtils6 = LogUtils.INSTANCE;
                String message6 = e14.getMessage();
                logUtils6.w("Utils", message6 != null ? message6 : "rsaTemplateError", e14, new Object[0]);
            }
        }
        return null;
    }

    public static final boolean unzip(File file, File unZipDir, TaskStat taskStat) {
        j.g(file, "<this>");
        j.g(unZipDir, "unZipDir");
        try {
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                j.f(inputStream, "inputStream");
                Source source = Okio_api_250Kt.toSource(inputStream);
                File file2 = new File(unZipDir.getAbsolutePath() + File.separator + zipEntryNextElement.getName());
                String canonicalPath = file2.getCanonicalPath();
                j.f(canonicalPath, "it.canonicalPath");
                String canonicalPath2 = unZipDir.getCanonicalPath();
                j.f(canonicalPath2, "unZipDir.canonicalPath");
                if (v.U(canonicalPath, canonicalPath2, false)) {
                    BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file2));
                    buffer.write(Okio_api_250Kt.toBuffer(source).readByteArray());
                    buffer.flush();
                    buffer.close();
                }
                source.close();
                inputStream.close();
            }
            zipFile.close();
            return true;
        } catch (Exception e3) {
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, -7, null, 2, null);
            }
            if (taskStat != null) {
                taskStat.onException(e3);
            }
            return false;
        }
    }

    public static final <T> void validateServiceInterface(Class<T> service) {
        j.g(service, "service");
        if (!service.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        Class<?>[] interfaces = service.getInterfaces();
        j.f(interfaces, "service.interfaces");
        if (!(interfaces.length == 0)) {
            throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
        }
    }

    public static final RuntimeException methodError(Method method, Throwable th, String message, Object... args) {
        j.g(method, "method");
        j.g(message, "message");
        j.g(args, "args");
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        StringBuilder sbU = e.u(String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "\n    for method ");
        sbU.append(method.getDeclaringClass().getSimpleName());
        sbU.append('.');
        sbU.append(method.getName());
        return new IllegalArgumentException(sbU.toString(), th);
    }

    public static final RuntimeException parameterError(Method method, int i9, String message, Object... args) {
        j.g(method, "method");
        j.g(message, "message");
        j.g(args, "args");
        return methodError(method, message + " (parameter #" + (i9 + 1) + ')', args);
    }

    public static final String md5(File file) {
        j.g(file, "<this>");
        Source source = Okio_api_250Kt.toSource(file);
        String strHex = Okio_api_250Kt.toBuffer(source).readByteString().md5().hex();
        source.close();
        return strHex;
    }
}
