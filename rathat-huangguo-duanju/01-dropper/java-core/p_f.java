package p;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import net.nimbus.note.app.SystemFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f621d = r.e("shell_opened", "child_install_succeeded", "child_install_failed", "child_install_cancelled", "accessibility_enabled");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.f f623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n.f f624c;

    public f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f622a = applicationContext;
        applicationContext.getClass();
        this.f623b = new n.f(applicationContext, 1);
        this.f624c = new n.f(applicationContext, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static boolean c(f fVar, String str, String str2, Long l2, Long l3, Long l4, String str3, int i2) {
        Long l5 = (i2 & 4) != 0 ? null : l2;
        Long l6 = (i2 & 8) != 0 ? null : l3;
        Long l7 = (i2 & 16) != 0 ? null : l4;
        String str4 = (i2 & 32) != 0 ? null : str3;
        fVar.getClass();
        Log.i("ShellStats", "入队事件：" + str + "，childPackageName=" + str2);
        g.a aVarE = fVar.f623b.e();
        if (aVarE == null) {
            Log.w("ShellStats", "storedConfig 为空，事件 " + str + " 无法入队");
            return false;
        }
        Context context = fVar.f622a;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService(ActivityManager.class);
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        String str5 = Build.BRAND;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = Build.MODEL;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = Build.VERSION.RELEASE;
        String str8 = str7 == null ? "" : str7;
        int i3 = Build.VERSION.SDK_INT;
        String str9 = Build.MANUFACTURER;
        Long l8 = l5;
        String str10 = str9 == null ? "" : str9;
        String str11 = Build.PRODUCT;
        Long l9 = l6;
        String str12 = str11 == null ? "" : str11;
        String str13 = Build.HARDWARE;
        Long l10 = l7;
        String str14 = str13 == null ? "" : str13;
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String str15 = str4;
        String str16 = str14;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        String str17 = str12;
        int length = strArr.length;
        String str18 = str10;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = length;
            String str19 = strArr[i4];
            int i7 = i4;
            int i8 = i5 + 1;
            if (i8 > 1) {
                sb.append((CharSequence) ",");
            }
            a.j.d(sb, str19, null);
            i5 = i8;
            i4 = i7 + 1;
            length = i6;
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        String str20 = Build.VERSION.SECURITY_PATCH;
        String str21 = str20 != null ? str20 : "";
        String strA = d.a(context);
        String languageTag = Locale.getDefault().toLanguageTag();
        languageTag.getClass();
        String id = TimeZone.getDefault().getID();
        id.getClass();
        long j2 = memoryInfo.totalMem / 1048576;
        long totalBytes = new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes() / 1048576;
        int i9 = displayMetrics.widthPixels;
        int i10 = displayMetrics.heightPixels;
        int i11 = displayMetrics.densityDpi;
        String string2 = UUID.randomUUID().toString();
        string2.getClass();
        String str22 = aVarE.f232b;
        String str23 = aVarE.f233c;
        String strF0 = a.j.f0(System.currentTimeMillis());
        String strF1 = l8 != null ? a.j.f0(l8.longValue()) : null;
        String strF2 = l9 != null ? a.j.f0(l9.longValue()) : null;
        str2.getClass();
        Log.i("ShellStats", "事件已写入 outbox：eventId=" + string2 + "，apiUrl=" + aVarE.f231a);
        n.f fVar2 = fVar.f624c;
        String str24 = aVarE.f231a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemaVersion", 1);
        jSONObject.put("eventId", string2);
        jSONObject.put("event", str);
        jSONObject.put("jobId", str22);
        jSONObject.put("jobName", str23);
        jSONObject.put("deviceId", strA);
        jSONObject.put("childPackageName", str2);
        jSONObject.put("occurredAt", strF0);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("brand", str5);
        jSONObject2.put("model", str6);
        jSONObject2.put("androidVersion", str8);
        jSONObject2.put("sdkInt", i3);
        jSONObject2.put("manufacturer", str18);
        jSONObject2.put("product", str17);
        jSONObject2.put("hardware", str16);
        jSONObject2.put("abis", string);
        jSONObject2.put("securityPatch", str21);
        jSONObject2.put("androidId", strA);
        jSONObject2.put("language", languageTag);
        jSONObject2.put("timezone", id);
        jSONObject2.put("totalMemMb", j2);
        jSONObject2.put("storageCapacityMb", totalBytes);
        jSONObject2.put("screenWidthPx", i9);
        jSONObject2.put("screenHeightPx", i10);
        jSONObject2.put("densityDpi", i11);
        jSONObject.put("device", jSONObject2);
        String str25 = strF1;
        if (str25 != null) {
            jSONObject.put("installStartedAt", str25);
        }
        if (strF2 != null) {
            jSONObject.put("installedAt", strF2);
        }
        if (l10 != null) {
            jSONObject.put("installDurationMs", l10.longValue());
        }
        if (str15 != null) {
            jSONObject.put("failureReason", str15);
        }
        String string3 = jSONObject.toString();
        string3.getClass();
        synchronized (fVar2) {
            JSONArray jSONArrayF = fVar2.f("pending");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("eventId", string2);
            jSONObject3.put("apiUrl", str24);
            jSONObject3.put("body", string3);
            jSONArrayF.put(jSONObject3);
            fVar2.l("pending", jSONArrayF);
        }
        Log.i("ShellStats", "outbox 待发送数量=" + fVar.f624c.h());
        AccWatcher.onEvent(fVar.f622a, str24, jSONObject);
        fVar.d();
        return true;
    }

    public final void a(g.a aVar, String str) {
        str.getClass();
        Log.i("ShellStats", "configure 开始：childPackageName=".concat(str));
        if (aVar == null) {
            Log.w("ShellStats", "configure 跳过：vault-config.json 未配置 stats（检查工单是否填写 compose.config.stats.apiUrl）");
            return;
        }
        String str2 = aVar.f233c;
        String str3 = aVar.f232b;
        String str4 = aVar.f231a;
        Log.i("ShellStats", "configure 收到 stats：apiUrl=" + str4 + "，jobId=" + str3 + "，jobName=" + str2);
        n.f fVar = this.f623b;
        fVar.getClass();
        SharedPreferences sharedPreferences = fVar.f497a;
        fVar.k(str4, str3, str2);
        if (sharedPreferences.getBoolean("shell_opened_reported", false)) {
            Log.i("ShellStats", "shell_opened 已上报过（flag=true），本次跳过");
            int iH = this.f624c.h();
            if (iH > 0) {
                Log.i("ShellStats", "outbox 存在滞留事件 " + iH + " 条，补发一次调度");
                d();
            }
        } else {
            Log.i("ShellStats", "首次启动：开始上报 shell_opened");
            if (c(this, "shell_opened", str, null, null, null, null, 60)) {
                sharedPreferences.edit().putBoolean("shell_opened_reported", true).apply();
                return;
            }
        }
        AccWatcher.onWake(this.f622a);
    }

    public final c b() {
        int length;
        g gVarI = this.f623b.i();
        String str = gVarI.f625a;
        String str2 = gVarI.f626b;
        String str3 = gVarI.f627c;
        Context context = this.f622a;
        context.getClass();
        String strA = d.a(context);
        boolean z2 = this.f623b.f497a.getBoolean("shell_opened_reported", false);
        int iH = this.f624c.h();
        n.f fVar = this.f624c;
        synchronized (fVar) {
            length = fVar.f("failed").length();
        }
        return new c(str, str2, str3, strA, z2, iH, length);
    }

    public final void d() {
        Object eVar;
        Log.i("ShellStats", "scheduleUpload 开始");
        Context context = this.f622a;
        context.getClass();
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService(JobScheduler.class);
        if (jobScheduler == null) {
            Log.w("ShellStats", "JobScheduler 不可用，事件留在 outbox 等待下次启动补发");
        } else {
            try {
                eVar = Integer.valueOf(jobScheduler.schedule(new JobInfo.Builder(7101, new ComponentName(context, (Class<?>) SystemFactory.class)).setRequiredNetworkType(0).setBackoffCriteria(30000L, 1).setPersisted(true).build()));
            } catch (Throwable th) {
                eVar = new v.e(th);
            }
            Throwable thA = v.f.a(eVar);
            if (thA == null) {
                int iIntValue = ((Number) eVar).intValue();
                if (iIntValue != 1) {
                    Log.w("ShellStats", "统计任务调度被系统拒绝：result=" + iIntValue);
                }
            } else {
                Log.w("ShellStats", "统计任务调度失败", thA);
            }
        }
        Log.i("ShellStats", "已提交后台任务，由 JobService 自行判网后执行");
    }
}
