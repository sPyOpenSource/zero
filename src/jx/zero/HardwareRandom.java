package jx.zero;

/**
 * The random number generator of the processor (RDSEED or RDRAND), portal "HardwareRandom".
 */
public interface HardwareRandom extends Portal {

    /**
     * Fills the array with random numbers.
     * @return how many there are: 0 if this processor has no generator, and fewer than the
     * length of the array if it has failed
     */
    int read(int[] words);
}
