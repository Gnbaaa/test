package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Fault seeding тест: зөв BinarySearch болон Fault2 хувилбарын ялгааг шалгана.
 * Fault2 нь array[left] ашигладаг тул буруу үр дүн гаргах ёстой.
 */
class FaultSeedingTests {

    @Test
    @DisplayName("Зөв хувилбар: гол тестүүд бүгд амжилттай гарах ёстой")
    void correctImplementation_ok() {
        BinarySearch ok = new BinarySearch();
        Integer[] a1 = {1, 3, 5, 7, 9};
        assertEquals(2, ok.find(a1, 5));
        Integer[] a2 = {10, 20, 30, 40, 50};
        assertEquals(-1, ok.find(a2, 15));
        Integer[] a3 = {1, 4, 6, 8, 10, 12, 13};
        assertEquals(5, ok.find(a3, 12));
    }

    @Test
    @DisplayName("Fault2: буруу хувьсагч ашигласнаар үр дүн зөрөх ёстой")
    void fault2_wrongVariable_detected() {
        BinarySearch_Fault2_WrongVariable faulty = new BinarySearch_Fault2_WrongVariable();

        Integer[] a1 = {1, 3, 5, 7, 9};
        int result1 = faulty.find(a1, 5);
        assertNotEquals(2, result1, "Fault2: 5 утга median дээр байгаа кейс буруу байх ёстой");

        Integer[] a3 = {1, 4, 6, 8, 10, 12, 13};
        int result3 = faulty.find(a3, 12);
        assertNotEquals(5, result3, "Fault2: баруун салаанд буруу үр дүн өгөх ёстой");
    }
}
