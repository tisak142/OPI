package Beans;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AreaCheckerBeanTest {

    @Test
    public void testHitInFirstQuarterCircle() {
        Point point = new Point(1.0, 1.0, 2.0);
        assertTrue(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testMissInFirstQuarter() {
        Point point = new Point(2.0, 2.0, 2.0);
        assertFalse(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testHitInSecondQuarterTriangle() {
        Point point = new Point(-0.5, 0.5, 2.0);
        assertTrue(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testMissInSecondQuarter() {
        Point point = new Point(-1.0, 2.0, 2.0);
        assertFalse(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testHitInThirdQuarterRectangle() {
        Point point = new Point(-1.0, -0.5, 2.0);
        assertTrue(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testMissInThirdQuarter() {
        Point point = new Point(-3.0, -2.0, 2.0);
        assertFalse(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testHitOnBoundary() {
        Point point = new Point(0.0, 0.0, 2.0);
        assertTrue(AreaCheckerBean.isHit(point));
    }

    @Test
    public void testHitInFourthQuarter() {
        Point point = new Point(1.0, -1.0, 2.0);
        assertFalse(AreaCheckerBean.isHit(point));
    }
}
