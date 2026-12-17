import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Random;

public class Medium
{
    static float focus_point;
    float ground;
    int skyline;
    int[] fade;
    int[] cldd;
    int[] clds;
    int[] osky;
    int[] csky;
    int[] ogrnd;
    int[] cgrnd;
    int[] texture;
    int[] cpol;
    int[] crgrnd;
    int[] cfade;
    int[] snap;
    int origfade;
    int fogd;
    int mgen;
    boolean lightson;
    boolean darksky;
    int lightn;
    int lilo;
    boolean lton;
    int noelec;
    boolean trk;
    boolean crs;
    static float cx;
    static float cy;
    static float cz;
    static float xz;
    static float zy;
    static float x;
    static float y;
    static float z;
    static int iw;
    static int ih;
    static int w;
    static int h;
    int nsp;
    float[] spx;
    float[] spz;
    float[] sprad;
    boolean td;
    int bcxz;
    boolean bt;
    int vxz;
    int adv;
    boolean vert;
    int lastmaf;
    int checkpoint;
    boolean lastcheck;
    float elecr;
    boolean cpflik;
    boolean nochekflk;
    int cntrn;
    boolean[] diup;
    int[] rand;
    int trn;
    int hit;
    int ptr;
    int ptcnt;
    int nrnd;
    long trx;
    long trz;
    float atrx;
    float atrz;
    int fallen;
    float fo;
    float gofo;
    int fvect;
    float[][] ogpx;
    float[][] ogpz;
    float[][] pvr;
    float[] cgpx;
    float[] cgpz;
    int[] pmx;
    float[] pcv;
    float sgpx;
    float sgpz;
    int nrw;
    int ncl;
    int noc;
    float[] clx;
    float[] clz;
    int[] cmx;
    float[][][] clax;
    float[][][] clay;
    float[][][] claz;
    int[][][][] clc;
    int nmt;
    int[] mrd;
    int[] nmv;
    float[][] mtx;
    float[][] mty;
    float[][] mtz;
    int[][][] mtc;
    int nst;
    float[] stx;
    float[] sty;
    float[] stz;
    int[][][] stc;
    boolean[] bst;
    int[] twn;
    
    public Medium() {
        Medium.focus_point = 400;
        this.ground = 250;
        this.skyline = -300;
        this.fade = new int[] { 3000, 4500, 6000, 7500, 9000, 10500, 12000, 13500, 15000, 16500, 18000, 19500, 21000, 22500, 24000, 25500 };
        this.cldd = new int[] { 210, 210, 210, 1, -1000 };
        this.clds = new int[] { 210, 210, 210 };
        this.osky = new int[] { 170, 220, 255 };
        this.csky = new int[] { 170, 220, 255 };
        this.ogrnd = new int[] { 205, 200, 200 };
        this.cgrnd = new int[] { 205, 200, 200 };
        this.texture = new int[] { 0, 0, 0, 50 };
        this.cpol = new int[] { 215, 210, 210 };
        this.crgrnd = new int[] { 205, 200, 200 };
        this.cfade = new int[] { 255, 220, 220 };
        this.snap = new int[] { 0, 0, 0 };
        this.origfade = 5000;
        this.fogd = 7;
        this.mgen = (int)(Math.random() * 100000.0);
        this.lightson = false;
        this.darksky = false;
        this.lightn = -1;
        this.lilo = 217;
        this.lton = false;
        this.noelec = 0;
        this.trk = false;
        this.crs = false;
        Medium.cx = 400;
        Medium.cy = 225;
        Medium.cz = 50;
        Medium.xz = 0;
        Medium.zy = 0;
        Medium.x = 0;
        Medium.y = 0;
        Medium.z = 0;
        Medium.iw = 0;
        Medium.ih = 0;
        Medium.w = 800;
        Medium.h = 450;
        this.nsp = 0;
        this.spx = new float[7];
        this.spz = new float[7];
        this.sprad = new float[7];
        this.td = false;
        this.bcxz = 0;
        this.bt = false;
        this.vxz = 180;
        this.adv = 500;
        this.vert = false;
        this.lastmaf = 0;
        this.checkpoint = -1;
        this.lastcheck = false;
        this.elecr = 0.0f;
        this.cpflik = false;
        this.nochekflk = false;
        this.cntrn = 0;
        this.diup = new boolean[] { false, false, false };
        this.rand = new int[] { 0, 0, 0 };
        this.trn = 0;
        this.hit = 45000;
        this.ptr = 0;
        this.ptcnt = -10;
        this.nrnd = 0;
        this.trx = 0L;
        this.trz = 0L;
        this.atrx = 0L;
        this.atrz = 0L;
        this.fallen = 0;
        this.fo = 1.0f;
        this.gofo = (float)(0.33000001311302185 + Math.random() * 1.34);
        this.fvect = 200;
        this.ogpx = null;
        this.ogpz = null;
        this.pvr = null;
        this.cgpx = null;
        this.cgpz = null;
        this.pmx = null;
        this.pcv = null;
        this.sgpx = 0;
        this.sgpz = 0;
        this.nrw = 0;
        this.ncl = 0;
        this.noc = 0;
        this.clx = null;
        this.clz = null;
        this.cmx = null;
        this.clax = null;
        this.clay = null;
        this.claz = null;
        this.clc = null;
        this.nmt = 0;
        this.mrd = null;
        this.nmv = null;
        this.mtx = null;
        this.mty = null;
        this.mtz = null;
        this.mtc = null;
        this.nst = 0;
        this.stx = null;
        this.sty = null;
        this.stz = null;
        this.stc = null;
        this.bst = null;
        this.twn = null;
    }
    
    public float random() {
        if (this.cntrn == 0) {
            for (int i = 0; i < 3; ++i) {
                this.rand[i] = (int)(10.0 * Math.random());
                if (Math.random() > Math.random()) {
                    this.diup[i] = false;
                }
                else {
                    this.diup[i] = true;
                }
            }
            this.cntrn = 20;
        }
        else {
            --this.cntrn;
        }
        for (int j = 0; j < 3; ++j) {
            if (this.diup[j]) {
                final int[] rand = this.rand;
                final int n = j;
                ++rand[n];
                if (this.rand[j] == 10) {
                    this.rand[j] = 0;
                }
            }
            else {
                final int[] rand2 = this.rand;
                final int n2 = j;
                --rand2[n2];
                if (this.rand[j] == -1) {
                    this.rand[j] = 9;
                }
            }
        }
        ++this.trn;
        if (this.trn == 3) {
            this.trn = 0;
        }
        return this.rand[this.trn] / 10.0f;
    }
    
    public void watch(final ContO contO, final float mxz) {
        if (this.td) {
            Medium.y = (contO.y - 300 - 1100.0f * this.random());
            Medium.x = contO.x + ((contO.x + 400 - contO.x) * Utils.cos(mxz) - (contO.z + 5000 - contO.z) * Utils.sin(mxz));
            Medium.z = contO.z + ((contO.x + 400 - contO.x) * Utils.sin(mxz) + (contO.z + 5000 - contO.z) * Utils.cos(mxz));
            this.td = false;
        }
        int n2 = 0;
        if (contO.x - Medium.x - Medium.cx > 0) {
            n2 = 180;
        }
        float i = (float) -(90 + n2 + Math.atan((contO.z - Medium.z) / (contO.x - Medium.x - Medium.cx)) / 0.017453292519943295);
        int n3 = 0;
        if (contO.y - Medium.y - Medium.cy < 0) {
            n3 = -180;
        }
        final float n4 = (float) (90 + n3 - Math.atan(Math.sqrt((contO.z - Medium.z) * (contO.z - Medium.z) + (contO.x - Medium.x - Medium.cx) * (contO.x - Medium.x - Medium.cx)) / (contO.y - Medium.y - Medium.cy)) / 0.017453292519943295);
        while (i < 0) {
            i += 360;
        }
        while (i > 360) {
            i -= 360;
        }
        Medium.xz = i;
        Medium.zy += (n4 - Medium.zy) / 5;
        if (Math.sqrt((contO.z - Medium.z) * (contO.z - Medium.z) + (contO.x - Medium.x - Medium.cx) * (contO.x - Medium.x - Medium.cx) + (contO.y - Medium.y - Medium.cy) * (contO.y - Medium.y - Medium.cy)) > 6000) {
            this.td = true;
        }
    }
    
    public void aroundtrack(final CheckPoints checkPoints, final int focus) {
        Medium.y = -this.hit;
        Medium.x = Medium.cx + this.trx + (17000.0f * Utils.cos(this.vxz));
        Medium.z = this.trz + (17000.0f * Utils.sin(this.vxz));
        if (this.hit > 5000) {
            if (this.hit == 45000) {
                this.fo = 1.0f;
                Medium.zy = 67;
                this.atrx = (checkPoints.x[0] - this.trx) / 116F;
                this.atrz = (checkPoints.z[0] - this.trz) / 116F;
                Medium.focus_point = focus;
            }
            if (this.hit == 20000) {
                this.fallen = 500;
                this.fo = 1.0f;
                Medium.zy = 67;
                this.atrx = (checkPoints.x[0] - this.trx) / 116F;
                this.atrz = (checkPoints.z[0] - this.trz) / 116F;
                Medium.focus_point = focus;
            }
            this.hit -= this.fallen;
            this.fallen += 7;
            this.trx += this.atrx;
            this.trz += this.atrz;
            if (this.hit < 17600) {
                Medium.zy -= 2;
            }
            if (this.fallen > 500) {
                this.fallen = 500;
            }
            if (this.hit <= 5000) {
                this.hit = 5000;
                this.fallen = 0;
            }
            this.vxz += 3;
        }
        else {
            Medium.focus_point = focus * this.fo;
            if (Math.abs(this.fo - this.gofo) > 0.005) {
                if (this.fo < this.gofo) {
                    this.fo += 0.005f;
                }
                else {
                    this.fo -= 0.005f;
                }
            }
            else {
                this.gofo = (float)(0.3499999940395355 + Math.random() * 1.3);
            }
            ++this.vxz;
            this.trx -= (this.trx - checkPoints.x[this.ptr]) / 10L;
            this.trz -= (this.trz - checkPoints.z[this.ptr]) / 10L;
            if (this.ptcnt == 7) {
                ++this.ptr;
                if (this.ptr == checkPoints.n) {
                    this.ptr = 0;
                    ++this.nrnd;
                }
                this.ptcnt = 0;
            }
            else {
                ++this.ptcnt;
            }
        }
        if (this.vxz > 360) {
            this.vxz -= 360;
        }
        Medium.xz = -this.vxz - 90;
        if (-Medium.y - Medium.cy < 0) {}
        //something
        final float n = (float) Math.sqrt(((this.trz - Medium.z + Medium.cz) * (this.trz - Medium.z + Medium.cz) + (this.trx - Medium.x - Medium.cx) * (this.trx - Medium.x - Medium.cx)));
        
        if (this.cpflik) {
            this.cpflik = false;
        }
        else {
            this.cpflik = true;
        }
    }
    
    public void around(final ContO contO, final boolean b) {
        if (!b) {
            if (!this.vert) {
                this.adv += 2;
            }
            else {
                this.adv -= 2;
            }
            if (this.adv > 900) {
                this.vert = true;
            }
            if (this.adv < -500) {
                this.vert = false;
            }
        }
        else {
            this.adv -= 14;
            if (this.adv < 617) {
                this.adv = 617;
            }
        }
        int n = 500 + this.adv;
        if (b && n < 1300) {
            n = 1300;
        }
        if (n < 1000) {
            n = 1000;
        }
        Medium.y = contO.y - this.adv;
        if (Medium.y > 10) {
            this.vert = false;
        }
        Medium.x = contO.x + ((contO.x - n - contO.x) * Utils.cos(this.vxz));
        Medium.z = contO.z + ((contO.x - n - contO.x) * Utils.sin(this.vxz));
        if (!b) {
            this.vxz += 2;
        }
        else {
            this.vxz += 4;
        }
        int n2 = 0;
        float y = Medium.y;
        if (y > 0) {
            y = 0;
        }
        if (contO.y - y - Medium.cy < 0) {
            n2 = -180;
        }
        float n3 = (float) (90 + n2 - Math.atan(Math.sqrt((contO.z - Medium.z + Medium.cz) * (contO.z - Medium.z + Medium.cz) + (contO.x - Medium.x - Medium.cx) * (contO.x - Medium.x - Medium.cx)) / (double)(contO.y - y - Medium.cy)) / 0.017453292519943295);
        Medium.xz = -this.vxz + 90;
        if (b) {
            n3 -= 15;
        }
        Medium.zy += (n3 - Medium.zy) / 10;
    }
    
    public void getaround(final ContO contO) {
        if (!this.vert) {
            this.adv += 2;
        }
        else {
            this.adv -= 2;
        }
        if (this.adv > 1700) {
            this.vert = true;
        }
        if (this.adv < -500) {
            this.vert = false;
        }
        if (contO.y - this.adv > 10) {
            this.vert = false;
        }
        int n = 500 + this.adv;
        if (n < 1000) {
            n = 1000;
        }
        final float y = contO.y - this.adv;
        final float x = contO.x + ((contO.x - n - contO.x) * Utils.cos(this.vxz));
        final float z = contO.z + ((contO.x - n - contO.x) * Utils.sin(this.vxz));
        int n2 = 0;
        if (Math.abs(y - Medium.y) > this.fvect) {
            if (Medium.y < y) {
                Medium.y += this.fvect;
            }
            else {
                Medium.y -= this.fvect;
            }
        }
        else {
            Medium.y = y;
            ++n2;
        }
        if (Math.abs(x - Medium.x) > this.fvect) {
            if (Medium.x < x) {
                Medium.x += this.fvect;
            }
            else {
                Medium.x -= this.fvect;
            }
        }
        else {
            Medium.x = x;
            ++n2;
        }
        if (Math.abs(z - Medium.z) > this.fvect) {
            if (Medium.z < z) {
                Medium.z += this.fvect;
            }
            else {
                Medium.z -= this.fvect;
            }
        }
        else {
            Medium.z = z;
            ++n2;
        }
        if (n2 == 3) {
            this.fvect = 200;
        }
        else {
            this.fvect += 2;
        }
        this.vxz += 2;
        while (this.vxz > 360) {
            this.vxz -= 360;
        }
        int i = -this.vxz + 90;
        int n3 = 0;
        if (contO.x - Medium.x - Medium.cx > 0) {
            n3 = 180;
        }
        float j = (float) -(90 + n3 + Math.atan((contO.z - Medium.z) / (contO.x - Medium.x - Medium.cx)) / 0.017453292519943295);
        float y2 = Medium.y;
        int n4 = 0;
        if (y2 > 0) {
            y2 = 0;
        }
        if (contO.y - y2 - Medium.cy < 0) {
            n4 = -180;
        }
        final float n5 = (float) Math.sqrt((contO.z - Medium.z + Medium.cz) * (contO.z - Medium.z + Medium.cz) + (contO.x - Medium.x - Medium.cx) * (contO.x - Medium.x - Medium.cx));
        float n6 = 25;
        if (n5 != 0) {
            n6 = (float) (90 + n4 - Math.atan(n5 / (contO.y - y2 - Medium.cy)) / 0.017453292519943295);
        }
        while (i < 0) {
            i += 360;
        }
        while (i > 360) {
            i -= 360;
        }
        while (j < 0) {
            j += 360;
        }
        while (j > 360) {
            j -= 360;
        }
        if ((Math.abs(i - j) < 30 || Math.abs(i - j) > 330) && n2 == 3) {
            if (Math.abs(i - Medium.xz) > 7 && Math.abs(i - Medium.xz) < 353) {
                if (Math.abs(i - Medium.xz) > 180) {
                    if (Medium.xz > i) {
                        Medium.xz += 7;
                    }
                    else {
                        Medium.xz -= 7;
                    }
                }
                else if (Medium.xz < i) {
                    Medium.xz += 7;
                }
                else {
                    Medium.xz -= 7;
                }
            }
            else {
                Medium.xz = i;
            }
        }
        else if (Math.abs(j - Medium.xz) > 6 && Math.abs(j - Medium.xz) < 354) {
            if (Math.abs(j - Medium.xz) > 180) {
                if (Medium.xz > j) {
                    Medium.xz += 3;
                }
                else {
                    Medium.xz -= 3;
                }
            }
            else if (Medium.xz < j) {
                Medium.xz += 3;
            }
            else {
                Medium.xz -= 3;
            }
        }
        else {
            Medium.xz = j;
        }
        Medium.zy += (n6 - Medium.zy) / 10;
    }
    
    public void transaround(final ContO contO, final ContO contO2, final int n) {
        final float n2 = (contO.x * (20 - n) + contO2.x * n) / 20;
        final float n3 = (contO.y * (20 - n) + contO2.y * n) / 20;
        final float n4 = (contO.z * (20 - n) + contO2.z * n) / 20;
        if (!this.vert) {
            this.adv += 2;
        }
        else {
            this.adv -= 2;
        }
        if (this.adv > 900) {
            this.vert = true;
        }
        if (this.adv < -500) {
            this.vert = false;
        }
        int n5 = 500 + this.adv;
        if (n5 < 1000) {
            n5 = 1000;
        }
        Medium.y = n3 - this.adv;
        if (Medium.y > 10) {
            this.vert = false;
        }
        Medium.x = n2 + ((n2 - n5 - n2) * Utils.cos(this.vxz));
        Medium.z = n4 + ((n2 - n5 - n2) * Utils.sin(this.vxz));
        this.vxz += 2;
        int n6 = 0;
        float y = Medium.y;
        if (y > 0) {
            y = 0;
        }
        if (n3 - y - Medium.cy < 0) {
            n6 = -180;
        }
        final float n7 = (float) (90 + n6 - Math.atan(Math.sqrt((n4 - Medium.z + Medium.cz) * (n4 - Medium.z + Medium.cz) + (n2 - Medium.x - Medium.cx) * (n2 - Medium.x - Medium.cx)) / (n3 - y - Medium.cy)) / 0.017453292519943295);
        Medium.xz = -this.vxz + 90;
        Medium.zy += (n7 - Medium.zy) / 10;
    }
    
    public void follow(final ContO contO, float n, final int n2, int view) {
        float[] dist = {500, 250, 1000};
        Medium.zy = 10;
        int n3 = 2 + Math.abs(this.bcxz) / 4;
        if (n3 > 20) {
            n3 = 20;
        }
        if (n2 != 0) {
            if (n2 == 1) {
                if (this.bcxz < 90) {
                    this.bcxz += n3;
                }
                if (this.bcxz > 90) {
                    this.bcxz = 90;
                }
            }
            if (n2 == -1) {
                if (this.bcxz > -90) {
                    this.bcxz -= n3;
                }
                if (this.bcxz < -90) {
                    this.bcxz = -90;
                }
            }
        }
        else if (Math.abs(this.bcxz) > n3) {
            if (this.bcxz > 0) {
                this.bcxz -= n3;
            }
            else {
                this.bcxz += n3;
            }
        }
        else if (this.bcxz != 0) {
            this.bcxz = 0;
        }
        n += this.bcxz;
        Medium.xz = -n;
        Medium.x = contO.x - Medium.cx + (contO.maxR + dist[view % 3]) * Utils.sin(n);
        Medium.z = contO.z - Medium.cz - (contO.maxR + dist[view % 3]) * Utils.cos(n);
        Medium.y = contO.y - Medium.cy - (contO.maxR + dist[view % 3]) * Utils.sin(20);
    }
    
    public void getfollow(final ContO contO, float cxz, final int n2) {
        Medium.zy = 10;
        int n3 = 2 + Math.abs(this.bcxz) / 4;
        if (n3 > 20) {
            n3 = 20;
        }
        if (n2 != 0) {
            if (n2 == 1) {
                if (this.bcxz < 180) {
                    this.bcxz += n3;
                }
                if (this.bcxz > 180) {
                    this.bcxz = 180;
                }
            }
            if (n2 == -1) {
                if (this.bcxz > -180) {
                    this.bcxz -= n3;
                }
                if (this.bcxz < -180) {
                    this.bcxz = -180;
                }
            }
        }
        else if (Math.abs(this.bcxz) > n3) {
            if (this.bcxz > 0) {
                this.bcxz -= n3;
            }
            else {
                this.bcxz += n3;
            }
        }
        else if (this.bcxz != 0) {
            this.bcxz = 0;
        }
        cxz += this.bcxz;
        Medium.xz = -cxz;
        final float x = contO.x - Medium.cx + (-(contO.z - 800 - contO.z) * Utils.sin(cxz));
        final float z = contO.z - Medium.cz + ((contO.z - 800 - contO.z) * Utils.cos(cxz));
        final float y = contO.y - 250 - Medium.cy;
        int n4 = 0;
        if (Math.abs(y - Medium.y) > this.fvect) {
            if (Medium.y < y) {
                Medium.y += this.fvect;
            }
            else {
                Medium.y -= this.fvect;
            }
        }
        else {
            Medium.y = y;
            ++n4;
        }
        if (Math.abs(x - Medium.x) > this.fvect) {
            if (Medium.x < x) {
                Medium.x += this.fvect;
            }
            else {
                Medium.x -= this.fvect;
            }
        }
        else {
            Medium.x = x;
            ++n4;
        }
        if (Math.abs(z - Medium.z) > this.fvect) {
            if (Medium.z < z) {
                Medium.z += this.fvect;
            }
            else {
                Medium.z -= this.fvect;
            }
        }
        else {
            Medium.z = z;
            ++n4;
        }
        if (n4 == 3) {
            this.fvect = 200;
        }
        else {
            this.fvect += 2;
        }
    }
    
    public void newpolys(final int n, final int n2, final int n3, final int n4, final Trackers trackers, final int n5) {
        final Random random = new Random((n5 + this.cgrnd[0] + this.cgrnd[1] + this.cgrnd[2]) * 1671);
        this.nrw = n2 / 1200 + 9;
        this.ncl = n4 / 1200 + 9;
        this.sgpx = n - 4800;
        this.sgpz = n3 - 4800;
        this.ogpx = null;
        this.ogpz = null;
        this.pvr = null;
        this.cgpx = null;
        this.cgpz = null;
        this.pmx = null;
        this.pcv = null;
        this.ogpx = new float[this.nrw * this.ncl][8];
        this.ogpz = new float[this.nrw * this.ncl][8];
        this.pvr = new float[this.nrw * this.ncl][8];
        this.cgpx = new float[this.nrw * this.ncl];
        this.cgpz = new float[this.nrw * this.ncl];
        this.pmx = new int[this.nrw * this.ncl];
        this.pcv = new float[this.nrw * this.ncl];
        int n6 = 0;
        int n7 = 0;
        for (int i = 0; i < this.nrw * this.ncl; ++i) {
            this.cgpx[i] = this.sgpx + n6 * 1200 + (random.nextFloat() * 1000.0F - 500.0F);
            this.cgpz[i] = this.sgpz + n7 * 1200 + (random.nextFloat() * 1000.0F - 500.0F);
            if (trackers != null) {
                for (int j = 0; j < trackers.nt; ++j) {
                    if (trackers.zy[j] == 0 && trackers.xy[j] == 0) {
                        if (trackers.radx[j] < trackers.radz[j] && Math.abs(this.cgpz[i] - trackers.z[j]) < trackers.radz[j]) {
                            while (Math.abs(this.cgpx[i] - trackers.x[j]) < trackers.radx[j]) {
                                this.cgpx[i] += (random.nextDouble() * trackers.radx[j] * 2.0 - trackers.radx[j]);
                            }
                        }
                        if (trackers.radz[j] < trackers.radx[j] && Math.abs(this.cgpx[i] - trackers.x[j]) < trackers.radx[j]) {
                            while (Math.abs(this.cgpz[i] - trackers.z[j]) < trackers.radz[j]) {
                                this.cgpz[i] += (random.nextDouble() * trackers.radz[j] * 2.0 - trackers.radz[j]);
                            }
                        }
                    }
                }
            }
            if (++n6 == this.nrw) {
                n6 = 0;
                ++n7;
            }
        }
        for (int k = 0; k < this.nrw * this.ncl; ++k) {
            final float n10 = (0.3F + 1.6F * random.nextFloat());
            this.ogpx[k][0] = 0;
            this.ogpz[k][0] = (float)((100.0 + random.nextDouble() * 760.0) * n10);
            this.ogpx[k][1] = (float)((100.0 + random.nextDouble() * 760.0) * 0.7071 * n10);
            this.ogpz[k][1] = this.ogpx[k][1];
            this.ogpx[k][2] = (float)((100.0 + random.nextDouble() * 760.0) * n10);
            this.ogpz[k][2] = 0;
            this.ogpx[k][3] = (float)((100.0 + random.nextDouble() * 760.0) * 0.7071 * n10);
            this.ogpz[k][3] = -this.ogpx[k][3];
            this.ogpx[k][4] = 0;
            this.ogpz[k][4] = -(float)((100.0 + random.nextDouble() * 760.0) * n10);
            this.ogpx[k][5] = -(float)((100.0 + random.nextDouble() * 760.0) * 0.7071 * n10);
            this.ogpz[k][5] = this.ogpx[k][5];
            this.ogpx[k][6] = -(float)((100.0 + random.nextDouble() * 760.0) * n10);
            this.ogpz[k][6] = 0;
            this.ogpx[k][7] = -(float)((100.0 + random.nextDouble() * 760.0) * 0.7071 * n10);
            this.ogpz[k][7] = -this.ogpx[k][7];
            for (int l = 0; l < 8; ++l) {
                int n11 = l - 1;
                if (n11 == -1) {
                    n11 = 7;
                }
                int n12 = l + 1;
                if (n12 == 8) {
                    n12 = 0;
                }
                this.ogpx[k][l] = ((this.ogpx[k][n11] + this.ogpx[k][n12]) / 2 + this.ogpx[k][l]) / 2;
                this.ogpz[k][l] = ((this.ogpz[k][n11] + this.ogpz[k][n12]) / 2 + this.ogpz[k][l]) / 2;
                this.pvr[k][l] = (float)(1.1 + random.nextDouble() * 0.8);
                final int n13 = (int)Math.sqrt((int)(this.ogpx[k][l] * this.ogpx[k][l] * this.pvr[k][l] * this.pvr[k][l] + this.ogpz[k][l] * this.ogpz[k][l] * this.pvr[k][l] * this.pvr[k][l]));
                if (n13 > this.pmx[k]) {
                    this.pmx[k] = n13;
                }
            }
            this.pcv[k] = (float)(0.97 + random.nextDouble() * 0.03);
            if (this.pcv[k] > 1.0f) {
                this.pcv[k] = 1.0f;
            }
            if (random.nextDouble() > random.nextDouble()) {
                this.pcv[k] = 1.0f;
            }
        }
    }
    
    public void groundpolys(final Graphics2D graphics2D) {
        int n =  (int) ((Medium.x - this.sgpx) / 1200 - 12);
        if (n < 0) {
            n = 0;
        }
        int nrw = n + 25;
        if (nrw > this.nrw) {
            nrw = this.nrw;
        }
        if (nrw < n) {
            nrw = n;
        }
        int n2 =  (int) ((Medium.z - this.sgpz) / 1200 - 12);
        if (n2 < 0) {
            n2 = 0;
        }
        int ncl = n2 + 25;
        if (ncl > this.ncl) {
            ncl = this.ncl;
        }
        if (ncl < n2) {
            ncl = n2;
        }
        final float[][] array = new float[nrw - n][ncl - n2];
        for (int i = n; i < nrw; ++i) {
            for (int j = n2; j < ncl; ++j) {
                array[i - n][j - n2] = 0;
                final int n3 = i + j * this.nrw;
                if (n3 % 2 == 0) {
                    final float n4 = Medium.cx + ((this.cgpx[n3] - Medium.x - Medium.cx) * Utils.cos(Medium.xz) - (this.cgpz[n3] - Medium.z - Medium.cz) * Utils.sin(Medium.xz));
                    final float n5 = Medium.cz + ((250 - Medium.y - Medium.cy) * Utils.sin(Medium.zy) + (Medium.cz + ((this.cgpx[n3] - Medium.x - Medium.cx) * Utils.sin(Medium.xz) + (this.cgpz[n3] - Medium.z - Medium.cz) * Utils.cos(Medium.xz)) - Medium.cz) * Utils.cos(Medium.zy));
                    if (Utils.xs(n4 + this.pmx[n3], n5) > 0 && Utils.xs(n4 - this.pmx[n3], n5) < Medium.w && n5 > -this.pmx[n3] && n5 < this.fade[2]) {
                        array[i - n][j - n2] = n5;
                        final float[] array2 = new float[8];
                        final float[] array3 = new float[8];
                        final float[] array4 = new float[8];
                        for (int k = 0; k < 8; ++k) {
                            array2[k] = (this.ogpx[n3][k] * this.pvr[n3][k] + this.cgpx[n3] - Medium.x);
                            array3[k] = (this.ogpz[n3][k] * this.pvr[n3][k] + this.cgpz[n3] - Medium.z);
                            array4[k] = this.ground;
                        }
                        Utils.rot(array2, array3, Medium.cx, Medium.cz, Medium.xz, 8);
                        Utils.rot(array4, array3, Medium.cy, Medium.cz, Medium.zy, 8);
                        final int[] array5 = new int[8];
                        final int[] array6 = new int[8];
                        int n6 = 0;
                        int n7 = 0;
                        int n8 = 0;
                        int n9 = 0;
                        boolean b = true;
                        for (int l = 0; l < 8; ++l) {
                            array5[l] = Utils.xs(array2[l], array3[l]);
                            array6[l] = Utils.ys(array4[l], array3[l]);
                            if (array6[l] < 0 || array3[l] < Medium.cz) {
                                ++n6;
                            }
                            if (array6[l] > Medium.h || array3[l] < Medium.cz) {
                                ++n7;
                            }
                            if (array5[l] < 0 || array3[l] < Medium.cz) {
                                ++n8;
                            }
                            if (array5[l] > Medium.w || array3[l] < Medium.cz) {
                                ++n9;
                            }
                        }
                        if (n8 == 8 || n6 == 8 || n7 == 8 || n9 == 8) {
                            b = false;
                        }
                        if (b) {
                            int r = (int)((this.cpol[0] * this.pcv[n3] + this.cgrnd[0]) / 2.0f);
                            int g = (int)((this.cpol[1] * this.pcv[n3] + this.cgrnd[1]) / 2.0f);
                            int b2 = (int)((this.cpol[2] * this.pcv[n3] + this.cgrnd[2]) / 2.0f);
                            if (n5 - this.pmx[n3] > this.fade[0]) {
                                r = (r * 7 + this.cfade[0]) / 8;
                                g = (g * 7 + this.cfade[1]) / 8;
                                b2 = (b2 * 7 + this.cfade[2]) / 8;
                            }
                            if (n5 - this.pmx[n3] > this.fade[1]) {
                                r = (r * 7 + this.cfade[0]) / 8;
                                g = (g * 7 + this.cfade[1]) / 8;
                                b2 = (b2 * 7 + this.cfade[2]) / 8;
                            }
                            graphics2D.setColor(new Color(r, g, b2));
                            graphics2D.fillPolygon(array5, array6, 8);
                        }
                    }
                }
            }
        }
        for (int n10 = n; n10 < nrw; ++n10) {
            for (int n11 = n2; n11 < ncl; ++n11) {
                if (array[n10 - n][n11 - n2] != 0) {
                    final int n12 = n10 + n11 * this.nrw;
                    final float[] array7 = new float[8];
                    final float[] array8 = new float[8];
                    final float[] array9 = new float[8];
                    for (int n13 = 0; n13 < 8; ++n13) {
                        array7[n13] = this.ogpx[n12][n13] + this.cgpx[n12] - Medium.x;
                        array8[n13] = this.ogpz[n12][n13] + this.cgpz[n12] - Medium.z;
                        array9[n13] = this.ground;
                    }
                    Utils.rot(array7, array8, Medium.cx, Medium.cz, Medium.xz, 8);
                    Utils.rot(array9, array8, Medium.cy, Medium.cz, Medium.zy, 8);
                    final int[] array10 = new int[8];
                    final int[] array11 = new int[8];
                    int n14 = 0;
                    int n15 = 0;
                    int n16 = 0;
                    int n17 = 0;
                    boolean b3 = true;
                    for (int n18 = 0; n18 < 8; ++n18) {
                        array10[n18] = Utils.xs(array7[n18], array8[n18]);
                        array11[n18] = Utils.ys(array9[n18], array8[n18]);
                        if (array11[n18] < 0 || array8[n18] < Medium.cz) {
                            ++n14;
                        }
                        if (array11[n18] > Medium.h || array8[n18] < Medium.cz) {
                            ++n15;
                        }
                        if (array10[n18] < 0 || array8[n18] < Medium.cz) {
                            ++n16;
                        }
                        if (array10[n18] > Medium.w || array8[n18] < Medium.cz) {
                            ++n17;
                        }
                    }
                    if (n16 == 8 || n14 == 8 || n15 == 8 || n17 == 8) {
                        b3 = false;
                    }
                    if (b3) {
                        int r2 = (int)(this.cpol[0] * this.pcv[n12]);
                        int g2 = (int)(this.cpol[1] * this.pcv[n12]);
                        int b4 = (int)(this.cpol[2] * this.pcv[n12]);
                        if (array[n10 - n][n11 - n2] - this.pmx[n12] > this.fade[0]) {
                            r2 = (r2 * 7 + this.cfade[0]) / 8;
                            g2 = (g2 * 7 + this.cfade[1]) / 8;
                            b4 = (b4 * 7 + this.cfade[2]) / 8;
                        }
                        if (array[n10 - n][n11 - n2] - this.pmx[n12] > this.fade[1]) {
                            r2 = (r2 * 7 + this.cfade[0]) / 8;
                            g2 = (g2 * 7 + this.cfade[1]) / 8;
                            b4 = (b4 * 7 + this.cfade[2]) / 8;
                        }
                        graphics2D.setColor(new Color(r2, g2, b4));
                        graphics2D.fillPolygon(array10, array11, 8);
                    }
                }
            }
        }
    }
    
	public void newclouds(int n, int n2, int n3, int n4) {
        this.clx = null;
        this.clz = null;
        this.cmx = null;
        this.clax = null;
        this.clay = null;
        this.claz = null;
        this.clc = null;
        n = n / 20 - 10000;
        n2 = n2 / 20 + 10000;
        n3 = n3 / 20 - 10000;
        n4 = n4 / 20 + 10000;
        this.noc = (n2 - n) * (n4 - n3) / 16666667;
        this.clx = new float[this.noc];
        this.clz = new float[this.noc];
        this.cmx = new int[this.noc];
        this.clax = new float[this.noc][3][12];
        this.clay = new float[this.noc][3][12];
        this.claz = new float[this.noc][3][12];
        this.clc = new int[this.noc][2][6][3];
        for (int i = 0; i < this.noc; ++i) {
            this.clx[i] = (float)(n + (n2 - n) * Math.random());
            this.clz[i] = (float)(n3 + (n4 - n3) * Math.random());
            final float n5 = (float)(0.25 + Math.random() * 1.25);
            final float n6 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][0] = (float)(n6 * 0.3826);
            this.claz[i][0][0] = (float)(n6 * 0.9238);
            this.clay[i][0][0] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n7 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][1] = (float)(n7 * 0.7071);
            this.claz[i][0][1] = (float)(n7 * 0.7071);
            this.clay[i][0][1] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n8 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][2] = (float)(n8 * 0.9238);
            this.claz[i][0][2] = (float)(n8 * 0.3826);
            this.clay[i][0][2] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n9 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][3] = (float)(n9 * 0.9238);
            this.claz[i][0][3] = -(float)(n9 * 0.3826);
            this.clay[i][0][3] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n10 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][4] = (float)(n10 * 0.7071);
            this.claz[i][0][4] = -(float)(n10 * 0.7071);
            this.clay[i][0][4] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n11 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][5] = (float)(n11 * 0.3826);
            this.claz[i][0][5] = -(float)(n11 * 0.9238);
            this.clay[i][0][5] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n12 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][6] = -(float)(n12 * 0.3826);
            this.claz[i][0][6] = -(float)(n12 * 0.9238);
            this.clay[i][0][6] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n13 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][7] = -(float)(n13 * 0.7071);
            this.claz[i][0][7] = -(float)(n13 * 0.7071);
            this.clay[i][0][7] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n14 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][8] = -(float)(n14 * 0.9238);
            this.claz[i][0][8] = -(float)(n14 * 0.3826);
            this.clay[i][0][8] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n15 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][9] = -(float)(n15 * 0.9238);
            this.claz[i][0][9] = (float)(n15 * 0.3826);
            this.clay[i][0][9] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n16 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][10] = -(float)(n16 * 0.7071);
            this.claz[i][0][10] = (float)(n16 * 0.7071);
            this.clay[i][0][10] = (float)((25.0 - Math.random() * 50.0) * n5);
            final float n17 = (float)((200.0 + Math.random() * 700.0) * n5);
            this.clax[i][0][11] = -(float)(n17 * 0.3826);
            this.claz[i][0][11] = (float)(n17 * 0.9238);
            this.clay[i][0][11] = (float)((25.0 - Math.random() * 50.0) * n5);
            for (int j = 0; j < 12; ++j) {
                int n18 = j - 1;
                if (n18 == -1) {
                    n18 = 11;
                }
                int n19 = j + 1;
                if (n19 == 12) {
                    n19 = 0;
                }
                this.clax[i][0][j] = ((this.clax[i][0][n18] + this.clax[i][0][n19]) / 2 + this.clax[i][0][j]) / 2;
                this.clay[i][0][j] = ((this.clay[i][0][n18] + this.clay[i][0][n19]) / 2 + this.clay[i][0][j]) / 2;
                this.claz[i][0][j] = ((this.claz[i][0][n18] + this.claz[i][0][n19]) / 2 + this.claz[i][0][j]) / 2;
            }
            for (int k = 0; k < 12; ++k) {
                final float n20 = (float)(1.2 + 0.6 * Math.random());
                this.clax[i][1][k] = (float)(this.clax[i][0][k] * n20);
                this.claz[i][1][k] = (float)(this.claz[i][0][k] * n20);
                this.clay[i][1][k] = (float)(this.clay[i][0][k] - 100.0 * Math.random());
                final float n21 = (float)(1.1 + 0.3 * Math.random());
                this.clax[i][2][k] = (float)(this.clax[i][1][k] * n21);
                this.claz[i][2][k] = (float)(this.claz[i][1][k] * n21);
                this.clay[i][2][k] = (float)(this.clay[i][1][k] - 240.0 * Math.random());
            }
            this.cmx[i] = 0;
            for (int l = 0; l < 12; ++l) {
                int n22 = l - 1;
                if (n22 == -1) {
                    n22 = 11;
                }
                int n23 = l + 1;
                if (n23 == 12) {
                    n23 = 0;
                }
                this.clay[i][1][l] = ((this.clay[i][1][n22] + this.clay[i][1][n23]) / 2 + this.clay[i][1][l]) / 2;
                this.clay[i][2][l] = ((this.clay[i][2][n22] + this.clay[i][2][n23]) / 2 + this.clay[i][2][l]) / 2;
                final int n24 = (int)Math.sqrt(this.clax[i][2][l] * this.clax[i][2][l] + this.claz[i][2][l] * this.claz[i][2][l]);
                if (n24 > this.cmx[i]) {
                    this.cmx[i] = n24;
                }
            }
            for (int n25 = 0; n25 < 6; ++n25) {
                final double random = Math.random();
                final double random2 = Math.random();
                for (int n26 = 0; n26 < 3; ++n26) {
                    final float n27 = this.clds[n26] * 1.05f - this.clds[n26];
                    this.clc[i][0][n25][n26] = (int)(this.clds[n26] + n27 * random);
                    if (this.clc[i][0][n25][n26] > 255) {
                        this.clc[i][0][n25][n26] = 255;
                    }
                    if (this.clc[i][0][n25][n26] < 0) {
                        this.clc[i][0][n25][n26] = 0;
                    }
                    this.clc[i][1][n25][n26] = (int)(this.clds[n26] * 1.05f + n27 * random2);
                    if (this.clc[i][1][n25][n26] > 255) {
                        this.clc[i][1][n25][n26] = 255;
                    }
                    if (this.clc[i][1][n25][n26] < 0) {
                        this.clc[i][1][n25][n26] = 0;
                    }
                }
            }
        }
    }
    
    public void drawclouds(final Graphics2D graphics2D) {
        for (int i = 0; i < this.noc; ++i) {
            final float n = Medium.cx + ((this.clx[i] - Medium.x / 20 - Medium.cx) * Utils.cos(Medium.xz) - (this.clz[i] - Medium.z / 20 - Medium.cz) * Utils.sin(Medium.xz));
            final float n2 = Medium.cz + ((this.cldd[4] - Medium.y / 20 - Medium.cy) * Utils.sin(Medium.zy) + (Medium.cz + ((this.clx[i] - Medium.x / 20 - Medium.cx) * Utils.sin(Medium.xz) + (this.clz[i] - Medium.z / 20 - Medium.cz) * Utils.cos(Medium.xz)) - Medium.cz) * Utils.cos(Medium.zy));
            final int xs = Utils.xs(n + this.cmx[i], n2);
            final int xs2 = Utils.xs(n - this.cmx[i], n2);
            if (xs > 0 && xs2 < Medium.w && n2 > -this.cmx[i] && xs - xs2 > 20) {
                final float[][] array = new float[3][12];
                final float[][] array2 = new float[3][12];
                final float[][] array3 = new float[3][12];
                final int[] array4 = new int[12];
                final int[] array5 = new int[12];
                for (int j = 0; j < 3; ++j) {
                    for (int k = 0; k < 12; ++k) {
                        array[j][k] = this.clax[i][j][k] + this.clx[i] - Medium.x / 20;
                        array3[j][k] = this.claz[i][j][k] + this.clz[i] - Medium.z / 20;
                        array2[j][k] = this.clay[i][j][k] + this.cldd[4] - Medium.y / 20;
                    }
                    Utils.rot(array[j], array3[j], Medium.cx, Medium.cz, Medium.xz, 12);
                    Utils.rot(array2[j], array3[j], Medium.cy, Medium.cz, Medium.zy, 12);
                }
                for (int l = 0; l < 12; l += 2) {
                    int n3 = 0;
                    int n4 = 0;
                    int n5 = 0;
                    int n6 = 0;
                    boolean b = true;
                    float n7 = 0;
                    float n8 = 0;
                    float n9 = 0;
                    for (int n10 = 0; n10 < 6; ++n10) {
                        int n11 = 0;
                        int n12 = 1;
                        if (n10 == 0) {
                            n11 = l;
                        }
                        if (n10 == 1) {
                            n11 = l + 1;
                            if (n11 >= 12) {
                                n11 -= 12;
                            }
                        }
                        if (n10 == 2) {
                            n11 = l + 2;
                            if (n11 >= 12) {
                                n11 -= 12;
                            }
                        }
                        if (n10 == 3) {
                            n11 = l + 2;
                            if (n11 >= 12) {
                                n11 -= 12;
                            }
                            n12 = 2;
                        }
                        if (n10 == 4) {
                            n11 = l + 1;
                            if (n11 >= 12) {
                                n11 -= 12;
                            }
                            n12 = 2;
                        }
                        if (n10 == 5) {
                            n11 = l;
                            n12 = 2;
                        }
                        array4[n10] = Utils.xs(array[n12][n11], array3[n12][n11]);
                        array5[n10] = Utils.ys(array2[n12][n11], array3[n12][n11]);
                        n8 += array[n12][n11];
                        n7 += array2[n12][n11];
                        n9 += array3[n12][n11];
                        if (array5[n10] < 0 || array3[0][n10] < Medium.cz) {
                            ++n3;
                        }
                        if (array5[n10] > Medium.h || array3[0][n10] < Medium.cz) {
                            ++n4;
                        }
                        if (array4[n10] < 0 || array3[0][n10] < Medium.cz) {
                            ++n5;
                        }
                        if (array4[n10] > Medium.w || array3[0][n10] < Medium.cz) {
                            ++n6;
                        }
                    }
                    if (n5 == 6 || n3 == 6 || n4 == 6 || n6 == 6) {
                        b = false;
                    }
                    if (b) {
                        final float n13 = n8 / 6F;
                        final float n14 = n7 / 6F;
                        final float n15 = n9 / 6F;
                        final float n16 = (float)Math.sqrt((Medium.cy - n14) * (Medium.cy - n14) + (Medium.cx - n13) * (Medium.cx - n13) + n15 * n15);
                        if (n16 < this.fade[7]) {
                            int r = this.clc[i][1][l / 2][0];
                            int g = this.clc[i][1][l / 2][1];
                            int b2 = this.clc[i][1][l / 2][2];
                            for (int n17 = 0; n17 < 16; ++n17) {
                                if (n16 > this.fade[n17]) {
                                    r = (r * this.fogd + this.cfade[0]) / (this.fogd + 1);
                                    g = (g * this.fogd + this.cfade[1]) / (this.fogd + 1);
                                    b2 = (b2 * this.fogd + this.cfade[2]) / (this.fogd + 1);
                                }
                            }
                            r = r > 255 ? 255 : r < 0 ? 0 : r;
                            g = g > 255 ? 255 : g < 0 ? 0 : g;
                            b2 = b2 > 255 ? 255 : b2 < 0 ? 0 : b2;
                            graphics2D.setColor(new Color(r, g, b2));
                            graphics2D.fillPolygon(array4, array5, 6);
                        }
                    }
                }
                for (int n18 = 0; n18 < 12; n18 += 2) {
                    int n19 = 0;
                    int n20 = 0;
                    int n21 = 0;
                    int n22 = 0;
                    boolean b3 = true;
                    float n23 = 0;
                    float n24 = 0;
                    float n25 = 0;
                    for (int n26 = 0; n26 < 6; ++n26) {
                        int n27 = 0;
                        int n28 = 0;
                        if (n26 == 0) {
                            n27 = n18;
                        }
                        if (n26 == 1) {
                            n27 = n18 + 1;
                            if (n27 >= 12) {
                                n27 -= 12;
                            }
                        }
                        if (n26 == 2) {
                            n27 = n18 + 2;
                            if (n27 >= 12) {
                                n27 -= 12;
                            }
                        }
                        if (n26 == 3) {
                            n27 = n18 + 2;
                            if (n27 >= 12) {
                                n27 -= 12;
                            }
                            n28 = 1;
                        }
                        if (n26 == 4) {
                            n27 = n18 + 1;
                            if (n27 >= 12) {
                                n27 -= 12;
                            }
                            n28 = 1;
                        }
                        if (n26 == 5) {
                            n27 = n18;
                            n28 = 1;
                        }
                        array4[n26] = Utils.xs(array[n28][n27], array3[n28][n27]);
                        array5[n26] = Utils.ys(array2[n28][n27], array3[n28][n27]);
                        n24 += array[n28][n27];
                        n23 += array2[n28][n27];
                        n25 += array3[n28][n27];
                        if (array5[n26] < 0 || array3[0][n26] < Medium.cz) {
                            ++n19;
                        }
                        if (array5[n26] > Medium.h || array3[0][n26] < Medium.cz) {
                            ++n20;
                        }
                        if (array4[n26] < 0 || array3[0][n26] < Medium.cz) {
                            ++n21;
                        }
                        if (array4[n26] > Medium.w || array3[0][n26] < Medium.cz) {
                            ++n22;
                        }
                    }
                    if (n21 == 6 || n19 == 6 || n20 == 6 || n22 == 6) {
                        b3 = false;
                    }
                    if (b3) {
                        final float n29 = n24 / 6F;
                        final float n30 = n23 / 6F;
                        final float n31 = n25 / 6F;
                        final float n32 = (float)Math.sqrt((Medium.cy - n30) * (Medium.cy - n30) + (Medium.cx - n29) * (Medium.cx - n29) + n31 * n31);
                        if (n32 < this.fade[7]) {
                            int r2 = this.clc[i][0][n18 / 2][0];
                            int g2 = this.clc[i][0][n18 / 2][1];
                            int b4 = this.clc[i][0][n18 / 2][2];
                            for (int n33 = 0; n33 < 16; ++n33) {
                                if (n32 > this.fade[n33]) {
                                    r2 = (r2 * this.fogd + this.cfade[0]) / (this.fogd + 1);
                                    g2 = (g2 * this.fogd + this.cfade[1]) / (this.fogd + 1);
                                    b4 = (b4 * this.fogd + this.cfade[2]) / (this.fogd + 1);
                                }
                            }
                            r2 = r2 > 255 ? 255 : r2 < 0 ? 0 : r2;
                            g2 = g2 > 255 ? 255 : g2 < 0 ? 0 : g2;
                            b4 = b4 > 255 ? 255 : b4 < 0 ? 0 : b4;
                            graphics2D.setColor(new Color(r2, g2, b4));
                            graphics2D.fillPolygon(array4, array5, 6);
                        }
                    }
                }
                int n34 = 0;
                int n35 = 0;
                int n36 = 0;
                int n37 = 0;
                boolean b5 = true;
                float n38 = 0;
                float n39 = 0;
                float n40 = 0;
                for (int n41 = 0; n41 < 12; ++n41) {
                    array4[n41] = Utils.xs(array[0][n41], array3[0][n41]);
                    array5[n41] = Utils.ys(array2[0][n41], array3[0][n41]);
                    n39 += array[0][n41];
                    n38 += array2[0][n41];
                    n40 += array3[0][n41];
                    if (array5[n41] < 0 || array3[0][n41] < Medium.cz) {
                        ++n34;
                    }
                    if (array5[n41] > Medium.h || array3[0][n41] < Medium.cz) {
                        ++n35;
                    }
                    if (array4[n41] < 0 || array3[0][n41] < Medium.cz) {
                        ++n36;
                    }
                    if (array4[n41] > Medium.w || array3[0][n41] < Medium.cz) {
                        ++n37;
                    }
                }
                if (n36 == 12 || n34 == 12 || n35 == 12 || n37 == 12) {
                    b5 = false;
                }
                if (b5) {
                    final float n42 = n39 / 12F;
                    final float n43 = n38 / 12F;
                    final float n44 = n40 / 12F;
                    final float n45 = (float)Math.sqrt((Medium.cy - n43) * (Medium.cy - n43) + (Medium.cx - n42) * (Medium.cx - n42) + n44 * n44);
                    if (n45 < this.fade[7]) {
                        int r3 = this.clds[0];
                        int g3 = this.clds[1];
                        int b6 = this.clds[2];
                        for (int n46 = 0; n46 < 16; ++n46) {
                            if (n45 > this.fade[n46]) {
                                r3 = (r3 * this.fogd + this.cfade[0]) / (this.fogd + 1);
                                g3 = (g3 * this.fogd + this.cfade[1]) / (this.fogd + 1);
                                b6 = (b6 * this.fogd + this.cfade[2]) / (this.fogd + 1);
                            }
                        }
                        r3 = r3 > 255 ? 255 : r3 < 0 ? 0 : r3;
                        g3 = g3 > 255 ? 255 : g3 < 0 ? 0 : g3;
                        b6 = b6 > 255 ? 255 : b6 < 0 ? 0 : b6;
                        graphics2D.setColor(new Color(r3, g3, b6));
                        graphics2D.fillPolygon(array4, array5, 12);
                    }
                }
            }
        }
    }
    
    public void newmountains(final int n, final int n2, final int n3, final int n4) {
        final Random random = new Random(this.mgen);
        this.nmt = (int)(20.0 + 10.0 * random.nextDouble());
        final int n5 = (n + n2) / 60;
        final int n6 = (n3 + n4) / 60;
        final int n7 = Math.max(n2 - n, n4 - n3) / 60;
        this.mrd = null;
        this.nmv = null;
        this.mtx = null;
        this.mty = null;
        this.mtz = null;
        this.mtc = null;
        this.mrd = new int[this.nmt];
        this.nmv = new int[this.nmt];
        this.mtx = new float[this.nmt][];
        this.mty = new float[this.nmt][];
        this.mtz = new float[this.nmt][];
        this.mtc = new int[this.nmt][][];
        final int[] array = new int[this.nmt];
        final int[] array2 = new int[this.nmt];
        for (int i = 0; i < this.nmt; ++i) {
            array[i] = (int)(10000.0 + random.nextDouble() * 10000.0);
            final int n8 = (int)(random.nextDouble() * 360.0);
            float n9;
            float n10;
            int n11;
            if (random.nextDouble() > random.nextDouble()) {
                n9 = (float)(0.2 + random.nextDouble() * 0.35);
                n10 = (float)(0.2 + random.nextDouble() * 0.35);
                this.nmv[i] = (int)(n9 * (24.0 + 16.0 * random.nextDouble()));
                n11 = (int)(85.0 + 10.0 * random.nextDouble());
            }
            else {
                n9 = (float)(0.3 + random.nextDouble() * 1.1);
                n10 = (float)(0.2 + random.nextDouble() * 0.35);
                this.nmv[i] = (int)(n9 * (12.0 + 8.0 * random.nextDouble()));
                n11 = (int)(104.0 - 10.0 * random.nextDouble());
            }
            this.mtx[i] = new float[this.nmv[i] * 2];
            this.mty[i] = new float[this.nmv[i] * 2];
            this.mtz[i] = new float[this.nmv[i] * 2];
            this.mtc[i] = new int[this.nmv[i]][3];
            for (int j = 0; j < this.nmv[i]; ++j) {
                this.mtx[i][j] = (int)((j * 500 + (random.nextDouble() * 800.0 - 400.0) - 250 * (this.nmv[i] - 1)) * n9);
                this.mtx[i][j + this.nmv[i]] = (int)((j * 500 + (random.nextDouble() * 800.0 - 400.0) - 250 * (this.nmv[i] - 1)) * n9);
                this.mtx[i][this.nmv[i]] = (int)(this.mtx[i][0] - (100.0 + random.nextDouble() * 600.0) * n9);
                this.mtx[i][this.nmv[i] * 2 - 1] = (int)(this.mtx[i][this.nmv[i] - 1] + (100.0 + random.nextDouble() * 600.0) * n9);
                if (j == 0 || j == this.nmv[i] - 1) {
                    this.mty[i][j] = (int)((-400.0 - 1200.0 * random.nextDouble()) * n10 + this.ground);
                }
                if (j == 1 || j == this.nmv[i] - 2) {
                    this.mty[i][j] = (int)((-1000.0 - 1450.0 * random.nextDouble()) * n10 + this.ground);
                }
                if (j > 1 && j < this.nmv[i] - 2) {
                    this.mty[i][j] = (int)((-1600.0 - 1700.0 * random.nextDouble()) * n10 + this.ground);
                }
                this.mty[i][j + this.nmv[i]] = this.ground - 70;
                this.mtz[i][j] = n6 + n7 + array[i];
                this.mtz[i][j + this.nmv[i]] = n6 + n7 + array[i];
                final float n12 = (float)(0.5 + random.nextDouble() * 0.5);
                this.mtc[i][j][0] = (int)(170.0f * n12 + 170.0f * n12 * (this.snap[0] / 100.0f));
                if (this.mtc[i][j][0] > 255) {
                    this.mtc[i][j][0] = 255;
                }
                if (this.mtc[i][j][0] < 0) {
                    this.mtc[i][j][0] = 0;
                }
                this.mtc[i][j][1] = (int)(n11 * n12 + 85.0f * n12 * (this.snap[1] / 100.0f));
                if (this.mtc[i][j][1] > 255) {
                    this.mtc[i][j][1] = 255;
                }
                if (this.mtc[i][j][1] < 1) {
                    this.mtc[i][j][1] = 0;
                }
                this.mtc[i][j][2] = 0;
            }
            for (int k = 1; k < this.nmv[i] - 1; ++k) {
                this.mty[i][k] = ((this.mty[i][k - 1] + this.mty[i][k + 1]) / 2 + this.mty[i][k]) / 2;
            }
            Utils.rot(this.mtx[i], this.mtz[i], n5, n6, n8, this.nmv[i] * 2);
            array2[i] = 0;
        }
        for (int l = 0; l < this.nmt; ++l) {
            for (int n13 = l + 1; n13 < this.nmt; ++n13) {
                if (array[l] < array[n13]) {
                    ++array2[l];
                }
                else {
                    ++array2[n13];
                }
            }
            this.mrd[array2[l]] = l;
        }
    }
    
    public void drawmountains(final Graphics2D graphics2D) {
        for (int i = 0; i < this.nmt; ++i) {
            final int n = this.mrd[i];
            final float n2 = Medium.cx + ((this.mtx[n][0] - Medium.x / 30 - Medium.cx) * Utils.cos(Medium.xz) - (this.mtz[n][0] - Medium.z / 30 - Medium.cz) * Utils.sin(Medium.xz));
            final float n3 = Medium.cz + ((this.mty[n][0] - Medium.y / 30 - Medium.cy) * Utils.sin(Medium.zy) + (Medium.cz + ((this.mtx[n][0] - Medium.x / 30 - Medium.cx) * Utils.sin(Medium.xz) + (this.mtz[n][0] - Medium.z / 30 - Medium.cz) * Utils.cos(Medium.xz)) - Medium.cz) * Utils.cos(Medium.zy));
            if (Utils.xs(Medium.cx + ((this.mtx[n][this.nmv[n] - 1] - Medium.x / 30 - Medium.cx) * Utils.cos(Medium.xz) - (this.mtz[n][this.nmv[n] - 1] - Medium.z / 30 - Medium.cz) * Utils.sin(Medium.xz)), Medium.cz + ((this.mty[n][this.nmv[n] - 1] - Medium.y / 30 - Medium.cy) * Utils.sin(Medium.zy) + (Medium.cz + ((this.mtx[n][this.nmv[n] - 1] - Medium.x / 30 - Medium.cx) * Utils.sin(Medium.xz) + (this.mtz[n][this.nmv[n] - 1] - Medium.z / 30 - Medium.cz) * Utils.cos(Medium.xz)) - Medium.cz) * Utils.cos(Medium.zy))) > 0 && Utils.xs(n2, n3) < Medium.w) {
                final float[] array = new float[this.nmv[n] * 2];
                final float[] array2 = new float[this.nmv[n] * 2];
                final float[] array3 = new float[this.nmv[n] * 2];
                for (int j = 0; j < this.nmv[n] * 2; ++j) {
                    array[j] = this.mtx[n][j] - Medium.x / 30;
                    array2[j] = this.mty[n][j] - Medium.y / 30;
                    array3[j] = this.mtz[n][j] - Medium.z / 30;
                }
                final float n4 = (float)Math.sqrt(array[this.nmv[n] / 4] * array[this.nmv[n] / 4] + array3[this.nmv[n] / 4] * array3[this.nmv[n] / 4]);
                Utils.rot(array, array3, Medium.cx, Medium.cz, Medium.xz, this.nmv[n] * 2);
                Utils.rot(array2, array3, Medium.cy, Medium.cz, Medium.zy, this.nmv[n] * 2);
                final int[] array4 = new int[4];
                final int[] array5 = new int[4];
                for (int k = 0; k < this.nmv[n] - 1; ++k) {
                    int n5 = 0;
                    int n6 = 0;
                    int n7 = 0;
                    int n8 = 0;
                    boolean b = true;
                    for (int l = 0; l < 4; ++l) {
                        int n9 = l + k;
                        if (l == 2) {
                            n9 = k + this.nmv[n] + 1;
                        }
                        if (l == 3) {
                            n9 = k + this.nmv[n];
                        }
                        array4[l] = Utils.xs(array[n9], array3[n9]);
                        array5[l] = Utils.ys(array2[n9], array3[n9]);
                        if (array5[l] < 0 || array3[n9] < Medium.cz) {
                            ++n5;
                        }
                        if (array5[l] > Medium.h || array3[n9] < Medium.cz) {
                            ++n6;
                        }
                        if (array4[l] < 0 || array3[n9] < Medium.cz) {
                            ++n7;
                        }
                        if (array4[l] > Medium.w || array3[n9] < Medium.cz) {
                            ++n8;
                        }
                    }
                    if (n7 == 4 || n5 == 4 || n6 == 4 || n8 == 4) {
                        b = false;
                    }
                    if (b) {
                        float n10 = n4 / 2500.0f + (8000.0f - this.fade[0]) / 1000.0f - 2.0f - (Math.abs(Medium.y) - 250.0f) / 5000.0f;
                        if (n10 > 0.0f && n10 < 10.0f) {
                            if (n10 < 3.5) {
                                n10 = 3.5f;
                            }
                            graphics2D.setColor(new Color((int)((this.mtc[n][k][0] + this.cgrnd[0] + this.csky[0] * n10 + this.cfade[0] * n10) / (2.0f + n10 * 2.0f)), (int)((this.mtc[n][k][1] + this.cgrnd[1] + this.csky[1] * n10 + this.cfade[1] * n10) / (2.0f + n10 * 2.0f)), (int)((this.mtc[n][k][2] + this.cgrnd[2] + this.csky[2] * n10 + this.cfade[2] * n10) / (2.0f + n10 * 2.0f))));
                            graphics2D.fillPolygon(array4, array5, 4);
                        }
                    }
                }
            }
        }
    }
    
    public void newstars() {
        this.stx = null;
        this.sty = null;
        this.stz = null;
        this.stc = null;
        this.bst = null;
        this.twn = null;
        this.nst = 0;
        if (this.lightson) {
            final Random random = new Random(this.mgen);
            this.nst = 4000;
            this.stx = new float[this.nst];
            this.sty = new float[this.nst];
            this.stz = new float[this.nst];
            this.stc = new int[this.nst][2][3];
            this.bst = new boolean[this.nst];
            this.twn = new int[this.nst];
            float xz;
            for (int i = 0; i < this.nst; ++i) {
            	xz = random.nextFloat();
                this.sty[i] = .1F + random.nextFloat() * .9F;
                this.stx[i] = Utils.cos(360 * xz) * (float) Math.sqrt(1 - this.sty[i] * this.sty[i]);
                this.stz[i] = Utils.sin(360 * xz) * (float) Math.sqrt(1 - this.sty[i] * this.sty[i]);
                int n = (int)(3.0 * random.nextFloat());
                if (n >= 3) {
                    n = 0;
                }
                if (n <= -1) {
                    n = 2;
                }
                int n2 = n + 1;
                if (random.nextFloat() > random.nextFloat()) {
                    n2 = n - 1;
                }
                if (n2 == 3) {
                    n2 = 0;
                }
                if (n2 == -1) {
                    n2 = 2;
                }
                for (int j = 0; j < 3; ++j) {
                    this.stc[i][0][j] = 200;
                    if (n == j) {
                        this.stc[i][0][j] += (int)(55.0 * random.nextFloat());
                    }
                    if (n2 == j) {
                        this.stc[i][0][j] += 55;
                    }
                    this.stc[i][0][j] = (this.stc[i][0][j] * 2 + this.csky[j]) / 3;
                    this.stc[i][1][j] = (this.stc[i][0][j] + this.csky[j]) / 2;
                }
                this.twn[i] = (int)(4.0 * random.nextDouble());
                if (random.nextDouble() > 0.8) {
                    this.bst[i] = true;
                }
                else {
                    this.bst[i] = false;
                }
            }
        }
    }
    
    public void drawstars(final Graphics2D graphics2D) {

    	final float[] starX = new float[this.nst];
    	final float[] starY = new float[this.nst];
    	final float[] starZ = new float[this.nst];
    	for (int i = 0; i < this.nst; ++i) {
    		starX[i] = Medium.cx - this.stx[i] * 1000F;
    		starY[i] = Medium.cy - this.sty[i] * 1000F;
    		starZ[i] = Medium.cz - this.stz[i] * 1000F;
    	}
    	Utils.rot(starX, starZ, Medium.cx, Medium.cz, Medium.xz, this.nst);
    	Utils.rot(starY, starZ, Medium.cy, Medium.cz, Medium.zy, this.nst);
    	graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        for (int i = 0; i < this.nst; ++i) {
            final int xs = Utils.xs(starX[i], starZ[i]);
            final int ys = Utils.ys(starY[i], starZ[i]);
            if (xs - 1 > Medium.iw && xs + 3 < Medium.w && ys - 1 > Medium.ih && ys + 3 < Medium.h && starZ[i] > Medium.cz) {
                if (this.twn[i] == 0) {
                    int n5 = (int)(3.0 * Math.random());
                    if (n5 >= 3) {
                        n5 = 0;
                    }
                    if (n5 <= -1) {
                        n5 = 2;
                    }
                    int n6 = n5 + 1;
                    if (Math.random() > Math.random()) {
                        n6 = n5 - 1;
                    }
                    if (n6 == 3) {
                        n6 = 0;
                    }
                    if (n6 == -1) {
                        n6 = 2;
                    }
                    for (int j = 0; j < 3; ++j) {
                        this.stc[i][0][j] = 200;
                        if (n5 == j) {
                            this.stc[i][0][j] += (int)(55.0 * Math.random());
                        }
                        if (n6 == j) {
                            this.stc[i][0][j] += 55;
                        }
                        this.stc[i][0][j] = (this.stc[i][0][j] * 2 + this.csky[j]) / 3;
                        this.stc[i][1][j] = (this.stc[i][0][j] + this.csky[j]) / 2;
                    }
                    this.twn[i] = 3;
                }
                else {
                    --this.twn[i];
                }
                int n10 = 0;
                if (this.bst[i]) {
                    n10 = 1;
                }
                graphics2D.setColor(new Color(this.stc[i][1][0], this.stc[i][1][1], this.stc[i][1][2]));
                graphics2D.fillOval(xs - 1, ys - 1, 3 + n10, 3 + n10);
                graphics2D.setColor(new Color(this.stc[i][0][0], this.stc[i][0][1], this.stc[i][0][2]));
                graphics2D.fillOval(xs, ys, 1 + n10, 1 + n10);
            }
        }
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
    }
    
    public void d(final Graphics2D graphics2D) {
        this.nsp = 0;
        if (Medium.zy > 90) {
            Medium.zy = 90;
        }
        if (Medium.zy < -90) {
            Medium.zy = -90;
        }
        if (Medium.xz > 360) {
            Medium.xz -= 360;
        }
        if (Medium.xz < 0) {
            Medium.xz += 360;
        }
        if (Medium.y > 0) {
            Medium.y = 0;
        }
        this.ground = 250 - Medium.y;
        final int[] array = new int[4];
        final int[] array2 = new int[4];
        int r = this.cgrnd[0];
        int g = this.cgrnd[1];
        int b = this.cgrnd[2];
        int n = this.crgrnd[0];
        int n2 = this.crgrnd[1];
        int n3 = this.crgrnd[2];
        int h = Medium.h;
        for (int i = 0; i < 16; ++i) {
            float n4 = this.fade[i];
            float ground = this.ground;
            if (Medium.zy != 0) {
                ground = Medium.cy + ((this.ground - Medium.cy) * Utils.cos(Medium.zy) - (this.fade[i] - Medium.cz) * Utils.sin(Medium.zy));
                n4 = Medium.cz + ((this.ground - Medium.cy) * Utils.sin(Medium.zy) + (this.fade[i] - Medium.cz) * Utils.cos(Medium.zy));
            }
            array[0] = Medium.iw;
            array2[0] = Utils.ys(ground, n4);
            if (array2[0] < Medium.ih) {
                array2[0] = Medium.ih;
            }
            if (array2[0] > Medium.h) {
                array2[0] = Medium.h;
            }
            array[1] = Medium.iw;
            array2[1] = h;
            array[2] = Medium.w;
            array2[2] = h;
            array[3] = Medium.w;
            array2[3] = array2[0];
            h = array2[0];
            if (i > 0) {
                n = (n * 7 + this.cfade[0]) / 8;
                n2 = (n2 * 7 + this.cfade[1]) / 8;
                n3 = (n3 * 7 + this.cfade[2]) / 8;
                if (i < 3) {
                    r = (r * 7 + this.cfade[0]) / 8;
                    g = (g * 7 + this.cfade[1]) / 8;
                    b = (b * 7 + this.cfade[2]) / 8;
                }
                else {
                    r = n;
                    g = n2;
                    b = n3;
                }
            }
            if (array2[0] < Medium.h && array2[1] > Medium.ih) {
                graphics2D.setColor(new Color(r, g, b));
                graphics2D.fillPolygon(array, array2, 4);
            }
        }
        if (this.lightn != -1 && this.lton) {
            if (this.lightn < 16) {
                if (this.lilo > this.lightn + 217) {
                    this.lilo -= 3;
                }
                else {
                    this.lightn = (int)(16.0f + 16.0f * this.random());
                }
            }
            else if (this.lilo < this.lightn + 217) {
                this.lilo += 7;
            }
            else {
                this.lightn = (int)(16.0f * this.random());
            }
            this.csky[0] = (int)(this.lilo + this.lilo * (this.snap[0] / 100.0f));
            if (this.csky[0] > 255) {
                this.csky[0] = 255;
            }
            if (this.csky[0] < 0) {
                this.csky[0] = 0;
            }
            this.csky[1] = (int)(this.lilo + this.lilo * (this.snap[1] / 100.0f));
            if (this.csky[1] > 255) {
                this.csky[1] = 255;
            }
            if (this.csky[1] < 0) {
                this.csky[1] = 0;
            }
            this.csky[2] = (int)(this.lilo + this.lilo * (this.snap[2] / 100.0f));
            if (this.csky[2] > 255) {
                this.csky[2] = 255;
            }
            if (this.csky[2] < 0) {
                this.csky[2] = 0;
            }
        }
        int r2 = this.csky[0];
        int g2 = this.csky[1];
        int b2 = this.csky[2];
        int r3 = r2;
        int g3 = g2;
        int b3 = b2;
        int ys = Utils.ys(Medium.cy + ((this.skyline - 700 - Medium.cy) * Utils.cos(Medium.zy) - (7000 - Medium.cz) * Utils.sin(Medium.zy)), Medium.cz + ((this.skyline - 700 - Medium.cy) * Utils.sin(Medium.zy) + (7000 - Medium.cz) * Utils.cos(Medium.zy)));
        int ih = Medium.ih;
        for (int j = 0; j < 16; ++j) {
            float n5 = this.fade[j];
            float skyline = this.skyline;
            if (Medium.zy != 0) {
                skyline = Medium.cy + ((this.skyline - Medium.cy) * Utils.cos(Medium.zy) - (this.fade[j] - Medium.cz) * Utils.sin(Medium.zy));
                n5 = Medium.cz + ((this.skyline - Medium.cy) * Utils.sin(Medium.zy) + (this.fade[j] - Medium.cz) * Utils.cos(Medium.zy));
            }
            array[0] = Medium.iw;
            array2[0] = Utils.ys(skyline, n5);
            if (array2[0] > Medium.h) {
                array2[0] = Medium.h;
            }
            if (array2[0] < Medium.ih) {
                array2[0] = Medium.ih;
            }
            array[1] = Medium.iw;
            array2[1] = ih;
            array[2] = Medium.w;
            array2[2] = ih;
            array[3] = Medium.w;
            array2[3] = array2[0];
            ih = array2[0];
            if (j > 0) {
                r2 = (r2 * 7 + this.cfade[0]) / 8;
                g2 = (g2 * 7 + this.cfade[1]) / 8;
                b2 = (b2 * 7 + this.cfade[2]) / 8;
            }
            if (array2[1] < ys) {
                r3 = r2;
                g3 = g2;
                b3 = b2;
            }
            if (array2[0] > Medium.ih && array2[1] < Medium.h) {
                graphics2D.setColor(new Color(r2, g2, b2));
                graphics2D.fillPolygon(array, array2, 4);
            }
        }
        array[0] = Medium.iw;
        array2[0] = ih;
        array[1] = Medium.iw;
        array2[1] = h;
        array[2] = Medium.w;
        array2[2] = h;
        array[3] = Medium.w;
        array2[3] = ih;
        if (array2[0] < Medium.h && array2[1] > Medium.ih) {
            float n6 = (Math.abs(Medium.y) - 250.0f) / (this.fade[0] * 2);
            if (n6 < 0.0f) {
                n6 = 0.0f;
            }
            if (n6 > 1.0f) {
                n6 = 1.0f;
            }
            graphics2D.setColor(new Color((int)((r2 * (1.0f - n6) + n * (1.0f + n6)) / 2.0f), (int)((g2 * (1.0f - n6) + n2 * (1.0f + n6)) / 2.0f), (int)((b2 * (1.0f - n6) + n3 * (1.0f + n6)) / 2.0f)));
            graphics2D.fillPolygon(array, array2, 4);
        }
            for (int k = 1; k < 20; ++k) {
                float n7 = 7000;
                float n8 = this.skyline - 700 - k * 70;
                if (Medium.zy != 0 && k != 19) {
                    n8 = Medium.cy + ((this.skyline - 700 - k * 70 - Medium.cy) * Utils.cos(Medium.zy) - (7000 - Medium.cz) * Utils.sin(Medium.zy));
                    n7 = Medium.cz + ((this.skyline - 700 - k * 70 - Medium.cy) * Utils.sin(Medium.zy) + (7000 - Medium.cz) * Utils.cos(Medium.zy));
                }
                array[0] = Medium.iw;
                if (k != 19) {
                    array2[0] = Utils.ys(n8, n7);
                    if (array2[0] > Medium.h) {
                        array2[0] = Medium.h;
                    }
                    if (array2[0] < Medium.ih) {
                        array2[0] = Medium.ih;
                    }
                }
                else {
                    array2[0] = Medium.ih;
                }
                array[1] = Medium.iw;
                array2[1] = ys;
                array[2] = Medium.w;
                array2[2] = ys;
                array[3] = Medium.w;
                array2[3] = array2[0];
                ys = array2[0];
                r3 = (int)(r3 * 0.991F);
                g3 = (int)(g3 * 0.991F);
                b3 = (int)(b3 * 0.998F);
                if (array2[1] > Medium.ih && array2[0] < Medium.h) {
                    graphics2D.setColor(new Color(r3, g3, b3));
                    graphics2D.fillPolygon(array, array2, 4);
                }
            }
            if (this.lightson) {
                this.drawstars(graphics2D);
            }
            this.drawmountains(graphics2D);
            this.drawclouds(graphics2D);
        
        this.groundpolys(graphics2D);
        if (this.noelec != 0) {
            --this.noelec;
        }
        if (this.cpflik) {
            this.cpflik = false;
        }
        else {
            this.cpflik = true;
            this.elecr = this.random() * 15.0f - 6.0f;
        }
    }
    public void addsp(final float f, final float g, final float n3) {
        if (this.nsp != 7) {
            this.spx[this.nsp] = f;
            this.spz[this.nsp] = g;
            this.sprad[this.nsp] = n3;
            ++this.nsp;
        }
    }
    
    public void setsnap(final int n, final int n2, final int n3) {
        this.snap[0] = n;
        this.snap[1] = n2;
        this.snap[2] = n3;
    }
    
    public void setsky(final int n, final int n2, final int n3) {
        this.osky[0] = n;
        this.osky[1] = n2;
        this.osky[2] = n3;
        for (int i = 0; i < 3; ++i) {
            this.clds[i] = (this.osky[i] * this.cldd[3] + this.cldd[i]) / (this.cldd[3] + 1);
            this.clds[i] += (this.clds[i] * (this.snap[i] / 100.0f));
            if (this.clds[i] > 255) {
                this.clds[i] = 255;
            }
            if (this.clds[i] < 0) {
                this.clds[i] = 0;
            }
        }
        this.csky[0] = (int)(n + n * (this.snap[0] / 100.0f));
        if (this.csky[0] > 255) {
            this.csky[0] = 255;
        }
        if (this.csky[0] < 0) {
            this.csky[0] = 0;
        }
        this.csky[1] = (int)(n2 + n2 * (this.snap[1] / 100.0f));
        if (this.csky[1] > 255) {
            this.csky[1] = 255;
        }
        if (this.csky[1] < 0) {
            this.csky[1] = 0;
        }
        this.csky[2] = (int)(n3 + n3 * (this.snap[2] / 100.0f));
        if (this.csky[2] > 255) {
            this.csky[2] = 255;
        }
        if (this.csky[2] < 0) {
            this.csky[2] = 0;
        }
        final float[] hsbvals = new float[3];
        Color.RGBtoHSB(this.csky[0], this.csky[1], this.csky[2], hsbvals);
        if (hsbvals[2] < 0.6) {
            this.darksky = true;
        }
        else {
            this.darksky = false;
        }
    }
    
    public void setcloads(final int n, final int n2, final int n3, int n4, int n5) {
        if (n4 < 0) {
            n4 = 0;
        }
        if (n4 > 10) {
            n4 = 10;
        }
        if (n5 < -1500) {
            n5 = -1500;
        }
        if (n5 > -500) {
            n5 = -500;
        }
        this.cldd[0] = n;
        this.cldd[1] = n2;
        this.cldd[2] = n3;
        this.cldd[3] = n4;
        this.cldd[4] = n5;
        for (int i = 0; i < 3; ++i) {
            this.clds[i] = (this.osky[i] * this.cldd[3] + this.cldd[i]) / (this.cldd[3] + 1);
            this.clds[i] += (this.clds[i] * (this.snap[i] / 100.0f));
            if (this.clds[i] > 255) {
                this.clds[i] = 255;
            }
            if (this.clds[i] < 0) {
                this.clds[i] = 0;
            }
        }
    }
    
    public void setgrnd(final int n, final int n2, final int n3) {
        this.ogrnd[0] = n;
        this.ogrnd[1] = n2;
        this.ogrnd[2] = n3;
        for (int i = 0; i < 3; ++i) {
            this.cpol[i] = (this.ogrnd[i] * this.texture[3] + this.texture[i]) / (1 + this.texture[3]);
            this.cpol[i] += (this.cpol[i] * (this.snap[i] / 100.0f));
            if (this.cpol[i] > 255) {
                this.cpol[i] = 255;
            }
            if (this.cpol[i] < 0) {
                this.cpol[i] = 0;
            }
        }
        this.cgrnd[0] = (int)(n + n * (this.snap[0] / 100.0f));
        if (this.cgrnd[0] > 255) {
            this.cgrnd[0] = 255;
        }
        if (this.cgrnd[0] < 0) {
            this.cgrnd[0] = 0;
        }
        this.cgrnd[1] = (int)(n2 + n2 * (this.snap[1] / 100.0f));
        if (this.cgrnd[1] > 255) {
            this.cgrnd[1] = 255;
        }
        if (this.cgrnd[1] < 0) {
            this.cgrnd[1] = 0;
        }
        this.cgrnd[2] = (int)(n3 + n3 * (this.snap[2] / 100.0f));
        if (this.cgrnd[2] > 255) {
            this.cgrnd[2] = 255;
        }
        if (this.cgrnd[2] < 0) {
            this.cgrnd[2] = 0;
        }
        for (int j = 0; j < 3; ++j) {
            this.crgrnd[j] = (int)((this.cpol[j] * 0.99 + this.cgrnd[j]) / 2.0);
        }
    }
    
    public void setexture(int n, int n2, int n3, int n4) {
        if (n4 < 20) {
            n4 = 20;
        }
        if (n4 > 60) {
            n4 = 60;
        }
        this.texture[0] = n;
        this.texture[1] = n2;
        this.texture[2] = n3;
        this.texture[3] = n4;
        n = (this.ogrnd[0] * n4 + n) / (1 + n4);
        n2 = (this.ogrnd[1] * n4 + n2) / (1 + n4);
        n3 = (this.ogrnd[2] * n4 + n3) / (1 + n4);
        this.cpol[0] = (int) (n + n * (this.snap[0] / 100.0f));
        if (this.cpol[0] > 255) {
            this.cpol[0] = 255;
        }
        if (this.cpol[0] < 0) {
            this.cpol[0] = 0;
        }
        this.cpol[1] = (int)(n2 + n2 * (this.snap[1] / 100.0f));
        if (this.cpol[1] > 255) {
            this.cpol[1] = 255;
        }
        if (this.cpol[1] < 0) {
            this.cpol[1] = 0;
        }
        this.cpol[2] = (int)(n3 + n3 * (this.snap[2] / 100.0f));
        if (this.cpol[2] > 255) {
            this.cpol[2] = 255;
        }
        if (this.cpol[2] < 0) {
            this.cpol[2] = 0;
        }
        for (int i = 0; i < 3; ++i) {
            this.crgrnd[i] = (int)((this.cpol[i] * 0.99 + this.cgrnd[i]) / 2.0);
        }
    }
    
    public void setpolys(final int n, final int n2, final int n3) {
        this.cpol[0] = (int)(n + n * (this.snap[0] / 100.0f));
        if (this.cpol[0] > 255) {
            this.cpol[0] = 255;
        }
        if (this.cpol[0] < 0) {
            this.cpol[0] = 0;
        }
        this.cpol[1] = (int)(n2 + n2 * (this.snap[1] / 100.0f));
        if (this.cpol[1] > 255) {
            this.cpol[1] = 255;
        }
        if (this.cpol[1] < 0) {
            this.cpol[1] = 0;
        }
        this.cpol[2] = (int)(n3 + n3 * (this.snap[2] / 100.0f));
        if (this.cpol[2] > 255) {
            this.cpol[2] = 255;
        }
        if (this.cpol[2] < 0) {
            this.cpol[2] = 0;
        }
        for (int i = 0; i < 3; ++i) {
            this.crgrnd[i] = (int)((this.cpol[i] * 0.99 + this.cgrnd[i]) / 2.0);
        }
    }
    
    public void setfade(final int n, final int n2, final int n3) {
        this.cfade[0] = (int)(n + n * (this.snap[0] / 100.0f));
        if (this.cfade[0] > 255) {
            this.cfade[0] = 255;
        }
        if (this.cfade[0] < 0) {
            this.cfade[0] = 0;
        }
        this.cfade[1] = (int)(n2 + n2 * (this.snap[1] / 100.0f));
        if (this.cfade[1] > 255) {
            this.cfade[1] = 255;
        }
        if (this.cfade[1] < 0) {
            this.cfade[1] = 0;
        }
        this.cfade[2] = (int)(n3 + n3 * (this.snap[2] / 100.0f));
        if (this.cfade[2] > 255) {
            this.cfade[2] = 255;
        }
        if (this.cfade[2] < 0) {
            this.cfade[2] = 0;
        }
    }
    
    public void fadfrom(int n) {
        if (n > 8000) {
            n = 8000;
        }
        int n2 = 0;
        do {
            this.fade[n2] = (int) (n * (n2 * .5F + 1));
        } while (++n2 < 16);
    }
    
    public void adjstfade(final float n) {
        if (n < 15F) {
            this.fade[0] = (int)(this.origfade - 1000F * (15F - n));
            if (this.fade[0] < 3000) {
                this.fade[0] = 3000;
            }
            this.fadfrom(this.fade[0]);
        }
        else if (this.fade[0] != this.origfade) {
            this.fade[0] += 500;
            if (this.fade[0] > this.origfade) {
                this.fade[0] = this.origfade;
            }
            this.fadfrom(this.fade[0]);
        }
    }
    
    public void rot(final float[] array4, final float[] array3, final float cy2, final float cz2, final float zy2, final int n4) {
        if (zy2 != 0) {
            for (int i = 0; i < n4; ++i) {
                final float n5 = array4[i];
                final float n6 = array3[i];
                array4[i] = cy2 + ((n5 - cy2) * Utils.cos(zy2) - (n6 - cz2) * Utils.sin(zy2));
                array3[i] = cz2 + ((n5 - cy2) * Utils.sin(zy2) + (n6 - cz2) * Utils.cos(zy2));
            }
        }
    }
    public void rot(final int[] array4, final int[] array3, final float cy2, final float cz2, final float zy2, final int n4) {
        if (zy2 != 0) {
            for (int i = 0; i < n4; ++i) {
                final int n5 = array4[i];
                final int n6 = array3[i];
                array4[i] = (int) (cy2 + ((n5 - cy2) * Utils.cos(zy2) - (n6 - cz2) * Utils.sin(zy2)));
                array3[i] = (int) (cz2 + ((n5 - cy2) * Utils.sin(zy2) + (n6 - cz2) * Utils.cos(zy2)));
            }
        }
    }

}
