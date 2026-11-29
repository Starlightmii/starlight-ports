package com.opos.process.bridge.provider;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.view.e;
import com.heytap.backup.sdk.common.utils.Constants;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BundleUtil {
    public static boolean checkParam(Object obj) {
        if (obj == null || (obj instanceof PersistableBundle) || (obj instanceof Size) || (obj instanceof SizeF) || (obj instanceof Integer) || (obj instanceof Map) || (obj instanceof Parcelable) || (obj instanceof Short) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Boolean) || (obj instanceof CharSequence) || (obj instanceof List) || (obj instanceof SparseArray) || (obj instanceof boolean[]) || (obj instanceof byte[]) || (obj instanceof CharSequence[]) || (obj instanceof IBinder) || (obj instanceof Parcelable[]) || (obj instanceof int[]) || (obj instanceof long[]) || (obj instanceof Byte) || (obj instanceof double[])) {
            return true;
        }
        Class<?> cls = obj.getClass();
        return (cls.isArray() && cls.getComponentType() == Object.class) || (obj instanceof Serializable);
    }

    public static boolean checkParams(Object... objArr) {
        if (objArr == null) {
            return true;
        }
        for (Object obj : objArr) {
            if (!checkParam(obj)) {
                return false;
            }
        }
        return true;
    }

    public static Object[] decodeParamsGetArgs(Bundle bundle) throws Exception {
        if (bundle.containsKey("paramsCount")) {
            return decodeParamsGetArgsV2(bundle);
        }
        if (bundle.containsKey(Constants.MessagerConstants.ARGS_KEY)) {
            return decodeParamsGetArgsV1(bundle);
        }
        throw new Exception("invalid bundle data");
    }

    private static Object[] decodeParamsGetArgsV1(Bundle bundle) throws Exception {
        byte[] byteArray = bundle.getByteArray(Constants.MessagerConstants.ARGS_KEY);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
        parcelObtain.setDataPosition(0);
        Object[] array = parcelObtain.readArray(BundleUtil.class.getClassLoader());
        parcelObtain.recycle();
        if (array.length % 3 != 0) {
            throw new Exception("args length error");
        }
        Object[] objArr = new Object[array.length / 3];
        for (int i9 = 0; i9 < array.length; i9 += 3) {
            int i10 = i9 / 3;
            if (((Integer) array[i9]).intValue() != i10) {
                throw new Exception("args index error");
            }
            if (((Integer) array[i9 + 1]).intValue() == 1) {
                objArr[i10] = bundle.getBinder((String) array[i9 + 2]);
            } else {
                objArr[i10] = array[i9 + 2];
            }
        }
        return objArr;
    }

    private static Object[] decodeParamsGetArgsV2(Bundle bundle) throws Exception {
        int i9 = bundle.getInt("paramsCount");
        if (i9 <= 0) {
            return new Object[0];
        }
        Object[] objArr = new Object[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = bundle.get("params" + i10);
        }
        return objArr;
    }

    public static IBridgeTargetIdentify decodeParamsGetIdentify(Bundle bundle) {
        if (bundle.containsKey("targetIdentifyV2")) {
            return (IBridgeTargetIdentify) bundle.getParcelable("targetIdentifyV2");
        }
        if (bundle.containsKey("targetIdentify")) {
            return decodeParamsGetIdentifyV1(bundle);
        }
        return null;
    }

    private static IBridgeTargetIdentify decodeParamsGetIdentifyV1(Bundle bundle) {
        byte[] byteArray = bundle.getByteArray("targetIdentify");
        if (byteArray == null || byteArray.length <= 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(byteArray, 0, byteArray.length);
        parcelObtain.setDataPosition(0);
        IBridgeTargetIdentify iBridgeTargetIdentify = (IBridgeTargetIdentify) parcelObtain.readParcelable(BundleUtil.class.getClassLoader());
        parcelObtain.recycle();
        return iBridgeTargetIdentify;
    }

    public static int decodeParamsGetMethodId(Bundle bundle) {
        return bundle.getInt("methodId");
    }

    public static String decodeParamsGetTargetClass(Bundle bundle) {
        return bundle.getString("targetClass");
    }

    public static Bundle encodeParams(String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) {
        Bundle bundleEncodeParamsV1 = encodeParamsV1(str, iBridgeTargetIdentify, i9, objArr);
        Bundle bundleEncodeParamsV2 = encodeParamsV2(str, iBridgeTargetIdentify, i9, objArr);
        bundleEncodeParamsV2.putAll(bundleEncodeParamsV1);
        return bundleEncodeParamsV2;
    }

    private static Bundle encodeParamsV1(String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(BundleUtil.class.getClassLoader());
        bundle.putString("targetClass", str);
        if (iBridgeTargetIdentify != null) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeParcelable(iBridgeTargetIdentify, 0);
            bundle.putByteArray("targetIdentify", parcelObtain.marshall());
            parcelObtain.recycle();
        }
        bundle.putInt("methodId", i9);
        if (objArr != null) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (int i11 = 0; i11 < objArr.length; i11++) {
                if (objArr[i11] instanceof IBinder) {
                    arrayList.add(Integer.valueOf(i11));
                    arrayList.add(1);
                    String str2 = "args_i_binder" + i10;
                    arrayList.add(str2);
                    bundle.putBinder(str2, (IBinder) objArr[i11]);
                    i10++;
                } else {
                    arrayList.add(Integer.valueOf(i11));
                    arrayList.add(0);
                    arrayList.add(objArr[i11]);
                }
            }
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain2.writeArray(arrayList.toArray());
            bundle.putByteArray(Constants.MessagerConstants.ARGS_KEY, parcelObtain2.marshall());
            parcelObtain2.recycle();
        }
        return bundle;
    }

    private static Bundle encodeParamsV2(String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(BundleUtil.class.getClassLoader());
        bundle.putString("targetClass", str);
        if (iBridgeTargetIdentify != null) {
            bundle.putParcelable("targetIdentifyV2", iBridgeTargetIdentify);
        }
        bundle.putInt("methodId", i9);
        if (objArr != null) {
            bundle.putInt("paramsCount", objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                Object obj = objArr[i10];
                if (obj == null) {
                    bundle.putBundle("params" + i10, null);
                } else if (obj instanceof Bundle) {
                    bundle.putBundle(e.f(i10, "params"), (Bundle) objArr[i10]);
                } else if (obj instanceof IBinder) {
                    bundle.putBinder(e.f(i10, "params"), (IBinder) objArr[i10]);
                } else if (obj instanceof Boolean) {
                    bundle.putBoolean(e.f(i10, "params"), ((Boolean) objArr[i10]).booleanValue());
                } else if (obj instanceof boolean[]) {
                    bundle.putBooleanArray(e.f(i10, "params"), (boolean[]) objArr[i10]);
                } else if (obj instanceof Byte) {
                    bundle.putByte(e.f(i10, "params"), ((Byte) objArr[i10]).byteValue());
                } else if (obj instanceof byte[]) {
                    bundle.putByteArray(e.f(i10, "params"), (byte[]) objArr[i10]);
                } else if (obj instanceof Character) {
                    bundle.putChar(e.f(i10, "params"), ((Character) objArr[i10]).charValue());
                } else if (obj instanceof char[]) {
                    bundle.putCharArray(e.f(i10, "params"), (char[]) objArr[i10]);
                } else if (obj instanceof CharSequence) {
                    bundle.putCharSequence(e.f(i10, "params"), (CharSequence) objArr[i10]);
                } else if (obj instanceof CharSequence[]) {
                    bundle.putCharSequenceArray(e.f(i10, "params"), (CharSequence[]) objArr[i10]);
                } else if ((obj instanceof ArrayList) && (((ArrayList) obj).get(0) instanceof CharSequence)) {
                    bundle.putCharSequenceArrayList(e.f(i10, "params"), (ArrayList) objArr[i10]);
                } else {
                    Object obj2 = objArr[i10];
                    if (obj2 instanceof Double) {
                        bundle.putDouble(e.f(i10, "params"), ((Double) objArr[i10]).doubleValue());
                    } else if (obj2 instanceof double[]) {
                        bundle.putDoubleArray(e.f(i10, "params"), (double[]) objArr[i10]);
                    } else if (obj2 instanceof Float) {
                        bundle.putFloat(e.f(i10, "params"), ((Float) objArr[i10]).floatValue());
                    } else if (obj2 instanceof float[]) {
                        bundle.putFloatArray(e.f(i10, "params"), (float[]) objArr[i10]);
                    } else if (obj2 instanceof Integer) {
                        bundle.putInt(e.f(i10, "params"), ((Integer) objArr[i10]).intValue());
                    } else if (obj2 instanceof int[]) {
                        bundle.putIntArray(e.f(i10, "params"), (int[]) objArr[i10]);
                    } else if ((obj2 instanceof ArrayList) && (((ArrayList) obj2).get(0) instanceof Integer)) {
                        bundle.putIntegerArrayList(e.f(i10, "params"), (ArrayList) objArr[i10]);
                    } else {
                        Object obj3 = objArr[i10];
                        if (obj3 instanceof Long) {
                            bundle.putLong(e.f(i10, "params"), ((Long) objArr[i10]).longValue());
                        } else if (obj3 instanceof long[]) {
                            bundle.putLongArray(e.f(i10, "params"), (long[]) objArr[i10]);
                        } else if (obj3 instanceof Short) {
                            bundle.putShort(e.f(i10, "params"), ((Short) objArr[i10]).shortValue());
                        } else if (obj3 instanceof short[]) {
                            bundle.putShortArray(e.f(i10, "params"), (short[]) objArr[i10]);
                        } else if (obj3 instanceof String) {
                            bundle.putString(e.f(i10, "params"), (String) objArr[i10]);
                        } else if (obj3 instanceof String[]) {
                            bundle.putStringArray(e.f(i10, "params"), (String[]) objArr[i10]);
                        } else if ((obj3 instanceof ArrayList) && (((ArrayList) obj3).get(0) instanceof String)) {
                            bundle.putStringArrayList(e.f(i10, "params"), (ArrayList) objArr[i10]);
                        } else {
                            Object obj4 = objArr[i10];
                            if (obj4 instanceof Size) {
                                bundle.putSize(e.f(i10, "params"), (Size) objArr[i10]);
                            } else if (obj4 instanceof SizeF) {
                                bundle.putSizeF(e.f(i10, "params"), (SizeF) objArr[i10]);
                            } else if (obj4 instanceof Parcelable) {
                                bundle.putParcelable(e.f(i10, "params"), (Parcelable) objArr[i10]);
                            } else if (obj4 instanceof Parcelable[]) {
                                bundle.putParcelableArray(e.f(i10, "params"), (Parcelable[]) objArr[i10]);
                            } else if ((obj4 instanceof ArrayList) && (((ArrayList) obj4).get(0) instanceof Parcelable)) {
                                bundle.putParcelableArrayList(e.f(i10, "params"), (ArrayList) objArr[i10]);
                            } else {
                                Object obj5 = objArr[i10];
                                if ((obj5 instanceof SparseArray) && (((SparseArray) obj5).get(0) instanceof Parcelable)) {
                                    bundle.putSparseParcelableArray(e.f(i10, "params"), (SparseArray) objArr[i10]);
                                } else if (objArr[i10] instanceof Serializable) {
                                    bundle.putSerializable(e.f(i10, "params"), (Serializable) objArr[i10]);
                                } else {
                                    ProcessBridgeLog.e("EncodeParams", "Encode error:" + objArr[i10]);
                                }
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static Bundle makeBundle(int i9, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("resultCode", i9);
        bundle.putString("resultMsg", str);
        return bundle;
    }

    public static Bundle makeExceptionBundle(Exception exc) {
        Bundle bundle = new Bundle();
        bundle.putInt("resultCode", 101008);
        bundle.putSerializable("resultException", exc);
        return bundle;
    }

    public static Bundle makeInterceptorResultBundle(int i9, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("resultCode", 103000);
        bundle.putInt("interceptorCode", i9);
        bundle.putString("interceptorMsg", str);
        return bundle;
    }

    private static boolean packageArray(Bundle bundle, Object obj, Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType == null) {
            return false;
        }
        if (componentType.equals(Boolean.TYPE)) {
            bundle.putBooleanArray("resultData", (boolean[]) obj);
            return true;
        }
        if (componentType.equals(Character.class)) {
            bundle.putCharArray("resultData", (char[]) obj);
            return true;
        }
        if (componentType.equals(Integer.TYPE)) {
            bundle.putIntArray("resultData", (int[]) obj);
            return true;
        }
        if (componentType.equals(Short.TYPE)) {
            bundle.putShortArray("resultData", (short[]) obj);
            return true;
        }
        if (componentType.equals(Long.TYPE)) {
            bundle.putLongArray("resultData", (long[]) obj);
            return true;
        }
        if (componentType.equals(Float.TYPE)) {
            bundle.putFloatArray("resultData", (float[]) obj);
            return true;
        }
        if (componentType.equals(Double.TYPE)) {
            bundle.putDoubleArray("resultData", (double[]) obj);
            return true;
        }
        if (componentType.equals(Byte.TYPE)) {
            bundle.putByteArray("resultData", (byte[]) obj);
            return true;
        }
        if (componentType.equals(String.class)) {
            bundle.putStringArray("resultData", (String[]) obj);
            return true;
        }
        if (CharSequence.class.isAssignableFrom(componentType)) {
            bundle.putCharSequenceArray("resultData", (CharSequence[]) obj);
            return true;
        }
        if (!Parcelable.class.isAssignableFrom(componentType)) {
            return false;
        }
        bundle.putParcelableArray("resultData", (Parcelable[]) obj);
        return true;
    }

    public static Bundle packageBundle(Object obj, Class<?> cls) {
        Bundle bundle = new Bundle();
        try {
            bundle.putInt("resultCode", 0);
            if (cls.equals(Void.TYPE)) {
                return bundle;
            }
            if (cls.equals(Boolean.TYPE)) {
                bundle.putBoolean("resultData", ((Boolean) obj).booleanValue());
                return bundle;
            }
            if (cls.equals(Character.TYPE)) {
                bundle.putChar("resultData", ((Character) obj).charValue());
                return bundle;
            }
            if (cls.equals(Byte.TYPE)) {
                bundle.putByte("resultData", ((Byte) obj).byteValue());
                return bundle;
            }
            if (cls.equals(Short.TYPE)) {
                bundle.putShort("resultData", ((Short) obj).shortValue());
                return bundle;
            }
            if (cls.equals(Integer.TYPE)) {
                bundle.putInt("resultData", ((Integer) obj).intValue());
                return bundle;
            }
            if (cls.equals(Float.TYPE)) {
                bundle.putFloat("resultData", ((Float) obj).floatValue());
                return bundle;
            }
            if (cls.equals(Long.TYPE)) {
                bundle.putLong("resultData", ((Long) obj).longValue());
                return bundle;
            }
            if (cls.equals(Double.TYPE)) {
                bundle.putDouble("resultData", ((Double) obj).doubleValue());
                return bundle;
            }
            if (cls.equals(String.class)) {
                bundle.putString("resultData", (String) obj);
                return bundle;
            }
            if (cls.equals(Bundle.class)) {
                bundle.putBundle("resultData", (Bundle) obj);
                return bundle;
            }
            if (CharSequence.class.isAssignableFrom(cls)) {
                bundle.putCharSequence("resultData", (CharSequence) obj);
                return bundle;
            }
            if (Array.class.isAssignableFrom(cls)) {
                return !packageArray(bundle, obj, cls) ? makeBundle(101009, "unsupported Array component type") : bundle;
            }
            if (SparseArray.class.isAssignableFrom(cls)) {
                if (cls.getComponentType() == null || !Parcelable.class.isAssignableFrom(cls.getComponentType())) {
                    return makeBundle(101009, "unsupported SparseArray type");
                }
                bundle.putSparseParcelableArray("resultData", (SparseArray) obj);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(cls)) {
                bundle.putSerializable("resultData", (Serializable) obj);
                return bundle;
            }
            if (Parcelable.class.isAssignableFrom(cls)) {
                bundle.putParcelable("resultData", (Parcelable) obj);
                return bundle;
            }
            if (IBinder.class.isAssignableFrom(cls)) {
                bundle.putBinder("resultData", (IBinder) obj);
                return bundle;
            }
            if (cls.equals(Size.class)) {
                bundle.putSize("resultData", (Size) obj);
                return bundle;
            }
            if (!cls.equals(SizeF.class)) {
                return makeBundle(101009, "unsupported type");
            }
            bundle.putSizeF("resultData", (SizeF) obj);
            return bundle;
        } catch (Exception e3) {
            return makeBundle(101009, e3.getMessage());
        }
    }
}
