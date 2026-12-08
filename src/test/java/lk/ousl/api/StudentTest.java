package lk.ousl.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentTest {

    @Test
    void settersAndGettersWork() {
        Student student = new Student();
        student.setId(7L);
        student.setName("M.N.M. Naashik");
        student.setCourse("EEI6369");
        student.setAddress("Nugegoda");

        assertEquals(7L, student.getId());
        assertEquals("M.N.M. Naashik", student.getName());
        assertEquals("EEI6369", student.getCourse());
        assertEquals("Nugegoda", student.getAddress());

        Student second = new Student("A", "B", "C");
        assertEquals("A", second.getName());
        assertEquals("B", second.getCourse());
        assertEquals("C", second.getAddress());
    }
}
