
package jx.zero.debug;

import jx.zero.Portal;

public interface DebugChannel extends Portal {
    public void write(int b);
    public int read();
    public  void writeBuf(byte[] b, int off, int len);

    /*
     * The boot log: a copy of everything written to the console since boot.
     * A position counts the bytes written since boot; the kernel keeps the
     * newest bytes, from getLogStart() up to getLogEnd().
     */
    public int getLogStart();
    public int getLogEnd();
    /** Copies the log from pos on into b; returns the number of bytes, or -1 if pos is older than getLogStart(). */
    public int readLog(int pos, byte[] b, int off, int len);
}
