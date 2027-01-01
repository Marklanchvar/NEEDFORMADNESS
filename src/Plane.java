import java.awt.RenderingHints;
import java.awt.Graphics2D;
import java.awt.AlphaComposite;
import java.awt.Color;

public class Plane implements Comparable<Plane> 
{
	private static final Color COLOR_SPAZ = new Color (0xE6E6E6);
	Medium m;
	Trackers t;
	float[] ox;
	float[] oy;
	float[] oz;
	float[] x;
	float[] y;
	float[] z;
	float cenX;
	float cenY;
	float cenZ;
	int n;
	int[] c;
	int[] oc;
	float[] hsb;
	int glass;
	int fs;
	int disline;
	boolean isRoad;
	boolean solo;
	int light;
	int master;
	float wx;
	float wz;
	float wy;
	float deltaf;
	float projf;
	float av;
	int bfase;
	boolean nocol;
	boolean onScrn;
	int chip;
	float ctmag;
	float cxz;
	float cxy;
	float czy;
	float[] cox;
	float[] coz;
	float[] coy;
	float dx;
	float dy;
	float dz;
	float vx;
	float vy;
	float vz;
	int embos;
	int typ;
	int pa;
	int pb;
	int flx;
	
	boolean isFlip;
	boolean isOutlineGlow;
	boolean isElectric;

	private int cachedRgb = -1;
	private Color cachedColor;

	private Color cachedColor(int r, int g, int b) {
		int rgb = (r << 16) | (g << 8) | b;
		if (rgb != cachedRgb) {
			cachedRgb = rgb;
			cachedColor = new Color(r, g, b);
		}
		return cachedColor;
	}

	public Plane(final Medium m, final Trackers t, final float[] planeX, final float[] planeY, final float[] planeZ, final int n, final int[] color, final int glass, final int fs, final float wx2, final float wy2, final float wz2, final int disline, final int bfase, final int light, final boolean solo) {
		this.isFlip = false;
		this.isOutlineGlow = false;
		this.isElectric = false;
		this.isRoad = false;
		this.c = new int[3];
		this.oc = new int[3];
		this.hsb = new float[3];
		this.glass = 0;
		this.fs = 0;
		this.disline = 7;
		this.solo = false;
		this.light = 0;
		this.master = 0;
		this.wx = 0;
		this.wz = 0;
		this.wy = 0;
		this.deltaf = 1F;
		this.projf = 1F;
		this.av = 0;
		this.bfase = 0;
		this.nocol = false;
		this.chip = 0;
		this.ctmag = 0F;
		this.cxz = 0;
		this.cxy = 0;
		this.czy = 0;
		this.cox = new float[3];
		this.coz = new float[3];
		this.coy = new float[3];
		this.dx = 0;
		this.dy = 0;
		this.dz = 0;
		this.vx = 0;
		this.vy = 0;
		this.vz = 0;
		this.embos = 0;
		this.typ = 0;
		this.pa = 0;
		this.pb = 0;
		this.flx = 0;
		this.m = m;
		this.t = t;
		this.n = n;
		this.ox = new float[this.n];
		this.oz = new float[this.n];
		this.oy = new float[this.n];
		this.x = new float[this.n];
		this.z = new float[this.n];
		this.y = new float[this.n];
		for (int i = 0; i < this.n; ++i) {
			this.ox[i] = planeX[i];
			this.oy[i] = planeZ[i];
			this.oz[i] = planeY[i];
		}
		for (int j = 0; j < 3; ++j) {
			this.oc[j] = color[j];
		}
		/*
		if (gr == -15) {
			if (color[0] == 211) {
				final int n2 = (int)(Math.random() * 40.0 - 20.0);
				final int n3 = (int)(Math.random() * 40.0 - 20.0);
				for (int k = 0; k < this.n; ++k) {
					this.ox[k] += n2;
					this.oz[k] += n3;
				}
			}
			final int n6 = (int)(185.0 + Math.random() * 20.0);
			color[0] = (217 + n6) / 2;
			if (color[0] == 211) {
				color[0] = 210;
			}
			color[1] = (189 + n6) / 2;
			color[2] = (132 + n6) / 2;
			for (int l = 0; l < this.n; ++l) {
				if (Math.random() > Math.random()) {
					this.ox[l] += (int)(8.0 * Math.random() - 4.0);
				}
				if (Math.random() > Math.random()) {
					this.oy[l] += (int)(8.0 * Math.random() - 4.0);
				}
				if (Math.random() > Math.random()) {
					this.oz[l] += (int)(8.0 * Math.random() - 4.0);
				}
			}
		}
		*/
		
		if (color[0] == color[1] && color[1] == color[2]) {
			this.nocol = true;
		}
		this.onScrn = true;
		if (glass == 0) {
			for (int n10 = 0; n10 < 3; ++n10) {
				this.c[n10] = (int)(color[n10] + color[n10] * (this.m.snap[n10] / 100F));
				if (this.c[n10] > 255) {
					this.c[n10] = 255;
				}
				if (this.c[n10] < Medium.nearZ) {
					this.c[n10] = 0;
				}
			}
		}
		if (glass == 1) {
			for (int n11 = 0; n11 < 3; ++n11) {
				this.c[n11] = (this.m.csky[n11] * this.m.fade[0] * 2 + this.m.cfade[n11] * 3000) / (this.m.fade[0] * 2 + 3000);
			}
		}
		if (glass == 2) {
			for (int n12 = 0; n12 < 3; ++n12) {
				this.c[n12] = (int)(this.m.crgrnd[n12] * 0.925f);
			}
		}
		if (glass == 3) {
			for (int n13 = 0; n13 < 3; ++n13) {
				this.c[n13] = color[n13];
			}
		}
		this.disline = disline;
		this.bfase = bfase;
		this.glass = glass;
		Color.RGBtoHSB(this.c[0], this.c[1], this.c[2], this.hsb);
		if (glass == 3 && !this.m.trk) {
			this.hsb[1] += 0.05f;
			if (this.hsb[1] > 1F) {
				this.hsb[1] = 1F;
			}
		}
		if (!this.nocol && this.glass != 1) {
			if (this.bfase > 20 && this.hsb[1] > 0.25) {
				this.hsb[1] = 0.25f;
			}
			if (this.bfase > 25 && this.hsb[2] > 0.7) {
				this.hsb[2] = 0.7f;
			}
			if (this.bfase > 30 && this.hsb[1] > 0.15) {
				this.hsb[1] = 0.15f;
			}
			if (this.bfase > 35 && this.hsb[2] > 0.6) {
				this.hsb[2] = 0.6f;
			}
			if (this.bfase > 40) {
				this.hsb[0] = 0.075f;
			}
			if (this.bfase > 50 && this.hsb[2] > 0.5) {
				this.hsb[2] = 0.5f;
			}
			if (this.bfase > 60) {
				this.hsb[0] = 0.05f;
			}
		}
		this.light = light;
		this.solo = solo;
		this.fs = fs;
		this.wx = wx2;
		this.wy = wy2;
		this.wz = wz2;
		this.loaddeltaf();
	}

	public void loaddeltaf() {
		this.deltaf = 1F;
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				if (j != i) {
					this.deltaf *= (float)(Math.sqrt((this.ox[j] - this.ox[i]) * (this.ox[j] - this.ox[i]) + (this.oy[j] - this.oy[i]) * (this.oy[j] - this.oy[i]) + (this.oz[j] - this.oz[i]) * (this.oz[j] - this.oz[i])) * .01F);
				}
			}
		}
		this.deltaf /= 3F;
	}

	public void loadprojf() {
		this.projf = 1F;
		for (int i = 0; i < 3; ++i) {
			for (int j = 0; j < 3; ++j) {
				if (j != i) {
					this.projf *= (float)(Math.sqrt((this.x[i] - this.x[j]) * (this.x[i] - this.x[j]) + (this.y[i] - this.y[j]) * (this.y[i] - this.y[j])) * .01F);
				}
			}
		}
		this.projf /= 3F;
	}

	public void transform(final ContO object) {
		if (this.master == 1) {
			this.n = this.av > 3000 && !this.m.crs ? 12 : 20;
		}

		final float objectX = object.x - Medium.x;
		final float objectY = object.y - Medium.y;
		final float objectZ = object.z - Medium.z;
		final boolean flipped = this.isFlip && this.m.lastmaf == 1;
		for (int i = 0; i < this.n; ++i) {
			this.x[i] = (flipped ? -this.ox[i] : this.ox[i]) + objectX;
			this.z[i] = this.oy[i] + objectY;
			this.y[i] = (flipped ? -this.oz[i] : this.oz[i]) + objectZ;
		}

		if (this.wz != 0) {
			Utils.rot(this.z, this.y, this.wy + objectY, this.wz + objectZ, object.wzy, this.n);
		}
		if (this.wx != 0) {
			Utils.rot(this.x, this.y, this.wx + objectX, this.wz + objectZ, object.wxz, this.n);
		}
		Utils.rot(this.x, this.z, objectX, objectY, object.xy, this.n);
		Utils.rot(this.z, this.y, objectY, objectZ, object.zy, this.n);
		Utils.rot(this.x, this.y, objectX, objectZ, object.xz, this.n);
		this.cenX = 0;
		this.cenY = 0;
		this.cenZ = 0;
		for (int i = 0; i < this.n; i++) {
			this.cenX += this.x[i];
			this.cenY += this.y[i];
			this.cenZ += this.z[i];
		}
		this.cenX /= this.n;
		this.cenY /= this.n;
		this.cenZ /= this.n;
	}

	public void depth() {
		if (this.n < 3) {
			this.av = 0;
			return;
		}
        final float[] centerX = {this.cenX};
        final float[] centerY = {this.cenY};
        final float[] centerZ = {this.cenZ};
        Utils.rot(centerX, centerZ, Medium.scrnX, 0, Medium.xz, 1);
        Utils.rot(centerY, centerZ, Medium.scrnY, 0, Medium.zy, 1);

		float depth = (float) Math.sqrt((Medium.scrnY - centerY[0]) * (Medium.scrnY - centerY[0]) + (Medium.scrnX - centerX[0]) * (Medium.scrnX - centerX[0]) + centerZ[0] * centerZ[0]);
		int depthOffset = this.glass == 2 ? 200 : 0;
		if (this.m.lightson && this.light == 2) {
			depthOffset -= 40;
		}
		this.av = depth + depthOffset;
	}

	public void normal() {
			this.loadprojf();
	}

	public void d(final Graphics2D graphics2D, final ContO object, final float apparentSize) {
		final float objectX = object.x - Medium.x;
		final float objectY = object.y - Medium.y;
		final float objectZ = object.z - Medium.z;
		boolean outlineInvisible = object.noline;
		
		/*
		if (this.embos != 0) {
			if (this.embos <= 11 && this.m.random() > .5F && this.glass != 1) {
				for (int k = 0; k < this.n; ++k) {
					this.x[k] = (int)(this.ox[k] + objectX + (15F - this.m.random() * 30F));
					this.z[k] = (int)(this.oy[k] + objectY + (15F - this.m.random() * 30F));
					this.y[k] = (int)(this.oz[k] + objectZ + (15F - this.m.random() * 30F));
				}
				Utils.rot(this.x, this.z, objectX, objectY, object.xy, this.n);
				Utils.rot(this.z, this.y, objectY, objectZ, object.zy, this.n);
				Utils.rot(this.x, this.y, objectX, objectZ, object.xz, this.n);
				Utils.rot(this.x, this.y, Medium.scrnX, 0, Medium.xz, this.n);
				Utils.rot(this.z, this.y, Medium.scrnY, 0, Medium.zy, this.n);
				final int[] spazX = new int[this.n];
				final int[] spazY = new int[this.n];
				for (int l = 0; l < this.n; ++l) {
					spazX[l] = Utils.xs(this.x[l], this.y[l]);
					spazY[l] = Utils.ys(this.z[l], this.y[l]);
				}
				graphics2D.setColor(COLOR_SPAZ);
				graphics2D.fillPolygon(spazX, spazY, this.n);
			}
			float n9 = 1F;
			if (this.embos <= 4) {
				n9 = 1F + this.m.random() / 5F;
			}
			if (this.embos > 4 && this.embos <= 7) {
				n9 = 1F + this.m.random() / 4F;
			}
			if (this.embos > 7 && this.embos <= 9) {
				n9 = 1F + this.m.random() / 3F;
				if (this.hsb[2] > 0.7) {
					this.hsb[2] = 0.7f;
				}
			}
			if (this.embos > 9 && this.embos <= 10) {
				n9 = 1F + this.m.random() / 2F;
				if (this.hsb[2] > 0.6) {
					this.hsb[2] = 0.6f;
				}
			}
			if (this.embos > 10 && this.embos <= 12) {
				n9 = 1F + this.m.random() / 1F;
				if (this.hsb[2] > 0.5) {
					this.hsb[2] = 0.5f;
				}
			}
			if (this.embos == 12) {
				this.chip = 1;
				this.ctmag = 2F;
				this.bfase = -7;
			}
			if (this.embos == 13) {
				this.hsb[1] = 0.2f;
				this.hsb[2] = 0.4f;
			}
			if (this.embos == 16) {
				this.pa = (int)(this.m.random() * this.n);
				this.pb = (int)(this.m.random() * this.n);
				while (this.pa == this.pb) {
					this.pb = (int)(this.m.random() * this.n);
				}
			}
			if (this.embos >= 16) {
				int n10 = 1;
				int n11 = 1;
				float abs;
				for (abs = Math.abs(object.zy); abs > 270; abs -= 360) {}
				if (Math.abs(abs) > 90) {
					n10 = -1;
				}
				float abs2;
				for (abs2 = Math.abs(object.xy); abs2 > 270; abs2 -= 360) {}
				if (Math.abs(abs2) > 90) {
					n11 = -1;
				}
				final int[] array6 = new int[3];
				final int[] array7 = new int[3];
				this.x[0] = this.ox[this.pa] + objectX;
				this.z[0] = this.oy[this.pa] + objectY;
				this.y[0] = this.oz[this.pa] + objectZ;
				this.x[1] = this.ox[this.pb] + objectX;
				this.z[1] = this.oy[this.pb] + objectY;
				this.y[1] = this.oz[this.pb] + objectZ;
				while (Math.abs(this.x[0] - this.x[1]) > 100) {
					if (this.x[1] > this.x[0]) {
						this.x[1] -= 30;
					}
					else {
						this.x[1] += 30;
					}
				}
				while (Math.abs(this.y[0] - this.y[1]) > 100) {
					if (this.y[1] > this.y[0]) {
						this.y[1] -= 30;
					}
					else {
						this.y[1] += 30;
					}
				}
				final int n16 = (int)(Math.abs(this.x[0] - this.x[1]) / 3 * (0.5 - this.m.random()));
				final int n17 = (int)(Math.abs(this.y[0] - this.y[1]) / 3 * (0.5 - this.m.random()));
				this.x[2] = (this.x[0] + this.x[1]) / 2 + n16;
				this.y[2] = (this.y[0] + this.y[1]) / 2 + n17;
				final int n18 = (int)((Math.abs(this.x[0] - this.x[1]) + Math.abs(this.y[0] - this.y[1])) / 1.5 * (this.m.random() / 2F + 0.5));
				this.z[2] = (this.z[0] + this.z[1]) / 2 - n10 * n11 * n18;
				Utils.rot(this.x, this.z, objectX, objectY, object.xy, 3);
				Utils.rot(this.z, this.y, objectY, objectZ, object.zy, 3);
				Utils.rot(this.x, this.y, objectX, objectZ, object.xz, 3);
				Utils.rot(this.x, this.y, Medium.scrnX, 0, Medium.xz, 3);
				Utils.rot(this.z, this.y, Medium.scrnY, 0, Medium.zy, 3);
				for (int n19 = 0; n19 < 3; ++n19) {
					array6[n19] = Utils.xs(this.x[n19], this.y[n19]);
					array7[n19] = Utils.ys(this.z[n19], this.y[n19]);
				}
				int r = (int)(255F + 255F * (this.m.snap[0] / 400F));
				if (r > 255) {
					r = 255;
				}
				if (r < 0) {
					r = 0;
				}
				int g = (int)(169F + 169F * (this.m.snap[1] / 300F));
				if (g > 255) {
					g = 255;
				}
				if (g < 0) {
					g = 0;
				}
				int b2 = (int)(89F + 89F * (this.m.snap[2] / 200F));
				if (b2 > 255) {
					b2 = 255;
				}
				if (b2 < 0) {
					b2 = 0;
				}
				graphics2D.setColor(cachedColor(r, g, b2));
				graphics2D.fillPolygon(array6, array7, 3);
				this.x[0] = this.ox[this.pa] + objectX;
				this.z[0] = this.oy[this.pa] + objectY;
				this.y[0] = this.oz[this.pa] + objectZ;
				this.x[1] = this.ox[this.pb] + objectX;
				this.z[1] = this.oy[this.pb] + objectY;
				this.y[1] = this.oz[this.pb] + objectZ;
				while (Math.abs(this.x[0] - this.x[1]) > 100) {
					if (this.x[1] > this.x[0]) {
						final float[] array12 = this.x;
						final int n20 = 1;
						array12[n20] -= 30;
					}
					else {
						final float[] array13 = this.x;
						final int n21 = 1;
						array13[n21] += 30;
					}
				}
				while (Math.abs(this.y[0] - this.y[1]) > 100) {
					if (this.y[1] > this.y[0]) {
						final float[] array14 = this.y;
						final int n22 = 1;
						array14[n22] -= 30;
					}
					else {
						final float[] array15 = this.y;
						final int n23 = 1;
						array15[n23] += 30;
					}
				}
				this.x[2] = (this.x[0] + this.x[1]) / 2 + n16;
				this.y[2] = (this.y[0] + this.y[1]) / 2 + n17;
				this.z[2] = (this.z[0] + this.z[1]) / 2 - n10 * n11 * (int)(n18 * 0.8);
				Utils.rot(this.x, this.z, objectX, objectY, object.xy, 3);
				Utils.rot(this.z, this.y, objectY, objectZ, object.zy, 3);
				Utils.rot(this.x, this.y, objectX, objectZ, object.xz, 3);
				Utils.rot(this.x, this.y, Medium.scrnX, 0, Medium.xz, 3);
				Utils.rot(this.z, this.y, Medium.scrnY, 0, Medium.zy, 3);
				for (int n24 = 0; n24 < 3; ++n24) {
					array6[n24] = Utils.xs(this.x[n24], this.y[n24]);
					array7[n24] = Utils.ys(this.z[n24], this.y[n24]);
				}
				int r2 = (int)(255F + 255F * (this.m.snap[0] / 400F));
				if (r2 > 255) {
					r2 = 255;
				}
				if (r2 < 0) {
					r2 = 0;
				}
				int g2 = (int)(207F + 207F * (this.m.snap[1] / 300F));
				if (g2 > 255) {
					g2 = 255;
				}
				if (g2 < 0) {
					g2 = 0;
				}
				int b3 = (int)(136F + 136F * (this.m.snap[2] / 200F));
				if (b3 > 255) {
					b3 = 255;
				}
				if (b3 < 0) {
					b3 = 0;
				}
				graphics2D.setColor(cachedColor(r2, g2, b3));
				graphics2D.fillPolygon(array6, array7, 3);
			}
			for (int n25 = 0; n25 < this.n; ++n25) {
				if (this.typ == 1) {
					this.x[n25] = (int)(this.ox[n25] * n9 + objectX);
				}
				else {
					this.x[n25] = this.ox[n25] + objectX;
				}
				if (this.typ == 2) {
					this.z[n25] = (int)(this.oy[n25] * n9 + objectY);
				}
				else {
					this.z[n25] = this.oy[n25] + objectY;
				}
				if (this.typ == 3) {
					this.y[n25] = (int)(this.oz[n25] * n9 + objectZ);
				}
				else {
					this.y[n25] = this.oz[n25] + objectZ;
				}
			}
			if (this.embos != 70) {
				++this.embos;
			}
			else {
				this.embos = 16;
			}
		}
		if (this.embos != 0) {
			if (this.wz != 0) {
				Utils.rot(this.z, this.y, this.wy + objectY, this.wz + objectZ, object.wzy, this.n);
			}
			if (this.wx != 0) {
				Utils.rot(this.x, this.y, this.wx + objectX, this.wz + objectZ, object.wxz, this.n);
			}
		}
		if (this.chip == 1 && (this.m.random() > .6F || this.bfase == 0)) {
			this.chip = 0;
			if (this.bfase == 0 && this.nocol) {
				this.bfase = 1;
			}
		}
		if (this.chip != 0) {
			if (this.chip == 1) {
				this.cxz = object.xz;
				this.cxy = object.xy;
				this.czy = object.zy;
				final int n26 = (int)(this.m.random() * this.n);
				this.cox[0] = this.ox[n26];
				this.coz[0] = this.oz[n26];
				this.coy[0] = this.oy[n26];
				if (this.ctmag > 3F) {
					this.ctmag = 3F;
				}
				if (this.ctmag < -3F) {
					this.ctmag = -3F;
				}
				this.cox[1] = (this.cox[0] + this.ctmag * (10F - this.m.random() * 20F));
				this.cox[2] = (this.cox[0] + this.ctmag * (10F - this.m.random() * 20F));
				this.coy[1] = (this.coy[0] + this.ctmag * (10F - this.m.random() * 20F));
				this.coy[2] = (this.coy[0] + this.ctmag * (10F - this.m.random() * 20F));
				this.coz[1] = (this.coz[0] + this.ctmag * (10F - this.m.random() * 20F));
				this.coz[2] = (this.coz[0] + this.ctmag * (10F - this.m.random() * 20F));
				this.dx = 0;
				this.dy = 0;
				this.dz = 0;
				if (this.bfase != -7) {
					this.vx = (this.ctmag * (30F - this.m.random() * 60F));
					this.vz = (this.ctmag * (30F - this.m.random() * 60F));
					this.vy = (this.ctmag * (30F - this.m.random() * 60F));
				}
				else {
					this.vx = (this.ctmag * (10F - this.m.random() * 20F));
					this.vz = (this.ctmag * (10F - this.m.random() * 20F));
					this.vy = (this.ctmag * (10F - this.m.random() * 20F));
				}
				this.chip = 2;
			}
			final float[] chipX = new float[3];
			final float[] chipY = new float[3];
			final float[] chipZ = new float[3];
			for (int n27 = 0; n27 < 3; ++n27) {
				chipX[n27] = this.cox[n27] + objectX;
				chipZ[n27] = this.coy[n27] + objectY;
				chipY[n27] = this.coz[n27] + objectZ;
			}
			Utils.rot(chipX, chipZ, objectX, objectY, this.cxy, 3);
			Utils.rot(chipZ, chipY, objectY, objectZ, this.czy, 3);
			Utils.rot(chipX, chipY, objectX, objectZ, this.cxz, 3);
			for (int n28 = 0; n28 < 3; ++n28) {
				chipX[n28] += this.dx;
				chipZ[n28] += this.dy;
				chipY[n28] += this.dz;
			}
			this.dx += this.vx;
			this.dz += this.vz;
			this.dy += this.vy;
			this.vy += 7;
			if (chipZ[0] > this.m.ground) {
				this.chip = 19;
			}
			Utils.rot(chipX, chipY, Medium.scrnX, 0, Medium.xz, 3);
			Utils.rot(chipZ, chipY, Medium.scrnY, 0, Medium.zy, 3);
			final int[] chipScrnX = new int[3];
			final int[] chipScrnY = new int[3];
			for (int n32 = 0; n32 < 3; ++n32) {
				chipScrnX[n32] = Utils.xs(chipX[n32], chipY[n32]);
				chipScrnY[n32] = Utils.ys(chipZ[n32], chipY[n32]);
			}
			final int n33 = (int)(this.m.random() * 3F);
			if (this.bfase != -7) {
				if (n33 == 0) {
					graphics2D.setColor(cachedColor(this.c[0], this.c[1], this.c[2]).darker());
				}
				if (n33 == 1) {
					graphics2D.setColor(cachedColor(this.c[0], this.c[1], this.c[2]));
				}
				if (n33 == 2) {
					graphics2D.setColor(cachedColor(this.c[0], this.c[1], this.c[2]).brighter());
				}
			}
			else {
				graphics2D.setColor(Color.getHSBColor(this.hsb[0], this.hsb[1], this.hsb[2]));
			}
			graphics2D.fillPolygon(chipScrnX, chipScrnY, 3);
			++this.chip;
			if (this.chip == 20) {
				this.chip = 0;
			}
		}
		if (this.embos != 0) {
			Utils.rot(this.x, this.z, objectX, objectY, object.xy, this.n);
			Utils.rot(this.z, this.y, objectY, objectZ, object.zy, this.n);
			Utils.rot(this.x, this.y, objectX, objectZ, object.xz, this.n);
		}
		*/
		
		Utils.rot(this.x, this.y, Medium.scrnX, 0, Medium.xz, this.n);
		boolean backfacing = false;
		final float[] projectedX = new float[this.n];
		final float[] projectedY = new float[this.n];
		// Project each vertex once so the edge-pair comparison uses screen-space coordinates.
		for (int vertexIndex = 0; vertexIndex < this.n; ++vertexIndex) {
			projectedX[vertexIndex] = Utils.xs(this.x[vertexIndex], this.y[vertexIndex]);
			projectedY[vertexIndex] = Utils.ys(this.z[vertexIndex], this.y[vertexIndex]);
		}
		int lowerScreenVertexIndex = 0;
		int upperScreenVertexIndex = 1;
		// Find the vertex pair with the smallest horizontal-minus-vertical separation.
		float bestAxisDifference = 0;
		for (int i = 0; i < this.n; ++i) {
			for (int j = i; j < this.n; ++j) {
				if (i != j) {
					final float axisDifference = Math.abs(projectedX[i] - projectedX[j])
							- Math.abs(projectedY[i] - projectedY[j]);
					if (axisDifference < bestAxisDifference) {
						lowerScreenVertexIndex = j;
						upperScreenVertexIndex = i;
						bestAxisDifference = axisDifference;
					}
				}
			}
		}
		// Keep the vertex with the larger projected Y (lower on screen) first.
		if (projectedY[lowerScreenVertexIndex] < projectedY[upperScreenVertexIndex]) {
			final int vertexIndex = lowerScreenVertexIndex;
			lowerScreenVertexIndex = upperScreenVertexIndex;
			upperScreenVertexIndex = vertexIndex;
		}
		if (this.spy(this.x[lowerScreenVertexIndex], this.y[lowerScreenVertexIndex])
				> this.spy(this.x[upperScreenVertexIndex], this.y[upperScreenVertexIndex])) {
			backfacing = true;
			int verticesAtFirstDepth = 0;
			for (int vertexIndex = 0; vertexIndex < this.n; ++vertexIndex) {
				// A vertex above the top threshold and beyond screen depth cancels the result.
				if (this.y[vertexIndex] < 50 && this.z[vertexIndex] > Medium.scrnY) {
					backfacing = false;
				}
				else if (this.z[vertexIndex] == this.z[0]) {
					// Count vertices at the first vertex's depth for the all-equal-depth exception.
					++verticesAtFirstDepth;
				}
			}
			// A polygon entirely at one depth beyond the screen is not considered backfacing.
			if (verticesAtFirstDepth == this.n && this.z[0] > Medium.scrnY) {
				backfacing = false;
			}
		}
		Utils.rot(this.z, this.y, Medium.scrnY, 0, Medium.zy, this.n);

		boolean fillVisible = true;
		final int[] polygon2DX = new int[this.n];
		final int[] polygon2DY = new int[this.n];
		int left = 0;
		int right = 0;
		int up = 0;
		int down = 0;
		for (int i = 0; i < this.n; ++i) {
			polygon2DX[i] = (int) Utils.xs(this.x[i], this.y[i]);
			polygon2DY[i] = (int) Utils.ys(this.z[i], this.y[i]);
			if (polygon2DY[i] < Medium.ih || this.y[i] < Medium.nearZ) {
				++up;
			}
			if (polygon2DY[i] > Medium.h || this.y[i] < Medium.nearZ) {
				++down;
			}
			if (polygon2DX[i] < Medium.iw || this.y[i] < Medium.nearZ) {
				++left;
			}
			if (polygon2DX[i] > Medium.w || this.y[i] < Medium.nearZ) {
				++right;
			}
		}
		if (left == this.n || right == this.n || up == this.n || down == this.n) {
			fillVisible = false;
		}
		if (fillVisible && apparentSize != -1) {
			int abs3 = 0;
			int abs4 = 0;
			for (int i = 0; i < this.n; ++i) {
				for (int j = i; j < this.n; ++j) {
					if (i != j) {
						if (Math.abs(polygon2DX[i] - polygon2DX[j]) > abs3) {
							abs3 = Math.abs(polygon2DX[i] - polygon2DX[j]);
						}
						if (Math.abs(polygon2DY[i] - polygon2DY[j]) > abs4) {
							abs4 = Math.abs(polygon2DY[i] - polygon2DY[j]);
						}
					}
				}
			}
			if (abs3 == 0 || abs4 == 0) {
				fillVisible = false;
			}
			else if (abs3 < 3 && abs4 < 3 && ((apparentSize / abs3 > 15 && apparentSize / abs4 > 15) || outlineInvisible) && (!this.m.lightson || this.light == 0)) {
				fillVisible = false;
			}
		}
		if (fillVisible) {
			int lastmaf = 1;
			if (this.fs != 0) {
				int n54;
				int n55;
				if (Math.abs(polygon2DY[0] - polygon2DY[1]) > Math.abs(polygon2DY[2] - polygon2DY[1])) {
					n54 = 0;
					n55 = 2;
				}
				else {
					n54 = 2;
					n55 = 0;
					lastmaf *= -1;
				}
				if (polygon2DY[1] > polygon2DY[n54]) {
					lastmaf *= -1;
				}
				if (polygon2DX[1] > polygon2DX[n55]) {
					lastmaf *= -1;
				}
				if (this.fs != 22) {
					lastmaf *= this.fs;
					if (lastmaf == -1) {
						lastmaf = -111;
					}
				}
			}

			if (!this.m.trk && (this.av > this.m.fade[this.disline] || this.av == 0)) {
				fillVisible = false;
			}
			if (lastmaf == -111 && this.av > 4500 && !this.isRoad) {
				fillVisible = false;
			}
			if (lastmaf == -111 && this.av > 1500) {
				outlineInvisible = true;
			}
			if (this.av > 3000 && this.m.adv <= 900) {
				outlineInvisible = true;
			}
			if (this.fs == 22 && this.av < 11200) {
				this.m.lastmaf = lastmaf;
			}
			if (this.isFlip && (!this.m.lastcheck || apparentSize != -1)) {
				fillVisible = false;
			}
			if (this.master == 2 && this.av > 3000 && !this.m.crs) {
				fillVisible = false;
			}
			if (this.isFlip && (this.av > 11000 || backfacing || lastmaf == -111) && !this.m.trk) {
				fillVisible = false;
			}
			if (this.isFlip && this.av > 11000 && !this.m.trk) {
				fillVisible = false;
			}
			if (this.glass == 2 && (this.m.trk || this.av > 6700)) {
				fillVisible = false;
			}
			if (this.flx != 0 && this.m.random() > 0.3 && this.flx != 77) {
				fillVisible = false;
			}
		}
		if (fillVisible) {
			float brightness = (this.projf / this.deltaf + 0.3F);
			if (outlineInvisible && !this.solo) {
				if (brightness > 1F) {
					brightness = 1F;
				}
				if (brightness < 0.37F) {
					brightness = 0.37F;
				}
				if (!this.m.trk && backfacing) {
					brightness = 0.37F;
				}
				if (this.isFlip) {
					if (apparentSize == -1) {
						if (this.m.cpflik || (this.m.nochekflk && !this.m.lastcheck)) {
							brightness = 1F;
						}
					}
				}
				if (this.isFlip && apparentSize == -1) {
					if (this.m.cpflik) {
						brightness = 1F;
					}
				}
			}
			else {
				if (brightness > 1F) {
					brightness = 1F;
				}
				if (brightness < 0.6 || backfacing) {
					brightness = 0.6f;
				}
			}
			Color color = Color.getHSBColor(this.hsb[0], this.hsb[1], this.hsb[2] * brightness);
			if (this.m.trk) {
				final float[] hsbvals = new float[3];
				Color.RGBtoHSB(oc[0], oc[1], oc[2], hsbvals);
				color = Color.getHSBColor(hsbvals[0], hsbvals[1], hsbvals[2] * brightness);
			}
			int red = color.getRed();
			int green = color.getGreen();
			int blue = color.getBlue();
			if (this.m.lightson && (this.light != 0 || (this.isFlip && apparentSize == -1))) {
				red = this.oc[0];
				green = this.oc[1];
				blue = this.oc[2];
			}
			if (!this.m.trk) {
				for (int n67 = 0; n67 < this.m.fade.length; ++n67) {
					if (this.av > this.m.fade[n67]) {
						red = Utils.lerp255(red, this.m.cfade[0], 1F / (this.m.fogd + 1F));
						green = Utils.lerp255(green, this.m.cfade[1], 1F / (this.m.fogd + 1F));
						blue = Utils.lerp255(blue, this.m.cfade[2], 1F / (this.m.fogd + 1F));
					}
				}
			}
			graphics2D.setColor(cachedColor(red, green, blue));
			graphics2D.fillPolygon(polygon2DX, polygon2DY, this.n);

			boolean doStroke = false;
			int strokeR = 0, strokeG = 0, strokeB = 0;

			if (this.m.trk && isOutlineGlow) {
				outlineInvisible = false;
			}

			if (!outlineInvisible) {
				if (this.flx == 0) {
					if (!this.solo) {
						strokeR = 0;
						strokeG = 0;
						strokeB = 0;
						if (this.m.lightson && this.light != 0) {
							strokeR = (int) (this.oc[0] * .5F);
							strokeG = (int) (this.oc[1] * .5F);
							strokeB = (int) (this.oc[2] * .5F);
						}
						doStroke = true;
					}
				}
				else {
					switch(this.flx) {
					case 2:
						strokeR = 0;
						strokeG = 0;
						strokeB = 0;
						doStroke = true;
						break;
					case 1:
						strokeR = 0;
						strokeG = Utils.clamp255((int)(223F + 223F * (this.m.snap[1] / 100F)));
						strokeB = Utils.clamp255((int)(255F + 255F * (this.m.snap[2] / 100F)));
						doStroke = true;
						this.flx = 2;
						break;
					case 3:
						strokeR = 0;
						strokeG = Utils.clamp255((int)(255F + 255F * (this.m.snap[1] / 100F)));
						strokeB = Utils.clamp255((int)(223F + 223F * (this.m.snap[2] / 100F)));
						doStroke = true;
						this.flx = 2;
						break;
					case 77:
						strokeR = 16;
						strokeG = 198;
						strokeB = 255;
						doStroke = true;
						this.flx = 0;
						break;
					}
				}
			}
			else if (this.isRoad && this.av <= 3000 && !this.m.trk) {
				strokeR = Utils.clamp255(red - 10);
				strokeG = Utils.clamp255(green - 10);
				strokeB = Utils.clamp255(blue - 10);
				doStroke = true;
			}

			if (this.isOutlineGlow) {
				if (!this.m.trk) {
					strokeR = this.c[0];
					strokeG = this.c[1];
					strokeB = this.c[2];
					if (apparentSize == -1 && this.m.cpflik) {
						strokeR = Utils.clamp255((int)(strokeR * 1.6F));
						strokeG = Utils.clamp255((int)(strokeG * 1.6F));
						strokeB = Utils.clamp255((int)(strokeB * 1.6F));
					}
					for (int n68 = 0; n68 < this.m.fade.length; ++n68) {
						if (this.av > this.m.fade[n68]) {
							strokeR = Utils.lerp255(strokeR, this.m.cfade[0], 1F / (this.m.fogd + 1F));
							strokeG = Utils.lerp255(strokeG, this.m.cfade[1], 1F / (this.m.fogd + 1F));
							strokeB = Utils.lerp255(strokeB, this.m.cfade[2], 1F / (this.m.fogd + 1F));
						}
					}
					doStroke = true;
				}
				else if (this.m.cpflik && this.m.hit == 5000) {
					int g7 = (int)(Math.random() * 115F);
					strokeR = Utils.clamp255(g7 * 2 - 54);
					strokeB = Utils.clamp255(202 + g7 * 2);
					strokeG = Utils.clamp255(g7 + 101);
					doStroke = true;
				}
			}

			if (this.isElectric && !this.m.trk) {
				strokeR = this.c[0];
				strokeG = this.c[1];
				strokeB = this.c[2];
				if (this.m.cpflik && this.m.elecr >= 0F) {
					strokeR = Utils.clamp255((int)(25.5F * this.m.elecr));
					strokeG = Utils.clamp255((int)(128F + 12.8F * this.m.elecr));
					strokeB = 255;
				}
				for (int n69 = 0; n69 < this.m.fade.length; ++n69) {
					if (this.av > this.m.fade[n69]) {
						strokeR = Utils.lerp255(strokeR, this.m.cfade[0], 1F / (this.m.fogd + 1F));
						strokeG = Utils.lerp255(strokeG, this.m.cfade[1], 1F / (this.m.fogd + 1F));
						strokeB = Utils.lerp255(strokeB, this.m.cfade[2], 1F / (this.m.fogd + 1F));
					}
				}
				doStroke = true;
			}

			if (doStroke) {
				if (Madness.anti == 1) {
					graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				}
				graphics2D.setColor(cachedColor(strokeR, strokeG, strokeB));
				graphics2D.drawPolygon(polygon2DX, polygon2DY, this.n);
				if (Madness.anti == 1) {
					graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
				}
			}
		}
	
	}

	public void s(final Graphics2D graphics2D, final ContO object, final int n7) {
		final float[] shadow3DX = new float[this.n];
		final float[] shadow3DY = new float[this.n];
		final float[] shadow3DZ = new float[this.n];
		final float objectX = object.x - Medium.x;
		final float objectY = object.y - Medium.y;
		final float objectZ = object.z - Medium.z;
		for (int i = 0; i < this.n; ++i) {
			shadow3DX[i] = this.ox[i] + objectX;
			shadow3DZ[i] = this.oy[i] + objectY;
			shadow3DY[i] = this.oz[i] + objectZ;
		}
		Utils.rot(shadow3DX, shadow3DZ, objectX, objectY, object.xy, this.n);
		Utils.rot(shadow3DZ, shadow3DY, objectY, objectZ, object.zy, this.n);
		Utils.rot(shadow3DX, shadow3DY, objectX, objectZ, object.xz, this.n);
		for (int j = 0; j < this.n; ++j) {
			shadow3DZ[j] = this.m.ground;
		}
		if (n7 == 0) {
			float accumX = 0;
			float accumZ = 0;
			for (int k = 0; k < this.n; ++k) {
				accumX += shadow3DX[k];
				accumZ += shadow3DY[k];
			}
			final float midX = accumX / this.n;
			final float midZ = accumZ / this.n;
			int ncx = (int) ((midX - this.t.sx + Medium.x) / 3000);
			if (ncx > this.t.ncx) {
				ncx = this.t.ncx;
			}
			if (ncx < 0) {
				ncx = 0;
			}
			int ncz = (int) ((midZ - this.t.sz + Medium.z) / 3000);
			if (ncz > this.t.ncz) {
				ncz = this.t.ncz;
			}
			if (ncz < 0) {
				ncz = 0;
			}
			final float[] trackerLocalX = new float[this.n];
			final float[] trackerLocalZ = new float[this.n];
			for (int n18 = this.t.sect[ncx][ncz].length - 1; n18 >= 0; --n18) {
				final int n19 = this.t.sect[ncx][ncz][n18];
				if (Math.abs(this.t.zy[n19]) != 90 && Math.abs(this.t.xy[n19]) != 90 && !this.t.decor[n19]) {
					System.arraycopy(shadow3DX, 0, trackerLocalX, 0, this.n);
					System.arraycopy(shadow3DY, 0, trackerLocalZ, 0, this.n);
					Utils.rot(trackerLocalX, trackerLocalZ, this.t.cx[n19] - Medium.x, this.t.cz[n19] - Medium.z, -this.t.xz[n19], this.n);
					float localMidX = 0;
					float localMidZ = 0;
					for (int n20 = 0; n20 < this.n; ++n20) {
						localMidX += trackerLocalX[n20];
						localMidZ += trackerLocalZ[n20];
					}
					localMidX /= this.n;
					localMidZ /= this.n;
					if (Math.abs(localMidX - (this.t.x[n19] - Medium.x)) >= this.t.radx[n19] || Math.abs(localMidZ - (this.t.z[n19] - Medium.z)) >= this.t.radz[n19]) {
						continue;
					}
					for (int n21 = 0; n21 < this.n; ++n21) {
						shadow3DZ[n21] = this.t.y[n19] - Medium.y;
						if (this.t.zy[n19] != 0) {
							shadow3DZ[n21] += ((trackerLocalZ[n21] - (this.t.z[n19] - Medium.z - this.t.radz[n19])) * Utils.sin(this.t.zy[n19]) / Utils.sin(90 - this.t.zy[n19]) - this.t.radz[n19] * Utils.sin(this.t.zy[n19]) / Utils.sin(90 - this.t.zy[n19]));
						}
						if (this.t.xy[n19] != 0) {
							shadow3DZ[n21] += ((trackerLocalX[n21] - (this.t.x[n19] - Medium.x - this.t.radx[n19])) * Utils.sin(this.t.xy[n19]) / Utils.sin(90 - this.t.xy[n19]) - this.t.radx[n19] * Utils.sin(this.t.xy[n19]) / Utils.sin(90 - this.t.xy[n19]));
						}
					}
					break;
				}
			}
		}
		int n24 = 1;
		final int[] shadow2DX = new int[this.n];
		final int[] shadow2DY = new int[this.n];
		for (int n25 = 0; n25 < this.m.nsp; ++n25) {
			for (int n26 = 0; n26 < this.n; ++n26) {
				if (Math.abs(shadow2DX[n26] - this.m.spx[n25]) < this.m.sprad[n25] && Math.abs(shadow2DY[n26] - this.m.spz[n25]) < this.m.sprad[n25]) {
					n24 = 0;
				}
			}
		}
		if (n24 != 0) {
			Utils.rot(shadow3DX, shadow3DY, Medium.scrnX, 0, Medium.xz, this.n);
			Utils.rot(shadow3DZ, shadow3DY, Medium.scrnY, 0, Medium.zy, this.n);
			int outOfBounds = 0;
			for (int n31 = 0; n31 < this.n; ++n31) {
				shadow2DX[n31] = (int) Utils.xs(shadow3DX[n31], shadow3DY[n31]);
				shadow2DY[n31] = (int) Utils.ys(shadow3DZ[n31], shadow3DY[n31]);
				if (shadow2DY[n31] < Medium.ih || shadow3DY[n31] < Medium.nearZ) {
					++outOfBounds;
				}
				if (shadow2DY[n31] > Medium.h || shadow3DY[n31] < Medium.nearZ) {
					++outOfBounds;
				}
				if (shadow2DX[n31] < Medium.iw || shadow3DY[n31] < Medium.nearZ) {
					++outOfBounds;
				}
				if (shadow2DX[n31] > Medium.w || shadow3DY[n31] < Medium.nearZ) {
					++outOfBounds;
				}
			}
			if (outOfBounds == this.n) {
				n24 = 0;
			}
		}
		if (n24 != 0) {
			graphics2D.setColor(Color.BLACK);
			graphics2D.setComposite(AlphaComposite.getInstance(3, 1 / 3F));
			graphics2D.fillPolygon(shadow2DX, shadow2DY, this.n);
			graphics2D.setComposite(AlphaComposite.getInstance(3));
		}
	}
	
	public float spy(final float array, final float array2) {
		return (float)Math.sqrt((array - Medium.scrnX) * (array - Medium.scrnX) + array2 * array2);
	}

	public float py(final float n, final float n2) {
		return (n * n + n2 * n2);
	}

	@Override
	public int compareTo(Plane other) {
		return Float.compare(this.av, other.av);
	}
}

class Vertex {
	float[] vertX;
	float[] vertY;
	float[] vertZ;
	int vertCnt;
}