import java.io.FileReader;
import java.io.File;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;

public class CarDefine
{
    Trackers t;
    GameSparker gs;
    ContO[] bco;
    Medium m;
    int[][] swits;
    float[][] acelf;
    int[] handb;
    float[] airs;
    int[] airc;
    int[] turn;
    float[] grip;
    float[] bounce;
    float[] simag;
    float[] moment;
    float[] comprad;
    int[] push;
    int[] revpush;
    int[] lift;
    int[] revlift;
    int[] powerloss;
    float[] flipy;
    int[] msquash;
    int[] clrad;
    float[] dammult;
    int[] maxmag;
    float[] dishandle;
    float[] outdam;
    int[] cclass;
    String[] names;
    int[] enginsignature;
    String[] createdby;
    int nl;
    int reco;
    int haltload;
    int onloadingcar;
    int ac;
    String fails;
    String tnickey;
    int loadlist;
    String viewname;
    String onstage;
    int inslot;
    int roundslot;
    String lastcar;
    int msloaded;
    
    public CarDefine(final ContO[] bco, final Medium m, final Trackers t, final GameSparker gs) {
        this.swits = new int[gs.carModels.length][3];
        this.acelf = new float[gs.carModels.length][3];
        this.handb = new int[gs.carModels.length];
        this.airs = new float[gs.carModels.length];
        this.airc = new int[gs.carModels.length];
        this.turn = new int[gs.carModels.length];
        this.grip = new float[gs.carModels.length];
        this.bounce = new float[gs.carModels.length];
        this.simag = new float[gs.carModels.length];
        this.moment = new float[gs.carModels.length];
        this.comprad = new float[gs.carModels.length];
        this.push = new int[gs.carModels.length];
        this.revpush = new int[gs.carModels.length];
        this.lift = new int[gs.carModels.length];
        this.revlift = new int[gs.carModels.length];
        this.powerloss = new int[gs.carModels.length];
        this.flipy = new float[gs.carModels.length];
        this.msquash = new int[gs.carModels.length];
        this.clrad = new int[gs.carModels.length];
        this.dammult = new float[gs.carModels.length];
        this.maxmag = new int[gs.carModels.length];
        this.dishandle = new float[gs.carModels.length];
        this.outdam = new float[gs.carModels.length];
        this.cclass = new int[gs.carModels.length];
        this.names = new String[gs.carModels.length];
        this.enginsignature = new int[gs.carModels.length];
        this.createdby = new String[] { "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly",
        		 "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly", "Omar Waly" };
        this.nl = 0;
        this.reco = -2;
        this.haltload = 0;
        this.onloadingcar = 0;
        this.ac = -1;
        this.fails = "";
        this.tnickey = "";
        this.loadlist = 0;
        this.viewname = "";
        this.onstage = "";
        this.inslot = -1;
        this.roundslot = 0;
        this.lastcar = "";
        this.msloaded = 0;
        this.bco = bco;
        this.m = m;
        this.t = t;
        this.gs = gs;

        for (int i = 0; i < gs.carModels.length; ++i) {
            final File file = new File("" + Madness.fpath + "cars/" + i + ".txt");
            try {
                final BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                final StringBuilder stats = new StringBuilder();
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    stats.append(line).append('\n');
                }
                bufferedReader.close();
                this.loadstat(stats.toString().getBytes(), i);
            }
            catch (final Exception ex) {
                System.out.println("Error Loading Car Stats: " + ex);
            }
        }
    }
    
    public void loadstat(final byte[] buf, final int n4) {
        try {
            final DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(buf));
            String line;
            while ((line = dataInputStream.readLine()) != null) {
                final String trim = line.trim();
                if (trim.startsWith("name(")) {
                    this.names[n4] = Utils.getstring("name", trim, 0);
                }
                if (trim.startsWith("swits(")) {
                    for (int i = 0; i < 3; ++i) {
                        this.swits[n4][i] = Utils.getint("swits", trim, i);
                    }
                }
                if (trim.startsWith("acelf(")) {
                    for (int i = 0; i < 3; ++i) {
                        this.acelf[n4][i] = Utils.getfloat("acelf", trim, i);
                    }
                }
                if (trim.startsWith("handb(")) {
                    this.handb[n4] = Utils.getint("handb", trim, 0);
                }
                if (trim.startsWith("airs(")) {
                    this.airs[n4] = Utils.getfloat("airs", trim, 0);
                }
                if (trim.startsWith("airc(")) {
                    this.airc[n4] = Utils.getint("airc", trim, 0);
                }
                if (trim.startsWith("turn(")) {
                    this.turn[n4] = Utils.getint("turn", trim, 0);
                }
                if (trim.startsWith("grip(")) {
                    this.grip[n4] = Utils.getfloat("grip", trim, 0);
                }
                if (trim.startsWith("bounce(")) {
                    this.bounce[n4] = Utils.getfloat("bounce", trim, 0);
                }
                if (trim.startsWith("simag(")) {
                    this.simag[n4] = Utils.getfloat("simag", trim, 0);
                }
                if (trim.startsWith("moment(")) {
                    this.moment[n4] = Utils.getfloat("moment", trim, 0);
                }
                if (trim.startsWith("comprad(")) {
                    this.comprad[n4] = Utils.getfloat("comprad", trim, 0);
                }
                if (trim.startsWith("push(")) {
                    this.push[n4] = Utils.getint("push", trim, 0);
                }
                if (trim.startsWith("revpush(")) {
                    this.revpush[n4] = Utils.getint("revpush", trim, 0);
                }
                if (trim.startsWith("lift(")) {
                    this.lift[n4] = Utils.getint("lift", trim, 0);
                }
                if (trim.startsWith("revlift(")) {
                    this.revlift[n4] = Utils.getint("revlift", trim, 0);
                }
                if (trim.startsWith("powerloss(")) {
                    this.powerloss[n4] = Utils.getint("powerloss", trim, 0);
                }
                if (trim.startsWith("flipy(")) {
                    this.flipy[n4] = Utils.getfloat("flipy", trim, 0);
                }
                if (trim.startsWith("msquash(")) {
                    this.msquash[n4] = Utils.getint("msquash", trim, 0);
                }
                if (trim.startsWith("clrad(")) {
                    this.clrad[n4] = Utils.getint("clrad", trim, 0);
                }
                if (trim.startsWith("dammult(")) {
                    this.dammult[n4] = Utils.getfloat("dammult", trim, 0);
                }
                if (trim.startsWith("maxmag(")) {
                    this.maxmag[n4] = Utils.getint("maxmag", trim, 0);
                }
                if (trim.startsWith("dishandle(")) {
                    this.dishandle[n4] = Utils.getfloat("dishandle", trim, 0);
                }
                if (trim.startsWith("outdam(")) {
                    this.outdam[n4] = Utils.getfloat("outdam", trim, 0);
                }
                if (trim.startsWith("cclass(")) {
                    this.cclass[n4] = Utils.getint("cclass", trim, 0);
                }
                if (trim.startsWith("enginsignature(")) {
                    this.enginsignature[n4] = Utils.getint("enginsignature", trim, 0);
                }
                if (trim.startsWith("createdby(")) {
                    this.createdby[n4] = Utils.getstring("carmaker", trim, 0);
                }
            }
            dataInputStream.close();
        }
        catch (final Exception obj) {
            System.out.println("Error Loading Car Stat: " + obj);
        }
    }
    
    public void loadready() {
        this.m.csky[0] = 170;
        this.m.csky[1] = 220;
        this.m.csky[2] = 255;
        this.m.cfade[0] = 255;
        this.m.cfade[1] = 220;
        this.m.cfade[2] = 220;
        this.m.snap[0] = 0;
        this.m.snap[1] = 0;
        this.m.snap[2] = 0;
        this.fails = "";
        this.nl = 0;
    }
    
}
