package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.android.id.impl.IdProviderImpl;
import com.oplus.os.OplusBuild;
import com.oplus.romupdate.R;
import com.oplus.wrapper.os.SystemProperties;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class g8 {
    public static String a;
    public static final Type[] b = new Type[0];

    public static SharedPreferences A(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
    }

    public static String B(Context context, String str, String str2) {
        return A(context).getString(str, str2);
    }

    public static void D(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static void E(Context context, String str) {
        A(context).edit().remove(str).apply();
    }

    public static void F(Context context, String str) {
        A(context).edit().remove(str).apply();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:0x0118  */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x0130  */
    /* JADX WARN: Code duplicated, block: B:92:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [c] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Type G(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeG;
        Type[] upperBounds2;
        Type typeG2;
        Type[] lowerBounds2;
        Type typeG3;
        boolean z;
        Type[] actualTypeArguments;
        int length;
        Type bVar;
        Type typeG4;
        Type genericComponentType;
        Type typeG5;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (typeG instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) typeG).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{typeG};
                                }
                                type2 = new c(upperBounds2, b);
                                break;
                            }
                            typeG2 = G(type, cls, lowerBounds[0], map);
                            if (typeG2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeG2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeG2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeG2};
                            }
                            type2 = new c(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeG3 = G(type, cls, ownerType, map);
                        z = !Objects.equals(typeG3, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i < length) {
                            typeG4 = G(type, cls, actualTypeArguments[i], map);
                            if (Objects.equals(typeG4, actualTypeArguments[i])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i] = typeG4;
                            }
                            i++;
                        }
                        if (z) {
                            break;
                        }
                        bVar = new b(typeG3, type2.getRawType(), actualTypeArguments);
                        type2 = bVar;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeG5 = G(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeG5)) {
                        bVar = new a(typeG5);
                        type2 = bVar;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeG = G(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (typeG instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) typeG).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{typeG};
                                    }
                                    type2 = new c(upperBounds2, b);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeG2 = G(type, cls, lowerBounds[0], map);
                            if (typeG2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeG2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeG2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeG2};
                            }
                            type2 = new c(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeG3 = G(type, cls, ownerType2, map);
                        z = !Objects.equals(typeG3, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i < length) {
                            typeG4 = G(type, cls, actualTypeArguments[i], map);
                            if (Objects.equals(typeG4, actualTypeArguments[i])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i] = typeG4;
                            }
                            i++;
                        }
                        if (z) {
                            break;
                        }
                        bVar = new b(typeG3, type2.getRawType(), actualTypeArguments);
                        type2 = bVar;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeG5 = G(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeG5)) {
                        break;
                    }
                    bVar = new a(typeG5);
                    type2 = bVar;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeG6 = G(type, cls, componentType, map);
                if (!Objects.equals(componentType, typeG6)) {
                    bVar = new a(typeG6);
                    type2 = bVar;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 == null) {
                type2 = typeVariable;
            } else {
                Type typeM = m(type, cls, cls4);
                if (typeM instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i >= length2) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i])) {
                            type2 = ((ParameterizedType) typeM).getActualTypeArguments()[i];
                            break;
                        }
                        i++;
                    }
                } else {
                    type2 = typeVariable;
                }
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    public static void H(Context context, long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        J(context, "pref.rom_update_filter_check_time_v3", simpleDateFormat.format(calendar.getTime()));
        I(context, "pref.rom_update_filter_check_time_long", j);
    }

    public static void I(Context context, String str, long j) {
        A(context).edit().putLong(str, j).apply();
    }

    public static void J(Context context, String str, String str2) {
        A(context).edit().putString(str, str2).apply();
    }

    public static String K(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static n2 L(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("cipher");
        String string2 = jSONObject.getString("iv");
        n2 n2Var = new n2();
        n2Var.a = string;
        n2Var.b = string2;
        VarHandle.storeStoreFence();
        return n2Var;
    }

    public static String M(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", str);
        jSONObject.put("iv", str2);
        return jSONObject.toString();
    }

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(a(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r11.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(android.content.Context r10, java.lang.String r11, byte[] r12) {
        /*
            java.lang.String r1 = "DatabaseUtils"
            r2 = 0
            if (r10 != 0) goto Lb
            java.lang.String r10 = "context is null."
            defpackage.nb.a(r1, r10)
            return r2
        Lb:
            java.lang.String r0 = "xml"
            java.lang.String r3 = "binary"
            java.lang.String[] r6 = new java.lang.String[]{r0, r3}
            java.lang.String r7 = "filterName=?"
            java.lang.String[] r8 = new java.lang.String[]{r11}
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Exception -> L44
            android.net.Uri r5 = defpackage.j5.a     // Catch: java.lang.Exception -> L44
            r9 = 0
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L44
            if (r10 == 0) goto L6d
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L50
            if (r11 == 0) goto L6d
            int r11 = r10.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L50
            java.lang.String r11 = r10.getString(r11)     // Catch: java.lang.Throwable -> L50
            int r0 = r10.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L50
            byte[] r0 = r10.getBlob(r0)     // Catch: java.lang.Throwable -> L50
            if (r11 != 0) goto L47
            if (r0 != 0) goto L47
        L40:
            r10.close()     // Catch: java.lang.Exception -> L44
            return r2
        L44:
            r0 = move-exception
            r10 = r0
            goto L74
        L47:
            if (r0 == 0) goto L53
            boolean r0 = java.util.Arrays.equals(r0, r12)     // Catch: java.lang.Throwable -> L50
            if (r0 != 0) goto L53
            goto L40
        L50:
            r0 = move-exception
            r11 = r0
            goto L63
        L53:
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L50
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L50
            r0.<init>(r12, r3)     // Catch: java.lang.Throwable -> L50
            if (r11 == 0) goto L6d
            boolean r11 = r11.equals(r0)     // Catch: java.lang.Throwable -> L50
            if (r11 != 0) goto L6d
            goto L40
        L63:
            r10.close()     // Catch: java.lang.Throwable -> L67
            goto L6c
        L67:
            r0 = move-exception
            r10 = r0
            r11.addSuppressed(r10)     // Catch: java.lang.Exception -> L44
        L6c:
            throw r11     // Catch: java.lang.Exception -> L44
        L6d:
            if (r10 == 0) goto L72
            r10.close()     // Catch: java.lang.Exception -> L44
        L72:
            r10 = 1
            return r10
        L74:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "check config database content failed:"
            r11.<init>(r12)
            java.lang.String r10 = r10.getMessage()
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            defpackage.nb.b(r1, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.c(android.content.Context, java.lang.String, byte[]):boolean");
    }

    public static void d(Type type) {
        b(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static String e(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line + "\n");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                inputStream.close();
                throw th;
            }
        }
        inputStream.close();
        return sb.toString();
    }

    public static boolean f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static String g(String str, String str2) {
        try {
            return SystemProperties.get(str, str2);
        } catch (Throwable th) {
            nb.b("SystemPropertiesNative", "wrapper not exist:" + th.getMessage());
            try {
                return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class).invoke(null, str, str2);
            } catch (Exception e) {
                nb.b("SystemPropertiesNative", e.getMessage());
                return str2;
            }
        }
    }

    public static String i() {
        return "Android" + Build.VERSION.RELEASE;
    }

    public static boolean j() {
        try {
            return SystemProperties.getBoolean("persist.sys.assert.panic", false);
        } catch (Throwable th) {
            nb.b("SystemPropertiesNative", "wrapper not exist:" + th.getMessage());
            try {
                return ((Boolean) Class.forName("android.os.SystemProperties").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, "persist.sys.assert.panic", Boolean.FALSE)).booleanValue();
            } catch (Exception e) {
                nb.b("SystemPropertiesNative", e.getMessage());
                return false;
            }
        }
    }

    public static String l(Context context) {
        String strN;
        try {
            strN = n(context);
            try {
                if (!TextUtils.isEmpty(strN) && strN.length() >= 2) {
                    String strSubstring = strN.substring(strN.length() - 2);
                    nb.a("", "lastTwoIndex is ".concat(strSubstring));
                    J(context, "pref.openid_guid", strSubstring);
                }
            } catch (Exception e) {
                e = e;
                nb.a("IdentifierManager", "get error:" + e.getMessage());
            }
        } catch (Exception e2) {
            e = e2;
            strN = null;
        }
        if (TextUtils.isEmpty(strN)) {
            nb.a("", "get device error");
        } else {
            int length = strN.length();
            StringBuilder sb = new StringBuilder("the device is ");
            int i = length / 4;
            sb.append(strN.substring(0, i));
            sb.append("******");
            sb.append(strN.substring(i * 3));
            nb.a("", sb.toString());
        }
        return strN;
    }

    public static Type m(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static synchronized String n(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String strReplace = null;
        try {
            strReplace = new IdProviderImpl().getGUID(context);
            a = strReplace;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(strReplace)) {
            strReplace = new String(new char[64]).replace("\u0000", "0");
        }
        return strReplace;
    }

    public static int o() {
        try {
            return SystemProperties.getInt("oplus.rus.debug.boot", 0);
        } catch (Throwable th) {
            nb.b("SystemPropertiesNative", "wrapper not exist:" + th.getMessage());
            try {
                return ((Integer) Class.forName("android.os.SystemProperties").getDeclaredMethod("getInt", String.class, Integer.TYPE).invoke(null, "oplus.rus.debug.boot", 0)).intValue();
            } catch (Exception e) {
                nb.b("SystemPropertiesNative", e.getMessage());
                return 0;
            }
        }
    }

    public static long p() {
        try {
            return SystemProperties.getLong("sys.deepsleep.restore.network", 0L);
        } catch (Throwable th) {
            nb.b("SystemPropertiesNative", "wrapper not exist:" + th.getMessage());
            try {
                return ((Long) Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE).invoke(null, "sys.deepsleep.restore.network", 0L)).longValue();
            } catch (Exception e) {
                nb.b("SystemPropertiesNative", e.getMessage());
                return 0L;
            }
        }
    }

    public static long q(Context context, String str) {
        return A(context).getLong(str, 0L);
    }

    public static String r() {
        return g("sys.ota.test", "0");
    }

    public static String s(Context context) {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(R.string.OS_prefix));
        String str = "beta";
        try {
            String strG = g("ro.build.version.oplusrom.confidential", OplusBuild.VERSION.RELEASE);
            if (strG != null) {
                String lowerCase = strG.toLowerCase(Locale.US);
                if (lowerCase.endsWith("alpha")) {
                    str = "alpha";
                } else if (!lowerCase.endsWith("beta")) {
                    str = "";
                }
                strConcat = lowerCase.split("_")[0].substring(1).concat(str);
            } else {
                strConcat = "V1.0.0";
            }
        } catch (Exception unused) {
            nb.b("PropertiesUtils", "getOSVersion error!");
        }
        sb.append(strConcat);
        return sb.toString();
    }

    public static String t() {
        String strG = g("ro.build.version.ota", "");
        return (o() == 1 && strG != null && strG.contains("PDTTest")) ? strG.replace("PDTTest", "") : strG;
    }

    public static Intent u(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strW = w(appCompatActivity, appCompatActivity.getComponentName());
            if (strW == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, strW);
            try {
                return w(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strW + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Intent v(AppCompatActivity appCompatActivity, ComponentName componentName) {
        String strW = w(appCompatActivity, componentName);
        if (strW == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strW);
        return w(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String w(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static String x() {
        return g("ro.product.name", "");
    }

    public static Class y(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            b(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) y(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return y(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public abstract boolean C(Class cls);

    public abstract Method h(Class cls, Field field);

    public abstract Constructor k(Class cls);

    public abstract String[] z(Class cls);
}
