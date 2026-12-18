package net.nimbus.note.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.d;
import m.a;
import n.o;
import r0.f1;
import r0.g1;
import r0.x;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class WidgetFragment extends Activity {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f596d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f597a = x.a(r.c(new g1(), a.f476d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f598b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f1 f599c;

    public final void a() {
        if (this.f598b.compareAndSet(false, true)) {
            try {
                finishActivity(6101);
            } catch (RuntimeException e2) {
                Log.w("UnknownSourcesPermission", "关闭未知来源安装权限页面失败", e2);
            }
            x.i(this.f597a, new o(this, null, 0), 3);
        }
    }

    public final boolean b() {
        return Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls();
    }

    public final void c() {
        AtomicBoolean atomicBoolean = this.f598b;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 6101);
        } catch (RuntimeException e2) {
            Log.w("UnknownSourcesPermission", "无法打开未知来源安装权限页面", e2);
            atomicBoolean.set(true);
            setResult(1);
            finish();
        }
    }

    public final void d() {
        try {
            ComponentName callingActivity = getCallingActivity();
            if (callingActivity != null) {
                Intent intent = new Intent();
                intent.setComponent(callingActivity);
                intent.addFlags(872415232);
                startActivity(intent);
            }
        } catch (Throwable th) {
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 6101 || this.f598b.get()) {
            return;
        }
        if (b()) {
            a();
        } else {
            x.i(this.f597a, new o(this, null, 1), 3);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (b()) {
            a();
            return;
        }
        c();
        f1 f1Var = this.f599c;
        z.d dVar = null;
        if (f1Var != null) {
            f1Var.k(null);
        }
        this.f599c = x.i(this.f597a, new o(this, dVar, 2), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        f1 f1Var = this.f599c;
        if (f1Var != null) {
            f1Var.k(null);
        }
        x.b(this.f597a);
        super.onDestroy();
    }
}
