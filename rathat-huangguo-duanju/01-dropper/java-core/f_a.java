package f;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f211a;

    public a(boolean z2) {
        this.f211a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f211a == ((a) obj).f211a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f211a);
    }

    public final String toString() {
        return "InstallPolicy(spoofStore=" + this.f211a + ")";
    }
}
