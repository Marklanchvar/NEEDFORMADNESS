import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Arrays;
import java.util.Random;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;

public class ContO
{
    Medium m;
    Trackers t;
    Plane[] p;
    int npl;
    float x;
    float y;
    float z;
    float xz;
    float xy;
    float zy;
    float wxz;
    float wzy;
    float dist;
    float maxR;
    float disp;
    int disline;
    boolean shadow;
    boolean noline;
    boolean decor;
    float grounded;
    float grat;
    float[] keyx;
    float[] keyz;
    float sprkat;
    float[] txy;
    float[] tzy;
    int[][] tc;
    float[] tradx;
    float[] tradz;
    float[] trady;
    float[] tx;
    float[] ty;
    float[] tz;
    int[] skd;
    int[] dam;
    boolean[] notwall;
    int tnt;
    int[] stg;
    float[] sx;
    float[] sy;
    float[] sz;
    float[] scx;
    float[] scz;
    float[] osmag;
    int[] sav;
    float[][] smag;
    int[][] srgb;
    float[] sbln;
    int ust;
    float srx;
    float sry;
    float srz;
    float rcx;
    float rcy;
    float rcz;
    int sprk;
    int[] rtg;
    boolean[] rbef;
    float[] rx;
    float[] ry;
    float[] rz;
    float[] vrx;
    float[] vry;
    float[] vrz;
    boolean elec;
    boolean roted;
    int[] edl;
    int[] edr;
    int[] elc;
    boolean fix;
    int fcnt;
    int checkpoint;
    int[] fcol;
    int[] scol;
    int colok;
    boolean errd;
    String err;
    float roofat;
    int wh;
    float wrad;
    
    public ContO(final byte[] buf, final Medium m, final Trackers t) {
    	this.npl = 0;
    	this.x = 0;
    	this.y = 0;
    	this.z = 0;
    	this.xz = 0;
    	this.xy = 0;
    	this.zy = 0;
    	this.wxz = 0;
    	this.wzy = 0;
    	this.dist = 0;
    	this.maxR = 0;
    	this.disp = 0;
    	this.disline = 14;
    	this.shadow = false;
    	this.noline = false;
    	this.decor = false;
    	this.grounded = 1.0f;
    	this.grat = 0;
    	this.wrad = 1;
    	this.keyx = new float[4];
    	this.keyz = new float[4];
    	this.sprkat = 0;
    	this.tnt = 0;
    	this.ust = 0;
    	this.srx = 0;
    	this.sry = 0;
    	this.srz = 0;
    	this.rcx = 0.0f;
    	this.rcy = 0.0f;
    	this.rcz = 0.0f;
    	this.sprk = 0;
    	this.elec = false;
    	this.roted = false;
    	this.edl = new int[4];
    	this.edr = new int[4];
    	this.elc = new int[] { 0, 0, 0, 0 };
    	this.fix = false;
    	this.fcnt = 0;
    	this.checkpoint = 0;
    	this.fcol = new int[] { 0, 0, 0 };
    	this.scol = new int[] { 0, 0, 0 };
    	this.colok = 0;
    	this.errd = false;
    	this.err = "";
    	this.roofat = 0;
    	this.wh = 0;
    	this.m = m;
    	this.t = t;
    	this.p = new Plane[290];
    	final int[] array = new int[290];
    	for (int i = 0; i < 290; ++i) {
    		array[i] = 0;
    	}
    	String string = "";
    	int n = 0;
    	int n2 = 0;
    	int n3 = 0;
    	float n4 = 1.0f;
    	float n5 = 1.0f;
    	final float[] array2 = { 1.0f, 1.0f, 1.0f };
    	final float[] array3 = new float[100];
    	final float[] array4 = new float[100];
    	final float[] array5 = new float[100];
    	final int[] array6 = { 0, 0, 0 };
    	boolean b = false;
    	final Wheels wheels = new Wheels();
    	boolean b2 = false;
    	int n6 = 0;
    	int getvalue = 1;
    	int getvalue2 = 0;
    	int getvalue3 = 0;
    	int n7 = 0;
    	int n8 = 0;
    	boolean b3 = false;
    	int n9 = 0;
    	
    	boolean isFlip11 = false;
    	boolean isFlip12 = false;
    	boolean isFlip13 = false;
    	boolean isDark14 = false;
    	boolean isDark15 = false;
    	boolean isOutline10 = false;
    	boolean isShade9 = false;
    	boolean isShade8 = false;
    	boolean isShade7 = false;
    	boolean isShade6 = false;
    	boolean isShade5 = false;
    	boolean isShade4 = false;
    	boolean isElectric = false;
    	
    	try {
    		final DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(buf));
    		String line;
    		while ((line = dataInputStream.readLine()) != null) {
    			string = "" + line.trim();
    			if (this.npl < 210) {
    				if (string.startsWith("<p>")) {
    					n = 1;
    					n3 = 0;
    					getvalue = 0;
    					getvalue2 = 0;
    					n7 = 0;
    					array[this.npl] = 1;
    					if (n9 == 0) {
    						b3 = false;
    					}
    					
    					isFlip11 = false;
    					isFlip12 = false;
    					isFlip13 = false;
    					isDark14 = false;
    					isDark15 = false;
    					isOutline10 = false;
    					isShade9 = false;
    					isShade8 = false;
    					isShade7 = false;
    					isShade6 = false;
    					isShade5 = false;
    					isShade4 = false;
    					isElectric = false;
    					
    				}
    				if (n != 0) {
    					if (string.startsWith("gr(")) {
    						getvalue = this.getvalue("gr", string, 0);
    					}
    					if (string.startsWith("fs(")) {
    						getvalue2 = this.getvalue("fs", string, 0);
    						array[this.npl] = 2;
    					}
    					if (string.startsWith("c(")) {
    						n8 = 0;
    						array6[0] = this.getvalue("c", string, 0);
    						array6[1] = this.getvalue("c", string, 1);
    						array6[2] = this.getvalue("c", string, 2);
    					}
    					if (string.startsWith("glass")) {
    						n8 = 1;
    					}
    					if (string.startsWith("gshadow")) {
    						n8 = 2;
    					}
    					if (string.startsWith("lightF")) {
    						n7 = 1;
    					}
    					if (string.startsWith("light")) {
    						n7 = 1;
    					}
    					if (string.startsWith("lightB")) {
    						n7 = 2;
    					}
    					if (string.startsWith("noOutline")) {
    						b3 = true;
    					}
    					
    					if (string.startsWith("flip11")) {
    						isFlip11 = true;
    					}
    					if (string.startsWith("flip12")) {
    						isFlip12 = true;
    					}
    					if (string.startsWith("flip13")) {
    						isFlip13 = true;
    					}
    					if (string.startsWith("dark14")) {
    						isDark14 = true;
    					}
    					if (string.startsWith("dark15")) {
    						isDark15 = true;
    					}
    					if (string.startsWith("outline10")) {
    						isOutline10 = true;
    					}
    					if (string.startsWith("shade9")) {
    						isShade9 = true;
    					}
    					if (string.startsWith("shade8")) {
    						isShade8 = true;
    					}
    					if (string.startsWith("shade7")) {
    						isShade7 = true;
    					}
    					if (string.startsWith("shade6")) {
    						isShade6 = true;
    					}
    					if (string.startsWith("shade5")) {
    						isShade5 = true;
    					}
    					if (string.startsWith("shade4")) {
    						isShade4 = true;
    					}
    					if (string.startsWith("electric")) {
    						isElectric = true;
    					}
    					
    					if (string.startsWith("p(")) {
    						array3[n3] = (int)(this.getvalue("p", string, 0) * n4 * n5 * array2[0]);
    						array4[n3] = (int)(this.getvalue("p", string, 1) * n4 * array2[1]);
    						array5[n3] = (int)(this.getvalue("p", string, 2) * n4 * array2[2]);
    						final int maxR = (int)Math.sqrt(array3[n3] * array3[n3] + array4[n3] * array4[n3] + array5[n3] * array5[n3]);
    						if (maxR > this.maxR) {
    							this.maxR = maxR;
    						}
    						++n3;
    					}
    				}
    				if (string.startsWith("</p>")) {
    					this.p[this.npl] = new Plane(this.m, this.t, array3, array5, array4, n3, array6, n8, getvalue, getvalue2, 0, 0, 0, this.disline, 0, b, n7, b3);
    					
    					this.p[this.npl].isFlip11 = isFlip11 || getvalue == -11;
    					this.p[this.npl].isFlip12 = isFlip12 || getvalue == -12;
    					this.p[this.npl].isFlip13 = isFlip13 || getvalue == -13;
    					this.p[this.npl].isDark14 = isDark14 || getvalue == -14;
    					this.p[this.npl].isDark15 = isDark15 || getvalue == -15;
    					this.p[this.npl].isOutline10 = isOutline10 || getvalue == -10;
    					this.p[this.npl].isShade9 = isShade9 || getvalue == -9;
    					this.p[this.npl].isShade8 = isShade8 || getvalue == -8;
    					this.p[this.npl].isShade7 = isShade7 || getvalue == -7;
    					this.p[this.npl].isShade6 = isShade6 || getvalue == -6;
    					this.p[this.npl].isShade5 = isShade5 || getvalue == -5;
    					this.p[this.npl].isShade4 = isShade4 || getvalue == -4;
    					this.p[this.npl].isElectric = isElectric || getvalue == -18;
    					
    					if (array6[0] == this.fcol[0] && array6[1] == this.fcol[1] && array6[2] == this.fcol[2] && n8 == 0) {
    						this.p[this.npl].colnum = 1;
    					}
    					if (array6[0] == this.scol[0] && array6[1] == this.scol[1] && array6[2] == this.scol[2] && n8 == 0) {
    						this.p[this.npl].colnum = 2;
    					}
    					++this.npl;
    					n = 0;
    				}
    			}
    			if (string.startsWith("rims(")) {
    				wheels.setrims(this.getvalue("rims", string, 0), this.getvalue("rims", string, 1), this.getvalue("rims", string, 2), this.getvalue("rims", string, 3), this.getvalue("rims", string, 4));
    			}
    			if (string.startsWith("w(") && n6 < 4) {
    				this.keyx[n6] = (int)(this.getvalue("w", string, 0) * n4 * array2[0]);
    				this.keyz[n6] = (int)(this.getvalue("w", string, 2) * n4 * array2[2]);
    				wheels.make(this.m, this.t, this.p, this.npl, (int)(this.getvalue("w", string, 0) * n4 * n5 * array2[0]), (int)(this.getvalue("w", string, 1) * n4 * array2[1]), (int)(this.getvalue("w", string, 2) * n4 * array2[2]), this.getvalue("w", string, 3), (int)(this.getvalue("w", string, 4) * n4 * n5), (int)(this.getvalue("w", string, 5) * n4), getvalue3);
    				this.npl += 20;
    				++n6;
    			}
    			if (string.startsWith("tracks")) {
    				final int getvalue4 = this.getvalue("tracks", string, 0);
    				this.txy = new float[getvalue4];
    				this.tzy = new float[getvalue4];
    				this.tc = new int[getvalue4][3];
    				this.tradx = new float[getvalue4];
    				this.tradz = new float[getvalue4];
    				this.trady = new float[getvalue4];
    				this.tx = new float[getvalue4];
    				this.ty = new float[getvalue4];
    				this.tz = new float[getvalue4];
    				this.skd = new int[getvalue4];
    				this.dam = new int[getvalue4];
    				this.notwall = new boolean[getvalue4];
    				b2 = true;
    			}
    			if (b2) {
    				if (string.startsWith("<track>")) {
    					n2 = 1;
    					this.notwall[this.tnt] = false;
    					this.dam[this.tnt] = 1;
    					this.skd[this.tnt] = 0;
    					this.ty[this.tnt] = 0;
    					this.tx[this.tnt] = 0;
    					this.tz[this.tnt] = 0;
    					this.txy[this.tnt] = 0;
    					this.tzy[this.tnt] = 0;
    					this.trady[this.tnt] = 0;
    					this.tradx[this.tnt] = 0;
    					this.tradz[this.tnt] = 0;
    					this.tc[this.tnt][0] = 0;
    					this.tc[this.tnt][1] = 0;
    					this.tc[this.tnt][2] = 0;    				}
    				if (n2 != 0) {
    					if (string.startsWith("c")) {
    						this.tc[this.tnt][0] = this.getvalue("c", string, 0);
    						this.tc[this.tnt][1] = this.getvalue("c", string, 1);
    						this.tc[this.tnt][2] = this.getvalue("c", string, 2);
    					}
    					if (string.startsWith("xy")) {
    						this.txy[this.tnt] = this.getvalue("xy", string, 0);
    					}
    					if (string.startsWith("zy")) {
    						this.tzy[this.tnt] = this.getvalue("zy", string, 0);
    					}
    					if (string.startsWith("radx")) {
    						this.tradx[this.tnt] = (int)(this.getvalue("radx", string, 0) * n4);
    					}
    					if (string.startsWith("rady")) {
    						this.trady[this.tnt] = (int)(this.getvalue("rady", string, 0) * n4);
    					}
    					if (string.startsWith("radz")) {
    						this.tradz[this.tnt] = (int)(this.getvalue("radz", string, 0) * n4);
    					}
    					if (string.startsWith("ty")) {
    						this.ty[this.tnt] = (int)(this.getvalue("ty", string, 0) * n4);
    					}
    					if (string.startsWith("tx")) {
    						this.tx[this.tnt] = (int)(this.getvalue("tx", string, 0) * n4);
    					}
    					if (string.startsWith("tz")) {
    						this.tz[this.tnt] = (int)(this.getvalue("tz", string, 0) * n4);
    					}
    					if (string.startsWith("skid")) {
    						this.skd[this.tnt] = this.getvalue("skid", string, 0);
    					}
    					if (string.startsWith("dam")) {
    						this.dam[this.tnt] = 3;
    					}
    					if (string.startsWith("notwall")) {
    						this.notwall[this.tnt] = true;
    					}
    				}
    				if (string.startsWith("</track>")) {
    					n2 = 0;
    					++this.tnt;
    				}
    			}
    			if (string.startsWith("disp(")) {
    				this.disp = this.getvalue("disp", string, 0);
    			}
    			if (string.startsWith("disline(")) {
    				this.disline = this.getvalue("disline", string, 0) * 2;
    			}
    			if (string.startsWith("shadow")) {
    				this.shadow = true;
    			}
    			if (string.startsWith("stonecold")) {
    				this.noline = true;
    			}
    			if (string.startsWith("newstone")) {
    				this.noline = true;
    				b3 = true;
    				n9 = 1;
    			}
    			if (string.startsWith("decorative")) {
    				this.decor = true;
    			}
    			if (string.startsWith("road")) {
    				b = true;
    			}
    			if (string.startsWith("notroad")) {
    				b = false;
    			}
    			if (string.startsWith("grounded(")) {
    				this.grounded = this.getvalue("grounded", string, 0) / 100.0f;
    			}
    			if (string.startsWith("div(")) {
    				n4 = this.getvalue("div", string, 0) / 10.0f;
    			}
    			if (string.startsWith("idiv(")) {
    				n4 = this.getvalue("idiv", string, 0) / 100.0f;
    			}
    			if (string.startsWith("iwid(")) {
    				n5 = this.getvalue("iwid", string, 0) / 100.0f;
    			}
    			if (string.startsWith("ScaleX(")) {
    				array2[0] = this.getvalue("ScaleX", string, 0) / 100.0f;
    			}
    			if (string.startsWith("ScaleY(")) {
    				array2[1] = this.getvalue("ScaleY", string, 0) / 100.0f;
    			}
    			if (string.startsWith("ScaleZ(")) {
    				array2[2] = this.getvalue("ScaleZ", string, 0) / 100.0f;
    			}
    			if (string.startsWith("gwgr(")) {
    				getvalue3 = this.getvalue("gwgr", string, 0);
    					if (getvalue3 < 0 && getvalue3 >= -15) {
    						getvalue3 = -16;
    					}
    			}
    			if (string.startsWith("1stColor(")) {
    				this.fcol[0] = this.getvalue("1stColor", string, 0);
    				this.fcol[1] = this.getvalue("1stColor", string, 1);
    				this.fcol[2] = this.getvalue("1stColor", string, 2);
    				++this.colok;
    			}
    			if (string.startsWith("2ndColor(")) {
    				this.scol[0] = this.getvalue("2ndColor", string, 0);
    				this.scol[1] = this.getvalue("2ndColor", string, 1);
    				this.scol[2] = this.getvalue("2ndColor", string, 2);
    				++this.colok;
    			}
    		}
    		dataInputStream.close();
    	}
    	catch (final Exception obj) {
    		if (!this.errd) {
    			this.err = "Error While Loading 3D Model\n\nLine:     " + string + "\n\nError Detail:\n" + obj + "           \n \n";
    			System.out.println(this.err);
    			this.errd = true;
    		}
    	}
    	this.grat = wheels.ground;
    	this.wrad = wheels.radius;
    	this.sprkat = wheels.sparkat;
    	if (this.shadow) {
    		this.stg = new int[20];
    		this.rtg = new int[100];
    		for (int k = 0; k < 20; ++k) {
    			this.stg[k] = 0;
    		}
    		for (int l = 0; l < 100; ++l) {
    			this.rtg[l] = 0;
    		}
    	}
    }

    public ContO(final ContO contO, final float x2, final float y2, final float z2, final float xz2) {
        this.npl = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.xz = 0;
        this.xy = 0;
        this.zy = 0;
        this.wxz = 0;
        this.wzy = 0;
        this.dist = 0;
        this.maxR = 0;
        this.disp = 0;
        this.disline = 14;
        this.shadow = false;
        this.noline = false;
        this.decor = false;
        this.grounded = 1.0f;
        this.grat = 0;
        this.keyx = new float[4];
        this.keyz = new float[4];
        this.sprkat = 0;
        this.tnt = 0;
        this.ust = 0;
        this.srx = 0;
        this.sry = 0;
        this.srz = 0;
        this.rcx = 0.0f;
        this.rcy = 0.0f;
        this.rcz = 0.0f;
        this.sprk = 0;
        this.elec = false;
        this.roted = false;
        this.edl = new int[4];
        this.edr = new int[4];
        this.elc = new int[] { 0, 0, 0, 0 };
        this.fix = false;
        this.fcnt = 0;
        this.checkpoint = 0;
        this.fcol = new int[] { 0, 0, 0 };
        this.scol = new int[] { 0, 0, 0 };
        this.colok = 0;
        this.errd = false;
        this.err = "";
        this.roofat = 0;
        this.wh = 0;
        this.m = contO.m;
        this.t = contO.t;
        this.npl = contO.npl;
        this.maxR = contO.maxR;
        this.disp = contO.disp;
        this.disline = contO.disline;
        this.noline = contO.noline;
        this.shadow = contO.shadow;
        this.grounded = contO.grounded;
        this.decor = contO.decor;
        this.grat = contO.grat;
        this.wrad = contO.wrad;
        this.sprkat = contO.sprkat;
        this.p = new Plane[contO.npl];
        
        for (int i = 0; i < this.npl; ++i) {
        	if (contO.p[i].master == 1) {
        		contO.p[i].n = 20;
        	}
        	this.p[i] = new Plane(this.m, this.t, contO.p[i].ox, contO.p[i].oz, contO.p[i].oy, contO.p[i].n, contO.p[i].oc, contO.p[i].glass, contO.p[i].gr, contO.p[i].fs, contO.p[i].wx, contO.p[i].wy, contO.p[i].wz, contO.disline, contO.p[i].bfase, contO.p[i].road, contO.p[i].light, contO.p[i].solo);

        	this.p[i].isFlip11 = contO.p[i].isFlip11;
        	this.p[i].isFlip12 = contO.p[i].isFlip12;
        	this.p[i].isFlip13 = contO.p[i].isFlip13;
        	this.p[i].isDark14 = contO.p[i].isDark14;
        	this.p[i].isDark15 = contO.p[i].isDark15;
        	this.p[i].isOutline10 = contO.p[i].isOutline10;
        	this.p[i].isShade9 = contO.p[i].isShade9;
        	this.p[i].isShade8 = contO.p[i].isShade8;
        	this.p[i].isShade7 = contO.p[i].isShade7;
        	this.p[i].isShade6 = contO.p[i].isShade6;
        	this.p[i].isShade5 = contO.p[i].isShade5;
        	this.p[i].isShade4 = contO.p[i].isShade4;
        	this.p[i].isElectric = contO.p[i].isElectric;

        }
        this.x = x2;
        this.y = y2;
        this.z = z2;
        this.xz = xz2;
        this.xy = 0;
        this.zy = 0;
        for (int j = 0; j < this.npl; ++j) {
            this.p[j].colnum = contO.p[j].colnum;
            this.p[j].master = contO.p[j].master;
            this.p[j].loadprojf();
        }
        if (contO.tnt != 0) { //for every trackers
            for (int k = 0; k < contO.tnt; ++k) {
            	this.t.xy[this.t.nt] = contO.txy[k];
            	this.t.zy[this.t.nt] = contO.tzy[k];
            	this.t.xz[this.t.nt] = xz2;
                for (int l = 0; l < 3; ++l) {
                    this.t.c[this.t.nt][l] = (int)(contO.tc[k][l] + contO.tc[k][l] * (this.m.snap[l] / 100.0f));
                    if (this.t.c[this.t.nt][l] > 255) {
                        this.t.c[this.t.nt][l] = 255;
                    }
                    if (this.t.c[this.t.nt][l] < 0) {
                        this.t.c[this.t.nt][l] = 0;
                    }
                }
                this.t.x[this.t.nt] = this.x + contO.tx[k];
                this.t.z[this.t.nt] = this.z + contO.tz[k];
                this.t.y[this.t.nt] = this.y + contO.ty[k];
                this.t.skd[this.t.nt] = contO.skd[k];
                this.t.dam[this.t.nt] = contO.dam[k];
                this.t.notwall[this.t.nt] = contO.notwall[k];
                this.t.decor[this.t.nt] = this.decor;
                this.t.radx[this.t.nt] = contO.tradx[k];
                this.t.radz[this.t.nt] = contO.tradz[k];
                this.t.rady[this.t.nt] = contO.trady[k];
                this.t.cx[this.t.nt] = this.x;
                this.t.cz[this.t.nt] = this.z;
                this.t.cy[this.t.nt] = this.y;
                final Trackers t = this.t;
                ++t.nt;
            }
        }
        for (int n = 0; n < 4; ++n) {
            this.keyx[n] = contO.keyx[n];
            this.keyz[n] = contO.keyz[n];
        }
        if (this.shadow) {
            this.stg = new int[20];
            this.sx = new float[20];
            this.sy = new float[20];
            this.sz = new float[20];
            this.scx = new float[20];
            this.scz = new float[20];
            this.osmag = new float[20];
            this.sav = new int[20];
            this.smag = new float[20][8];
            this.srgb = new int[20][3];
            this.sbln = new float[20];
            this.ust = 0;
            for (int n2 = 0; n2 < 20; ++n2) {
                this.stg[n2] = 0;
            }
            this.rtg = new int[100];
            this.rbef = new boolean[100];
            this.rx = new float[100];
            this.ry = new float[100];
            this.rz = new float[100];
            this.vrx = new float[100];
            this.vry = new float[100];
            this.vrz = new float[100];
            for (int n3 = 0; n3 < 100; ++n3) {
                this.rtg[n3] = 0;
            }
        }
    }
    
    public ContO(final float srz2, final float srx2, final float sry2, final Medium m, final Trackers t, final float x3, final float z3, final float y5) {
        this.npl = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.xz = 0;
        this.xy = 0;
        this.zy = 0;
        this.wxz = 0;
        this.wzy = 0;
        this.dist = 0;
        this.maxR = 0;
        this.disp = 0;
        this.disline = 14;
        this.shadow = false;
        this.noline = false;
        this.decor = false;
        this.grounded = 1.0f;
        this.grat = 0;
        this.keyx = new float[4];
        this.keyz = new float[4];
        this.sprkat = 0;
        this.tnt = 0;
        this.ust = 0;
        this.srx = 0;
        this.sry = 0;
        this.srz = 0;
        this.rcx = 0.0f;
        this.rcy = 0.0f;
        this.rcz = 0.0f;
        this.sprk = 0;
        this.elec = false;
        this.roted = false;
        this.edl = new int[4];
        this.edr = new int[4];
        this.elc = new int[] { 0, 0, 0, 0 };
        this.fix = false;
        this.fcnt = 0;
        this.checkpoint = 0;
        this.fcol = new int[] { 0, 0, 0 };
        this.scol = new int[] { 0, 0, 0 };
        this.colok = 0;
        this.errd = false;
        this.err = "";
        this.roofat = 0;
        this.wh = 0;
        this.m = m;
        this.t = t;
        this.x = x3;
        this.z = z3;
        this.y = y5;
        this.xz = 0;
        this.xy = 0;
        this.zy = 0;
        this.grat = 0;
        this.sprkat = 0;
        this.disline = 4;
        this.noline = true;
        this.shadow = false;
        this.grounded = 115.0f;
        this.decor = true;
        this.npl = 5;
        this.p = new Plane[5];
        final Random random = new Random((long)srz2);
        final float[] array = new float[8];
        final float[] array2 = new float[8];
        final float[] array3 = new float[8];
        final float[] array4 = new float[8];
        final float[] array5 = new float[8];
        float n4 = (float)srx2;
        float n5 = (float)sry2;
        if (n5 < 2.0f) {
            n5 = 2.0f;
        }
        if (n5 > 6.0f) {
            n5 = 6.0f;
        }
        if (n4 < 2.0f) {
            n4 = 2.0f;
        }
        if (n4 > 6.0f) {
            n4 = 6.0f;
        }
        final float n6 = n4 / 1.5f;
        final float n7 = n5 / 1.5f * (1.0f + (n6 - 2.0f) * 0.1786f);
        final float n8 = (float)(50.0 + 100.0 * random.nextDouble());
        array[0] = -(int)(n8 * n6 * 0.7071f);
        array2[0] = (int)(n8 * n6 * 0.7071f);
        final float n9 = (float)(50.0 + 100.0 * random.nextDouble());
        array[1] = 0;
        array2[1] = (int)(n9 * n6);
        final float n10 = (float)(50.0 + 100.0 * random.nextDouble());
        array[2] = (int)(n10 * n6 * 0.7071);
        array2[2] = (int)(n10 * n6 * 0.7071);
        array[3] = (int)((float)(50.0 + 100.0 * random.nextDouble()) * n6);
        array2[3] = 0;
        final float n11 = (float)(50.0 + 100.0 * random.nextDouble());
        array[4] = (int)(n11 * n6 * 0.7071);
        array2[4] = -(int)(n11 * n6 * 0.7071);
        final float n12 = (float)(50.0 + 100.0 * random.nextDouble());
        array[5] = 0;
        array2[5] = -(int)(n12 * n6);
        final float n13 = (float)(50.0 + 100.0 * random.nextDouble());
        array[6] = -(int)(n13 * n6 * 0.7071);
        array2[6] = -(int)(n13 * n6 * 0.7071);
        array[7] = -(int)((float)(50.0 + 100.0 * random.nextDouble()) * n6);
        array2[7] = 0;
        for (int i = 0; i < 8; ++i) {
            array3[i] = (int)(array[i] * (0.2 + 0.4 * random.nextDouble()));
            array4[i] = (int)(array2[i] * (0.2 + 0.4 * random.nextDouble()));
            array5[i] = -(int)((10.0 + 15.0 * random.nextDouble()) * n7);
        }
        this.maxR = 0;
        for (int j = 0; j < 8; ++j) {
            int n14 = j - 1;
            if (n14 == -1) {
                n14 = 7;
            }
            int n15 = j + 1;
            if (n15 == 8) {
                n15 = 0;
            }
            array[j] = ((array[n14] + array[n15]) / 2 + array[j]) / 2;
            array2[j] = ((array2[n14] + array2[n15]) / 2 + array2[j]) / 2;
            array3[j] = ((array3[n14] + array3[n15]) / 2 + array3[j]) / 2;
            array4[j] = ((array4[n14] + array4[n15]) / 2 + array4[j]) / 2;
            array5[j] = ((array5[n14] + array5[n15]) / 2 + array5[j]) / 2;
            final int maxR = (int)Math.sqrt(array[j] * array[j] + array2[j] * array2[j]);
            if (maxR > this.maxR) {
                this.maxR = maxR;
            }
            final int maxR2 = (int)Math.sqrt(array3[j] * array3[j] + array5[j] * array5[j] + array4[j] * array4[j]);
            if (maxR2 > this.maxR) {
                this.maxR = maxR2;
            }
        }
        this.disp = this.maxR / 17;
        final int[] array6 = new int[3];
        float n16 = -1.0f;
        float n17 = (n6 / n7 - 0.33f) / 33.4f;
        if (n17 < 0.005) {
            n17 = 0.0f;
        }
        if (n17 > 0.057) {
            n17 = 0.057f;
        }
        for (int k = 0; k < 4; ++k) {
            final int n18 = k * 2;
            int n19 = n18 + 2;
            if (n19 == 8) {
                n19 = 0;
            }
            final float[] array7 = new float[6];
            final float[] array8 = new float[6];
            final float[] array9 = new float[6];
            array7[0] = array[n18];
            array7[1] = array[n18 + 1];
            array7[2] = array[n19];
            array7[5] = array3[n18];
            array7[4] = array3[n18 + 1];
            array7[3] = array3[n19];
            array9[0] = array2[n18];
            array9[1] = array2[n18 + 1];
            array9[2] = array2[n19];
            array9[5] = array4[n18];
            array9[4] = array4[n18 + 1];
            array9[3] = array4[n19];
            array8[0] = 0;
            array8[2] = (array8[1] = 0);
            array8[5] = array5[n18];
            array8[4] = array5[n18 + 1];
            array8[3] = array5[n19];
            float n20;
            for (n20 = (float)((0.17 - n17) * random.nextDouble()); Math.abs(n16 - n20) < 0.03 - n17 * 0.176f; n20 = (float)((0.17 - n17) * random.nextDouble())) {}
            n16 = n20;
            for (int l = 0; l < 3; ++l) {
                if (this.m.trk) {
                    array6[l] = (int)(390.0f / (2.2f + n20 - n17));
                }
                else {
                    array6[l] = (int)((this.m.cpol[l] + this.m.cgrnd[l]) / (2.2f + n20 - n17));
                }
            }
            this.p[k] = new Plane(this.m, this.t, array7, array9, array8, 6, array6, 3, -8, 0, 0, 0, 0, this.disline, 0, true, 0, false);
        }
        final float n21 = (float)(0.02 * random.nextDouble());
        for (int n22 = 0; n22 < 3; ++n22) {
            if (this.m.trk) {
                array6[n22] = (int)(390.0f / (2.15f + n21));
            }
            else {
                array6[n22] = (int)((this.m.cpol[n22] + this.m.cgrnd[n22]) / (2.15f + n21));
            }
        }
        this.p[4] = new Plane(this.m, this.t, array3, array4, array5, 8, array6, 3, -8, 0, 0, 0, 0, this.disline, 0, true, 0, false);
        final float[] array10 = new float[2];
        final float[] array11 = new float[2];
        for (int n23 = 0; n23 < 4; ++n23) {
            final int n24 = n23 * 2 + 1;
            this.t.y[this.t.nt] = array5[n24] / 2;
            this.t.rady[this.t.nt] = Math.abs(array5[n24] / 2);
            if (n23 == 0 || n23 == 2) {
                this.t.z[this.t.nt] = (array2[n24] + array4[n24]) / 2;
                this.t.radz[this.t.nt] = Math.abs(this.t.z[this.t.nt] - array2[n24]);
                int n25 = n23 * 2 + 2;
                if (n25 == 8) {
                    n25 = 0;
                }
                this.t.x[this.t.nt] = (array[n23 * 2] + array[n25]) / 2;
                this.t.radx[this.t.nt] = Math.abs(this.t.x[this.t.nt] - array[n23 * 2]);
            }
            else {
                this.t.x[this.t.nt] = (array[n24] + array3[n24]) / 2;
                this.t.radx[this.t.nt] = Math.abs(this.t.x[this.t.nt] - array[n24]);
                int n26 = n23 * 2 + 2;
                if (n26 == 8) {
                    n26 = 0;
                }
                this.t.z[this.t.nt] = (array2[n23 * 2] + array2[n26]) / 2;
                this.t.radz[this.t.nt] = Math.abs(this.t.z[this.t.nt] - array2[n23 * 2]);
            }
            if (n23 == 0) {
                array11[0] = this.t.z[this.t.nt] - this.t.radz[this.t.nt];
                this.t.zy[this.t.nt] = (int)(Math.atan(this.t.rady[this.t.nt] / (double)this.t.radz[this.t.nt]) / 0.017453292519943295);
                if (this.t.zy[this.t.nt] > 40) {
                    this.t.zy[this.t.nt] = 40;
                }
                this.t.xy[this.t.nt] = 0;
            }
            if (n23 == 1) {
                array10[0] = this.t.x[this.t.nt] - this.t.radx[this.t.nt];
                this.t.xy[this.t.nt] = (int)(Math.atan(this.t.rady[this.t.nt] / (double)this.t.radx[this.t.nt]) / 0.017453292519943295);
                if (this.t.xy[this.t.nt] > 40) {
                    this.t.xy[this.t.nt] = 40;
                }
                this.t.zy[this.t.nt] = 0;
            }
            if (n23 == 2) {
                array11[1] = this.t.z[this.t.nt] + this.t.radz[this.t.nt];
                this.t.zy[this.t.nt] = -(int)(Math.atan(this.t.rady[this.t.nt] / (double)this.t.radz[this.t.nt]) / 0.017453292519943295);
                if (this.t.zy[this.t.nt] < -40) {
                    this.t.zy[this.t.nt] = -40;
                }
                this.t.xy[this.t.nt] = 0;
            }
            if (n23 == 3) {
                array10[1] = this.t.x[this.t.nt] + this.t.radx[this.t.nt];
                this.t.xy[this.t.nt] = -(int)(Math.atan(this.t.rady[this.t.nt] / (double)this.t.radx[this.t.nt]) / 0.017453292519943295);
                if (this.t.xy[this.t.nt] < -40) {
                    this.t.xy[this.t.nt] = -40;
                }
                this.t.zy[this.t.nt] = 0;
            }
            final float[] x2 = this.t.x;
            final int nt = this.t.nt;
            x2[nt] += this.x;
            final float[] z2 = this.t.z;
            final int nt2 = this.t.nt;
            z2[nt2] += this.z;
            final float[] y2 = this.t.y;
            final int nt3 = this.t.nt;
            y2[nt3] += this.y;
            for (int n27 = 0; n27 < 3; ++n27) {
                this.t.c[this.t.nt][n27] = this.p[n23].oc[n27];
            }
            this.t.skd[this.t.nt] = 2;
            this.t.dam[this.t.nt] = 1;
            this.t.notwall[this.t.nt] = false;
            this.t.decor[this.t.nt] = true;
            final float[] rady = this.t.rady;
            final int nt4 = this.t.nt;
            rady[nt4] += 10;
            final Trackers t2 = this.t;
            ++t2.nt;
        }
        this.t.y[this.t.nt] = 0;
        for (int n28 = 0; n28 < 8; ++n28) {
            final float[] y3 = this.t.y;
            final int nt5 = this.t.nt;
            y3[nt5] += array5[n28];
        }
        this.t.y[this.t.nt] /= 8;
        final float[] y4 = this.t.y;
        final int nt6 = this.t.nt;
        y4[nt6] += this.y;
        this.t.rady[this.t.nt] = 200;
        this.t.radx[this.t.nt] = array10[0] - array10[1];
        this.t.radz[this.t.nt] = array11[0] - array11[1];
        this.t.x[this.t.nt] = (array10[0] + array10[1]) / 2 + this.x;
        this.t.z[this.t.nt] = (array11[0] + array11[1]) / 2 + this.z;
        this.t.zy[this.t.nt] = 0;
        this.t.xy[this.t.nt] = 0;
        for (int n29 = 0; n29 < 3; ++n29) {
            this.t.c[this.t.nt][n29] = this.p[4].oc[n29];
        }
        this.t.skd[this.t.nt] = 4;
        this.t.dam[this.t.nt] = 1;
        this.t.notwall[this.t.nt] = false;
        this.t.decor[this.t.nt] = true;
        final Trackers t3 = this.t;
        ++t3.nt;
    }
    
    public void d(final Graphics2D graphics2D) {
        if (this.dist != 0) {
            this.dist = 0;
        }
        final float n = Medium.cx + ((this.x - Medium.x - Medium.cx) * Utils.cos(Medium.xz) - (this.z - Medium.z - Medium.cz) * Utils.sin(Medium.xz));
        final float n2 = Medium.cz + ((this.x - Medium.x - Medium.cx) * Utils.sin(Medium.xz) + (this.z - Medium.z - Medium.cz) * Utils.cos(Medium.xz));
        final float n3 = Medium.cz + ((this.y - Medium.y - Medium.cy) * Utils.sin(Medium.zy) + (n2 - Medium.cz) * Utils.cos(Medium.zy));
        int n4 = Utils.xs(n + this.maxR, n3) - Utils.xs(n - this.maxR, n3);
        if (Utils.xs(n + this.maxR * 2, n3) > Medium.iw && Utils.xs(n - this.maxR * 2, n3) < Medium.w && n3 > -this.maxR && (n3 < this.m.fade[this.disline] + this.maxR || this.m.trk) && (n4 > this.disp || this.m.trk) && (!this.decor || !this.m.trk)) {
            if (this.shadow) {
                if (!this.m.crs) {
                    if (n3 < 2000) {
                        boolean b = false;
                        if (this.t.ncx != 0 || this.t.ncz != 0) {
                            int ncx = (int) ((this.x - this.t.sx) / 3000);
                            if (ncx > this.t.ncx) {
                                ncx = this.t.ncx;
                            }
                            if (ncx < 0) {
                                ncx = 0;
                            }
                            int ncz = (int) ((this.z - this.t.sz) / 3000);
                            if (ncz > this.t.ncz) {
                                ncz = this.t.ncz;
                            }
                            if (ncz < 0) {
                                ncz = 0;
                            }
                            for (int i = this.t.sect[ncx][ncz].length - 1; i >= 0; --i) {
                                final int n5 = this.t.sect[ncx][ncz][i];
                                if (Math.abs(this.t.zy[n5]) != 90 && Math.abs(this.t.xy[n5]) != 90 && Math.abs(this.x - this.t.x[n5]) < this.t.radx[n5] + this.maxR && Math.abs(this.z - this.t.z[n5]) < this.t.radz[n5] + this.maxR && !this.t.decor[n5]) {
                                    b = true;
                                    break;
                                }
                            }
                        }
                        if (b) {
                            for (int j = 0; j < this.npl; ++j) {
                                this.p[j].s(graphics2D, this.x - Medium.x, this.y - Medium.y, this.z - Medium.z, this.xz, this.xy, this.zy, 0);
                            }
                        }
                        else {
                            final float n6 = Medium.cy + ((this.m.ground - Medium.cy) * Utils.cos(Medium.zy) - (n2 - Medium.cz) * Utils.sin(Medium.zy));
                            final float n7 = Medium.cz + ((this.m.ground - Medium.cy) * Utils.sin(Medium.zy) + (n2 - Medium.cz) * Utils.cos(Medium.zy));
                            if (Utils.ys(n6 + this.maxR, n7) > 0 && Utils.ys(n6 - this.maxR, n7) < Medium.h) {
                                for (int k = 0; k < this.npl; ++k) {
                                    this.p[k].s(graphics2D, this.x - Medium.x, this.y - Medium.y, this.z - Medium.z, this.xz, this.xy, this.zy, 1);
                                }
                            }
                        }
                        this.m.addsp(this.x - Medium.x, this.z - Medium.z, (int)(this.maxR * 0.8));
                    }
                    else {
                        this.lowshadow(graphics2D, n3);
                    }
                }
                else {
                    for (int l = 0; l < this.npl; ++l) {
                        this.p[l].s(graphics2D, this.x - Medium.x, this.y - Medium.y, this.z - Medium.z, this.xz, this.xy, this.zy, 2);
                    }
                }
            }
            final float n8 = Medium.cy + ((this.y - Medium.y - Medium.cy) * Utils.cos(Medium.zy) - (n2 - Medium.cz) * Utils.sin(Medium.zy));
            if (Utils.ys(n8 + this.maxR, n3) > Medium.ih && Utils.ys(n8 - this.maxR, n3) < Medium.h) {
                if (this.elec && this.m.noelec == 0) {
                    this.electrify(graphics2D);
                }
                if (this.fix) {
                    this.fixit(graphics2D);
                }
                if (this.checkpoint != 0 && this.checkpoint - 1 == this.m.checkpoint) {
                    n4 = -1;
                }
                if (this.shadow) {
                    this.dist = (int)Math.sqrt((Medium.x + Medium.cx - this.x) * (Medium.x + Medium.cx - this.x) + (Medium.z - this.z) * (Medium.z - this.z) + (Medium.y + Medium.cy - this.y) * (Medium.y + Medium.cy - this.y));
                    for (int n9 = 0; n9 < 20; ++n9) {
                    	if (this.stg != null) {
                            if (this.stg[n9] != 0) {
                                this.pdust(n9, graphics2D, true);
                            }
                    	}
                    }
                    this.dsprk(graphics2D, true);
                }
                for (int n10 = 0; n10 < this.npl; ++n10) {
                    this.p[n10].av();
                }
                Arrays.sort(p, 0, npl);
                for (int n17 = 0; n17 < this.npl; ++n17) {
                	this.p[n17].d(graphics2D, this, this.noline, n4);
                }
                if (this.shadow) {
                	if (this.stg != null)
                		for (int n18 = 0; n18 < 20; ++n18) {
                			if (this.stg[n18] != 0) {
                            this.pdust(n18, graphics2D, false);
                        }
                    }
                    this.dsprk(graphics2D, false);
                }
                this.dist = (int)(Math.sqrt((int)Math.sqrt((Medium.x + Medium.cx - this.x) * (Medium.x + Medium.cx - this.x) + (Medium.z - this.z) * (Medium.z - this.z) + (Medium.y + Medium.cy - this.y) * (Medium.y + Medium.cy - this.y))) * this.grounded);
            }
        }
        if (this.shadow && this.dist == 0) {
            for (int n19 = 0; n19 < 20; ++n19) {
            	if (this.stg != null)
                if (this.stg[n19] != 0) {
                    this.stg[n19] = 0;
                }
            }
            for (int n20 = 0; n20 < 100; ++n20) {
            	if (this.rtg != null)
                if (this.rtg[n20] != 0) {
                    this.rtg[n20] = 0;
                }
            }
            if (this.sprk != 0) {
                this.sprk = 0;
            }
        }
    }
    public void draw(final Graphics2D graphics2D) {
    	if (this.dist != 0) {
    		this.dist = 0;
    	}

    	final float contoX = this.x - Medium.x;
    	final float contoY = this.y - Medium.y;
    	final float contoZ = this.z - Medium.z;
    	Utils.rot(contoX, contoZ, Medium.cx, Medium.cz, Medium.xz);
    	Utils.rot(contoY, contoZ, Medium.cy, Medium.cz, Medium.zy);
    	final boolean inX = Utils.xs(contoX + this.maxR, contoZ) > Medium.iw && Utils.xs(contoX - this.maxR, contoZ) < Medium.w;
    	final boolean inY = Utils.ys(contoY + this.maxR, contoZ) > Medium.ih && Utils.xs(contoY - this.maxR, contoZ) < Medium.h;
    	if (inX) {
    		if (this.shadow) {
    			if (!this.m.crs) {
    				if (contoY < 2000) {
    					boolean b = false;
    					if (this.t.ncx != 0 || this.t.ncz != 0) {
    						int ncx = (int) ((this.x - this.t.sx) / 3000);
    						if (ncx > this.t.ncx) {
    							ncx = this.t.ncx;
    						}
    						if (ncx < 0) {
    							ncx = 0;
    						}
    						int ncz = (int) ((this.z - this.t.sz) / 3000);
    						if (ncz > this.t.ncz) {
    							ncz = this.t.ncz;
    						}
    						if (ncz < 0) {
    							ncz = 0;
    						}
    						for (int i = this.t.sect[ncx][ncz].length - 1; i >= 0; --i) {
    							final int n5 = this.t.sect[ncx][ncz][i];
    							if (Math.abs(this.t.zy[n5]) != 90 && Math.abs(this.t.xy[n5]) != 90 && Math.abs(this.x - this.t.x[n5]) < this.t.radx[n5] + this.maxR && Math.abs(this.z - this.t.z[n5]) < this.t.radz[n5] + this.maxR && !this.t.decor[n5]) {
    								b = true;
    								break;
    							}
    						}
    					}
    					if (b) {
    						for (int j = 0; j < this.npl; ++j) {
    							this.p[j].s(graphics2D, this.x - Medium.x, this.y - Medium.y, this.z - Medium.z, this.xz, this.xy, this.zy, 0);
    						}
    					}
    					else {
    						if (inY) {
    							for (int k = 0; k < this.npl; ++k) {
    								this.p[k].s(graphics2D, this.x - Medium.x, this.y - Medium.y, this.z - Medium.z, this.xz, this.xy, this.zy, 1);
    							}
    						}
    					}
    					this.m.addsp(this.x - Medium.x, this.z - Medium.z, (int)(this.maxR * 0.8));
    				}
    				else {
    					this.lowshadow(graphics2D, 100);
    				}
    			}
    			else {
    				for (int l = 0; l < this.npl; ++l) {
    					this.p[l].s(graphics2D, this.x - Medium.x, this.y - Medium.y, this.z - Medium.z, this.xz, this.xy, this.zy, 2);
    				}
    			}

    			if (inY) {
    				if (this.elec && this.m.noelec == 0) {
    					this.electrify(graphics2D);
    				}
    				if (this.fix) {
    					this.fixit(graphics2D);
    				}
    				if (this.checkpoint != 0 && this.checkpoint - 1 == this.m.checkpoint) {
    					//n4 = -1;
    				}
    				if (this.shadow) {
    					this.dist = (int)Math.sqrt((Medium.x + Medium.cx - this.x) * (Medium.x + Medium.cx - this.x) + (Medium.z - this.z) * (Medium.z - this.z) + (Medium.y + Medium.cy - this.y) * (Medium.y + Medium.cy - this.y));
    					for (int n9 = 0; n9 < 20; ++n9) {
    						if (this.stg != null) {
    							if (this.stg[n9] != 0) {
    								this.pdust(n9, graphics2D, true);
    							}
    						}
    					}
    					this.dsprk(graphics2D, true);
    				}
    				for (int n10 = 0; n10 < this.npl; ++n10) {
    					this.p[n10].av();
    				}
    				Arrays.sort(p, 0, npl);
    				for (int n17 = 0; n17 < this.npl; ++n17) {
    					this.p[n17].d(graphics2D, this, this.noline, 100);
    				}
    				if (this.shadow) {
    					if (this.stg != null)
    						for (int n18 = 0; n18 < 20; ++n18) {
    							if (this.stg[n18] != 0) {
    								this.pdust(n18, graphics2D, false);
    							}
    						}
    					this.dsprk(graphics2D, false);
    				}
    				this.dist = (int)(Math.sqrt((int)Math.sqrt((Medium.x + Medium.cx - this.x) * (Medium.x + Medium.cx - this.x) + (Medium.z - this.z) * (Medium.z - this.z) + (Medium.y + Medium.cy - this.y) * (Medium.y + Medium.cy - this.y))) * this.grounded);
    			}
    		}
    	}
    	if (this.shadow && this.dist == 0) {
    		for (int n19 = 0; n19 < 20; ++n19) {
    			if (this.stg != null)
    				if (this.stg[n19] != 0) {
    					this.stg[n19] = 0;
    				}
    		}
    		for (int n20 = 0; n20 < 100; ++n20) {
    			if (this.rtg != null)
    				if (this.rtg[n20] != 0) {
    					this.rtg[n20] = 0;
    				}
    		}
    		if (this.sprk != 0) {
    			this.sprk = 0;
    		}
    	}

    }
    
    public void lowshadow(final Graphics2D graphics2D, final float n32) {
        final int[] array = new int[4];
        final int[] array2 = new int[4];
        final int[] array3 = new int[4];
        int n2 = 1;
        float i;
        for (i = Math.abs(this.zy); i > 270; i -= 360) {}
        if (Math.abs(i) > 90) {
            n2 = -1;
        }
        array[0] = (int)(this.keyx[0] * 1.2 + this.x - Medium.x);
        array3[0] = (int)((this.keyz[0] + 30) * n2 * 1.2 + this.z - Medium.z);
        array[1] = (int)(this.keyx[1] * 1.2 + this.x - Medium.x);
        array3[1] = (int)((this.keyz[1] + 30) * n2 * 1.2 + this.z - Medium.z);
        array[2] = (int)(this.keyx[3] * 1.2 + this.x - Medium.x);
        array3[2] = (int)((this.keyz[3] - 30) * n2 * 1.2 + this.z - Medium.z);
        array[3] = (int)(this.keyx[2] * 1.2 + this.x - Medium.x);
        array3[3] = (int)((this.keyz[2] - 30) * n2 * 1.2 + this.z - Medium.z);
        Utils.rot(array, array3, this.x - Medium.x, this.z - Medium.z, this.xz, 4);
        for (int j = 0; j < 4; ++j) {
            array2[j] = (int) this.m.ground;
        }
        if (this.t.ncx != 0 || this.t.ncz != 0) {
            int ncx = (int) ((this.x - this.t.sx) / 3000);
            if (ncx > this.t.ncx) {
                ncx = this.t.ncx;
            }
            if (ncx < 0) {
                ncx = 0;
            }
            int ncz = (int) ((this.z - this.t.sz) / 3000);
            if (ncz > this.t.ncz) {
                ncz = this.t.ncz;
            }
            if (ncz < 0) {
                ncz = 0;
            }
            for (int k = this.t.sect[ncx][ncz].length - 1; k >= 0; --k) {
                final int n3 = this.t.sect[ncx][ncz][k];
                int n4 = 0;
                for (int l = 0; l < 4; ++l) {
                    if (Math.abs(this.t.zy[n3]) != 90 && Math.abs(this.t.xy[n3]) != 90 && this.t.rady[n3] != 801 && Math.abs(array[l] - (this.t.x[n3] - Medium.x)) < this.t.radx[n3] && Math.abs(array3[l] - (this.t.z[n3] - Medium.z)) < this.t.radz[n3] && !this.t.decor[n3]) {
                        ++n4;
                    }
                }
                if (n4 > 2) {
                    for (int n5 = 0; n5 < 4; ++n5) {
                        array2[n5] = (int) (this.t.y[n3] - Medium.y);
                        if (this.t.zy[n3] != 0) {
                            array2[n5] += (int)((array3[n5] - (this.t.z[n3] - Medium.z - this.t.radz[n3])) * Utils.sin(this.t.zy[n3]) / Utils.sin(90 - this.t.zy[n3]) - this.t.radz[n3] * Utils.sin(this.t.zy[n3]) / Utils.sin(90 - this.t.zy[n3]));
                        }
                        if (this.t.xy[n3] != 0) {
                            array2[n5] += (int)((array[n5] - (this.t.x[n3] - Medium.x - this.t.radx[n3])) * Utils.sin(this.t.xy[n3]) / Utils.sin(90 - this.t.xy[n3]) - this.t.radx[n3] * Utils.sin(this.t.xy[n3]) / Utils.sin(90 - this.t.xy[n3]));
                        }
                    }
                    break;
                }
            }
        }
        Utils.rot(array, array3, Medium.cx, Medium.cz, Medium.xz, 4);
        Utils.rot(array2, array3, Medium.cy, Medium.cz, Medium.zy, 4);
        boolean b2 = true;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        for (int n12 = 0; n12 < 4; ++n12) {
            array[n12] = Utils.xs(array[n12], array3[n12]);
            array2[n12] = Utils.ys(array2[n12], array3[n12]);
            if (array2[n12] < Medium.ih || array3[n12] < Medium.cz) {
                ++n8;
            }
            if (array2[n12] > Medium.h || array3[n12] < Medium.cz) {
                ++n9;
            }
            if (array[n12] < Medium.iw || array3[n12] < Medium.cz) {
                ++n10;
            }
            if (array[n12] > Medium.w || array3[n12] < Medium.cz) {
                ++n11;
            }
        }
        if (n10 == 4 || n8 == 4 || n9 == 4 || n11 == 4) {
            b2 = false;
        }
        if (b2) {
            graphics2D.setColor(Color.BLACK);
            graphics2D.setComposite(AlphaComposite.getInstance(3, 1 / 3F));
            graphics2D.fillPolygon(array, array2, 4);
            graphics2D.setComposite(AlphaComposite.getInstance(3));
        }
    }
    
	public void fixit(final Graphics2D graphics2D) {
        if (this.fcnt == 1) {
            for (int i = 0; i < this.npl; ++i) {
                this.p[i].hsb[0] = 0.57f;
                this.p[i].hsb[2] = 0.8f;
                this.p[i].hsb[1] = 0.8f;
                final Color hsbColor = Color.getHSBColor(this.p[i].hsb[0], this.p[i].hsb[1], this.p[i].hsb[2]);
                int r = (int)(hsbColor.getRed() + hsbColor.getRed() * (this.m.snap[0] / 100.0f));
                if (r > 255) {
                    r = 255;
                }
                if (r < 0) {
                    r = 0;
                }
                int g = (int)(hsbColor.getGreen() + hsbColor.getGreen() * (this.m.snap[1] / 100.0f));
                if (g > 255) {
                    g = 255;
                }
                if (g < 0) {
                    g = 0;
                }
                int b = (int)(hsbColor.getBlue() + hsbColor.getBlue() * (this.m.snap[2] / 100.0f));
                if (b > 255) {
                    b = 255;
                }
                if (b < 0) {
                    b = 0;
                }
                Color.RGBtoHSB(r, g, b, this.p[i].hsb);
                this.p[i].flx = 1;
            }
        }
        if (this.fcnt == 2) {
            for (int j = 0; j < this.npl; ++j) {
                this.p[j].flx = 1;
            }
        }
        if (this.fcnt == 4) {
            for (int k = 0; k < this.npl; ++k) {
                this.p[k].flx = 3;
            }
        }
        if ((this.fcnt == 1 || this.fcnt > 2) && this.fcnt != 9) {
            final int[] array = new int[8];
            final int[] array2 = new int[8];
            final int[] array3 = new int[4];
            for (int l = 0; l < 4; ++l) {
                array[l] = (int) (this.keyx[l] + this.x - Medium.x);
                array2[l] = (int) (this.grat + this.y - Medium.y);
                array3[l] = (int) (this.keyz[l] + this.z - Medium.z);
            }
            Utils.rot(array, array2, this.x - Medium.x, this.y - Medium.y, this.xy, 4);
            Utils.rot(array2, array3, this.y - Medium.y, this.z - Medium.y, this.zy, 4);
            Utils.rot(array, array3, this.x - Medium.x, this.z - Medium.z, this.xz, 4);
            Utils.rot(array, array3, Medium.cx, Medium.cz, Medium.xz, 4);
            Utils.rot(array2, array3, Medium.cy, Medium.cz, Medium.zy, 4);
            int abs = 0;
            int abs2 = 0;
            int py = 0;
            for (int n = 0; n < 4; ++n) {
                for (int n2 = 0; n2 < 4; ++n2) {
                    if (Math.abs(array[n] - array[n2]) > abs) {
                        abs = Math.abs(array[n] - array[n2]);
                    }
                    if (Math.abs(array2[n] - array2[n2]) > abs2) {
                        abs2 = Math.abs(array2[n] - array2[n2]);
                    }
                    if (this.py(array[n], array[n2], array2[n], array2[n2]) > py) {
                        py = this.py(array[n], array[n2], array2[n], array2[n2]);
                    }
                }
            }
            final int n3 = (int)(Math.sqrt(py) / 1.5);
            if (abs < n3) {
                abs = n3;
            }
            if (abs2 < n3) {
                abs2 = n3;
            }
            final float n4 = Medium.cx + ((this.x - Medium.x - Medium.cx) * Utils.cos(Medium.xz) - (this.z - Medium.z - Medium.cz) * Utils.sin(Medium.xz));
            final float n5 = Medium.cz + ((this.x - Medium.x - Medium.cx) * Utils.sin(Medium.xz) + (this.z - Medium.z - Medium.cz) * Utils.cos(Medium.xz));
            final float n6 = Medium.cy + ((this.y - Medium.y - Medium.cy) * Utils.cos(Medium.zy) - (n5 - Medium.cz) * Utils.sin(Medium.zy));
            final float n7 = Medium.cz + ((this.y - Medium.y - Medium.cy) * Utils.sin(Medium.zy) + (n5 - Medium.cz) * Utils.cos(Medium.zy));
            array[0] = Utils.xs((int)(n4 - abs / 0.8 - this.m.random() * (abs / 2.4)), n7);
            array2[0] = Utils.ys((int)(n6 - abs2 / 1.92 - this.m.random() * (abs2 / 5.67)), n7);
            array[1] = Utils.xs((int)(n4 - abs / 0.8 - this.m.random() * (abs / 2.4)), n7);
            array2[1] = Utils.ys((int)(n6 + abs2 / 1.92 + this.m.random() * (abs2 / 5.67)), n7);
            array[2] = Utils.xs((int)(n4 - abs / 1.92 - this.m.random() * (abs / 5.67)), n7);
            array2[2] = Utils.ys((int)(n6 + abs2 / 0.8 + this.m.random() * (abs2 / 2.4)), n7);
            array[3] = Utils.xs((int)(n4 + abs / 1.92 + this.m.random() * (abs / 5.67)), n7);
            array2[3] = Utils.ys((int)(n6 + abs2 / 0.8 + this.m.random() * (abs2 / 2.4)), n7);
            array[4] = Utils.xs((int)(n4 + abs / 0.8 + this.m.random() * (abs / 2.4)), n7);
            array2[4] = Utils.ys((int)(n6 + abs2 / 1.92 + this.m.random() * (abs2 / 5.67)), n7);
            array[5] = Utils.xs((int)(n4 + abs / 0.8 + this.m.random() * (abs / 2.4)), n7);
            array2[5] = Utils.ys((int)(n6 - abs2 / 1.92 - this.m.random() * (abs2 / 5.67)), n7);
            array[6] = Utils.xs((int)(n4 + abs / 1.92 + this.m.random() * (abs / 5.67)), n7);
            array2[6] = Utils.ys((int)(n6 - abs2 / 0.8 - this.m.random() * (abs2 / 2.4)), n7);
            array[7] = Utils.xs((int)(n4 - abs / 1.92 - this.m.random() * (abs / 5.67)), n7);
            array2[7] = Utils.ys((int)(n6 - abs2 / 0.8 - this.m.random() * (abs2 / 2.4)), n7);
            if (this.fcnt == 3) {
                Utils.rot(array, array2, Utils.xs(n4, n7), Utils.ys(n6, n7), 22, 8);
            }
            if (this.fcnt == 4) {
                Utils.rot(array, array2, Utils.xs(n4, n7), Utils.ys(n6, n7), 22, 8);
            }
            if (this.fcnt == 5) {
                Utils.rot(array, array2, Utils.xs(n4, n7), Utils.ys(n6, n7), 0, 8);
            }
            if (this.fcnt == 6) {
                Utils.rot(array, array2, Utils.xs(n4, n7), Utils.ys(n6, n7), -22, 8);
            }
            if (this.fcnt == 7) {
                Utils.rot(array, array2, Utils.xs(n4, n7), Utils.ys(n6, n7), -22, 8);
            }
            int r2 = (int)(191.0f + 191.0f * (this.m.snap[0] / 350.0f));
            if (r2 > 255) {
                r2 = 255;
            }
            if (r2 < 0) {
                r2 = 0;
            }
            int g2 = (int)(232.0f + 232.0f * (this.m.snap[1] / 350.0f));
            if (g2 > 255) {
                g2 = 255;
            }
            if (g2 < 0) {
                g2 = 0;
            }
            int b2 = (int)(255.0f + 255.0f * (this.m.snap[2] / 350.0f));
            if (b2 > 255) {
                b2 = 255;
            }
            if (b2 < 0) {
                b2 = 0;
            }
            graphics2D.setColor(new Color(r2, g2, b2));
            graphics2D.fillPolygon(array, array2, 8);
            array[0] = Utils.xs((int)(n4 - abs - this.m.random() * (abs / 4)), n7);
            array2[0] = Utils.ys((int)(n6 - abs2 / 2.4 - this.m.random() * (abs2 / 9.6)), n7);
            array[1] = Utils.xs((int)(n4 - abs - this.m.random() * (abs / 4)), n7);
            array2[1] = Utils.ys((int)(n6 + abs2 / 2.4 + this.m.random() * (abs2 / 9.6)), n7);
            array[2] = Utils.xs((int)(n4 - abs / 2.4 - this.m.random() * (abs / 9.6)), n7);
            array2[2] = Utils.ys((int)(n6 + abs2 + this.m.random() * (abs2 / 4)), n7);
            array[3] = Utils.xs((int)(n4 + abs / 2.4 + this.m.random() * (abs / 9.6)), n7);
            array2[3] = Utils.ys((int)(n6 + abs2 + this.m.random() * (abs2 / 4)), n7);
            array[4] = Utils.xs((int)(n4 + abs + this.m.random() * (abs / 4)), n7);
            array2[4] = Utils.ys((int)(n6 + abs2 / 2.4 + this.m.random() * (abs2 / 9.6)), n7);
            array[5] = Utils.xs((int)(n4 + abs + this.m.random() * (abs / 4)), n7);
            array2[5] = Utils.ys((int)(n6 - abs2 / 2.4 - this.m.random() * (abs2 / 9.6)), n7);
            array[6] = Utils.xs((int)(n4 + abs / 2.4 + this.m.random() * (abs / 9.6)), n7);
            array2[6] = Utils.ys((int)(n6 - abs2 - this.m.random() * (abs2 / 4)), n7);
            array[7] = Utils.xs((int)(n4 - abs / 2.4 - this.m.random() * (abs / 9.6)), n7);
            array2[7] = Utils.ys((int)(n6 - abs2 - this.m.random() * (abs2 / 4)), n7);
            int r3 = (int)(213.0f + 213.0f * (this.m.snap[0] / 350.0f));
            if (r3 > 255) {
                r3 = 255;
            }
            if (r3 < 0) {
                r3 = 0;
            }
            int g3 = (int)(239.0f + 239.0f * (this.m.snap[1] / 350.0f));
            if (g3 > 255) {
                g3 = 255;
            }
            if (g3 < 0) {
                g3 = 0;
            }
            int b3 = (int)(255.0f + 255.0f * (this.m.snap[2] / 350.0f));
            if (b3 > 255) {
                b3 = 255;
            }
            if (b3 < 0) {
                b3 = 0;
            }
            graphics2D.setColor(new Color(r3, g3, b3));
            graphics2D.fillPolygon(array, array2, 8);
        }
        if (this.fcnt > 7) {
            this.fcnt = 0;
            this.fix = false;
        }
        else {
            ++this.fcnt;
        }
    }
    
    public void electrify(final Graphics2D graphics2D) {
        for (int i = 0; i < 4; ++i) {
            if (this.elc[i] == 0) {
                this.edl[i] = (int)(380.0f - this.m.random() * 760.0f);
                this.edr[i] = (int)(380.0f - this.m.random() * 760.0f);
                this.elc[i] = 1;
            }
            final int n = (int)(this.edl[i] + (190.0f - this.m.random() * 380.0f));
            final int n2 = (int)(this.edr[i] + (190.0f - this.m.random() * 380.0f));
            final int n3 = (int)(this.m.random() * 126.0f);
            final int n4 = (int)(this.m.random() * 126.0f);
            final float[] array = new float[8];
            final float[] array2 = new float[8];
            final float[] array3 = new float[8];
            for (int j = 0; j < 8; ++j) {
                array3[j] = (int) (this.z - Medium.z);
            }
            array[0] = this.x - Medium.x - 504;
            array2[0] = this.y - Medium.y - this.edl[i] - 5 - (int)(this.m.random() * 5.0f);
            array[1] = this.x - Medium.x - 252 + n4;
            array2[1] = this.y - Medium.y - n - 5 - (int)(this.m.random() * 5.0f);
            array[2] = this.x - Medium.x + 252 - n3;
            array2[2] = this.y - Medium.y - n2 - 5 - (int)(this.m.random() * 5.0f);
            array[3] = this.x - Medium.x + 504;
            array2[3] = this.y - Medium.y - this.edr[i] - 5 - (int)(this.m.random() * 5.0f);
            array[4] = this.x - Medium.x + 504;
            array2[4] = this.y - Medium.y - this.edr[i] + 5 + (int)(this.m.random() * 5.0f);
            array[5] = this.x - Medium.x + 252 - n3;
            array2[5] = this.y - Medium.y - n2 + 5 + (int)(this.m.random() * 5.0f);
            array[6] = this.x - Medium.x - 252 + n4;
            array2[6] = this.y - Medium.y - n + 5 + (int)(this.m.random() * 5.0f);
            array[7] = this.x - Medium.x - 504;
            array2[7] = this.y - Medium.y - this.edl[i] + 5 + (int)(this.m.random() * 5.0f);
            if (this.roted) {
                Utils.rot(array, array3, this.x - Medium.x, this.z - Medium.z, this.xz, 8);
            }
            Utils.rot(array, array3, Medium.cx, Medium.cz, Medium.xz, 8);
            Utils.rot(array2, array3, Medium.cy, Medium.cz, Medium.zy, 8);
            boolean b = true;
            int n5 = 0;
            int n6 = 0;
            int n7 = 0;
            int n8 = 0;
            final int[] array4 = new int[8];
            final int[] array5 = new int[8];
            for (int k = 0; k < 8; ++k) {
                array4[k] = Utils.xs(array[k], array3[k]);
                array5[k] = Utils.ys(array2[k], array3[k]);
                if (array5[k] < Medium.ih || array3[k] < Medium.cz) {
                    ++n5;
                }
                if (array5[k] > Medium.h || array3[k] < Medium.cz) {
                    ++n6;
                }
                if (array4[k] < Medium.iw || array3[k] < Medium.cz) {
                    ++n7;
                }
                if (array4[k] > Medium.w || array3[k] < Medium.cz) {
                    ++n8;
                }
            }
            if (n7 == 8 || n5 == 8 || n6 == 8 || n8 == 8) {
                b = false;
            }
            if (b) {
                int n9 = (int)(160.0f + 160.0f * (this.m.snap[0] / 500.0f));
                if (n9 > 255) {
                    n9 = 255;
                }
                if (n9 < 0) {
                    n9 = 0;
                }
                int n10 = (int)(238.0f + 238.0f * (this.m.snap[1] / 500.0f));
                if (n10 > 255) {
                    n10 = 255;
                }
                if (n10 < 0) {
                    n10 = 0;
                }
                int b2 = (int)(255.0f + 255.0f * (this.m.snap[2] / 500.0f));
                if (b2 > 255) {
                    b2 = 255;
                }
                if (b2 < 0) {
                    b2 = 0;
                }
                int r = (n9 * 2 + 214 * (this.elc[i] - 1)) / (this.elc[i] + 1);
                int g = (n10 * 2 + 236 * (this.elc[i] - 1)) / (this.elc[i] + 1);
                if (this.m.trk) {
                    r = 255;
                    g = 128;
                    b2 = 0;
                }
                graphics2D.setColor(new Color(r, g, b2));
                graphics2D.fillPolygon(array4, array5, 8);
                if (array3[0] < 4000) {
                    int r2 = (int)(150.0f + 150.0f * (this.m.snap[0] / 500.0f));
                    if (r2 > 255) {
                        r2 = 255;
                    }
                    if (r2 < 0) {
                        r2 = 0;
                    }
                    int g2 = (int)(227.0f + 227.0f * (this.m.snap[1] / 500.0f));
                    if (g2 > 255) {
                        g2 = 255;
                    }
                    if (g2 < 0) {
                        g2 = 0;
                    }
                    int b3 = (int)(255.0f + 255.0f * (this.m.snap[2] / 500.0f));
                    if (b3 > 255) {
                        b3 = 255;
                    }
                    if (b3 < 0) {
                        b3 = 0;
                    }
                    graphics2D.setColor(new Color(r2, g2, b3));
                    graphics2D.drawPolygon(array4, array5, 8);
                }
            }
            if (this.elc[i] > this.m.random() * 60.0f) {
                this.elc[i] = 0;
            }
            else {
                final int[] elc = this.elc;
                final int n11 = i;
                ++elc[n11];
            }
        }
            this.xy += 11;
            if (this.xy > 360) {
                this.xy -= 360;
            }
    }
    
    public void dust(final int n, final float n2, final float n3, final float n4, final float scx2, final float scz2, final float n7, final float tilt, final boolean b) {
        boolean b2 = false;
        if (tilt > 5 && (n == 0 || n == 2)) {
            b2 = true;
        }
        if (tilt < -5 && (n == 1 || n == 3)) {
            b2 = true;
        }
        float n9 = (float)((Math.sqrt(scx2 * scx2 + scz2 * scz2) - 40.0) / 160.0);
        if (n9 > 1.0f) {
            n9 = 1.0f;
        }
        if (n9 > 0.2 && !b2) {
            ++this.ust;
            if (this.ust == 20) {
                this.ust = 0;
            }
            if (!b) {
                final float random = this.m.random();
                this.sx[this.ust] = (int)((n2 + this.x * random) / (1.0f + random));
                this.sz[this.ust] = (int)((n4 + this.z * random) / (1.0f + random));
                this.sy[this.ust] = (int)((n3 + this.y * random) / (1.0f + random));
            }
            else {
                this.sx[this.ust] = (int)((n2 + (this.x + scx2)) / 2.0f);
                this.sz[this.ust] = (int)((n4 + (this.z + scz2)) / 2.0f);
                this.sy[this.ust] = (int)n3;
            }
            if (this.sy[n] > 250) {
                this.sy[n] = 250;
            }
            this.osmag[this.ust] = n7 * n9;
            this.scx[this.ust] = scx2;
            this.scz[this.ust] = scz2;
            this.stg[this.ust] = 1;
        }
    }
    
    public void pdust(final int n, final Graphics2D graphics2D, final boolean b) {
        if (b) {
            this.sav[n] = (int)Math.sqrt((Medium.x + Medium.cx - this.sx[n]) * (Medium.x + Medium.cx - this.sx[n]) + (Medium.y + Medium.cy - this.sy[n]) * (Medium.y + Medium.cy - this.sy[n]) + (Medium.z - this.sz[n]) * (Medium.z - this.sz[n]));
        }
        if ((b && this.sav[n] > this.dist) || (!b && this.sav[n] <= this.dist)) {
            if (this.stg[n] == 1) {
                this.sbln[n] = 0.6f;
                boolean b2 = false;
                final int[] array = new int[3];
                for (int i = 0; i < 3; ++i) {
                    array[i] = (int)(255.0f + 255.0f * (this.m.snap[i] / 100.0f));
                    if (array[i] > 255) {
                        array[i] = 255;
                    }
                    if (array[i] < 0) {
                        array[i] = 0;
                    }
                }
                int ncx = (int) ((this.x - this.t.sx) / 3000);
                if (ncx > this.t.ncx) {
                    ncx = this.t.ncx;
                }
                if (ncx < 0) {
                    ncx = 0;
                }
                int ncz = (int) ((this.z - this.t.sz) / 3000);
                if (ncz > this.t.ncz) {
                    ncz = this.t.ncz;
                }
                if (ncz < 0) {
                    ncz = 0;
                }
                for (int j = 0; j < this.t.sect[ncx][ncz].length; ++j) {
                    final int n2 = this.t.sect[ncx][ncz][j];
                    if (Math.abs(this.t.zy[n2]) != 90 && Math.abs(this.t.xy[n2]) != 90 && Math.abs(this.sx[n] - this.t.x[n2]) < this.t.radx[n2] && Math.abs(this.sz[n] - this.t.z[n2]) < this.t.radz[n2]) {
                        if (this.t.skd[n2] == 0) {
                            this.sbln[n] = 0.2f;
                        }
                        if (this.t.skd[n2] == 1) {
                            this.sbln[n] = 0.4f;
                        }
                        if (this.t.skd[n2] == 2) {
                            this.sbln[n] = 0.45f;
                        }
                        for (int k = 0; k < 3; ++k) {
                            this.srgb[n][k] = (this.t.c[n2][k] + array[k]) / 2;
                        }
                        b2 = true;
                    }
                }
                if (!b2) {
                    for (int l = 0; l < 3; ++l) {
                        this.srgb[n][l] = (this.m.crgrnd[l] + array[l]) / 2;
                    }
                }
                float n3 = (float)(0.1 + this.m.random());
                if (n3 > 1.0f) {
                    n3 = 1.0f;
                }
                this.scx[n] *= (int)n3;
                this.scz[n] = (int)(this.scx[n] * n3);
                for (int n4 = 0; n4 < 8; ++n4) {
                    this.smag[n][n4] = this.osmag[n] * this.m.random() * 50.0f;
                }
                for (int n5 = 0; n5 < 8; ++n5) {
                    int n6 = n5 - 1;
                    if (n6 == -1) {
                        n6 = 7;
                    }
                    int n7 = n5 + 1;
                    if (n7 == 8) {
                        n7 = 0;
                    }
                    this.smag[n][n5] = ((this.smag[n][n6] + this.smag[n][n7]) / 2.0f + this.smag[n][n5]) / 2.0f;
                }
                this.smag[n][6] = this.smag[n][7];
            }
            final float n8 = Medium.cx + ((this.sx[n] - Medium.x - Medium.cx) * Utils.cos(Medium.xz) - (this.sz[n] - Medium.z - Medium.cz) * Utils.sin(Medium.xz));
            final float n9 = Medium.cz + ((this.sx[n] - Medium.x - Medium.cx) * Utils.sin(Medium.xz) + (this.sz[n] - Medium.z - Medium.cz) * Utils.cos(Medium.xz));
            final float n10 = Medium.cy + ((this.sy[n] - Medium.y - Medium.cy - this.smag[n][7]) * Utils.cos(Medium.zy) - (n9 - Medium.cz) * Utils.sin(Medium.zy));
            final float n11 = Medium.cz + ((this.sy[n] - Medium.y - Medium.cy - this.smag[n][7]) * Utils.sin(Medium.zy) + (n9 - Medium.cz) * Utils.cos(Medium.zy));
            final float[] sx = this.sx;
            sx[n] += this.scx[n] / (this.stg[n] + 1);
            final float[] sz = this.sz;
            sz[n] += this.scz[n] / (this.stg[n] + 1);
            final int[] array2 = new int[8];
            final int[] array3 = new int[8];
            array2[0] = Utils.xs((int)(n8 + this.smag[n][0] * 0.9238f * 1.5f), n11);
            array3[0] = Utils.ys((int)(n10 + this.smag[n][0] * 0.3826f * 1.5f), n11);
            array2[1] = Utils.xs((int)(n8 + this.smag[n][1] * 0.9238f * 1.5f), n11);
            array3[1] = Utils.ys((int)(n10 - this.smag[n][1] * 0.3826f * 1.5f), n11);
            array2[2] = Utils.xs((int)(n8 + this.smag[n][2] * 0.3826f), n11);
            array3[2] = Utils.ys((int)(n10 - this.smag[n][2] * 0.9238f), n11);
            array2[3] = Utils.xs((int)(n8 - this.smag[n][3] * 0.3826f), n11);
            array3[3] = Utils.ys((int)(n10 - this.smag[n][3] * 0.9238f), n11);
            array2[4] = Utils.xs((int)(n8 - this.smag[n][4] * 0.9238f * 1.5f), n11);
            array3[4] = Utils.ys((int)(n10 - this.smag[n][4] * 0.3826f * 1.5f), n11);
            array2[5] = Utils.xs((int)(n8 - this.smag[n][5] * 0.9238f * 1.5f), n11);
            array3[5] = Utils.ys((int)(n10 + this.smag[n][5] * 0.3826f * 1.5f), n11);
            array2[6] = Utils.xs((int)(n8 - this.smag[n][6] * 0.3826f * 1.7f), n11);
            array3[6] = Utils.ys((int)(n10 + this.smag[n][6] * 0.9238f), n11);
            array2[7] = Utils.xs((int)(n8 + this.smag[n][7] * 0.3826f * 1.7f), n11);
            array3[7] = Utils.ys((int)(n10 + this.smag[n][7] * 0.9238f), n11);
            for (int n12 = 0; n12 < 7; ++n12) {
                final float[] array4 = this.smag[n];
                final int n13 = n12;
                array4[n13] += 5.0f + this.m.random() * 15.0f;
            }
            this.smag[n][7] = this.smag[n][6];
            boolean b3 = true;
            int n14 = 0;
            int n15 = 0;
            int n16 = 0;
            int n17 = 0;
            for (int n18 = 0; n18 < 8; ++n18) {
                if (array3[n18] < Medium.ih || n11 < Medium.cz) {
                    ++n14;
                }
                if (array3[n18] > Medium.h || n11 < Medium.cz) {
                    ++n15;
                }
                if (array2[n18] < Medium.iw || n11 < Medium.cz) {
                    ++n16;
                }
                if (array2[n18] > Medium.w || n11 < Medium.cz) {
                    ++n17;
                }
            }
            if (n16 == 4 || n14 == 4 || n15 == 4 || n17 == 4) {
                b3 = false;
            }
            if (b3) {
                int r = this.srgb[n][0];
                int g = this.srgb[n][1];
                int b4 = this.srgb[n][2];
                for (int n19 = 0; n19 < 16; ++n19) {
                    if (this.sav[n] > this.m.fade[n19]) {
                        r = (r * this.m.fogd + this.m.cfade[0]) / (this.m.fogd + 1);
                        g = (g * this.m.fogd + this.m.cfade[1]) / (this.m.fogd + 1);
                        b4 = (b4 * this.m.fogd + this.m.cfade[2]) / (this.m.fogd + 1);
                    }
                }
                r = r > 255 ? 255 : r < 0 ? 0 : r;
                g = g > 255 ? 255 : g < 0 ? 0 : g;
                b4 = b4 > 255 ? 255 : b4 < 0 ? 0 : b4;
                graphics2D.setColor(new Color(r, g, b4));
                graphics2D.setComposite(AlphaComposite.getInstance(3, this.sbln[n] - this.stg[n] * (this.sbln[n] / 8.0f)));
                graphics2D.fillPolygon(array2, array3, 8);
                graphics2D.setComposite(AlphaComposite.getInstance(3, 1.0f));
            }
            if (this.stg[n] == 7) {
                this.stg[n] = 0;
            }
            else {
                final int[] stg = this.stg;
                ++stg[n];
            }
        }
    }
    
    public void sprk(final float n, final float n2, final float n3, final float rcx, final float rcy, final float rcz, final int n4) {
        if (n4 != 1) {
            this.srx = (int)(n - this.sprkat * Utils.sin(this.xz));
            this.sry = (int)(n2 - this.sprkat * Utils.cos(this.zy) * Utils.cos(this.xy));
            this.srz = (int)(n3 + this.sprkat * Utils.cos(this.xz));
            this.sprk = 1;
        }
        else {
            ++this.sprk;
            if (this.sprk == 4) {
                this.srx = (int)(this.x + rcx);
                this.sry = (int)n2;
                this.srz = (int)(this.z + rcz);
                this.sprk = 5;
            }
            else {
                this.srx = (int)n;
                this.sry = (int)n2;
                this.srz = (int)n3;
            }
        }
        if (n4 == 2) {
            this.sprk = 6;
        }
        this.rcx = rcx;
        this.rcy = rcy;
        this.rcz = rcz;
    }
    
    public void dsprk(final Graphics2D graphics2D, final boolean b) {
        if (b && this.sprk != 0) {
            int n = (int)(Math.sqrt(this.rcx * this.rcx + this.rcy * this.rcy + this.rcz * this.rcz) / 10.0);
            if (n > 5) {
                boolean b2 = false;
                if (this.dist < Math.sqrt((Medium.x + Medium.cx - this.srx) * (Medium.x + Medium.cx - this.srx) + (Medium.y + Medium.cy - this.sry) * (Medium.y + Medium.cy - this.sry) + (Medium.z - this.srz) * (Medium.z - this.srz))) {
                    b2 = true;
                }
                if (n > 33) {
                    n = 33;
                }
                int n2 = 0;
                for (int i = 0; i < 100; ++i) {
                    if (this.rtg[i] == 0) {
                        this.rtg[i] = 1;
                        this.rbef[i] = b2;
                        ++n2;
                    }
                    if (n2 == n) {
                        break;
                    }
                }
            }
        }
        if (this.rtg != null){
        for (int j = 0; j < 100; ++j) {
            if (this.rtg[j] != 0 && ((this.rbef[j] && b) || (!this.rbef[j] && !b))) {
                if (this.rtg[j] == 1) {
                    if (this.sprk < 5) {
                        this.rx[j] = this.srx + 3 - (int)(this.m.random() * 6.7);
                        this.ry[j] = this.sry + 3 - (int)(this.m.random() * 6.7);
                        this.rz[j] = this.srz + 3 - (int)(this.m.random() * 6.7);
                    }
                    else {
                        this.rx[j] = this.srx + 10 - (int)(this.m.random() * 20.0f);
                        this.ry[j] = this.sry - (int)(this.m.random() * 4.0f);
                        this.rz[j] = this.srz + 10 - (int)(this.m.random() * 20.0f);
                    }
                    final int n3 = (int)Math.sqrt(this.rcx * this.rcx + this.rcy * this.rcy + this.rcz * this.rcz);
                    final float n4 = 0.2f + 0.4f * this.m.random();
                    final float n5 = this.m.random() * this.m.random() * this.m.random();
                    float n6 = 1.0f;
                    if (this.m.random() > this.m.random()) {
                        if (this.m.random() > this.m.random()) {
                            n6 *= -1.0f;
                        }
                        this.vrx[j] = -((this.rcx + n3 * (1.0f - this.rcx / n3) * n5 * n6) * n4);
                    }
                    if (this.m.random() > this.m.random()) {
                        if (this.m.random() > this.m.random()) {
                            n6 *= -1.0f;
                        }
                        if (this.sprk == 5) {
                            n6 = 1.0f;
                        }
                        this.vry[j] = -((this.rcy + n3 * (1.0f - this.rcy / n3) * n5 * n6) * n4);
                    }
                    if (this.m.random() > this.m.random()) {
                        if (this.m.random() > this.m.random()) {
                            n6 *= -1.0f;
                        }
                        this.vrz[j] = -((this.rcz + n3 * (1.0f - this.rcz / n3) * n5 * n6) * n4);
                    }
                }
                final float[] rx = this.rx;
                final int n7 = j;
                rx[n7] += (int)this.vrx[j];
                final float[] ry = this.ry;
                final int n8 = j;
                ry[n8] += (int)this.vry[j];
                final float[] rz = this.rz;
                final int n9 = j;
                rz[n9] += (int)this.vrz[j];
                final float n10 = Medium.cx + ((this.rx[j] - Medium.x - Medium.cx) * Utils.cos(Medium.xz) - (this.rz[j] - Medium.z - Medium.cz) * Utils.sin(Medium.xz));
                final float n11 = Medium.cz + ((this.rx[j] - Medium.x - Medium.cx) * Utils.sin(Medium.xz) + (this.rz[j] - Medium.z - Medium.cz) * Utils.cos(Medium.xz));
                final float n12 = Medium.cy + ((this.ry[j] - Medium.y - Medium.cy) * Utils.cos(Medium.zy) - (n11 - Medium.cz) * Utils.sin(Medium.zy));
                final float n13 = Medium.cz + ((this.ry[j] - Medium.y - Medium.cy) * Utils.sin(Medium.zy) + (n11 - Medium.cz) * Utils.cos(Medium.zy));
                final float n14 = Medium.cx + ((this.rx[j] - Medium.x - Medium.cx + this.vrx[j]) * Utils.cos(Medium.xz) - (this.rz[j] - Medium.z - Medium.cz + this.vrz[j]) * Utils.sin(Medium.xz));
                final float n15 = Medium.cz + ((this.rx[j] - Medium.x - Medium.cx + this.vrx[j]) * Utils.sin(Medium.xz) + (this.rz[j] - Medium.z - Medium.cz + this.vrz[j]) * Utils.cos(Medium.xz));
                final float n16 = Medium.cy + ((this.ry[j] - Medium.y - Medium.cy + this.vry[j]) * Utils.cos(Medium.zy) - (n15 - Medium.cz) * Utils.sin(Medium.zy));
                final float n17 = Medium.cz + ((this.ry[j] - Medium.y - Medium.cy + this.vry[j]) * Utils.sin(Medium.zy) + (n15 - Medium.cz) * Utils.cos(Medium.zy));
                final int xs = Utils.xs(n10, n13);
                final int ys = Utils.ys(n12, n13);
                final int xs2 = Utils.xs(n14, n17);
                final int ys2 = Utils.ys(n16, n17);
                if (xs < Medium.iw && xs2 < Medium.iw) {
                    this.rtg[j] = 0;
                }
                if (xs > Medium.w && xs2 > Medium.w) {
                    this.rtg[j] = 0;
                }
                if (ys < Medium.ih && ys2 < Medium.ih) {
                    this.rtg[j] = 0;
                }
                if (ys > Medium.h && ys2 > Medium.h) {
                    this.rtg[j] = 0;
                }
                if (this.ry[j] > 250) {
                    this.rtg[j] = 0;
                }
                if (this.rtg[j] != 0) {
                    int r = 255;
                    int g = 197 - 30 * this.rtg[j];
                    int b3 = 0;
                    for (int k = 0; k < 16; ++k) {
                        if (n13 > this.m.fade[k]) {
                            r = (r * this.m.fogd + this.m.cfade[0]) / (this.m.fogd + 1);
                            g = (g * this.m.fogd + this.m.cfade[1]) / (this.m.fogd + 1);
                            b3 = (b3 * this.m.fogd + this.m.cfade[2]) / (this.m.fogd + 1);
                        }
                    }
                    r = r > 255 ? 255 : r < 0 ? 0 : r;
                    g = g > 255 ? 255 : g < 0 ? 0 : g;
                    b3 = b3 > 255 ? 255 : b3 < 0 ? 0 : b3;
                    graphics2D.setColor(new Color(r, g, b3));
                    graphics2D.drawLine(xs, ys, xs2, ys2);
                    this.vrx[j] *= 0.8f;
                    this.vry[j] *= 0.8f;
                    this.vrz[j] *= 0.8f;
                    if (this.rtg[j] == 3) {
                        this.rtg[j] = 0;
                    }
                    else {
                        final int[] rtg = this.rtg;
                        final int n18 = j;
                        ++rtg[n18];
                    }
                }
            }
        }
        }
        if (this.sprk != 0) {
            this.sprk = 0;
        }
    }
    
    public int getvalue(final String s, final String s2, final int n) {
        int n2 = 0;
        String string = "";
        for (int i = s.length() + 1; i < s2.length(); ++i) {
            final String string2 = "" + s2.charAt(i);
            if (string2.equals(",") || string2.equals(")")) {
                ++n2;
                ++i;
            }
            if (n2 == n) {
                string += s2.charAt(i);
            }
        }
        return Float.valueOf(string).intValue();
    }
    
    public float getpy(final int n, final int n2, final int n3) {
        return (n - this.x) / 10 * ((n - this.x) / 10) + (n2 - this.y) / 10 * ((n2 - this.y) / 10) + (n3 - this.z) / 10 * ((n3 - this.z) / 10);
    }
    
    public int py(final int n, final int n2, final int n3, final int n4) {
        return (n - n2) * (n - n2) + (n3 - n4) * (n3 - n4);
    }
}
