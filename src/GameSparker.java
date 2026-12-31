import java.net.URI;
import java.awt.Desktop;
import java.awt.Event;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.File;
import java.awt.Component;
import java.awt.image.BufferedImage;
import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Cursor;
import java.awt.RenderingHints;
import java.util.Date;
import java.awt.Color;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.Image;
import java.awt.Graphics2D;
import java.applet.Applet;

public class GameSparker extends Applet implements Runnable
{
	final String[] carModels = { "2000tornados", "formula7", "canyenaro", "lescrab", "nimi", "maxrevenge", "leadoxide", "koolkat", "drifter", "policecops", "mustang", "king", "audir8", "masheen", "radicalone", "drmonster" };
    final static String[] trackModels = { "road", "froad", "twister2", "twister1", "turn", "offroad", "bumproad", "offturn", "nroad", "nturn", "roblend", "noblend", "rnblend", "roadend", "offroadend", "hpground", "ramp30", "cramp35", "dramp15", "dhilo15", "slide10", "takeoff", "sramp22", "offbump", "offramp", "sofframp", "halfpipe", "spikes", "rail", "thewall", "checkpoint", "fixpoint", "offcheckpoint", "sideoff", "bsideoff", "uprise", "riseroad", "sroad", "soffroad", "tside", "launchpad", "thenet", "speedramp", "offhill", "slider", "uphill", "roll1", "roll2", "roll3", "roll4", "roll5", "roll6", "opile1", "opile2", "aircheckpoint", "tree1", "tree2", "tree3", "tree4", "tree5", "tree6", "tree7", "tree8", "cac1", "cac2", "cac3" };
    
    static final float nanoMilli = .0000001F;
	Graphics2D rd;
    BufferedImage offImage = new BufferedImage(800, 450, 1);
    Thread gamer;
    Thread physics;
    boolean exwist;
    int bufferX;
    int bufferY;
    int bufferW;
    int bufferH;
    float apmult;
    float reqmult;
    Image[] chkbx;
    Control[] u;
    int mouses;
    int xm;
    int ym;
    boolean lostfcs;
    boolean moused;
    int fcscnt;
    int nob;
    int notb;
    int view;
    float mvect;
    float lmxz;
    float shaka;
    boolean applejava;
	static int actat = 350;
    
    public GameSparker() {
        this.exwist = false;
        this.bufferX = 0;
        this.bufferY = 0;
        this.bufferW = 0;
        this.bufferH = 0;
        this.apmult = 1.0f;
        this.reqmult = 0.0f;
        this.chkbx = new Image[2];
        this.u = new Control[8];
        this.mouses = 0;
        this.xm = 0;
        this.ym = 0;
        this.lostfcs = false;
        this.moused = false;
        this.fcscnt = 0;
        this.nob = 0;
        this.notb = 0;
        this.view = 0;
        this.mvect = 100;
        this.lmxz = 0;
        this.shaka = 0;
        this.applejava = false;
    }
    
    @Override
    public void run() {
        this.rd.setColor(Color.BLACK);
        this.rd.fillRect(0, 0, 800, 450);
        this.repaint();
        this.requestFocus();
        if (System.getProperty("java.vendor").toLowerCase().indexOf("apple") != -1) {
            this.applejava = true;
        }
        final Medium medium = new Medium();
        final Trackers trackers = new Trackers();
        final CheckPoints checkPoints = new CheckPoints();
        final ContO[] totalContOModels = new ContO[16 + 66]; // original cars + track pieces = 82
        final CarDefine carDefine = new CarDefine(totalContOModels, medium, trackers, this);
        final xtGraphics xt = new xtGraphics(medium, carDefine, this.rd, this);
        this.chkbx[0] = xt.getImage("data/checkbox1.gif");
        this.chkbx[1] = xt.getImage("data/checkbox2.gif");
        xt.loaddata();
        final Record record = new Record(medium);
        this.loadbase(totalContOModels, medium, trackers, xt);
        final ContO[] totalContOStorage = new ContO[8000];
        final Mad[] array3 = new Mad[8];
        for (int i = 0; i < 8; ++i) {
            array3[i] = new Mad(carDefine, medium, record, xt, i);
            this.u[i] = new Control(medium);
        }
        this.readdata(xt, carDefine, totalContOModels);
        xt.stoploading();
        this.requestFocus();
        System.gc();
        boolean startFrame = false;
        long lastTime = 0;
        int nfr = 0;
        int n7 = 0;
        int recordTimer = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        while (true) {
            final long startTime = new Date().getTime();
        	if (xt.fase == 9999) {
        		xt.settings();
        		if (this.mouses == 2) {
        	        this.mouses = 0;
        	    }
        	    if (this.mouses == 1) {
        	        this.mouses = 2;
        	    }
        	}
            if (xt.fase == 111) {
                if (this.mouses == 1) {
                    recordTimer = 800;
                }
                if (recordTimer < 800) {
                    xt.clicknow();
                    ++recordTimer;
                }
                else {
                    recordTimer = 0;
                    if (!this.exwist) {
                        xt.fase = 9;
                    }
                    this.mouses = 0;
                    this.lostfcs = false;
                }
            }
            if (xt.fase == 9) {
                if (recordTimer < 76) {
                    xt.rad(recordTimer);
                    this.catchlink();
                    if (this.mouses == 2) {
                        this.mouses = 0;
                    }
                    if (this.mouses == 1) {
                        this.mouses = 2;
                    }
                    ++recordTimer;
                }
                else {
                    recordTimer = 0;
                    xt.fase = 1000;
                    this.mouses = 0;
                    this.u[0].falseo(0);
                }
            }
            if (xt.fase == -9) { //start car select
                if (xt.loadedt) {
                    xt.mainbg();
                    this.rd.setColor(Color.BLACK);
                    this.rd.fillRect(0, 0, 800, 450);
                    this.repaint();
                    xt.strack.unload();
                    xt.strack = null;
                    xtGraphics.flexpix = null;
                    xtGraphics.fleximg = null;
                    System.gc();
                    xt.loadedt = false;
                }
                if (recordTimer < 2) {
                    xt.mainbg();
                    this.rd.setColor(Color.BLACK);
                    this.rd.fillRect(0, 0, 800, 450);
                    ++recordTimer;
                }
                else {
                    xt.inishcarselect(totalContOModels);
                    recordTimer = 0;
                    xt.fase = 7;
                    this.mvect = 50;
                    this.mouses = 0;
                }
            }
            if (xt.fase == 8) {
                xt.credits(this.u[0], this.xm, this.ym, this.mouses);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (xt.flipo <= 100) {
                    this.catchlink();
                }
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 10) { //main menu
            	
                this.mvect = 80;
                Medium.x = 0;
                Medium.y = 0;
                Medium.z = 0;
                medium.trk = false;
                medium.crs = false;
                Medium.focus_point = 400;
                Medium.scrnX = 200;
                Medium.scrnY = 300;
                xt.maini(this.u[0], totalContOModels);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 1000) {
            	checkPoints.stage = -1;
            	this.loadstage(totalContOStorage, totalContOModels, medium, trackers, checkPoints, xt, array3, record);
            	xt.fase = 10;
            }
            if (xt.fase == 102) {
                this.mvect = 100;
                if (xt.loadedt) {
                    this.rd.setColor(Color.BLACK);
                    this.rd.fillRect(0, 0, 800, 450);
                    this.repaint();
                    xt.strack.unload();
                    xt.strack = null;
                    xtGraphics.flexpix = null;
                    xtGraphics.fleximg = null;
                    System.gc();
                    xt.loadedt = false;
                }
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 11) {
                xt.inst(this.u[0]);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == -5) {
                this.mvect = 100;
                xt.finish(checkPoints, totalContOModels, this.u[0], this.xm, this.ym, this.moused);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 7) { //car select
                xt.carselect(this.u[0], totalContOModels, array3[0], this.xm, this.ym, this.moused);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 6) {
                xt.musicomp(checkPoints.stage, this.u[0]);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 5) {
                this.mvect = 100;
                xt.loadmusic(checkPoints.stage, checkPoints.trackname, checkPoints.trackvol);
            }
            if (xt.fase == 4) {
                xt.cantgo(this.u[0]);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == 3) {
                this.rd.setColor(Color.BLACK);
                this.rd.fillRect(0, 0, 800, 450);
                this.repaint();
                xt.inishstageselect(checkPoints);
            }
            if (xt.fase == 2) {
                this.mvect = 100;
                xt.loadingstage(checkPoints.stage);
                checkPoints.nfix = 0;
                checkPoints.notb = false;
                this.loadstage(totalContOStorage, totalContOModels, medium, trackers, checkPoints, xt, array3, record);
                this.u[0].falseo(0);
                this.mvect = 20;
            }
            if (xt.fase == 1) { //stage select
            	xt.trackbg(true);
                if (checkPoints.stage != -3) {
                    medium.aroundtrack(checkPoints, 400);
                    if (medium.hit == 5000 && this.mvect < 40) {
                        ++this.mvect;
                    }
                    int n12 = 0;
                    final int[] array4 = new int[this.notb];
                    for (int j = xt.nplayers; j < this.notb; ++j) {
                        if (totalContOStorage[j].dist != 0) {
                            array4[n12] = j;
                            ++n12;
                        }
                        else {
                            totalContOStorage[j].d(this.rd);
                        }
                    }
                    final int[] array5 = new int[n12];
                    for (int k = 0; k < n12; ++k) {
                        array5[k] = 0;
                    }
                    for (int l = 0; l < n12; ++l) {
                        for (int n13 = l + 1; n13 < n12; ++n13) {
                            if (totalContOStorage[array4[l]].dist != totalContOStorage[array4[n13]].dist) {
                                if (totalContOStorage[array4[l]].dist < totalContOStorage[array4[n13]].dist) {
                                    final int[] array6 = array5;
                                    final int n14 = l;
                                    ++array6[n14];
                                }
                                else {
                                    final int[] array7 = array5;
                                    final int n15 = n13;
                                    ++array7[n15];
                                }
                            }
                            else if (n13 > l) {
                                final int[] array8 = array5;
                                final int n16 = l;
                                ++array8[n16];
                            }
                            else {
                                final int[] array9 = array5;
                                final int n17 = n13;
                                ++array9[n17];
                            }
                        }
                    }
                    for (int n18 = 0; n18 < n12; ++n18) {
                        for (int n19 = 0; n19 < n12; ++n19) {
                            if (array5[n19] == n18) {
                                totalContOStorage[array4[n19]].d(this.rd);
                            }
                        }
                    }
                }
                    xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
                xt.stageselect(checkPoints, this.u[0], this.xm, this.ym, this.moused);
            }
            if (xt.fase == 0) { // ingame
                for (int n33 = 0; n33 < xt.nplayers; ++n33) {
                    if (array3[n33].newcar) {
                        final float xz = totalContOStorage[n33].xz;
                        final float xy = totalContOStorage[n33].xy;
                        final float zy = totalContOStorage[n33].zy;
                        totalContOStorage[n33] = new ContO(totalContOModels[array3[n33].cn], totalContOStorage[n33].x, totalContOStorage[n33].y, totalContOStorage[n33].z, 0);
                        totalContOStorage[n33].xz = xz;
                        totalContOStorage[n33].xy = xy;
                        totalContOStorage[n33].zy = zy;
                        array3[n33].newcar = false;
                    }
                }
                medium.d(this.rd);
                int n34 = 0;
                final int[] array16 = new int[this.nob];
                for (int n35 = 0; n35 < this.nob; ++n35) {
                    if (totalContOStorage[n35].dist != 0) {
                        array16[n34] = n35;
                        ++n34;
                    }
                    else {
                        totalContOStorage[n35].d(this.rd);
                    }
                }
                final int[] array17 = new int[n34];
                final int[] array18 = new int[n34];
                for (int n36 = 0; n36 < n34; ++n36) {
                    array17[n36] = 0;
                }
                for (int n37 = 0; n37 < n34; ++n37) {
                    for (int n38 = n37 + 1; n38 < n34; ++n38) {
                        if (totalContOStorage[array16[n37]].dist < totalContOStorage[array16[n38]].dist) {
                            final int[] array19 = array17;
                            final int n39 = n37;
                            ++array19[n39];
                        }
                        else {
                            final int[] array20 = array17;
                            final int n40 = n38;
                            ++array20[n40];
                        }
                    }
                    array18[array17[n37]] = n37;
                }
                for (int n41 = 0; n41 < n34; ++n41) {
                    totalContOStorage[array16[array18[n41]]].d(this.rd);
                }
                //xt.pauseimage(this.offImage);
                if (xt.starcnt == 0) {
                	
                    for (int n44 = 0; n44 < xt.nplayers; ++n44) {
                        array3[n44].drive(this.u[n44], totalContOStorage[n44], trackers, checkPoints);
                    }
                	for (int n46 = 1; n46 < xt.nplayers; ++n46) {
                        this.u[n46].preform(array3[n46], totalContOStorage[n46], checkPoints, trackers);
                    }
                    checkPoints.checkstat(array3, totalContOStorage, record, xt.nplayers, xt.im);
                    for (int n42 = 0; n42 < xt.nplayers; ++n42) {
                        for (int n43 = 0; n43 < xt.nplayers; ++n43) {
                            if (n43 != n42) {
                                array3[n42].colide(totalContOStorage[n42], array3[n43], totalContOStorage[n43]);
                            }
                        }
                    }
                    for (int n45 = 0; n45 < xt.nplayers; ++n45) {
                        record.rec(totalContOStorage[n45], n45, array3[n45].squash, array3[n45].lastcolido, array3[n45].cntdest, 0);
                    }
                }
                else {
                    if (xt.starcnt == 130) {
                        medium.adv = 1900;
                        Medium.zy = 40;
                        medium.vxz = 70;
                        this.rd.setColor(Color.WHITE);
                        this.rd.fillRect(0, 0, 800, 450);
                    }
                    if (xt.starcnt != 0) {
                        final xtGraphics xtGraphics2 = xt;
                        --xtGraphics2.starcnt;
                    }
                }
                if (xt.starcnt < 38) {
                    if (this.view >= 0 && this.view <= 2) {
                        medium.follow(totalContOStorage[0], array3[0].cxz, this.u[0].lookback, this.view);
                        if (array3[0].outshakedam > 0) {
                            this.shaka = array3[0].outshakedam / 20;
                            if (this.shaka > 25) {
                                this.shaka = 25;
                            }
                        }
                        this.mvect = 65 + Math.abs(this.lmxz - Medium.xz) / 5 * 100;
                        if (this.mvect > 90) {
                            this.mvect = 90;
                        }
                        this.lmxz = Medium.xz;
                    }
                    if (this.view == 3) {
                        medium.around(totalContOStorage[0], false);
                        this.mvect = 80;
                    }
                    if (this.view == 4) {
                        medium.watch(totalContOStorage[0], array3[0].mxz);
                        this.mvect = 65 + Math.abs(this.lmxz - Medium.xz) / 5 * 100;
                        if (this.mvect > 90) {
                            this.mvect = 90;
                        }
                        this.lmxz = Medium.xz;
                    }
                    xt.stat(array3[0], totalContOStorage[0], checkPoints, this.u[0], false);
                }
                else {
                    medium.around(totalContOStorage[0], true);
                    this.mvect = 80;
                    if (this.u[0].enter || this.u[0].handb) {
                        xt.starcnt = 38;
                        this.u[0].enter = false;
                        this.u[0].handb = false;
                    }
                    if (xt.starcnt == 38) {
                        this.mouses = 0;
                        medium.vert = false;
                        medium.adv = 900;
                        medium.vxz = 180;
                        checkPoints.checkstat(array3, totalContOStorage, record, xt.nplayers, xt.im);
                        medium.follow(totalContOStorage[0], array3[0].cxz, 0, view);
                        xt.stat(array3[0], totalContOStorage[0], checkPoints, this.u[0], true);
                    }
                }
            }
            if (xt.fase == -1) {
                if (n7 == 0) {
                    for (int n67 = 0; n67 < xt.nplayers; ++n67) {
                        record.ocar[n67] = new ContO(totalContOStorage[n67], 0, 0, 0, 0);
                        totalContOStorage[n67] = new ContO(record.car[0][n67], 0, 0, 0, 0);
                    }
                }
                medium.d(this.rd);
                int n68 = 0;
                final int[] array26 = new int[this.nob];
                for (int n69 = 0; n69 < this.nob; ++n69) {
                    if (totalContOStorage[n69].dist != 0) {
                        array26[n68] = n69;
                        ++n68;
                    }
                    else {
                        totalContOStorage[n69].d(this.rd);
                    }
                }
                final int[] array27 = new int[n68];
                for (int n70 = 0; n70 < n68; ++n70) {
                    array27[n70] = 0;
                }
                for (int n71 = 0; n71 < n68; ++n71) {
                    for (int n72 = n71 + 1; n72 < n68; ++n72) {
                        if (totalContOStorage[array26[n71]].dist != totalContOStorage[array26[n72]].dist) {
                            if (totalContOStorage[array26[n71]].dist < totalContOStorage[array26[n72]].dist) {
                                final int[] array28 = array27;
                                final int n73 = n71;
                                ++array28[n73];
                            }
                            else {
                                final int[] array29 = array27;
                                final int n74 = n72;
                                ++array29[n74];
                            }
                        }
                        else if (n72 > n71) {
                            final int[] array30 = array27;
                            final int n75 = n71;
                            ++array30[n75];
                        }
                        else {
                            final int[] array31 = array27;
                            final int n76 = n72;
                            ++array31[n76];
                        }
                    }
                }
                for (int n77 = 0; n77 < n68; ++n77) {
                    for (int n78 = 0; n78 < n68; ++n78) {
                        if (array27[n78] == n77) {
                            totalContOStorage[array26[n78]].d(this.rd);
                        }
                    }
                }
                if (this.u[0].enter || this.u[0].handb || this.mouses == 1) {
                    n7 = 299;
                    this.u[0].enter = false;
                    this.u[0].handb = false;
                    this.mouses = 0;
                }
                for (int n79 = 0; n79 < xt.nplayers; ++n79) {
                    if (record.fix[n79] == n7) {
                        if (totalContOStorage[n79].dist == 0) {
                            totalContOStorage[n79].fcnt = 8;
                        }
                        else {
                            totalContOStorage[n79].fix = true;
                        }
                    }
                    if (totalContOStorage[n79].fcnt == 7 || totalContOStorage[n79].fcnt == 8) {
                        totalContOStorage[n79] = new ContO(totalContOModels[array3[n79].cn], 0, 0, 0, 0);
                        record.cntdest[n79] = 0;
                    }
                    if (n7 == 299) {
                        totalContOStorage[n79] = new ContO(record.ocar[n79], 0, 0, 0, 0);
                    }
                    record.play(totalContOStorage[n79], array3[n79], n79, n7);
                }
                if (++n7 == 300) {
                    n7 = 0;
                    xt.fase = -6;
                }
                else {
                    xt.replyn();
                }
                medium.around(totalContOStorage[0], false);
            }
            if (xt.fase == -2) {
                this.u[0].falseo(3);
                if (record.hcaught && record.wasted == 0 && record.whenwasted != 229 && (checkPoints.stage == 1 || checkPoints.stage == 2) && xt.looped != 0) {
                    record.hcaught = false;
                }
                if (record.hcaught) {
                    this.rd.setColor(Color.BLACK);
                    this.rd.fillRect(0, 0, 800, 450);
                    this.repaint();
                }
                if (record.hcaught) {
                    if (medium.random() > 0.45) {
                        medium.vert = false;
                    }
                    else {
                        medium.vert = true;
                    }
                    medium.adv = (int)(900.0f * medium.random());
                    medium.vxz = (int)(360.0f * medium.random());
                    n7 = 0;
                    xt.fase = -3;
                    recordTimer = 0;
                    n9 = 0;
                }
                else {
                    n7 = -2;
                    xt.fase = -4;
                }
            }
            if (xt.fase == -3) {
                if (n7 == 0) {
                    if (record.wasted == 0) {
                        if (record.whenwasted == 229) {
                            n10 = 67;
                            final Medium medium2 = medium;
                            medium2.vxz += 90;
                        }
                        else {
                            n10 = (int)(medium.random() * 4.0f);
                            if (n10 == 1 || n10 == 3) {
                                n10 = 69;
                            }
                            if (n10 == 2 || n10 == 4) {
                                n10 = 30;
                            }
                        }
                    }
                    else if (record.closefinish != 0 && n9 != 0) {
                        final Medium medium3 = medium;
                        medium3.vxz += 90;
                    }
                    for (int n80 = 0; n80 < xt.nplayers; ++n80) {
                        totalContOStorage[n80] = new ContO(record.starcar[n80], 0, 0, 0, 0);
                    }
                }
                medium.d(this.rd);
                int n81 = 0;
                final int[] array32 = new int[200];
                for (int n82 = 0; n82 < this.nob; ++n82) {
                    if (totalContOStorage[n82].dist != 0) {
                        array32[n81] = n82;
                        ++n81;
                    }
                    else {
                        totalContOStorage[n82].d(this.rd);
                    }
                }
                final int[] array33 = new int[n81];
                for (int n83 = 0; n83 < n81; ++n83) {
                    array33[n83] = 0;
                }
                for (int n84 = 0; n84 < n81; ++n84) {
                    for (int n85 = n84 + 1; n85 < n81; ++n85) {
                        if (totalContOStorage[array32[n84]].dist != totalContOStorage[array32[n85]].dist) {
                            if (totalContOStorage[array32[n84]].dist < totalContOStorage[array32[n85]].dist) {
                                final int[] array34 = array33;
                                final int n86 = n84;
                                ++array34[n86];
                            }
                            else {
                                final int[] array35 = array33;
                                final int n87 = n85;
                                ++array35[n87];
                            }
                        }
                        else if (n85 > n84) {
                            final int[] array36 = array33;
                            final int n88 = n84;
                            ++array36[n88];
                        }
                        else {
                            final int[] array37 = array33;
                            final int n89 = n85;
                            ++array37[n89];
                        }
                    }
                }
                for (int n90 = 0; n90 < n81; ++n90) {
                    for (int n91 = 0; n91 < n81; ++n91) {
                        if (array33[n91] == n90) {
                            totalContOStorage[array32[n91]].d(this.rd);
                        }
                    }
                }
                for (int n92 = 0; n92 < xt.nplayers; ++n92) {
                    if (record.hfix[n92] == n7) {
                        if (totalContOStorage[n92].dist == 0) {
                            totalContOStorage[n92].fcnt = 8;
                        }
                        else {
                            totalContOStorage[n92].fix = true;
                        }
                    }
                    if (totalContOStorage[n92].fcnt == 7 || totalContOStorage[n92].fcnt == 8) {
                        totalContOStorage[n92] = new ContO(totalContOModels[array3[n92].cn], 0, 0, 0, 0);
                        record.cntdest[n92] = 0;
                    }
                    record.playh(totalContOStorage[n92], array3[n92], n92, n7, xt.im);
                }
                if (n9 == 2 && n7 == 299) {
                    this.u[0].enter = true;
                }
                if (this.u[0].enter || this.u[0].handb) {
                    xt.fase = -4;
                    this.u[0].enter = false;
                    this.u[0].handb = false;
                    n7 = -7;
                }
                else {
                    xt.levelhigh(record.wasted, record.whenwasted, record.closefinish, n7, checkPoints.stage);
                    if (n7 == 0 || n7 == 1 || n7 == 2) {
                        this.rd.setColor(Color.BLACK);
                        this.rd.fillRect(0, 0, 800, 450);
                    }
                    if (record.wasted != xt.im) {
                        if (record.closefinish == 0) {
                            if (recordTimer == 9 || recordTimer == 11) {
                                this.rd.setColor(Color.WHITE);
                                this.rd.fillRect(0, 0, 800, 450);
                            }
                            if (recordTimer == 0) {
                                medium.around(totalContOStorage[xt.im], false);
                            }
                            if (recordTimer > 0 && recordTimer < 20) {
                                medium.transaround(totalContOStorage[xt.im], totalContOStorage[record.wasted], recordTimer);
                            }
                            if (recordTimer == 20) {
                                medium.around(totalContOStorage[record.wasted], false);
                            }
                            if (n7 > record.whenwasted && recordTimer != 20) {
                                ++recordTimer;
                            }
                            if ((recordTimer == 0 || recordTimer == 20) && ++n7 == 300) {
                                n7 = 0;
                                recordTimer = 0;
                                ++n9;
                            }
                        }
                        else if (record.closefinish == 1) {
                            if (recordTimer == 0) {
                                medium.around(totalContOStorage[xt.im], false);
                            }
                            if (recordTimer > 0 && recordTimer < 20) {
                                medium.transaround(totalContOStorage[xt.im], totalContOStorage[record.wasted], recordTimer);
                            }
                            if (recordTimer == 20) {
                                medium.around(totalContOStorage[record.wasted], false);
                            }
                            if (recordTimer > 20 && recordTimer < 40) {
                                medium.transaround(totalContOStorage[record.wasted], totalContOStorage[xt.im], recordTimer - 20);
                            }
                            if (recordTimer == 40) {
                                medium.around(totalContOStorage[xt.im], false);
                            }
                            if (recordTimer > 40 && recordTimer < 60) {
                                medium.transaround(totalContOStorage[xt.im], totalContOStorage[record.wasted], recordTimer - 40);
                            }
                            if (recordTimer == 60) {
                                medium.around(totalContOStorage[record.wasted], false);
                            }
                            if (n7 > 160 && recordTimer < 20) {
                                ++recordTimer;
                            }
                            if (n7 > 230 && recordTimer < 40) {
                                ++recordTimer;
                            }
                            if (n7 > 280 && recordTimer < 60) {
                                ++recordTimer;
                            }
                            if ((recordTimer == 0 || recordTimer == 20 || recordTimer == 40 || recordTimer == 60) && ++n7 == 300) {
                                n7 = 0;
                                recordTimer = 0;
                                ++n9;
                            }
                        }
                        else {
                            if (recordTimer == 0) {
                                medium.around(totalContOStorage[xt.im], false);
                            }
                            if (recordTimer > 0 && recordTimer < 20) {
                                medium.transaround(totalContOStorage[xt.im], totalContOStorage[record.wasted], recordTimer);
                            }
                            if (recordTimer == 20) {
                                medium.around(totalContOStorage[record.wasted], false);
                            }
                            if (recordTimer > 20 && recordTimer < 40) {
                                medium.transaround(totalContOStorage[record.wasted], totalContOStorage[xt.im], recordTimer - 20);
                            }
                            if (recordTimer == 40) {
                                medium.around(totalContOStorage[xt.im], false);
                            }
                            if (recordTimer > 40 && recordTimer < 60) {
                                medium.transaround(totalContOStorage[xt.im], totalContOStorage[record.wasted], recordTimer - 40);
                            }
                            if (recordTimer == 60) {
                                medium.around(totalContOStorage[record.wasted], false);
                            }
                            if (recordTimer > 60 && recordTimer < 80) {
                                medium.transaround(totalContOStorage[record.wasted], totalContOStorage[xt.im], recordTimer - 60);
                            }
                            if (recordTimer == 80) {
                                medium.around(totalContOStorage[xt.im], false);
                            }
                            if (n7 > 90 && recordTimer < 20) {
                                ++recordTimer;
                            }
                            if (n7 > 160 && recordTimer < 40) {
                                ++recordTimer;
                            }
                            if (n7 > 230 && recordTimer < 60) {
                                ++recordTimer;
                            }
                            if (n7 > 280 && recordTimer < 80) {
                                ++recordTimer;
                            }
                            if ((recordTimer == 0 || recordTimer == 20 || recordTimer == 40 || recordTimer == 60 || recordTimer == 80) && ++n7 == 300) {
                                n7 = 0;
                                recordTimer = 0;
                                ++n9;
                            }
                        }
                    }
                    else {
                        if (n10 == 67 && (recordTimer == 3 || recordTimer == 31 || recordTimer == 66)) {
                            this.rd.setColor(Color.WHITE);
                            this.rd.fillRect(0, 0, 800, 450);
                        }
                        if (n10 == 69 && (recordTimer == 3 || recordTimer == 5 || recordTimer == 31 || recordTimer == 33 || recordTimer == 66 || recordTimer == 68)) {
                            this.rd.setColor(Color.WHITE);
                            this.rd.fillRect(0, 0, 800, 450);
                        }
                        if (n10 == 30 && recordTimer >= 1 && recordTimer < 30) {
                            if (recordTimer % (int)(2.0f + medium.random() * 3.0f) == 0 && n11 == 0) {
                                this.rd.setColor(Color.WHITE);
                                this.rd.fillRect(0, 0, 800, 450);
                                n11 = 1;
                            }
                            else {
                                n11 = 0;
                            }
                        }
                        if (n7 > record.whenwasted && recordTimer != n10) {
                            ++recordTimer;
                        }
                        medium.around(totalContOStorage[xt.im], false);
                        if ((recordTimer == 0 || recordTimer == n10) && ++n7 == 300) {
                            n7 = 0;
                            recordTimer = 0;
                            ++n9;
                        }
                    }
                }
            }
            if (xt.fase == -4) {
                if (n7 == 0) {
                    xt.sendwin(checkPoints);
                    if (xt.winner && checkPoints.stage != 32 && checkPoints.stage == xt.stagbeat) {
                    	xt.stagbeat++;
                        this.savedata(xt.sc[0], carDefine.names[xt.sc[0]], xt.stagbeat);
                    	xt.stagbeat--;
                    }
                }
                if (n7 <= 0) {
                    this.rd.drawImage(xt.madness, 289, 30, null);
                    this.rd.drawImage(xt.dude[0], 135, 10, null);
                }
                if (n7 >= 0) {
                    if (xt.winner)
                    	xt.fleximage(this.offImage, n7);
                    else
                    	xt.fleximage2(this.offImage, n7);
                }
                if (++n7 == 7) {
                    xt.fase = -5;
                }
            }
            if (xt.fase == -6) {
                this.repaint();
                xt.pauseimage(this.offImage);
                xt.fase = -7;
                this.mouses = 0;
            }
            if (xt.fase == -7) {
                xt.pausedgame(checkPoints.stage, this.u[0], record);
                xt.ctachm(this.xm, this.ym, this.mouses, this.u[0]);
                if (this.mouses == 2) {
                    this.mouses = 0;
                }
                if (this.mouses == 1) {
                    this.mouses = 2;
                }
            }
            if (xt.fase == -8) {
                xt.cantreply();
                if (++n7 == 150 || this.u[0].enter || this.u[0].handb || this.mouses == 1) {
                    xt.fase = -7;
                    this.mouses = 0;
                    this.u[0].enter = false;
                    this.u[0].handb = false;
                }
            }
            if (this.lostfcs) {
            	if (xt.fase == 0) {
                    this.u[0].enter = true;
                }
                else {
                    xt.nofocus();
                }
                if (this.mouses == 1 || this.mouses == 2) {
                    this.lostfcs = false;
                }
            }
            try {
                rd.setColor(medium.lightson ? Color.WHITE : Color.BLACK);
            	rd.drawString("Fase " + xt.fase, 200, 225);
            	rd.drawString("FlipO " + xt.flipo, 200, 240);
            	rd.drawString("Old Fase " + xt.oldfase, 200, 270);
            	rd.drawString("Frame Time " + actat, 200, 300);
            } catch (Exception e) {}
            
            this.repaint();
                xt.playsounds(array3[xt.im], this.u[0], checkPoints.stage);
            final long endTime = new Date().getTime();
            boolean isGaming = (xt.fase == 0 || xt.fase == -1 || xt.fase == -3);
            if (isGaming && !startFrame) {
            	startFrame = !startFrame;
            	actat = 350;
            } else if (!isGaming && startFrame) {
            	startFrame = !startFrame;
            	actat = 350;
            }
            	if (nfr == 10) {
            		if (endTime - lastTime < (isGaming ? 400 : 400)) {
            			actat++;
            		}
            		else {
            			actat--;
            			if (actat < 5) {
            				actat = 5;
            			}
            		}
            		if (xt.starcnt == 0 && isGaming) medium.adjstfade(actat);
            		lastTime = startTime;
            		nfr = 0;
            	}
            	else {
            		++nfr;
            	}
            if (this.exwist) {
                System.gc();
                if (Madness.endadv == 2) {
                    Madness.advopen();
                }
                if (this.gamer != null) {
                    this.gamer.interrupt();
                    this.gamer = null;
                }
                this.rd.dispose();
            }
            long millis = (long) (actat * .1F) - (endTime - startTime);
            if (millis < 5) {
                millis = 5;
            }
            try {
                Thread.sleep(millis);
            }
            catch (final InterruptedException ex) {}
        }
    }
    
    @Override
    public void paint(final Graphics graphics) {
        final Graphics2D graphics2D = (Graphics2D)graphics;
        // Always scale offImage to fit inside the window
        float scaleW = this.getWidth() / 800.0f;
        float scaleH = this.getHeight() / 450.0f;
        this.apmult = Math.min(scaleW, scaleH);
        if (this.apmult < 0.01f) {
            this.apmult = 0.01f;
        }
        this.bufferX = (int)(this.getWidth() / 2 - 400.0f * this.apmult);
        this.bufferY = (int)(this.getHeight() / 2 - 225.0f * this.apmult);
        this.bufferW = (int)(800.0f * this.apmult);
        this.bufferH = (int)(450.0f * this.apmult);
        int shakX = 0;
        int shakY = 0;
        if (Madness.moto == 1 && this.shaka > 0) {
        	shakX = (int)((this.shaka * 2 * Math.random() - this.shaka) * this.apmult);
        	shakY = (int)((this.shaka * 2 * Math.random() - this.shaka) * this.apmult);
            --this.shaka;
        }
        	if (Madness.smooth == 1 && this.apmult != 1.0f) {
        		graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        	} else {
        		graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        	}
        	if (Madness.moto == 1) {
        		graphics2D.setComposite(AlphaComposite.getInstance(3, this.mvect / 100.0f));
        		this.rd.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED);
        		graphics2D.drawImage(this.offImage, this.bufferX + shakX, this.bufferY + shakY, bufferW, bufferH, this);

                graphics2D.setComposite(AlphaComposite.getInstance(3));
                graphics2D.fillRect(0, 0, shakX + bufferX, this.getHeight());
                graphics2D.fillRect(0, 0, this.getWidth(), shakY + bufferY);
                graphics2D.fillRect(this.getWidth() - bufferX - shakX, 0, shakX + bufferX, this.getHeight());
                graphics2D.fillRect(0, this.getHeight() - bufferY - shakY, this.getWidth(), shakY + bufferY);
        	}
        	else {
        		graphics2D.drawImage(this.offImage, this.bufferX, this.bufferY, bufferW, bufferH, this);
        	}
    }
    
    @Override
    public void update(final Graphics graphics) {
        this.paint(graphics);
    }
    
    @Override
    public void init() {
        this.setBackground(Color.BLACK);
        if (this.offImage != null) {
            this.rd = (Graphics2D)this.offImage.getGraphics();
        }
        this.rd.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    }
    
    public void movefield(final Component component, int x, int y, final int width, final int height) {
        if (width == 360 || width == 576) {
            x = (int)(x * this.apmult + this.bufferX + component.getWidth() / 2 * (this.apmult - 1.0f));
            y = (int)(y * this.apmult + this.bufferY + 12.0f * (this.apmult - 1.0f));
        }
        else {
            x = (int)(x * this.apmult + this.bufferX);
            y = (int)(y * this.apmult + this.bufferY + 12.0f * (this.apmult - 1.0f));
        }
        if (component.getX() != x || component.getY() != y) {
            component.setBounds(x, y, width, height);
        }
    }
    
    public void movefieldd(final TextField textField, int n, int n2, final int width, final int height, final boolean b) {
        if (this.applejava) {
            if (b) {
                if ((this.xm > n && this.xm < n + width && this.ym > n2 && this.ym < n2 + height) || !textField.getText().equals("")) {
                    if (!textField.isShowing()) {
                        textField.setVisible(true);
                        textField.requestFocus();
                    }
                    if (width == 360 || width == 576) {
                        n = (int)(n * this.apmult + this.bufferX + textField.getWidth() / 2 * (this.apmult - 1.0f));
                        n2 = (int)(n2 * this.apmult + this.bufferY + 12.0f * (this.apmult - 1.0f));
                    }
                    else {
                        n = (int)(n * this.apmult + this.bufferX);
                        n2 = (int)(n2 * this.apmult + this.bufferY + 12.0f * (this.apmult - 1.0f));
                    }
                    if (textField.getX() != n || textField.getY() != n2) {
                        textField.setBounds(n, n2, width, height);
                    }
                }
                else {
                    if (textField.isShowing()) {
                        textField.setVisible(false);
                        this.requestFocus();
                    }
                    this.rd.setColor(textField.getBackground());
                    this.rd.fillRect(n, n2, width - 1, height - 1);
                    this.rd.setColor(textField.getBackground().darker());
                    this.rd.drawRect(n, n2, width - 1, height - 1);
                }
            }
        }
        else {
            if (b && !textField.isShowing()) {
                textField.setVisible(true);
            }
            this.movefield(textField, n, n2, width, height);
        }
    }
    
    public void movefielda(final TextArea textArea, int n, int n2, final int width, final int height) {
        if (this.applejava) {
            if ((this.xm > n && this.xm < n + width && this.ym > n2 && this.ym < n2 + height) || !textArea.getText().equals(" ")) {
                if (!textArea.isShowing()) {
                    textArea.setVisible(true);
                    textArea.requestFocus();
                }
                if (width == 360 || width == 576) {
                    n = (int)(n * this.apmult + this.bufferX + textArea.getWidth() / 2 * (this.apmult - 1.0f));
                    n2 = (int)(n2 * this.apmult + this.bufferY + 12.0f * (this.apmult - 1.0f));
                }
                else {
                    n = (int)(n * this.apmult + this.bufferX);
                    n2 = (int)(n2 * this.apmult + this.bufferY + 12.0f * (this.apmult - 1.0f));
                }
                if (textArea.getX() != n || textArea.getY() != n2) {
                    textArea.setBounds(n, n2, width, height);
                }
            }
            else {
                if (textArea.isShowing()) {
                    textArea.setVisible(false);
                    this.requestFocus();
                }
                this.rd.setColor(textArea.getBackground());
                this.rd.fillRect(n, n2, width - 1, height - 1);
                this.rd.setColor(textArea.getBackground().darker());
                this.rd.drawRect(n, n2, width - 1, height - 1);
            }
        }
        else {
            if (!textArea.isShowing()) {
                textArea.setVisible(true);
            }
            this.movefield(textArea, n, n2, width, height);
        }
    }
    
    public void loadstage(final ContO[] array, final ContO[] array2, final Medium medium, final Trackers trackers, final CheckPoints checkPoints, final xtGraphics xtGraphics, final Mad[] array3, final Record record) {
        
        trackers.nt = 0;
        this.nob = xtGraphics.nplayers;
        this.notb = 0;
        checkPoints.n = 0;
        checkPoints.nsp = 0;
        checkPoints.fn = 0;
        checkPoints.trackname = "";
        checkPoints.haltall = false;
        checkPoints.wasted = 0;
        checkPoints.catchfin = 0;
        medium.lightson = false;
        medium.noelec = 0;
        medium.ground = 250;
        medium.trk = false;
        this.view = 0;
        int getint = 0;
        int getint2 = 100;
        int getint3 = 0;
        int getint4 = 100;
        String string = "";
        try {
            DataInputStream dataInputStream;
            {
                String str = ("stages/" + (checkPoints.stage != -1 ? checkPoints.stage : "menu") + "");
                dataInputStream = new DataInputStream(new FileInputStream(new File("" + Madness.fpath + "" + str + ".txt")));
            }
            String line;
            while ((line = dataInputStream.readLine()) != null) {
                string = "" + line.trim();
                if (string.startsWith("snap")) {
                    medium.setsnap(Utils.getint("snap", string, 0), Utils.getint("snap", string, 1), Utils.getint("snap", string, 2));
                }
                if (string.startsWith("sky")) {
                    medium.setsky(Utils.getint("sky", string, 0), Utils.getint("sky", string, 1), Utils.getint("sky", string, 2));
                    xtGraphics.snap(checkPoints.stage);
                }
                if (string.startsWith("ground")) {
                    medium.setgrnd(Utils.getint("ground", string, 0), Utils.getint("ground", string, 1), Utils.getint("ground", string, 2));
                }
                if (string.startsWith("polys")) {
                    medium.setpolys(Utils.getint("polys", string, 0), Utils.getint("polys", string, 1), Utils.getint("polys", string, 2));
                }
                if (string.startsWith("fog")) {
                    medium.setfade(Utils.getint("fog", string, 0), Utils.getint("fog", string, 1), Utils.getint("fog", string, 2));
                }
                if (string.startsWith("texture")) {
                    medium.setexture(Utils.getint("texture", string, 0), Utils.getint("texture", string, 1), Utils.getint("texture", string, 2), Utils.getint("texture", string, 3));
                }
                if (string.startsWith("clouds")) {
                    medium.setcloads(Utils.getint("clouds", string, 0), Utils.getint("clouds", string, 1), Utils.getint("clouds", string, 2), Utils.getint("clouds", string, 3), Utils.getint("clouds", string, 4));
                }
                if (string.startsWith("density")) {
                    medium.fogd = (Utils.getint("density", string, 0) + 1) * 2 - 1;
                    if (medium.fogd < 1) {
                        medium.fogd = 1;
                    }
                    if (medium.fogd > 30) {
                        medium.fogd = 30;
                    }
                }
                if (string.startsWith("fadefrom")) {
                    medium.fadfrom(Utils.getint("fadefrom", string, 0));
                    medium.origfade = medium.fade[0];
                }
                if (string.startsWith("lightson")) {
                    medium.lightson = true;
                }
                if (string.startsWith("mountains")) {
                    medium.mgen = Utils.getint("mountains", string, 0);
                }
                if (string.startsWith("set")) {
                    int contIDX5 = Utils.getint("set", string, 0);
                    boolean b = true;
                    if (contIDX5 >= carModels.length + 49 && contIDX5 <= carModels.length + 69 && checkPoints.notb) {
                        b = false;
                    }
                    if (b) {
                        contIDX5 += carModels.length - 10;
                        array[this.nob] = new ContO(array2[contIDX5], Utils.getint("set", string, 1), medium.ground - array2[contIDX5].grat, Utils.getint("set", string, 2), Utils.getint("set", string, 3));
                        if (string.indexOf(")p") != -1) {
                            checkPoints.x[checkPoints.n] = Utils.getint("set", string, 1);
                            checkPoints.z[checkPoints.n] = Utils.getint("set", string, 2);
                            checkPoints.y[checkPoints.n] = 0;
                            checkPoints.typ[checkPoints.n] = 0;
                            if (string.indexOf(")pt") != -1) {
                                checkPoints.typ[checkPoints.n] = -1;
                            }
                            if (string.indexOf(")pr") != -1) {
                                checkPoints.typ[checkPoints.n] = -2;
                            }
                            if (string.indexOf(")po") != -1) {
                                checkPoints.typ[checkPoints.n] = -3;
                            }
                            if (string.indexOf(")ph") != -1) {
                                checkPoints.typ[checkPoints.n] = -4;
                            }
                            if (string.indexOf("out") != -1) {
                                System.out.println("out: " + checkPoints.n);
                            }
                            ++checkPoints.n;
                            this.notb = this.nob + 1;
                        }
                        ++this.nob;
                    }
                }
                if (string.startsWith("chk")) {
                    int contIDX6 = Utils.getint("chk", string, 0);
                    contIDX6 += carModels.length - 10;
                    float getint7 = medium.ground - array2[contIDX6].grat;
                    if (contIDX6 == carModels.length + 54) {
                        getint7 = Utils.getint("chk", string, 4);
                    }
                    array[this.nob] = new ContO(array2[contIDX6], Utils.getint("chk", string, 1), getint7, Utils.getint("chk", string, 2), Utils.getint("chk", string, 3));
                    checkPoints.x[checkPoints.n] = Utils.getint("chk", string, 1);
                    checkPoints.z[checkPoints.n] = Utils.getint("chk", string, 2);
                    checkPoints.y[checkPoints.n] = getint7;
                    //checkPoints.xz[checkPoints.n] = Utils.getint("chk", string, 3);
                    if (Utils.getint("chk", string, 3) == 0) {
                        checkPoints.typ[checkPoints.n] = 1;
                    }
                    else {
                        checkPoints.typ[checkPoints.n] = 2;
                    }
                    checkPoints.pcs = checkPoints.n;
                    ++checkPoints.n;
                    array[this.nob].checkpoint = checkPoints.nsp + 1;
                    ++checkPoints.nsp;
                    ++this.nob;
                    this.notb = this.nob;
                }
                if (string.startsWith("fix")) {
                    int contIDX8 = Utils.getint("fix", string, 0);
                    contIDX8 += carModels.length - 10;
                    array[this.nob] = new ContO(array2[contIDX8], Utils.getint("fix", string, 1), Utils.getint("fix", string, 3), Utils.getint("fix", string, 2), Utils.getint("fix", string, 4));
                    checkPoints.fx[checkPoints.fn] = Utils.getint("fix", string, 1);
                    checkPoints.fz[checkPoints.fn] = Utils.getint("fix", string, 2);
                    checkPoints.fy[checkPoints.fn] = Utils.getint("fix", string, 3);
                    //checkPoints.fxz[checkPoints.fn] = Utils.getint("fix", string, 4);
                    array[this.nob].elec = true;
                    if (Utils.getint("fix", string, 4) != 0) {
                        checkPoints.roted[checkPoints.fn] = true;
                        array[this.nob].roted = true;
                    }
                    else {
                        checkPoints.roted[checkPoints.fn] = false;
                    }
                    if (string.indexOf(")s") != -1) {
                        checkPoints.special[checkPoints.fn] = true;
                    }
                    else {
                        checkPoints.special[checkPoints.fn] = false;
                    }
                    ++checkPoints.fn;
                    ++this.nob;
                    this.notb = this.nob;
                }
                if (!checkPoints.notb && string.startsWith("pile")) {
                    array[this.nob] = new ContO(Utils.getint("pile", string, 0), Utils.getint("pile", string, 1), Utils.getint("pile", string, 2), medium, trackers, Utils.getint("pile", string, 3), Utils.getint("pile", string, 4), medium.ground);
                    ++this.nob;
                }
                if (string.startsWith("nlaps")) {
                    checkPoints.nlaps = Utils.getint("nlaps", string, 0);
                }
                if (checkPoints.stage > 0 && string.startsWith("name")) {
                    checkPoints.name = Utils.getstring("name", string, 0).replace('|', ',');
                }
                if (string.startsWith("stagemaker")) {
                    checkPoints.maker = Utils.getstring("stagemaker", string, 0);
                }
                if (string.startsWith("publish")) {
                    checkPoints.pubt = Utils.getint("publish", string, 0);
                }
                if (string.startsWith("soundtrack")) {
                    checkPoints.trackname = Utils.getstring("soundtrack", string, 0);
                    checkPoints.trackvol = Utils.getint("soundtrack", string, 1);
                    checkPoints.trackvol = checkPoints.trackvol > 50 ? (checkPoints.trackvol < 300 ? checkPoints.trackvol : 300) : 50;
                    xtGraphics.sndsize[32] = Utils.getint("soundtrack", string, 2);
                }
                if (string.startsWith("maxr")) {
                    final int getint9 = Utils.getint("maxr", string, 0);
                    final int n2 = getint = Utils.getint("maxr", string, 1);
                    final int getint10 = Utils.getint("maxr", string, 2);
                    for (int k = 0; k < getint9; ++k) {
                        array[this.nob] = new ContO(array2[carModels.length + 29], n2, medium.ground - array2[45].grat, k * 4800 + getint10, 0);
                        ++this.nob;
                    }
                    trackers.y[trackers.nt] = -5000;
                    trackers.rady[trackers.nt] = 7100;
                    trackers.x[trackers.nt] = n2 + 500;
                    trackers.radx[trackers.nt] = 600;
                    trackers.z[trackers.nt] = getint9 * 4800* .5F + getint10 - 2400;
                    trackers.radz[trackers.nt] = getint9 * 4800* .5F;
                    trackers.xy[trackers.nt] = 90;
                    trackers.zy[trackers.nt] = 0;
                    trackers.dam[trackers.nt] = 167;
                    trackers.decor[trackers.nt] = false;
                    trackers.skd[trackers.nt] = 0;
                    trackers.cx[trackers.nt] = 0;
                    trackers.cy[trackers.nt] = 0;
                    trackers.cz[trackers.nt] = 0;
                    trackers.xz[trackers.nt] = 0;
                    ++trackers.nt;
                }
                if (string.startsWith("maxl")) {
                    final int getint11 = Utils.getint("maxl", string, 0);
                    final int n3 = getint2 = Utils.getint("maxl", string, 1);
                    final int getint12 = Utils.getint("maxl", string, 2);
                    for (int l = 0; l < getint11; ++l) {
                        array[this.nob] = new ContO(array2[carModels.length + 29], n3, medium.ground - array2[45].grat, l * 4800 + getint12, 180);
                        ++this.nob;
                    }
                    trackers.y[trackers.nt] = -5000;
                    trackers.rady[trackers.nt] = 7100;
                    trackers.x[trackers.nt] = n3 - 500;
                    trackers.radx[trackers.nt] = 600;
                    trackers.z[trackers.nt] = getint11 * 4800* .5F + getint12 - 2400;
                    trackers.radz[trackers.nt] = getint11 * 4800* .5F;
                    trackers.xy[trackers.nt] = -90;
                    trackers.zy[trackers.nt] = 0;
                    trackers.dam[trackers.nt] = 167;
                    trackers.decor[trackers.nt] = false;
                    trackers.skd[trackers.nt] = 0;
                    trackers.cx[trackers.nt] = 0;
                    trackers.cy[trackers.nt] = 0;
                    trackers.cz[trackers.nt] = 0;
                    trackers.xz[trackers.nt] = 0;
                    ++trackers.nt;
                }
                if (string.startsWith("maxt")) {
                    final int getint13 = Utils.getint("maxt", string, 0);
                    final int n4 = getint3 = Utils.getint("maxt", string, 1);
                    final int getint14 = Utils.getint("maxt", string, 2);
                    for (int n5 = 0; n5 < getint13; ++n5) {
                        array[this.nob] = new ContO(array2[carModels.length + 29], n5 * 4800 + getint14, medium.ground - array2[45].grat, n4, 90);
                        ++this.nob;
                    }
                    trackers.y[trackers.nt] = -5000;
                    trackers.rady[trackers.nt] = 7100;
                    trackers.z[trackers.nt] = n4 + 500;
                    trackers.radz[trackers.nt] = 600;
                    trackers.x[trackers.nt] = getint13 * 4800* .5F + getint14 - 2400;
                    trackers.radx[trackers.nt] = getint13 * 4800* .5F;
                    trackers.zy[trackers.nt] = 90;
                    trackers.xy[trackers.nt] = 0;
                    trackers.dam[trackers.nt] = 167;
                    trackers.decor[trackers.nt] = false;
                    trackers.skd[trackers.nt] = 0;
                    trackers.cx[trackers.nt] = 0;
                    trackers.cy[trackers.nt] = 0;
                    trackers.cz[trackers.nt] = 0;
                    trackers.xz[trackers.nt] = 0;
                    ++trackers.nt;
                }
                if (string.startsWith("maxb")) {
                    final int getint15 = Utils.getint("maxb", string, 0);
                    final int n6 = getint4 = Utils.getint("maxb", string, 1);
                    final int getint16 = Utils.getint("maxb", string, 2);
                    for (int n7 = 0; n7 < getint15; ++n7) {
                        array[this.nob] = new ContO(array2[carModels.length + 29], n7 * 4800 + getint16, medium.ground - array2[45].grat, n6, -90);
                        ++this.nob;
                    }
                    trackers.y[trackers.nt] = -5000;
                    trackers.rady[trackers.nt] = 7100;
                    trackers.z[trackers.nt] = n6 - 500;
                    trackers.radz[trackers.nt] = 600;
                    trackers.x[trackers.nt] = getint15 * 4800* .5F + getint16 - 2400;
                    trackers.radx[trackers.nt] = getint15 * 4800* .5F;
                    trackers.zy[trackers.nt] = -90;
                    trackers.xy[trackers.nt] = 0;
                    trackers.dam[trackers.nt] = 167;
                    trackers.decor[trackers.nt] = false;
                    trackers.skd[trackers.nt] = 0;
                    trackers.cx[trackers.nt] = 0;
                    trackers.cy[trackers.nt] = 0;
                    trackers.cz[trackers.nt] = 0;
                    trackers.xz[trackers.nt] = 0;
                    ++trackers.nt;
                }
            }
            dataInputStream.close();
            medium.newpolys(getint2, getint - getint2, getint4, getint3 - getint4, trackers, this.notb);
            medium.newclouds(getint2, getint, getint4, getint3);
            medium.newmountains(getint2, getint, getint4, getint3);
            medium.newstars();
            trackers.devidetrackers(getint2, getint - getint2, getint4, getint3 - getint4);
        }
        catch (final Exception obj) {
        	obj.printStackTrace();
            System.out.println("Error in stage " + checkPoints.stage);
            System.out.println("" + obj);
            System.out.println("At line: " + string);
        }
            if (checkPoints.stage == 26) {
                medium.lightn = 0;
            }
            else {
                medium.lightn = -1;
            }
                medium.nochekflk = true;
            for (int n8 = 0; n8 < xtGraphics.nplayers; ++n8) {
                this.u[n8].reset(checkPoints, xtGraphics.sc[n8]);
            }
            xtGraphics.resetstat(checkPoints.stage);
            checkPoints.calprox();
            for (int n9 = 0; n9 < xtGraphics.nplayers; ++n9) {
                if (n9 >= 0 && n9 < 16 && array2[xtGraphics.sc[n9]] != null) {
                	array[n9] = new ContO(array2[xtGraphics.sc[n9]], xtGraphics.xstart[n9], 250 - array2[xtGraphics.sc[n9]].grat, xtGraphics.zstart[n9], 0);
                	array3[n9].reseto(xtGraphics.sc[n9], array[n9], checkPoints);
                }
            }
            if (xtGraphics.fase == 2) {
                medium.trx = (getint2 + getint) / 2;
                medium.trz = (getint3 + getint4) / 2;
                medium.ptr = 0;
                medium.ptcnt = -10;
                medium.hit = 45000;
                medium.fallen = 0;
                medium.nrnd = 0;
                medium.trk = true;
                xtGraphics.fase = 1;
                this.mouses = 0;
            }
            if (xtGraphics.fase == 22) {
                medium.crs = false;
                xtGraphics.fase = 5;
            }
                xtGraphics.asay = "Stage " + checkPoints.stage + ":  " + checkPoints.name + " ";
            record.reset(array);
        if (xtGraphics.fase == 2) {
            xtGraphics.fase = 1;
        }
        System.gc();
    }

    public void loadbase(final ContO[] array, final Medium medium, final Trackers trackers, final xtGraphics xtGraphics) {
        xtGraphics.dnload += 6;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(new File("" + Madness.fpath + "data/models.zip")));
            
            for (ZipEntry zipEntry = zipInputStream.getNextEntry(); zipEntry != null; zipEntry = zipInputStream.getNextEntry()) {
                int n2 = 0;
                for (int i = 0; i < carModels.length; ++i) {
                    if (zipEntry.getName().startsWith(carModels[i])) {
                        n2 = i;
                    }
                }
                for (int j = 0; j < trackModels.length; ++j) {
                    if (zipEntry.getName().startsWith(trackModels[j])) {
                        n2 = j + carModels.length;
                    }
                }
                int k = (int)zipEntry.getSize();
                final byte[] b2 = new byte[k];
                int off = 0;
                while (k > 0) {
                    final int read = zipInputStream.read(b2, off, k);
                    off += read;
                    k -= read;
                }
                array[n2] = new ContO(b2, medium, trackers);
                ++xtGraphics.dnload;
            }
            zipInputStream.close();
        }
        catch (final Exception obj) {
            System.out.println("Error Reading Models: " + obj);
        }
        System.gc();
    }
    
    @Override
    public void start() {
        if (this.gamer == null) {
            this.gamer = new Thread(this);
        }
        this.gamer.start();
    }
    
    @Override
    public void stop() {
        if (this.exwist && this.gamer != null) {
            System.gc();
            this.gamer.interrupt();
            this.gamer = null;
        }
        this.exwist = true;
    }
    
    public void savedata(final int i, final String str, final int array2) {
        try {
            final File file = new File("" + Madness.fpath + "data/save.txt");
            final String[] array3 = { "", ""};
            if (file.exists()) {
                final BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                String line;
                for (int n2 = 0; (line = bufferedReader.readLine()) != null && n2 < 2; ++n2) {
                    array3[n2] = line;
                }
                bufferedReader.close();
            }
            
            array3[0] = "graphics(" + Madness.moto + "," + Madness.anti + "," + Madness.smooth + ")";
            array3[1] = "NFM(" + i + "," + array2 + ")";

            final BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            for (int j = 0; j < 2; ++j) {
                bufferedWriter.write(array3[j]);
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
            System.out.println("Game saved.");
        }
        catch (final Exception ex) {}
    }
    
    public void readdata(final xtGraphics xtGraphics, final CarDefine carDefine, final ContO[] array) {
        try {
            final File file = new File("" + Madness.fpath + "data/save.txt");
            final String[] array2 = { "", ""};
            if (file.exists()) {
                final BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                String line;
                for (int n = 0; (line = bufferedReader.readLine()) != null && n < 2; ++n) {
                    array2[n] = line;
                }
                bufferedReader.close();
            }
            if (array2[0].startsWith("graphics")) {
                final int getint5 = Utils.getint("graphics", array2[0], 0);
                if (getint5 >= 0 && getint5 <= 1) {
                    Madness.moto = getint5;
                }
                final int getint6 = Utils.getint("graphics", array2[0], 1);
                if (getint6 >= 0 && getint6 <= 1) {
                    Madness.anti = getint6;
                }
                final int getint7 = Utils.getint("graphics", array2[0], 2);
                if (getint7 >= 0 && getint7 <= 1) {
                    Madness.smooth = getint7;
                }
            }
            if (array2[1].startsWith("NFM")) {
                final int getint = Utils.getint("NFM", array2[1], 0);
                if (getint >= 0 && getint <= carModels.length) {
                    xtGraphics.sc[0] = getint;
                    xtGraphics.firstime = false;
                }
                final int getint2 = Utils.getint("NFM", array2[1], 1);
                if (getint2 >= 1 && getint2 <= 32) {
                    xtGraphics.stagbeat = getint2;
                }
            }
        }
        catch (final Exception ex2) {}
    }
    
    @Override
    public boolean mouseUp(final Event event, final int n, final int n2) {
        if (!this.exwist) {
            if (this.mouses == 11) {
                this.xm = (int)((n - this.bufferX) / this.apmult);
                this.ym = (int)((n2 - this.bufferY) / this.apmult);
                this.mouses = -1;
            }
            this.moused = false;
        }
        return false;
    }
    
    @Override
    public boolean mouseDown(final Event event, final int n, final int n2) {
        this.requestFocus();
        if (!this.exwist) {
            if (this.mouses == 0) {
                this.xm = (int)((n - this.bufferX) / this.apmult);
                this.ym = (int)((n2 - this.bufferY) / this.apmult);
                this.mouses = 1;
            }
            this.moused = true;
        }
        return false;
    }
    
    @Override
    public boolean mouseMove(final Event event, final int mouseX, final int mouseY) {
        if (!this.exwist && !this.lostfcs) {
            this.xm = (int)((mouseX - this.bufferX) / this.apmult);
            this.ym = (int)((mouseY - this.bufferY) / this.apmult);
        }
        return false;
    }
    
    @Override
    public boolean mouseDrag(final Event event, final int n, final int n2) {
        if (!this.exwist && !this.lostfcs) {
            this.xm = (int)((n - this.bufferX) / this.apmult);
            this.ym = (int)((n2 - this.bufferY) / this.apmult);
        }
        return false;
    }
    
    @Override
    public boolean lostFocus(final Event event, final Object o) {
        if (!this.exwist && !this.lostfcs) {
            this.lostfcs = true;
            this.fcscnt = 10;
                    this.requestFocus();
                this.setCursor(new Cursor(0));
        }
        return false;
    }
    
    @Override
    public boolean gotFocus(final Event event, final Object o) {
        if (!this.exwist && this.lostfcs) {
            this.lostfcs = false;
        }
        return false;
    }
    
    public void catchlink() {
        if (!this.lostfcs) {
            if ((this.xm > 65 && this.xm < 735 && this.ym > 135 && this.ym < 194) || (this.xm > 275 && this.xm < 525 && this.ym > 265 && this.ym < 284)) {
                this.setCursor(new Cursor(12));
                if (this.mouses == 2) {
                    this.openurl("http://www.radicalplay.com/");
                }
            }
            else {
                this.setCursor(new Cursor(0));
            }
        }
    }
    
    public void musiclink() {
        this.openurl("http://multiplayer.needformadness.com/music.html");
    }
    
    public void reglink() {
        this.openurl("http://multiplayer.needformadness.com/register.html?ref=game");
    }
    
    public void madlink() {
        this.openurl("http://www.needformadness.com/");
    }
    
    public void editlink(final String str, final boolean b) {
        String str2 = "";
        if (b) {
            str2 = "?display=upgrade";
        }
        this.openurl("http://multiplayer.needformadness.com/edit.pl" + str2 + "#" + str + "");
    }
    
    public void regnew() {
        this.openurl("http://multiplayer.needformadness.com/registernew.pl");
    }
    
    public void multlink() {
        this.openurl("http://multiplayer.needformadness.com/");
    }
    
    public void openurl(final String s) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(s));
            }
            catch (final Exception ex) {}
        }
        else {
            try {
                Runtime.getRuntime().exec("" + Madness.urlopen() + " " + s + "");
            }
            catch (final Exception ex2) {}
        }
    }
    
    @Override
    public boolean keyDown(final Event event, final int n) {
        if (!this.exwist) {
                if (n == 1004) {
                    this.u[0].up = true;
                }
                if (n == 1005) {
                    this.u[0].down = true;
                }
                if (n == 1007) {
                    this.u[0].right = true;
                }
                if (n == 1006) {
                    this.u[0].left = true;
                }
                if (n == 32) {
                    this.u[0].handb = true;
                }
            if (n == 10) {
                this.u[0].enter = true;
            }
            if (n == 27) {
                this.u[0].exit = true;
            }
                if (n == 120 || n == 88) {
                    this.u[0].lookback = -1;
                }
                if (n == 122 || n == 90) {
                    this.u[0].lookback = 1;
                }
                if (n == 77 || n == 109) {
                    	this.u[0].mutem = !this.u[0].mutem;
                }
                if (n == 78 || n == 110) {
                        this.u[0].mutes = !this.u[0].mutes;
                }
                if (n == 97 || n == 65) {
                        this.u[0].arrace = !this.u[0].arrace;
                }
                if (n == 115 || n == 83) {
                        this.u[0].radar = !this.u[0].radar;
                }
                if (n == 118 || n == 86) {
                    ++this.view;
                    if (this.view == 5) {
                        this.view = 0;
                    }
                }
        }
        return false;
    }
    
    @Override
    public boolean keyUp(final Event event, final int n) {
        if (!this.exwist) {
                if (n == 1004) {
                    this.u[0].up = false;
                }
                if (n == 1005) {
                    this.u[0].down = false;
                }
                if (n == 1007) {
                    this.u[0].right = false;
                }
                if (n == 1006) {
                    this.u[0].left = false;
                }
                if (n == 32) {
                    this.u[0].handb = false;
                }
            if (n == 27) {
                this.u[0].exit = false;
            }
            if (n == 120 || n == 88 || n == 122 || n == 90) {
                this.u[0].lookback = 0;
            }
        }
        return false;
    }
}
