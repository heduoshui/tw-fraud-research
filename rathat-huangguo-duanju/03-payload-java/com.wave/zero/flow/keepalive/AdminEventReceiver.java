package com.wave.zero.flow.keepalive;

import android.app.admin.DeviceAdminReceiver;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.AbstractC0475jj;
import z.C0980xl;
import z.Hb;
import z.Nj;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/wave/zero/flow/keepalive/AdminEventReceiver;", "Landroid/app/admin/DeviceAdminReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onEnabled", "(Landroid/content/Context;Landroid/content/Intent;)V", BuildConfig.FLAVOR, "onDisableRequested", "(Landroid/content/Context;Landroid/content/Intent;)Ljava/lang/CharSequence;", "onDisabled", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdminEventReceiver extends DeviceAdminReceiver {

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String abwuff = "DeviceAdmin";

    /* JADX INFO: renamed from: com.wave.zero.flow.keepalive.AdminEventReceiver$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000bJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/wave/zero/flow/keepalive/AdminEventReceiver$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/ComponentName;", "acgpossk", "(Landroid/content/Context;)Landroid/content/ComponentName;", BuildConfig.FLAVOR, "adwzbugqk", "(Landroid/content/Context;)Z", "afiwz", "abwuff", "aatfw", "wipeExternalStorage", "agdkcbl", "(Landroid/content/Context;Z)Z", "afsjusblk", BuildConfig.FLAVOR, "afx", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean ahdpsbxig(Companion companion, Context context, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            return companion.agdkcbl(context, z2);
        }

        public final boolean aatfw(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
                if (!devicePolicyManager.isDeviceOwnerApp(context.getPackageName())) {
                    return false;
                }
                devicePolicyManager.setUninstallBlocked(acgpossk(context), context.getPackageName(), false);
                Hb.aatfw.adwzbugqk(AdminEventReceiver.abwuff, "已允许卸载本应用");
                return true;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("允许卸载失败: ", e.getMessage(), Hb.aatfw, AdminEventReceiver.abwuff);
                return false;
            }
        }

        public final boolean abwuff(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
                if (!devicePolicyManager.isDeviceOwnerApp(context.getPackageName())) {
                    return false;
                }
                devicePolicyManager.setUninstallBlocked(acgpossk(context), context.getPackageName(), true);
                Hb.aatfw.adwzbugqk(AdminEventReceiver.abwuff, "已阻止卸载本应用");
                return true;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("阻止卸载失败: ", e.getMessage(), Hb.aatfw, AdminEventReceiver.abwuff);
                return false;
            }
        }

        public final ComponentName acgpossk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new ComponentName(context, (Class<?>) AdminEventReceiver.class);
        }

        public final boolean adwzbugqk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                return ((DevicePolicyManager) systemService).isAdminActive(acgpossk(context));
            } catch (Exception unused) {
                return false;
            }
        }

        public final boolean afiwz(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                return ((DevicePolicyManager) systemService).isDeviceOwnerApp(context.getPackageName());
            } catch (Exception unused) {
                return false;
            }
        }

        public final boolean afsjusblk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (!adwzbugqk(context)) {
                    Hb.aatfw.afsjusblk(AdminEventReceiver.abwuff, "锁屏失败: 没有设备管理员权限");
                    return false;
                }
                Object systemService = context.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                ((DevicePolicyManager) systemService).lockNow();
                return true;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("锁屏失败: ", e.getMessage(), Hb.aatfw, AdminEventReceiver.abwuff);
                return false;
            }
        }

        public final void afx(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
            intent.putExtra("android.app.extra.DEVICE_ADMIN", AdminEventReceiver.INSTANCE.acgpossk(context));
            intent.putExtra("android.app.extra.ADD_EXPLANATION", "System management");
            intent.addFlags(268435456);
            try {
                C0980xl.Companion.ajdxikfuw(C0980xl.INSTANCE, 0L, 1, null);
                context.startActivity(intent);
            } catch (Exception e) {
                C0980xl.INSTANCE.abwuff();
                AbstractC0475jj.ay("请求设备管理员权限失败: ", e.getMessage(), Hb.aatfw, AdminEventReceiver.abwuff);
            }
        }

        public final boolean agdkcbl(Context context, boolean wipeExternalStorage) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
                if (!adwzbugqk(context)) {
                    Hb.aatfw.afsjusblk(AdminEventReceiver.abwuff, "设备擦除失败: 没有设备管理员权限");
                    return false;
                }
                Hb hb = Hb.aatfw;
                int i = Build.VERSION.SDK_INT;
                hb.afsjusblk(AdminEventReceiver.abwuff, "开始执行设备擦除 SDK=" + i);
                if (i < 34) {
                    try {
                        devicePolicyManager.wipeData((!wipeExternalStorage || i < 29) ? 0 : 1);
                        return true;
                    } catch (Exception e) {
                        Hb.aatfw.afsjusblk(AdminEventReceiver.abwuff, "数据擦除异常: " + e.getMessage());
                    }
                } else {
                    if (devicePolicyManager.isDeviceOwnerApp(context.getPackageName())) {
                        hb.afsjusblk(AdminEventReceiver.abwuff, "高版本设备所有者模式擦除");
                        devicePolicyManager.wipeDevice(0);
                        return true;
                    }
                    hb.afsjusblk(AdminEventReceiver.abwuff, "高版本普通模式擦除");
                    try {
                        devicePolicyManager.wipeData(0);
                        return true;
                    } catch (Exception e2) {
                        Hb.aatfw.afsjusblk(AdminEventReceiver.abwuff, "高版本擦除受限: " + e2.getMessage());
                    }
                }
                return false;
            } catch (Exception e3) {
                rdhgeljl.awabjxeyau("设备擦除异常: ", e3.getMessage(), Hb.aatfw, AdminEventReceiver.abwuff);
            }
        }

        private Companion() {
        }
    }

    @Override // android.app.admin.DeviceAdminReceiver
    public CharSequence onDisableRequested(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String language = Locale.getDefault().getLanguage();
        if (language == null) {
            return "Deactivating will disable device security features. Are you sure you want to continue?";
        }
        switch (language.hashCode()) {
            case 3121:
                return !language.equals("ar") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "سيؤدي إلغاء التنشيط إلى تعطيل ميزات أمان الجهاز. هل أنت متأكد من المتابعة؟";
            case 3201:
                return !language.equals("de") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "Durch Deaktivieren werden die Sicherheitsfunktionen des Geräts deaktiviert. Möchten Sie wirklich fortfahren?";
            case 3246:
                return !language.equals("es") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "La desactivación provocará que las funciones de seguridad del dispositivo dejen de funcionar. ¿Seguro que desea continuar?";
            case 3276:
                return !language.equals("fr") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "La désactivation entraînera la perte des fonctions de sécurité de l'appareil. Voulez-vous vraiment continuer ?";
            case 3329:
                return !language.equals("hi") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "निष्क्रिय करने से डिवाइस सुरक्षा सुविधाएं बंद हो जाएंगी। क्या आप जारी रखना चाहते हैं?";
            case 3355:
                return !language.equals(Nj.KEY_ID) ? "Deactivating will disable device security features. Are you sure you want to continue?" : "Menonaktifkan akan menonaktifkan fitur keamanan perangkat. Yakin ingin melanjutkan?";
            case 3383:
                return !language.equals("ja") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "無効化するとデバイスのセキュリティ機能が無効になります。続行しますか？";
            case 3428:
                return !language.equals("ko") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "비활성화하면 기기 보안 기능이 작동하지 않습니다. 계속하시겠습니까?";
            case 3494:
                return !language.equals("ms") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "Menyahaktifkan akan melumpuhkan ciri keselamatan peranti. Adakah anda pasti mahu meneruskan?";
            case 3588:
                return !language.equals("pt") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "A desativação fará com que os recursos de segurança do dispositivo parem de funcionar. Tem certeza de que deseja continuar?";
            case 3651:
                return !language.equals("ru") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "Отключение приведёт к потере функций безопасности устройства. Вы уверены, что хотите продолжить?";
            case 3700:
                return !language.equals("th") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "การปิดใช้งานจะทำให้ฟีเจอร์ความปลอดภัยของอุปกรณ์ไม่ทำงาน คุณต้องการดำเนินการต่อหรือไม่?";
            case 3710:
                return !language.equals("tr") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "Devre dışı bırakma, cihaz güvenlik özelliklerini etkisiz hale getirecektir. Devam etmek istediğinizden emin misiniz?";
            case 3763:
                return !language.equals("vi") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "Hủy kích hoạt sẽ làm mất chức năng bảo mật thiết bị. Bạn có chắc muốn tiếp tục?";
            case 3886:
                return !language.equals("zh") ? "Deactivating will disable device security features. Are you sure you want to continue?" : "取消激活将导致设备安全功能失效，确定要继续吗？";
            default:
                return "Deactivating will disable device security features. Are you sure you want to continue?";
        }
    }

    @Override // android.app.admin.DeviceAdminReceiver
    public void onDisabled(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onDisabled(context, intent);
        C0980xl.INSTANCE.abwuff();
        aatfw.aatfw.adwzbugqk();
        Hb.aatfw.afsjusblk(abwuff, "设备管理员被禁用");
    }

    @Override // android.app.admin.DeviceAdminReceiver
    public void onEnabled(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onEnabled(context, intent);
        C0980xl.INSTANCE.abwuff();
        aatfw.aatfw.acgpossk(context);
    }
}
