package android.graphics;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: game-lib.jar:android/graphics/PointF.class */
public class PointF implements Parcelable {
    public float a;
    public float b;

    public PointF() {
    }

    public PointF(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final void a(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final void a(PointF pointF) {
        this.a = pointF.a;
        this.b = pointF.b;
    }

    public final void b(float f, float f2) {
        this.a += f;
        this.b += f2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeFloat(this.b);
    }
}
