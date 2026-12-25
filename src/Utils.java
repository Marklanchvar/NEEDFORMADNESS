import java.awt.Color;

public class Utils
{
	private static final int SINETABLE_RESOLUTION = 4096;
	private static final int SINETABLE_MASK = SINETABLE_RESOLUTION - 1;
	private static final int COSINE_OFFSET = SINETABLE_RESOLUTION / 4; // 90 degrees
	private static final float ANGLE_TO_INDEX = SINETABLE_RESOLUTION / 360F;
	private static final float[] SINEWAVE_LUT = new float[SINETABLE_RESOLUTION];

	static {
	    for (int i = 0; i < SINETABLE_RESOLUTION; i++) {
	        SINEWAVE_LUT[i] = (float) Math.sin(Math.toRadians(i * (360F / SINETABLE_RESOLUTION)));
	    }
	}

	public static float sin(float degrees) {
	    int index = Math.round((float) (degrees * ANGLE_TO_INDEX)) & SINETABLE_MASK;
	    return SINEWAVE_LUT[index];
	}

	public static float cos(float degrees) {
	    int index = (Math.round((float) (degrees * ANGLE_TO_INDEX)) + COSINE_OFFSET) & SINETABLE_MASK;
	    return SINEWAVE_LUT[index];
	}
    
    public static float acos(float i) {
    	while (i > 1F) {
            i = 1F;
        }
        while (i < -1F) {
            i = -1F;
        }
        return (float) Math.toDegrees(Math.acos(i));
    }

	Medium m;
	
    public static int xs(final float f, float n5) {
        if (n5 < Medium.nearZ) {
            n5 = Medium.nearZ;
        }
        return (int) ((n5 - Medium.focus_point) * (Medium.scrnX - f) / n5 + f);
    }
    
    public static int ys(final float n, float n2) {
        if (n2 < Medium.nearZ) {
            n2 = Medium.nearZ;
        }
        return (int) ((n2 - Medium.focus_point) * (Medium.scrnY - n) / n2 + n);
    }
    
    public static void rot(final float[] pointX, final float[] pointY, final float originX, final float originY, final float angle, final int count) {
        if (angle != 0) {
            final float cos = Utils.cos(angle);
            final float sin = Utils.sin(angle);
            for (int i = 0; i < count; ++i) {
                final float cloneX = pointX[i];
                final float cloneY = pointY[i];
                pointX[i] = originX + ((cloneX - originX) * cos - (cloneY - originY) * sin);
                pointY[i] = originY + ((cloneX - originX) * sin + (cloneY - originY) * cos);
            }
        }
    }
    
    public static void rot(final int[] pointX, final int[] pointY, final float originX, final float originY, final float angle, final int count) {
        if (angle != 0) {
            final float cos = Utils.cos(angle);
            final float sin = Utils.sin(angle);
            for (int i = 0; i < count; ++i) {
                final int cloneX = pointX[i];
                final int cloneY = pointY[i];
                pointX[i] = (int) (originX + ((cloneX - originX) * cos - (cloneY - originY) * sin));
                pointY[i] = (int) (originY + ((cloneX - originX) * sin + (cloneY - originY) * cos));
            }
        }
    }
    
	public static int clamp255(int value) {
	    return value > 255 ? 255 : (value < 0 ? 0 : value);
	}
	
	public static int lerp255(int value, int value2, float factor) {
			return clamp255((int) (value + factor * (value2 - value)));
	}

    public static int getint(final String s, final String s2, final int n) {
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
        return Integer.valueOf(string);
    }

    public static float getfloat(final String s, final String s2, final int n) {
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
        return Float.valueOf(string);
    }

    public static String getstring(final String s, final String s2, final int n) {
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
        return string;
    }

}
