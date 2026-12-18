package c;

import a.j;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import d.v0;
import g0.k;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import net.nimbus.note.app.NotificationClient;
import r0.m;
import w.o;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class i {
    public static String a(Drawable drawable) {
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
                drawableMutate = drawable.mutate();
                drawableMutate.getClass();
            }
            drawableMutate.setBounds(0, 0, 192, 192);
            drawableMutate.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (!bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                    throw new IllegalStateException("无法编码 APK 图标");
                }
                String str = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                byteArrayOutputStream.close();
                bitmapCreateBitmap.recycle();
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j.k(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            bitmapCreateBitmap.recycle();
            throw th3;
        }
    }

    public static Intent b(Context context, v0 v0Var) throws IOException {
        Object eVar;
        String str;
        String str2 = v0Var.f198c;
        File file = new File(str2);
        if (!file.isFile() || !file.canRead() || file.length() <= 0) {
            throw new IOException("APK 文件为空或不可读取：".concat(str2));
        }
        Context applicationContext = context.getApplicationContext();
        Set set = NotificationClient.f552a;
        applicationContext.getClass();
        File canonicalFile = applicationContext.getCacheDir().getCanonicalFile();
        File canonicalFile2 = file.getCanonicalFile();
        try {
            canonicalFile2.getClass();
            canonicalFile.getClass();
            eVar = k.l0(canonicalFile2, canonicalFile).getPath();
        } catch (Throwable th) {
            eVar = new v.e(th);
        }
        if (eVar instanceof v.e) {
            eVar = "";
        }
        String str3 = (String) eVar;
        str3.getClass();
        List listR0 = q0.k.r0(str3, new char[]{File.separatorChar});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() >= 2) {
            Set set2 = NotificationClient.f552a;
            if (arrayList.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            if (set2.contains(arrayList.get(0))) {
                Uri.Builder builderAuthority = new Uri.Builder().scheme("content").authority(applicationContext.getPackageName() + ".shell.fileprovider");
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    builderAuthority.appendPath((String) obj2);
                }
                Uri uriBuild = builderAuthority.build();
                uriBuild.getClass();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriBuild, "application/vnd.android.package-archive");
                intent.putExtra("android.intent.extra.RETURN_RESULT", true);
                intent.addFlags(67108865);
                List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intent, 0);
                listQueryIntentActivities.getClass();
                Iterator<T> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                    if (activityInfo != null && (str = activityInfo.packageName) != null) {
                        applicationContext.grantUriPermission(str, uriBuild, 1);
                    }
                }
                return intent;
            }
        }
        g0.j.d("共享文件必须位于 cacheDir 的可共享目录：", file.getAbsolutePath());
        return null;
    }

    public static f.e c(String str) {
        Object lowerCase;
        Object next;
        String str2;
        String string;
        c0.a aVar = f.e.f228f;
        aVar.getClass();
        w.a aVar2 = new w.a(aVar);
        do {
            lowerCase = null;
            if (aVar2.hasNext()) {
                next = aVar2.next();
                str2 = ((f.e) next).f229b;
                if (str != null && (string = q0.k.t0(str).toString()) != null) {
                    Locale locale = Locale.US;
                    locale.getClass();
                    lowerCase = string.toLowerCase(locale);
                    lowerCase.getClass();
                }
            }
            return (f.e) lowerCase;
        } while (!str2.equals(lowerCase));
        lowerCase = next;
        return (f.e) lowerCase;
    }

    public static o.e d(Context context, String str) {
        PackageInfo packageInfo;
        context.getClass();
        str.getClass();
        try {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            if (Build.VERSION.SDK_INT >= 33) {
                packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                packageInfo.getClass();
            } else {
                packageInfo = packageManager.getPackageInfo(str, 0);
                packageInfo.getClass();
            }
            return new o.e(packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean e(Context context, String str, o.e eVar) {
        context.getClass();
        str.getClass();
        o.e eVarD = d(context, str);
        if (eVarD == null) {
            return false;
        }
        return eVar == null || eVarD.f603a != eVar.f603a;
    }

    public static l.b g(Context context, File file) throws IOException {
        Object eVar;
        Object eVar2;
        Object eVar3;
        String str;
        l.a aVar;
        context.getClass();
        if (!file.isFile() || !file.canRead() || file.length() <= 0) {
            throw new IOException("APK 文件为空或不可读取");
        }
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        PackageInfo packageArchiveInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageArchiveInfo(absolutePath, PackageManager.PackageInfoFlags.of(513L)) : packageManager.getPackageArchiveInfo(absolutePath, (int) 513);
        if (packageArchiveInfo == null) {
            throw new IOException("无法解析 APK 信息");
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        if (applicationInfo == null) {
            throw new IOException("APK 缺少 application 信息");
        }
        String[] strArr = packageArchiveInfo.splitNames;
        if (strArr != null && strArr.length != 0) {
            throw new IOException("仅支持可独立安装的单体 APK");
        }
        applicationInfo.sourceDir = file.getAbsolutePath();
        applicationInfo.publicSourceDir = file.getAbsolutePath();
        String str2 = packageArchiveInfo.packageName;
        String string = str2 != null ? q0.k.t0(str2).toString() : null;
        String str3 = string == null ? "" : string;
        if (str3.length() == 0) {
            throw new IOException("APK 缺少包名");
        }
        try {
            eVar = q0.k.t0(packageManager.getApplicationLabel(applicationInfo).toString()).toString();
        } catch (Throwable th) {
            eVar = new v.e(th);
        }
        if (eVar instanceof v.e) {
            eVar = "";
        }
        CharSequence charSequence = (CharSequence) eVar;
        if (charSequence.length() == 0) {
            charSequence = str3;
        }
        String str4 = (String) charSequence;
        try {
            eVar2 = applicationInfo.loadIcon(packageManager);
        } catch (Throwable th2) {
            eVar2 = new v.e(th2);
        }
        Drawable drawable = (Drawable) (v.f.a(eVar2) == null ? eVar2 : packageManager.getDefaultActivityIcon());
        if (eVar2 instanceof v.e) {
            eVar2 = null;
        }
        Drawable drawable2 = (Drawable) eVar2;
        if (drawable2 != null) {
            try {
                eVar3 = a(drawable2);
            } catch (Throwable th3) {
                eVar3 = new v.e(th3);
            }
            if (eVar3 instanceof v.e) {
                eVar3 = "";
            }
            str = (String) eVar3;
        } else {
            str = null;
        }
        String str5 = str == null ? "" : str;
        String str6 = packageArchiveInfo.versionName;
        String string2 = str6 != null ? q0.k.t0(str6).toString() : null;
        String str7 = string2 == null ? "" : string2;
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageArchiveInfo.getLongVersionCode() : packageArchiveInfo.versionCode;
        long length = file.length();
        drawable.getClass();
        ActivityInfo[] activityInfoArr = packageArchiveInfo.activities;
        int i2 = 0;
        if (activityInfoArr == null) {
            activityInfoArr = new ActivityInfo[0];
        }
        ArrayList arrayList = new ArrayList();
        int length2 = activityInfoArr.length;
        while (i2 < length2) {
            ActivityInfo activityInfo = activityInfoArr[i2];
            String str8 = activityInfo.name;
            String string3 = str8 != null ? q0.k.t0(str8).toString() : null;
            if (string3 == null) {
                string3 = "";
            }
            if (string3.length() == 0) {
                i2 = i2;
                aVar = null;
            } else {
                String string4 = q0.k.t0(string3).toString();
                if (q0.k.s0(string4, '.')) {
                    string4 = str3.concat(string4);
                } else {
                    if (!q0.k.i0(string4, '.')) {
                        string4 = str3 + "." + string4;
                    }
                    aVar = new l.a(string4, activityInfo.exported, activityInfo.enabled);
                }
                aVar = new l.a(string4, activityInfo.exported, activityInfo.enabled);
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
            i2++;
            activityInfoArr = activityInfoArr;
        }
        return new l.b(file, str4, str3, str7, longVersionCode, length, drawable, str5, w.g.m0(arrayList, new h.i(new h.i(new h.h(1), 2), 1)));
    }

    public static o.d h(Context context, f.d dVar) {
        dVar.getClass();
        String str = dVar.f219a;
        Intent intentI = i(context, dVar);
        if (intentI == null) {
            Log.w("TargetAppLauncher", "无法解析目标包启动 Intent：" + str);
            return o.c.f602a;
        }
        try {
            context.startActivity(intentI);
            return o.b.f601a;
        } catch (Exception e2) {
            Log.w("TargetAppLauncher", "拉起目标包失败：" + str, e2);
            return new o.a(e2);
        }
    }

    public static Intent i(Context context, f.d dVar) {
        Intent intentAddFlags;
        List<ResolveInfo> listQueryIntentActivities;
        ActivityInfo activityInfo;
        dVar.getClass();
        String str = dVar.f219a;
        String str2 = dVar.f220b;
        String string = str2 != null ? q0.k.t0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            intentAddFlags = null;
        } else {
            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
            if (q0.k.s0(string, '.')) {
                string = str + string;
            } else if (!q0.k.i0(string, '.')) {
                string = str + "." + string;
            }
            intentAddFlags = intentAddCategory.setClassName(str, string).addFlags(268435456);
        }
        if (intentAddFlags != null) {
            if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
                intentAddFlags = null;
            }
            if (intentAddFlags != null) {
                return intentAddFlags;
            }
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            return launchIntentForPackage.addFlags(268435456);
        }
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(str);
        intent.getClass();
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        try {
            listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0);
            listQueryIntentActivities.getClass();
        } catch (RuntimeException e2) {
            Log.w("TargetAppLauncher", "查询目标包启动 Activity 失败", e2);
            listQueryIntentActivities = o.f894b;
        }
        ResolveInfo resolveInfo = listQueryIntentActivities.isEmpty() ? null : listQueryIntentActivities.get(0);
        if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null) {
            return null;
        }
        return new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setClassName(activityInfo.packageName, activityInfo.name).addFlags(268435456);
    }

    public b f(Context context, f.d dVar) {
        ResolveInfo resolveInfo;
        ServiceInfo serviceInfo;
        dVar.getClass();
        String str = dVar.f219a;
        str.getClass();
        boolean z2 = false;
        boolean z3 = d(context, str) != null;
        if (z3 && dVar.f223e.f216a == f.b.f214d) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
            if (accessibilityManager == null) {
                Log.w("AccessibilityProbe", "无障碍服务不可用，按未启用处理");
            } else {
                try {
                    List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                    enabledAccessibilityServiceList.getClass();
                    if (!enabledAccessibilityServiceList.isEmpty()) {
                        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                            if (j0.g.a((accessibilityServiceInfo == null || (resolveInfo = accessibilityServiceInfo.getResolveInfo()) == null || (serviceInfo = resolveInfo.serviceInfo) == null) ? null : serviceInfo.packageName, str)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                } catch (RuntimeException e2) {
                    Log.w("AccessibilityProbe", "读取已启用无障碍服务失败，按未启用处理", e2);
                }
            }
        }
        return new b(z3, z2);
    }

    public g j(Activity activity, f.d dVar, b bVar) {
        Object cVar;
        a aVar;
        dVar.getClass();
        bVar.getClass();
        f.c cVar2 = dVar.f223e;
        boolean z2 = bVar.f111a;
        boolean z3 = bVar.f112b;
        cVar2.getClass();
        e.b bVar2 = e.b.f208a;
        e.a aVar2 = e.a.f207a;
        if (!z2) {
            cVar = bVar2;
        } else if (cVar2.f216a != f.b.f213c && z3) {
            String str = cVar2.f217b;
            if (str == null) {
                g0.j.a("launch.mode=accessibility-web 缺少 webUrl");
                return null;
            }
            cVar = new e.c(str);
        } else {
            cVar = aVar2;
        }
        if (cVar.equals(bVar2)) {
            return e.f115a;
        }
        if (!cVar.equals(aVar2)) {
            if (cVar instanceof e.c) {
                return new f(((e.c) cVar).f209a);
            }
            throw new m();
        }
        o.d dVarH = h(activity, dVar);
        if (dVarH.equals(o.b.f601a)) {
            aVar = null;
        } else if (dVarH.equals(o.c.f602a)) {
            aVar = a.f108b;
        } else {
            if (!(dVarH instanceof o.a)) {
                throw new m();
            }
            aVar = a.f109c;
        }
        return (aVar == null ? -1 : h.f117a[aVar.ordinal()]) == -1 ? d.f114a : new c(aVar);
    }
}
