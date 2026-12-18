package com.wave.zero.flow.features.overlay;

import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.conscrypt.BuildConfig;
import org.lsposed.hiddenapibypass.HiddenApiBypass;
import z.Hb;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006JK\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0018\u00010\u000b2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000b\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0014\u0010\u0006R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/wave/zero/flow/features/overlay/HiddenApiBridge;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "nativeExemptAll", "()Z", "adwzbugqk", "obj", BuildConfig.FLAVOR, "methodName", BuildConfig.FLAVOR, "Ljava/lang/Class;", "paramTypes", "args", "acgpossk", "(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;", "fieldName", "aatfw", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "abwuff", "Ljava/lang/String;", "TAG", "value", "Z", "unlocked", "nativeLoaded", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HiddenApiBridge {
    public static final HiddenApiBridge aatfw = new HiddenApiBridge();

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "HiddenApiBridge";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static volatile boolean unlocked;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static boolean nativeLoaded;

    static {
        try {
            System.loadLibrary("hidden_api_bypass");
            nativeLoaded = true;
        } catch (UnsatisfiedLinkError unused) {
            Hb.aatfw.afsjusblk(TAG, "libhidden_api_bypass.so 加载失败");
        }
    }

    private HiddenApiBridge() {
    }

    private final native boolean nativeExemptAll();

    public final Object aatfw(Object obj, String fieldName) {
        Object next;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(fieldName);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (NoSuchFieldException unused) {
            } catch (Throwable unused2) {
            }
        }
        try {
            List instanceFields = HiddenApiBypass.getInstanceFields(obj.getClass());
            if (instanceFields == null) {
                instanceFields = null;
            }
            if (instanceFields == null) {
                return null;
            }
            Iterator it = instanceFields.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Field) next).getName(), fieldName));
            Field field = (Field) next;
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(obj);
        } catch (Throwable unused3) {
            return null;
        }
    }

    public final boolean abwuff() {
        return unlocked;
    }

    public final Object acgpossk(Object obj, String methodName, Class<?>[] paramTypes, Object... args) {
        Method declaredMethod;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        if (paramTypes != null) {
            try {
                try {
                    declaredMethod = paramTypes.length == 0 ? obj.getClass().getDeclaredMethod(methodName, null) : obj.getClass().getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(paramTypes, paramTypes.length));
                } catch (Throwable unused) {
                    return null;
                }
            } catch (Throwable unused2) {
                Class<?> cls = obj.getClass();
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                spreadBuilder.add(paramTypes);
                spreadBuilder.addSpread(args);
                return HiddenApiBypass.invoke(cls, obj, methodName, spreadBuilder.toArray(new Object[spreadBuilder.size()]));
            }
        }
        declaredMethod.setAccessible(true);
        return args.length == 0 ? declaredMethod.invoke(obj, null) : declaredMethod.invoke(obj, Arrays.copyOf(args, args.length));
    }

    public final boolean adwzbugqk() {
        if (unlocked) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            unlocked = true;
            return true;
        }
        try {
            if (HiddenApiBypass.addHiddenApiExemptions("L")) {
                unlocked = true;
                Hb.aatfw.adwzbugqk(TAG, "✓ 隐藏API已解锁 (LSPosed)");
                return true;
            }
        } catch (Throwable th) {
            rdhgeljl.awabjxeyau("[0] LSPosed失败: ", th.getMessage(), Hb.aatfw, TAG);
        }
        if (nativeLoaded) {
            try {
                if (nativeExemptAll()) {
                    unlocked = true;
                    Hb.aatfw.adwzbugqk(TAG, "✓ 隐藏API已解锁 (JNI)");
                    return true;
                }
            } catch (Throwable th2) {
                rdhgeljl.awabjxeyau("[1] JNI失败: ", th2.getMessage(), Hb.aatfw, TAG);
            }
        }
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
            Object objInvoke = declaredMethod.invoke(null, "dalvik.system.VMRuntime");
            Class cls = objInvoke instanceof Class ? (Class) objInvoke : null;
            if (cls == null) {
                throw new Exception("null");
            }
            Object objInvoke2 = declaredMethod2.invoke(cls, "getRuntime", new Class[0]);
            Method method = objInvoke2 instanceof Method ? (Method) objInvoke2 : null;
            if (method == null) {
                throw new Exception("null");
            }
            Object objInvoke3 = method.invoke(null, null);
            if (objInvoke3 == null) {
                throw new Exception("null");
            }
            Object objInvoke4 = declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{new String[0].getClass()});
            Method method2 = objInvoke4 instanceof Method ? (Method) objInvoke4 : null;
            if (method2 == null) {
                throw new Exception("null");
            }
            method2.invoke(objInvoke3, new String[]{"L"});
            unlocked = true;
            Hb.aatfw.adwzbugqk(TAG, "✓ 隐藏API已解锁 (meta-reflection)");
            return true;
        } catch (Throwable th3) {
            th = th3;
            if (th instanceof InvocationTargetException) {
                th = ((InvocationTargetException) th).getTargetException();
            }
            Hb hb = Hb.aatfw;
            rdhgeljl.awabjxeyau("[2] meta-reflection失败: ", th != null ? th.getMessage() : null, hb, TAG);
            try {
                Class<?> cls2 = Class.forName("sun.misc.Unsafe");
                Field declaredField = cls2.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                if (obj == null) {
                    throw new Exception("null");
                }
                Object objInvoke5 = cls2.getMethod("objectFieldOffset", Field.class).invoke(obj, Class.class.getDeclaredField("classLoader"));
                Intrinsics.checkNotNull(objInvoke5, "null cannot be cast to non-null type kotlin.Long");
                Long l = (Long) objInvoke5;
                l.longValue();
                Class cls3 = Long.TYPE;
                Method method3 = cls2.getMethod("getObject", Object.class, cls3);
                Method method4 = cls2.getMethod("putObject", Object.class, cls3, Object.class);
                Object objInvoke6 = method3.invoke(obj, HiddenApiBridge.class, l);
                method4.invoke(obj, HiddenApiBridge.class, l, null);
                try {
                    Class<?> cls4 = Class.forName("dalvik.system.VMRuntime");
                    Method declaredMethod3 = cls4.getDeclaredMethod("getRuntime", null);
                    declaredMethod3.setAccessible(true);
                    Object objInvoke7 = declaredMethod3.invoke(null, null);
                    Method declaredMethod4 = cls4.getDeclaredMethod("setHiddenApiExemptions", String[].class);
                    declaredMethod4.setAccessible(true);
                    declaredMethod4.invoke(objInvoke7, new String[]{"L"});
                    unlocked = true;
                    hb.adwzbugqk(TAG, "✓ 隐藏API已解锁 (Unsafe)");
                    return unlocked;
                } finally {
                    method4.invoke(obj, HiddenApiBridge.class, l, objInvoke6);
                }
            } catch (Throwable th4) {
                Hb hb2 = Hb.aatfw;
                rdhgeljl.awabjxeyau("[3] Unsafe失败: ", th4.getMessage(), hb2, TAG);
                hb2.abwuff(TAG, "所有解锁方法均失败 SDK=" + Build.VERSION.SDK_INT + " BRAND=" + Build.BRAND + " MODEL=" + Build.MODEL);
                return false;
            }
        }
    }
}
