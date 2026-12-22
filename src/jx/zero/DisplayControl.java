package jx.zero;

/**
 * What a graphics driver needs from the kernel, portal "DisplayControl".
 */
public interface DisplayControl extends Portal {

    /** Places in the array of {@link #getInfo}: PCI configuration of the device 00:02.0 */
    int DEVICE_VENDOR = 0;
    int CLASS_REVISION = 1;
    int STATUS_COMMAND = 2;
    int BAR0 = 3;
    int BAR0_HIGH = 4;
    int BAR2 = 5;
    int BAR2_HIGH = 6;
    /** Base of the memory the BIOS has set aside for the graphics (Intel only) */
    int STOLEN_BASE = 7;
    /** GGC register of the host bridge (Intel only) */
    int GRAPHICS_CONTROL = 8;
    int SUBSYSTEM = 9;
    /** Not 0 if "nogpu" is on the command line of the kernel */
    int DISABLED = 10;
    int INFO_WORDS = 11;

    /** As it was at the start of the kernel. @return how many places were filled */
    int getInfo(int[] info);

    /** Real time in milliseconds, 0 to 0x3fffffff and then again from 0. @return -1 if there is no clock */
    int millis();

    /** Tells the kernel where the frame buffer is now, for its text console and for FBEmulation */
    void modeChanged(int address, int width, int height, int bytesPerLine, int bitsPerPixel);
}
