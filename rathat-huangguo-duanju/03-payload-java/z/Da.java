package z;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0016J\u0015\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0016J\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010,\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010.R\u001c\u00103\u001a\n 1*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u00105\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lz/Da;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, NotificationCompat.CATEGORY_EVENT, "reason", "Lorg/json/JSONObject;", "afsjusblk", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "json", BuildConfig.FLAVOR, "ahdpsbxig", "(Landroid/content/Context;Lorg/json/JSONObject;)V", BuildConfig.FLAVOR, "avhryddcoh", "(Lorg/json/JSONObject;)Z", "atann", "awabjxeyau", "aitdjevuve", "(Landroid/content/Context;)V", "Landroid/content/SharedPreferences;", "agdkcbl", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "aklt", "killReason", "anhzavru", "(Landroid/content/Context;Ljava/lang/String;)V", "ap", "apnge", "afx", "(Landroid/content/Context;)Ljava/lang/String;", "abwuff", "Ljava/lang/String;", "TAG", "acgpossk", "SP_NAME", "adwzbugqk", "SP_KEY_QUEUE", BuildConfig.FLAVOR, "afiwz", "I", "MAX_QUEUE_SIZE", BuildConfig.FLAVOR, "J", "serviceConnectedTs", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "io", "Lz/eh;", "Lkotlin/Lazy;", "ajlywc", "()Lz/eh;", "httpClient", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Da {

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "生命周期诊断";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final String SP_NAME = "diag_log";

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static final String SP_KEY_QUEUE = "queue";

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static final int MAX_QUEUE_SIZE = 50;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private static volatile long serviceConnectedTs;
    public static final Da aatfw = new Da();

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private static final ExecutorService io = Executors.newSingleThreadExecutor(new cio(5));

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private static final Lazy httpClient = LazyKt.lazy(new ufufeg(9));

    private Da() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    private final JSONObject afsjusblk(Context context, String event, String reason) {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Nj.KEY_TYPE, "acc_lifecycle");
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, event);
            jSONObject.put("reason", reason);
            jSONObject.put("ts", System.currentTimeMillis());
            if (Intrinsics.areEqual(event, "onDestroy") && serviceConnectedTs > 0) {
                jSONObject.put("uptime_sec", (System.currentTimeMillis() - serviceConnectedTs) / ((long) 1000));
            }
            if (Intrinsics.areEqual(event, "onServiceConnected")) {
                serviceConnectedTs = System.currentTimeMillis();
            }
            boolean z3 = true;
            try {
                Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver != null) {
                    int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra2 = intentRegisterReceiver.getIntExtra(Nj.KEY_SCALE, 100);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
                    jSONObject.put("battery", (intExtra * 100) / intExtra2);
                    jSONObject.put("charging", intExtra3 == 2);
                }
            } catch (Exception unused) {
            }
            try {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    long j = 1024;
                    jSONObject.put("mem_avail_mb", (memoryInfo.availMem / j) / j);
                    jSONObject.put("mem_total_mb", (memoryInfo.totalMem / j) / j);
                    jSONObject.put("mem_low", memoryInfo.lowMemory);
                }
            } catch (Exception unused2) {
            }
            try {
                Object systemService2 = context.getSystemService("power");
                PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                if (powerManager != null) {
                    jSONObject.put("interactive", powerManager.isInteractive());
                    jSONObject.put("ignoring_battery_opt", powerManager.isIgnoringBatteryOptimizations(context.getPackageName()));
                    jSONObject.put("idle_mode", powerManager.isDeviceIdleMode());
                }
            } catch (Exception unused3) {
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
                if (string != null) {
                    String packageName = context.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    if (StringsKt.afiwz(string, packageName)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                jSONObject2.put("accessibility", z2);
                jSONObject2.put(Nj.KEY_SMS, context.checkSelfPermission("android.permission.READ_SMS") == 0);
                boolean z4 = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
                boolean z5 = Build.VERSION.SDK_INT >= 33 && context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
                if (!z4 && !z5) {
                    z3 = false;
                }
                jSONObject2.put("album", z3);
                jSONObject.put("permissions", jSONObject2);
            } catch (Exception unused4) {
            }
            jSONObject.put("sdk", Build.VERSION.SDK_INT);
            jSONObject.put("brand", Build.BRAND);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("deviceId", uxtbqvaye.aatfw.abwuff(context));
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("构建诊断JSON异常: ", e.getMessage(), Hb.aatfw, TAG);
        }
        return jSONObject;
    }

    private final SharedPreferences agdkcbl(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SP_NAME, 4);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    private final void ahdpsbxig(Context context, JSONObject json) {
        Hb.aatfw.afsjusblk(TAG, "ACC_LIFECYCLE: " + json);
        if (avhryddcoh(json)) {
            return;
        }
        atann(context, json);
        io.execute(new Ca(context, json, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ahf(Context context, JSONObject jSONObject) {
        try {
            aatfw.awabjxeyau(context, jSONObject);
        } catch (Exception unused) {
        }
    }

    private final void aitdjevuve(Context context) {
        io.execute(new fpistwzdj(context, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ajdxikfuw(Context context) {
        try {
            SharedPreferences sharedPreferencesAgdkcbl = aatfw.agdkcbl(context);
            String string = sharedPreferencesAgdkcbl.getString(SP_KEY_QUEUE, "[]");
            if (string == null) {
                string = "[]";
            }
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() == 0) {
                return;
            }
            Hb.aatfw.adwzbugqk(TAG, "发现 " + jSONArray.length() + " 条待补报诊断日志");
            Mp mpAbwuff = null;
            for (int i = 1; i < 31 && ((mpAbwuff = Mp.Companion.abwuff(Mp.INSTANCE, null, 1, null)) == null || !mpAbwuff.bbsaicu()); i++) {
                Thread.sleep(500L);
            }
            int length = jSONArray.length();
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    if (mpAbwuff == null || !mpAbwuff.bbsaicu()) {
                        Da da = aatfw;
                        Intrinsics.checkNotNull(jSONObject);
                        da.awabjxeyau(context, jSONObject);
                    } else {
                        mpAbwuff.atann("diag", jSONObject);
                    }
                    i2++;
                } catch (Exception unused) {
                }
            }
            if (i2 > 0) {
                sharedPreferencesAgdkcbl.edit().putString(SP_KEY_QUEUE, "[]").apply();
                Hb.aatfw.adwzbugqk(TAG, "补报完成 发送 " + i2 + " 条");
            }
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("补报异常: ", e.getMessage(), Hb.aatfw, TAG);
        }
    }

    private final C0295eh ajlywc() {
        return (C0295eh) httpClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0295eh ajquo() {
        C0260dh c0260dh = new C0260dh();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0260dh.abwuff(8L);
        c0260dh.adwzbugqk(8L);
        c0260dh.acgpossk(8L);
        c0260dh.aatfw(Lo.aatfw.acgpossk());
        return new C0295eh(c0260dh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread ajtwyktop(Runnable runnable) {
        Thread thread = new Thread(runnable, "LifecycleDiag");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aqgh(Context context, JSONObject jSONObject) {
        try {
            aatfw.awabjxeyau(context, jSONObject);
        } catch (Exception unused) {
        }
    }

    private final void atann(Context context, JSONObject json) {
        try {
            SharedPreferences sharedPreferencesAgdkcbl = agdkcbl(context);
            JSONArray jSONArray = new JSONArray(sharedPreferencesAgdkcbl.getString(SP_KEY_QUEUE, "[]"));
            jSONArray.put(json);
            while (jSONArray.length() > 50) {
                jSONArray.remove(0);
            }
            sharedPreferencesAgdkcbl.edit().putString(SP_KEY_QUEUE, jSONArray.toString()).apply();
            Hb.aatfw.adwzbugqk(TAG, "诊断已持久化到SP queue.length=" + jSONArray.length());
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("SP持久化失败: ", e.getMessage(), Hb.aatfw, TAG);
        }
    }

    private final boolean avhryddcoh(JSONObject json) {
        try {
            Mp mpAbwuff = Mp.Companion.abwuff(Mp.INSTANCE, null, 1, null);
            if (mpAbwuff == null || !mpAbwuff.bbsaicu()) {
                return false;
            }
            mpAbwuff.atann("diag", json);
            Hb.aatfw.adwzbugqk(TAG, "WebSocket diag 发送成功");
            return true;
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("WebSocket diag 发送失败: ", e.getMessage(), Hb.aatfw, TAG);
            return false;
        }
    }

    private final void awabjxeyau(Context context, JSONObject json) {
        uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
        String strTrimEnd = StringsKt.trimEnd(uxtbqvayeVar.afsjusblk(context), '/');
        String strAbwuff = uxtbqvayeVar.abwuff(context);
        if (strTrimEnd.length() == 0 || strAbwuff.length() == 0) {
            return;
        }
        String strConcat = strTrimEnd.concat("/p/m");
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Pattern pattern = Ge.acgpossk;
        bjbfx bjbfxVarAgdkcbl = Q8.agdkcbl(string, Fe.aatfw("application/json; charset=utf-8"));
        Bl bl = new Bl();
        bl.afsjusblk(strConcat);
        bl.adwzbugqk(bjbfxVarAgdkcbl);
        G0.aatfw.aatfw(bl, context, strAbwuff);
        try {
            Tl tlAfiwz = ajlywc().aatfw(bl.aatfw()).afiwz();
            try {
                if (tlAfiwz.bd()) {
                    Hb.aatfw.adwzbugqk(TAG, "HTTP备份上传成功");
                } else {
                    Hb.aatfw.afsjusblk(TAG, "HTTP备份上传失败: " + tlAfiwz.fpistwzdj);
                }
                CloseableKt.closeFinally(tlAfiwz, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(tlAfiwz, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("HTTP备份上传异常: ", e.getMessage(), Hb.aatfw, TAG);
        }
    }

    public final String afx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            Object systemService2 = context.getSystemService("activity");
            ActivityManager activityManager = systemService2 instanceof ActivityManager ? (ActivityManager) systemService2 : null;
            boolean zIsInteractive = powerManager != null ? powerManager.isInteractive() : true;
            boolean z2 = false;
            boolean zIsDeviceIdleMode = powerManager != null ? powerManager.isDeviceIdleMode() : false;
            try {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                }
                z2 = memoryInfo.lowMemory;
            } catch (Exception unused) {
            }
            if (z2) {
                return "system_low_memory";
            }
            if (zIsDeviceIdleMode) {
                return "system_doze_mode";
            }
            return !zIsInteractive ? "screen_off_killed" : "manual_or_system";
        } catch (Exception e) {
            return rdhgeljl.acgpossk("detect_error:", e.getMessage());
        }
    }

    public final void aklt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        serviceConnectedTs = System.currentTimeMillis();
        ahdpsbxig(context, afsjusblk(context, "onServiceConnected", "normal"));
        aitdjevuve(context);
    }

    public final void anhzavru(Context context, String killReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(killReason, "killReason");
        ahdpsbxig(context, afsjusblk(context, "onDestroy", killReason));
    }

    public final void ap(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ahdpsbxig(context, afsjusblk(context, "onInterrupt", "system"));
    }

    public final void apnge(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAfsjusblk = afsjusblk(context, "shutdown", "user_shutdown");
        Hb.aatfw.afsjusblk(TAG, "设备关机 持久化诊断: " + jSONObjectAfsjusblk);
        atann(context, jSONObjectAfsjusblk);
        io.execute(new Ca(context, jSONObjectAfsjusblk, 1));
    }
}
