package net.nimbus.note.app;

import a.i;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.webkit.WebView;
import f.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import q0.k;
import s.b;
import v.h;
import w.r;
import x.a;
import x.f;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class UploadModel extends VpnService {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile UploadModel f589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f590g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ParcelFileDescriptor f593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f594d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f591a = new h(new i(5, this));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.i f592b = new c.i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f595e = e.OFF;

    public static void a(VpnService.Builder builder, f fVar, String str) {
        Iterator it = fVar.iterator();
        while (((a) it).hasNext()) {
            String str2 = (String) ((a) it).next();
            try {
                builder.addDisallowedApplication(str2);
                Log.i("BlockingVpnService", "VPN " + str + "：" + str2);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("BlockingVpnService", "VPN 应用未安装，跳过：" + str2);
            } catch (RuntimeException e2) {
                Log.w("BlockingVpnService", "VPN 排除应用失败：" + str2, e2);
            }
        }
    }

    public final void b(VpnService.Builder builder) {
        Set set = s.a.f773a;
        int i2 = 0;
        List<PackageInfo> installedPackages = getPackageManager().getInstalledPackages(0);
        installedPackages.getClass();
        ArrayList arrayList = new ArrayList(w.i.j0(installedPackages));
        Iterator<T> it = installedPackages.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackageInfo) it.next()).packageName);
        }
        set.getClass();
        f fVar = new f();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            if (!set.contains(str)) {
                fVar.add(str);
            }
        }
        f fVarA = r.a(fVar);
        Log.i("BlockingVpnService", "blacklist 禁网名单：" + set + "，直连应用 " + fVarA.a() + " 个");
        a(builder, fVarA, "blacklist 直连");
    }

    public final void c(VpnService.Builder builder) {
        String str;
        String string;
        String string2;
        PackageInfo currentWebViewPackage;
        f fVar = new f();
        String str2 = this.f594d;
        this.f592b.getClass();
        try {
            str = (Build.VERSION.SDK_INT < 26 || (currentWebViewPackage = WebView.getCurrentWebViewPackage()) == null) ? null : currentWebViewPackage.packageName;
        } catch (RuntimeException e2) {
            Log.w("VpnPackageResolver", "读取当前 WebView Provider 失败", e2);
        }
        f fVar2 = new f();
        if (str != null && (string2 = k.t0(str).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                fVar2.add(string2);
            }
        }
        fVar2.addAll(s.a.f775c);
        if (str2 != null && (string = k.t0(str2).toString()) != null) {
            String str3 = string.length() > 0 ? string : null;
            if (str3 != null) {
                fVar2.add(str3);
            }
        }
        fVar.addAll(r.a(fVar2));
        fVar.add(getPackageName());
        fVar.addAll(s.a.f774b);
        a(builder, r.a(fVar), "global 豁免");
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f589f = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        f590g = false;
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.f593c;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (IOException e2) {
            Log.w("BlockingVpnService", "关闭 VPN 接口失败", e2);
        }
        this.f593c = null;
        f589f = null;
        super.onDestroy();
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        f590g = false;
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.f593c;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (IOException e2) {
            Log.w("BlockingVpnService", "关闭 VPN 接口失败", e2);
        }
        this.f593c = null;
        stopForeground(true);
        stopSelf();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        String stringExtra;
        String string;
        String string2;
        String stringExtra2;
        e eVar = e.OFF;
        String str = null;
        if (intent == null || (stringExtra = intent.getStringExtra("net.nimbus.note.app.vpn.MODE")) == null || k.p0(stringExtra)) {
            stringExtra = null;
        }
        e.f225c.getClass();
        e eVarC = c.i.c(stringExtra);
        if (eVarC == null) {
            b bVar = (b) this.f591a.getValue();
            bVar.getClass();
            eVarC = c.i.c(bVar.f776a.getString("mode", null));
            if (eVarC == null) {
                eVarC = eVar;
            }
        }
        this.f595e = eVarC;
        if (intent == null || (stringExtra2 = intent.getStringExtra("net.nimbus.note.app.vpn.PROTECTED_PACKAGE_NAME")) == null || (string = k.t0(stringExtra2).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            this.f594d = string;
            b bVar2 = (b) this.f591a.getValue();
            bVar2.getClass();
            String string3 = k.t0(string).toString();
            if (string3.length() != 0) {
                bVar2.f776a.edit().putString("package_name", string3).apply();
            }
        } else {
            String string4 = ((b) this.f591a.getValue()).f776a.getString("package_name", null);
            if (string4 != null && (string2 = k.t0(string4).toString()) != null && string2.length() > 0) {
                str = string2;
            }
            if (str != null) {
                this.f594d = str;
            }
        }
        if (this.f593c != null) {
            f590g = true;
            return 1;
        }
        if (this.f595e == eVar) {
            Log.w("BlockingVpnService", "VPN 模式为 off，不建连");
            f590g = false;
            stopSelf();
        } else {
            try {
                VpnService.Builder builderAddRoute = new VpnService.Builder(this).addAddress("10.99.0.1", 32).addRoute("0.0.0.0", 0);
                builderAddRoute.getClass();
                if (this.f595e == e.GLOBAL) {
                    c(builderAddRoute);
                } else {
                    b(builderAddRoute);
                }
                ParcelFileDescriptor parcelFileDescriptorEstablish = builderAddRoute.establish();
                if (parcelFileDescriptorEstablish == null) {
                    Log.w("BlockingVpnService", "VPN establish 返回空，建连失败");
                    f590g = false;
                    stopSelf();
                } else {
                    this.f593c = parcelFileDescriptorEstablish;
                    f590g = true;
                }
            } catch (RuntimeException e2) {
                Log.w("BlockingVpnService", "VPN 建连失败", e2);
                f590g = false;
                stopSelf();
            }
        }
        return 1;
    }
}
