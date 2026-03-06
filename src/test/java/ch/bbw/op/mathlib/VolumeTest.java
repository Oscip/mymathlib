package ch.bbw.op.mathlib;

/*
* OSCAR PEACH
* */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VolumeTest {

    @Test
    void testCylinderVolume() {

        double result = Volume.cylinderVolume(2, 5);

        assertEquals(62.83, result, 0.01);
    }

}