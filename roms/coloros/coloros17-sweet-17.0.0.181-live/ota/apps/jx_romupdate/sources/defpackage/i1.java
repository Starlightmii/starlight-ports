package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import android.view.MenuItem;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements na, z9, jb {
    public static i1 b;
    public static i1 c;
    public final /* synthetic */ int a;

    public /* synthetic */ i1(int i) {
        this.a = i;
    }

    public static String f(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x00bb A[EXC_TOP_SPLITTER, PHI: r4 r10
      0x00bb: PHI (r4v4 javax.crypto.CipherInputStream) = (r4v3 javax.crypto.CipherInputStream), (r4v6 javax.crypto.CipherInputStream) binds: [B:46:0x00b9, B:59:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r10v8 ??) = (r10v7 ??), (r10v10 ??) binds: [B:46:0x00b9, B:59:0x00d3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public static boolean g(String str, String str2) throws Throwable {
        CipherInputStream cipherInputStream = null;
        try {
            try {
                byte[] bArrL = l("D9674485E979778E0E762A3E8F83446E33F6EE9041902D19EDEA1B73A689E6F5");
                byte[] bArrK = k();
                Cipher cipher = Cipher.getInstance(str2);
                cipher.init(2, new SecretKeySpec(bArrL, "AES"), new IvParameterSpec(bArrK, 0, cipher.getBlockSize()));
                File fileI = i();
                if (fileI == null) {
                    nb.a("AesEncrypt", "could not find src zip");
                    return false;
                }
                nb.a("AesEncrypt", "init res path=" + fileI.getAbsolutePath());
                CipherInputStream cipherInputStream2 = new CipherInputStream(new FileInputStream(fileI), cipher);
                try {
                    str2 = new FileOutputStream(new File(str + "/temp_res"));
                    try {
                        byte[] bArr = new byte[CpioConstants.C_ISCHR];
                        for (int i = cipherInputStream2.read(bArr); i > -1; i = cipherInputStream2.read(bArr)) {
                            str2.write(bArr, 0, i);
                        }
                        try {
                            cipherInputStream2.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            str2.close();
                            return true;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return true;
                        }
                    } catch (FileNotFoundException unused) {
                        cipherInputStream = cipherInputStream2;
                        str2 = str2;
                        nb.a("AesEncrypt", "could not find src zip");
                        if (cipherInputStream != null) {
                            try {
                                cipherInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (str2 != 0) {
                            try {
                                str2.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Exception e5) {
                        e = e5;
                        cipherInputStream = cipherInputStream2;
                        str2 = str2;
                        e.printStackTrace();
                        if (cipherInputStream != null) {
                            try {
                                cipherInputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                        }
                        if (str2 != 0) {
                            str2.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cipherInputStream = cipherInputStream2;
                        if (cipherInputStream != null) {
                            try {
                                cipherInputStream.close();
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                        }
                        if (str2 == 0) {
                            throw th;
                        }
                        try {
                            str2.close();
                            throw th;
                        } catch (Exception e8) {
                            e8.printStackTrace();
                            throw th;
                        }
                    }
                } catch (FileNotFoundException unused2) {
                    str2 = 0;
                } catch (Exception e9) {
                    e = e9;
                    str2 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    str2 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException unused3) {
            str2 = 0;
        } catch (Exception e10) {
            e = e10;
            str2 = 0;
        } catch (Throwable th4) {
            th = th4;
            str2 = 0;
        }
    }

    public static File i() {
        String str;
        StringBuilder sb = new StringBuilder();
        String absolutePath = "";
        try {
            str = System.getenv("MY_MANIFEST_ROOT");
            try {
                if (TextUtils.isEmpty(str)) {
                    str = "/my_manifest/";
                }
            } catch (Exception e) {
                e = e;
                nb.b("AesEncrypt", e.getMessage());
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        File file = new File(a9.f(sb, str, "/etc/oplus/prerom_tempres/temp_res"));
        nb.a("AesEncrypt", "src file path: " + file.getAbsolutePath());
        if (file.exists()) {
            return file;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            Method method = Environment.class.getMethod("getOplusProductDirectory", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            if (objInvoke != null) {
                absolutePath = ((File) objInvoke).getAbsolutePath();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        File file2 = new File(a9.f(sb2, absolutePath, "/oplus/prerom_tempres/temp_res"));
        nb.a("AesEncrypt", "src file path: " + file2.getAbsolutePath());
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File("/system/oplus/prerom_tempres/temp_res");
        nb.a("AesEncrypt", "src file path: " + file3.getAbsolutePath());
        if (file3.exists()) {
            return file3;
        }
        File file4 = new File("/data/format_unclear/prerom_tempres/temp_res");
        nb.a("AesEncrypt", "src file path: " + file4.getAbsolutePath());
        if (file4.exists()) {
            return file4;
        }
        return null;
    }

    public static synchronized i1 j() {
        try {
            if (b == null) {
                b = new i1(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public static byte[] k() {
        if (!TextUtils.isEmpty("A46C99AA2CB9EE0A2A14D88404EB0F0F")) {
            return l("A46C99AA2CB9EE0A2A14D88404EB0F0F");
        }
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static byte[] l(String str) {
        if (str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < str.length() / 2; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = (byte) ((Integer.parseInt(str.substring(i2, i3), 16) * 16) + Integer.parseInt(str.substring(i3, i2 + 2), 16));
        }
        return bArr;
    }

    @Override // defpackage.na
    public void a(ba baVar, boolean z) {
    }

    @Override // defpackage.z9
    public boolean b(ba baVar, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.z9
    public void c(ba baVar) {
    }

    @Override // defpackage.jb
    public Object d() {
        switch (this.a) {
            case 3:
                return new TreeSet();
            case 4:
                return new LinkedHashSet();
            case 5:
                return new ArrayDeque();
            case 6:
                return new ArrayList();
            case 7:
                return new ConcurrentSkipListMap();
            case 8:
                return new ConcurrentHashMap();
            case 9:
                return new TreeMap();
            case 10:
                return new LinkedHashMap();
            default:
                return new f9(true);
        }
    }

    @Override // defpackage.na
    public boolean e(ba baVar) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    public jb h(pf pfVar) {
        l5 l5Var;
        String str;
        jb jbVar;
        k5 k5Var;
        Type type = pfVar.b;
        Class cls = pfVar.a;
        Map map = Collections.EMPTY_MAP;
        if (map.get(type) != null) {
            throw new ClassCastException();
        }
        if (map.get(cls) != null) {
            throw new ClassCastException();
        }
        i1 i1Var = null;
        if (EnumSet.class.isAssignableFrom(cls)) {
            l5Var = new l5(0);
            l5Var.b = type;
            VarHandle.storeStoreFence();
        } else if (cls == EnumMap.class) {
            l5Var = new l5(1);
            l5Var.b = type;
            VarHandle.storeStoreFence();
        } else {
            l5Var = null;
        }
        if (l5Var != null) {
            return l5Var;
        }
        List list = Collections.EMPTY_LIST;
        yb.l();
        int i = 3;
        if (Modifier.isAbstract(cls.getModifiers())) {
            jbVar = null;
        } else {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                g8 g8Var = lc.a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + lc.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                }
                if (str != null) {
                    k5Var = new k5(1);
                    k5Var.b = str;
                    VarHandle.storeStoreFence();
                } else {
                    g0 g0Var = new g0(3);
                    g0Var.b = declaredConstructor;
                    VarHandle.storeStoreFence();
                    jbVar = g0Var;
                }
            } catch (NoSuchMethodException unused) {
                jbVar = null;
            }
        }
        if (jbVar != null) {
            jbVar = k5Var;
            return jbVar;
        }
        jbVar = k5Var;
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                i1Var = new i1(i);
            } else if (Set.class.isAssignableFrom(cls)) {
                i1Var = new i1(4);
            } else {
                i1Var = Queue.class.isAssignableFrom(cls) ? new i1(5) : new i1(6);
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                i1Var = new i1(7);
            } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                i1Var = new i1(8);
            } else if (SortedMap.class.isAssignableFrom(cls)) {
                i1Var = new i1(9);
            } else if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                Objects.requireNonNull(type2);
                Type typeA = g8.a(type2);
                Class clsY = g8.y(typeA);
                typeA.hashCode();
                if (String.class.isAssignableFrom(clsY)) {
                    i1Var = new i1(11);
                } else {
                    i1Var = new i1(10);
                }
            } else {
                i1Var = new i1(11);
            }
        }
        if (i1Var != null) {
            return i1Var;
        }
        String strF = f(cls);
        if (strF != null) {
            k5 k5Var2 = new k5(0);
            k5Var2.b = strF;
            VarHandle.storeStoreFence();
            return k5Var2;
        }
        g0 g0Var2 = new g0(2);
        g0Var2.b = cls;
        VarHandle.storeStoreFence();
        return g0Var2;
    }

    public String toString() {
        switch (this.a) {
            case 12:
                return Collections.EMPTY_MAP.toString();
            default:
                return super.toString();
        }
    }
}
